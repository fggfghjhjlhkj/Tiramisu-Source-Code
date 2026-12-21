package tir.p008am;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tweaks.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m71d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, m72d2 = {"Ltir/am/RootState;", "", "<init>", "()V", "<set-?>", "", "rooted", "getRooted", "()Z", "setRooted", "(Z)V", "rooted$delegate", "Landroidx/compose/runtime/MutableState;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class RootState {
    public static final int $stable = 0;
    public static final RootState INSTANCE = new RootState();

    /* JADX INFO: renamed from: rooted$delegate, reason: from kotlin metadata */
    private static final MutableState rooted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private RootState() {
    }

    public final boolean getRooted() {
        State $this$getValue$iv = rooted;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setRooted(boolean z) {
        MutableState $this$setValue$iv = rooted;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }
}
