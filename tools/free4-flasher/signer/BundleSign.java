import cn.local.free4flasher.FirmwareBundle;
import java.nio.file.*;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.*;
import java.security.spec.*;

/**
 * Mac-side key and signature tool for firmware bundles. Compiled together with the App's FirmwareBundle,
 * so verify-bundle runs exactly the checks the phone runs. Never touches ADB or Bluetooth.
 *   keygen <private.pk8> <public.der>
 *   sign <private.pk8> <manifest.txt> <manifest.sig>
 *   verify-bundle <public.der> <bundle-dir>
 */
public final class BundleSign {
    public static void main(String[] a) {
        try {
            if(a.length==3 && a[0].equals("keygen")) keygen(Paths.get(a[1]),Paths.get(a[2]));
            else if(a.length==4 && a[0].equals("sign")) sign(Paths.get(a[1]),Paths.get(a[2]),Paths.get(a[3]));
            else if(a.length==3 && a[0].equals("verify-bundle")) verify(Paths.get(a[1]),Paths.get(a[2]));
            else { System.err.println("usage: keygen <private.pk8> <public.der> | sign <private.pk8> <manifest> <sig> | verify-bundle <public.der> <dir>"); System.exit(2); }
        } catch(Exception e) { System.err.println("REJECTED: "+e.getMessage()); System.exit(1); }
    }
    static void keygen(Path privatePath,Path publicPath) throws Exception {
        if(Files.exists(privatePath) || Files.exists(publicPath)) throw new IllegalStateException("Refusing to overwrite an existing key");
        KeyPairGenerator g=KeyPairGenerator.getInstance("EC"); g.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair pair=g.generateKeyPair();
        Files.createFile(privatePath,PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        Files.write(privatePath,pair.getPrivate().getEncoded());
        Files.write(publicPath,pair.getPublic().getEncoded(),StandardOpenOption.CREATE_NEW);
        System.out.println("public_key_sha256="+FirmwareBundle.hex(MessageDigest.getInstance("SHA-256").digest(pair.getPublic().getEncoded())));
    }
    static void sign(Path privatePath,Path manifest,Path out) throws Exception {
        PrivateKey key=KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Files.readAllBytes(privatePath)));
        Signature s=Signature.getInstance("SHA256withECDSA"); s.initSign(key); s.update(Files.readAllBytes(manifest));
        Files.write(out,s.sign(),StandardOpenOption.CREATE_NEW);
    }
    static void verify(Path publicPath,Path dir) throws Exception {
        FirmwareBundle b=FirmwareBundle.load(dir.toFile(),FirmwareBundle.publicKey(Files.readAllBytes(publicPath)));
        System.out.println("VERIFIED label="+b.label+" software_version="+b.softwareVersion+" require_running="+b.requireRunning
            +" allowed_backup="+b.allowedBackup+" ota_sha256="+b.otaSha256+" manifest_sha256="+b.manifestSha256);
    }
}
