package tir.p008am.p009ui;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.ThemeKt$ShockwaveHost$1$1", m82f = "Theme.kt", m83i = {}, m84l = {179}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class ThemeKt$ShockwaveHost$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLongState $frameTick$delegate;
    final /* synthetic */ SnapshotStateList<Shock> $shocks;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ThemeKt$ShockwaveHost$1$1(SnapshotStateList<Shock> snapshotStateList, MutableLongState mutableLongState, Continuation<? super ThemeKt$ShockwaveHost$1$1> continuation) {
        super(2, continuation);
        this.$shocks = snapshotStateList;
        this.$frameTick$delegate = mutableLongState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThemeKt$ShockwaveHost$1$1(this.$shocks, this.$frameTick$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThemeKt$ShockwaveHost$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002d -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:7:0x0018
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            switch(r1) {
                case 0: goto L18;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r0
            r0 = r6
            r6 = r5
            goto L30
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            r1 = r0
            r0 = r6
            r6 = r5
        L1e:
            tir.am.ui.ThemeKt$ShockwaveHost$1$1$$ExternalSyntheticLambda0 r2 = new tir.am.ui.ThemeKt$ShockwaveHost$1$1$$ExternalSyntheticLambda0
            r2.<init>()
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4 = 1
            r6.label = r4
            java.lang.Object r2 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r2, r3)
            if (r2 != r1) goto L30
            return r1
        L30:
            androidx.compose.runtime.snapshots.SnapshotStateList<tir.am.ui.Shock> r2 = r6.$shocks
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L1e
            androidx.compose.runtime.MutableLongState r2 = r6.$frameTick$delegate
            long r3 = java.lang.System.nanoTime()
            tir.p008am.p009ui.ThemeKt.access$ShockwaveHost$lambda$4(r2, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList<tir.am.ui.Shock> r2 = r6.$shocks
            java.util.List r2 = (java.util.List) r2
            tir.am.ui.ThemeKt$ShockwaveHost$1$1$$ExternalSyntheticLambda1 r3 = new tir.am.ui.ThemeKt$ShockwaveHost$1$1$$ExternalSyntheticLambda1
            r3.<init>()
            kotlin.collections.CollectionsKt.removeAll(r2, r3)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: tir.p008am.p009ui.ThemeKt$ShockwaveHost$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1(Shock it) {
        return System.nanoTime() - it.getStartNanos() > 450000000;
    }
}
