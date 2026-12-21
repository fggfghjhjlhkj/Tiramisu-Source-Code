package tir.p008am.p009ui;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.ChevronRightKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.ClipKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.ColorKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import tir.p008am.TiramisuSettings;
import tir.p008am.Tweak;
import tir.p008am.TweakCategory;
import tir.p008am.TweakKind;
import tir.p008am.TweakSub;
import tir.p008am.Tweaks;

/* JADX INFO: compiled from: TweaksScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0002\u001aC\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0002\u0010\"\u001a7\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0007¢\u0006\u0002\u0010)\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006*²\u0006\n\u0010+\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020%X\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010%X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020!X\u008a\u008e\u0002"}, m72d2 = {"BentoSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "BentoVPadTop", "BentoVPadBottom", "TweaksScreen", "", "category", "Ltir/am/TweakCategory;", "onCategoryChange", "Lkotlin/Function1;", "sub", "Ltir/am/TweakSub;", "onSubChange", "settings", "Ltir/am/TiramisuSettings;", "onSettingsChange", "(Ltir/am/TweakCategory;Lkotlin/jvm/functions/Function1;Ltir/am/TweakSub;Lkotlin/jvm/functions/Function1;Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "depthOf", "", "nav", "Lkotlin/Pair;", "", "TweakTile", "tweak", "Ltir/am/Tweak;", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "modifier", "Landroidx/compose/ui/Modifier;", "onResult", "", "(Ltir/am/Tweak;Landroid/content/SharedPreferences;Landroid/content/Context;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "BentoCategoryTile", "title", "", "desc", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_debug", "showSystemUi", "picked", "failed", DebugKt.DEBUG_PROPERTY_VALUE_ON}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class TweaksScreenKt {
    private static final float BentoSpacing = C1670Dp.m6428constructorimpl(10);
    private static final float BentoVPadTop = C1670Dp.m6428constructorimpl(4);
    private static final float BentoVPadBottom = C1670Dp.m6428constructorimpl(18);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BentoCategoryTile$lambda$29(String str, String str2, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        BentoCategoryTile(str, str2, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweakTile$lambda$26(Tweak tweak, SharedPreferences sharedPreferences, Context context, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        TweakTile(tweak, sharedPreferences, context, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$15(TweakCategory tweakCategory, Function1 function1, TweakSub tweakSub, Function1 function2, TiramisuSettings tiramisuSettings, Function1 function3, int i, Composer composer, int i2) {
        TweaksScreen(tweakCategory, function1, tweakSub, function2, tiramisuSettings, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$25(TweakCategory tweakCategory, Function1 function1, TweakSub tweakSub, Function1 function2, TiramisuSettings tiramisuSettings, Function1 function3, int i, Composer composer, int i2) {
        TweaksScreen(tweakCategory, function1, tweakSub, function2, tiramisuSettings, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x085e  */
    /* JADX WARN: Code duplicated, block: B:142:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:145:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:146:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:157:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:163:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0aef  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void TweaksScreen(final TweakCategory category, final Function1<? super TweakCategory, Unit> onCategoryChange, final TweakSub sub, final Function1<? super TweakSub, Unit> onSubChange, final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> onSettingsChange, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        String it;
        Object obj;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Object it$iv;
        Object value$iv4;
        Function0<ComposeUiNode> function1;
        Object value$iv5;
        Function0<ComposeUiNode> function2;
        Object value$iv6;
        Intrinsics.checkNotNullParameter(onCategoryChange, "onCategoryChange");
        Intrinsics.checkNotNullParameter(onSubChange, "onSubChange");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onSettingsChange, "onSettingsChange");
        Composer $composer2 = $composer.startRestartGroup(2014490049);
        ComposerKt.sourceInformation($composer2, "C(TweaksScreen)P(!2,5,3,4)76@3098L34,140@5856L7,141@5880L34,142@5933L42,145@5982L4667:TweaksScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(category) : $composer2.changedInstance(category) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onCategoryChange) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(sub) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onSubChange) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2014490049, $dirty2, -1, "tir.am.ui.TweaksScreen (TweaksScreen.kt:75)");
            }
            $composer2.startReplaceGroup(171795486);
            ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            final MutableState showSystemUi$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(171799358);
            ComposerKt.sourceInformation($composer2, "78@3165L2609");
            if (TweaksScreen$lambda$1(showSystemUi$delegate)) {
                Modifier modifier$iv = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -194863330, "C82@3343L24,82@3322L255,88@3630L10,88@3590L63,91@3787L10,92@3847L11,89@3666L224,95@3937L229,94@3903L336,104@4288L10,104@4252L59,113@4662L38,114@4713L1051:TweaksScreen.kt#n1u41n");
                $composer2.startReplaceGroup(-1114666317);
                ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                Object value$iv7 = $composer2.rememberedValue();
                if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TweaksScreenKt.TweaksScreen$lambda$14$lambda$4$lambda$3(showSystemUi$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                }
                $composer2.endReplaceGroup();
                IconButtonKt.IconButton((Function0) value$iv7, null, false, null, null, ComposableSingletons$TweaksScreenKt.INSTANCE.m8581getLambda1$app_debug(), $composer2, 196614, 30);
                TextKt.m2502Text4IGK_g("system ui", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleMedium(), $composer2, 6, 0, 65534);
                TextKt.m2502Text4IGK_g("restarts the meta system ui without a full reboot.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 6, 0, 65530);
                $composer2.startReplaceGroup(-1114647104);
                ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                Object it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TweaksScreenKt.TweaksScreen$lambda$14$lambda$6$lambda$5();
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv3;
                }
                $composer2.endReplaceGroup();
                ButtonKt.Button((Function0) value$iv5, null, false, null, null, null, null, null, null, ComposableSingletons$TweaksScreenKt.INSTANCE.m8582getLambda2$app_debug(), $composer2, 805306374, 510);
                TextKt.m2502Text4IGK_g("color", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium(), $composer2, 6, 0, 65534);
                List swatches = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to("caramel", Color.m3959boximpl(ColorKt.Color(4290350942L))), TuplesKt.m79to("green", Color.m3959boximpl(ColorKt.Color(4283215696L))), TuplesKt.m79to("blue", Color.m3959boximpl(ColorKt.Color(4280391411L))), TuplesKt.m79to("purple", Color.m3959boximpl(ColorKt.Color(4288423856L))), TuplesKt.m79to("red", Color.m3959boximpl(ColorKt.Color(4294198070L))), TuplesKt.m79to("pink", Color.m3959boximpl(ColorKt.Color(4293467747L)))});
                $composer2.startReplaceGroup(-1114624095);
                ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                Object value$iv8 = $composer2.rememberedValue();
                if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("caramel", null, 2, null);
                    $composer2.updateRememberedValue(value$iv8);
                }
                final MutableState picked$delegate = (MutableState) value$iv8;
                $composer2.endReplaceGroup();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer2);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                int i4 = 0;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1026209017, "C:TweaksScreen.kt#n1u41n");
                $composer2.startReplaceGroup(798180755);
                ComposerKt.sourceInformation($composer2, "*127@5349L360,117@4894L838");
                List $this$forEach$iv = swatches;
                int $i$f$forEach = 0;
                for (Object element$iv : $this$forEach$iv) {
                    Pair pair = (Pair) element$iv;
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final String name = (String) pair.component1();
                    long color = ((Color) pair.component2()).m3979unboximpl();
                    List swatches2 = swatches;
                    boolean selected = Intrinsics.areEqual(TweaksScreen$lambda$14$lambda$8(picked$delegate), name);
                    int $i$f$forEach2 = $i$f$forEach;
                    int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                    Modifier materialized$iv$iv3 = materialized$iv$iv2;
                    Modifier modifierM365backgroundbw27NRU$default = BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null);
                    float fM6428constructorimpl = C1670Dp.m6428constructorimpl(2);
                    Color.Companion companion = Color.INSTANCE;
                    int i6 = i4;
                    Modifier modifierM376borderxT4_qwU = BorderKt.m376borderxT4_qwU(modifierM365backgroundbw27NRU$default, fM6428constructorimpl, selected ? companion.m4006getWhite0d7_KjU() : companion.m4004getTransparent0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                    $composer2.startReplaceGroup(-1961016511);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                    boolean invalid$iv = $composer2.changed(name);
                    Object it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TweaksScreenKt.TweaksScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(name, picked$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv4;
                    }
                    $composer2.endReplaceGroup();
                    BoxKt.Box(ClickableKt.m398clickableXHw0xAI$default(modifierM376borderxT4_qwU, false, null, null, (Function0) value$iv6, 7, null), $composer2, 0);
                    swatches = swatches2;
                    $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                    $this$forEach$iv = $this$forEach$iv2;
                    i4 = i6;
                    $i$f$forEach = $i$f$forEach2;
                    materialized$iv$iv2 = materialized$iv$iv3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return TweaksScreenKt.TweaksScreen$lambda$15(category, onCategoryChange, sub, onSubChange, settings, onSettingsChange, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(171884510);
            ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = Tweaks.INSTANCE.prefs(context);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv5;
            }
            SharedPreferences prefs = (SharedPreferences) value$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(171886214);
            ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv6;
            }
            MutableState failed$delegate = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            Modifier modifier$iv3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv3 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer2);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
                localMap$iv$iv = localMap$iv$iv4;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                localMap$iv$iv = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -192105849, "C169@6839L3804,169@6785L3858:TweaksScreen.kt#n1u41n");
                $composer2.startReplaceGroup(-1114579793);
                ComposerKt.sourceInformation($composer2, "146@6056L414");
                if (category == null) {
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                    Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, verticalAlignment$iv2, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifierM811paddingVpY3zN4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv = $changed$iv$iv4 << 6;
                    int $changed$iv$iv$iv5 = ($changed$iv & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer2);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i10 = ((54 >> 6) & 112) | 6;
                    RowScope $this$TweaksScreen_u24lambda_u2424_u24lambda_u2422 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1024803167, "C154@6422L23,150@6228L232:TweaksScreen.kt#n1u41n");
                    Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(RowScope.weight$default($this$TweaksScreen_u24lambda_u2424_u24lambda_u2422, Modifier.INSTANCE, 1.0f, false, 2, null), C1670Dp.m6428constructorimpl(96));
                    $composer2.startReplaceGroup(798231825);
                    ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TweaksScreenKt.TweaksScreen$lambda$24$lambda$22$lambda$21$lambda$20(showSystemUi$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv;
                    }
                    $composer2.endReplaceGroup();
                    BentoCategoryTile("system ui", "meta system ux controls", modifierM841height3ABfNKs, (Function0) value$iv4, $composer2, 3126, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                }
                $composer2.endReplaceGroup();
                it = TweaksScreen$lambda$18(failed$delegate);
                $composer2.startReplaceGroup(-1114565502);
                ComposerKt.sourceInformation($composer2, "*160@6576L10,158@6505L203");
                if (it == null) {
                    obj = null;
                } else {
                    obj = null;
                    TextKt.m2502Text4IGK_g(it, PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(16), 0.0f, 2, null), ComponentsKt.getErrRed(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj), null, false, ComposableLambdaKt.rememberComposableLambda(1570317173, true, new TweaksScreenKt$TweaksScreen$3$3(category, sub, onCategoryChange, onSubChange, prefs, context, failed$delegate), $composer2, 54), $composer2, 3078, 6);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i12 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -192105849, "C169@6839L3804,169@6785L3858:TweaksScreen.kt#n1u41n");
            $composer2.startReplaceGroup(-1114579793);
            ComposerKt.sourceInformation($composer2, "146@6056L414");
            if (category == null) {
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_5 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                Modifier modifierM811paddingVpY3zN5 = PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_5, verticalAlignment$iv3, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv5 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifierM811paddingVpY3zN5);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv2 = $changed$iv$iv5 << 6;
                int $changed$iv$iv$iv6 = ($changed$iv2 & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer2);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i14 = ((54 >> 6) & 112) | 6;
                RowScope $this$TweaksScreen_u24lambda_u2424_u24lambda_u2423 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1024803167, "C154@6422L23,150@6228L232:TweaksScreen.kt#n1u41n");
                Modifier modifierM841height3ABfNKs2 = SizeKt.m841height3ABfNKs(RowScope.weight$default($this$TweaksScreen_u24lambda_u2424_u24lambda_u2423, Modifier.INSTANCE, 1.0f, false, 2, null), C1670Dp.m6428constructorimpl(96));
                $composer2.startReplaceGroup(798231825);
                ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TweaksScreenKt.TweaksScreen$lambda$24$lambda$22$lambda$21$lambda$20(showSystemUi$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv;
                }
                $composer2.endReplaceGroup();
                BentoCategoryTile("system ui", "meta system ux controls", modifierM841height3ABfNKs2, (Function0) value$iv4, $composer2, 3126, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            }
            $composer2.endReplaceGroup();
            it = TweaksScreen$lambda$18(failed$delegate);
            $composer2.startReplaceGroup(-1114565502);
            ComposerKt.sourceInformation($composer2, "*160@6576L10,158@6505L203");
            if (it == null) {
                obj = null;
            } else {
                obj = null;
                TextKt.m2502Text4IGK_g(it, PaddingKt.m812paddingVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(16), 0.0f, 2, null), ComponentsKt.getErrRed(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj), null, false, ComposableLambdaKt.rememberComposableLambda(1570317173, true, new TweaksScreenKt$TweaksScreen$3$3(category, sub, onCategoryChange, onSubChange, prefs, context, failed$delegate), $composer2, 54), $composer2, 3078, 6);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TweaksScreenKt.TweaksScreen$lambda$25(category, onCategoryChange, sub, onSubChange, settings, onSettingsChange, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean TweaksScreen$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void TweaksScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$14$lambda$4$lambda$3(MutableState $showSystemUi$delegate) {
        TweaksScreen$lambda$2($showSystemUi$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$14$lambda$6$lambda$5() {
        Tweaks.INSTANCE.runAsRoot("stop systemui 2>/dev/null; start systemui 2>/dev/null; killall SystemUX 2>/dev/null; true");
        return Unit.INSTANCE;
    }

    private static final String TweaksScreen$lambda$14$lambda$8(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(String $name, MutableState $picked$delegate) {
        $picked$delegate.setValue($name);
        Tweaks.INSTANCE.runAsRoot("echo " + $name + " > /data/local/tmp/.tiramisu/systemui_color; stop systemui 2>/dev/null; start systemui 2>/dev/null; true");
        return Unit.INSTANCE;
    }

    private static final String TweaksScreen$lambda$18(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TweaksScreen$lambda$24$lambda$22$lambda$21$lambda$20(MutableState $showSystemUi$delegate) {
        TweaksScreen$lambda$2($showSystemUi$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int depthOf(Pair<? extends Object, ? extends Object> pair) {
        return (pair.getFirst() != null ? 1 : 0) + (pair.getSecond() == null ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TweakTile(final Tweak tweak, final SharedPreferences prefs, final Context context, Modifier modifier, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(744308534);
        ComposerKt.sourceInformation($composer2, "C(TweakTile)P(4,3)263@11075L11,264@11158L11,266@11242L1903,261@10993L2152:TweaksScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(tweak) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(prefs) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(context) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(744308534, $dirty2, -1, "tir.am.ui.TweakTile (TweaksScreen.kt:260)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20));
            long jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow();
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            SurfaceKt.m2352SurfaceT9BRK9s(modifier4, roundedCornerShapeM1093RoundedCornerShape0680j_4, jM1729getSurfaceContainerLow0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1375517883, true, new C23681(tweak, context, function1, prefs), $composer2, 54), $composer2, (($dirty2 >> 9) & 14) | 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TweaksScreenKt.TweakTile$lambda$26(tweak, prefs, context, modifier5, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.TweaksScreenKt$TweakTile$1 */
    /* JADX INFO: compiled from: TweaksScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23681 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<Boolean, Unit> $onResult;
        final /* synthetic */ SharedPreferences $prefs;
        final /* synthetic */ Tweak $tweak;

        /* JADX INFO: renamed from: tir.am.ui.TweaksScreenKt$TweakTile$1$WhenMappings */
        /* JADX INFO: compiled from: TweaksScreen.kt */
        @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TweakKind.values().length];
                try {
                    iArr[TweakKind.TOGGLE.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[TweakKind.ACTION.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C23681(Tweak tweak, Context context, Function1<? super Boolean, Unit> function1, SharedPreferences sharedPreferences) {
            this.$tweak = tweak;
            this.$context = context;
            this.$onResult = function1;
            this.$prefs = sharedPreferences;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C267@11252L1887:TweaksScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1375517883, $changed, -1, "tir.am.ui.TweakTile.<anonymous> (TweaksScreen.kt:267)");
                }
                Modifier modifier$iv = PaddingKt.m810padding3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                final Tweak tweak = this.$tweak;
                final Context context = this.$context;
                final Function1<Boolean, Unit> function2 = this.$onResult;
                SharedPreferences sharedPreferences = this.$prefs;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 983468811, "C271@11392L498:TweaksScreen.kt#n1u41n");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                int $i$f$Column = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $i$f$Column);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -221673156, "C274@11567L10,272@11467L194,279@11765L10,280@11829L11,277@11678L198:TweaksScreen.kt#n1u41n");
                String lowerCase = tweak.getLabel().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                TextKt.m2502Text4IGK_g(lowerCase, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                TextKt.m2502Text4IGK_g(tweak.getDesc(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                switch (WhenMappings.$EnumSwitchMapping$0[tweak.getKind().ordinal()]) {
                    case 1:
                        $composer.startReplaceGroup(983990819);
                        ComposerKt.sourceInformation($composer, "285@11991L60,288@12160L190,286@12072L301");
                        $composer.startReplaceGroup(-245352373);
                        ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Tweaks.INSTANCE.enabled(sharedPreferences, tweak.getId())), null, 2, null);
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        final MutableState on$delegate = (MutableState) value$iv;
                        $composer.endReplaceGroup();
                        boolean zInvoke$lambda$8$lambda$2 = invoke$lambda$8$lambda$2(on$delegate);
                        $composer.startReplaceGroup(-245346835);
                        ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(tweak) | $composer.changed(function2);
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweakTile$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TweaksScreenKt.C23681.invoke$lambda$8$lambda$5$lambda$4(context, tweak, function2, on$delegate, ((Boolean) obj).booleanValue());
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv2;
                        }
                        $composer.endReplaceGroup();
                        SwitchKt.Switch(zInvoke$lambda$8$lambda$2, (Function1) value$iv2, null, null, false, null, null, $composer, 0, 124);
                        $composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer.startReplaceGroup(984463972);
                        ComposerKt.sourceInformation($composer, "303@12806L11,304@12895L11,302@12733L221,297@12492L132,296@12450L647");
                        RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14));
                        ButtonColors buttonColorsM1617buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1617buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSecondaryContainer(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSecondaryContainer(), 0L, 0L, $composer, ButtonDefaults.$stable << 12, 12);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer.startReplaceGroup(-245336269);
                        ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(context) | $composer.changed(tweak) | $composer.changed(function2);
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: tir.am.ui.TweaksScreenKt$TweakTile$1$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TweaksScreenKt.C23681.invoke$lambda$8$lambda$7$lambda$6(context, tweak, function2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer.endReplaceGroup();
                        ButtonKt.Button((Function0) value$iv3, modifierFillMaxWidth$default, false, roundedCornerShapeM1093RoundedCornerShape0680j_4, buttonColorsM1617buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$TweaksScreenKt.INSTANCE.m8583getLambda3$app_debug(), $composer, 805306416, 484);
                        $composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    default:
                        $composer.startReplaceGroup(-245354023);
                        $composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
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

        private static final boolean invoke$lambda$8$lambda$2(MutableState<Boolean> mutableState) {
            MutableState<Boolean> $this$getValue$iv = mutableState;
            return $this$getValue$iv.getValue().booleanValue();
        }

        private static final void invoke$lambda$8$lambda$3(MutableState<Boolean> mutableState, boolean z) {
            mutableState.setValue(Boolean.valueOf(z));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$5$lambda$4(Context $context, Tweak $tweak, Function1 $onResult, MutableState $on$delegate, boolean want) {
            boolean ok = Tweaks.INSTANCE.set($context, $tweak, want);
            invoke$lambda$8$lambda$3($on$delegate, ok && want);
            $onResult.invoke(Boolean.valueOf(ok));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6(Context $context, Tweak $tweak, Function1 $onResult) {
            boolean ok = Tweaks.INSTANCE.run($context, $tweak);
            $onResult.invoke(Boolean.valueOf(ok));
            return Unit.INSTANCE;
        }
    }

    public static final void BentoCategoryTile(final String title, final String desc, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Function0<Unit> function2;
        Modifier modifier3;
        Function0<Unit> function3;
        Object value$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Composer $composer2 = $composer.startRestartGroup(-1686803161);
        ComposerKt.sourceInformation($composer2, "C(BentoCategoryTile)P(3)320@13281L2,324@13375L11,325@13478L11,329@13675L895,322@13293L1277:TweaksScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(desc) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function3 = function1;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                $composer2.startReplaceGroup(-508721333);
                ComposerKt.sourceInformation($composer2, "CC(remember):TweaksScreen.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                function2 = (Function0) value$iv;
                $composer2.endReplaceGroup();
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1686803161, $dirty, -1, "tir.am.ui.BentoCategoryTile (TweaksScreen.kt:321)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20));
            long jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow();
            long jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM1729getSurfaceContainerLow0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.86f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f);
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            SurfaceKt.m2352SurfaceT9BRK9s(ThemeKt.liquidGlass(ClickableKt.m398clickableXHw0xAI$default(modifier4, false, null, null, function2, 7, null), RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20)), 0.14f), roundedCornerShapeM1093RoundedCornerShape0680j_4, jM3967copywmQWz5c, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1659247852, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.TweaksScreenKt.BentoCategoryTile.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C330@13685L879:TweaksScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1659247852, $changed2, -1, "tir.am.ui.BentoCategoryTile.<anonymous> (TweaksScreen.kt:330)");
                        }
                        Modifier modifier$iv = PaddingKt.m810padding3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14));
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                        String str = title;
                        String str2 = desc;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i5 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -75599005, "C336@13899L10,334@13825L160,339@13998L556:TweaksScreen.kt#n1u41n");
                        TextKt.m2502Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor2);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i7 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u241_u24lambda_u240 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -698158523, "C342@14149L10,343@14213L11,340@14068L244,346@14329L211:TweaksScreen.kt#n1u41n");
                        TextKt.m2502Text4IGK_g(str2, RowScope.weight$default($this$invoke_u24lambda_u241_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65528);
                        IconKt.m1959Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Rounded.INSTANCE), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(18)), ThemeKt.getTiraCaramel(), $composer3, 432, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }, $composer2, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            function3 = function2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Function0<Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.TweaksScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TweaksScreenKt.BentoCategoryTile$lambda$29(title, desc, modifier5, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
