package tir.p008am.update;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.caverock.androidsvg.BuildConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.ByteStreamsKt;
import kotlin.p003io.CloseableKt;
import kotlin.p003io.TextStreamsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Updater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m71d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u000278B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005J&\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020&2\u0016\b\u0002\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020,0.J\u000e\u0010/\u001a\u00020,2\u0006\u0010%\u001a\u00020&J\u0017\u00100\u001a\u0004\u0018\u00010\u001d2\u0006\u00101\u001a\u00020\u0005H\u0000¢\u0006\u0002\b2J\u000e\u00103\u001a\u00020,2\u0006\u0010%\u001a\u00020&J\u0018\u00104\u001a\u00020,2\u0006\u0010%\u001a\u00020&2\u0006\u00105\u001a\u000206H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR/\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00069"}, m72d2 = {"Ltir/am/update/Updater;", "", "<init>", "()V", "RELEASES_URL", "", "<set-?>", "Ltir/am/update/Updater$State;", "state", "getState", "()Ltir/am/update/Updater$State;", "setState", "(Ltir/am/update/Updater$State;)V", "state$delegate", "Landroidx/compose/runtime/MutableState;", "", NotificationCompat.CATEGORY_PROGRESS, "getProgress", "()F", "setProgress", "(F)V", "progress$delegate", "Landroidx/compose/runtime/MutableFloatState;", "message", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message$delegate", "Ltir/am/update/Updater$Release;", BuildConfig.BUILD_TYPE, "getRelease", "()Ltir/am/update/Updater$Release;", "setRelease", "(Ltir/am/update/Updater$Release;)V", "release$delegate", "currentVersion", "context", "Landroid/content/Context;", "isNewer", "", "candidate", "current", "check", "", "onDone", "Lkotlin/Function1;", "maybeAutoCheck", "parseFirst", "body", "parseFirst$app_debug", "downloadAndInstall", "installApk", "apk", "Ljava/io/File;", "Release", "State", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class Updater {
    public static final int $stable = 0;
    public static final String RELEASES_URL = "https://api.github.com/repos/justbytee/tiramisu/releases";
    public static final Updater INSTANCE = new Updater();

    /* JADX INFO: renamed from: state$delegate, reason: from kotlin metadata */
    private static final MutableState state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(State.IDLE, null, 2, null);

    /* JADX INFO: renamed from: progress$delegate, reason: from kotlin metadata */
    private static final MutableFloatState progress = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    /* JADX INFO: renamed from: message$delegate, reason: from kotlin metadata */
    private static final MutableState message = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* JADX INFO: renamed from: release$delegate, reason: from kotlin metadata */
    private static final MutableState release = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    private Updater() {
    }

    /* JADX INFO: compiled from: Updater.kt */
    @Metadata(m71d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÇ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0016\u001a\u00020\u0017H×\u0001J\t\u0010\u0018\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m72d2 = {"Ltir/am/update/Updater$Release;", "", "version", "", "label", "apkUrl", "notes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getLabel", "getApkUrl", "getNotes", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public static final /* data */ class Release {
        public static final int $stable = 0;
        private final String apkUrl;
        private final String label;
        private final String notes;
        private final String version;

        public static /* synthetic */ Release copy$default(Release release, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = release.version;
            }
            if ((i & 2) != 0) {
                str2 = release.label;
            }
            if ((i & 4) != 0) {
                str3 = release.apkUrl;
            }
            if ((i & 8) != 0) {
                str4 = release.notes;
            }
            return release.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApkUrl() {
            return this.apkUrl;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNotes() {
            return this.notes;
        }

        public final Release copy(String version, String label, String apkUrl, String notes) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            Intrinsics.checkNotNullParameter(notes, "notes");
            return new Release(version, label, apkUrl, notes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Release)) {
                return false;
            }
            Release release = (Release) other;
            return Intrinsics.areEqual(this.version, release.version) && Intrinsics.areEqual(this.label, release.label) && Intrinsics.areEqual(this.apkUrl, release.apkUrl) && Intrinsics.areEqual(this.notes, release.notes);
        }

        public int hashCode() {
            return (((((this.version.hashCode() * 31) + this.label.hashCode()) * 31) + this.apkUrl.hashCode()) * 31) + this.notes.hashCode();
        }

        public String toString() {
            return "Release(version=" + this.version + ", label=" + this.label + ", apkUrl=" + this.apkUrl + ", notes=" + this.notes + ")";
        }

        public Release(String version, String label, String apkUrl, String notes) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            Intrinsics.checkNotNullParameter(notes, "notes");
            this.version = version;
            this.label = label;
            this.apkUrl = apkUrl;
            this.notes = notes;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final String getNotes() {
            return this.notes;
        }
    }

    /* JADX INFO: compiled from: Updater.kt */
    @Metadata(m71d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m72d2 = {"Ltir/am/update/Updater$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "CHECKING", "LATEST", "AVAILABLE", "DOWNLOADING", "INSTALLING", "ERROR", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
    public enum State {
        IDLE,
        CHECKING,
        LATEST,
        AVAILABLE,
        DOWNLOADING,
        INSTALLING,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public final State getState() {
        androidx.compose.runtime.State $this$getValue$iv = state;
        return (State) $this$getValue$iv.getValue();
    }

    public final void setState(State state2) {
        Intrinsics.checkNotNullParameter(state2, "<set-?>");
        MutableState $this$setValue$iv = state;
        $this$setValue$iv.setValue(state2);
    }

    public final float getProgress() {
        FloatState $this$getValue$iv = progress;
        return $this$getValue$iv.getFloatValue();
    }

    public final void setProgress(float f) {
        MutableFloatState $this$setValue$iv = progress;
        $this$setValue$iv.setFloatValue(f);
    }

    public final String getMessage() {
        androidx.compose.runtime.State $this$getValue$iv = message;
        return (String) $this$getValue$iv.getValue();
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        MutableState $this$setValue$iv = message;
        $this$setValue$iv.setValue(str);
    }

    public final Release getRelease() {
        androidx.compose.runtime.State $this$getValue$iv = release;
        return (Release) $this$getValue$iv.getValue();
    }

    public final void setRelease(Release release2) {
        MutableState $this$setValue$iv = release;
        $this$setValue$iv.setValue(release2);
    }

    public final String currentVersion(Context context) {
        Object objM6775constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            Updater updater = this;
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                str = "0";
            }
            objM6775constructorimpl = Result.m6775constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m6781isFailureimpl(objM6775constructorimpl) ? "0" : objM6775constructorimpl);
    }

    private static final List<Integer> isNewer$nums(String v) throws IOException {
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) v, new char[]{'.'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CharSequence it = (String) item$iv$iv;
            CharSequence $this$filterTo$iv$iv = it;
            Appendable destination$iv$iv2 = new StringBuilder();
            int index$iv$iv = 0;
            int length = $this$filterTo$iv$iv.length();
            while (index$iv$iv < length) {
                Iterable $this$map$iv2 = $this$map$iv;
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (Character.isDigit(element$iv$iv)) {
                    destination$iv$iv2.append(element$iv$iv);
                }
                index$iv$iv++;
                $this$map$iv = $this$map$iv2;
            }
            Iterable $this$map$iv3 = $this$map$iv;
            String string = ((StringBuilder) destination$iv$iv2).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Integer intOrNull = StringsKt.toIntOrNull(string);
            destination$iv$iv.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
            $this$map$iv = $this$map$iv3;
        }
        return (List) destination$iv$iv;
    }

    public final boolean isNewer(String candidate, String current) throws IOException {
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        Intrinsics.checkNotNullParameter(current, "current");
        List<Integer> listIsNewer$nums = isNewer$nums(candidate);
        List<Integer> listIsNewer$nums2 = isNewer$nums(current);
        int i = 0;
        int iMax = Math.max(listIsNewer$nums.size(), listIsNewer$nums2.size());
        while (i < iMax) {
            int x = (i >= 0 && i < listIsNewer$nums.size() ? listIsNewer$nums.get(i) : 0).intValue();
            int y = (i >= 0 && i < listIsNewer$nums2.size() ? listIsNewer$nums2.get(i) : 0).intValue();
            if (x != y) {
                return x > y;
            }
            i++;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void check$default(Updater updater, Context context, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: tir.am.update.Updater$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Updater.check$lambda$5((Updater.Release) obj2);
                }
            };
        }
        updater.check(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit check$lambda$5(Release it) {
        return Unit.INSTANCE;
    }

    public final void check(final Context context, final Function1<? super Release, Unit> onDone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        setState(State.CHECKING);
        setMessage("Checking GitHub releases");
        new Thread(new Runnable() { // from class: tir.am.update.Updater$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Updater.check$lambda$9(onDone, context);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void check$lambda$9(Function1 $onDone, Context $context) {
        Object result;
        String message2;
        Updater updater = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            URLConnection uRLConnectionOpenConnection = new URL(RELEASES_URL).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
            conn.setRequestProperty("Accept", "application/vnd.github+json");
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(15000);
            InputStream inputStream = conn.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader it = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(it, null);
                result = Result.m6775constructorimpl(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(it, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            result = Result.m6775constructorimpl(ResultKt.createFailure(th3));
        }
        String it2 = (String) (Result.m6781isFailureimpl(result) ? null : result);
        Release rel = it2 != null ? INSTANCE.parseFirst$app_debug(it2) : null;
        if (rel == null) {
            INSTANCE.setState(State.ERROR);
            Updater updater2 = INSTANCE;
            Throwable thM6778exceptionOrNullimpl = Result.m6778exceptionOrNullimpl(result);
            if (thM6778exceptionOrNullimpl == null || (message2 = thM6778exceptionOrNullimpl.getMessage()) == null) {
                message2 = "Could not reach GitHub";
            }
            updater2.setMessage(message2);
            $onDone.invoke(null);
            return;
        }
        INSTANCE.setRelease(rel);
        String current = INSTANCE.currentVersion($context);
        if (INSTANCE.isNewer(rel.getVersion(), current)) {
            INSTANCE.setState(State.AVAILABLE);
            INSTANCE.setMessage("Update available: " + rel.getLabel());
        } else {
            INSTANCE.setState(State.LATEST);
            INSTANCE.setMessage("You are on the latest release");
        }
        $onDone.invoke(rel);
    }

    public final void maybeAutoCheck(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Context appContext = context.getApplicationContext();
        Intrinsics.checkNotNull(appContext);
        check(appContext, new Function1() { // from class: tir.am.update.Updater$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Updater.maybeAutoCheck$lambda$11(appContext, (Updater.Release) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit maybeAutoCheck$lambda$11(final Context $appContext, final Release rel) {
        if (rel != null && INSTANCE.getState() == State.AVAILABLE) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: tir.am.update.Updater$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    Updater.maybeAutoCheck$lambda$11$lambda$10($appContext, rel);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void maybeAutoCheck$lambda$11$lambda$10(Context $appContext, Release $rel) {
        Toast.makeText($appContext, "Tiramisu " + $rel.getLabel() + " is out - see Settings > Updates", 1).show();
    }

    public final Release parseFirst$app_debug(String body) throws JSONException {
        Intrinsics.checkNotNullParameter(body, "body");
        JSONArray arr = new JSONArray(body);
        if (arr.length() == 0) {
            return null;
        }
        JSONObject rel = arr.getJSONObject(0);
        String strOptString = rel.optString(HintConstants.AUTOFILL_HINT_NAME);
        if (StringsKt.isBlank(strOptString)) {
            strOptString = rel.optString("tag_name");
        }
        String label = strOptString;
        Intrinsics.checkNotNull(label);
        String strReplace = new Regex("[^0-9.]").replace(label, "");
        if (StringsKt.isBlank(strReplace)) {
            strReplace = "0";
        }
        String version = strReplace;
        String apkUrl = "";
        JSONArray assets = rel.optJSONArray("assets");
        if (assets == null) {
            assets = new JSONArray();
        }
        int length = assets.length();
        for (int i = 0; i < length; i++) {
            JSONObject a = assets.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(a, "getJSONObject(...)");
            String name = a.optString(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNull(name);
            if (StringsKt.endsWith$default(name, ".apk", false, 2, (Object) null)) {
                apkUrl = a.optString("browser_download_url");
                break;
            }
        }
        if (StringsKt.isBlank(apkUrl)) {
            return null;
        }
        String strOptString2 = rel.optString("body");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        return new Release(version, label, apkUrl, strOptString2);
    }

    public final void downloadAndInstall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Release rel = getRelease();
        if (rel == null) {
            return;
        }
        final Context appContext = context.getApplicationContext();
        setState(State.DOWNLOADING);
        setProgress(0.0f);
        setMessage("Downloading " + rel.getLabel());
        new Thread(new Runnable() { // from class: tir.am.update.Updater$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Updater.downloadAndInstall$lambda$16(appContext, rel);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    public static final void downloadAndInstall$lambda$16(Context $appContext, Release $rel) {
        String message2;
        Throwable th;
        Throwable th2;
        Throwable th3;
        try {
            try {
                File apk = new File($appContext.getCacheDir(), "tiramisu-update.apk");
                URLConnection uRLConnectionOpenConnection = new URL($rel.getApkUrl()).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                conn.setConnectTimeout(10000);
                conn.setReadTimeout(30000);
                conn.setInstanceFollowRedirects(true);
                long total = conn.getContentLengthLong();
                InputStream inputStream = conn.getInputStream();
                try {
                    InputStream input = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(apk);
                    try {
                        FileOutputStream output = fileOutputStream;
                        byte[] buf = new byte[65536];
                        long read = 0;
                        while (true) {
                            int n = input.read(buf);
                            if (n < 0) {
                                Unit unit = Unit.INSTANCE;
                                try {
                                    CloseableKt.closeFinally(fileOutputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(inputStream, null);
                                    INSTANCE.setState(State.INSTALLING);
                                    INSTANCE.setMessage("Installing " + $rel.getLabel());
                                    Updater updater = INSTANCE;
                                    Intrinsics.checkNotNull($appContext);
                                    updater.installApk($appContext, apk);
                                    return;
                                } catch (Throwable th4) {
                                    th3 = th4;
                                    th = th3;
                                    try {
                                        throw th;
                                    } catch (Throwable th5) {
                                        CloseableKt.closeFinally(inputStream, th);
                                        throw th5;
                                    }
                                }
                            }
                            output.write(buf, 0, n);
                            read += (long) n;
                            if (total > 0) {
                                try {
                                    INSTANCE.setProgress(RangesKt.coerceIn(read / total, 0.0f, 1.0f));
                                } catch (Throwable th6) {
                                    th2 = th6;
                                }
                            }
                            output = output;
                            conn = conn;
                            th2 = th6;
                            try {
                                throw th2;
                            } catch (Throwable th7) {
                                try {
                                    CloseableKt.closeFinally(fileOutputStream, th2);
                                    throw th7;
                                } catch (Throwable th8) {
                                    th3 = th8;
                                    th = th3;
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th9) {
                        th2 = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Exception e) {
                e = e;
                INSTANCE.setState(State.ERROR);
                Updater updater2 = INSTANCE;
                message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "Download failed";
                }
                updater2.setMessage(message2);
            }
        } catch (Exception e2) {
            e = e2;
            INSTANCE.setState(State.ERROR);
            Updater updater3 = INSTANCE;
            message2 = e.getMessage();
            if (message2 == null) {
                message2 = "Download failed";
            }
            updater3.setMessage(message2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    private final void installApk(Context context, File apk) throws IOException {
        String message2;
        Throwable th;
        Throwable th2;
        PackageManager pm = context.getPackageManager();
        PackageInstaller installer = pm.getPackageInstaller();
        Intrinsics.checkNotNullExpressionValue(installer, "getPackageInstaller(...)");
        PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(1);
        int sessionId = installer.createSession(params);
        PackageInstaller.Session session = installer.openSession(sessionId);
        Intrinsics.checkNotNullExpressionValue(session, "openSession(...)");
        try {
            try {
                OutputStream outputStreamOpenWrite = session.openWrite("tiramisu", 0L, apk.length());
                try {
                    OutputStream out = outputStreamOpenWrite;
                    try {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(apk);
                            try {
                                FileInputStream it = fileInputStream;
                                FileInputStream fileInputStream2 = it;
                                Intrinsics.checkNotNull(out);
                                try {
                                    ByteStreamsKt.copyTo$default(fileInputStream2, out, 0, 2, null);
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    session.fsync(out);
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(outputStreamOpenWrite, null);
                                    Intent intent = new Intent(context, (Class<?>) UpdateReceiver.class).setAction("tir.am.UPDATE_STATUS");
                                    Intrinsics.checkNotNullExpressionValue(intent, "setAction(...)");
                                    PendingIntent pending = PendingIntent.getBroadcast(context, sessionId, intent, 167772160);
                                    session.commit(pending.getIntentSender());
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(fileInputStream, th2);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th7) {
                                CloseableKt.closeFinally(outputStreamOpenWrite, th);
                                throw th7;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (Exception e) {
                e = e;
                session.abandon();
                setState(State.ERROR);
                message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "Install failed";
                }
                setMessage(message2);
            }
        } catch (Exception e2) {
            e = e2;
            session.abandon();
            setState(State.ERROR);
            message2 = e.getMessage();
            if (message2 == null) {
                message2 = "Install failed";
            }
            setMessage(message2);
        }
    }
}
