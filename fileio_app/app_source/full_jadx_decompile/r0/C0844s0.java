package r0;
/* renamed from: r0.s0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0844s0 extends android.view.ViewGroup {

    /* renamed from: d  reason: collision with root package name */
    public boolean f6883d;

    public C0844s0(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.setClipChildren(r2)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0 = 2131034161(0x7f050031, float:1.7678832E38)
            r1.setTag(r0, r2)
            return
    }

    public final void a(Z.InterfaceC0215p r1, r0.Y0 r2, long r3) {
            r0 = this;
            android.graphics.Canvas r1 = Z.AbstractC0203d.a(r1)
            super.drawChild(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(android.graphics.Canvas r6) {
            r5 = this;
            int r0 = super.getChildCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L27
            android.view.View r3 = r5.getChildAt(r2)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer"
            D1.i.c(r3, r4)
            r0.Y0 r3 = (r0.Y0) r3
            boolean r3 = r3.f6740k
            if (r3 == 0) goto L24
            r0 = 1
            r5.f6883d = r0
            super.dispatchDraw(r6)     // Catch: java.lang.Throwable -> L20
            r5.f6883d = r1
            goto L27
        L20:
            r6 = move-exception
            r5.f6883d = r1
            throw r6
        L24:
            int r2 = r2 + 1
            goto L6
        L27:
            return
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
            r1 = this;
            boolean r0 = r1.f6883d
            if (r0 == 0) goto L9
            int r0 = super.getChildCount()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r0 = this;
            return
    }
}
