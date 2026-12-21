package tir.p008am.update;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m71d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, m72d2 = {"Ltir/am/update/UpdateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class UpdateReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    public static final String EXTRA_STATUS = "status";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        int status = intent.getIntExtra("android.content.pm.extra.STATUS", -1);
        if (status == 0) {
            Updater.INSTANCE.setState(Updater.State.LATEST);
            Updater.INSTANCE.setMessage("Update installed");
        } else {
            Updater.INSTANCE.setState(Updater.State.ERROR);
            Updater.INSTANCE.setMessage("Install did not finish");
        }
    }
}
