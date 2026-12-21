package tir.p008am.p009ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.view.View;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material.icons.rounded.PowerSettingsNewKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.p000ui.text.TextStyle;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.os.EnvironmentCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import tir.p008am.TiramisuSettings;
import tir.p008am.root.AdbClient;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: RootScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000b\u001ao\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a\u0018\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0017\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u001e\u001a-\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010!\u001a*\u0010\"\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b$H\u0001¢\u0006\u0002\u0010%\u001a\u0015\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\u0010)\u001a?\u0010*\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010.\u001a\b\u0010/\u001a\u00020(H\u0002¨\u00060²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u000eX\u008a\u008e\u0002"}, m72d2 = {"RootScreen", "", "runner", "Ltir/am/root/Runner;", "settings", "Ltir/am/TiramisuSettings;", "onSettingsChange", "Lkotlin/Function1;", "onOpenManager", "Lkotlin/Function0;", "onOpenAdb", "(Ltir/am/root/Runner;Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "HeroTile", "rooting", "", "done", "failed", "onRoot", "onRetry", "onCancel", "modifier", "Landroidx/compose/ui/Modifier;", "(Ltir/am/root/Runner;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "prepareBootRoot", "context", "Landroid/content/Context;", "FridaTile", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BootTile", "onChange", "(Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Ltir/am/root/Runner;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "LogTile", "onCopy", "(Ltir/am/root/Runner;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BentoTile", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "NoteBanner", "text", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ConfigSheet", "onDismiss", "(Ltir/am/root/Runner;Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ExploitDropdown", "(Ltir/am/root/Runner;Landroidx/compose/runtime/Composer;I)V", "deviceLabel", "app_debug", "circleColor", "Landroidx/compose/ui/graphics/Color;", DebugKt.DEBUG_PROPERTY_VALUE_ON, "open"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class RootScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BentoTile$lambda$33(Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        BentoTile(modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BootTile$lambda$31(TiramisuSettings tiramisuSettings, Function1 function1, Runner runner, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BootTile(tiramisuSettings, function1, runner, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfigSheet$lambda$35(Runner runner, TiramisuSettings tiramisuSettings, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        ConfigSheet(runner, tiramisuSettings, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploitDropdown$lambda$44(Runner runner, int i, Composer composer, int i2) {
        ExploitDropdown(runner, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FridaTile$lambda$30(Modifier modifier, int i, int i2, Composer composer, int i3) {
        FridaTile(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeroTile$lambda$24(Runner runner, boolean z, boolean z2, boolean z3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HeroTile(runner, z, z2, z3, function0, function1, function2, function3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LogTile$lambda$32(Runner runner, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        LogTile(runner, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoteBanner$lambda$34(String str, int i, Composer composer, int i2) {
        NoteBanner(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$22(Runner runner, TiramisuSettings tiramisuSettings, Function1 function1, Function0 function0, Function0 function2, int i, int i2, Composer composer, int i3) {
        RootScreen(runner, tiramisuSettings, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:128:0x0402  */
    /* JADX WARN: Code duplicated, block: B:131:0x0415  */
    /* JADX WARN: Code duplicated, block: B:132:0x0418  */
    /* JADX WARN: Code duplicated, block: B:136:0x0472  */
    /* JADX WARN: Code duplicated, block: B:142:0x047f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0493  */
    /* JADX WARN: Code duplicated, block: B:149:0x04a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:166:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x0518  */
    /* JADX WARN: Code duplicated, block: B:176:0x0525  */
    /* JADX WARN: Code duplicated, block: B:179:0x0533  */
    /* JADX WARN: Code duplicated, block: B:183:0x0544 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0667  */
    /* JADX WARN: Code duplicated, block: B:190:0x0673  */
    /* JADX WARN: Code duplicated, block: B:191:0x0677  */
    /* JADX WARN: Code duplicated, block: B:194:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:198:0x06bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x07da  */
    /* JADX WARN: Code duplicated, block: B:205:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:206:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x081d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0830  */
    /* JADX WARN: Code duplicated, block: B:213:0x0833  */
    /* JADX WARN: Code duplicated, block: B:217:0x0892  */
    /* JADX WARN: Code duplicated, block: B:223:0x089f  */
    /* JADX WARN: Code duplicated, block: B:226:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:230:0x08c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:234:0x0976 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:241:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:245:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:248:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:256:0x0a48  */
    public static final void RootScreen(final Runner runner, final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> onSettingsChange, final Function0<Unit> onOpenManager, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        RootScreenKt$RootScreen$2$1 value$iv;
        Object value$iv2;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> function2;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        Function0<ComposeUiNode> function3;
        boolean z;
        boolean invalid$iv;
        Object value$iv3;
        boolean z2;
        boolean invalid$iv2;
        Object value$iv4;
        boolean invalid$iv3;
        Object value$iv5;
        Composer $composer2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv3;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        MeasurePolicy measurePolicy$iv4;
        boolean z3;
        boolean invalid$iv4;
        Object value$iv6;
        boolean z4;
        final String bootId;
        boolean invalid$iv5;
        Object value$iv7;
        Object value$iv8;
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onSettingsChange, "onSettingsChange");
        Intrinsics.checkNotNullParameter(onOpenManager, "onOpenManager");
        Composer $composer3 = $composer.startRestartGroup(1109175391);
        ComposerKt.sourceInformation($composer3, "C(RootScreen)P(3,4,2,1)81@3474L2,83@3513L7,84@3546L7,90@3762L606,90@3741L627,107@4423L116,107@4374L165,118@4840L1948,*190@6880L27,200@7438L196,206@7664L100,192@6980L428,189@6836L939:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(runner) : $composer3.changedInstance(runner) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(settings) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onSettingsChange) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onOpenManager) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function1 = function0;
            $composer2 = $composer3;
        } else {
            if ((i & 16) != 0) {
                $composer3.startReplaceGroup(853346073);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv;
                }
                $composer3.endReplaceGroup();
                function1 = (Function0) value$iv8;
            } else {
                function1 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1109175391, $dirty2, -1, "tir.am.ui.RootScreen (RootScreen.kt:82)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final View view = (View) objConsume2;
            Runner.Phase phase = runner.getPhase();
            final boolean rooting = phase == Runner.Phase.RUNNING;
            boolean done = phase == Runner.Phase.DONE && runner.getRooted();
            boolean failed = phase == Runner.Phase.FAILED;
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(853355893);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changedInstance(context) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(runner)));
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv = new RootScreenKt$RootScreen$2$1(context, runner, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 6);
            Boolean boolValueOf = Boolean.valueOf(rooting);
            Boolean boolValueOf2 = Boolean.valueOf(settings.getKeepScreenOn());
            $composer3.startReplaceGroup(853376555);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changedInstance(view) | (($dirty2 & 112) == 32) | $composer3.changed(rooting);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RootScreenKt.RootScreen$lambda$5$lambda$4(view, settings, rooting, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(boolValueOf, boolValueOf2, (Function1) value$iv2, $composer3, 0);
            Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(8));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            boolean rooting2 = rooting;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerHorizontally, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifierM811paddingVpY3zN4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor4);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer3);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                function2 = constructor4;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                function2 = constructor4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i3 = ((438 >> 6) & 112) | 6;
                ColumnScope $this$RootScreen_u24lambda_u2418 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1476289108, "C125@5093L643,148@5741L936:RootScreen.kt#n1u41n");
                Modifier modifier$iv = ColumnScope.weight$default($this$RootScreen_u24lambda_u2418, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 3.0f, false, 2, null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    function3 = constructor;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    function3 = constructor;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i5 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -424479308, "C136@5401L25,137@5450L84,141@5559L19,131@5256L474:RootScreen.kt#n1u41n");
                    $composer3.startReplaceGroup(-13688690);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(runner))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv = z | $composer3.changedInstance(context);
                    Object it$iv4 = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$8$lambda$7(runner, context);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv4;
                    }
                    Function0 function4 = (Function0) value$iv3;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-13687063);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(runner))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv2 = z2 | $composer3.changedInstance(context);
                    Object it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$10$lambda$9(runner, context);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv5;
                    }
                    Function0 function5 = (Function0) value$iv4;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-13683640);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(runner))) {
                        invalid$iv3 = true;
                    } else {
                        invalid$iv3 = false;
                    }
                    Object it$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$12$lambda$11(runner);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv6;
                    }
                    Function0 factory$iv$iv$iv = (Function0) value$iv5;
                    $composer3.endReplaceGroup();
                    $composer2 = $composer3;
                    HeroTile(runner, rooting2, done, failed, function4, function5, factory$iv$iv$iv, onOpenManager, SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), $composer3, 100663296 | Runner.$stable | ($dirty2 & 14) | (($dirty2 << 12) & 29360128), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Modifier modifier$iv2 = ColumnScope.weight$default($this$RootScreen_u24lambda_u2418, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 7.0f, false, 2, null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv3 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i7 = ((48 >> 6) & 112) | 6;
                    RowScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -423827409, "C154@5904L216,162@6129L542:RootScreen.kt#n1u41n");
                    BootTile(settings, onSettingsChange, runner, SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null), $composer3, (($dirty2 >> 3) & 14) | (($dirty2 >> 3) & 112) | (Runner.$stable << 6) | (($dirty2 << 6) & 896), 0);
                    Modifier modifier$iv3 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null);
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        measurePolicy$iv4 = measurePolicy$iv3;
                    } else {
                        measurePolicy$iv4 = measurePolicy$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        int i9 = ((48 >> 6) & 112) | 6;
                        ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                        $composer3.startReplaceGroup(784762370);
                        ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(runner))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv4 = z3 | $composer2.changedInstance(context);
                        value$iv6 = $composer3.rememberedValue();
                        if (!invalid$iv4 || value$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv6);
                        }
                        $composer3.endReplaceGroup();
                        LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                        z4 = false;
                        FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2416, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                        $composer3.startReplaceGroup(1987334293);
                        ComposerKt.sourceInformation($composer3, "184@6739L33");
                        if (runner.getError() != null && !rooting2) {
                            String error = runner.getError();
                            Intrinsics.checkNotNull(error);
                            NoteBanner(error, $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        bootId = runner.getNeedForce();
                        if (bootId != null) {
                            $composer2.startReplaceGroup(1987340401);
                            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                            if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(runner))) {
                                z4 = true;
                            }
                            invalid$iv5 = z4;
                            Object it$iv7 = $composer2.rememberedValue();
                            if (!invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv7);
                            } else {
                                value$iv7 = it$iv7;
                            }
                            $composer2.endReplaceGroup();
                            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                        }
                                        TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                            Unit unit2 = Unit.INSTANCE;
                            Unit unit3 = Unit.INSTANCE;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int i11 = ((48 >> 6) & 112) | 6;
                    ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                    $composer3.startReplaceGroup(784762370);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv4 = z3 | $composer2.changedInstance(context);
                    value$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    $composer3.endReplaceGroup();
                    LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                    z4 = false;
                    FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2417, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                    $composer3.startReplaceGroup(1987334293);
                    ComposerKt.sourceInformation($composer3, "184@6739L33");
                    if (runner.getError() != null) {
                        String error2 = runner.getError();
                        Intrinsics.checkNotNull(error2);
                        NoteBanner(error2, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    bootId = runner.getNeedForce();
                    if (bootId != null) {
                        $composer2.startReplaceGroup(1987340401);
                        ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                        if (($dirty2 & 14) != 4) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        invalid$iv5 = z4;
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv5) {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        }
                        $composer2.endReplaceGroup();
                        AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                    }
                                    TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                        Unit unit4 = Unit.INSTANCE;
                        Unit unit5 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -424479308, "C136@5401L25,137@5450L84,141@5559L19,131@5256L474:RootScreen.kt#n1u41n");
                $composer3.startReplaceGroup(-13688690);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z = true;
                } else {
                    z = true;
                }
                invalid$iv = z | $composer3.changedInstance(context);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv) {
                }
                value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$8$lambda$7(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                Function0 function6 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-13687063);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv2 = z2 | $composer3.changedInstance(context);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv4 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$10$lambda$9(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                Function0 function7 = (Function0) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-13683640);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    invalid$iv3 = true;
                } else {
                    invalid$iv3 = true;
                }
                Object it$iv11 = $composer3.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv5 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$12$lambda$11(runner);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                Function0 factory$iv$iv$iv2 = (Function0) value$iv5;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                HeroTile(runner, rooting2, done, failed, function6, function7, factory$iv$iv$iv2, onOpenManager, SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), $composer3, 100663296 | Runner.$stable | ($dirty2 & 14) | (($dirty2 << 12) & 29360128), 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv4 = ColumnScope.weight$default($this$RootScreen_u24lambda_u2418, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 7.0f, false, 2, null);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i14 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i15 = ((48 >> 6) & 112) | 6;
                RowScope $this$RootScreen_u24lambda_u2418_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -423827409, "C154@5904L216,162@6129L542:RootScreen.kt#n1u41n");
                BootTile(settings, onSettingsChange, runner, SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2418, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null), $composer3, (($dirty2 >> 3) & 14) | (($dirty2 >> 3) & 112) | (Runner.$stable << 6) | (($dirty2 << 6) & 896), 0);
                Modifier modifier$iv5 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2418, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv6 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int i17 = ((48 >> 6) & 112) | 6;
                    ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2418 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                    $composer3.startReplaceGroup(784762370);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv4 = z3 | $composer2.changedInstance(context);
                    value$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    $composer3.endReplaceGroup();
                    LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2418, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                    z4 = false;
                    FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2418, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                    $composer3.startReplaceGroup(1987334293);
                    ComposerKt.sourceInformation($composer3, "184@6739L33");
                    if (runner.getError() != null) {
                        String error3 = runner.getError();
                        Intrinsics.checkNotNull(error3);
                        NoteBanner(error3, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    bootId = runner.getNeedForce();
                    if (bootId != null) {
                        $composer2.startReplaceGroup(1987340401);
                        ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                        if (($dirty2 & 14) != 4) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        invalid$iv5 = z4;
                        Object it$iv12 = $composer2.rememberedValue();
                        if (invalid$iv5) {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        }
                        $composer2.endReplaceGroup();
                        AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                    }
                                    TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                        Unit unit6 = Unit.INSTANCE;
                        Unit unit7 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i19 = ((48 >> 6) & 112) | 6;
                ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2419 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                $composer3.startReplaceGroup(784762370);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv4 = z3 | $composer2.changedInstance(context);
                value$iv6 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                $composer3.endReplaceGroup();
                LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2419, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                z4 = false;
                FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u2419, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                $composer3.startReplaceGroup(1987334293);
                ComposerKt.sourceInformation($composer3, "184@6739L33");
                if (runner.getError() != null) {
                    String error4 = runner.getError();
                    Intrinsics.checkNotNull(error4);
                    NoteBanner(error4, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                bootId = runner.getNeedForce();
                if (bootId != null) {
                    $composer2.startReplaceGroup(1987340401);
                    ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    invalid$iv5 = z4;
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                }
                                TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                    Unit unit8 = Unit.INSTANCE;
                    Unit unit9 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i20 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i21 = ((438 >> 6) & 112) | 6;
            ColumnScope $this$RootScreen_u24lambda_u2419 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1476289108, "C125@5093L643,148@5741L936:RootScreen.kt#n1u41n");
            Modifier modifier$iv6 = ColumnScope.weight$default($this$RootScreen_u24lambda_u2419, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 3.0f, false, 2, null);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv7 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                function3 = constructor;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -424479308, "C136@5401L25,137@5450L84,141@5559L19,131@5256L474:RootScreen.kt#n1u41n");
                $composer3.startReplaceGroup(-13688690);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z = true;
                } else {
                    z = true;
                }
                invalid$iv = z | $composer3.changedInstance(context);
                Object it$iv14 = $composer3.rememberedValue();
                if (invalid$iv) {
                }
                value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$8$lambda$7(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                Function0 function8 = (Function0) value$iv3;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-13687063);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv2 = z2 | $composer3.changedInstance(context);
                Object it$iv15 = $composer3.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv4 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$10$lambda$9(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                Function0 function9 = (Function0) value$iv4;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-13683640);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    invalid$iv3 = true;
                } else {
                    invalid$iv3 = true;
                }
                Object it$iv16 = $composer3.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv5 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$12$lambda$11(runner);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                Function0 factory$iv$iv$iv3 = (Function0) value$iv5;
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                HeroTile(runner, rooting2, done, failed, function8, function9, factory$iv$iv$iv3, onOpenManager, SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), $composer3, 100663296 | Runner.$stable | ($dirty2 & 14) | (($dirty2 << 12) & 29360128), 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Modifier modifier$iv7 = ColumnScope.weight$default($this$RootScreen_u24lambda_u2419, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 7.0f, false, 2, null);
                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv8 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i112 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i113 = ((48 >> 6) & 112) | 6;
                RowScope $this$RootScreen_u24lambda_u2418_u24lambda_u2419 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -423827409, "C154@5904L216,162@6129L542:RootScreen.kt#n1u41n");
                BootTile(settings, onSettingsChange, runner, SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2419, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null), $composer3, (($dirty2 >> 3) & 14) | (($dirty2 >> 3) & 112) | (Runner.$stable << 6) | (($dirty2 << 6) & 896), 0);
                Modifier modifier$iv8 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2419, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null);
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv9 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv4 = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i114 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    int i115 = ((48 >> 6) & 112) | 6;
                    ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24110 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                    $composer3.startReplaceGroup(784762370);
                    ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv4 = z3 | $composer2.changedInstance(context);
                    value$iv6 = $composer3.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    $composer3.endReplaceGroup();
                    LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24110, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                    z4 = false;
                    FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24110, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                    $composer3.startReplaceGroup(1987334293);
                    ComposerKt.sourceInformation($composer3, "184@6739L33");
                    if (runner.getError() != null) {
                        String error5 = runner.getError();
                        Intrinsics.checkNotNull(error5);
                        NoteBanner(error5, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    bootId = runner.getNeedForce();
                    if (bootId != null) {
                        $composer2.startReplaceGroup(1987340401);
                        ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                        if (($dirty2 & 14) != 4) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        invalid$iv5 = z4;
                        Object it$iv17 = $composer2.rememberedValue();
                        if (invalid$iv5) {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        }
                        $composer2.endReplaceGroup();
                        AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                    }
                                    TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                        Unit unit10 = Unit.INSTANCE;
                        Unit unit11 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv4 = measurePolicy$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i117 = ((48 >> 6) & 112) | 6;
                ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24111 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                $composer3.startReplaceGroup(784762370);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv4 = z3 | $composer2.changedInstance(context);
                value$iv6 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                $composer3.endReplaceGroup();
                LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24111, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                z4 = false;
                FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24111, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                $composer3.startReplaceGroup(1987334293);
                ComposerKt.sourceInformation($composer3, "184@6739L33");
                if (runner.getError() != null) {
                    String error6 = runner.getError();
                    Intrinsics.checkNotNull(error6);
                    NoteBanner(error6, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                bootId = runner.getNeedForce();
                if (bootId != null) {
                    $composer2.startReplaceGroup(1987340401);
                    ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    invalid$iv5 = z4;
                    Object it$iv18 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                }
                                TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                    Unit unit12 = Unit.INSTANCE;
                    Unit unit13 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                function3 = constructor;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i118 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i119 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -424479308, "C136@5401L25,137@5450L84,141@5559L19,131@5256L474:RootScreen.kt#n1u41n");
            $composer3.startReplaceGroup(-13688690);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            if (($dirty2 & 14) != 4) {
                z = true;
            } else {
                z = true;
            }
            invalid$iv = z | $composer3.changedInstance(context);
            Object it$iv19 = $composer3.rememberedValue();
            if (invalid$iv) {
            }
            value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$8$lambda$7(runner, context);
                }
            };
            $composer3.updateRememberedValue(value$iv3);
            Function0 function10 = (Function0) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-13687063);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            if (($dirty2 & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv2 = z2 | $composer3.changedInstance(context);
            Object it$iv110 = $composer3.rememberedValue();
            if (invalid$iv2) {
            }
            value$iv4 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$10$lambda$9(runner, context);
                }
            };
            $composer3.updateRememberedValue(value$iv4);
            Function0 function11 = (Function0) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-13683640);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            if (($dirty2 & 14) != 4) {
                invalid$iv3 = true;
            } else {
                invalid$iv3 = true;
            }
            Object it$iv111 = $composer3.rememberedValue();
            if (invalid$iv3) {
            }
            value$iv5 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt.RootScreen$lambda$18$lambda$13$lambda$12$lambda$11(runner);
                }
            };
            $composer3.updateRememberedValue(value$iv5);
            Function0 factory$iv$iv$iv4 = (Function0) value$iv5;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            HeroTile(runner, rooting2, done, failed, function10, function11, factory$iv$iv$iv4, onOpenManager, SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 1, null), $composer3, 100663296 | Runner.$stable | ($dirty2 & 14) | (($dirty2 << 12) & 29360128), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier$iv9 = ColumnScope.weight$default($this$RootScreen_u24lambda_u2419, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 7.0f, false, 2, null);
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv10 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
            int i1110 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i1111 = ((48 >> 6) & 112) | 6;
            RowScope $this$RootScreen_u24lambda_u2418_u24lambda_u24110 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -423827409, "C154@5904L216,162@6129L542:RootScreen.kt#n1u41n");
            BootTile(settings, onSettingsChange, runner, SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u24110, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null), $composer3, (($dirty2 >> 3) & 14) | (($dirty2 >> 3) & 112) | (Runner.$stable << 6) | (($dirty2 << 6) & 896), 0);
            Modifier modifier$iv10 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u24110, Modifier.INSTANCE, 2.0f, false, 2, null), 0.0f, 1, null);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
            measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv11 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv4 = measurePolicy$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i1112 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                int i1113 = ((48 >> 6) & 112) | 6;
                ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24112 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
                $composer3.startReplaceGroup(784762370);
                ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv4 = z3 | $composer2.changedInstance(context);
                value$iv6 = $composer3.rememberedValue();
                if (!invalid$iv4) {
                }
                value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                $composer3.endReplaceGroup();
                LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24112, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
                z4 = false;
                FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24112, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
                $composer3.startReplaceGroup(1987334293);
                ComposerKt.sourceInformation($composer3, "184@6739L33");
                if (runner.getError() != null) {
                    String error7 = runner.getError();
                    Intrinsics.checkNotNull(error7);
                    NoteBanner(error7, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                bootId = runner.getNeedForce();
                if (bootId != null) {
                    $composer2.startReplaceGroup(1987340401);
                    ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    invalid$iv5 = z4;
                    Object it$iv112 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv7);
                    }
                    $composer2.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                                }
                                TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                    Unit unit14 = Unit.INSTANCE;
                    Unit unit15 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv4 = measurePolicy$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
            int i1114 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            int i1115 = ((48 >> 6) & 112) | 6;
            ColumnScope $this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24113 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1442226568, "C170@6385L14,168@6318L201,175@6532L129:RootScreen.kt#n1u41n");
            $composer3.startReplaceGroup(784762370);
            ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
            if (($dirty2 & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv4 = z3 | $composer2.changedInstance(context);
            value$iv6 = $composer3.rememberedValue();
            if (!invalid$iv4) {
            }
            value$iv6 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt.RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(runner, context);
                }
            };
            $composer3.updateRememberedValue(value$iv6);
            $composer3.endReplaceGroup();
            LogTile(runner, (Function0) value$iv6, ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24113, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 2.0f, false, 2, null), $composer3, Runner.$stable | ($dirty2 & 14), 0);
            z4 = false;
            FridaTile(ColumnScope.weight$default($this$RootScreen_u24lambda_u2418_u24lambda_u2417_u24lambda_u24113, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), $composer3, 0, 0);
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
            $composer3.startReplaceGroup(1987334293);
            ComposerKt.sourceInformation($composer3, "184@6739L33");
            if (runner.getError() != null) {
                String error8 = runner.getError();
                Intrinsics.checkNotNull(error8);
                NoteBanner(error8, $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            bootId = runner.getNeedForce();
            if (bootId != null) {
                $composer2.startReplaceGroup(1987340401);
                ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
                if (($dirty2 & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv5 = z4;
                Object it$iv113 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.RootScreen$lambda$21$lambda$20$lambda$19(runner);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0((Function0) value$iv7, ComposableLambdaKt.rememberComposableLambda(536247381, true, new RootScreenKt$RootScreen$5$2(runner, context), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1429739373, true, new RootScreenKt$RootScreen$5$3(runner), $composer2, 54), null, ComposableSingletons$RootScreenKt.INSTANCE.m8552getLambda3$app_debug(), ComposableLambdaKt.rememberComposableLambda(-83752208, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C193@6998L396:RootScreen.kt#n1u41n");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-83752208, $changed2, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:193)");
                            }
                            TextKt.m2502Text4IGK_g("This boot already ran the exploit (boot_id " + StringsKt.take(bootId, 8) + ").\n\nRunning it again on the same boot can crash or restart VR. For the best chance, reboot the headset, turn Wireless debugging back on, then tap ROOT.\n\nYou can still force a retry at your own risk.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16276);
                Unit unit16 = Unit.INSTANCE;
                Unit unit17 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function12 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.RootScreen$lambda$22(runner, settings, onSettingsChange, onOpenManager, function12, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RootScreen$lambda$5$lambda$4(final View $view, TiramisuSettings $settings, boolean $rooting, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        $view.setKeepScreenOn($settings.getKeepScreenOn() && $rooting);
        return new DisposableEffectResult() { // from class: tir.am.ui.RootScreenKt$RootScreen$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $view.setKeepScreenOn(false);
            }
        };
    }

    private static final void RootScreen$copyLogs(Runner $runner, Context context) {
        String text = CollectionsKt.joinToString$default($runner.getLogs(), "\n", null, null, 0, null, new Function1() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RootScreenKt.RootScreen$copyLogs$lambda$6((LogLine) obj);
            }
        }, 30, null);
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboard = (ClipboardManager) systemService;
        clipboard.setPrimaryClip(ClipData.newPlainText("tiramisu log", text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence RootScreen$copyLogs$lambda$6(LogLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTime() + " [" + it.getTag() + "] " + it.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$18$lambda$13$lambda$8$lambda$7(Runner $runner, Context $context) {
        Runner.start$default($runner, $context, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$18$lambda$13$lambda$10$lambda$9(Runner $runner, Context $context) {
        $runner.reset();
        Runner.start$default($runner, $context, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$18$lambda$13$lambda$12$lambda$11(Runner $runner) {
        $runner.cancel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(Runner $runner, Context $context) {
        RootScreen$copyLogs($runner, $context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$21$lambda$20$lambda$19(Runner $runner) {
        $runner.setNeedForce(null);
        return Unit.INSTANCE;
    }

    private static final void HeroTile(final Runner runner, final boolean rooting, final boolean done, final boolean failed, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long jM1720getPrimaryContainer0d7_KjU;
        final long statusColor;
        Modifier modifier3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1719037054);
        ComposerKt.sourceInformation($composer3, "C(HeroTile)P(8,7!2,6,5,3,4)226@8114L275,242@8608L7665,242@8562L7711:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(rooting) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(done) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(failed) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.f183xf2722a21;
        } else if (($changed & ProfileVerifier.CompilationStatus.f183xf2722a21) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 8388608 : 4194304;
        }
        int i2 = i & 256;
        if (i2 != 0) {
            $dirty |= 100663296;
            modifier2 = modifier;
        } else if ((100663296 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if ((38347921 & $dirty2) == 38347920 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1719037054, $dirty2, -1, "tir.am.ui.HeroTile (RootScreen.kt:224)");
            }
            long successContainer = ColorKt.Color(4280957482L);
            $composer3.startReplaceGroup(-1909664044);
            ComposerKt.sourceInformation($composer3, "230@8278L11");
            if (done) {
                jM1720getPrimaryContainer0d7_KjU = successContainer;
            } else if (failed) {
                jM1720getPrimaryContainer0d7_KjU = ColorKt.Color(4281999390L);
            } else {
                jM1720getPrimaryContainer0d7_KjU = rooting ? MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimaryContainer() : ThemeKt.getTiraCaramelSoft();
            }
            $composer3.endReplaceGroup();
            Modifier modifier5 = modifier4;
            final State<Color> stateM243animateColorAsStateeuL9pac = SingleValueAnimationKt.m243animateColorAsStateeuL9pac(jM1720getPrimaryContainer0d7_KjU, null, "rootCircle", null, $composer3, 384, 10);
            $composer3.startReplaceGroup(-1909655935);
            ComposerKt.sourceInformation($composer3, "239@8529L11");
            if (done) {
                statusColor = ComponentsKt.getOkGreen();
            } else if (failed) {
                statusColor = ComponentsKt.getErrRed();
            } else {
                statusColor = rooting ? ThemeKt.getTiraCaramel() : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
            }
            $composer3.endReplaceGroup();
            modifier3 = modifier5;
            $composer2 = $composer3;
            BentoTile(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(1705673914, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt.HeroTile.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function4;
                    Function0<ComposeUiNode> function5;
                    String str;
                    String str2;
                    Function0<ComposeUiNode> function6;
                    ComposerKt.sourceInformation($composer4, "C243@8618L7649:RootScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1705673914, $changed2, -1, "tir.am.ui.HeroTile.<anonymous> (RootScreen.kt:243)");
                        }
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(18));
                        Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(20), C1670Dp.m6428constructorimpl(18));
                        boolean z = done;
                        boolean z2 = failed;
                        Function0<Unit> function7 = function1;
                        State<Color> state = stateM243animateColorAsStateeuL9pac;
                        final boolean z3 = rooting;
                        long j = statusColor;
                        Function0<Unit> function8 = function3;
                        Function0<Unit> function9 = function0;
                        Function0<Unit> function10 = function2;
                        ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerVertically, $composer4, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifierM811paddingVpY3zN4);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            $composer4.createNode(constructor);
                        } else {
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer4);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i4 = ((438 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, -248809578, "C250@8899L1301,283@10214L1322:RootScreen.kt#n1u41n");
                        Modifier modifier$iv = BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(88)), RoundedCornerShapeKt.getCircleShape()), RootScreenKt.HeroTile$lambda$23(state), null, 2, null);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer4, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function4 = constructor2;
                            $composer4.createNode(function4);
                        } else {
                            function4 = constructor2;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer4);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1038595902, "C:RootScreen.kt#n1u41n");
                        if (z) {
                            $composer4.startReplaceGroup(-1418976094);
                            ComposerKt.sourceInformation($composer4, "258@9178L244");
                            IconKt.m1959Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), "Rooted", SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(48)), ComponentsKt.getOkGreen(), $composer4, 432, 0);
                            $composer4.endReplaceGroup();
                        } else if (z2) {
                            $composer4.startReplaceGroup(-1418967289);
                            ComposerKt.sourceInformation($composer4, "264@9453L249");
                            IconKt.m1959Iconww6aTOc(ErrorOutlineKt.getErrorOutline(Icons.Rounded.INSTANCE), "Root failed", SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(48)), ComponentsKt.getErrRed(), $composer4, 432, 0);
                            $composer4.endReplaceGroup();
                        } else if (z3) {
                            $composer4.startReplaceGroup(-1038035950);
                            ComposerKt.sourceInformation($composer4, "270@9734L194");
                            ProgressIndicatorKt.m2176CircularProgressIndicatorLxG7B9w(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(48)), ThemeKt.getTiraCaramel(), C1670Dp.m6428constructorimpl(5), 0L, 0, $composer4, 390, 24);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(-1418951199);
                            ComposerKt.sourceInformation($composer4, "275@9957L211");
                            ComponentsKt.m8542WarningTriangleKlgxPg(ColorKt.Color(4293880832L), ColorKt.Color(4294437330L), SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(44)), $composer4, 438, 0);
                            $composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function5 = constructor3;
                            $composer4.createNode(function5);
                        } else {
                            function5 = constructor3;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer4);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i8 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1037377261, "C289@10458L10,290@10524L11,287@10368L203,299@10875L10,292@10588L426,310@11411L10,311@11475L11,303@11031L491:RootScreen.kt#n1u41n");
                        TextKt.m2502Text4IGK_g(RootScreenKt.deviceLabel(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelMedium(), $composer4, 0, 0, 65530);
                        if (z) {
                            str = "rooted";
                        } else if (z2) {
                            str = "root failed";
                        } else {
                            str = z3 ? "rooting..." : "not rooted";
                        }
                        TextKt.m2502Text4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getHeadlineMedium(), $composer4, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65498);
                        if (z) {
                            str2 = "all set, a reboot returns things to normal";
                        } else if (z2) {
                            str2 = "something went wrong, try again";
                        } else {
                            str2 = z3 ? "working on it, this takes a moment" : "tap root to get started";
                        }
                        TextKt.m2502Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (z) {
                            $composer4.startReplaceGroup(-246315536);
                            ComposerKt.sourceInformation($composer4, "317@11603L1947");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier modifier$iv3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv4 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                function6 = constructor4;
                                $composer4.createNode(function6);
                            } else {
                                function6 = constructor4;
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer4);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                            }
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            int i10 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1035930274, "C327@12191L11,325@12051L192,321@11809L974,339@12808L720:RootScreen.kt#n1u41n");
                            ButtonKt.Button(function8, SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(42)), false, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1617buttonColorsro_MJ88(ThemeKt.getTiraCaramelDim(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnPrimary(), 0L, 0L, $composer4, ButtonDefaults.$stable << 12, 12), null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(20), 0.0f, 2, null), null, ComposableSingletons$RootScreenKt.INSTANCE.m8553getLambda4$app_debug(), $composer4, 817889328, 356);
                            ButtonKt.OutlinedButton(function9, SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(38)), false, RoundedCornerShapeKt.getCircleShape(), null, null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(20), 0.0f, 2, null), null, ComposableSingletons$RootScreenKt.INSTANCE.m8554getLambda5$app_debug(), $composer4, 817889328, 372);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        } else if (z2) {
                            $composer4.startReplaceGroup(-244366876);
                            ComposerKt.sourceInformation($composer4, "356@13617L359");
                            ButtonKt.Button(function7, SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(42)), false, RoundedCornerShapeKt.getCircleShape(), null, null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(26), 0.0f, 2, null), null, ComposableSingletons$RootScreenKt.INSTANCE.m8555getLambda6$app_debug(), $composer4, 817889328, 372);
                            $composer4.endReplaceGroup();
                        } else {
                            $composer4.startReplaceGroup(-243889693);
                            ComposerKt.sourceInformation($composer4, "366@14041L2184");
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart($composer4, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier modifier$iv4 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv5 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                $composer4.createNode(constructor5);
                            } else {
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3462constructorimpl($composer4);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                            }
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            int i12 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1033504431, "C377@14670L11,375@14530L192,380@14813L1014,370@14247L1580:RootScreen.kt#n1u41n");
                            ButtonKt.Button(function9, SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(46)), !z3, RoundedCornerShapeKt.getCircleShape(), ButtonDefaults.INSTANCE.m1617buttonColorsro_MJ88(ThemeKt.getTiraCaramelDim(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnPrimary(), 0L, 0L, $composer4, ButtonDefaults.$stable << 12, 12), null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(30), 0.0f, 2, null), null, ComposableLambdaKt.rememberComposableLambda(-1926956987, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$HeroTile$1$1$4$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope Button, Composer $composer5, int $changed3) {
                                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                                    ComposerKt.sourceInformation($composer5, "C:RootScreen.kt#n1u41n");
                                    if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1926956987, $changed3, -1, "tir.am.ui.HeroTile.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootScreen.kt:381)");
                                        }
                                        if (z3) {
                                            $composer5.startReplaceGroup(1169559614);
                                            ComposerKt.sourceInformation($composer5, "382@14890L250,387@15173L28,388@15275L10,388@15234L63");
                                            ProgressIndicatorKt.m2176CircularProgressIndicatorLxG7B9w(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(18)), ColorKt.Color(4294435782L), C1670Dp.m6428constructorimpl((float) 2.5d), 0L, 0, $composer5, 438, 24);
                                            SpacerKt.Spacer(SizeKt.m860width3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(8)), $composer5, 6);
                                            TextKt.m2502Text4IGK_g("rooting...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getLabelLarge(), $composer5, 6, 0, 65534);
                                            $composer5.endReplaceGroup();
                                        } else {
                                            $composer5.startReplaceGroup(1170032705);
                                            ComposerKt.sourceInformation($composer5, "390@15367L253,395@15653L28,396@15749L10,396@15714L57");
                                            IconKt.m1959Iconww6aTOc(PowerSettingsNewKt.getPowerSettingsNew(Icons.Rounded.INSTANCE), (String) null, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(17)), 0L, $composer5, 432, 8);
                                            SpacerKt.Spacer(SizeKt.m860width3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(7)), $composer5, 6);
                                            TextKt.m2502Text4IGK_g("root", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getLabelLarge(), $composer5, 6, 0, 65534);
                                            $composer5.endReplaceGroup();
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }, $composer4, 54), $composer4, 817889328, 352);
                            $composer4.startReplaceGroup(-1418762419);
                            ComposerKt.sourceInformation($composer4, "400@15895L282");
                            if (z3) {
                                ButtonKt.OutlinedButton(function10, SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(36)), false, RoundedCornerShapeKt.getCircleShape(), null, null, null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8556getLambda7$app_debug(), $composer4, 805306416, 500);
                            }
                            $composer4.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.HeroTile$lambda$24(runner, rooting, done, failed, function0, function1, function2, function3, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long HeroTile$lambda$23(State<Color> state) {
        Object thisObj$iv = state.getValue();
        return ((Color) thisObj$iv).m3979unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareBootRoot(final Context context, final Runner runner) {
        new Thread(new Runnable() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RootScreenKt.prepareBootRoot$lambda$25(context, runner);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareBootRoot$lambda$25(Context $context, Runner $runner) {
        try {
            if (Runner.INSTANCE.getInstance().suAlive()) {
                AdbClient.INSTANCE.ensureKey($context);
                String line = AdbClient.INSTANCE.pubKeyLine($context);
                if (line == null) {
                    return;
                }
                String cmd = "mkdir -p /data/misc/adb; touch /data/misc/adb/adb_keys; grep -qF '" + StringsKt.trim((CharSequence) line).toString() + "' /data/misc/adb/adb_keys || echo '" + StringsKt.trim((CharSequence) line).toString() + "' >> /data/misc/adb/adb_keys; chmod 640 /data/misc/adb/adb_keys; stop adbd; start adbd";
                Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", cmd});
                int code = p.waitFor();
                p.destroy();
                if (code != 0) {
                    $runner.log("ERR", "boot root setup failed (su exit " + code + ")");
                } else {
                    $runner.log("OK", "boot root ready - adbd will launch the engine on every boot");
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "failed";
            }
            $runner.log("ERR", "boot root setup: " + message);
        }
    }

    private static final void FridaTile(Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier.Companion modifier3;
        Object value$iv;
        Object value$iv$iv;
        RootScreenKt$FridaTile$1$1 value$iv2;
        Composer $composer2 = $composer.startRestartGroup(41879626);
        ComposerKt.sourceInformation($composer2, "C(FridaTile)441@17425L34,442@17476L24,447@17742L229,447@17721L250,454@18008L1432,454@17977L1463:RootScreen.kt#n1u41n");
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
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(41879626, $dirty, -1, "tir.am.ui.FridaTile (RootScreen.kt:440)");
            }
            $composer2.startReplaceGroup(1401756385);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState on$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2));
                $composer2.updateRememberedValue(value$iv$iv);
            } else {
                value$iv$iv = it$iv$iv;
            }
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            CoroutineScope scope = wrapper$iv.getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1401766724);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new RootScreenKt$FridaTile$1$1(on$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer2, 6);
            BentoTile(modifier3, ComposableLambdaKt.rememberComposableLambda(1024525186, true, new C23242(scope, on$delegate, "pgrep -f tmsvc >/dev/null 2>&1 || (nohup /data/local/tmp/.tiramisu/tmsvc -l 127.0.0.1:29817 </dev/null >/dev/null 2>&1 &); true", "pkill -f tmsvc 2>/dev/null; true"), $composer2, 54), $composer2, ($dirty & 14) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.FridaTile$lambda$30(modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FridaTile$lambda$27(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FridaTile$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$FridaTile$2 */
    /* JADX INFO: compiled from: RootScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23242 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $on$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ String $startCmd;
        final /* synthetic */ String $stopCmd;

        C23242(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, String str, String str2) {
            this.$scope = coroutineScope;
            this.$on$delegate = mutableState;
            this.$startCmd = str;
            this.$stopCmd = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C455@18018L1416:RootScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1024525186, $changed, -1, "tir.am.ui.FridaTile.<anonymous> (RootScreen.kt:455)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(6));
                Modifier modifierM810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$on$delegate;
                final String str = this.$startCmd;
                final String str2 = this.$stopCmd;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM810padding3ABfNKs);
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
                int i2 = ((54 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -109549114, "C463@18291L10,461@18208L169,468@18524L10,469@18584L11,466@18390L237,471@18640L27,474@18752L657,472@18680L744:RootScreen.kt#n1u41n");
                TextKt.m2502Text4IGK_g("launch frida", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 196614, 0, 65502);
                TextKt.m2502Text4IGK_g("starts the injection helper as root on a nonstandard local port", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                SpacerKt.Spacer(ColumnScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
                boolean zFridaTile$lambda$27 = RootScreenKt.FridaTile$lambda$27(mutableState);
                $composer.startReplaceGroup(-557706322);
                ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(coroutineScope);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.RootScreenKt$FridaTile$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RootScreenKt.C23242.invoke$lambda$2$lambda$1$lambda$0(coroutineScope, mutableState, str, str2, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                SwitchKt.Switch(zFridaTile$lambda$27, (Function1) value$iv, null, null, false, null, null, $composer, 0, 124);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, MutableState $on$delegate, String $startCmd, String $stopCmd, boolean enable) {
            RootScreenKt.FridaTile$lambda$28($on$delegate, enable);
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new RootScreenKt$FridaTile$2$1$1$1$1(enable, $startCmd, $stopCmd, $on$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    private static final void BootTile(final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> function1, final Runner runner, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(1897027032);
        ComposerKt.sourceInformation($composer2, "C(BootTile)P(3,1,2)499@19642L7,500@19685L2176,500@19654L2207:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(settings) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(runner) : $composer2.changedInstance(runner) ? 256 : 128;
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
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1897027032, $dirty2, -1, "tir.am.ui.BootTile (RootScreen.kt:498)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            BentoTile(modifier4, ComposableLambdaKt.rememberComposableLambda(283025824, true, new C23211(settings, function1, context, runner), $composer2, 54), $composer2, (($dirty2 >> 9) & 14) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.BootTile$lambda$31(settings, function1, runner, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$BootTile$1 */
    /* JADX INFO: compiled from: RootScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23211 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<TiramisuSettings, Unit> $onChange;
        final /* synthetic */ Runner $runner;
        final /* synthetic */ TiramisuSettings $settings;

        /* JADX WARN: Multi-variable type inference failed */
        C23211(TiramisuSettings tiramisuSettings, Function1<? super TiramisuSettings, Unit> function1, Context context, Runner runner) {
            this.$settings = tiramisuSettings;
            this.$onChange = function1;
            this.$context = context;
            this.$runner = runner;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C501@19695L2160:RootScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(283025824, $changed, -1, "tir.am.ui.BootTile.<anonymous> (RootScreen.kt:501)");
                }
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(6));
                Modifier modifierM810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                final TiramisuSettings tiramisuSettings = this.$settings;
                final Function1<TiramisuSettings, Unit> function3 = this.$onChange;
                final Context context = this.$context;
                final Runner runner = this.$runner;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, horizontalAlignment$iv, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM810padding3ABfNKs);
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
                int i2 = ((54 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u244 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 459434676, "C507@19885L928,546@21818L27:RootScreen.kt#n1u41n");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1061569329, "C508@19955L552,522@20621L159,520@20524L275:RootScreen.kt#n1u41n");
                Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -128464507, "C511@20115L10,509@20016L201,516@20370L10,517@20438L11,514@20238L251:RootScreen.kt#n1u41n");
                TextKt.m2502Text4IGK_g("root on boot", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 196614, 0, 65502);
                TextKt.m2502Text4IGK_g("Runs once per boot, and again on the next one", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                boolean rootOnBoot = tiramisuSettings.getRootOnBoot();
                $composer.startReplaceGroup(-1905397851);
                ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function3) | $composer.changed(tiramisuSettings) | $composer.changedInstance(context) | $composer.changedInstance(runner);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.RootScreenKt$BootTile$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RootScreenKt.C23211.invoke$lambda$4$lambda$3$lambda$2$lambda$1(function3, tiramisuSettings, context, runner, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                SwitchKt.Switch(rootOnBoot, (Function1) value$iv, null, null, false, null, null, $composer, 0, 124);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(1815964922);
                ComposerKt.sourceInformation($composer, "531@20975L11,532@21030L761,529@20869L922");
                if (tiramisuSettings.getRootOnBoot()) {
                    SurfaceKt.m2352SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(12)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceContainerHighest(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1263247500, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$BootTile$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            String str;
                            ComposerKt.sourceInformation($composer2, "C540@21563L10,541@21632L11,533@21052L721:RootScreen.kt#n1u41n");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1263247500, $changed2, -1, "tir.am.ui.BootTile.<anonymous>.<anonymous>.<anonymous> (RootScreen.kt:533)");
                            }
                            if (tiramisuSettings.getCrashStalls() > 0) {
                                str = "A crash was detected - root-on-boot is stalled this boot (" + tiramisuSettings.getCrashStalls() + " in a row); two in a row turns it off";
                            } else {
                                str = "If a run takes the kernel down, the next boot skips root - two crashes in a row turn it off until you re-enable it";
                            }
                            String str2 = str;
                            TextKt.m2502Text4IGK_g(str2, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(10), C1670Dp.m6428constructorimpl(7)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 48, 0, 65528);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer, 54), $composer, 12582912, 121);
                }
                $composer.endReplaceGroup();
                SpacerKt.Spacer(ColumnScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null), $composer, 0);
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
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(Function1 $onChange, TiramisuSettings $settings, Context $context, Runner $runner, boolean on) {
            $onChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : on, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            if (on) {
                RootScreenKt.prepareBootRoot($context, $runner);
            }
            return Unit.INSTANCE;
        }
    }

    private static final void LogTile(final Runner runner, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(-20653336);
        ComposerKt.sourceInformation($composer2, "C(LogTile)P(2,1)557@22016L969,557@21985L1000:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(runner) : $composer2.changedInstance(runner) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-20653336, $dirty, -1, "tir.am.ui.LogTile (RootScreen.kt:556)");
            }
            BentoTile(modifier, ComposableLambdaKt.rememberComposableLambda(-1937373008, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt.LogTile.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function1;
                    Object value$iv;
                    ComposerKt.sourceInformation($composer3, "C558@22026L953:RootScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1937373008, $changed2, -1, "tir.am.ui.LogTile.<anonymous> (RootScreen.kt:558)");
                        }
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                        Modifier modifierM810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                        Runner runner2 = runner;
                        Function0<Unit> function2 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, horizontalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifierM810padding3ABfNKs);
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
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        int i4 = ((54 >> 6) & 112) | 6;
                        ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 438577355, "C564@22216L499,576@22765L51,575@22728L241:RootScreen.kt#n1u41n");
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function1 = constructor2;
                            $composer3.createNode(function1);
                        } else {
                            function1 = constructor2;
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
                        int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i6 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u242_u24lambda_u240 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -291901570, "C567@22375L10,565@22286L235,571@22538L163:RootScreen.kt#n1u41n");
                        TextKt.m2502Text4IGK_g("log output", RowScope.weight$default($this$invoke_u24lambda_u242_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 196614, 0, 65500);
                        ButtonKt.TextButton(function2, null, !runner2.getLogs().isEmpty(), null, null, null, null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8557getLambda8$app_debug(), $composer3, 805306368, 506);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        int size = runner2.getLogs().size();
                        $composer3.startReplaceGroup(-540024806);
                        ComposerKt.sourceInformation($composer3, "CC(remember):RootScreen.kt#9igjgp");
                        boolean invalid$iv = $composer3.changed(size);
                        Object it$iv = $composer3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = runner2.getLogs().toList();
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        $composer3.endReplaceGroup();
                        ComponentsKt.LogTerminal((List) value$iv, ColumnScope.weight$default($this$invoke_u24lambda_u242, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), function2, $composer3, 0, 0);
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
            }, $composer2, 54), $composer2, (($dirty >> 6) & 14) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier2 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.LogTile$lambda$32(runner, function0, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void BentoTile(Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(51620381);
        ComposerKt.sourceInformation($composer2, "C(BentoTile)P(1)593@23187L11,594@23290L11,596@23413L25,591@23105L333:RootScreen.kt#n1u41n");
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
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(51620381, $dirty2, -1, "tir.am.ui.BentoTile (RootScreen.kt:590)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20));
            long jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow();
            long jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM1729getSurfaceContainerLow0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.86f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1729getSurfaceContainerLow0d7_KjU) : 0.0f);
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            Modifier modifier4 = modifier3;
            SurfaceKt.m2352SurfaceT9BRK9s(ThemeKt.liquidGlass$default(modifier3, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20)), 0.0f, 2, null), roundedCornerShapeM1093RoundedCornerShape0680j_4, jM3967copywmQWz5c, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.35f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(1464805026, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt.BentoTile.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C597@23423L9:RootScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1464805026, $changed2, -1, "tir.am.ui.BentoTile.<anonymous> (RootScreen.kt:597)");
                    }
                    content.invoke($composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.BentoTile$lambda$33(modifier2, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void NoteBanner(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-1833457390);
        ComposerKt.sourceInformation($composer3, "C(NoteBanner)609@23700L219,604@23499L420:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1833457390, $dirty2, -1, "tir.am.ui.NoteBanner (RootScreen.kt:603)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(16));
            long jColor = ColorKt.Color(4281999390L);
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long errRed = ComponentsKt.getErrRed();
            $composer2 = $composer3;
            SurfaceKt.m2352SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1093RoundedCornerShape0680j_4, jColor, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(errRed, (14 & 1) != 0 ? Color.m3971getAlphaimpl(errRed) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(errRed) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(errRed) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(errRed) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(-902184083, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt.NoteBanner.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C612@23775L10,610@23710L203:RootScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-902184083, $changed2, -1, "tir.am.ui.NoteBanner.<anonymous> (RootScreen.kt:610)");
                    }
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall();
                    TextKt.m2502Text4IGK_g(text, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(12)), ComponentsKt.getErrRed(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer4, 48, 0, 65528);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, 12583302, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.NoteBanner$lambda$34(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ConfigSheet(final Runner runner, final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> onSettingsChange, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onSettingsChange, "onSettingsChange");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(919114310);
        ComposerKt.sourceInformation($composer3, "C(ConfigSheet)P(2,3,1)626@24150L7,767@32042L73,631@24326L7690,628@24203L7919:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(runner) : $composer3.changedInstance(runner) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(settings) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onSettingsChange) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(919114310, $dirty2, -1, "tir.am.ui.ConfigSheet (RootScreen.kt:625)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            tir.am.update.Updater.State st = tir.p008am.update.Updater.INSTANCE.getState();
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0(onDismiss, ComposableLambdaKt.rememberComposableLambda(1543655166, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt.ConfigSheet.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C768@32056L49:RootScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1543655166, $changed2, -1, "tir.am.ui.ConfigSheet.<anonymous> (RootScreen.kt:768)");
                    }
                    ButtonKt.TextButton(onDismiss, null, false, null, null, null, null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8558getLambda9$app_debug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8549getLambda10$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1435436327, true, new C23232(st, runner, settings, onSettingsChange, ctx), $composer3, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 9) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.ConfigSheet$lambda$35(runner, settings, onSettingsChange, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$ConfigSheet$2 */
    /* JADX INFO: compiled from: RootScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23232 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Function1<TiramisuSettings, Unit> $onSettingsChange;
        final /* synthetic */ Runner $runner;
        final /* synthetic */ TiramisuSettings $settings;
        final /* synthetic */ tir.am.update.Updater.State $st;

        /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$ConfigSheet$2$WhenMappings */
        /* JADX INFO: compiled from: RootScreen.kt */
        @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[tir.am.update.Updater.State.values().length];
                try {
                    iArr[tir.am.update.Updater.State.AVAILABLE.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[tir.am.update.Updater.State.DOWNLOADING.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[tir.am.update.Updater.State.INSTALLING.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[tir.am.update.Updater.State.CHECKING.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C23232(tir.am.update.Updater.State state, Runner runner, TiramisuSettings tiramisuSettings, Function1<? super TiramisuSettings, Unit> function1, Context context) {
            this.$st = state;
            this.$runner = runner;
            this.$settings = tiramisuSettings;
            this.$onSettingsChange = function1;
            this.$ctx = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Object value$iv;
            Function0<ComposeUiNode> function4;
            Object value$iv2;
            Function0<ComposeUiNode> function5;
            long jM3967copywmQWz5c;
            Object value$iv3;
            long jM3967copywmQWz5c2;
            Object value$iv4;
            Object value$iv5;
            ComposerKt.sourceInformation($composer, "C632@24340L7666:RootScreen.kt#n1u41n");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435436327, $changed, -1, "tir.am.ui.ConfigSheet.<anonymous> (RootScreen.kt:632)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(14));
            tir.am.update.Updater.State state = this.$st;
            Runner runner = this.$runner;
            final TiramisuSettings tiramisuSettings = this.$settings;
            final Function1<TiramisuSettings, Unit> function6 = this.$onSettingsChange;
            Context context = this.$ctx;
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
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
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -2127850119, "C633@24452L10,634@24518L11,633@24416L131,635@24564L953,655@25579L10,656@25645L11,655@25534L140,657@25691L1370,681@27078L692,696@27825L10,697@27891L11,696@27787L133,698@27937L1978,738@30458L10,739@30524L11,738@30420L133,740@30570L1373,764@31960L32:RootScreen.kt#n1u41n");
            TextKt.m2502Text4IGK_g("theme", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
            String str = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            int i4 = 0;
            String str2 = "C101@5126L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            String str3 = "C:RootScreen.kt#n1u41n";
            ComposerKt.sourceInformationMarkerStart($composer, 1230188602, "C:RootScreen.kt#n1u41n");
            $composer.startReplaceGroup(1979346556);
            ComposerKt.sourceInformation($composer, "*648@25262L188,638@24761L716");
            Iterable $this$forEach$iv = ThemeKt.getTiraPalettes();
            Iterator it = $this$forEach$iv.iterator();
            while (true) {
                Modifier materialized$iv$iv3 = materialized$iv$iv2;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv = it.next();
                int i6 = i4;
                final TiraPalette pal = (TiraPalette) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                Runner runner2 = runner;
                boolean selected = Intrinsics.areEqual(pal.getId(), tiramisuSettings.getTheme());
                Context context2 = context;
                tir.am.update.Updater.State state2 = state;
                Modifier modifierM365backgroundbw27NRU$default = BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(30)), RoundedCornerShapeKt.getCircleShape()), pal.m8662getPrimary0d7_KjU(), null, 2, null);
                float fM6428constructorimpl = C1670Dp.m6428constructorimpl(2);
                Color.Companion companion = Color.INSTANCE;
                long jM4006getWhite0d7_KjU = selected ? companion.m4006getWhite0d7_KjU() : companion.m4004getTransparent0d7_KjU();
                String str4 = str2;
                String str5 = str3;
                Modifier modifierM376borderxT4_qwU = BorderKt.m376borderxT4_qwU(modifierM365backgroundbw27NRU$default, fM6428constructorimpl, jM4006getWhite0d7_KjU, RoundedCornerShapeKt.getCircleShape());
                $composer.startReplaceGroup(-1284589524);
                ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function6) | $composer.changed(tiramisuSettings) | $composer.changed(pal);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.C23232.invoke$lambda$18$lambda$3$lambda$2$lambda$1$lambda$0(function6, tiramisuSettings, pal);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv;
                }
                $composer.endReplaceGroup();
                BoxKt.Box(ClickableKt.m398clickableXHw0xAI$default(modifierM376borderxT4_qwU, false, null, null, (Function0) value$iv5, 7, null), $composer, 0);
                str2 = str4;
                materialized$iv$iv2 = materialized$iv$iv3;
                i4 = i6;
                $this$forEach$iv = $this$forEach$iv2;
                runner = runner2;
                context = context2;
                state = state2;
                str3 = str5;
            }
            String str6 = str3;
            final tir.am.update.Updater.State state3 = state;
            Runner runner3 = runner;
            final Context context3 = context;
            String str7 = str2;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.m2502Text4IGK_g("boot animation", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            int $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            String str8 = str7;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str8);
            int i8 = ((48 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2418_u24lambda_u247 = RowScopeInstance.INSTANCE;
            String str9 = str6;
            ComposerKt.sourceInformationMarkerStart($composer, 1231319513, str9);
            $composer.startReplaceGroup(1979384525);
            ComposerKt.sourceInformation($composer, "*665@26246L11,669@26477L50,670@26555L466,660@25943L1078");
            Iterable $this$forEach$iv3 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to("old_quest", "old quest"), TuplesKt.m79to("tiramisu", "tiramisu")});
            int $i$f$forEach = 0;
            for (Object element$iv2 : $this$forEach$iv3) {
                Pair pair = (Pair) element$iv2;
                final String id = (String) pair.component1();
                Iterable $this$forEach$iv4 = $this$forEach$iv3;
                final String label = (String) pair.component2();
                int $i$f$forEach2 = $i$f$forEach;
                final boolean selected2 = Intrinsics.areEqual(tiramisuSettings.getBootAnim(), id);
                RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                if (selected2) {
                    jM3967copywmQWz5c2 = ThemeKt.getTiraCaramelDim();
                } else {
                    long tiraCard = ThemeKt.getTiraCard();
                    jM3967copywmQWz5c2 = Color.m3967copywmQWz5c(tiraCard, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCard) : 0.6f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCard) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCard) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCard) : 0.0f);
                }
                long j = jM3967copywmQWz5c2;
                int $i$f$Layout2 = $i$f$Layout;
                RowScope $this$invoke_u24lambda_u2418_u24lambda_u248 = $this$invoke_u24lambda_u2418_u24lambda_u247;
                float fM6428constructorimpl2 = C1670Dp.m6428constructorimpl(1);
                String str10 = str9;
                long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant();
                String str11 = str8;
                String str12 = str;
                BorderStroke borderStrokeM392BorderStrokecXLIe8U = BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl2, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.4f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f));
                Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                $composer.startReplaceGroup(-1284550782);
                ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(function6) | $composer.changed(tiramisuSettings) | $composer.changed(id);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.C23232.invoke$lambda$18$lambda$7$lambda$6$lambda$5$lambda$4(function6, tiramisuSettings, id);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv2;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) value$iv4, 7, null), RoundedCornerShape, j, 0L, 0.0f, 0.0f, borderStrokeM392BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(-530766134, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$1$2$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C673@26691L10,671@26585L410:RootScreen.kt#n1u41n");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-530766134, $changed2, -1, "tir.am.ui.ConfigSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootScreen.kt:671)");
                        }
                        TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium();
                        $composer2.startReplaceGroup(-1243370370);
                        ComposerKt.sourceInformation($composer2, "675@26838L11");
                        long jColor = selected2 ? ColorKt.Color(4280555272L) : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer2.endReplaceGroup();
                        TextKt.m2502Text4IGK_g(label, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14), C1670Dp.m6428constructorimpl(7)), jColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, $composer2, 48, 0, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 12582912, 56);
                str = str12;
                str8 = str11;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv3 = $this$forEach$iv4;
                $i$f$Layout = $i$f$Layout2;
                $this$invoke_u24lambda_u2418_u24lambda_u247 = $this$invoke_u24lambda_u2418_u24lambda_u248;
                str9 = str10;
            }
            String str13 = str9;
            String str14 = str;
            String str15 = str8;
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, str14);
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv4 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv4 << 6;
            int $changed$iv$iv$iv4 = ($i$f$Row & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor4;
                $composer.createNode(function3);
            } else {
                function3 = constructor4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str15);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1232828159, "C688@27424L10,689@27494L11,686@27317L228,693@27674L55,691@27566L186:RootScreen.kt#n1u41n");
            TextKt.m2502Text4IGK_g("mount boot animation", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            boolean bootAnimMount = tiramisuSettings.getBootAnimMount();
            $composer.startReplaceGroup(1979442344);
            ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(function6) | $composer.changed(tiramisuSettings);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RootScreenKt.C23232.invoke$lambda$18$lambda$10$lambda$9$lambda$8(function6, tiramisuSettings, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            $composer.endReplaceGroup();
            SwitchKt.Switch(bootAnimMount, (Function1) value$iv, null, null, false, null, null, $composer, 0, 124);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.m2502Text4IGK_g("updates", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, str14);
            Modifier modifier$iv4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv5 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor5;
                $composer.createNode(function4);
            } else {
                function4 = constructor5;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3462constructorimpl($composer);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str15);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            int i12 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1233631741, "C701@28126L545,714@28952L165,718@29141L756,700@28084L1813:RootScreen.kt#n1u41n");
            $composer.startReplaceGroup(1979457298);
            ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(state3) | $composer.changedInstance(context3);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.C23232.invoke$lambda$18$lambda$13$lambda$12$lambda$11(state3, context3);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            Function0 function7 = (Function0) value$iv2;
            $composer.endReplaceGroup();
            Function1<TiramisuSettings, Unit> function8 = function6;
            ButtonKt.Button(function7, null, (state3 == tir.am.update.Updater.State.DOWNLOADING || state3 == tir.am.update.Updater.State.INSTALLING || state3 == tir.am.update.Updater.State.CHECKING) ? false : true, null, ButtonDefaults.INSTANCE.m1617buttonColorsro_MJ88(ColorKt.Color(4290350942L), ColorKt.Color(4280555272L), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1148735434, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$1$4$2

                /* JADX INFO: compiled from: RootScreen.kt */
                @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[tir.am.update.Updater.State.values().length];
                        try {
                            iArr[tir.am.update.Updater.State.IDLE.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.CHECKING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.LATEST.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.AVAILABLE.ordinal()] = 4;
                        } catch (NoSuchFieldError e4) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.DOWNLOADING.ordinal()] = 5;
                        } catch (NoSuchFieldError e5) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.INSTALLING.ordinal()] = 6;
                        } catch (NoSuchFieldError e6) {
                        }
                        try {
                            iArr[tir.am.update.Updater.State.ERROR.ordinal()] = 7;
                        } catch (NoSuchFieldError e7) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer2, int $changed2) {
                    String str16;
                    String label2;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer2, "C727@29852L10,719@29167L708:RootScreen.kt#n1u41n");
                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1148735434, $changed2, -1, "tir.am.ui.ConfigSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootScreen.kt:719)");
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[state3.ordinal()]) {
                        case 1:
                            str16 = "check for updates";
                            break;
                        case 2:
                            str16 = "checking...";
                            break;
                        case 3:
                            str16 = "up to date";
                            break;
                        case 4:
                            tir.p008am.update.Updater.Release release = tir.p008am.update.Updater.INSTANCE.getRelease();
                            if (release == null || (label2 = release.getLabel()) == null) {
                                label2 = "";
                            }
                            str16 = "install " + label2;
                            break;
                        case 5:
                            str16 = "downloading...";
                            break;
                        case 6:
                            str16 = "installing...";
                            break;
                        case 7:
                            str16 = "retry";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    TextKt.m2502Text4IGK_g(str16, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium(), $composer2, 0, 0, 65534);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 805306368, 490);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(485718409);
            ComposerKt.sourceInformation($composer, "735@30287L10,736@30356L11,734@30205L180");
            if ((!StringsKt.isBlank(tir.p008am.update.Updater.INSTANCE.getMessage())) && (state3 == tir.am.update.Updater.State.AVAILABLE || state3 == tir.am.update.Updater.State.ERROR || state3 == tir.am.update.Updater.State.DOWNLOADING)) {
                TextKt.m2502Text4IGK_g(tir.p008am.update.Updater.INSTANCE.getMessage(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
            }
            $composer.endReplaceGroup();
            TextKt.m2502Text4IGK_g("exploit", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, str14);
            Modifier modifier$iv5 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv6 = (48 << 3) & 112;
            int $i$f$Layout3 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function5 = constructor6;
                $composer.createNode(function5);
            } else {
                function5 = constructor6;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3462constructorimpl($composer);
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, str15);
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1236159574, str13);
            $composer.startReplaceGroup(1979540439);
            ComposerKt.sourceInformation($composer, "*748@31123L11,752@31354L55,753@31437L466,743@30820L1083");
            Iterable $this$forEach$iv5 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, DebugKt.DEBUG_PROPERTY_VALUE_AUTO), TuplesKt.m79to("fugu", "tiramisu-qpro-2")});
            int $i$f$forEach3 = 0;
            Iterator it2 = $this$forEach$iv5.iterator();
            while (it2.hasNext()) {
                Object element$iv3 = it2.next();
                Pair pair2 = (Pair) element$iv3;
                Iterable $this$forEach$iv6 = $this$forEach$iv5;
                final String id2 = (String) pair2.component1();
                int $i$f$forEach4 = $i$f$forEach3;
                final String label2 = (String) pair2.component2();
                Iterator it3 = it2;
                final boolean selected3 = Intrinsics.areEqual(tiramisuSettings.getExploitChoice(), id2);
                RoundedCornerShape RoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                if (selected3) {
                    jM3967copywmQWz5c = ThemeKt.getTiraCaramelDim();
                } else {
                    long tiraCard2 = ThemeKt.getTiraCard();
                    jM3967copywmQWz5c = Color.m3967copywmQWz5c(tiraCard2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCard2) : 0.6f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCard2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCard2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCard2) : 0.0f);
                }
                long j2 = jM3967copywmQWz5c;
                Alignment.Vertical verticalAlignment$iv4 = verticalAlignment$iv3;
                MeasurePolicy measurePolicy$iv7 = measurePolicy$iv6;
                float fM6428constructorimpl3 = C1670Dp.m6428constructorimpl(1);
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int $changed$iv$iv7 = $changed$iv$iv6;
                int $changed$iv$iv8 = MaterialTheme.$stable;
                long jM1718getOutlineVariant0d7_KjU2 = materialTheme.getColorScheme($composer, $changed$iv$iv8).getOutlineVariant();
                BorderStroke borderStrokeM392BorderStrokecXLIe8U2 = BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl3, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU2) : 0.4f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f));
                Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                $composer.startReplaceGroup(-1284394713);
                ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
                final Function1<TiramisuSettings, Unit> function9 = function8;
                boolean invalid$iv5 = $composer.changed(function9) | $composer.changed(tiramisuSettings) | $composer.changed(id2);
                int $i$f$Layout4 = $i$f$Layout3;
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootScreenKt.C23232.invoke$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(function9, tiramisuSettings, id2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv5;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(modifierClip2, false, null, null, (Function0) value$iv3, 7, null), RoundedCornerShape2, j2, 0L, 0.0f, 0.0f, borderStrokeM392BorderStrokecXLIe8U2, ComposableLambdaKt.rememberComposableLambda(-1376236569, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.RootScreenKt$ConfigSheet$2$1$5$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C756@31573L10,754@31467L410:RootScreen.kt#n1u41n");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1376236569, $changed2, -1, "tir.am.ui.ConfigSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RootScreen.kt:754)");
                        }
                        TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium();
                        $composer2.startReplaceGroup(-1243214146);
                        ComposerKt.sourceInformation($composer2, "758@31720L11");
                        long jColor = selected3 ? ColorKt.Color(4280555272L) : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer2.endReplaceGroup();
                        TextKt.m2502Text4IGK_g(label2, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14), C1670Dp.m6428constructorimpl(7)), jColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, $composer2, 48, 0, 65528);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 12582912, 56);
                function8 = function9;
                $this$forEach$iv5 = $this$forEach$iv6;
                $i$f$forEach3 = $i$f$forEach4;
                it2 = it3;
                verticalAlignment$iv3 = verticalAlignment$iv4;
                measurePolicy$iv6 = measurePolicy$iv7;
                $changed$iv$iv6 = $changed$iv$iv7;
                $i$f$Layout3 = $i$f$Layout4;
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            RootScreenKt.ExploitDropdown(runner3, $composer, Runner.$stable);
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
        public static final Unit invoke$lambda$18$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onSettingsChange, TiramisuSettings $settings, TiraPalette $pal) {
            $onSettingsChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : $pal.getId(), (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            ThemeKt.applyTiraTheme($pal.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$7$lambda$6$lambda$5$lambda$4(Function1 $onSettingsChange, TiramisuSettings $settings, String $id) {
            $onSettingsChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : $id, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$10$lambda$9$lambda$8(Function1 $onSettingsChange, TiramisuSettings $settings, boolean it) {
            $onSettingsChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : it, (767 & 512) != 0 ? $settings.exploitChoice : null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$13$lambda$12$lambda$11(tir.am.update.Updater.State $st, Context $ctx) {
            switch (WhenMappings.$EnumSwitchMapping$0[$st.ordinal()]) {
                case 1:
                    tir.p008am.update.Updater.INSTANCE.downloadAndInstall($ctx);
                    break;
                case 2:
                case 3:
                case 4:
                    break;
                default:
                    tir.p008am.update.Updater.check$default(tir.p008am.update.Updater.INSTANCE, $ctx, null, 2, null);
                    break;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(Function1 $onSettingsChange, TiramisuSettings $settings, String $id) {
            $onSettingsChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : $id));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExploitDropdown(final Runner runner, Composer $composer, final int $changed) {
        Object value$iv;
        Function0<ComposeUiNode> function0;
        Object value$iv2;
        Composer $composer2 = $composer.startRestartGroup(2035360975);
        ComposerKt.sourceInformation($composer2, "C(ExploitDropdown)775@32200L34,782@32478L2368:RootScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(runner) : $composer2.changedInstance(runner) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2035360975, $dirty, -1, "tir.am.ui.ExploitDropdown (RootScreen.kt:774)");
            }
            $composer2.startReplaceGroup(-95019499);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final MutableState open$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            String device = runner.getHeadsetLabel();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.m79to("tiramisu", Boolean.valueOf(Intrinsics.areEqual(device, "Quest 3") || Intrinsics.areEqual(device, "Quest 3S")));
            pairArr[1] = TuplesKt.m79to("tiramisu-q2", Boolean.valueOf(Intrinsics.areEqual(device, "Quest 2")));
            pairArr[2] = TuplesKt.m79to("tiramisu-qpro", Boolean.valueOf(Intrinsics.areEqual(device, "Quest Pro")));
            List exploits = CollectionsKt.listOf((Object[]) pairArr);
            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -923899227, "C786@32648L11,789@32801L15,783@32492L1081,811@33683L16,812@33711L1129,809@33609L1231:RootScreen.kt#n1u41n");
            RoundedCornerShape RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            long tiraCard = ThemeKt.getTiraCard();
            long jM3967copywmQWz5c = Color.m3967copywmQWz5c(tiraCard, (14 & 1) != 0 ? Color.m3971getAlphaimpl(tiraCard) : 0.6f, (14 & 2) != 0 ? Color.m3975getRedimpl(tiraCard) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(tiraCard) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(tiraCard) : 0.0f);
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            BorderStroke borderStrokeM392BorderStrokecXLIe8U = BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.4f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f));
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            $composer2.startReplaceGroup(-1138174303);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
            Object value$iv3 = $composer2.rememberedValue();
            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.ExploitDropdown$lambda$43$lambda$40$lambda$39(open$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
            }
            $composer2.endReplaceGroup();
            SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) value$iv3, 7, null), RoundedCornerShape, jM3967copywmQWz5c, 0L, 0.0f, 0.0f, borderStrokeM392BorderStrokecXLIe8U, ComposableSingletons$RootScreenKt.INSTANCE.m8550getLambda11$app_debug(), $composer2, 12582912, 56);
            boolean zExploitDropdown$lambda$37 = ExploitDropdown$lambda$37(open$delegate);
            $composer2.startReplaceGroup(-1138146078);
            ComposerKt.sourceInformation($composer2, "CC(remember):RootScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootScreenKt.ExploitDropdown$lambda$43$lambda$42$lambda$41(open$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer2.endReplaceGroup();
            AndroidMenu_androidKt.m1572DropdownMenuIlH_yew(zExploitDropdown$lambda$37, (Function0) value$iv2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(402261764, true, new RootScreenKt$ExploitDropdown$1$3(exploits, open$delegate), $composer2, 54), $composer2, 48, 48, 2044);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.RootScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootScreenKt.ExploitDropdown$lambda$44(runner, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ExploitDropdown$lambda$37(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExploitDropdown$lambda$38(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploitDropdown$lambda$43$lambda$40$lambda$39(MutableState $open$delegate) {
        ExploitDropdown$lambda$38($open$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploitDropdown$lambda$43$lambda$42$lambda$41(MutableState $open$delegate) {
        ExploitDropdown$lambda$38($open$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deviceLabel() {
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        String device = StringsKt.trim((CharSequence) DEVICE).toString();
        String PRODUCT = Build.PRODUCT;
        Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
        String product = StringsKt.trim((CharSequence) PRODUCT).toString();
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String model = StringsKt.trim((CharSequence) MODEL).toString();
        if (product.length() > device.length() && StringsKt.startsWith(product, device, true)) {
            return product;
        }
        if (!(!StringsKt.isBlank(model)) || StringsKt.equals(model, device, true)) {
            return StringsKt.isBlank(device) ^ true ? device : EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return model + " (" + device + ")";
    }
}
