package r0;
/* renamed from: r0.g0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0821g0 extends android.view.ViewGroup {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.HashMap f6792d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.HashMap f6793e;

    public C0821g0(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 0
            r0.setClipChildren(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f6792d = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f6793e = r1
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            r1 = 1
            return r1
    }

    public final java.util.HashMap<java.lang.Object, q0.C0743D> getHolderToLayoutNode() {
            r1 = this;
            java.util.HashMap r0 = r1.f6792d
            return r0
    }

    public final java.util.HashMap<q0.C0743D, java.lang.Object> getLayoutNodeToHolder() {
            r1 = this;
            java.util.HashMap r0 = r1.f6793e
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ android.view.ViewParent invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(android.view.View r1, android.view.View r2) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            java.util.HashMap r1 = r0.f6792d
            java.util.Set r1 = r1.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            boolean r2 = r1.hasNext()
            if (r2 != 0) goto L13
            return
        L13:
            java.lang.Object r1 = r1.next()
            r1.getClass()
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
    }

    @Override // android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            r2 = 0
            if (r0 == 0) goto L45
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r1) goto L3f
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            r3.setMeasuredDimension(r4, r5)
            java.util.HashMap r4 = r3.f6792d
            java.util.Set r4 = r4.keySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            boolean r5 = r4.hasNext()
            if (r5 != 0) goto L32
            return
        L32:
            java.lang.Object r4 = r4.next()
            r4.getClass()
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        L3f:
            java.lang.String r4 = "heightMeasureSpec should be EXACTLY"
            Y.h.H(r4)
            throw r2
        L45:
            java.lang.String r4 = "widthMeasureSpec should be EXACTLY"
            Y.h.H(r4)
            throw r2
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r5 = this;
            r5.cleanupLayoutState(r5)
            int r0 = r5.getChildCount()
            r1 = 0
            r2 = r1
        L9:
            if (r2 >= r0) goto L26
            android.view.View r3 = r5.getChildAt(r2)
            java.util.HashMap r4 = r5.f6792d
            java.lang.Object r4 = r4.get(r3)
            q0.D r4 = (q0.C0743D) r4
            boolean r3 = r3.isLayoutRequested()
            if (r3 == 0) goto L23
            if (r4 == 0) goto L23
            r3 = 7
            q0.C0743D.R(r4, r1, r3)
        L23:
            int r2 = r2 + 1
            goto L9
        L26:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }
}
