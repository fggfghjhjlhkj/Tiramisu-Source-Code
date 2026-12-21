package tir.p008am.p009ui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import tir.p008am.Tweaks;

/* JADX INFO: compiled from: RootScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.RootScreenKt$FridaTile$2$1$1$1$1", m82f = "RootScreen.kt", m83i = {}, m84l = {478, 481, 484}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class RootScreenKt$FridaTile$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ MutableState<Boolean> $on$delegate;
    final /* synthetic */ String $startCmd;
    final /* synthetic */ String $stopCmd;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RootScreenKt$FridaTile$2$1$1$1$1(boolean z, String str, String str2, MutableState<Boolean> mutableState, Continuation<? super RootScreenKt$FridaTile$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$enable = z;
        this.$startCmd = str;
        this.$stopCmd = str2;
        this.$on$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RootScreenKt$FridaTile$2$1$1$1$1(this.$enable, this.$startCmd, this.$stopCmd, this.$on$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RootScreenKt$FridaTile$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: tir.am.ui.RootScreenKt$FridaTile$2$1$1$1$1$1 */
    /* JADX INFO: compiled from: RootScreen.kt */
    @Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    @DebugMetadata(m81c = "tir.am.ui.RootScreenKt$FridaTile$2$1$1$1$1$1", m82f = "RootScreen.kt", m83i = {}, m84l = {}, m85m = "invokeSuspend", m86n = {}, m87s = {})
    static final class C23251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ String $startCmd;
        final /* synthetic */ String $stopCmd;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23251(boolean z, String str, String str2, Continuation<? super C23251> continuation) {
            super(2, continuation);
            this.$enable = z;
            this.$startCmd = str;
            this.$stopCmd = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C23251(this.$enable, this.$startCmd, this.$stopCmd, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C23251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(Tweaks.INSTANCE.runAsRoot(this.$enable ? this.$startCmd : this.$stopCmd));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new C23251(this.$enable, this.$startCmd, this.$stopCmd, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (DelayKt.delay(1200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RootScreenKt$FridaTile$2$1$1$1$1$live$1(null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                boolean live = Intrinsics.areEqual(StringsKt.trim((CharSequence) ((String) $result)).toString(), DebugKt.DEBUG_PROPERTY_VALUE_ON);
                RootScreenKt.FridaTile$lambda$28(this.$on$delegate, live);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (DelayKt.delay(1200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RootScreenKt$FridaTile$2$1$1$1$1$live$1(null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                boolean live2 = Intrinsics.areEqual(StringsKt.trim((CharSequence) ((String) $result)).toString(), DebugKt.DEBUG_PROPERTY_VALUE_ON);
                RootScreenKt.FridaTile$lambda$28(this.$on$delegate, live2);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.label = 3;
                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RootScreenKt$FridaTile$2$1$1$1$1$live$1(null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                boolean live3 = Intrinsics.areEqual(StringsKt.trim((CharSequence) ((String) $result)).toString(), DebugKt.DEBUG_PROPERTY_VALUE_ON);
                RootScreenKt.FridaTile$lambda$28(this.$on$delegate, live3);
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                boolean live4 = Intrinsics.areEqual(StringsKt.trim((CharSequence) ((String) $result)).toString(), DebugKt.DEBUG_PROPERTY_VALUE_ON);
                RootScreenKt.FridaTile$lambda$28(this.$on$delegate, live4);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
