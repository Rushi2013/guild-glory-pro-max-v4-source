package Y0;
/* renamed from: Y0.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0193p {
    public static void a(android.view.WindowInsets r1, android.view.View r2) {
            r0 = 2131034190(0x7f05004e, float:1.767889E38)
            java.lang.Object r0 = r2.getTag(r0)
            android.view.View$OnApplyWindowInsetsListener r0 = (android.view.View.OnApplyWindowInsetsListener) r0
            if (r0 == 0) goto Le
            r0.onApplyWindowInsets(r2, r1)
        Le:
            return
    }

    public static void b(android.view.View r2, Y0.InterfaceC0187j r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 >= r1) goto Lc
            r0 = 2131034182(0x7f050046, float:1.7678874E38)
            r2.setTag(r0, r3)
        Lc:
            if (r3 != 0) goto L1b
            r3 = 2131034190(0x7f05004e, float:1.767889E38)
            java.lang.Object r3 = r2.getTag(r3)
            android.view.View$OnApplyWindowInsetsListener r3 = (android.view.View.OnApplyWindowInsetsListener) r3
            r2.setOnApplyWindowInsetsListener(r3)
            return
        L1b:
            Y0.o r0 = new Y0.o
            r0.<init>(r2, r3)
            r2.setOnApplyWindowInsetsListener(r0)
            return
    }
}
