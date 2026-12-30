package Y0;
/* renamed from: Y0.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class View$OnApplyWindowInsetsListenerC0192o implements android.view.View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public Y0.S f3173a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ android.view.View f3174b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Y0.InterfaceC0187j f3175c;

    public View$OnApplyWindowInsetsListenerC0192o(android.view.View r1, Y0.InterfaceC0187j r2) {
            r0 = this;
            r0.f3174b = r1
            r0.f3175c = r2
            r0.<init>()
            r1 = 0
            r0.f3173a = r1
            return
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public android.view.WindowInsets onApplyWindowInsets(android.view.View r6, android.view.WindowInsets r7) {
            r5 = this;
            Y0.S r0 = Y0.S.b(r6, r7)
            int r1 = android.os.Build.VERSION.SDK_INT
            Y0.j r2 = r5.f3175c
            r3 = 30
            if (r1 >= r3) goto L24
            android.view.View r4 = r5.f3174b
            Y0.AbstractC0193p.a(r7, r4)
            Y0.S r7 = r5.f3173a
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L24
            r.B r2 = (r.RunnableC0784B) r2
            Y0.S r6 = r2.a(r6, r0)
            android.view.WindowInsets r6 = r6.a()
            return r6
        L24:
            r5.f3173a = r0
            r.B r2 = (r.RunnableC0784B) r2
            Y0.S r7 = r2.a(r6, r0)
            if (r1 < r3) goto L33
            android.view.WindowInsets r6 = r7.a()
            return r6
        L33:
            int r0 = Y0.AbstractC0197u.f3180a
            Y0.AbstractC0191n.a(r6)
            android.view.WindowInsets r6 = r7.a()
            return r6
    }
}
