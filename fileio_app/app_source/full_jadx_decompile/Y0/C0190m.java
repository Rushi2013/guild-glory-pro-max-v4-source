package Y0;
/* renamed from: Y0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0190m extends A.Z {

    /* renamed from: f  reason: collision with root package name */
    public android.view.View f3172f;

    @Override // A.Z
    public final void A() {
            r3 = this;
            android.view.View r0 = r3.f3172f
            if (r0 == 0) goto L19
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 >= r2) goto L19
            android.content.Context r1 = r0.getContext()
            java.lang.String r2 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            r1.isActive()
        L19:
            if (r0 == 0) goto L20
            android.view.WindowInsetsController r0 = A0.l.j(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L2a
            int r1 = A0.l.b()
            A0.l.o(r0, r1)
        L2a:
            super.A()
            return
    }

    @Override // A.Z
    public final void s() {
            r6 = this;
            android.view.View r0 = r6.f3172f
            if (r0 == 0) goto L9
            android.view.WindowInsetsController r1 = A0.l.j(r0)
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L40
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            Y0.l r4 = new Y0.l
            r4.<init>(r2)
            A0.l.p(r1, r4)
            boolean r2 = r2.get()
            if (r2 != 0) goto L35
            if (r0 == 0) goto L35
            android.content.Context r2 = r0.getContext()
            java.lang.String r5 = "input_method"
            java.lang.Object r2 = r2.getSystemService(r5)
            android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
            android.os.IBinder r0 = r0.getWindowToken()
            r2.hideSoftInputFromWindow(r0, r3)
        L35:
            A0.l.z(r1, r4)
            int r0 = A0.l.b()
            A0.l.y(r1, r0)
            goto L43
        L40:
            super.s()
        L43:
            return
    }
}
