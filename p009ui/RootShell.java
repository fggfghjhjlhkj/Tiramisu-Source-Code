package tir.p008am.p009ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import tir.p008am.Tweaks;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\bJ\u0006\u0010\"\u001a\u00020\u001cR#\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, m72d2 = {"Ltir/am/ui/RootShell;", "", "<init>", "()V", "lines", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Pair;", "", "", "getLines", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "history", "getHistory", "<set-?>", "", "alive", "getAlive", "()Z", "setAlive", "(Z)V", "alive$delegate", "Landroidx/compose/runtime/MutableState;", "busy", "getBusy", "setBusy", "busy$delegate", "runId", "emit", "", "kind", "text", "start", "send", "cmd", "ctrlC", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
final class RootShell {
    private static volatile int runId;
    public static final RootShell INSTANCE = new RootShell();
    private static final SnapshotStateList<Pair<Integer, String>> lines = SnapshotStateKt.mutableStateListOf();
    private static final SnapshotStateList<String> history = SnapshotStateKt.mutableStateListOf();

    /* JADX INFO: renamed from: alive$delegate, reason: from kotlin metadata */
    private static final MutableState alive = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: busy$delegate, reason: from kotlin metadata */
    private static final MutableState busy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private RootShell() {
    }

    public final SnapshotStateList<Pair<Integer, String>> getLines() {
        return lines;
    }

    public final SnapshotStateList<String> getHistory() {
        return history;
    }

    public final boolean getAlive() {
        State $this$getValue$iv = alive;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setAlive(boolean z) {
        MutableState $this$setValue$iv = alive;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean getBusy() {
        State $this$getValue$iv = busy;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setBusy(boolean z) {
        MutableState $this$setValue$iv = busy;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final void emit(int kind, String text) throws Throwable {
        Intrinsics.checkNotNullParameter(text, "text");
        lines.add(TuplesKt.m79to(Integer.valueOf(kind), text));
        if (lines.size() > 1200) {
            lines.removeRange(0, 400);
        }
    }

    public final void start() throws Throwable {
        emit(1, "tiramisu root console - commands run as uid 0 over adb");
        emit(1, "");
        new Thread(new Runnable() { // from class: tir.am.ui.RootShell$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                RootShell.start$lambda$1();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1() throws Throwable {
        Pair<Boolean, String> pairRunAsRootChecked = Tweaks.INSTANCE.runAsRootChecked("id");
        boolean ok = pairRunAsRootChecked.component1().booleanValue();
        String out = pairRunAsRootChecked.component2();
        INSTANCE.setAlive(ok);
        if (ok) {
            Iterable $this$forEach$iv = StringsKt.lines(StringsKt.trim((CharSequence) out).toString());
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                if (!StringsKt.isBlank(it)) {
                    INSTANCE.emit(1, it);
                }
            }
            INSTANCE.emit(1, "root live - type a command");
            return;
        }
        INSTANCE.emit(2, "root not reachable - run the exploit first");
    }

    public final void send(final String cmd) throws Throwable {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        emit(0, cmd);
        if (history.isEmpty() || !Intrinsics.areEqual(CollectionsKt.last((List) history), cmd)) {
            history.add(cmd);
        }
        if (getBusy()) {
            emit(2, "still running the last command - Ctrl-C to cancel");
            return;
        }
        if (!getAlive()) {
            emit(2, "root not reachable");
            return;
        }
        setBusy(true);
        runId++;
        final int id = runId;
        new Thread(new Runnable() { // from class: tir.am.ui.RootShell$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                RootShell.send$lambda$2(cmd, id);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void send$lambda$2(String $cmd, int $id) throws Throwable {
        Pair<Boolean, String> pairM79to;
        long t0 = System.currentTimeMillis();
        try {
            pairM79to = Tweaks.INSTANCE.runAsRootChecked($cmd);
        } catch (Throwable e) {
            String message = e.getMessage();
            if (message == null) {
                message = "command failed";
            }
            pairM79to = TuplesKt.m79to(false, message);
        }
        boolean ok = pairM79to.component1().booleanValue();
        String out = pairM79to.component2();
        if ($id != runId) {
            return;
        }
        for (String line : StringsKt.lines(out)) {
            if (!StringsKt.isBlank(line)) {
                INSTANCE.emit(1, line);
            }
        }
        INSTANCE.emit(2, ok ? "exit 0 (" + ((System.currentTimeMillis() - t0) / ((long) 1000)) + "s)" : "exit 1");
        INSTANCE.setBusy(false);
    }

    public final void ctrlC() throws Throwable {
        runId++;
        setBusy(false);
        emit(2, "^C");
    }
}
