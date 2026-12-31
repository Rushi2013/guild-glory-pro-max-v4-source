package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewStartDragAndDropN;", "", "()V", "startDragAndDrop", "", "view", "Landroid/view/View;", "transferData", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "dragShadowBuilder", "Landroidx/compose/ui/draganddrop/ComposeDragShadowBuilder;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeViewStartDragAndDropN {
    public static final androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN r0 = new androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN.INSTANCE = r0
            return
    }

    private AndroidComposeViewStartDragAndDropN() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean startDragAndDrop(android.view.View r3, androidx.compose.ui.draganddrop.DragAndDropTransferData r4, androidx.compose.ui.draganddrop.ComposeDragShadowBuilder r5) {
            r2 = this;
            android.content.ClipData r0 = r4.getClipData()
            android.view.View$DragShadowBuilder r5 = (android.view.View.DragShadowBuilder) r5
            java.lang.Object r1 = r4.getLocalState()
            int r4 = r4.getFlags()
            boolean r3 = r3.startDragAndDrop(r0, r5, r1, r4)
            return r3
    }
}
