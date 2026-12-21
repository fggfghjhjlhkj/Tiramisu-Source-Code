package tir.p008am;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CodeKt;
import androidx.compose.material.icons.rounded.SecurityKt;
import androidx.compose.material.icons.rounded.TerminalKt;
import androidx.compose.material.icons.rounded.TuneKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.vector.ImageVector;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import tir.p008am.p009ui.Dest;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
final class IsuKt$BottomBar$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Dest $dest;
    final /* synthetic */ Function1<Dest, Unit> $onSelect;

    /* JADX WARN: Multi-variable type inference failed */
    IsuKt$BottomBar$1$1(Dest dest, Function1<? super Dest, Unit> function1) {
        this.$dest = dest;
        this.$onSelect = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C378@16398L817:isu.kt#eg3owz");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1965278218, $changed, -1, "tir.am.BottomBar.<anonymous>.<anonymous> (isu.kt:378)");
        }
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(10), C1670Dp.m6428constructorimpl(5));
        Dest dest = this.$dest;
        final Function1<Dest, Unit> function1 = this.$onSelect;
        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
        int $changed$iv$iv = (390 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM811paddingVpY3zN4);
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
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
        }
        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        int i2 = ((390 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -809114749, "C:isu.kt#eg3owz");
        List tabs = CollectionsKt.listOf((Object[]) new Triple[]{new Triple(Dest.ROOT, SecurityKt.getSecurity(Icons.Rounded.INSTANCE), "root"), new Triple(Dest.SCRIPTS, CodeKt.getCode(Icons.Rounded.INSTANCE), "scripts"), new Triple(Dest.TWEAKS, TuneKt.getTune(Icons.Rounded.INSTANCE), "tweaks"), new Triple(Dest.TERMINAL, TerminalKt.getTerminal(Icons.Rounded.INSTANCE), "shell")});
        $composer.startReplaceGroup(-164636989);
        ComposerKt.sourceInformation($composer, "*393@17145L15,389@16980L203");
        List $this$forEach$iv = tabs;
        int $i$f$forEach = 0;
        for (Object element$iv : $this$forEach$iv) {
            Triple triple = (Triple) element$iv;
            List tabs2 = tabs;
            final Dest d = (Dest) triple.component1();
            ImageVector icon = (ImageVector) triple.component2();
            String label = (String) triple.component3();
            boolean z = dest == d;
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            $composer.startReplaceGroup(-1549359966);
            ComposerKt.sourceInformation($composer, "CC(remember):isu.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1) | $composer.changed(d);
            int $i$f$forEach2 = $i$f$forEach;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: tir.am.IsuKt$BottomBar$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return IsuKt$BottomBar$1$1.invoke$lambda$3$lambda$2$lambda$1$lambda$0(function1, d);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            IsuKt.NavIcon(icon, label, z, (Function0) value$iv, $composer, 0);
            tabs = tabs2;
            $this$forEach$iv = $this$forEach$iv2;
            $i$f$forEach = $i$f$forEach2;
        }
        $composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(Function1 $onSelect, Dest $d) {
        $onSelect.invoke($d);
        return Unit.INSTANCE;
    }
}
