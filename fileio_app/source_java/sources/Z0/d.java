package Z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class d {
    public static android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction a() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION
            return r0
    }

    public static void b(android.view.accessibility.AccessibilityNodeInfo r0, android.graphics.Rect r1) {
            r0.getBoundsInWindow(r1)
            return
    }

    public static java.lang.CharSequence c(android.view.accessibility.AccessibilityNodeInfo r0) {
            java.lang.CharSequence r0 = r0.getContainerTitle()
            return r0
    }

    public static boolean d(android.view.accessibility.AccessibilityNodeInfo r0) {
            boolean r0 = r0.isAccessibilityDataSensitive()
            return r0
    }
}
