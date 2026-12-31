package androidx.compose.foundation.content.internal;
/* compiled from: DragAndDropRequestPermission.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002\u001a\u0014\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"tryGetActivity", "Landroid/app/Activity;", "view", "Landroid/view/View;", "containsContentUri", "", "Landroid/content/ClipData;", "dragAndDropRequestPermission", "", "Landroidx/compose/ui/node/DelegatableNode;", "event", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragAndDropRequestPermission_androidKt {
    private static final boolean containsContentUri(android.content.ClipData r5) {
            int r0 = r5.getItemCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L23
            android.content.ClipData$Item r3 = r5.getItemAt(r2)
            android.net.Uri r3 = r3.getUri()
            if (r3 == 0) goto L20
            java.lang.String r3 = r3.getScheme()
            java.lang.String r4 = "content"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L20
            r5 = 1
            return r5
        L20:
            int r2 = r2 + 1
            goto L6
        L23:
            return r1
    }

    public static final void dragAndDropRequestPermission(androidx.compose.ui.node.DelegatableNode r1, androidx.compose.ui.draganddrop.DragAndDropEvent r2) {
            android.view.DragEvent r0 = androidx.compose.ui.draganddrop.DragAndDrop_androidKt.toAndroidDragEvent(r2)
            android.content.ClipData r0 = r0.getClipData()
            boolean r0 = containsContentUri(r0)
            if (r0 != 0) goto Lf
            return
        Lf:
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L2b
            android.view.View r1 = androidx.compose.ui.node.DelegatableNode_androidKt.requireView(r1)
            android.app.Activity r1 = tryGetActivity(r1)
            if (r1 != 0) goto L24
            return
        L24:
            android.view.DragEvent r2 = androidx.compose.ui.draganddrop.DragAndDrop_androidKt.toAndroidDragEvent(r2)
            androidx.core.view.DragAndDropPermissionsCompat.request(r1, r2)
        L2b:
            return
    }

    private static final android.app.Activity tryGetActivity(android.view.View r1) {
            android.content.Context r1 = r1.getContext()
        L4:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L16
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lf
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        Lf:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L4
        L16:
            r1 = 0
            return r1
    }
}
