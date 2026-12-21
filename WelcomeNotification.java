package tir.p008am;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WelcomeNotification.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m72d2 = {"Ltir/am/WelcomeNotification;", "", "<init>", "()V", "showIfRooted", "", "context", "Landroid/content/Context;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class WelcomeNotification {
    public static final int $stable = 0;
    public static final WelcomeNotification INSTANCE = new WelcomeNotification();

    private WelcomeNotification() {
    }

    public final void showIfRooted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (nm == null) {
            return;
        }
        nm.createNotificationChannel(new NotificationChannel("tir_welcome", "tiramisu", 3));
        Notification.Builder builder = new Notification.Builder(context, "tir_welcome");
        builder.setSmallIcon(context.getApplicationInfo().icon).setContentTitle("Welcome to tiramisu").setContentText("root is live. everything is ready.").setAutoCancel(true);
        nm.notify(1, builder.build());
    }
}
