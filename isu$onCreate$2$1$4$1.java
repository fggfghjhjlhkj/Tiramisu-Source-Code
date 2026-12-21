package tir.p008am;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.isu$onCreate$2$1$4$1", m82f = "isu.kt", m83i = {0}, m84l = {198}, m85m = "invokeSuspend", m86n = {"tries"}, m87s = {"I$0"})
final class isu$onCreate$2$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Runner $runner;
    final /* synthetic */ MutableState<TiramisuSettings> $settings$delegate;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    isu$onCreate$2$1$4$1(Context context, Runner runner, MutableState<TiramisuSettings> mutableState, Continuation<? super isu$onCreate$2$1$4$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$runner = runner;
        this.$settings$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new isu$onCreate$2$1$4$1(this.$context, this.$runner, this.$settings$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((isu$onCreate$2$1$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006a -> B:17:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L12:
            int r1 = r10.I$0
            kotlin.ResultKt.throwOnFailure(r11)
            r3 = r0
            r0 = r11
            r11 = r10
            goto L6d
        L1b:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.runtime.MutableState<tir.am.TiramisuSettings> r1 = r10.$settings$delegate
            tir.am.TiramisuSettings r1 = tir.p008am.isu.C23112.AnonymousClass1.access$invoke$lambda$17(r1)
            boolean r1 = r1.getAutoCheckUpdates()
            if (r1 == 0) goto L31
            tir.am.update.Updater r1 = tir.p008am.update.Updater.INSTANCE
            android.content.Context r3 = r10.$context
            r1.maybeAutoCheck(r3)
        L31:
            tir.am.Tweaks r1 = tir.p008am.Tweaks.INSTANCE
            android.content.Context r3 = r10.$context
            r1.ensureScripts(r3)
            tir.am.scripts.Scripts r1 = tir.p008am.scripts.Scripts.INSTANCE
            android.content.Context r3 = r10.$context
            r1.load(r3)
            tir.am.scripts.ScriptEngine r1 = tir.p008am.scripts.ScriptEngine.INSTANCE
            android.content.Context r3 = r10.$context
            r1.start(r3)
            tir.am.root.Runner r1 = r10.$runner
            android.content.Context r3 = r10.$context
            r1.launchRootCheck(r3)
            r1 = 0
            r3 = r1
            r1 = r0
            r0 = r11
            r11 = r10
        L52:
            tir.am.root.Runner r4 = r11.$runner
            boolean r4 = r4.getRooted()
            if (r4 != 0) goto La9
            r4 = r11
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r11.I$0 = r3
            r11.label = r2
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r4 = kotlinx.coroutines.DelayKt.delay(r5, r4)
            if (r4 != r1) goto L6a
            return r1
        L6a:
            r9 = r3
            r3 = r1
            r1 = r9
        L6d:
            tir.am.root.Runner r4 = r11.$runner
            android.content.Context r5 = r11.$context
            r4.launchRootCheck(r5)
            int r1 = r1 + r2
            r4 = 4
            if (r1 != r4) goto La0
            androidx.compose.runtime.MutableState<tir.am.TiramisuSettings> r4 = r11.$settings$delegate
            tir.am.TiramisuSettings r4 = tir.p008am.isu.C23112.AnonymousClass1.access$invoke$lambda$17(r4)
            boolean r4 = r4.getRootOnBoot()
            if (r4 == 0) goto La0
            tir.am.root.Runner r4 = r11.$runner
            tir.am.root.Runner$Phase r4 = r4.getPhase()
            tir.am.root.Runner$Phase r5 = tir.am.root.Runner.Phase.IDLE
            if (r4 != r5) goto La0
            tir.am.root.Runner r4 = r11.$runner
            java.lang.String r4 = r4.getError()
            if (r4 != 0) goto La0
            tir.am.root.Runner r4 = r11.$runner
            android.content.Context r5 = r11.$context
            r6 = 2
            r7 = 0
            r8 = 0
            tir.p008am.root.Runner.start$default(r4, r5, r8, r6, r7)
        La0:
            r4 = 60
            if (r1 <= r4) goto La5
            goto La9
        La5:
            r9 = r3
            r3 = r1
            r1 = r9
            goto L52
        La9:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tir.p008am.isu$onCreate$2$1$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
