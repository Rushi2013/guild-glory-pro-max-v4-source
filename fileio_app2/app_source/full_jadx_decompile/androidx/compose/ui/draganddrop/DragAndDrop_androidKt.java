package androidx.compose.ui.draganddrop;
/* compiled from: DragAndDrop.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\n"}, d2 = {"positionInRoot", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "getPositionInRoot", "(Landroidx/compose/ui/draganddrop/DragAndDropEvent;)J", "mimeTypes", "", "", "toAndroidDragEvent", "Landroid/view/DragEvent;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragAndDrop_androidKt {
    public static final long getPositionInRoot(androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            android.view.DragEvent r0 = r2.getDragEvent$ui_release()
            float r0 = r0.getX()
            android.view.DragEvent r2 = r2.getDragEvent$ui_release()
            float r2 = r2.getY()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r2)
            return r0
    }

    public static final java.util.Set<java.lang.String> mimeTypes(androidx.compose.ui.draganddrop.DragAndDropEvent r4) {
            android.view.DragEvent r4 = r4.getDragEvent$ui_release()
            android.content.ClipDescription r4 = r4.getClipDescription()
            if (r4 != 0) goto Lf
            java.util.Set r4 = kotlin.collections.SetsKt.emptySet()
            return r4
        Lf:
            int r0 = r4.getMimeTypeCount()
            java.util.Set r0 = kotlin.collections.SetsKt.createSetBuilder(r0)
            int r1 = r4.getMimeTypeCount()
            r2 = 0
        L1c:
            if (r2 >= r1) goto L28
            java.lang.String r3 = r4.getMimeType(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L1c
        L28:
            java.util.Set r4 = kotlin.collections.SetsKt.build(r0)
            return r4
    }

    public static final android.view.DragEvent toAndroidDragEvent(androidx.compose.ui.draganddrop.DragAndDropEvent r0) {
            android.view.DragEvent r0 = r0.getDragEvent$ui_release()
            return r0
    }
}
