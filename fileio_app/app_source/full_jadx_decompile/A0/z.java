package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class z {
    public static /* bridge */ /* synthetic */ int a(android.view.DisplayCutout r0) {
            int r0 = r0.hashCode()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Typeface b(android.graphics.Typeface r0, int r1, boolean r2) {
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.os.Handler c(android.os.Looper r0) {
            android.os.Handler r0 = android.os.Handler.createAsync(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.DisplayCutout d(android.view.WindowInsets r0) {
            android.view.DisplayCutout r0 = r0.getDisplayCutout()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsets e(android.view.WindowInsets r0) {
            android.view.WindowInsets r0 = r0.consumeDisplayCutout()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction f() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.CharSequence g(android.view.accessibility.AccessibilityNodeInfo r0) {
            java.lang.CharSequence r0 = r0.getTooltipText()
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(android.text.StaticLayout.Builder r0, boolean r1) {
            r0.setUseLineSpacingFromFallbacks(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void i(android.view.View r0) {
            r0.resetPivot()
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.view.View r0, int r1) {
            r0.setOutlineSpotShadowColor(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.view.WindowManager.LayoutParams r1) {
            r0 = 1
            r1.layoutInDisplayCutoutMode = r0
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.view.accessibility.AccessibilityNodeInfo r0, java.lang.CharSequence r1) {
            r0.setPaneTitle(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.view.accessibility.AccessibilityNodeInfo r0, boolean r1) {
            r0.setScreenReaderFocusable(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean n(java.lang.CharSequence r0) {
            boolean r0 = r0 instanceof android.text.PrecomputedText
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction o() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP
            return r0
    }

    public static /* bridge */ /* synthetic */ void p(android.view.View r0, int r1) {
            r0.setOutlineAmbientShadowColor(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void q(android.view.WindowManager.LayoutParams r1) {
            r0 = 3
            r1.layoutInDisplayCutoutMode = r0
            return
    }

    public static /* bridge */ /* synthetic */ void r(android.view.accessibility.AccessibilityNodeInfo r0, boolean r1) {
            r0.setHeading(r1)
            return
    }
}
