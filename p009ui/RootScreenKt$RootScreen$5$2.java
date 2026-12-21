package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: RootScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class RootScreenKt$RootScreen$5$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Runner $runner;

    RootScreenKt$RootScreen$5$2(Runner runner, Context context) {
        this.$runner = runner;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C201@7477L119,201@7456L164:RootScreen.kt#n1u41n");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(536247381, $changed, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:201)");
        }
        $composer.startReplaceGroup(-13622164);
        ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$runner) | $composer.changedInstance(this.$context);
        final Runner runner = this.$runner;
        final Context context = this.$context;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt$RootScreen$5$2.invoke$lambda$1$lambda$0(runner, context);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8548getLambda1$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Runner $runner, Context $context) {
        $runner.setNeedForce(null);
        $runner.start($context, true);
        return Unit.INSTANCE;
    }
}
