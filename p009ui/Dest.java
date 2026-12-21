package tir.p008am.p009ui;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CodeKt;
import androidx.compose.material.icons.rounded.SecurityKt;
import androidx.compose.material.icons.rounded.SettingsKt;
import androidx.compose.material.icons.rounded.TerminalKt;
import androidx.compose.material.icons.rounded.TuneKt;
import androidx.compose.material.icons.rounded.WifiKt;
import androidx.compose.p000ui.graphics.vector.ImageVector;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Dest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, m72d2 = {"Ltir/am/ui/Dest;", "", "label", "", "shortLabel", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getLabel", "()Ljava/lang/String;", "getShortLabel", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "ROOT", "SCRIPTS", "TWEAKS", "TERMINAL", "SETTINGS", "ADB", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public enum Dest {
    ROOT("Root", "Root", SecurityKt.getSecurity(Icons.Rounded.INSTANCE)),
    SCRIPTS("Scripts", "Scripts", CodeKt.getCode(Icons.Rounded.INSTANCE)),
    TWEAKS("Tweaks", "Tweaks", TuneKt.getTune(Icons.Rounded.INSTANCE)),
    TERMINAL("Terminal", "Shell", TerminalKt.getTerminal(Icons.Rounded.INSTANCE)),
    SETTINGS("Settings", "Settings", SettingsKt.getSettings(Icons.Rounded.INSTANCE)),
    ADB("ADB", "ADB", WifiKt.getWifi(Icons.Rounded.INSTANCE));

    private final ImageVector icon;
    private final String label;
    private final String shortLabel;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Dest> primary = CollectionsKt.listOf((Object[]) new Dest[]{ROOT, SCRIPTS, TWEAKS, TERMINAL, SETTINGS, ADB});

    Dest(String label, String shortLabel, ImageVector icon) {
        this.label = label;
        this.shortLabel = shortLabel;
        this.icon = icon;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getShortLabel() {
        return this.shortLabel;
    }

    /* JADX INFO: compiled from: Dest.kt */
    @Metadata(m71d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m72d2 = {"Ltir/am/ui/Dest$Companion;", "", "<init>", "()V", "primary", "", "Ltir/am/ui/Dest;", "getPrimary", "()Ljava/util/List;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Dest> getPrimary() {
            return Dest.primary;
        }
    }

    public static EnumEntries<Dest> getEntries() {
        return $ENTRIES;
    }
}
