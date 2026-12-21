package tir.p008am.p009ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import tir.p008am.scripts.ScriptEntry;

/* JADX INFO: compiled from: ScriptsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class ScriptsScreenKt$ScriptsScreen$7$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<ScriptEntry> $confirmDelete$delegate;

    ScriptsScreenKt$ScriptsScreen$7$3(MutableState<ScriptEntry> mutableState) {
        this.$confirmDelete$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmDelete$delegate) {
        $confirmDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C249@10015L24,249@9994L65:ScriptsScreen.kt#n1u41n");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1580664222, $changed, -1, "tir.am.ui.ScriptsScreen.<anonymous>.<anonymous> (ScriptsScreen.kt:249)");
        }
        $composer.startReplaceGroup(-1611609599);
        ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
        final MutableState<ScriptEntry> mutableState = this.$confirmDelete$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$7$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScriptsScreenKt$ScriptsScreen$7$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8576getLambda5$app_debug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
