package u0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h {
    public static android.os.Bundle a(android.view.ViewStructure r0) {
            android.os.Bundle r0 = r0.getExtras()
            return r0
    }

    public static void b(android.view.ViewStructure r0, java.lang.String r1) {
            r0.setClassName(r1)
            return
    }

    public static void c(android.view.ViewStructure r0, java.lang.CharSequence r1) {
            r0.setContentDescription(r1)
            return
    }

    public static void d(android.view.ViewStructure r0, int r1, int r2, int r3, int r4, int r5, int r6) {
            r0.setDimens(r1, r2, r3, r4, r5, r6)
            return
    }

    public static void e(android.view.ViewStructure r0, java.lang.CharSequence r1) {
            r0.setText(r1)
            return
    }

    public static void f(android.view.ViewStructure r0, float r1, int r2, int r3, int r4) {
            r0.setTextStyle(r1, r2, r3, r4)
            return
    }
}
