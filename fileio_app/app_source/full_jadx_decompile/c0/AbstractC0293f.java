package c0;
/* renamed from: c0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0293f {
    public static /* bridge */ /* synthetic */ void A(android.graphics.RenderNode r0, float r1) {
            r0.setTranslationY(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void B(android.graphics.RenderNode r0, int r1) {
            r0.offsetLeftAndRight(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int C(android.graphics.RenderNode r0) {
            int r0 = r0.getHeight()
            return r0
    }

    public static /* bridge */ /* synthetic */ int D(android.graphics.RenderNode r0) {
            int r0 = r0.getLeft()
            return r0
    }

    public static /* bridge */ /* synthetic */ float a(android.graphics.RenderNode r0) {
            float r0 = r0.getAlpha()
            return r0
    }

    public static /* bridge */ /* synthetic */ float b(android.view.MotionEvent r0, int r1) {
            float r0 = r0.getRawX(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ int c(android.graphics.RenderNode r0) {
            int r0 = r0.getTop()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RecordingCanvas d(android.graphics.RenderNode r0) {
            android.graphics.RecordingCanvas r0 = r0.beginRecording()
            return r0
    }

    public static /* synthetic */ android.graphics.RenderNode e() {
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "AndroidEdgeEffectOverscrollEffect"
            r0.<init>(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void f(android.graphics.Canvas r0, android.graphics.RenderNode r1) {
            r0.drawRenderNode(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void g(android.graphics.RenderNode r0) {
            r0.endRecording()
            return
    }

    public static /* bridge */ /* synthetic */ void h(android.graphics.RenderNode r0, float r1) {
            r0.setTranslationX(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void i(android.graphics.RenderNode r0, int r1) {
            r0.setAmbientShadowColor(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.graphics.RenderNode r1, int r2, int r3) {
            r0 = 0
            r1.setPosition(r0, r0, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.graphics.RenderNode r0, int r1, int r2, int r3, int r4) {
            r0.setPosition(r1, r2, r3, r4)
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.graphics.RenderNode r0, boolean r1) {
            r0.setClipToBounds(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.view.View r1) {
            r0 = 0
            r1.setForceDarkAllowed(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.view.View r0, android.graphics.Matrix r1) {
            r0.transformMatrixToGlobal(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean o(android.graphics.RenderNode r1) {
            r0 = 1
            boolean r1 = r1.setHasOverlappingRendering(r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ boolean p(android.graphics.RenderNode r0, int r1, int r2, int r3, int r4) {
            boolean r0 = r0.setPosition(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ float q(android.view.MotionEvent r0, int r1) {
            float r0 = r0.getRawY(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ int r(android.graphics.RenderNode r0) {
            int r0 = r0.getRight()
            return r0
    }

    public static /* synthetic */ android.graphics.RenderNode s() {
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "Compose"
            r0.<init>(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ void t(android.graphics.RenderNode r0, float r1) {
            r0.setRotationY(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void u(android.graphics.RenderNode r0, int r1) {
            r0.setSpotShadowColor(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean v(android.graphics.RenderNode r0) {
            boolean r0 = r0.getClipToBounds()
            return r0
    }

    public static /* bridge */ /* synthetic */ int w(android.graphics.RenderNode r0) {
            int r0 = r0.getBottom()
            return r0
    }

    public static /* bridge */ /* synthetic */ void x(android.graphics.RenderNode r0, float r1) {
            r0.setRotationZ(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void y(android.graphics.RenderNode r0, int r1) {
            r0.offsetTopAndBottom(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int z(android.graphics.RenderNode r0) {
            int r0 = r0.getWidth()
            return r0
    }
}
