package tir.p008am.root;

import android.os.Build;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Runner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m71d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0013"}, m72d2 = {"Ltir/am/root/Headset;", "", "codename", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCodename", "()Ljava/lang/String;", "getLabel", "QUEST3", "QUEST3S", "QUEST2", "QUESTPRO", "q2Engine", "", "getQ2Engine", "()Z", "Companion", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public enum Headset {
    QUEST3("eureka", "Quest 3"),
    QUEST3S("panther", "Quest 3S"),
    QUEST2("hollywood", "Quest 2"),
    QUESTPRO("seacliff", "Quest Pro");

    private final String codename;
    private final String label;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    Headset(String codename, String label) {
        this.codename = codename;
        this.label = label;
    }

    public final String getCodename() {
        return this.codename;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getQ2Engine() {
        return this == QUEST2 || this == QUESTPRO;
    }

    /* JADX INFO: compiled from: Runner.kt */
    @Metadata(m71d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, m72d2 = {"Ltir/am/root/Headset$Companion;", "", "<init>", "()V", "detect", "Ltir/am/root/Headset;", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Headset detect() {
            Object element$iv;
            Iterable $this$firstOrNull$iv = Headset.getEntries();
            Iterator<Headset> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                Headset it2 = (Headset) element$iv;
                if (Intrinsics.areEqual(it2.getCodename(), Build.DEVICE)) {
                    return (Headset) element$iv;
                }
            }
            element$iv = null;
            return (Headset) element$iv;
        }
    }

    public static EnumEntries<Headset> getEntries() {
        return $ENTRIES;
    }
}
