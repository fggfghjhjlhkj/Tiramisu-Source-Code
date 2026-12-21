package tir.p008am.root;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbWifi.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, m72d2 = {"tir/am/root/AdbWifi$Discovery$discover$listener$1$onServiceFound$1", "Landroid/net/nsd/NsdManager$ResolveListener;", "onResolveFailed", "", "info", "Landroid/net/nsd/NsdServiceInfo;", "e", "", "onServiceResolved", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbWifi$Discovery$discover$listener$1$onServiceFound$1 implements NsdManager.ResolveListener {
    final /* synthetic */ boolean $pairing;
    final /* synthetic */ AdbWifi.Discovery this$0;

    AdbWifi$Discovery$discover$listener$1$onServiceFound$1(boolean $pairing, AdbWifi.Discovery $receiver) {
        this.$pairing = $pairing;
        this.this$0 = $receiver;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onResolveFailed(NsdServiceInfo info, int e) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onServiceResolved(NsdServiceInfo info) {
        String host;
        Intrinsics.checkNotNullParameter(info, "info");
        InetAddress host2 = info.getHost();
        if (host2 == null || (host = host2.getHostAddress()) == null) {
            return;
        }
        final AdbWifi.Endpoint ep = new AdbWifi.Endpoint(host, info.getPort(), this.$pairing);
        CollectionsKt.removeAll((List) this.this$0.endpoints, new Function1() { // from class: tir.am.root.AdbWifi$Discovery$discover$listener$1$onServiceFound$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AdbWifi$Discovery$discover$listener$1$onServiceFound$1.onServiceResolved$lambda$0(ep, (AdbWifi.Endpoint) obj));
            }
        });
        this.this$0.endpoints.add(ep);
        this.this$0.push();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onServiceResolved$lambda$0(AdbWifi.Endpoint $ep, AdbWifi.Endpoint it) {
        return Intrinsics.areEqual(it.getHost(), $ep.getHost()) && it.getPairing() == $ep.getPairing();
    }
}
