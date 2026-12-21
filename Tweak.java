package tir.p008am;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tweaks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÇ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010'\u001a\u00020(H×\u0001J\t\u0010)\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, m72d2 = {"Ltir/am/Tweak;", "", "id", "", "label", "desc", "category", "sub", "kind", "Ltir/am/TweakKind;", "onCmd", "offCmd", "actionCmd", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltir/am/TweakKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "getCategory", "getSub", "getKind", "()Ltir/am/TweakKind;", "getOnCmd", "getOffCmd", "getActionCmd", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class Tweak {
    public static final int $stable = 0;
    private final String actionCmd;
    private final String category;
    private final String desc;
    private final String id;
    private final TweakKind kind;
    private final String label;
    private final String offCmd;
    private final String onCmd;
    private final String sub;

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

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TweakKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOnCmd() {
        return this.onCmd;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getOffCmd() {
        return this.offCmd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionCmd() {
        return this.actionCmd;
    }

    public final Tweak copy(String id, String label, String desc, String category, String sub, TweakKind kind, String onCmd, String offCmd, String actionCmd) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(onCmd, "onCmd");
        Intrinsics.checkNotNullParameter(offCmd, "offCmd");
        Intrinsics.checkNotNullParameter(actionCmd, "actionCmd");
        return new Tweak(id, label, desc, category, sub, kind, onCmd, offCmd, actionCmd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tweak)) {
            return false;
        }
        Tweak tweak = (Tweak) other;
        return Intrinsics.areEqual(this.id, tweak.id) && Intrinsics.areEqual(this.label, tweak.label) && Intrinsics.areEqual(this.desc, tweak.desc) && Intrinsics.areEqual(this.category, tweak.category) && Intrinsics.areEqual(this.sub, tweak.sub) && this.kind == tweak.kind && Intrinsics.areEqual(this.onCmd, tweak.onCmd) && Intrinsics.areEqual(this.offCmd, tweak.offCmd) && Intrinsics.areEqual(this.actionCmd, tweak.actionCmd);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.category.hashCode()) * 31) + this.sub.hashCode()) * 31) + this.kind.hashCode()) * 31) + this.onCmd.hashCode()) * 31) + this.offCmd.hashCode()) * 31) + this.actionCmd.hashCode();
    }

    public String toString() {
        return "Tweak(id=" + this.id + ", label=" + this.label + ", desc=" + this.desc + ", category=" + this.category + ", sub=" + this.sub + ", kind=" + this.kind + ", onCmd=" + this.onCmd + ", offCmd=" + this.offCmd + ", actionCmd=" + this.actionCmd + ")";
    }

    public Tweak(String id, String label, String desc, String category, String sub, TweakKind kind, String onCmd, String offCmd, String actionCmd) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(onCmd, "onCmd");
        Intrinsics.checkNotNullParameter(offCmd, "offCmd");
        Intrinsics.checkNotNullParameter(actionCmd, "actionCmd");
        this.id = id;
        this.label = label;
        this.desc = desc;
        this.category = category;
        this.sub = sub;
        this.kind = kind;
        this.onCmd = onCmd;
        this.offCmd = offCmd;
        this.actionCmd = actionCmd;
    }

    public /* synthetic */ Tweak(String str, String str2, String str3, String str4, String str5, TweakKind tweakKind, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i & 32) != 0 ? TweakKind.TOGGLE : tweakKind, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8);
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

    public final String getCategory() {
        return this.category;
    }

    public final String getSub() {
        return this.sub;
    }

    public final TweakKind getKind() {
        return this.kind;
    }

    public final String getOnCmd() {
        return this.onCmd;
    }

    public final String getOffCmd() {
        return this.offCmd;
    }

    public final String getActionCmd() {
        return this.actionCmd;
    }
}
