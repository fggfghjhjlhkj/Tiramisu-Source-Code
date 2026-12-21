package tir.p008am.root;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.app.NotificationCompat;
import coil.disk.DiskLruCache;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.ByteStreamsKt;
import kotlin.p003io.CloseableKt;
import kotlin.p003io.FilesKt;
import kotlin.p003io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import tir.p008am.RootState;
import tir.p008am.TiramisuSettings;
import tir.p008am.Tweaks;
import tir.p008am.p009ui.LogLine;

/* JADX INFO: compiled from: Runner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 p2\u00020\u0001:\u0002opB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0014J\b\u0010O\u001a\u00020\u0014H\u0002J\b\u0010P\u001a\u0004\u0018\u00010\u0014J\u0006\u0010Q\u001a\u00020\rJ\u000e\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020TJ\u0018\u0010U\u001a\u00020\r2\u0006\u0010S\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0014H\u0002J\u000e\u0010W\u001a\u0002032\u0006\u0010S\u001a\u00020TJ\u0012\u0010Y\u001a\u00020\r2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010TJ\u0006\u0010Z\u001a\u00020\rJ\u001a\u0010[\u001a\u0002032\u0006\u0010S\u001a\u00020T2\b\b\u0002\u0010\\\u001a\u00020\rH\u0007J\u0010\u0010]\u001a\u00020\r2\u0006\u0010S\u001a\u00020TH\u0002J\u0018\u0010^\u001a\u0002032\u0006\u0010S\u001a\u00020T2\u0006\u0010\\\u001a\u00020\rH\u0002J\b\u0010_\u001a\u00020\rH\u0002J(\u0010`\u001a\u0002032\u0006\u0010S\u001a\u00020T2\u0006\u0010V\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u0014H\u0002J(\u0010c\u001a\u0002032\u0006\u0010S\u001a\u00020T2\u0006\u0010V\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\u00142\u0006\u0010d\u001a\u00020JH\u0002J\u0018\u0010e\u001a\u0002032\u0006\u0010S\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0014H\u0002J*\u0010f\u001a\u0002032\u0006\u0010g\u001a\u00020h2\u0006\u0010O\u001a\u00020\u00142\u0006\u0010d\u001a\u00020J2\b\b\u0002\u0010i\u001a\u00020\rH\u0002J\u0006\u0010j\u001a\u000203J\u000e\u0010k\u001a\u00020\r2\u0006\u0010S\u001a\u00020TJ\u0006\u0010l\u001a\u00020\rJ\u0006\u0010m\u001a\u00020\rJ\u0006\u0010n\u001a\u000203R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R/\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\f\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R/\u0010#\u001a\u0004\u0018\u00010\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00106\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019R\u001d\u00109\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b;\u0010<R\u0013\u0010?\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b@\u0010\u0017R\u0011\u0010A\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bB\u0010\u0017R\u0014\u0010C\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0010R\u0014\u0010E\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0017R\u0014\u0010G\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0017R\u0011\u0010I\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010M\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bN\u0010\u0010R\u000e\u0010X\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006q"}, m72d2 = {"Ltir/am/root/Runner;", "", "<init>", "()V", "<set-?>", "Ltir/am/root/Runner$Phase;", "phase", "getPhase", "()Ltir/am/root/Runner$Phase;", "setPhase", "(Ltir/am/root/Runner$Phase;)V", "phase$delegate", "Landroidx/compose/runtime/MutableState;", "", "rooted", "getRooted", "()Z", "setRooted", "(Z)V", "rooted$delegate", "", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "()Ljava/lang/String;", "setProgress", "(Ljava/lang/String;)V", "progress$delegate", "detail", "getDetail", "setDetail", "detail$delegate", "error", "getError", "setError", "error$delegate", "needForce", "getNeedForce", "setNeedForce", "needForce$delegate", "logs", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Ltir/am/ui/LogLine;", "getLogs", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "proc", "Ljava/lang/Process;", "launching", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stamp", "Ljava/text/SimpleDateFormat;", "log", "", "tag", "message", "libDir", "getLibDir", "setLibDir", "headset", "Ltir/am/root/Headset;", "getHeadset", "()Ltir/am/root/Headset;", "headset$delegate", "Lkotlin/Lazy;", "headsetLabel", "getHeadsetLabel", "exploitName", "getExploitName", "q2", "getQ2", "engineLib", "getEngineLib", "engineRemote", "getEngineRemote", "bin", "Ljava/io/File;", "getBin", "()Ljava/io/File;", "available", "getAvailable", "bootId", "preflight", "suAlive", "suAliveViaAdb", "context", "Landroid/content/Context;", "runEngineRunning", "serial", "launchRootCheck", "probing", "checkRootStatus", "verifyRoot", "start", "force", "stageAssets", "startInner", "runSuStageViaQ2Channel", "pushAsset", "asset", "remote", "runFuguExploit", "marker", "stageBootAnimationFiles", "finish", "code", "", "adbVerified", "cancel", "ensureStaged", "markerLive", "moduleLoaded", "reset", "Phase", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class Runner {
    private String libDir;
    private volatile Process proc;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Runner instance = new Runner();

    /* JADX INFO: renamed from: phase$delegate, reason: from kotlin metadata */
    private final MutableState phase = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Phase.IDLE, null, 2, null);

    /* JADX INFO: renamed from: rooted$delegate, reason: from kotlin metadata */
    private final MutableState rooted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: progress$delegate, reason: from kotlin metadata */
    private final MutableState progress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: detail$delegate, reason: from kotlin metadata */
    private final MutableState detail = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: needForce$delegate, reason: from kotlin metadata */
    private final MutableState needForce = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private final SnapshotStateList<LogLine> logs = SnapshotStateKt.mutableStateListOf();
    private final AtomicBoolean launching = new AtomicBoolean(false);
    private final SimpleDateFormat stamp = new SimpleDateFormat("HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: headset$delegate, reason: from kotlin metadata */
    private final Lazy headset = LazyKt.lazy(new Function0() { // from class: tir.am.root.Runner$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Runner.headset_delegate$lambda$0();
        }
    });
    private final AtomicBoolean probing = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Runner.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Headset.values().length];
            try {
                iArr[Headset.QUEST2.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Headset.QUESTPRO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: Runner.kt */
    @Metadata(m71d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m72d2 = {"Ltir/am/root/Runner$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", DebugCoroutineInfoImplKt.RUNNING, "DONE", "FAILED", "CANCELLED", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public enum Phase {
        IDLE,
        RUNNING,
        DONE,
        FAILED,
        CANCELLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    public final Phase getPhase() {
        State $this$getValue$iv = this.phase;
        return (Phase) $this$getValue$iv.getValue();
    }

    public final void setPhase(Phase phase) {
        Intrinsics.checkNotNullParameter(phase, "<set-?>");
        MutableState $this$setValue$iv = this.phase;
        $this$setValue$iv.setValue(phase);
    }

    public final boolean getRooted() {
        State $this$getValue$iv = this.rooted;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setRooted(boolean z) {
        MutableState $this$setValue$iv = this.rooted;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final String getProgress() {
        State $this$getValue$iv = this.progress;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setProgress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.progress;
        $this$setValue$iv.setValue(str);
    }

    public final String getDetail() {
        State $this$getValue$iv = this.detail;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setDetail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = this.detail;
        $this$setValue$iv.setValue(str);
    }

    public final String getError() {
        State $this$getValue$iv = this.error;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setError(String str) {
        MutableState $this$setValue$iv = this.error;
        $this$setValue$iv.setValue(str);
    }

    public final String getNeedForce() {
        State $this$getValue$iv = this.needForce;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setNeedForce(String str) {
        MutableState $this$setValue$iv = this.needForce;
        $this$setValue$iv.setValue(str);
    }

    public final SnapshotStateList<LogLine> getLogs() {
        return this.logs;
    }

    public final void log(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        SnapshotStateList<LogLine> snapshotStateList = this.logs;
        String str = this.stamp.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        snapshotStateList.add(new LogLine(str, tag, message));
    }

    public final String getLibDir() {
        return this.libDir;
    }

    public final void setLibDir(String str) {
        this.libDir = str;
    }

    private final Headset getHeadset() {
        return (Headset) this.headset.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headset headset_delegate$lambda$0() {
        return Headset.INSTANCE.detect();
    }

    public final String getHeadsetLabel() {
        Headset headset = getHeadset();
        if (headset != null) {
            return headset.getLabel();
        }
        return null;
    }

    public final String getExploitName() {
        Headset headset = getHeadset();
        switch (headset == null ? -1 : WhenMappings.$EnumSwitchMapping$0[headset.ordinal()]) {
            case 1:
            case 2:
                return "tiramisu-q2 / tiramisu-qpro";
            default:
                return "tiramisu";
        }
    }

    private final boolean getQ2() {
        Headset headset = getHeadset();
        if (headset != null && headset.getQ2Engine()) {
            return true;
        }
        String property = System.getProperty("os.version");
        return property != null && StringsKt.startsWith$default(property, "4.19.", false, 2, (Object) null);
    }

    private final String getEngineLib() {
        return getQ2() ? "libtiramisu-q2.so" : "libtiramisu.so";
    }

    private final String getEngineRemote() {
        return getQ2() ? "tiramisu-q2" : "tiramisu";
    }

    public final File getBin() {
        String it = this.libDir;
        File bundled = it != null ? new File(it, getEngineLib()) : null;
        if (bundled != null && bundled.exists() && bundled.canExecute()) {
            return bundled;
        }
        return new File("/data/local/tmp/" + getEngineRemote());
    }

    public final boolean getAvailable() {
        return getBin().exists() && getBin().canExecute();
    }

    private final String bootId() {
        Object objM6775constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Runner runner = this;
            objM6775constructorimpl = Result.m6775constructorimpl(StringsKt.trim((CharSequence) FilesKt.readText$default(new File("/proc/sys/kernel/random/boot_id"), null, 1, null)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = "";
        }
        return (String) objM6775constructorimpl;
    }

    public final String preflight() {
        String kernel = System.getProperty("os.version");
        if (kernel == null) {
            kernel = "";
        }
        if (getHeadset() == null) {
            return "unsupported device '" + Build.DEVICE + "'";
        }
        if (getQ2()) {
            if (StringsKt.startsWith$default(kernel, "4.19.", false, 2, (Object) null)) {
                return null;
            }
            return "the q2 engine targets the 4.19 kernel tree (found '" + kernel + "')";
        }
        if (StringsKt.startsWith$default(kernel, "5.10.", false, 2, (Object) null)) {
            return null;
        }
        return "unexpected kernel '" + kernel + "' - profiles are built for 5.10";
    }

    public final boolean suAlive() {
        boolean found = false;
        try {
            for (String su : CollectionsKt.listOf((Object[]) new String[]{"su", "/data/local/tmp/su"})) {
                Process p = new ProcessBuilder("/system/bin/sh", "-c", su + " -c id").start();
                InputStream inputStream = p.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                String out = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                p.waitFor();
                p.destroy();
                if (StringsKt.contains$default((CharSequence) out, (CharSequence) "uid=0", false, 2, (Object) null)) {
                    found = true;
                    break;
                }
            }
            return found;
        } catch (Exception e) {
            return false;
        }
    }

    public final boolean suAliveViaAdb(Context context) {
        Object objM6775constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean found = false;
        try {
            try {
                Result.Companion companion = Result.INSTANCE;
                Runner runner = this;
                objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                objM6775constructorimpl = null;
            }
            String serial = (String) objM6775constructorimpl;
            if (serial == null) {
                return false;
            }
            for (String su : CollectionsKt.listOf((Object[]) new String[]{"su", "/data/local/tmp/su"})) {
                AdbBin.Res r = AdbBin.INSTANCE.shell(context, serial, su + " -c id", 20);
                if (StringsKt.contains$default((CharSequence) r.getOut(), (CharSequence) "uid=0", false, 2, (Object) null)) {
                    found = true;
                    break;
                }
            }
            return found;
        } catch (Exception e) {
            return false;
        }
    }

    private final boolean runEngineRunning(Context context, String serial) {
        Object objM6775constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Runner runner = this;
            AdbBin.Res r = AdbBin.INSTANCE.shell(context, serial, "pgrep -c tiramisu", 10);
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) r.getOut()).toString());
            objM6775constructorimpl = Result.m6775constructorimpl(Boolean.valueOf((intOrNull != null ? intOrNull.intValue() : 0) > 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = true;
        }
        return ((Boolean) objM6775constructorimpl).booleanValue();
    }

    public final void launchRootCheck(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        checkRootStatus(context);
    }

    public static /* synthetic */ boolean checkRootStatus$default(Runner runner, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return runner.checkRootStatus(context);
    }

    public final boolean checkRootStatus(final Context context) {
        if (getPhase() == Phase.RUNNING || !this.probing.compareAndSet(false, true)) {
            return getRooted();
        }
        new Thread(new Runnable() { // from class: tir.am.root.Runner$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Runner.checkRootStatus$lambda$6(this.f$0, context);
            }
        }).start();
        return getRooted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    public static final void checkRootStatus$lambda$6(Runner this$0, Context $context) {
        boolean ok;
        try {
            if (this$0.verifyRoot()) {
                ok = true;
            } else {
                if ($context != null ? this$0.suAliveViaAdb($context) : false) {
                    ok = true;
                } else {
                    Headset headset = this$0.getHeadset();
                    if ((headset != null && headset.getQ2Engine()) && Q2Root.INSTANCE.alive()) {
                        ok = true;
                    } else {
                        ok = false;
                    }
                }
            }
            if (ok && this$0.getPhase() != Phase.RUNNING) {
                if (this$0.getPhase() != Phase.DONE) {
                    this$0.setDetail("root active this boot");
                    this$0.setPhase(Phase.DONE);
                    this$0.log("OK", "root already live this boot - nothing to run");
                    this$0.log("EXEC", "verified over adb: su -c id -> uid=0");
                    this$0.log("EXEC", "re-running the exploit on the same boot can crash VR");
                }
                this$0.setRooted(true);
                RootState.INSTANCE.setRooted(true);
                Tweaks.INSTANCE.applyEnabled();
            }
        } finally {
            this$0.probing.set(false);
        }
    }

    public final boolean verifyRoot() {
        boolean ok = false;
        try {
            for (String su : CollectionsKt.listOf((Object[]) new String[]{"su", "/data/local/tmp/su"})) {
                Process p = new ProcessBuilder("/system/bin/sh", "-c", su + " -c id").start();
                InputStream inputStream = p.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                String out = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
                p.waitFor();
                p.destroy();
                if (StringsKt.contains$default((CharSequence) out, (CharSequence) "uid=0", false, 2, (Object) null)) {
                    ok = true;
                    break;
                }
            }
            if (!ok) {
                Headset headset = getHeadset();
                if (headset != null && headset.getQ2Engine()) {
                    ok = Q2Root.INSTANCE.alive();
                }
            }
            if (ok) {
                setRooted(true);
                RootState.INSTANCE.setRooted(true);
            }
            return ok;
        } catch (Exception e) {
            return false;
        }
    }

    public static /* synthetic */ void start$default(Runner runner, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        runner.start(context, z);
    }

    public final void start(Context context, boolean force) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getPhase() == Phase.RUNNING) {
            return;
        }
        if (this.launching.compareAndSet(false, true)) {
            try {
                startInner(context, force);
            } finally {
                this.launching.set(false);
            }
        }
    }

    private final boolean stageAssets(Context context) {
        Object objM6775constructorimpl;
        String serial = this.libDir;
        if (serial == null) {
            Runner $this$stageAssets_u24lambda_u247 = this;
            $this$stageAssets_u24lambda_u247.log("WARN", "no native lib dir; stage assets not staged");
            return false;
        }
        List pairs = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to("libtiramisu-root.so", "tiramisu-root"), TuplesKt.m79to("libksud.so", "ksud"), TuplesKt.m79to("libSukiSU_Nova.so", "SukiSU_Nova.apk"), TuplesKt.m79to("libkernelsu-quest.so", "kernelsu-quest.ko"), TuplesKt.m79to("libkernelsu-q2.so", "kernelsu-q2.ko"), TuplesKt.m79to("libsusfs_module.so", "susfs_module.zip"), TuplesKt.m79to("libfrida-server.so", "tmsvc")});
        List $this$filter$iv = pairs;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it = (Pair) element$iv$iv;
            if (new File(serial, (String) it.getFirst()).isFile()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List present = (List) destination$iv$iv;
        if (present.isEmpty()) {
            log("WARN", "no stage assets bundled; su stage will be missing");
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Runner runner = this;
            objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        String serial2 = (String) objM6775constructorimpl;
        if (serial2 == null) {
            log("WARN", "components not staged: no headset connected");
            return false;
        }
        AdbBin.shell$default(AdbBin.INSTANCE, context, serial2, "mkdir -p /data/local/tmp/.tiramisu", 0, 8, null);
        Iterator it2 = present.iterator();
        boolean ok = true;
        while (ok) {
            Pair pair = (Pair) it2.next();
            String lib = (String) pair.component1();
            String target = (String) pair.component2();
            String local = new File(serial, lib).getAbsolutePath();
            String remote = "/data/local/tmp/.tiramisu/" + target;
            AdbBin adbBin = AdbBin.INSTANCE;
            Intrinsics.checkNotNull(local);
            AdbBin.Res r = adbBin.push(context, serial2, local, remote);
            if (r.getCode() != 0) {
                log("WARN", "staging " + target + " failed");
                ok = false;
            }
        }
        AdbBin.shell$default(AdbBin.INSTANCE, context, serial2, "chmod 755 /data/local/tmp/.tiramisu/tiramisu-root /data/local/tmp/.tiramisu/ksud 2>/dev/null; pm grant tir.am.isu android.permission.WRITE_SECURE_SETTINGS 2>/dev/null", 0, 8, null);
        log("EXEC", "components staged: " + present.size() + "/" + pairs.size());
        return ok;
    }

    private final void startInner(final Context context, final boolean force) {
        Object objM6775constructorimpl;
        setNeedForce(null);
        if (!getAvailable()) {
            setError("runner binary missing from the install");
            setPhase(Phase.FAILED);
            log("ERR", "runner binary missing - reinstall the app");
            return;
        }
        String problem = preflight();
        if (problem != null) {
            setError(problem);
            setPhase(Phase.FAILED);
            log("ERR", problem);
            return;
        }
        final String bootId = bootId();
        final File marker = new File(context.getFilesDir(), "boot-marker");
        try {
            Result.Companion companion = Result.INSTANCE;
            Runner runner = this;
            objM6775constructorimpl = Result.m6775constructorimpl(StringsKt.trim((CharSequence) FilesKt.readText$default(marker, null, 1, null)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = "";
        }
        String lastBoot = (String) objM6775constructorimpl;
        if (!force) {
            if ((bootId.length() > 0) && Intrinsics.areEqual(bootId, lastBoot)) {
                log("WARN", "boot marker matches this boot_id; refusing to rerun automatically");
                setError("This boot already ran the exploit. Reboot before trying again.");
                setNeedForce(bootId);
                setPhase(Phase.FAILED);
                return;
            }
        }
        setError(null);
        setDetail("");
        setPhase(Phase.RUNNING);
        log("EXEC", "starting runner");
        new Thread(new Runnable() { // from class: tir.am.root.Runner$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Runner.startInner$lambda$25(force, this, context, bootId, marker);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x0211  */
    /* JADX WARN: Code duplicated, block: B:108:0x0217 A[Catch: Exception -> 0x07ad, TryCatch #1 {Exception -> 0x07ad, blocks: (B:52:0x0133, B:58:0x015e, B:63:0x0168, B:68:0x0194, B:74:0x01a3, B:76:0x01a9, B:78:0x01b4, B:81:0x01c0, B:83:0x01c8, B:85:0x01d3, B:87:0x01d9, B:93:0x01e5, B:96:0x01eb, B:103:0x020b, B:106:0x0212, B:108:0x0217, B:110:0x021d, B:112:0x0226, B:114:0x022e, B:116:0x0236, B:102:0x0201, B:67:0x018a, B:57:0x0154, B:99:0x01f0, B:64:0x016f, B:54:0x0139), top: B:363:0x0133, inners: #10, #14, #18 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:118:0x023a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0245  */
    /* JADX WARN: Code duplicated, block: B:126:0x0252 A[Catch: Exception -> 0x0797, TryCatch #13 {Exception -> 0x0797, blocks: (B:124:0x024c, B:126:0x0252, B:128:0x02b8, B:130:0x02d2, B:132:0x02e0, B:146:0x037a, B:152:0x03b0, B:157:0x03c9, B:163:0x03df), top: B:382:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02b8 A[Catch: Exception -> 0x0797, TryCatch #13 {Exception -> 0x0797, blocks: (B:124:0x024c, B:126:0x0252, B:128:0x02b8, B:130:0x02d2, B:132:0x02e0, B:146:0x037a, B:152:0x03b0, B:157:0x03c9, B:163:0x03df), top: B:382:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:142:0x0353  */
    /* JADX WARN: Code duplicated, block: B:146:0x037a A[Catch: Exception -> 0x0797, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x0797, blocks: (B:124:0x024c, B:126:0x0252, B:128:0x02b8, B:130:0x02d2, B:132:0x02e0, B:146:0x037a, B:152:0x03b0, B:157:0x03c9, B:163:0x03df), top: B:382:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:152:0x03b0 A[Catch: Exception -> 0x0797, TRY_ENTER, TryCatch #13 {Exception -> 0x0797, blocks: (B:124:0x024c, B:126:0x0252, B:128:0x02b8, B:130:0x02d2, B:132:0x02e0, B:146:0x037a, B:152:0x03b0, B:157:0x03c9, B:163:0x03df), top: B:382:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:15:0x0080 A[Catch: Exception -> 0x07b1, TRY_ENTER, TryCatch #7 {Exception -> 0x07b1, blocks: (B:4:0x0018, B:9:0x0068, B:8:0x005f, B:10:0x006b, B:15:0x0080, B:17:0x0086, B:26:0x0099, B:30:0x00a1, B:34:0x00f6, B:119:0x023b, B:5:0x001f), top: B:372:0x0018, inners: #24 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03df A[Catch: Exception -> 0x0797, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x0797, blocks: (B:124:0x024c, B:126:0x0252, B:128:0x02b8, B:130:0x02d2, B:132:0x02e0, B:146:0x037a, B:152:0x03b0, B:157:0x03c9, B:163:0x03df), top: B:382:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03fc A[Catch: Exception -> 0x078f, TryCatch #11 {Exception -> 0x078f, blocks: (B:168:0x03f6, B:170:0x03fc, B:172:0x0410, B:176:0x041c, B:180:0x042f, B:182:0x043e, B:183:0x045c), top: B:379:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0410 A[Catch: Exception -> 0x078f, TryCatch #11 {Exception -> 0x078f, blocks: (B:168:0x03f6, B:170:0x03fc, B:172:0x0410, B:176:0x041c, B:180:0x042f, B:182:0x043e, B:183:0x045c), top: B:379:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x041a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0428  */
    /* JADX WARN: Code duplicated, block: B:179:0x042c  */
    /* JADX WARN: Code duplicated, block: B:182:0x043e A[Catch: Exception -> 0x078f, TryCatch #11 {Exception -> 0x078f, blocks: (B:168:0x03f6, B:170:0x03fc, B:172:0x0410, B:176:0x041c, B:180:0x042f, B:182:0x043e, B:183:0x045c), top: B:379:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x045c A[Catch: Exception -> 0x078f, TRY_LEAVE, TryCatch #11 {Exception -> 0x078f, blocks: (B:168:0x03f6, B:170:0x03fc, B:172:0x0410, B:176:0x041c, B:180:0x042f, B:182:0x043e, B:183:0x045c), top: B:379:0x03f6 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:190:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04b1 A[Catch: Exception -> 0x0782, TryCatch #23 {Exception -> 0x0782, blocks: (B:187:0x0498, B:191:0x04a8, B:193:0x04b1, B:195:0x04be, B:197:0x04cc, B:199:0x04ef, B:198:0x04e0, B:194:0x04b8), top: B:402:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x04b8 A[Catch: Exception -> 0x0782, TryCatch #23 {Exception -> 0x0782, blocks: (B:187:0x0498, B:191:0x04a8, B:193:0x04b1, B:195:0x04be, B:197:0x04cc, B:199:0x04ef, B:198:0x04e0, B:194:0x04b8), top: B:402:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x04cc A[Catch: Exception -> 0x0782, TryCatch #23 {Exception -> 0x0782, blocks: (B:187:0x0498, B:191:0x04a8, B:193:0x04b1, B:195:0x04be, B:197:0x04cc, B:199:0x04ef, B:198:0x04e0, B:194:0x04b8), top: B:402:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x04e0 A[Catch: Exception -> 0x0782, TryCatch #23 {Exception -> 0x0782, blocks: (B:187:0x0498, B:191:0x04a8, B:193:0x04b1, B:195:0x04be, B:197:0x04cc, B:199:0x04ef, B:198:0x04e0, B:194:0x04b8), top: B:402:0x0498 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:207:0x0506  */
    /* JADX WARN: Code duplicated, block: B:208:0x0509  */
    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    /* JADX WARN: Code duplicated, block: B:231:0x057b  */
    /* JADX WARN: Code duplicated, block: B:237:0x05b9 A[Catch: Exception -> 0x05bf, TRY_LEAVE, TryCatch #17 {Exception -> 0x05bf, blocks: (B:235:0x059f, B:237:0x05b9, B:247:0x0600), top: B:390:0x059f }] */
    /* JADX WARN: Code duplicated, block: B:245:0x05d4 A[Catch: Exception -> 0x06f5, TRY_LEAVE, TryCatch #6 {Exception -> 0x06f5, blocks: (B:205:0x0500, B:209:0x050b, B:229:0x0575, B:232:0x057d, B:233:0x0599, B:242:0x05c7, B:243:0x05cc, B:245:0x05d4, B:250:0x0614, B:251:0x0618, B:253:0x061e, B:228:0x056b), top: B:370:0x0500 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0600 A[Catch: Exception -> 0x05bf, TRY_ENTER, TRY_LEAVE, TryCatch #17 {Exception -> 0x05bf, blocks: (B:235:0x059f, B:237:0x05b9, B:247:0x0600), top: B:390:0x059f }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX WARN: Code duplicated, block: B:250:0x0614 A[Catch: Exception -> 0x06f5, TRY_ENTER, TryCatch #6 {Exception -> 0x06f5, blocks: (B:205:0x0500, B:209:0x050b, B:229:0x0575, B:232:0x057d, B:233:0x0599, B:242:0x05c7, B:243:0x05cc, B:245:0x05d4, B:250:0x0614, B:251:0x0618, B:253:0x061e, B:228:0x056b), top: B:370:0x0500 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x061e A[Catch: Exception -> 0x06f5, TRY_LEAVE, TryCatch #6 {Exception -> 0x06f5, blocks: (B:205:0x0500, B:209:0x050b, B:229:0x0575, B:232:0x057d, B:233:0x0599, B:242:0x05c7, B:243:0x05cc, B:245:0x05d4, B:250:0x0614, B:251:0x0618, B:253:0x061e, B:228:0x056b), top: B:370:0x0500 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0645 A[LOOP:4: B:251:0x0618->B:258:0x0645, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:266:0x0690 A[Catch: Exception -> 0x077f, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0696 A[Catch: Exception -> 0x077f, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:271:0x06a6 A[Catch: Exception -> 0x077f, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:273:0x06aa A[Catch: Exception -> 0x077f, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:279:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:281:0x06c3 A[Catch: Exception -> 0x077f, TRY_ENTER, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:284:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:286:0x06d5 A[Catch: Exception -> 0x077f, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:289:0x06e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:290:0x06e5 A[Catch: Exception -> 0x077f, LOOP:0: B:370:0x0500->B:290:0x06e5, LOOP_END, TryCatch #16 {Exception -> 0x077f, blocks: (B:255:0x063c, B:263:0x066f, B:266:0x0690, B:268:0x0696, B:270:0x069e, B:296:0x0706, B:271:0x06a6, B:273:0x06aa, B:275:0x06b0, B:276:0x06b7, B:281:0x06c3, B:283:0x06cd, B:290:0x06e5, B:286:0x06d5, B:288:0x06df), top: B:388:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:295:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:301:0x0716 A[Catch: Exception -> 0x072f, TRY_LEAVE, TryCatch #0 {Exception -> 0x072f, blocks: (B:299:0x070e, B:301:0x0716), top: B:361:0x070e }] */
    /* JADX WARN: Code duplicated, block: B:309:0x073d A[Catch: Exception -> 0x076a, TryCatch #4 {Exception -> 0x076a, blocks: (B:303:0x072b, B:307:0x0734, B:309:0x073d, B:311:0x0743, B:317:0x0750, B:318:0x0758), top: B:367:0x070c }] */
    /* JADX WARN: Code duplicated, block: B:314:0x074c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0750 A[Catch: Exception -> 0x076a, TryCatch #4 {Exception -> 0x076a, blocks: (B:303:0x072b, B:307:0x0734, B:309:0x073d, B:311:0x0743, B:317:0x0750, B:318:0x0758), top: B:367:0x070c }] */
    /* JADX WARN: Code duplicated, block: B:318:0x0758 A[Catch: Exception -> 0x076a, TRY_LEAVE, TryCatch #4 {Exception -> 0x076a, blocks: (B:303:0x072b, B:307:0x0734, B:309:0x073d, B:311:0x0743, B:317:0x0750, B:318:0x0758), top: B:367:0x070c }] */
    /* JADX WARN: Code duplicated, block: B:320:0x075f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0761  */
    /* JADX WARN: Code duplicated, block: B:326:0x076f  */
    /* JADX WARN: Code duplicated, block: B:328:0x0776  */
    /* JADX WARN: Code duplicated, block: B:329:0x0778  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5 A[Catch: Exception -> 0x012a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x012a, blocks: (B:13:0x007a, B:32:0x00a5, B:37:0x0101, B:36:0x00f9), top: B:368:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:343:0x079f A[Catch: Exception -> 0x07ab, TryCatch #3 {Exception -> 0x07ab, blocks: (B:323:0x0765, B:330:0x077a, B:343:0x079f, B:344:0x07aa), top: B:366:0x01a1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6 A[Catch: Exception -> 0x07b1, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x07b1, blocks: (B:4:0x0018, B:9:0x0068, B:8:0x005f, B:10:0x006b, B:15:0x0080, B:17:0x0086, B:26:0x0099, B:30:0x00a1, B:34:0x00f6, B:119:0x023b, B:5:0x001f), top: B:372:0x0018, inners: #24 }] */
    /* JADX WARN: Code duplicated, block: B:354:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:358:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:361:0x070e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x051a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x070c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9 A[Catch: Exception -> 0x012a, TRY_ENTER, TryCatch #5 {Exception -> 0x012a, blocks: (B:13:0x007a, B:32:0x00a5, B:37:0x0101, B:36:0x00f9), top: B:368:0x007a }] */
    /* JADX WARN: Code duplicated, block: B:370:0x0500 A[EXC_TOP_SPLITTER, LOOP:0: B:370:0x0500->B:290:0x06e5, LOOP_START, PHI: r0 r1 r4 r9 r10 r12
  0x0500: PHI (r0v90 boolean) = (r0v89 boolean), (r0v100 boolean) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE]
  0x0500: PHI (r1v64 boolean) = (r1v63 boolean), (r1v67 boolean) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE]
  0x0500: PHI (r4v26 int) = (r4v25 int), (r4v27 int) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE]
  0x0500: PHI (r9v20 java.util.List) = (r9v19 java.util.List), (r9v24 java.util.List) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE]
  0x0500: PHI (r10v3 int[]) = (r10v2 int[]), (r10v6 int[]) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE]
  0x0500: PHI (r12v26 java.lang.String) = (r12v23 java.lang.String), (r12v28 java.lang.String) binds: [B:204:0x04fe, B:290:0x06e5] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x024c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x02f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x059f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x06f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x06f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x05bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0667 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x065e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x0642 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x0650 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x03aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:60:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168 A[Catch: Exception -> 0x07ad, TRY_LEAVE, TryCatch #1 {Exception -> 0x07ad, blocks: (B:52:0x0133, B:58:0x015e, B:63:0x0168, B:68:0x0194, B:74:0x01a3, B:76:0x01a9, B:78:0x01b4, B:81:0x01c0, B:83:0x01c8, B:85:0x01d3, B:87:0x01d9, B:93:0x01e5, B:96:0x01eb, B:103:0x020b, B:106:0x0212, B:108:0x0217, B:110:0x021d, B:112:0x0226, B:114:0x022e, B:116:0x0236, B:102:0x0201, B:67:0x018a, B:57:0x0154, B:99:0x01f0, B:64:0x016f, B:54:0x0139), top: B:363:0x0133, inners: #10, #14, #18 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x019a  */
    /* JADX WARN: Code duplicated, block: B:72:0x019f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a3 A[Catch: Exception -> 0x07ad, TryCatch #1 {Exception -> 0x07ad, blocks: (B:52:0x0133, B:58:0x015e, B:63:0x0168, B:68:0x0194, B:74:0x01a3, B:76:0x01a9, B:78:0x01b4, B:81:0x01c0, B:83:0x01c8, B:85:0x01d3, B:87:0x01d9, B:93:0x01e5, B:96:0x01eb, B:103:0x020b, B:106:0x0212, B:108:0x0217, B:110:0x021d, B:112:0x0226, B:114:0x022e, B:116:0x0236, B:102:0x0201, B:67:0x018a, B:57:0x0154, B:99:0x01f0, B:64:0x016f, B:54:0x0139), top: B:363:0x0133, inners: #10, #14, #18 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a9 A[Catch: Exception -> 0x07ad, TryCatch #1 {Exception -> 0x07ad, blocks: (B:52:0x0133, B:58:0x015e, B:63:0x0168, B:68:0x0194, B:74:0x01a3, B:76:0x01a9, B:78:0x01b4, B:81:0x01c0, B:83:0x01c8, B:85:0x01d3, B:87:0x01d9, B:93:0x01e5, B:96:0x01eb, B:103:0x020b, B:106:0x0212, B:108:0x0217, B:110:0x021d, B:112:0x0226, B:114:0x022e, B:116:0x0236, B:102:0x0201, B:67:0x018a, B:57:0x0154, B:99:0x01f0, B:64:0x016f, B:54:0x0139), top: B:363:0x0133, inners: #10, #14, #18 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4 A[Catch: Exception -> 0x07ad, TRY_LEAVE, TryCatch #1 {Exception -> 0x07ad, blocks: (B:52:0x0133, B:58:0x015e, B:63:0x0168, B:68:0x0194, B:74:0x01a3, B:76:0x01a9, B:78:0x01b4, B:81:0x01c0, B:83:0x01c8, B:85:0x01d3, B:87:0x01d9, B:93:0x01e5, B:96:0x01eb, B:103:0x020b, B:106:0x0212, B:108:0x0217, B:110:0x021d, B:112:0x0226, B:114:0x022e, B:116:0x0236, B:102:0x0201, B:67:0x018a, B:57:0x0154, B:99:0x01f0, B:64:0x016f, B:54:0x0139), top: B:363:0x0133, inners: #10, #14, #18 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01b4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v93, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r39v0, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [int] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void startInner$lambda$25(boolean z, final Runner runner, Context context, String str, File file) {
        String message;
        boolean zSuAlive;
        Object obj;
        Object obj2;
        Reader inputStreamReader;
        BufferedReader bufferedReader;
        boolean z2;
        String str2;
        int i;
        Object objM6775constructorimpl;
        Object obj3;
        Object obj4;
        Object objM6775constructorimpl2;
        TiramisuSettings tiramisuSettings;
        String exploitChoice;
        String str3;
        File file2;
        File file3;
        String str4;
        char c;
        boolean z3;
        int i2;
        String str5;
        Object obj5;
        Object objM6775constructorimpl3;
        String str6;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        char c2;
        ?? r26;
        String str7;
        String str8;
        String str9;
        int i3;
        boolean z4;
        String str10;
        String str11;
        List listListOf;
        List list;
        int[] iArr;
        List listListOf2;
        List list2;
        boolean z5;
        int i4;
        int i5;
        int i6;
        long j;
        int size;
        int i7;
        boolean z6;
        List list3;
        int[] iArr2;
        String str12;
        boolean z7;
        List list4;
        String str13;
        Object objM6775constructorimpl4;
        String str14;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String string;
        List list5;
        Iterator it3;
        char c3;
        Iterator it4;
        String str15;
        List list6;
        ?? r6;
        ?? r1;
        ?? r7;
        ?? r8;
        Object objM6775constructorimpl5;
        ?? r14 = str;
        ?? r9 = " --preflight";
        if (z) {
            try {
                runner.log("WARN", "force retry: stopping any parked runner process");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Process processStart = new ProcessBuilder("/system/bin/sh", "-c", "pkill -f " + runner.getBin().getAbsolutePath()).start();
                    processStart.waitFor();
                    processStart.destroy();
                    Result.m6775constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m6775constructorimpl(ResultKt.createFailure(th));
                }
                Thread.sleep(400L);
                zSuAlive = runner.suAlive();
                runner.stageAssets(context);
                if (!zSuAlive) {
                    try {
                        if (runner.getQ2()) {
                            if (!runner.suAliveViaAdb(context) || runner.verifyRoot()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                str2 = "SukiSU su already live this boot - nothing to run";
                            } else {
                                str2 = "su is up but did not answer over adb";
                            }
                            runner.log("OK", str2);
                            if (z2) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            runner.finish(i, r14, file, z2);
                            return;
                        }
                        runner.log("INFO", "root present - relaying run through su");
                        ProcessBuilder processBuilder = new ProcessBuilder("/system/bin/sh", "-c", "exec su 2000 -c exec " + runner.getBin().getAbsolutePath());
                        processBuilder.redirectErrorStream(true);
                        Process processStart2 = processBuilder.start();
                        ((Runner) runner).proc = processStart2;
                        InputStream inputStream = processStart2.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                        if (inputStreamReader instanceof BufferedReader) {
                            bufferedReader = (BufferedReader) inputStreamReader;
                        } else {
                            bufferedReader = new BufferedReader(inputStreamReader, 8192);
                        }
                        TextStreamsKt.forEachLine(bufferedReader, new Function1() { // from class: tir.am.root.Runner$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                return Runner.startInner$lambda$25$lambda$13(this.f$0, (String) obj6);
                            }
                        });
                        int iWaitFor = processStart2.waitFor();
                        try {
                            ((Runner) runner).proc = null;
                            obj = null;
                            try {
                                finish$default(runner, iWaitFor, str, file, false, 8, null);
                                return;
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            obj = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        obj = null;
                    }
                    obj2 = obj;
                } else {
                    try {
                        runner.log("INFO", "no root - launching through the headset's own adb");
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                            objM6775constructorimpl = null;
                        }
                        obj3 = objM6775constructorimpl;
                        if (obj3 == null) {
                            AdbBin.INSTANCE.connect(context, "localhost:5555");
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                objM6775constructorimpl5 = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
                            } catch (Throwable th3) {
                                Result.Companion companion6 = Result.INSTANCE;
                                objM6775constructorimpl5 = Result.m6775constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (Result.m6781isFailureimpl(objM6775constructorimpl5)) {
                                objM6775constructorimpl5 = null;
                            }
                            obj4 = objM6775constructorimpl5;
                        } else {
                            obj4 = obj3;
                        }
                        try {
                            if (obj4 != null) {
                                throw new Exception("headset adb not connected - pair in the ADB tab");
                            }
                            if (runner.suAliveViaAdb(context)) {
                                runner.log("OK", "root already live this boot - nothing to run");
                                runner.finish(0, r14, file, true);
                                return;
                            }
                            if (!runner.getQ2() && Q2Root.INSTANCE.alive()) {
                                runner.log("EXEC", "root channel already up - starting the SukiSU stage");
                                boolean z8 = runner.runSuStageViaQ2Channel() && (runner.verifyRoot() || runner.suAliveViaAdb(context));
                                if (!z8) {
                                    runner.log("ERR", "su stage did not bring SukiSU up");
                                }
                                runner.finish(z8 ? 0 : 1, r14, file, z8);
                                return;
                            }
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                objM6775constructorimpl2 = Result.m6775constructorimpl(TiramisuSettings.INSTANCE.load(context));
                            } catch (Throwable th4) {
                                Result.Companion companion8 = Result.INSTANCE;
                                objM6775constructorimpl2 = Result.m6775constructorimpl(ResultKt.createFailure(th4));
                            }
                            if (Result.m6781isFailureimpl(objM6775constructorimpl2)) {
                                objM6775constructorimpl2 = null;
                            }
                            tiramisuSettings = (TiramisuSettings) objM6775constructorimpl2;
                            if (tiramisuSettings != null) {
                                exploitChoice = tiramisuSettings.getExploitChoice();
                            } else {
                                exploitChoice = null;
                            }
                            if (!Intrinsics.areEqual(exploitChoice, "fugu") && runner.getHeadset() == Headset.QUESTPRO) {
                                runner.runFuguExploit(context, (String) obj4, r14, file);
                                return;
                            }
                            str3 = ((Runner) runner).libDir;
                            if (str3 != null) {
                                file2 = new File(str3, runner.getEngineLib());
                            } else {
                                file2 = null;
                            }
                            file3 = file2;
                            if (file3 != null) {
                                str4 = "EXEC";
                                i2 = 3;
                                z3 = false;
                                c = 1;
                                runner.stageBootAnimationFiles(context, (String) obj4);
                                if (runner.getQ2()) {
                                    runner.log(str4, "preflight: /data/local/tmp/" + runner.getEngineRemote() + " --preflight");
                                    Result.Companion companion9 = Result.INSTANCE;
                                    objM6775constructorimpl3 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "/data/local/tmp/" + runner.getEngineRemote() + " --preflight", 60).getOut());
                                    if (Result.m6781isFailureimpl(objM6775constructorimpl3)) {
                                        objM6775constructorimpl3 = "";
                                    }
                                    str6 = (String) objM6775constructorimpl3;
                                    List<String> listLines = StringsKt.lines(str6);
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines, 10));
                                    it = listLines.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                                    }
                                    ArrayList arrayList5 = arrayList;
                                    arrayList2 = new ArrayList();
                                    for (Object obj6 : arrayList5) {
                                        if (((String) obj6).length() > 0) {
                                            r26 = c;
                                        } else {
                                            r26 = z3;
                                        }
                                        if (r26 != 0) {
                                            arrayList2.add(obj6);
                                        }
                                    }
                                    it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        runner.log(str4, (String) it2.next());
                                    }
                                    c2 = 2;
                                    obj5 = null;
                                    if (!StringsKt.contains$default(str6, "open /dev/kgsl-3d0: ok", z3, 2, (Object) null)) {
                                        runner.log("ERR", "preflight failed - /dev/kgsl-3d0 not usable, not running the exploit");
                                        finish$default(runner, 1, str, file, false, 8, null);
                                        return;
                                    }
                                    runner.log("OK", "preflight passed - /dev/kgsl-3d0 usable");
                                } else {
                                    c2 = 2;
                                    obj5 = null;
                                }
                                AdbBin adbBin = AdbBin.INSTANCE;
                                String str16 = (String) obj4;
                                if (runner.getQ2()) {
                                    str7 = "rm -f /data/local/tmp/q2.log /data/local/tmp/run-out.txt";
                                } else {
                                    str7 = "rm -f /data/local/tmp/run-out.txt";
                                }
                                AdbBin.shell$default(adbBin, context, str16, str7, 0, 8, null);
                                if (runner.getQ2()) {
                                    str8 = "nohup /data/local/tmp/" + runner.getEngineRemote() + " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log >/dev/null 2>&1 &";
                                } else {
                                    str8 = "nohup timeout 90 /data/local/tmp/" + runner.getEngineRemote() + " > /data/local/tmp/run-out.txt 2>&1 &";
                                }
                                Object obj7 = obj5;
                                str9 = str8;
                                i3 = i2;
                                z4 = z3;
                                str10 = str4;
                                r14 = 8;
                                AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, str9, 0, 8, null);
                                if (runner.getQ2()) {
                                    str11 = "q2 engine dispatched - watching for the root shell";
                                } else {
                                    str11 = "engine dispatched - watching output for 90s";
                                }
                                runner.log(str10, str11);
                                if (runner.getQ2()) {
                                    listListOf = CollectionsKt.listOf(Q2Root.LOG_PATH);
                                } else {
                                    listListOf = CollectionsKt.listOf("/data/local/tmp/run-out.txt");
                                }
                                list = listListOf;
                                iArr = new int[list.size()];
                                if (runner.getQ2()) {
                                    String[] strArr = new String[i3];
                                    strArr[z4 ? 1 : 0] = "Q2ROOT_OK";
                                    strArr[c] = "root channel up";
                                    strArr[2] = "[sh] root shell ready";
                                    listListOf2 = CollectionsKt.listOf((Object[]) strArr);
                                } else {
                                    String[] strArr2 = new String[2];
                                    strArr2[z4 ? 1 : 0] = "caps=full root=1";
                                    strArr2[c] = "stage complete";
                                    listListOf2 = CollectionsKt.listOf((Object[]) strArr2);
                                }
                                list2 = listListOf2;
                                z5 = false;
                                if (runner.getQ2()) {
                                    i4 = 780;
                                } else {
                                    i4 = 150;
                                }
                                i5 = i4;
                                i6 = 1;
                                if (1 <= i5) {
                                    while (true) {
                                        if (runner.getQ2()) {
                                            j = 500;
                                        } else {
                                            j = 400;
                                        }
                                        Thread.sleep(j);
                                        size = list.size();
                                        i7 = 0;
                                        z6 = z5;
                                        while (i7 < size) {
                                            Result.Companion companion10 = Result.INSTANCE;
                                            list4 = list;
                                            str13 = str9;
                                            objM6775constructorimpl4 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "cat " + list.get(i7) + " 2>/dev/null", 10).getOut());
                                            if (Result.m6781isFailureimpl(objM6775constructorimpl4)) {
                                                objM6775constructorimpl4 = "";
                                            }
                                            str14 = (String) objM6775constructorimpl4;
                                            List<String> listLines2 = StringsKt.lines(str14);
                                            arrayList3 = new ArrayList();
                                            for (Object obj8 : listLines2) {
                                                if (!StringsKt.isBlank((String) obj8)) {
                                                    arrayList3.add(obj8);
                                                }
                                            }
                                            arrayList4 = arrayList3;
                                            while (iArr[i7] < arrayList4.size()) {
                                                int i8 = iArr[i7];
                                                iArr[i7] = i8 + 1;
                                                string = StringsKt.trim((CharSequence) arrayList4.get(i8)).toString();
                                                runner.log(str10, string);
                                                runner.setProgress(StringsKt.take(string, 80));
                                                list5 = list2;
                                                str14 = str14;
                                                if (list5 instanceof Collection) {
                                                    it3 = list5.iterator();
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            arrayList4 = arrayList4;
                                                            iArr = iArr;
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        it4 = it3;
                                                        arrayList4 = arrayList4;
                                                        str15 = string;
                                                        list6 = list5;
                                                        iArr = iArr;
                                                        r9 = 0;
                                                        if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                                            c3 = c;
                                                            break;
                                                        }
                                                        list5 = list6;
                                                        iArr = iArr;
                                                        it3 = it4;
                                                        arrayList4 = arrayList4;
                                                        string = str15;
                                                    }
                                                } else {
                                                    it3 = list5.iterator();
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            arrayList4 = arrayList4;
                                                            iArr = iArr;
                                                            c3 = 0;
                                                            break;
                                                        }
                                                        it4 = it3;
                                                        arrayList4 = arrayList4;
                                                        str15 = string;
                                                        list6 = list5;
                                                        iArr = iArr;
                                                        r9 = 0;
                                                        if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                                            c3 = c;
                                                            break;
                                                        }
                                                        list5 = list6;
                                                        iArr = iArr;
                                                        it3 = it4;
                                                        arrayList4 = arrayList4;
                                                        string = str15;
                                                    }
                                                }
                                                if (c3 != 0) {
                                                    z6 = true;
                                                }
                                            }
                                            i7++;
                                            z4 = false;
                                            iArr = iArr;
                                            list = list4;
                                            str9 = str13;
                                        }
                                        list3 = list;
                                        iArr2 = iArr;
                                        str12 = str9;
                                        r9 = 0;
                                        r9 = 0;
                                        r9 = 0;
                                        z7 = z4;
                                        if (z6) {
                                            if (!runner.getQ2()) {
                                                if (i6 % 5 != 0) {
                                                }
                                                if (runner.getQ2()) {
                                                    if (i6 <= 240) {
                                                        if (i6 != i5) {
                                                            i6++;
                                                            z5 = z6;
                                                            z4 = z7 ? 1 : 0;
                                                            iArr = iArr2;
                                                            list = list3;
                                                            str9 = str12;
                                                        }
                                                    } else if (i6 != i5) {
                                                        i6++;
                                                        z5 = z6;
                                                        z4 = z7 ? 1 : 0;
                                                        iArr = iArr2;
                                                        list = list3;
                                                        str9 = str12;
                                                    }
                                                } else if (i6 < 95) {
                                                    if (i6 != i5) {
                                                        i6++;
                                                        z5 = z6;
                                                        z4 = z7 ? 1 : 0;
                                                        iArr = iArr2;
                                                        list = list3;
                                                        str9 = str12;
                                                    }
                                                } else if (i6 != i5) {
                                                    i6++;
                                                    z5 = z6;
                                                    z4 = z7 ? 1 : 0;
                                                    iArr = iArr2;
                                                    list = list3;
                                                    str9 = str12;
                                                }
                                            } else {
                                                if (i6 % 5 != 0) {
                                                }
                                                if (runner.getQ2()) {
                                                    if (i6 <= 240) {
                                                        if (i6 != i5) {
                                                            i6++;
                                                            z5 = z6;
                                                            z4 = z7 ? 1 : 0;
                                                            iArr = iArr2;
                                                            list = list3;
                                                            str9 = str12;
                                                        }
                                                    } else if (i6 != i5) {
                                                        i6++;
                                                        z5 = z6;
                                                        z4 = z7 ? 1 : 0;
                                                        iArr = iArr2;
                                                        list = list3;
                                                        str9 = str12;
                                                    }
                                                } else if (i6 < 95) {
                                                    if (i6 != i5) {
                                                        i6++;
                                                        z5 = z6;
                                                        z4 = z7 ? 1 : 0;
                                                        iArr = iArr2;
                                                        list = list3;
                                                        str9 = str12;
                                                    }
                                                } else if (i6 != i5) {
                                                    i6++;
                                                    z5 = z6;
                                                    z4 = z7 ? 1 : 0;
                                                    iArr = iArr2;
                                                    list = list3;
                                                    str9 = str12;
                                                }
                                            }
                                        }
                                        z5 = z6;
                                        r14 = size;
                                        break;
                                    }
                                }
                                r9 = 0;
                                z7 = z4 ? 1 : 0;
                                if (runner.getQ2()) {
                                    if (z5) {
                                        r8 = z7;
                                    } else {
                                        r8 = c;
                                    }
                                    runner.finish(r8, str, file, z5);
                                    return;
                                }
                                if (!z5) {
                                    if (!Q2Root.INSTANCE.alive()) {
                                        runner.log("ERR", "root channel never came up - reboot and try again");
                                        finish$default(runner, 1, str, file, false, 8, null);
                                        return;
                                    }
                                }
                                if (runner.runSuStageViaQ2Channel()) {
                                    r6 = z7;
                                } else {
                                    r6 = z7;
                                }
                                r1 = r6;
                                if (r1 != 0) {
                                    runner.log("OK", "SukiSU su live - root via the manager");
                                } else {
                                    runner.log("ERR", "su stage did not bring SukiSU up");
                                }
                                if (r1 != 0) {
                                    r7 = z7;
                                } else {
                                    r7 = c;
                                }
                                runner.finish(r7, str, file, r1);
                                return;
                            }
                            try {
                                if (file3.isFile()) {
                                    String absolutePath = file3.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                    AdbBin.INSTANCE.push(context, (String) obj4, absolutePath, "/data/local/tmp/" + runner.getEngineRemote());
                                    str4 = "EXEC";
                                    c = 1;
                                    z3 = false;
                                    i2 = 3;
                                    AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, "chmod 755 /data/local/tmp/" + runner.getEngineRemote(), 0, 8, null);
                                    if (runner.getQ2()) {
                                        str5 = "q2 engine pushed as " + runner.getEngineRemote();
                                    } else {
                                        str5 = "engine pushed";
                                    }
                                    runner.log(str4, str5);
                                } else {
                                    str4 = "EXEC";
                                    i2 = 3;
                                    z3 = false;
                                    c = 1;
                                }
                                runner.stageBootAnimationFiles(context, (String) obj4);
                                if (runner.getQ2()) {
                                    try {
                                        runner.log(str4, "preflight: /data/local/tmp/" + runner.getEngineRemote() + " --preflight");
                                        try {
                                            Result.Companion companion11 = Result.INSTANCE;
                                            objM6775constructorimpl3 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "/data/local/tmp/" + runner.getEngineRemote() + " --preflight", 60).getOut());
                                        } catch (Throwable th5) {
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM6775constructorimpl3 = Result.m6775constructorimpl(ResultKt.createFailure(th5));
                                        }
                                        if (Result.m6781isFailureimpl(objM6775constructorimpl3)) {
                                            objM6775constructorimpl3 = "";
                                        }
                                        str6 = (String) objM6775constructorimpl3;
                                        List<String> listLines3 = StringsKt.lines(str6);
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines3, 10));
                                        it = listLines3.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                                        }
                                        ArrayList arrayList6 = arrayList;
                                        arrayList2 = new ArrayList();
                                        while (r6.hasNext()) {
                                            if (((String) obj6).length() > 0) {
                                                r26 = c;
                                            } else {
                                                r26 = z3;
                                            }
                                            if (r26 != 0) {
                                                arrayList2.add(obj6);
                                            }
                                        }
                                        it2 = arrayList2.iterator();
                                        while (it2.hasNext()) {
                                            runner.log(str4, (String) it2.next());
                                        }
                                        c2 = 2;
                                        obj5 = null;
                                        try {
                                            if (!StringsKt.contains$default(str6, "open /dev/kgsl-3d0: ok", z3, 2, (Object) null)) {
                                                runner.log("ERR", "preflight failed - /dev/kgsl-3d0 not usable, not running the exploit");
                                                finish$default(runner, 1, str, file, false, 8, null);
                                                return;
                                            }
                                            runner.log("OK", "preflight passed - /dev/kgsl-3d0 usable");
                                        } catch (Exception e4) {
                                            e = e4;
                                            r14 = "ERR";
                                            r9 = obj5;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        obj5 = null;
                                        r14 = "ERR";
                                        r9 = obj5;
                                        ((Runner) runner).proc = r9;
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "runner crashed";
                                        }
                                        runner.setError(message);
                                        runner.setPhase(Phase.FAILED);
                                        String message2 = e.getMessage();
                                        runner.log(r14, message2 != null ? message2 : "runner crashed");
                                    }
                                } else {
                                    c2 = 2;
                                    obj5 = null;
                                }
                                AdbBin adbBin2 = AdbBin.INSTANCE;
                                String str17 = (String) obj4;
                                if (runner.getQ2()) {
                                    str7 = "rm -f /data/local/tmp/q2.log /data/local/tmp/run-out.txt";
                                } else {
                                    str7 = "rm -f /data/local/tmp/run-out.txt";
                                }
                                AdbBin.shell$default(adbBin2, context, str17, str7, 0, 8, null);
                                if (runner.getQ2()) {
                                    str8 = "nohup /data/local/tmp/" + runner.getEngineRemote() + " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log >/dev/null 2>&1 &";
                                } else {
                                    str8 = "nohup timeout 90 /data/local/tmp/" + runner.getEngineRemote() + " > /data/local/tmp/run-out.txt 2>&1 &";
                                }
                                Object obj9 = obj5;
                                str9 = str8;
                                try {
                                    i3 = i2;
                                    z4 = z3;
                                    str10 = str4;
                                    r14 = 8;
                                    try {
                                        AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, str9, 0, 8, null);
                                        if (runner.getQ2()) {
                                            str11 = "q2 engine dispatched - watching for the root shell";
                                        } else {
                                            str11 = "engine dispatched - watching output for 90s";
                                        }
                                        runner.log(str10, str11);
                                        if (runner.getQ2()) {
                                            listListOf = CollectionsKt.listOf(Q2Root.LOG_PATH);
                                        } else {
                                            listListOf = CollectionsKt.listOf("/data/local/tmp/run-out.txt");
                                        }
                                        list = listListOf;
                                        iArr = new int[list.size()];
                                        if (runner.getQ2()) {
                                            String[] strArr3 = new String[i3];
                                            strArr3[z4 ? 1 : 0] = "Q2ROOT_OK";
                                            strArr3[c] = "root channel up";
                                            strArr3[2] = "[sh] root shell ready";
                                            listListOf2 = CollectionsKt.listOf((Object[]) strArr3);
                                        } else {
                                            String[] strArr4 = new String[2];
                                            strArr4[z4 ? 1 : 0] = "caps=full root=1";
                                            strArr4[c] = "stage complete";
                                            listListOf2 = CollectionsKt.listOf((Object[]) strArr4);
                                        }
                                        list2 = listListOf2;
                                        z5 = false;
                                        if (runner.getQ2()) {
                                            i4 = 780;
                                        } else {
                                            i4 = 150;
                                        }
                                        i5 = i4;
                                        i6 = 1;
                                        if (1 <= i5) {
                                            while (true) {
                                                try {
                                                    if (runner.getQ2()) {
                                                        j = 500;
                                                    } else {
                                                        j = 400;
                                                    }
                                                    Thread.sleep(j);
                                                    size = list.size();
                                                    i7 = 0;
                                                    z6 = z5;
                                                    while (i7 < size) {
                                                        try {
                                                            Result.Companion companion13 = Result.INSTANCE;
                                                            list4 = list;
                                                            try {
                                                                str13 = str9;
                                                                try {
                                                                    try {
                                                                        objM6775constructorimpl4 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "cat " + list.get(i7) + " 2>/dev/null", 10).getOut());
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        Result.Companion companion14 = Result.INSTANCE;
                                                                        objM6775constructorimpl4 = Result.m6775constructorimpl(ResultKt.createFailure(th));
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                str13 = str9;
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            list4 = list;
                                                            str13 = str9;
                                                        }
                                                        if (Result.m6781isFailureimpl(objM6775constructorimpl4)) {
                                                            objM6775constructorimpl4 = "";
                                                        }
                                                        str14 = (String) objM6775constructorimpl4;
                                                        List<String> listLines4 = StringsKt.lines(str14);
                                                        arrayList3 = new ArrayList();
                                                        while (r29.hasNext()) {
                                                            try {
                                                                if (!StringsKt.isBlank((String) obj8)) {
                                                                    arrayList3.add(obj8);
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                r14 = "ERR";
                                                                r9 = 0;
                                                                ((Runner) runner).proc = r9;
                                                                message = e.getMessage();
                                                                if (message == null) {
                                                                    message = "runner crashed";
                                                                }
                                                                runner.setError(message);
                                                                runner.setPhase(Phase.FAILED);
                                                                String message3 = e.getMessage();
                                                                runner.log(r14, message3 != null ? message3 : "runner crashed");
                                                            }
                                                        }
                                                        arrayList4 = arrayList3;
                                                        while (iArr[i7] < arrayList4.size()) {
                                                            int i9 = iArr[i7];
                                                            iArr[i7] = i9 + 1;
                                                            string = StringsKt.trim((CharSequence) arrayList4.get(i9)).toString();
                                                            runner.log(str10, string);
                                                            runner.setProgress(StringsKt.take(string, 80));
                                                            list5 = list2;
                                                            str14 = str14;
                                                            if ((list5 instanceof Collection) && list5.isEmpty()) {
                                                                arrayList4 = arrayList4;
                                                                iArr = iArr;
                                                                c3 = 0;
                                                            } else {
                                                                it3 = list5.iterator();
                                                                while (true) {
                                                                    if (!it3.hasNext()) {
                                                                        arrayList4 = arrayList4;
                                                                        iArr = iArr;
                                                                        c3 = 0;
                                                                        break;
                                                                    }
                                                                    it4 = it3;
                                                                    arrayList4 = arrayList4;
                                                                    str15 = string;
                                                                    list6 = list5;
                                                                    iArr = iArr;
                                                                    r9 = 0;
                                                                    try {
                                                                        if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                                                            c3 = c;
                                                                            break;
                                                                        }
                                                                        list5 = list6;
                                                                        iArr = iArr;
                                                                        it3 = it4;
                                                                        arrayList4 = arrayList4;
                                                                        string = str15;
                                                                    } catch (Exception e7) {
                                                                        e = e7;
                                                                        r9 = r9;
                                                                        r14 = "ERR";
                                                                        ((Runner) runner).proc = r9;
                                                                        message = e.getMessage();
                                                                        if (message == null) {
                                                                            message = "runner crashed";
                                                                        }
                                                                        runner.setError(message);
                                                                        runner.setPhase(Phase.FAILED);
                                                                        String message4 = e.getMessage();
                                                                        runner.log(r14, message4 != null ? message4 : "runner crashed");
                                                                    }
                                                                }
                                                            }
                                                            if (c3 != 0) {
                                                                z6 = true;
                                                            }
                                                        }
                                                        i7++;
                                                        z4 = false;
                                                        iArr = iArr;
                                                        list = list4;
                                                        str9 = str13;
                                                    }
                                                    list3 = list;
                                                    iArr2 = iArr;
                                                    str12 = str9;
                                                    r9 = 0;
                                                    r9 = 0;
                                                    r9 = 0;
                                                    z7 = z4;
                                                    if (z6) {
                                                        if (!runner.getQ2() && Q2Root.INSTANCE.alive()) {
                                                            z5 = true;
                                                            runner.log(str10, "root shell answered uid=0 on 127.0.0.1:4444");
                                                            r14 = size;
                                                            break;
                                                        }
                                                        if (i6 % 5 != 0 && runner.suAliveViaAdb(context)) {
                                                            z5 = true;
                                                            runner.log(str10, "su answered");
                                                            r14 = size;
                                                            break;
                                                        }
                                                        if (runner.getQ2()) {
                                                            if (i6 <= 240 && !runner.runEngineRunning(context, (String) obj4)) {
                                                                runner.log(str10, "engine finished");
                                                            } else if (i6 != i5) {
                                                                i6++;
                                                                z5 = z6;
                                                                z4 = z7 ? 1 : 0;
                                                                iArr = iArr2;
                                                                list = list3;
                                                                str9 = str12;
                                                            }
                                                        } else if (i6 < 95 && !runner.runEngineRunning(context, (String) obj4)) {
                                                            runner.log(str10, "engine finished");
                                                        } else if (i6 != i5) {
                                                            i6++;
                                                            z5 = z6;
                                                            z4 = z7 ? 1 : 0;
                                                            iArr = iArr2;
                                                            list = list3;
                                                            str9 = str12;
                                                        }
                                                    }
                                                    z5 = z6;
                                                    r14 = size;
                                                    break;
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    r9 = 0;
                                                    r14 = "ERR";
                                                }
                                            }
                                        } else {
                                            r9 = 0;
                                            z7 = z4 ? 1 : 0;
                                        }
                                        if (runner.getQ2()) {
                                            if (z5) {
                                                r8 = z7;
                                            } else {
                                                r8 = c;
                                            }
                                            runner.finish(r8, str, file, z5);
                                            return;
                                        }
                                        try {
                                            if (!z5) {
                                                try {
                                                    if (!Q2Root.INSTANCE.alive()) {
                                                        runner.log("ERR", "root channel never came up - reboot and try again");
                                                        finish$default(runner, 1, str, file, false, 8, null);
                                                        return;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    r14 = "ERR";
                                                    ((Runner) runner).proc = r9;
                                                    message = e.getMessage();
                                                    if (message == null) {
                                                        message = "runner crashed";
                                                    }
                                                    runner.setError(message);
                                                    runner.setPhase(Phase.FAILED);
                                                    String message5 = e.getMessage();
                                                    runner.log(r14, message5 != null ? message5 : "runner crashed");
                                                }
                                            }
                                            if (runner.runSuStageViaQ2Channel() || !(runner.verifyRoot() || runner.suAliveViaAdb(context))) {
                                                r6 = z7;
                                            } else {
                                                r6 = c;
                                            }
                                            r1 = r6;
                                            if (r1 != 0) {
                                                runner.log("OK", "SukiSU su live - root via the manager");
                                            } else {
                                                runner.log("ERR", "su stage did not bring SukiSU up");
                                            }
                                            if (r1 != 0) {
                                                r7 = z7;
                                            } else {
                                                r7 = c;
                                            }
                                            runner.finish(r7, str, file, r1);
                                            return;
                                        } catch (Exception e10) {
                                            e = e10;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    r9 = obj9;
                                    r14 = "ERR";
                                }
                            } catch (Exception e13) {
                                e = e13;
                                r14 = "ERR";
                                r9 = 0;
                                ((Runner) runner).proc = r9;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "runner crashed";
                                }
                                runner.setError(message);
                                runner.setPhase(Phase.FAILED);
                                String message6 = e.getMessage();
                                runner.log(r14, message6 != null ? message6 : "runner crashed");
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        obj2 = null;
                        r9 = obj2;
                    }
                }
                r9 = obj2;
            } catch (Exception e16) {
                e = e16;
                r9 = 0;
            }
            r14 = "ERR";
        } else {
            zSuAlive = runner.suAlive();
            runner.stageAssets(context);
            if (!zSuAlive) {
                runner.log("INFO", "no root - launching through the headset's own adb");
                Result.Companion companion15 = Result.INSTANCE;
                objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
                if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                    objM6775constructorimpl = null;
                }
                obj3 = objM6775constructorimpl;
                if (obj3 == null) {
                    AdbBin.INSTANCE.connect(context, "localhost:5555");
                    Result.Companion companion16 = Result.INSTANCE;
                    objM6775constructorimpl5 = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
                    if (Result.m6781isFailureimpl(objM6775constructorimpl5)) {
                        objM6775constructorimpl5 = null;
                    }
                    obj4 = objM6775constructorimpl5;
                } else {
                    obj4 = obj3;
                }
                if (obj4 != null) {
                    throw new Exception("headset adb not connected - pair in the ADB tab");
                }
                if (runner.suAliveViaAdb(context)) {
                    runner.log("OK", "root already live this boot - nothing to run");
                    runner.finish(0, r14, file, true);
                    return;
                }
                if (!runner.getQ2()) {
                }
                Result.Companion companion17 = Result.INSTANCE;
                objM6775constructorimpl2 = Result.m6775constructorimpl(TiramisuSettings.INSTANCE.load(context));
                if (Result.m6781isFailureimpl(objM6775constructorimpl2)) {
                    objM6775constructorimpl2 = null;
                }
                tiramisuSettings = (TiramisuSettings) objM6775constructorimpl2;
                if (tiramisuSettings != null) {
                    exploitChoice = tiramisuSettings.getExploitChoice();
                } else {
                    exploitChoice = null;
                }
                if (!Intrinsics.areEqual(exploitChoice, "fugu")) {
                }
                str3 = ((Runner) runner).libDir;
                if (str3 != null) {
                    file2 = new File(str3, runner.getEngineLib());
                } else {
                    file2 = null;
                }
                file3 = file2;
                if (file3 != null) {
                    str4 = "EXEC";
                    i2 = 3;
                    z3 = false;
                    c = 1;
                    runner.stageBootAnimationFiles(context, (String) obj4);
                    if (runner.getQ2()) {
                        runner.log(str4, "preflight: /data/local/tmp/" + runner.getEngineRemote() + " --preflight");
                        Result.Companion companion18 = Result.INSTANCE;
                        objM6775constructorimpl3 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "/data/local/tmp/" + runner.getEngineRemote() + " --preflight", 60).getOut());
                        if (Result.m6781isFailureimpl(objM6775constructorimpl3)) {
                            objM6775constructorimpl3 = "";
                        }
                        str6 = (String) objM6775constructorimpl3;
                        List<String> listLines5 = StringsKt.lines(str6);
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines5, 10));
                        it = listLines5.iterator();
                        while (it.hasNext()) {
                            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                        }
                        ArrayList arrayList7 = arrayList;
                        arrayList2 = new ArrayList();
                        while (r6.hasNext()) {
                            if (((String) obj6).length() > 0) {
                                r26 = c;
                            } else {
                                r26 = z3;
                            }
                            if (r26 != 0) {
                                arrayList2.add(obj6);
                            }
                        }
                        it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            runner.log(str4, (String) it2.next());
                        }
                        c2 = 2;
                        obj5 = null;
                        if (!StringsKt.contains$default(str6, "open /dev/kgsl-3d0: ok", z3, 2, (Object) null)) {
                            runner.log("ERR", "preflight failed - /dev/kgsl-3d0 not usable, not running the exploit");
                            finish$default(runner, 1, str, file, false, 8, null);
                            return;
                        }
                        runner.log("OK", "preflight passed - /dev/kgsl-3d0 usable");
                    } else {
                        c2 = 2;
                        obj5 = null;
                    }
                    AdbBin adbBin3 = AdbBin.INSTANCE;
                    String str18 = (String) obj4;
                    if (runner.getQ2()) {
                        str7 = "rm -f /data/local/tmp/q2.log /data/local/tmp/run-out.txt";
                    } else {
                        str7 = "rm -f /data/local/tmp/run-out.txt";
                    }
                    AdbBin.shell$default(adbBin3, context, str18, str7, 0, 8, null);
                    if (runner.getQ2()) {
                        str8 = "nohup /data/local/tmp/" + runner.getEngineRemote() + " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log >/dev/null 2>&1 &";
                    } else {
                        str8 = "nohup timeout 90 /data/local/tmp/" + runner.getEngineRemote() + " > /data/local/tmp/run-out.txt 2>&1 &";
                    }
                    Object obj10 = obj5;
                    str9 = str8;
                    i3 = i2;
                    z4 = z3;
                    str10 = str4;
                    r14 = 8;
                    AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, str9, 0, 8, null);
                    if (runner.getQ2()) {
                        str11 = "q2 engine dispatched - watching for the root shell";
                    } else {
                        str11 = "engine dispatched - watching output for 90s";
                    }
                    runner.log(str10, str11);
                    if (runner.getQ2()) {
                        listListOf = CollectionsKt.listOf(Q2Root.LOG_PATH);
                    } else {
                        listListOf = CollectionsKt.listOf("/data/local/tmp/run-out.txt");
                    }
                    list = listListOf;
                    iArr = new int[list.size()];
                    if (runner.getQ2()) {
                        String[] strArr5 = new String[i3];
                        strArr5[z4 ? 1 : 0] = "Q2ROOT_OK";
                        strArr5[c] = "root channel up";
                        strArr5[2] = "[sh] root shell ready";
                        listListOf2 = CollectionsKt.listOf((Object[]) strArr5);
                    } else {
                        String[] strArr6 = new String[2];
                        strArr6[z4 ? 1 : 0] = "caps=full root=1";
                        strArr6[c] = "stage complete";
                        listListOf2 = CollectionsKt.listOf((Object[]) strArr6);
                    }
                    list2 = listListOf2;
                    z5 = false;
                    if (runner.getQ2()) {
                        i4 = 780;
                    } else {
                        i4 = 150;
                    }
                    i5 = i4;
                    i6 = 1;
                    if (1 <= i5) {
                        while (true) {
                            if (runner.getQ2()) {
                                j = 500;
                            } else {
                                j = 400;
                            }
                            Thread.sleep(j);
                            size = list.size();
                            i7 = 0;
                            z6 = z5;
                            while (i7 < size) {
                                Result.Companion companion19 = Result.INSTANCE;
                                list4 = list;
                                str13 = str9;
                                objM6775constructorimpl4 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "cat " + list.get(i7) + " 2>/dev/null", 10).getOut());
                                if (Result.m6781isFailureimpl(objM6775constructorimpl4)) {
                                    objM6775constructorimpl4 = "";
                                }
                                str14 = (String) objM6775constructorimpl4;
                                List<String> listLines6 = StringsKt.lines(str14);
                                arrayList3 = new ArrayList();
                                while (r29.hasNext()) {
                                    if (!StringsKt.isBlank((String) obj8)) {
                                        arrayList3.add(obj8);
                                    }
                                }
                                arrayList4 = arrayList3;
                                while (iArr[i7] < arrayList4.size()) {
                                    int i10 = iArr[i7];
                                    iArr[i7] = i10 + 1;
                                    string = StringsKt.trim((CharSequence) arrayList4.get(i10)).toString();
                                    runner.log(str10, string);
                                    runner.setProgress(StringsKt.take(string, 80));
                                    list5 = list2;
                                    str14 = str14;
                                    if (list5 instanceof Collection) {
                                        it3 = list5.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                arrayList4 = arrayList4;
                                                iArr = iArr;
                                                c3 = 0;
                                                break;
                                            }
                                            it4 = it3;
                                            arrayList4 = arrayList4;
                                            str15 = string;
                                            list6 = list5;
                                            iArr = iArr;
                                            r9 = 0;
                                            if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                                c3 = c;
                                                break;
                                            }
                                            list5 = list6;
                                            iArr = iArr;
                                            it3 = it4;
                                            arrayList4 = arrayList4;
                                            string = str15;
                                        }
                                    } else {
                                        it3 = list5.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                arrayList4 = arrayList4;
                                                iArr = iArr;
                                                c3 = 0;
                                                break;
                                            }
                                            it4 = it3;
                                            arrayList4 = arrayList4;
                                            str15 = string;
                                            list6 = list5;
                                            iArr = iArr;
                                            r9 = 0;
                                            if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                                c3 = c;
                                                break;
                                            }
                                            list5 = list6;
                                            iArr = iArr;
                                            it3 = it4;
                                            arrayList4 = arrayList4;
                                            string = str15;
                                        }
                                    }
                                    if (c3 != 0) {
                                        z6 = true;
                                    }
                                }
                                i7++;
                                z4 = false;
                                iArr = iArr;
                                list = list4;
                                str9 = str13;
                            }
                            list3 = list;
                            iArr2 = iArr;
                            str12 = str9;
                            r9 = 0;
                            r9 = 0;
                            r9 = 0;
                            z7 = z4;
                            if (z6) {
                                if (!runner.getQ2()) {
                                    if (i6 % 5 != 0) {
                                    }
                                    if (runner.getQ2()) {
                                        if (i6 <= 240) {
                                            if (i6 != i5) {
                                                i6++;
                                                z5 = z6;
                                                z4 = z7 ? 1 : 0;
                                                iArr = iArr2;
                                                list = list3;
                                                str9 = str12;
                                            }
                                        } else if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 < 95) {
                                        if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                } else {
                                    if (i6 % 5 != 0) {
                                    }
                                    if (runner.getQ2()) {
                                        if (i6 <= 240) {
                                            if (i6 != i5) {
                                                i6++;
                                                z5 = z6;
                                                z4 = z7 ? 1 : 0;
                                                iArr = iArr2;
                                                list = list3;
                                                str9 = str12;
                                            }
                                        } else if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 < 95) {
                                        if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                }
                            }
                            z5 = z6;
                            r14 = size;
                            break;
                        }
                    }
                    r9 = 0;
                    z7 = z4 ? 1 : 0;
                    if (runner.getQ2()) {
                        if (z5) {
                            r8 = z7;
                        } else {
                            r8 = c;
                        }
                        runner.finish(r8, str, file, z5);
                        return;
                    }
                    if (!z5) {
                        if (!Q2Root.INSTANCE.alive()) {
                            runner.log("ERR", "root channel never came up - reboot and try again");
                            finish$default(runner, 1, str, file, false, 8, null);
                            return;
                        }
                    }
                    if (runner.runSuStageViaQ2Channel()) {
                        r6 = z7;
                    } else {
                        r6 = z7;
                    }
                    r1 = r6;
                    if (r1 != 0) {
                        runner.log("OK", "SukiSU su live - root via the manager");
                    } else {
                        runner.log("ERR", "su stage did not bring SukiSU up");
                    }
                    if (r1 != 0) {
                        r7 = z7;
                    } else {
                        r7 = c;
                    }
                    runner.finish(r7, str, file, r1);
                    return;
                }
                if (file3.isFile()) {
                    String absolutePath2 = file3.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    AdbBin.INSTANCE.push(context, (String) obj4, absolutePath2, "/data/local/tmp/" + runner.getEngineRemote());
                    str4 = "EXEC";
                    c = 1;
                    z3 = false;
                    i2 = 3;
                    AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, "chmod 755 /data/local/tmp/" + runner.getEngineRemote(), 0, 8, null);
                    if (runner.getQ2()) {
                        str5 = "q2 engine pushed as " + runner.getEngineRemote();
                    } else {
                        str5 = "engine pushed";
                    }
                    runner.log(str4, str5);
                } else {
                    str4 = "EXEC";
                    i2 = 3;
                    z3 = false;
                    c = 1;
                }
                runner.stageBootAnimationFiles(context, (String) obj4);
                if (runner.getQ2()) {
                    runner.log(str4, "preflight: /data/local/tmp/" + runner.getEngineRemote() + " --preflight");
                    Result.Companion companion110 = Result.INSTANCE;
                    objM6775constructorimpl3 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "/data/local/tmp/" + runner.getEngineRemote() + " --preflight", 60).getOut());
                    if (Result.m6781isFailureimpl(objM6775constructorimpl3)) {
                        objM6775constructorimpl3 = "";
                    }
                    str6 = (String) objM6775constructorimpl3;
                    List<String> listLines7 = StringsKt.lines(str6);
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listLines7, 10));
                    it = listLines7.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                    }
                    ArrayList arrayList8 = arrayList;
                    arrayList2 = new ArrayList();
                    while (r6.hasNext()) {
                        if (((String) obj6).length() > 0) {
                            r26 = c;
                        } else {
                            r26 = z3;
                        }
                        if (r26 != 0) {
                            arrayList2.add(obj6);
                        }
                    }
                    it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        runner.log(str4, (String) it2.next());
                    }
                    c2 = 2;
                    obj5 = null;
                    if (!StringsKt.contains$default(str6, "open /dev/kgsl-3d0: ok", z3, 2, (Object) null)) {
                        runner.log("ERR", "preflight failed - /dev/kgsl-3d0 not usable, not running the exploit");
                        finish$default(runner, 1, str, file, false, 8, null);
                        return;
                    }
                    runner.log("OK", "preflight passed - /dev/kgsl-3d0 usable");
                } else {
                    c2 = 2;
                    obj5 = null;
                }
                AdbBin adbBin4 = AdbBin.INSTANCE;
                String str19 = (String) obj4;
                if (runner.getQ2()) {
                    str7 = "rm -f /data/local/tmp/q2.log /data/local/tmp/run-out.txt";
                } else {
                    str7 = "rm -f /data/local/tmp/run-out.txt";
                }
                AdbBin.shell$default(adbBin4, context, str19, str7, 0, 8, null);
                if (runner.getQ2()) {
                    str8 = "nohup /data/local/tmp/" + runner.getEngineRemote() + " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log >/dev/null 2>&1 &";
                } else {
                    str8 = "nohup timeout 90 /data/local/tmp/" + runner.getEngineRemote() + " > /data/local/tmp/run-out.txt 2>&1 &";
                }
                Object obj11 = obj5;
                str9 = str8;
                i3 = i2;
                z4 = z3;
                str10 = str4;
                r14 = 8;
                AdbBin.shell$default(AdbBin.INSTANCE, context, (String) obj4, str9, 0, 8, null);
                if (runner.getQ2()) {
                    str11 = "q2 engine dispatched - watching for the root shell";
                } else {
                    str11 = "engine dispatched - watching output for 90s";
                }
                runner.log(str10, str11);
                if (runner.getQ2()) {
                    listListOf = CollectionsKt.listOf(Q2Root.LOG_PATH);
                } else {
                    listListOf = CollectionsKt.listOf("/data/local/tmp/run-out.txt");
                }
                list = listListOf;
                iArr = new int[list.size()];
                if (runner.getQ2()) {
                    String[] strArr7 = new String[i3];
                    strArr7[z4 ? 1 : 0] = "Q2ROOT_OK";
                    strArr7[c] = "root channel up";
                    strArr7[2] = "[sh] root shell ready";
                    listListOf2 = CollectionsKt.listOf((Object[]) strArr7);
                } else {
                    String[] strArr8 = new String[2];
                    strArr8[z4 ? 1 : 0] = "caps=full root=1";
                    strArr8[c] = "stage complete";
                    listListOf2 = CollectionsKt.listOf((Object[]) strArr8);
                }
                list2 = listListOf2;
                z5 = false;
                if (runner.getQ2()) {
                    i4 = 780;
                } else {
                    i4 = 150;
                }
                i5 = i4;
                i6 = 1;
                if (1 <= i5) {
                    while (true) {
                        if (runner.getQ2()) {
                            j = 500;
                        } else {
                            j = 400;
                        }
                        Thread.sleep(j);
                        size = list.size();
                        i7 = 0;
                        z6 = z5;
                        while (i7 < size) {
                            Result.Companion companion111 = Result.INSTANCE;
                            list4 = list;
                            str13 = str9;
                            objM6775constructorimpl4 = Result.m6775constructorimpl(AdbBin.INSTANCE.shell(context, (String) obj4, "cat " + list.get(i7) + " 2>/dev/null", 10).getOut());
                            if (Result.m6781isFailureimpl(objM6775constructorimpl4)) {
                                objM6775constructorimpl4 = "";
                            }
                            str14 = (String) objM6775constructorimpl4;
                            List<String> listLines8 = StringsKt.lines(str14);
                            arrayList3 = new ArrayList();
                            while (r29.hasNext()) {
                                if (!StringsKt.isBlank((String) obj8)) {
                                    arrayList3.add(obj8);
                                }
                            }
                            arrayList4 = arrayList3;
                            while (iArr[i7] < arrayList4.size()) {
                                int i11 = iArr[i7];
                                iArr[i7] = i11 + 1;
                                string = StringsKt.trim((CharSequence) arrayList4.get(i11)).toString();
                                runner.log(str10, string);
                                runner.setProgress(StringsKt.take(string, 80));
                                list5 = list2;
                                str14 = str14;
                                if (list5 instanceof Collection) {
                                    it3 = list5.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            arrayList4 = arrayList4;
                                            iArr = iArr;
                                            c3 = 0;
                                            break;
                                        }
                                        it4 = it3;
                                        arrayList4 = arrayList4;
                                        str15 = string;
                                        list6 = list5;
                                        iArr = iArr;
                                        r9 = 0;
                                        if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                            c3 = c;
                                            break;
                                        }
                                        list5 = list6;
                                        iArr = iArr;
                                        it3 = it4;
                                        arrayList4 = arrayList4;
                                        string = str15;
                                    }
                                } else {
                                    it3 = list5.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            arrayList4 = arrayList4;
                                            iArr = iArr;
                                            c3 = 0;
                                            break;
                                        }
                                        it4 = it3;
                                        arrayList4 = arrayList4;
                                        str15 = string;
                                        list6 = list5;
                                        iArr = iArr;
                                        r9 = 0;
                                        if (StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                            c3 = c;
                                            break;
                                        }
                                        list5 = list6;
                                        iArr = iArr;
                                        it3 = it4;
                                        arrayList4 = arrayList4;
                                        string = str15;
                                    }
                                }
                                if (c3 != 0) {
                                    z6 = true;
                                }
                            }
                            i7++;
                            z4 = false;
                            iArr = iArr;
                            list = list4;
                            str9 = str13;
                        }
                        list3 = list;
                        iArr2 = iArr;
                        str12 = str9;
                        r9 = 0;
                        r9 = 0;
                        r9 = 0;
                        z7 = z4;
                        if (z6) {
                            if (!runner.getQ2()) {
                                if (i6 % 5 != 0) {
                                }
                                if (runner.getQ2()) {
                                    if (i6 <= 240) {
                                        if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                } else if (i6 < 95) {
                                    if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                } else if (i6 != i5) {
                                    i6++;
                                    z5 = z6;
                                    z4 = z7 ? 1 : 0;
                                    iArr = iArr2;
                                    list = list3;
                                    str9 = str12;
                                }
                            } else {
                                if (i6 % 5 != 0) {
                                }
                                if (runner.getQ2()) {
                                    if (i6 <= 240) {
                                        if (i6 != i5) {
                                            i6++;
                                            z5 = z6;
                                            z4 = z7 ? 1 : 0;
                                            iArr = iArr2;
                                            list = list3;
                                            str9 = str12;
                                        }
                                    } else if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                } else if (i6 < 95) {
                                    if (i6 != i5) {
                                        i6++;
                                        z5 = z6;
                                        z4 = z7 ? 1 : 0;
                                        iArr = iArr2;
                                        list = list3;
                                        str9 = str12;
                                    }
                                } else if (i6 != i5) {
                                    i6++;
                                    z5 = z6;
                                    z4 = z7 ? 1 : 0;
                                    iArr = iArr2;
                                    list = list3;
                                    str9 = str12;
                                }
                            }
                        }
                        z5 = z6;
                        r14 = size;
                        break;
                    }
                }
                r9 = 0;
                z7 = z4 ? 1 : 0;
                if (runner.getQ2()) {
                    if (z5) {
                        r8 = z7;
                    } else {
                        r8 = c;
                    }
                    runner.finish(r8, str, file, z5);
                    return;
                }
                if (!z5) {
                    if (!Q2Root.INSTANCE.alive()) {
                        runner.log("ERR", "root channel never came up - reboot and try again");
                        finish$default(runner, 1, str, file, false, 8, null);
                        return;
                    }
                }
                if (runner.runSuStageViaQ2Channel()) {
                    r6 = z7;
                } else {
                    r6 = z7;
                }
                r1 = r6;
                if (r1 != 0) {
                    runner.log("OK", "SukiSU su live - root via the manager");
                } else {
                    runner.log("ERR", "su stage did not bring SukiSU up");
                }
                if (r1 != 0) {
                    r7 = z7;
                } else {
                    r7 = c;
                }
                runner.finish(r7, str, file, r1);
                return;
            }
            if (runner.getQ2()) {
                if (runner.suAliveViaAdb(context)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                    str2 = "SukiSU su already live this boot - nothing to run";
                } else {
                    str2 = "su is up but did not answer over adb";
                }
                runner.log("OK", str2);
                if (z2) {
                    i = 0;
                } else {
                    i = 1;
                }
                runner.finish(i, r14, file, z2);
                return;
            }
            runner.log("INFO", "root present - relaying run through su");
            ProcessBuilder processBuilder2 = new ProcessBuilder("/system/bin/sh", "-c", "exec su 2000 -c exec " + runner.getBin().getAbsolutePath());
            processBuilder2.redirectErrorStream(true);
            Process processStart3 = processBuilder2.start();
            ((Runner) runner).proc = processStart3;
            InputStream inputStream2 = processStart3.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
            inputStreamReader = new InputStreamReader(inputStream2, Charsets.UTF_8);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            TextStreamsKt.forEachLine(bufferedReader, new Function1() { // from class: tir.am.root.Runner$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj12) {
                    return Runner.startInner$lambda$25$lambda$13(this.f$0, (String) obj12);
                }
            });
            int iWaitFor2 = processStart3.waitFor();
            ((Runner) runner).proc = null;
            obj = null;
            finish$default(runner, iWaitFor2, str, file, false, 8, null);
            return;
            obj2 = obj;
            r9 = obj2;
            r14 = "ERR";
        }
        ((Runner) runner).proc = r9;
        message = e.getMessage();
        if (message == null) {
            message = "runner crashed";
        }
        runner.setError(message);
        runner.setPhase(Phase.FAILED);
        String message7 = e.getMessage();
        runner.log(r14, message7 != null ? message7 : "runner crashed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startInner$lambda$25$lambda$13(Runner this$0, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        String trimmed = StringsKt.trim((CharSequence) line).toString();
        if (trimmed.length() > 0) {
            this$0.setProgress(trimmed);
            this$0.log("EXEC", trimmed);
        }
        return Unit.INSTANCE;
    }

    private final boolean runSuStageViaQ2Channel() throws InterruptedException, IOException {
        log("EXEC", "bootstrapping SukiSU through the root channel");
        Q2Root.INSTANCE.exec("setsid /data/local/tmp/.tiramisu/tiramisu-root > /data/local/tmp/.tiramisu/stage-out.txt 2>&1 </dev/null &", 2500);
        int shown = 0;
        for (int i = 1; i < 361; i++) {
            Thread.sleep(500L);
            String out = Q2Root.INSTANCE.exec("cat /data/local/tmp/.tiramisu/stage-out.txt 2>/dev/null", 6000);
            if (out == null) {
                out = "";
            }
            if (StringsKt.isBlank(out)) {
                if (i % 10 == 0) {
                    log("EXEC", "waiting for the su stage...");
                }
            } else {
                Iterable $this$filter$iv = StringsKt.lines(out);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (!StringsKt.isBlank(it)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List lines = (List) destination$iv$iv;
                while (shown < lines.size()) {
                    int shown2 = shown + 1;
                    String line = StringsKt.trim((CharSequence) lines.get(shown)).toString();
                    log("STAGE", line);
                    setProgress(StringsKt.take(line, 80));
                    shown = shown2;
                }
                String joined = CollectionsKt.joinToString$default(lines, "\n", null, null, 0, null, null, 62, null);
                if (StringsKt.contains$default((CharSequence) joined, (CharSequence) "[+] tiramisu stage complete", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) joined, (CharSequence) "tiramisu stage complete", false, 2, (Object) null)) {
                    log("OK", "SukiSU stage complete");
                    return true;
                }
                if (StringsKt.contains$default((CharSequence) joined, (CharSequence) "SU_DOWN", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) joined, (CharSequence) "tiramisu root stage failed", false, 2, (Object) null)) {
                    log("ERR", "su stage reported failure - see the stage log");
                    return false;
                }
            }
        }
        log("ERR", "su stage did not finish in time");
        return false;
    }

    private final void pushAsset(Context context, String serial, String asset, String remote) throws IOException {
        File dir = new File(context.getFilesDir(), "fugu-staging");
        dir.mkdirs();
        File local = new File(dir, StringsKt.substringAfterLast$default(asset, '/', (String) null, 2, (Object) null));
        InputStream inputStreamOpen = context.getAssets().open(asset);
        try {
            InputStream input = inputStreamOpen;
            FileOutputStream fileOutputStream = new FileOutputStream(local);
            try {
                FileOutputStream output = fileOutputStream;
                Intrinsics.checkNotNull(input);
                ByteStreamsKt.copyTo$default(input, output, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpen, null);
                AdbBin adbBin = AdbBin.INSTANCE;
                String absolutePath = local.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                adbBin.push(context, serial, absolutePath, remote);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(inputStreamOpen, th4);
                            throw th5;
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private final void runFuguExploit(Context context, String serial, String bootId, File marker) {
        List listEmptyList;
        Object obj;
        Object objM6775constructorimpl;
        Collection destination$iv$iv;
        try {
            String inc = StringsKt.trim((CharSequence) AdbBin.INSTANCE.shell(context, serial, "getprop ro.build.version.incremental", 10).getOut()).toString();
            String[] list = context.getAssets().list("fugu/targets");
            if (list != null) {
                Collection destination$iv$iv2 = new ArrayList();
                String[] strArr = list;
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String it = strArr[i];
                    Intrinsics.checkNotNull(it);
                    String[] strArr2 = list;
                    String[] strArr3 = strArr;
                    int i2 = length;
                    if (StringsKt.endsWith$default(it, ".json", false, 2, (Object) null)) {
                        destination$iv$iv = destination$iv$iv2;
                        destination$iv$iv.add(it);
                    } else {
                        destination$iv$iv = destination$iv$iv2;
                    }
                    i++;
                    destination$iv$iv2 = destination$iv$iv;
                    length = i2;
                    list = strArr2;
                    strArr = strArr3;
                }
                listEmptyList = (List) destination$iv$iv2;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List names = listEmptyList;
            List $this$firstOrNull$iv = names;
            int $i$f$firstOrNull = 0;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it2.next();
                String it3 = (String) element$iv;
                Intrinsics.checkNotNull(it3);
                Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                int $i$f$firstOrNull2 = $i$f$firstOrNull;
                Iterator it4 = it2;
                List names2 = names;
                if (StringsKt.endsWith$default(StringsKt.removeSuffix(it3, (CharSequence) ".json"), "_" + inc, false, 2, (Object) null)) {
                    obj = element$iv;
                    break;
                }
                $this$firstOrNull$iv = $this$firstOrNull$iv2;
                $i$f$firstOrNull = $i$f$firstOrNull2;
                it2 = it4;
                names = names2;
            }
            String match = (String) obj;
            if (match == null) {
                log("ERR", "fugu: no target for build " + inc);
                finish$default(this, 1, bootId, marker, false, 8, null);
                return;
            }
            String target = StringsKt.removeSuffix(match, (CharSequence) ".json");
            log("EXEC", "fugu: target " + target);
            pushAsset(context, serial, "fugu/fugu", "/data/local/tmp/fugu/fugu");
            pushAsset(context, serial, "fugu/run.sh", "/data/local/tmp/fugu/run.sh");
            pushAsset(context, serial, "fugu/e2e.dex", "/data/local/tmp/e2e.dex");
            pushAsset(context, serial, "fugu/dfpoison", "/data/local/tmp/dfpoison");
            pushAsset(context, serial, "fugu/targets/" + match, "/data/local/tmp/fugu/targets/" + match);
            pushAsset(context, serial, "fugu/targets/" + target + "/init.insmod.cfg", "/data/local/tmp/fugu/targets/" + target + "/init.insmod.cfg");
            pushAsset(context, serial, "fugu/targets/" + target + "/rdbg.ko", "/data/local/tmp/fugu/targets/" + target + "/rdbg.ko");
            AdbBin.INSTANCE.shell(context, serial, "chmod 755 /data/local/tmp/fugu/fugu /data/local/tmp/dfpoison", 10);
            log("EXEC", "fugu: running exploit");
            AdbBin.Res r = AdbBin.INSTANCE.shell(context, serial, "sh /data/local/tmp/fugu/run.sh", 240);
            Iterable<String> $this$forEach$iv = StringsKt.lines(r.getOut());
            for (String it5 : $this$forEach$iv) {
                if (true ^ StringsKt.isBlank(it5)) {
                    log("FUGU", StringsKt.trim((CharSequence) it5).toString());
                }
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Runner runner = this;
                objM6775constructorimpl = Result.m6775constructorimpl(Boolean.valueOf(StringsKt.contains$default((CharSequence) AdbBin.INSTANCE.shell(context, serial, "id", 10).getOut(), (CharSequence) "uid=0", false, 2, (Object) null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                objM6775constructorimpl = false;
            }
            boolean rootedNow = ((Boolean) objM6775constructorimpl).booleanValue();
            try {
                finish(rootedNow ? 0 : 1, bootId, marker, rootedNow);
                return;
            } catch (Throwable th2) {
                t = th2;
            }
        } catch (Throwable th3) {
            t = th3;
        }
        log("ERR", "fugu failed: " + t.getMessage());
        finish$default(this, 1, bootId, marker, false, 8, null);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final void stageBootAnimationFiles(Context context, String serial) {
        Object objM6775constructorimpl;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        try {
            Result.Companion companion = Result.INSTANCE;
            Runner runner = this;
            objM6775constructorimpl = Result.m6775constructorimpl(TiramisuSettings.INSTANCE.load(context));
        } catch (Throwable th5) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th5));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        TiramisuSettings settings = (TiramisuSettings) objM6775constructorimpl;
        if (settings == null) {
            return;
        }
        if (!settings.getBootAnimMount()) {
            AdbBin.INSTANCE.shell(context, serial, "rm -f /data/local/tmp/.tiramisu/bootanim_on /data/local/tmp/meta-horizonos.glb /data/local/tmp/bootanimation.sh", 10);
            return;
        }
        try {
            File local = new File(context.getFilesDir(), "bootanim-staging");
            local.mkdirs();
            try {
                String animAsset = Intrinsics.areEqual(settings.getBootAnim(), "old_quest") ? "bootanim/old-quest.glb" : "bootanim/tiramisu.glb";
                File animLocal = new File(local, "meta-horizonos.glb");
                File soundLocal = new File(local, "StartupSoundOverlay.apk");
                File scriptLocal = new File(local, "bootanimation.sh");
                InputStream inputStreamOpen = context.getAssets().open(animAsset);
                try {
                    try {
                        InputStream input = inputStreamOpen;
                        FileOutputStream fileOutputStream = new FileOutputStream(animLocal);
                        try {
                            FileOutputStream output = fileOutputStream;
                            Intrinsics.checkNotNull(input);
                            try {
                                ByteStreamsKt.copyTo$default(input, output, 0, 2, null);
                                CloseableKt.closeFinally(fileOutputStream, null);
                                CloseableKt.closeFinally(inputStreamOpen, null);
                                InputStream inputStreamOpen2 = context.getAssets().open("bootanim/sound.apk");
                                try {
                                    InputStream input2 = inputStreamOpen2;
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(soundLocal);
                                    try {
                                        FileOutputStream output2 = fileOutputStream2;
                                        Intrinsics.checkNotNull(input2);
                                        try {
                                            ByteStreamsKt.copyTo$default(input2, output2, 0, 2, null);
                                            CloseableKt.closeFinally(fileOutputStream2, null);
                                            CloseableKt.closeFinally(inputStreamOpen2, null);
                                            InputStream inputStreamOpen3 = context.getAssets().open("scripts/bootanimation.sh");
                                            try {
                                                InputStream input3 = inputStreamOpen3;
                                                FileOutputStream fileOutputStream3 = new FileOutputStream(scriptLocal);
                                                try {
                                                    FileOutputStream output3 = fileOutputStream3;
                                                    Intrinsics.checkNotNull(input3);
                                                    try {
                                                        ByteStreamsKt.copyTo$default(input3, output3, 0, 2, null);
                                                        CloseableKt.closeFinally(fileOutputStream3, null);
                                                        CloseableKt.closeFinally(inputStreamOpen3, null);
                                                        AdbBin adbBin = AdbBin.INSTANCE;
                                                        String absolutePath = animLocal.getAbsolutePath();
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                        adbBin.push(context, serial, absolutePath, "/data/local/tmp/meta-horizonos.glb");
                                                        AdbBin adbBin2 = AdbBin.INSTANCE;
                                                        String absolutePath2 = soundLocal.getAbsolutePath();
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                                        adbBin2.push(context, serial, absolutePath2, "/data/local/tmp/StartupSoundOverlay.apk");
                                                        AdbBin adbBin3 = AdbBin.INSTANCE;
                                                        String absolutePath3 = scriptLocal.getAbsolutePath();
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                                                        adbBin3.push(context, serial, absolutePath3, "/data/local/tmp/bootanimation.sh");
                                                        File flagLocal = new File(local, "bootanim_on");
                                                        FilesKt.writeText$default(flagLocal, DiskLruCache.VERSION, null, 2, null);
                                                        AdbBin adbBin4 = AdbBin.INSTANCE;
                                                        String absolutePath4 = flagLocal.getAbsolutePath();
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                                                        adbBin4.push(context, serial, absolutePath4, "/data/local/tmp/.tiramisu/bootanim_on");
                                                        log("EXEC", "boot animation staged");
                                                    } catch (Throwable th6) {
                                                        th4 = th6;
                                                        try {
                                                            throw th4;
                                                        } catch (Throwable th7) {
                                                            CloseableKt.closeFinally(fileOutputStream3, th4);
                                                            throw th7;
                                                        }
                                                    }
                                                } catch (Throwable th8) {
                                                    th4 = th8;
                                                }
                                            } catch (Throwable th9) {
                                                try {
                                                    throw th9;
                                                } catch (Throwable th10) {
                                                    CloseableKt.closeFinally(inputStreamOpen3, th9);
                                                    throw th10;
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th3 = th11;
                                            try {
                                                throw th3;
                                            } catch (Throwable th12) {
                                                CloseableKt.closeFinally(fileOutputStream2, th3);
                                                throw th12;
                                            }
                                        }
                                    } catch (Throwable th13) {
                                        th3 = th13;
                                    }
                                } catch (Throwable th14) {
                                    try {
                                        throw th14;
                                    } catch (Throwable th15) {
                                        CloseableKt.closeFinally(inputStreamOpen2, th14);
                                        throw th15;
                                    }
                                }
                            } catch (Throwable th16) {
                                th2 = th16;
                                try {
                                    throw th2;
                                } catch (Throwable th17) {
                                    CloseableKt.closeFinally(fileOutputStream, th2);
                                    throw th17;
                                }
                            }
                        } catch (Throwable th18) {
                            th2 = th18;
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        try {
                            throw th;
                        } catch (Throwable th20) {
                            CloseableKt.closeFinally(inputStreamOpen, th);
                            throw th20;
                        }
                    }
                } catch (Throwable th21) {
                    th = th21;
                    throw th;
                }
            } catch (Throwable th22) {
                t = th22;
                log("WARN", "boot animation staging skipped: " + t.getMessage());
            }
        } catch (Throwable th23) {
            t = th23;
        }
    }

    private final void finish(int code, String bootId, File marker, boolean adbVerified) {
        if (code == 0 && (adbVerified || verifyRoot())) {
            FilesKt.writeText$default(marker, bootId, null, 2, null);
            setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
            setPhase(Phase.DONE);
            setRooted(true);
            RootState.INSTANCE.setRooted(true);
            log("OK", "ROOT VERIFIED - " + getDetail());
            Tweaks.INSTANCE.applyEnabled();
            return;
        }
        setError("su did not come up - reboot and try again");
        FilesKt.writeText$default(marker, bootId, null, 2, null);
        setPhase(Phase.FAILED);
        log("ERR", "run failed - su did not answer");
    }

    static /* synthetic */ void finish$default(Runner runner, int i, String str, File file, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        runner.finish(i, str, file, z);
    }

    public final void cancel() {
        Process p = this.proc;
        if (p == null) {
            return;
        }
        p.destroy();
        this.proc = null;
        setPhase(Phase.CANCELLED);
        log("WARN", "runner cancelled");
    }

    public final boolean ensureStaged(Context context) {
        Object objM6775constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.libDir;
        if (str == null) {
            str = context.getApplicationInfo().nativeLibraryDir;
        }
        this.libDir = str;
        boolean staged = getQ2() ? true : stageAssets(context);
        String it = this.libDir;
        File engine = it != null ? new File(it, getEngineLib()) : null;
        if (engine != null && engine.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Runner runner = this;
                objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
            }
            String serial = (String) (Result.m6781isFailureimpl(objM6775constructorimpl) ? null : objM6775constructorimpl);
            if (serial != null) {
                AdbBin adbBin = AdbBin.INSTANCE;
                String absolutePath = engine.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                adbBin.push(context, serial, absolutePath, "/data/local/tmp/" + getEngineRemote());
                AdbBin.shell$default(AdbBin.INSTANCE, context, serial, "chmod 755 /data/local/tmp/" + getEngineRemote(), 0, 8, null);
            }
        }
        return staged;
    }

    public final boolean markerLive() {
        Context it = Tweaks.INSTANCE.getAppContext();
        if (it != null) {
            return suAliveViaAdb(it);
        }
        return false;
    }

    public final boolean moduleLoaded() {
        try {
            return StringsKt.contains$default((CharSequence) FilesKt.readText$default(new File("/proc/modules"), null, 1, null), (CharSequence) "kernelsu", false, 2, (Object) null);
        } catch (Exception e) {
            return false;
        }
    }

    public final void reset() {
        setPhase(Phase.IDLE);
        setError(null);
        setProgress("");
        setNeedForce(null);
    }

    /* JADX INFO: compiled from: Runner.kt */
    @Metadata(m71d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m72d2 = {"Ltir/am/root/Runner$Companion;", "", "<init>", "()V", "instance", "Ltir/am/root/Runner;", "getInstance", "()Ltir/am/root/Runner;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Runner getInstance() {
            return Runner.instance;
        }
    }
}
