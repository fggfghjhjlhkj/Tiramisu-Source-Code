package tir.p008am;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CodeKt;
import androidx.compose.material.icons.rounded.SecurityKt;
import androidx.compose.material.icons.rounded.SettingsKt;
import androidx.compose.material.icons.rounded.TerminalKt;
import androidx.compose.material.icons.rounded.TuneKt;
import androidx.compose.material.icons.rounded.WifiKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.draw.ScaleKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.graphics.vector.ImageVector;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import tir.p008am.p009ui.ComponentsKt;
import tir.p008am.p009ui.Dest;
import tir.p008am.p009ui.ThemeKt;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001aO\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0018\u001aK\u0010\u0019\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002²\u0006\n\u0010%\u001a\u00020\u000bX\u008a\u008e\u0002"}, m72d2 = {"BottomBar", "", "dest", "Ltir/am/ui/Dest;", "onSelect", "Lkotlin/Function1;", "(Ltir/am/ui/Dest;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "NavIcon", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "selected", "", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ContentHeader", "runner", "Ltir/am/root/Runner;", "showBack", "onBack", "onStatusTap", "onOpenSettings", "(Ltir/am/ui/Dest;Ltir/am/root/Runner;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "QuickJumpDialog", "onNavigate", "onOpenManager", "onOpenTerminal", "onDismiss", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "bg", "Landroidx/compose/ui/graphics/Color;", "tint", "scale", "", "query"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class IsuKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomBar$lambda$1(Dest dest, Function1 function1, int i, Composer composer, int i2) {
        BottomBar(dest, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentHeader$lambda$8(Dest dest, Runner runner, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        ContentHeader(dest, runner, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavIcon$lambda$6(ImageVector imageVector, String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        NavIcon(imageVector, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickJumpDialog$lambda$14(Function1 function1, Function0 function0, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        QuickJumpDialog(function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomBar(final Dest dest, final Function1<? super Dest, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(231110411);
        ComposerKt.sourceInformation($composer2, "C(BottomBar)368@16099L1132:isu.kt#eg3owz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(dest) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(231110411, $dirty, -1, "tir.am.BottomBar (isu.kt:367)");
            }
            Modifier modifier$iv = PaddingKt.m814paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1670Dp.m6428constructorimpl(2), 0.0f, C1670Dp.m6428constructorimpl(10), 5, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2062981517, "C377@16384L841,374@16271L954:isu.kt#eg3owz");
            RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            long tiraCard = ThemeKt.getTiraCard();
            SurfaceKt.m2352SurfaceT9BRK9s(null, RoundedCornerShape, Color.m3967copywmQWz5c(tiraCard, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCard) : 0.45f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCard) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCard) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCard) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1965278218, true, new IsuKt$BottomBar$1$1(dest, function1), $composer2, 54), $composer2, 12582912, 121);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.IsuKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IsuKt.BottomBar$lambda$1(dest, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NavIcon(final ImageVector icon, final String label, final boolean selected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long jM3967copywmQWz5c;
        Composer $composer2 = $composer.startRestartGroup(126502095);
        ComposerKt.sourceInformation($composer2, "C(NavIcon)P(!2,3)408@17376L262,414@17655L240,420@17913L197,425@18115L388:isu.kt#eg3owz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(126502095, $dirty, -1, "tir.am.NavIcon (isu.kt:407)");
            }
            $composer2.startReplaceGroup(601144671);
            ComposerKt.sourceInformation($composer2, "409@17447L11");
            long jM1720getPrimaryContainer0d7_KjU = selected ? MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimaryContainer() : Color.INSTANCE.m4004getTransparent0d7_KjU();
            $composer2.endReplaceGroup();
            State<Color> stateM243animateColorAsStateeuL9pac = SingleValueAnimationKt.m243animateColorAsStateeuL9pac(jM1720getPrimaryContainer0d7_KjU, AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null), "navBg", null, $composer2, 432, 8);
            $composer2.startReplaceGroup(601153575);
            ComposerKt.sourceInformation($composer2, "415@17726L11");
            if (selected) {
                jM3967copywmQWz5c = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            } else {
                long jM4006getWhite0d7_KjU = Color.INSTANCE.m4006getWhite0d7_KjU();
                jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM4006getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM4006getWhite0d7_KjU) : 0.82f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM4006getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM4006getWhite0d7_KjU) : 0.0f);
            }
            $composer2.endReplaceGroup();
            State<Color> stateM243animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m243animateColorAsStateeuL9pac(jM3967copywmQWz5c, AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5, null), "navTint", null, $composer2, 432, 8);
            State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(selected ? 1.0f : 0.9f, AnimationSpecKt.spring$default(0.55f, 400.0f, null, 4, null), 0.0f, "navScale", null, $composer2, 3120, 20);
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier modifierM398clickableXHw0xAI$default = ClickableKt.m398clickableXHw0xAI$default(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(ScaleKt.scale(SizeKt.m855size3ABfNKs(PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(2), 0.0f, 2, null), C1670Dp.m6428constructorimpl(38)), NavIcon$lambda$4(stateAnimateFloatAsState)), RoundedCornerShapeKt.RoundedCornerShape(50)), NavIcon$lambda$2(stateM243animateColorAsStateeuL9pac), null, 2, null), false, null, null, function0, 7, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifierM398clickableXHw0xAI$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2131895099, "C435@18413L84:isu.kt#eg3owz");
            IconKt.m1959Iconww6aTOc(icon, label, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(18)), NavIcon$lambda$3(stateM243animateColorAsStateeuL9pac2), $composer2, ($dirty & 14) | 384 | ($dirty & 112), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean propagateMinConstraints$iv = ComposerKt.isTraceInProgress();
            if (propagateMinConstraints$iv) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.IsuKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IsuKt.NavIcon$lambda$6(icon, label, selected, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long NavIcon$lambda$2(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3979unboximpl();
    }

    private static final long NavIcon$lambda$3(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3979unboximpl();
    }

    private static final float NavIcon$lambda$4(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ContentHeader(final Dest dest, final Runner runner, final boolean showBack, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer $composer, final int $changed) {
        String str;
        String str2;
        Composer $composer2 = $composer.startRestartGroup(-2089064424);
        ComposerKt.sourceInformation($composer2, "C(ContentHeader)P(!1,4,5!1,3)448@18698L1885:isu.kt#eg3owz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(dest) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(runner) : $composer2.changedInstance(runner) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(showBack) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.f183xf2722a21) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2089064424, $dirty2, -1, "tir.am.ContentHeader (isu.kt:447)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(9));
            Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifierM811paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i2 = ((438 >> 6) & 112) | 6;
            RowScope $this$ContentHeader_u24lambda_u247 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -394847660, "C466@19326L10,464@19228L209,490@20243L27,491@20279L298:isu.kt#eg3owz");
            $composer2.startReplaceGroup(402903617);
            ComposerKt.sourceInformation($composer2, "456@18978L231");
            if (showBack) {
                str = null;
                IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$IsuKt.INSTANCE.m8505getLambda1$app_debug(), $composer2, (($dirty2 >> 9) & 14) | ProfileVerifier.CompilationStatus.f183xf2722a21, 30);
            } else {
                str = null;
            }
            $composer2.endReplaceGroup();
            String lowerCase = dest.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            TextKt.m2502Text4IGK_g("tiramisu - " + lowerCase, (Modifier) null, ThemeKt.getTiraCaramel(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), $composer2, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65498);
            if (runner.getRooted()) {
                str2 = "rooted";
            } else {
                str2 = runner.getPhase() == Runner.Phase.RUNNING ? "rooting" : str;
            }
            final String statusLabel = str2;
            $composer2.startReplaceGroup(402925216);
            ComposerKt.sourceInformation($composer2, "478@19737L11,480@19855L369,476@19653L571");
            if (statusLabel != null) {
                SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(Modifier.INSTANCE, false, null, null, function1, 7, null), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(162991721, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.IsuKt$ContentHeader$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C483@19961L10,481@19873L337:isu.kt#eg3owz");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(162991721, $changed2, -1, "tir.am.ContentHeader.<anonymous>.<anonymous> (isu.kt:481)");
                        }
                        TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                        $composer3.startReplaceGroup(502565457);
                        ComposerKt.sourceInformation($composer3, "485@20078L11");
                        long okGreen = runner.getRooted() ? ComponentsKt.getOkGreen() : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer3.endReplaceGroup();
                        TextKt.m2502Text4IGK_g(statusLabel, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(3)), okGreen, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer3, 48, 0, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, 12582912, MenuKt.InTransitionDuration);
            }
            $composer2.endReplaceGroup();
            SpacerKt.Spacer(RowScope.weight$default($this$ContentHeader_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 0);
            IconButtonKt.IconButton(function2, PaddingKt.m814paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, C1670Dp.m6428constructorimpl(0), 0.0f, 0.0f, 13, null), false, null, null, ComposableSingletons$IsuKt.INSTANCE.m8506getLambda2$app_debug(), $composer2, (($dirty2 >> 15) & 14) | 196656, 28);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.IsuKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IsuKt.ContentHeader$lambda$8(dest, runner, showBack, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuickJumpDialog(final Function1<? super Dest, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        List filtered;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1751987912);
        ComposerKt.sourceInformation($composer3, "C(QuickJumpDialog)P(1,2,3)509@20771L31,510@20819L638,586@24622L73,528@21769L2827,525@21663L3039:isu.kt#eg3owz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1751987912, $dirty2, -1, "tir.am.QuickJumpDialog (isu.kt:508)");
            }
            $composer3.startReplaceGroup(287622129);
            ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState query$delegate = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(287624272);
            ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to(new Triple("root", "runtime root flow", SecurityKt.getSecurity(Icons.Rounded.INSTANCE)), 0), TuplesKt.m79to(new Triple("scripts", "frida script injection", CodeKt.getCode(Icons.Rounded.INSTANCE)), 1), TuplesKt.m79to(new Triple("tweaks", "system, home, input & network tweaks", TuneKt.getTune(Icons.Rounded.INSTANCE)), 2), TuplesKt.m79to(new Triple("settings", "boot guards & behavior", SettingsKt.getSettings(Icons.Rounded.INSTANCE)), 3), TuplesKt.m79to(new Triple("sukisu nova", "open the manager app", SecurityKt.getSecurity(Icons.Rounded.INSTANCE)), 4), TuplesKt.m79to(new Triple("terminal", "open a root shell", TerminalKt.getTerminal(Icons.Rounded.INSTANCE)), 5), TuplesKt.m79to(new Triple("adb", "pair and connect the headset", WifiKt.getWifi(Icons.Rounded.INSTANCE)), 6)});
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            List items = (List) value$iv2;
            $composer3.endReplaceGroup();
            if (StringsKt.isBlank(QuickJumpDialog$lambda$10(query$delegate))) {
                filtered = items;
            } else {
                List $this$filter$iv = items;
                int $i$f$filter = 0;
                Collection destination$iv$iv = new ArrayList();
                Iterable $this$filterTo$iv$iv = $this$filter$iv;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    Triple meta = (Triple) ((Pair) element$iv$iv).component1();
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    int $i$f$filter2 = $i$f$filter;
                    Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                    if (StringsKt.contains((CharSequence) meta.getFirst(), (CharSequence) QuickJumpDialog$lambda$10(query$delegate), true) || StringsKt.contains((CharSequence) meta.getSecond(), (CharSequence) QuickJumpDialog$lambda$10(query$delegate), true)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
                    $i$f$filter = $i$f$filter2;
                }
                filtered = (List) destination$iv$iv;
            }
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0(function3, ComposableLambdaKt.rememberComposableLambda(951487472, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.IsuKt.QuickJumpDialog.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C587@24636L49:isu.kt#eg3owz");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(951487472, $changed2, -1, "tir.am.QuickJumpDialog.<anonymous> (isu.kt:587)");
                    }
                    ButtonKt.TextButton(function3, null, false, null, null, null, null, null, null, ComposableSingletons$IsuKt.INSTANCE.m8507getLambda3$app_debug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, null, null, ComposableSingletons$IsuKt.INSTANCE.m8508getLambda4$app_debug(), ComposableLambdaKt.rememberComposableLambda(1540767115, true, new C23092(query$delegate, filtered, function3, function1, function0, function2), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 9) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.IsuKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IsuKt.QuickJumpDialog$lambda$14(function1, function0, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String QuickJumpDialog$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void QuickJumpDialog$lambda$11(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: tir.am.IsuKt$QuickJumpDialog$2 */
    /* JADX INFO: compiled from: isu.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23092 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<Pair<Triple<String, String, ImageVector>, Integer>> $filtered;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ Function1<Dest, Unit> $onNavigate;
        final /* synthetic */ Function0<Unit> $onOpenManager;
        final /* synthetic */ Function0<Unit> $onOpenTerminal;
        final /* synthetic */ MutableState<String> $query$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C23092(MutableState<String> mutableState, List<Pair<Triple<String, String, ImageVector>, Integer>> list, Function0<Unit> function0, Function1<? super Dest, Unit> function1, Function0<Unit> function2, Function0<Unit> function3) {
            this.$query$delegate = mutableState;
            this.$filtered = list;
            this.$onDismiss = function0;
            this.$onNavigate = function1;
            this.$onOpenManager = function2;
            this.$onOpenTerminal = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:28:0x018a  */
        /* JADX WARN: Code duplicated, block: B:29:0x0198  */
        /* JADX WARN: Code duplicated, block: B:32:0x0275  */
        /* JADX WARN: Code duplicated, block: B:35:0x0281  */
        /* JADX WARN: Code duplicated, block: B:36:0x0287  */
        /* JADX WARN: Code duplicated, block: B:39:0x02ba  */
        /* JADX WARN: Code duplicated, block: B:42:0x02cd  */
        /* JADX WARN: Code duplicated, block: B:43:0x02d0  */
        /* JADX WARN: Code duplicated, block: B:48:0x0334  */
        /* JADX WARN: Code duplicated, block: B:50:0x0394  */
        /* JADX WARN: Code duplicated, block: B:54:0x03be  */
        /* JADX WARN: Code duplicated, block: B:57:0x0487  */
        /* JADX WARN: Code duplicated, block: B:60:0x0493  */
        /* JADX WARN: Code duplicated, block: B:61:0x0499  */
        /* JADX WARN: Code duplicated, block: B:64:0x04cc  */
        /* JADX WARN: Code duplicated, block: B:68:0x04e2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:72:0x05e3  */
        /* JADX WARN: Code duplicated, block: B:75:0x05ef  */
        /* JADX WARN: Code duplicated, block: B:76:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:79:0x0628  */
        /* JADX WARN: Code duplicated, block: B:83:0x063e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:88:0x07ae  */
        /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            CompositionLocalMap localMap$iv$iv;
            MeasurePolicy measurePolicy$iv;
            String str;
            String str2;
            Object it$iv;
            Object value$iv;
            int $changed$iv;
            MeasurePolicy measurePolicy$iv2;
            int compositeKeyHash$iv$iv;
            Object obj;
            Modifier materialized$iv$iv;
            Function0<ComposeUiNode> constructor;
            Alignment.Horizontal horizontalAlignment$iv;
            Function0<ComposeUiNode> function1;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            String str3;
            MeasurePolicy measurePolicy$iv3;
            int $changed$iv2;
            Composer $composer$iv;
            Iterable $this$forEach$iv;
            final int action;
            boolean invalid$iv;
            Object value$iv2;
            int i;
            int compositeKeyHash$iv$iv2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function2;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            int compositeKeyHash$iv$iv3;
            Function0<ComposeUiNode> constructor3;
            Function0<ComposeUiNode> function3;
            Composer $this$Layout_u24lambda_u240$iv$iv3;
            ComposerKt.sourceInformation($composer, "C529@21783L2803:isu.kt#eg3owz");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1540767115, $changed, -1, "tir.am.QuickJumpDialog.<anonymous> (isu.kt:529)");
                }
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                final MutableState<String> mutableState = this.$query$delegate;
                Iterable iterable = this.$filtered;
                final Function0<Unit> function4 = this.$onDismiss;
                final Function1<Dest, Unit> function5 = this.$onNavigate;
                final Function0<Unit> function6 = this.$onOpenManager;
                final Function0<Unit> function7 = this.$onOpenTerminal;
                String str4 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, Alignment.INSTANCE.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor4;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    localMap$iv$iv = localMap$iv$iv2;
                    measurePolicy$iv = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    str = "C88@4444L9:Column.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i3 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 787258233, "C532@21948L14,530@21858L290,540@22301L21,537@22165L2407:isu.kt#eg3owz");
                    String strQuickJumpDialog$lambda$10 = IsuKt.QuickJumpDialog$lambda$10(mutableState);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(-805888386);
                    str2 = "CC(remember):isu.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function1() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return IsuKt.C23092.invoke$lambda$8$lambda$1$lambda$0(mutableState, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strQuickJumpDialog$lambda$10, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$IsuKt.INSTANCE.m8509getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 12583344, 12582912, 0, 8257400);
                    Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.m843heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1670Dp.m6428constructorimpl(320), 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                    $changed$iv = 48;
                    ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    obj = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    horizontalAlignment$iv = horizontalAlignment$iv2;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
                    str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        measurePolicy$iv3 = measurePolicy$iv2;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        $changed$iv2 = ($changed$iv$iv$iv2 >> 6) & 14;
                        $composer$iv = $composer;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -429263571, "C:isu.kt#eg3owz");
                        $composer$iv.startReplaceGroup(-2092056915);
                        ComposerKt.sourceInformation($composer$iv, "*547@22640L639,544@22496L2036");
                        $this$forEach$iv = iterable;
                        for (Object element$iv : $this$forEach$iv) {
                            Pair pair = (Pair) element$iv;
                            Triple meta = (Triple) pair.component1();
                            action = ((Number) pair.component2()).intValue();
                            int $changed$iv3 = $changed$iv2;
                            int $changed$iv4 = $changed$iv;
                            Iterable $this$forEach$iv2 = $this$forEach$iv;
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer$iv.startReplaceGroup(124396781);
                            ComposerKt.sourceInformation($composer$iv, str2);
                            invalid$iv = $composer$iv.changed(function4) | $composer$iv.changed(action) | $composer$iv.changed(function5) | $composer$iv.changed(function6) | $composer$iv.changed(function7);
                            value$iv2 = $composer$iv.rememberedValue();
                            if (!invalid$iv || value$iv2 == Composer.INSTANCE.getEmpty()) {
                                i = -1323940314;
                                value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv2);
                            } else {
                                i = -1323940314;
                            }
                            $composer$iv.endReplaceGroup();
                            Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) value$iv2, 7, null), C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(10));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerVertically, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv3 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, i, obj);
                            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                            CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifierM811paddingVpY3zN4);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            String str5 = str3;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str5);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                function2 = constructor2;
                                $composer$iv.createNode(function2);
                            } else {
                                function2 = constructor2;
                                $composer$iv.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer$iv);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                            }
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                            int i6 = ((432 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u245 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -458077488, "C566@23734L11,563@23572L277,569@23878L628:isu.kt#eg3owz");
                            IconKt.m1959Iconww6aTOc((ImageVector) meta.getThird(), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary(), $composer$iv, 432, 0);
                            Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                            String str6 = str4;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -483455358, str6);
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, Alignment.INSTANCE.getStart(), $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv4 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, obj);
                            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                            CompositionLocalMap localMap$iv$iv5 = $composer$iv.getCurrentCompositionLocalMap();
                            Object obj2 = obj;
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str5);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                function3 = constructor3;
                                $composer$iv.createNode(function3);
                            } else {
                                function3 = constructor3;
                                $composer$iv.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer$iv);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                            }
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, str);
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i8 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1491017546, "C572@24063L10,570@23951L236,577@24333L10,578@24413L11,575@24220L256:isu.kt#eg3owz");
                            TextKt.m2502Text4IGK_g((String) meta.getFirst(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                            TextKt.m2502Text4IGK_g((String) meta.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            horizontalAlignment$iv = horizontalAlignment$iv;
                            measurePolicy$iv3 = measurePolicy$iv3;
                            materialized$iv$iv = materialized$iv$iv;
                            $composer$iv = $composer$iv;
                            $changed$iv2 = $changed$iv3;
                            $changed$iv = $changed$iv4;
                            $this$forEach$iv = $this$forEach$iv2;
                            str2 = str2;
                            str4 = str6;
                            obj = obj2;
                            str3 = str5;
                            str = str;
                            measurePolicy$iv = measurePolicy$iv;
                            localMap$iv$iv = localMap$iv$iv;
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    measurePolicy$iv3 = measurePolicy$iv2;
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv2 = ($changed$iv$iv$iv2 >> 6) & 14;
                    $composer$iv = $composer;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -429263571, "C:isu.kt#eg3owz");
                    $composer$iv.startReplaceGroup(-2092056915);
                    ComposerKt.sourceInformation($composer$iv, "*547@22640L639,544@22496L2036");
                    $this$forEach$iv = iterable;
                    while (r54.hasNext()) {
                        Pair pair2 = (Pair) element$iv;
                        Triple meta2 = (Triple) pair2.component1();
                        action = ((Number) pair2.component2()).intValue();
                        int $changed$iv5 = $changed$iv2;
                        int $changed$iv6 = $changed$iv;
                        Iterable $this$forEach$iv3 = $this$forEach$iv;
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer$iv.startReplaceGroup(124396781);
                        ComposerKt.sourceInformation($composer$iv, str2);
                        invalid$iv = $composer$iv.changed(function4) | $composer$iv.changed(action) | $composer$iv.changed(function5) | $composer$iv.changed(function6) | $composer$iv.changed(function7);
                        value$iv2 = $composer$iv.rememberedValue();
                        if (invalid$iv) {
                            i = -1323940314;
                            value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv2);
                        } else {
                            i = -1323940314;
                            value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv2);
                        }
                        $composer$iv.endReplaceGroup();
                        Modifier modifierM811paddingVpY3zN5 = PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default3, false, null, null, (Function0) value$iv2, 7, null), C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(10));
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_5 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_5, centerVertically2, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv5 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, i, obj);
                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                        CompositionLocalMap localMap$iv$iv6 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifierM811paddingVpY3zN5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        String str7 = str3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str7);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function2 = constructor2;
                            $composer$iv.createNode(function2);
                        } else {
                            function2 = constructor2;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer$iv);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i10 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i11 = ((432 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -458077488, "C566@23734L11,563@23572L277,569@23878L628:isu.kt#eg3owz");
                        IconKt.m1959Iconww6aTOc((ImageVector) meta2.getThird(), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary(), $composer$iv, 432, 0);
                        Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                        String str8 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -483455358, str8);
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, Alignment.INSTANCE.getStart(), $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, obj);
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                        CompositionLocalMap localMap$iv$iv7 = $composer$iv.getCurrentCompositionLocalMap();
                        Object obj3 = obj;
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str7);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function3 = constructor3;
                            $composer$iv.createNode(function3);
                        } else {
                            function3 = constructor3;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer$iv);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, str);
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        int i13 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1491017546, "C572@24063L10,570@23951L236,577@24333L10,578@24413L11,575@24220L256:isu.kt#eg3owz");
                        TextKt.m2502Text4IGK_g((String) meta2.getFirst(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        TextKt.m2502Text4IGK_g((String) meta2.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        materialized$iv$iv = materialized$iv$iv;
                        $composer$iv = $composer$iv;
                        $changed$iv2 = $changed$iv5;
                        $changed$iv = $changed$iv6;
                        $this$forEach$iv = $this$forEach$iv3;
                        str2 = str2;
                        str4 = str8;
                        obj = obj3;
                        str3 = str7;
                        str = str;
                        measurePolicy$iv = measurePolicy$iv;
                        localMap$iv$iv = localMap$iv$iv;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = ($changed$iv$iv$iv >> 6) & 14;
                str = "C88@4444L9:Column.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i15 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 787258233, "C532@21948L14,530@21858L290,540@22301L21,537@22165L2407:isu.kt#eg3owz");
                String strQuickJumpDialog$lambda$11 = IsuKt.QuickJumpDialog$lambda$10(mutableState);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(-805888386);
                str2 = "CC(remember):isu.kt#9igjgp";
                ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return IsuKt.C23092.invoke$lambda$8$lambda$1$lambda$0(mutableState, (String) obj4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strQuickJumpDialog$lambda$11, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default4, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$IsuKt.INSTANCE.m8509getLambda5$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 12583344, 12582912, 0, 8257400);
                Modifier modifier$iv5 = ScrollKt.verticalScroll$default(SizeKt.m843heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, C1670Dp.m6428constructorimpl(320), 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                $changed$iv = 48;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv3, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv7 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                obj = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                horizontalAlignment$iv = horizontalAlignment$iv3;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
                str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    $changed$iv2 = ($changed$iv$iv$iv7 >> 6) & 14;
                    $composer$iv = $composer;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -429263571, "C:isu.kt#eg3owz");
                    $composer$iv.startReplaceGroup(-2092056915);
                    ComposerKt.sourceInformation($composer$iv, "*547@22640L639,544@22496L2036");
                    $this$forEach$iv = iterable;
                    while (r54.hasNext()) {
                        Pair pair3 = (Pair) element$iv;
                        Triple meta3 = (Triple) pair3.component1();
                        action = ((Number) pair3.component2()).intValue();
                        int $changed$iv7 = $changed$iv2;
                        int $changed$iv8 = $changed$iv;
                        Iterable $this$forEach$iv4 = $this$forEach$iv;
                        Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer$iv.startReplaceGroup(124396781);
                        ComposerKt.sourceInformation($composer$iv, str2);
                        invalid$iv = $composer$iv.changed(function4) | $composer$iv.changed(action) | $composer$iv.changed(function5) | $composer$iv.changed(function6) | $composer$iv.changed(function7);
                        value$iv2 = $composer$iv.rememberedValue();
                        if (invalid$iv) {
                            i = -1323940314;
                            value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv2);
                        } else {
                            i = -1323940314;
                            value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv2);
                        }
                        $composer$iv.endReplaceGroup();
                        Modifier modifierM811paddingVpY3zN6 = PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default5, false, null, null, (Function0) value$iv2, 7, null), C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(10));
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_6 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_6, centerVertically3, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv8 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, i, obj);
                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                        CompositionLocalMap localMap$iv$iv9 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv, modifierM811paddingVpY3zN6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        String str9 = str3;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str9);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function2 = constructor2;
                            $composer$iv.createNode(function2);
                        } else {
                            function2 = constructor2;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer$iv);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i18 = ((432 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u247 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -458077488, "C566@23734L11,563@23572L277,569@23878L628:isu.kt#eg3owz");
                        IconKt.m1959Iconww6aTOc((ImageVector) meta3.getThird(), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary(), $composer$iv, 432, 0);
                        Modifier modifier$iv6 = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                        String str10 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -483455358, str10);
                        Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, Alignment.INSTANCE.getStart(), $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, obj);
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                        CompositionLocalMap localMap$iv$iv10 = $composer$iv.getCurrentCompositionLocalMap();
                        Object obj4 = obj;
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv6);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str9);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            function3 = constructor3;
                            $composer$iv.createNode(function3);
                        } else {
                            function3 = constructor3;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer$iv);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, str);
                        ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                        int i110 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1491017546, "C572@24063L10,570@23951L236,577@24333L10,578@24413L11,575@24220L256:isu.kt#eg3owz");
                        TextKt.m2502Text4IGK_g((String) meta3.getFirst(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        TextKt.m2502Text4IGK_g((String) meta3.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        horizontalAlignment$iv = horizontalAlignment$iv;
                        measurePolicy$iv3 = measurePolicy$iv3;
                        materialized$iv$iv = materialized$iv$iv;
                        $composer$iv = $composer$iv;
                        $changed$iv2 = $changed$iv7;
                        $changed$iv = $changed$iv8;
                        $this$forEach$iv = $this$forEach$iv4;
                        str2 = str2;
                        str4 = str10;
                        obj = obj4;
                        str3 = str9;
                        str = str;
                        measurePolicy$iv = measurePolicy$iv;
                        localMap$iv$iv = localMap$iv$iv;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                measurePolicy$iv3 = measurePolicy$iv2;
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                $changed$iv2 = ($changed$iv$iv$iv7 >> 6) & 14;
                $composer$iv = $composer;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -429263571, "C:isu.kt#eg3owz");
                $composer$iv.startReplaceGroup(-2092056915);
                ComposerKt.sourceInformation($composer$iv, "*547@22640L639,544@22496L2036");
                $this$forEach$iv = iterable;
                while (r54.hasNext()) {
                    Pair pair4 = (Pair) element$iv;
                    Triple meta4 = (Triple) pair4.component1();
                    action = ((Number) pair4.component2()).intValue();
                    int $changed$iv9 = $changed$iv2;
                    int $changed$iv10 = $changed$iv;
                    Iterable $this$forEach$iv5 = $this$forEach$iv;
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer$iv.startReplaceGroup(124396781);
                    ComposerKt.sourceInformation($composer$iv, str2);
                    invalid$iv = $composer$iv.changed(function4) | $composer$iv.changed(action) | $composer$iv.changed(function5) | $composer$iv.changed(function6) | $composer$iv.changed(function7);
                    value$iv2 = $composer$iv.rememberedValue();
                    if (invalid$iv) {
                        i = -1323940314;
                        value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv2);
                    } else {
                        i = -1323940314;
                        value$iv2 = new Function0() { // from class: tir.am.IsuKt$QuickJumpDialog$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IsuKt.C23092.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(function4, action, function5, function6, function7);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv2);
                    }
                    $composer$iv.endReplaceGroup();
                    Modifier modifierM811paddingVpY3zN7 = PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default6, false, null, null, (Function0) value$iv2, 7, null), C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(10));
                    Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_7 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_7, centerVertically4, $composer$iv, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv10 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, i, obj);
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                    CompositionLocalMap localMap$iv$iv11 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer$iv, modifierM811paddingVpY3zN7);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    String str11 = str3;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str11);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function2 = constructor2;
                        $composer$iv.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer$iv);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i113 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u248 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -458077488, "C566@23734L11,563@23572L277,569@23878L628:isu.kt#eg3owz");
                    IconKt.m1959Iconww6aTOc((ImageVector) meta4.getThird(), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getPrimary(), $composer$iv, 432, 0);
                    Modifier modifier$iv7 = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u247_u24lambda_u246_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                    String str12 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -483455358, str12);
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, Alignment.INSTANCE.getStart(), $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1323940314, obj);
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer$iv.getCurrentCompositionLocalMap();
                    Object obj5 = obj;
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -692256719, str11);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function3 = constructor3;
                        $composer$iv.createNode(function3);
                    } else {
                        function3 = constructor3;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer$iv);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i114 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, str);
                    ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                    int i115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1491017546, "C572@24063L10,570@23951L236,577@24333L10,578@24413L11,575@24220L256:isu.kt#eg3owz");
                    TextKt.m2502Text4IGK_g((String) meta4.getFirst(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyMedium(), $composer$iv, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                    TextKt.m2502Text4IGK_g((String) meta4.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    horizontalAlignment$iv = horizontalAlignment$iv;
                    measurePolicy$iv3 = measurePolicy$iv3;
                    materialized$iv$iv = materialized$iv$iv;
                    $composer$iv = $composer$iv;
                    $changed$iv2 = $changed$iv9;
                    $changed$iv = $changed$iv10;
                    $this$forEach$iv = $this$forEach$iv5;
                    str2 = str2;
                    str4 = str12;
                    obj = obj5;
                    str3 = str11;
                    str = str;
                    measurePolicy$iv = measurePolicy$iv;
                    localMap$iv$iv = localMap$iv$iv;
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$1$lambda$0(MutableState $query$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            IsuKt.QuickJumpDialog$lambda$11($query$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(Function0 $onDismiss, int $action, Function1 $onNavigate, Function0 $onOpenManager, Function0 $onOpenTerminal) {
            $onDismiss.invoke();
            switch ($action) {
                case 0:
                    $onNavigate.invoke(Dest.ROOT);
                    break;
                case 1:
                    $onNavigate.invoke(Dest.SCRIPTS);
                    break;
                case 2:
                    $onNavigate.invoke(Dest.TWEAKS);
                    break;
                case 3:
                    $onNavigate.invoke(Dest.SETTINGS);
                    break;
                case 4:
                    $onOpenManager.invoke();
                    break;
                case 5:
                    $onOpenTerminal.invoke();
                    break;
                case 6:
                    $onNavigate.invoke(Dest.ADB);
                    break;
            }
            return Unit.INSTANCE;
        }
    }
}
