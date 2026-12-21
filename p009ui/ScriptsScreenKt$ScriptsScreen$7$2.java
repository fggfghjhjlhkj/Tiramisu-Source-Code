package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import tir.p008am.scripts.ScriptEntry;
import tir.p008am.scripts.Scripts;

/* JADX INFO: compiled from: ScriptsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class ScriptsScreenKt$ScriptsScreen$7$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<ScriptEntry> $confirmDelete$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<ScriptEntry> $editTarget$delegate;
    final /* synthetic */ ScriptEntry $entry;

    ScriptsScreenKt$ScriptsScreen$7$2(Context context, ScriptEntry scriptEntry, MutableState<ScriptEntry> mutableState, MutableState<ScriptEntry> mutableState2) {
        this.$context = context;
        this.$entry = scriptEntry;
        this.$confirmDelete$delegate = mutableState;
        this.$editTarget$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C242@9747L149,242@9726L206:ScriptsScreen.kt#n1u41n");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1391124128, $changed, -1, "tir.am.ui.ScriptsScreen.<anonymous>.<anonymous> (ScriptsScreen.kt:242)");
        }
        $composer.startReplaceGroup(-1611618050);
        ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$entry);
        final Context context = this.$context;
        final ScriptEntry scriptEntry = this.$entry;
        final MutableState<ScriptEntry> mutableState = this.$confirmDelete$delegate;
        final MutableState<ScriptEntry> mutableState2 = this.$editTarget$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$7$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScriptsScreenKt$ScriptsScreen$7$2.invoke$lambda$1$lambda$0(context, scriptEntry, mutableState, mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8575getLambda4$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $context, ScriptEntry $entry, MutableState $confirmDelete$delegate, MutableState $editTarget$delegate) {
        Scripts.INSTANCE.delete($context, $entry);
        $confirmDelete$delegate.setValue(null);
        $editTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
