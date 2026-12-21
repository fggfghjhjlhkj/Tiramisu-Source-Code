package tir.p008am.p009ui;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.DrawModifierKt;
import androidx.compose.p000ui.geometry.Offset;
import androidx.compose.p000ui.geometry.OffsetKt;
import androidx.compose.p000ui.geometry.Size;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.graphics.Outline;
import androidx.compose.p000ui.graphics.OutlineKt;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.TileMode;
import androidx.compose.p000ui.graphics.drawscope.DrawScope;
import androidx.compose.p000ui.graphics.drawscope.Fill;
import androidx.compose.p000ui.graphics.drawscope.Stroke;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.location.LocationRequestCompat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000`\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\u000e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u000e\u0010E\u001a\u00020F2\u0006\u0010\u0006\u001a\u00020\u0007\u001a5\u0010I\u001a\u00020F2\b\b\u0002\u0010J\u001a\u00020K2\u001c\u0010L\u001a\u0018\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020F0M¢\u0006\u0002\bO¢\u0006\u0002\bPH\u0007¢\u0006\u0002\u0010Q\u001a \u0010T\u001a\u00020F2\u0011\u0010L\u001a\r\u0012\u0004\u0012\u00020F0U¢\u0006\u0002\bPH\u0007¢\u0006\u0002\u0010V\u001a\u001c\u0010W\u001a\u00020K*\u00020K2\u0006\u0010X\u001a\u00020Y2\b\b\u0002\u0010Z\u001a\u00020[\u001a0\u0010\\\u001a\u00020K*\u00020K2\u0006\u0010X\u001a\u00020Y2\b\b\u0002\u0010]\u001a\u00020[2\b\b\u0002\u0010^\u001a\u00020[2\b\b\u0002\u0010_\u001a\u00020[\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\"+\u0010\u0011\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000e\"+\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e\"+\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e\"+\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000e\"+\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0010\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e\"+\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0010\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000e\"+\u0010)\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0010\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u000e\"+\u0010-\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0010\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000e\"+\u00101\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0010\u001a\u0004\b2\u0010\f\"\u0004\b3\u0010\u000e\"+\u00105\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u0010\u001a\u0004\b6\u0010\f\"\u0004\b7\u0010\u000e\"+\u00109\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u0010\u001a\u0004\b:\u0010\f\"\u0004\b;\u0010\u000e\"+\u0010=\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010\u0010\u001a\u0004\b>\u0010\f\"\u0004\b?\u0010\u000e\"+\u0010A\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010\u0010\u001a\u0004\bB\u0010\f\"\u0004\bC\u0010\u000e\"\u000e\u0010G\u001a\u00020HX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010R\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`²\u0006\n\u0010a\u001a\u00020HX\u008a\u008e\u0002"}, m72d2 = {"TiraPalettes", "", "Ltir/am/ui/TiraPalette;", "getTiraPalettes", "()Ljava/util/List;", "tiraPalette", "id", "", "<set-?>", "Landroidx/compose/ui/graphics/Color;", "TiraCaramel", "getTiraCaramel", "()J", "setTiraCaramel-8_81llA", "(J)V", "TiraCaramel$delegate", "Landroidx/compose/runtime/MutableState;", "TiraCaramelDim", "getTiraCaramelDim", "setTiraCaramelDim-8_81llA", "TiraCaramelDim$delegate", "TiraCaramelSoft", "getTiraCaramelSoft", "setTiraCaramelSoft-8_81llA", "TiraCaramelSoft$delegate", "TiraBackground", "getTiraBackground", "setTiraBackground-8_81llA", "TiraBackground$delegate", "TiraCard", "getTiraCard", "setTiraCard-8_81llA", "TiraCard$delegate", "TiraCardHigh", "getTiraCardHigh", "setTiraCardHigh-8_81llA", "TiraCardHigh$delegate", "TiraOutline", "getTiraOutline", "setTiraOutline-8_81llA", "TiraOutline$delegate", "TiraText", "getTiraText", "setTiraText-8_81llA", "TiraText$delegate", "TiraTextDim", "getTiraTextDim", "setTiraTextDim-8_81llA", "TiraTextDim$delegate", "TiraCocoa", "getTiraCocoa", "setTiraCocoa-8_81llA", "TiraCocoa$delegate", "TiraCocoaHigh", "getTiraCocoaHigh", "setTiraCocoaHigh-8_81llA", "TiraCocoaHigh$delegate", "TiraAmber", "getTiraAmber", "setTiraAmber-8_81llA", "TiraAmber$delegate", "TiraRed", "getTiraRed", "setTiraRed-8_81llA", "TiraRed$delegate", "TiraBlue", "getTiraBlue", "setTiraBlue-8_81llA", "TiraBlue$delegate", "applyTiraTheme", "", "SHOCK_DURATION_MS", "", "ShockwaveHost", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NoIndication", "Landroidx/compose/foundation/IndicationNodeFactory;", "TiramisuTheme", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "liquidGlass", "shape", "Landroidx/compose/ui/graphics/Shape;", "tintAlpha", "", "glossy", "lightAlpha", "borderAlpha", "glowAlpha", "app_debug", "frameTick"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class ThemeKt {
    private static final long SHOCK_DURATION_MS = 450;
    private static final MutableState TiraAmber$delegate;
    private static final MutableState TiraBackground$delegate;
    private static final MutableState TiraBlue$delegate;
    private static final MutableState TiraCaramel$delegate;
    private static final MutableState TiraCaramelDim$delegate;
    private static final MutableState TiraCaramelSoft$delegate;
    private static final MutableState TiraCard$delegate;
    private static final MutableState TiraCardHigh$delegate;
    private static final MutableState TiraCocoa$delegate;
    private static final MutableState TiraCocoaHigh$delegate;
    private static final MutableState TiraOutline$delegate;
    private static final List<TiraPalette> TiraPalettes;
    private static final MutableState TiraRed$delegate;
    private static final MutableState TiraTextDim$delegate;
    private static final MutableState TiraText$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(ColorKt.Color(4294967295L)), null, 2, null);
    private static final IndicationNodeFactory NoIndication = new IndicationNodeFactory() { // from class: tir.am.ui.ThemeKt$NoIndication$1
        @Override // androidx.compose.foundation.IndicationNodeFactory
        public Modifier.Node create(InteractionSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return NoOpNode.INSTANCE;
        }

        @Override // androidx.compose.foundation.IndicationNodeFactory
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // androidx.compose.foundation.IndicationNodeFactory
        public int hashCode() {
            return getClass().hashCode();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShockwaveHost$lambda$10(Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        ShockwaveHost(modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TiramisuTheme$lambda$11(Function2 function2, int i, Composer composer, int i2) {
        TiramisuTheme(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        TiraPalettes = CollectionsKt.listOf((Object[]) new TiraPalette[]{new TiraPalette("tiramisu", "Tiramisu", ColorKt.Color(4280556049L), ColorKt.Color(4278978822L), ColorKt.Color(4280096528L), ColorKt.Color(4280622356L), ColorKt.Color(4281213978L), ColorKt.Color(4293706385L), ColorKt.Color(4290350942L), ColorKt.Color(4282199580L), ColorKt.Color(4280555272L), ColorKt.Color(4293965914L), ColorKt.Color(4285510624L), ColorKt.Color(4293158751L), ColorKt.Color(4292267198L), null), new TiraPalette("midnight", "Midnight", ColorKt.Color(4278914842L), ColorKt.Color(4279046688L), ColorKt.Color(4279376430L), ColorKt.Color(4279771970L), ColorKt.Color(4280166986L), ColorKt.Color(4288395519L), ColorKt.Color(4284382404L), ColorKt.Color(4279969351L), ColorKt.Color(4278849577L), ColorKt.Color(4290234357L), ColorKt.Color(4285510624L), ColorKt.Color(4293158751L), ColorKt.Color(4290364126L), defaultConstructorMarker), new TiraPalette("oled", "OLED", ColorKt.Color(4278190080L), ColorKt.Color(4278190080L), ColorKt.Color(4278848010L), ColorKt.Color(4279505940L), ColorKt.Color(4280032284L), ColorKt.Color(4286572739L), ColorKt.Color(4282359420L), ColorKt.Color(4279118625L), ColorKt.Color(4278457358L), ColorKt.Color(4292343271L), ColorKt.Color(4285510624L), ColorKt.Color(4293158751L), ColorKt.Color(4289246638L), defaultConstructorMarker), new TiraPalette("ocean", "Ocean", ColorKt.Color(4278850582L), ColorKt.Color(4278982425L), ColorKt.Color(4279246883L), ColorKt.Color(4279643184L), ColorKt.Color(4280039228L), ColorKt.Color(4286568658L), ColorKt.Color(4283079317L), ColorKt.Color(4279382582L), ColorKt.Color(4278591519L), ColorKt.Color(4289259227L), ColorKt.Color(4285510624L), ColorKt.Color(4293158751L), ColorKt.Color(4289907143L), defaultConstructorMarker), new TiraPalette("sunset", "Sunset", ColorKt.Color(4279700756L), ColorKt.Color(4279832342L), ColorKt.Color(4280357657L), ColorKt.Color(4281080352L), ColorKt.Color(4281803304L), ColorKt.Color(4294944928L), ColorKt.Color(4291588712L), ColorKt.Color(4281998626L), ColorKt.Color(4281011209L), ColorKt.Color(4294953374L), ColorKt.Color(4288395519L), ColorKt.Color(4294933362L), ColorKt.Color(4293116864L), defaultConstructorMarker), new TiraPalette("forest", "Forest", ColorKt.Color(4279046924L), ColorKt.Color(4279178766L), ColorKt.Color(4279507987L), ColorKt.Color(4280035354L), ColorKt.Color(4280562465L), ColorKt.Color(4290044046L), ColorKt.Color(4286358876L), ColorKt.Color(4280234778L), ColorKt.Color(4279377930L), ColorKt.Color(4292931784L), ColorKt.Color(4285510624L), ColorKt.Color(4293158751L), ColorKt.Color(4291089084L), defaultConstructorMarker)});
        TiraCaramel$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8662getPrimary0d7_KjU()), null, 2, null);
        TiraCaramelDim$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8663getPrimaryDim0d7_KjU()), null, 2, null);
        TiraCaramelSoft$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8664getPrimarySoft0d7_KjU()), null, 2, null);
        TiraBackground$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8655getBackground0d7_KjU()), null, 2, null);
        TiraCard$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8657getCard0d7_KjU()), null, 2, null);
        TiraCardHigh$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8658getCardHigh0d7_KjU()), null, 2, null);
        TiraOutline$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8661getOutline0d7_KjU()), null, 2, null);
        TiraTextDim$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8666getTextDim0d7_KjU()), null, 2, null);
        TiraCocoa$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8659getCocoa0d7_KjU()), null, 2, null);
        TiraCocoaHigh$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8658getCardHigh0d7_KjU()), null, 2, null);
        TiraAmber$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8654getAmber0d7_KjU()), null, 2, null);
        TiraRed$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8665getRed0d7_KjU()), null, 2, null);
        TiraBlue$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Color.m3959boximpl(TiraPalettes.get(0).m8656getBlue0d7_KjU()), null, 2, null);
    }

    public static final List<TiraPalette> getTiraPalettes() {
        return TiraPalettes;
    }

    public static final TiraPalette tiraPalette(String id) {
        Object element$iv;
        TiraPalette it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = TiraPalettes;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (TiraPalette) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        TiraPalette tiraPalette = (TiraPalette) element$iv;
        return tiraPalette == null ? TiraPalettes.get(0) : tiraPalette;
    }

    public static final long getTiraCaramel() {
        State $this$getValue$iv = TiraCaramel$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCaramel-8_81llA, reason: not valid java name */
    private static final void m8626setTiraCaramel8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCaramel$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCaramelDim() {
        State $this$getValue$iv = TiraCaramelDim$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCaramelDim-8_81llA, reason: not valid java name */
    private static final void m8627setTiraCaramelDim8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCaramelDim$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCaramelSoft() {
        State $this$getValue$iv = TiraCaramelSoft$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCaramelSoft-8_81llA, reason: not valid java name */
    private static final void m8628setTiraCaramelSoft8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCaramelSoft$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraBackground() {
        State $this$getValue$iv = TiraBackground$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraBackground-8_81llA, reason: not valid java name */
    private static final void m8624setTiraBackground8_81llA(long j) {
        MutableState $this$setValue$iv = TiraBackground$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCard() {
        State $this$getValue$iv = TiraCard$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCard-8_81llA, reason: not valid java name */
    private static final void m8629setTiraCard8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCard$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCardHigh() {
        State $this$getValue$iv = TiraCardHigh$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCardHigh-8_81llA, reason: not valid java name */
    private static final void m8630setTiraCardHigh8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCardHigh$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraOutline() {
        State $this$getValue$iv = TiraOutline$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraOutline-8_81llA, reason: not valid java name */
    private static final void m8633setTiraOutline8_81llA(long j) {
        MutableState $this$setValue$iv = TiraOutline$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraText() {
        State $this$getValue$iv = TiraText$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraText-8_81llA, reason: not valid java name */
    private static final void m8635setTiraText8_81llA(long j) {
        MutableState $this$setValue$iv = TiraText$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraTextDim() {
        State $this$getValue$iv = TiraTextDim$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraTextDim-8_81llA, reason: not valid java name */
    private static final void m8636setTiraTextDim8_81llA(long j) {
        MutableState $this$setValue$iv = TiraTextDim$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCocoa() {
        State $this$getValue$iv = TiraCocoa$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCocoa-8_81llA, reason: not valid java name */
    private static final void m8631setTiraCocoa8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCocoa$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraCocoaHigh() {
        State $this$getValue$iv = TiraCocoaHigh$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraCocoaHigh-8_81llA, reason: not valid java name */
    private static final void m8632setTiraCocoaHigh8_81llA(long j) {
        MutableState $this$setValue$iv = TiraCocoaHigh$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraAmber() {
        State $this$getValue$iv = TiraAmber$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraAmber-8_81llA, reason: not valid java name */
    private static final void m8623setTiraAmber8_81llA(long j) {
        MutableState $this$setValue$iv = TiraAmber$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraRed() {
        State $this$getValue$iv = TiraRed$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraRed-8_81llA, reason: not valid java name */
    private static final void m8634setTiraRed8_81llA(long j) {
        MutableState $this$setValue$iv = TiraRed$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final long getTiraBlue() {
        State $this$getValue$iv = TiraBlue$delegate;
        return ((Color) $this$getValue$iv.getValue()).m3979unboximpl();
    }

    /* JADX INFO: renamed from: setTiraBlue-8_81llA, reason: not valid java name */
    private static final void m8625setTiraBlue8_81llA(long j) {
        MutableState $this$setValue$iv = TiraBlue$delegate;
        $this$setValue$iv.setValue(Color.m3959boximpl(j));
    }

    public static final void applyTiraTheme(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TiraPalette p = tiraPalette(id);
        TiraTheme.INSTANCE.setId(p.getId());
        m8626setTiraCaramel8_81llA(p.m8662getPrimary0d7_KjU());
        m8627setTiraCaramelDim8_81llA(p.m8663getPrimaryDim0d7_KjU());
        m8628setTiraCaramelSoft8_81llA(p.m8664getPrimarySoft0d7_KjU());
        m8624setTiraBackground8_81llA(p.m8655getBackground0d7_KjU());
        m8629setTiraCard8_81llA(p.m8657getCard0d7_KjU());
        m8630setTiraCardHigh8_81llA(p.m8658getCardHigh0d7_KjU());
        m8633setTiraOutline8_81llA(p.m8661getOutline0d7_KjU());
        m8636setTiraTextDim8_81llA(p.m8666getTextDim0d7_KjU());
        m8631setTiraCocoa8_81llA(p.m8659getCocoa0d7_KjU());
        m8632setTiraCocoaHigh8_81llA(p.m8658getCardHigh0d7_KjU());
        m8623setTiraAmber8_81llA(p.m8654getAmber0d7_KjU());
        m8634setTiraRed8_81llA(p.m8665getRed0d7_KjU());
        m8625setTiraBlue8_81llA(p.m8656getBlue0d7_KjU());
    }

    public static final void ShockwaveHost(Modifier modifier, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object value$iv;
        Object value$iv2;
        ThemeKt$ShockwaveHost$1$1 value$iv3;
        ThemeKt$ShockwaveHost$2$1 value$iv4;
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1364069336);
        ComposerKt.sourceInformation($composer2, "C(ShockwaveHost)P(1)172@7349L40,173@7411L35,176@7474L285,176@7453L306,190@7820L426,187@7765L1429:Theme.kt#n1u41n");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1364069336, $dirty, -1, "tir.am.ui.ShockwaveHost (Theme.kt:171)");
            }
            $composer2.startReplaceGroup(-907501086);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt.mutableStateListOf();
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final SnapshotStateList shocks = (SnapshotStateList) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-907499107);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotLongStateKt.mutableLongStateOf(0L);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableLongState frameTick$delegate = (MutableLongState) value$iv2;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-907496841);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new ThemeKt$ShockwaveHost$1$1(shocks, frameTick$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer2, 6);
            Unit unit2 = Unit.INSTANCE;
            $composer2.startReplaceGroup(-907485628);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new ThemeKt$ShockwaveHost$2$1(shocks, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifier3, unit2, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            Modifier modifier4 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer2);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope $this$ShockwaveHost_u24lambda_u249 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 36164590, "C201@8264L9,202@8317L871,202@8282L906:Theme.kt#n1u41n");
            content.invoke($this$ShockwaveHost_u24lambda_u249, $composer2, Integer.valueOf(((((0 >> 6) & 112) | 6) & 14) | ($dirty & 112)));
            Modifier modifierMatchParentSize = $this$ShockwaveHost_u24lambda_u249.matchParentSize(Modifier.INSTANCE);
            $composer2.startReplaceGroup(1525188896);
            ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
            Object value$iv5 = $composer2.rememberedValue();
            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function1() { // from class: tir.am.ui.ThemeKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ThemeKt.ShockwaveHost$lambda$9$lambda$8$lambda$7(shocks, frameTick$delegate, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierMatchParentSize, (Function1) value$iv5, $composer2, 48);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ThemeKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.ShockwaveHost$lambda$10(modifier2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long ShockwaveHost$lambda$3(MutableLongState $frameTick$delegate) {
        MutableLongState $this$getValue$iv = $frameTick$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShockwaveHost$lambda$9$lambda$8$lambda$7(SnapshotStateList $shocks, MutableLongState $frameTick$delegate, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        ShockwaveHost$lambda$3($frameTick$delegate);
        long now = System.nanoTime();
        float stroke = Canvas.mo502toPx0680j_4(C1670Dp.m6428constructorimpl(4));
        Iterator it = $shocks.iterator();
        while (it.hasNext()) {
            Shock shock = (Shock) it.next();
            float t = RangesKt.coerceIn((now - shock.getStartNanos()) / 4.5E8f, 0.0f, 1.0f);
            float k = 1.0f - ((1.0f - t) * (1.0f - t));
            float arg0$iv = C1670Dp.m6428constructorimpl(24);
            float arg0$iv2 = C1670Dp.m6428constructorimpl(190);
            float radius = Canvas.mo502toPx0680j_4(C1670Dp.m6428constructorimpl(arg0$iv + C1670Dp.m6428constructorimpl(arg0$iv2 * k)));
            long tiraCaramel = getTiraCaramel();
            DrawScope.m4506drawCircleVaOC9Bg$default(Canvas, Color.m3967copywmQWz5c(tiraCaramel, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCaramel) : (1.0f - t) * 0.12f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCaramel) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCaramel) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCaramel) : 0.0f), radius, shock.getCenter(), 0.0f, null, null, 0, MenuKt.InTransitionDuration, null);
            long tiraCaramel2 = getTiraCaramel();
            DrawScope.m4506drawCircleVaOC9Bg$default(Canvas, Color.m3967copywmQWz5c(tiraCaramel2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCaramel2) : (1.0f - t) * 0.6f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCaramel2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCaramel2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCaramel2) : 0.0f), radius, shock.getCenter(), 0.0f, new Stroke(stroke, 0.0f, 0, 0, null, 30, null), null, 0, LocationRequestCompat.QUALITY_LOW_POWER, null);
        }
        return Unit.INSTANCE;
    }

    public static final void TiramisuTheme(final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-912285034);
        ComposerKt.sourceInformation($composer2, "C(TiramisuTheme)249@9907L1229,244@9734L1402:Theme.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-912285034, $dirty, -1, "tir.am.ui.TiramisuTheme (Theme.kt:241)");
            }
            final TiraPalette p = tiraPalette(TiraTheme.INSTANCE.getId());
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{IndicationKt.getLocalIndication().provides(NoIndication), ContentColorKt.getLocalContentColor().provides(Color.m3959boximpl(getTiraText())), RippleKt.getLocalRippleConfiguration().provides(null)}, ComposableLambdaKt.rememberComposableLambda(2091673046, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ThemeKt.TiramisuTheme.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C250@9917L1213:Theme.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2091673046, $changed2, -1, "tir.am.ui.TiramisuTheme.<anonymous> (Theme.kt:250)");
                    }
                    long jM8662getPrimary0d7_KjU = p.m8662getPrimary0d7_KjU();
                    long jM8660getOnPrimary0d7_KjU = p.m8660getOnPrimary0d7_KjU();
                    long jM8664getPrimarySoft0d7_KjU = p.m8664getPrimarySoft0d7_KjU();
                    long jColor = ColorKt.Color(4294435782L);
                    long jM8662getPrimary0d7_KjU2 = p.m8662getPrimary0d7_KjU();
                    long jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM8662getPrimary0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM8662getPrimary0d7_KjU2) : 0.8f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM8662getPrimary0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM8662getPrimary0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM8662getPrimary0d7_KjU2) : 0.0f);
                    long jM8660getOnPrimary0d7_KjU2 = p.m8660getOnPrimary0d7_KjU();
                    long jM8658getCardHigh0d7_KjU = p.m8658getCardHigh0d7_KjU();
                    long tiraText = ThemeKt.getTiraText();
                    long jM8654getAmber0d7_KjU = p.m8654getAmber0d7_KjU();
                    long jM8655getBackground0d7_KjU = p.m8655getBackground0d7_KjU();
                    long tiraText2 = ThemeKt.getTiraText();
                    long jM8659getCocoa0d7_KjU = p.m8659getCocoa0d7_KjU();
                    long tiraText3 = ThemeKt.getTiraText();
                    long jM8658getCardHigh0d7_KjU2 = p.m8658getCardHigh0d7_KjU();
                    long jM8666getTextDim0d7_KjU = p.m8666getTextDim0d7_KjU();
                    long jM8655getBackground0d7_KjU2 = p.m8655getBackground0d7_KjU();
                    long jM8657getCard0d7_KjU = p.m8657getCard0d7_KjU();
                    long jM8658getCardHigh0d7_KjU3 = p.m8658getCardHigh0d7_KjU();
                    long jM8658getCardHigh0d7_KjU4 = p.m8658getCardHigh0d7_KjU();
                    long jM8661getOutline0d7_KjU = p.m8661getOutline0d7_KjU();
                    long jM8663getPrimaryDim0d7_KjU = p.m8663getPrimaryDim0d7_KjU();
                    MaterialThemeKt.MaterialTheme(ColorSchemeKt.m1740darkColorSchemeCXl9yA$default(jM8662getPrimary0d7_KjU, jM8660getOnPrimary0d7_KjU, jM8664getPrimarySoft0d7_KjU, jColor, 0L, jM3967copywmQWz5c, jM8660getOnPrimary0d7_KjU2, jM8658getCardHigh0d7_KjU, tiraText, jM8654getAmber0d7_KjU, 0L, 0L, 0L, jM8655getBackground0d7_KjU, tiraText2, jM8659getCocoa0d7_KjU, tiraText3, jM8658getCardHigh0d7_KjU2, jM8666getTextDim0d7_KjU, 0L, 0L, 0L, p.m8665getRed0d7_KjU(), ColorKt.Color(4280945160L), 0L, 0L, Color.m3967copywmQWz5c(jM8663getPrimaryDim0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM8663getPrimaryDim0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM8663getPrimaryDim0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM8663getPrimaryDim0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM8663getPrimaryDim0d7_KjU) : 0.0f), p.m8661getOutline0d7_KjU(), 0L, 0L, jM8658getCardHigh0d7_KjU3, jM8658getCardHigh0d7_KjU4, jM8661getOutline0d7_KjU, jM8657getCard0d7_KjU, jM8655getBackground0d7_KjU2, 0L, 859315216, 8, null), null, null, content, $composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ThemeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.TiramisuTheme$lambda$11(content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static /* synthetic */ Modifier liquidGlass$default(Modifier modifier, Shape shape, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.1f;
        }
        return liquidGlass(modifier, shape, f);
    }

    public static final Modifier liquidGlass(Modifier $this$liquidGlass, final Shape shape, final float tintAlpha) {
        Intrinsics.checkNotNullParameter($this$liquidGlass, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return DrawModifierKt.drawBehind($this$liquidGlass, new Function1() { // from class: tir.am.ui.ThemeKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThemeKt.liquidGlass$lambda$12(shape, tintAlpha, (DrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit liquidGlass$lambda$12(Shape $shape, float $tintAlpha, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Outline outline = $shape.mo413createOutlinePq9zytI(drawBehind.mo4525getSizeNHjbRc(), drawBehind.getLayoutDirection(), drawBehind);
        Brush.Companion companion = Brush.INSTANCE;
        Float fValueOf = Float.valueOf(0.0f);
        long jM4006getWhite0d7_KjU = Color.INSTANCE.m4006getWhite0d7_KjU();
        Float fValueOf2 = Float.valueOf(0.25f);
        long jM4006getWhite0d7_KjU2 = Color.INSTANCE.m4006getWhite0d7_KjU();
        Float fValueOf3 = Float.valueOf(0.75f);
        long jM4006getWhite0d7_KjU3 = Color.INSTANCE.m4006getWhite0d7_KjU();
        Float fValueOf4 = Float.valueOf(1.0f);
        long jM4006getWhite0d7_KjU4 = Color.INSTANCE.m4006getWhite0d7_KjU();
        OutlineKt.m4225drawOutlinehn5TExg(drawBehind, outline, Brush.Companion.m3927verticalGradient8A3gB4$default(companion, new Pair[]{TuplesKt.m79to(fValueOf, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU) : 0.16f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU) : 0.0f))), TuplesKt.m79to(fValueOf2, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU2) : 0.07f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU2) : 0.0f))), TuplesKt.m79to(fValueOf3, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU3) : 0.02f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU3) : 0.0f))), TuplesKt.m79to(fValueOf4, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU4, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU4) : 0.06f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU4) : 0.0f)))}, 0.0f, 0.0f, 0, 14, (Object) null), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4527getDefaultBlendMode0nO6VwU() : 0);
        Brush.Companion companion2 = Brush.INSTANCE;
        long tiraCaramel = getTiraCaramel();
        OutlineKt.m4225drawOutlinehn5TExg(drawBehind, outline, Brush.Companion.m3927verticalGradient8A3gB4$default(companion2, new Pair[]{TuplesKt.m79to(fValueOf, Color.m3959boximpl(Color.m3967copywmQWz5c(tiraCaramel, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCaramel) : 0.6f * $tintAlpha, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCaramel) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCaramel) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCaramel) : 0.0f))), TuplesKt.m79to(Float.valueOf(0.5f), Color.m3959boximpl(Color.INSTANCE.m4004getTransparent0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4527getDefaultBlendMode0nO6VwU() : 0);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Modifier glossy$default(Modifier modifier, Shape shape, float f, float f2, float f3, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.085f;
        }
        if ((i & 4) != 0) {
            f2 = 0.16f;
        }
        if ((i & 8) != 0) {
            f3 = 0.07f;
        }
        return glossy(modifier, shape, f, f2, f3);
    }

    public static final Modifier glossy(Modifier $this$glossy, final Shape shape, final float lightAlpha, float borderAlpha, final float glowAlpha) {
        Intrinsics.checkNotNullParameter($this$glossy, "<this>");
        Intrinsics.checkNotNullParameter(shape, "shape");
        return DrawModifierKt.drawBehind($this$glossy, new Function1() { // from class: tir.am.ui.ThemeKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThemeKt.glossy$lambda$13(shape, glowAlpha, lightAlpha, (DrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit glossy$lambda$13(Shape $shape, float $glowAlpha, float $lightAlpha, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        Outline outline = $shape.mo413createOutlinePq9zytI(drawBehind.mo4525getSizeNHjbRc(), drawBehind.getLayoutDirection(), drawBehind);
        Brush.Companion companion = Brush.INSTANCE;
        Float fValueOf = Float.valueOf(0.0f);
        long tiraCaramel = getTiraCaramel();
        OutlineKt.m4225drawOutlinehn5TExg(drawBehind, outline, Brush.Companion.m3927verticalGradient8A3gB4$default(companion, new Pair[]{TuplesKt.m79to(fValueOf, Color.m3959boximpl(Color.m3967copywmQWz5c(tiraCaramel, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCaramel) : $glowAlpha, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCaramel) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCaramel) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCaramel) : 0.0f))), TuplesKt.m79to(Float.valueOf(0.35f), Color.m3959boximpl(Color.INSTANCE.m4004getTransparent0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4527getDefaultBlendMode0nO6VwU() : 0);
        Brush.Companion companion2 = Brush.INSTANCE;
        long jM4006getWhite0d7_KjU = Color.INSTANCE.m4006getWhite0d7_KjU();
        Float fValueOf2 = Float.valueOf(0.45f);
        long jM4006getWhite0d7_KjU2 = Color.INSTANCE.m4006getWhite0d7_KjU();
        OutlineKt.m4225drawOutlinehn5TExg(drawBehind, outline, Brush.Companion.m3927verticalGradient8A3gB4$default(companion2, new Pair[]{TuplesKt.m79to(fValueOf, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU) : $lightAlpha, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU) : 0.0f))), TuplesKt.m79to(fValueOf2, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU2) : $lightAlpha * 0.25f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU2) : 0.0f))), TuplesKt.m79to(Float.valueOf(0.6f), Color.m3959boximpl(Color.INSTANCE.m4004getTransparent0d7_KjU()))}, 0.0f, 0.0f, 0, 14, (Object) null), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4527getDefaultBlendMode0nO6VwU() : 0);
        Brush.Companion companion3 = Brush.INSTANCE;
        long jM4006getWhite0d7_KjU3 = Color.INSTANCE.m4006getWhite0d7_KjU();
        OutlineKt.m4225drawOutlinehn5TExg(drawBehind, outline, companion3.m3931linearGradientmHitzGk((Pair<Float, Color>[]) new Pair[]{TuplesKt.m79to(fValueOf, Color.m3959boximpl(Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU3) : $lightAlpha * 0.9f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU3) : 0.0f))), TuplesKt.m79to(Float.valueOf(0.25f), Color.m3959boximpl(Color.INSTANCE.m4004getTransparent0d7_KjU()))}, (8 & 2) != 0 ? Offset.INSTANCE.m3744getZeroF1C5BW0() : Offset.INSTANCE.m3744getZeroF1C5BW0(), (8 & 4) != 0 ? Offset.INSTANCE.m3742getInfiniteF1C5BW0() : OffsetKt.Offset(Size.m3797getWidthimpl(drawBehind.mo4525getSizeNHjbRc()) * 0.7f, Size.m3794getHeightimpl(drawBehind.mo4525getSizeNHjbRc()) * 0.5f), (8 & 8) != 0 ? TileMode.Companion.m4342getClamp3opZhB0() : 0), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.INSTANCE : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m4527getDefaultBlendMode0nO6VwU() : 0);
        return Unit.INSTANCE;
    }
}
