package androidx.compose.foundation.text.modifiers;
/* compiled from: SelectionController.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¨\u0006\b"}, d2 = {"makeSelectionModifier", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "selectableId", "", "layoutCoordinates", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionControllerKt {
    public static final /* synthetic */ androidx.compose.ui.Modifier access$makeSelectionModifier(androidx.compose.foundation.text.selection.SelectionRegistrar r0, long r1, kotlin.jvm.functions.Function0 r3) {
            androidx.compose.ui.Modifier r0 = makeSelectionModifier(r0, r1, r3)
            return r0
    }

    private static final androidx.compose.ui.Modifier makeSelectionModifier(androidx.compose.foundation.text.selection.SelectionRegistrar r2, long r3, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r5) {
            androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1 r0 = new androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1
            r0.<init>(r5, r2, r3)
            androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1 r1 = new androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1
            r1.<init>(r5, r2, r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.foundation.text.selection.MouseSelectionObserver r1 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r1
            androidx.compose.foundation.text.TextDragObserver r0 = (androidx.compose.foundation.text.TextDragObserver) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput(r2, r1, r0)
            return r2
    }
}
