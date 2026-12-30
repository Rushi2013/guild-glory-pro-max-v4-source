package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class f {
    public static android.os.Handler a(android.os.Looper r0) {
            android.os.Handler r0 = android.os.Handler.createAsync(r0)
            return r0
    }

    public static int b(java.lang.Object r0) {
            android.graphics.drawable.Icon r0 = (android.graphics.drawable.Icon) r0
            int r0 = r0.getResId()
            return r0
    }

    public static java.lang.String c(java.lang.Object r0) {
            android.graphics.drawable.Icon r0 = (android.graphics.drawable.Icon) r0
            java.lang.String r0 = r0.getResPackage()
            return r0
    }

    public static int d(android.view.DisplayCutout r0) {
            int r0 = r0.getSafeInsetBottom()
            return r0
    }

    public static int e(android.view.DisplayCutout r0) {
            int r0 = r0.getSafeInsetLeft()
            return r0
    }

    public static int f(android.view.DisplayCutout r0) {
            int r0 = r0.getSafeInsetRight()
            return r0
    }

    public static int g(android.view.DisplayCutout r0) {
            int r0 = r0.getSafeInsetTop()
            return r0
    }

    public static int h(java.lang.Object r0) {
            android.graphics.drawable.Icon r0 = (android.graphics.drawable.Icon) r0
            int r0 = r0.getType()
            return r0
    }

    public static android.net.Uri i(java.lang.Object r0) {
            android.graphics.drawable.Icon r0 = (android.graphics.drawable.Icon) r0
            android.net.Uri r0 = r0.getUri()
            return r0
    }

    public static void j(android.app.Notification.Action.Builder r1) {
            r0 = 0
            r1.setSemanticAction(r0)
            return
    }
}
