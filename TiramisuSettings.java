package tir.p008am;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Settings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\nHÇ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010/\u001a\u00020\u0007H×\u0001J\t\u00100\u001a\u00020\nH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u00062"}, m72d2 = {"Ltir/am/TiramisuSettings;", "", "rootOnBoot", "", "autoOpenManager", "keepScreenOn", "crashStalls", "", "frida", "theme", "", "autoCheckUpdates", "bootAnim", "bootAnimMount", "exploitChoice", "<init>", "(ZZZIZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V", "getRootOnBoot", "()Z", "getAutoOpenManager", "getKeepScreenOn", "getCrashStalls", "()I", "getFrida", "getTheme", "()Ljava/lang/String;", "getAutoCheckUpdates", "getBootAnim", "getBootAnimMount", "getExploitChoice", "save", "", "context", "Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class TiramisuSettings {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean autoCheckUpdates;
    private final boolean autoOpenManager;
    private final String bootAnim;
    private final boolean bootAnimMount;
    private final int crashStalls;
    private final String exploitChoice;
    private final boolean frida;
    private final boolean keepScreenOn;
    private final boolean rootOnBoot;
    private final String theme;

    public TiramisuSettings() {
        this(false, false, false, 0, false, null, false, null, false, null, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRootOnBoot() {
        return this.rootOnBoot;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getExploitChoice() {
        return this.exploitChoice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAutoOpenManager() {
        return this.autoOpenManager;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getKeepScreenOn() {
        return this.keepScreenOn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCrashStalls() {
        return this.crashStalls;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getFrida() {
        return this.frida;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAutoCheckUpdates() {
        return this.autoCheckUpdates;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBootAnim() {
        return this.bootAnim;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getBootAnimMount() {
        return this.bootAnimMount;
    }

    public final TiramisuSettings copy(boolean rootOnBoot, boolean autoOpenManager, boolean keepScreenOn, int crashStalls, boolean frida, String theme, boolean autoCheckUpdates, String bootAnim, boolean bootAnimMount, String exploitChoice) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(bootAnim, "bootAnim");
        Intrinsics.checkNotNullParameter(exploitChoice, "exploitChoice");
        return new TiramisuSettings(rootOnBoot, autoOpenManager, keepScreenOn, crashStalls, frida, theme, autoCheckUpdates, bootAnim, bootAnimMount, exploitChoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiramisuSettings)) {
            return false;
        }
        TiramisuSettings tiramisuSettings = (TiramisuSettings) other;
        return this.rootOnBoot == tiramisuSettings.rootOnBoot && this.autoOpenManager == tiramisuSettings.autoOpenManager && this.keepScreenOn == tiramisuSettings.keepScreenOn && this.crashStalls == tiramisuSettings.crashStalls && this.frida == tiramisuSettings.frida && Intrinsics.areEqual(this.theme, tiramisuSettings.theme) && this.autoCheckUpdates == tiramisuSettings.autoCheckUpdates && Intrinsics.areEqual(this.bootAnim, tiramisuSettings.bootAnim) && this.bootAnimMount == tiramisuSettings.bootAnimMount && Intrinsics.areEqual(this.exploitChoice, tiramisuSettings.exploitChoice);
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.rootOnBoot) * 31) + Boolean.hashCode(this.autoOpenManager)) * 31) + Boolean.hashCode(this.keepScreenOn)) * 31) + Integer.hashCode(this.crashStalls)) * 31) + Boolean.hashCode(this.frida)) * 31) + this.theme.hashCode()) * 31) + Boolean.hashCode(this.autoCheckUpdates)) * 31) + this.bootAnim.hashCode()) * 31) + Boolean.hashCode(this.bootAnimMount)) * 31) + this.exploitChoice.hashCode();
    }

    public String toString() {
        return "TiramisuSettings(rootOnBoot=" + this.rootOnBoot + ", autoOpenManager=" + this.autoOpenManager + ", keepScreenOn=" + this.keepScreenOn + ", crashStalls=" + this.crashStalls + ", frida=" + this.frida + ", theme=" + this.theme + ", autoCheckUpdates=" + this.autoCheckUpdates + ", bootAnim=" + this.bootAnim + ", bootAnimMount=" + this.bootAnimMount + ", exploitChoice=" + this.exploitChoice + ")";
    }

    public TiramisuSettings(boolean rootOnBoot, boolean autoOpenManager, boolean keepScreenOn, int crashStalls, boolean frida, String theme, boolean autoCheckUpdates, String bootAnim, boolean bootAnimMount, String exploitChoice) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(bootAnim, "bootAnim");
        Intrinsics.checkNotNullParameter(exploitChoice, "exploitChoice");
        this.rootOnBoot = rootOnBoot;
        this.autoOpenManager = autoOpenManager;
        this.keepScreenOn = keepScreenOn;
        this.crashStalls = crashStalls;
        this.frida = frida;
        this.theme = theme;
        this.autoCheckUpdates = autoCheckUpdates;
        this.bootAnim = bootAnim;
        this.bootAnimMount = bootAnimMount;
        this.exploitChoice = exploitChoice;
    }

    public /* synthetic */ TiramisuSettings(boolean z, boolean z2, boolean z3, int i, boolean z4, String str, boolean z5, String str2, boolean z6, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? true : z3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z4, (i2 & 32) != 0 ? "tiramisu" : str, (i2 & 64) != 0 ? true : z5, (i2 & 128) != 0 ? "tiramisu" : str2, (i2 & 256) != 0 ? false : z6, (i2 & 512) != 0 ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : str3);
    }

    public final boolean getRootOnBoot() {
        return this.rootOnBoot;
    }

    public final boolean getAutoOpenManager() {
        return this.autoOpenManager;
    }

    public final boolean getKeepScreenOn() {
        return this.keepScreenOn;
    }

    public final int getCrashStalls() {
        return this.crashStalls;
    }

    public final boolean getFrida() {
        return this.frida;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final boolean getAutoCheckUpdates() {
        return this.autoCheckUpdates;
    }

    public final String getBootAnim() {
        return this.bootAnim;
    }

    public final boolean getBootAnimMount() {
        return this.bootAnimMount;
    }

    public final String getExploitChoice() {
        return this.exploitChoice;
    }

    public final void save(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        INSTANCE.prefs(context).edit().putBoolean("root_on_boot", this.rootOnBoot).putBoolean("auto_open_manager", this.autoOpenManager).putBoolean("keep_screen_on", this.keepScreenOn).putInt("crash_stalls", this.crashStalls).putBoolean("frida", this.frida).putString("theme", this.theme).putBoolean("auto_check_updates", this.autoCheckUpdates).putString("boot_anim", this.bootAnim).putBoolean("boot_anim_mount", this.bootAnimMount).putString("exploit_choice", this.exploitChoice).apply();
    }

    /* JADX INFO: compiled from: Settings.kt */
    @Metadata(m71d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, m72d2 = {"Ltir/am/TiramisuSettings$Companion;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "load", "Ltir/am/TiramisuSettings;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SharedPreferences prefs(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences("tiramisu_settings", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return sharedPreferences;
        }

        public final TiramisuSettings load(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences p = prefs(context);
            boolean z = p.getBoolean("root_on_boot", false);
            boolean z2 = p.getBoolean("auto_open_manager", true);
            boolean z3 = p.getBoolean("keep_screen_on", true);
            int i = p.getInt("crash_stalls", 0);
            boolean z4 = p.getBoolean("frida", false);
            String string = p.getString("theme", "tiramisu");
            String str = string == null ? "tiramisu" : string;
            boolean z5 = p.getBoolean("auto_check_updates", true);
            String string2 = p.getString("boot_anim", "tiramisu");
            String str2 = string2 != null ? string2 : "tiramisu";
            boolean z6 = p.getBoolean("boot_anim_mount", false);
            String string3 = p.getString("exploit_choice", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
            return new TiramisuSettings(z, z2, z3, i, z4, str, z5, str2, z6, string3 == null ? DebugKt.DEBUG_PROPERTY_VALUE_AUTO : string3);
        }
    }
}
