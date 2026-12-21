package tir.p008am;

import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: isu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.isu$onCreate$2$1$6$1$4$1$2$1", m82f = "isu.kt", m83i = {}, m84l = {263}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class isu$onCreate$2$1$6$1$4$1$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    isu$onCreate$2$1$6$1$4$1$2$1(Continuation<? super isu$onCreate$2$1$6$1$4$1$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        isu$onCreate$2$1$6$1$4$1$2$1 isu_oncreate_2_1_6_1_4_1_2_1 = new isu$onCreate$2$1$6$1$4$1$2$1(continuation);
        isu_oncreate_2_1_6_1_4_1_2_1.L$0 = obj;
        return isu_oncreate_2_1_6_1_4_1_2_1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((isu$onCreate$2$1$6$1$4$1$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: tir.am.isu$onCreate$2$1$6$1$4$1$2$1$1 */
    /* JADX INFO: compiled from: isu.kt */
    @Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    @DebugMetadata(m81c = "tir.am.isu$onCreate$2$1$6$1$4$1$2$1$1", m82f = "isu.kt", m83i = {0}, m84l = {265}, m85m = "invokeSuspend", m86n = {"$this$awaitPointerEventScope"}, m87s = {"L$0"})
    static final class C23121 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C23121(Continuation<? super C23121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C23121 c23121 = new C23121(continuation);
            c23121.L$0 = obj;
            return c23121;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((C23121) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x003a  */
        /* JADX WARN: Code duplicated, block: B:15:0x0053 A[LOOP:0: B:13:0x004d->B:15:0x0053, LOOP_END] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:12:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x003a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                switch(r1) {
                    case 0: goto L1d;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L11:
                java.lang.Object r1 = r9.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r10)
                r2 = r0
                r3 = r1
                r0 = r9
                r1 = r10
                goto L40
            L1d:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r1 = r9.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r1
                r2 = r1
                r1 = r0
                r0 = r10
                r10 = r9
            L28:
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                r4 = r10
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r10.L$0 = r2
                r5 = 1
                r10.label = r5
                java.lang.Object r3 = r2.awaitPointerEvent(r3, r4)
                if (r3 != r1) goto L3a
                return r1
            L3a:
                r8 = r0
                r0 = r10
                r10 = r3
                r3 = r2
                r2 = r1
                r1 = r8
            L40:
                androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.p000ui.input.pointer.PointerEvent) r10
                java.util.List r10 = r10.getChanges()
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                r4 = 0
                java.util.Iterator r5 = r10.iterator()
            L4d:
                boolean r10 = r5.hasNext()
                if (r10 == 0) goto L5f
                java.lang.Object r10 = r5.next()
                r6 = r10
                androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r6
                r7 = 0
                r6.consume()
                goto L4d
            L5f:
                r10 = r0
                r0 = r1
                r1 = r2
                r2 = r3
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: tir.p008am.isu$onCreate$2$1$6$1$4$1$2$1.C23121.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PointerInputScope $this$pointerInput = (PointerInputScope) this.L$0;
                this.label = 1;
                if ($this$pointerInput.awaitPointerEventScope(new C23121(null), this) == coroutine_suspended) {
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
}
