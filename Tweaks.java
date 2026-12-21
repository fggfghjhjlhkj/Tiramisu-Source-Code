package tir.p008am;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.ByteStreamsKt;
import kotlin.p003io.CloseableKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.DebugKt;
import tir.p008am.root.AdbBin;
import tir.p008am.root.Headset;
import tir.p008am.root.Q2Root;

/* JADX INFO: compiled from: Tweaks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010J$\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\rH\u0002J\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rJ\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001a2\u0006\u0010\u001b\u001a\u00020\rR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, m72d2 = {"Ltir/am/Tweaks;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "ensureScripts", "", "enabled", "", "id", "", "set", "tweak", "Ltir/am/Tweak;", DebugKt.DEBUG_PROPERTY_VALUE_ON, "applyEnabled", "run", "appContext", "getAppContext", "()Landroid/content/Context;", "setAppContext", "(Landroid/content/Context;)V", "rootShell", "Lkotlin/Pair;", "cmd", "runAsRoot", "runAsRootOutput", "runAsRootChecked", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class Tweaks {
    private static volatile Context appContext;
    public static final Tweaks INSTANCE = new Tweaks();
    public static final int $stable = 8;

    private Tweaks() {
    }

    public final SharedPreferences prefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("tiramisu_tweaks", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void ensureScripts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (String name : CollectionsKt.listOf((Object[]) new String[]{"nometa.sh", "rainbow.sh"})) {
            try {
                File out = new File(context.getFilesDir(), name);
                InputStream inputStreamOpen = context.getAssets().open("scripts/" + name);
                try {
                    InputStream input = inputStreamOpen;
                    FileOutputStream fileOutputStream = new FileOutputStream(out);
                    try {
                        FileOutputStream output = fileOutputStream;
                        Intrinsics.checkNotNull(input);
                        ByteStreamsKt.copyTo$default(input, output, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        long fresh = out.length();
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        out.setExecutable(true, false);
                        if (fresh == 0) {
                            out.delete();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    public final boolean enabled(SharedPreferences prefs, String id) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, "boot_anim_mount")) {
            Context it = appContext;
            if (it != null) {
                return TiramisuSettings.INSTANCE.load(it).getBootAnimMount();
            }
            return true;
        }
        return prefs.getBoolean(id, false);
    }

    public final boolean set(Context context, Tweak tweak, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tweak, "tweak");
        if (Intrinsics.areEqual(tweak.getId(), "boot_anim_mount")) {
            TiramisuSettings s = TiramisuSettings.INSTANCE.load(context);
            s.copy((767 & 1) != 0 ? s.rootOnBoot : false, (767 & 2) != 0 ? s.autoOpenManager : false, (767 & 4) != 0 ? s.keepScreenOn : false, (767 & 8) != 0 ? s.crashStalls : 0, (767 & 16) != 0 ? s.frida : false, (767 & 32) != 0 ? s.theme : null, (767 & 64) != 0 ? s.autoCheckUpdates : false, (767 & 128) != 0 ? s.bootAnim : null, (767 & 256) != 0 ? s.bootAnimMount : on, (767 & 512) != 0 ? s.exploitChoice : null).save(context);
            prefs(context).edit().putBoolean(tweak.getId(), on).apply();
            return true;
        }
        String cmd = on ? tweak.getOnCmd() : tweak.getOffCmd();
        boolean ok = runAsRoot(cmd);
        if (ok) {
            prefs(context).edit().putBoolean(tweak.getId(), on).apply();
        }
        return ok;
    }

    public final void applyEnabled() {
        final Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        new Thread(new Runnable() { // from class: tir.am.Tweaks$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Tweaks.applyEnabled$lambda$4(ctx);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyEnabled$lambda$4(Context $ctx) {
        Tweaks $this$applyEnabled_u24lambda_u244_u24lambda_u243 = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            $this$applyEnabled_u24lambda_u244_u24lambda_u243.ensureScripts($ctx);
            for (Tweak tweak : TweaksKt.getTWEAKS()) {
                if ((tweak.getOnCmd().length() > 0) && $this$applyEnabled_u24lambda_u244_u24lambda_u243.enabled($this$applyEnabled_u24lambda_u244_u24lambda_u243.prefs($ctx), tweak.getId())) {
                    $this$applyEnabled_u24lambda_u244_u24lambda_u243.runAsRoot(tweak.getOnCmd());
                }
            }
            Result.m6775constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean run(Context context, Tweak tweak) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tweak, "tweak");
        return runAsRoot(tweak.getActionCmd());
    }

    public final Context getAppContext() {
        return appContext;
    }

    public final void setAppContext(Context context) {
        appContext = context;
    }

    private final Pair<Boolean, String> rootShell(Context context, String cmd) {
        Object objM6775constructorimpl;
        String direct;
        try {
            Result.Companion companion = Result.INSTANCE;
            Tweaks tweaks = this;
            objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        String serial = (String) objM6775constructorimpl;
        if (serial != null) {
            byte[] bytes = cmd.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String b64 = Base64.encodeToString(bytes, 2);
            AdbBin.Res r = AdbBin.INSTANCE.shell(context, serial, "echo " + b64 + " | base64 -d > /data/local/tmp/.tcmd; su -c 'sh /data/local/tmp/.tcmd'", 30);
            if (r.getCode() == 0) {
                return TuplesKt.m79to(true, r.getOut());
            }
        }
        Headset headsetDetect = Headset.INSTANCE.detect();
        return (!(headsetDetect != null && headsetDetect.getQ2Engine()) || (direct = Q2Root.exec$default(Q2Root.INSTANCE, cmd, 0, 2, null)) == null) ? TuplesKt.m79to(false, "") : TuplesKt.m79to(true, direct);
    }

    public final boolean runAsRoot(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Context ctx = appContext;
        if (ctx == null) {
            return false;
        }
        RootState.INSTANCE.setRooted(false);
        try {
            boolean ok = rootShell(ctx, cmd).component1().booleanValue();
            RootState.INSTANCE.setRooted(ok);
            return ok;
        } catch (Throwable th) {
            RootState.INSTANCE.setRooted(false);
            return false;
        }
    }

    public final String runAsRootOutput(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Pair<Boolean, String> pairRunAsRootChecked = runAsRootChecked(cmd);
        boolean ok = pairRunAsRootChecked.component1().booleanValue();
        String out = pairRunAsRootChecked.component2();
        return ok ? out : "";
    }

    public final Pair<Boolean, String> runAsRootChecked(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Context ctx = appContext;
        if (ctx == null) {
            return TuplesKt.m79to(false, "");
        }
        RootState.INSTANCE.setRooted(false);
        try {
            Pair<Boolean, String> pairRootShell = rootShell(ctx, cmd);
            boolean ok = pairRootShell.component1().booleanValue();
            String out = pairRootShell.component2();
            RootState.INSTANCE.setRooted(ok);
            return TuplesKt.m79to(Boolean.valueOf(ok), out);
        } catch (Throwable th) {
            RootState.INSTANCE.setRooted(false);
            return TuplesKt.m79to(false, "");
        }
    }
}
