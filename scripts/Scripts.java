package tir.p008am.scripts;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.FilesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Scripts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m71d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0015J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010\"\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020 J4\u0010$\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020 2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010 J\u0016\u0010*\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\nJ\u0016\u0010+\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\nJ\u001e\u0010,\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010-\u001a\u00020\u000eJ\u0016\u0010.\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010/\u001a\u00020 J\u001e\u00100\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010/\u001a\u00020 J\u0016\u00101\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u001e\u00102\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010-\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u00063"}, m72d2 = {"Ltir/am/scripts/Scripts;", "", "<init>", "()V", "categories", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Ltir/am/scripts/ScriptCategory;", "getCategories", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "entries", "Ltir/am/scripts/ScriptEntry;", "getEntries", "value", "Landroidx/compose/runtime/MutableState;", "", "loaded", "getLoaded", "()Landroidx/compose/runtime/MutableState;", "storeFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "dir", "scriptFile", "entry", "load", "", "save", "effective", "", "categoryById", "id", "", "categoryEnabled", "categoryName", "byId", "import", "displayName", "bytes", "", "target", "category", "update", "delete", "setScriptEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "addCategory", HintConstants.AUTOFILL_HINT_NAME, "renameCategory", "deleteCategory", "setCategoryEnabled", "app_debug"}, m73k = 1, m74mv = {2, 0, 0}, m76xi = 48)
public final class Scripts {
    public static final Scripts INSTANCE = new Scripts();
    private static final SnapshotStateList<ScriptCategory> categories = SnapshotStateKt.mutableStateListOf();
    private static final SnapshotStateList<ScriptEntry> entries = SnapshotStateKt.mutableStateListOf();
    private static MutableState<Boolean> loaded = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    public static final int $stable = 8;

    private Scripts() {
    }

    public final SnapshotStateList<ScriptCategory> getCategories() {
        return categories;
    }

    public final SnapshotStateList<ScriptEntry> getEntries() {
        return entries;
    }

    public final MutableState<Boolean> getLoaded() {
        return loaded;
    }

    private final File storeFile(Context context) {
        return new File(context.getFilesDir(), "scripts.json");
    }

    public final File dir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File $this$dir_u24lambda_u240 = new File(context.getFilesDir(), "scripts");
        $this$dir_u24lambda_u240.mkdirs();
        return $this$dir_u24lambda_u240;
    }

    public final File scriptFile(Context context, ScriptEntry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new File(dir(context), entry.getFileName());
    }

    public final void load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File f = storeFile(context);
        synchronized (this) {
            categories.clear();
            entries.clear();
            if (f.isFile()) {
                Scripts scripts = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    JSONObject root = new JSONObject(FilesKt.readText$default(f, null, 1, null));
                    JSONArray cats = root.optJSONArray("categories");
                    if (cats == null) {
                        cats = new JSONArray();
                    }
                    int length = cats.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject c = cats.getJSONObject(i);
                        SnapshotStateList<ScriptCategory> snapshotStateList = categories;
                        String strOptString = c.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String strOptString2 = c.optString(HintConstants.AUTOFILL_HINT_NAME);
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        snapshotStateList.add(new ScriptCategory(strOptString, strOptString2, c.optBoolean("enabled", true)));
                    }
                    JSONArray scripts2 = root.optJSONArray("scripts");
                    if (scripts2 == null) {
                        scripts2 = new JSONArray();
                    }
                    int length2 = scripts2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject s = scripts2.getJSONObject(i2);
                        String strOptString3 = s.optString("id");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        String strOptString4 = s.optString(HintConstants.AUTOFILL_HINT_NAME);
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String strOptString5 = s.isNull("category") ? null : s.optString("category");
                        String strOptString6 = s.optString("target", ScriptsKt.TARGET_ALL_GAMES);
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                        boolean zOptBoolean = s.optBoolean("enabled", true);
                        String strOptString7 = s.optString("fileName");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        ScriptEntry entry = new ScriptEntry(strOptString3, strOptString4, strOptString5, strOptString6, zOptBoolean, strOptString7);
                        if (entry.getId().length() > 0) {
                            entries.add(entry);
                        }
                    }
                    Result.m6775constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m6775constructorimpl(ResultKt.createFailure(th));
                }
            }
            loaded.setValue(true);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void save(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray cats = new JSONArray();
                for (ScriptCategory c : categories) {
                    cats.put(new JSONObject().put("id", c.getId()).put(HintConstants.AUTOFILL_HINT_NAME, c.getName()).put("enabled", c.getEnabled()));
                }
                JSONArray scripts = new JSONArray();
                for (ScriptEntry s : entries) {
                    JSONObject o = new JSONObject().put("id", s.getId()).put(HintConstants.AUTOFILL_HINT_NAME, s.getName()).put("target", s.getTarget()).put("enabled", s.getEnabled()).put("fileName", s.getFileName());
                    if (s.getCategory() != null) {
                        o.put("category", s.getCategory());
                    }
                    scripts.put(o);
                }
                jSONObject.put("categories", cats);
                jSONObject.put("scripts", scripts);
                Scripts $this$save_u24lambda_u244_u24lambda_u243 = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    File fileStoreFile = $this$save_u24lambda_u244_u24lambda_u243.storeFile(context);
                    String string = jSONObject.toString(2);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    FilesKt.writeText$default(fileStoreFile, string, null, 2, null);
                    Result.m6775constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m6775constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final List<ScriptEntry> effective() {
        Iterable $this$filter$iv = entries;
        Collection destination$iv$iv = new ArrayList();
        for (ScriptEntry scriptEntry : $this$filter$iv) {
            ScriptEntry e = scriptEntry;
            if (e.getEnabled() && (e.getCategory() == null || INSTANCE.categoryEnabled(e.getCategory()))) {
                destination$iv$iv.add(scriptEntry);
            }
        }
        return (List) destination$iv$iv;
    }

    public final ScriptCategory categoryById(String id) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = categories;
        Iterator<ScriptCategory> it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ScriptCategory it2 = (ScriptCategory) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ScriptCategory) element$iv;
            }
        }
        element$iv = null;
        return (ScriptCategory) element$iv;
    }

    public final boolean categoryEnabled(String id) {
        if (id == null) {
            return true;
        }
        ScriptCategory scriptCategoryCategoryById = categoryById(id);
        return scriptCategoryCategoryById != null ? scriptCategoryCategoryById.getEnabled() : true;
    }

    public final String categoryName(String id) {
        String name;
        ScriptCategory scriptCategoryCategoryById = categoryById(id);
        return (scriptCategoryCategoryById == null || (name = scriptCategoryCategoryById.getName()) == null) ? "Uncategorized" : name;
    }

    public final ScriptEntry byId(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = entries;
        Iterator<ScriptEntry> it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ScriptEntry it2 = (ScriptEntry) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ScriptEntry) element$iv;
            }
        }
        element$iv = null;
        return (ScriptEntry) element$iv;
    }

    public static /* synthetic */ ScriptEntry import$default(Scripts scripts, Context context, String str, byte[] bArr, String str2, String str3, int i, Object obj) {
        String str4;
        String str5;
        if ((i & 8) == 0) {
            str4 = str2;
        } else {
            str4 = ScriptsKt.TARGET_ALL_GAMES;
        }
        if ((i & 16) == 0) {
            str5 = str3;
        } else {
            str5 = null;
        }
        return scripts.m8531import(context, str, bArr, str4, str5);
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final ScriptEntry m8531import(Context context, String displayName, byte[] bytes, String target, String category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(target, "target");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String id = StringsKt.take(string, 8);
        String str = displayName;
        if (StringsKt.isBlank(str)) {
            str = "script-" + id;
        }
        ScriptEntry entry = new ScriptEntry(id, str, category, target, false, id + ".js", 16, null);
        FilesKt.writeBytes(scriptFile(context, entry), bytes);
        synchronized (this) {
            entries.add(entry);
        }
        save(context);
        return entry;
    }

    public final void update(Context context, ScriptEntry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        synchronized (this) {
            List $this$indexOfFirst$iv = entries;
            int index$iv = 0;
            Iterator<ScriptEntry> it = $this$indexOfFirst$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ScriptEntry it2 = (ScriptEntry) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), entry.getId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int i = index$iv;
            if (i >= 0) {
                entries.set(i, entry);
                Unit unit = Unit.INSTANCE;
            } else {
                Boolean.valueOf(entries.add(entry));
            }
        }
        save(context);
    }

    public final void delete(Context context, final ScriptEntry entry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        try {
            Result.Companion companion = Result.INSTANCE;
            Scripts $this$delete_u24lambda_u2412 = this;
            Result.m6775constructorimpl(Boolean.valueOf($this$delete_u24lambda_u2412.scriptFile(context, entry).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6775constructorimpl(ResultKt.createFailure(th));
        }
        synchronized (this) {
            CollectionsKt.removeAll((List) entries, new Function1() { // from class: tir.am.scripts.Scripts$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Scripts.delete$lambda$14$lambda$13(entry, (ScriptEntry) obj));
                }
            });
        }
        save(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean delete$lambda$14$lambda$13(ScriptEntry $entry, ScriptEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $entry.getId());
    }

    public final void setScriptEnabled(Context context, String id, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        ScriptEntry e = byId(id);
        if (e == null) {
            return;
        }
        update(context, ScriptEntry.copy$default(e, null, null, null, null, on, null, 47, null));
    }

    public final ScriptCategory addCategory(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ScriptCategory cat = new ScriptCategory(StringsKt.take(string, 8), name, false, 4, null);
        synchronized (this) {
            categories.add(cat);
        }
        save(context);
        return cat;
    }

    public final void renameCategory(Context context, String id, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        synchronized (this) {
            List $this$indexOfFirst$iv = categories;
            int index$iv = 0;
            Iterator<ScriptCategory> it = $this$indexOfFirst$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ScriptCategory it2 = (ScriptCategory) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int i = index$iv;
            if (i >= 0) {
                categories.set(i, ScriptCategory.copy$default(categories.get(i), null, name, false, 5, null));
            }
            Unit unit = Unit.INSTANCE;
        }
        save(context);
    }

    public final void deleteCategory(Context context, final String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this) {
            CollectionsKt.removeAll((List) categories, new Function1() { // from class: tir.am.scripts.Scripts$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Scripts.deleteCategory$lambda$19$lambda$18(id, (ScriptCategory) obj));
                }
            });
            int size = entries.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(entries.get(i).getCategory(), id)) {
                    entries.set(i, ScriptEntry.copy$default(entries.get(i), null, null, null, null, false, null, 59, null));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        save(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deleteCategory$lambda$19$lambda$18(String $id, ScriptCategory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getId(), $id);
    }

    public final void setCategoryEnabled(Context context, String id, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this) {
            List $this$indexOfFirst$iv = categories;
            int index$iv = 0;
            Iterator<ScriptCategory> it = $this$indexOfFirst$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    ScriptCategory it2 = (ScriptCategory) item$iv;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int i = index$iv;
            if (i >= 0) {
                categories.set(i, ScriptCategory.copy$default(categories.get(i), null, null, on, 3, null));
            }
            Unit unit = Unit.INSTANCE;
        }
        save(context);
    }
}
