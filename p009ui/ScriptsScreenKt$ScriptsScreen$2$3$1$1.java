package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import tir.p008am.scripts.ScriptCategory;
import tir.p008am.scripts.Scripts;

/* JADX INFO: compiled from: ScriptsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class ScriptsScreenKt$ScriptsScreen$2$3$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ ScriptCategory $cat;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<ScriptCategory> $renameCategory$delegate;

    ScriptsScreenKt$ScriptsScreen$2$3$1$1(ScriptCategory scriptCategory, Context context, MutableState<ScriptCategory> mutableState) {
        this.$cat = scriptCategory;
        this.$context = context;
        this.$renameCategory$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation($composer, "C124@5120L57,125@5212L24,122@5029L230:ScriptsScreen.kt#n1u41n");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1256740762, $changed, -1, "tir.am.ui.ScriptsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScriptsScreen.kt:122)");
            }
            ScriptCategory scriptCategory = this.$cat;
            $composer.startReplaceGroup(1766561984);
            ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$cat);
            final Context context = this.$context;
            final ScriptCategory scriptCategory2 = this.$cat;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$2$3$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScriptsScreenKt$ScriptsScreen$2$3$1$1.invoke$lambda$1$lambda$0(context, scriptCategory2, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Function1 function1 = (Function1) value$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1766564895);
            ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$cat);
            final ScriptCategory scriptCategory3 = this.$cat;
            final MutableState<ScriptCategory> mutableState = this.$renameCategory$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$2$3$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScriptsScreenKt$ScriptsScreen$2$3$1$1.invoke$lambda$3$lambda$2(scriptCategory3, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceGroup();
            ScriptsScreenKt.CategoryHeader(scriptCategory, function1, (Function0) value$iv2, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $context, ScriptCategory $cat, boolean on) {
        Scripts.INSTANCE.setCategoryEnabled($context, $cat.getId(), on);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ScriptCategory $cat, MutableState $renameCategory$delegate) {
        $renameCategory$delegate.setValue($cat);
        return Unit.INSTANCE;
    }
}
