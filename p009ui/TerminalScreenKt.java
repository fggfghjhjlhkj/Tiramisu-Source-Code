package tir.p008am.p009ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.font.GenericFontFamily;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\u001a\u0017\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a#\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0003¢\u0006\u0002\u0010\u0013\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, m72d2 = {"TermBg", "Landroidx/compose/ui/graphics/Color;", "J", "TermPanel", "TermFg", "TermDim", "TermPrompt", "TermOk", "TermErr", "TerminalScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "QuickKey", "label", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "input", "histIdx", ""}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class TerminalScreenKt {
    private static final long TermBg = ColorKt.Color(4278914320L);
    private static final long TermPanel = ColorKt.Color(4279375131L);
    private static final long TermFg = ThemeKt.getTiraText();
    private static final long TermDim = ThemeKt.getTiraTextDim();
    private static final long TermPrompt = ColorKt.Color(4293436747L);
    private static final long TermOk = ColorKt.Color(4286558346L);
    private static final long TermErr = ColorKt.Color(4292897882L);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickKey$lambda$15(String str, Function0 function0, int i, Composer composer, int i2) {
        QuickKey(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$14(Modifier modifier, int i, int i2, Composer composer, int i3) {
        TerminalScreen(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TerminalScreen(Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        TerminalScreenKt$TerminalScreen$1$1 value$iv5;
        TerminalScreenKt$TerminalScreen$2$1 value$iv6;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Object value$iv7;
        Composer $composer2 = $composer.startRestartGroup(-1020756236);
        ComposerKt.sourceInformation($composer2, "C(TerminalScreen)119@4178L21,120@4217L31,121@4268L31,122@4318L34,123@4369L55,125@4451L130,125@4430L151,131@4623L54,131@4586L91,135@4683L4864:TerminalScreen.kt#n1u41n");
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
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1020756236, $dirty, -1, "tir.am.ui.TerminalScreen (TerminalScreen.kt:118)");
            }
            final ScrollState listState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            $composer2.startReplaceGroup(1914887984);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState input$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1914889616);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(-1, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState histIdx$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1914891219);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState started = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1914892872);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            FocusRequester focus = (FocusRequester) value$iv4;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1914895571);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new TerminalScreenKt$TerminalScreen$1$1(started, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv5, $composer2, 6);
            Integer numValueOf = Integer.valueOf(RootShell.INSTANCE.getLines().size());
            $composer2.startReplaceGroup(1914900999);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(listState);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new TerminalScreenKt$TerminalScreen$2$1(listState, null);
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6, $composer2, 0);
            Modifier modifier$iv = PaddingKt.m814paddingqDBjuR0$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), C1670Dp.m6428constructorimpl(26), 0.0f, C1670Dp.m6428constructorimpl(26), C1670Dp.m6428constructorimpl(14), 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i4 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$TerminalScreen_u24lambda_u2413 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1362935695, "C141@4833L2480,207@7626L11,209@7706L1835,201@7327L2214:TerminalScreen.kt#n1u41n");
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(PaddingKt.m814paddingqDBjuR0$default(ColumnScope.weight$default($this$TerminalScreen_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, C1670Dp.m6428constructorimpl(4), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor2;
                $composer2.createNode(function1);
            } else {
                function1 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer2);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            int i6 = ((0 >> 6) & 112) | 6;
            BoxScope $this$TerminalScreen_u24lambda_u2413_u24lambda_u2412 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1978825495, "C152@5278L11,155@5421L1266,147@5016L1671,196@7183L27,186@6704L595:TerminalScreen.kt#n1u41n");
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(12));
            long tiraCocoa = ThemeKt.getTiraCocoa();
            long jM3967copywmQWz5c = Color.m3967copywmQWz5c(tiraCocoa, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCocoa) : 0.92f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCocoa) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCocoa) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCocoa) : 0.0f);
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            SurfaceKt.m2352SurfaceT9BRK9s(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1093RoundedCornerShape0680j_4, jM3967copywmQWz5c, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1938401867, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.TerminalScreenKt$TerminalScreen$3$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    String str;
                    ComposerKt.sourceInformation($composer3, "C156@5439L1230:TerminalScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1938401867, $changed2, -1, "tir.am.ui.TerminalScreen.<anonymous>.<anonymous>.<anonymous> (TerminalScreen.kt:156)");
                        }
                        Modifier modifier$iv3 = PaddingKt.m810padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), listState, false, null, false, 14, null), C1670Dp.m6428constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int $changed3 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 987943798, "C:TerminalScreen.kt#n1u41n");
                        $composer3.startReplaceGroup(-1769246759);
                        ComposerKt.sourceInformation($composer3, "163@5716L317");
                        if (RootShell.INSTANCE.getLines().isEmpty()) {
                            TextKt.m2502Text4IGK_g("type a command, it runs as uid 0 over adb", (Modifier) null, Color.INSTANCE.m4006getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 6, 129970);
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-1769233236);
                        ComposerKt.sourceInformation($composer3, "*172@6140L489");
                        Iterator<Pair<Integer, String>> it = RootShell.INSTANCE.getLines().iterator();
                        while (it.hasNext()) {
                            Pair<Integer, String> next = it.next();
                            int kind = next.component1().intValue();
                            Iterator<Pair<Integer, String>> it2 = it;
                            String text = next.component2();
                            switch (kind) {
                                case 0:
                                    str = "❯ " + text;
                                    break;
                                case 1:
                                default:
                                    str = text;
                                    break;
                                case 2:
                                    str = "! " + text;
                                    break;
                            }
                            TextKt.m2502Text4IGK_g(str, (Modifier) null, kind == 2 ? ThemeKt.getTiraRed() : Color.INSTANCE.m4006getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(21), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 6, 129970);
                            it = it2;
                            $changed3 = $changed3;
                            compositeKeyHash$iv$iv3 = compositeKeyHash$iv$iv3;
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 12582918, 56);
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            long sp = TextUnitKt.getSp(12);
            long tiraTextDim = ThemeKt.getTiraTextDim();
            Modifier modifierClip = ClipKt.clip(PaddingKt.m814paddingqDBjuR0$default($this$TerminalScreen_u24lambda_u2413_u24lambda_u2412.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, C1670Dp.m6428constructorimpl(5), C1670Dp.m6428constructorimpl(4), 0.0f, 9, null), RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(8)));
            long tiraCocoa2 = ThemeKt.getTiraCocoa();
            Modifier modifierM365backgroundbw27NRU$default = BackgroundKt.m365backgroundbw27NRU$default(modifierClip, Color.m3967copywmQWz5c(tiraCocoa2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCocoa2) : 0.9f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCocoa2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCocoa2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCocoa2) : 0.0f), null, 2, null);
            $composer2.startReplaceGroup(-1587786646);
            ComposerKt.sourceInformation($composer2, "CC(remember):TerminalScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = new Function0() { // from class: tir.am.ui.TerminalScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TerminalScreenKt.TerminalScreen$lambda$13$lambda$12$lambda$11$lambda$10();
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            $composer2.endReplaceGroup();
            TextKt.m2502Text4IGK_g("clear", PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierM365backgroundbw27NRU$default, false, null, null, (Function0) value$iv7, 7, null), C1670Dp.m6428constructorimpl(10), C1670Dp.m6428constructorimpl(3)), tiraTextDim, sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3078, 0, 130992);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM814paddingqDBjuR0$default = PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, C1670Dp.m6428constructorimpl(6), 0.0f, 0.0f, 13, null);
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(12));
            long tiraCocoa3 = ThemeKt.getTiraCocoa();
            long jM3967copywmQWz5c2 = Color.m3967copywmQWz5c(tiraCocoa3, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCocoa3) : 0.92f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCocoa3) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCocoa3) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCocoa3) : 0.0f);
            float fM6428constructorimpl2 = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            SurfaceKt.m2352SurfaceT9BRK9s(modifierM814paddingqDBjuR0$default, roundedCornerShapeM1093RoundedCornerShape0680j_5, jM3967copywmQWz5c2, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl2, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU2) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(-319193979, true, new TerminalScreenKt$TerminalScreen$3$2(focus, input$delegate, histIdx$delegate), $composer2, 54), $composer2, 12582918, 56);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.TerminalScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.TerminalScreen$lambda$14(modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TerminalScreen$lambda$1(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final int TerminalScreen$lambda$4(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TerminalScreen$lambda$5(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TerminalScreen$lambda$13$lambda$12$lambda$11$lambda$10() {
        RootShell.INSTANCE.getLines().clear();
        return Unit.INSTANCE;
    }

    private static final void QuickKey(final String label, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1708450320);
        ComposerKt.sourceInformation($composer3, "C(QuickKey)259@9753L11,262@9894L11,255@9626L427:TerminalScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1708450320, $dirty2, -1, "tir.am.ui.QuickKey (TerminalScreen.kt:254)");
            }
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            long sp = TextUnitKt.getSp(12);
            long jM1714getOnSurfaceVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(10)));
            long jM1727getSurfaceContainerHigh0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh();
            $composer2 = $composer3;
            TextKt.m2502Text4IGK_g(label, PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(BackgroundKt.m365backgroundbw27NRU$default(modifierClip, Color.m3967copywmQWz5c(jM1727getSurfaceContainerHigh0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1727getSurfaceContainerHigh0d7_KjU) : 0.8f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1727getSurfaceContainerHigh0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1727getSurfaceContainerHigh0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1727getSurfaceContainerHigh0d7_KjU) : 0.0f), null, 2, null), false, null, null, function0, 7, null), C1670Dp.m6428constructorimpl(14), C1670Dp.m6428constructorimpl(7)), jM1714getOnSurfaceVariant0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 3072, 0, 130992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.TerminalScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TerminalScreenKt.QuickKey$lambda$15(label, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
