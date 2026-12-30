package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class e {
    public static android.app.Notification.Builder a(android.content.ContextWrapper r1, java.lang.String r2) {
            android.app.Notification$Builder r0 = new android.app.Notification$Builder
            r0.<init>(r1, r2)
            return r0
    }

    public static android.graphics.drawable.Icon b(android.graphics.Bitmap r0) {
            android.graphics.drawable.Icon r0 = android.graphics.drawable.Icon.createWithAdaptiveBitmap(r0)
            return r0
    }

    public static float c(android.view.ViewConfiguration r0) {
            float r0 = r0.getScaledHorizontalScrollFactor()
            return r0
    }

    public static float d(android.view.ViewConfiguration r0) {
            float r0 = r0.getScaledVerticalScrollFactor()
            return r0
    }

    public static void e(android.app.Notification.Builder r1) {
            r0 = 0
            r1.setBadgeIconType(r0)
            return
    }

    public static void f(android.app.Notification.Builder r1) {
            r0 = 0
            r1.setGroupAlertBehavior(r0)
            return
    }

    public static void g(android.app.Notification.Builder r1) {
            r0 = 0
            r1.setSettingsText(r0)
            return
    }

    public static void h(android.app.Notification.Builder r1) {
            r0 = 0
            r1.setShortcutId(r0)
            return
    }

    public static void i(android.app.Notification.Builder r2) {
            r0 = 0
            r2.setTimeoutAfter(r0)
            return
    }

    public static void j(android.app.Application r0, android.content.Intent r1) {
            r0.startForegroundService(r1)
            return
    }
}
