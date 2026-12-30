package Q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g {
    public static android.graphics.Insets a(int r0, int r1, int r2, int r3) {
            android.graphics.Insets r0 = android.graphics.Insets.of(r0, r1, r2, r3)
            return r0
    }

    public static void b(android.app.Notification.Builder r0, boolean r1) {
            r0.setAllowSystemGeneratedContextualActions(r1)
            return
    }

    public static void c(android.app.Notification.Builder r1) {
            r0 = 0
            r1.setBubbleMetadata(r0)
            return
    }

    public static void d(android.app.Notification.Action.Builder r1) {
            r0 = 0
            r1.setContextual(r0)
            return
    }
}
