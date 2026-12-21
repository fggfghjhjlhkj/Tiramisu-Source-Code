package tir.p008am.p009ui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m72d2 = {"Ltir/am/ui/Shock;", "", "center", "Landroidx/compose/ui/geometry/Offset;", "startNanos", "", "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCenter-F1C5BW0", "()J", "J", "getStartNanos", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
final class Shock {
    private final long center;
    private final long startNanos;

    public /* synthetic */ Shock(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2);
    }

    private Shock(long center, long startNanos) {
        this.center = center;
        this.startNanos = startNanos;
    }

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name and from getter */
    public final long getCenter() {
        return this.center;
    }

    public final long getStartNanos() {
        return this.startNanos;
    }
}
