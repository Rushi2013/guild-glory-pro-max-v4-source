package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Runnable f3700a;

    /* renamed from: b  reason: collision with root package name */
    public final s1.j f3701b;

    /* renamed from: c  reason: collision with root package name */
    public b.x f3702c;

    /* renamed from: d  reason: collision with root package name */
    public final android.window.OnBackInvokedCallback f3703d;

    /* renamed from: e  reason: collision with root package name */
    public android.window.OnBackInvokedDispatcher f3704e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3705f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3706g;

    public F(java.lang.Runnable r6) {
            r5 = this;
            r5.<init>()
            r5.f3700a = r6
            s1.j r6 = new s1.j
            r6.<init>()
            r5.f3701b = r6
            int r6 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r6 < r0) goto L43
            r0 = 34
            if (r6 < r0) goto L35
            b.C r6 = b.C.f3693a
            b.y r0 = new b.y
            r1 = 0
            r0.<init>(r5, r1)
            b.y r1 = new b.y
            r2 = 1
            r1.<init>(r5, r2)
            b.z r2 = new b.z
            r3 = 0
            r2.<init>(r5, r3)
            b.z r3 = new b.z
            r4 = 1
            r3.<init>(r5, r4)
            android.window.OnBackInvokedCallback r6 = r6.a(r0, r1, r2, r3)
            goto L41
        L35:
            b.A r6 = b.A.f3688a
            b.z r0 = new b.z
            r1 = 2
            r0.<init>(r5, r1)
            android.window.OnBackInvokedCallback r6 = r6.a(r0)
        L41:
            r5.f3703d = r6
        L43:
            return
    }

    public final void a(androidx.lifecycle.InterfaceC0260u r10, b.x r11) {
            r9 = this;
            java.lang.String r0 = "owner"
            D1.i.e(r10, r0)
            java.lang.String r0 = "onBackPressedCallback"
            D1.i.e(r11, r0)
            androidx.lifecycle.p r10 = r10.getLifecycle()
            r0 = r10
            androidx.lifecycle.w r0 = (androidx.lifecycle.w) r0
            androidx.lifecycle.o r0 = r0.f3678c
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3667d
            if (r0 != r1) goto L18
            return
        L18:
            b.D r0 = new b.D
            r0.<init>(r9, r10, r11)
            java.util.concurrent.CopyOnWriteArrayList r10 = r11.f3743b
            r10.add(r0)
            r9.e()
            X.e r10 = new X.e
            java.lang.Class<b.F> r4 = b.F.class
            java.lang.String r5 = "updateEnabledCallbacks"
            r2 = 0
            java.lang.String r6 = "updateEnabledCallbacks()V"
            r7 = 0
            r8 = 2
            r1 = r10
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r11.f3744c = r10
            return
    }

    public final void b() {
            r4 = this;
            b.x r0 = r4.f3702c
            r1 = 0
            if (r0 != 0) goto L24
            s1.j r0 = r4.f3701b
            int r2 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r2)
        Lf:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r0.previous()
            r3 = r2
            b.x r3 = (b.x) r3
            boolean r3 = r3.f3742a
            if (r3 == 0) goto Lf
            goto L22
        L21:
            r2 = r1
        L22:
            b.x r2 = (b.x) r2
        L24:
            r4.f3702c = r1
            return
    }

    public final void c() {
            r4 = this;
            b.x r0 = r4.f3702c
            r1 = 0
            if (r0 != 0) goto L25
            s1.j r0 = r4.f3701b
            int r2 = r0.a()
            java.util.ListIterator r0 = r0.listIterator(r2)
        Lf:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r0.previous()
            r3 = r2
            b.x r3 = (b.x) r3
            boolean r3 = r3.f3742a
            if (r3 == 0) goto Lf
            goto L22
        L21:
            r2 = r1
        L22:
            r0 = r2
            b.x r0 = (b.x) r0
        L25:
            r4.f3702c = r1
            if (r0 == 0) goto L2d
            r0.a()
            return
        L2d:
            java.lang.Runnable r0 = r4.f3700a
            r0.run()
            return
    }

    public final void d(boolean r6) {
            r5 = this;
            android.window.OnBackInvokedDispatcher r0 = r5.f3704e
            android.window.OnBackInvokedCallback r1 = r5.f3703d
            if (r0 == 0) goto L23
            if (r1 == 0) goto L23
            b.A r2 = b.A.f3688a
            r3 = 0
            if (r6 == 0) goto L18
            boolean r4 = r5.f3705f
            if (r4 != 0) goto L18
            r2.b(r0, r3, r1)
            r6 = 1
            r5.f3705f = r6
            goto L23
        L18:
            if (r6 != 0) goto L23
            boolean r6 = r5.f3705f
            if (r6 == 0) goto L23
            r2.c(r0, r1)
            r5.f3705f = r3
        L23:
            return
    }

    public final void e() {
            r4 = this;
            boolean r0 = r4.f3706g
            r1 = 0
            s1.j r2 = r4.f3701b
            if (r2 == 0) goto Le
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto Le
            goto L23
        Le:
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r2.next()
            b.x r3 = (b.x) r3
            boolean r3 = r3.f3742a
            if (r3 == 0) goto L12
            r1 = 1
        L23:
            r4.f3706g = r1
            if (r1 == r0) goto L30
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto L30
            r4.d(r1)
        L30:
            return
    }
}
