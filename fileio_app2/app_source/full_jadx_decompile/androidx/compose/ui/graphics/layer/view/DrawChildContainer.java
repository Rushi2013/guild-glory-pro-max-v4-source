package androidx.compose.ui.graphics.layer.view;
/* compiled from: ViewLayerContainer.android.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014J%\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J0\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0014J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0014J\b\u0010$\u001a\u00020\bH\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isDrawing", "", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "drawChild", "Landroidx/compose/ui/graphics/Canvas;", "view", "Landroid/view/View;", "drawingTime", "", "drawChild$ui_graphics_release", "forceLayout", "getChildCount", "", "invalidateChildInParent", "Landroid/view/ViewParent;", "location", "", "dirty", "Landroid/graphics/Rect;", "onLayout", "changed", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "requestLayout", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class DrawChildContainer extends android.view.ViewGroup {
    private boolean isDrawing;

    public DrawChildContainer(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.setClipChildren(r2)
            r1.setClipToPadding(r2)
            int r2 = androidx.compose.ui.graphics.R.id.hide_graphics_layer_in_inspector_tag
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.setTag(r2, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas r6) {
            r5 = this;
            int r0 = super.getChildCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L29
            android.view.View r3 = r5.getChildAt(r2)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.graphics.layer.ViewLayer"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            androidx.compose.ui.graphics.layer.ViewLayer r3 = (androidx.compose.ui.graphics.layer.ViewLayer) r3
            boolean r3 = r3.isInvalidated()
            if (r3 == 0) goto L26
            r0 = 1
            r5.isDrawing = r0
            super.dispatchDraw(r6)     // Catch: java.lang.Throwable -> L22
            r5.isDrawing = r1
            goto L29
        L22:
            r6 = move-exception
            r5.isDrawing = r1
            throw r6
        L26:
            int r2 = r2 + 1
            goto L6
        L29:
            return
    }

    public final void drawChild$ui_graphics_release(androidx.compose.ui.graphics.Canvas r1, android.view.View r2, long r3) {
            r0 = this;
            android.graphics.Canvas r1 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r1)
            super.drawChild(r1, r2, r3)
            return
    }

    @Override // android.view.View
    public void forceLayout() {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
            r1 = this;
            boolean r0 = r1.isDrawing
            if (r0 == 0) goto L9
            int r0 = super.getChildCount()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ViewParent invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
            r0 = this;
            return
    }
}
