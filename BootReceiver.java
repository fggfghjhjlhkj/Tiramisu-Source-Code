package tir.p008am;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.FilesKt;
import kotlin.text.StringsKt;
import tir.p008am.root.BootRootService;

/* JADX INFO: compiled from: BootReceiver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, m72d2 = {"Ltir/am/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class BootReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private static final int CRASH_STALLS_BEFORE_OFF = 3;
    private static final long CRASH_WINDOW_MS = 90000;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            return;
        }
        TiramisuSettings settings = TiramisuSettings.INSTANCE.load(context);
        if (!settings.getRootOnBoot()) {
            return;
        }
        File pending = new File(context.getFilesDir(), "run-pending");
        File runStart = new File(context.getFilesDir(), "run-start");
        long jLongValue = 0;
        if (runStart.exists() && (longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) FilesKt.readText$default(runStart, null, 1, null)).toString())) != null) {
            jLongValue = longOrNull.longValue();
        }
        long lastRunStart = jLongValue;
        long now = System.currentTimeMillis();
        try {
            if (!pending.exists()) {
                boolean z = false;
                if (1 <= lastRunStart && lastRunStart <= now - CRASH_WINDOW_MS) {
                    z = true;
                }
                if (!z) {
                    if (settings.getCrashStalls() != 0) {
                        settings.copy((767 & 1) != 0 ? settings.rootOnBoot : false, (767 & 2) != 0 ? settings.autoOpenManager : false, (767 & 4) != 0 ? settings.keepScreenOn : false, (767 & 8) != 0 ? settings.crashStalls : 0, (767 & 16) != 0 ? settings.frida : false, (767 & 32) != 0 ? settings.theme : null, (767 & 64) != 0 ? settings.autoCheckUpdates : false, (767 & 128) != 0 ? settings.bootAnim : null, (767 & 256) != 0 ? settings.bootAnimMount : false, (767 & 512) != 0 ? settings.exploitChoice : null).save(context);
                    }
                }
                Intent svc = new Intent(context, (Class<?>) BootRootService.class).setAction(BootRootService.ACTION_RUN);
                Intrinsics.checkNotNullExpressionValue(svc, "setAction(...)");
                context.startForegroundService(svc);
                return;
            }
            Intent svc2 = new Intent(context, (Class<?>) BootRootService.class).setAction(BootRootService.ACTION_RUN);
            Intrinsics.checkNotNullExpressionValue(svc2, "setAction(...)");
            context.startForegroundService(svc2);
            return;
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m6775constructorimpl(context.startService(new Intent(context, (Class<?>) BootRootService.class).setAction(BootRootService.ACTION_RUN)));
                return;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m6775constructorimpl(ResultKt.createFailure(th2));
                return;
            }
        }
        pending.delete();
        runStart.delete();
        TiramisuSettings updated = settings.copy((767 & 1) != 0 ? settings.rootOnBoot : false, (767 & 2) != 0 ? settings.autoOpenManager : false, (767 & 4) != 0 ? settings.keepScreenOn : false, (767 & 8) != 0 ? settings.crashStalls : settings.getCrashStalls() + 1, (767 & 16) != 0 ? settings.frida : false, (767 & 32) != 0 ? settings.theme : null, (767 & 64) != 0 ? settings.autoCheckUpdates : false, (767 & 128) != 0 ? settings.bootAnim : null, (767 & 256) != 0 ? settings.bootAnimMount : false, (767 & 512) != 0 ? settings.exploitChoice : null);
        if (updated.getCrashStalls() >= 3) {
            updated = updated.copy((767 & 1) != 0 ? updated.rootOnBoot : false, (767 & 2) != 0 ? updated.autoOpenManager : false, (767 & 4) != 0 ? updated.keepScreenOn : false, (767 & 8) != 0 ? updated.crashStalls : 0, (767 & 16) != 0 ? updated.frida : false, (767 & 32) != 0 ? updated.theme : null, (767 & 64) != 0 ? updated.autoCheckUpdates : false, (767 & 128) != 0 ? updated.bootAnim : null, (767 & 256) != 0 ? updated.bootAnimMount : false, (767 & 512) != 0 ? updated.exploitChoice : null);
        }
        updated.save(context);
        if (updated.getCrashStalls() >= 2 && !updated.getRootOnBoot()) {
        }
    }
}
