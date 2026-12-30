package V0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {
    public static java.lang.Object a(java.lang.String r1, android.os.Bundle r2) {
            java.lang.Class<e.b> r0 = e.C0307b.class
            java.lang.Object r1 = r2.getParcelable(r1, r0)
            return r1
    }

    public static java.lang.String b(android.view.accessibility.AccessibilityNodeInfo r0) {
            java.lang.String r0 = r0.getUniqueId()
            return r0
    }

    public static boolean c(android.view.accessibility.AccessibilityNodeInfo r0) {
            boolean r0 = r0.isTextSelectable()
            return r0
    }
}
