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
import tir.p008am.scripts.ScriptEntry;
import tir.p008am.scripts.Scripts;

/* JADX INFO: compiled from: ScriptsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class ScriptsScreenKt$ScriptsScreen$2$3$1$3 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<ScriptEntry> $editTarget$delegate;
    final /* synthetic */ ScriptEntry $entry;

    ScriptsScreenKt$ScriptsScreen$2$3$1$3(ScriptEntry scriptEntry, Context context, MutableState<ScriptEntry> mutableState) {
        this.$entry = scriptEntry;
        this.$context = context;
        this.$editTarget$delegate = mutableState;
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
        ComposerKt.sourceInformation($composer, "C155@6563L22,156@6626L57,152@6427L283:ScriptsScreen.kt#n1u41n");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1071202891, $changed, -1, "tir.am.ui.ScriptsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScriptsScreen.kt:152)");
            }
            ScriptEntry scriptEntry = this.$entry;
            $composer.startReplaceGroup(1766608125);
            ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$entry);
            final ScriptEntry scriptEntry2 = this.$entry;
            final MutableState<ScriptEntry> mutableState = this.$editTarget$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$2$3$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScriptsScreenKt$ScriptsScreen$2$3$1$3.invoke$lambda$1$lambda$0(scriptEntry2, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Function0 function0 = (Function0) value$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1766610176);
            ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$context) | $composer.changed(this.$entry);
            final Context context = this.$context;
            final ScriptEntry scriptEntry3 = this.$entry;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$ScriptsScreen$2$3$1$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScriptsScreenKt$ScriptsScreen$2$3$1$3.invoke$lambda$3$lambda$2(context, scriptEntry3, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceGroup();
            ScriptsScreenKt.ScriptRow(scriptEntry, false, function0, (Function1) value$iv2, $composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ScriptEntry $entry, MutableState $editTarget$delegate) {
        $editTarget$delegate.setValue($entry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Context $context, ScriptEntry $entry, boolean on) {
        Scripts.INSTANCE.setScriptEnabled($context, $entry.getId(), on);
        return Unit.INSTANCE;
    }
}
