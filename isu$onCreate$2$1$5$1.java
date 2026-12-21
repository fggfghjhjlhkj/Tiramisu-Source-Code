package tir.p008am;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.isu$onCreate$2$1$5$1", m82f = "isu.kt", m83i = {}, m84l = {}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class isu$onCreate$2$1$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Runner $runner;
    final /* synthetic */ MutableState<TiramisuSettings> $settings$delegate;
    int label;
    final /* synthetic */ isu this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    isu$onCreate$2$1$5$1(Runner runner, isu isuVar, Context context, MutableState<TiramisuSettings> mutableState, Continuation<? super isu$onCreate$2$1$5$1> continuation) {
        super(2, continuation);
        this.$runner = runner;
        this.this$0 = isuVar;
        this.$context = context;
        this.$settings$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new isu$onCreate$2$1$5$1(this.$runner, this.this$0, this.$context, this.$settings$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((isu$onCreate$2$1$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$runner.getPhase() == Runner.Phase.DONE && isu.C23112.AnonymousClass1.invoke$lambda$17(this.$settings$delegate).getAutoOpenManager()) {
                    this.this$0.openSukiSu(this.$context);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
