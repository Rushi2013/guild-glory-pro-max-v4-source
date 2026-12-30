package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class r {
    public static /* bridge */ /* synthetic */ void A(android.graphics.RenderNode r0, float r1) {
            r0.setPivotX(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void B(android.graphics.RenderNode r1) {
            r0 = 0
            r1.setClipToBounds(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void C(android.graphics.RenderNode r0, float r1) {
            r0.setPivotY(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void D(android.graphics.RenderNode r0, float r1) {
            r0.setCameraDistance(r1)
            return
    }

    public static /* synthetic */ android.graphics.RenderNode a() {
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "graphicsLayer"
            r0.<init>(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction b() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP
            return r0
    }

    public static /* bridge */ /* synthetic */ void c(android.app.Activity r0, androidx.lifecycle.E.a r1) {
            r0.registerActivityLifecycleCallbacks(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void d(android.graphics.Canvas r0) {
            r0.enableZ()
            return
    }

    public static /* bridge */ /* synthetic */ void e(android.graphics.Paint r0, android.graphics.BlendMode r1) {
            r0.setBlendMode(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void f(android.graphics.RenderNode r0) {
            r0.discardDisplayList()
            return
    }

    public static /* bridge */ /* synthetic */ void g(android.graphics.RenderNode r0, float r1) {
            r0.setScaleY(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void h(android.graphics.RenderNode r0, android.graphics.Matrix r1) {
            r0.getMatrix(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void i(android.graphics.RenderNode r0, android.graphics.Outline r1) {
            r0.setOutline(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.graphics.RenderNode r0, boolean r1) {
            r0.setClipToOutline(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.view.Window r1) {
            r0 = 0
            r1.setStatusBarContrastEnforced(r0)
            return
    }

    public static /* bridge */ /* synthetic */ boolean l(android.graphics.RenderNode r0) {
            boolean r0 = r0.hasDisplayList()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction m() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN
            return r0
    }

    public static /* bridge */ /* synthetic */ void n(android.graphics.Canvas r0) {
            r0.disableZ()
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.graphics.RenderNode r2) {
            r0 = 1
            r1 = 0
            r2.setUseCompositingLayer(r0, r1)
            return
    }

    public static /* bridge */ /* synthetic */ void p(android.graphics.RenderNode r0, float r1) {
            r0.setAlpha(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void q(android.view.Window r1) {
            r0 = 0
            r1.setNavigationBarContrastEnforced(r0)
            return
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction r() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT
            return r0
    }

    public static /* bridge */ /* synthetic */ void s(android.graphics.RenderNode r1) {
            r0 = 1
            r1.setHasOverlappingRendering(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void t(android.graphics.RenderNode r0, float r1) {
            r0.setScaleX(r1)
            return
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction u() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT
            return r0
    }

    public static /* bridge */ /* synthetic */ void v(android.graphics.RenderNode r2) {
            r0 = 0
            r1 = 0
            r2.setUseCompositingLayer(r0, r1)
            return
    }

    public static /* bridge */ /* synthetic */ void w(android.graphics.RenderNode r0, float r1) {
            r0.setElevation(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void x(android.graphics.RenderNode r1) {
            r0 = 0
            r1.setHasOverlappingRendering(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void y(android.graphics.RenderNode r0, float r1) {
            r0.setRotationX(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void z(android.graphics.RenderNode r0) {
            r0.resetPivot()
            return
    }
}
