package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class q {
    public static final android.window.OnBackInvokedCallback a(kotlin.jvm.functions.Function0<r1.C0871m> r2) {
            O0.p r0 = new O0.p
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static final void b(android.view.View r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
            if (r0 == 0) goto L12
            android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
            if (r1 == 0) goto L12
            r0 = 1000000(0xf4240, float:1.401298E-39)
            android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
            r1.registerOnBackInvokedCallback(r0, r2)
        L12:
            return
    }

    public static final void c(android.view.View r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
            if (r0 == 0) goto Lf
            android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
            if (r1 == 0) goto Lf
            android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
            r1.unregisterOnBackInvokedCallback(r2)
        Lf:
            return
    }
}
