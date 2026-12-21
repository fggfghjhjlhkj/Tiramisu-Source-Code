package tir.p008am.p009ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.TiramisuSettings;
import tir.p008am.root.AdbBin;
import tir.p008am.root.AdbWifi;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: AdbScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\t\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\nX\u008a\u008e\u0002"}, m72d2 = {"AdbScreen", "", "settings", "Ltir/am/TiramisuSettings;", "(Ltir/am/TiramisuSettings;Landroidx/compose/runtime/Composer;I)V", "app_debug", "rooted", "", "paired", "serial", "", "endpoints", "", "Ltir/am/root/AdbWifi$Endpoint;", "code", "busy", "note"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class AdbScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdbScreen$lambda$56(TiramisuSettings tiramisuSettings, int i, Composer composer, int i2) {
        AdbScreen(tiramisuSettings, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x076d  */
    /* JADX WARN: Code duplicated, block: B:119:0x077f  */
    /* JADX WARN: Code duplicated, block: B:130:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:174:0x0b6b  */
    public static final void AdbScreen(final TiramisuSettings settings, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        Object value$iv9;
        Object value$iv10;
        MutableState paired$delegate;
        Object obj;
        Object obj2;
        Composer $composer2;
        String str;
        final MutableState code$delegate;
        String str2;
        Function0<ComposeUiNode> function0;
        String str3;
        String str4;
        boolean invalid$iv;
        Object value$iv11;
        boolean z;
        final SharedPreferences prefs;
        boolean invalid$iv2;
        final MutableState paired$delegate2;
        Object value$iv12;
        Function0<ComposeUiNode> function1;
        Object value$iv13;
        String str5;
        Function0<ComposeUiNode> function2;
        MeasurePolicy measurePolicy$iv;
        Object value$iv14;
        boolean invalid$iv3;
        final MutableState paired$delegate3;
        Object value$iv15;
        final SharedPreferences prefs2;
        boolean invalid$iv4;
        Object value$iv16;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Composer $composer3 = $composer.startRestartGroup(-249951808);
        ComposerKt.sourceInformation($composer3, "C(AdbScreen)43@1632L7,44@1656L65,46@1741L51,47@1811L62,48@1892L42,49@1956L64,50@2037L31,51@2085L34,52@2136L42,53@2193L66,60@2391L39,71@2685L124,71@2664L145,145@5511L148,145@5488L171,176@6517L21,173@6426L3870:AdbScreen.kt#n1u41n");
        if (($changed & 1) == 0 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-249951808, $changed, -1, "tir.am.ui.AdbScreen (AdbScreen.kt:42)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-1208408861);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = context.getSharedPreferences("tiramisu_settings", 0);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            SharedPreferences prefs3 = (SharedPreferences) value$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208406155);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Runner.INSTANCE.getInstance().getRooted()), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableState rooted$delegate = (MutableState) value$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208403904);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(prefs3.getBoolean("paired", false)), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            final MutableState paired$delegate4 = (MutableState) value$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208401332);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            final MutableState serial$delegate = (MutableState) value$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208399262);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer3.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            final MutableState endpoints$delegate = (MutableState) value$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208396703);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            MutableState mutableState = (MutableState) value$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208395164);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv7;
            }
            final MutableState busy$delegate = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208393524);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv8;
            }
            final MutableState note$delegate = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208391676);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv9;
            }
            final SnapshotStateList log = (SnapshotStateList) value$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1208385367);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv10 = new AdbWifi.Discovery(context);
                $composer3.updateRememberedValue(value$iv10);
            } else {
                value$iv10 = it$iv10;
            }
            AdbWifi.Discovery discovery = (AdbWifi.Discovery) value$iv10;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1208375874);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changedInstance(discovery) | $composer3.changedInstance(context);
            Object value$iv17 = $composer3.rememberedValue();
            if (invalid$iv5 || value$iv17 == Composer.INSTANCE.getEmpty()) {
                paired$delegate = null;
                value$iv17 = new AdbScreenKt$AdbScreen$1$1(discovery, endpoints$delegate, context, serial$delegate, rooted$delegate, null);
                $composer3.updateRememberedValue(value$iv17);
            } else {
                paired$delegate = null;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv17, $composer3, 6);
            Iterable $this$firstOrNull$iv = AdbScreen$lambda$11(endpoints$delegate);
            Iterator it = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = paired$delegate;
                    break;
                }
                Object element$iv = it.next();
                if (((AdbWifi.Endpoint) element$iv).getPairing()) {
                    obj = element$iv;
                    break;
                }
            }
            AdbWifi.Endpoint pairEp = (AdbWifi.Endpoint) obj;
            Iterable $this$firstOrNull$iv2 = AdbScreen$lambda$11(endpoints$delegate);
            Iterator it2 = $this$firstOrNull$iv2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = paired$delegate;
                    break;
                }
                Object element$iv2 = it2.next();
                if (!((AdbWifi.Endpoint) element$iv2).getPairing()) {
                    obj2 = element$iv2;
                    break;
                }
            }
            AdbWifi.Endpoint connectEp = (AdbWifi.Endpoint) obj2;
            Boolean boolValueOf = Boolean.valueOf(AdbScreen$lambda$5(paired$delegate4));
            $composer3.startReplaceGroup(-1208285418);
            ComposerKt.sourceInformation($composer3, "CC(remember):AdbScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changedInstance(context);
            Object value$iv18 = $composer3.rememberedValue();
            if (invalid$iv6 || value$iv18 == Composer.INSTANCE.getEmpty()) {
                value$iv18 = new AdbScreenKt$AdbScreen$2$1(serial$delegate, paired$delegate4, busy$delegate, note$delegate, context, endpoints$delegate, log, rooted$delegate, null);
                $composer3.updateRememberedValue(value$iv18);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv18, $composer3, 0);
            Modifier modifier$iv = PaddingKt.m810padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, r12, paired$delegate), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null), C1670Dp.m6428constructorimpl(20));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(14));
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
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
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            Composer $composer4 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer4, -453465468, "C180@6690L10,180@6644L131,184@6828L6,185@6877L11,186@6915L616,183@6785L746,265@10045L29,266@10083L207:AdbScreen.kt#n1u41n");
            TextKt.m2502Text4IGK_g("adb & boot root", (Modifier) null, Color.INSTANCE.m4006getWhite0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleLarge(), $composer4, 196998, 0, 65498);
            $composer2 = $composer3;
            SurfaceKt.m2352SurfaceT9BRK9s(null, MaterialTheme.INSTANCE.getShapes($composer4, MaterialTheme.$stable).getMedium(), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurfaceVariant(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(528430993, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.AdbScreenKt$AdbScreen$3$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer5, int $changed2) {
                    Function0<ComposeUiNode> function3;
                    String str6;
                    ComposerKt.sourceInformation($composer5, "C187@6929L592:AdbScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer5.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(528430993, $changed2, -1, "tir.am.ui.AdbScreen.<anonymous>.<anonymous> (AdbScreen.kt:187)");
                        }
                        Modifier modifier$iv2 = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(6));
                        MutableState<String> mutableState2 = serial$delegate;
                        MutableState<Boolean> mutableState3 = paired$delegate4;
                        ComposerKt.sourceInformationMarkerStart($composer5, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer5, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv2 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer5, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer5, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer5.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer5.startReusableNode();
                        if ($composer5.getInserting()) {
                            function3 = constructor2;
                            $composer5.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer5.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer5);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer5, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i4 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer5, 798681710, "C199@7425L10,193@7133L374:AdbScreen.kt#n1u41n");
                        if (AdbScreenKt.AdbScreen$lambda$8(mutableState2) != null) {
                            str6 = "headset connected";
                        } else {
                            str6 = AdbScreenKt.AdbScreen$lambda$5(mutableState3) ? "paired, waiting for the headset to come online" : "not paired yet";
                        }
                        TextKt.m2502Text4IGK_g(str6, (Modifier) null, Color.INSTANCE.m4006getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer5, MaterialTheme.$stable).getTitleMedium(), $composer5, 384, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        $composer5.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer5.skipToGroupEnd();
                }
            }, $composer4, 54), $composer4, 12582912, 121);
            if (AdbScreen$lambda$5(paired$delegate4)) {
                $composer$iv = $composer$iv;
                str = r4;
                code$delegate = mutableState;
                $composer4.startReplaceGroup(-451201973);
                ComposerKt.sourceInformation($composer4, "237@9037L510");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                str2 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer4, 693286680, str2);
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function0 = constructor2;
                    $composer4.createNode(function0);
                } else {
                    function0 = constructor2;
                    $composer4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer4);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                } else {
                    str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    str4 = "C101@5126L9:Row.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, str4);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -473614626, "C238@9129L17,238@9183L92,238@9112L163,241@9317L153,241@9292L241:AdbScreen.kt#n1u41n");
                    $composer4.startReplaceGroup(261816913);
                    ComposerKt.sourceInformation($composer4, str);
                    invalid$iv = $composer4.changedInstance(context);
                    $composer4 = $composer4;
                    Object it$iv11 = $composer4.rememberedValue();
                    if (!invalid$iv || it$iv11 == Composer.INSTANCE.getEmpty()) {
                        value$iv11 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdbScreenKt.AdbScreen$lambda$55$lambda$50$lambda$47$lambda$46(busy$delegate, note$delegate, context, endpoints$delegate, log, serial$delegate, rooted$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv11);
                    } else {
                        value$iv11 = it$iv11;
                    }
                    Function0 function3 = (Function0) value$iv11;
                    $composer4.endReplaceGroup();
                    if (AdbScreen$lambda$17(busy$delegate) && AdbScreen$lambda$8(serial$delegate) == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ButtonKt.Button(function3, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(901232814, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.AdbScreenKt$AdbScreen$3$4$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope Button, Composer $composer5, int $changed2) {
                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                            ComposerKt.sourceInformation($composer5, "C239@9205L52:AdbScreen.kt#n1u41n");
                            if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(901232814, $changed2, -1, "tir.am.ui.AdbScreen.<anonymous>.<anonymous>.<anonymous> (AdbScreen.kt:239)");
                                }
                                TextKt.m2502Text4IGK_g(AdbScreenKt.AdbScreen$lambda$8(serial$delegate) != null ? "connected" : "connect", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer5.skipToGroupEnd();
                        }
                    }, $composer4, 54), $composer4, 805306368, 506);
                    $composer4.startReplaceGroup(261823065);
                    ComposerKt.sourceInformation($composer4, str);
                    prefs = prefs3;
                    invalid$iv2 = $composer4.changedInstance(prefs);
                    Object it$iv12 = $composer4.rememberedValue();
                    if (!invalid$iv2 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                        paired$delegate2 = paired$delegate4;
                        value$iv12 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdbScreenKt.AdbScreen$lambda$55$lambda$50$lambda$49$lambda$48(prefs, paired$delegate2, code$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv12);
                    } else {
                        value$iv12 = it$iv12;
                        paired$delegate2 = paired$delegate4;
                    }
                    $composer4.endReplaceGroup();
                    ButtonKt.OutlinedButton((Function0) value$iv12, null, false, null, null, null, null, null, null, ComposableSingletons$AdbScreenKt.INSTANCE.m8545getLambda3$app_debug(), $composer4, 805306368, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endReplaceGroup();
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                str4 = "C101@5126L9:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer4, -407840262, str4);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -473614626, "C238@9129L17,238@9183L92,238@9112L163,241@9317L153,241@9292L241:AdbScreen.kt#n1u41n");
                $composer4.startReplaceGroup(261816913);
                ComposerKt.sourceInformation($composer4, str);
                invalid$iv = $composer4.changedInstance(context);
                $composer4 = $composer4;
                Object it$iv13 = $composer4.rememberedValue();
                if (invalid$iv) {
                }
                value$iv11 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdbScreenKt.AdbScreen$lambda$55$lambda$50$lambda$47$lambda$46(busy$delegate, note$delegate, context, endpoints$delegate, log, serial$delegate, rooted$delegate);
                    }
                };
                $composer4.updateRememberedValue(value$iv11);
                Function0 function4 = (Function0) value$iv11;
                $composer4.endReplaceGroup();
                if (AdbScreen$lambda$17(busy$delegate)) {
                    z = false;
                } else {
                    z = false;
                }
                ButtonKt.Button(function4, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(901232814, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.AdbScreenKt$AdbScreen$3$4$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope Button, Composer $composer5, int $changed2) {
                        Intrinsics.checkNotNullParameter(Button, "$this$Button");
                        ComposerKt.sourceInformation($composer5, "C239@9205L52:AdbScreen.kt#n1u41n");
                        if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(901232814, $changed2, -1, "tir.am.ui.AdbScreen.<anonymous>.<anonymous>.<anonymous> (AdbScreen.kt:239)");
                            }
                            TextKt.m2502Text4IGK_g(AdbScreenKt.AdbScreen$lambda$8(serial$delegate) != null ? "connected" : "connect", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer5.skipToGroupEnd();
                    }
                }, $composer4, 54), $composer4, 805306368, 506);
                $composer4.startReplaceGroup(261823065);
                ComposerKt.sourceInformation($composer4, str);
                prefs = prefs3;
                invalid$iv2 = $composer4.changedInstance(prefs);
                Object it$iv14 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    paired$delegate2 = paired$delegate4;
                    value$iv12 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdbScreenKt.AdbScreen$lambda$55$lambda$50$lambda$49$lambda$48(prefs, paired$delegate2, code$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv12);
                } else {
                    paired$delegate2 = paired$delegate4;
                    value$iv12 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdbScreenKt.AdbScreen$lambda$55$lambda$50$lambda$49$lambda$48(prefs, paired$delegate2, code$delegate);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv12);
                }
                $composer4.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv12, null, false, null, null, null, null, null, null, ComposableSingletons$AdbScreenKt.INSTANCE.m8545getLambda3$app_debug(), $composer4, 805306368, 510);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-452630422);
                ComposerKt.sourceInformation($composer4, "206@7620L10,206@7568L146,214@8048L10,208@7727L445,218@8185L622,232@8886L17,232@8861L132");
                TextKt.m2502Text4IGK_g("pair with the headset", (Modifier) null, Color.INSTANCE.m4006getWhite0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleMedium(), $composer4, 196998, 0, 65498);
                if (pairEp != null) {
                    str5 = "headset found, type the code below";
                } else {
                    str5 = connectEp != null ? "headset reachable, no pairing needed" : "searching for the headset, open Pair device on it";
                }
                TextKt.m2502Text4IGK_g(str5, (Modifier) null, Color.INSTANCE.m4006getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 384, 0, 65466);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function2 = constructor3;
                    $composer4.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer4);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv = measurePolicy$iv4;
                } else {
                    measurePolicy$iv = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i8 = ((432 >> 6) & 112) | 6;
                    RowScope $this$AdbScreen_u24lambda_u2455_u24lambda_u2443 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -474375614, "C222@8433L51,220@8344L296,227@8674L20,227@8713L80,227@8657L136:AdbScreen.kt#n1u41n");
                    String strAdbScreen$lambda$14 = AdbScreen$lambda$14(mutableState);
                    Modifier modifierWeight$default = RowScope.weight$default($this$AdbScreen_u24lambda_u2455_u24lambda_u2443, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer4.startReplaceGroup(261794675);
                    str = "CC(remember):AdbScreen.kt#9igjgp";
                    ComposerKt.sourceInformation($composer4, str);
                    value$iv14 = $composer4.rememberedValue();
                    if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                        code$delegate = mutableState;
                        value$iv14 = new Function1() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return AdbScreenKt.AdbScreen$lambda$55$lambda$43$lambda$40$lambda$39(code$delegate, (String) obj3);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv14);
                    } else {
                        code$delegate = mutableState;
                    }
                    $composer4.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strAdbScreen$lambda$14, (Function1<? super String, Unit>) value$iv14, modifierWeight$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$AdbScreenKt.INSTANCE.m8543getLambda1$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer4, 1572912, 12582912, 0, 8257464);
                    $composer4.startReplaceGroup(261802356);
                    ComposerKt.sourceInformation($composer4, str);
                    invalid$iv3 = $composer4.changedInstance(context) | $composer4.changedInstance(prefs3);
                    Object it$iv15 = $composer4.rememberedValue();
                    if (!invalid$iv3 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                        paired$delegate3 = paired$delegate4;
                        prefs2 = prefs3;
                        final MutableState mutableState2 = code$delegate;
                        value$iv15 = new Function0() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdbScreenKt.AdbScreen$lambda$55$lambda$43$lambda$42$lambda$41(endpoints$delegate, note$delegate, mutableState2, busy$delegate, context, prefs2, log, paired$delegate3, serial$delegate, rooted$delegate);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv15);
                    } else {
                        prefs2 = prefs3;
                        paired$delegate3 = paired$delegate4;
                        value$iv15 = it$iv15;
                    }
                    
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x086f: INVOKE (r7v98 ?? I:??[OBJECT, ARRAY]) INTERFACE call: androidx.compose.runtime.Composer.endReplaceGroup():void A[MD:():void (m)] in method: tir.am.ui.AdbScreenKt.AdbScreen(tir.am.TiramisuSettings, androidx.compose.runtime.Composer, int):void, file: classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v98 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 3735
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: tir.p008am.p009ui.AdbScreenKt.AdbScreen(tir.am.TiramisuSettings, androidx.compose.runtime.Composer, int):void");
                }

                private static final boolean AdbScreen$lambda$2(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                private static final void AdbScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean AdbScreen$lambda$5(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                private static final void AdbScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final String AdbScreen$lambda$8(MutableState<String> mutableState) {
                    MutableState<String> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                private static final List<AdbWifi.Endpoint> AdbScreen$lambda$11(MutableState<List<AdbWifi.Endpoint>> mutableState) {
                    MutableState<List<AdbWifi.Endpoint>> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                private static final String AdbScreen$lambda$14(MutableState<String> mutableState) {
                    MutableState<String> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean AdbScreen$lambda$17(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                private static final void AdbScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                private static final String AdbScreen$lambda$20(MutableState<String> mutableState) {
                    MutableState<String> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                private static final void AdbScreen$addLog(SnapshotStateList<String> snapshotStateList, String s) {
                    snapshotStateList.add(0, s);
                    if (snapshotStateList.size() > 8) {
                        snapshotStateList.remove(snapshotStateList.size() - 1);
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void AdbScreen$refreshSerial(final Context context, final MutableState<String> mutableState, final MutableState<Boolean> mutableState2) {
                    new Thread(new Runnable() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AdbScreenKt.AdbScreen$refreshSerial$lambda$24(context, mutableState, mutableState2);
                        }
                    }).start();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void AdbScreen$refreshSerial$lambda$24(Context $context, MutableState $serial$delegate, MutableState $rooted$delegate) {
                    AdbBin.Res d = AdbBin.INSTANCE.devices($context);
                    String s = AdbBin.INSTANCE.firstSerial(d.getOut());
                    $serial$delegate.setValue(s);
                    AdbScreen$lambda$3($rooted$delegate, Runner.INSTANCE.getInstance().suAlive());
                }

                private static final void AdbScreen$pairAndConnect(final MutableState<List<AdbWifi.Endpoint>> mutableState, final MutableState<String> mutableState2, final MutableState<String> mutableState3, final MutableState<Boolean> mutableState4, final Context context, final SharedPreferences prefs, final SnapshotStateList<String> snapshotStateList, final MutableState<Boolean> mutableState5, final MutableState<String> mutableState6, final MutableState<Boolean> mutableState7) {
                    Object element$iv;
                    AdbWifi.Endpoint it;
                    Iterable $this$firstOrNull$iv = AdbScreen$lambda$11(mutableState);
                    Iterator it2 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it2.hasNext()) {
                            element$iv = null;
                            break;
                        } else {
                            element$iv = it2.next();
                            it = (AdbWifi.Endpoint) element$iv;
                        }
                    } while (!it.getPairing());
                    final AdbWifi.Endpoint ep = (AdbWifi.Endpoint) element$iv;
                    if (ep != null) {
                        if (StringsKt.trim((CharSequence) AdbScreen$lambda$14(mutableState3)).toString().length() == 6) {
                            AdbScreen$lambda$18(mutableState4, true);
                            mutableState2.setValue(null);
                            new Thread(new Runnable() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    AdbScreenKt.AdbScreen$pairAndConnect$lambda$32(ep, context, prefs, snapshotStateList, mutableState3, mutableState2, mutableState5, mutableState, mutableState6, mutableState7, mutableState4);
                                }
                            }).start();
                            return;
                        }
                        mutableState2.setValue("type the 6 digit code shown on the headset");
                        return;
                    }
                    mutableState2.setValue("nothing yet, open the pairing dialog on the headset");
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:21:0x0102  */
                /* JADX WARN: Code duplicated, block: B:50:0x0179  */
                public static final void AdbScreen$pairAndConnect$lambda$32(AdbWifi.Endpoint $ep, Context $context, SharedPreferences $prefs, SnapshotStateList $log, MutableState $code$delegate, MutableState $note$delegate, MutableState $paired$delegate, MutableState $endpoints$delegate, MutableState $serial$delegate, MutableState $rooted$delegate, MutableState $busy$delegate) throws Throwable {
                    String message;
                    String target;
                    try {
                        AdbScreen$addLog($log, "pairing to " + $ep.getHost() + ":" + $ep.getPort() + " ...");
                        AdbBin.Res r = AdbBin.INSTANCE.pair($context, $ep.getHost() + ":" + $ep.getPort(), StringsKt.trim((CharSequence) AdbScreen$lambda$14($code$delegate)).toString());
                        AdbScreen$addLog($log, StringsKt.trim((CharSequence) r.getOut()).toString());
                        Object obj = null;
                        if (!StringsKt.contains$default((CharSequence) r.getOut(), (CharSequence) "Successfully paired", false, 2, (Object) null)) {
                            $note$delegate.setValue("pairing did not take, open the dialog again and retry");
                            AdbScreen$lambda$18($busy$delegate, false);
                            return;
                        }
                        boolean z = true;
                        $prefs.edit().putBoolean("paired", true).apply();
                        try {
                            AdbScreen$lambda$6($paired$delegate, true);
                            AdbScreen$addLog($log, "paired - restarting local adb server");
                            AdbBin.INSTANCE.killServer($context);
                            AdbBin.INSTANCE.startServer($context);
                            Iterable $this$firstOrNull$iv = AdbScreen$lambda$11($endpoints$delegate);
                            for (Object element$iv : $this$firstOrNull$iv) {
                                if (!((AdbWifi.Endpoint) element$iv).getPairing()) {
                                    obj = element$iv;
                                    break;
                                }
                            }
                            AdbWifi.Endpoint it = (AdbWifi.Endpoint) obj;
                            if (it != null) {
                                target = it.getHost() + ":" + it.getPort();
                                if (target == null) {
                                    target = "localhost:5555";
                                }
                            } else {
                                target = "localhost:5555";
                            }
                            AdbScreen$addLog($log, "connecting " + target + " ...");
                            AdbBin.Res c = AdbBin.INSTANCE.connect($context, target);
                            String string = StringsKt.trim((CharSequence) c.getOut()).toString();
                            if (string.length() != 0) {
                                z = false;
                            }
                            if (z) {
                                string = "(no output)";
                            }
                            AdbScreen$addLog($log, string);
                            try {
                                try {
                                    AdbScreen$refreshSerial($context, $serial$delegate, $rooted$delegate);
                                    $note$delegate.setValue(AdbScreen$lambda$8($serial$delegate) != null ? "connected" : "paired, waiting for connect");
                                } catch (Throwable th) {
                                    th = th;
                                    AdbScreen$lambda$18($busy$delegate, false);
                                    throw th;
                                }
                            } catch (Exception e) {
                                e = e;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "pairing crashed";
                                }
                                $note$delegate.setValue(message);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            message = e.getMessage();
                            if (message == null) {
                                message = "pairing crashed";
                            }
                            $note$delegate.setValue(message);
                            AdbScreen$lambda$18($busy$delegate, false);
                        } catch (Throwable th2) {
                            th = th2;
                            AdbScreen$lambda$18($busy$delegate, false);
                            throw th;
                        }
                        AdbScreen$lambda$18($busy$delegate, false);
                    } catch (Exception e3) {
                        e = e3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void AdbScreen$connectOnly(final MutableState<Boolean> mutableState, final MutableState<String> mutableState2, final Context context, final MutableState<List<AdbWifi.Endpoint>> mutableState3, final SnapshotStateList<String> snapshotStateList, final MutableState<String> mutableState4, final MutableState<Boolean> mutableState5) {
                    AdbScreen$lambda$18(mutableState, true);
                    mutableState2.setValue(null);
                    new Thread(new Runnable() { // from class: tir.am.ui.AdbScreenKt$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            AdbScreenKt.AdbScreen$connectOnly$lambda$36(context, mutableState3, snapshotStateList, mutableState4, mutableState5, mutableState2, mutableState);
                        }
                    }).start();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void AdbScreen$connectOnly$lambda$36(Context $context, MutableState $endpoints$delegate, SnapshotStateList $log, MutableState $serial$delegate, MutableState $rooted$delegate, MutableState $note$delegate, MutableState $busy$delegate) throws Throwable {
                    Object element$iv;
                    try {
                        try {
                            List<String> targets = CollectionsKt.mutableListOf("localhost:5555");
                            Iterable $this$firstOrNull$iv = AdbScreen$lambda$11($endpoints$delegate);
                            Iterator it = $this$firstOrNull$iv.iterator();
                            do {
                                if (!it.hasNext()) {
                                    element$iv = null;
                                    break;
                                }
                                element$iv = it.next();
                            } while (!(!((AdbWifi.Endpoint) element$iv).getPairing()));
                            AdbWifi.Endpoint it2 = (AdbWifi.Endpoint) element$iv;
                            if (it2 != null) {
                                targets.add(0, it2.getHost() + ":" + it2.getPort());
                            }
                            for (String target : targets) {
                                AdbScreen$addLog($log, "connecting " + target + " ...");
                                AdbBin.Res c = AdbBin.INSTANCE.connect($context, target);
                                String string = StringsKt.trim((CharSequence) c.getOut()).toString();
                                if (string.length() == 0) {
                                    string = "(no output)";
                                }
                                AdbScreen$addLog($log, string);
                                try {
                                    AdbScreen$refreshSerial($context, $serial$delegate, $rooted$delegate);
                                    if (AdbScreen$lambda$8($serial$delegate) != null) {
                                        break;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "connect crashed";
                                    }
                                    $note$delegate.setValue(message);
                                }
                            }
                            $note$delegate.setValue(AdbScreen$lambda$8($serial$delegate) != null ? "connected" : "could not connect, check wireless debugging on the headset");
                        } catch (Exception e2) {
                            e = e2;
                        } catch (Throwable th) {
                            th = th;
                            AdbScreen$lambda$18($busy$delegate, false);
                            throw th;
                        }
                        AdbScreen$lambda$18($busy$delegate, false);
                    } catch (Throwable th2) {
                        th = th2;
                        AdbScreen$lambda$18($busy$delegate, false);
                        throw th;
                    }
                }

                private static final void AdbScreen$openDevSettings(Context context) {
                    List attempts = CollectionsKt.listOf((Object[]) new Intent[]{new Intent().setClassName("com.android.settings", "com.android.settings.Settings$WirelessDebuggingActivity").addFlags(268435456), new Intent().setClassName("com.android.settings", "com.android.settings.Settings$DevelopmentSettingsDashboardActivity").addFlags(268435456), new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").addFlags(268435456)});
                    for (Object obj : attempts) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        Intent i = (Intent) obj;
                        try {
                            context.startActivity(i);
                            return;
                        } catch (ActivityNotFoundException e) {
                        } catch (Exception e2) {
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$43$lambda$40$lambda$39(MutableState $code$delegate, String it) throws IOException {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String $this$filterTo$iv$iv = it;
                    Appendable destination$iv$iv = new StringBuilder();
                    int length = $this$filterTo$iv$iv.length();
                    for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                        char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                        if (Character.isDigit(element$iv$iv)) {
                            destination$iv$iv.append(element$iv$iv);
                        }
                    }
                    String string = ((StringBuilder) destination$iv$iv).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    $code$delegate.setValue(StringsKt.take(string, 6));
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$43$lambda$42$lambda$41(MutableState $endpoints$delegate, MutableState $note$delegate, MutableState $code$delegate, MutableState $busy$delegate, Context $context, SharedPreferences $prefs, SnapshotStateList $log, MutableState $paired$delegate, MutableState $serial$delegate, MutableState $rooted$delegate) {
                    AdbScreen$pairAndConnect($endpoints$delegate, $note$delegate, $code$delegate, $busy$delegate, $context, $prefs, $log, $paired$delegate, $serial$delegate, $rooted$delegate);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$45$lambda$44(MutableState $busy$delegate, MutableState $note$delegate, Context $context, MutableState $endpoints$delegate, SnapshotStateList $log, MutableState $serial$delegate, MutableState $rooted$delegate) {
                    AdbScreen$connectOnly($busy$delegate, $note$delegate, $context, $endpoints$delegate, $log, $serial$delegate, $rooted$delegate);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$50$lambda$47$lambda$46(MutableState $busy$delegate, MutableState $note$delegate, Context $context, MutableState $endpoints$delegate, SnapshotStateList $log, MutableState $serial$delegate, MutableState $rooted$delegate) {
                    AdbScreen$connectOnly($busy$delegate, $note$delegate, $context, $endpoints$delegate, $log, $serial$delegate, $rooted$delegate);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$50$lambda$49$lambda$48(SharedPreferences $prefs, MutableState $paired$delegate, MutableState $code$delegate) {
                    $prefs.edit().putBoolean("paired", false).apply();
                    AdbScreen$lambda$6($paired$delegate, false);
                    $code$delegate.setValue("");
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit AdbScreen$lambda$55$lambda$54$lambda$53$lambda$52(Context $context) {
                    AdbScreen$openDevSettings($context);
                    return Unit.INSTANCE;
                }
            }
