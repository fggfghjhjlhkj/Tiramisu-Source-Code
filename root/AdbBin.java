package tir.p008am.root;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.compose.material3.MenuKt;
import coil.disk.DiskLruCache;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p003io.CloseableKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AdbBin.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\nJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J/\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016J\u001e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010 \u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0016J\u001e\u0010\"\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016J&\u0010\"\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016J(\u0010 \u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\u0005J\u0012\u0010'\u001a\u0004\u0018\u00010\u00162\b\u0010(\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, m72d2 = {"Ltir/am/root/AdbBin;", "", "<init>", "()V", "SERVER_PORT", "", "cachedBin", "Ljava/io/File;", "home", "ctx", "Landroid/content/Context;", "bin", "context", "present", "", "findLibBin", "extractLib", "run", "Ltir/am/root/AdbBin$Res;", "timeoutSec", "args", "", "", "(Landroid/content/Context;I[Ljava/lang/String;)Ltir/am/root/AdbBin$Res;", "startServer", "killServer", "devices", "connect", "hostPort", "pair", "code", "mdnsServices", "shell", "command", "push", "local", "remote", "serial", "cmd", "firstSerial", "devicesOut", "Res", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbBin {
    public static final int SERVER_PORT = 5038;
    private static File cachedBin;
    public static final AdbBin INSTANCE = new AdbBin();
    public static final int $stable = 8;

    private AdbBin() {
    }

    private final File home(Context ctx) {
        File $this$home_u24lambda_u240 = new File(ctx.getFilesDir(), "adbhome");
        $this$home_u24lambda_u240.mkdirs();
        return $this$home_u24lambda_u240;
    }

    public final File bin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File it = cachedBin;
        if (it != null) {
            return it;
        }
        Context c = context.getApplicationContext();
        Intrinsics.checkNotNull(c);
        File b = findLibBin(c);
        cachedBin = b;
        return b;
    }

    public final boolean present(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileBin = bin(context);
        return fileBin != null && fileBin.isFile();
    }

    private final File findLibBin(Context ctx) {
        ApplicationInfo ai = ctx.getApplicationInfo();
        Intrinsics.checkNotNullExpressionValue(ai, "getApplicationInfo(...)");
        ArrayList candidates = new ArrayList();
        if (ai.nativeLibraryDir != null) {
            candidates.add(new File(ai.nativeLibraryDir, "libadb.so"));
        }
        String it = ai.sourceDir;
        File pkgDir = it != null ? new File(it).getParentFile() : null;
        if (pkgDir != null) {
            candidates.add(new File(pkgDir, "lib/arm64/libadb.so"));
            candidates.add(new File(pkgDir, "lib/arm64-v8a/libadb.so"));
            candidates.add(new File(pkgDir, "lib/libadb.so"));
        }
        File firstFile = null;
        Iterator it2 = candidates.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            File f = (File) next;
            if (f.isFile()) {
                if (f.canExecute()) {
                    return f;
                }
                if (firstFile == null) {
                    firstFile = f;
                }
            }
        }
        if (firstFile != null) {
            File it3 = firstFile;
            File fileExtractLib = INSTANCE.extractLib(ctx);
            if (fileExtractLib != null) {
                it3 = fileExtractLib;
            }
            if (it3 != null) {
                return it3;
            }
        }
        return extractLib(ctx);
    }

    private final File extractLib(Context ctx) {
        try {
            File apk = new File(ctx.getApplicationInfo().sourceDir);
            if (!apk.isFile()) {
                return null;
            }
            File out = new File(ctx.getCacheDir(), "libadb.so");
            ZipFile zipFile = new ZipFile(apk);
            try {
                ZipFile z = zipFile;
                ZipEntry e = z.getEntry("lib/arm64-v8a/libadb.so");
                if (e == null) {
                    CloseableKt.closeFinally(zipFile, null);
                    return null;
                }
                InputStream inputStream = z.getInputStream(e);
                try {
                    InputStream input = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(out);
                    try {
                        FileOutputStream fo = fileOutputStream;
                        byte[] b = new byte[65536];
                        while (true) {
                            int n = input.read(b);
                            if (n <= 0) {
                                break;
                            }
                            fo.write(b, 0, n);
                            try {
                                throw th;
                            } catch (Throwable th) {
                                CloseableKt.closeFinally(inputStream, th);
                                throw th;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, null);
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipFile, null);
                        out.setExecutable(true, false);
                        if (out.isFile()) {
                            return out;
                        }
                        return null;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(zipFile, th5);
                    throw th6;
                }
            }
            return null;
        } catch (Throwable th7) {
            return null;
        }
    }

    /* JADX INFO: compiled from: AdbBin.kt */
    @Metadata(m71d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0014\u001a\u00020\u0003H×\u0001J\t\u0010\u0015\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m72d2 = {"Ltir/am/root/AdbBin$Res;", "", "code", "", "out", "", "<init>", "(ILjava/lang/String;)V", "getCode", "()I", "getOut", "()Ljava/lang/String;", "ok", "", "oneLine", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final /* data */ class Res {
        public static final int $stable = 0;
        private final int code;
        private final String out;

        public static /* synthetic */ Res copy$default(Res res, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = res.code;
            }
            if ((i2 & 2) != 0) {
                str = res.out;
            }
            return res.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOut() {
            return this.out;
        }

        public final Res copy(int code, String out) {
            Intrinsics.checkNotNullParameter(out, "out");
            return new Res(code, out);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Res)) {
                return false;
            }
            Res res = (Res) other;
            return this.code == res.code && Intrinsics.areEqual(this.out, res.out);
        }

        public int hashCode() {
            return (Integer.hashCode(this.code) * 31) + this.out.hashCode();
        }

        public String toString() {
            return "Res(code=" + this.code + ", out=" + this.out + ")";
        }

        public Res(int code, String out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.code = code;
            this.out = out;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getOut() {
            return this.out;
        }

        /* JADX INFO: renamed from: ok */
        public final boolean m126ok() {
            return this.code == 0;
        }

        public final String oneLine() {
            return StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(this.out, '\r', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null)).toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Process] */
    public final Res run(Context ctx, int timeoutSec, String... args) {
        Res res;
        String out;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(args, "args");
        Context c = ctx.getApplicationContext();
        Intrinsics.checkNotNull(c);
        File bin = bin(c);
        if (bin == null) {
            return new Res(-1, "libadb.so not found");
        }
        ArrayList $this$run_u24lambda_u247 = new ArrayList();
        $this$run_u24lambda_u247.add(bin.getAbsolutePath());
        $this$run_u24lambda_u247.add("-P");
        $this$run_u24lambda_u247.add("5038");
        CollectionsKt.addAll($this$run_u24lambda_u247, args);
        final Ref.ObjectRef p = new Ref.ObjectRef();
        try {
            ProcessBuilder pb = new ProcessBuilder($this$run_u24lambda_u247);
            pb.directory(c.getFilesDir());
            pb.redirectErrorStream(true);
            Map<String, String> mapEnvironment = pb.environment();
            Intrinsics.checkNotNull(mapEnvironment);
            mapEnvironment.put("HOME", home(c).getAbsolutePath());
            mapEnvironment.put("TMPDIR", c.getCacheDir().getAbsolutePath());
            mapEnvironment.put("ADB_MDNS", DiskLruCache.VERSION);
            mapEnvironment.put("PATH", "/system/bin:/system/xbin:/vendor/bin");
            p.element = pb.start();
            try {
                ((Process) p.element).getOutputStream().close();
            } catch (Throwable th) {
            }
            final ByteArrayOutputStream buf = new ByteArrayOutputStream();
            Thread reader = new Thread(new Runnable() { // from class: tir.am.root.AdbBin$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AdbBin.run$lambda$10(p, buf);
                }
            });
            reader.setDaemon(true);
            reader.start();
            try {
                boolean done = ((Process) p.element).waitFor(timeoutSec, TimeUnit.SECONDS);
                if (!done) {
                    ((Process) p.element).destroyForcibly();
                }
                reader.join(1500L);
                synchronized (buf) {
                    out = buf.toString("UTF-8");
                }
                int iExitValue = done ? ((Process) p.element).exitValue() : -9;
                Intrinsics.checkNotNull(out);
                res = new Res(iExitValue, out);
                Process it = (Process) p.element;
                if (it != null && it.isAlive()) {
                    it.destroyForcibly();
                }
            } catch (Throwable th2) {
                t = th2;
                try {
                    res = new Res(-1, t.toString());
                } finally {
                    Process it2 = (Process) p.element;
                    if (it2 != null && it2.isAlive()) {
                        it2.destroyForcibly();
                    }
                }
            }
        } catch (Throwable th3) {
            t = th3;
        }
        return res;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$lambda$10(Ref.ObjectRef $p, ByteArrayOutputStream $buf) {
        byte[] b = new byte[8192];
        try {
            T t = $p.element;
            Intrinsics.checkNotNull(t);
            InputStream inputStream = ((Process) t).getInputStream();
            try {
                InputStream input = inputStream;
                while (true) {
                    int n = input.read(b);
                    if (n <= 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStream, null);
                        return;
                    } else {
                        synchronized ($buf) {
                            int room = 1048576 - $buf.size();
                            if (room > 0) {
                                $buf.write(b, 0, Math.min(n, room));
                            }
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
        }
    }

    public final Res startServer(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return run(ctx, 60, "start-server");
    }

    public final Res killServer(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return run(ctx, 15, "kill-server");
    }

    public final Res devices(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return run(ctx, 25, "devices");
    }

    public final Res connect(Context ctx, String hostPort) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(hostPort, "hostPort");
        return run(ctx, 30, "connect", hostPort);
    }

    public final Res pair(Context ctx, String hostPort, String code) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(hostPort, "hostPort");
        Intrinsics.checkNotNullParameter(code, "code");
        return run(ctx, 70, "pair", hostPort, code);
    }

    public final Res mdnsServices(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return run(ctx, 6, "mdns", "services");
    }

    public final Res shell(Context ctx, String command) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(command, "command");
        return run(ctx, 30, "shell", command);
    }

    public final Res push(Context ctx, String local, String remote) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        return run(ctx, MenuKt.InTransitionDuration, "push", local, remote);
    }

    public final Res push(Context ctx, String serial, String local, String remote) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        return run(ctx, MenuKt.InTransitionDuration, "-s", serial, "push", local, remote);
    }

    public static /* synthetic */ Res shell$default(AdbBin adbBin, Context context, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 60;
        }
        return adbBin.shell(context, str, str2, i);
    }

    public final Res shell(Context ctx, String serial, String cmd, int timeoutSec) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        return run(ctx, timeoutSec, "-s", serial, "shell", cmd);
    }

    public final String firstSerial(String devicesOut) {
        if (devicesOut == null) {
            return null;
        }
        for (String raw : StringsKt.split$default((CharSequence) devicesOut, new String[]{"\n"}, false, 0, 6, (Object) null)) {
            String line = StringsKt.trim((CharSequence) raw).toString();
            if (!(line.length() == 0) && !StringsKt.startsWith$default(line, "List of devices", false, 2, (Object) null) && !StringsKt.startsWith$default(line, "*", false, 2, (Object) null) && !StringsKt.startsWith$default(line, "adb server", false, 2, (Object) null)) {
                List<String> listSplit = new Regex("\\s+").split(line, 0);
                if (listSplit.size() >= 2 && Intrinsics.areEqual(listSplit.get(1), "device")) {
                    return listSplit.get(0);
                }
            }
        }
        return null;
    }
}
