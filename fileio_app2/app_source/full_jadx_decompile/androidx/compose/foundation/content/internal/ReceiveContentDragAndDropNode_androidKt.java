package androidx.compose.foundation.content.internal;
/* compiled from: ReceiveContentDragAndDropNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0006H\u0000¨\u0006\n"}, d2 = {"ReceiveContentDragAndDropNode", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "receiveContentConfiguration", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "dragAndDropRequestPermission", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/DragAndDropEvent;", "", "toTransferableContent", "Landroidx/compose/foundation/content/TransferableContent;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReceiveContentDragAndDropNode_androidKt {
    public static final androidx.compose.ui.draganddrop.DragAndDropModifierNode ReceiveContentDragAndDropNode(androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.draganddrop.DragAndDropEvent, kotlin.Unit> r3) {
            androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$1 r0 = androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$2 r1 = new androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt$ReceiveContentDragAndDropNode$2
            r1.<init>(r2, r3)
            androidx.compose.ui.draganddrop.DragAndDropTarget r1 = (androidx.compose.ui.draganddrop.DragAndDropTarget) r1
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode(r0, r1)
            return r2
    }

    public static final androidx.compose.foundation.content.TransferableContent toTransferableContent(androidx.compose.ui.draganddrop.DragAndDropEvent r8) {
            android.view.DragEvent r8 = androidx.compose.ui.draganddrop.DragAndDrop_androidKt.toAndroidDragEvent(r8)
            androidx.compose.foundation.content.TransferableContent r7 = new androidx.compose.foundation.content.TransferableContent
            android.content.ClipData r0 = r8.getClipData()
            androidx.compose.ui.platform.ClipEntry r1 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipEntry(r0)
            android.content.ClipDescription r8 = r8.getClipDescription()
            androidx.compose.ui.platform.ClipMetadata r2 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipMetadata(r8)
            androidx.compose.foundation.content.TransferableContent$Source$Companion r8 = androidx.compose.foundation.content.TransferableContent.Source.Companion
            int r3 = r8.m337getDragAndDropkB6V9T0()
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }
}
