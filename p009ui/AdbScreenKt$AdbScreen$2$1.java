package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.root.AdbWifi;

/* JADX INFO: compiled from: AdbScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.AdbScreenKt$AdbScreen$2$1", m82f = "AdbScreen.kt", m83i = {}, m84l = {148}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class AdbScreenKt$AdbScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<List<AdbWifi.Endpoint>> $endpoints$delegate;
    final /* synthetic */ SnapshotStateList<String> $log;
    final /* synthetic */ MutableState<String> $note$delegate;
    final /* synthetic */ MutableState<Boolean> $paired$delegate;
    final /* synthetic */ MutableState<Boolean> $rooted$delegate;
    final /* synthetic */ MutableState<String> $serial$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbScreenKt$AdbScreen$2$1(MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, Context context, MutableState<List<AdbWifi.Endpoint>> mutableState5, SnapshotStateList<String> snapshotStateList, MutableState<Boolean> mutableState6, Continuation<? super AdbScreenKt$AdbScreen$2$1> continuation) {
        super(2, continuation);
        this.$serial$delegate = mutableState;
        this.$paired$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
        this.$note$delegate = mutableState4;
        this.$context = context;
        this.$endpoints$delegate = mutableState5;
        this.$log = snapshotStateList;
        this.$rooted$delegate = mutableState6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdbScreenKt$AdbScreen$2$1(this.$serial$delegate, this.$paired$delegate, this.$busy$delegate, this.$note$delegate, this.$context, this.$endpoints$delegate, this.$log, this.$rooted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdbScreenKt$AdbScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x002b -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x002d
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
            switch(r1) {
                case 0: goto L18;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L11:
            kotlin.ResultKt.throwOnFailure(r11)
            r1 = r0
            r0 = r11
            r11 = r10
            goto L2e
        L18:
            kotlin.ResultKt.throwOnFailure(r11)
            r1 = r0
            r0 = r11
            r11 = r10
        L1e:
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r11.label = r3
            r3 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r1) goto L2e
            return r1
        L2e:
            androidx.compose.runtime.MutableState<java.lang.String> r2 = r11.$serial$delegate
            java.lang.String r2 = tir.p008am.p009ui.AdbScreenKt.access$AdbScreen$lambda$8(r2)
            if (r2 != 0) goto L1e
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r11.$paired$delegate
            boolean r2 = tir.p008am.p009ui.AdbScreenKt.access$AdbScreen$lambda$5(r2)
            if (r2 == 0) goto L1e
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r11.$busy$delegate
            boolean r2 = tir.p008am.p009ui.AdbScreenKt.access$AdbScreen$lambda$17(r2)
            if (r2 != 0) goto L1e
            androidx.compose.runtime.MutableState<java.lang.Boolean> r3 = r11.$busy$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r4 = r11.$note$delegate
            android.content.Context r5 = r11.$context
            androidx.compose.runtime.MutableState<java.util.List<tir.am.root.AdbWifi$Endpoint>> r6 = r11.$endpoints$delegate
            androidx.compose.runtime.snapshots.SnapshotStateList<java.lang.String> r7 = r11.$log
            androidx.compose.runtime.MutableState<java.lang.String> r8 = r11.$serial$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r9 = r11.$rooted$delegate
            tir.p008am.p009ui.AdbScreenKt.access$AdbScreen$connectOnly(r3, r4, r5, r6, r7, r8, r9)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: tir.p008am.p009ui.AdbScreenKt$AdbScreen$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
