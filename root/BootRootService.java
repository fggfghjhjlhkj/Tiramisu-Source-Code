package tir.p008am.root;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import tir.p008am.RootState;
import tir.p008am.TiramisuSettings;

/* JADX INFO: compiled from: BootRootService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\"\u0010\u0014\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020 H\u0002J\"\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\b\b\u0002\u0010'\u001a\u00020\u0015H\u0002J\u0010\u0010(\u001a\u00020 2\u0006\u0010%\u001a\u00020\u001cH\u0002J\n\u0010)\u001a\u0004\u0018\u00010\u001cH\u0002J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0+H\u0002J&\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010-\u001a\u00020\f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00130/H\u0002J\n\u00100\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u00101\u001a\u00020\u0013H\u0002R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m72d2 = {"Ltir/am/root/BootRootService;", "Landroid/app/Service;", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "wake", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "lastKick", "", "lastToggle", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "", "onStartCommand", "", "flags", "startId", "onDestroy", "note", "Landroid/app/Notification;", "title", "", "text", "updateNote", "canWriteSecure", "", "wirelessOn", "setWireless", DebugKt.DEBUG_PROPERTY_VALUE_ON, "sh", "serial", "cmd", "timeoutSec", "suAlive", "serialAfterConnect", "connectEndpoints", "", "awaitSerial", "timeoutMs", "onProgress", "Lkotlin/Function1;", "recoverLink", "run", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class BootRootService extends Service {
    public static final String ACTION_RUN = "tir.am.root.action.BOOT_RUN";
    private static final String CHANNEL = "boot-root";
    private static final int NOTE_ID = 42;
    private static final String PID_FILE = "/data/local/tmp/.tiramisu/boot.pid";
    private static final String RUN_OUT = "/data/local/tmp/run-out.txt";
    private static final String STAGE = "/data/local/tmp/.tiramisu";
    private static final long WINDOW_MS = 1500000;
    private static volatile boolean active;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private long lastKick;
    private long lastToggle;
    private PowerManager.WakeLock wake;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BootRootService.kt */
    @Metadata(m71d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m72d2 = {"Ltir/am/root/BootRootService$Companion;", "", "<init>", "()V", "ACTION_RUN", "", "CHANNEL", "NOTE_ID", "", "WINDOW_MS", "", "STAGE", "RUN_OUT", "PID_FILE", "active", "", "getActive", "()Z", "setActive", "(Z)V", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getActive() {
            return BootRootService.active;
        }

        public final void setActive(boolean z) {
            BootRootService.active = z;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        nm.createNotificationChannel(new NotificationChannel(CHANNEL, "root on boot", 2));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null || !Intrinsics.areEqual(intent.getAction(), ACTION_RUN)) {
            stopSelf();
            return 2;
        }
        if (!TiramisuSettings.INSTANCE.load(this).getRootOnBoot()) {
            stopSelf();
            return 2;
        }
        if (active) {
            stopSelf();
            return 2;
        }
        active = true;
        startForeground(42, note("root on boot", "preparing this boot's run"));
        try {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager pm = (PowerManager) systemService;
            PowerManager.WakeLock $this$onStartCommand_u24lambda_u240 = pm.newWakeLock(1, "tiramisu:boot");
            $this$onStartCommand_u24lambda_u240.setReferenceCounted(false);
            $this$onStartCommand_u24lambda_u240.acquire(1800000L);
            this.wake = $this$onStartCommand_u24lambda_u240;
        } catch (Throwable th) {
        }
        this.io.execute(new Runnable() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.run();
            }
        });
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    @Override // android.app.Service
    public void onDestroy() {
        boolean z;
        Unit unit;
        PowerManager.WakeLock wakeLock = this.wake;
        if (wakeLock != null) {
            z = wakeLock.isHeld();
        }
        if (z) {
            try {
                Result.Companion companion = Result.INSTANCE;
                BootRootService $this$onDestroy_u24lambda_u242 = this;
                PowerManager.WakeLock wakeLock2 = $this$onDestroy_u24lambda_u242.wake;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m6775constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m6775constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.io.shutdown();
        active = false;
        super.onDestroy();
    }

    private final Notification note(String title, String text) {
        Notification notificationBuild = new Notification.Builder(this, CHANNEL).setSmallIcon(getApplicationInfo().icon).setContentTitle(title).setContentText(text).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void updateNote(String title, String text) {
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$updateNote_u24lambda_u243 = this;
            Object systemService = $this$updateNote_u24lambda_u243.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify(42, $this$updateNote_u24lambda_u243.note(title, text));
            Result.m6775constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final boolean canWriteSecure() {
        return checkSelfPermission(AdbWifi.PERM) == 0;
    }

    private final boolean wirelessOn() {
        Object objM6775constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$wirelessOn_u24lambda_u244 = this;
            boolean z = true;
            if (Settings.Global.getInt($this$wirelessOn_u24lambda_u244.getContentResolver(), "adb_wifi_enabled", 0) != 1) {
                z = false;
            }
            objM6775constructorimpl = Result.m6775constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = false;
        }
        return ((Boolean) objM6775constructorimpl).booleanValue();
    }

    private final void setWireless(boolean on) {
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$setWireless_u24lambda_u245 = this;
            Result.m6775constructorimpl(Boolean.valueOf(Settings.Global.putInt($this$setWireless_u24lambda_u245.getContentResolver(), "adb_wifi_enabled", on ? 1 : 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
    }

    static /* synthetic */ String sh$default(BootRootService bootRootService, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 20;
        }
        return bootRootService.m127sh(str, str2, i);
    }

    /* JADX INFO: renamed from: sh */
    private final String m127sh(String serial, String cmd, int timeoutSec) {
        Object objM6775constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$sh_u24lambda_u246 = this;
            objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.shell($this$sh_u24lambda_u246, serial, cmd, timeoutSec).getOut());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = "";
        }
        return (String) objM6775constructorimpl;
    }

    private final boolean suAlive(String serial) {
        for (String su : CollectionsKt.listOf((Object[]) new String[]{"su", "/data/local/tmp/su"})) {
            if (StringsKt.contains$default((CharSequence) m127sh(serial, su + " -c id 2>/dev/null", 20), (CharSequence) "uid=0", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final String serialAfterConnect() {
        String devs = AdbBin.INSTANCE.devices(this).getOut();
        return AdbBin.INSTANCE.firstSerial(devs);
    }

    private final List<String> connectEndpoints() {
        int i = 0;
        List eps = CollectionsKt.mutableListOf("localhost:5555");
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$connectEndpoints_u24lambda_u2410 = this;
            String mdns = AdbBin.INSTANCE.mdnsServices($this$connectEndpoints_u24lambda_u2410).getOut();
            Sequence $this$forEach$iv = SequencesKt.filter(StringsKt.lineSequence(mdns), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BootRootService.connectEndpoints$lambda$10$lambda$7((String) obj));
                }
            });
            for (Object element$iv : $this$forEach$iv) {
                String line = (String) element$iv;
                Sequence $this$forEach$iv2 = Regex.findAll$default(new Regex("\\d+\\.\\d+\\.\\d+\\.\\d+:\\d+"), line, i, 2, null);
                for (Object element$iv2 : $this$forEach$iv2) {
                    MatchResult it = (MatchResult) element$iv2;
                    eps.add(it.getValue());
                }
                i = 0;
            }
            Result.m6775constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        return CollectionsKt.distinct(eps);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean connectEndpoints$lambda$10$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) "_adb-tls-connect", false, 2, (Object) null);
    }

    private final String awaitSerial(long timeoutMs, Function1<? super String, Unit> onProgress) throws InterruptedException {
        long started = SystemClock.elapsedRealtime();
        while (active && SystemClock.elapsedRealtime() - started < timeoutMs) {
            for (String ep : connectEndpoints()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BootRootService $this$awaitSerial_u24lambda_u2411 = this;
                    Result.m6775constructorimpl(AdbBin.INSTANCE.connect($this$awaitSerial_u24lambda_u2411, ep));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m6775constructorimpl(ResultKt.createFailure(th));
                }
                String serial = serialAfterConnect();
                if (serial != null) {
                    return serial;
                }
            }
            long now = SystemClock.elapsedRealtime();
            if (canWriteSecure()) {
                if (now - this.lastKick > 4000 && !wirelessOn()) {
                    setWireless(true);
                    this.lastKick = now;
                    onProgress.invoke("wireless debugging re-enabled");
                }
                if (now - this.lastToggle > 15000 && wirelessOn()) {
                    setWireless(false);
                    Thread.sleep(400L);
                    setWireless(true);
                    this.lastToggle = now;
                    onProgress.invoke("wireless debugging toggled");
                }
            }
            Thread.sleep(1500L);
        }
        return serialAfterConnect();
    }

    private final String recoverLink() {
        try {
            Result.Companion companion = Result.INSTANCE;
            BootRootService $this$recoverLink_u24lambda_u2412 = this;
            Result.m6775constructorimpl(AdbBin.INSTANCE.killServer($this$recoverLink_u24lambda_u2412));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            BootRootService $this$recoverLink_u24lambda_u2413 = this;
            Result.m6775constructorimpl(AdbBin.INSTANCE.startServer($this$recoverLink_u24lambda_u2413));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th2));
        }
        return awaitSerial(30000L, new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BootRootService.recoverLink$lambda$14((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit recoverLink$lambda$14(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:109:0x0310  */
    /* JADX WARN: Code duplicated, block: B:112:0x033b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x033d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0340  */
    /* JADX WARN: Code duplicated, block: B:134:0x0387  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e5 A[Catch: all -> 0x0cdf, TRY_ENTER, TRY_LEAVE, TryCatch #22 {all -> 0x0cdf, blocks: (B:84:0x02a5, B:94:0x02c3, B:99:0x02d2, B:116:0x0342, B:131:0x0380, B:145:0x03e5, B:130:0x0376), top: B:567:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x049a  */
    /* JADX WARN: Code duplicated, block: B:170:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:173:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:180:0x051c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0598  */
    /* JADX WARN: Code duplicated, block: B:196:0x059c A[Catch: all -> 0x063c, TRY_ENTER, TryCatch #10 {all -> 0x063c, blocks: (B:187:0x054a, B:196:0x059c, B:199:0x05ae), top: B:543:0x054a }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0655  */
    /* JADX WARN: Code duplicated, block: B:223:0x0661  */
    /* JADX WARN: Code duplicated, block: B:228:0x0689  */
    /* JADX WARN: Code duplicated, block: B:232:0x0697  */
    /* JADX WARN: Code duplicated, block: B:245:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:246:0x0701  */
    /* JADX WARN: Code duplicated, block: B:249:0x072c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0756  */
    /* JADX WARN: Code duplicated, block: B:253:0x075b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0788 A[Catch: all -> 0x07fe, TRY_LEAVE, TryCatch #39 {all -> 0x07fe, blocks: (B:250:0x0734, B:254:0x075f, B:257:0x0788), top: B:601:0x0734 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:262:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:264:0x07c0 A[Catch: all -> 0x07f5, LOOP:2: B:255:0x0784->B:264:0x07c0, LOOP_END, TryCatch #32 {all -> 0x07f5, blocks: (B:259:0x07a1, B:264:0x07c0, B:267:0x07d4), top: B:587:0x07a1 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:270:0x07df  */
    /* JADX WARN: Code duplicated, block: B:272:0x07e2 A[LOOP:1: B:236:0x06bf->B:272:0x07e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x0833  */
    /* JADX WARN: Code duplicated, block: B:284:0x0835  */
    /* JADX WARN: Code duplicated, block: B:287:0x083a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00de  */
    /* JADX WARN: Code duplicated, block: B:295:0x0854  */
    /* JADX WARN: Code duplicated, block: B:298:0x085f  */
    /* JADX WARN: Code duplicated, block: B:299:0x0861  */
    /* JADX WARN: Code duplicated, block: B:309:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:316:0x08cf A[Catch: all -> 0x0b49, TRY_LEAVE, TryCatch #15 {all -> 0x0b49, blocks: (B:314:0x08c2, B:316:0x08cf), top: B:553:0x08c2 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x08d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:333:0x0919  */
    /* JADX WARN: Code duplicated, block: B:337:0x092d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:353:0x099c  */
    /* JADX WARN: Code duplicated, block: B:354:0x099e  */
    /* JADX WARN: Code duplicated, block: B:356:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:358:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:361:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:366:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:368:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:369:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:372:0x09db  */
    /* JADX WARN: Code duplicated, block: B:373:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:375:0x09e0 A[Catch: all -> 0x0b11, TRY_LEAVE, TryCatch #54 {all -> 0x0b11, blocks: (B:370:0x09d2, B:375:0x09e0), top: B:631:0x09d2 }] */
    /* JADX WARN: Code duplicated, block: B:379:0x0a2e A[Catch: all -> 0x0a9c, TRY_LEAVE, TryCatch #60 {all -> 0x0a9c, blocks: (B:377:0x0a19, B:379:0x0a2e), top: B:643:0x0a19 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0a45 A[Catch: all -> 0x0a88, TRY_LEAVE, TryCatch #46 {all -> 0x0a88, blocks: (B:381:0x0a35, B:384:0x0a45), top: B:615:0x0a35 }] */
    /* JADX WARN: Code duplicated, block: B:391:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:394:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:413:0x0b6a A[Catch: all -> 0x0b8b, TryCatch #48 {all -> 0x0b8b, blocks: (B:411:0x0b64, B:413:0x0b6a, B:414:0x0b70, B:419:0x0b7e), top: B:619:0x0b64 }] */
    /* JADX WARN: Code duplicated, block: B:416:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:417:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:419:0x0b7e A[Catch: all -> 0x0b8b, TRY_LEAVE, TryCatch #48 {all -> 0x0b8b, blocks: (B:411:0x0b64, B:413:0x0b6a, B:414:0x0b70, B:419:0x0b7e), top: B:619:0x0b64 }] */
    /* JADX WARN: Code duplicated, block: B:422:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:426:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:428:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:429:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:433:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:434:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:436:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:448:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:449:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:451:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:453:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:48:0x0154 A[Catch: all -> 0x0d05, TRY_ENTER, TRY_LEAVE, TryCatch #43 {all -> 0x0d05, blocks: (B:30:0x00e1, B:48:0x0154), top: B:609:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:499:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:500:0x0d7b  */
    /* JADX WARN: Code duplicated, block: B:502:0x0d83  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d8d A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:51:0x0174  */
    /* JADX WARN: Code duplicated, block: B:535:0x02ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x054a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x08c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x06c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:597:0x0468 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0960 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x06c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0b64 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x0588 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x041e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x0864 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0633 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x064b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0220  */
    /* JADX WARN: Code duplicated, block: B:651:0x07f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0818 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x07c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0a80 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:657:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0923 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0a3b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0222  */
    /* JADX WARN: Code duplicated, block: B:69:0x022b  */
    /* JADX WARN: Code duplicated, block: B:77:0x025e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0269  */
    /* JADX WARN: Code duplicated, block: B:83:0x029f  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r2v64, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r2v65, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r33v14 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r35v10 */
    /* JADX WARN: Type inference failed for: r35v11 */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v3, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r35v5, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r35v8 */
    /* JADX WARN: Type inference failed for: r35v9 */
    /* JADX WARN: Type inference failed for: r46v0 */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r46v10 */
    /* JADX WARN: Type inference failed for: r46v11 */
    /* JADX WARN: Type inference failed for: r46v12 */
    /* JADX WARN: Type inference failed for: r46v13 */
    /* JADX WARN: Type inference failed for: r46v14 */
    /* JADX WARN: Type inference failed for: r46v15 */
    /* JADX WARN: Type inference failed for: r46v2 */
    /* JADX WARN: Type inference failed for: r46v3 */
    /* JADX WARN: Type inference failed for: r46v5 */
    /* JADX WARN: Type inference failed for: r46v7 */
    /* JADX WARN: Type inference failed for: r46v8 */
    /* JADX WARN: Type inference failed for: r46v9 */
    /* JADX WARN: Type inference failed for: r47v0 */
    /* JADX WARN: Type inference failed for: r47v1 */
    /* JADX WARN: Type inference failed for: r47v2 */
    /* JADX WARN: Type inference failed for: r47v3 */
    /* JADX WARN: Type inference failed for: r47v4 */
    /* JADX WARN: Type inference failed for: r47v5 */
    /* JADX WARN: Type inference failed for: r47v6 */
    /* JADX WARN: Type inference failed for: r47v7 */
    /* JADX WARN: Type inference failed for: r48v0 */
    /* JADX WARN: Type inference failed for: r48v1 */
    /* JADX WARN: Type inference failed for: r48v2 */
    /* JADX WARN: Type inference failed for: r48v3 */
    /* JADX WARN: Type inference failed for: r48v4 */
    /* JADX WARN: Type inference failed for: r4v21, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r51v0 */
    /* JADX WARN: Type inference failed for: r51v1 */
    /* JADX WARN: Type inference failed for: r51v10 */
    /* JADX WARN: Type inference failed for: r51v11 */
    /* JADX WARN: Type inference failed for: r51v12 */
    /* JADX WARN: Type inference failed for: r51v13 */
    /* JADX WARN: Type inference failed for: r51v14 */
    /* JADX WARN: Type inference failed for: r51v2 */
    /* JADX WARN: Type inference failed for: r51v3 */
    /* JADX WARN: Type inference failed for: r51v4 */
    /* JADX WARN: Type inference failed for: r51v5 */
    /* JADX WARN: Type inference failed for: r51v8 */
    /* JADX WARN: Type inference failed for: r51v9 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v37, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r5v39, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r6v40, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r9v31, types: [tir.am.root.Runner] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    public final void run() {
        String str;
        String str2;
        ?? r9;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strAwaitSerial;
        boolean z;
        String str10;
        Runner runner;
        String string;
        String string2;
        boolean z2;
        Runner runner2;
        Headset headsetDetect;
        boolean z3;
        boolean z4;
        File file;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        Object objM6775constructorimpl;
        String str16;
        String strM127sh;
        Iterator it;
        String str17;
        String str18;
        int i;
        ?? r35;
        boolean z5;
        ?? r6;
        ?? r7;
        String str19;
        String str20;
        String str21;
        ?? r36;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        int i2;
        ?? r37;
        ?? r46;
        String str27;
        String str28;
        boolean z6;
        String str29;
        ?? r5;
        boolean z7;
        ?? r47;
        String str30;
        ?? r48;
        long jElapsedRealtime;
        boolean z8;
        int i3;
        String str31;
        int i4;
        ?? r49;
        ?? r51;
        String str32;
        String strRecoverLink;
        boolean z9;
        boolean z10;
        String string3;
        boolean z11;
        String str33;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r410;
        boolean z12;
        ?? r411;
        String str34;
        String strSh$default;
        List list;
        int i5;
        ?? r4;
        boolean z13;
        String str35;
        boolean z14;
        String str36;
        ?? r52;
        String str37;
        String str38;
        String str39;
        int i6;
        String str40;
        String str41;
        String str42;
        ?? r53;
        int i7;
        String strRecoverLink2;
        ?? r8;
        ?? r13;
        ?? r2;
        String str43;
        ?? r3;
        String string4;
        String str44;
        String str45;
        int i8;
        String str46;
        int i9;
        ?? r412;
        String str47;
        String str48;
        boolean z15;
        ?? r413;
        boolean z16;
        String str49;
        Double doubleOrNull;
        String str50;
        ?? r14;
        final Runner companion = Runner.INSTANCE.getInstance();
        boolean z17 = false;
        try {
            companion.setPhase(Runner.Phase.RUNNING);
            companion.setNeedForce(null);
            companion.log("EXEC", "boot root service started");
            if (!AdbBin.INSTANCE.present(this)) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    sh$default(this, "", "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m6775constructorimpl(ResultKt.createFailure(th));
                }
                if (companion.getPhase() == Runner.Phase.RUNNING) {
                    companion.setPhase(Runner.Phase.FAILED);
                    companion.setError("adb client missing from the apk");
                }
                companion.log("ERR", "boot root: adb client missing from the apk");
                updateNote("root on boot", "adb client missing from the apk");
                active = false;
                stopSelf();
                return;
            }
            if (!canWriteSecure()) {
                AdbBin.INSTANCE.startServer(this);
                updateNote("root on boot", "waiting for wireless adb");
                str = "";
                strAwaitSerial = awaitSerial(180000L, new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BootRootService.run$lambda$15(companion, (String) obj);
                    }
                });
                if (strAwaitSerial == null) {
                    strAwaitSerial = "";
                }
                str = strAwaitSerial;
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Result.Companion companion4 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (companion.getPhase() == Runner.Phase.RUNNING) {
                        companion.setPhase(Runner.Phase.FAILED);
                        companion.setError("wireless adb did not come up in 3 min");
                    }
                    companion.log("ERR", "boot root: wireless adb did not come up in 3 min");
                    updateNote("root on boot", "wireless adb did not come up in 3 min");
                    active = false;
                    stopSelf();
                    return;
                }
                companion.log("INFO", "adb connected: " + ((Object) str));
                if (suAlive(str)) {
                    Result.Companion companion5 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    companion.setPhase(Runner.Phase.DONE);
                    companion.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                    companion.setRooted(true);
                    RootState.INSTANCE.setRooted(true);
                    companion.log("OK", "boot root: root is live (uid 0)");
                    updateNote("root active", "root is live (uid 0)");
                    active = false;
                    stopSelf();
                    return;
                }
                str10 = "did not start";
                runner = companion;
                str4 = "OK";
                str6 = "ERR";
                string = StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/sys/kernel/random/boot_id 2>/dev/null", 0, 4, null)).toString();
                string2 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null)).toString();
                if (string.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    headsetDetect = Headset.INSTANCE.detect();
                    if (headsetDetect != null) {
                        z3 = false;
                        z4 = z3;
                        String str51 = getApplicationInfo().nativeLibraryDir;
                        if (z4) {
                            str11 = "libtiramisu-q2.so";
                        } else {
                            str11 = "libtiramisu.so";
                        }
                        file = new File(str51, str11);
                        if (!file.isFile()) {
                            Result.Companion companion6 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                runner.setPhase(Runner.Phase.FAILED);
                                runner.setError("engine missing from the install");
                            }
                            runner.log(str6, "boot root: engine missing from the install");
                            updateNote("root on boot", "engine missing from the install");
                            active = false;
                            stopSelf();
                            return;
                        }
                        if (z4) {
                            str12 = "/data/local/tmp/tiramisu-q2";
                        } else {
                            str12 = "/data/local/tmp/tiramisu";
                        }
                        str13 = str12;
                        updateNote("rooting", "pushing the engine");
                        Result.Companion companion7 = Result.INSTANCE;
                        BootRootService bootRootService = this;
                        AdbBin adbBin = AdbBin.INSTANCE;
                        str14 = " 2>/dev/null || echo GONE";
                        BootRootService bootRootService2 = bootRootService;
                        String absolutePath = file.getAbsolutePath();
                        str15 = "test -d /proc/";
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        objM6775constructorimpl = Result.m6775constructorimpl(adbBin.push(bootRootService2, str, absolutePath, str13));
                        if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                            Result.Companion companion8 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                runner.setPhase(Runner.Phase.FAILED);
                                runner.setError("engine push failed");
                            }
                            runner.log(str6, "boot root: engine push failed");
                            updateNote("root on boot", "engine push failed");
                            active = false;
                            stopSelf();
                            return;
                        }
                        sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                        runner.log("EXEC", "engine pushed");
                        if (z4) {
                            Runner.INSTANCE.getInstance().ensureStaged(this);
                            str16 = str13;
                            strM127sh = m127sh(str, str16 + " --preflight", 60);
                            it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BootRootService.run$lambda$17((String) obj);
                                }
                            }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                }
                            }).iterator();
                            while (it.hasNext()) {
                                runner.log("EXEC", (String) it.next());
                            }
                            if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                Result.Companion companion9 = Result.INSTANCE;
                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                Result.m6775constructorimpl(Unit.INSTANCE);
                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                    runner.setPhase(Runner.Phase.FAILED);
                                    runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                }
                                runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                active = false;
                                stopSelf();
                                return;
                            }
                            str17 = "root on boot";
                            str3 = "boot root: ";
                            runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                        } else {
                            str16 = str13;
                            str17 = "root on boot";
                            str3 = "boot root: ";
                        }
                        str18 = str17;
                        String str52 = str16;
                        i = 2;
                        r35 = runner;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                        z5 = false;
                        r6 = 0;
                        while (true) {
                            if (r6 >= 12) {
                                str10 = str10;
                                r7 = r35;
                                str18 = str18;
                                break;
                            }
                            ?? r33 = r6;
                            str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                            if (str49 != null) {
                                doubleOrNull = StringsKt.toDoubleOrNull(str49);
                            } else {
                                doubleOrNull = null;
                            }
                            if (doubleOrNull != null) {
                            }
                            z5 = true;
                            r7 = r35;
                            break;
                        }
                        if (z5) {
                            str19 = "preflight done - device quiet";
                        } else {
                            str19 = "preflight timed out - running anyway";
                        }
                        r7.log("INFO", str19);
                        updateNote("rooting", "starting the engine");
                        str20 = str18;
                        str21 = str10;
                        r36 = r7;
                        sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                        if (z4) {
                            str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                        } else {
                            str22 = "";
                        }
                        str23 = str22;
                        str24 = str52;
                        str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                        str26 = "";
                        i2 = 0;
                        r37 = r36;
                        while (true) {
                            if (i2 >= i) {
                                r46 = r37;
                                str27 = str20;
                                str2 = str21;
                                str28 = str26;
                                break;
                            }
                            if (active) {
                                Result.Companion companion10 = Result.INSTANCE;
                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                Result.m6775constructorimpl(Unit.INSTANCE);
                                if (r37.getPhase() == Runner.Phase.RUNNING) {
                                    ?? r15 = r37;
                                    r15.setPhase(Runner.Phase.FAILED);
                                    str43 = str21;
                                    r15.setError(str43);
                                    r2 = r15;
                                } else {
                                    r2 = r37;
                                    str43 = str21;
                                }
                                r2.log(str6, str3 + str43);
                                updateNote(str20, str43);
                                active = false;
                                stopSelf();
                                return;
                            }
                            r3 = r37;
                            str27 = str20;
                            str2 = str21;
                            string4 = str26;
                            int i10 = i2 + 1;
                            str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                            if (str44 == null) {
                                str45 = "";
                            } else {
                                str45 = str44;
                            }
                            i8 = i2;
                            str46 = str25;
                            r3.log("EXEC", "launch attempt " + i10 + ": " + str45);
                            i9 = 0;
                            r3 = r3;
                            while (true) {
                                if (i9 >= 10) {
                                    r412 = r3;
                                    str47 = str24;
                                    str48 = str23;
                                    str26 = string4;
                                    break;
                                }
                                Thread.sleep(300L);
                                r413 = r3;
                                str47 = str24;
                                str48 = str23;
                                string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                if (string4.length() > 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    str26 = string4;
                                    r412 = r413;
                                    break;
                                } else {
                                    i9++;
                                    str23 = str48;
                                    str24 = str47;
                                    r3 = r413;
                                }
                            }
                            if (str26.length() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                str28 = str26;
                                r46 = r412;
                                break;
                            }
                            i2 = i8 + 1;
                            str20 = str27;
                            str25 = str46;
                            str23 = str48;
                            str24 = str47;
                            str21 = str2;
                            r37 = r412;
                            i = 2;
                        }
                        if (str28.length() == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        str29 = "WARN";
                        if (z6) {
                            r13 = r46;
                            r13.log("WARN", "engine pid not confirmed - watching anyway");
                            r5 = r13;
                        } else {
                            r5 = r46;
                        }
                        if (string.length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            r47 = r5;
                            str30 = str;
                            sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                            r48 = r47;
                        } else {
                            r48 = r5;
                            str30 = str;
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        z8 = false;
                        i3 = 0;
                        str31 = str30;
                        i4 = 0;
                        r49 = r48;
                        while (true) {
                            if (active) {
                                if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                    Thread.sleep(7500L);
                                    if (z4) {
                                        r410 = r49;
                                        z12 = z8;
                                        if (suAlive(str31)) {
                                            z17 = true;
                                            str32 = str31;
                                            r51 = r410;
                                            break;
                                        }
                                        r411 = r410;
                                        str34 = str31;
                                        strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                        list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                            }
                                        }));
                                        i5 = i3;
                                        r411 = r411;
                                        while (i5 < list.size()) {
                                            r8 = r411;
                                            r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                            i5++;
                                            r411 = r8;
                                        }
                                        r4 = r411;
                                        if (strSh$default.length() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (z13) {
                                            i7 = i4 + 1;
                                            if (i7 >= 3) {
                                                r4.log(str29, "adb link lost - reconnecting");
                                                strRecoverLink2 = recoverLink();
                                                if (strRecoverLink2 != null) {
                                                    Unit unit = Unit.INSTANCE;
                                                    Unit unit2 = Unit.INSTANCE;
                                                } else {
                                                    strRecoverLink2 = str34;
                                                }
                                                i4 = 0;
                                                str35 = strRecoverLink2;
                                            } else {
                                                i4 = i7;
                                                str35 = str34;
                                            }
                                        } else {
                                            i4 = 0;
                                            str35 = str34;
                                        }
                                        if (str28.length() > 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            str40 = str15;
                                            str41 = str14;
                                            str42 = str35;
                                            r53 = r4;
                                            i6 = i5;
                                            str38 = str29;
                                            str39 = str41;
                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                Thread.sleep(1200L);
                                                if (!suAlive(str42)) {
                                                    str37 = str40;
                                                    str36 = str42;
                                                    r52 = r53;
                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                        str32 = str36;
                                                        r51 = r53;
                                                        break;
                                                    }
                                                } else {
                                                    z17 = true;
                                                    str32 = str42;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                            }
                                        } else {
                                            str36 = str35;
                                            r52 = r4;
                                            str37 = str15;
                                            str38 = str29;
                                            str39 = str14;
                                            i6 = i5;
                                        }
                                        long jElapsedRealtime2 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                        long j = 60;
                                        String str53 = str28;
                                        updateNote("rooting", "waiting for root " + (jElapsedRealtime2 / j) + "m " + (jElapsedRealtime2 % j) + "s");
                                        i3 = i6;
                                        z8 = z12;
                                        str31 = str36;
                                        str28 = str53;
                                        r49 = r52;
                                        str14 = str39;
                                        str29 = str38;
                                        str15 = str37;
                                    } else {
                                        r410 = r49;
                                        z12 = z8;
                                        if (suAlive(str31)) {
                                            z17 = true;
                                            str32 = str31;
                                            r51 = r410;
                                            break;
                                        }
                                        r411 = r410;
                                        str34 = str31;
                                        strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                        list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                            }
                                        }));
                                        i5 = i3;
                                        r411 = r411;
                                        while (i5 < list.size()) {
                                            r8 = r411;
                                            r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                            i5++;
                                            r411 = r8;
                                        }
                                        r4 = r411;
                                        if (strSh$default.length() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        if (z13) {
                                            i7 = i4 + 1;
                                            if (i7 >= 3) {
                                                r4.log(str29, "adb link lost - reconnecting");
                                                strRecoverLink2 = recoverLink();
                                                if (strRecoverLink2 != null) {
                                                    Unit unit3 = Unit.INSTANCE;
                                                    Unit unit4 = Unit.INSTANCE;
                                                } else {
                                                    strRecoverLink2 = str34;
                                                }
                                                i4 = 0;
                                                str35 = strRecoverLink2;
                                            } else {
                                                i4 = i7;
                                                str35 = str34;
                                            }
                                        } else {
                                            i4 = 0;
                                            str35 = str34;
                                        }
                                        if (str28.length() > 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            str40 = str15;
                                            str41 = str14;
                                            str42 = str35;
                                            r53 = r4;
                                            i6 = i5;
                                            str38 = str29;
                                            str39 = str41;
                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                Thread.sleep(1200L);
                                                if (!suAlive(str42)) {
                                                    str37 = str40;
                                                    str36 = str42;
                                                    r52 = r53;
                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                        str32 = str36;
                                                        r51 = r53;
                                                        break;
                                                    }
                                                } else {
                                                    z17 = true;
                                                    str32 = str42;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                            }
                                        } else {
                                            str36 = str35;
                                            r52 = r4;
                                            str37 = str15;
                                            str38 = str29;
                                            str39 = str14;
                                            i6 = i5;
                                        }
                                        long jElapsedRealtime3 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                        long j2 = 60;
                                        String str54 = str28;
                                        updateNote("rooting", "waiting for root " + (jElapsedRealtime3 / j2) + "m " + (jElapsedRealtime3 % j2) + "s");
                                        i3 = i6;
                                        z8 = z12;
                                        str31 = str36;
                                        str28 = str54;
                                        r49 = r52;
                                        str14 = str39;
                                        str29 = str38;
                                        str15 = str37;
                                    }
                                }
                            }
                            r51 = r49;
                            str32 = str31;
                            break;
                        }
                        if (z17) {
                            str = str32;
                        } else {
                            strRecoverLink = recoverLink();
                            if (strRecoverLink != null) {
                                str32 = strRecoverLink;
                                Unit unit5 = Unit.INSTANCE;
                                Unit unit6 = Unit.INSTANCE;
                            }
                            if (str32.length() > 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (z9) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            z17 = z10;
                            str = str32;
                        }
                        if (z17) {
                            str33 = "root is live (uid 0)";
                            str7 = "root active";
                        } else {
                            str7 = "no root this boot";
                            string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                            if (string3.length() == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                string3 = "the engine exited before root";
                            }
                            str33 = string3;
                        }
                        Result.Companion companion11 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (z17) {
                            r12 = r51;
                            r12.setPhase(Runner.Phase.DONE);
                            r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                            r12.setRooted(true);
                            RootState.INSTANCE.setRooted(true);
                        } else {
                            r10 = r51;
                            if (r10.getPhase() == Runner.Phase.RUNNING) {
                                r11 = r10;
                                r10.setPhase(Runner.Phase.FAILED);
                                r10.setError(str33);
                                r11 = r10;
                            }
                        }
                        if (z17) {
                            r11 = r12;
                            str6 = str4;
                        }
                        r11 = r12;
                        r11.log(str6, str3 + str33);
                        updateNote(str7, str33);
                        active = false;
                        stopSelf();
                        return;
                    }
                    if (headsetDetect.getQ2Engine()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3;
                    String str55 = getApplicationInfo().nativeLibraryDir;
                    if (z4) {
                        str11 = "libtiramisu-q2.so";
                    } else {
                        str11 = "libtiramisu.so";
                    }
                    file = new File(str55, str11);
                    if (!file.isFile()) {
                        Result.Companion companion12 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                            runner.setPhase(Runner.Phase.FAILED);
                            runner.setError("engine missing from the install");
                        }
                        runner.log(str6, "boot root: engine missing from the install");
                        updateNote("root on boot", "engine missing from the install");
                        active = false;
                        stopSelf();
                        return;
                    }
                    if (z4) {
                        str12 = "/data/local/tmp/tiramisu-q2";
                    } else {
                        str12 = "/data/local/tmp/tiramisu";
                    }
                    str13 = str12;
                    updateNote("rooting", "pushing the engine");
                    Result.Companion companion13 = Result.INSTANCE;
                    BootRootService bootRootService3 = this;
                    AdbBin adbBin2 = AdbBin.INSTANCE;
                    str14 = " 2>/dev/null || echo GONE";
                    BootRootService bootRootService4 = bootRootService3;
                    String absolutePath2 = file.getAbsolutePath();
                    str15 = "test -d /proc/";
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    objM6775constructorimpl = Result.m6775constructorimpl(adbBin2.push(bootRootService4, str, absolutePath2, str13));
                    if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                        Result.Companion companion14 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                            runner.setPhase(Runner.Phase.FAILED);
                            runner.setError("engine push failed");
                        }
                        runner.log(str6, "boot root: engine push failed");
                        updateNote("root on boot", "engine push failed");
                        active = false;
                        stopSelf();
                        return;
                    }
                    sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                    runner.log("EXEC", "engine pushed");
                    if (z4) {
                        Runner.INSTANCE.getInstance().ensureStaged(this);
                        str16 = str13;
                        strM127sh = m127sh(str, str16 + " --preflight", 60);
                        it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BootRootService.run$lambda$17((String) obj);
                            }
                        }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                            }
                        }).iterator();
                        while (it.hasNext()) {
                            runner.log("EXEC", (String) it.next());
                        }
                        if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                            Result.Companion companion15 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                runner.setPhase(Runner.Phase.FAILED);
                                runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                            }
                            runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                            updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                            active = false;
                            stopSelf();
                            return;
                        }
                        str17 = "root on boot";
                        str3 = "boot root: ";
                        runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                    } else {
                        str16 = str13;
                        str17 = "root on boot";
                        str3 = "boot root: ";
                    }
                    str18 = str17;
                    String str56 = str16;
                    i = 2;
                    r35 = runner;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                    z5 = false;
                    r6 = 0;
                    while (true) {
                        if (r6 >= 12) {
                            str10 = str10;
                            r7 = r35;
                            str18 = str18;
                            break;
                        }
                        ?? r34 = r6;
                        str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                        if (str49 != null) {
                            doubleOrNull = StringsKt.toDoubleOrNull(str49);
                        } else {
                            doubleOrNull = null;
                        }
                        if (doubleOrNull != null) {
                        }
                        z5 = true;
                        r7 = r35;
                        break;
                    }
                    if (z5) {
                        str19 = "preflight done - device quiet";
                    } else {
                        str19 = "preflight timed out - running anyway";
                    }
                    r7.log("INFO", str19);
                    updateNote("rooting", "starting the engine");
                    str20 = str18;
                    str21 = str10;
                    r36 = r7;
                    sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                    if (z4) {
                        str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                    } else {
                        str22 = "";
                    }
                    str23 = str22;
                    str24 = str56;
                    str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                    str26 = "";
                    i2 = 0;
                    r37 = r36;
                    while (true) {
                        if (i2 >= i) {
                            r46 = r37;
                            str27 = str20;
                            str2 = str21;
                            str28 = str26;
                            break;
                        }
                        if (active) {
                            r3 = r37;
                            str27 = str20;
                            str2 = str21;
                            string4 = str26;
                            int i11 = i2 + 1;
                            str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                            if (str44 == null) {
                                str45 = "";
                            } else {
                                str45 = str44;
                            }
                            i8 = i2;
                            str46 = str25;
                            r3.log("EXEC", "launch attempt " + i11 + ": " + str45);
                            i9 = 0;
                            r3 = r3;
                            while (true) {
                                if (i9 >= 10) {
                                    r412 = r3;
                                    str47 = str24;
                                    str48 = str23;
                                    str26 = string4;
                                    break;
                                }
                                Thread.sleep(300L);
                                r413 = r3;
                                str47 = str24;
                                str48 = str23;
                                string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                if (string4.length() > 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    str26 = string4;
                                    r412 = r413;
                                    break;
                                } else {
                                    i9++;
                                    str23 = str48;
                                    str24 = str47;
                                    r3 = r413;
                                }
                            }
                            if (str26.length() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                str28 = str26;
                                r46 = r412;
                                break;
                            }
                            i2 = i8 + 1;
                            str20 = str27;
                            str25 = str46;
                            str23 = str48;
                            str24 = str47;
                            str21 = str2;
                            r37 = r412;
                            i = 2;
                        } else {
                            Result.Companion companion16 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (r37.getPhase() == Runner.Phase.RUNNING) {
                                ?? r16 = r37;
                                r16.setPhase(Runner.Phase.FAILED);
                                str43 = str21;
                                r16.setError(str43);
                                r2 = r16;
                            } else {
                                r2 = r37;
                                str43 = str21;
                            }
                            r2.log(str6, str3 + str43);
                            updateNote(str20, str43);
                            active = false;
                            stopSelf();
                            return;
                        }
                    }
                    if (str28.length() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    str29 = "WARN";
                    if (z6) {
                        r13 = r46;
                        r13.log("WARN", "engine pid not confirmed - watching anyway");
                        r5 = r13;
                    } else {
                        r5 = r46;
                    }
                    if (string.length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        r47 = r5;
                        str30 = str;
                        sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                        r48 = r47;
                    } else {
                        r48 = r5;
                        str30 = str;
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    z8 = false;
                    i3 = 0;
                    str31 = str30;
                    i4 = 0;
                    r49 = r48;
                    while (true) {
                        if (active) {
                            if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                Thread.sleep(7500L);
                                if (z4) {
                                    r410 = r49;
                                    z12 = z8;
                                    if (suAlive(str31)) {
                                        z17 = true;
                                        str32 = str31;
                                        r51 = r410;
                                        break;
                                    }
                                    r411 = r410;
                                    str34 = str31;
                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                        }
                                    }));
                                    i5 = i3;
                                    r411 = r411;
                                    while (i5 < list.size()) {
                                        r8 = r411;
                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                        i5++;
                                        r411 = r8;
                                    }
                                    r4 = r411;
                                    if (strSh$default.length() == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        i7 = i4 + 1;
                                        if (i7 >= 3) {
                                            r4.log(str29, "adb link lost - reconnecting");
                                            strRecoverLink2 = recoverLink();
                                            if (strRecoverLink2 != null) {
                                                Unit unit7 = Unit.INSTANCE;
                                                Unit unit8 = Unit.INSTANCE;
                                            } else {
                                                strRecoverLink2 = str34;
                                            }
                                            i4 = 0;
                                            str35 = strRecoverLink2;
                                        } else {
                                            i4 = i7;
                                            str35 = str34;
                                        }
                                    } else {
                                        i4 = 0;
                                        str35 = str34;
                                    }
                                    if (str28.length() > 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        str40 = str15;
                                        str41 = str14;
                                        str42 = str35;
                                        r53 = r4;
                                        i6 = i5;
                                        str38 = str29;
                                        str39 = str41;
                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                            Thread.sleep(1200L);
                                            if (!suAlive(str42)) {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                    str32 = str36;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                z17 = true;
                                                str32 = str42;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                        }
                                    } else {
                                        str36 = str35;
                                        r52 = r4;
                                        str37 = str15;
                                        str38 = str29;
                                        str39 = str14;
                                        i6 = i5;
                                    }
                                    long jElapsedRealtime4 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                    long j3 = 60;
                                    String str57 = str28;
                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime4 / j3) + "m " + (jElapsedRealtime4 % j3) + "s");
                                    i3 = i6;
                                    z8 = z12;
                                    str31 = str36;
                                    str28 = str57;
                                    r49 = r52;
                                    str14 = str39;
                                    str29 = str38;
                                    str15 = str37;
                                } else {
                                    r410 = r49;
                                    z12 = z8;
                                    if (suAlive(str31)) {
                                        z17 = true;
                                        str32 = str31;
                                        r51 = r410;
                                        break;
                                    }
                                    r411 = r410;
                                    str34 = str31;
                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                        }
                                    }));
                                    i5 = i3;
                                    r411 = r411;
                                    while (i5 < list.size()) {
                                        r8 = r411;
                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                        i5++;
                                        r411 = r8;
                                    }
                                    r4 = r411;
                                    if (strSh$default.length() == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        i7 = i4 + 1;
                                        if (i7 >= 3) {
                                            r4.log(str29, "adb link lost - reconnecting");
                                            strRecoverLink2 = recoverLink();
                                            if (strRecoverLink2 != null) {
                                                Unit unit9 = Unit.INSTANCE;
                                                Unit unit10 = Unit.INSTANCE;
                                            } else {
                                                strRecoverLink2 = str34;
                                            }
                                            i4 = 0;
                                            str35 = strRecoverLink2;
                                        } else {
                                            i4 = i7;
                                            str35 = str34;
                                        }
                                    } else {
                                        i4 = 0;
                                        str35 = str34;
                                    }
                                    if (str28.length() > 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        str40 = str15;
                                        str41 = str14;
                                        str42 = str35;
                                        r53 = r4;
                                        i6 = i5;
                                        str38 = str29;
                                        str39 = str41;
                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                            Thread.sleep(1200L);
                                            if (!suAlive(str42)) {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                    str32 = str36;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                z17 = true;
                                                str32 = str42;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                        }
                                    } else {
                                        str36 = str35;
                                        r52 = r4;
                                        str37 = str15;
                                        str38 = str29;
                                        str39 = str14;
                                        i6 = i5;
                                    }
                                    long jElapsedRealtime5 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                    long j4 = 60;
                                    String str58 = str28;
                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime5 / j4) + "m " + (jElapsedRealtime5 % j4) + "s");
                                    i3 = i6;
                                    z8 = z12;
                                    str31 = str36;
                                    str28 = str58;
                                    r49 = r52;
                                    str14 = str39;
                                    str29 = str38;
                                    str15 = str37;
                                }
                            }
                        }
                        r51 = r49;
                        str32 = str31;
                        break;
                    }
                    if (z17) {
                        strRecoverLink = recoverLink();
                        if (strRecoverLink != null) {
                            str32 = strRecoverLink;
                            Unit unit11 = Unit.INSTANCE;
                            Unit unit12 = Unit.INSTANCE;
                        }
                        if (str32.length() > 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        z17 = z10;
                        str = str32;
                    } else {
                        str = str32;
                    }
                    if (z17) {
                        str33 = "root is live (uid 0)";
                        str7 = "root active";
                    } else {
                        str7 = "no root this boot";
                        string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                        if (string3.length() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            string3 = "the engine exited before root";
                        }
                        str33 = string3;
                    }
                    Result.Companion companion17 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (z17) {
                        r12 = r51;
                        r12.setPhase(Runner.Phase.DONE);
                        r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                        r12.setRooted(true);
                        RootState.INSTANCE.setRooted(true);
                    } else {
                        r10 = r51;
                        if (r10.getPhase() == Runner.Phase.RUNNING) {
                            r11 = r10;
                            r10.setPhase(Runner.Phase.FAILED);
                            r10.setError(str33);
                            r11 = r10;
                        }
                    }
                    if (z17) {
                        r11 = r12;
                        str6 = str4;
                    }
                    r11 = r12;
                    r11.log(str6, str3 + str33);
                    updateNote(str7, str33);
                    active = false;
                    stopSelf();
                    return;
                }
                if (Intrinsics.areEqual(string, string2)) {
                    Result.Companion companion18 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (runner.getPhase() == Runner.Phase.RUNNING) {
                        Runner runner3 = runner;
                        runner3.setPhase(Runner.Phase.FAILED);
                        runner3.setError("this boot already spent its run");
                        runner2 = runner3;
                    } else {
                        runner2 = runner;
                    }
                    runner2.log(str6, "boot root: this boot already spent its run");
                    updateNote("root on boot", "this boot already spent its run");
                    active = false;
                    stopSelf();
                    return;
                }
                headsetDetect = Headset.INSTANCE.detect();
                if (headsetDetect != null) {
                    z3 = false;
                    z4 = z3;
                    String str59 = getApplicationInfo().nativeLibraryDir;
                    if (z4) {
                        str11 = "libtiramisu-q2.so";
                    } else {
                        str11 = "libtiramisu.so";
                    }
                    file = new File(str59, str11);
                    if (!file.isFile()) {
                        Result.Companion companion19 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                            runner.setPhase(Runner.Phase.FAILED);
                            runner.setError("engine missing from the install");
                        }
                        runner.log(str6, "boot root: engine missing from the install");
                        updateNote("root on boot", "engine missing from the install");
                        active = false;
                        stopSelf();
                        return;
                    }
                    if (z4) {
                        str12 = "/data/local/tmp/tiramisu-q2";
                    } else {
                        str12 = "/data/local/tmp/tiramisu";
                    }
                    str13 = str12;
                    updateNote("rooting", "pushing the engine");
                    Result.Companion companion110 = Result.INSTANCE;
                    BootRootService bootRootService5 = this;
                    AdbBin adbBin3 = AdbBin.INSTANCE;
                    str14 = " 2>/dev/null || echo GONE";
                    BootRootService bootRootService6 = bootRootService5;
                    String absolutePath3 = file.getAbsolutePath();
                    str15 = "test -d /proc/";
                    Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                    objM6775constructorimpl = Result.m6775constructorimpl(adbBin3.push(bootRootService6, str, absolutePath3, str13));
                    if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                        Result.Companion companion111 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                            runner.setPhase(Runner.Phase.FAILED);
                            runner.setError("engine push failed");
                        }
                        runner.log(str6, "boot root: engine push failed");
                        updateNote("root on boot", "engine push failed");
                        active = false;
                        stopSelf();
                        return;
                    }
                    sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                    runner.log("EXEC", "engine pushed");
                    if (z4) {
                        Runner.INSTANCE.getInstance().ensureStaged(this);
                        str16 = str13;
                        strM127sh = m127sh(str, str16 + " --preflight", 60);
                        it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BootRootService.run$lambda$17((String) obj);
                            }
                        }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                            }
                        }).iterator();
                        while (it.hasNext()) {
                            runner.log("EXEC", (String) it.next());
                        }
                        if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                            Result.Companion companion112 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                runner.setPhase(Runner.Phase.FAILED);
                                runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                            }
                            runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                            updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                            active = false;
                            stopSelf();
                            return;
                        }
                        str17 = "root on boot";
                        str3 = "boot root: ";
                        runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                    } else {
                        str16 = str13;
                        str17 = "root on boot";
                        str3 = "boot root: ";
                    }
                    str18 = str17;
                    String str510 = str16;
                    i = 2;
                    r35 = runner;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                    z5 = false;
                    r6 = 0;
                    while (true) {
                        if (r6 >= 12) {
                            str10 = str10;
                            r7 = r35;
                            str18 = str18;
                            break;
                        }
                        ?? r38 = r6;
                        str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                        if (str49 != null) {
                            doubleOrNull = StringsKt.toDoubleOrNull(str49);
                        } else {
                            doubleOrNull = null;
                        }
                        if (doubleOrNull != null) {
                        }
                        z5 = true;
                        r7 = r35;
                        break;
                    }
                    if (z5) {
                        str19 = "preflight done - device quiet";
                    } else {
                        str19 = "preflight timed out - running anyway";
                    }
                    r7.log("INFO", str19);
                    updateNote("rooting", "starting the engine");
                    str20 = str18;
                    str21 = str10;
                    r36 = r7;
                    sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                    if (z4) {
                        str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                    } else {
                        str22 = "";
                    }
                    str23 = str22;
                    str24 = str510;
                    str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                    str26 = "";
                    i2 = 0;
                    r37 = r36;
                    while (true) {
                        if (i2 >= i) {
                            r46 = r37;
                            str27 = str20;
                            str2 = str21;
                            str28 = str26;
                            break;
                        }
                        if (active) {
                            r3 = r37;
                            str27 = str20;
                            str2 = str21;
                            string4 = str26;
                            int i12 = i2 + 1;
                            str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                            if (str44 == null) {
                                str45 = "";
                            } else {
                                str45 = str44;
                            }
                            i8 = i2;
                            str46 = str25;
                            r3.log("EXEC", "launch attempt " + i12 + ": " + str45);
                            i9 = 0;
                            r3 = r3;
                            while (true) {
                                if (i9 >= 10) {
                                    r412 = r3;
                                    str47 = str24;
                                    str48 = str23;
                                    str26 = string4;
                                    break;
                                }
                                Thread.sleep(300L);
                                r413 = r3;
                                str47 = str24;
                                str48 = str23;
                                string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                if (string4.length() > 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    str26 = string4;
                                    r412 = r413;
                                    break;
                                } else {
                                    i9++;
                                    str23 = str48;
                                    str24 = str47;
                                    r3 = r413;
                                }
                            }
                            if (str26.length() > 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                str28 = str26;
                                r46 = r412;
                                break;
                            }
                            i2 = i8 + 1;
                            str20 = str27;
                            str25 = str46;
                            str23 = str48;
                            str24 = str47;
                            str21 = str2;
                            r37 = r412;
                            i = 2;
                        } else {
                            Result.Companion companion113 = Result.INSTANCE;
                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                            Result.m6775constructorimpl(Unit.INSTANCE);
                            if (r37.getPhase() == Runner.Phase.RUNNING) {
                                ?? r17 = r37;
                                r17.setPhase(Runner.Phase.FAILED);
                                str43 = str21;
                                r17.setError(str43);
                                r2 = r17;
                            } else {
                                r2 = r37;
                                str43 = str21;
                            }
                            r2.log(str6, str3 + str43);
                            updateNote(str20, str43);
                            active = false;
                            stopSelf();
                            return;
                        }
                    }
                    if (str28.length() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    str29 = "WARN";
                    if (z6) {
                        r13 = r46;
                        r13.log("WARN", "engine pid not confirmed - watching anyway");
                        r5 = r13;
                    } else {
                        r5 = r46;
                    }
                    if (string.length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        r47 = r5;
                        str30 = str;
                        sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                        r48 = r47;
                    } else {
                        r48 = r5;
                        str30 = str;
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    z8 = false;
                    i3 = 0;
                    str31 = str30;
                    i4 = 0;
                    r49 = r48;
                    while (true) {
                        if (active) {
                            if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                Thread.sleep(7500L);
                                if (z4) {
                                    r410 = r49;
                                    z12 = z8;
                                    if (suAlive(str31)) {
                                        z17 = true;
                                        str32 = str31;
                                        r51 = r410;
                                        break;
                                    }
                                    r411 = r410;
                                    str34 = str31;
                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                        }
                                    }));
                                    i5 = i3;
                                    r411 = r411;
                                    while (i5 < list.size()) {
                                        r8 = r411;
                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                        i5++;
                                        r411 = r8;
                                    }
                                    r4 = r411;
                                    if (strSh$default.length() == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        i7 = i4 + 1;
                                        if (i7 >= 3) {
                                            r4.log(str29, "adb link lost - reconnecting");
                                            strRecoverLink2 = recoverLink();
                                            if (strRecoverLink2 != null) {
                                                Unit unit13 = Unit.INSTANCE;
                                                Unit unit14 = Unit.INSTANCE;
                                            } else {
                                                strRecoverLink2 = str34;
                                            }
                                            i4 = 0;
                                            str35 = strRecoverLink2;
                                        } else {
                                            i4 = i7;
                                            str35 = str34;
                                        }
                                    } else {
                                        i4 = 0;
                                        str35 = str34;
                                    }
                                    if (str28.length() > 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        str40 = str15;
                                        str41 = str14;
                                        str42 = str35;
                                        r53 = r4;
                                        i6 = i5;
                                        str38 = str29;
                                        str39 = str41;
                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                            Thread.sleep(1200L);
                                            if (!suAlive(str42)) {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                    str32 = str36;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                z17 = true;
                                                str32 = str42;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                        }
                                    } else {
                                        str36 = str35;
                                        r52 = r4;
                                        str37 = str15;
                                        str38 = str29;
                                        str39 = str14;
                                        i6 = i5;
                                    }
                                    long jElapsedRealtime6 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                    long j5 = 60;
                                    String str511 = str28;
                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime6 / j5) + "m " + (jElapsedRealtime6 % j5) + "s");
                                    i3 = i6;
                                    z8 = z12;
                                    str31 = str36;
                                    str28 = str511;
                                    r49 = r52;
                                    str14 = str39;
                                    str29 = str38;
                                    str15 = str37;
                                } else {
                                    r410 = r49;
                                    z12 = z8;
                                    if (suAlive(str31)) {
                                        z17 = true;
                                        str32 = str31;
                                        r51 = r410;
                                        break;
                                    }
                                    r411 = r410;
                                    str34 = str31;
                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                        }
                                    }));
                                    i5 = i3;
                                    r411 = r411;
                                    while (i5 < list.size()) {
                                        r8 = r411;
                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                        i5++;
                                        r411 = r8;
                                    }
                                    r4 = r411;
                                    if (strSh$default.length() == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        i7 = i4 + 1;
                                        if (i7 >= 3) {
                                            r4.log(str29, "adb link lost - reconnecting");
                                            strRecoverLink2 = recoverLink();
                                            if (strRecoverLink2 != null) {
                                                Unit unit15 = Unit.INSTANCE;
                                                Unit unit16 = Unit.INSTANCE;
                                            } else {
                                                strRecoverLink2 = str34;
                                            }
                                            i4 = 0;
                                            str35 = strRecoverLink2;
                                        } else {
                                            i4 = i7;
                                            str35 = str34;
                                        }
                                    } else {
                                        i4 = 0;
                                        str35 = str34;
                                    }
                                    if (str28.length() > 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        str40 = str15;
                                        str41 = str14;
                                        str42 = str35;
                                        r53 = r4;
                                        i6 = i5;
                                        str38 = str29;
                                        str39 = str41;
                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                            Thread.sleep(1200L);
                                            if (!suAlive(str42)) {
                                                str37 = str40;
                                                str36 = str42;
                                                r52 = r53;
                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                    str32 = str36;
                                                    r51 = r53;
                                                    break;
                                                }
                                            } else {
                                                z17 = true;
                                                str32 = str42;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                        }
                                    } else {
                                        str36 = str35;
                                        r52 = r4;
                                        str37 = str15;
                                        str38 = str29;
                                        str39 = str14;
                                        i6 = i5;
                                    }
                                    long jElapsedRealtime7 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                    long j6 = 60;
                                    String str512 = str28;
                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime7 / j6) + "m " + (jElapsedRealtime7 % j6) + "s");
                                    i3 = i6;
                                    z8 = z12;
                                    str31 = str36;
                                    str28 = str512;
                                    r49 = r52;
                                    str14 = str39;
                                    str29 = str38;
                                    str15 = str37;
                                }
                            }
                        }
                        r51 = r49;
                        str32 = str31;
                        break;
                    }
                    if (z17) {
                        strRecoverLink = recoverLink();
                        if (strRecoverLink != null) {
                            str32 = strRecoverLink;
                            Unit unit17 = Unit.INSTANCE;
                            Unit unit18 = Unit.INSTANCE;
                        }
                        if (str32.length() > 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        z17 = z10;
                        str = str32;
                    } else {
                        str = str32;
                    }
                    if (z17) {
                        str33 = "root is live (uid 0)";
                        str7 = "root active";
                    } else {
                        str7 = "no root this boot";
                        string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                        if (string3.length() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            string3 = "the engine exited before root";
                        }
                        str33 = string3;
                    }
                    Result.Companion companion114 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (z17) {
                        r12 = r51;
                        r12.setPhase(Runner.Phase.DONE);
                        r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                        r12.setRooted(true);
                        RootState.INSTANCE.setRooted(true);
                    } else {
                        r10 = r51;
                        if (r10.getPhase() == Runner.Phase.RUNNING) {
                            r11 = r10;
                            r10.setPhase(Runner.Phase.FAILED);
                            r10.setError(str33);
                            r11 = r10;
                        }
                    }
                    if (z17) {
                        r11 = r12;
                        str6 = str4;
                    }
                    r11 = r12;
                    r11.log(str6, str3 + str33);
                    updateNote(str7, str33);
                    active = false;
                    stopSelf();
                    return;
                }
                if (headsetDetect.getQ2Engine()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3;
                String str513 = getApplicationInfo().nativeLibraryDir;
                if (z4) {
                    str11 = "libtiramisu-q2.so";
                } else {
                    str11 = "libtiramisu.so";
                }
                file = new File(str513, str11);
                if (!file.isFile()) {
                    Result.Companion companion115 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (runner.getPhase() == Runner.Phase.RUNNING) {
                        runner.setPhase(Runner.Phase.FAILED);
                        runner.setError("engine missing from the install");
                    }
                    runner.log(str6, "boot root: engine missing from the install");
                    updateNote("root on boot", "engine missing from the install");
                    active = false;
                    stopSelf();
                    return;
                }
                if (z4) {
                    str12 = "/data/local/tmp/tiramisu-q2";
                } else {
                    str12 = "/data/local/tmp/tiramisu";
                }
                str13 = str12;
                updateNote("rooting", "pushing the engine");
                Result.Companion companion116 = Result.INSTANCE;
                BootRootService bootRootService7 = this;
                AdbBin adbBin4 = AdbBin.INSTANCE;
                str14 = " 2>/dev/null || echo GONE";
                BootRootService bootRootService8 = bootRootService7;
                String absolutePath4 = file.getAbsolutePath();
                str15 = "test -d /proc/";
                Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                objM6775constructorimpl = Result.m6775constructorimpl(adbBin4.push(bootRootService8, str, absolutePath4, str13));
                if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                    Result.Companion companion117 = Result.INSTANCE;
                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                    if (runner.getPhase() == Runner.Phase.RUNNING) {
                        runner.setPhase(Runner.Phase.FAILED);
                        runner.setError("engine push failed");
                    }
                    runner.log(str6, "boot root: engine push failed");
                    updateNote("root on boot", "engine push failed");
                    active = false;
                    stopSelf();
                    return;
                }
                sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                runner.log("EXEC", "engine pushed");
                if (z4) {
                    Runner.INSTANCE.getInstance().ensureStaged(this);
                    str16 = str13;
                    strM127sh = m127sh(str, str16 + " --preflight", 60);
                    it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BootRootService.run$lambda$17((String) obj);
                        }
                    }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                        }
                    }).iterator();
                    while (it.hasNext()) {
                        runner.log("EXEC", (String) it.next());
                    }
                    if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                        Result.Companion companion118 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                            runner.setPhase(Runner.Phase.FAILED);
                            runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                        }
                        runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                        updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                        active = false;
                        stopSelf();
                        return;
                    }
                    str17 = "root on boot";
                    str3 = "boot root: ";
                    runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                } else {
                    str16 = str13;
                    str17 = "root on boot";
                    str3 = "boot root: ";
                }
                str18 = str17;
                String str514 = str16;
                i = 2;
                r35 = runner;
                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                z5 = false;
                r6 = 0;
                while (true) {
                    if (r6 >= 12) {
                        str10 = str10;
                        r7 = r35;
                        str18 = str18;
                        break;
                    }
                    ?? r39 = r6;
                    str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                    if (str49 != null) {
                        doubleOrNull = StringsKt.toDoubleOrNull(str49);
                    } else {
                        doubleOrNull = null;
                    }
                    if (doubleOrNull != null) {
                    }
                    z5 = true;
                    r7 = r35;
                    break;
                }
                if (z5) {
                    str19 = "preflight done - device quiet";
                } else {
                    str19 = "preflight timed out - running anyway";
                }
                r7.log("INFO", str19);
                updateNote("rooting", "starting the engine");
                str20 = str18;
                str21 = str10;
                r36 = r7;
                sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                if (z4) {
                    str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                } else {
                    str22 = "";
                }
                str23 = str22;
                str24 = str514;
                str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                str26 = "";
                i2 = 0;
                r37 = r36;
                while (true) {
                    if (i2 >= i) {
                        r46 = r37;
                        str27 = str20;
                        str2 = str21;
                        str28 = str26;
                        break;
                    }
                    if (active) {
                        r3 = r37;
                        str27 = str20;
                        str2 = str21;
                        string4 = str26;
                        int i13 = i2 + 1;
                        str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                        if (str44 == null) {
                            str45 = "";
                        } else {
                            str45 = str44;
                        }
                        i8 = i2;
                        str46 = str25;
                        r3.log("EXEC", "launch attempt " + i13 + ": " + str45);
                        i9 = 0;
                        r3 = r3;
                        while (true) {
                            if (i9 >= 10) {
                                r412 = r3;
                                str47 = str24;
                                str48 = str23;
                                str26 = string4;
                                break;
                            }
                            Thread.sleep(300L);
                            r413 = r3;
                            str47 = str24;
                            str48 = str23;
                            string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                            if (string4.length() > 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                str26 = string4;
                                r412 = r413;
                                break;
                            } else {
                                i9++;
                                str23 = str48;
                                str24 = str47;
                                r3 = r413;
                            }
                        }
                        if (str26.length() > 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            str28 = str26;
                            r46 = r412;
                            break;
                        }
                        i2 = i8 + 1;
                        str20 = str27;
                        str25 = str46;
                        str23 = str48;
                        str24 = str47;
                        str21 = str2;
                        r37 = r412;
                        i = 2;
                    } else {
                        Result.Companion companion119 = Result.INSTANCE;
                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                        Result.m6775constructorimpl(Unit.INSTANCE);
                        if (r37.getPhase() == Runner.Phase.RUNNING) {
                            ?? r18 = r37;
                            r18.setPhase(Runner.Phase.FAILED);
                            str43 = str21;
                            r18.setError(str43);
                            r2 = r18;
                        } else {
                            r2 = r37;
                            str43 = str21;
                        }
                        r2.log(str6, str3 + str43);
                        updateNote(str20, str43);
                        active = false;
                        stopSelf();
                        return;
                    }
                }
                if (str28.length() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                str29 = "WARN";
                if (z6) {
                    r13 = r46;
                    r13.log("WARN", "engine pid not confirmed - watching anyway");
                    r5 = r13;
                } else {
                    r5 = r46;
                }
                if (string.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    r47 = r5;
                    str30 = str;
                    sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                    r48 = r47;
                } else {
                    r48 = r5;
                    str30 = str;
                }
                jElapsedRealtime = SystemClock.elapsedRealtime();
                z8 = false;
                i3 = 0;
                str31 = str30;
                i4 = 0;
                r49 = r48;
                while (true) {
                    if (active) {
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                            Thread.sleep(7500L);
                            if (z4) {
                                r410 = r49;
                                z12 = z8;
                                if (suAlive(str31)) {
                                    z17 = true;
                                    str32 = str31;
                                    r51 = r410;
                                    break;
                                }
                                r411 = r410;
                                str34 = str31;
                                strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                    }
                                }));
                                i5 = i3;
                                r411 = r411;
                                while (i5 < list.size()) {
                                    r8 = r411;
                                    r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                    i5++;
                                    r411 = r8;
                                }
                                r4 = r411;
                                if (strSh$default.length() == 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    i7 = i4 + 1;
                                    if (i7 >= 3) {
                                        r4.log(str29, "adb link lost - reconnecting");
                                        strRecoverLink2 = recoverLink();
                                        if (strRecoverLink2 != null) {
                                            Unit unit19 = Unit.INSTANCE;
                                            Unit unit110 = Unit.INSTANCE;
                                        } else {
                                            strRecoverLink2 = str34;
                                        }
                                        i4 = 0;
                                        str35 = strRecoverLink2;
                                    } else {
                                        i4 = i7;
                                        str35 = str34;
                                    }
                                } else {
                                    i4 = 0;
                                    str35 = str34;
                                }
                                if (str28.length() > 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    str40 = str15;
                                    str41 = str14;
                                    str42 = str35;
                                    r53 = r4;
                                    i6 = i5;
                                    str38 = str29;
                                    str39 = str41;
                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                        Thread.sleep(1200L);
                                        if (!suAlive(str42)) {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                str32 = str36;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            z17 = true;
                                            str32 = str42;
                                            r51 = r53;
                                            break;
                                        }
                                    } else {
                                        str37 = str40;
                                        str36 = str42;
                                        r52 = r53;
                                    }
                                } else {
                                    str36 = str35;
                                    r52 = r4;
                                    str37 = str15;
                                    str38 = str29;
                                    str39 = str14;
                                    i6 = i5;
                                }
                                long jElapsedRealtime8 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                long j7 = 60;
                                String str515 = str28;
                                updateNote("rooting", "waiting for root " + (jElapsedRealtime8 / j7) + "m " + (jElapsedRealtime8 % j7) + "s");
                                i3 = i6;
                                z8 = z12;
                                str31 = str36;
                                str28 = str515;
                                r49 = r52;
                                str14 = str39;
                                str29 = str38;
                                str15 = str37;
                            } else {
                                r410 = r49;
                                z12 = z8;
                                if (suAlive(str31)) {
                                    z17 = true;
                                    str32 = str31;
                                    r51 = r410;
                                    break;
                                }
                                r411 = r410;
                                str34 = str31;
                                strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                    }
                                }));
                                i5 = i3;
                                r411 = r411;
                                while (i5 < list.size()) {
                                    r8 = r411;
                                    r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                    i5++;
                                    r411 = r8;
                                }
                                r4 = r411;
                                if (strSh$default.length() == 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z13) {
                                    i7 = i4 + 1;
                                    if (i7 >= 3) {
                                        r4.log(str29, "adb link lost - reconnecting");
                                        strRecoverLink2 = recoverLink();
                                        if (strRecoverLink2 != null) {
                                            Unit unit111 = Unit.INSTANCE;
                                            Unit unit112 = Unit.INSTANCE;
                                        } else {
                                            strRecoverLink2 = str34;
                                        }
                                        i4 = 0;
                                        str35 = strRecoverLink2;
                                    } else {
                                        i4 = i7;
                                        str35 = str34;
                                    }
                                } else {
                                    i4 = 0;
                                    str35 = str34;
                                }
                                if (str28.length() > 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    str40 = str15;
                                    str41 = str14;
                                    str42 = str35;
                                    r53 = r4;
                                    i6 = i5;
                                    str38 = str29;
                                    str39 = str41;
                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                        Thread.sleep(1200L);
                                        if (!suAlive(str42)) {
                                            str37 = str40;
                                            str36 = str42;
                                            r52 = r53;
                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                str32 = str36;
                                                r51 = r53;
                                                break;
                                            }
                                        } else {
                                            z17 = true;
                                            str32 = str42;
                                            r51 = r53;
                                            break;
                                        }
                                    } else {
                                        str37 = str40;
                                        str36 = str42;
                                        r52 = r53;
                                    }
                                } else {
                                    str36 = str35;
                                    r52 = r4;
                                    str37 = str15;
                                    str38 = str29;
                                    str39 = str14;
                                    i6 = i5;
                                }
                                long jElapsedRealtime9 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                long j8 = 60;
                                String str516 = str28;
                                updateNote("rooting", "waiting for root " + (jElapsedRealtime9 / j8) + "m " + (jElapsedRealtime9 % j8) + "s");
                                i3 = i6;
                                z8 = z12;
                                str31 = str36;
                                str28 = str516;
                                r49 = r52;
                                str14 = str39;
                                str29 = str38;
                                str15 = str37;
                            }
                        }
                    }
                    r51 = r49;
                    str32 = str31;
                    break;
                }
                if (z17) {
                    strRecoverLink = recoverLink();
                    if (strRecoverLink != null) {
                        str32 = strRecoverLink;
                        Unit unit113 = Unit.INSTANCE;
                        Unit unit114 = Unit.INSTANCE;
                    }
                    if (str32.length() > 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    z17 = z10;
                    str = str32;
                } else {
                    str = str32;
                }
                if (z17) {
                    str33 = "root is live (uid 0)";
                    str7 = "root active";
                } else {
                    str7 = "no root this boot";
                    string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                    if (string3.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        string3 = "the engine exited before root";
                    }
                    str33 = string3;
                }
                Result.Companion companion1110 = Result.INSTANCE;
                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                Result.m6775constructorimpl(Unit.INSTANCE);
                if (z17) {
                    r12 = r51;
                    r12.setPhase(Runner.Phase.DONE);
                    r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                    r12.setRooted(true);
                    RootState.INSTANCE.setRooted(true);
                } else {
                    r10 = r51;
                    if (r10.getPhase() == Runner.Phase.RUNNING) {
                        r11 = r10;
                        r10.setPhase(Runner.Phase.FAILED);
                        r10.setError(str33);
                        r11 = r10;
                    }
                }
                if (z17) {
                    r11 = r12;
                    str6 = str4;
                }
                r11 = r12;
                r11.log(str6, str3 + str33);
                updateNote(str7, str33);
                active = false;
                stopSelf();
                return;
            }
            try {
                if (!wirelessOn()) {
                    setWireless(true);
                    Thread.sleep(2500L);
                }
                AdbBin.INSTANCE.startServer(this);
                updateNote("root on boot", "waiting for wireless adb");
                str = "";
                try {
                    strAwaitSerial = awaitSerial(180000L, new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BootRootService.run$lambda$15(companion, (String) obj);
                        }
                    });
                    if (strAwaitSerial == null) {
                        strAwaitSerial = "";
                    }
                    str = strAwaitSerial;
                    try {
                        if (str.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            try {
                                Result.Companion companion20 = Result.INSTANCE;
                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                Result.m6775constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion21 = Result.INSTANCE;
                                Result.m6775constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (companion.getPhase() == Runner.Phase.RUNNING) {
                                companion.setPhase(Runner.Phase.FAILED);
                                companion.setError("wireless adb did not come up in 3 min");
                            }
                            companion.log("ERR", "boot root: wireless adb did not come up in 3 min");
                            updateNote("root on boot", "wireless adb did not come up in 3 min");
                            active = false;
                            stopSelf();
                            return;
                        }
                        companion.log("INFO", "adb connected: " + ((Object) str));
                        if (suAlive(str)) {
                            try {
                                Result.Companion companion22 = Result.INSTANCE;
                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                Result.m6775constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion23 = Result.INSTANCE;
                                Result.m6775constructorimpl(ResultKt.createFailure(th3));
                            }
                            companion.setPhase(Runner.Phase.DONE);
                            companion.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                            companion.setRooted(true);
                            RootState.INSTANCE.setRooted(true);
                            companion.log("OK", "boot root: root is live (uid 0)");
                            updateNote("root active", "root is live (uid 0)");
                            active = false;
                            stopSelf();
                            return;
                        }
                        str10 = "did not start";
                        runner = companion;
                        str4 = "OK";
                        str6 = "ERR";
                        try {
                            string = StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/sys/kernel/random/boot_id 2>/dev/null", 0, 4, null)).toString();
                            try {
                                string2 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null)).toString();
                                if (string.length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    headsetDetect = Headset.INSTANCE.detect();
                                    if (headsetDetect != null) {
                                        z3 = false;
                                        z4 = z3;
                                        String str517 = getApplicationInfo().nativeLibraryDir;
                                        if (z4) {
                                            str11 = "libtiramisu-q2.so";
                                        } else {
                                            str11 = "libtiramisu.so";
                                        }
                                        file = new File(str517, str11);
                                        if (!file.isFile()) {
                                            Result.Companion companion1111 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                runner.setPhase(Runner.Phase.FAILED);
                                                runner.setError("engine missing from the install");
                                            }
                                            runner.log(str6, "boot root: engine missing from the install");
                                            updateNote("root on boot", "engine missing from the install");
                                            active = false;
                                            stopSelf();
                                            return;
                                        }
                                        if (z4) {
                                            str12 = "/data/local/tmp/tiramisu-q2";
                                        } else {
                                            str12 = "/data/local/tmp/tiramisu";
                                        }
                                        str13 = str12;
                                        updateNote("rooting", "pushing the engine");
                                        Result.Companion companion1112 = Result.INSTANCE;
                                        BootRootService bootRootService9 = this;
                                        AdbBin adbBin5 = AdbBin.INSTANCE;
                                        str14 = " 2>/dev/null || echo GONE";
                                        BootRootService bootRootService10 = bootRootService9;
                                        String absolutePath5 = file.getAbsolutePath();
                                        str15 = "test -d /proc/";
                                        Intrinsics.checkNotNullExpressionValue(absolutePath5, "getAbsolutePath(...)");
                                        objM6775constructorimpl = Result.m6775constructorimpl(adbBin5.push(bootRootService10, str, absolutePath5, str13));
                                        if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                                            Result.Companion companion1113 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                runner.setPhase(Runner.Phase.FAILED);
                                                runner.setError("engine push failed");
                                            }
                                            runner.log(str6, "boot root: engine push failed");
                                            updateNote("root on boot", "engine push failed");
                                            active = false;
                                            stopSelf();
                                            return;
                                        }
                                        sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                                        runner.log("EXEC", "engine pushed");
                                        if (z4) {
                                            Runner.INSTANCE.getInstance().ensureStaged(this);
                                            str16 = str13;
                                            strM127sh = m127sh(str, str16 + " --preflight", 60);
                                            it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return BootRootService.run$lambda$17((String) obj);
                                                }
                                            }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                                }
                                            }).iterator();
                                            while (it.hasNext()) {
                                                runner.log("EXEC", (String) it.next());
                                            }
                                            if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                                Result.Companion companion1114 = Result.INSTANCE;
                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                Result.m6775constructorimpl(Unit.INSTANCE);
                                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                    runner.setPhase(Runner.Phase.FAILED);
                                                    runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                                }
                                                runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                                updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                            str17 = "root on boot";
                                            str3 = "boot root: ";
                                            runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                                        } else {
                                            str16 = str13;
                                            str17 = "root on boot";
                                            str3 = "boot root: ";
                                        }
                                        str18 = str17;
                                        String str518 = str16;
                                        i = 2;
                                        r35 = runner;
                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                                        z5 = false;
                                        r6 = 0;
                                        while (true) {
                                            if (r6 >= 12) {
                                                str10 = str10;
                                                r7 = r35;
                                                str18 = str18;
                                                break;
                                            }
                                            ?? r310 = r6;
                                            str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                                            if (str49 != null) {
                                                doubleOrNull = StringsKt.toDoubleOrNull(str49);
                                            } else {
                                                doubleOrNull = null;
                                            }
                                            if (doubleOrNull != null) {
                                            }
                                            z5 = true;
                                            r7 = r35;
                                            break;
                                        }
                                        if (z5) {
                                            str19 = "preflight done - device quiet";
                                        } else {
                                            str19 = "preflight timed out - running anyway";
                                        }
                                        r7.log("INFO", str19);
                                        updateNote("rooting", "starting the engine");
                                        str20 = str18;
                                        str21 = str10;
                                        r36 = r7;
                                        sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                                        if (z4) {
                                            str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                                        } else {
                                            str22 = "";
                                        }
                                        str23 = str22;
                                        str24 = str518;
                                        str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                                        str26 = "";
                                        i2 = 0;
                                        r37 = r36;
                                        while (true) {
                                            if (i2 >= i) {
                                                r46 = r37;
                                                str27 = str20;
                                                str2 = str21;
                                                str28 = str26;
                                                break;
                                            }
                                            if (active) {
                                                r3 = r37;
                                                str27 = str20;
                                                str2 = str21;
                                                string4 = str26;
                                                int i14 = i2 + 1;
                                                str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                                                if (str44 == null) {
                                                    str45 = "";
                                                } else {
                                                    str45 = str44;
                                                }
                                                i8 = i2;
                                                str46 = str25;
                                                r3.log("EXEC", "launch attempt " + i14 + ": " + str45);
                                                i9 = 0;
                                                r3 = r3;
                                                while (true) {
                                                    if (i9 >= 10) {
                                                        r412 = r3;
                                                        str47 = str24;
                                                        str48 = str23;
                                                        str26 = string4;
                                                        break;
                                                    }
                                                    Thread.sleep(300L);
                                                    r413 = r3;
                                                    str47 = str24;
                                                    str48 = str23;
                                                    string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                                    if (string4.length() > 0) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    if (z16) {
                                                        str26 = string4;
                                                        r412 = r413;
                                                        break;
                                                    } else {
                                                        i9++;
                                                        str23 = str48;
                                                        str24 = str47;
                                                        r3 = r413;
                                                    }
                                                }
                                                if (str26.length() > 0) {
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (z15) {
                                                    str28 = str26;
                                                    r46 = r412;
                                                    break;
                                                }
                                                i2 = i8 + 1;
                                                str20 = str27;
                                                str25 = str46;
                                                str23 = str48;
                                                str24 = str47;
                                                str21 = str2;
                                                r37 = r412;
                                                i = 2;
                                            } else {
                                                Result.Companion companion1115 = Result.INSTANCE;
                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                Result.m6775constructorimpl(Unit.INSTANCE);
                                                if (r37.getPhase() == Runner.Phase.RUNNING) {
                                                    ?? r19 = r37;
                                                    r19.setPhase(Runner.Phase.FAILED);
                                                    str43 = str21;
                                                    r19.setError(str43);
                                                    r2 = r19;
                                                } else {
                                                    r2 = r37;
                                                    str43 = str21;
                                                }
                                                r2.log(str6, str3 + str43);
                                                updateNote(str20, str43);
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                        }
                                        if (str28.length() == 0) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        str29 = "WARN";
                                        if (z6) {
                                            r13 = r46;
                                            r13.log("WARN", "engine pid not confirmed - watching anyway");
                                            r5 = r13;
                                        } else {
                                            r5 = r46;
                                        }
                                        if (string.length() > 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            r47 = r5;
                                            str30 = str;
                                            sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                                            r48 = r47;
                                        } else {
                                            r48 = r5;
                                            str30 = str;
                                        }
                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                        z8 = false;
                                        i3 = 0;
                                        str31 = str30;
                                        i4 = 0;
                                        r49 = r48;
                                        while (true) {
                                            if (active) {
                                                if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                                    Thread.sleep(7500L);
                                                    if (z4) {
                                                        r410 = r49;
                                                        z12 = z8;
                                                        if (suAlive(str31)) {
                                                            z17 = true;
                                                            str32 = str31;
                                                            r51 = r410;
                                                            break;
                                                        }
                                                        r411 = r410;
                                                        str34 = str31;
                                                        strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                        list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                            }
                                                        }));
                                                        i5 = i3;
                                                        r411 = r411;
                                                        while (i5 < list.size()) {
                                                            r8 = r411;
                                                            r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                            i5++;
                                                            r411 = r8;
                                                        }
                                                        r4 = r411;
                                                        if (strSh$default.length() == 0) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        if (z13) {
                                                            i7 = i4 + 1;
                                                            if (i7 >= 3) {
                                                                r4.log(str29, "adb link lost - reconnecting");
                                                                strRecoverLink2 = recoverLink();
                                                                if (strRecoverLink2 != null) {
                                                                    Unit unit115 = Unit.INSTANCE;
                                                                    Unit unit116 = Unit.INSTANCE;
                                                                } else {
                                                                    strRecoverLink2 = str34;
                                                                }
                                                                i4 = 0;
                                                                str35 = strRecoverLink2;
                                                            } else {
                                                                i4 = i7;
                                                                str35 = str34;
                                                            }
                                                        } else {
                                                            i4 = 0;
                                                            str35 = str34;
                                                        }
                                                        if (str28.length() > 0) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        if (z14) {
                                                            str40 = str15;
                                                            str41 = str14;
                                                            str42 = str35;
                                                            r53 = r4;
                                                            i6 = i5;
                                                            str38 = str29;
                                                            str39 = str41;
                                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                Thread.sleep(1200L);
                                                                if (!suAlive(str42)) {
                                                                    str37 = str40;
                                                                    str36 = str42;
                                                                    r52 = r53;
                                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                        str32 = str36;
                                                                        r51 = r53;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z17 = true;
                                                                    str32 = str42;
                                                                    r51 = r53;
                                                                    break;
                                                                }
                                                            } else {
                                                                str37 = str40;
                                                                str36 = str42;
                                                                r52 = r53;
                                                            }
                                                        } else {
                                                            str36 = str35;
                                                            r52 = r4;
                                                            str37 = str15;
                                                            str38 = str29;
                                                            str39 = str14;
                                                            i6 = i5;
                                                        }
                                                        long jElapsedRealtime10 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                        long j9 = 60;
                                                        String str519 = str28;
                                                        updateNote("rooting", "waiting for root " + (jElapsedRealtime10 / j9) + "m " + (jElapsedRealtime10 % j9) + "s");
                                                        i3 = i6;
                                                        z8 = z12;
                                                        str31 = str36;
                                                        str28 = str519;
                                                        r49 = r52;
                                                        str14 = str39;
                                                        str29 = str38;
                                                        str15 = str37;
                                                    } else {
                                                        r410 = r49;
                                                        z12 = z8;
                                                        if (suAlive(str31)) {
                                                            z17 = true;
                                                            str32 = str31;
                                                            r51 = r410;
                                                            break;
                                                        }
                                                        r411 = r410;
                                                        str34 = str31;
                                                        strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                        list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                            }
                                                        }));
                                                        i5 = i3;
                                                        r411 = r411;
                                                        while (i5 < list.size()) {
                                                            r8 = r411;
                                                            r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                            i5++;
                                                            r411 = r8;
                                                        }
                                                        r4 = r411;
                                                        if (strSh$default.length() == 0) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        if (z13) {
                                                            i7 = i4 + 1;
                                                            if (i7 >= 3) {
                                                                r4.log(str29, "adb link lost - reconnecting");
                                                                strRecoverLink2 = recoverLink();
                                                                if (strRecoverLink2 != null) {
                                                                    Unit unit117 = Unit.INSTANCE;
                                                                    Unit unit118 = Unit.INSTANCE;
                                                                } else {
                                                                    strRecoverLink2 = str34;
                                                                }
                                                                i4 = 0;
                                                                str35 = strRecoverLink2;
                                                            } else {
                                                                i4 = i7;
                                                                str35 = str34;
                                                            }
                                                        } else {
                                                            i4 = 0;
                                                            str35 = str34;
                                                        }
                                                        if (str28.length() > 0) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        if (z14) {
                                                            str40 = str15;
                                                            str41 = str14;
                                                            str42 = str35;
                                                            r53 = r4;
                                                            i6 = i5;
                                                            str38 = str29;
                                                            str39 = str41;
                                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                Thread.sleep(1200L);
                                                                if (!suAlive(str42)) {
                                                                    str37 = str40;
                                                                    str36 = str42;
                                                                    r52 = r53;
                                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                        str32 = str36;
                                                                        r51 = r53;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z17 = true;
                                                                    str32 = str42;
                                                                    r51 = r53;
                                                                    break;
                                                                }
                                                            } else {
                                                                str37 = str40;
                                                                str36 = str42;
                                                                r52 = r53;
                                                            }
                                                        } else {
                                                            str36 = str35;
                                                            r52 = r4;
                                                            str37 = str15;
                                                            str38 = str29;
                                                            str39 = str14;
                                                            i6 = i5;
                                                        }
                                                        long jElapsedRealtime11 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                        long j10 = 60;
                                                        String str5110 = str28;
                                                        updateNote("rooting", "waiting for root " + (jElapsedRealtime11 / j10) + "m " + (jElapsedRealtime11 % j10) + "s");
                                                        i3 = i6;
                                                        z8 = z12;
                                                        str31 = str36;
                                                        str28 = str5110;
                                                        r49 = r52;
                                                        str14 = str39;
                                                        str29 = str38;
                                                        str15 = str37;
                                                    }
                                                }
                                            }
                                            r51 = r49;
                                            str32 = str31;
                                            break;
                                        }
                                        if (z17) {
                                            strRecoverLink = recoverLink();
                                            if (strRecoverLink != null) {
                                                str32 = strRecoverLink;
                                                Unit unit119 = Unit.INSTANCE;
                                                Unit unit1110 = Unit.INSTANCE;
                                            }
                                            if (str32.length() > 0) {
                                                z9 = true;
                                            } else {
                                                z9 = false;
                                            }
                                            if (z9) {
                                                z10 = false;
                                            } else {
                                                z10 = false;
                                            }
                                            z17 = z10;
                                            str = str32;
                                        } else {
                                            str = str32;
                                        }
                                        if (z17) {
                                            str33 = "root is live (uid 0)";
                                            str7 = "root active";
                                        } else {
                                            str7 = "no root this boot";
                                            string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                                            if (string3.length() == 0) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            if (z11) {
                                                string3 = "the engine exited before root";
                                            }
                                            str33 = string3;
                                        }
                                        Result.Companion companion1116 = Result.INSTANCE;
                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                        if (z17) {
                                            r12 = r51;
                                            r12.setPhase(Runner.Phase.DONE);
                                            r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                            r12.setRooted(true);
                                            RootState.INSTANCE.setRooted(true);
                                        } else {
                                            r10 = r51;
                                            if (r10.getPhase() == Runner.Phase.RUNNING) {
                                                r11 = r10;
                                                r10.setPhase(Runner.Phase.FAILED);
                                                r10.setError(str33);
                                                r11 = r10;
                                            }
                                        }
                                        if (z17) {
                                            r11 = r12;
                                            str6 = str4;
                                        }
                                        r11 = r12;
                                        r11.log(str6, str3 + str33);
                                        updateNote(str7, str33);
                                        active = false;
                                        stopSelf();
                                        return;
                                    }
                                    if (headsetDetect.getQ2Engine()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    z4 = z3;
                                    String str5111 = getApplicationInfo().nativeLibraryDir;
                                    if (z4) {
                                        str11 = "libtiramisu-q2.so";
                                    } else {
                                        str11 = "libtiramisu.so";
                                    }
                                    file = new File(str5111, str11);
                                    if (!file.isFile()) {
                                        Result.Companion companion1117 = Result.INSTANCE;
                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                                            runner.setPhase(Runner.Phase.FAILED);
                                            runner.setError("engine missing from the install");
                                        }
                                        runner.log(str6, "boot root: engine missing from the install");
                                        updateNote("root on boot", "engine missing from the install");
                                        active = false;
                                        stopSelf();
                                        return;
                                    }
                                    if (z4) {
                                        str12 = "/data/local/tmp/tiramisu-q2";
                                    } else {
                                        str12 = "/data/local/tmp/tiramisu";
                                    }
                                    str13 = str12;
                                    updateNote("rooting", "pushing the engine");
                                    Result.Companion companion1118 = Result.INSTANCE;
                                    BootRootService bootRootService11 = this;
                                    AdbBin adbBin6 = AdbBin.INSTANCE;
                                    str14 = " 2>/dev/null || echo GONE";
                                    BootRootService bootRootService12 = bootRootService11;
                                    String absolutePath6 = file.getAbsolutePath();
                                    str15 = "test -d /proc/";
                                    Intrinsics.checkNotNullExpressionValue(absolutePath6, "getAbsolutePath(...)");
                                    objM6775constructorimpl = Result.m6775constructorimpl(adbBin6.push(bootRootService12, str, absolutePath6, str13));
                                    if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                                        Result.Companion companion1119 = Result.INSTANCE;
                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                                            runner.setPhase(Runner.Phase.FAILED);
                                            runner.setError("engine push failed");
                                        }
                                        runner.log(str6, "boot root: engine push failed");
                                        updateNote("root on boot", "engine push failed");
                                        active = false;
                                        stopSelf();
                                        return;
                                    }
                                    sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                                    runner.log("EXEC", "engine pushed");
                                    if (z4) {
                                        Runner.INSTANCE.getInstance().ensureStaged(this);
                                        str16 = str13;
                                        strM127sh = m127sh(str, str16 + " --preflight", 60);
                                        it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return BootRootService.run$lambda$17((String) obj);
                                            }
                                        }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                            }
                                        }).iterator();
                                        while (it.hasNext()) {
                                            runner.log("EXEC", (String) it.next());
                                        }
                                        if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                            Result.Companion companion11110 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                runner.setPhase(Runner.Phase.FAILED);
                                                runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                            }
                                            runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                            updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                            active = false;
                                            stopSelf();
                                            return;
                                        }
                                        str17 = "root on boot";
                                        str3 = "boot root: ";
                                        runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                                    } else {
                                        str16 = str13;
                                        str17 = "root on boot";
                                        str3 = "boot root: ";
                                    }
                                    str18 = str17;
                                    String str5112 = str16;
                                    i = 2;
                                    r35 = runner;
                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                                    z5 = false;
                                    r6 = 0;
                                    while (true) {
                                        if (r6 >= 12) {
                                            str10 = str10;
                                            r7 = r35;
                                            str18 = str18;
                                            break;
                                        }
                                        ?? r311 = r6;
                                        str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                                        if (str49 != null) {
                                            doubleOrNull = StringsKt.toDoubleOrNull(str49);
                                        } else {
                                            doubleOrNull = null;
                                        }
                                        if (doubleOrNull != null) {
                                        }
                                        z5 = true;
                                        r7 = r35;
                                        break;
                                    }
                                    if (z5) {
                                        str19 = "preflight done - device quiet";
                                    } else {
                                        str19 = "preflight timed out - running anyway";
                                    }
                                    r7.log("INFO", str19);
                                    updateNote("rooting", "starting the engine");
                                    str20 = str18;
                                    str21 = str10;
                                    r36 = r7;
                                    sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                                    if (z4) {
                                        str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                                    } else {
                                        str22 = "";
                                    }
                                    str23 = str22;
                                    str24 = str5112;
                                    str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                                    str26 = "";
                                    i2 = 0;
                                    r37 = r36;
                                    while (true) {
                                        if (i2 >= i) {
                                            r46 = r37;
                                            str27 = str20;
                                            str2 = str21;
                                            str28 = str26;
                                            break;
                                        }
                                        if (active) {
                                            r3 = r37;
                                            str27 = str20;
                                            str2 = str21;
                                            string4 = str26;
                                            int i15 = i2 + 1;
                                            str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                                            if (str44 == null) {
                                                str45 = "";
                                            } else {
                                                str45 = str44;
                                            }
                                            i8 = i2;
                                            str46 = str25;
                                            r3.log("EXEC", "launch attempt " + i15 + ": " + str45);
                                            i9 = 0;
                                            r3 = r3;
                                            while (true) {
                                                if (i9 >= 10) {
                                                    r412 = r3;
                                                    str47 = str24;
                                                    str48 = str23;
                                                    str26 = string4;
                                                    break;
                                                }
                                                Thread.sleep(300L);
                                                r413 = r3;
                                                str47 = str24;
                                                str48 = str23;
                                                string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                                if (string4.length() > 0) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                if (z16) {
                                                    str26 = string4;
                                                    r412 = r413;
                                                    break;
                                                } else {
                                                    i9++;
                                                    str23 = str48;
                                                    str24 = str47;
                                                    r3 = r413;
                                                }
                                            }
                                            if (str26.length() > 0) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (z15) {
                                                str28 = str26;
                                                r46 = r412;
                                                break;
                                            }
                                            i2 = i8 + 1;
                                            str20 = str27;
                                            str25 = str46;
                                            str23 = str48;
                                            str24 = str47;
                                            str21 = str2;
                                            r37 = r412;
                                            i = 2;
                                        } else {
                                            Result.Companion companion11111 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (r37.getPhase() == Runner.Phase.RUNNING) {
                                                ?? r110 = r37;
                                                r110.setPhase(Runner.Phase.FAILED);
                                                str43 = str21;
                                                r110.setError(str43);
                                                r2 = r110;
                                            } else {
                                                r2 = r37;
                                                str43 = str21;
                                            }
                                            r2.log(str6, str3 + str43);
                                            updateNote(str20, str43);
                                            active = false;
                                            stopSelf();
                                            return;
                                        }
                                    }
                                    if (str28.length() == 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    str29 = "WARN";
                                    if (z6) {
                                        r13 = r46;
                                        r13.log("WARN", "engine pid not confirmed - watching anyway");
                                        r5 = r13;
                                    } else {
                                        r5 = r46;
                                    }
                                    if (string.length() > 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        r47 = r5;
                                        str30 = str;
                                        sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                                        r48 = r47;
                                    } else {
                                        r48 = r5;
                                        str30 = str;
                                    }
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    z8 = false;
                                    i3 = 0;
                                    str31 = str30;
                                    i4 = 0;
                                    r49 = r48;
                                    while (true) {
                                        if (active) {
                                            if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                                Thread.sleep(7500L);
                                                if (z4) {
                                                    r410 = r49;
                                                    z12 = z8;
                                                    if (suAlive(str31)) {
                                                        z17 = true;
                                                        str32 = str31;
                                                        r51 = r410;
                                                        break;
                                                    }
                                                    r411 = r410;
                                                    str34 = str31;
                                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                        }
                                                    }));
                                                    i5 = i3;
                                                    r411 = r411;
                                                    while (i5 < list.size()) {
                                                        r8 = r411;
                                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                        i5++;
                                                        r411 = r8;
                                                    }
                                                    r4 = r411;
                                                    if (strSh$default.length() == 0) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    if (z13) {
                                                        i7 = i4 + 1;
                                                        if (i7 >= 3) {
                                                            r4.log(str29, "adb link lost - reconnecting");
                                                            strRecoverLink2 = recoverLink();
                                                            if (strRecoverLink2 != null) {
                                                                Unit unit1111 = Unit.INSTANCE;
                                                                Unit unit1112 = Unit.INSTANCE;
                                                            } else {
                                                                strRecoverLink2 = str34;
                                                            }
                                                            i4 = 0;
                                                            str35 = strRecoverLink2;
                                                        } else {
                                                            i4 = i7;
                                                            str35 = str34;
                                                        }
                                                    } else {
                                                        i4 = 0;
                                                        str35 = str34;
                                                    }
                                                    if (str28.length() > 0) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    if (z14) {
                                                        str40 = str15;
                                                        str41 = str14;
                                                        str42 = str35;
                                                        r53 = r4;
                                                        i6 = i5;
                                                        str38 = str29;
                                                        str39 = str41;
                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                            Thread.sleep(1200L);
                                                            if (!suAlive(str42)) {
                                                                str37 = str40;
                                                                str36 = str42;
                                                                r52 = r53;
                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                    str32 = str36;
                                                                    r51 = r53;
                                                                    break;
                                                                }
                                                            } else {
                                                                z17 = true;
                                                                str32 = str42;
                                                                r51 = r53;
                                                                break;
                                                            }
                                                        } else {
                                                            str37 = str40;
                                                            str36 = str42;
                                                            r52 = r53;
                                                        }
                                                    } else {
                                                        str36 = str35;
                                                        r52 = r4;
                                                        str37 = str15;
                                                        str38 = str29;
                                                        str39 = str14;
                                                        i6 = i5;
                                                    }
                                                    long jElapsedRealtime12 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                    long j11 = 60;
                                                    String str5113 = str28;
                                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime12 / j11) + "m " + (jElapsedRealtime12 % j11) + "s");
                                                    i3 = i6;
                                                    z8 = z12;
                                                    str31 = str36;
                                                    str28 = str5113;
                                                    r49 = r52;
                                                    str14 = str39;
                                                    str29 = str38;
                                                    str15 = str37;
                                                } else {
                                                    r410 = r49;
                                                    z12 = z8;
                                                    if (suAlive(str31)) {
                                                        z17 = true;
                                                        str32 = str31;
                                                        r51 = r410;
                                                        break;
                                                    }
                                                    r411 = r410;
                                                    str34 = str31;
                                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                        }
                                                    }));
                                                    i5 = i3;
                                                    r411 = r411;
                                                    while (i5 < list.size()) {
                                                        r8 = r411;
                                                        r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                        i5++;
                                                        r411 = r8;
                                                    }
                                                    r4 = r411;
                                                    if (strSh$default.length() == 0) {
                                                        z13 = true;
                                                    } else {
                                                        z13 = false;
                                                    }
                                                    if (z13) {
                                                        i7 = i4 + 1;
                                                        if (i7 >= 3) {
                                                            r4.log(str29, "adb link lost - reconnecting");
                                                            strRecoverLink2 = recoverLink();
                                                            if (strRecoverLink2 != null) {
                                                                Unit unit1113 = Unit.INSTANCE;
                                                                Unit unit1114 = Unit.INSTANCE;
                                                            } else {
                                                                strRecoverLink2 = str34;
                                                            }
                                                            i4 = 0;
                                                            str35 = strRecoverLink2;
                                                        } else {
                                                            i4 = i7;
                                                            str35 = str34;
                                                        }
                                                    } else {
                                                        i4 = 0;
                                                        str35 = str34;
                                                    }
                                                    if (str28.length() > 0) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    if (z14) {
                                                        str40 = str15;
                                                        str41 = str14;
                                                        str42 = str35;
                                                        r53 = r4;
                                                        i6 = i5;
                                                        str38 = str29;
                                                        str39 = str41;
                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                            Thread.sleep(1200L);
                                                            if (!suAlive(str42)) {
                                                                str37 = str40;
                                                                str36 = str42;
                                                                r52 = r53;
                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                    str32 = str36;
                                                                    r51 = r53;
                                                                    break;
                                                                }
                                                            } else {
                                                                z17 = true;
                                                                str32 = str42;
                                                                r51 = r53;
                                                                break;
                                                            }
                                                        } else {
                                                            str37 = str40;
                                                            str36 = str42;
                                                            r52 = r53;
                                                        }
                                                    } else {
                                                        str36 = str35;
                                                        r52 = r4;
                                                        str37 = str15;
                                                        str38 = str29;
                                                        str39 = str14;
                                                        i6 = i5;
                                                    }
                                                    long jElapsedRealtime13 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                    long j12 = 60;
                                                    String str5114 = str28;
                                                    updateNote("rooting", "waiting for root " + (jElapsedRealtime13 / j12) + "m " + (jElapsedRealtime13 % j12) + "s");
                                                    i3 = i6;
                                                    z8 = z12;
                                                    str31 = str36;
                                                    str28 = str5114;
                                                    r49 = r52;
                                                    str14 = str39;
                                                    str29 = str38;
                                                    str15 = str37;
                                                }
                                            }
                                        }
                                        r51 = r49;
                                        str32 = str31;
                                        break;
                                    }
                                    if (z17) {
                                        strRecoverLink = recoverLink();
                                        if (strRecoverLink != null) {
                                            str32 = strRecoverLink;
                                            Unit unit1115 = Unit.INSTANCE;
                                            Unit unit1116 = Unit.INSTANCE;
                                        }
                                        if (str32.length() > 0) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z9) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        z17 = z10;
                                        str = str32;
                                    } else {
                                        str = str32;
                                    }
                                    if (z17) {
                                        str33 = "root is live (uid 0)";
                                        str7 = "root active";
                                    } else {
                                        str7 = "no root this boot";
                                        string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                                        if (string3.length() == 0) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            string3 = "the engine exited before root";
                                        }
                                        str33 = string3;
                                    }
                                    Result.Companion companion11112 = Result.INSTANCE;
                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                    if (z17) {
                                        r12 = r51;
                                        r12.setPhase(Runner.Phase.DONE);
                                        r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                        r12.setRooted(true);
                                        RootState.INSTANCE.setRooted(true);
                                    } else {
                                        r10 = r51;
                                        if (r10.getPhase() == Runner.Phase.RUNNING) {
                                            r11 = r10;
                                            r10.setPhase(Runner.Phase.FAILED);
                                            r10.setError(str33);
                                            r11 = r10;
                                        }
                                    }
                                    if (z17) {
                                        r11 = r12;
                                        str6 = str4;
                                    }
                                    r11 = r12;
                                    r11.log(str6, str3 + str33);
                                    updateNote(str7, str33);
                                    active = false;
                                    stopSelf();
                                    return;
                                }
                                try {
                                    if (Intrinsics.areEqual(string, string2)) {
                                        try {
                                            Result.Companion companion120 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th4) {
                                            Result.Companion companion24 = Result.INSTANCE;
                                            Result.m6775constructorimpl(ResultKt.createFailure(th4));
                                        }
                                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                                            Runner runner4 = runner;
                                            runner4.setPhase(Runner.Phase.FAILED);
                                            runner4.setError("this boot already spent its run");
                                            runner2 = runner4;
                                        } else {
                                            runner2 = runner;
                                        }
                                        runner2.log(str6, "boot root: this boot already spent its run");
                                        updateNote("root on boot", "this boot already spent its run");
                                        active = false;
                                        stopSelf();
                                        return;
                                    }
                                    try {
                                        headsetDetect = Headset.INSTANCE.detect();
                                        if (headsetDetect != null) {
                                            z3 = false;
                                            z4 = z3;
                                            String str5115 = getApplicationInfo().nativeLibraryDir;
                                            if (z4) {
                                                str11 = "libtiramisu-q2.so";
                                            } else {
                                                str11 = "libtiramisu.so";
                                            }
                                            file = new File(str5115, str11);
                                            if (!file.isFile()) {
                                                Result.Companion companion11113 = Result.INSTANCE;
                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                Result.m6775constructorimpl(Unit.INSTANCE);
                                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                    runner.setPhase(Runner.Phase.FAILED);
                                                    runner.setError("engine missing from the install");
                                                }
                                                runner.log(str6, "boot root: engine missing from the install");
                                                updateNote("root on boot", "engine missing from the install");
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                            if (z4) {
                                                str12 = "/data/local/tmp/tiramisu-q2";
                                            } else {
                                                str12 = "/data/local/tmp/tiramisu";
                                            }
                                            str13 = str12;
                                            updateNote("rooting", "pushing the engine");
                                            Result.Companion companion11114 = Result.INSTANCE;
                                            BootRootService bootRootService13 = this;
                                            AdbBin adbBin7 = AdbBin.INSTANCE;
                                            str14 = " 2>/dev/null || echo GONE";
                                            BootRootService bootRootService14 = bootRootService13;
                                            String absolutePath7 = file.getAbsolutePath();
                                            str15 = "test -d /proc/";
                                            Intrinsics.checkNotNullExpressionValue(absolutePath7, "getAbsolutePath(...)");
                                            objM6775constructorimpl = Result.m6775constructorimpl(adbBin7.push(bootRootService14, str, absolutePath7, str13));
                                            if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                                                Result.Companion companion11115 = Result.INSTANCE;
                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                Result.m6775constructorimpl(Unit.INSTANCE);
                                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                    runner.setPhase(Runner.Phase.FAILED);
                                                    runner.setError("engine push failed");
                                                }
                                                runner.log(str6, "boot root: engine push failed");
                                                updateNote("root on boot", "engine push failed");
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                            sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                                            runner.log("EXEC", "engine pushed");
                                            if (z4) {
                                                Runner.INSTANCE.getInstance().ensureStaged(this);
                                                str16 = str13;
                                                strM127sh = m127sh(str, str16 + " --preflight", 60);
                                                it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return BootRootService.run$lambda$17((String) obj);
                                                    }
                                                }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                                    }
                                                }).iterator();
                                                while (it.hasNext()) {
                                                    runner.log("EXEC", (String) it.next());
                                                }
                                                if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                                    Result.Companion companion11116 = Result.INSTANCE;
                                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                                    if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                        runner.setPhase(Runner.Phase.FAILED);
                                                        runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                                    }
                                                    runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                                    updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                                    active = false;
                                                    stopSelf();
                                                    return;
                                                }
                                                str17 = "root on boot";
                                                str3 = "boot root: ";
                                                runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                                            } else {
                                                str16 = str13;
                                                str17 = "root on boot";
                                                str3 = "boot root: ";
                                            }
                                            str18 = str17;
                                            String str5116 = str16;
                                            i = 2;
                                            r35 = runner;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                                            z5 = false;
                                            r6 = 0;
                                            while (true) {
                                                if (r6 >= 12) {
                                                    str10 = str10;
                                                    r7 = r35;
                                                    str18 = str18;
                                                    break;
                                                }
                                                ?? r312 = r6;
                                                str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                                                if (str49 != null) {
                                                    doubleOrNull = StringsKt.toDoubleOrNull(str49);
                                                } else {
                                                    doubleOrNull = null;
                                                }
                                                if (doubleOrNull != null) {
                                                }
                                                z5 = true;
                                                r7 = r35;
                                                break;
                                            }
                                            if (z5) {
                                                str19 = "preflight done - device quiet";
                                            } else {
                                                str19 = "preflight timed out - running anyway";
                                            }
                                            r7.log("INFO", str19);
                                            updateNote("rooting", "starting the engine");
                                            str20 = str18;
                                            str21 = str10;
                                            r36 = r7;
                                            sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                                            if (z4) {
                                                str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                                            } else {
                                                str22 = "";
                                            }
                                            str23 = str22;
                                            str24 = str5116;
                                            str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                                            str26 = "";
                                            i2 = 0;
                                            r37 = r36;
                                            while (true) {
                                                if (i2 >= i) {
                                                    r46 = r37;
                                                    str27 = str20;
                                                    str2 = str21;
                                                    str28 = str26;
                                                    break;
                                                }
                                                if (active) {
                                                    r3 = r37;
                                                    str27 = str20;
                                                    str2 = str21;
                                                    string4 = str26;
                                                    int i16 = i2 + 1;
                                                    str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                                                    if (str44 == null) {
                                                        str45 = "";
                                                    } else {
                                                        str45 = str44;
                                                    }
                                                    i8 = i2;
                                                    str46 = str25;
                                                    r3.log("EXEC", "launch attempt " + i16 + ": " + str45);
                                                    i9 = 0;
                                                    r3 = r3;
                                                    while (true) {
                                                        if (i9 >= 10) {
                                                            r412 = r3;
                                                            str47 = str24;
                                                            str48 = str23;
                                                            str26 = string4;
                                                            break;
                                                        }
                                                        Thread.sleep(300L);
                                                        r413 = r3;
                                                        str47 = str24;
                                                        str48 = str23;
                                                        string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                                        if (string4.length() > 0) {
                                                            z16 = true;
                                                        } else {
                                                            z16 = false;
                                                        }
                                                        if (z16) {
                                                            str26 = string4;
                                                            r412 = r413;
                                                            break;
                                                        } else {
                                                            i9++;
                                                            str23 = str48;
                                                            str24 = str47;
                                                            r3 = r413;
                                                        }
                                                    }
                                                    if (str26.length() > 0) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (z15) {
                                                        str28 = str26;
                                                        r46 = r412;
                                                        break;
                                                    }
                                                    i2 = i8 + 1;
                                                    str20 = str27;
                                                    str25 = str46;
                                                    str23 = str48;
                                                    str24 = str47;
                                                    str21 = str2;
                                                    r37 = r412;
                                                    i = 2;
                                                } else {
                                                    Result.Companion companion11117 = Result.INSTANCE;
                                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                                    if (r37.getPhase() == Runner.Phase.RUNNING) {
                                                        ?? r111 = r37;
                                                        r111.setPhase(Runner.Phase.FAILED);
                                                        str43 = str21;
                                                        r111.setError(str43);
                                                        r2 = r111;
                                                    } else {
                                                        r2 = r37;
                                                        str43 = str21;
                                                    }
                                                    r2.log(str6, str3 + str43);
                                                    updateNote(str20, str43);
                                                    active = false;
                                                    stopSelf();
                                                    return;
                                                }
                                            }
                                            if (str28.length() == 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            str29 = "WARN";
                                            if (z6) {
                                                r13 = r46;
                                                r13.log("WARN", "engine pid not confirmed - watching anyway");
                                                r5 = r13;
                                            } else {
                                                r5 = r46;
                                            }
                                            if (string.length() > 0) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                r47 = r5;
                                                str30 = str;
                                                sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                                                r48 = r47;
                                            } else {
                                                r48 = r5;
                                                str30 = str;
                                            }
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                            z8 = false;
                                            i3 = 0;
                                            str31 = str30;
                                            i4 = 0;
                                            r49 = r48;
                                            while (true) {
                                                if (active) {
                                                    if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                                        Thread.sleep(7500L);
                                                        if (z4) {
                                                            r410 = r49;
                                                            z12 = z8;
                                                            if (suAlive(str31)) {
                                                                z17 = true;
                                                                str32 = str31;
                                                                r51 = r410;
                                                                break;
                                                            }
                                                            r411 = r410;
                                                            str34 = str31;
                                                            strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                            list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                }
                                                            }));
                                                            i5 = i3;
                                                            r411 = r411;
                                                            while (i5 < list.size()) {
                                                                r8 = r411;
                                                                r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                i5++;
                                                                r411 = r8;
                                                            }
                                                            r4 = r411;
                                                            if (strSh$default.length() == 0) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (z13) {
                                                                i7 = i4 + 1;
                                                                if (i7 >= 3) {
                                                                    r4.log(str29, "adb link lost - reconnecting");
                                                                    strRecoverLink2 = recoverLink();
                                                                    if (strRecoverLink2 != null) {
                                                                        Unit unit1117 = Unit.INSTANCE;
                                                                        Unit unit1118 = Unit.INSTANCE;
                                                                    } else {
                                                                        strRecoverLink2 = str34;
                                                                    }
                                                                    i4 = 0;
                                                                    str35 = strRecoverLink2;
                                                                } else {
                                                                    i4 = i7;
                                                                    str35 = str34;
                                                                }
                                                            } else {
                                                                i4 = 0;
                                                                str35 = str34;
                                                            }
                                                            if (str28.length() > 0) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (z14) {
                                                                str40 = str15;
                                                                str41 = str14;
                                                                str42 = str35;
                                                                r53 = r4;
                                                                i6 = i5;
                                                                str38 = str29;
                                                                str39 = str41;
                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                    Thread.sleep(1200L);
                                                                    if (!suAlive(str42)) {
                                                                        str37 = str40;
                                                                        str36 = str42;
                                                                        r52 = r53;
                                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                            str32 = str36;
                                                                            r51 = r53;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        z17 = true;
                                                                        str32 = str42;
                                                                        r51 = r53;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    str37 = str40;
                                                                    str36 = str42;
                                                                    r52 = r53;
                                                                }
                                                            } else {
                                                                str36 = str35;
                                                                r52 = r4;
                                                                str37 = str15;
                                                                str38 = str29;
                                                                str39 = str14;
                                                                i6 = i5;
                                                            }
                                                            long jElapsedRealtime14 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                            long j13 = 60;
                                                            String str5117 = str28;
                                                            updateNote("rooting", "waiting for root " + (jElapsedRealtime14 / j13) + "m " + (jElapsedRealtime14 % j13) + "s");
                                                            i3 = i6;
                                                            z8 = z12;
                                                            str31 = str36;
                                                            str28 = str5117;
                                                            r49 = r52;
                                                            str14 = str39;
                                                            str29 = str38;
                                                            str15 = str37;
                                                        } else {
                                                            r410 = r49;
                                                            z12 = z8;
                                                            if (suAlive(str31)) {
                                                                z17 = true;
                                                                str32 = str31;
                                                                r51 = r410;
                                                                break;
                                                            }
                                                            r411 = r410;
                                                            str34 = str31;
                                                            strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                            list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                }
                                                            }));
                                                            i5 = i3;
                                                            r411 = r411;
                                                            while (i5 < list.size()) {
                                                                r8 = r411;
                                                                r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                i5++;
                                                                r411 = r8;
                                                            }
                                                            r4 = r411;
                                                            if (strSh$default.length() == 0) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (z13) {
                                                                i7 = i4 + 1;
                                                                if (i7 >= 3) {
                                                                    r4.log(str29, "adb link lost - reconnecting");
                                                                    strRecoverLink2 = recoverLink();
                                                                    if (strRecoverLink2 != null) {
                                                                        Unit unit1119 = Unit.INSTANCE;
                                                                        Unit unit11110 = Unit.INSTANCE;
                                                                    } else {
                                                                        strRecoverLink2 = str34;
                                                                    }
                                                                    i4 = 0;
                                                                    str35 = strRecoverLink2;
                                                                } else {
                                                                    i4 = i7;
                                                                    str35 = str34;
                                                                }
                                                            } else {
                                                                i4 = 0;
                                                                str35 = str34;
                                                            }
                                                            if (str28.length() > 0) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (z14) {
                                                                str40 = str15;
                                                                str41 = str14;
                                                                str42 = str35;
                                                                r53 = r4;
                                                                i6 = i5;
                                                                str38 = str29;
                                                                str39 = str41;
                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                    Thread.sleep(1200L);
                                                                    if (!suAlive(str42)) {
                                                                        str37 = str40;
                                                                        str36 = str42;
                                                                        r52 = r53;
                                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                            str32 = str36;
                                                                            r51 = r53;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        z17 = true;
                                                                        str32 = str42;
                                                                        r51 = r53;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    str37 = str40;
                                                                    str36 = str42;
                                                                    r52 = r53;
                                                                }
                                                            } else {
                                                                str36 = str35;
                                                                r52 = r4;
                                                                str37 = str15;
                                                                str38 = str29;
                                                                str39 = str14;
                                                                i6 = i5;
                                                            }
                                                            long jElapsedRealtime15 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                            long j14 = 60;
                                                            String str5118 = str28;
                                                            updateNote("rooting", "waiting for root " + (jElapsedRealtime15 / j14) + "m " + (jElapsedRealtime15 % j14) + "s");
                                                            i3 = i6;
                                                            z8 = z12;
                                                            str31 = str36;
                                                            str28 = str5118;
                                                            r49 = r52;
                                                            str14 = str39;
                                                            str29 = str38;
                                                            str15 = str37;
                                                        }
                                                    }
                                                }
                                                r51 = r49;
                                                str32 = str31;
                                                break;
                                            }
                                            if (z17) {
                                                strRecoverLink = recoverLink();
                                                if (strRecoverLink != null) {
                                                    str32 = strRecoverLink;
                                                    Unit unit11111 = Unit.INSTANCE;
                                                    Unit unit11112 = Unit.INSTANCE;
                                                }
                                                if (str32.length() > 0) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (z9) {
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                }
                                                z17 = z10;
                                                str = str32;
                                            } else {
                                                str = str32;
                                            }
                                            if (z17) {
                                                str33 = "root is live (uid 0)";
                                                str7 = "root active";
                                            } else {
                                                str7 = "no root this boot";
                                                string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                                                if (string3.length() == 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    string3 = "the engine exited before root";
                                                }
                                                str33 = string3;
                                            }
                                            Result.Companion companion11118 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (z17) {
                                                r12 = r51;
                                                r12.setPhase(Runner.Phase.DONE);
                                                r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                r12.setRooted(true);
                                                RootState.INSTANCE.setRooted(true);
                                            } else {
                                                r10 = r51;
                                                if (r10.getPhase() == Runner.Phase.RUNNING) {
                                                    r11 = r10;
                                                    r10.setPhase(Runner.Phase.FAILED);
                                                    r10.setError(str33);
                                                    r11 = r10;
                                                }
                                            }
                                            if (z17) {
                                                r11 = r12;
                                                str6 = str4;
                                            }
                                            r11 = r12;
                                            r11.log(str6, str3 + str33);
                                            updateNote(str7, str33);
                                            active = false;
                                            stopSelf();
                                            return;
                                        }
                                        try {
                                            if (headsetDetect.getQ2Engine()) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            z4 = z3;
                                            String str5119 = getApplicationInfo().nativeLibraryDir;
                                            if (z4) {
                                                str11 = "libtiramisu-q2.so";
                                            } else {
                                                str11 = "libtiramisu.so";
                                            }
                                            file = new File(str5119, str11);
                                            if (!file.isFile()) {
                                                try {
                                                    Result.Companion companion11119 = Result.INSTANCE;
                                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                                } catch (Throwable th5) {
                                                    Result.Companion companion25 = Result.INSTANCE;
                                                    Result.m6775constructorimpl(ResultKt.createFailure(th5));
                                                }
                                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                    runner.setPhase(Runner.Phase.FAILED);
                                                    runner.setError("engine missing from the install");
                                                }
                                                runner.log(str6, "boot root: engine missing from the install");
                                                updateNote("root on boot", "engine missing from the install");
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                            if (z4) {
                                                str12 = "/data/local/tmp/tiramisu-q2";
                                            } else {
                                                str12 = "/data/local/tmp/tiramisu";
                                            }
                                            str13 = str12;
                                            updateNote("rooting", "pushing the engine");
                                            try {
                                                Result.Companion companion111110 = Result.INSTANCE;
                                                BootRootService bootRootService15 = this;
                                                AdbBin adbBin8 = AdbBin.INSTANCE;
                                                str14 = " 2>/dev/null || echo GONE";
                                                try {
                                                    BootRootService bootRootService16 = bootRootService15;
                                                    String absolutePath8 = file.getAbsolutePath();
                                                    str15 = "test -d /proc/";
                                                    try {
                                                        Intrinsics.checkNotNullExpressionValue(absolutePath8, "getAbsolutePath(...)");
                                                        objM6775constructorimpl = Result.m6775constructorimpl(adbBin8.push(bootRootService16, str, absolutePath8, str13));
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        Result.Companion companion26 = Result.INSTANCE;
                                                        objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    str15 = "test -d /proc/";
                                                    Result.Companion companion27 = Result.INSTANCE;
                                                    objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
                                                    if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                                                        try {
                                                            Result.Companion companion111111 = Result.INSTANCE;
                                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                                        } catch (Throwable th8) {
                                                            Result.Companion companion28 = Result.INSTANCE;
                                                            Result.m6775constructorimpl(ResultKt.createFailure(th8));
                                                        }
                                                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                            runner.setPhase(Runner.Phase.FAILED);
                                                            runner.setError("engine push failed");
                                                        }
                                                        runner.log(str6, "boot root: engine push failed");
                                                        updateNote("root on boot", "engine push failed");
                                                        active = false;
                                                        stopSelf();
                                                        return;
                                                    }
                                                    try {
                                                        sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                                                        try {
                                                            runner.log("EXEC", "engine pushed");
                                                            if (z4) {
                                                                try {
                                                                    Runner.INSTANCE.getInstance().ensureStaged(this);
                                                                    str16 = str13;
                                                                    strM127sh = m127sh(str, str16 + " --preflight", 60);
                                                                    it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj) {
                                                                            return BootRootService.run$lambda$17((String) obj);
                                                                        }
                                                                    }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                                                        @Override // kotlin.jvm.functions.Function1
                                                                        public final Object invoke(Object obj) {
                                                                            return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                                                        }
                                                                    }).iterator();
                                                                    while (it.hasNext()) {
                                                                        try {
                                                                            runner.log("EXEC", (String) it.next());
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            r9 = runner;
                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                            str2 = str10;
                                                                            str7 = "root on boot";
                                                                            str3 = "boot root: ";
                                                                        }
                                                                    }
                                                                    if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                                                        try {
                                                                            Result.Companion companion111112 = Result.INSTANCE;
                                                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                                                        } catch (Throwable th10) {
                                                                            Result.Companion companion29 = Result.INSTANCE;
                                                                            Result.m6775constructorimpl(ResultKt.createFailure(th10));
                                                                        }
                                                                        if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                                            runner.setPhase(Runner.Phase.FAILED);
                                                                            runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                                                        }
                                                                        runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                                                        updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                                                        active = false;
                                                                        stopSelf();
                                                                        return;
                                                                    }
                                                                    str17 = "root on boot";
                                                                    str3 = "boot root: ";
                                                                    try {
                                                                        runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        str7 = str17;
                                                                        r9 = runner;
                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                        str2 = str10;
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    str3 = "boot root: ";
                                                                    str7 = "root on boot";
                                                                    r9 = runner;
                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                    str2 = str10;
                                                                }
                                                            } else {
                                                                str16 = str13;
                                                                str17 = "root on boot";
                                                                str3 = "boot root: ";
                                                            }
                                                            str18 = str17;
                                                            String str51110 = str16;
                                                            i = 2;
                                                            r35 = runner;
                                                            try {
                                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                                                                z5 = false;
                                                                r6 = 0;
                                                                while (true) {
                                                                    if (r6 >= 12) {
                                                                        str10 = str10;
                                                                        r7 = r35;
                                                                        str18 = str18;
                                                                        break;
                                                                    }
                                                                    try {
                                                                        ?? r313 = r6;
                                                                        str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                                                                        if (str49 != null) {
                                                                            try {
                                                                                doubleOrNull = StringsKt.toDoubleOrNull(str49);
                                                                            } catch (Throwable th13) {
                                                                                th = th13;
                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                str2 = str10;
                                                                                r9 = r35;
                                                                                str7 = str18;
                                                                            }
                                                                        } else {
                                                                            doubleOrNull = null;
                                                                        }
                                                                        if (doubleOrNull != null) {
                                                                        }
                                                                        z5 = true;
                                                                        r7 = r35;
                                                                        break;
                                                                    } catch (Throwable th14) {
                                                                        th = th14;
                                                                        str7 = str18;
                                                                        str2 = str10;
                                                                        r9 = r35;
                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                    }
                                                                }
                                                                if (z5) {
                                                                    str19 = "preflight done - device quiet";
                                                                } else {
                                                                    str19 = "preflight timed out - running anyway";
                                                                }
                                                                try {
                                                                    r7.log("INFO", str19);
                                                                    updateNote("rooting", "starting the engine");
                                                                    str20 = str18;
                                                                    str21 = str10;
                                                                    r36 = r7;
                                                                    try {
                                                                        sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                                                                        if (z4) {
                                                                            str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                                                                        } else {
                                                                            str22 = "";
                                                                        }
                                                                        str23 = str22;
                                                                        str24 = str51110;
                                                                        str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                                                                        str26 = "";
                                                                        i2 = 0;
                                                                        r37 = r36;
                                                                        while (true) {
                                                                            if (i2 >= i) {
                                                                                r46 = r37;
                                                                                str27 = str20;
                                                                                str2 = str21;
                                                                                str28 = str26;
                                                                                break;
                                                                            }
                                                                            try {
                                                                                if (active) {
                                                                                    try {
                                                                                        Result.Companion companion111113 = Result.INSTANCE;
                                                                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                                                                    } catch (Throwable th15) {
                                                                                        Result.Companion companion30 = Result.INSTANCE;
                                                                                        Result.m6775constructorimpl(ResultKt.createFailure(th15));
                                                                                    }
                                                                                    if (r37.getPhase() == Runner.Phase.RUNNING) {
                                                                                        ?? r112 = r37;
                                                                                        r112.setPhase(Runner.Phase.FAILED);
                                                                                        str43 = str21;
                                                                                        r112.setError(str43);
                                                                                        r2 = r112;
                                                                                    } else {
                                                                                        r2 = r37;
                                                                                        str43 = str21;
                                                                                    }
                                                                                    r2.log(str6, str3 + str43);
                                                                                    updateNote(str20, str43);
                                                                                    active = false;
                                                                                    stopSelf();
                                                                                    return;
                                                                                }
                                                                                r3 = r37;
                                                                                str27 = str20;
                                                                                str2 = str21;
                                                                                try {
                                                                                    string4 = str26;
                                                                                    int i17 = i2 + 1;
                                                                                    str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                                                                                    if (str44 == null) {
                                                                                        str45 = "";
                                                                                    } else {
                                                                                        str45 = str44;
                                                                                    }
                                                                                    i8 = i2;
                                                                                    str46 = str25;
                                                                                    r3.log("EXEC", "launch attempt " + i17 + ": " + str45);
                                                                                    i9 = 0;
                                                                                    r3 = r3;
                                                                                    while (true) {
                                                                                        if (i9 >= 10) {
                                                                                            r412 = r3;
                                                                                            str47 = str24;
                                                                                            str48 = str23;
                                                                                            str26 = string4;
                                                                                            break;
                                                                                        }
                                                                                        Thread.sleep(300L);
                                                                                        r413 = r3;
                                                                                        str47 = str24;
                                                                                        str48 = str23;
                                                                                        try {
                                                                                            string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                                                                            if (string4.length() > 0) {
                                                                                                z16 = true;
                                                                                            } else {
                                                                                                z16 = false;
                                                                                            }
                                                                                            if (z16) {
                                                                                                str26 = string4;
                                                                                                r412 = r413;
                                                                                                break;
                                                                                            } else {
                                                                                                i9++;
                                                                                                str23 = str48;
                                                                                                str24 = str47;
                                                                                                r3 = r413;
                                                                                            }
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                            str7 = str27;
                                                                                            r9 = r413;
                                                                                        }
                                                                                    }
                                                                                    if (str26.length() > 0) {
                                                                                        z15 = true;
                                                                                    } else {
                                                                                        z15 = false;
                                                                                    }
                                                                                    if (z15) {
                                                                                        str28 = str26;
                                                                                        r46 = r412;
                                                                                        break;
                                                                                    }
                                                                                    i2 = i8 + 1;
                                                                                    str20 = str27;
                                                                                    str25 = str46;
                                                                                    str23 = str48;
                                                                                    str24 = str47;
                                                                                    str21 = str2;
                                                                                    r37 = r412;
                                                                                    i = 2;
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                    str7 = str27;
                                                                                    r9 = r3;
                                                                                }
                                                                            } catch (Throwable th18) {
                                                                                th = th18;
                                                                                str2 = str21;
                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                str7 = str20;
                                                                                r9 = r37;
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (str28.length() == 0) {
                                                                                z6 = true;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            str29 = "WARN";
                                                                            if (z6) {
                                                                                r13 = r46;
                                                                                try {
                                                                                    r13.log("WARN", "engine pid not confirmed - watching anyway");
                                                                                    r5 = r13;
                                                                                } catch (Throwable th19) {
                                                                                    th = th19;
                                                                                    r9 = r13;
                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                    str7 = str27;
                                                                                }
                                                                            } else {
                                                                                r5 = r46;
                                                                            }
                                                                            try {
                                                                                if (string.length() > 0) {
                                                                                    z7 = true;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z7) {
                                                                                    try {
                                                                                        r47 = r5;
                                                                                        str30 = str;
                                                                                        try {
                                                                                            sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                                                                                            r48 = r47;
                                                                                        } catch (Throwable th20) {
                                                                                            th = th20;
                                                                                            str = str30;
                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                            str7 = str27;
                                                                                            r9 = r47;
                                                                                        }
                                                                                    } catch (Throwable th21) {
                                                                                        th = th21;
                                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                        str7 = str27;
                                                                                        r9 = r5;
                                                                                    }
                                                                                } else {
                                                                                    r48 = r5;
                                                                                    str30 = str;
                                                                                }
                                                                                try {
                                                                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                                    z8 = false;
                                                                                    i3 = 0;
                                                                                    str31 = str30;
                                                                                    i4 = 0;
                                                                                    r49 = r48;
                                                                                    while (true) {
                                                                                        try {
                                                                                            if (active) {
                                                                                                try {
                                                                                                    if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                                                                                        Thread.sleep(7500L);
                                                                                                        if (z4) {
                                                                                                            r410 = r49;
                                                                                                            z12 = z8;
                                                                                                            try {
                                                                                                                if (suAlive(str31)) {
                                                                                                                    z17 = true;
                                                                                                                    str32 = str31;
                                                                                                                    r51 = r410;
                                                                                                                    break;
                                                                                                                }
                                                                                                                r411 = r410;
                                                                                                                str34 = str31;
                                                                                                                try {
                                                                                                                    strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                                                                                    list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj) {
                                                                                                                            return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                                                                        }
                                                                                                                    }));
                                                                                                                    i5 = i3;
                                                                                                                    r411 = r411;
                                                                                                                    while (i5 < list.size()) {
                                                                                                                        try {
                                                                                                                            r8 = r411;
                                                                                                                            try {
                                                                                                                                r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                                                                                i5++;
                                                                                                                                r411 = r8;
                                                                                                                            } catch (Throwable th22) {
                                                                                                                                th = th22;
                                                                                                                                r9 = r8;
                                                                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                                str7 = str27;
                                                                                                                                str = str34;
                                                                                                                            }
                                                                                                                        } catch (Throwable th23) {
                                                                                                                            th = th23;
                                                                                                                            r9 = r411;
                                                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                            str7 = str27;
                                                                                                                            str = str34;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    r4 = r411;
                                                                                                                    try {
                                                                                                                        if (strSh$default.length() == 0) {
                                                                                                                            z13 = true;
                                                                                                                        } else {
                                                                                                                            z13 = false;
                                                                                                                        }
                                                                                                                        if (z13) {
                                                                                                                            i7 = i4 + 1;
                                                                                                                            if (i7 >= 3) {
                                                                                                                                r4.log(str29, "adb link lost - reconnecting");
                                                                                                                                strRecoverLink2 = recoverLink();
                                                                                                                                if (strRecoverLink2 != null) {
                                                                                                                                    try {
                                                                                                                                        Unit unit11113 = Unit.INSTANCE;
                                                                                                                                        Unit unit11114 = Unit.INSTANCE;
                                                                                                                                    } catch (Throwable th24) {
                                                                                                                                        th = th24;
                                                                                                                                        str = strRecoverLink2;
                                                                                                                                        r9 = r4;
                                                                                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                                        str7 = str27;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    strRecoverLink2 = str34;
                                                                                                                                }
                                                                                                                                i4 = 0;
                                                                                                                                str35 = strRecoverLink2;
                                                                                                                            } else {
                                                                                                                                i4 = i7;
                                                                                                                                str35 = str34;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            i4 = 0;
                                                                                                                            str35 = str34;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            if (str28.length() > 0) {
                                                                                                                                z14 = true;
                                                                                                                            } else {
                                                                                                                                z14 = false;
                                                                                                                            }
                                                                                                                            if (z14) {
                                                                                                                                str40 = str15;
                                                                                                                                str41 = str14;
                                                                                                                                str42 = str35;
                                                                                                                                r53 = r4;
                                                                                                                                i6 = i5;
                                                                                                                                str38 = str29;
                                                                                                                                str39 = str41;
                                                                                                                                try {
                                                                                                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                                                                                        Thread.sleep(1200L);
                                                                                                                                        try {
                                                                                                                                            if (!suAlive(str42)) {
                                                                                                                                                z17 = true;
                                                                                                                                                str32 = str42;
                                                                                                                                                r51 = r53;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            str37 = str40;
                                                                                                                                            str36 = str42;
                                                                                                                                            try {
                                                                                                                                                r52 = r53;
                                                                                                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                                                                                                    str32 = str36;
                                                                                                                                                    r51 = r53;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th25) {
                                                                                                                                                th = th25;
                                                                                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                                                str7 = str27;
                                                                                                                                                str = str36;
                                                                                                                                                r9 = r53;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th26) {
                                                                                                                                            th = th26;
                                                                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                                            str7 = str27;
                                                                                                                                            str = str42;
                                                                                                                                            r9 = r53;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        str37 = str40;
                                                                                                                                        str36 = str42;
                                                                                                                                        r52 = r53;
                                                                                                                                    }
                                                                                                                                } catch (Throwable th27) {
                                                                                                                                    th = th27;
                                                                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                                    str7 = str27;
                                                                                                                                    str = str42;
                                                                                                                                    r9 = r53;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                str36 = str35;
                                                                                                                                r52 = r4;
                                                                                                                                str37 = str15;
                                                                                                                                str38 = str29;
                                                                                                                                str39 = str14;
                                                                                                                                i6 = i5;
                                                                                                                            }
                                                                                                                            long jElapsedRealtime16 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                                                                                            long j15 = 60;
                                                                                                                            String str51111 = str28;
                                                                                                                            updateNote("rooting", "waiting for root " + (jElapsedRealtime16 / j15) + "m " + (jElapsedRealtime16 % j15) + "s");
                                                                                                                            i3 = i6;
                                                                                                                            z8 = z12;
                                                                                                                            str31 = str36;
                                                                                                                            str28 = str51111;
                                                                                                                            r49 = r52;
                                                                                                                            str14 = str39;
                                                                                                                            str29 = str38;
                                                                                                                            str15 = str37;
                                                                                                                        } catch (Throwable th28) {
                                                                                                                            th = th28;
                                                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                            str7 = str27;
                                                                                                                            str = str35;
                                                                                                                            r9 = r4;
                                                                                                                        }
                                                                                                                    } catch (Throwable th29) {
                                                                                                                        th = th29;
                                                                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                        str7 = str27;
                                                                                                                        str = str34;
                                                                                                                        r9 = r4;
                                                                                                                    }
                                                                                                                } catch (Throwable th30) {
                                                                                                                    th = th30;
                                                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                    str7 = str27;
                                                                                                                    str = str34;
                                                                                                                    r9 = r411;
                                                                                                                }
                                                                                                            } catch (Throwable th31) {
                                                                                                                th = th31;
                                                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                                str7 = str27;
                                                                                                                str = str31;
                                                                                                                r9 = r410;
                                                                                                            }
                                                                                                        } else {
                                                                                                            r410 = r49;
                                                                                                            z12 = z8;
                                                                                                            if (suAlive(str31)) {
                                                                                                                z17 = true;
                                                                                                                str32 = str31;
                                                                                                                r51 = r410;
                                                                                                                break;
                                                                                                            }
                                                                                                            r411 = r410;
                                                                                                            str34 = str31;
                                                                                                            strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                                                                            list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                public final Object invoke(Object obj) {
                                                                                                                    return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                                                                }
                                                                                                            }));
                                                                                                            i5 = i3;
                                                                                                            r411 = r411;
                                                                                                            while (i5 < list.size()) {
                                                                                                                r8 = r411;
                                                                                                                r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                                                                i5++;
                                                                                                                r411 = r8;
                                                                                                            }
                                                                                                            r4 = r411;
                                                                                                            if (strSh$default.length() == 0) {
                                                                                                                z13 = true;
                                                                                                            } else {
                                                                                                                z13 = false;
                                                                                                            }
                                                                                                            if (z13) {
                                                                                                                i7 = i4 + 1;
                                                                                                                if (i7 >= 3) {
                                                                                                                    r4.log(str29, "adb link lost - reconnecting");
                                                                                                                    strRecoverLink2 = recoverLink();
                                                                                                                    if (strRecoverLink2 != null) {
                                                                                                                        Unit unit11115 = Unit.INSTANCE;
                                                                                                                        Unit unit11116 = Unit.INSTANCE;
                                                                                                                    } else {
                                                                                                                        strRecoverLink2 = str34;
                                                                                                                    }
                                                                                                                    i4 = 0;
                                                                                                                    str35 = strRecoverLink2;
                                                                                                                } else {
                                                                                                                    i4 = i7;
                                                                                                                    str35 = str34;
                                                                                                                }
                                                                                                            } else {
                                                                                                                i4 = 0;
                                                                                                                str35 = str34;
                                                                                                            }
                                                                                                            if (str28.length() > 0) {
                                                                                                                z14 = true;
                                                                                                            } else {
                                                                                                                z14 = false;
                                                                                                            }
                                                                                                            if (z14) {
                                                                                                                str40 = str15;
                                                                                                                str41 = str14;
                                                                                                                str42 = str35;
                                                                                                                r53 = r4;
                                                                                                                i6 = i5;
                                                                                                                str38 = str29;
                                                                                                                str39 = str41;
                                                                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                                                                    Thread.sleep(1200L);
                                                                                                                    if (!suAlive(str42)) {
                                                                                                                        str37 = str40;
                                                                                                                        str36 = str42;
                                                                                                                        r52 = r53;
                                                                                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                                                                            str32 = str36;
                                                                                                                            r51 = r53;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        z17 = true;
                                                                                                                        str32 = str42;
                                                                                                                        r51 = r53;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    str37 = str40;
                                                                                                                    str36 = str42;
                                                                                                                    r52 = r53;
                                                                                                                }
                                                                                                            } else {
                                                                                                                str36 = str35;
                                                                                                                r52 = r4;
                                                                                                                str37 = str15;
                                                                                                                str38 = str29;
                                                                                                                str39 = str14;
                                                                                                                i6 = i5;
                                                                                                            }
                                                                                                            long jElapsedRealtime17 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                                                                            long j16 = 60;
                                                                                                            String str51112 = str28;
                                                                                                            updateNote("rooting", "waiting for root " + (jElapsedRealtime17 / j16) + "m " + (jElapsedRealtime17 % j16) + "s");
                                                                                                            i3 = i6;
                                                                                                            z8 = z12;
                                                                                                            str31 = str36;
                                                                                                            str28 = str51112;
                                                                                                            r49 = r52;
                                                                                                            str14 = str39;
                                                                                                            str29 = str38;
                                                                                                            str15 = str37;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (Throwable th32) {
                                                                                                    th = th32;
                                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                                    str7 = str27;
                                                                                                    str = str31;
                                                                                                    r9 = r49;
                                                                                                }
                                                                                            }
                                                                                            r51 = r49;
                                                                                            str32 = str31;
                                                                                            break;
                                                                                        } catch (Throwable th33) {
                                                                                            th = th33;
                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                            r9 = r49;
                                                                                            str7 = str27;
                                                                                            str = str31;
                                                                                        }
                                                                                    }
                                                                                    if (z17) {
                                                                                        try {
                                                                                            strRecoverLink = recoverLink();
                                                                                            if (strRecoverLink != null) {
                                                                                                str32 = strRecoverLink;
                                                                                                Unit unit11117 = Unit.INSTANCE;
                                                                                                Unit unit11118 = Unit.INSTANCE;
                                                                                            }
                                                                                            if (str32.length() > 0) {
                                                                                                z9 = true;
                                                                                            } else {
                                                                                                z9 = false;
                                                                                            }
                                                                                            if (z9) {
                                                                                                z10 = false;
                                                                                            } else {
                                                                                                z10 = false;
                                                                                            }
                                                                                            z17 = z10;
                                                                                            str = str32;
                                                                                        } catch (Throwable th34) {
                                                                                            th = th34;
                                                                                            str = str32;
                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                            str7 = str27;
                                                                                            r9 = r51;
                                                                                        }
                                                                                    } else {
                                                                                        str = str32;
                                                                                    }
                                                                                    if (z17) {
                                                                                        str33 = "root is live (uid 0)";
                                                                                        str7 = "root active";
                                                                                    } else {
                                                                                        str7 = "no root this boot";
                                                                                        try {
                                                                                            string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                                                                                            if (string3.length() == 0) {
                                                                                                z11 = true;
                                                                                            } else {
                                                                                                z11 = false;
                                                                                            }
                                                                                            if (z11) {
                                                                                                string3 = "the engine exited before root";
                                                                                            }
                                                                                            str33 = string3;
                                                                                        } catch (Throwable th35) {
                                                                                            th = th35;
                                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                            r9 = r51;
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        Result.Companion companion111114 = Result.INSTANCE;
                                                                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                                                                    } catch (Throwable th36) {
                                                                                        Result.Companion companion31 = Result.INSTANCE;
                                                                                        Result.m6775constructorimpl(ResultKt.createFailure(th36));
                                                                                    }
                                                                                    if (z17) {
                                                                                        r12 = r51;
                                                                                        r12.setPhase(Runner.Phase.DONE);
                                                                                        r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                                                        r12.setRooted(true);
                                                                                        RootState.INSTANCE.setRooted(true);
                                                                                    } else {
                                                                                        r10 = r51;
                                                                                        if (r10.getPhase() == Runner.Phase.RUNNING) {
                                                                                            r11 = r10;
                                                                                            r10.setPhase(Runner.Phase.FAILED);
                                                                                            r10.setError(str33);
                                                                                            r11 = r10;
                                                                                        }
                                                                                    }
                                                                                    if (z17) {
                                                                                        r11 = r12;
                                                                                        str6 = str4;
                                                                                    }
                                                                                    r11 = r12;
                                                                                    r11.log(str6, str3 + str33);
                                                                                    updateNote(str7, str33);
                                                                                    active = false;
                                                                                    stopSelf();
                                                                                    return;
                                                                                } catch (Throwable th37) {
                                                                                    th = th37;
                                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                    r9 = r48;
                                                                                    str = str30;
                                                                                    str7 = str27;
                                                                                }
                                                                            } catch (Throwable th38) {
                                                                                th = th38;
                                                                                r9 = r5;
                                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                                str7 = str27;
                                                                            }
                                                                        } catch (Throwable th39) {
                                                                            th = th39;
                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                            r9 = r46;
                                                                            str7 = str27;
                                                                        }
                                                                    } catch (Throwable th40) {
                                                                        th = th40;
                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                        r9 = r36;
                                                                        str2 = str21;
                                                                        str7 = str20;
                                                                    }
                                                                } catch (Throwable th41) {
                                                                    th = th41;
                                                                    str2 = str10;
                                                                    r9 = r7;
                                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                    str7 = str18;
                                                                }
                                                            } catch (Throwable th42) {
                                                                th = th42;
                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                str2 = str10;
                                                                r9 = r35;
                                                                str7 = str18;
                                                            }
                                                        } catch (Throwable th43) {
                                                            th = th43;
                                                            r9 = runner;
                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                            str2 = str10;
                                                            str3 = "boot root: ";
                                                            str7 = "root on boot";
                                                        }
                                                    } catch (Throwable th44) {
                                                        th = th44;
                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                        str2 = str10;
                                                        str3 = "boot root: ";
                                                        r9 = runner;
                                                        str7 = "root on boot";
                                                    }
                                                    str9 = "error: " + th;
                                                    try {
                                                        Result.Companion companion32 = Result.INSTANCE;
                                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                                    } catch (Throwable th45) {
                                                        Result.Companion companion33 = Result.INSTANCE;
                                                        Result.m6775constructorimpl(ResultKt.createFailure(th45));
                                                    }
                                                    if (z17) {
                                                        r9.setPhase(Runner.Phase.DONE);
                                                        r9.setDetail(str5);
                                                        r9.setRooted(true);
                                                        RootState.INSTANCE.setRooted(true);
                                                    } else if (r9.getPhase() == Runner.Phase.RUNNING) {
                                                        r9.setPhase(Runner.Phase.FAILED);
                                                    }
                                                }
                                            } catch (Throwable th46) {
                                                th = th46;
                                                str14 = " 2>/dev/null || echo GONE";
                                            }
                                            if (!Result.m6782isSuccessimpl(objM6775constructorimpl)) {
                                                Result.Companion companion111115 = Result.INSTANCE;
                                                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                Result.m6775constructorimpl(Unit.INSTANCE);
                                                if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                    runner.setPhase(Runner.Phase.FAILED);
                                                    runner.setError("engine push failed");
                                                }
                                                runner.log(str6, "boot root: engine push failed");
                                                updateNote("root on boot", "engine push failed");
                                                active = false;
                                                stopSelf();
                                                return;
                                            }
                                            sh$default(this, str, "chmod 755 " + str13, 0, 4, null);
                                            runner.log("EXEC", "engine pushed");
                                            if (z4) {
                                                Runner.INSTANCE.getInstance().ensureStaged(this);
                                                str16 = str13;
                                                strM127sh = m127sh(str, str16 + " --preflight", 60);
                                                it = SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(strM127sh), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda4
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return BootRootService.run$lambda$17((String) obj);
                                                    }
                                                }), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(BootRootService.run$lambda$18((String) obj));
                                                    }
                                                }).iterator();
                                                while (it.hasNext()) {
                                                    runner.log("EXEC", (String) it.next());
                                                }
                                                if (!StringsKt.contains$default((CharSequence) strM127sh, (CharSequence) "open /dev/kgsl-3d0: ok", false, 2, (Object) null)) {
                                                    Result.Companion companion111116 = Result.INSTANCE;
                                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                                    if (runner.getPhase() == Runner.Phase.RUNNING) {
                                                        runner.setPhase(Runner.Phase.FAILED);
                                                        runner.setError("preflight failed - /dev/kgsl-3d0 not usable");
                                                    }
                                                    runner.log(str6, "boot root: preflight failed - /dev/kgsl-3d0 not usable");
                                                    updateNote("root on boot", "preflight failed - /dev/kgsl-3d0 not usable");
                                                    active = false;
                                                    stopSelf();
                                                    return;
                                                }
                                                str17 = "root on boot";
                                                str3 = "boot root: ";
                                                runner.log("EXEC", "preflight passed - /dev/kgsl-3d0 usable");
                                            } else {
                                                str16 = str13;
                                                str17 = "root on boot";
                                                str3 = "boot root: ";
                                            }
                                            str18 = str17;
                                            String str51113 = str16;
                                            i = 2;
                                            r35 = runner;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled true 2>/dev/null", 0, 4, null);
                                            z5 = false;
                                            r6 = 0;
                                            while (true) {
                                                if (r6 >= 12) {
                                                    str10 = str10;
                                                    r7 = r35;
                                                    str18 = str18;
                                                    break;
                                                }
                                                ?? r314 = r6;
                                                str49 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) sh$default(this, str, "cat /proc/loadavg 2>/dev/null", 0, 4, null)).toString(), new String[]{" "}, false, 0, 6, (Object) null));
                                                if (str49 != null) {
                                                    doubleOrNull = StringsKt.toDoubleOrNull(str49);
                                                } else {
                                                    doubleOrNull = null;
                                                }
                                                if (doubleOrNull != null || doubleOrNull.doubleValue() <= 1.5d) {
                                                    z5 = true;
                                                    r7 = r35;
                                                    break;
                                                }
                                                if (!active) {
                                                    try {
                                                        Result.Companion companion34 = Result.INSTANCE;
                                                        sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                        Result.m6775constructorimpl(Unit.INSTANCE);
                                                    } catch (Throwable th47) {
                                                        Result.Companion companion35 = Result.INSTANCE;
                                                        Result.m6775constructorimpl(ResultKt.createFailure(th47));
                                                    }
                                                    if (r35.getPhase() == Runner.Phase.RUNNING) {
                                                        ?? r20 = r35;
                                                        r20.setPhase(Runner.Phase.FAILED);
                                                        str50 = str10;
                                                        r20.setError(str50);
                                                        r14 = r20;
                                                    } else {
                                                        str50 = str10;
                                                        r14 = r35;
                                                    }
                                                    r14.log(str6, str3 + str50);
                                                    updateNote(str18, str50);
                                                    active = false;
                                                    stopSelf();
                                                    return;
                                                }
                                                String str60 = str10;
                                                r6 = r35;
                                                String str61 = str18;
                                                try {
                                                    Thread.sleep(700L);
                                                    str18 = str61;
                                                    str10 = str60;
                                                    r35 = r6;
                                                    r6 = (r314 == true ? 1 : 0) + 1;
                                                } catch (Throwable th48) {
                                                    th = th48;
                                                    str7 = str61;
                                                    str2 = str60;
                                                    r9 = r6;
                                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                }
                                            }
                                            if (z5) {
                                                str19 = "preflight done - device quiet";
                                            } else {
                                                str19 = "preflight timed out - running anyway";
                                            }
                                            r7.log("INFO", str19);
                                            updateNote("rooting", "starting the engine");
                                            str20 = str18;
                                            str21 = str10;
                                            r36 = r7;
                                            sh$default(this, str, "rm -f /data/local/tmp/run-out.txt /data/local/tmp/.tiramisu/boot.pid /data/local/tmp/q2.log 2>/dev/null", 0, 4, null);
                                            if (z4) {
                                                str22 = " --attempts 4 --watchdog 180 -l /data/local/tmp/q2.log";
                                            } else {
                                                str22 = "";
                                            }
                                            str23 = str22;
                                            str24 = str51113;
                                            str25 = "nohup setsid /system/bin/sh -c 'echo $$ > /data/local/tmp/.tiramisu/boot.pid; exec " + str24 + str23 + "' </dev/null > /data/local/tmp/run-out.txt 2>&1 & echo LAUNCHED";
                                            str26 = "";
                                            i2 = 0;
                                            r37 = r36;
                                            while (true) {
                                                if (i2 >= i) {
                                                    r46 = r37;
                                                    str27 = str20;
                                                    str2 = str21;
                                                    str28 = str26;
                                                    break;
                                                }
                                                if (active) {
                                                    r3 = r37;
                                                    str27 = str20;
                                                    str2 = str21;
                                                    string4 = str26;
                                                    int i18 = i2 + 1;
                                                    str44 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(StringsKt.trim((CharSequence) m127sh(str, str25, 20)).toString()));
                                                    if (str44 == null) {
                                                        str45 = "";
                                                    } else {
                                                        str45 = str44;
                                                    }
                                                    i8 = i2;
                                                    str46 = str25;
                                                    r3.log("EXEC", "launch attempt " + i18 + ": " + str45);
                                                    i9 = 0;
                                                    r3 = r3;
                                                    while (true) {
                                                        if (i9 >= 10) {
                                                            r412 = r3;
                                                            str47 = str24;
                                                            str48 = str23;
                                                            str26 = string4;
                                                            break;
                                                        }
                                                        Thread.sleep(300L);
                                                        r413 = r3;
                                                        str47 = str24;
                                                        str48 = str23;
                                                        string4 = StringsKt.trim((CharSequence) sh$default(this, str, "cat /data/local/tmp/.tiramisu/boot.pid 2>/dev/null", 0, 4, null)).toString();
                                                        if (string4.length() > 0) {
                                                            z16 = true;
                                                        } else {
                                                            z16 = false;
                                                        }
                                                        if (z16) {
                                                            str26 = string4;
                                                            r412 = r413;
                                                            break;
                                                        } else {
                                                            i9++;
                                                            str23 = str48;
                                                            str24 = str47;
                                                            r3 = r413;
                                                        }
                                                    }
                                                    if (str26.length() > 0) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (z15) {
                                                        str28 = str26;
                                                        r46 = r412;
                                                        break;
                                                    }
                                                    i2 = i8 + 1;
                                                    str20 = str27;
                                                    str25 = str46;
                                                    str23 = str48;
                                                    str24 = str47;
                                                    str21 = str2;
                                                    r37 = r412;
                                                    i = 2;
                                                } else {
                                                    Result.Companion companion111117 = Result.INSTANCE;
                                                    sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                                    Result.m6775constructorimpl(Unit.INSTANCE);
                                                    if (r37.getPhase() == Runner.Phase.RUNNING) {
                                                        ?? r113 = r37;
                                                        r113.setPhase(Runner.Phase.FAILED);
                                                        str43 = str21;
                                                        r113.setError(str43);
                                                        r2 = r113;
                                                    } else {
                                                        r2 = r37;
                                                        str43 = str21;
                                                    }
                                                    r2.log(str6, str3 + str43);
                                                    updateNote(str20, str43);
                                                    active = false;
                                                    stopSelf();
                                                    return;
                                                }
                                            }
                                            if (str28.length() == 0) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                            str29 = "WARN";
                                            if (z6) {
                                                r13 = r46;
                                                r13.log("WARN", "engine pid not confirmed - watching anyway");
                                                r5 = r13;
                                            } else {
                                                r5 = r46;
                                            }
                                            if (string.length() > 0) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                r47 = r5;
                                                str30 = str;
                                                sh$default(this, str, "echo " + string + " > /data/local/tmp/.tiramisu/boot-mark 2>/dev/null", 0, 4, null);
                                                r48 = r47;
                                            } else {
                                                r48 = r5;
                                                str30 = str;
                                            }
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                            z8 = false;
                                            i3 = 0;
                                            str31 = str30;
                                            i4 = 0;
                                            r49 = r48;
                                            while (true) {
                                                if (active) {
                                                    if (SystemClock.elapsedRealtime() - jElapsedRealtime < WINDOW_MS) {
                                                        Thread.sleep(7500L);
                                                        if (z4 || z8) {
                                                            r410 = r49;
                                                            z12 = z8;
                                                            if (suAlive(str31)) {
                                                                z17 = true;
                                                                str32 = str31;
                                                                r51 = r410;
                                                                break;
                                                            }
                                                            r411 = r410;
                                                            str34 = str31;
                                                            strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                            list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                }
                                                            }));
                                                            i5 = i3;
                                                            r411 = r411;
                                                            while (i5 < list.size()) {
                                                                r8 = r411;
                                                                r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                i5++;
                                                                r411 = r8;
                                                            }
                                                            r4 = r411;
                                                            if (strSh$default.length() == 0) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (z13) {
                                                                i7 = i4 + 1;
                                                                if (i7 >= 3) {
                                                                    r4.log(str29, "adb link lost - reconnecting");
                                                                    strRecoverLink2 = recoverLink();
                                                                    if (strRecoverLink2 != null) {
                                                                        Unit unit11119 = Unit.INSTANCE;
                                                                        Unit unit111110 = Unit.INSTANCE;
                                                                    } else {
                                                                        strRecoverLink2 = str34;
                                                                    }
                                                                    i4 = 0;
                                                                    str35 = strRecoverLink2;
                                                                } else {
                                                                    i4 = i7;
                                                                    str35 = str34;
                                                                }
                                                            } else {
                                                                i4 = 0;
                                                                str35 = str34;
                                                            }
                                                            if (str28.length() > 0) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (z14) {
                                                                str40 = str15;
                                                                str41 = str14;
                                                                str42 = str35;
                                                                r53 = r4;
                                                                i6 = i5;
                                                                str38 = str29;
                                                                str39 = str41;
                                                                if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                    Thread.sleep(1200L);
                                                                    if (!suAlive(str42)) {
                                                                        str37 = str40;
                                                                        str36 = str42;
                                                                        r52 = r53;
                                                                        if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                            str32 = str36;
                                                                            r51 = r53;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        z17 = true;
                                                                        str32 = str42;
                                                                        r51 = r53;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    str37 = str40;
                                                                    str36 = str42;
                                                                    r52 = r53;
                                                                }
                                                            } else {
                                                                str36 = str35;
                                                                r52 = r4;
                                                                str37 = str15;
                                                                str38 = str29;
                                                                str39 = str14;
                                                                i6 = i5;
                                                            }
                                                            long jElapsedRealtime18 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                            long j17 = 60;
                                                            String str51114 = str28;
                                                            updateNote("rooting", "waiting for root " + (jElapsedRealtime18 / j17) + "m " + (jElapsedRealtime18 % j17) + "s");
                                                            i3 = i6;
                                                            z8 = z12;
                                                            str31 = str36;
                                                            str28 = str51114;
                                                            r49 = r52;
                                                            str14 = str39;
                                                            str29 = str38;
                                                            str15 = str37;
                                                        } else {
                                                            try {
                                                                if (Q2Root.INSTANCE.alive()) {
                                                                    ?? r21 = r49;
                                                                    try {
                                                                        r21.log("EXEC", "root channel up - starting the SukiSU su stage");
                                                                        z12 = true;
                                                                        ?? r414 = r21;
                                                                        try {
                                                                            Q2Root.exec$default(Q2Root.INSTANCE, "setsid /data/local/tmp/.tiramisu/tiramisu-root > /data/local/tmp/.tiramisu/stage-out.txt 2>&1 </dev/null &", 0, 2, null);
                                                                            r410 = r414;
                                                                        } catch (Throwable th49) {
                                                                            th = th49;
                                                                            str = str31;
                                                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                            str7 = str27;
                                                                            r9 = r414;
                                                                        }
                                                                    } catch (Throwable th50) {
                                                                        th = th50;
                                                                        str = str31;
                                                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                        str7 = str27;
                                                                        r9 = r21;
                                                                    }
                                                                } else {
                                                                    r410 = r49;
                                                                    z12 = z8;
                                                                }
                                                                if (suAlive(str31)) {
                                                                    z17 = true;
                                                                    str32 = str31;
                                                                    r51 = r410;
                                                                    break;
                                                                }
                                                                r411 = r410;
                                                                str34 = str31;
                                                                strSh$default = sh$default(this, str31, "cat /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null);
                                                                list = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(strSh$default), new Function1() { // from class: tir.am.root.BootRootService$$ExternalSyntheticLambda6
                                                                    @Override // kotlin.jvm.functions.Function1
                                                                    public final Object invoke(Object obj) {
                                                                        return Boolean.valueOf(BootRootService.run$lambda$20((String) obj));
                                                                    }
                                                                }));
                                                                i5 = i3;
                                                                r411 = r411;
                                                                while (i5 < list.size()) {
                                                                    r8 = r411;
                                                                    r8.log("EXEC", StringsKt.trim((CharSequence) list.get(i5)).toString());
                                                                    i5++;
                                                                    r411 = r8;
                                                                }
                                                                r4 = r411;
                                                                if (strSh$default.length() == 0) {
                                                                    z13 = true;
                                                                } else {
                                                                    z13 = false;
                                                                }
                                                                if (z13) {
                                                                    i7 = i4 + 1;
                                                                    if (i7 >= 3) {
                                                                        r4.log(str29, "adb link lost - reconnecting");
                                                                        strRecoverLink2 = recoverLink();
                                                                        if (strRecoverLink2 != null) {
                                                                            Unit unit111111 = Unit.INSTANCE;
                                                                            Unit unit111112 = Unit.INSTANCE;
                                                                        } else {
                                                                            strRecoverLink2 = str34;
                                                                        }
                                                                        i4 = 0;
                                                                        str35 = strRecoverLink2;
                                                                    } else {
                                                                        i4 = i7;
                                                                        str35 = str34;
                                                                    }
                                                                } else {
                                                                    i4 = 0;
                                                                    str35 = str34;
                                                                }
                                                                if (str28.length() > 0) {
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = false;
                                                                }
                                                                if (z14) {
                                                                    str40 = str15;
                                                                    str41 = str14;
                                                                    str42 = str35;
                                                                    r53 = r4;
                                                                    i6 = i5;
                                                                    str38 = str29;
                                                                    str39 = str41;
                                                                    if (StringsKt.contains$default((CharSequence) sh$default(this, str35, str40 + str28 + str41, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                        Thread.sleep(1200L);
                                                                        if (!suAlive(str42)) {
                                                                            str37 = str40;
                                                                            str36 = str42;
                                                                            r52 = r53;
                                                                            if (StringsKt.contains$default((CharSequence) sh$default(this, str42, str40 + str28 + str39, 0, 4, null), (CharSequence) "GONE", false, 2, (Object) null)) {
                                                                                str32 = str36;
                                                                                r51 = r53;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            z17 = true;
                                                                            str32 = str42;
                                                                            r51 = r53;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        str37 = str40;
                                                                        str36 = str42;
                                                                        r52 = r53;
                                                                    }
                                                                } else {
                                                                    str36 = str35;
                                                                    r52 = r4;
                                                                    str37 = str15;
                                                                    str38 = str29;
                                                                    str39 = str14;
                                                                    i6 = i5;
                                                                }
                                                                long jElapsedRealtime19 = (SystemClock.elapsedRealtime() - jElapsedRealtime) / ((long) 1000);
                                                                long j18 = 60;
                                                                String str51115 = str28;
                                                                updateNote("rooting", "waiting for root " + (jElapsedRealtime19 / j18) + "m " + (jElapsedRealtime19 % j18) + "s");
                                                                i3 = i6;
                                                                z8 = z12;
                                                                str31 = str36;
                                                                str28 = str51115;
                                                                r49 = r52;
                                                                str14 = str39;
                                                                str29 = str38;
                                                                str15 = str37;
                                                            } catch (Throwable th51) {
                                                                th = th51;
                                                                str = str31;
                                                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                                                str7 = str27;
                                                                r9 = r49;
                                                            }
                                                        }
                                                    }
                                                }
                                                r51 = r49;
                                                str32 = str31;
                                                break;
                                            }
                                            if (z17) {
                                                strRecoverLink = recoverLink();
                                                if (strRecoverLink != null) {
                                                    str32 = strRecoverLink;
                                                    Unit unit111113 = Unit.INSTANCE;
                                                    Unit unit111114 = Unit.INSTANCE;
                                                }
                                                if (str32.length() > 0) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (z9 || !suAlive(str32)) {
                                                    z10 = false;
                                                } else {
                                                    z10 = true;
                                                }
                                                z17 = z10;
                                                str = str32;
                                            } else {
                                                str = str32;
                                            }
                                            if (z17) {
                                                str33 = "root is live (uid 0)";
                                                str7 = "root active";
                                            } else {
                                                str7 = "no root this boot";
                                                string3 = StringsKt.trim((CharSequence) sh$default(this, str, "tail -n 3 /data/local/tmp/run-out.txt 2>/dev/null", 0, 4, null)).toString();
                                                if (string3.length() == 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    string3 = "the engine exited before root";
                                                }
                                                str33 = string3;
                                            }
                                            Result.Companion companion111118 = Result.INSTANCE;
                                            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                                            Result.m6775constructorimpl(Unit.INSTANCE);
                                            if (z17) {
                                                r12 = r51;
                                                r12.setPhase(Runner.Phase.DONE);
                                                r12.setDetail("uid=0 - full caps - SELinux re-enforced - root lives until reboot");
                                                r12.setRooted(true);
                                                RootState.INSTANCE.setRooted(true);
                                            } else {
                                                r10 = r51;
                                                if (r10.getPhase() == Runner.Phase.RUNNING) {
                                                    r11 = r10;
                                                    r10.setPhase(Runner.Phase.FAILED);
                                                    r10.setError(str33);
                                                    r11 = r10;
                                                }
                                            }
                                            if (z17) {
                                                r11 = r12;
                                                str6 = str4;
                                            }
                                            r11 = r12;
                                            r11.log(str6, str3 + str33);
                                            updateNote(str7, str33);
                                            active = false;
                                            stopSelf();
                                            return;
                                        } catch (Throwable th52) {
                                            th = th52;
                                            str7 = "root on boot";
                                            str3 = "boot root: ";
                                            r9 = runner;
                                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                            str2 = str10;
                                        }
                                    } catch (Throwable th53) {
                                        th = th53;
                                        str3 = "boot root: ";
                                        r9 = runner;
                                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                        str2 = str10;
                                        str7 = "root on boot";
                                    }
                                } catch (Throwable th54) {
                                    th = th54;
                                    str7 = "root on boot";
                                    str3 = "boot root: ";
                                    r9 = runner;
                                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                    str2 = str10;
                                }
                            } catch (Throwable th55) {
                                th = th55;
                                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                                str2 = str10;
                                str3 = "boot root: ";
                                str7 = "root on boot";
                                r9 = runner;
                            }
                        } catch (Throwable th56) {
                            th = th56;
                            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                        }
                    } catch (Throwable th57) {
                        th = th57;
                        r9 = companion;
                        str3 = "boot root: ";
                        str4 = "OK";
                        str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                        str2 = "did not start";
                        str6 = "ERR";
                        str7 = "root on boot";
                    }
                } catch (Throwable th58) {
                    th = th58;
                    r9 = companion;
                    str3 = "boot root: ";
                    str4 = "OK";
                    str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                    str2 = "did not start";
                    str6 = "ERR";
                    str7 = "root on boot";
                }
            } catch (Throwable th59) {
                th = th59;
                str = "";
                str2 = "did not start";
                str7 = "root on boot";
                r9 = companion;
                str3 = "boot root: ";
                str4 = "OK";
                str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
                str6 = "ERR";
            }
        } catch (Throwable th60) {
            th = th60;
            str = "";
            str2 = "did not start";
            r9 = companion;
            str3 = "boot root: ";
            str4 = "OK";
            str5 = "uid=0 - full caps - SELinux re-enforced - root lives until reboot";
            str6 = "ERR";
            str7 = "root on boot";
        }
        try {
            str9 = "error: " + th;
            Result.Companion companion36 = Result.INSTANCE;
            sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
            Result.m6775constructorimpl(Unit.INSTANCE);
            if (z17) {
                r9.setPhase(Runner.Phase.DONE);
                r9.setDetail(str5);
                r9.setRooted(true);
                RootState.INSTANCE.setRooted(true);
            } else if (r9.getPhase() == Runner.Phase.RUNNING) {
                r9.setPhase(Runner.Phase.FAILED);
            }
        } finally {
            try {
                Result.Companion companion37 = Result.INSTANCE;
                sh$default(this, str, "cmd power set-fixed-performance-mode-enabled false 2>/dev/null", 0, 4, null);
                Result.m6775constructorimpl(Unit.INSTANCE);
            } catch (Throwable th61) {
                Result.Companion companion38 = Result.INSTANCE;
                Result.m6775constructorimpl(ResultKt.createFailure(th61));
            }
            if (z17) {
                r9.setPhase(Runner.Phase.DONE);
                r9.setDetail(str5);
                r9.setRooted(true);
                RootState.INSTANCE.setRooted(true);
                str8 = str2;
            } else if (r9.getPhase() == Runner.Phase.RUNNING) {
                r9.setPhase(Runner.Phase.FAILED);
                str8 = str2;
                r9.setError(str8);
            } else {
                str8 = str2;
            }
            if (z17) {
                str6 = str4;
            }
            r9.log(str6, str3 + str8);
            updateNote(str7, str8);
            active = false;
            stopSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$15(Runner $r, String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        $r.log("WARN", p);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String run$lambda$17(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$18(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$20(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }
}
