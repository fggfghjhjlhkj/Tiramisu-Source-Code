package tir.p008am;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.ZIndexModifierKt;
import androidx.compose.p000ui.draw.AlphaKt;
import androidx.compose.p000ui.graphics.Brush;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p000ui.graphics.GraphicsLayerScope;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.p000ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.core.content.ContextCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.p009ui.AdbScreenKt;
import tir.p008am.p009ui.Dest;
import tir.p008am.p009ui.LoadingKt;
import tir.p008am.p009ui.RootScreenKt;
import tir.p008am.p009ui.ScriptsScreenKt;
import tir.p008am.p009ui.SettingsGroup;
import tir.p008am.p009ui.SettingsPage;
import tir.p008am.p009ui.SettingsScreenKt;
import tir.p008am.p009ui.TerminalScreenKt;
import tir.p008am.p009ui.ThemeKt;
import tir.p008am.p009ui.TweaksScreenKt;
import tir.p008am.root.AdbBin;
import tir.p008am.root.AdbWifi;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002"}, m72d2 = {"Ltir/am/isu;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openSukiSu", "context", "Landroid/content/Context;", "app_debug", "loading", "", "dest", "Ltir/am/ui/Dest;", "quickJumpOpen", "configOpen", "settings", "Ltir/am/TiramisuSettings;", "tweakCategory", "Ltir/am/TweakCategory;", "tweakSub", "Ltir/am/TweakSub;", "settingsPage", "Ltir/am/ui/SettingsPage;", "settingsGroup", "Ltir/am/ui/SettingsGroup;"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class isu extends ComponentActivity {
    public static final int $stable = 0;

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable$default(this, null, null, 3, null);
        final Runner runner = Runner.INSTANCE.getInstance();
        runner.setLibDir(getApplicationInfo().nativeLibraryDir);
        Tweaks.INSTANCE.setAppContext(getApplicationContext());
        if (ContextCompat.checkSelfPermission(this, AdbWifi.PERM) == 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                isu $this$onCreate_u24lambda_u240 = this;
                Result.m6775constructorimpl(Boolean.valueOf(Settings.Global.putInt($this$onCreate_u24lambda_u240.getContentResolver(), "adb_wifi_enabled", 1)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m6775constructorimpl(ResultKt.createFailure(th));
            }
        }
        ThemeKt.applyTiraTheme(TiramisuSettings.INSTANCE.load(this).getTheme());
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(-365340083, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.isu.onCreate.2

            /* JADX INFO: renamed from: tir.am.isu$onCreate$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: isu.kt */
            @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                final /* synthetic */ Runner $runner;
                final /* synthetic */ isu this$0;

                /* JADX INFO: renamed from: tir.am.isu$onCreate$2$1$WhenMappings */
                /* JADX INFO: compiled from: isu.kt */
                @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Dest.values().length];
                        try {
                            iArr[Dest.TWEAKS.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[Dest.SETTINGS.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[Dest.TERMINAL.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                AnonymousClass1(Runner runner, isu isuVar) {
                    this.$runner = runner;
                    this.this$0 = isuVar;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                private static final boolean invoke$lambda$1(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                private static final void invoke$lambda$2(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                /* JADX WARN: Code duplicated, block: B:111:0x04d4  */
                /* JADX WARN: Code duplicated, block: B:112:0x04e2  */
                public final void invoke(Composer $composer, int $changed) {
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
                    boolean z;
                    isu$onCreate$2$1$4$1 value$iv11;
                    Object value$iv12;
                    final MutableState dest$delegate;
                    Object value$iv13;
                    Object value$iv14;
                    Object value$iv15;
                    final MutableState quickJumpOpen$delegate;
                    Object value$iv16;
                    MutableState dest$delegate2;
                    Object value$iv17;
                    Object it$iv;
                    Object value$iv18;
                    Object value$iv19;
                    ComposerKt.sourceInformation($composer, "C121@4952L33,126@5183L7,127@5236L29,127@5219L46,132@5307L1049,132@5286L1070,155@6394L34,156@6463L34,157@6530L59,159@6628L56,160@6717L51,161@6805L58,162@6901L59,180@7806L14,180@7775L45,187@8005L931,187@7984L952,210@8984L174,210@8955L203,216@9225L5193,216@9176L5242,326@14868L13,327@14923L23,328@14989L24,329@15051L25,325@14814L285:isu.kt#eg3owz");
                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1357939625, $changed, -1, "tir.am.isu.onCreate.<anonymous>.<anonymous> (isu.kt:121)");
                    }
                    $composer.startReplaceGroup(-2026515250);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv2;
                    }
                    final MutableState loading$delegate = (MutableState) value$iv;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026513546);
                    ComposerKt.sourceInformation($composer, "123@5061L19,123@5047L33");
                    if (invoke$lambda$1(loading$delegate)) {
                        $composer.startReplaceGroup(-2026511776);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        Object it$iv3 = $composer.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv19 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$4$lambda$3(loading$delegate);
                                }
                            };
                            $composer.updateRememberedValue(value$iv19);
                        } else {
                            value$iv19 = it$iv3;
                        }
                        $composer.endReplaceGroup();
                        LoadingKt.LoadingScreen((Function0) value$iv19, $composer, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        $composer.endReplaceGroup();
                        return;
                    }
                    $composer.endReplaceGroup();
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    final Context context = (Context) objConsume;
                    Object[] objArr = new Object[0];
                    $composer.startReplaceGroup(-2026506166);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv4 = $composer.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return isu.C23112.AnonymousClass1.invoke$lambda$6$lambda$5();
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv4;
                    }
                    $composer.endReplaceGroup();
                    final MutableState dest$delegate3 = (MutableState) RememberSaveableKt.m3555rememberSaveable(objArr, (Saver) null, (String) null, (Function0) value$iv2, $composer, 3072, 6);
                    Unit unit = Unit.INSTANCE;
                    $composer.startReplaceGroup(-2026502874);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(dest$delegate3) | $composer.changedInstance(this.$runner);
                    Runner runner = this.$runner;
                    Object it$iv5 = $composer.rememberedValue();
                    if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        value$iv3 = new isu$onCreate$2$1$2$1(runner, context, dest$delegate3, null);
                        $composer.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv5;
                    }
                    $composer.endReplaceGroup();
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer, 6);
                    $composer.startReplaceGroup(-2026469105);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv6 = $composer.rememberedValue();
                    if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        $composer.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv6;
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026466897);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv7 = $composer.rememberedValue();
                    if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                        value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        $composer.updateRememberedValue(value$iv5);
                    } else {
                        value$iv5 = it$iv7;
                    }
                    final MutableState configOpen$delegate = (MutableState) value$iv5;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026464728);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv8 = $composer.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TiramisuSettings.INSTANCE.load(context), null, 2, null);
                        $composer.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv8;
                    }
                    final MutableState mutableState = (MutableState) value$iv6;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026461595);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv9 = $composer.rememberedValue();
                    if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                        value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = it$iv9;
                    }
                    final MutableState tweakCategory$delegate = (MutableState) value$iv7;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026458752);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv10 = $composer.rememberedValue();
                    if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv10;
                    }
                    final MutableState tweakSub$delegate = (MutableState) value$iv8;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026455929);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv11 = $composer.rememberedValue();
                    if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                        value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer.updateRememberedValue(value$iv9);
                    } else {
                        value$iv9 = it$iv11;
                    }
                    final MutableState settingsPage$delegate = (MutableState) value$iv9;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(-2026452856);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    Object it$iv12 = $composer.rememberedValue();
                    if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                        value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        $composer.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = it$iv12;
                    }
                    final MutableState settingsGroup$delegate = (MutableState) value$iv10;
                    $composer.endReplaceGroup();
                    switch (WhenMappings.$EnumSwitchMapping$0[invoke$lambda$7(dest$delegate3).ordinal()]) {
                        case 1:
                            z = invoke$lambda$20(tweakCategory$delegate) != null;
                            break;
                        case 2:
                            z = invoke$lambda$26(settingsPage$delegate) != null;
                            break;
                        case 3:
                            z = true;
                            break;
                        default:
                            z = false;
                            break;
                    }
                    boolean z2 = z;
                    $composer.startReplaceGroup(-2026423941);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changed(dest$delegate3);
                    Object value$iv20 = $composer.rememberedValue();
                    if (invalid$iv2 || value$iv20 == Composer.INSTANCE.getEmpty()) {
                        value$iv20 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return isu.C23112.AnonymousClass1.invoke$lambda$32$lambda$31(dest$delegate3, tweakSub$delegate, tweakCategory$delegate, settingsGroup$delegate, settingsPage$delegate);
                            }
                        };
                        $composer.updateRememberedValue(value$iv20);
                    }
                    $composer.endReplaceGroup();
                    BackHandlerKt.BackHandler(z2, (Function0) value$iv20, $composer, 0, 0);
                    Unit unit2 = Unit.INSTANCE;
                    $composer.startReplaceGroup(-2026416656);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changedInstance(context) | $composer.changedInstance(this.$runner);
                    Runner runner2 = this.$runner;
                    Object it$iv13 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                        value$iv11 = new isu$onCreate$2$1$4$1(context, runner2, mutableState, null);
                        $composer.updateRememberedValue(value$iv11);
                    } else {
                        value$iv11 = it$iv13;
                    }
                    $composer.endReplaceGroup();
                    EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv11, $composer, 6);
                    Runner.Phase phase = this.$runner.getPhase();
                    $composer.startReplaceGroup(-2026386085);
                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                    boolean invalid$iv4 = $composer.changedInstance(this.$runner) | $composer.changed(this.this$0) | $composer.changedInstance(context);
                    Runner runner3 = this.$runner;
                    isu isuVar = this.this$0;
                    Object it$iv14 = $composer.rememberedValue();
                    if (invalid$iv4 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                        value$iv12 = new isu$onCreate$2$1$5$1(runner3, isuVar, context, mutableState, null);
                        $composer.updateRememberedValue(value$iv12);
                    } else {
                        value$iv12 = it$iv14;
                    }
                    $composer.endReplaceGroup();
                    EffectsKt.LaunchedEffect(phase, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv12, $composer, 0);
                    ThemeKt.ShockwaveHost(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-1416602295, true, new AnonymousClass6(this.$runner, z2, dest$delegate3, tweakSub$delegate, tweakCategory$delegate, settingsGroup$delegate, settingsPage$delegate, configOpen$delegate, context, this.this$0, mutableState), $composer, 54), $composer, 54, 0);
                    $composer.startReplaceGroup(-2026211476);
                    ComposerKt.sourceInformation($composer, "319@14626L28,320@14692L22,316@14484L253");
                    if (invoke$lambda$14(configOpen$delegate)) {
                        Runner runner4 = this.$runner;
                        TiramisuSettings tiramisuSettingsInvoke$lambda$17 = invoke$lambda$17(mutableState);
                        $composer.startReplaceGroup(-2026205687);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        boolean invalid$iv5 = $composer.changedInstance(context);
                        Object it$iv15 = $composer.rememberedValue();
                        if (invalid$iv5) {
                            dest$delegate2 = dest$delegate3;
                        } else {
                            dest$delegate2 = dest$delegate3;
                            if (it$iv15 != Composer.INSTANCE.getEmpty()) {
                                value$iv17 = it$iv15;
                            }
                            Function1 function1 = (Function1) value$iv17;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(-2026203581);
                            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                            it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv18 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return isu.C23112.AnonymousClass1.invoke$lambda$38$lambda$37(configOpen$delegate);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv18);
                            } else {
                                value$iv18 = it$iv;
                            }
                            $composer.endReplaceGroup();
                            dest$delegate = dest$delegate2;
                            RootScreenKt.ConfigSheet(runner4, tiramisuSettingsInvoke$lambda$17, function1, (Function0) value$iv18, $composer, Runner.$stable | 3072);
                        }
                        value$iv17 = new Function1() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return isu.C23112.AnonymousClass1.invoke$lambda$36$lambda$35(context, mutableState, (TiramisuSettings) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv17);
                        Function1 function2 = (Function1) value$iv17;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-2026203581);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv18 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$38$lambda$37(configOpen$delegate);
                                }
                            };
                            $composer.updateRememberedValue(value$iv18);
                        } else {
                            value$iv18 = it$iv;
                        }
                        $composer.endReplaceGroup();
                        dest$delegate = dest$delegate2;
                        RootScreenKt.ConfigSheet(runner4, tiramisuSettingsInvoke$lambda$17, function2, (Function0) value$iv18, $composer, Runner.$stable | 3072);
                    } else {
                        dest$delegate = dest$delegate3;
                    }
                    $composer.endReplaceGroup();
                    if (invoke$lambda$11(r10)) {
                        $composer.startReplaceGroup(-2026197958);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        boolean invalid$iv6 = $composer.changed(dest$delegate);
                        Object it$iv16 = $composer.rememberedValue();
                        if (invalid$iv6 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                            value$iv13 = new Function1() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$40$lambda$39(dest$delegate, (Dest) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv13);
                        } else {
                            value$iv13 = it$iv16;
                        }
                        Function1 function3 = (Function1) value$iv13;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-2026196188);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        boolean invalid$iv7 = $composer.changed(this.this$0) | $composer.changedInstance(context);
                        final isu isuVar2 = this.this$0;
                        Object it$iv17 = $composer.rememberedValue();
                        if (invalid$iv7 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                            value$iv14 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$42$lambda$41(isuVar2, context);
                                }
                            };
                            $composer.updateRememberedValue(value$iv14);
                        } else {
                            value$iv14 = it$iv17;
                        }
                        Function0 function0 = (Function0) value$iv14;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-2026194075);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        boolean invalid$iv8 = $composer.changed(dest$delegate);
                        Object it$iv18 = $composer.rememberedValue();
                        if (invalid$iv8 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                            value$iv15 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$44$lambda$43(dest$delegate);
                                }
                            };
                            $composer.updateRememberedValue(value$iv15);
                        } else {
                            value$iv15 = it$iv18;
                        }
                        Function0 function4 = (Function0) value$iv15;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-2026192090);
                        ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                        Object it$iv19 = $composer.rememberedValue();
                        if (it$iv19 == Composer.INSTANCE.getEmpty()) {
                            quickJumpOpen$delegate = r10;
                            value$iv16 = new Function0() { // from class: tir.am.isu$onCreate$2$1$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return isu.C23112.AnonymousClass1.invoke$lambda$46$lambda$45(quickJumpOpen$delegate);
                                }
                            };
                            $composer.updateRememberedValue(value$iv16);
                        } else {
                            quickJumpOpen$delegate = r10;
                            value$iv16 = it$iv19;
                        }
                        $composer.endReplaceGroup();
                        IsuKt.QuickJumpDialog(function3, function0, function4, (Function0) value$iv16, $composer, 3072);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$4$lambda$3(MutableState $loading$delegate) {
                    invoke$lambda$2($loading$delegate, false);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final MutableState invoke$lambda$6$lambda$5() {
                    return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dest.ROOT, null, 2, null);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Dest invoke$lambda$7(MutableState<Dest> mutableState) {
                    MutableState<Dest> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$8(MutableState<Dest> mutableState, Dest dest) {
                    mutableState.setValue(dest);
                }

                private static final boolean invoke$lambda$11(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                private static final void invoke$lambda$12(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                private static final boolean invoke$lambda$14(MutableState<Boolean> mutableState) {
                    MutableState<Boolean> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue().booleanValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$15(MutableState<Boolean> mutableState, boolean z) {
                    mutableState.setValue(Boolean.valueOf(z));
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final TiramisuSettings invoke$lambda$17(MutableState<TiramisuSettings> mutableState) {
                    MutableState<TiramisuSettings> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final TweakCategory invoke$lambda$20(MutableState<TweakCategory> mutableState) {
                    MutableState<TweakCategory> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$21(MutableState<TweakCategory> mutableState, TweakCategory tweakCategory) {
                    mutableState.setValue(tweakCategory);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final TweakSub invoke$lambda$23(MutableState<TweakSub> mutableState) {
                    MutableState<TweakSub> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$24(MutableState<TweakSub> mutableState, TweakSub tweakSub) {
                    mutableState.setValue(tweakSub);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final SettingsPage invoke$lambda$26(MutableState<SettingsPage> mutableState) {
                    MutableState<SettingsPage> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$27(MutableState<SettingsPage> mutableState, SettingsPage settingsPage) {
                    mutableState.setValue(settingsPage);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final SettingsGroup invoke$lambda$29(MutableState<SettingsGroup> mutableState) {
                    MutableState<SettingsGroup> $this$getValue$iv = mutableState;
                    return $this$getValue$iv.getValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$30(MutableState<SettingsGroup> mutableState, SettingsGroup settingsGroup) {
                    mutableState.setValue(settingsGroup);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$popDrill(MutableState<Dest> mutableState, MutableState<TweakSub> mutableState2, MutableState<TweakCategory> mutableState3, MutableState<SettingsGroup> mutableState4, MutableState<SettingsPage> mutableState5) {
                    switch (WhenMappings.$EnumSwitchMapping$0[invoke$lambda$7(mutableState).ordinal()]) {
                        case 1:
                            if (invoke$lambda$23(mutableState2) == null) {
                                if (invoke$lambda$20(mutableState3) != null) {
                                    mutableState3.setValue(null);
                                }
                            } else {
                                mutableState2.setValue(null);
                            }
                            break;
                        case 2:
                            if (invoke$lambda$29(mutableState4) == null) {
                                if (invoke$lambda$26(mutableState5) != null) {
                                    mutableState5.setValue(null);
                                }
                            } else {
                                mutableState4.setValue(null);
                            }
                            break;
                        case 3:
                            mutableState.setValue(Dest.ROOT);
                            break;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$32$lambda$31(MutableState $dest$delegate, MutableState $tweakSub$delegate, MutableState $tweakCategory$delegate, MutableState $settingsGroup$delegate, MutableState $settingsPage$delegate) {
                    invoke$popDrill($dest$delegate, $tweakSub$delegate, $tweakCategory$delegate, $settingsGroup$delegate, $settingsPage$delegate);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$changeSettings(Context context, MutableState<TiramisuSettings> mutableState, TiramisuSettings s) {
                    mutableState.setValue(s);
                    s.save(context);
                }

                /* JADX INFO: renamed from: tir.am.isu$onCreate$2$1$6, reason: invalid class name */
                /* JADX INFO: compiled from: isu.kt */
                @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                static final class AnonymousClass6 implements Function3<BoxScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $configOpen$delegate;
                    final /* synthetic */ Context $context;
                    final /* synthetic */ MutableState<Dest> $dest$delegate;
                    final /* synthetic */ boolean $drilled;
                    final /* synthetic */ Runner $runner;
                    final /* synthetic */ MutableState<TiramisuSettings> $settings$delegate;
                    final /* synthetic */ MutableState<SettingsGroup> $settingsGroup$delegate;
                    final /* synthetic */ MutableState<SettingsPage> $settingsPage$delegate;
                    final /* synthetic */ MutableState<TweakCategory> $tweakCategory$delegate;
                    final /* synthetic */ MutableState<TweakSub> $tweakSub$delegate;
                    final /* synthetic */ isu this$0;

                    /* JADX INFO: renamed from: tir.am.isu$onCreate$2$1$6$WhenMappings */
                    /* JADX INFO: compiled from: isu.kt */
                    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Dest.values().length];
                            try {
                                iArr[Dest.ROOT.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[Dest.SCRIPTS.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[Dest.TWEAKS.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[Dest.TERMINAL.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            try {
                                iArr[Dest.SETTINGS.ordinal()] = 5;
                            } catch (NoSuchFieldError e5) {
                            }
                            try {
                                iArr[Dest.ADB.ordinal()] = 6;
                            } catch (NoSuchFieldError e6) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    AnonymousClass6(Runner runner, boolean z, MutableState<Dest> mutableState, MutableState<TweakSub> mutableState2, MutableState<TweakCategory> mutableState3, MutableState<SettingsGroup> mutableState4, MutableState<SettingsPage> mutableState5, MutableState<Boolean> mutableState6, Context context, isu isuVar, MutableState<TiramisuSettings> mutableState7) {
                        this.$runner = runner;
                        this.$drilled = z;
                        this.$dest$delegate = mutableState;
                        this.$tweakSub$delegate = mutableState2;
                        this.$tweakCategory$delegate = mutableState3;
                        this.$settingsGroup$delegate = mutableState4;
                        this.$settingsPage$delegate = mutableState5;
                        this.$configOpen$delegate = mutableState6;
                        this.$context = context;
                        this.this$0 = isuVar;
                        this.$settings$delegate = mutableState7;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(BoxScope boxScope, Composer composer, Integer num) {
                        invoke(boxScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:100:0x05ba  */
                    /* JADX WARN: Code duplicated, block: B:101:0x05c3  */
                    /* JADX WARN: Code duplicated, block: B:103:0x05e9  */
                    /* JADX WARN: Code duplicated, block: B:104:0x05fe  */
                    /* JADX WARN: Code duplicated, block: B:108:0x066a  */
                    /* JADX WARN: Code duplicated, block: B:111:0x0676  */
                    /* JADX WARN: Code duplicated, block: B:112:0x067c  */
                    /* JADX WARN: Code duplicated, block: B:115:0x06af  */
                    /* JADX WARN: Code duplicated, block: B:119:0x06c5 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:125:0x0729  */
                    /* JADX WARN: Code duplicated, block: B:126:0x0790  */
                    /* JADX WARN: Code duplicated, block: B:128:0x07bf  */
                    /* JADX WARN: Code duplicated, block: B:132:0x07d3 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:136:0x0816  */
                    /* JADX WARN: Code duplicated, block: B:137:0x0828  */
                    /* JADX WARN: Code duplicated, block: B:140:0x0858  */
                    /* JADX WARN: Code duplicated, block: B:141:0x0866  */
                    /* JADX WARN: Code duplicated, block: B:143:0x08c0  */
                    /* JADX WARN: Code duplicated, block: B:144:0x0935  */
                    /* JADX WARN: Code duplicated, block: B:146:0x0972  */
                    /* JADX WARN: Code duplicated, block: B:147:0x0984  */
                    /* JADX WARN: Code duplicated, block: B:150:0x09b2  */
                    /* JADX WARN: Code duplicated, block: B:151:0x09c0  */
                    /* JADX WARN: Code duplicated, block: B:154:0x09e5  */
                    /* JADX WARN: Code duplicated, block: B:158:0x09f2 A[ADDED_TO_REGION] */
                    /* JADX WARN: Code duplicated, block: B:161:0x0a5b  */
                    /* JADX WARN: Code duplicated, block: B:162:0x0ad2  */
                    /* JADX WARN: Code duplicated, block: B:164:0x0b15  */
                    /* JADX WARN: Code duplicated, block: B:168:0x0b22  */
                    /* JADX WARN: Code duplicated, block: B:171:0x0b59  */
                    /* JADX WARN: Code duplicated, block: B:174:0x0b64  */
                    /* JADX WARN: Code duplicated, block: B:175:0x0b67  */
                    /* JADX WARN: Code duplicated, block: B:179:0x0b9a  */
                    /* JADX WARN: Code duplicated, block: B:182:0x0ba5  */
                    /* JADX WARN: Code duplicated, block: B:183:0x0ba8  */
                    /* JADX WARN: Code duplicated, block: B:189:0x0cc2  */
                    /* JADX WARN: Code duplicated, block: B:193:0x0ccd  */
                    /* JADX WARN: Code duplicated, block: B:196:0x0d00  */
                    /* JADX WARN: Code duplicated, block: B:199:0x0718 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:63:0x0446  */
                    /* JADX WARN: Code duplicated, block: B:66:0x0452  */
                    /* JADX WARN: Code duplicated, block: B:67:0x0456  */
                    /* JADX WARN: Code duplicated, block: B:70:0x0485  */
                    /* JADX WARN: Code duplicated, block: B:73:0x0498  */
                    /* JADX WARN: Code duplicated, block: B:74:0x049b  */
                    /* JADX WARN: Code duplicated, block: B:79:0x04fc  */
                    /* JADX WARN: Code duplicated, block: B:81:0x050a  */
                    /* JADX WARN: Code duplicated, block: B:82:0x050c  */
                    /* JADX WARN: Code duplicated, block: B:84:0x050f  */
                    /* JADX WARN: Code duplicated, block: B:85:0x0512  */
                    /* JADX WARN: Code duplicated, block: B:88:0x0557  */
                    /* JADX WARN: Code duplicated, block: B:89:0x055a  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0586  */
                    /* JADX WARN: Code duplicated, block: B:96:0x0593 A[ADDED_TO_REGION] */
                    public final void invoke(BoxScope ShockwaveHost, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Object value$iv;
                        Object value$iv2;
                        Object value$iv3;
                        Function0<ComposeUiNode> function1;
                        CompositionLocalMap localMap$iv$iv;
                        String str;
                        Composer $composer$iv;
                        Composer $composer2;
                        MeasurePolicy measurePolicy$iv;
                        boolean propagateMinConstraints$iv;
                        int compositeKeyHash$iv$iv;
                        CompositionLocalMap localMap$iv$iv2;
                        Modifier materialized$iv$iv;
                        Function0<ComposeUiNode> constructor;
                        Modifier modifier$iv;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        Function0<ComposeUiNode> function2;
                        MeasurePolicy measurePolicy$iv2;
                        CompositionLocalMap localMap$iv$iv3;
                        Composer $composer$iv2;
                        Composer $composer3;
                        String str2;
                        final MutableState<Dest> mutableState;
                        boolean invalid$iv;
                        Object value$iv4;
                        boolean active;
                        float f;
                        Runner runner;
                        MutableState<Dest> mutableState2;
                        float f2;
                        boolean invalid$iv2;
                        Object value$iv5;
                        Composer $this$cache$iv;
                        isu$onCreate$2$1$6$1$4$1$2$1 value$iv6;
                        Modifier.Companion companionPointerInput;
                        int compositeKeyHash$iv$iv2;
                        Function0<ComposeUiNode> constructor2;
                        Function0<ComposeUiNode> function3;
                        Composer $this$Layout_u24lambda_u240$iv$iv2;
                        Composer $composer$iv3;
                        MutableState<SettingsPage> mutableState3;
                        final Context context;
                        final MutableState<TiramisuSettings> mutableState4;
                        boolean invalid$iv3;
                        Object value$iv7;
                        final isu isuVar;
                        boolean invalid$iv4;
                        MutableState<TweakCategory> mutableState5;
                        Object value$iv8;
                        MutableState<TiramisuSettings> mutableState6;
                        final MutableState<Dest> mutableState7;
                        boolean invalid$iv5;
                        Context context2;
                        Object value$iv9;
                        MutableState<TweakSub> mutableState8;
                        Object it$iv;
                        final MutableState<TweakCategory> mutableState9;
                        Object value$iv10;
                        Object it$iv2;
                        Object value$iv11;
                        boolean invalid$iv6;
                        Object value$iv12;
                        boolean invalid$iv7;
                        Object value$iv13;
                        final MutableState<TiramisuSettings> mutableState10;
                        Object value$iv14;
                        final MutableState<SettingsPage> mutableState11;
                        Object it$iv3;
                        Object value$iv15;
                        Intrinsics.checkNotNullParameter(ShockwaveHost, "$this$ShockwaveHost");
                        ComposerKt.sourceInformation($composer, "C217@9243L5157:isu.kt#eg3owz");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1416602295, $changed, -1, "tir.am.isu.onCreate.<anonymous>.<anonymous>.<anonymous> (isu.kt:217)");
                            }
                            Modifier modifier$iv2 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m3927verticalGradient8A3gB4$default(Brush.INSTANCE, new Pair[]{TuplesKt.m79to(Float.valueOf(0.0f), Color.m3959boximpl(ThemeKt.getTiraBackground())), TuplesKt.m79to(Float.valueOf(1.0f), Color.m3959boximpl(ThemeKt.getTiraCocoa()))}, 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
                            Runner runner2 = this.$runner;
                            boolean z = this.$drilled;
                            final MutableState<Dest> mutableState12 = this.$dest$delegate;
                            final MutableState<TweakSub> mutableState13 = this.$tweakSub$delegate;
                            final MutableState<TweakCategory> mutableState14 = this.$tweakCategory$delegate;
                            final MutableState<SettingsGroup> mutableState15 = this.$settingsGroup$delegate;
                            final MutableState<SettingsPage> mutableState16 = this.$settingsPage$delegate;
                            final MutableState<Boolean> mutableState17 = this.$configOpen$delegate;
                            Context context3 = this.$context;
                            isu isuVar2 = this.this$0;
                            MutableState<TiramisuSettings> mutableState18 = this.$settings$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv = (0 << 3) & 112;
                            String str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
                            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                            isu isuVar3 = isuVar2;
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            Context context4 = context3;
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            MutableState<TiramisuSettings> mutableState19 = mutableState18;
                            String str4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
                            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor3;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor3;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
                            }
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            int i2 = ((0 >> 6) & 112) | 6;
                            ColumnScope $this$invoke_u24lambda_u2432 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, 734621503, "C231@9839L14,232@9897L20,233@9964L21,227@9653L359,235@10037L4205,310@14346L13,308@14263L119:isu.kt#eg3owz");
                            Dest destInvoke$lambda$7 = AnonymousClass1.invoke$lambda$7(mutableState12);
                            $composer.startReplaceGroup(300793369);
                            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                            boolean invalid$iv8 = $composer.changed(mutableState12);
                            Object it$iv4 = $composer.rememberedValue();
                            if (invalid$iv8 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$1$lambda$0(mutableState12, mutableState13, mutableState14, mutableState15, mutableState16);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv4;
                            }
                            Function0 function4 = (Function0) value$iv;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(300795231);
                            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                            boolean invalid$iv9 = $composer.changed(mutableState12);
                            MutableState<SettingsPage> mutableState20 = mutableState16;
                            Object it$iv5 = $composer.rememberedValue();
                            if (invalid$iv9 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda9
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$3$lambda$2(mutableState12);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv5;
                            }
                            Function0 function5 = (Function0) value$iv2;
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(300797376);
                            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                            Object it$iv6 = $composer.rememberedValue();
                            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                                value$iv3 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$5$lambda$4(mutableState17);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                            } else {
                                value$iv3 = it$iv6;
                            }
                            $composer.endReplaceGroup();
                            final MutableState<SettingsGroup> mutableState21 = mutableState15;
                            MutableState<TweakCategory> mutableState22 = mutableState14;
                            final MutableState<TweakSub> mutableState23 = mutableState13;
                            MutableState<Dest> mutableState24 = mutableState12;
                            Runner runner3 = runner2;
                            IsuKt.ContentHeader(destInvoke$lambda$7, runner2, z, function4, function5, (Function0) value$iv3, $composer, (Runner.$stable << 3) | ProfileVerifier.CompilationStatus.f183xf2722a21);
                            Modifier modifier$iv3 = ColumnScope.weight$default($this$invoke_u24lambda_u2432, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                            String str5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            boolean propagateMinConstraints$iv2 = false;
                            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function1 = constructor4;
                                $composer.createNode(function1);
                            } else {
                                function1 = constructor4;
                                $composer.useNode();
                            }
                            Function0<ComposeUiNode> function6 = function1;
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer);
                            Alignment contentAlignment$iv2 = contentAlignment$iv;
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                                localMap$iv$iv = localMap$iv$iv5;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                }
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                str = "C73@3429L9:Box.kt#2w3rfo";
                                ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i4 = ((0 >> 6) & 112) | 6;
                                $composer$iv = $composer;
                                $composer2 = $composer$iv;
                                ComposerKt.sourceInformationMarkerStart($composer2, 2084161872, "C240@10255L213,245@10497L3719:isu.kt#eg3owz");
                                AnimateAsStateKt.animateFloatAsState(1.0f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "paneAlpha", null, $composer2, 3126, 20);
                                Modifier modifier$iv4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                                measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int $changed$iv$iv3 = (6 << 3) & 112;
                                propagateMinConstraints$iv = false;
                                ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                                localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                modifier$iv = modifier$iv4;
                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                                $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer2);
                                function2 = constructor;
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                    measurePolicy$iv2 = measurePolicy$iv;
                                    localMap$iv$iv3 = localMap$iv$iv2;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    }
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    $composer$iv2 = $composer2;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    int i6 = ((6 >> 6) & 112) | 6;
                                    $composer3 = $composer$iv2;
                                    str2 = "C:isu.kt#eg3owz";
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1362812438, "C:isu.kt#eg3owz");
                                    $composer3.startReplaceGroup(1706529677);
                                    ComposerKt.sourceInformation($composer3, "*248@10687L247,258@11266L19,253@10967L3189");
                                    for (Dest d : Dest.getEntries()) {
                                        Modifier materialized$iv$iv4 = materialized$iv$iv;
                                        if (d == AnonymousClass1.invoke$lambda$7(mutableState24)) {
                                            active = true;
                                        } else {
                                            active = false;
                                        }
                                        if (active) {
                                            f = 1.0f;
                                        } else {
                                            f = 0.0f;
                                        }
                                        Composer $composer4 = $composer2;
                                        runner = runner3;
                                        Composer $composer$iv4 = $composer$iv2;
                                        Modifier modifier = modifier$iv3;
                                        final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "pane-" + d, null, $composer3, 48, 20);
                                        mutableState2 = mutableState24;
                                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                        if (active) {
                                            f2 = 1.0f;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        Modifier modifierAlpha = AlphaKt.alpha(ZIndexModifierKt.zIndex(modifierFillMaxSize$default, f2), stateAnimateFloatAsState.getValue().floatValue());
                                        $composer3.startReplaceGroup(1706548476);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                        invalid$iv2 = $composer3.changed(stateAnimateFloatAsState);
                                        Composer $this$cache$iv2 = $composer3;
                                        Object it$iv7 = $this$cache$iv2.rememberedValue();
                                        if (!invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                            value$iv5 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda11
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$29$lambda$28$lambda$7$lambda$6(stateAnimateFloatAsState, (GraphicsLayerScope) obj);
                                                }
                                            };
                                            $this$cache$iv2.updateRememberedValue(value$iv5);
                                        } else {
                                            value$iv5 = it$iv7;
                                        }
                                        $composer3.endReplaceGroup();
                                        Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierAlpha, (Function1) value$iv5);
                                        $composer3.startReplaceGroup(1706552653);
                                        ComposerKt.sourceInformation($composer3, "261@11475L546");
                                        if (active) {
                                            companionPointerInput = Modifier.INSTANCE;
                                        } else {
                                            Modifier.Companion companion = Modifier.INSTANCE;
                                            Unit unit = Unit.INSTANCE;
                                            $composer3.startReplaceGroup(1706555691);
                                            ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                            $this$cache$iv = $composer3;
                                            value$iv6 = $this$cache$iv.rememberedValue();
                                            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                                                value$iv6 = new isu$onCreate$2$1$6$1$4$1$2$1(null);
                                                $this$cache$iv.updateRememberedValue(value$iv6);
                                            }
                                            $composer3.endReplaceGroup();
                                            companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6);
                                        }
                                        $composer3.endReplaceGroup();
                                        Modifier modifier$iv5 = modifierGraphicsLayer.then(companionPointerInput);
                                        ComposerKt.sourceInformationMarkerStart($composer3, 733328855, str5);
                                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int $changed$iv$iv4 = (0 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str3);
                                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                        String str6 = str3;
                                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str4);
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            function3 = constructor2;
                                            $composer3.createNode(function3);
                                        } else {
                                            function3 = constructor2;
                                            $composer3.useNode();
                                        }
                                        String str7 = str4;
                                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                                        String str8 = str5;
                                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                                        }
                                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                                        $composer$iv3 = $composer3;
                                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -2146769399, str);
                                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                        int i8 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer$iv3, 325374998, str2);
                                        switch (WhenMappings.$EnumSwitchMapping$0[d.ordinal()]) {
                                            case 1:
                                                $composer$iv3 = $composer$iv3;
                                                mutableState21 = mutableState21;
                                                MutableState<TweakCategory> mutableState25 = mutableState22;
                                                mutableState3 = mutableState20;
                                                context = context4;
                                                mutableState4 = mutableState19;
                                                $composer$iv3.startReplaceGroup(1534516956);
                                                ComposerKt.sourceInformation($composer$iv3, "276@12382L22,277@12462L23,278@12539L19,273@12193L404");
                                                TiramisuSettings tiramisuSettingsInvoke$lambda$17 = AnonymousClass1.invoke$lambda$17(mutableState4);
                                                $composer$iv3.startReplaceGroup(1534522622);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                invalid$iv3 = $composer$iv3.changedInstance(context);
                                                Object it$iv8 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv3 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                                                    value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv7);
                                                } else {
                                                    value$iv7 = it$iv8;
                                                }
                                                Function1 function7 = (Function1) value$iv7;
                                                $composer$iv3.endReplaceGroup();
                                                $composer$iv3.startReplaceGroup(1534525183);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                isuVar = isuVar3;
                                                invalid$iv4 = $composer$iv3.changed(isuVar) | $composer$iv3.changedInstance(context);
                                                mutableState5 = mutableState25;
                                                value$iv8 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv4) {
                                                    mutableState6 = mutableState4;
                                                    if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                                                    }
                                                    Function0 function8 = (Function0) value$iv8;
                                                    $composer$iv3.endReplaceGroup();
                                                    $composer$iv3.startReplaceGroup(1534527643);
                                                    ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                    mutableState7 = mutableState2;
                                                    invalid$iv5 = $composer$iv3.changed(mutableState7);
                                                    context2 = context;
                                                    value$iv9 = $composer$iv3.rememberedValue();
                                                    if (!invalid$iv5) {
                                                        mutableState8 = mutableState23;
                                                        if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                        }
                                                        $composer$iv3.endReplaceGroup();
                                                        RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$17, function7, function8, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                        $composer$iv3.endReplaceGroup();
                                                        Unit unit2 = Unit.INSTANCE;
                                                    } else {
                                                        mutableState8 = mutableState23;
                                                    }
                                                    value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv9);
                                                    $composer$iv3.endReplaceGroup();
                                                    RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$17, function7, function8, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                    $composer$iv3.endReplaceGroup();
                                                    Unit unit3 = Unit.INSTANCE;
                                                } else {
                                                    mutableState6 = mutableState4;
                                                }
                                                value$iv8 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda13
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m118x752b2a40(isuVar, context);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv8);
                                                Function0 function9 = (Function0) value$iv8;
                                                $composer$iv3.endReplaceGroup();
                                                $composer$iv3.startReplaceGroup(1534527643);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                mutableState7 = mutableState2;
                                                invalid$iv5 = $composer$iv3.changed(mutableState7);
                                                context2 = context;
                                                value$iv9 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv5) {
                                                    mutableState8 = mutableState23;
                                                    if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                    }
                                                    $composer$iv3.endReplaceGroup();
                                                    RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$17, function7, function9, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                    $composer$iv3.endReplaceGroup();
                                                    Unit unit4 = Unit.INSTANCE;
                                                } else {
                                                    mutableState8 = mutableState23;
                                                }
                                                value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv9);
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$17, function7, function9, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit5 = Unit.INSTANCE;
                                                break;
                                            case 2:
                                                $composer$iv3 = $composer$iv3;
                                                mutableState21 = mutableState21;
                                                mutableState3 = mutableState20;
                                                $composer$iv3.startReplaceGroup(1534531303);
                                                ComposerKt.sourceInformation($composer$iv3, "280@12650L127");
                                                ScriptsScreenKt.ScriptsScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit6 = Unit.INSTANCE;
                                                context2 = context4;
                                                mutableState5 = mutableState22;
                                                mutableState6 = mutableState19;
                                                mutableState8 = mutableState23;
                                                isuVar = isuVar3;
                                                mutableState7 = mutableState2;
                                                break;
                                            case 3:
                                                $composer$iv3 = $composer$iv3;
                                                mutableState3 = mutableState20;
                                                final Context context5 = context4;
                                                final MutableState<TiramisuSettings> mutableState26 = mutableState19;
                                                $composer$iv3.startReplaceGroup(1534537377);
                                                ComposerKt.sourceInformation($composer$iv3, "285@12968L22,287@13102L17,289@13241L22,283@12829L473");
                                                TweakCategory tweakCategoryInvoke$lambda$20 = AnonymousClass1.invoke$lambda$20(mutableState22);
                                                $composer$iv3.startReplaceGroup(1534541374);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                it$iv = $composer$iv3.rememberedValue();
                                                if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                    mutableState9 = mutableState22;
                                                    value$iv10 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m120xc8bdf548(mutableState9, (TweakCategory) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv10);
                                                } else {
                                                    mutableState9 = mutableState22;
                                                    value$iv10 = it$iv;
                                                }
                                                Function1 function10 = (Function1) value$iv10;
                                                $composer$iv3.endReplaceGroup();
                                                TweakSub tweakSubInvoke$lambda$23 = AnonymousClass1.invoke$lambda$23(mutableState23);
                                                $composer$iv3.startReplaceGroup(1534545657);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                it$iv2 = $composer$iv3.rememberedValue();
                                                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                    value$iv11 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda3
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m121xf2875acc(mutableState23, (TweakSub) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv11);
                                                } else {
                                                    value$iv11 = it$iv2;
                                                }
                                                Function1 function11 = (Function1) value$iv11;
                                                $composer$iv3.endReplaceGroup();
                                                TiramisuSettings tiramisuSettingsInvoke$lambda$18 = AnonymousClass1.invoke$lambda$17(mutableState26);
                                                $composer$iv3.startReplaceGroup(1534550110);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                invalid$iv6 = $composer$iv3.changedInstance(context5);
                                                Object it$iv9 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv6 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                                                    value$iv12 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda4
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m122x53136a25(context5, mutableState26, (TiramisuSettings) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv12);
                                                } else {
                                                    value$iv12 = it$iv9;
                                                }
                                                $composer$iv3.endReplaceGroup();
                                                TweaksScreenKt.TweaksScreen(tweakCategoryInvoke$lambda$20, function10, tweakSubInvoke$lambda$23, function11, tiramisuSettingsInvoke$lambda$18, (Function1) value$iv12, $composer$iv3, TweakCategory.$stable | 3120);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit7 = Unit.INSTANCE;
                                                context2 = context5;
                                                mutableState5 = mutableState9;
                                                mutableState6 = mutableState26;
                                                mutableState8 = mutableState23;
                                                isuVar = isuVar3;
                                                mutableState7 = mutableState2;
                                                break;
                                            case 4:
                                                $composer$iv3 = $composer$iv3;
                                                mutableState3 = mutableState20;
                                                $composer$iv3.startReplaceGroup(1534553896);
                                                ComposerKt.sourceInformation($composer$iv3, "291@13356L128");
                                                TerminalScreenKt.TerminalScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit8 = Unit.INSTANCE;
                                                context2 = context4;
                                                mutableState21 = mutableState21;
                                                mutableState6 = mutableState19;
                                                mutableState8 = mutableState23;
                                                mutableState5 = mutableState22;
                                                isuVar = isuVar3;
                                                mutableState7 = mutableState2;
                                                break;
                                            case 5:
                                                $composer$iv3.startReplaceGroup(1534560063);
                                                ComposerKt.sourceInformation($composer$iv3, "296@13666L22,298@13806L21,300@13948L22,294@13538L471");
                                                TiramisuSettings tiramisuSettingsInvoke$lambda$19 = AnonymousClass1.invoke$lambda$17(mutableState19);
                                                $composer$iv3.startReplaceGroup(1534563710);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                final Context context6 = context4;
                                                invalid$iv7 = $composer$iv3.changedInstance(context6);
                                                value$iv13 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv7 || value$iv13 == Composer.INSTANCE.getEmpty()) {
                                                    mutableState10 = mutableState19;
                                                    value$iv13 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda5
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m123x7cdccfbe(context6, mutableState10, (TiramisuSettings) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv13);
                                                } else {
                                                    mutableState10 = mutableState19;
                                                }
                                                Function1 function12 = (Function1) value$iv13;
                                                $composer$iv3.endReplaceGroup();
                                                SettingsPage settingsPageInvoke$lambda$26 = AnonymousClass1.invoke$lambda$26(mutableState20);
                                                $composer$iv3.startReplaceGroup(1534568189);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                value$iv14 = $composer$iv3.rememberedValue();
                                                if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                                                    mutableState11 = mutableState20;
                                                    value$iv14 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda6
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m124xa6a63542(mutableState11, (SettingsPage) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv14);
                                                } else {
                                                    mutableState11 = mutableState20;
                                                }
                                                Function1 function13 = (Function1) value$iv14;
                                                $composer$iv3.endReplaceGroup();
                                                SettingsGroup settingsGroupInvoke$lambda$29 = AnonymousClass1.invoke$lambda$29(mutableState21);
                                                $composer$iv3.startReplaceGroup(1534572734);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                it$iv3 = $composer$iv3.rememberedValue();
                                                mutableState3 = mutableState11;
                                                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                    value$iv15 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda7
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return isu.C23112.AnonymousClass1.AnonymousClass6.m125xd06f9ac6(mutableState21, (SettingsGroup) obj);
                                                        }
                                                    };
                                                    $composer$iv3.updateRememberedValue(value$iv15);
                                                } else {
                                                    value$iv15 = it$iv3;
                                                }
                                                $composer$iv3.endReplaceGroup();
                                                SettingsScreenKt.SettingsScreen(tiramisuSettingsInvoke$lambda$19, function12, settingsPageInvoke$lambda$26, function13, settingsGroupInvoke$lambda$29, (Function1) value$iv15, $composer$iv3, 199680);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit9 = Unit.INSTANCE;
                                                context2 = context6;
                                                mutableState21 = mutableState21;
                                                mutableState6 = mutableState10;
                                                mutableState8 = mutableState23;
                                                mutableState5 = mutableState22;
                                                isuVar = isuVar3;
                                                mutableState7 = mutableState2;
                                                break;
                                            case 6:
                                                $composer$iv3.startReplaceGroup(1534576262);
                                                ComposerKt.sourceInformation($composer$iv3, "302@14058L30");
                                                AdbScreenKt.AdbScreen(AnonymousClass1.invoke$lambda$17(mutableState19), $composer$iv3, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit10 = Unit.INSTANCE;
                                                $composer$iv3 = $composer$iv3;
                                                mutableState21 = mutableState21;
                                                mutableState8 = mutableState23;
                                                mutableState3 = mutableState20;
                                                context2 = context4;
                                                mutableState6 = mutableState19;
                                                mutableState7 = mutableState2;
                                                mutableState5 = mutableState22;
                                                isuVar = isuVar3;
                                                break;
                                            default:
                                                $composer$iv3.startReplaceGroup(1534516621);
                                                $composer$iv3.endReplaceGroup();
                                                throw new NoWhenBranchMatchedException();
                                        }
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                        $composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        str5 = str8;
                                        context4 = context2;
                                        modifier$iv = modifier$iv;
                                        modifier$iv3 = modifier;
                                        str = str;
                                        str2 = str2;
                                        $composer3 = $composer3;
                                        materialized$iv$iv = materialized$iv$iv4;
                                        $composer$iv2 = $composer$iv4;
                                        $composer2 = $composer4;
                                        mutableState19 = mutableState6;
                                        mutableState23 = mutableState8;
                                        mutableState21 = mutableState21;
                                        isuVar3 = isuVar;
                                        measurePolicy$iv2 = measurePolicy$iv2;
                                        function2 = function2;
                                        localMap$iv$iv3 = localMap$iv$iv3;
                                        mutableState24 = mutableState7;
                                        localMap$iv$iv = localMap$iv$iv;
                                        mutableState22 = mutableState5;
                                        function6 = function6;
                                        propagateMinConstraints$iv = propagateMinConstraints$iv;
                                        runner3 = runner;
                                        mutableState20 = mutableState3;
                                        propagateMinConstraints$iv2 = propagateMinConstraints$iv2;
                                        $composer$iv = $composer$iv;
                                        str3 = str6;
                                        contentAlignment$iv2 = contentAlignment$iv2;
                                        str4 = str7;
                                    }
                                    Composer $composer5 = $composer2;
                                    mutableState = mutableState24;
                                    Composer $composer6 = $composer3;
                                    $composer6.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer6);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                    $composer5.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer5);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                    $composer.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    ComposerKt.sourceInformationMarkerEnd($composer);
                                    Dest destInvoke$lambda$8 = AnonymousClass1.invoke$lambda$7(mutableState);
                                    $composer.startReplaceGroup(300937592);
                                    ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                                    invalid$iv = $composer.changed(mutableState);
                                    Object it$iv10 = $composer.rememberedValue();
                                    if (!invalid$iv || it$iv10 == Composer.INSTANCE.getEmpty()) {
                                        value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                            }
                                        };
                                        $composer.updateRememberedValue(value$iv4);
                                    } else {
                                        value$iv4 = it$iv10;
                                    }
                                    $composer.endReplaceGroup();
                                    IsuKt.BottomBar(destInvoke$lambda$8, (Function1) value$iv4, $composer, 0);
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
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv3 = localMap$iv$iv2;
                                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                                $composer$iv2 = $composer2;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                int i10 = ((6 >> 6) & 112) | 6;
                                $composer3 = $composer$iv2;
                                str2 = "C:isu.kt#eg3owz";
                                ComposerKt.sourceInformationMarkerStart($composer3, 1362812438, "C:isu.kt#eg3owz");
                                $composer3.startReplaceGroup(1706529677);
                                ComposerKt.sourceInformation($composer3, "*248@10687L247,258@11266L19,253@10967L3189");
                                while (r95.hasNext()) {
                                    Modifier materialized$iv$iv6 = materialized$iv$iv;
                                    if (d == AnonymousClass1.invoke$lambda$7(mutableState24)) {
                                        active = true;
                                    } else {
                                        active = false;
                                    }
                                    if (active) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.0f;
                                    }
                                    Composer $composer7 = $composer2;
                                    runner = runner3;
                                    Composer $composer$iv5 = $composer$iv2;
                                    Modifier modifier2 = modifier$iv3;
                                    final State stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "pane-" + d, null, $composer3, 48, 20);
                                    mutableState2 = mutableState24;
                                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    if (active) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    Modifier modifierAlpha2 = AlphaKt.alpha(ZIndexModifierKt.zIndex(modifierFillMaxSize$default2, f2), stateAnimateFloatAsState2.getValue().floatValue());
                                    $composer3.startReplaceGroup(1706548476);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                    invalid$iv2 = $composer3.changed(stateAnimateFloatAsState2);
                                    Composer $this$cache$iv3 = $composer3;
                                    Object it$iv11 = $this$cache$iv3.rememberedValue();
                                    if (!invalid$iv2) {
                                    }
                                    value$iv5 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$29$lambda$28$lambda$7$lambda$6(stateAnimateFloatAsState2, (GraphicsLayerScope) obj);
                                        }
                                    };
                                    $this$cache$iv3.updateRememberedValue(value$iv5);
                                    $composer3.endReplaceGroup();
                                    Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierAlpha2, (Function1) value$iv5);
                                    $composer3.startReplaceGroup(1706552653);
                                    ComposerKt.sourceInformation($composer3, "261@11475L546");
                                    if (active) {
                                        companionPointerInput = Modifier.INSTANCE;
                                    } else {
                                        Modifier.Companion companion2 = Modifier.INSTANCE;
                                        Unit unit11 = Unit.INSTANCE;
                                        $composer3.startReplaceGroup(1706555691);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                        $this$cache$iv = $composer3;
                                        value$iv6 = $this$cache$iv.rememberedValue();
                                        if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                                            value$iv6 = new isu$onCreate$2$1$6$1$4$1$2$1(null);
                                            $this$cache$iv.updateRememberedValue(value$iv6);
                                        }
                                        $composer3.endReplaceGroup();
                                        companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion2, unit11, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6);
                                    }
                                    $composer3.endReplaceGroup();
                                    Modifier modifier$iv6 = modifierGraphicsLayer2.then(companionPointerInput);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 733328855, str5);
                                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int $changed$iv$iv5 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str3);
                                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                    String str9 = str3;
                                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str4);
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function3 = constructor2;
                                        $composer3.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer3.useNode();
                                    }
                                    String str10 = str4;
                                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                                    String str11 = str5;
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    $composer$iv3 = $composer3;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -2146769399, str);
                                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                    int i12 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 325374998, str2);
                                    switch (WhenMappings.$EnumSwitchMapping$0[d.ordinal()]) {
                                        case 1:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            MutableState<TweakCategory> mutableState27 = mutableState22;
                                            mutableState3 = mutableState20;
                                            context = context4;
                                            mutableState4 = mutableState19;
                                            $composer$iv3.startReplaceGroup(1534516956);
                                            ComposerKt.sourceInformation($composer$iv3, "276@12382L22,277@12462L23,278@12539L19,273@12193L404");
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$110 = AnonymousClass1.invoke$lambda$17(mutableState4);
                                            $composer$iv3.startReplaceGroup(1534522622);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            invalid$iv3 = $composer$iv3.changedInstance(context);
                                            Object it$iv12 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv3) {
                                                value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv7);
                                            } else {
                                                value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv7);
                                            }
                                            Function1 function14 = (Function1) value$iv7;
                                            $composer$iv3.endReplaceGroup();
                                            $composer$iv3.startReplaceGroup(1534525183);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            isuVar = isuVar3;
                                            invalid$iv4 = $composer$iv3.changed(isuVar) | $composer$iv3.changedInstance(context);
                                            mutableState5 = mutableState27;
                                            value$iv8 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv4) {
                                                mutableState6 = mutableState4;
                                                if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                Function0 function15 = (Function0) value$iv8;
                                                $composer$iv3.endReplaceGroup();
                                                $composer$iv3.startReplaceGroup(1534527643);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                mutableState7 = mutableState2;
                                                invalid$iv5 = $composer$iv3.changed(mutableState7);
                                                context2 = context;
                                                value$iv9 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv5) {
                                                    mutableState8 = mutableState23;
                                                    if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                    }
                                                    $composer$iv3.endReplaceGroup();
                                                    RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$110, function14, function15, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                    $composer$iv3.endReplaceGroup();
                                                    Unit unit12 = Unit.INSTANCE;
                                                } else {
                                                    mutableState8 = mutableState23;
                                                }
                                                value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv9);
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$110, function14, function15, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit13 = Unit.INSTANCE;
                                            } else {
                                                mutableState6 = mutableState4;
                                            }
                                            value$iv8 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m118x752b2a40(isuVar, context);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv8);
                                            Function0 function16 = (Function0) value$iv8;
                                            $composer$iv3.endReplaceGroup();
                                            $composer$iv3.startReplaceGroup(1534527643);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            mutableState7 = mutableState2;
                                            invalid$iv5 = $composer$iv3.changed(mutableState7);
                                            context2 = context;
                                            value$iv9 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv5) {
                                                mutableState8 = mutableState23;
                                                if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$110, function14, function16, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit14 = Unit.INSTANCE;
                                            } else {
                                                mutableState8 = mutableState23;
                                            }
                                            value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv9);
                                            $composer$iv3.endReplaceGroup();
                                            RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$110, function14, function16, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit15 = Unit.INSTANCE;
                                            break;
                                        case 2:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            mutableState3 = mutableState20;
                                            $composer$iv3.startReplaceGroup(1534531303);
                                            ComposerKt.sourceInformation($composer$iv3, "280@12650L127");
                                            ScriptsScreenKt.ScriptsScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit16 = Unit.INSTANCE;
                                            context2 = context4;
                                            mutableState5 = mutableState22;
                                            mutableState6 = mutableState19;
                                            mutableState8 = mutableState23;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 3:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState3 = mutableState20;
                                            final Context context7 = context4;
                                            final MutableState mutableState28 = mutableState19;
                                            $composer$iv3.startReplaceGroup(1534537377);
                                            ComposerKt.sourceInformation($composer$iv3, "285@12968L22,287@13102L17,289@13241L22,283@12829L473");
                                            TweakCategory tweakCategoryInvoke$lambda$21 = AnonymousClass1.invoke$lambda$20(mutableState22);
                                            $composer$iv3.startReplaceGroup(1534541374);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv = $composer$iv3.rememberedValue();
                                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                mutableState9 = mutableState22;
                                                value$iv10 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m120xc8bdf548(mutableState9, (TweakCategory) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv10);
                                            } else {
                                                mutableState9 = mutableState22;
                                                value$iv10 = it$iv;
                                            }
                                            Function1 function17 = (Function1) value$iv10;
                                            $composer$iv3.endReplaceGroup();
                                            TweakSub tweakSubInvoke$lambda$24 = AnonymousClass1.invoke$lambda$23(mutableState23);
                                            $composer$iv3.startReplaceGroup(1534545657);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv2 = $composer$iv3.rememberedValue();
                                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                value$iv11 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m121xf2875acc(mutableState23, (TweakSub) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv11);
                                            } else {
                                                value$iv11 = it$iv2;
                                            }
                                            Function1 function18 = (Function1) value$iv11;
                                            $composer$iv3.endReplaceGroup();
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$111 = AnonymousClass1.invoke$lambda$17(mutableState28);
                                            $composer$iv3.startReplaceGroup(1534550110);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            invalid$iv6 = $composer$iv3.changedInstance(context7);
                                            Object it$iv13 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv6) {
                                                break;
                                            }
                                            value$iv12 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda4
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m122x53136a25(context7, mutableState28, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv12);
                                            $composer$iv3.endReplaceGroup();
                                            TweaksScreenKt.TweaksScreen(tweakCategoryInvoke$lambda$21, function17, tweakSubInvoke$lambda$24, function18, tiramisuSettingsInvoke$lambda$111, (Function1) value$iv12, $composer$iv3, TweakCategory.$stable | 3120);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit17 = Unit.INSTANCE;
                                            context2 = context7;
                                            mutableState5 = mutableState9;
                                            mutableState6 = mutableState28;
                                            mutableState8 = mutableState23;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 4:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState3 = mutableState20;
                                            $composer$iv3.startReplaceGroup(1534553896);
                                            ComposerKt.sourceInformation($composer$iv3, "291@13356L128");
                                            TerminalScreenKt.TerminalScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit18 = Unit.INSTANCE;
                                            context2 = context4;
                                            mutableState21 = mutableState21;
                                            mutableState6 = mutableState19;
                                            mutableState8 = mutableState23;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 5:
                                            $composer$iv3.startReplaceGroup(1534560063);
                                            ComposerKt.sourceInformation($composer$iv3, "296@13666L22,298@13806L21,300@13948L22,294@13538L471");
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$112 = AnonymousClass1.invoke$lambda$17(mutableState19);
                                            $composer$iv3.startReplaceGroup(1534563710);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            final Context context8 = context4;
                                            invalid$iv7 = $composer$iv3.changedInstance(context8);
                                            value$iv13 = $composer$iv3.rememberedValue();
                                            if (invalid$iv7) {
                                                break;
                                            }
                                            mutableState10 = mutableState19;
                                            value$iv13 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda5
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m123x7cdccfbe(context8, mutableState10, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv13);
                                            Function1 function19 = (Function1) value$iv13;
                                            $composer$iv3.endReplaceGroup();
                                            SettingsPage settingsPageInvoke$lambda$27 = AnonymousClass1.invoke$lambda$26(mutableState20);
                                            $composer$iv3.startReplaceGroup(1534568189);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            value$iv14 = $composer$iv3.rememberedValue();
                                            if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                                                mutableState11 = mutableState20;
                                                value$iv14 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda6
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m124xa6a63542(mutableState11, (SettingsPage) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv14);
                                            } else {
                                                mutableState11 = mutableState20;
                                            }
                                            Function1 function110 = (Function1) value$iv14;
                                            $composer$iv3.endReplaceGroup();
                                            SettingsGroup settingsGroupInvoke$lambda$210 = AnonymousClass1.invoke$lambda$29(mutableState21);
                                            $composer$iv3.startReplaceGroup(1534572734);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv3 = $composer$iv3.rememberedValue();
                                            mutableState3 = mutableState11;
                                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                value$iv15 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda7
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m125xd06f9ac6(mutableState21, (SettingsGroup) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv15);
                                            } else {
                                                value$iv15 = it$iv3;
                                            }
                                            $composer$iv3.endReplaceGroup();
                                            SettingsScreenKt.SettingsScreen(tiramisuSettingsInvoke$lambda$112, function19, settingsPageInvoke$lambda$27, function110, settingsGroupInvoke$lambda$210, (Function1) value$iv15, $composer$iv3, 199680);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit19 = Unit.INSTANCE;
                                            context2 = context8;
                                            mutableState21 = mutableState21;
                                            mutableState6 = mutableState10;
                                            mutableState8 = mutableState23;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 6:
                                            $composer$iv3.startReplaceGroup(1534576262);
                                            ComposerKt.sourceInformation($composer$iv3, "302@14058L30");
                                            AdbScreenKt.AdbScreen(AnonymousClass1.invoke$lambda$17(mutableState19), $composer$iv3, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit110 = Unit.INSTANCE;
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            mutableState8 = mutableState23;
                                            mutableState3 = mutableState20;
                                            context2 = context4;
                                            mutableState6 = mutableState19;
                                            mutableState7 = mutableState2;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            break;
                                        default:
                                            $composer$iv3.startReplaceGroup(1534516621);
                                            $composer$iv3.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    str5 = str11;
                                    context4 = context2;
                                    modifier$iv = modifier$iv;
                                    modifier$iv3 = modifier2;
                                    str = str;
                                    str2 = str2;
                                    $composer3 = $composer3;
                                    materialized$iv$iv = materialized$iv$iv6;
                                    $composer$iv2 = $composer$iv5;
                                    $composer2 = $composer7;
                                    mutableState19 = mutableState6;
                                    mutableState23 = mutableState8;
                                    mutableState21 = mutableState21;
                                    isuVar3 = isuVar;
                                    measurePolicy$iv2 = measurePolicy$iv2;
                                    function2 = function2;
                                    localMap$iv$iv3 = localMap$iv$iv3;
                                    mutableState24 = mutableState7;
                                    localMap$iv$iv = localMap$iv$iv;
                                    mutableState22 = mutableState5;
                                    function6 = function6;
                                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                                    runner3 = runner;
                                    mutableState20 = mutableState3;
                                    propagateMinConstraints$iv2 = propagateMinConstraints$iv2;
                                    $composer$iv = $composer$iv;
                                    str3 = str9;
                                    contentAlignment$iv2 = contentAlignment$iv2;
                                    str4 = str10;
                                }
                                Composer $composer8 = $composer2;
                                mutableState = mutableState24;
                                Composer $composer9 = $composer3;
                                $composer9.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer9);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer8.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                ComposerKt.sourceInformationMarkerEnd($composer8);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                Dest destInvoke$lambda$9 = AnonymousClass1.invoke$lambda$7(mutableState);
                                $composer.startReplaceGroup(300937592);
                                ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                                invalid$iv = $composer.changed(mutableState);
                                Object it$iv14 = $composer.rememberedValue();
                                if (!invalid$iv) {
                                    value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                } else {
                                    value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                }
                                $composer.endReplaceGroup();
                                IsuKt.BottomBar(destInvoke$lambda$9, (Function1) value$iv4, $composer, 0);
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
                            localMap$iv$iv = localMap$iv$iv5;
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                            str = "C73@3429L9:Box.kt#2w3rfo";
                            ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                            int i14 = ((0 >> 6) & 112) | 6;
                            $composer$iv = $composer;
                            $composer2 = $composer$iv;
                            ComposerKt.sourceInformationMarkerStart($composer2, 2084161872, "C240@10255L213,245@10497L3719:isu.kt#eg3owz");
                            AnimateAsStateKt.animateFloatAsState(1.0f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "paneAlpha", null, $composer2, 3126, 20);
                            Modifier modifier$iv7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart($composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int $changed$iv$iv6 = (6 << 3) & 112;
                            propagateMinConstraints$iv = false;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                            materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            modifier$iv = modifier$iv7;
                            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer2);
                            function2 = constructor;
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                                measurePolicy$iv2 = measurePolicy$iv;
                                localMap$iv$iv3 = localMap$iv$iv2;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                }
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                                $composer$iv2 = $composer2;
                                ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                                int i16 = ((6 >> 6) & 112) | 6;
                                $composer3 = $composer$iv2;
                                str2 = "C:isu.kt#eg3owz";
                                ComposerKt.sourceInformationMarkerStart($composer3, 1362812438, "C:isu.kt#eg3owz");
                                $composer3.startReplaceGroup(1706529677);
                                ComposerKt.sourceInformation($composer3, "*248@10687L247,258@11266L19,253@10967L3189");
                                while (r95.hasNext()) {
                                    Modifier materialized$iv$iv8 = materialized$iv$iv;
                                    if (d == AnonymousClass1.invoke$lambda$7(mutableState24)) {
                                        active = true;
                                    } else {
                                        active = false;
                                    }
                                    if (active) {
                                        f = 1.0f;
                                    } else {
                                        f = 0.0f;
                                    }
                                    Composer $composer10 = $composer2;
                                    runner = runner3;
                                    Composer $composer$iv6 = $composer$iv2;
                                    Modifier modifier3 = modifier$iv3;
                                    final State stateAnimateFloatAsState3 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "pane-" + d, null, $composer3, 48, 20);
                                    mutableState2 = mutableState24;
                                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    if (active) {
                                        f2 = 1.0f;
                                    } else {
                                        f2 = 0.0f;
                                    }
                                    Modifier modifierAlpha3 = AlphaKt.alpha(ZIndexModifierKt.zIndex(modifierFillMaxSize$default3, f2), stateAnimateFloatAsState3.getValue().floatValue());
                                    $composer3.startReplaceGroup(1706548476);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                    invalid$iv2 = $composer3.changed(stateAnimateFloatAsState3);
                                    Composer $this$cache$iv4 = $composer3;
                                    Object it$iv15 = $this$cache$iv4.rememberedValue();
                                    if (!invalid$iv2) {
                                    }
                                    value$iv5 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda11
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$29$lambda$28$lambda$7$lambda$6(stateAnimateFloatAsState3, (GraphicsLayerScope) obj);
                                        }
                                    };
                                    $this$cache$iv4.updateRememberedValue(value$iv5);
                                    $composer3.endReplaceGroup();
                                    Modifier modifierGraphicsLayer3 = GraphicsLayerModifierKt.graphicsLayer(modifierAlpha3, (Function1) value$iv5);
                                    $composer3.startReplaceGroup(1706552653);
                                    ComposerKt.sourceInformation($composer3, "261@11475L546");
                                    if (active) {
                                        companionPointerInput = Modifier.INSTANCE;
                                    } else {
                                        Modifier.Companion companion3 = Modifier.INSTANCE;
                                        Unit unit111 = Unit.INSTANCE;
                                        $composer3.startReplaceGroup(1706555691);
                                        ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                        $this$cache$iv = $composer3;
                                        value$iv6 = $this$cache$iv.rememberedValue();
                                        if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                                            value$iv6 = new isu$onCreate$2$1$6$1$4$1$2$1(null);
                                            $this$cache$iv.updateRememberedValue(value$iv6);
                                        }
                                        $composer3.endReplaceGroup();
                                        companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion3, unit111, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6);
                                    }
                                    $composer3.endReplaceGroup();
                                    Modifier modifier$iv8 = modifierGraphicsLayer3.then(companionPointerInput);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 733328855, str5);
                                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int $changed$iv$iv7 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str3);
                                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                                    String str12 = str3;
                                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str4);
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function3 = constructor2;
                                        $composer3.createNode(function3);
                                    } else {
                                        function3 = constructor2;
                                        $composer3.useNode();
                                    }
                                    String str13 = str4;
                                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                                    String str14 = str5;
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    }
                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                                    $composer$iv3 = $composer3;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -2146769399, str);
                                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                                    int i18 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 325374998, str2);
                                    switch (WhenMappings.$EnumSwitchMapping$0[d.ordinal()]) {
                                        case 1:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            MutableState<TweakCategory> mutableState29 = mutableState22;
                                            mutableState3 = mutableState20;
                                            context = context4;
                                            mutableState4 = mutableState19;
                                            $composer$iv3.startReplaceGroup(1534516956);
                                            ComposerKt.sourceInformation($composer$iv3, "276@12382L22,277@12462L23,278@12539L19,273@12193L404");
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$113 = AnonymousClass1.invoke$lambda$17(mutableState4);
                                            $composer$iv3.startReplaceGroup(1534522622);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            invalid$iv3 = $composer$iv3.changedInstance(context);
                                            Object it$iv16 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv3) {
                                                value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv7);
                                            } else {
                                                value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv7);
                                            }
                                            Function1 function111 = (Function1) value$iv7;
                                            $composer$iv3.endReplaceGroup();
                                            $composer$iv3.startReplaceGroup(1534525183);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            isuVar = isuVar3;
                                            invalid$iv4 = $composer$iv3.changed(isuVar) | $composer$iv3.changedInstance(context);
                                            mutableState5 = mutableState29;
                                            value$iv8 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv4) {
                                                mutableState6 = mutableState4;
                                                if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                Function0 function112 = (Function0) value$iv8;
                                                $composer$iv3.endReplaceGroup();
                                                $composer$iv3.startReplaceGroup(1534527643);
                                                ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                                mutableState7 = mutableState2;
                                                invalid$iv5 = $composer$iv3.changed(mutableState7);
                                                context2 = context;
                                                value$iv9 = $composer$iv3.rememberedValue();
                                                if (!invalid$iv5) {
                                                    mutableState8 = mutableState23;
                                                    if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                    }
                                                    $composer$iv3.endReplaceGroup();
                                                    RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$113, function111, function112, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                    $composer$iv3.endReplaceGroup();
                                                    Unit unit112 = Unit.INSTANCE;
                                                } else {
                                                    mutableState8 = mutableState23;
                                                }
                                                value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv9);
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$113, function111, function112, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit113 = Unit.INSTANCE;
                                            } else {
                                                mutableState6 = mutableState4;
                                            }
                                            value$iv8 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m118x752b2a40(isuVar, context);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv8);
                                            Function0 function113 = (Function0) value$iv8;
                                            $composer$iv3.endReplaceGroup();
                                            $composer$iv3.startReplaceGroup(1534527643);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            mutableState7 = mutableState2;
                                            invalid$iv5 = $composer$iv3.changed(mutableState7);
                                            context2 = context;
                                            value$iv9 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv5) {
                                                mutableState8 = mutableState23;
                                                if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$113, function111, function113, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit114 = Unit.INSTANCE;
                                            } else {
                                                mutableState8 = mutableState23;
                                            }
                                            value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv9);
                                            $composer$iv3.endReplaceGroup();
                                            RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$113, function111, function113, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit115 = Unit.INSTANCE;
                                            break;
                                        case 2:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            mutableState3 = mutableState20;
                                            $composer$iv3.startReplaceGroup(1534531303);
                                            ComposerKt.sourceInformation($composer$iv3, "280@12650L127");
                                            ScriptsScreenKt.ScriptsScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit116 = Unit.INSTANCE;
                                            context2 = context4;
                                            mutableState5 = mutableState22;
                                            mutableState6 = mutableState19;
                                            mutableState8 = mutableState23;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 3:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState3 = mutableState20;
                                            final Context context9 = context4;
                                            final MutableState mutableState210 = mutableState19;
                                            $composer$iv3.startReplaceGroup(1534537377);
                                            ComposerKt.sourceInformation($composer$iv3, "285@12968L22,287@13102L17,289@13241L22,283@12829L473");
                                            TweakCategory tweakCategoryInvoke$lambda$22 = AnonymousClass1.invoke$lambda$20(mutableState22);
                                            $composer$iv3.startReplaceGroup(1534541374);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv = $composer$iv3.rememberedValue();
                                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                                mutableState9 = mutableState22;
                                                value$iv10 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m120xc8bdf548(mutableState9, (TweakCategory) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv10);
                                            } else {
                                                mutableState9 = mutableState22;
                                                value$iv10 = it$iv;
                                            }
                                            Function1 function114 = (Function1) value$iv10;
                                            $composer$iv3.endReplaceGroup();
                                            TweakSub tweakSubInvoke$lambda$25 = AnonymousClass1.invoke$lambda$23(mutableState23);
                                            $composer$iv3.startReplaceGroup(1534545657);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv2 = $composer$iv3.rememberedValue();
                                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                                value$iv11 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda3
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m121xf2875acc(mutableState23, (TweakSub) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv11);
                                            } else {
                                                value$iv11 = it$iv2;
                                            }
                                            Function1 function115 = (Function1) value$iv11;
                                            $composer$iv3.endReplaceGroup();
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$114 = AnonymousClass1.invoke$lambda$17(mutableState210);
                                            $composer$iv3.startReplaceGroup(1534550110);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            invalid$iv6 = $composer$iv3.changedInstance(context9);
                                            Object it$iv17 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv6) {
                                                break;
                                            }
                                            value$iv12 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda4
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m122x53136a25(context9, mutableState210, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv12);
                                            $composer$iv3.endReplaceGroup();
                                            TweaksScreenKt.TweaksScreen(tweakCategoryInvoke$lambda$22, function114, tweakSubInvoke$lambda$25, function115, tiramisuSettingsInvoke$lambda$114, (Function1) value$iv12, $composer$iv3, TweakCategory.$stable | 3120);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit117 = Unit.INSTANCE;
                                            context2 = context9;
                                            mutableState5 = mutableState9;
                                            mutableState6 = mutableState210;
                                            mutableState8 = mutableState23;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 4:
                                            $composer$iv3 = $composer$iv3;
                                            mutableState3 = mutableState20;
                                            $composer$iv3.startReplaceGroup(1534553896);
                                            ComposerKt.sourceInformation($composer$iv3, "291@13356L128");
                                            TerminalScreenKt.TerminalScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit118 = Unit.INSTANCE;
                                            context2 = context4;
                                            mutableState21 = mutableState21;
                                            mutableState6 = mutableState19;
                                            mutableState8 = mutableState23;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 5:
                                            $composer$iv3.startReplaceGroup(1534560063);
                                            ComposerKt.sourceInformation($composer$iv3, "296@13666L22,298@13806L21,300@13948L22,294@13538L471");
                                            TiramisuSettings tiramisuSettingsInvoke$lambda$115 = AnonymousClass1.invoke$lambda$17(mutableState19);
                                            $composer$iv3.startReplaceGroup(1534563710);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            final Context context10 = context4;
                                            invalid$iv7 = $composer$iv3.changedInstance(context10);
                                            value$iv13 = $composer$iv3.rememberedValue();
                                            if (invalid$iv7) {
                                                break;
                                            }
                                            mutableState10 = mutableState19;
                                            value$iv13 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda5
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m123x7cdccfbe(context10, mutableState10, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv13);
                                            Function1 function116 = (Function1) value$iv13;
                                            $composer$iv3.endReplaceGroup();
                                            SettingsPage settingsPageInvoke$lambda$28 = AnonymousClass1.invoke$lambda$26(mutableState20);
                                            $composer$iv3.startReplaceGroup(1534568189);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            value$iv14 = $composer$iv3.rememberedValue();
                                            if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                                                mutableState11 = mutableState20;
                                                value$iv14 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda6
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m124xa6a63542(mutableState11, (SettingsPage) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv14);
                                            } else {
                                                mutableState11 = mutableState20;
                                            }
                                            Function1 function117 = (Function1) value$iv14;
                                            $composer$iv3.endReplaceGroup();
                                            SettingsGroup settingsGroupInvoke$lambda$211 = AnonymousClass1.invoke$lambda$29(mutableState21);
                                            $composer$iv3.startReplaceGroup(1534572734);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            it$iv3 = $composer$iv3.rememberedValue();
                                            mutableState3 = mutableState11;
                                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                                value$iv15 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda7
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return isu.C23112.AnonymousClass1.AnonymousClass6.m125xd06f9ac6(mutableState21, (SettingsGroup) obj);
                                                    }
                                                };
                                                $composer$iv3.updateRememberedValue(value$iv15);
                                            } else {
                                                value$iv15 = it$iv3;
                                            }
                                            $composer$iv3.endReplaceGroup();
                                            SettingsScreenKt.SettingsScreen(tiramisuSettingsInvoke$lambda$115, function116, settingsPageInvoke$lambda$28, function117, settingsGroupInvoke$lambda$211, (Function1) value$iv15, $composer$iv3, 199680);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit119 = Unit.INSTANCE;
                                            context2 = context10;
                                            mutableState21 = mutableState21;
                                            mutableState6 = mutableState10;
                                            mutableState8 = mutableState23;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            mutableState7 = mutableState2;
                                            break;
                                        case 6:
                                            $composer$iv3.startReplaceGroup(1534576262);
                                            ComposerKt.sourceInformation($composer$iv3, "302@14058L30");
                                            AdbScreenKt.AdbScreen(AnonymousClass1.invoke$lambda$17(mutableState19), $composer$iv3, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit1110 = Unit.INSTANCE;
                                            $composer$iv3 = $composer$iv3;
                                            mutableState21 = mutableState21;
                                            mutableState8 = mutableState23;
                                            mutableState3 = mutableState20;
                                            context2 = context4;
                                            mutableState6 = mutableState19;
                                            mutableState7 = mutableState2;
                                            mutableState5 = mutableState22;
                                            isuVar = isuVar3;
                                            break;
                                        default:
                                            $composer$iv3.startReplaceGroup(1534516621);
                                            $composer$iv3.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                    }
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    str5 = str14;
                                    context4 = context2;
                                    modifier$iv = modifier$iv;
                                    modifier$iv3 = modifier3;
                                    str = str;
                                    str2 = str2;
                                    $composer3 = $composer3;
                                    materialized$iv$iv = materialized$iv$iv8;
                                    $composer$iv2 = $composer$iv6;
                                    $composer2 = $composer10;
                                    mutableState19 = mutableState6;
                                    mutableState23 = mutableState8;
                                    mutableState21 = mutableState21;
                                    isuVar3 = isuVar;
                                    measurePolicy$iv2 = measurePolicy$iv2;
                                    function2 = function2;
                                    localMap$iv$iv3 = localMap$iv$iv3;
                                    mutableState24 = mutableState7;
                                    localMap$iv$iv = localMap$iv$iv;
                                    mutableState22 = mutableState5;
                                    function6 = function6;
                                    propagateMinConstraints$iv = propagateMinConstraints$iv;
                                    runner3 = runner;
                                    mutableState20 = mutableState3;
                                    propagateMinConstraints$iv2 = propagateMinConstraints$iv2;
                                    $composer$iv = $composer$iv;
                                    str3 = str12;
                                    contentAlignment$iv2 = contentAlignment$iv2;
                                    str4 = str13;
                                }
                                Composer $composer11 = $composer2;
                                mutableState = mutableState24;
                                Composer $composer12 = $composer3;
                                $composer12.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer12);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                                $composer11.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer11);
                                ComposerKt.sourceInformationMarkerEnd($composer11);
                                ComposerKt.sourceInformationMarkerEnd($composer11);
                                ComposerKt.sourceInformationMarkerEnd($composer11);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                Dest destInvoke$lambda$10 = AnonymousClass1.invoke$lambda$7(mutableState);
                                $composer.startReplaceGroup(300937592);
                                ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                                invalid$iv = $composer.changed(mutableState);
                                Object it$iv18 = $composer.rememberedValue();
                                if (!invalid$iv) {
                                    value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                } else {
                                    value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv4);
                                }
                                $composer.endReplaceGroup();
                                IsuKt.BottomBar(destInvoke$lambda$10, (Function1) value$iv4, $composer, 0);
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
                            measurePolicy$iv2 = measurePolicy$iv;
                            localMap$iv$iv3 = localMap$iv$iv2;
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                            Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i19 = ($changed$iv$iv$iv6 >> 6) & 14;
                            $composer$iv2 = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                            int i110 = ((6 >> 6) & 112) | 6;
                            $composer3 = $composer$iv2;
                            str2 = "C:isu.kt#eg3owz";
                            ComposerKt.sourceInformationMarkerStart($composer3, 1362812438, "C:isu.kt#eg3owz");
                            $composer3.startReplaceGroup(1706529677);
                            ComposerKt.sourceInformation($composer3, "*248@10687L247,258@11266L19,253@10967L3189");
                            while (r95.hasNext()) {
                                Modifier materialized$iv$iv10 = materialized$iv$iv;
                                if (d == AnonymousClass1.invoke$lambda$7(mutableState24)) {
                                    active = true;
                                } else {
                                    active = false;
                                }
                                if (active) {
                                    f = 1.0f;
                                } else {
                                    f = 0.0f;
                                }
                                Composer $composer13 = $composer2;
                                runner = runner3;
                                Composer $composer$iv7 = $composer$iv2;
                                Modifier modifier4 = modifier$iv3;
                                final State stateAnimateFloatAsState4 = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(MenuKt.InTransitionDuration, 0, null, 6, null), 0.0f, "pane-" + d, null, $composer3, 48, 20);
                                mutableState2 = mutableState24;
                                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                if (active) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                Modifier modifierAlpha4 = AlphaKt.alpha(ZIndexModifierKt.zIndex(modifierFillMaxSize$default4, f2), stateAnimateFloatAsState4.getValue().floatValue());
                                $composer3.startReplaceGroup(1706548476);
                                ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                invalid$iv2 = $composer3.changed(stateAnimateFloatAsState4);
                                Composer $this$cache$iv5 = $composer3;
                                Object it$iv19 = $this$cache$iv5.rememberedValue();
                                if (!invalid$iv2) {
                                }
                                value$iv5 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$29$lambda$28$lambda$7$lambda$6(stateAnimateFloatAsState4, (GraphicsLayerScope) obj);
                                    }
                                };
                                $this$cache$iv5.updateRememberedValue(value$iv5);
                                $composer3.endReplaceGroup();
                                Modifier modifierGraphicsLayer4 = GraphicsLayerModifierKt.graphicsLayer(modifierAlpha4, (Function1) value$iv5);
                                $composer3.startReplaceGroup(1706552653);
                                ComposerKt.sourceInformation($composer3, "261@11475L546");
                                if (active) {
                                    companionPointerInput = Modifier.INSTANCE;
                                } else {
                                    Modifier.Companion companion4 = Modifier.INSTANCE;
                                    Unit unit1111 = Unit.INSTANCE;
                                    $composer3.startReplaceGroup(1706555691);
                                    ComposerKt.sourceInformation($composer3, "CC(remember):isu.kt#9igjgp");
                                    $this$cache$iv = $composer3;
                                    value$iv6 = $this$cache$iv.rememberedValue();
                                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                                        value$iv6 = new isu$onCreate$2$1$6$1$4$1$2$1(null);
                                        $this$cache$iv.updateRememberedValue(value$iv6);
                                    }
                                    $composer3.endReplaceGroup();
                                    companionPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion4, unit1111, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv6);
                                }
                                $composer3.endReplaceGroup();
                                Modifier modifier$iv9 = modifierGraphicsLayer4.then(companionPointerInput);
                                ComposerKt.sourceInformationMarkerStart($composer3, 733328855, str5);
                                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int $changed$iv$iv8 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str3);
                                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                                String str15 = str3;
                                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str4);
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    function3 = constructor2;
                                    $composer3.createNode(function3);
                                } else {
                                    function3 = constructor2;
                                    $composer3.useNode();
                                }
                                String str16 = str4;
                                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                                String str17 = str5;
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                }
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                                int i111 = ($changed$iv$iv$iv8 >> 6) & 14;
                                $composer$iv3 = $composer3;
                                ComposerKt.sourceInformationMarkerStart($composer$iv3, -2146769399, str);
                                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                                int i112 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer$iv3, 325374998, str2);
                                switch (WhenMappings.$EnumSwitchMapping$0[d.ordinal()]) {
                                    case 1:
                                        $composer$iv3 = $composer$iv3;
                                        mutableState21 = mutableState21;
                                        MutableState<TweakCategory> mutableState211 = mutableState22;
                                        mutableState3 = mutableState20;
                                        context = context4;
                                        mutableState4 = mutableState19;
                                        $composer$iv3.startReplaceGroup(1534516956);
                                        ComposerKt.sourceInformation($composer$iv3, "276@12382L22,277@12462L23,278@12539L19,273@12193L404");
                                        TiramisuSettings tiramisuSettingsInvoke$lambda$116 = AnonymousClass1.invoke$lambda$17(mutableState4);
                                        $composer$iv3.startReplaceGroup(1534522622);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        invalid$iv3 = $composer$iv3.changedInstance(context);
                                        Object it$iv110 = $composer$iv3.rememberedValue();
                                        if (!invalid$iv3) {
                                            value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv7);
                                        } else {
                                            value$iv7 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda12
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m117x3c3cf5db(context, mutableState4, (TiramisuSettings) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv7);
                                        }
                                        Function1 function118 = (Function1) value$iv7;
                                        $composer$iv3.endReplaceGroup();
                                        $composer$iv3.startReplaceGroup(1534525183);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        isuVar = isuVar3;
                                        invalid$iv4 = $composer$iv3.changed(isuVar) | $composer$iv3.changedInstance(context);
                                        mutableState5 = mutableState211;
                                        value$iv8 = $composer$iv3.rememberedValue();
                                        if (!invalid$iv4) {
                                            mutableState6 = mutableState4;
                                            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                                            }
                                            Function0 function119 = (Function0) value$iv8;
                                            $composer$iv3.endReplaceGroup();
                                            $composer$iv3.startReplaceGroup(1534527643);
                                            ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                            mutableState7 = mutableState2;
                                            invalid$iv5 = $composer$iv3.changed(mutableState7);
                                            context2 = context;
                                            value$iv9 = $composer$iv3.rememberedValue();
                                            if (!invalid$iv5) {
                                                mutableState8 = mutableState23;
                                                if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                                }
                                                $composer$iv3.endReplaceGroup();
                                                RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$116, function118, function119, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                                $composer$iv3.endReplaceGroup();
                                                Unit unit1112 = Unit.INSTANCE;
                                            } else {
                                                mutableState8 = mutableState23;
                                            }
                                            value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv9);
                                            $composer$iv3.endReplaceGroup();
                                            RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$116, function118, function119, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit1113 = Unit.INSTANCE;
                                        } else {
                                            mutableState6 = mutableState4;
                                        }
                                        value$iv8 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return isu.C23112.AnonymousClass1.AnonymousClass6.m118x752b2a40(isuVar, context);
                                            }
                                        };
                                        $composer$iv3.updateRememberedValue(value$iv8);
                                        Function0 function1110 = (Function0) value$iv8;
                                        $composer$iv3.endReplaceGroup();
                                        $composer$iv3.startReplaceGroup(1534527643);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        mutableState7 = mutableState2;
                                        invalid$iv5 = $composer$iv3.changed(mutableState7);
                                        context2 = context;
                                        value$iv9 = $composer$iv3.rememberedValue();
                                        if (!invalid$iv5) {
                                            mutableState8 = mutableState23;
                                            if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                                            }
                                            $composer$iv3.endReplaceGroup();
                                            RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$116, function118, function1110, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                            $composer$iv3.endReplaceGroup();
                                            Unit unit1114 = Unit.INSTANCE;
                                        } else {
                                            mutableState8 = mutableState23;
                                        }
                                        value$iv9 = new Function0() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return isu.C23112.AnonymousClass1.AnonymousClass6.m119x9ef48fc4(mutableState7);
                                            }
                                        };
                                        $composer$iv3.updateRememberedValue(value$iv9);
                                        $composer$iv3.endReplaceGroup();
                                        RootScreenKt.RootScreen(runner, tiramisuSettingsInvoke$lambda$116, function118, function1110, (Function0) value$iv9, $composer$iv3, Runner.$stable, 0);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit1115 = Unit.INSTANCE;
                                        break;
                                    case 2:
                                        $composer$iv3 = $composer$iv3;
                                        mutableState21 = mutableState21;
                                        mutableState3 = mutableState20;
                                        $composer$iv3.startReplaceGroup(1534531303);
                                        ComposerKt.sourceInformation($composer$iv3, "280@12650L127");
                                        ScriptsScreenKt.ScriptsScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit1116 = Unit.INSTANCE;
                                        context2 = context4;
                                        mutableState5 = mutableState22;
                                        mutableState6 = mutableState19;
                                        mutableState8 = mutableState23;
                                        isuVar = isuVar3;
                                        mutableState7 = mutableState2;
                                        break;
                                    case 3:
                                        $composer$iv3 = $composer$iv3;
                                        mutableState3 = mutableState20;
                                        final Context context11 = context4;
                                        final MutableState mutableState212 = mutableState19;
                                        $composer$iv3.startReplaceGroup(1534537377);
                                        ComposerKt.sourceInformation($composer$iv3, "285@12968L22,287@13102L17,289@13241L22,283@12829L473");
                                        TweakCategory tweakCategoryInvoke$lambda$23 = AnonymousClass1.invoke$lambda$20(mutableState22);
                                        $composer$iv3.startReplaceGroup(1534541374);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        it$iv = $composer$iv3.rememberedValue();
                                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                                            mutableState9 = mutableState22;
                                            value$iv10 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m120xc8bdf548(mutableState9, (TweakCategory) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv10);
                                        } else {
                                            mutableState9 = mutableState22;
                                            value$iv10 = it$iv;
                                        }
                                        Function1 function1111 = (Function1) value$iv10;
                                        $composer$iv3.endReplaceGroup();
                                        TweakSub tweakSubInvoke$lambda$26 = AnonymousClass1.invoke$lambda$23(mutableState23);
                                        $composer$iv3.startReplaceGroup(1534545657);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        it$iv2 = $composer$iv3.rememberedValue();
                                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                            value$iv11 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m121xf2875acc(mutableState23, (TweakSub) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv11);
                                        } else {
                                            value$iv11 = it$iv2;
                                        }
                                        Function1 function1112 = (Function1) value$iv11;
                                        $composer$iv3.endReplaceGroup();
                                        TiramisuSettings tiramisuSettingsInvoke$lambda$117 = AnonymousClass1.invoke$lambda$17(mutableState212);
                                        $composer$iv3.startReplaceGroup(1534550110);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        invalid$iv6 = $composer$iv3.changedInstance(context11);
                                        Object it$iv111 = $composer$iv3.rememberedValue();
                                        if (!invalid$iv6) {
                                            break;
                                        }
                                        value$iv12 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda4
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return isu.C23112.AnonymousClass1.AnonymousClass6.m122x53136a25(context11, mutableState212, (TiramisuSettings) obj);
                                            }
                                        };
                                        $composer$iv3.updateRememberedValue(value$iv12);
                                        $composer$iv3.endReplaceGroup();
                                        TweaksScreenKt.TweaksScreen(tweakCategoryInvoke$lambda$23, function1111, tweakSubInvoke$lambda$26, function1112, tiramisuSettingsInvoke$lambda$117, (Function1) value$iv12, $composer$iv3, TweakCategory.$stable | 3120);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit1117 = Unit.INSTANCE;
                                        context2 = context11;
                                        mutableState5 = mutableState9;
                                        mutableState6 = mutableState212;
                                        mutableState8 = mutableState23;
                                        isuVar = isuVar3;
                                        mutableState7 = mutableState2;
                                        break;
                                    case 4:
                                        $composer$iv3 = $composer$iv3;
                                        mutableState3 = mutableState20;
                                        $composer$iv3.startReplaceGroup(1534553896);
                                        ComposerKt.sourceInformation($composer$iv3, "291@13356L128");
                                        TerminalScreenKt.TerminalScreen(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), $composer$iv3, 6, 0);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit1118 = Unit.INSTANCE;
                                        context2 = context4;
                                        mutableState21 = mutableState21;
                                        mutableState6 = mutableState19;
                                        mutableState8 = mutableState23;
                                        mutableState5 = mutableState22;
                                        isuVar = isuVar3;
                                        mutableState7 = mutableState2;
                                        break;
                                    case 5:
                                        $composer$iv3.startReplaceGroup(1534560063);
                                        ComposerKt.sourceInformation($composer$iv3, "296@13666L22,298@13806L21,300@13948L22,294@13538L471");
                                        TiramisuSettings tiramisuSettingsInvoke$lambda$118 = AnonymousClass1.invoke$lambda$17(mutableState19);
                                        $composer$iv3.startReplaceGroup(1534563710);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        final Context context12 = context4;
                                        invalid$iv7 = $composer$iv3.changedInstance(context12);
                                        value$iv13 = $composer$iv3.rememberedValue();
                                        if (invalid$iv7) {
                                            break;
                                        }
                                        mutableState10 = mutableState19;
                                        value$iv13 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return isu.C23112.AnonymousClass1.AnonymousClass6.m123x7cdccfbe(context12, mutableState10, (TiramisuSettings) obj);
                                            }
                                        };
                                        $composer$iv3.updateRememberedValue(value$iv13);
                                        Function1 function1113 = (Function1) value$iv13;
                                        $composer$iv3.endReplaceGroup();
                                        SettingsPage settingsPageInvoke$lambda$29 = AnonymousClass1.invoke$lambda$26(mutableState20);
                                        $composer$iv3.startReplaceGroup(1534568189);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        value$iv14 = $composer$iv3.rememberedValue();
                                        if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                                            mutableState11 = mutableState20;
                                            value$iv14 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda6
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m124xa6a63542(mutableState11, (SettingsPage) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv14);
                                        } else {
                                            mutableState11 = mutableState20;
                                        }
                                        Function1 function1114 = (Function1) value$iv14;
                                        $composer$iv3.endReplaceGroup();
                                        SettingsGroup settingsGroupInvoke$lambda$212 = AnonymousClass1.invoke$lambda$29(mutableState21);
                                        $composer$iv3.startReplaceGroup(1534572734);
                                        ComposerKt.sourceInformation($composer$iv3, "CC(remember):isu.kt#9igjgp");
                                        it$iv3 = $composer$iv3.rememberedValue();
                                        mutableState3 = mutableState11;
                                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                            value$iv15 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda7
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return isu.C23112.AnonymousClass1.AnonymousClass6.m125xd06f9ac6(mutableState21, (SettingsGroup) obj);
                                                }
                                            };
                                            $composer$iv3.updateRememberedValue(value$iv15);
                                        } else {
                                            value$iv15 = it$iv3;
                                        }
                                        $composer$iv3.endReplaceGroup();
                                        SettingsScreenKt.SettingsScreen(tiramisuSettingsInvoke$lambda$118, function1113, settingsPageInvoke$lambda$29, function1114, settingsGroupInvoke$lambda$212, (Function1) value$iv15, $composer$iv3, 199680);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit1119 = Unit.INSTANCE;
                                        context2 = context12;
                                        mutableState21 = mutableState21;
                                        mutableState6 = mutableState10;
                                        mutableState8 = mutableState23;
                                        mutableState5 = mutableState22;
                                        isuVar = isuVar3;
                                        mutableState7 = mutableState2;
                                        break;
                                    case 6:
                                        $composer$iv3.startReplaceGroup(1534576262);
                                        ComposerKt.sourceInformation($composer$iv3, "302@14058L30");
                                        AdbScreenKt.AdbScreen(AnonymousClass1.invoke$lambda$17(mutableState19), $composer$iv3, 0);
                                        $composer$iv3.endReplaceGroup();
                                        Unit unit11110 = Unit.INSTANCE;
                                        $composer$iv3 = $composer$iv3;
                                        mutableState21 = mutableState21;
                                        mutableState8 = mutableState23;
                                        mutableState3 = mutableState20;
                                        context2 = context4;
                                        mutableState6 = mutableState19;
                                        mutableState7 = mutableState2;
                                        mutableState5 = mutableState22;
                                        isuVar = isuVar3;
                                        break;
                                    default:
                                        $composer$iv3.startReplaceGroup(1534516621);
                                        $composer$iv3.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                str5 = str17;
                                context4 = context2;
                                modifier$iv = modifier$iv;
                                modifier$iv3 = modifier4;
                                str = str;
                                str2 = str2;
                                $composer3 = $composer3;
                                materialized$iv$iv = materialized$iv$iv10;
                                $composer$iv2 = $composer$iv7;
                                $composer2 = $composer13;
                                mutableState19 = mutableState6;
                                mutableState23 = mutableState8;
                                mutableState21 = mutableState21;
                                isuVar3 = isuVar;
                                measurePolicy$iv2 = measurePolicy$iv2;
                                function2 = function2;
                                localMap$iv$iv3 = localMap$iv$iv3;
                                mutableState24 = mutableState7;
                                localMap$iv$iv = localMap$iv$iv;
                                mutableState22 = mutableState5;
                                function6 = function6;
                                propagateMinConstraints$iv = propagateMinConstraints$iv;
                                runner3 = runner;
                                mutableState20 = mutableState3;
                                propagateMinConstraints$iv2 = propagateMinConstraints$iv2;
                                $composer$iv = $composer$iv;
                                str3 = str15;
                                contentAlignment$iv2 = contentAlignment$iv2;
                                str4 = str16;
                            }
                            Composer $composer14 = $composer2;
                            mutableState = mutableState24;
                            Composer $composer15 = $composer3;
                            $composer15.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer15);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                            $composer14.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer14);
                            ComposerKt.sourceInformationMarkerEnd($composer14);
                            ComposerKt.sourceInformationMarkerEnd($composer14);
                            ComposerKt.sourceInformationMarkerEnd($composer14);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            Dest destInvoke$lambda$11 = AnonymousClass1.invoke$lambda$7(mutableState);
                            $composer.startReplaceGroup(300937592);
                            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
                            invalid$iv = $composer.changed(mutableState);
                            Object it$iv112 = $composer.rememberedValue();
                            if (!invalid$iv) {
                                value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                            } else {
                                value$iv4 = new Function1() { // from class: tir.am.isu$onCreate$2$1$6$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return isu.C23112.AnonymousClass1.AnonymousClass6.invoke$lambda$32$lambda$31$lambda$30(mutableState, (Dest) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                            }
                            $composer.endReplaceGroup();
                            IsuKt.BottomBar(destInvoke$lambda$11, (Function1) value$iv4, $composer, 0);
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
                    public static final Unit invoke$lambda$32$lambda$1$lambda$0(MutableState $dest$delegate, MutableState $tweakSub$delegate, MutableState $tweakCategory$delegate, MutableState $settingsGroup$delegate, MutableState $settingsPage$delegate) {
                        AnonymousClass1.invoke$popDrill($dest$delegate, $tweakSub$delegate, $tweakCategory$delegate, $settingsGroup$delegate, $settingsPage$delegate);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$32$lambda$3$lambda$2(MutableState $dest$delegate) {
                        AnonymousClass1.invoke$lambda$8($dest$delegate, Dest.ROOT);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$32$lambda$5$lambda$4(MutableState $configOpen$delegate) {
                        AnonymousClass1.invoke$lambda$15($configOpen$delegate, true);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$32$lambda$29$lambda$28$lambda$7$lambda$6(State $a, GraphicsLayerScope graphicsLayer) {
                        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.setAlpha(((Number) $a.getValue()).floatValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$10$lambda$9 */
                    public static final Unit m117x3c3cf5db(Context $context, MutableState $settings$delegate, TiramisuSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnonymousClass1.invoke$changeSettings($context, $settings$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$12$lambda$11 */
                    public static final Unit m118x752b2a40(isu this$0, Context $context) {
                        this$0.openSukiSu($context);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$14$lambda$13 */
                    public static final Unit m119x9ef48fc4(MutableState $dest$delegate) {
                        AnonymousClass1.invoke$lambda$8($dest$delegate, Dest.ADB);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$16$lambda$15 */
                    public static final Unit m120xc8bdf548(MutableState $tweakCategory$delegate, TweakCategory it) {
                        AnonymousClass1.invoke$lambda$21($tweakCategory$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$18$lambda$17 */
                    public static final Unit m121xf2875acc(MutableState $tweakSub$delegate, TweakSub it) {
                        AnonymousClass1.invoke$lambda$24($tweakSub$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$20$lambda$19 */
                    public static final Unit m122x53136a25(Context $context, MutableState $settings$delegate, TiramisuSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnonymousClass1.invoke$changeSettings($context, $settings$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$22$lambda$21 */
                    public static final Unit m123x7cdccfbe(Context $context, MutableState $settings$delegate, TiramisuSettings it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnonymousClass1.invoke$changeSettings($context, $settings$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$24$lambda$23 */
                    public static final Unit m124xa6a63542(MutableState $settingsPage$delegate, SettingsPage it) {
                        AnonymousClass1.invoke$lambda$27($settingsPage$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: invoke$lambda$32$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 */
                    public static final Unit m125xd06f9ac6(MutableState $settingsGroup$delegate, SettingsGroup it) {
                        AnonymousClass1.invoke$lambda$30($settingsGroup$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$32$lambda$31$lambda$30(MutableState $dest$delegate, Dest it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AnonymousClass1.invoke$lambda$8($dest$delegate, it);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$36$lambda$35(Context $context, MutableState $settings$delegate, TiramisuSettings s2) {
                    Intrinsics.checkNotNullParameter(s2, "s2");
                    invoke$changeSettings($context, $settings$delegate, s2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$38$lambda$37(MutableState $configOpen$delegate) {
                    invoke$lambda$15($configOpen$delegate, false);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$40$lambda$39(MutableState $dest$delegate, Dest it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    $dest$delegate.setValue(it);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$42$lambda$41(isu this$0, Context $context) {
                    this$0.openSukiSu($context);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$44$lambda$43(MutableState $dest$delegate) {
                    $dest$delegate.setValue(Dest.TERMINAL);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$46$lambda$45(MutableState $quickJumpOpen$delegate) {
                    invoke$lambda$12($quickJumpOpen$delegate, false);
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C120@4919L10212,120@4905L10226:isu.kt#eg3owz");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-365340083, $changed, -1, "tir.am.isu.onCreate.<anonymous> (isu.kt:120)");
                    }
                    ThemeKt.TiramisuTheme(ComposableLambdaKt.rememberComposableLambda(1357939625, true, new AnonymousClass1(runner, this), $composer, 54), $composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSukiSu(Context context) {
        Object objM6775constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            isu isuVar = this;
            objM6775constructorimpl = Result.m6775constructorimpl(context.getPackageManager().getLaunchIntentForPackage("com.sukisu.nova"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        Intent intent = (Intent) objM6775constructorimpl;
        if (intent != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                isu isuVar2 = this;
                context.startActivity(intent.addFlags(268435456));
                return;
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m6775constructorimpl(ResultKt.createFailure(th2));
            }
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            isu isuVar3 = this;
            String serial = AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(context).getOut());
            if (serial != null) {
                AdbBin.INSTANCE.shell(context, serial, "monkey -p com.sukisu.nova -c android.intent.category.LAUNCHER 1", 20);
            }
            Result.m6775constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th3));
        }
    }
}
