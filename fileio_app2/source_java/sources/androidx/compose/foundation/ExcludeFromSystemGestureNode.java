package androidx.compose.foundation;
/* compiled from: SystemGestureExclusion.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/ExcludeFromSystemGestureNode;", "Landroidx/compose/foundation/RectListNode;", "rect", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "(Lkotlin/jvm/functions/Function1;)V", "currentRects", "Landroidx/compose/runtime/collection/MutableVector;", "Landroid/graphics/Rect;", "updateRects", "", "rects", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ExcludeFromSystemGestureNode extends androidx.compose.foundation.RectListNode {
    public ExcludeFromSystemGestureNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.RectListNode
    public androidx.compose.runtime.collection.MutableVector<android.graphics.Rect> currentRects() {
            r3 = this;
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            android.graphics.Rect[] r1 = new android.graphics.Rect[r1]
            r2 = 0
            r0.<init>(r1, r2)
            android.view.View r1 = r3.getView()
            java.util.List r1 = r1.getSystemGestureExclusionRects()
            int r2 = r0.getSize()
            r0.addAll(r2, r1)
            return r0
    }

    @Override // androidx.compose.foundation.RectListNode
    public void updateRects(androidx.compose.runtime.collection.MutableVector<android.graphics.Rect> r2) {
            r1 = this;
            android.view.View r0 = r1.getView()
            java.util.List r2 = r2.asMutableList()
            r0.setSystemGestureExclusionRects(r2)
            return
    }
}
