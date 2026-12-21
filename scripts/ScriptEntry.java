package tir.p008am.scripts;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scripts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m71d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u001f\u001a\u00020 H×\u0001J\t\u0010!\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, m72d2 = {"Ltir/am/scripts/ScriptEntry;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "category", "target", "enabled", "", "fileName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getCategory", "getTarget", "getEnabled", "()Z", "getFileName", "targetAll", "getTargetAll", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class ScriptEntry {
    public static final int $stable = 0;
    private final String category;
    private final boolean enabled;
    private final String fileName;
    private final String id;
    private final String name;
    private final String target;

    public static /* synthetic */ ScriptEntry copy$default(ScriptEntry scriptEntry, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scriptEntry.id;
        }
        if ((i & 2) != 0) {
            str2 = scriptEntry.name;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = scriptEntry.category;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = scriptEntry.target;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            z = scriptEntry.enabled;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            str5 = scriptEntry.fileName;
        }
        return scriptEntry.copy(str, str6, str7, str8, z2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    public final ScriptEntry copy(String id, String name, String category, String target, boolean enabled, String fileName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new ScriptEntry(id, name, category, target, enabled, fileName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScriptEntry)) {
            return false;
        }
        ScriptEntry scriptEntry = (ScriptEntry) other;
        return Intrinsics.areEqual(this.id, scriptEntry.id) && Intrinsics.areEqual(this.name, scriptEntry.name) && Intrinsics.areEqual(this.category, scriptEntry.category) && Intrinsics.areEqual(this.target, scriptEntry.target) && this.enabled == scriptEntry.enabled && Intrinsics.areEqual(this.fileName, scriptEntry.fileName);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.category == null ? 0 : this.category.hashCode())) * 31) + this.target.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.fileName.hashCode();
    }

    public String toString() {
        return "ScriptEntry(id=" + this.id + ", name=" + this.name + ", category=" + this.category + ", target=" + this.target + ", enabled=" + this.enabled + ", fileName=" + this.fileName + ")";
    }

    public ScriptEntry(String id, String name, String category, String target, boolean enabled, String fileName) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.id = id;
        this.name = name;
        this.category = category;
        this.target = target;
        this.enabled = enabled;
        this.fileName = fileName;
    }

    public /* synthetic */ ScriptEntry(String str, String str2, String str3, String str4, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? ScriptsKt.TARGET_ALL_GAMES : str4, (i & 16) != 0 ? true : z, (i & 32) != 0 ? "" : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTarget() {
        return this.target;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean getTargetAll() {
        return Intrinsics.areEqual(this.target, ScriptsKt.TARGET_ALL_GAMES);
    }
}
