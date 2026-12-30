package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ int A() {
            int r0 = android.view.WindowInsets.Type.navigationBars()
            return r0
    }

    public static /* bridge */ /* synthetic */ int B() {
            int r0 = android.view.WindowInsets.Type.captionBar()
            return r0
    }

    public static /* bridge */ /* synthetic */ int C() {
            int r0 = android.view.WindowInsets.Type.systemGestures()
            return r0
    }

    public static /* bridge */ /* synthetic */ int D() {
            int r0 = android.view.WindowInsets.Type.mandatorySystemGestures()
            return r0
    }

    public static /* bridge */ /* synthetic */ float a(android.view.WindowInsetsAnimation r0) {
            float r0 = r0.getInterpolatedFraction()
            return r0
    }

    public static /* bridge */ /* synthetic */ int b() {
            int r0 = android.view.WindowInsets.Type.ime()
            return r0
    }

    public static /* bridge */ /* synthetic */ long c(android.view.WindowInsetsAnimation r2) {
            long r0 = r2.getDurationMillis()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets d(android.view.WindowInsets r0, int r1) {
            android.graphics.Insets r0 = r0.getInsetsIgnoringVisibility(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets e(android.view.WindowInsetsAnimation.Bounds r0) {
            android.graphics.Insets r0 = r0.getUpperBound()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsets f() {
            android.view.WindowInsets r0 = android.view.WindowInsets.CONSUMED
            return r0
    }

    public static /* synthetic */ android.view.WindowInsetsAnimation.Bounds g(android.graphics.Insets r1, android.graphics.Insets r2) {
            android.view.WindowInsetsAnimation$Bounds r0 = new android.view.WindowInsetsAnimation$Bounds
            r0.<init>(r1, r2)
            return r0
    }

    public static /* synthetic */ android.view.WindowInsetsAnimation h(int r1, android.view.animation.Interpolator r2, long r3) {
            android.view.WindowInsetsAnimation r0 = new android.view.WindowInsetsAnimation
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsetsAnimation i(java.lang.Object r0) {
            android.view.WindowInsetsAnimation r0 = (android.view.WindowInsetsAnimation) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsetsController j(android.view.View r0) {
            android.view.WindowInsetsController r0 = r0.getWindowInsetsController()
            return r0
    }

    public static /* synthetic */ void k() {
            android.view.WindowInsetsAnimation$Bounds r0 = new android.view.WindowInsetsAnimation$Bounds
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.view.View r0, Y0.B r1) {
            r0.setWindowInsetsAnimationCallback(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.view.WindowInsets.Builder r0, int r1, android.graphics.Insets r2) {
            r0.setInsets(r1, r2)
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.view.WindowInsetsAnimation r0, float r1) {
            r0.setFraction(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.view.WindowInsetsController r0, int r1) {
            r0.show(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void p(android.view.WindowInsetsController r0, Y0.WindowInsetsController$OnControllableInsetsChangedListenerC0189l r1) {
            r0.addOnControllableInsetsChangedListener(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean q(android.graphics.Canvas r0, float r1, float r2, float r3, float r4) {
            boolean r0 = r0.quickReject(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean r(android.graphics.Canvas r0, android.graphics.Path r1) {
            boolean r0 = r0.quickReject(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean s(android.graphics.Canvas r0, android.graphics.RectF r1) {
            boolean r0 = r0.quickReject(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean t(android.view.WindowInsets r0, int r1) {
            boolean r0 = r0.isVisible(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ float u(android.view.WindowInsetsAnimation r0) {
            float r0 = r0.getFraction()
            return r0
    }

    public static /* bridge */ /* synthetic */ int v() {
            int r0 = android.view.WindowInsets.Type.statusBars()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets w(android.view.WindowInsets r0, int r1) {
            android.graphics.Insets r0 = r0.getInsets(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets x(android.view.WindowInsetsAnimation.Bounds r0) {
            android.graphics.Insets r0 = r0.getLowerBound()
            return r0
    }

    public static /* bridge */ /* synthetic */ void y(android.view.WindowInsetsController r0, int r1) {
            r0.hide(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void z(android.view.WindowInsetsController r0, Y0.WindowInsetsController$OnControllableInsetsChangedListenerC0189l r1) {
            r0.removeOnControllableInsetsChangedListener(r1)
            return
    }
}
