package tir.p008am.p009ui;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.focus.FocusRequester;
import androidx.compose.p000ui.focus.FocusRequesterModifierKt;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.SolidColor;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.ImeAction;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.p000ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class TerminalScreenKt$TerminalScreen$3$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ FocusRequester $focus;
    final /* synthetic */ MutableState<Integer> $histIdx$delegate;
    final /* synthetic */ MutableState<String> $input$delegate;

    TerminalScreenKt$TerminalScreen$3$2(FocusRequester focusRequester, MutableState<String> mutableState, MutableState<Integer> mutableState2) {
        this.$focus = focusRequester;
        this.$input$delegate = mutableState;
        this.$histIdx$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C210@7724L1807:TerminalScreen.kt#n1u41n");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-319193979, $changed, -1, "tir.am.ui.TerminalScreen.<anonymous>.<anonymous> (TerminalScreen.kt:210)");
        }
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(14), C1670Dp.m6428constructorimpl(14));
        FocusRequester focusRequester = this.$focus;
        final MutableState<String> mutableState = this.$input$delegate;
        final MutableState<Integer> mutableState2 = this.$histIdx$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
        int $changed$iv$iv = (390 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM811paddingVpY3zN4);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor;
            $composer.createNode(function0);
        } else {
            function0 = constructor;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
        }
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        int i2 = ((390 >> 6) & 112) | 6;
        RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, -1784510915, "C216@7989L272,223@8282L43,228@8550L10,236@9035L296,226@8441L14,224@8346L1171:TerminalScreen.kt#n1u41n");
        TextKt.m2502Text4IGK_g("❯", (Modifier) null, ThemeKt.getTiraCaramel(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 130962);
        SpacerKt.Spacer(PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(6), 0.0f, 2, null), $composer, 6);
        String strTerminalScreen$lambda$1 = TerminalScreenKt.TerminalScreen$lambda$1(mutableState);
        TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
        TextStyle textStyleM5939copyp1EtxEg = bodyMedium.m5939copyp1EtxEg((16777180 & 1) != 0 ? bodyMedium.spanStyle.m5863getColor0d7_KjU() : ThemeKt.getTiraText(), (16777180 & 2) != 0 ? bodyMedium.spanStyle.m5864getFontSizeXSAIIZE() : TextUnitKt.getSp(15), (16777180 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, (16777180 & 8) != 0 ? bodyMedium.spanStyle.m5865getFontStyle4Lr2A7w() : null, (16777180 & 16) != 0 ? bodyMedium.spanStyle.m5866getFontSynthesisZQGJjVo() : null, (16777180 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : FontFamily.INSTANCE.getMonospace(), (16777180 & 64) != 0 ? bodyMedium.spanStyle.getFontFeatureSettings() : null, (16777180 & 128) != 0 ? bodyMedium.spanStyle.m5867getLetterSpacingXSAIIZE() : 0L, (16777180 & 256) != 0 ? bodyMedium.spanStyle.m5862getBaselineShift5SSeXJ0() : null, (16777180 & 512) != 0 ? bodyMedium.spanStyle.getTextGeometricTransform() : null, (16777180 & 1024) != 0 ? bodyMedium.spanStyle.getLocaleList() : null, (16777180 & 2048) != 0 ? bodyMedium.spanStyle.m5861getBackground0d7_KjU() : 0L, (16777180 & 4096) != 0 ? bodyMedium.spanStyle.getTextDecoration() : null, (16777180 & 8192) != 0 ? bodyMedium.spanStyle.getShadow() : null, (16777180 & 16384) != 0 ? bodyMedium.spanStyle.getDrawStyle() : null, (16777180 & 32768) != 0 ? bodyMedium.paragraphStyle.m5819getTextAligne0LSkKk() : 0, (16777180 & 65536) != 0 ? bodyMedium.paragraphStyle.m5821getTextDirections_7Xco() : 0, (16777180 & 131072) != 0 ? bodyMedium.paragraphStyle.m5817getLineHeightXSAIIZE() : 0L, (16777180 & 262144) != 0 ? bodyMedium.paragraphStyle.getTextIndent() : null, (16777180 & 524288) != 0 ? bodyMedium.platformStyle : null, (16777180 & 1048576) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16777180 & 2097152) != 0 ? bodyMedium.paragraphStyle.m5816getLineBreakrAG3T2k() : 0, (16777180 & 4194304) != 0 ? bodyMedium.paragraphStyle.m5814getHyphensvmbZdU8() : 0, (16777180 & 8388608) != 0 ? bodyMedium.paragraphStyle.getTextMotion() : null);
        SolidColor solidColor = new SolidColor(ThemeKt.getTiraCaramel(), null);
        KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m6098getSendeUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
        $composer.startReplaceGroup(-1858647946);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalScreen.kt#9igjgp");
        Object value$iv2 = $composer.rememberedValue();
        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function1() { // from class: tir.am.ui.TerminalScreenKt$TerminalScreen$3$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt$TerminalScreen$3$2.invoke$lambda$4$lambda$1$lambda$0(mutableState, mutableState2, (KeyboardActionScope) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceGroup();
        KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, null, (Function1) value$iv2, 31, null);
        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), focusRequester);
        $composer.startReplaceGroup(-1858667236);
        ComposerKt.sourceInformation($composer, "CC(remember):TerminalScreen.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: tir.am.ui.TerminalScreenKt$TerminalScreen$3$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TerminalScreenKt$TerminalScreen$3$2.invoke$lambda$4$lambda$3$lambda$2(mutableState, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        BasicTextFieldKt.BasicTextField(strTerminalScreen$lambda$1, (Function1<? super String, Unit>) value$iv, modifierFocusRequester, false, false, textStyleM5939copyp1EtxEg, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, $composer, 102236208, 0, 48664);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $input$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $input$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $input$delegate, MutableState $histIdx$delegate, KeyboardActionScope KeyboardActions) throws Throwable {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        if ((!StringsKt.isBlank(TerminalScreenKt.TerminalScreen$lambda$1($input$delegate))) && RootShell.INSTANCE.getAlive()) {
            RootShell.INSTANCE.send(TerminalScreenKt.TerminalScreen$lambda$1($input$delegate));
            TerminalScreenKt.TerminalScreen$lambda$5($histIdx$delegate, -1);
            $input$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }
}
