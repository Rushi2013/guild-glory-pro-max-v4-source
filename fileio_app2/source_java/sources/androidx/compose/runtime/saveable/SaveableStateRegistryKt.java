package androidx.compose.runtime.saveable;
/* compiled from: SaveableStateRegistry.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\u001a8\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f\u001a\f\u0010\u000e\u001a\u00020\r*\u00020\u000fH\u0002\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0010"}, d2 = {"LocalSaveableStateRegistry", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "getLocalSaveableStateRegistry", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "SaveableStateRegistry", "restoredValues", "", "", "", "", "canBeSaved", "Lkotlin/Function1;", "", "fastIsBlank", "", "runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SaveableStateRegistryKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.runtime.saveable.SaveableStateRegistry> LocalSaveableStateRegistry = null;

    static {
            androidx.compose.runtime.saveable.SaveableStateRegistryKt$LocalSaveableStateRegistry$1 r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt$LocalSaveableStateRegistry$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.runtime.saveable.SaveableStateRegistryKt.LocalSaveableStateRegistry = r0
            return
    }

    public static final androidx.compose.runtime.saveable.SaveableStateRegistry SaveableStateRegistry(java.util.Map<java.lang.String, ? extends java.util.List<? extends java.lang.Object>> r1, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r2) {
            androidx.compose.runtime.saveable.SaveableStateRegistryImpl r0 = new androidx.compose.runtime.saveable.SaveableStateRegistryImpl
            r0.<init>(r1, r2)
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r0
            return r0
    }

    public static final /* synthetic */ boolean access$fastIsBlank(java.lang.CharSequence r0) {
            boolean r0 = fastIsBlank(r0)
            return r0
    }

    private static final boolean fastIsBlank(java.lang.CharSequence r4) {
            int r0 = r4.length()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L16
            char r3 = r4.charAt(r2)
            boolean r3 = kotlin.text.CharsKt.isWhitespace(r3)
            if (r3 != 0) goto L13
            goto L17
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            r1 = 1
        L17:
            return r1
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.runtime.saveable.SaveableStateRegistry> getLocalSaveableStateRegistry() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.runtime.saveable.SaveableStateRegistry> r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.LocalSaveableStateRegistry
            return r0
    }
}
