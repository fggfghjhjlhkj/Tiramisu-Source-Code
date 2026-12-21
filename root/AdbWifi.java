package tir.p008am.root;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import com.caverock.androidsvg.SVGParser;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tir.p008am.Tweaks;

/* JADX INFO: compiled from: AdbWifi.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m72d2 = {"Ltir/am/root/AdbWifi;", "", "<init>", "()V", "PERM", "", "SERVICE_CONNECT", "SERVICE_PAIRING", "hasWriteSecureSettings", "", "context", "Landroid/content/Context;", "enableViaSettings", "enableViaRoot", "isEnabled", "Endpoint", "Discovery", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbWifi {
    public static final int $stable = 0;
    public static final AdbWifi INSTANCE = new AdbWifi();
    public static final String PERM = "android.permission.WRITE_SECURE_SETTINGS";
    public static final String SERVICE_CONNECT = "_adb-tls-connect._tcp.";
    public static final String SERVICE_PAIRING = "_adb-tls-pairing._tcp.";

    private AdbWifi() {
    }

    /* JADX INFO: compiled from: AdbWifi.kt */
    @Metadata(m71d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0003H\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0017\u001a\u00020\u0005H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, m72d2 = {"Ltir/am/root/AdbWifi$Endpoint;", "", "host", "", "port", "", "pairing", "", "<init>", "(Ljava/lang/String;IZ)V", "getHost", "()Ljava/lang/String;", "getPort", "()I", "getPairing", "()Z", "toString", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final /* data */ class Endpoint {
        public static final int $stable = 0;
        private final String host;
        private final boolean pairing;
        private final int port;

        public static /* synthetic */ Endpoint copy$default(Endpoint endpoint, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = endpoint.host;
            }
            if ((i2 & 2) != 0) {
                i = endpoint.port;
            }
            if ((i2 & 4) != 0) {
                z = endpoint.pairing;
            }
            return endpoint.copy(str, i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPairing() {
            return this.pairing;
        }

        public final Endpoint copy(String host, int port, boolean pairing) {
            Intrinsics.checkNotNullParameter(host, "host");
            return new Endpoint(host, port, pairing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Endpoint)) {
                return false;
            }
            Endpoint endpoint = (Endpoint) other;
            return Intrinsics.areEqual(this.host, endpoint.host) && this.port == endpoint.port && this.pairing == endpoint.pairing;
        }

        public int hashCode() {
            return (((this.host.hashCode() * 31) + Integer.hashCode(this.port)) * 31) + Boolean.hashCode(this.pairing);
        }

        public Endpoint(String host, int port, boolean pairing) {
            Intrinsics.checkNotNullParameter(host, "host");
            this.host = host;
            this.port = port;
            this.pairing = pairing;
        }

        public final String getHost() {
            return this.host;
        }

        public final boolean getPairing() {
            return this.pairing;
        }

        public final int getPort() {
            return this.port;
        }

        public String toString() {
            return this.host + ":" + this.port;
        }
    }

    /* JADX INFO: compiled from: AdbWifi.kt */
    @Metadata(m71d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u001a\u0010\u0018\u001a\u00020\u00192\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0006\u0010\u001a\u001a\u00020\u000eJ\b\u0010\u001b\u001a\u00020\u000eH\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010\u001f\u001a\u00020\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0011\u001a\u0012 \u0014*\b\u0018\u00010\u0012R\u00020\u00130\u0012R\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006!"}, m72d2 = {"Ltir/am/root/AdbWifi$Discovery;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "nsd", "Landroid/net/nsd/NsdManager;", "endpoints", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ltir/am/root/AdbWifi$Endpoint;", "listeners", "Lkotlin/Function1;", "Ltir/am/root/AdbWifi$Discovery$Update;", "", "active", "", "multicastLock", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "kotlin.jvm.PlatformType", "Landroid/net/wifi/WifiManager$MulticastLock;", "addListener", "l", "removeListener", "", "start", "push", "discover", SVGParser.XML_STYLESHEET_ATTR_TYPE, "", "stop", "Update", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Discovery {
        public static final int $stable = 8;
        private int active;
        private final CopyOnWriteArrayList<Endpoint> endpoints;
        private final CopyOnWriteArrayList<Function1<Update, Unit>> listeners;
        private final WifiManager.MulticastLock multicastLock;
        private final NsdManager nsd;

        public Discovery(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("servicediscovery");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            this.nsd = (NsdManager) systemService;
            this.endpoints = new CopyOnWriteArrayList<>();
            this.listeners = new CopyOnWriteArrayList<>();
            Object systemService2 = context.getSystemService("wifi");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            WifiManager.MulticastLock $this$multicastLock_u24lambda_u240 = ((WifiManager) systemService2).createMulticastLock("tiramisu-mdns");
            $this$multicastLock_u24lambda_u240.setReferenceCounted(false);
            $this$multicastLock_u24lambda_u240.acquire();
            this.multicastLock = $this$multicastLock_u24lambda_u240;
        }

        /* JADX INFO: compiled from: AdbWifi.kt */
        @Metadata(m71d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0012\u001a\u00020\u0013H×\u0001J\t\u0010\u0014\u001a\u00020\u0015H×\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m72d2 = {"Ltir/am/root/AdbWifi$Discovery$Update;", "", "endpoints", "", "Ltir/am/root/AdbWifi$Endpoint;", "done", "", "<init>", "(Ljava/util/List;Z)V", "getEndpoints", "()Ljava/util/List;", "getDone", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
        public static final /* data */ class Update {
            public static final int $stable = 8;
            private final boolean done;
            private final List<Endpoint> endpoints;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Update copy$default(Update update, List list, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = update.endpoints;
                }
                if ((i & 2) != 0) {
                    z = update.done;
                }
                return update.copy(list, z);
            }

            public final List<Endpoint> component1() {
                return this.endpoints;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getDone() {
                return this.done;
            }

            public final Update copy(List<Endpoint> endpoints, boolean done) {
                Intrinsics.checkNotNullParameter(endpoints, "endpoints");
                return new Update(endpoints, done);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Update)) {
                    return false;
                }
                Update update = (Update) other;
                return Intrinsics.areEqual(this.endpoints, update.endpoints) && this.done == update.done;
            }

            public int hashCode() {
                return (this.endpoints.hashCode() * 31) + Boolean.hashCode(this.done);
            }

            public String toString() {
                return "Update(endpoints=" + this.endpoints + ", done=" + this.done + ")";
            }

            public Update(List<Endpoint> endpoints, boolean done) {
                Intrinsics.checkNotNullParameter(endpoints, "endpoints");
                this.endpoints = endpoints;
                this.done = done;
            }

            public final boolean getDone() {
                return this.done;
            }

            public final List<Endpoint> getEndpoints() {
                return this.endpoints;
            }
        }

        public final void addListener(Function1<? super Update, Unit> l) {
            Intrinsics.checkNotNullParameter(l, "l");
            this.listeners.add(l);
            l.invoke(new Update(CollectionsKt.toList(this.endpoints), this.active == 0));
        }

        public final boolean removeListener(Function1<? super Update, Unit> l) {
            Intrinsics.checkNotNullParameter(l, "l");
            return this.listeners.remove(l);
        }

        public final void start() {
            discover(AdbWifi.SERVICE_CONNECT);
            discover(AdbWifi.SERVICE_PAIRING);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void push() {
            Iterable $this$forEach$iv = this.listeners;
            for (Object element$iv : $this$forEach$iv) {
                Function1 it = (Function1) element$iv;
                it.invoke(new Update(CollectionsKt.toList(this.endpoints), this.active == 0));
            }
        }

        private final void discover(String type) {
            boolean pairing = Intrinsics.areEqual(type, AdbWifi.SERVICE_PAIRING);
            AdbWifi$Discovery$discover$listener$1 listener = new AdbWifi$Discovery$discover$listener$1(this, pairing);
            try {
                this.nsd.discoverServices(type, 1, listener);
                this.active++;
            } catch (Throwable th) {
            }
        }

        public final void stop() {
        }
    }

    public final boolean hasWriteSecureSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.checkSelfPermission(PERM) == 0;
    }

    public final boolean enableViaSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Settings.Global.putInt(context.getContentResolver(), "adb_wifi_enabled", 1);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public final boolean enableViaRoot() {
        return Tweaks.INSTANCE.runAsRoot("settings put global adb_wifi_enabled 1");
    }

    public final boolean isEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return Settings.Global.getInt(context.getContentResolver(), "adb_wifi_enabled") == 1;
        } catch (Throwable th) {
            return false;
        }
    }
}
