import cn.local.free4flasher.FirmwareBundle;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.security.spec.*;
import java.util.*;

/**
 * Offline checks that only a correctly signed, well-formed bundle whose OTA matches it can be loaded.
 * Uses the throwaway test key from run_tests.py; never the real signing key, never a device.
 */
public final class BundleTest {
    private static int checks;
    private static PrivateKey privateKey;
    private static PublicKey publicKey;
    private static byte[] manifest, signature, image;

    private static byte[] sign(byte[] data, PrivateKey key) throws Exception {
        Signature s=Signature.getInstance("SHA256withECDSA"); s.initSign(key); s.update(data); return s.sign();
    }
    private static byte[] utf8(String s) { return s.getBytes(StandardCharsets.UTF_8); }
    private static String text() { return new String(manifest,StandardCharsets.UTF_8); }
    private static String replaceLine(String key, String line) {
        StringBuilder b=new StringBuilder();
        for(String l:text().split("\n")) b.append(l.startsWith(key+"=")?line:l).append('\n');
        return b.toString();
    }
    private static void accept(String name, byte[] m, byte[] sig, byte[] img, PublicKey key) throws Exception {
        FirmwareBundle.load(m,sig,img,key); checks++;
        System.out.println("PASS accept "+name);
    }
    private static void reject(String name, byte[] m, byte[] sig, byte[] img, PublicKey key, String reason) throws Exception {
        try { FirmwareBundle.load(m,sig,img,key); }
        catch(IOException e) {
            if(!e.getMessage().contains(reason)) throw new AssertionError(name+": wrong rejection "+e.getMessage());
            checks++; System.out.println("PASS reject "+name+": "+e.getMessage()); return;
        }
        catch(Exception e) { throw new AssertionError(name+": non-IOException "+e,e); }
        throw new AssertionError(name+" was accepted");
    }
    /** Correctly signed manifest with bad content: exercises the parser, not the signature. */
    private static void rejectSigned(String name, String m, String reason) throws Exception {
        byte[] bytes=utf8(m); reject(name,bytes,sign(bytes,privateKey),image,publicKey,reason);
    }
    private static void rejectSigned(String name, byte[] m, String reason) throws Exception {
        reject(name,m,sign(m,privateKey),image,publicKey,reason);
    }

