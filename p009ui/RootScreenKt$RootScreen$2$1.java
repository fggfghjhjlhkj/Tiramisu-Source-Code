package tir.p008am.p009ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import tir.p008am.WelcomeNotification;
import tir.p008am.root.Runner;

/* JADX INFO: compiled from: RootScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.RootScreenKt$RootScreen$2$1", m82f = "RootScreen.kt", m83i = {}, m84l = {101}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class RootScreenKt$RootScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Runner $runner;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RootScreenKt$RootScreen$2$1(Context context, Runner runner, Continuation<? super RootScreenKt$RootScreen$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$runner = runner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RootScreenKt$RootScreen$2$1(this.$context, this.$runner, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RootScreenKt$RootScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Context ctx = this.$context;
                if (Build.VERSION.SDK_INT >= 33 && ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                    Activity activity = ctx instanceof Activity ? (Activity) ctx : null;
                    if (activity != null) {
                        activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 42);
                    }
                }
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new C23291(this.$runner, ctx, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$RootScreen$2$1$1 */
    /* JADX INFO: compiled from: RootScreen.kt */
    @Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    @DebugMetadata(m81c = "tir.am.ui.RootScreenKt$RootScreen$2$1$1", m82f = "RootScreen.kt", m83i = {}, m84l = {}, m85m = "invokeSuspend", m86n = {}, m87s = {})
    static final class C23291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $ctx;
        final /* synthetic */ Runner $runner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23291(Runner runner, Context context, Continuation<? super C23291> continuation) {
            super(2, continuation);
            this.$runner = runner;
            this.$ctx = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C23291(this.$runner, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$runner.suAlive()) {
                        WelcomeNotification.INSTANCE.showIfRooted(this.$ctx);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
