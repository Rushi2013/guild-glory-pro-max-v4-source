package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewResponder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"defaultBringIntoViewParent", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/ui/node/DelegatableNode;", "toRect", "Landroid/graphics/Rect;", "Landroidx/compose/ui/geometry/Rect;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BringIntoViewResponder_androidKt {
    public static final /* synthetic */ android.graphics.Rect access$toRect(androidx.compose.ui.geometry.Rect r0) {
            android.graphics.Rect r0 = toRect(r0)
            return r0
    }

    public static final androidx.compose.foundation.relocation.BringIntoViewParent defaultBringIntoViewParent(androidx.compose.ui.node.DelegatableNode r1) {
            androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt$defaultBringIntoViewParent$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt$defaultBringIntoViewParent$1
            r0.<init>(r1)
            androidx.compose.foundation.relocation.BringIntoViewParent r0 = (androidx.compose.foundation.relocation.BringIntoViewParent) r0
            return r0
    }

    private static final android.graphics.Rect toRect(androidx.compose.ui.geometry.Rect r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r4.getLeft()
            int r1 = (int) r1
            float r2 = r4.getTop()
            int r2 = (int) r2
            float r3 = r4.getRight()
            int r3 = (int) r3
            float r4 = r4.getBottom()
            int r4 = (int) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