    public static void main(String[] args) throws Exception {
        privateKey=KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Files.readAllBytes(Paths.get(args[0]))));
        publicKey=FirmwareBundle.publicKey(Files.readAllBytes(Paths.get(args[1])));
        Path dir=Paths.get(args[2]);
        manifest=Files.readAllBytes(dir.resolve(FirmwareBundle.MANIFEST));
        signature=Files.readAllBytes(dir.resolve(FirmwareBundle.SIGNATURE));
        image=Files.readAllBytes(dir.resolve(FirmwareBundle.FIRMWARE));
        FirmwareBundle ok=FirmwareBundle.load(dir.toFile(),publicKey);
        if(ok.otaSize!=image.length || ok.softwareVersion==ok.requireRunning) throw new AssertionError("valid bundle fields");
        accept("bundle-as-built",manifest,signature,image,publicKey);
        String sw=String.valueOf(ok.softwareVersion), req=String.valueOf(ok.requireRunning);

        // Signature layer: nothing unsigned or signed by another key is parsed.
        byte[] flipped=manifest.clone(); flipped[flipped.length-2]^=1;
        reject("manifest-byte-flipped",flipped,signature,image,publicKey,"signature invalid");
        KeyPairGenerator g=KeyPairGenerator.getInstance("EC"); g.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair other=g.generateKeyPair();
        reject("other-public-key",manifest,signature,image,other.getPublic(),"signature invalid");
        reject("signed-by-other-key",manifest,sign(manifest,other.getPrivate()),image,publicKey,"signature invalid");
        reject("garbage-signature",manifest,new byte[70],image,publicKey,"signature invalid");
        reject("empty-signature",manifest,new byte[0],image,publicKey,"signature invalid");

        // Firmware layer: the OTA must be exactly the signed one.
        byte[] tampered=image.clone(); tampered[tampered.length/2]^=1;
        reject("ota-byte-flipped",manifest,signature,tampered,publicKey,"SHA-256 differs");
        reject("ota-truncated",manifest,signature,Arrays.copyOf(image,image.length-1),publicKey,"size");
        reject("ota-extended",manifest,signature,Arrays.copyOf(image,image.length+1),publicKey,"size");

        // Manifest layer, correctly signed: strict canonical key=value lines.
        String t=text();
        rejectSigned("missing-key",t.substring(0,t.lastIndexOf("allowed_backup=")),"exactly");
        rejectSigned("extra-key",t+"extra=1\n","exactly");
        rejectSigned("duplicate-key",replaceLine("description","label="+ok.label),"must be description");
        String[] lines=t.split("\n"); String swapped=t.replace(lines[1]+"\n"+lines[2],lines[2]+"\n"+lines[1]);
        rejectSigned("reordered",swapped,"must be label");
        rejectSigned("crlf",t.replace("\n","\r\n"),"LF");
        rejectSigned("no-final-lf",t.substring(0,t.length()-1),"LF");
        byte[] latin=utf8(replaceLine("description","description=X")); latin[latin.length-30]=(byte)0xff;
        rejectSigned("not-utf8",latin,"UTF-8");
        rejectSigned("format",replaceLine("format","format=free4-bundle-2"),"format");
        rejectSigned("pid",replaceLine("pid","pid=068C11"),"pid");
        rejectSigned("label-slash",replaceLine("label","label=../B141"),"label");
        rejectSigned("label-empty",replaceLine("label","label="),"label");
        rejectSigned("description-empty",replaceLine("description","description="),"description");
        rejectSigned("description-control",replaceLine("description","description=a\tb"),"description");
        rejectSigned("sha-uppercase",replaceLine("ota_sha256","ota_sha256="+ok.otaSha256.toUpperCase(Locale.ROOT)),"ota_sha256");
        rejectSigned("size-not-number",replaceLine("ota_size","ota_size=12x"),"ota_size");
        rejectSigned("size-mismatch",replaceLine("ota_size","ota_size="+(image.length+1)),"size");
        rejectSigned("size-too-large",replaceLine("ota_size","ota_size=99999999"),"ota_size");
        rejectSigned("version-leading-zero",replaceLine("software_version","software_version=0"+sw),"software_version");
        rejectSigned("require-negative",replaceLine("require_running","require_running=-1"),"require_running");
        rejectSigned("require-equals-target",replaceLine("require_running","require_running="+sw),"equals software_version");
        rejectSigned("backup-trailing-comma",replaceLine("allowed_backup","allowed_backup=123,"),"allowed_backup");
        rejectSigned("backup-zero",replaceLine("allowed_backup","allowed_backup=0"),"allowed_backup");
        rejectSigned("hash-of-other-file",replaceLine("ota_sha256","ota_sha256="+String.join("",Collections.nCopies(64,"0"))),"SHA-256 differs");

        // A correctly signed allowed_backup list is parsed into a set.
        byte[] backups=utf8(replaceLine("allowed_backup","allowed_backup=138,123"));
        FirmwareBundle b=FirmwareBundle.load(backups,sign(backups,privateKey),image,publicKey);
        if(!b.allowedBackup.equals(new TreeSet<>(Arrays.asList(123,138))) || b.requireRunning!=Integer.parseInt(req)) throw new AssertionError("allowed_backup parse");
        checks++; System.out.println("PASS accept allowed_backup=138,123 -> "+b.allowedBackup);

        System.out.println("BundleTest PASS "+ok.label+": "+checks+" offline checks; throwaway key only, no device interaction.");
    }
}
