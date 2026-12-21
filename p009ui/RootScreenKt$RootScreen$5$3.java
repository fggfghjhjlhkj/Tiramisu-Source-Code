package tir.p008am.p009ui;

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
final class RootScreenKt$RootScreen$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Runner $runner;

    RootScreenKt$RootScreen$5$3(Runner runner) {
        this.$runner = runner;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Runner $runner) {
        $runner.setNeedForce(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C207@7703L27,207@7682L68:RootScreen.kt#n1u41n");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1429739373, $changed, -1, "tir.am.ui.RootScreen.<anonymous>.<anonymous> (RootScreen.kt:207)");
        }
        $composer.startReplaceGroup(-13615024);
        ComposerKt.sourceInformation($composer, "CC(remember):RootScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$runner);
        final Runner runner = this.$runner;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: tir.am.ui.RootScreenKt$RootScreen$5$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootScreenKt$RootScreen$5$3.invoke$lambda$1$lambda$0(runner);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$RootScreenKt.INSTANCE.m8551getLambda2$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
