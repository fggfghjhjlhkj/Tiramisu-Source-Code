package tir.p008am.root;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbWifi.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000f\u001a\u00020\u0003¨\u0006\u0010"}, m72d2 = {"tir/am/root/AdbWifi$Discovery$discover$listener$1", "Landroid/net/nsd/NsdManager$DiscoveryListener;", "onDiscoveryStarted", "", "t", "", "onStartDiscoveryFailed", "e", "", "onDiscoveryStopped", "onStopDiscoveryFailed", "onServiceFound", "info", "Landroid/net/nsd/NsdServiceInfo;", "onServiceLost", "finish", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbWifi$Discovery$discover$listener$1 implements NsdManager.DiscoveryListener {
    final /* synthetic */ boolean $pairing;
    final /* synthetic */ AdbWifi.Discovery this$0;

    AdbWifi$Discovery$discover$listener$1(AdbWifi.Discovery $receiver, boolean $pairing) {
        this.this$0 = $receiver;
        this.$pairing = $pairing;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStarted(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStartDiscoveryFailed(String t, int e) {
        Intrinsics.checkNotNullParameter(t, "t");
        finish();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onDiscoveryStopped(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onStopDiscoveryFailed(String t, int e) {
        Intrinsics.checkNotNullParameter(t, "t");
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceFound(NsdServiceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.this$0.nsd.resolveService(info, new AdbWifi$Discovery$discover$listener$1$onServiceFound$1(this.$pairing, this.this$0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onServiceLost$lambda$0(NsdServiceInfo $info, AdbWifi.Endpoint it) {
        return it.getPort() == $info.getPort();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public void onServiceLost(final NsdServiceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        CollectionsKt.removeAll((List) this.this$0.endpoints, new Function1() { // from class: tir.am.root.AdbWifi$Discovery$discover$listener$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AdbWifi$Discovery$discover$listener$1.onServiceLost$lambda$0(info, (AdbWifi.Endpoint) obj));
            }
        });
        this.this$0.push();
    }

    public final void finish() {
        this.this$0.active--;
        this.this$0.push();
    }
}
