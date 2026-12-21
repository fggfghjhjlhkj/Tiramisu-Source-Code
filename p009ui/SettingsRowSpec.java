package tir.p008am.p009ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0016H×\u0001J\t\u0010\u0017\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m72d2 = {"Ltir/am/ui/SettingsRowSpec;", "", "title", "", "desc", "kind", "Ltir/am/ui/SettingsRowSpec$Kind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltir/am/ui/SettingsRowSpec$Kind;)V", "getTitle", "()Ljava/lang/String;", "getDesc", "getKind", "()Ltir/am/ui/SettingsRowSpec$Kind;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Kind", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class SettingsRowSpec {
    public static final int $stable = 0;
    private final String desc;
    private final Kind kind;
    private final String title;

    public static /* synthetic */ SettingsRowSpec copy$default(SettingsRowSpec settingsRowSpec, String str, String str2, Kind kind, int i, Object obj) {
        if ((i & 1) != 0) {
            str = settingsRowSpec.title;
        }
        if ((i & 2) != 0) {
            str2 = settingsRowSpec.desc;
        }
        if ((i & 4) != 0) {
            kind = settingsRowSpec.kind;
        }
        return settingsRowSpec.copy(str, str2, kind);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    public final SettingsRowSpec copy(String title, String desc, Kind kind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new SettingsRowSpec(title, desc, kind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsRowSpec)) {
            return false;
        }
        SettingsRowSpec settingsRowSpec = (SettingsRowSpec) other;
        return Intrinsics.areEqual(this.title, settingsRowSpec.title) && Intrinsics.areEqual(this.desc, settingsRowSpec.desc) && this.kind == settingsRowSpec.kind;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.desc.hashCode()) * 31) + this.kind.hashCode();
    }

    public String toString() {
        return "SettingsRowSpec(title=" + this.title + ", desc=" + this.desc + ", kind=" + this.kind + ")";
    }

    public SettingsRowSpec(String title, String desc, Kind kind) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.title = title;
        this.desc = desc;
        this.kind = kind;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(m71d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m72d2 = {"Ltir/am/ui/SettingsRowSpec$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN_MANAGER", "KEEP_SCREEN_ON", "VERSION", "ROOT_TYPE", "ABOUT_TEXT", "THEME_PICKER", "CHECK_UPDATE", "AUTO_UPDATE", "CREDITS", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public enum Kind {
        OPEN_MANAGER,
        KEEP_SCREEN_ON,
        VERSION,
        ROOT_TYPE,
        ABOUT_TEXT,
        THEME_PICKER,
        CHECK_UPDATE,
        AUTO_UPDATE,
        CREDITS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }
}
