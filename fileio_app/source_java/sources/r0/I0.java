package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I0 implements r0.InterfaceC0837o0 {

    /* renamed from: g  reason: collision with root package name */
    public static boolean f6638g = true;

    /* renamed from: a  reason: collision with root package name */
    public final android.view.RenderNode f6639a;

    /* renamed from: b  reason: collision with root package name */
    public int f6640b;

    /* renamed from: c  reason: collision with root package name */
    public int f6641c;

    /* renamed from: d  reason: collision with root package name */
    public int f6642d;

    /* renamed from: e  reason: collision with root package name */
    public int f6643e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6644f;

    public I0(r0.C0851w r4) {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "Compose"
            android.view.RenderNode r4 = android.view.RenderNode.create(r0, r4)
            r3.f6639a = r4
            boolean r0 = r0.I0.f6638g
            if (r0 == 0) goto La1
            float r0 = r4.getScaleX()
            r4.setScaleX(r0)
            float r0 = r4.getScaleY()
            r4.setScaleY(r0)
            float r0 = r4.getTranslationX()
            r4.setTranslationX(r0)
            float r0 = r4.getTranslationY()
            r4.setTranslationY(r0)
            float r0 = r4.getElevation()
            r4.setElevation(r0)
            float r0 = r4.getRotation()
            r4.setRotation(r0)
            float r0 = r4.getRotationX()
            r4.setRotationX(r0)
            float r0 = r4.getRotationY()
            r4.setRotationY(r0)
            float r0 = r4.getCameraDistance()
            r4.setCameraDistance(r0)
            float r0 = r4.getPivotX()
            r4.setPivotX(r0)
            float r0 = r4.getPivotY()
            r4.setPivotY(r0)
            boolean r0 = r4.getClipToOutline()
            r4.setClipToOutline(r0)
            r0 = 0
            r4.setClipToBounds(r0)
            float r1 = r4.getAlpha()
            r4.setAlpha(r1)
            r4.isValid()
            r4.setLeftTopRightBottom(r0, r0, r0, r0)
            r4.offsetLeftAndRight(r0)
            r4.offsetTopAndBottom(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L90
            r0.O0 r1 = r0.O0.f6667a
            int r2 = r1.a(r4)
            r1.c(r4, r2)
            int r2 = r1.b(r4)
            r1.d(r4, r2)
        L90:
            r0.N0 r1 = r0.N0.f6665a
            r1.a(r4)
            r4.setLayerType(r0)
            boolean r1 = r4.hasOverlappingRendering()
            r4.setHasOverlappingRendering(r1)
            r0.I0.f6638g = r0
        La1:
            return
    }

    @Override // r0.InterfaceC0837o0
    public final int A() {
            r1 = this;
            int r0 = r1.f6640b
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void B(boolean r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setClipToOutline(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void C(int r4) {
            r3 = this;
            r0 = 1
            boolean r1 = Z.J.n(r4, r0)
            r2 = 2
            if (r1 == 0) goto L13
            android.view.RenderNode r4 = r3.f6639a
            r4.setLayerType(r2)
            android.view.RenderNode r4 = r3.f6639a
            r4.setHasOverlappingRendering(r0)
            goto L2f
        L13:
            boolean r4 = Z.J.n(r4, r2)
            r1 = 0
            if (r4 == 0) goto L25
            android.view.RenderNode r4 = r3.f6639a
            r4.setLayerType(r1)
            android.view.RenderNode r4 = r3.f6639a
            r4.setHasOverlappingRendering(r1)
            goto L2f
        L25:
            android.view.RenderNode r4 = r3.f6639a
            r4.setLayerType(r1)
            android.view.RenderNode r4 = r3.f6639a
            r4.setHasOverlappingRendering(r0)
        L2f:
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void D(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setPivotX(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void E(boolean r2) {
            r1 = this;
            r1.f6644f = r2
            android.view.RenderNode r0 = r1.f6639a
            r0.setClipToBounds(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void F(android.graphics.Outline r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setOutline(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void G(int r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Ld
            r0.O0 r0 = r0.O0.f6667a
            android.view.RenderNode r1 = r2.f6639a
            r0.d(r1, r3)
        Ld:
            return
    }

    @Override // r0.InterfaceC0837o0
    public final boolean H(int r2, int r3, int r4, int r5) {
            r1 = this;
            r1.f6640b = r2
            r1.f6641c = r3
            r1.f6642d = r4
            r1.f6643e = r5
            android.view.RenderNode r0 = r1.f6639a
            boolean r2 = r0.setLeftTopRightBottom(r2, r3, r4, r5)
            return r2
    }

    @Override // r0.InterfaceC0837o0
    public final boolean I() {
            r2 = this;
            r0 = 1
            android.view.RenderNode r1 = r2.f6639a
            boolean r0 = r1.setHasOverlappingRendering(r0)
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void J(android.graphics.Matrix r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.getMatrix(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final float K() {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            float r0 = r0.getElevation()
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void L(int r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Ld
            r0.O0 r0 = r0.O0.f6667a
            android.view.RenderNode r1 = r2.f6639a
            r0.c(r1, r3)
        Ld:
            return
    }

    @Override // r0.InterfaceC0837o0
    public final float a() {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            float r0 = r0.getAlpha()
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void b(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setRotationY(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void c(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setTranslationX(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void d(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setAlpha(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void e(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setScaleY(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final int f() {
            r2 = this;
            int r0 = r2.f6642d
            int r1 = r2.f6640b
            int r0 = r0 - r1
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void g() {
            r0 = this;
            return
    }

    @Override // r0.InterfaceC0837o0
    public final int h() {
            r2 = this;
            int r0 = r2.f6643e
            int r1 = r2.f6641c
            int r0 = r0 - r1
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void i(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setRotation(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void j(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setTranslationY(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void k(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            float r2 = -r2
            r0.setCameraDistance(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final boolean l() {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            boolean r0 = r0.isValid()
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void m(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setScaleX(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void n(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setRotationX(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void o() {
            r2 = this;
            r0.N0 r0 = r0.N0.f6665a
            android.view.RenderNode r1 = r2.f6639a
            r0.a(r1)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void p(Z.C0216q r5, Z.I r6, r0.C0854x0 r7) {
            r4 = this;
            android.view.RenderNode r0 = r4.f6639a
            int r1 = r4.f()
            int r2 = r4.h()
            android.view.DisplayListCanvas r0 = r0.start(r1, r2)
            Z.c r1 = r5.a()
            android.graphics.Canvas r1 = r1.u()
            Z.c r2 = r5.a()
            r3 = r0
            android.graphics.Canvas r3 = (android.graphics.Canvas) r3
            r2.v(r3)
            Z.c r2 = r5.a()
            if (r6 == 0) goto L2c
            r2.h()
            Z.InterfaceC0215p.e(r2, r6)
        L2c:
            r7.invoke(r2)
            if (r6 == 0) goto L34
            r2.b()
        L34:
            Z.c r5 = r5.a()
            r5.v(r1)
            android.view.RenderNode r5 = r4.f6639a
            r5.end(r0)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void q(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setPivotY(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void r(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            r0.setElevation(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final void s(int r2) {
            r1 = this;
            int r0 = r1.f6640b
            int r0 = r0 + r2
            r1.f6640b = r0
            int r0 = r1.f6642d
            int r0 = r0 + r2
            r1.f6642d = r0
            android.view.RenderNode r0 = r1.f6639a
            r0.offsetLeftAndRight(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final int t() {
            r1 = this;
            int r0 = r1.f6643e
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final int u() {
            r1 = this;
            int r0 = r1.f6642d
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final boolean v() {
            r1 = this;
            android.view.RenderNode r0 = r1.f6639a
            boolean r0 = r0.getClipToOutline()
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void w(int r2) {
            r1 = this;
            int r0 = r1.f6641c
            int r0 = r0 + r2
            r1.f6641c = r0
            int r0 = r1.f6643e
            int r0 = r0 + r2
            r1.f6643e = r0
            android.view.RenderNode r0 = r1.f6639a
            r0.offsetTopAndBottom(r2)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final boolean x() {
            r1 = this;
            boolean r0 = r1.f6644f
            return r0
    }

    @Override // r0.InterfaceC0837o0
    public final void y(android.graphics.Canvas r2) {
            r1 = this;
            android.view.DisplayListCanvas r2 = (android.view.DisplayListCanvas) r2
            android.view.RenderNode r0 = r1.f6639a
            r2.drawRenderNode(r0)
            return
    }

    @Override // r0.InterfaceC0837o0
    public final int z() {
            r1 = this;
            int r0 = r1.f6641c
            return r0
    }
}
