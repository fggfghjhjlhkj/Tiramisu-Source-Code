package tir.p008am.p009ui;

import androidx.compose.p000ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p000ui.input.pointer.PointerInputScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.ThemeKt$ShockwaveHost$2$1", m82f = "Theme.kt", m83i = {}, m84l = {192}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class ThemeKt$ShockwaveHost$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnapshotStateList<Shock> $shocks;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ThemeKt$ShockwaveHost$2$1(SnapshotStateList<Shock> snapshotStateList, Continuation<? super ThemeKt$ShockwaveHost$2$1> continuation) {
        super(2, continuation);
        this.$shocks = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ThemeKt$ShockwaveHost$2$1 themeKt$ShockwaveHost$2$1 = new ThemeKt$ShockwaveHost$2$1(this.$shocks, continuation);
        themeKt$ShockwaveHost$2$1.L$0 = obj;
        return themeKt$ShockwaveHost$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ThemeKt$ShockwaveHost$2$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: tir.am.ui.ThemeKt$ShockwaveHost$2$1$1 */
    /* JADX INFO: compiled from: Theme.kt */
    @Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    @DebugMetadata(m81c = "tir.am.ui.ThemeKt$ShockwaveHost$2$1$1", m82f = "Theme.kt", m83i = {0}, m84l = {194}, m85m = "invokeSuspend", m86n = {"$this$awaitPointerEventScope"}, m87s = {"L$0"})
    static final class C23651 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SnapshotStateList<Shock> $shocks;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23651(SnapshotStateList<Shock> snapshotStateList, Continuation<? super C23651> continuation) {
            super(2, continuation);
            this.$shocks = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C23651 c23651 = new C23651(this.$shocks, continuation);
            c23651.L$0 = obj;
            return c23651;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((C23651) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x003a  */
        /* JADX WARN: Code duplicated, block: B:15:0x0054  */
        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:25:0x0063 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:12:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0039
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                switch(r1) {
                    case 0: goto L1d;
                    case 1: goto L11;
                    default: goto L9;
                }
            L9:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L11:
                java.lang.Object r1 = r13.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r1
                kotlin.ResultKt.throwOnFailure(r14)
                r2 = r0
                r3 = r1
                r0 = r13
                r1 = r14
                goto L40
            L1d:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r1 = r13.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.p000ui.input.pointer.AwaitPointerEventScope) r1
                r2 = r1
                r1 = r0
                r0 = r14
                r14 = r13
            L28:
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.p000ui.input.pointer.PointerEventPass.Initial
                r4 = r14
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r14.L$0 = r2
                r5 = 1
                r14.label = r5
                java.lang.Object r3 = r2.awaitPointerEvent(r3, r4)
                if (r3 != r1) goto L3a
                return r1
            L3a:
                r12 = r0
                r0 = r14
                r14 = r3
                r3 = r2
                r2 = r1
                r1 = r12
            L40:
                androidx.compose.ui.input.pointer.PointerEvent r14 = (androidx.compose.p000ui.input.pointer.PointerEvent) r14
                java.util.List r4 = r14.getChanges()
                r14 = r4
                java.lang.Iterable r14 = (java.lang.Iterable) r14
                r4 = 0
                java.util.Iterator r5 = r14.iterator()
            L4e:
                boolean r14 = r5.hasNext()
                if (r14 == 0) goto L63
                java.lang.Object r14 = r5.next()
                r6 = r14
                androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r6
                r7 = 0
                boolean r6 = androidx.compose.p000ui.input.pointer.PointerEventKt.changedToDownIgnoreConsumed(r6)
                if (r6 == 0) goto L4e
                goto L64
            L63:
                r14 = 0
            L64:
                androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.p000ui.input.pointer.PointerInputChange) r14
                if (r14 != 0) goto L69
                goto L7d
            L69:
                androidx.compose.runtime.snapshots.SnapshotStateList<tir.am.ui.Shock> r4 = r0.$shocks
                tir.am.ui.Shock r11 = new tir.am.ui.Shock
                long r6 = r14.getPosition()
                long r8 = java.lang.System.nanoTime()
                r10 = 0
                r5 = r11
                r5.<init>(r6, r8, r10)
                r4.add(r11)
            L7d:
                r14 = r0
                r0 = r1
                r1 = r2
                r2 = r3
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: tir.p008am.p009ui.ThemeKt$ShockwaveHost$2$1.C23651.invokeSuspend(java.lang.Object):java.lang.Object");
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
                if ($this$pointerInput.awaitPointerEventScope(new C23651(this.$shocks, null), this) == coroutine_suspended) {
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
