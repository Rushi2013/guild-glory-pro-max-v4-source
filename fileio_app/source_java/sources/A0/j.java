package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class j {
    public static /* bridge */ /* synthetic */ android.graphics.BlendMode A() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.HARD_LIGHT
            return r0
    }

    public static /* bridge */ /* synthetic */ void B(android.view.WindowInsets.Builder r0, android.graphics.Insets r1) {
            r0.setTappableElementInsets(r1)
            return
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendMode C() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.SOFT_LIGHT
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendMode D() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.DIFFERENCE
            return r0
    }

    public static /* bridge */ /* synthetic */ int a(android.graphics.Insets r0) {
            int r0 = r0.left
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(android.text.TextPaint r7, java.lang.CharSequence r8, int r9, int r10) {
            r4 = 0
            r6 = 2
            r2 = 0
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            int r7 = r0.getTextRunCursor(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendMode c() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.CLEAR
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets d(android.view.WindowInsets r0) {
            android.graphics.Insets r0 = r0.getTappableElementInsets()
            return r0
    }

    public static /* synthetic */ android.view.WindowInsets.Builder e() {
            android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
            r0.<init>()
            return r0
    }

    public static /* synthetic */ android.view.WindowInsets.Builder f(android.view.WindowInsets r1) {
            android.view.WindowInsets$Builder r0 = new android.view.WindowInsets$Builder
            r0.<init>(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsets g(android.view.WindowInsets.Builder r0) {
            android.view.WindowInsets r0 = r0.build()
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(O0.B r0, java.util.ArrayList r1) {
            r0.setSystemGestureExclusionRects(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void i(android.graphics.Canvas r0, int r1, android.graphics.BlendMode r2) {
            r0.drawColor(r1, r2)
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.graphics.Canvas r0, long r1) {
            r0.drawColor(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.graphics.Canvas r0, long r1, android.graphics.BlendMode r3) {
            r0.drawColor(r1, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.graphics.Canvas r0, android.graphics.RectF r1, float r2, float r3, android.graphics.RectF r4, float r5, float r6, android.graphics.Paint r7) {
            r0.drawDoubleRoundRect(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.graphics.Canvas r0, android.graphics.RectF r1, float[] r2, android.graphics.RectF r3, float[] r4, android.graphics.Paint r5) {
            r0.drawDoubleRoundRect(r1, r2, r3, r4, r5)
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.graphics.Canvas r0, android.graphics.text.MeasuredText r1, int r2, int r3, int r4, int r5, float r6, float r7, boolean r8, android.graphics.Paint r9) {
            r0.drawTextRun(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.graphics.Paint r0, java.lang.CharSequence r1, int r2, int r3, android.graphics.Rect r4) {
            r0.getTextBounds(r1, r2, r3, r4)
            return
    }

    public static /* bridge */ /* synthetic */ void p(android.view.WindowInsets.Builder r0, android.graphics.Insets r1) {
            r0.setSystemWindowInsets(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int q(android.graphics.Insets r0) {
            int r0 = r0.top
            return r0
    }

    public static /* bridge */ /* synthetic */ int r(android.text.TextPaint r7, java.lang.CharSequence r8, int r9, int r10) {
            r4 = 0
            r6 = 0
            r2 = 0
            r0 = r7
            r1 = r8
            r3 = r9
            r5 = r10
            int r7 = r0.getTextRunCursor(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendMode s() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.COLOR_BURN
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets t(android.view.WindowInsets r0) {
            android.graphics.Insets r0 = r0.getMandatorySystemGestureInsets()
            return r0
    }

    public static /* bridge */ /* synthetic */ void u(android.view.WindowInsets.Builder r0, android.graphics.Insets r1) {
            r0.setSystemGestureInsets(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int v(android.graphics.Insets r0) {
            int r0 = r0.right
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.BlendMode w() {
            android.graphics.BlendMode r0 = android.graphics.BlendMode.SRC
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Insets x(android.view.WindowInsets r0) {
            android.graphics.Insets r0 = r0.getSystemGestureInsets()
            return r0
    }

    public static /* bridge */ /* synthetic */ void y(android.view.WindowInsets.Builder r0, android.graphics.Insets r1) {
            r0.setMandatorySystemGestureInsets(r1)
            return
    }

    public static /* bridge */ /* synthetic */ int z(android.graphics.Insets r0) {
            int r0 = r0.bottom
            return r0
    }
}
