package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class P {
    public static /* bridge */ /* synthetic */ int a() {
            int r0 = android.view.WindowInsets.Type.tappableElement()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.WindowInsetsController b(android.view.Window r0) {
            android.view.WindowInsetsController r0 = r0.getInsetsController()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction c() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD
            return r0
    }

    public static /* bridge */ /* synthetic */ void d(android.graphics.Outline r0, android.graphics.Path r1) {
            r0.setPath(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void e(android.view.WindowInsetsController r1) {
            r0 = 8
            r1.setSystemBarsAppearance(r0, r0)
            return
    }

    public static /* bridge */ /* synthetic */ boolean f() {
            boolean r0 = android.os.Environment.isExternalStorageManager()
            return r0
    }

    public static /* bridge */ /* synthetic */ int g() {
            int r0 = android.view.WindowInsets.Type.displayCutout()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction h() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER
            return r0
    }

    public static /* bridge */ /* synthetic */ void i(android.view.WindowInsetsController r2) {
            r0 = 0
            r1 = 8
            r2.setSystemBarsAppearance(r0, r1)
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.view.WindowInsetsController r1) {
            r0 = 16
            r1.setSystemBarsAppearance(r0, r0)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.view.WindowInsetsController r2) {
            r0 = 0
            r1 = 16
            r2.setSystemBarsAppearance(r0, r1)
            return
    }
}
