package tir.p008am.p009ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.root.AdbWifi;

/* JADX INFO: compiled from: AdbScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m72d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
@DebugMetadata(m81c = "tir.am.ui.AdbScreenKt$AdbScreen$1$1", m82f = "AdbScreen.kt", m83i = {}, m84l = {}, m85m = "invokeSuspend", m86n = {}, m87s = {})
final class AdbScreenKt$AdbScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdbWifi.Discovery $discovery;
    final /* synthetic */ MutableState<List<AdbWifi.Endpoint>> $endpoints$delegate;
    final /* synthetic */ MutableState<Boolean> $rooted$delegate;
    final /* synthetic */ MutableState<String> $serial$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdbScreenKt$AdbScreen$1$1(AdbWifi.Discovery discovery, MutableState<List<AdbWifi.Endpoint>> mutableState, Context context, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super AdbScreenKt$AdbScreen$1$1> continuation) {
        super(2, continuation);
        this.$discovery = discovery;
        this.$endpoints$delegate = mutableState;
        this.$context = context;
        this.$serial$delegate = mutableState2;
        this.$rooted$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdbScreenKt$AdbScreen$1$1(this.$discovery, this.$endpoints$delegate, this.$context, this.$serial$delegate, this.$rooted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdbScreenKt$AdbScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                AdbWifi.Discovery discovery = this.$discovery;
                final MutableState<List<AdbWifi.Endpoint>> mutableState = this.$endpoints$delegate;
                discovery.addListener(new Function1() { // from class: tir.am.ui.AdbScreenKt$AdbScreen$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AdbScreenKt$AdbScreen$1$1.invokeSuspend$lambda$0(mutableState, (AdbWifi.Discovery.Update) obj2);
                    }
                });
                this.$discovery.start();
                AdbScreenKt.AdbScreen$refreshSerial(this.$context, this.$serial$delegate, this.$rooted$delegate);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MutableState $endpoints$delegate, AdbWifi.Discovery.Update upd) {
        $endpoints$delegate.setValue(upd.getEndpoints());
        return Unit.INSTANCE;
    }
}
