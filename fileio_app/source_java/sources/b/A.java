package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public static final b.A f3688a = null;

    static {
            b.A r0 = new b.A
            r0.<init>()
            b.A.f3688a = r0
            return
    }

    public final android.window.OnBackInvokedCallback a(kotlin.jvm.functions.Function0<r1.C0871m> r3) {
            r2 = this;
            java.lang.String r0 = "onBackInvoked"
            D1.i.e(r3, r0)
            O0.p r0 = new O0.p
            r1 = 1
            r0.<init>(r3, r1)
            return r0
    }

    public final void b(java.lang.Object r2, int r3, java.lang.Object r4) {
            r1 = this;
            java.lang.String r0 = "dispatcher"
            D1.i.e(r2, r0)
            java.lang.String r0 = "callback"
            D1.i.e(r4, r0)
            android.window.OnBackInvokedDispatcher r2 = (android.window.OnBackInvokedDispatcher) r2
            android.window.OnBackInvokedCallback r4 = (android.window.OnBackInvokedCallback) r4
            r2.registerOnBackInvokedCallback(r3, r4)
            return
    }

    public final void c(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "dispatcher"
            D1.i.e(r2, r0)
            java.lang.String r0 = "callback"
            D1.i.e(r3, r0)
            android.window.OnBackInvokedDispatcher r2 = (android.window.OnBackInvokedDispatcher) r2
            android.window.OnBackInvokedCallback r3 = (android.window.OnBackInvokedCallback) r3
            r2.unregisterOnBackInvokedCallback(r3)
            return
    }
}
