package tir.p008am.p009ui;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import tir.p008am.Tweak;
import tir.p008am.TweakCategory;
import tir.p008am.TweakSub;
import tir.p008am.TweaksKt;

/* JADX INFO: compiled from: TweaksScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class TweaksScreenKt$TweaksScreen$3$3 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
    final /* synthetic */ TweakCategory $cat;
    final /* synthetic */ Context $context;
    final /* synthetic */ TweakSub $currentSub;
    final /* synthetic */ MutableState<String> $failed$delegate;
    final /* synthetic */ Function1<TweakCategory, Unit> $onCategoryChange;
    final /* synthetic */ Function1<TweakSub, Unit> $onSubChange;
    final /* synthetic */ SharedPreferences $prefs;

    /* JADX WARN: Multi-variable type inference failed */
    TweaksScreenKt$TweaksScreen$3$3(TweakCategory tweakCategory, TweakSub tweakSub, Function1<? super TweakCategory, Unit> function1, Function1<? super TweakSub, Unit> function2, SharedPreferences sharedPreferences, Context context, MutableState<String> mutableState) {
        this.$cat = tweakCategory;
        this.$currentSub = tweakSub;
        this.$onCategoryChange = function1;
        this.$onSubChange = function2;
        this.$prefs = sharedPreferences;
        this.$context = context;
        this.$failed$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
        invoke(boxWithConstraintsScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
        Object value$iv;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation($composer, "C172@6956L530,183@7536L3097,170@6853L3780:TweaksScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1570317173, $dirty2, -1, "tir.am.ui.TweaksScreen.<anonymous>.<anonymous> (TweaksScreen.kt:170)");
            }
            Pair pair = new Pair(this.$cat, this.$currentSub);
            $composer.startReplaceGroup(798249420);
            ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TweaksScreenKt$TweaksScreen$3$3.invoke$lambda$5$lambda$4((AnimatedContentTransitionScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            AnimatedContentKt.AnimatedContent(pair, null, (Function1) value$iv, null, "tweaks", null, ComposableLambdaKt.rememberComposableLambda(-1320858398, true, new C23692(BoxWithConstraints, this.$onCategoryChange, this.$onSubChange, this.$prefs, this.$context, this.$failed$delegate), $composer, 54), $composer, TweakCategory.$stable | 1597824, 42);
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
        boolean forward = TweaksScreenKt.depthOf((Pair) AnimatedContent.getTargetState()) > TweaksScreenKt.depthOf((Pair) AnimatedContent.getInitialState());
        if (forward) {
            enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(260, 0, null, 6, null), new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(TweaksScreenKt$TweaksScreen$3$3.invoke$lambda$5$lambda$4$lambda$0(((Integer) obj).intValue()));
                }
            });
        } else {
            enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(260, 0, null, 6, null), new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(TweaksScreenKt$TweaksScreen$3$3.invoke$lambda$5$lambda$4$lambda$1(((Integer) obj).intValue()));
                }
            });
        }
        EnterTransition enterTransitionPlus = enterTransitionSlideInHorizontally.plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(240, 0, null, 6, null), 0.0f, 2, null));
        if (forward) {
            exitTransitionSlideOutHorizontally = EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(ComposerKt.invocationKey, 0, null, 6, null), new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(TweaksScreenKt$TweaksScreen$3$3.invoke$lambda$5$lambda$4$lambda$2(((Integer) obj).intValue()));
                }
            });
        } else {
            exitTransitionSlideOutHorizontally = EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(ComposerKt.invocationKey, 0, null, 6, null), new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(TweaksScreenKt$TweaksScreen$3$3.invoke$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue()));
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

    /* JADX INFO: renamed from: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2 */
    /* JADX INFO: compiled from: TweaksScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23692 implements Function4<AnimatedContentScope, Pair<? extends TweakCategory, ? extends TweakSub>, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<String> $failed$delegate;
        final /* synthetic */ Function1<TweakCategory, Unit> $onCategoryChange;
        final /* synthetic */ Function1<TweakSub, Unit> $onSubChange;
        final /* synthetic */ SharedPreferences $prefs;
        final /* synthetic */ BoxWithConstraintsScope $this_BoxWithConstraints;

        /* JADX WARN: Multi-variable type inference failed */
        C23692(BoxWithConstraintsScope boxWithConstraintsScope, Function1<? super TweakCategory, Unit> function1, Function1<? super TweakSub, Unit> function2, SharedPreferences sharedPreferences, Context context, MutableState<String> mutableState) {
            this.$this_BoxWithConstraints = boxWithConstraintsScope;
            this.$onCategoryChange = function1;
            this.$onSubChange = function2;
            this.$prefs = sharedPreferences;
            this.$context = context;
            this.$failed$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, Pair<? extends TweakCategory, ? extends TweakSub> pair, Composer composer, Integer num) {
            invoke(animatedContentScope, (Pair<TweakCategory, TweakSub>) pair, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
        public final void invoke(AnimatedContentScope AnimatedContent, Pair<TweakCategory, TweakSub> nav, Composer $composer, int $changed) {
            List<TweakSub> listEmptyList;
            List listEmptyList2;
            int size;
            Object value$iv;
            boolean z;
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            Intrinsics.checkNotNullParameter(nav, "nav");
            ComposerKt.sourceInformation($composer, "C210@8882L1737,199@8382L2237:TweaksScreen.kt#n1u41n");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1320858398, $changed, -1, "tir.am.ui.TweaksScreen.<anonymous>.<anonymous>.<anonymous> (TweaksScreen.kt:184)");
            }
            TweakCategory c = nav.getFirst();
            TweakSub s = nav.getSecond();
            final int level = c == null ? 1 : s == null ? 2 : 3;
            final List<TweakCategory> tweak_categories = TweaksKt.getTWEAK_CATEGORIES();
            if (c == null || (listEmptyList = c.getSubs()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            final List<TweakSub> list = listEmptyList;
            if (level == 3) {
                Iterable $this$filter$iv = TweaksKt.getTWEAKS();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Tweak it = (Tweak) element$iv$iv;
                    String category = it.getCategory();
                    Intrinsics.checkNotNull(c);
                    if (Intrinsics.areEqual(category, c.getId())) {
                        String sub = it.getSub();
                        Intrinsics.checkNotNull(s);
                        if (Intrinsics.areEqual(sub, s.getId())) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                listEmptyList2 = (List) destination$iv$iv;
            } else {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            final List tws = listEmptyList2;
            switch (level) {
                case 1:
                    size = tweak_categories.size();
                    break;
                case 2:
                    size = list.size();
                    break;
                default:
                    size = tws.size();
                    break;
            }
            int count = size;
            int rows = RangesKt.coerceAtLeast((count + 1) / 2, 1);
            final boolean odd = count % 2 == 1;
            float arg0$iv = this.$this_BoxWithConstraints.mo718getMaxHeightD9Ej5fM();
            float other$iv = TweaksScreenKt.BentoVPadTop;
            float arg0$iv2 = C1670Dp.m6428constructorimpl(arg0$iv - other$iv);
            float other$iv2 = TweaksScreenKt.BentoVPadBottom;
            float arg0$iv3 = C1670Dp.m6428constructorimpl(arg0$iv2 - other$iv2);
            float arg0$iv4 = TweaksScreenKt.BentoSpacing;
            int other$iv3 = rows - 1;
            final float tileHeight = ((C1670Dp) RangesKt.coerceAtLeast(C1670Dp.m6426boximpl(C1670Dp.m6428constructorimpl(C1670Dp.m6428constructorimpl(arg0$iv3 - C1670Dp.m6428constructorimpl(other$iv3 * arg0$iv4)) / rows)), C1670Dp.m6426boximpl(C1670Dp.m6428constructorimpl(96)))).m6442unboximpl();
            GridCells.Fixed fixed = new GridCells.Fixed(2);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(TweaksScreenKt.BentoSpacing);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_5 = Arrangement.INSTANCE.m690spacedBy0680j_4(TweaksScreenKt.BentoSpacing);
            PaddingValues paddingValuesM806PaddingValuesa9UjIt4 = PaddingKt.m806PaddingValuesa9UjIt4(C1670Dp.m6428constructorimpl(16), TweaksScreenKt.BentoVPadTop, C1670Dp.m6428constructorimpl(16), TweaksScreenKt.BentoVPadBottom);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            GridCells.Fixed fixed2 = fixed;
            Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM690spacedBy0680j_5;
            Arrangement.HorizontalOrVertical horizontalOrVertical2 = horizontalOrVerticalM690spacedBy0680j_4;
            $composer.startReplaceGroup(-1960902078);
            ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(level) | $composer.changedInstance(tweak_categories) | $composer.changed(odd) | $composer.changed(tileHeight) | $composer.changed(this.$onCategoryChange) | $composer.changedInstance(list) | $composer.changed(this.$onSubChange) | $composer.changedInstance(tws) | $composer.changedInstance(this.$prefs) | $composer.changedInstance(this.$context);
            final Function1<TweakCategory, Unit> function1 = this.$onCategoryChange;
            final Function1<TweakSub, Unit> function2 = this.$onSubChange;
            final SharedPreferences sharedPreferences = this.$prefs;
            final Context context = this.$context;
            final MutableState<String> mutableState = this.$failed$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13(level, tweak_categories, list, tws, odd, tileHeight, function1, function2, sharedPreferences, context, mutableState, (LazyGridScope) obj);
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
        public static final Unit invoke$lambda$14$lambda$13(int $level, final List $cats, final List $subs, final List $tws, final boolean $odd, final float $tileHeight, final Function1 $onCategoryChange, final Function1 $onSubChange, final SharedPreferences $prefs, final Context $context, final MutableState $failed$delegate, LazyGridScope LazyVerticalGrid) {
            Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
            switch ($level) {
                case 1:
                    final Function1 key$iv = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$1((TweakCategory) obj);
                        }
                    };
                    final Function2 span$iv = new Function2() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$2($odd, $cats, (LazyGridItemSpanScope) obj, (TweakCategory) obj2);
                        }
                    };
                    final Function1 contentType$iv = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke((TweakCategory) p1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(TweakCategory tweakCategory) {
                            return null;
                        }
                    };
                    LazyVerticalGrid.items($cats.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv.invoke($cats.get(index));
                        }
                    }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                            return GridItemSpan.m929boximpl(m8674invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                        }

                        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                        public final long m8674invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                            return ((GridItemSpan) span$iv.invoke($this$null, $cats.get(it))).getPackedValue();
                        }
                    }, new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return contentType$iv.invoke($cats.get(index));
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$5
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
                            int $changed2 = $dirty & 14;
                            final TweakCategory c = (TweakCategory) $cats.get(it);
                            $composer.startReplaceGroup(-270123029);
                            ComposerKt.sourceInformation($composer, "C*218@9350L23,214@9110L290:TweaksScreen.kt#n1u41n");
                            String lowerCase = c.getLabel().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            String desc = c.getDesc();
                            boolean z = true;
                            Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight);
                            $composer.startReplaceGroup(-1948368883);
                            ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                            boolean zChanged = $composer.changed($onCategoryChange);
                            if (((($changed2 & 112) ^ 48) <= 32 || !$composer.changedInstance(c)) && ($changed2 & 48) != 32) {
                                z = false;
                            }
                            boolean invalid$iv = zChanged | z;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                final Function1 function1 = $onCategoryChange;
                                value$iv = (Function0) new Function0<Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$1$1$3$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        function1.invoke(c);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            TweaksScreenKt.BentoCategoryTile(lowerCase, desc, modifierM841height3ABfNKs, (Function0) value$iv, $composer, 0, 0);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                    break;
                case 2:
                    final Function1 key$iv2 = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$5((TweakSub) obj);
                        }
                    };
                    final Function2 span$iv2 = new Function2() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$6($odd, $subs, (LazyGridItemSpanScope) obj, (TweakSub) obj2);
                        }
                    };
                    final Function1 contentType$iv2 = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$6
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke((TweakSub) p1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(TweakSub tweakSub) {
                            return null;
                        }
                    };
                    LazyVerticalGrid.items($subs.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv2.invoke($subs.get(index));
                        }
                    }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                            return GridItemSpan.m929boximpl(m8675invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                        }

                        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                        public final long m8675invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                            return ((GridItemSpan) span$iv2.invoke($this$null, $subs.get(it))).getPackedValue();
                        }
                    }, new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$9
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return contentType$iv2.invoke($subs.get(index));
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$10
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
                            int $changed2 = $dirty & 14;
                            final TweakSub s = (TweakSub) $subs.get(it);
                            $composer.startReplaceGroup(-269619248);
                            ComposerKt.sourceInformation($composer, "C*227@9858L18,223@9618L285:TweaksScreen.kt#n1u41n");
                            String lowerCase = s.getLabel().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            String desc = s.getDesc();
                            boolean z = true;
                            Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight);
                            $composer.startReplaceGroup(-1948352632);
                            ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                            boolean zChanged = $composer.changed($onSubChange);
                            if (((($changed2 & 112) ^ 48) <= 32 || !$composer.changed(s)) && ($changed2 & 48) != 32) {
                                z = false;
                            }
                            boolean invalid$iv = zChanged | z;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                final Function1 function1 = $onSubChange;
                                value$iv = (Function0) new Function0<Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$1$1$6$1$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        function1.invoke(s);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            TweaksScreenKt.BentoCategoryTile(lowerCase, desc, modifierM841height3ABfNKs, (Function0) value$iv, $composer, 0, 0);
                            $composer.endReplaceGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }));
                    break;
                default:
                    final Function1 key$iv3 = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$9((Tweak) obj);
                        }
                    };
                    final Function2 span$iv3 = new Function2() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TweaksScreenKt$TweaksScreen$3$3.C23692.invoke$lambda$14$lambda$13$lambda$10($odd, $tws, (LazyGridItemSpanScope) obj, (Tweak) obj2);
                        }
                    };
                    final Function1 contentType$iv3 = new Function1() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$11
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            return invoke((Tweak) p1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Void invoke(Tweak tweak) {
                            return null;
                        }
                    };
                    LazyVerticalGrid.items($tws.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$12
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return key$iv3.invoke($tws.get(index));
                        }
                    }, new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$13
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
                            return GridItemSpan.m929boximpl(m8673invoke_orMbw(lazyGridItemSpanScope, num.intValue()));
                        }

                        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
                        public final long m8673invoke_orMbw(LazyGridItemSpanScope $this$null, int it) {
                            return ((GridItemSpan) span$iv3.invoke($this$null, $tws.get(it))).getPackedValue();
                        }
                    }, new Function1<Integer, Object>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$14
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                            return invoke(num.intValue());
                        }

                        public final Object invoke(int index) {
                            return contentType$iv3.invoke($tws.get(index));
                        }
                    }, ComposableLambdaKt.composableLambdaInstance(699646206, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$invoke$lambda$14$lambda$13$$inlined$items$default$15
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
                            int $changed2 = $dirty & 14;
                            Tweak tweak = (Tweak) $tws.get(it);
                            $composer.startReplaceGroup(-269110538);
                            ComposerKt.sourceInformation($composer, "C*237@10392L146,232@10126L439:TweaksScreen.kt#n1u41n");
                            SharedPreferences sharedPreferences = $prefs;
                            Context context = $context;
                            Modifier modifierM841height3ABfNKs = SizeKt.m841height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), $tileHeight);
                            $composer.startReplaceGroup(-1948335416);
                            ComposerKt.sourceInformation($composer, "CC(remember):TweaksScreen.kt#9igjgp");
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                final MutableState mutableState = $failed$delegate;
                                value$iv = (Function1) new Function1<Boolean, Unit>() { // from class: tir.am.ui.TweaksScreenKt$TweaksScreen$3$3$2$1$1$9$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                        invoke(bool.booleanValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(boolean ok) {
                                        mutableState.setValue(ok ? null : "su did not answer - tap ROOT on the main screen");
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            TweaksScreenKt.TweakTile(tweak, sharedPreferences, context, modifierM841height3ABfNKs, (Function1) value$iv, $composer, (($changed2 >> 3) & 14) | 24576, 0);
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
        public static final Object invoke$lambda$14$lambda$13$lambda$1(TweakCategory it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "c-" + it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GridItemSpan invoke$lambda$14$lambda$13$lambda$2(boolean $odd, List $cats, LazyGridItemSpanScope items, TweakCategory it) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            Intrinsics.checkNotNullParameter(it, "it");
            return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($cats))) ? 2 : 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$14$lambda$13$lambda$5(TweakSub it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "s-" + it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GridItemSpan invoke$lambda$14$lambda$13$lambda$6(boolean $odd, List $subs, LazyGridItemSpanScope items, TweakSub it) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            Intrinsics.checkNotNullParameter(it, "it");
            return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($subs))) ? 2 : 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$14$lambda$13$lambda$9(Tweak it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "t-" + it.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GridItemSpan invoke$lambda$14$lambda$13$lambda$10(boolean $odd, List $tws, LazyGridItemSpanScope items, Tweak it) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            Intrinsics.checkNotNullParameter(it, "it");
            return GridItemSpan.m929boximpl(LazyGridSpanKt.GridItemSpan(($odd && Intrinsics.areEqual(it, CollectionsKt.last($tws))) ? 2 : 1));
        }
    }
}
