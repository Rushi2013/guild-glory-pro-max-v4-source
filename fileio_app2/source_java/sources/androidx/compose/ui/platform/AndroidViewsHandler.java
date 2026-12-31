package androidx.compose.ui.platform;
/* compiled from: AndroidViewsHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0016\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0017J0\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0014J\u0018\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0014J\b\u0010,\u001a\u00020\u000fH\u0017J\b\u0010-\u001a\u00020\u0013H\u0016R-\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR-\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006."}, d2 = {"Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "holderToLayoutNode", "Ljava/util/HashMap;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/collections/HashMap;", "getHolderToLayoutNode", "()Ljava/util/HashMap;", "layoutNodeToHolder", "getLayoutNodeToHolder", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "drawView", "view", "invalidateChildInParent", "", "location", "", "dirty", "Landroid/graphics/Rect;", "onDescendantInvalidated", "child", "Landroid/view/View;", "target", "onLayout", "changed", "l", "", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "requestLayout", "shouldDelayChildPressedState", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidViewsHandler extends android.view.ViewGroup {
    public static final int $stable = 8;
    private final java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> holderToLayoutNode;
    private final java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.viewinterop.AndroidViewHolder> layoutNodeToHolder;

    static {
            return
    }

    public AndroidViewsHandler(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.setClipChildren(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.holderToLayoutNode = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.layoutNodeToHolder = r1
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            r1 = 1
            return r1
    }

    public final void drawView(androidx.compose.ui.viewinterop.AndroidViewHolder r1, android.graphics.Canvas r2) {
            r0 = this;
            r1.draw(r2)
            return
    }

    public final java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> getHolderToLayoutNode() {
            r1 = this;
            java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> r0 = r1.holderToLayoutNode
            return r0
    }

    public final java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.viewinterop.AndroidViewHolder> getLayoutNodeToHolder() {
            r1 = this;
            java.util.HashMap<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.viewinterop.AndroidViewHolder> r0 = r1.layoutNodeToHolder
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public /* bridge */ /* synthetic */ android.view.ViewParent invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            java.lang.Void r1 = r0.invalidateChildInParent(r1, r2)
            android.view.ViewParent r1 = (android.view.ViewParent) r1
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public java.lang.Void invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(android.view.View r1, android.view.View r2) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> r2 = r1.holderToLayoutNode
            java.util.Set r2 = r2.keySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2c
            java.lang.Object r3 = r2.next()
            androidx.compose.ui.viewinterop.AndroidViewHolder r3 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r3
            int r4 = r3.getLeft()
            int r5 = r3.getTop()
            int r6 = r3.getRight()
            int r0 = r3.getBottom()
            r3.layout(r4, r5, r6, r0)
            goto Lc
        L2c:
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            r1 = 1
            r2 = 0
            r3 = 1073741824(0x40000000, float:2.0)
            if (r0 != r3) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L15
            java.lang.String r0 = "widthMeasureSpec should be EXACTLY"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L15:
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            if (r0 != r3) goto L1c
            goto L1d
        L1c:
            r1 = r2
        L1d:
            if (r1 != 0) goto L24
            java.lang.String r0 = "heightMeasureSpec should be EXACTLY"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L24:
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            r4.setMeasuredDimension(r5, r6)
            java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> r5 = r4.holderToLayoutNode
            java.util.Set r5 = r5.keySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L3b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L4b
            java.lang.Object r6 = r5.next()
            androidx.compose.ui.viewinterop.AndroidViewHolder r6 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r6
            r6.remeasure()
            goto L3b
        L4b:
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
            r10 = this;
            r0 = r10
            android.view.View r0 = (android.view.View) r0
            r10.cleanupLayoutState(r0)
            int r0 = r10.getChildCount()
            r1 = 0
        Lb:
            if (r1 >= r0) goto L2f
            android.view.View r2 = r10.getChildAt(r1)
            java.util.HashMap<androidx.compose.ui.viewinterop.AndroidViewHolder, androidx.compose.ui.node.LayoutNode> r3 = r10.holderToLayoutNode
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r3 = r3.get(r2)
            r4 = r3
            androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
            boolean r2 = r2.isLayoutRequested()
            if (r2 == 0) goto L2c
            if (r4 == 0) goto L2c
            r8 = 7
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r4, r5, r6, r7, r8, r9)
        L2c:
            int r1 = r1 + 1
            goto Lb
        L2f:
            return
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }
}
