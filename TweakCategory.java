package tir.p008am;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tweaks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÇ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0019\u001a\u00020\u001aH×\u0001J\t\u0010\u001b\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m72d2 = {"Ltir/am/TweakCategory;", "", "id", "", "label", "desc", "subs", "", "Ltir/am/TweakSub;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "getSubs", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class TweakCategory {
    public static final int $stable = 8;
    private final String desc;
    private final String id;
    private final String label;
    private final List<TweakSub> subs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TweakCategory copy$default(TweakCategory tweakCategory, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tweakCategory.id;
        }
        if ((i & 2) != 0) {
            str2 = tweakCategory.label;
        }
        if ((i & 4) != 0) {
            str3 = tweakCategory.desc;
        }
        if ((i & 8) != 0) {
            list = tweakCategory.subs;
        }
        return tweakCategory.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    public final List<TweakSub> component4() {
        return this.subs;
    }

    public final TweakCategory copy(String id, String label, String desc, List<TweakSub> subs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(subs, "subs");
        return new TweakCategory(id, label, desc, subs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TweakCategory)) {
            return false;
        }
        TweakCategory tweakCategory = (TweakCategory) other;
        return Intrinsics.areEqual(this.id, tweakCategory.id) && Intrinsics.areEqual(this.label, tweakCategory.label) && Intrinsics.areEqual(this.desc, tweakCategory.desc) && Intrinsics.areEqual(this.subs, tweakCategory.subs);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.subs.hashCode();
    }

    public String toString() {
        return "TweakCategory(id=" + this.id + ", label=" + this.label + ", desc=" + this.desc + ", subs=" + this.subs + ")";
    }

    public TweakCategory(String id, String label, String desc, List<TweakSub> subs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(subs, "subs");
        this.id = id;
        this.label = label;
        this.desc = desc;
        this.subs = subs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List<TweakSub> getSubs() {
        return this.subs;
    }
}
