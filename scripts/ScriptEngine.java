package tir.p008am.scripts;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import tir.p008am.Tweaks;
import tir.p008am.p009ui.LogLine;
import tir.p008am.root.AdbBin;

/* JADX INFO: compiled from: ScriptEngine.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m71d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\tJ\u0018\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0002J\u0018\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001bH\u0002J\u0010\u0010+\u001a\u00020\f2\u0006\u0010)\u001a\u00020\tH\u0002J$\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001aH\u0002J\b\u00100\u001a\u00020#H\u0002J4\u00101\u001a\u00020#2\u0006\u0010-\u001a\u00020.2\u0006\u0010*\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u00102\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001aH\u0002J\u0010\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00100\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001d0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, m72d2 = {"Ltir/am/scripts/ScriptEngine;", "", "<init>", "()V", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "worker", "Ljava/lang/Thread;", "appContext", "Landroid/content/Context;", "running", "Landroidx/compose/runtime/MutableState;", "", "getRunning", "()Landroidx/compose/runtime/MutableState;", "liveCount", "", "getLiveCount", "events", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Ltir/am/ui/LogLine;", "getEvents", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "stamp", "Ljava/text/SimpleDateFormat;", "live", "Ljava/util/concurrent/ConcurrentHashMap;", "", "failedFor", "", "staged", "INJECTOR_REMOTE", "SKIP_PACKAGES", "", "start", "", "context", "log", "tag", "message", "injectableTarget", "ctx", "pkg", "stageInjector", "killSessions", "entry", "Ltir/am/scripts/ScriptEntry;", "sessions", "tick", "inject", "pid", "disarmAll", "reason", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class ScriptEngine {
    private static final String INJECTOR_REMOTE = "/data/local/tmp/.tiramisu/frida-inject";
    private static volatile Context appContext;
    private static volatile boolean staged;
    private static volatile Thread worker;
    public static final ScriptEngine INSTANCE = new ScriptEngine();
    private static final AtomicBoolean started = new AtomicBoolean(false);
    private static final MutableState<Boolean> running = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private static final MutableState<Integer> liveCount = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
    private static final SnapshotStateList<LogLine> events = SnapshotStateKt.mutableStateListOf();
    private static final SimpleDateFormat stamp = new SimpleDateFormat("HH:mm:ss", Locale.US);
    private static final ConcurrentHashMap<String, ConcurrentHashMap<String, Integer>> live = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Set<Integer>> failedFor = new ConcurrentHashMap<>();
    private static final Set<String> SKIP_PACKAGES = SetsKt.setOf((Object[]) new String[]{"com.android.systemui", "com.oculus.systemux", "com.oculus.vrshell", "com.oculus.home", "com.oculus.pixelcast", "com.android.settings"});
    public static final int $stable = 8;

    private ScriptEngine() {
    }

    public final MutableState<Boolean> getRunning() {
        return running;
    }

    public final MutableState<Integer> getLiveCount() {
        return liveCount;
    }

    public final SnapshotStateList<LogLine> getEvents() {
        return events;
    }

    public final void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        if (started.compareAndSet(false, true)) {
            worker = new Thread(new Runnable() { // from class: tir.am.scripts.ScriptEngine$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ScriptEngine.start$lambda$0();
                }
            }, "script-engine");
            Thread thread = worker;
            if (thread != null) {
                thread.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0() {
        running.setValue(true);
        INSTANCE.log("INFO", "script injector started");
        while (started.get()) {
            try {
                INSTANCE.tick();
            } catch (Exception e) {
                ScriptEngine scriptEngine = INSTANCE;
                String message = e.getMessage();
                if (message == null) {
                    message = "crashed";
                }
                scriptEngine.log("ERR", "injector: " + message);
            }
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException e2) {
            }
        }
        running.setValue(false);
        INSTANCE.log("WARN", "script injector stopped");
    }

    private final void log(String tag, String message) {
        synchronized (events) {
            SnapshotStateList<LogLine> snapshotStateList = events;
            String str = stamp.format(new Date());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            snapshotStateList.add(new LogLine(str, tag, message));
            while (events.size() > 150) {
                events.remove(0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final boolean injectableTarget(Context ctx, String pkg) {
        Object objM6775constructorimpl;
        boolean z;
        if (Intrinsics.areEqual(pkg, ctx.getPackageName()) || SKIP_PACKAGES.contains(pkg)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ScriptEngine scriptEngine = this;
            ApplicationInfo ai = ctx.getPackageManager().getApplicationInfo(pkg, 0);
            Intrinsics.checkNotNullExpressionValue(ai, "getApplicationInfo(...)");
            if (ai.category != 0) {
                String str = ai.sourceDir;
                if (str == null) {
                    str = "";
                }
                z = StringsKt.startsWith$default(str, "/data/app", false, 2, (Object) null);
            }
            objM6775constructorimpl = Result.m6775constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = false;
        }
        return ((Boolean) objM6775constructorimpl).booleanValue();
    }

    private final boolean stageInjector(Context ctx) {
        Object objM6775constructorimpl;
        File lib = new File(ctx.getApplicationInfo().nativeLibraryDir, "libfrida-inject.so");
        if (!lib.isFile()) {
            log("ERR", "frida-inject missing from the install - reinstall the app");
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ScriptEngine scriptEngine = this;
            objM6775constructorimpl = Result.m6775constructorimpl(AdbBin.INSTANCE.firstSerial(AdbBin.INSTANCE.devices(ctx).getOut()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        String serial = (String) objM6775constructorimpl;
        if (serial != null) {
            AdbBin.shell$default(AdbBin.INSTANCE, ctx, serial, "mkdir -p /data/local/tmp/.tiramisu", 0, 8, null);
            AdbBin adbBin = AdbBin.INSTANCE;
            String absolutePath = lib.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            AdbBin.Res r = adbBin.push(ctx, serial, absolutePath, INJECTOR_REMOTE);
            if (r.getCode() == 0) {
                AdbBin.shell$default(AdbBin.INSTANCE, ctx, serial, "chmod 755 /data/local/tmp/.tiramisu/frida-inject", 0, 8, null);
                log("EXEC", "frida-inject staged");
                return true;
            }
        }
        boolean ok = Tweaks.INSTANCE.runAsRoot("mkdir -p /data/local/tmp/.tiramisu && cp '" + lib.getAbsolutePath() + "' /data/local/tmp/.tiramisu/frida-inject && chmod 755 /data/local/tmp/.tiramisu/frida-inject");
        if (ok) {
            log("EXEC", "frida-inject staged over su");
        }
        return ok;
    }

    private final void killSessions(ScriptEntry entry, ConcurrentHashMap<String, Integer> sessions) {
        Iterator<Map.Entry<String, Integer>> it = sessions.entrySet().iterator();
        while (it.hasNext()) {
            String pkg = it.next().getKey();
            Tweaks.INSTANCE.runAsRoot("pkill -f '" + entry.getFileName() + "' 2>/dev/null");
            log("WARN", "stopped " + entry.getName() + " (" + pkg + ")");
        }
    }

    /* JADX WARN: Code duplicated, block: B:215:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a4  */
    private final void tick() {
        Integer num;
        boolean z;
        Set<Integer> set;
        ConcurrentHashMap<String, Integer> concurrentHashMapPutIfAbsent;
        LinkedHashSet pkgs;
        List<String> groupValues;
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        List<ScriptEntry> listEffective = Scripts.INSTANCE.effective();
        if (listEffective.isEmpty()) {
            disarmAll("everything is toggled off");
            return;
        }
        if (!staged) {
            staged = stageInjector(ctx);
        }
        if (staged) {
            LinkedHashSet pkgs2 = new LinkedHashSet();
            for (ScriptEntry e : listEffective) {
                if (!e.getTargetAll()) {
                    pkgs2.add(e.getTarget());
                }
            }
            for (ConcurrentHashMap<String, Integer> concurrentHashMap : live.values()) {
                Intrinsics.checkNotNullExpressionValue(concurrentHashMap, "next(...)");
                pkgs2.addAll(concurrentHashMap.keySet());
            }
            StringBuilder $this$tick_u24lambda_u244 = new StringBuilder();
            $this$tick_u24lambda_u244.append("echo ==PIDS==; ");
            Iterator it = pkgs2.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String p = (String) next;
                $this$tick_u24lambda_u244.append("echo \"" + p + " $(pidof " + p + ")\"; ");
            }
            $this$tick_u24lambda_u244.append("echo ==FG==; ");
            $this$tick_u24lambda_u244.append("dumpsys activity activities 2>/dev/null | grep -E 'topResumedActivity|mResumedActivity' | head -2");
            String probe = $this$tick_u24lambda_u244.toString();
            Intrinsics.checkNotNullExpressionValue(probe, "toString(...)");
            String out = Tweaks.INSTANCE.runAsRootOutput(probe);
            if (StringsKt.isBlank(out)) {
                return;
            }
            HashMap pidOf = new HashMap();
            String fgPkg = null;
            String section = "";
            Iterator<String> it2 = StringsKt.lines(out).iterator();
            while (true) {
                String str = null;
                if (!it2.hasNext()) {
                    break;
                }
                String raw = it2.next();
                String line = StringsKt.trim((CharSequence) raw).toString();
                if (StringsKt.startsWith$default(line, "==PIDS==", false, 2, (Object) null)) {
                    section = "PIDS";
                } else if (StringsKt.startsWith$default(line, "==FG==", false, 2, (Object) null)) {
                    section = "FG";
                } else if (Intrinsics.areEqual(section, "PIDS")) {
                    if (line.length() > 0) {
                        int sp = StringsKt.indexOf$default((CharSequence) line, ' ', 0, false, 6, (Object) null);
                        if (sp > 0) {
                            String pkg = StringsKt.take(line, sp);
                            pkgs = pkgs2;
                            Iterable $this$mapNotNull$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) StringsKt.drop(line, sp + 1)).toString(), 0);
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                                String it3 = (String) element$iv$iv$iv;
                                Integer intOrNull = StringsKt.toIntOrNull(it3);
                                if (intOrNull != null) {
                                    destination$iv$iv.add(intOrNull);
                                }
                                $this$mapNotNull$iv = $this$mapNotNull$iv;
                            }
                            pidOf.put(pkg, (List) destination$iv$iv);
                        } else {
                            pkgs = pkgs2;
                        }
                    } else {
                        pkgs = pkgs2;
                        if (Intrinsics.areEqual(section, "FG")) {
                        }
                    }
                    pkgs2 = pkgs;
                } else {
                    pkgs = pkgs2;
                    if (Intrinsics.areEqual(section, "FG") || fgPkg != null) {
                        pkgs2 = pkgs;
                    } else {
                        MatchResult matchResultFind$default = Regex.find$default(new Regex("u(?:\\d+|r)\\s+([A-Za-z0-9._]+)/"), line, 0, 2, null);
                        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                            str = groupValues.get(1);
                        }
                        fgPkg = str;
                        pkgs2 = pkgs;
                    }
                }
            }
            Iterator<ScriptEntry> it4 = listEffective.iterator();
            while (it4.hasNext()) {
                ScriptEntry entry = it4.next();
                ConcurrentMap $this$getOrPut$iv = live;
                String id = entry.getId();
                ConcurrentHashMap<String, Integer> $this$getOrPut$iv2 = $this$getOrPut$iv.get(id);
                if ($this$getOrPut$iv2 == null && (concurrentHashMapPutIfAbsent = $this$getOrPut$iv.putIfAbsent(id, ($this$getOrPut$iv2 = new ConcurrentHashMap<>()))) != null) {
                    $this$getOrPut$iv2 = concurrentHashMapPutIfAbsent;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = $this$getOrPut$iv2;
                List alivePids = (List) pidOf.get(entry.getTarget());
                if (entry.getTargetAll()) {
                    Intrinsics.checkNotNull(concurrentHashMap2);
                    for (Pair pair : MapsKt.toList(concurrentHashMap2)) {
                        String pkg2 = (String) pair.component1();
                        int pid = ((Number) pair.component2()).intValue();
                        List list = (List) pidOf.get(pkg2);
                        if (list != null) {
                            it4 = it4;
                            z = list.contains(Integer.valueOf(pid));
                            if (!z) {
                                concurrentHashMap2.remove(pkg2);
                                set = failedFor.get(entry.getId());
                                if (set != null) {
                                    set.remove(Integer.valueOf(pid));
                                }
                            }
                        } else {
                            it4 = it4;
                        }
                        if (!z) {
                            concurrentHashMap2.remove(pkg2);
                            set = failedFor.get(entry.getId());
                            if (set != null) {
                                set.remove(Integer.valueOf(pid));
                            }
                        }
                    }
                    Iterator<ScriptEntry> it5 = it4;
                    if (fgPkg == null) {
                        it4 = it5;
                    } else {
                        String pkg3 = fgPkg;
                        if (concurrentHashMap2.containsKey(pkg3)) {
                            it4 = it5;
                        } else if (injectableTarget(ctx, pkg3)) {
                            List list2 = (List) pidOf.get(pkg3);
                            if (list2 == null || (num = (Integer) CollectionsKt.firstOrNull(list2)) == null) {
                                it4 = it5;
                            } else {
                                inject(entry, pkg3, num.intValue(), concurrentHashMap2);
                                it4 = it5;
                            }
                        } else {
                            it4 = it5;
                        }
                    }
                } else {
                    Iterator<ScriptEntry> it6 = it4;
                    Integer wanted = alivePids != null ? (Integer) CollectionsKt.firstOrNull(alivePids) : null;
                    Set<Map.Entry<String, Integer>> setEntrySet = concurrentHashMap2.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Map.Entry entry2 = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
                    Pair pair2 = entry2 != null ? new Pair(entry2.getKey(), entry2.getValue()) : TuplesKt.m79to("", -1);
                    String curPkg = (String) pair2.component1();
                    int curPid = ((Number) pair2.component2()).intValue();
                    if (wanted == null) {
                        if (curPkg.length() > 0) {
                            Intrinsics.checkNotNull(concurrentHashMap2);
                            killSessions(entry, concurrentHashMap2);
                            concurrentHashMap2.clear();
                            it4 = it6;
                        } else {
                            it4 = it6;
                        }
                    } else if (Intrinsics.areEqual(curPkg, entry.getTarget()) && curPid == wanted.intValue()) {
                        it4 = it6;
                    } else {
                        if (curPkg.length() > 0) {
                            Intrinsics.checkNotNull(concurrentHashMap2);
                            killSessions(entry, concurrentHashMap2);
                        }
                        concurrentHashMap2.clear();
                        String target = entry.getTarget();
                        int iIntValue = wanted.intValue();
                        Intrinsics.checkNotNull(concurrentHashMap2);
                        inject(entry, target, iIntValue, concurrentHashMap2);
                        it4 = it6;
                    }
                }
            }
            List<ScriptEntry> $this$map$iv = listEffective;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ScriptEntry it7 = (ScriptEntry) item$iv$iv;
                destination$iv$iv2.add(it7.getId());
            }
            Set armedIds = CollectionsKt.toSet((List) destination$iv$iv2);
            for (Pair pair3 : MapsKt.toList(live)) {
                String id2 = (String) pair3.component1();
                ConcurrentHashMap<String, Integer> concurrentHashMap3 = (ConcurrentHashMap) pair3.component2();
                if (!armedIds.contains(id2)) {
                    ScriptEntry entry3 = Scripts.INSTANCE.byId(id2);
                    if (entry3 != null) {
                        killSessions(entry3, concurrentHashMap3);
                    }
                    live.remove(id2);
                    failedFor.remove(id2);
                }
            }
            MutableState<Integer> mutableState = liveCount;
            Collection<ConcurrentHashMap<String, Integer>> collectionValues = live.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it8 = collectionValues.iterator();
            int size = 0;
            while (it8.hasNext()) {
                ConcurrentHashMap it9 = (ConcurrentHashMap) it8.next();
                size += it9.size();
            }
            mutableState.setValue(Integer.valueOf(size));
        }
    }

    private final void inject(ScriptEntry entry, String pkg, int pid, ConcurrentHashMap<String, Integer> sessions) {
        Set<Integer> setPutIfAbsent;
        Context ctx = appContext;
        if (ctx == null) {
            return;
        }
        Set<Integer> set = failedFor.get(entry.getId());
        if (set == null || !set.contains(Integer.valueOf(pid))) {
            File file = Scripts.INSTANCE.scriptFile(ctx, entry);
            if (file.isFile()) {
                boolean ok = Tweaks.INSTANCE.runAsRoot("setsid /data/local/tmp/.tiramisu/frida-inject -p " + pid + " -s '" + file.getAbsolutePath() + "' -i </dev/null >/dev/null 2>&1 &");
                if (ok) {
                    sessions.put(pkg, Integer.valueOf(pid));
                    failedFor.remove(entry.getId());
                    log("OK", entry.getName() + " -> " + pkg + " (pid " + pid + ")");
                    return;
                }
                ConcurrentMap $this$getOrPut$iv = failedFor;
                String id = entry.getId();
                Set<Integer> setNewKeySet = $this$getOrPut$iv.get(id);
                if (setNewKeySet == null && (setPutIfAbsent = $this$getOrPut$iv.putIfAbsent(id, (setNewKeySet = ConcurrentHashMap.newKeySet()))) != null) {
                    setNewKeySet = setPutIfAbsent;
                }
                setNewKeySet.add(Integer.valueOf(pid));
                log("ERR", entry.getName() + " -> " + pkg + " failed (pid " + pid + ")");
            }
        }
    }

    private final void disarmAll(String reason) {
        if (live.isEmpty()) {
            return;
        }
        for (Pair pair : MapsKt.toList(live)) {
            String id = (String) pair.component1();
            ConcurrentHashMap<String, Integer> concurrentHashMap = (ConcurrentHashMap) pair.component2();
            ScriptEntry entry = Scripts.INSTANCE.byId(id);
            if (entry != null) {
                killSessions(entry, concurrentHashMap);
            }
        }
        live.clear();
        failedFor.clear();
        liveCount.setValue(0);
    }
}
