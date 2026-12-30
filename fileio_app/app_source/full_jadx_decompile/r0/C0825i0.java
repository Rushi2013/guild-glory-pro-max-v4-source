package r0;
/* renamed from: r0.i0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0825i0 implements r0.InterfaceC0823h0 {

    /* renamed from: d  reason: collision with root package name */
    public final android.graphics.Matrix f6799d;

    /* renamed from: e  reason: collision with root package name */
    public final int[] f6800e;

    public C0825i0() {
            r1 = this;
            r1.<init>()
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.f6799d = r0
            r0 = 2
            int[] r0 = new int[r0]
            r1.f6800e = r0
            return
    }

    @Override // r0.InterfaceC0823h0
    public void c(android.view.View r7, float[] r8) {
            r6 = this;
            android.graphics.Matrix r0 = r6.f6799d
            r0.reset()
            c0.AbstractC0293f.n(r7, r0)
            android.view.ViewParent r1 = r7.getParent()
        Lc:
            boolean r2 = r1 instanceof android.view.View
            if (r2 == 0) goto L18
            r7 = r1
            android.view.View r7 = (android.view.View) r7
            android.view.ViewParent r1 = r7.getParent()
            goto Lc
        L18:
            int[] r1 = r6.f6800e
            r7.getLocationOnScreen(r1)
            r2 = 0
            r3 = r1[r2]
            r4 = 1
            r5 = r1[r4]
            r7.getLocationInWindow(r1)
            r7 = r1[r2]
            r1 = r1[r4]
            int r7 = r7 - r3
            float r7 = (float) r7
            int r1 = r1 - r5
            float r1 = (float) r1
            r0.postTranslate(r7, r1)
            Z.J.w(r0, r8)
            return
    }
}
