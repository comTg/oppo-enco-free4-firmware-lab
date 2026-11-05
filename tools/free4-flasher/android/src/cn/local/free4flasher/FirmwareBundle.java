package cn.local.free4flasher;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.*;
import java.security.*;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;
import java.util.regex.Pattern;

/**
 * A firmware bundle signed on the build machine by tools/free4-flasher/make_bundle.py.
 * The signature is checked before the manifest is parsed; the OTA must then match the signed size and SHA-256.
 * This class replaces the per-version EXPECTED_SHA/EXPECTED_SIZE/running constants of the old single-version helpers.
 */
public final class FirmwareBundle {
    public static final String FORMAT="free4-bundle-1", PID="068C10";
    public static final String MANIFEST="manifest.txt", SIGNATURE="manifest.sig", FIRMWARE="firmware.ota.bin";
    public static final int MAX_MANIFEST=4096, MAX_SIGNATURE=256, MAX_FIRMWARE=16*1024*1024;
    /** Canonical order: a missing, extra, duplicated or reordered key is rejected. */
    static final String[] KEYS={"format","label","description","pid","ota_sha256","ota_size",
        "software_version","code_base_version","require_running","allowed_backup"};
    private static final Pattern LABEL=Pattern.compile("[A-Za-z0-9][A-Za-z0-9_-]{0,31}"),
        SHA=Pattern.compile("[0-9a-f]{64}"), NUMBER=Pattern.compile("[1-9][0-9]{0,4}"),
        VERSIONS=Pattern.compile("([1-9][0-9]{0,4}(,[1-9][0-9]{0,4})*)?");
    public final String label, description, otaSha256, manifestSha256;
    public final int otaSize, softwareVersion, codeBaseVersion, requireRunning;
    public final Set<Integer> allowedBackup;
    private final byte[] image;

    private FirmwareBundle(Map<String,String> m, byte[] image, String manifestSha256) {
        label=m.get("label"); description=m.get("description"); otaSha256=m.get("ota_sha256");
        otaSize=Integer.parseInt(m.get("ota_size")); softwareVersion=Integer.parseInt(m.get("software_version"));
        codeBaseVersion=Integer.parseInt(m.get("code_base_version")); requireRunning=Integer.parseInt(m.get("require_running"));
        Set<Integer> backup=new TreeSet<>();
        for(String v:m.get("allowed_backup").split(",")) if(!v.isEmpty()) backup.add(Integer.parseInt(v));
        allowedBackup=Collections.unmodifiableSet(backup);
        this.image=image; this.manifestSha256=manifestSha256;
    }
    public byte[] image() { return image.clone(); }

    public static PublicKey publicKey(byte[] der) throws GeneralSecurityException {
        return KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(der));
    }
    public static FirmwareBundle load(File dir, PublicKey key) throws Exception {
        return load(read(new File(dir,MANIFEST),MAX_MANIFEST), read(new File(dir,SIGNATURE),MAX_SIGNATURE),
            read(new File(dir,FIRMWARE),MAX_FIRMWARE), key);
    }
    public static FirmwareBundle load(byte[] manifest, byte[] signature, byte[] image, PublicKey key) throws Exception {
        if(manifest.length>MAX_MANIFEST || signature.length>MAX_SIGNATURE || image.length>MAX_FIRMWARE) throw new IOException("Bundle file too large");
        Signature verifier=Signature.getInstance("SHA256withECDSA");
        verifier.initVerify(key); verifier.update(manifest);
        boolean signed;
        try { signed=verifier.verify(signature); } catch(SignatureException malformed) { signed=false; }
        if(!signed) throw new IOException("Manifest signature invalid");
        Map<String,String> m=parse(manifest);
        FirmwareBundle b=new FirmwareBundle(m, image.clone(), hex(MessageDigest.getInstance("SHA-256").digest(manifest)));
        if(b.requireRunning==b.softwareVersion) throw new IOException("require_running equals software_version "+b.softwareVersion);
        if(image.length!=b.otaSize) throw new IOException("Firmware size "+image.length+" differs from manifest "+b.otaSize);
        if(!hex(MessageDigest.getInstance("SHA-256").digest(image)).equals(b.otaSha256)) throw new IOException("Firmware SHA-256 differs from manifest");
        return b;
    }
    static Map<String,String> parse(byte[] manifest) throws IOException {
        String text;
        try { text=StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(manifest)).toString(); }
        catch(CharacterCodingException e) { throw new IOException("Manifest is not UTF-8"); }
        if(!text.endsWith("\n") || text.indexOf('\r')>=0) throw new IOException("Manifest must be LF-terminated lines");
        String[] lines=text.substring(0,text.length()-1).split("\n",-1);
        if(lines.length!=KEYS.length) throw new IOException("Manifest needs exactly "+KEYS.length+" lines");
        Map<String,String> m=new LinkedHashMap<>();
        for(int i=0;i<KEYS.length;i++) {
            if(!lines[i].startsWith(KEYS[i]+"=")) throw new IOException("Manifest line "+(i+1)+" must be "+KEYS[i]);
            m.put(KEYS[i],lines[i].substring(KEYS[i].length()+1));
        }
        require(FORMAT.equals(m.get("format")),"format");
        require(LABEL.matcher(m.get("label")).matches(),"label");
        String d=m.get("description");
        require(!d.isEmpty() && d.length()<=200 && d.codePoints().noneMatch(Character::isISOControl),"description");
        require(PID.equals(m.get("pid")),"pid");
        require(SHA.matcher(m.get("ota_sha256")).matches(),"ota_sha256");
        require(m.get("ota_size").matches("[1-9][0-9]{0,7}") && Integer.parseInt(m.get("ota_size"))<=MAX_FIRMWARE,"ota_size");
        for(String k:new String[]{"software_version","code_base_version","require_running"}) require(NUMBER.matcher(m.get(k)).matches(),k);
        require(VERSIONS.matcher(m.get("allowed_backup")).matches(),"allowed_backup");
        return m;
    }
    private static void require(boolean ok,String key) throws IOException { if(!ok) throw new IOException("Manifest field invalid: "+key); }
    private static byte[] read(File f,int max) throws IOException {
        long n=f.length();
        if(!f.isFile()) throw new IOException("Missing "+f.getName());
        if(n>max) throw new IOException(f.getName()+" too large");
        byte[] b=new byte[(int)n];
        try(DataInputStream in=new DataInputStream(new FileInputStream(f))) { in.readFully(b); if(in.read()>=0) throw new IOException(f.getName()+" changed while reading"); }
        return b;
    }
    public static String hex(byte[] bytes) { StringBuilder b=new StringBuilder(); for(byte x:bytes) b.append(String.format("%02x",x&255)); return b.toString(); }
}
