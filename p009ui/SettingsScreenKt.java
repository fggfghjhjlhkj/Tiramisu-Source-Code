package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import tir.p008am.TiramisuSettings;
import tir.p008am.update.Updater;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u001ai\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00060\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00060\nH\u0007¢\u0006\u0002\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015H\u0002\u001a\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a;\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0003¢\u0006\u0002\u0010!\u001a)\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020$2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0002\u0010%\u001a)\u0010&\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\nH\u0001¢\u0006\u0002\u0010'\u001a\r\u0010(\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010)\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"&\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m72d2 = {"BentoSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "BentoVPadTop", "BentoVPadBottom", "SettingsScreen", "", "settings", "Ltir/am/TiramisuSettings;", "onChange", "Lkotlin/Function1;", "page", "Ltir/am/ui/SettingsPage;", "onPageChange", "group", "Ltir/am/ui/SettingsGroup;", "onGroupChange", "(Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Ltir/am/ui/SettingsPage;Lkotlin/jvm/functions/Function1;Ltir/am/ui/SettingsGroup;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "depthOf", "", "nav", "Lkotlin/Pair;", "", "categoryTiles", "", "Lkotlin/Triple;", "", "groupsFor", "SettingsRowTile", "row", "Ltir/am/ui/SettingsRowSpec;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ltir/am/ui/SettingsRowSpec;Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RowToggle", "checked", "", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ThemePicker", "(Ltir/am/TiramisuSettings;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "UpdateControls", "(Landroidx/compose/runtime/Composer;I)V", "app_debug"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class SettingsScreenKt {
    private static final float BentoSpacing = C1670Dp.m6428constructorimpl(10);
    private static final float BentoVPadTop = C1670Dp.m6428constructorimpl(4);
    private static final float BentoVPadBottom = C1670Dp.m6428constructorimpl(18);
    private static final List<Triple<SettingsPage, String, String>> categoryTiles = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(SettingsPage.AFTER_ROOT, "after root", "manager, open it, reboot"), new Triple(SettingsPage.APPEARANCE, "appearance", "themes and look"), new Triple(SettingsPage.UPDATES, "updates", "new releases from github"), new Triple(SettingsPage.ABOUT, "about", "version and behavior")});

    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SettingsPage.values().length];
            try {
                iArr[SettingsPage.AFTER_ROOT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SettingsPage.APPEARANCE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SettingsPage.UPDATES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Updater.State.values().length];
            try {
                iArr2[Updater.State.AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[Updater.State.DOWNLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[Updater.State.INSTALLING.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[Updater.State.CHECKING.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowToggle$lambda$2(boolean z, Function1 function1, int i, Composer composer, int i2) {
        RowToggle(z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsRowTile$lambda$1(SettingsRowSpec settingsRowSpec, TiramisuSettings tiramisuSettings, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SettingsRowTile(settingsRowSpec, tiramisuSettings, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsScreen$lambda$0(TiramisuSettings tiramisuSettings, Function1 function1, SettingsPage settingsPage, Function1 function2, SettingsGroup settingsGroup, Function1 function3, int i, Composer composer, int i2) {
        SettingsScreen(tiramisuSettings, function1, settingsPage, function2, settingsGroup, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemePicker$lambda$11(TiramisuSettings tiramisuSettings, Function1 function1, int i, Composer composer, int i2) {
        ThemePicker(tiramisuSettings, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateControls$lambda$17(int i, Composer composer, int i2) {
        UpdateControls(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen(final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> onChange, final SettingsPage page, final Function1<? super SettingsPage, Unit> onPageChange, final SettingsGroup group, final Function1<? super SettingsGroup, Unit> onGroupChange, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Intrinsics.checkNotNullParameter(onPageChange, "onPageChange");
        Intrinsics.checkNotNullParameter(onGroupChange, "onGroupChange");
        Composer $composer2 = $composer.startRestartGroup(284509295);
        ComposerKt.sourceInformation($composer2, "C(SettingsScreen)P(5,1,4,3)80@2890L3350,80@2836L3404:SettingsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(settings) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onChange) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(page) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(onPageChange) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(group) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(onGroupChange) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(284509295, $dirty2, -1, "tir.am.ui.SettingsScreen (SettingsScreen.kt:75)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1061623591, true, new C23491(page, group, onPageChange, onGroupChange, settings, onChange), $composer2, 54), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$0(settings, onChange, page, onPageChange, group, onGroupChange, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.SettingsScreenKt$SettingsScreen$1 */
    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23491 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ SettingsPage $cat;
        final /* synthetic */ SettingsGroup $currentGroup;
        final /* synthetic */ Function1<TiramisuSettings, Unit> $onChange;
        final /* synthetic */ Function1<SettingsGroup, Unit> $onGroupChange;
        final /* synthetic */ Function1<SettingsPage, Unit> $onPageChange;
        final /* synthetic */ TiramisuSettings $settings;

        /* JADX WARN: Multi-variable type inference failed */
        C23491(SettingsPage settingsPage, SettingsGroup settingsGroup, Function1<? super SettingsPage, Unit> function1, Function1<? super SettingsGroup, Unit> function2, TiramisuSettings tiramisuSettings, Function1<? super TiramisuSettings, Unit> function3) {
            this.$cat = settingsPage;
            this.$currentGroup = settingsGroup;
            this.$onPageChange = function1;
            this.$onGroupChange = function2;
            this.$settings = tiramisuSettings;
            this.$onChange = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Object value$iv;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C83@3009L530,94@3591L2639,81@2904L3326:SettingsScreen.kt#n1u41n");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1061623591, $dirty2, -1, "tir.am.ui.SettingsScreen.<anonymous> (SettingsScreen.kt:81)");
                }
                Pair pair = new Pair(this.$cat, this.$currentGroup);
                $composer.startReplaceGroup(1395325641);
                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsScreenKt.C23491.invoke$lambda$5$lambda$4((AnimatedContentTransitionScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                AnimatedContentKt.AnimatedContent(pair, null, (Function1) value$iv, null, "settings", null, ComposableLambdaKt.rememberComposableLambda(1431634374, true, new AnonymousClass2(BoxWithConstraints, this.$onPageChange, this.$onGroupChange, this.$settings, this.$onChange), $composer, 54), $composer, 1597824, 42);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final ContentTransform invoke$lambda$5$lambda$4(AnimatedContentTransitionScope AnimatedContent) {
            EnterTransition enterTransitionSlideInHorizontally;
            ExitTransition exitTransitionSlideOutHorizontally;
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            boolean forward = SettingsScreenKt.depthOf((Pair) AnimatedContent.getTargetState()) > SettingsScreenKt.depthOf((Pair) AnimatedContent.getInitialState());
            if (forward) {
                enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(260, 0, null, 6, null), new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(SettingsScreenKt.C23491.invoke$lambda$5$lambda$4$lambda$0(((Integer) obj).intValue()));
                    }
                });
            } else {
                enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(260, 0, null, 6, null), new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(SettingsScreenKt.C23491.invoke$lambda$5$lambda$4$lambda$1(((Integer) obj).intValue()));
                    }
                });
            }
            EnterTransition enterTransitionPlus = enterTransitionSlideInHorizontally.plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(240, 0, null, 6, null), 0.0f, 2, null));
            if (forward) {
                exitTransitionSlideOutHorizontally = EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(ComposerKt.invocationKey, 0, null, 6, null), new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(SettingsScreenKt.C23491.invoke$lambda$5$lambda$4$lambda$2(((Integer) obj).intValue()));
                    }
                });
            } else {
                exitTransitionSlideOutHorizontally = EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(ComposerKt.invocationKey, 0, null, 6, null), new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(SettingsScreenKt.C23491.invoke$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue()));
                    }
                });
            }
            return AnimatedContentKt.togetherWith(enterTransitionPlus, exitTransitionSlideOutHorizontally.plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, 2, null)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$5$lambda$4$lambda$0(int it) {
            return it / 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$5$lambda$4$lambda$1(int it) {
            return (-it) / 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$5$lambda$4$lambda$2(int it) {
            return (-it) / 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int invoke$lambda$5$lambda$4$lambda$3(int it) {
            return it / 4;
        }

        /* JADX INFO: renamed from: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SettingsScreen.kt */
        @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
        static final class AnonymousClass2 implements Function4<AnimatedContentScope, Pair<? extends SettingsPage, ? extends SettingsGroup>, Composer, Integer, Unit> {
            final /* synthetic */ Function1<TiramisuSettings, Unit> $onChange;
            final /* synthetic */ Function1<SettingsGroup, Unit> $onGroupChange;
            final /* synthetic */ Function1<SettingsPage, Unit> $onPageChange;
            final /* synthetic */ TiramisuSettings $settings;
            final /* synthetic */ BoxWithConstraintsScope $this_BoxWithConstraints;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(BoxWithConstraintsScope boxWithConstraintsScope, Function1<? super SettingsPage, Unit> function1, Function1<? super SettingsGroup, Unit> function2, TiramisuSettings tiramisuSettings, Function1<? super TiramisuSettings, Unit> function3) {
                this.$this_BoxWithConstraints = boxWithConstraintsScope;
                this.$onPageChange = function1;
                this.$onGroupChange = function2;
                this.$settings = tiramisuSettings;
                this.$onChange = function3;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, Pair<? extends SettingsPage, ? extends SettingsGroup> pair, Composer composer, Integer num) {
                invoke(animatedContentScope, (Pair<? extends SettingsPage, SettingsGroup>) pair, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(AnimatedContentScope AnimatedContent, Pair<? extends SettingsPage, SettingsGroup> nav, Composer $composer, int $changed) {
                int i;
                List<SettingsRowSpec> listGroupsFor;
                Object value$iv;
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                Intrinsics.checkNotNullParameter(nav, "nav");
                ComposerKt.sourceInformation($composer, "C120@4731L1485,109@4231L1985:SettingsScreen.kt#n1u41n");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1431634374, $changed, -1, "tir.am.ui.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:95)");
                }
                SettingsPage p = nav.getFirst();
                SettingsGroup g = nav.getSecond();
                if (p == null) {
                    i = 1;
                } else {
                    i = g == null ? 2 : 3;
                }
                final int level = i;
                switch (level) {
                    case 1:
                        listGroupsFor = SettingsScreenKt.categoryTiles;
                        break;
                    case 2:
                        Intrinsics.checkNotNull(p);
                        listGroupsFor = SettingsScreenKt.groupsFor(p);
                        break;
                    default:
                        Intrinsics.checkNotNull(g);
                        listGroupsFor = g.getRows();
                        break;
                }
                final List<SettingsRowSpec> list = listGroupsFor;
                int rows = RangesKt.coerceAtLeast((list.size() + 1) / 2, 1);
                final boolean odd = list.size() % 2 == 1;
                float arg0$iv = this.$this_BoxWithConstraints.mo718getMaxHeightD9Ej5fM();
                float other$iv = SettingsScreenKt.BentoVPadTop;
                float arg0$iv2 = C1670Dp.m6428constructorimpl(arg0$iv - other$iv);
                float other$iv2 = SettingsScreenKt.BentoVPadBottom;
                float arg0$iv3 = C1670Dp.m6428constructorimpl(arg0$iv2 - other$iv2);
                float arg0$iv4 = SettingsScreenKt.BentoSpacing;
                int other$iv3 = rows - 1;
                final float tileHeight = ((C1670Dp) RangesKt.coerceAtLeast(C1670Dp.m6426boximpl(C1670Dp.m6428constructorimpl(C1670Dp.m6428constructorimpl(arg0$iv3 - C1670Dp.m6428constructorimpl(other$iv3 * arg0$iv4)) / rows)), C1670Dp.m6426boximpl(C1670Dp.m6428constructorimpl(96)))).m6442unboximpl();
                GridCells.Fixed fixed = new GridCells.Fixed(2);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(SettingsScreenKt.BentoSpacing);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_5 = Arrangement.INSTANCE.m690spacedBy0680j_4(SettingsScreenKt.BentoSpacing);
                PaddingValues paddingValuesM806PaddingValuesa9UjIt4 = PaddingKt.m806PaddingValuesa9UjIt4(C1670Dp.m6428constructorimpl(16), SettingsScreenKt.BentoVPadTop, C1670Dp.m6428constructorimpl(16), SettingsScreenKt.BentoVPadBottom);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                GridCells.Fixed fixed2 = fixed;
                Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM690spacedBy0680j_5;
                Arrangement.HorizontalOrVertical horizontalOrVertical2 = horizontalOrVerticalM690spacedBy0680j_4;
                $composer.startReplaceGroup(1981672771);
                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(level) | $composer.changedInstance(list) | $composer.changed(odd) | $composer.changed(tileHeight) | $composer.changed(this.$onPageChange) | $composer.changed(this.$onGroupChange) | $composer.changed(this.$settings) | $composer.changed(this.$onChange);
                final Function1<SettingsPage, Unit> function1 = this.$onPageChange;
                final Function1<SettingsGroup, Unit> function2 = this.$onGroupChange;
                final TiramisuSettings tiramisuSettings = this.$settings;
                final Function1<TiramisuSettings, Unit> function3 = this.$onChange;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12(level, list, odd, tileHeight, function1, function2, tiramisuSettings, function3, (LazyGridScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                LazyGridDslKt.LazyVerticalGrid(fixed2, modifierFillMaxSize$default, null, paddingValuesM806PaddingValuesa9UjIt4, false, horizontalOrVertical, horizontalOrVertical2, null, false, (Function1) value$iv, $composer, 1769520, 404);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$13$lambda$12(int $level, final List $tiles, final boolean $odd, final float $tileHeight, final Function1 $onPageChange, final Function1 $onGroupChange, final TiramisuSettings $settings, final Function1 $onChange, LazyGridScope LazyVerticalGrid) {
                Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
                switch ($level) {
                    case 1:
                        Intrinsics.checkNotNull($tiles, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Triple<tir.am.ui.SettingsPage, kotlin.String, kotlin.String>>");
                        final Function1 key$iv = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$0((Triple) obj);
                            }
                        };
                        final Function2 span$iv = new Function2() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$1($odd, $tiles, (LazyGridItemSpanScope) obj, (Triple) obj2);
                            }
                        };
                        final Function1 contentType$iv = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke((Triple<? extends SettingsPage, ? extends String, ? extends String>) p1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(Triple<? extends SettingsPage, ? extends String, ? extends String> triple) {
                                return null;
                            }
                        };
                        LazyVerticalGrid.items($tiles.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return key$iv.invoke($tiles.get(index));
                            }
                        }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                                return GridItemSpan.m929boximpl(m8616invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                            }

                            /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                            public final long m8616invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                                return ((GridItemSpan) span$iv.invoke($this$null, $tiles.get(it))).getPackedValue();
                            }
                        }, new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return contentType$iv.invoke($tiles.get(index));
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                                Object value$iv;
                                ComposerKt.sourceInformation($composer, "C464@19670L22:LazyGridDsl.kt#7791vq");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                }
                                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(699646206, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
                                }
                                int i = $dirty & 14;
                                Triple triple = (Triple) $tiles.get(it);
                                $composer.startReplaceGroup(17294242);
                                ComposerKt.sourceInformation($composer, "C*128@5247L19,124@5023L270:SettingsScreen.kt#n1u41n");
                                final SettingsPage p = (SettingsPage) triple.component1();
                                String title = (String) triple.component2();
                                String desc = (String) triple.component3();
                                Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight);
                                $composer.startReplaceGroup(-1800550522);
                                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed($onPageChange) | $composer.changed(p);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    final Function1 function1 = $onPageChange;
                                    value$iv = (Function0) new Function0<Unit>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$1$1$3$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            function1.invoke(p);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                } else {
                                    value$iv = it$iv;
                                }
                                $composer.endReplaceGroup();
                                TweaksScreenKt.BentoCategoryTile(title, desc, modifierM841height3ABfNKs, (Function0) value$iv, $composer, 0, 0);
                                $composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        break;
                    case 2:
                        Intrinsics.checkNotNull($tiles, "null cannot be cast to non-null type kotlin.collections.List<tir.am.ui.SettingsGroup>");
                        final Function1 key$iv2 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$4((SettingsGroup) obj);
                            }
                        };
                        final Function2 span$iv2 = new Function2() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$5($odd, $tiles, (LazyGridItemSpanScope) obj, (SettingsGroup) obj2);
                            }
                        };
                        final Function1 contentType$iv2 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$6
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke((SettingsGroup) p1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(SettingsGroup settingsGroup) {
                                return null;
                            }
                        };
                        LazyVerticalGrid.items($tiles.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return key$iv2.invoke($tiles.get(index));
                            }
                        }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                                return GridItemSpan.m929boximpl(m8617invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                            }

                            /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                            public final long m8617invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                                return ((GridItemSpan) span$iv2.invoke($this$null, $tiles.get(it))).getPackedValue();
                            }
                        }, new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$9
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return contentType$iv2.invoke($tiles.get(index));
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$10
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                                Object value$iv;
                                ComposerKt.sourceInformation($composer, "C464@19670L22:LazyGridDsl.kt#7791vq");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                }
                                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(699646206, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
                                }
                                int i = $dirty & 14;
                                final SettingsGroup g = (SettingsGroup) $tiles.get(it);
                                $composer.startReplaceGroup(17799325);
                                ComposerKt.sourceInformation($composer, "C*137@5760L20,133@5532L275:SettingsScreen.kt#n1u41n");
                                String label = g.getLabel();
                                String desc = g.getDesc();
                                Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight);
                                $composer.startReplaceGroup(-1800534105);
                                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed($onGroupChange) | $composer.changedInstance(g);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    final Function1 function1 = $onGroupChange;
                                    value$iv = (Function0) new Function0<Unit>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$1$1$6$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            function1.invoke(g);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                } else {
                                    value$iv = it$iv;
                                }
                                $composer.endReplaceGroup();
                                TweaksScreenKt.BentoCategoryTile(label, desc, modifierM841height3ABfNKs, (Function0) value$iv, $composer, 0, 0);
                                $composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        break;
                    default:
                        Intrinsics.checkNotNull($tiles, "null cannot be cast to non-null type kotlin.collections.List<tir.am.ui.SettingsRowSpec>");
                        final Function1 key$iv3 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$9((SettingsRowSpec) obj);
                            }
                        };
                        final Function2 span$iv3 = new Function2() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SettingsScreenKt.C23491.AnonymousClass2.invoke$lambda$13$lambda$12$lambda$10($odd, $tiles, (LazyGridItemSpanScope) obj, (SettingsRowSpec) obj2);
                            }
                        };
                        final Function1 contentType$iv3 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$11
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                return invoke((SettingsRowSpec) p1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Void invoke(SettingsRowSpec settingsRowSpec) {
                                return null;
                            }
                        };
                        LazyVerticalGrid.items($tiles.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$12
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return key$iv3.invoke($tiles.get(index));
                            }
                        }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$13
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                                return GridItemSpan.m929boximpl(m8615invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                            }

                            /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                            public final long m8615invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                                return ((GridItemSpan) span$iv3.invoke($this$null, $tiles.get(it))).getPackedValue();
                            }
                        }, new Function1<Integer, Object>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$14
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                                return invoke(num.intValue());
                            }

                            public final Object invoke(int index) {
                                return contentType$iv3.invoke($tiles.get(index));
                            }
                        }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.SettingsScreenKt$SettingsScreen$1$2$invoke$lambda$13$lambda$12$$inlined$items$default$15
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer, Integer num2) {
                                invoke(lazyGridItemScope, num.intValue(), composer, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                                ComposerKt.sourceInformation($composer, "C464@19670L22:LazyGridDsl.kt#7791vq");
                                int $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                                }
                                if (($changed & 48) == 0) {
                                    $dirty |= $composer.changed(it) ? 32 : 16;
                                }
                                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(699646206, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:464)");
                                }
                                SettingsRowSpec row = (SettingsRowSpec) $tiles.get(it);
                                $composer.startReplaceGroup(18335036);
                                ComposerKt.sourceInformation($composer, "C*142@6078L84:SettingsScreen.kt#n1u41n");
                                SettingsScreenKt.SettingsRowTile(row, $settings, $onChange, SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight), $composer, (($dirty & 14) >> 3) & 14, 0);
                                $composer.endReplaceGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }));
                        break;
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$13$lambda$12$lambda$0(Triple it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return ((SettingsPage) it.getFirst()).name();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GridItemSpan invoke$lambda$13$lambda$12$lambda$1(boolean $odd, List $tiles, LazyGridItemSpanScope items, Triple it) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                Intrinsics.checkNotNullParameter(it, "it");
                return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($tiles))) ? 2 : 1));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$13$lambda$12$lambda$4(SettingsGroup it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getLabel();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GridItemSpan invoke$lambda$13$lambda$12$lambda$5(boolean $odd, List $tiles, LazyGridItemSpanScope items, SettingsGroup it) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                Intrinsics.checkNotNullParameter(it, "it");
                return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($tiles))) ? 2 : 1));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Object invoke$lambda$13$lambda$12$lambda$9(SettingsRowSpec it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String title = it.getTitle();
                return StringsKt.isBlank(title) ? "about-text" : title;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final GridItemSpan invoke$lambda$13$lambda$12$lambda$10(boolean $odd, List $tiles, LazyGridItemSpanScope items, SettingsRowSpec it) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                Intrinsics.checkNotNullParameter(it, "it");
                return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($tiles))) ? 2 : 1));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int depthOf(Pair<? extends Object, ? extends Object> pair) {
        return (pair.getFirst() != null ? 1 : 0) + (pair.getSecond() == null ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<SettingsGroup> groupsFor(SettingsPage page) {
        switch (WhenMappings.$EnumSwitchMapping$0[page.ordinal()]) {
            case 1:
                return CollectionsKt.listOf((Object[]) new SettingsGroup[]{new SettingsGroup("manager", "sukisu nova install and launch", CollectionsKt.listOf(new SettingsRowSpec("open manager", "jumps into sukisu nova once root is verified", SettingsRowSpec.Kind.OPEN_MANAGER))), new SettingsGroup("system behavior", "what happens right after the run", CollectionsKt.listOf(new SettingsRowSpec("keep screen on", "holds the display awake while rooting", SettingsRowSpec.Kind.KEEP_SCREEN_ON)))});
            case 2:
                return CollectionsKt.listOf(new SettingsGroup("theme", "pick the palette for the whole app", CollectionsKt.listOf(new SettingsRowSpec("theme", "applies instantly", SettingsRowSpec.Kind.THEME_PICKER))));
            case 3:
                return CollectionsKt.listOf(new SettingsGroup("releases", "straight from the github releases", CollectionsKt.listOf((Object[]) new SettingsRowSpec[]{new SettingsRowSpec("check for updates", "looks up the newest release", SettingsRowSpec.Kind.CHECK_UPDATE), new SettingsRowSpec("auto check on launch", "notifies when a newer release is out", SettingsRowSpec.Kind.AUTO_UPDATE)})));
            default:
                return CollectionsKt.listOf((Object[]) new SettingsGroup[]{new SettingsGroup("info", "version and behavior", CollectionsKt.listOf((Object[]) new SettingsRowSpec[]{new SettingsRowSpec("version", "", SettingsRowSpec.Kind.VERSION), new SettingsRowSpec("root type", "", SettingsRowSpec.Kind.ROOT_TYPE), new SettingsRowSpec("", "Tiramisu roots the headset at runtime - nothing is written to the system partition, and a reboot clears root.", SettingsRowSpec.Kind.ABOUT_TEXT)})), new SettingsGroup("credits", "the people behind it", CollectionsKt.listOf(new SettingsRowSpec("credits", "", SettingsRowSpec.Kind.CREDITS)))});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SettingsRowTile(final SettingsRowSpec row, final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> function1, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(-1699763510);
        ComposerKt.sourceInformation($composer2, "C(SettingsRowTile)P(2,3,1)201@8712L11,202@8795L11,204@8879L4258,199@8630L4507:SettingsScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(row) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(settings) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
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
                ComposerKt.traceEventStart(-1699763510, $dirty2, -1, "tir.am.ui.SettingsRowTile (SettingsScreen.kt:198)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(20));
            long jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow();
            float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant();
            SurfaceKt.m2352SurfaceT9BRK9s(modifier4, roundedCornerShapeM1093RoundedCornerShape0680j_4, jM1729getSurfaceContainerLow0d7_KjU, 0L, 0.0f, 0.0f, BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.45f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f)), ComposableLambdaKt.rememberComposableLambda(508859109, true, new C23481(row, settings, function1), $composer2, 54), $composer2, (($dirty2 >> 9) & 14) | 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsRowTile$lambda$1(row, settings, function1, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.SettingsScreenKt$SettingsRowTile$1 */
    /* JADX INFO: compiled from: SettingsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23481 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<TiramisuSettings, Unit> $onChange;
        final /* synthetic */ SettingsRowSpec $row;
        final /* synthetic */ TiramisuSettings $settings;

        /* JADX INFO: renamed from: tir.am.ui.SettingsScreenKt$SettingsRowTile$1$WhenMappings */
        /* JADX INFO: compiled from: SettingsScreen.kt */
        @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SettingsRowSpec.Kind.values().length];
                try {
                    iArr[SettingsRowSpec.Kind.OPEN_MANAGER.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.KEEP_SCREEN_ON.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.AUTO_UPDATE.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.ABOUT_TEXT.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.VERSION.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.ROOT_TYPE.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.CREDITS.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.THEME_PICKER.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                }
                try {
                    iArr[SettingsRowSpec.Kind.CHECK_UPDATE.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C23481(SettingsRowSpec settingsRowSpec, TiramisuSettings tiramisuSettings, Function1<? super TiramisuSettings, Unit> function1) {
            this.$row = settingsRowSpec;
            this.$settings = tiramisuSettings;
            this.$onChange = function1;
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
            Object value$iv2;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C205@8889L4242:SettingsScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(508859109, $changed, -1, "tir.am.ui.SettingsRowTile.<anonymous> (SettingsScreen.kt:205)");
                }
                Modifier modifier$iv = PaddingKt.m810padding3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                SettingsRowSpec settingsRowSpec = this.$row;
                final TiramisuSettings tiramisuSettings = this.$settings;
                final Function1<TiramisuSettings, Unit> function4 = this.$onChange;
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
                Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3462constructorimpl($composer);
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1125880147, "C:SettingsScreen.kt#n1u41n");
                switch (WhenMappings.$EnumSwitchMapping$0[settingsRowSpec.getKind().ordinal()]) {
                    case 4:
                        $composer.startReplaceGroup(-1125930740);
                        ComposerKt.sourceInformation($composer, "213@9213L10,214@9281L11,211@9120L212");
                        TextKt.m2502Text4IGK_g(settingsRowSpec.getDesc(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        $composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 5:
                        $composer.startReplaceGroup(-1125624925);
                        ComposerKt.sourceInformation($composer, "218@9473L7,219@9551L10,219@9501L106,222@9747L10,223@9815L11,220@9628L238");
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        Context ctx = (Context) objConsume;
                        String lowerCase = settingsRowSpec.getTitle().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        TextKt.m2502Text4IGK_g(lowerCase, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        TextKt.m2502Text4IGK_g(Updater.INSTANCE.currentVersion(ctx), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        $composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 6:
                        $composer.startReplaceGroup(-1125099599);
                        ComposerKt.sourceInformation($composer, "227@10007L10,227@9957L106,228@10123L10,228@10167L11,228@10084L112");
                        String lowerCase2 = settingsRowSpec.getTitle().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        TextKt.m2502Text4IGK_g(lowerCase2, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        TextKt.m2502Text4IGK_g("per boot", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
                        $composer.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    case 7:
                        $composer.startReplaceGroup(-1124747935);
                        ComposerKt.sourceInformation($composer, "236@10524L848");
                        List people = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.m79to("founder / developer", "Byte"), TuplesKt.m79to("researcher / developer", "Axiom.wtf"), TuplesKt.m79to("emotional support", "Gio")});
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3462constructorimpl($composer);
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        int i4 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        int i5 = ((48 >> 6) & 112) | 6;
                        ColumnScope $this$invoke_u24lambda_u249_u24lambda_u241 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -831765372, "C:SettingsScreen.kt#n1u41n");
                        $composer.startReplaceGroup(111716191);
                        ComposerKt.sourceInformation($composer, "*238@10667L657");
                        Iterator it = people.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            String role = (String) pair.component1();
                            String name = (String) pair.component2();
                            Iterator it2 = it;
                            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                            Modifier modifier$iv3 = Modifier.INSTANCE;
                            List people2 = people;
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            Modifier materialized$iv$iv3 = materialized$iv$iv2;
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                            int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                            int $changed$iv$iv$iv4 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, $changed$iv$iv$iv4);
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv5 = (($changed$iv$iv3 << 6) & 896) | 6;
                            int i6 = i4;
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
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3462constructorimpl($composer);
                            ColumnScope $this$invoke_u24lambda_u249_u24lambda_u242 = $this$invoke_u24lambda_u249_u24lambda_u241;
                            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            int i8 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1860300929, "C241@10821L10,242@10902L11,239@10708L257,246@11111L10,244@10998L296:SettingsScreen.kt#n1u41n");
                            TextKt.m2502Text4IGK_g(role, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
                            TextKt.m2502Text4IGK_g(name, (Modifier) null, ThemeKt.getTiraCaramel(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65498);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            it = it2;
                            people = people2;
                            materialized$iv$iv2 = materialized$iv$iv3;
                            $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                            i4 = i6;
                            $this$invoke_u24lambda_u249_u24lambda_u241 = $this$invoke_u24lambda_u249_u24lambda_u242;
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    case 8:
                        $composer.startReplaceGroup(-1123602919);
                        ComposerKt.sourceInformation($composer, "255@11516L10,255@11466L106,256@11593L30,257@11644L53");
                        String lowerCase3 = settingsRowSpec.getTitle().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        TextKt.m2502Text4IGK_g(lowerCase3, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        SpacerKt.Spacer(SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(10)), $composer, 6);
                        SettingsScreenKt.ThemePicker(tiramisuSettings, function4, $composer, 0);
                        $composer.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        break;
                    case 9:
                        $composer.startReplaceGroup(-1123281697);
                        ComposerKt.sourceInformation($composer, "260@11841L10,260@11791L106,261@11918L29,262@11968L16");
                        String lowerCase4 = settingsRowSpec.getTitle().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        TextKt.m2502Text4IGK_g(lowerCase4, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        SpacerKt.Spacer(SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(8)), $composer, 6);
                        SettingsScreenKt.UpdateControls($composer, 0);
                        $composer.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        break;
                    default:
                        $composer.startReplaceGroup(-1122999504);
                        ComposerKt.sourceInformation($composer, "265@12049L457,273@12527L29");
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3462constructorimpl($composer);
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -830265654, "C266@12182L10,266@12132L106,269@12357L10,270@12429L11,267@12263L221:SettingsScreen.kt#n1u41n");
                        String lowerCase5 = settingsRowSpec.getTitle().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        TextKt.m2502Text4IGK_g(lowerCase5, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65502);
                        TextKt.m2502Text4IGK_g(settingsRowSpec.getDesc(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        SpacerKt.Spacer(SizeKt.m841height3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(6)), $composer, 6);
                        switch (WhenMappings.$EnumSwitchMapping$0[settingsRowSpec.getKind().ordinal()]) {
                            case 1:
                                $composer.startReplaceGroup(517982671);
                                ComposerKt.sourceInformation($composer, "275@12692L49,275@12656L85");
                                boolean autoOpenManager = tiramisuSettings.getAutoOpenManager();
                                $composer.startReplaceGroup(517983787);
                                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                                boolean invalid$iv = $composer.changed(function4) | $composer.changed(tiramisuSettings);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    value$iv = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsRowTile$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SettingsScreenKt.C23481.invoke$lambda$9$lambda$4$lambda$3(function4, tiramisuSettings, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                } else {
                                    value$iv = it$iv;
                                }
                                $composer.endReplaceGroup();
                                SettingsScreenKt.RowToggle(autoOpenManager, (Function1) value$iv, $composer, 0);
                                $composer.endReplaceGroup();
                                Unit unit7 = Unit.INSTANCE;
                                break;
                            case 2:
                                $composer.startReplaceGroup(517987433);
                                ComposerKt.sourceInformation($composer, "276@12838L46,276@12805L79");
                                boolean keepScreenOn = tiramisuSettings.getKeepScreenOn();
                                $composer.startReplaceGroup(517988456);
                                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                                boolean invalid$iv2 = $composer.changed(function4) | $composer.changed(tiramisuSettings);
                                Object it$iv2 = $composer.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    value$iv2 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsRowTile$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SettingsScreenKt.C23481.invoke$lambda$9$lambda$6$lambda$5(function4, tiramisuSettings, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv2);
                                } else {
                                    value$iv2 = it$iv2;
                                }
                                $composer.endReplaceGroup();
                                SettingsScreenKt.RowToggle(keepScreenOn, (Function1) value$iv2, $composer, 0);
                                $composer.endReplaceGroup();
                                Unit unit8 = Unit.INSTANCE;
                                break;
                            case 3:
                                $composer.startReplaceGroup(517991921);
                                ComposerKt.sourceInformation($composer, "277@12982L50,277@12945L87");
                                boolean autoCheckUpdates = tiramisuSettings.getAutoCheckUpdates();
                                $composer.startReplaceGroup(517993068);
                                ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
                                boolean invalid$iv3 = $composer.changed(function4) | $composer.changed(tiramisuSettings);
                                Object it$iv3 = $composer.rememberedValue();
                                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    value$iv3 = new Function1() { // from class: tir.am.ui.SettingsScreenKt$SettingsRowTile$1$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return SettingsScreenKt.C23481.invoke$lambda$9$lambda$8$lambda$7(function4, tiramisuSettings, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv3);
                                } else {
                                    value$iv3 = it$iv3;
                                }
                                $composer.endReplaceGroup();
                                SettingsScreenKt.RowToggle(autoCheckUpdates, (Function1) value$iv3, $composer, 0);
                                $composer.endReplaceGroup();
                                Unit unit9 = Unit.INSTANCE;
                                break;
                            default:
                                $composer.startReplaceGroup(-1122003226);
                                $composer.endReplaceGroup();
                                Unit unit10 = Unit.INSTANCE;
                                break;
                        }
                        $composer.endReplaceGroup();
                        Unit unit11 = Unit.INSTANCE;
                        break;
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$4$lambda$3(Function1 $onChange, TiramisuSettings $settings, boolean it) {
            $onChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : it, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$6$lambda$5(Function1 $onChange, TiramisuSettings $settings, boolean it) {
            $onChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : it, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7(Function1 $onChange, TiramisuSettings $settings, boolean it) {
            $onChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : null, (767 & 64) != 0 ? $settings.autoCheckUpdates : it, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RowToggle(final boolean checked, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1232702161);
        ComposerKt.sourceInformation($composer2, "C(RowToggle)288@13228L53:SettingsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(checked) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1232702161, $dirty2, -1, "tir.am.ui.RowToggle (SettingsScreen.kt:287)");
            }
            SwitchKt.Switch(checked, function1, null, null, false, null, null, $composer2, ($dirty2 & 14) | ($dirty2 & 112), 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.RowToggle$lambda$2(checked, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:105:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:117:0x0730  */
    /* JADX WARN: Code duplicated, block: B:118:0x0735  */
    /* JADX WARN: Code duplicated, block: B:79:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:80:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0401  */
    /* JADX WARN: Code duplicated, block: B:84:0x0406  */
    /* JADX WARN: Code duplicated, block: B:87:0x0499  */
    /* JADX WARN: Code duplicated, block: B:90:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:91:0x04ab  */
    public static final void ThemePicker(final TiramisuSettings settings, final Function1<? super TiramisuSettings, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function2;
        int $dirty;
        Object value$iv;
        long jM1729getSurfaceContainerLow0d7_KjU;
        long jM3967copywmQWz5c;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        long jM1714getOnSurfaceVariant0d7_KjU;
        final TiramisuSettings settings2 = settings;
        final Function1<? super TiramisuSettings, Unit> onChange = function1;
        Intrinsics.checkNotNullParameter(settings2, "settings");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        Composer $composer2 = $composer.startRestartGroup(959978197);
        ComposerKt.sourceInformation($composer2, "C(ThemePicker)P(1)296@13405L2812:SettingsScreen.kt#n1u41n");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(settings2) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(onChange) ? 32 : 16;
        }
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(959978197, $dirty2, -1, "tir.am.ui.ThemePicker (SettingsScreen.kt:295)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
            String str = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor3;
                $composer2.createNode(function0);
            } else {
                function0 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = androidx.compose.runtime.Updater.m3462constructorimpl($composer2);
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            }
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            Composer $composer$iv = $composer2;
            int i2 = 0;
            String str4 = "C88@4444L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer$iv, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i3 = ((48 >> 6) & 112) | 6;
            String str5 = "C:SettingsScreen.kt#n1u41n";
            Composer $composer3 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer3, -349212253, "C:SettingsScreen.kt#n1u41n");
            $composer3.startReplaceGroup(-565453496);
            ComposerKt.sourceInformation($composer3, "*298@13533L2668");
            Iterable $this$forEach$iv = CollectionsKt.chunked(ThemeKt.getTiraPalettes(), 3);
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable rowPalettes = (List) element$iv;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                int i4 = i2;
                int $i$f$forEach2 = $i$f$forEach;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                int $changed$iv = 48;
                int $changed$iv$iv2 = $changed$iv$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                Composer $composer$iv2 = $composer$iv;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, str2);
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = ((((48 << 3) & 112) << 6) & 896) | 6;
                String str6 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
                ComposerKt.sourceInformationMarkerStart($composer3, -692256719, str3);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor4;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor4;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = androidx.compose.runtime.Updater.m3462constructorimpl($composer3);
                String str7 = str4;
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
                }
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                Composer $composer$iv3 = $composer3;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int $changed2 = ((48 >> 6) & 112) | 6;
                RowScope $this$ThemePicker_u24lambda_u2410_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -2143112508, str5);
                $composer$iv3.startReplaceGroup(623604371);
                ComposerKt.sourceInformation($composer$iv3, "*307@14078L168,301@13716L2453");
                Iterable $this$forEach$iv3 = rowPalettes;
                for (Object element$iv2 : $this$forEach$iv3) {
                    String str8 = str5;
                    final TiraPalette pal = (TiraPalette) element$iv2;
                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                    Modifier materialized$iv$iv3 = materialized$iv$iv2;
                    boolean selected = Intrinsics.areEqual(pal.getId(), settings.getTheme());
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    int $changed$iv2 = $changed$iv;
                    int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                    int $changed3 = $changed2;
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(6));
                    Composer $composer4 = $composer3;
                    Modifier modifierClip = ClipKt.clip(RowScope.weight$default($this$ThemePicker_u24lambda_u2410_u24lambda_u249_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14)));
                    $composer$iv3.startReplaceGroup(1342438418);
                    ComposerKt.sourceInformation($composer$iv3, "CC(remember):SettingsScreen.kt#9igjgp");
                    boolean invalid$iv = (($dirty2 & 112) == 32) | (($dirty2 & 14) == 4) | $composer2.changed(pal);
                    Object it$iv = $composer$iv3.rememberedValue();
                    if (!invalid$iv) {
                        $dirty = $dirty2;
                        if (it$iv != Composer.INSTANCE.getEmpty()) {
                            value$iv = it$iv;
                        }
                        $composer$iv3.endReplaceGroup();
                        Modifier modifierM398clickableXHw0xAI$default = ClickableKt.m398clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) value$iv, 7, null);
                        $composer$iv3.startReplaceGroup(623624363);
                        ComposerKt.sourceInformation($composer$iv3, "313@14417L11");
                        if (selected) {
                            long jM8662getPrimary0d7_KjU = pal.m8662getPrimary0d7_KjU();
                            jM1729getSurfaceContainerLow0d7_KjU = Color.m3967copywmQWz5c(jM8662getPrimary0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM8662getPrimary0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM8662getPrimary0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM8662getPrimary0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM8662getPrimary0d7_KjU) : 0.0f);
                        } else {
                            jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getSurfaceContainerLow();
                        }
                        $composer$iv3.endReplaceGroup();
                        Modifier modifierM364backgroundbw27NRU = BackgroundKt.m364backgroundbw27NRU(modifierM398clickableXHw0xAI$default, jM1729getSurfaceContainerLow0d7_KjU, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14)));
                        float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
                        $composer$iv3.startReplaceGroup(623634757);
                        ComposerKt.sourceInformation($composer$iv3, "318@14691L11");
                        if (selected) {
                            jM3967copywmQWz5c = pal.m8662getPrimary0d7_KjU();
                        } else {
                            long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getOutlineVariant();
                            jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f);
                        }
                        $composer$iv3.endReplaceGroup();
                        Modifier modifierM812paddingVpY3zN4$default = PaddingKt.m812paddingVpY3zN4$default(BorderKt.m376borderxT4_qwU(modifierM364backgroundbw27NRU, fM6428constructorimpl, jM3967copywmQWz5c, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14))), 0.0f, C1670Dp.m6428constructorimpl(12), 1, null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -483455358, str);
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerHorizontally, $composer$iv3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -1323940314, str2);
                        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer$iv3, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer$iv3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv3, modifierM812paddingVpY3zN4$default);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -692256719, str3);
                        if (!($composer$iv3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv3.startReusableNode();
                        if ($composer$iv3.getInserting()) {
                            function3 = constructor;
                            $composer$iv3.createNode(function3);
                        } else {
                            function3 = constructor;
                            $composer$iv3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3462constructorimpl($composer$iv3);
                        String str9 = str;
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                        }
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                        String str10 = str7;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -384784025, str10);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i7 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, 214973274, "C323@14931L930,345@15988L10,343@15886L261:SettingsScreen.kt#n1u41n");
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                        String str11 = str6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, 693286680, str11);
                        Modifier modifier$iv3 = Modifier.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer$iv3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -1323940314, str2);
                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv3, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer$iv3.getCurrentCompositionLocalMap();
                        String str12 = str2;
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv3, modifier$iv3);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -692256719, str3);
                        if (!($composer$iv3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv3.startReusableNode();
                        if ($composer$iv3.getInserting()) {
                            function4 = constructor2;
                            $composer$iv3.createNode(function4);
                        } else {
                            function4 = constructor2;
                            $composer$iv3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3462constructorimpl($composer$iv3);
                        String str13 = str3;
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                        }
                        androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i9 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv3, -1112581175, "C324@15017L252,330@15298L253,336@15580L255:SettingsScreen.kt#n1u41n");
                        BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8662getPrimary0d7_KjU(), null, 2, null), $composer$iv3, 0);
                        BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8658getCardHigh0d7_KjU(), null, 2, null), $composer$iv3, 0);
                        BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8655getBackground0d7_KjU(), null, 2, null), $composer$iv3, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        $composer$iv3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        String label = pal.getLabel();
                        TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer$iv3, MaterialTheme.$stable).getLabelSmall();
                        $composer$iv3.startReplaceGroup(-685767470);
                        ComposerKt.sourceInformation($composer$iv3, "346@16092L11");
                        if (selected) {
                            jM1714getOnSurfaceVariant0d7_KjU = pal.m8662getPrimary0d7_KjU();
                        } else {
                            jM1714getOnSurfaceVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getOnSurfaceVariant();
                        }
                        $composer$iv3.endReplaceGroup();
                        TextKt.m2502Text4IGK_g(label, (Modifier) null, jM1714getOnSurfaceVariant0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer$iv3, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        $composer$iv3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        settings2 = settings;
                        onChange = function1;
                        $composer3 = $composer4;
                        str5 = str8;
                        $this$forEach$iv3 = $this$forEach$iv4;
                        materialized$iv$iv2 = materialized$iv$iv3;
                        $changed$iv = $changed$iv2;
                        $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                        $changed2 = $changed3;
                        str = str9;
                        $dirty2 = $dirty;
                        str6 = str11;
                        str7 = str10;
                        str2 = str12;
                        str3 = str13;
                    } else {
                        $dirty = $dirty2;
                    }
                    value$iv = new Function0() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.m128x8f8ec34f(onChange, settings2, pal);
                        }
                    };
                    $composer$iv3.updateRememberedValue(value$iv);
                    $composer$iv3.endReplaceGroup();
                    Modifier modifierM398clickableXHw0xAI$default2 = ClickableKt.m398clickableXHw0xAI$default(modifierClip, false, null, null, (Function0) value$iv, 7, null);
                    $composer$iv3.startReplaceGroup(623624363);
                    ComposerKt.sourceInformation($composer$iv3, "313@14417L11");
                    if (selected) {
                        long jM8662getPrimary0d7_KjU2 = pal.m8662getPrimary0d7_KjU();
                        jM1729getSurfaceContainerLow0d7_KjU = Color.m3967copywmQWz5c(jM8662getPrimary0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM8662getPrimary0d7_KjU2) : 0.12f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM8662getPrimary0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM8662getPrimary0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM8662getPrimary0d7_KjU2) : 0.0f);
                    } else {
                        jM1729getSurfaceContainerLow0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getSurfaceContainerLow();
                    }
                    $composer$iv3.endReplaceGroup();
                    Modifier modifierM364backgroundbw27NRU2 = BackgroundKt.m364backgroundbw27NRU(modifierM398clickableXHw0xAI$default2, jM1729getSurfaceContainerLow0d7_KjU, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14)));
                    float fM6428constructorimpl2 = C1670Dp.m6428constructorimpl(1);
                    $composer$iv3.startReplaceGroup(623634757);
                    ComposerKt.sourceInformation($composer$iv3, "318@14691L11");
                    if (selected) {
                        jM3967copywmQWz5c = pal.m8662getPrimary0d7_KjU();
                    } else {
                        long jM1718getOutlineVariant0d7_KjU2 = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getOutlineVariant();
                        jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU2, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU2) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU2) : 0.0f);
                    }
                    $composer$iv3.endReplaceGroup();
                    Modifier modifierM812paddingVpY3zN4$default2 = PaddingKt.m812paddingVpY3zN4$default(BorderKt.m376borderxT4_qwU(modifierM364backgroundbw27NRU2, fM6428constructorimpl2, jM3967copywmQWz5c, RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14))), 0.0f, C1670Dp.m6428constructorimpl(12), 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -483455358, str);
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerHorizontally, $composer$iv3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -1323940314, str2);
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer$iv3, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer$iv3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv3, modifierM812paddingVpY3zN4$default2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv6 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -692256719, str3);
                    if (!($composer$iv3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv3.startReusableNode();
                    if ($composer$iv3.getInserting()) {
                        function3 = constructor;
                        $composer$iv3.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer$iv3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3462constructorimpl($composer$iv3);
                    String str14 = str;
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                    String str15 = str7;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -384784025, str15);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i11 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 214973274, "C323@14931L930,345@15988L10,343@15886L261:SettingsScreen.kt#n1u41n");
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(4));
                    String str16 = str6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, 693286680, str16);
                    Modifier modifier$iv4 = Modifier.INSTANCE;
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer$iv3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -1323940314, str2);
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv3, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer$iv3.getCurrentCompositionLocalMap();
                    String str17 = str2;
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv3, modifier$iv4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -692256719, str3);
                    if (!($composer$iv3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv3.startReusableNode();
                    if ($composer$iv3.getInserting()) {
                        function4 = constructor2;
                        $composer$iv3.createNode(function4);
                    } else {
                        function4 = constructor2;
                        $composer$iv3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = androidx.compose.runtime.Updater.m3462constructorimpl($composer$iv3);
                    String str18 = str3;
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                    androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i12 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i13 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv3, -1112581175, "C324@15017L252,330@15298L253,336@15580L255:SettingsScreen.kt#n1u41n");
                    BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8662getPrimary0d7_KjU(), null, 2, null), $composer$iv3, 0);
                    BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8658getCardHigh0d7_KjU(), null, 2, null), $composer$iv3, 0);
                    BoxKt.Box(BackgroundKt.m365backgroundbw27NRU$default(ClipKt.clip(SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(14)), RoundedCornerShapeKt.RoundedCornerShape(50)), pal.m8655getBackground0d7_KjU(), null, 2, null), $composer$iv3, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    $composer$iv3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    String label2 = pal.getLabel();
                    TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography($composer$iv3, MaterialTheme.$stable).getLabelSmall();
                    $composer$iv3.startReplaceGroup(-685767470);
                    ComposerKt.sourceInformation($composer$iv3, "346@16092L11");
                    if (selected) {
                        jM1714getOnSurfaceVariant0d7_KjU = pal.m8662getPrimary0d7_KjU();
                    } else {
                        jM1714getOnSurfaceVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer$iv3, MaterialTheme.$stable).getOnSurfaceVariant();
                    }
                    $composer$iv3.endReplaceGroup();
                    TextKt.m2502Text4IGK_g(label2, (Modifier) null, jM1714getOnSurfaceVariant0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall2, $composer$iv3, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    $composer$iv3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    settings2 = settings;
                    onChange = function1;
                    $composer3 = $composer4;
                    str5 = str8;
                    $this$forEach$iv3 = $this$forEach$iv4;
                    materialized$iv$iv2 = materialized$iv$iv3;
                    $changed$iv = $changed$iv2;
                    $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                    $changed2 = $changed3;
                    str = str14;
                    $dirty2 = $dirty;
                    str6 = str16;
                    str7 = str15;
                    str2 = str17;
                    str3 = str18;
                }
                Composer $composer5 = $composer3;
                $composer$iv3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                settings2 = settings;
                onChange = function1;
                $this$forEach$iv = $this$forEach$iv2;
                i2 = i4;
                $i$f$forEach = $i$f$forEach2;
                $changed$iv$iv = $changed$iv$iv2;
                $composer$iv = $composer$iv2;
                str4 = str7;
            }
            Composer $composer6 = $composer3;
            $composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer6);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.ThemePicker$lambda$11(settings, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ThemePicker$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 */
    public static final Unit m128x8f8ec34f(Function1 $onChange, TiramisuSettings $settings, TiraPalette $pal) {
        $onChange.invoke($settings.copy((767 & 1) != 0 ? $settings.rootOnBoot : false, (767 & 2) != 0 ? $settings.autoOpenManager : false, (767 & 4) != 0 ? $settings.keepScreenOn : false, (767 & 8) != 0 ? $settings.crashStalls : 0, (767 & 16) != 0 ? $settings.frida : false, (767 & 32) != 0 ? $settings.theme : $pal.getId(), (767 & 64) != 0 ? $settings.autoCheckUpdates : false, (767 & 128) != 0 ? $settings.bootAnim : null, (767 & 256) != 0 ? $settings.bootAnimMount : false, (767 & 512) != 0 ? $settings.exploitChoice : null));
        ThemeKt.applyTiraTheme($pal.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x0208  */
    /* JADX WARN: Code duplicated, block: B:47:0x0215  */
    /* JADX WARN: Code duplicated, block: B:51:0x0256  */
    /* JADX WARN: Code duplicated, block: B:52:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x033c  */
    public static final void UpdateControls(Composer $composer, final int $changed) {
        Arrangement.Vertical verticalArrangement$iv;
        boolean invalid$iv;
        Object value$iv;
        boolean z;
        Composer $composer$iv;
        Composer $composer2;
        Object it$iv;
        Object value$iv2;
        Composer $composer3 = $composer.startRestartGroup(-36478977);
        ComposerKt.sourceInformation($composer3, "C(UpdateControls)357@16320L7,360@16417L2261:SettingsScreen.kt#n1u41n");
        if ($changed != 0 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-36478977, $changed, -1, "tir.am.ui.UpdateControls (SettingsScreen.kt:356)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            final Updater.State st = Updater.INSTANCE.getState();
            String msg = Updater.INSTANCE.getMessage();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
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
            Composer $this$Layout_u24lambda_u240$iv$iv = androidx.compose.runtime.Updater.m3462constructorimpl($composer3);
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1332818064, "C362@16541L437,375@17185L677,361@16511L1351:SettingsScreen.kt#n1u41n");
                $composer3.startReplaceGroup(42994204);
                ComposerKt.sourceInformation($composer3, "CC(remember):SettingsScreen.kt#9igjgp");
                invalid$iv = $composer3.changed(st) | $composer3.changedInstance(ctx);
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreenKt.UpdateControls$lambda$16$lambda$13$lambda$12(st, ctx);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                Function0 function0 = (Function0) value$iv;
                $composer3.endReplaceGroup();
                if (st != Updater.State.DOWNLOADING || st == Updater.State.INSTALLING || st == Updater.State.CHECKING) {
                    z = false;
                } else {
                    z = true;
                }
                ButtonKt.Button(function0, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1016443291, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.SettingsScreenKt$UpdateControls$1$2

                    /* JADX INFO: compiled from: SettingsScreen.kt */
                    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Updater.State.values().length];
                            try {
                                iArr[Updater.State.IDLE.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[Updater.State.CHECKING.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[Updater.State.LATEST.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            try {
                                iArr[Updater.State.AVAILABLE.ordinal()] = 4;
                            } catch (NoSuchFieldError e4) {
                            }
                            try {
                                iArr[Updater.State.DOWNLOADING.ordinal()] = 5;
                            } catch (NoSuchFieldError e5) {
                            }
                            try {
                                iArr[Updater.State.INSTALLING.ordinal()] = 6;
                            } catch (NoSuchFieldError e6) {
                            }
                            try {
                                iArr[Updater.State.ERROR.ordinal()] = 7;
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

                    public final void invoke(RowScope Button, Composer $composer4, int $changed2) {
                        String str;
                        String label;
                        Intrinsics.checkNotNullParameter(Button, "$this$Button");
                        ComposerKt.sourceInformation($composer4, "C376@17199L653:SettingsScreen.kt#n1u41n");
                        if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1016443291, $changed2, -1, "tir.am.ui.UpdateControls.<anonymous>.<anonymous> (SettingsScreen.kt:376)");
                            }
                            switch (WhenMappings.$EnumSwitchMapping$0[st.ordinal()]) {
                                case 1:
                                    str = "check for updates";
                                    break;
                                case 2:
                                    str = "checking...";
                                    break;
                                case 3:
                                    str = "up to date, check again";
                                    break;
                                case 4:
                                    Updater.Release release = Updater.INSTANCE.getRelease();
                                    if (release == null || (label = release.getLabel()) == null) {
                                        label = "";
                                    }
                                    str = "download and install " + label;
                                    break;
                                case 5:
                                    str = "downloading...";
                                    break;
                                case 6:
                                    str = "installing...";
                                    break;
                                case 7:
                                    str = "retry";
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            TextKt.m2502Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer3, 54), $composer3, 805306368, 506);
                $composer3.startReplaceGroup(43036582);
                ComposerKt.sourceInformation($composer3, "390@18015L34,389@17963L153");
                if (st == Updater.State.DOWNLOADING) {
                    $composer3.startReplaceGroup(43040969);
                    ComposerKt.sourceInformation($composer3, "CC(remember):SettingsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function0() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(SettingsScreenKt.UpdateControls$lambda$16$lambda$15$lambda$14());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv;
                    }
                    $composer3.endReplaceGroup();
                    ProgressIndicatorKt.m2180LinearProgressIndicatorGJbTh5U((Function0) value$iv2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer3, 54, 124);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(43044996);
                ComposerKt.sourceInformation($composer3, "397@18243L10,398@18303L11,395@18171L175");
                if (!StringsKt.isBlank(msg)) {
                    $composer$iv = $composer3;
                    TextKt.m2502Text4IGK_g(msg, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                } else {
                    $composer$iv = $composer3;
                }
                $composer$iv.endReplaceGroup();
                $composer2 = $composer$iv;
                $composer2.startReplaceGroup(43052442);
                ComposerKt.sourceInformation($composer2, "404@18558L10,405@18619L11,402@18424L238");
                if (st == Updater.State.ERROR) {
                    TextKt.m2502Text4IGK_g("if nothing happens, grab the apk from the github releases page.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 6, 0, 65530);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            androidx.compose.runtime.Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1332818064, "C362@16541L437,375@17185L677,361@16511L1351:SettingsScreen.kt#n1u41n");
            $composer3.startReplaceGroup(42994204);
            ComposerKt.sourceInformation($composer3, "CC(remember):SettingsScreen.kt#9igjgp");
            invalid$iv = $composer3.changed(st) | $composer3.changedInstance(ctx);
            value$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv = new Function0() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsScreenKt.UpdateControls$lambda$16$lambda$13$lambda$12(st, ctx);
                }
            };
            $composer3.updateRememberedValue(value$iv);
            Function0 function1 = (Function0) value$iv;
            $composer3.endReplaceGroup();
            if (st != Updater.State.DOWNLOADING) {
                z = false;
            } else {
                z = false;
            }
            ButtonKt.Button(function1, null, z, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1016443291, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.SettingsScreenKt$UpdateControls$1$2

                /* JADX INFO: compiled from: SettingsScreen.kt */
                @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[Updater.State.values().length];
                        try {
                            iArr[Updater.State.IDLE.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[Updater.State.CHECKING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[Updater.State.LATEST.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        try {
                            iArr[Updater.State.AVAILABLE.ordinal()] = 4;
                        } catch (NoSuchFieldError e4) {
                        }
                        try {
                            iArr[Updater.State.DOWNLOADING.ordinal()] = 5;
                        } catch (NoSuchFieldError e5) {
                        }
                        try {
                            iArr[Updater.State.INSTALLING.ordinal()] = 6;
                        } catch (NoSuchFieldError e6) {
                        }
                        try {
                            iArr[Updater.State.ERROR.ordinal()] = 7;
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

                public final void invoke(RowScope Button, Composer $composer4, int $changed2) {
                    String str;
                    String label;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer4, "C376@17199L653:SettingsScreen.kt#n1u41n");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1016443291, $changed2, -1, "tir.am.ui.UpdateControls.<anonymous>.<anonymous> (SettingsScreen.kt:376)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[st.ordinal()]) {
                            case 1:
                                str = "check for updates";
                                break;
                            case 2:
                                str = "checking...";
                                break;
                            case 3:
                                str = "up to date, check again";
                                break;
                            case 4:
                                Updater.Release release = Updater.INSTANCE.getRelease();
                                if (release == null || (label = release.getLabel()) == null) {
                                    label = "";
                                }
                                str = "download and install " + label;
                                break;
                            case 5:
                                str = "downloading...";
                                break;
                            case 6:
                                str = "installing...";
                                break;
                            case 7:
                                str = "retry";
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        TextKt.m2502Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, 805306368, 506);
            $composer3.startReplaceGroup(43036582);
            ComposerKt.sourceInformation($composer3, "390@18015L34,389@17963L153");
            if (st == Updater.State.DOWNLOADING) {
                $composer3.startReplaceGroup(43040969);
                ComposerKt.sourceInformation($composer3, "CC(remember):SettingsScreen.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(SettingsScreenKt.UpdateControls$lambda$16$lambda$15$lambda$14());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv;
                }
                $composer3.endReplaceGroup();
                ProgressIndicatorKt.m2180LinearProgressIndicatorGJbTh5U((Function0) value$iv2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer3, 54, 124);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(43044996);
            ComposerKt.sourceInformation($composer3, "397@18243L10,398@18303L11,395@18171L175");
            if (!StringsKt.isBlank(msg)) {
                $composer$iv = $composer3;
                TextKt.m2502Text4IGK_g(msg, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
            } else {
                $composer$iv = $composer3;
            }
            $composer$iv.endReplaceGroup();
            $composer2 = $composer$iv;
            $composer2.startReplaceGroup(43052442);
            ComposerKt.sourceInformation($composer2, "404@18558L10,405@18619L11,402@18424L238");
            if (st == Updater.State.ERROR) {
                TextKt.m2502Text4IGK_g("if nothing happens, grab the apk from the github releases page.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 6, 0, 65530);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.SettingsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.UpdateControls$lambda$17($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateControls$lambda$16$lambda$13$lambda$12(Updater.State $st, Context $ctx) {
        switch (WhenMappings.$EnumSwitchMapping$1[$st.ordinal()]) {
            case 1:
                Updater.INSTANCE.downloadAndInstall($ctx);
                break;
            case 2:
            case 3:
            case 4:
                break;
            default:
                Updater.check$default(Updater.INSTANCE, $ctx, null, 2, null);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float UpdateControls$lambda$16$lambda$15$lambda$14() {
        return Updater.INSTANCE.getProgress();
    }
}
