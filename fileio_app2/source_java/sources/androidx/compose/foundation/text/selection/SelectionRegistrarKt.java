package androidx.compose.foundation.text.selection;
/* compiled from: SelectionRegistrar.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0000\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"LocalSelectionRegistrar", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "getLocalSelectionRegistrar", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "hasSelection", "", "selectableId", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionRegistrarKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.SelectionRegistrar> LocalSelectionRegistrar = null;

    static {
            androidx.compose.foundation.text.selection.SelectionRegistrarKt$LocalSelectionRegistrar$1 r0 = androidx.compose.foundation.text.selection.SelectionRegistrarKt$LocalSelectionRegistrar$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.foundation.text.selection.SelectionRegistrarKt.LocalSelectionRegistrar = r0
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.SelectionRegistrar> getLocalSelectionRegistrar() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.text.selection.SelectionRegistrar> r0 = androidx.compose.foundation.text.selection.SelectionRegistrarKt.LocalSelectionRegistrar
            return r0
    }

    public static final boolean hasSelection(androidx.compose.foundation.text.selection.SelectionRegistrar r0, long r1) {
            if (r0 == 0) goto Ld
            androidx.collection.LongObjectMap r0 = r0.getSubselections()
            if (r0 == 0) goto Ld
            boolean r0 = r0.containsKey(r1)
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }
}
