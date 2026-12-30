package r;
/* renamed from: r.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class RunnableC0784B implements java.lang.Runnable, Y0.InterfaceC0187j, android.view.View.OnAttachStateChangeListener {

    /* renamed from: d  reason: collision with root package name */
    public android.view.WindowInsets f6421d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6422e;

    /* renamed from: f  reason: collision with root package name */
    public final r.U f6423f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6424g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6425h;

    /* renamed from: i  reason: collision with root package name */
    public Y0.S f6426i;

    public RunnableC0784B(r.U r2) {
            r1 = this;
            boolean r0 = r2.f6484r
            r0 = r0 ^ 1
            r1.<init>()
            r1.f6422e = r0
            r1.f6423f = r2
            return
    }

    public final Y0.S a(android.view.View r6, Y0.S r7) {
            r5 = this;
            r5.f6426i = r7
            r.U r0 = r5.f6423f
            r0.getClass()
            Y0.O r1 = r7.f3149a
            r2 = 8
            T0.a r3 = r1.f(r2)
            r.D r3 = r.AbstractC0787c.e(r3)
            r.S r4 = r0.f6482p
            r4.f(r3)
            boolean r3 = r5.f6424g
            if (r3 == 0) goto L26
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 != r2) goto L3a
            r6.post(r5)
            goto L3a
        L26:
            boolean r6 = r5.f6425h
            if (r6 != 0) goto L3a
            T0.a r6 = r1.f(r2)
            r.D r6 = r.AbstractC0787c.e(r6)
            r.S r1 = r0.f6483q
            r1.f(r6)
            r.U.a(r0, r7)
        L3a:
            boolean r6 = r0.f6484r
            if (r6 == 0) goto L40
            Y0.S r7 = Y0.S.f3148b
        L40:
            return r7
    }

    public final void b(Y0.E r6) {
            r5 = this;
            r0 = 0
            r5.f6424g = r0
            r5.f6425h = r0
            Y0.S r0 = r5.f6426i
            Y0.D r6 = r6.f3122a
            long r1 = r6.a()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 == 0) goto L3b
            if (r0 == 0) goto L3b
            r.U r6 = r5.f6423f
            r6.getClass()
            Y0.O r1 = r0.f3149a
            r2 = 8
            T0.a r3 = r1.f(r2)
            r.D r3 = r.AbstractC0787c.e(r3)
            r.S r4 = r6.f6483q
            r4.f(r3)
            T0.a r1 = r1.f(r2)
            r.D r1 = r.AbstractC0787c.e(r1)
            r.S r2 = r6.f6482p
            r2.f(r1)
            r.U.a(r6, r0)
        L3b:
            r6 = 0
            r5.f6426i = r6
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            r1.requestApplyInsets()
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            boolean r0 = r4.f6424g
            if (r0 == 0) goto L29
            r0 = 0
            r4.f6424g = r0
            r4.f6425h = r0
            Y0.S r0 = r4.f6426i
            if (r0 == 0) goto L29
            r.U r1 = r4.f6423f
            r1.getClass()
            Y0.O r2 = r0.f3149a
            r3 = 8
            T0.a r2 = r2.f(r3)
            r.D r2 = r.AbstractC0787c.e(r2)
            r.S r3 = r1.f6483q
            r3.f(r2)
            r.U.a(r1, r0)
            r0 = 0
            r4.f6426i = r0
        L29:
            return
    }
}
