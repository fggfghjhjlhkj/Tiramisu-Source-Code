package tir.p008am.p009ui;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.p000ui.Alignment;
import androidx.compose.p000ui.ComposedModifierKt;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.draw.AlphaKt;
import androidx.compose.p000ui.graphics.Color;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.layout.MeasurePolicy;
import androidx.compose.p000ui.node.ComposeUiNode;
import androidx.compose.p000ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p000ui.text.TextLayoutResult;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.font.FontFamily;
import androidx.compose.p000ui.text.font.FontStyle;
import androidx.compose.p000ui.text.font.FontWeight;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.style.TextAlign;
import androidx.compose.p000ui.text.style.TextDecoration;
import androidx.compose.p000ui.text.style.TextOverflow;
import androidx.compose.p000ui.unit.C1670Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.profileinstaller.ProfileVerifier;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p003io.ByteStreamsKt;
import kotlin.p003io.CloseableKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import tir.p008am.scripts.ScriptCategory;
import tir.p008am.scripts.ScriptEngine;
import tir.p008am.scripts.ScriptEntry;
import tir.p008am.scripts.Scripts;
import tir.p008am.scripts.ScriptsKt;

/* JADX INFO: compiled from: ScriptsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m71d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a)\u0010\u0005\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\t\u001a7\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0011\u001a?\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u0017\u001aE\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001c\u001a+\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010!\u001a?\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u001f2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'\u001ak\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\b\b\u0002\u0010-\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010/\u001a\u0016\u00100\u001a\b\u0012\u0004\u0012\u000202012\u0006\u0010%\u001a\u00020&H\u0002¨\u00063²\u0006\f\u00104\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\f\u00106\u001a\u0004\u0018\u00010\fX\u008a\u008e\u0002²\u0006\f\u00107\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\f\u00108\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\n\u0010;\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010=\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\u0010\u0010>\u001a\b\u0012\u0004\u0012\u00020201X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020\u001fX\u008a\u008e\u0002"}, m72d2 = {"ScriptsScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InjectorStatusTile", "onAddScript", "Lkotlin/Function0;", "onNewCategory", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CategoryHeader", "category", "Ltir/am/scripts/ScriptCategory;", "onToggle", "Lkotlin/Function1;", "", "onEdit", "(Ltir/am/scripts/ScriptCategory;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ScriptRow", "entry", "Ltir/am/scripts/ScriptEntry;", "dimmed", "onClick", "(Ltir/am/scripts/ScriptEntry;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ScriptEditDialog", "onDismiss", "onSave", "onDelete", "(Ltir/am/scripts/ScriptEntry;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CategoryChip", "label", "", "selected", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AppPickerDialog", "current", "onPick", "context", "Landroid/content/Context;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroid/content/Context;Landroidx/compose/runtime/Composer;I)V", "TextDialog", "title", "placeholder", "initial", "confirmLabel", "showDelete", "onConfirm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "loadApps", "", "Ltir/am/ui/AppRow;", "app_debug", "editTarget", "categoryDialog", "renameCategory", "confirmDelete", "importError", HintConstants.AUTOFILL_HINT_NAME, "target", "enabled", "picking", "query", "apps", "value"}, m73k = 2, m74mv = {2, 0, 0}, m76xi = 48)
public final class ScriptsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppPickerDialog$lambda$87(String str, Function1 function1, Function0 function0, Context context, int i, Composer composer, int i2) {
        AppPickerDialog(str, function1, function0, context, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoryChip$lambda$78(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        CategoryChip(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CategoryHeader$lambda$56(ScriptCategory scriptCategory, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        CategoryHeader(scriptCategory, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InjectorStatusTile$lambda$55(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        InjectorStatusTile(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptEditDialog$lambda$77(ScriptEntry scriptEntry, Function0 function0, Function1 function1, Function0 function2, int i, Composer composer, int i2) {
        ScriptEditDialog(scriptEntry, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptRow$lambda$57(ScriptEntry scriptEntry, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ScriptRow(scriptEntry, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$54(Modifier modifier, int i, int i2, Composer composer, int i3) {
        ScriptsScreen(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextDialog$lambda$91(String str, String str2, String str3, String str4, boolean z, Function0 function0, Function1 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        TextDialog(str, str2, str3, str4, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r31v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void ScriptsScreen(androidx.compose.p000ui.Modifier r59, androidx.compose.runtime.Composer r60, final int r61, final int r62) {
        /*
            Method dump skipped, instruction units count: 2224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tir.p008am.p009ui.ScriptsScreenKt.ScriptsScreen(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final ScriptEntry ScriptsScreen$lambda$2(MutableState<ScriptEntry> mutableState) {
        MutableState<ScriptEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean ScriptsScreen$lambda$5(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void ScriptsScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final ScriptCategory ScriptsScreen$lambda$8(MutableState<ScriptCategory> mutableState) {
        MutableState<ScriptCategory> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ScriptEntry ScriptsScreen$lambda$11(MutableState<ScriptEntry> mutableState) {
        MutableState<ScriptEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String ScriptsScreen$lambda$14(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    public static final Unit ScriptsScreen$lambda$20$lambda$19(Context $context, MutableState $importError$delegate, MutableState $editTarget$delegate, Uri uri) {
        Object objM6775constructorimpl;
        String name;
        String strSubstringAfterLast$default;
        String it;
        byte[] bytes;
        if (uri == null) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = $context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream it2 = inputStreamOpenInputStream;
                try {
                    bytes = ByteStreamsKt.readBytes(it2);
                    CloseableKt.closeFinally(it2, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(it2, th);
                        throw th2;
                    }
                }
            } else {
                bytes = null;
            }
            objM6775constructorimpl = Result.m6775constructorimpl(bytes);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = null;
        }
        byte[] bytes2 = (byte[]) objM6775constructorimpl;
        if (bytes2 == null) {
            $importError$delegate.setValue("could not read that file");
            return Unit.INSTANCE;
        }
        if (bytes2.length > 8388608) {
            $importError$delegate.setValue("script is too large (8 MB cap)");
            return Unit.INSTANCE;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(lastPathSegment, '/', (String) null, 2, (Object) null)) == null || (it = StringsKt.removeSuffix(strSubstringAfterLast$default, (CharSequence) ".js")) == null) {
            name = "imported script";
        } else {
            String str = StringsKt.isBlank(it) ^ true ? it : null;
            if (str != null) {
                name = str;
            } else {
                name = "imported script";
            }
        }
        ScriptEntry entry = Scripts.import$default(Scripts.INSTANCE, $context, name, bytes2, null, null, 24, null);
        $editTarget$delegate.setValue(entry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$29$lambda$22$lambda$21(ManagedActivityResultLauncher $importLauncher) {
        $importLauncher.launch(new String[]{"*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$29$lambda$24$lambda$23(MutableState $categoryDialog$delegate) {
        ScriptsScreen$lambda$6($categoryDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$29$lambda$28$lambda$27(List $categories, List $uncategorized, Context $context, MutableState $renameCategory$delegate, MutableState $editTarget$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        Iterator it = $categories.iterator();
        while (it.hasNext()) {
            ScriptCategory cat = (ScriptCategory) it.next();
            LazyListScope.item$default(LazyColumn, "cat-" + cat.getId(), null, ComposableLambdaKt.composableLambdaInstance(1256740762, true, new ScriptsScreenKt$ScriptsScreen$2$3$1$1(cat, $context, $renameCategory$delegate)), 2, null);
            Iterable $this$filter$iv = Scripts.INSTANCE.getEntries();
            Collection destination$iv$iv = new ArrayList();
            for (ScriptEntry scriptEntry : $this$filter$iv) {
                ScriptEntry it2 = scriptEntry;
                Iterator it3 = it;
                if (Intrinsics.areEqual(it2.getCategory(), cat.getId())) {
                    destination$iv$iv.add(scriptEntry);
                }
                it = it3;
            }
            Iterator it4 = it;
            List<ScriptEntry> inCat = (List) destination$iv$iv;
            for (ScriptEntry entry : inCat) {
                LazyListScope.item$default(LazyColumn, "script-" + entry.getId(), null, ComposableLambdaKt.composableLambdaInstance(-1606581188, true, new ScriptsScreenKt$ScriptsScreen$2$3$1$2(entry, cat, $context, $editTarget$delegate)), 2, null);
            }
            it = it4;
        }
        if (!$uncategorized.isEmpty()) {
            LazyListScope.item$default(LazyColumn, "cat-none", null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8559getLambda1$app_debug(), 2, null);
            Iterator it5 = $uncategorized.iterator();
            while (it5.hasNext()) {
                ScriptEntry entry2 = (ScriptEntry) it5.next();
                LazyListScope.item$default(LazyColumn, "script-" + entry2.getId(), null, ComposableLambdaKt.composableLambdaInstance(-1071202891, true, new ScriptsScreenKt$ScriptsScreen$2$3$1$3(entry2, $context, $editTarget$delegate)), 2, null);
            }
        }
        if (Scripts.INSTANCE.getEntries().isEmpty()) {
            LazyListScope.item$default(LazyColumn, "empty", null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8574getLambda3$app_debug(), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$36$lambda$31$lambda$30(MutableState $editTarget$delegate) {
        $editTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$36$lambda$33$lambda$32(Context $context, MutableState $editTarget$delegate, ScriptEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Scripts.INSTANCE.update($context, it);
        $editTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$36$lambda$35$lambda$34(ScriptEntry $entry, MutableState $confirmDelete$delegate) {
        $confirmDelete$delegate.setValue($entry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$38$lambda$37(MutableState $categoryDialog$delegate) {
        ScriptsScreen$lambda$6($categoryDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$40$lambda$39(Context $context, MutableState $categoryDialog$delegate, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt.isBlank(name)) {
            Scripts.INSTANCE.addCategory($context, StringsKt.trim((CharSequence) name).toString());
        }
        ScriptsScreen$lambda$6($categoryDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$47$lambda$42$lambda$41(MutableState $renameCategory$delegate) {
        $renameCategory$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$47$lambda$44$lambda$43(Context $context, ScriptCategory $cat, MutableState $renameCategory$delegate, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt.isBlank(name)) {
            Scripts.INSTANCE.renameCategory($context, $cat.getId(), StringsKt.trim((CharSequence) name).toString());
        }
        $renameCategory$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$47$lambda$46$lambda$45(Context $context, ScriptCategory $cat, MutableState $renameCategory$delegate) {
        Scripts.INSTANCE.deleteCategory($context, $cat.getId());
        $renameCategory$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$50$lambda$49$lambda$48(MutableState $confirmDelete$delegate) {
        $confirmDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptsScreen$lambda$53$lambda$52$lambda$51(MutableState $importError$delegate) {
        $importError$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void InjectorStatusTile(final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1416786455);
        ComposerKt.sourceInformation($composer2, "C(InjectorStatusTile)271@10577L2421,271@10531L2467:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1416786455, $dirty, -1, "tir.am.ui.InjectorStatusTile (ScriptsScreen.kt:270)");
            }
            RootScreenKt.BentoTile(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-985107535, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.InjectorStatusTile.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function2;
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    String str;
                    ComposerKt.sourceInformation($composer3, "C272@10587L2405:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-985107535, $changed2, -1, "tir.am.ui.InjectorStatusTile.<anonymous> (ScriptsScreen.kt:272)");
                        }
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                        Modifier modifierM810padding3ABfNKs = PaddingKt.m810padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(16));
                        Function0<Unit> function5 = function0;
                        Function0<Unit> function6 = function1;
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, horizontalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifierM810padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i2 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -880509491, "C278@10779L961,298@11753L1229:ScriptsScreen.kt#n1u41n");
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        int $changed$iv$iv$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, $changed$iv$iv$iv2);
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function3 = constructor2;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor2;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int i4 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u243_u24lambda_u241 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -866747684, "C279@10849L877:ScriptsScreen.kt#n1u41n");
                        Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u243_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        int $changed$iv = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer3, $changed$iv);
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function4 = constructor3;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 686383756, "C282@11010L10,280@10910L247,293@11589L10,294@11657L11,287@11238L470:ScriptsScreen.kt#n1u41n");
                        TextKt.m2502Text4IGK_g("frida scripts", (Modifier) null, ThemeKt.getTiraCaramel(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getTitleSmall(), $composer3, 196614, 0, 65498);
                        int live = ScriptEngine.INSTANCE.getLiveCount().getValue().intValue();
                        if (!ScriptEngine.INSTANCE.getRunning().getValue().booleanValue()) {
                            str = "injector idle";
                        } else if (live > 0) {
                            str = "injecting into " + live + " session" + (live == 1 ? "" : "s");
                        } else {
                            str = "watching for targets";
                        }
                        TextKt.m2502Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.INSTANCE;
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor4);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -865768363, "C299@11828L502,309@12347L621:ScriptsScreen.kt#n1u41n");
                        ButtonKt.Button(function5, SizeKt.m843heightInVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(38), 0.0f, 2, null), false, RoundedCornerShapeKt.getCircleShape(), null, null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(18), 0.0f, 2, null), null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8580getLambda9$app_debug(), $composer3, 817889328, 372);
                        ButtonKt.OutlinedButton(function6, SizeKt.m843heightInVpY3zN4$default(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(38), 0.0f, 2, null), false, RoundedCornerShapeKt.getCircleShape(), null, null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(18), 0.0f, 2, null), null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8560getLambda10$app_debug(), $composer3, 817889328, 372);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.InjectorStatusTile$lambda$55(function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CategoryHeader(final ScriptCategory category, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1911601302);
        ComposerKt.sourceInformation($composer3, "C(CategoryHeader)P(!1,2)336@13234L11,338@13340L902,334@13152L1090:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(category) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1911601302, $dirty2, -1, "tir.am.ui.CategoryHeader (ScriptsScreen.kt:333)");
            }
            RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(14));
            long jM1728getSurfaceContainerHighest0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHighest();
            $composer2 = $composer3;
            SurfaceKt.m2352SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), roundedCornerShapeM1093RoundedCornerShape0680j_4, Color.m3967copywmQWz5c(jM1728getSurfaceContainerHighest0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1728getSurfaceContainerHighest0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1728getSurfaceContainerHighest0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1728getSurfaceContainerHighest0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1728getSurfaceContainerHighest0d7_KjU) : 0.0f), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(962685019, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.CategoryHeader.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C339@13350L886:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(962685019, $changed2, -1, "tir.am.ui.CategoryHeader.<anonymous> (ScriptsScreen.kt:339)");
                    }
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierM813paddingqDBjuR0 = PaddingKt.m813paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), C1670Dp.m6428constructorimpl(14), C1670Dp.m6428constructorimpl(2), C1670Dp.m6428constructorimpl(6), C1670Dp.m6428constructorimpl(2));
                    ScriptCategory scriptCategory = category;
                    Function0<Unit> function2 = function0;
                    Function1<Boolean, Unit> function3 = function1;
                    ComposerKt.sourceInformationMarkerStart($composer4, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifierM813paddingqDBjuR0);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor);
                    } else {
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer4);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i2 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1576031634, "C347@13665L10,345@13583L216,351@13812L339,359@14164L62:ScriptsScreen.kt#n1u41n");
                    TextKt.m2502Text4IGK_g(scriptCategory.getName(), RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleSmall(), $composer4, ProfileVerifier.CompilationStatus.f183xf2722a21, 0, 65500);
                    IconButtonKt.IconButton(function2, SizeKt.m855size3ABfNKs(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(34)), false, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8561getLambda11$app_debug(), $composer4, 196656, 28);
                    SwitchKt.Switch(scriptCategory.getEnabled(), function3, null, null, false, null, null, $composer4, 0, 124);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, 12582918, MenuKt.InTransitionDuration);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.CategoryHeader$lambda$56(category, function1, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScriptRow(final ScriptEntry entry, final boolean dimmed, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        int $dirty;
        Composer $composer2 = $composer.startRestartGroup(103589490);
        ComposerKt.sourceInformation($composer2, "C(ScriptRow)P(1)372@14494L1995,372@14448L2041:ScriptsScreen.kt#n1u41n");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(dimmed) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(103589490, $dirty3, -1, "tir.am.ui.ScriptRow (ScriptsScreen.kt:370)");
            }
            final boolean armed = Scripts.INSTANCE.categoryEnabled(entry.getCategory());
            $dirty = $dirty3;
            RootScreenKt.BentoTile(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(1609159594, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.ScriptRow.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function2;
                    ComposerKt.sourceInformation($composer3, "C373@14504L1979:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1609159594, $changed2, -1, "tir.am.ui.ScriptRow.<anonymous> (ScriptsScreen.kt:373)");
                    }
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(12));
                    Modifier modifierAlpha = AlphaKt.alpha(PaddingKt.m813paddingqDBjuR0(ClickableKt.m398clickableXHw0xAI$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, function0, 7, null), C1670Dp.m6428constructorimpl(16), C1670Dp.m6428constructorimpl(12), C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(12)), (!dimmed || entry.getEnabled()) ? 1.0f : 0.45f);
                    final ScriptEntry scriptEntry = entry;
                    Function1<Boolean, Unit> function3 = function1;
                    boolean z = armed;
                    ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifierAlpha);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        $composer3.createNode(constructor);
                    } else {
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i2 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u241 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1747551436, "C382@14918L816,415@16334L139:ScriptsScreen.kt#n1u41n");
                    Modifier modifier$iv = RowScope.weight$default($this$invoke_u24lambda_u241, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor2;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer3);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1584464759, "C385@15062L10,383@14975L267,395@15464L10,390@15259L461:ScriptsScreen.kt#n1u41n");
                    TextKt.m2502Text4IGK_g(scriptEntry.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6367getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, ProfileVerifier.CompilationStatus.f183xf2722a21, 3120, 55262);
                    String target = scriptEntry.getTargetAll() ? "all games" : scriptEntry.getTarget();
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall();
                    $composer3.startReplaceGroup(1852243717);
                    ComposerKt.sourceInformation($composer3, "397@15585L11");
                    long warnAmber = scriptEntry.getTargetAll() ? ComponentsKt.getWarnAmber() : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                    $composer3.endReplaceGroup();
                    TextKt.m2502Text4IGK_g(target, (Modifier) null, warnAmber, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6367getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer3, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(194945506);
                    ComposerKt.sourceInformation($composer3, "405@15885L11,406@15937L370,403@15793L514");
                    if (scriptEntry.getCategory() != null) {
                        SurfaceKt.m2352SurfaceT9BRK9s(null, RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1464900548, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt$ScriptRow$1$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C409@16080L10,410@16149L11,407@15959L330:ScriptsScreen.kt#n1u41n");
                                if (($changed3 & 3) == 2 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1464900548, $changed3, -1, "tir.am.ui.ScriptRow.<anonymous>.<anonymous>.<anonymous> (ScriptsScreen.kt:407)");
                                }
                                TextKt.m2502Text4IGK_g(Scripts.INSTANCE.categoryName(scriptEntry.getCategory()), PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(8), C1670Dp.m6428constructorimpl(3)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, 48, 0, 65528);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 12582912, 121);
                    }
                    $composer3.endReplaceGroup();
                    SwitchKt.Switch(scriptEntry.getEnabled(), function3, null, null, z, null, null, $composer3, 0, 108);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.ScriptRow$lambda$57(entry, dimmed, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ScriptEditDialog(final ScriptEntry entry, final Function0<Unit> function0, final Function1<? super ScriptEntry, Unit> function1, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        final MutableState picking$delegate;
        Object value$iv6;
        Object value$iv7;
        Composer $composer2 = $composer.startRestartGroup(-1525600360);
        ComposerKt.sourceInformation($composer2, "C(ScriptEditDialog)P(!1,2,3)431@16682L7,432@16706L49,433@16774L51,434@16846L53,435@16919L52,436@16991L34,493@19471L431,507@19928L159,441@17133L2312,438@17031L3063,517@20191L83,521@20300L19,515@20123L238:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1525600360, $dirty, -1, "tir.am.ui.ScriptEditDialog (ScriptsScreen.kt:430)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            Object id = entry.getId();
            $composer2.startReplaceGroup(-558706185);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(id);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(entry.getName(), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState name$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            Object id2 = entry.getId();
            $composer2.startReplaceGroup(-558704007);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(id2);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(entry.getTarget(), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableState target$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            Object id3 = entry.getId();
            $composer2.startReplaceGroup(-558701701);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(id3);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(entry.getCategory(), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState category$delegate = (MutableState) value$iv3;
            $composer2.endReplaceGroup();
            Object id4 = entry.getId();
            $composer2.startReplaceGroup(-558699366);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(id4);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(entry.getEnabled()), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState enabled$delegate = (MutableState) value$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-558697080);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            MutableState picking$delegate2 = (MutableState) value$iv5;
            $composer2.endReplaceGroup();
            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1418232400, true, new C23401(function1, name$delegate, entry, target$delegate, category$delegate, enabled$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-632176498, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.ScriptEditDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C508@19942L135:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-632176498, $changed2, -1, "tir.am.ui.ScriptEditDialog.<anonymous> (ScriptsScreen.kt:508)");
                        }
                        ButtonKt.TextButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8563getLambda13$app_debug(), $composer3, 805306368, 510);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8564getLambda14$app_debug(), ComposableLambdaKt.rememberComposableLambda(-1560306197, true, new C23423(name$delegate, target$delegate, picking$delegate2, category$delegate, enabled$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty >> 3) & 14) | 1772592, 0, 16276);
            if (ScriptEditDialog$lambda$71(picking$delegate2)) {
                String strScriptEditDialog$lambda$62 = ScriptEditDialog$lambda$62(target$delegate);
                $composer2.startReplaceGroup(-558594631);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer2.changed(target$delegate);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                    picking$delegate = picking$delegate2;
                    value$iv6 = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.ScriptEditDialog$lambda$74$lambda$73(target$delegate, picking$delegate, (String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv6;
                    picking$delegate = picking$delegate2;
                }
                Function1 function3 = (Function1) value$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-558591207);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    value$iv7 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScriptsScreenKt.ScriptEditDialog$lambda$76$lambda$75(picking$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                } else {
                    value$iv7 = it$iv7;
                }
                $composer2.endReplaceGroup();
                AppPickerDialog(strScriptEditDialog$lambda$62, function3, (Function0) value$iv7, context, $composer2, 384);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.ScriptEditDialog$lambda$77(entry, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScriptEditDialog$lambda$59(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScriptEditDialog$lambda$60(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScriptEditDialog$lambda$62(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScriptEditDialog$lambda$65(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScriptEditDialog$lambda$66(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScriptEditDialog$lambda$68(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScriptEditDialog$lambda$69(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ScriptEditDialog$lambda$71(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScriptEditDialog$lambda$72(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3 */
    /* JADX INFO: compiled from: ScriptsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23423 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $category$delegate;
        final /* synthetic */ MutableState<Boolean> $enabled$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ MutableState<Boolean> $picking$delegate;
        final /* synthetic */ MutableState<String> $target$delegate;

        C23423(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5) {
            this.$name$delegate = mutableState;
            this.$target$delegate = mutableState2;
            this.$picking$delegate = mutableState3;
            this.$category$delegate = mutableState4;
            this.$enabled$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Object value$iv2;
            Object value$iv3;
            Object value$iv4;
            ComposerKt.sourceInformation($composer, "C442@17147L2288:ScriptsScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1560306197, $changed, -1, "tir.am.ui.ScriptEditDialog.<anonymous> (ScriptsScreen.kt:442)");
                }
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(10));
                final MutableState<String> mutableState = this.$name$delegate;
                MutableState<String> mutableState2 = this.$target$delegate;
                final MutableState<Boolean> mutableState3 = this.$picking$delegate;
                MutableState<String> mutableState4 = this.$category$delegate;
                final MutableState<Boolean> mutableState5 = this.$enabled$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1699735753, "C445@17312L13,443@17223L262,450@17502L984,470@18503L680,487@19200L221:ScriptsScreen.kt#n1u41n");
                String strScriptEditDialog$lambda$59 = ScriptsScreenKt.ScriptEditDialog$lambda$59(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(609020177);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(mutableState);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.C23423.invoke$lambda$14$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strScriptEditDialog$lambda$59, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ScriptsScreenKt.INSTANCE.m8565getLambda15$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573248, 12582912, 0, 8257464);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor2;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2414_u24lambda_u245 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 656557668, "C451@17576L640,465@18287L18,464@18237L231:ScriptsScreen.kt#n1u41n");
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u2414_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                int $changed$iv$iv$iv3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $changed$iv$iv$iv3);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1413680232, "C454@17742L10,452@17641L149,458@17963L10,459@18035L11,456@17815L379:ScriptsScreen.kt#n1u41n");
                TextKt.m2502Text4IGK_g("target", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 6, 0, 65534);
                TextKt.m2502Text4IGK_g(Intrinsics.areEqual(ScriptsScreenKt.ScriptEditDialog$lambda$62(mutableState2), ScriptsKt.TARGET_ALL_GAMES) ? "all games" : ScriptsScreenKt.ScriptEditDialog$lambda$62(mutableState2), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6367getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-532988171);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScriptsScreenKt.C23423.invoke$lambda$14$lambda$5$lambda$4$lambda$3(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                ButtonKt.OutlinedButton((Function0) value$iv2, null, false, RoundedCornerShapeKt.getCircleShape(), null, null, null, PaddingKt.m805PaddingValuesYgX7TsA$default(C1670Dp.m6428constructorimpl(16), 0.0f, 2, null), null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8566getLambda16$app_debug(), $composer, 817889286, 374);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(6));
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM690spacedBy0680j_4, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv4 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor4);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 657636375, "C477@18817L19,474@18676L183:ScriptsScreen.kt#n1u41n");
                boolean z = ScriptsScreenKt.ScriptEditDialog$lambda$65(mutableState4) == null;
                $composer.startReplaceGroup(-532971210);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                final MutableState<String> mutableState6 = mutableState4;
                boolean invalid$iv2 = $composer.changed(mutableState6);
                Object value$iv5 = $composer.rememberedValue();
                if (invalid$iv2 || value$iv5 == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScriptsScreenKt.C23423.invoke$lambda$14$lambda$10$lambda$7$lambda$6(mutableState6);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                }
                $composer.endReplaceGroup();
                ScriptsScreenKt.CategoryChip("none", z, (Function0) value$iv5, $composer, 6);
                $composer.startReplaceGroup(-532968928);
                ComposerKt.sourceInformation($composer, "*483@19095L21,480@18938L205");
                Iterator<ScriptCategory> it = Scripts.INSTANCE.getCategories().iterator();
                while (it.hasNext()) {
                    final ScriptCategory cat = it.next();
                    String name = cat.getName();
                    Iterator<ScriptCategory> it2 = it;
                    boolean zAreEqual = Intrinsics.areEqual(ScriptsScreenKt.ScriptEditDialog$lambda$65(mutableState6), cat.getId());
                    $composer.startReplaceGroup(-532962312);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changed(mutableState6) | $composer.changed(cat);
                    CompositionLocalMap localMap$iv$iv5 = localMap$iv$iv4;
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ScriptsScreenKt.C23423.invoke$lambda$14$lambda$10$lambda$9$lambda$8(cat, mutableState6);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv3;
                    }
                    $composer.endReplaceGroup();
                    ScriptsScreenKt.CategoryChip(name, zAreEqual, (Function0) value$iv4, $composer, 0);
                    it = it2;
                    localMap$iv$iv4 = localMap$iv$iv5;
                    mutableState6 = mutableState6;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor5);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i10 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2414_u24lambda_u2413 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 658218431, "C488@19274L47,489@19386L16,489@19342L61:ScriptsScreen.kt#n1u41n");
                TextKt.m2502Text4IGK_g("enabled", RowScope.weight$default($this$invoke_u24lambda_u2414_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131068);
                boolean zScriptEditDialog$lambda$68 = ScriptsScreenKt.ScriptEditDialog$lambda$68(mutableState5);
                $composer.startReplaceGroup(-532953005);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv4 = $composer.changed(mutableState5);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$3$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.C23423.invoke$lambda$14$lambda$13$lambda$12$lambda$11(mutableState5, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv4;
                }
                $composer.endReplaceGroup();
                SwitchKt.Switch(zScriptEditDialog$lambda$68, (Function1) value$iv3, null, null, false, null, null, $composer, 0, 124);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$1$lambda$0(MutableState $name$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScriptsScreenKt.ScriptEditDialog$lambda$60($name$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$5$lambda$4$lambda$3(MutableState $picking$delegate) {
            ScriptsScreenKt.ScriptEditDialog$lambda$72($picking$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$10$lambda$7$lambda$6(MutableState $category$delegate) {
            ScriptsScreenKt.ScriptEditDialog$lambda$66($category$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$10$lambda$9$lambda$8(ScriptCategory $cat, MutableState $category$delegate) {
            ScriptsScreenKt.ScriptEditDialog$lambda$66($category$delegate, $cat.getId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13$lambda$12$lambda$11(MutableState $enabled$delegate, boolean it) {
            ScriptsScreenKt.ScriptEditDialog$lambda$69($enabled$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$1 */
    /* JADX INFO: compiled from: ScriptsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23401 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $category$delegate;
        final /* synthetic */ MutableState<Boolean> $enabled$delegate;
        final /* synthetic */ ScriptEntry $entry;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function1<ScriptEntry, Unit> $onSave;
        final /* synthetic */ MutableState<String> $target$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C23401(Function1<? super ScriptEntry, Unit> function1, MutableState<String> mutableState, ScriptEntry scriptEntry, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4) {
            this.$onSave = function1;
            this.$name$delegate = mutableState;
            this.$entry = scriptEntry;
            this.$target$delegate = mutableState2;
            this.$category$delegate = mutableState3;
            this.$enabled$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C495@19523L337,494@19485L407:ScriptsScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1418232400, $changed, -1, "tir.am.ui.ScriptEditDialog.<anonymous> (ScriptsScreen.kt:494)");
                }
                $composer.startReplaceGroup(-310551498);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onSave) | $composer.changed(this.$name$delegate) | $composer.changed(this.$entry) | $composer.changed(this.$target$delegate) | $composer.changed(this.$category$delegate) | $composer.changed(this.$enabled$delegate);
                final Function1<ScriptEntry, Unit> function1 = this.$onSave;
                final ScriptEntry scriptEntry = this.$entry;
                final MutableState<String> mutableState = this.$name$delegate;
                final MutableState<String> mutableState2 = this.$target$delegate;
                final MutableState<String> mutableState3 = this.$category$delegate;
                final MutableState<Boolean> mutableState4 = this.$enabled$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$ScriptEditDialog$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScriptsScreenKt.C23401.invoke$lambda$2$lambda$1(function1, scriptEntry, mutableState, mutableState2, mutableState3, mutableState4);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8562getLambda12$app_debug(), $composer, 805306368, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 $onSave, ScriptEntry $entry, MutableState $name$delegate, MutableState $target$delegate, MutableState $category$delegate, MutableState $enabled$delegate) {
            String strScriptEditDialog$lambda$59 = ScriptsScreenKt.ScriptEditDialog$lambda$59($name$delegate);
            if (StringsKt.isBlank(strScriptEditDialog$lambda$59)) {
                strScriptEditDialog$lambda$59 = $entry.getName();
            }
            $onSave.invoke(ScriptEntry.copy$default($entry, null, strScriptEditDialog$lambda$59, ScriptsScreenKt.ScriptEditDialog$lambda$65($category$delegate), ScriptsScreenKt.ScriptEditDialog$lambda$62($target$delegate), ScriptsScreenKt.ScriptEditDialog$lambda$68($enabled$delegate), null, 33, null));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptEditDialog$lambda$74$lambda$73(MutableState $target$delegate, MutableState $picking$delegate, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        $target$delegate.setValue(pkg);
        ScriptEditDialog$lambda$72($picking$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScriptEditDialog$lambda$76$lambda$75(MutableState $picking$delegate) {
        ScriptEditDialog$lambda$72($picking$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CategoryChip(final String label, final boolean selected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long j;
        BorderStroke borderStrokeM392BorderStrokecXLIe8U;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-60578754);
        ComposerKt.sourceInformation($composer3, "C(CategoryChip)P(!1,2)542@20877L358,533@20484L751:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-60578754, $dirty2, -1, "tir.am.ui.CategoryChip (ScriptsScreen.kt:532)");
            }
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            if (selected) {
                $composer3.startReplaceGroup(1234531);
                ComposerKt.sourceInformation($composer3, "535@20566L11");
                long jM1720getPrimaryContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimaryContainer();
                $composer3.endReplaceGroup();
                j = jM1720getPrimaryContainer0d7_KjU;
            } else {
                $composer3.startReplaceGroup(1236327);
                ComposerKt.sourceInformation($composer3, "536@20622L11");
                long jM1727getSurfaceContainerHigh0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh();
                $composer3.endReplaceGroup();
                j = jM1727getSurfaceContainerHigh0d7_KjU;
            }
            $composer3.startReplaceGroup(1237693);
            ComposerKt.sourceInformation($composer3, "539@20755L11");
            if (selected) {
                borderStrokeM392BorderStrokecXLIe8U = null;
            } else {
                float fM6428constructorimpl = C1670Dp.m6428constructorimpl(1);
                long jM1718getOutlineVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant();
                borderStrokeM392BorderStrokecXLIe8U = BorderStrokeKt.m392BorderStrokecXLIe8U(fM6428constructorimpl, Color.m3967copywmQWz5c(jM1718getOutlineVariant0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1718getOutlineVariant0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1718getOutlineVariant0d7_KjU) : 0.0f));
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(Modifier.INSTANCE, false, null, null, function0, 7, null), circleShape, j, 0L, 0.0f, 0.0f, borderStrokeM392BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(800199555, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.CategoryChip.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    long j2;
                    ComposerKt.sourceInformation($composer4, "C545@20953L10,543@20887L342:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(800199555, $changed2, -1, "tir.am.ui.CategoryChip.<anonymous> (ScriptsScreen.kt:543)");
                    }
                    TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    if (selected) {
                        $composer4.startReplaceGroup(-1328100060);
                        ComposerKt.sourceInformation($composer4, "546@21024L11");
                        long jM1710getOnPrimaryContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnPrimaryContainer();
                        $composer4.endReplaceGroup();
                        j2 = jM1710getOnPrimaryContainer0d7_KjU;
                    } else {
                        $composer4.startReplaceGroup(-1328098078);
                        ComposerKt.sourceInformation($composer4, "547@21086L11");
                        long jM1714getOnSurfaceVariant0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer4.endReplaceGroup();
                        j2 = jM1714getOnSurfaceVariant0d7_KjU;
                    }
                    TextKt.m2502Text4IGK_g(label, PaddingKt.m811paddingVpY3zN4(Modifier.INSTANCE, C1670Dp.m6428constructorimpl(10), C1670Dp.m6428constructorimpl(5)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer4, 48, 3072, 57336);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer2, 12582912, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.CategoryChip$lambda$78(label, selected, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AppPickerDialog(final String current, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Context context, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        ScriptsScreenKt$AppPickerDialog$1$1 value$iv3;
        List filtered;
        Composer $composer2 = $composer.startRestartGroup(386114139);
        ComposerKt.sourceInformation($composer2, "C(AppPickerDialog)P(1,3,2)561@21401L31,562@21449L54,564@21530L130,564@21509L151,650@25354L73,578@21953L3375,575@21846L3588:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(context) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(386114139, $dirty, -1, "tir.am.ui.AppPickerDialog (ScriptsScreen.kt:560)");
            }
            $composer2.startReplaceGroup(-2002849043);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState query$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2002847484);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState apps$delegate = (MutableState) value$iv2;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-2002844816);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(context);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new ScriptsScreenKt$AppPickerDialog$1$1(context, apps$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer2, 6);
            if (StringsKt.isBlank(AppPickerDialog$lambda$80(query$delegate))) {
                filtered = AppPickerDialog$lambda$83(apps$delegate);
            } else {
                Iterable $this$filter$iv = AppPickerDialog$lambda$83(apps$delegate);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    AppRow it = (AppRow) element$iv$iv;
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    if (StringsKt.contains((CharSequence) it.getLabel(), (CharSequence) AppPickerDialog$lambda$80(query$delegate), true) || StringsKt.contains((CharSequence) it.getPkg(), (CharSequence) AppPickerDialog$lambda$80(query$delegate), true)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                }
                filtered = (List) destination$iv$iv;
            }
            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1383410963, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.AppPickerDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C651@25368L49:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1383410963, $changed2, -1, "tir.am.ui.AppPickerDialog.<anonymous> (ScriptsScreen.kt:651)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8567getLambda17$app_debug(), $composer3, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8568getLambda18$app_debug(), ComposableLambdaKt.rememberComposableLambda(-54324306, true, new C23323(function1, filtered, current, query$delegate), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty >> 6) & 14) | 1769520, 0, 16284);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.AppPickerDialog$lambda$87(current, function1, function0, context, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AppPickerDialog$lambda$80(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AppPickerDialog$lambda$81(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final List<AppRow> AppPickerDialog$lambda$83(MutableState<List<AppRow>> mutableState) {
        MutableState<List<AppRow>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3 */
    /* JADX INFO: compiled from: ScriptsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23323 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $current;
        final /* synthetic */ List<AppRow> $filtered;
        final /* synthetic */ Function1<String, Unit> $onPick;
        final /* synthetic */ MutableState<String> $query$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C23323(Function1<? super String, Unit> function1, List<AppRow> list, String str, MutableState<String> mutableState) {
            this.$onPick = function1;
            this.$filtered = list;
            this.$current = str;
            this.$query$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Object value$iv2;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C579@21967L3351:ScriptsScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-54324306, $changed, -1, "tir.am.ui.AppPickerDialog.<anonymous> (ScriptsScreen.kt:579)");
                }
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(8));
                final Function1<String, Unit> function1 = this.$onPick;
                final List<AppRow> list = this.$filtered;
                final String str = this.$current;
                final MutableState<String> mutableState = this.$query$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                }
                Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2034319897, "C582@22132L14,580@22042L278,589@22443L11,592@22607L80,587@22337L1038,614@23621L1683,609@23392L1912:ScriptsScreen.kt#n1u41n");
                String strAppPickerDialog$lambda$80 = ScriptsScreenKt.AppPickerDialog$lambda$80(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(-350019142);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.C23323.invoke$lambda$11$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strAppPickerDialog$lambda$80, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ScriptsScreenKt.INSTANCE.m8569getLambda19$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 12583344, 12582912, 0, 8257400);
                RoundedCornerShape roundedCornerShapeM1093RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1093RoundedCornerShape0680j_4(C1670Dp.m6428constructorimpl(12));
                long jM1720getPrimaryContainer0d7_KjU = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer();
                long jM3967copywmQWz5c = Color.m3967copywmQWz5c(jM1720getPrimaryContainer0d7_KjU, (14 & 1) != 0 ? Color.m3971getAlphaimpl(jM1720getPrimaryContainer0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m3975getRedimpl(jM1720getPrimaryContainer0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3974getGreenimpl(jM1720getPrimaryContainer0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3972getBlueimpl(jM1720getPrimaryContainer0d7_KjU) : 0.0f);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(-350003876);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScriptsScreenKt.C23323.invoke$lambda$11$lambda$3$lambda$2(function1);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceGroup();
                SurfaceKt.m2352SurfaceT9BRK9s(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default2, false, null, null, (Function0) value$iv2, 7, null), roundedCornerShapeM1093RoundedCornerShape0680j_4, jM3967copywmQWz5c, 0L, 0.0f, 0.0f, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8571getLambda20$app_debug(), $composer, 12582912, MenuKt.InTransitionDuration);
                Modifier modifierM843heightInVpY3zN4$default = SizeKt.m843heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C1670Dp.m6428constructorimpl(340), 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM690spacedBy0680j_4 = Arrangement.INSTANCE.m690spacedBy0680j_4(C1670Dp.m6428constructorimpl(2));
                $composer.startReplaceGroup(-349969825);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance(list) | $composer.changed(function1) | $composer.changed(str);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.C23323.invoke$lambda$11$lambda$10$lambda$9(list, function1, str, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM843heightInVpY3zN4$default, null, null, false, horizontalOrVerticalM690spacedBy0680j_4, null, null, false, (Function1) value$iv3, $composer, 24582, 238);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$1$lambda$0(MutableState $query$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScriptsScreenKt.AppPickerDialog$lambda$81($query$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$3$lambda$2(Function1 $onPick) {
            $onPick.invoke(ScriptsKt.TARGET_ALL_GAMES);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10$lambda$9(final List $filtered, final Function1 $onPick, final String $current, LazyListScope LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            final Function1 key$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScriptsScreenKt.C23323.invoke$lambda$11$lambda$10$lambda$9$lambda$4((AppRow) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$items$default$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke((AppRow) p1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Void invoke(AppRow appRow) {
                    return null;
                }
            };
            LazyColumn.items($filtered.size(), new Function1<Integer, Object>() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$items$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke($filtered.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$items$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                    return invoke(num.intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($filtered.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$items$default$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                    invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Object value$iv;
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if (($dirty & 147) == 146 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    int i = $dirty & 14;
                    final AppRow app = (AppRow) $filtered.get(it);
                    $composer.startReplaceGroup(-265751064);
                    ComposerKt.sourceInformation($composer, "C*620@23930L19,616@23710L1554:ScriptsScreen.kt#n1u41n");
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer.startReplaceGroup(-2086777092);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed($onPick) | $composer.changedInstance(app);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final Function1 function2 = $onPick;
                        value$iv = (Function0) new Function0<Unit>() { // from class: tir.am.ui.ScriptsScreenKt$AppPickerDialog$3$1$3$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(app.getPkg());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierM811paddingVpY3zN4 = PaddingKt.m811paddingVpY3zN4(ClickableKt.m398clickableXHw0xAI$default(modifierFillMaxWidth$default, false, null, null, (Function0) value$iv, 7, null), C1670Dp.m6428constructorimpl(4), C1670Dp.m6428constructorimpl(7));
                    ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifierM811paddingVpY3zN4);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function0 = constructor;
                        $composer.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    int i3 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2411_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1912737255, "C623@24084L810:ScriptsScreen.kt#n1u41n");
                    Modifier modifier$iv = RowScope.weight$default($this$invoke_u24lambda_u2411_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3462constructorimpl($composer);
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1497845945, "C626@24275L10,624@24157L294,632@24600L10,633@24681L11,630@24484L380:ScriptsScreen.kt#n1u41n");
                    TextKt.m2502Text4IGK_g(app.getLabel(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6367getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 3120, 55294);
                    TextKt.m2502Text4IGK_g(app.getPkg(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6367getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.startReplaceGroup(-200222525);
                    ComposerKt.sourceInformation($composer, "641@25099L10,639@24981L227");
                    if (Intrinsics.areEqual(app.getPkg(), $current)) {
                        TextKt.m2502Text4IGK_g("current", (Modifier) null, ComponentsKt.getOkGreen(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 390, 0, 65530);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$11$lambda$10$lambda$9$lambda$4(AppRow it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getPkg();
        }
    }

    private static final void TextDialog(final String title, final String placeholder, final String initial, final String confirmLabel, boolean showDelete, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Function0<Unit> function2, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<Unit> function3;
        Object value$iv;
        boolean showDelete2;
        Function0<Unit> function4;
        Composer $composer2 = $composer.startRestartGroup(-1494477889);
        ComposerKt.sourceInformation($composer2, "C(TextDialog)P(7,5,1!1,6,4)667@25715L36,680@26156L89,683@26271L312,670@25823L15,671@25855L275,668@25756L834:ScriptsScreen.kt#n1u41n");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(placeholder) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(initial) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(confirmLabel) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            z = showDelete;
        } else if (($changed & 24576) == 0) {
            z = showDelete;
            $dirty |= $composer2.changed(z) ? 16384 : 8192;
        } else {
            z = showDelete;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.f183xf2722a21;
        } else if (($changed & ProfileVerifier.CompilationStatus.f183xf2722a21) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        int i3 = i & 128;
        if (i3 != 0) {
            $dirty |= 12582912;
            function3 = function2;
        } else if ((12582912 & $changed) == 0) {
            function3 = function2;
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        } else {
            function3 = function2;
        }
        if (($dirty & 4793491) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function4 = function3;
            showDelete2 = z;
        } else {
            final boolean showDelete3 = i2 != 0 ? false : z;
            final Function0<Unit> function5 = i3 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1494477889, $dirty, -1, "tir.am.ui.TextDialog (ScriptsScreen.kt:666)");
            }
            $composer2.startReplaceGroup(311009922);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScriptsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initial, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState value$delegate = (MutableState) value$iv;
            $composer2.endReplaceGroup();
            AndroidAlertDialog_androidKt.m1569AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1818830967, true, new C23441(function1, value$delegate, confirmLabel), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-2065525963, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.TextDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Composer $composer4;
                    ComposerKt.sourceInformation($composer3, "C684@26285L288:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2065525963, $changed2, -1, "tir.am.ui.TextDialog.<anonymous> (ScriptsScreen.kt:684)");
                        }
                        boolean z2 = showDelete3;
                        Function0<Unit> function6 = function5;
                        Function0<Unit> function7 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3462constructorimpl($composer3);
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m3469setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i5 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1668265429, "C690@26509L50:ScriptsScreen.kt#n1u41n");
                        $composer3.startReplaceGroup(2024394901);
                        ComposerKt.sourceInformation($composer3, "686@26365L109");
                        if (!z2 || function6 == null) {
                            $composer4 = $composer3;
                        } else {
                            $composer4 = $composer3;
                            ButtonKt.TextButton(function6, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8572getLambda21$app_debug(), $composer4, 805306368, 510);
                        }
                        $composer4.endReplaceGroup();
                        ButtonKt.TextButton(function7, null, false, null, null, null, null, null, null, ComposableSingletons$ScriptsScreenKt.INSTANCE.m8573getLambda22$app_debug(), $composer4, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1654915597, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.TextDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C670@25825L11:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1654915597, $changed2, -1, "tir.am.ui.TextDialog.<anonymous> (ScriptsScreen.kt:670)");
                    }
                    TextKt.m2502Text4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(697873234, true, new C23474(value$delegate, placeholder), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty >> 15) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            showDelete2 = showDelete3;
            function4 = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = showDelete2;
            final Function0<Unit> function6 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: tir.am.ui.ScriptsScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScriptsScreenKt.TextDialog$lambda$91(title, placeholder, initial, confirmLabel, z2, function0, function1, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TextDialog$lambda$89(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TextDialog$lambda$90(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: tir.am.ui.ScriptsScreenKt$TextDialog$4 */
    /* JADX INFO: compiled from: ScriptsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23474 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $placeholder;
        final /* synthetic */ MutableState<String> $value$delegate;

        C23474(MutableState<String> mutableState, String str) {
            this.$value$delegate = mutableState;
            this.$placeholder = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C674@25951L14,675@25997L21,672@25869L251:ScriptsScreen.kt#n1u41n");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(697873234, $changed, -1, "tir.am.ui.TextDialog.<anonymous> (ScriptsScreen.kt:672)");
                }
                String strTextDialog$lambda$89 = ScriptsScreenKt.TextDialog$lambda$89(this.$value$delegate);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(74380523);
                ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
                final MutableState<String> mutableState = this.$value$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: tir.am.ui.ScriptsScreenKt$TextDialog$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScriptsScreenKt.C23474.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceGroup();
                final String str = this.$placeholder;
                OutlinedTextFieldKt.OutlinedTextField(strTextDialog$lambda$89, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(620197817, true, new Function2<Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.TextDialog.4.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C675@25999L17:ScriptsScreen.kt#n1u41n");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(620197817, $changed2, -1, "tir.am.ui.TextDialog.<anonymous>.<anonymous> (ScriptsScreen.kt:675)");
                        }
                        TextKt.m2502Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 12583344, 12582912, 0, 8257400);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $value$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScriptsScreenKt.TextDialog$lambda$90($value$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: tir.am.ui.ScriptsScreenKt$TextDialog$1 */
    /* JADX INFO: compiled from: ScriptsScreen.kt */
    @Metadata(m73k = 3, m74mv = {2, 0, 0}, m76xi = 48)
    static final class C23441 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $confirmLabel;
        final /* synthetic */ Function1<String, Unit> $onConfirm;
        final /* synthetic */ MutableState<String> $value$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C23441(Function1<? super String, Unit> function1, MutableState<String> mutableState, String str) {
            this.$onConfirm = function1;
            this.$value$delegate = mutableState;
            this.$confirmLabel = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onConfirm, MutableState $value$delegate) {
            $onConfirm.invoke(ScriptsScreenKt.TextDialog$lambda$89($value$delegate));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C681@26191L20,681@26213L22,681@26170L65:ScriptsScreen.kt#n1u41n");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818830967, $changed, -1, "tir.am.ui.TextDialog.<anonymous> (ScriptsScreen.kt:681)");
            }
            $composer.startReplaceGroup(74388209);
            ComposerKt.sourceInformation($composer, "CC(remember):ScriptsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onConfirm);
            final Function1<String, Unit> function1 = this.$onConfirm;
            final MutableState<String> mutableState = this.$value$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: tir.am.ui.ScriptsScreenKt$TextDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScriptsScreenKt.C23441.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceGroup();
            final String str = this.$confirmLabel;
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(915096794, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: tir.am.ui.ScriptsScreenKt.TextDialog.1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer $composer2, int $changed2) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    ComposerKt.sourceInformation($composer2, "C681@26215L18:ScriptsScreen.kt#n1u41n");
                    if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                        $composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(915096794, $changed2, -1, "tir.am.ui.TextDialog.<anonymous>.<anonymous> (ScriptsScreen.kt:681)");
                    }
                    TextKt.m2502Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer, 54), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    public static final List<AppRow> loadApps(Context context) {
        Object objM6775constructorimpl;
        List listEmptyList;
        ApplicationInfo app;
        Object objM6775constructorimpl2;
        AppRow appRow;
        PackageManager pm = context.getPackageManager();
        String self = context.getPackageName();
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = 0;
            Iterable installedPackages = pm.getInstalledPackages(0);
            Intrinsics.checkNotNullExpressionValue(installedPackages, "getInstalledPackages(...)");
            Iterable $this$mapNotNull$iv = installedPackages;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                PackageInfo info = (PackageInfo) element$iv$iv$iv;
                String pkg = info.packageName;
                int i2 = i;
                String self2 = self;
                if (Intrinsics.areEqual(pkg, self)) {
                    appRow = null;
                } else {
                    try {
                        ApplicationInfo app2 = info.applicationInfo;
                        if (app2 == null) {
                            appRow = null;
                        } else {
                            Intrinsics.checkNotNull(pkg);
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                app = app2;
                                try {
                                    objM6775constructorimpl2 = Result.m6775constructorimpl(pm.getApplicationLabel(app).toString());
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM6775constructorimpl2 = Result.m6775constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                app = app2;
                            }
                            if (Result.m6781isFailureimpl(objM6775constructorimpl2)) {
                                objM6775constructorimpl2 = pkg;
                            }
                            Intrinsics.checkNotNullExpressionValue(objM6775constructorimpl2, "getOrDefault(...)");
                            appRow = new AppRow(pkg, (String) objM6775constructorimpl2, null);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                            objM6775constructorimpl = listEmptyList;
                        }
                        return (List) objM6775constructorimpl;
                    }
                }
                if (appRow != null) {
                    try {
                        destination$iv$iv.add(appRow);
                    } catch (Throwable th4) {
                        th = th4;
                        Result.Companion companion5 = Result.INSTANCE;
                        objM6775constructorimpl = Result.m6775constructorimpl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
                            objM6775constructorimpl = listEmptyList;
                        }
                        return (List) objM6775constructorimpl;
                    }
                }
                self = self2;
                i = i2;
                pm = pm;
            }
            objM6775constructorimpl = Result.m6775constructorimpl(CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: tir.am.ui.ScriptsScreenKt$loadApps$lambda$95$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    AppRow it = (AppRow) t;
                    String lowerCase = it.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    AppRow it2 = (AppRow) t2;
                    String lowerCase2 = it2.getLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            }));
        } catch (Throwable th5) {
            th = th5;
        }
        listEmptyList = CollectionsKt.emptyList();
        if (Result.m6781isFailureimpl(objM6775constructorimpl)) {
            objM6775constructorimpl = listEmptyList;
        }
        return (List) objM6775constructorimpl;
    }
}
