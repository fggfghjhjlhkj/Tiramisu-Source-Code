package tir.p008am.p009ui;

import androidx.compose.p000ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0010\u0010)\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b,\u0010\u0019J\u0010\u0010-\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b.\u0010\u0019J\u0010\u0010/\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b0\u0010\u0019J\u0010\u00101\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b2\u0010\u0019J\u0010\u00103\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b4\u0010\u0019J\u0010\u00105\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b6\u0010\u0019J\u0010\u00107\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b8\u0010\u0019J\u0010\u00109\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b:\u0010\u0019J\u0010\u0010;\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b<\u0010\u0019J\u0010\u0010=\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b>\u0010\u0019J\u0010\u0010?\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b@\u0010\u0019J\u0010\u0010A\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\bB\u0010\u0019J¦\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u0006HÇ\u0001¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010I\u001a\u00020JH×\u0001J\t\u0010K\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\b\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\t\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\n\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\u000b\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0013\u0010\r\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u000e\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000f\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u0010\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0011\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0012\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b&\u0010\u0019¨\u0006L"}, m72d2 = {"Ltir/am/ui/TiraPalette;", "", "id", "", "label", "background", "Landroidx/compose/ui/graphics/Color;", "cocoa", "card", "cardHigh", "outline", "primary", "primaryDim", "primarySoft", "onPrimary", "amber", "blue", "red", "textDim", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "getBackground-0d7_KjU", "()J", "J", "getCocoa-0d7_KjU", "getCard-0d7_KjU", "getCardHigh-0d7_KjU", "getOutline-0d7_KjU", "getPrimary-0d7_KjU", "getPrimaryDim-0d7_KjU", "getPrimarySoft-0d7_KjU", "getOnPrimary-0d7_KjU", "getAmber-0d7_KjU", "getBlue-0d7_KjU", "getRed-0d7_KjU", "getTextDim-0d7_KjU", "component1", "component2", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "component11", "component11-0d7_KjU", "component12", "component12-0d7_KjU", "component13", "component13-0d7_KjU", "component14", "component14-0d7_KjU", "component15", "component15-0d7_KjU", "copy", "copy-JX6SmD4", "(Ljava/lang/String;Ljava/lang/String;JJJJJJJJJJJJJ)Ltir/am/ui/TiraPalette;", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final /* data */ class TiraPalette {
    public static final int $stable = 0;
    private final long amber;
    private final long background;
    private final long blue;
    private final long card;
    private final long cardHigh;
    private final long cocoa;
    private final String id;
    private final String label;
    private final long onPrimary;
    private final long outline;
    private final long primary;
    private final long primaryDim;
    private final long primarySoft;
    private final long red;
    private final long textDim;

    public /* synthetic */ TiraPalette(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimarySoft() {
        return this.primarySoft;
    }

    /* JADX INFO: renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
    public final long getOnPrimary() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: component12-0d7_KjU, reason: not valid java name and from getter */
    public final long getAmber() {
        return this.amber;
    }

    /* JADX INFO: renamed from: component13-0d7_KjU, reason: not valid java name and from getter */
    public final long getBlue() {
        return this.blue;
    }

    /* JADX INFO: renamed from: component14-0d7_KjU, reason: not valid java name and from getter */
    public final long getRed() {
        return this.red;
    }

    /* JADX INFO: renamed from: component15-0d7_KjU, reason: not valid java name and from getter */
    public final long getTextDim() {
        return this.textDim;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getCocoa() {
        return this.cocoa;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getCard() {
        return this.card;
    }

    /* JADX INFO: renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getCardHigh() {
        return this.cardHigh;
    }

    /* JADX INFO: renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getOutline() {
        return this.outline;
    }

    /* JADX INFO: renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimaryDim() {
        return this.primaryDim;
    }

    /* JADX INFO: renamed from: copy-JX6SmD4, reason: not valid java name */
    public final TiraPalette m8653copyJX6SmD4(String id, String label, long background, long cocoa, long card, long cardHigh, long outline, long primary, long primaryDim, long primarySoft, long onPrimary, long amber, long blue, long red, long textDim) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        return new TiraPalette(id, label, background, cocoa, card, cardHigh, outline, primary, primaryDim, primarySoft, onPrimary, amber, blue, red, textDim, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TiraPalette)) {
            return false;
        }
        TiraPalette tiraPalette = (TiraPalette) other;
        return Intrinsics.areEqual(this.id, tiraPalette.id) && Intrinsics.areEqual(this.label, tiraPalette.label) && Color.m3970equalsimpl0(this.background, tiraPalette.background) && Color.m3970equalsimpl0(this.cocoa, tiraPalette.cocoa) && Color.m3970equalsimpl0(this.card, tiraPalette.card) && Color.m3970equalsimpl0(this.cardHigh, tiraPalette.cardHigh) && Color.m3970equalsimpl0(this.outline, tiraPalette.outline) && Color.m3970equalsimpl0(this.primary, tiraPalette.primary) && Color.m3970equalsimpl0(this.primaryDim, tiraPalette.primaryDim) && Color.m3970equalsimpl0(this.primarySoft, tiraPalette.primarySoft) && Color.m3970equalsimpl0(this.onPrimary, tiraPalette.onPrimary) && Color.m3970equalsimpl0(this.amber, tiraPalette.amber) && Color.m3970equalsimpl0(this.blue, tiraPalette.blue) && Color.m3970equalsimpl0(this.red, tiraPalette.red) && Color.m3970equalsimpl0(this.textDim, tiraPalette.textDim);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Color.m3976hashCodeimpl(this.background)) * 31) + Color.m3976hashCodeimpl(this.cocoa)) * 31) + Color.m3976hashCodeimpl(this.card)) * 31) + Color.m3976hashCodeimpl(this.cardHigh)) * 31) + Color.m3976hashCodeimpl(this.outline)) * 31) + Color.m3976hashCodeimpl(this.primary)) * 31) + Color.m3976hashCodeimpl(this.primaryDim)) * 31) + Color.m3976hashCodeimpl(this.primarySoft)) * 31) + Color.m3976hashCodeimpl(this.onPrimary)) * 31) + Color.m3976hashCodeimpl(this.amber)) * 31) + Color.m3976hashCodeimpl(this.blue)) * 31) + Color.m3976hashCodeimpl(this.red)) * 31) + Color.m3976hashCodeimpl(this.textDim);
    }

    public String toString() {
        return "TiraPalette(id=" + this.id + ", label=" + this.label + ", background=" + Color.m3977toStringimpl(this.background) + ", cocoa=" + Color.m3977toStringimpl(this.cocoa) + ", card=" + Color.m3977toStringimpl(this.card) + ", cardHigh=" + Color.m3977toStringimpl(this.cardHigh) + ", outline=" + Color.m3977toStringimpl(this.outline) + ", primary=" + Color.m3977toStringimpl(this.primary) + ", primaryDim=" + Color.m3977toStringimpl(this.primaryDim) + ", primarySoft=" + Color.m3977toStringimpl(this.primarySoft) + ", onPrimary=" + Color.m3977toStringimpl(this.onPrimary) + ", amber=" + Color.m3977toStringimpl(this.amber) + ", blue=" + Color.m3977toStringimpl(this.blue) + ", red=" + Color.m3977toStringimpl(this.red) + ", textDim=" + Color.m3977toStringimpl(this.textDim) + ")";
    }

    private TiraPalette(String id, String label, long background, long cocoa, long card, long cardHigh, long outline, long primary, long primaryDim, long primarySoft, long onPrimary, long amber, long blue, long red, long textDim) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        this.id = id;
        this.label = label;
        this.background = background;
        this.cocoa = cocoa;
        this.card = card;
        this.cardHigh = cardHigh;
        this.outline = outline;
        this.primary = primary;
        this.primaryDim = primaryDim;
        this.primarySoft = primarySoft;
        this.onPrimary = onPrimary;
        this.amber = amber;
        this.blue = blue;
        this.red = red;
        this.textDim = textDim;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m8655getBackground0d7_KjU() {
        return this.background;
    }

    /* JADX INFO: renamed from: getCocoa-0d7_KjU, reason: not valid java name */
    public final long m8659getCocoa0d7_KjU() {
        return this.cocoa;
    }

    /* JADX INFO: renamed from: getCard-0d7_KjU, reason: not valid java name */
    public final long m8657getCard0d7_KjU() {
        return this.card;
    }

    /* JADX INFO: renamed from: getCardHigh-0d7_KjU, reason: not valid java name */
    public final long m8658getCardHigh0d7_KjU() {
        return this.cardHigh;
    }

    /* JADX INFO: renamed from: getOutline-0d7_KjU, reason: not valid java name */
    public final long m8661getOutline0d7_KjU() {
        return this.outline;
    }

    /* JADX INFO: renamed from: getPrimary-0d7_KjU, reason: not valid java name */
    public final long m8662getPrimary0d7_KjU() {
        return this.primary;
    }

    /* JADX INFO: renamed from: getPrimaryDim-0d7_KjU, reason: not valid java name */
    public final long m8663getPrimaryDim0d7_KjU() {
        return this.primaryDim;
    }

    /* JADX INFO: renamed from: getPrimarySoft-0d7_KjU, reason: not valid java name */
    public final long m8664getPrimarySoft0d7_KjU() {
        return this.primarySoft;
    }

    /* JADX INFO: renamed from: getOnPrimary-0d7_KjU, reason: not valid java name */
    public final long m8660getOnPrimary0d7_KjU() {
        return this.onPrimary;
    }

    /* JADX INFO: renamed from: getAmber-0d7_KjU, reason: not valid java name */
    public final long m8654getAmber0d7_KjU() {
        return this.amber;
    }

    /* JADX INFO: renamed from: getBlue-0d7_KjU, reason: not valid java name */
    public final long m8656getBlue0d7_KjU() {
        return this.blue;
    }

    /* JADX INFO: renamed from: getRed-0d7_KjU, reason: not valid java name */
    public final long m8665getRed0d7_KjU() {
        return this.red;
    }

    /* JADX INFO: renamed from: getTextDim-0d7_KjU, reason: not valid java name */
    public final long m8666getTextDim0d7_KjU() {
        return this.textDim;
    }
}
