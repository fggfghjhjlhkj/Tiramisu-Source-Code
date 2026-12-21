package tir.p008am.p009ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, m72d2 = {"Ltir/am/ui/TiraTheme;", "", "<init>", "()V", "<set-?>", "", "id", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id$delegate", "Landroidx/compose/runtime/MutableState;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class TiraTheme {
    public static final int $stable = 0;
    public static final TiraTheme INSTANCE = new TiraTheme();

    /* JADX INFO: renamed from: id$delegate, reason: from kotlin metadata */
    private static final MutableState id = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("tiramisu", null, 2, null);

    private TiraTheme() {
    }

    public final String getId() {
        State $this$getValue$iv = id;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = id;
        $this$setValue$iv.setValue(str);
    }
}
