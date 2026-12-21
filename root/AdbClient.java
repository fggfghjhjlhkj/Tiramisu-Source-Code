package tir.p008am.root;

import android.content.Context;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.CloseableKt;
import kotlin.p003io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AdbClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002/0B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0019J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0019J4\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00172\b\b\u0002\u0010 \u001a\u00020\u00172\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u0005J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0019H\u0002J0\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0019H\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, m72d2 = {"Ltir/am/root/AdbClient;", "", "<init>", "()V", "A_CNXN", "", "A_AUTH", "A_OPEN", "A_OKAY", "A_CLSE", "A_WRTE", "A_VERSION", "MAX_PAYLOAD", "CONNECT_TIMEOUT_MS", "IO_TIMEOUT_MS", "keyFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "pubFile", "ensureKey", "Ljava/security/KeyPair;", "pubKeyLine", "", "encodePub", "", "pair", "signToken", "token", "signTokenSha1", "shell", "cmd", "host", "port", "timeoutMs", "checksum", "data", "writePacket", "", "out", "Ljava/io/OutputStream;", "arg0", "arg1", "readPacket", "Ltir/am/root/AdbClient$Packet;", "input", "Ljava/io/DataInputStream;", "AuthException", "Packet", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbClient {
    public static final int $stable = 0;
    private static final int A_AUTH = 1096111176;
    private static final int A_CLSE = 1129075525;
    private static final int A_CNXN = 1129207886;
    private static final int A_OKAY = 1330331993;
    private static final int A_OPEN = 1330660686;
    private static final int A_VERSION = 16777217;
    private static final int A_WRTE = 1465013317;
    private static final int CONNECT_TIMEOUT_MS = 3000;
    public static final AdbClient INSTANCE = new AdbClient();
    private static final int IO_TIMEOUT_MS = 8000;
    private static final int MAX_PAYLOAD = 262144;

    private AdbClient() {
    }

    /* JADX INFO: compiled from: AdbClient.kt */
    @Metadata(m71d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÇ\u0001J\u0013\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\rH×\u0003J\t\u0010\u000e\u001a\u00020\u000fH×\u0001J\t\u0010\u0010\u001a\u00020\u0011H×\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m72d2 = {"Ltir/am/root/AdbClient$AuthException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "needKey", "", "<init>", "(Z)V", "getNeedKey", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final /* data */ class AuthException extends Exception {
        public static final int $stable = 0;
        private final boolean needKey;

        public static /* synthetic */ AuthException copy$default(AuthException authException, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = authException.needKey;
            }
            return authException.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNeedKey() {
            return this.needKey;
        }

        public final AuthException copy(boolean needKey) {
            return new AuthException(needKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuthException) && this.needKey == ((AuthException) other).needKey;
        }

        public int hashCode() {
            return Boolean.hashCode(this.needKey);
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "AuthException(needKey=" + this.needKey + ")";
        }

        public AuthException(boolean needKey) {
            this.needKey = needKey;
        }

        public final boolean getNeedKey() {
            return this.needKey;
        }
    }

    public final File keyFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "adbkey");
    }

    public final File pubFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "adbkey.pub");
    }

    public final KeyPair ensureKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File kf = keyFile(context);
        KeyPairGenerator kfGen = KeyPairGenerator.getInstance("RSA");
        kfGen.initialize(2048);
        KeyPair pair = kfGen.generateKeyPair();
        if (kf.exists()) {
            try {
                byte[] der = Base64.decode(StringsKt.trim((CharSequence) FilesKt.readText$default(kf, null, 1, null)).toString(), 0);
                PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(der));
                Intrinsics.checkNotNull(privateKeyGeneratePrivate, "null cannot be cast to non-null type java.security.interfaces.RSAPrivateCrtKey");
                RSAPrivateCrtKey priv = (RSAPrivateCrtKey) privateKeyGeneratePrivate;
                PublicKey pub = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(priv.getModulus(), priv.getPublicExponent()));
                pair = new KeyPair(pub, priv);
            } catch (Throwable th) {
            }
        }
        File filePubFile = pubFile(context);
        Intrinsics.checkNotNull(pair);
        String strEncodeToString = Base64.encodeToString(encodePub(pair), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        FilesKt.writeText$default(filePubFile, strEncodeToString, null, 2, null);
        String strEncodeToString2 = Base64.encodeToString(pair.getPrivate().getEncoded(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
        FilesKt.writeText$default(kf, strEncodeToString2, null, 2, null);
        Intrinsics.checkNotNull(pair);
        return pair;
    }

    public final String pubKeyLine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File f = pubFile(context);
        if (!f.exists()) {
            return null;
        }
        return StringsKt.trim((CharSequence) FilesKt.readText$default(f, null, 1, null)).toString() + " tiramisu\n";
    }

    private final byte[] encodePub(KeyPair pair) {
        PublicKey publicKey = pair.getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        RSAPublicKey pub = (RSAPublicKey) publicKey;
        BigInteger n = pub.getModulus();
        ByteBuffer bb = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN);
        bb.putInt(2048);
        BigInteger two32 = BigInteger.ONE.shiftLeft(32);
        int n0inv = n.negate().modInverse(two32).mod(two32).intValue();
        bb.putInt(n0inv);
        byte[] nBytes = n.toByteArray();
        byte[] nFixed = new byte[256];
        System.arraycopy(nBytes, nBytes.length > 256 ? nBytes.length - 256 : 0, nFixed, nBytes.length > 256 ? 0 : 256 - nBytes.length, nBytes.length > 256 ? 256 : nBytes.length);
        bb.put(nFixed);
        BigInteger rr = BigInteger.ONE.shiftLeft(4096).mod(n);
        byte[] rrBytes = rr.toByteArray();
        byte[] rrFixed = new byte[256];
        System.arraycopy(rrBytes, rrBytes.length > 256 ? rrBytes.length - 256 : 0, rrFixed, rrBytes.length <= 256 ? 256 - rrBytes.length : 0, rrBytes.length <= 256 ? rrBytes.length : 256);
        bb.put(rrFixed);
        bb.putInt(pub.getPublicExponent().intValue());
        byte[] bArrArray = bb.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public final byte[] signToken(Context context, byte[] token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        File kf = keyFile(context);
        if (!kf.exists()) {
            return null;
        }
        try {
            byte[] der = Base64.decode(StringsKt.trim((CharSequence) FilesKt.readText$default(kf, null, 1, null)).toString(), 0);
            PrivateKey priv = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(der));
            Signature sig = Signature.getInstance("SHA256withRSA");
            sig.initSign(priv);
            sig.update(token);
            return sig.sign();
        } catch (Throwable th) {
            return null;
        }
    }

    public final byte[] signTokenSha1(Context context, byte[] token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, "token");
        File kf = keyFile(context);
        if (!kf.exists()) {
            return null;
        }
        try {
            byte[] der = Base64.decode(StringsKt.trim((CharSequence) FilesKt.readText$default(kf, null, 1, null)).toString(), 0);
            PrivateKey priv = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(der));
            Signature sig = Signature.getInstance("SHA1withRSA");
            sig.initSign(priv);
            sig.update(token);
            return sig.sign();
        } catch (Throwable th) {
            return null;
        }
    }

    public final String shell(Context context, String cmd, String host, int port, int timeoutMs) throws IOException {
        int i;
        Socket sock;
        int arg0;
        int arg1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Intrinsics.checkNotNullParameter(host, "host");
        Socket socket = new Socket();
        try {
            Socket sock2 = socket;
            int i2 = 0;
            sock2.setTcpNoDelay(true);
            try {
                sock2.connect(new InetSocketAddress(host, port), 3000);
                sock2.setSoTimeout(timeoutMs);
                InputStream inputStream = sock2.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                DataInputStream input = new DataInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
                OutputStream outputStream = sock2.getOutputStream();
                Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                BufferedOutputStream out = outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, 8192);
                byte[] bytes = "host::\u0000".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                INSTANCE.writePacket(out, A_CNXN, A_VERSION, 262144, bytes);
                int remoteId = -1;
                StringBuilder response = new StringBuilder();
                boolean closed = false;
                while (!closed) {
                    Packet packet = INSTANCE.readPacket(input);
                    int cmdId = packet.getCmd();
                    int arg2 = packet.getArg0();
                    int arg3 = packet.getArg1();
                    byte[] data = packet.getData();
                    switch (cmdId) {
                        case A_AUTH /* 1096111176 */:
                            sock = sock2;
                            arg0 = i2;
                            switch (arg2) {
                                case 1:
                                    byte[] sig = INSTANCE.signToken(context, data);
                                    if (sig == null) {
                                        sig = INSTANCE.signTokenSha1(context, data);
                                    }
                                    if (sig != null) {
                                        INSTANCE.writePacket(out, A_AUTH, 2, 0, sig);
                                    } else {
                                        throw new AuthException(true);
                                    }
                                    break;
                                case 2:
                                    String line = INSTANCE.pubKeyLine(context);
                                    if (line == null) {
                                        throw new AuthException(true);
                                    }
                                    byte[] bytes2 = line.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                    INSTANCE.writePacket(out, A_AUTH, 3, 0, bytes2);
                                    break;
                                    break;
                                default:
                                    throw new AuthException(true);
                            }
                            sock2 = sock;
                            i2 = arg0;
                            break;
                        case A_CLSE /* 1129075525 */:
                            closed = true;
                            i = 1;
                            sock2 = sock2;
                            i2 = i2;
                            break;
                        case A_CNXN /* 1129207886 */:
                            sock = sock2;
                            arg0 = i2;
                            byte[] open = ("shell:" + cmd + "\u0000").getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(open, "getBytes(...)");
                            INSTANCE.writePacket(out, A_OPEN, 1, 0, open);
                            sock2 = sock;
                            i2 = arg0;
                            break;
                        case A_OKAY /* 1330331993 */:
                            sock = sock2;
                            arg0 = i2;
                            if (arg3 == 1) {
                                remoteId = arg2;
                                sock2 = sock;
                                i2 = arg0;
                            } else {
                                sock2 = sock;
                                i2 = arg0;
                            }
                            break;
                        case A_WRTE /* 1465013317 */:
                            if (arg3 != 1) {
                                sock = sock2;
                                arg1 = arg2;
                                if (remoteId != arg1) {
                                    arg0 = i2;
                                }
                                sock2 = sock;
                                i2 = arg0;
                            } else {
                                sock = sock2;
                                arg1 = arg2;
                            }
                            arg0 = i2;
                            response.append(new String(data, Charsets.UTF_8));
                            INSTANCE.writePacket(out, A_OKAY, 1, arg1, new byte[0]);
                            sock2 = sock;
                            i2 = arg0;
                            break;
                        default:
                            i = 1;
                            sock2 = sock2;
                            i2 = i2;
                            break;
                    }
                }
                String string = response.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                CloseableKt.closeFinally(socket, null);
                return string;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(socket, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final int checksum(byte[] data) {
        long sum = 0;
        for (byte b : data) {
            sum += (long) (b & UByte.MAX_VALUE);
        }
        return (int) (4294967295L & sum);
    }

    private final void writePacket(OutputStream out, int cmd, int arg0, int arg1, byte[] data) throws IOException {
        ByteBuffer header = ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN);
        header.putInt(cmd);
        header.putInt(arg0);
        header.putInt(arg1);
        header.putInt(data.length);
        header.putInt(checksum(data));
        header.putInt(~cmd);
        out.write(header.array());
        out.write(data);
        out.flush();
    }

    private final Packet readPacket(DataInputStream input) throws IOException {
        byte[] header = new byte[24];
        input.readFully(header);
        ByteBuffer bb = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);
        int cmd = bb.getInt();
        int arg0 = bb.getInt();
        int arg1 = bb.getInt();
        int len = bb.getInt();
        boolean z = false;
        if (len >= 0 && len < 262145) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(("bad adb packet length " + len).toString());
        }
        byte[] data = new byte[len];
        if (len > 0) {
            input.readFully(data);
        }
        return new Packet(cmd, arg0, arg1, data);
    }

    /* JADX INFO: compiled from: AdbClient.kt */
    @Metadata(m71d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m72d2 = {"Ltir/am/root/AdbClient$Packet;", "", "cmd", "", "arg0", "arg1", "data", "", "<init>", "(III[B)V", "getCmd", "()I", "getArg0", "getArg1", "getData", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    private static final /* data */ class Packet {
        private final int arg0;
        private final int arg1;
        private final int cmd;
        private final byte[] data;

        public static /* synthetic */ Packet copy$default(Packet packet, int i, int i2, int i3, byte[] bArr, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = packet.cmd;
            }
            if ((i4 & 2) != 0) {
                i2 = packet.arg0;
            }
            if ((i4 & 4) != 0) {
                i3 = packet.arg1;
            }
            if ((i4 & 8) != 0) {
                bArr = packet.data;
            }
            return packet.copy(i, i2, i3, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCmd() {
            return this.cmd;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getArg0() {
            return this.arg0;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getArg1() {
            return this.arg1;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        public final Packet copy(int cmd, int arg0, int arg1, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Packet(cmd, arg0, arg1, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Packet)) {
                return false;
            }
            Packet packet = (Packet) other;
            return this.cmd == packet.cmd && this.arg0 == packet.arg0 && this.arg1 == packet.arg1 && Intrinsics.areEqual(this.data, packet.data);
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.cmd) * 31) + Integer.hashCode(this.arg0)) * 31) + Integer.hashCode(this.arg1)) * 31) + Arrays.hashCode(this.data);
        }

        public String toString() {
            return "Packet(cmd=" + this.cmd + ", arg0=" + this.arg0 + ", arg1=" + this.arg1 + ", data=" + Arrays.toString(this.data) + ")";
        }

        public Packet(int cmd, int arg0, int arg1, byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.cmd = cmd;
            this.arg0 = arg0;
            this.arg1 = arg1;
            this.data = data;
        }

        public final int getArg0() {
            return this.arg0;
        }

        public final int getArg1() {
            return this.arg1;
        }

        public final int getCmd() {
            return this.cmd;
        }

        public final byte[] getData() {
            return this.data;
        }
    }
}
