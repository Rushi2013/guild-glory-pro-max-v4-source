package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U {

    /* renamed from: u  reason: collision with root package name */
    public static final java.util.WeakHashMap f6466u = null;

    /* renamed from: a  reason: collision with root package name */
    public final r.C0785a f6467a;

    /* renamed from: b  reason: collision with root package name */
    public final r.C0785a f6468b;

    /* renamed from: c  reason: collision with root package name */
    public final r.C0785a f6469c;

    /* renamed from: d  reason: collision with root package name */
    public final r.C0785a f6470d;

    /* renamed from: e  reason: collision with root package name */
    public final r.C0785a f6471e;

    /* renamed from: f  reason: collision with root package name */
    public final r.C0785a f6472f;

    /* renamed from: g  reason: collision with root package name */
    public final r.C0785a f6473g;

    /* renamed from: h  reason: collision with root package name */
    public final r.C0785a f6474h;

    /* renamed from: i  reason: collision with root package name */
    public final r.C0785a f6475i;

    /* renamed from: j  reason: collision with root package name */
    public final r.S f6476j;

    /* renamed from: k  reason: collision with root package name */
    public final r.S f6477k;

    /* renamed from: l  reason: collision with root package name */
    public final r.S f6478l;

    /* renamed from: m  reason: collision with root package name */
    public final r.S f6479m;

    /* renamed from: n  reason: collision with root package name */
    public final r.S f6480n;

    /* renamed from: o  reason: collision with root package name */
    public final r.S f6481o;

    /* renamed from: p  reason: collision with root package name */
    public final r.S f6482p;

    /* renamed from: q  reason: collision with root package name */
    public final r.S f6483q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f6484r;

    /* renamed from: s  reason: collision with root package name */
    public int f6485s;

    /* renamed from: t  reason: collision with root package name */
    public final r.RunnableC0784B f6486t;

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r.U.f6466u = r0
            return
    }

    public U(android.view.View r17) {
            r16 = this;
            r0 = r16
            r16.<init>()
            java.lang.String r1 = "captionBar"
            r2 = 4
            r.a r1 = r.C0786b.c(r1, r2)
            r0.f6467a = r1
            r1 = 128(0x80, float:1.8E-43)
            java.lang.String r3 = "displayCutout"
            r.a r1 = r.C0786b.c(r3, r1)
            r0.f6468b = r1
            java.lang.String r3 = "ime"
            r4 = 8
            r.a r3 = r.C0786b.c(r3, r4)
            r0.f6469c = r3
            r5 = 32
            java.lang.String r6 = "mandatorySystemGestures"
            r.a r5 = r.C0786b.c(r6, r5)
            r0.f6470d = r5
            java.lang.String r6 = "navigationBars"
            r7 = 2
            r.a r6 = r.C0786b.c(r6, r7)
            r0.f6471e = r6
            java.lang.String r6 = "statusBars"
            r8 = 1
            r.a r6 = r.C0786b.c(r6, r8)
            r0.f6472f = r6
            java.lang.String r6 = "systemBars"
            r9 = 7
            r.a r6 = r.C0786b.c(r6, r9)
            r0.f6473g = r6
            r10 = 16
            java.lang.String r11 = "systemGestures"
            r.a r10 = r.C0786b.c(r11, r10)
            r0.f6474h = r10
            java.lang.String r11 = "tappableElement"
            r12 = 64
            r.a r11 = r.C0786b.c(r11, r12)
            r0.f6475i = r11
            T0.a r13 = T0.a.f2888e
            r.S r14 = new r.S
            r.D r13 = r.AbstractC0787c.e(r13)
            java.lang.String r15 = "waterfall"
            r14.<init>(r13, r15)
            r0.f6476j = r14
            r.P r13 = new r.P
            r13.<init>(r6, r3)
            r.P r3 = new r.P
            r3.<init>(r13, r1)
            r.P r1 = new r.P
            r1.<init>(r11, r5)
            r.P r3 = new r.P
            r3.<init>(r1, r10)
            r.P r1 = new r.P
            r1.<init>(r3, r14)
            java.lang.String r1 = "captionBarIgnoringVisibility"
            r.S r1 = r.C0786b.d(r1, r2)
            r0.f6477k = r1
            java.lang.String r1 = "navigationBarsIgnoringVisibility"
            r.S r1 = r.C0786b.d(r1, r7)
            r0.f6478l = r1
            java.lang.String r1 = "statusBarsIgnoringVisibility"
            r.S r1 = r.C0786b.d(r1, r8)
            r0.f6479m = r1
            java.lang.String r1 = "systemBarsIgnoringVisibility"
            r.S r1 = r.C0786b.d(r1, r9)
            r0.f6480n = r1
            java.lang.String r1 = "tappableElementIgnoringVisibility"
            r.S r1 = r.C0786b.d(r1, r12)
            r0.f6481o = r1
            java.lang.String r1 = "imeAnimationTarget"
            r.S r1 = r.C0786b.d(r1, r4)
            r0.f6482p = r1
            java.lang.String r1 = "imeAnimationSource"
            r.S r1 = r.C0786b.d(r1, r4)
            r0.f6483q = r1
            android.view.ViewParent r1 = r17.getParent()
            boolean r2 = r1 instanceof android.view.View
            r3 = 0
            if (r2 == 0) goto Lc7
            android.view.View r1 = (android.view.View) r1
            goto Lc8
        Lc7:
            r1 = r3
        Lc8:
            if (r1 == 0) goto Ld2
            r2 = 2131034155(0x7f05002b, float:1.767882E38)
            java.lang.Object r1 = r1.getTag(r2)
            goto Ld3
        Ld2:
            r1 = r3
        Ld3:
            boolean r2 = r1 instanceof java.lang.Boolean
            if (r2 == 0) goto Lda
            r3 = r1
            java.lang.Boolean r3 = (java.lang.Boolean) r3
        Lda:
            if (r3 == 0) goto Le0
            boolean r8 = r3.booleanValue()
        Le0:
            r0.f6484r = r8
            r.B r1 = new r.B
            r1.<init>(r0)
            r0.f6486t = r1
            return
    }

    public static void a(r.U r5, Y0.S r6) {
            r.a r0 = r5.f6467a
            r1 = 0
            r0.f(r6, r1)
            r.a r0 = r5.f6469c
            r0.f(r6, r1)
            r.a r0 = r5.f6468b
            r0.f(r6, r1)
            r.a r0 = r5.f6471e
            r0.f(r6, r1)
            r.a r0 = r5.f6472f
            r0.f(r6, r1)
            r.a r0 = r5.f6473g
            r0.f(r6, r1)
            r.a r0 = r5.f6474h
            r0.f(r6, r1)
            r.a r0 = r5.f6475i
            r0.f(r6, r1)
            r.a r0 = r5.f6470d
            r0.f(r6, r1)
            r.S r0 = r5.f6477k
            Y0.O r2 = r6.f3149a
            r3 = 4
            T0.a r2 = r2.g(r3)
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.f(r2)
            r.S r0 = r5.f6478l
            Y0.O r2 = r6.f3149a
            r3 = 2
            T0.a r2 = r2.g(r3)
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.f(r2)
            r.S r0 = r5.f6479m
            Y0.O r2 = r6.f3149a
            r3 = 1
            T0.a r2 = r2.g(r3)
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.f(r2)
            r.S r0 = r5.f6480n
            Y0.O r2 = r6.f3149a
            r4 = 7
            T0.a r2 = r2.g(r4)
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.f(r2)
            r.S r0 = r5.f6481o
            Y0.O r2 = r6.f3149a
            r4 = 64
            T0.a r2 = r2.g(r4)
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.f(r2)
            Y0.O r6 = r6.f3149a
            Y0.c r6 = r6.e()
            if (r6 == 0) goto La3
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L98
            android.view.DisplayCutout r6 = r6.f3157a
            android.graphics.Insets r6 = U0.a.d(r6)
            T0.a r6 = T0.a.c(r6)
            goto L9a
        L98:
            T0.a r6 = T0.a.f2888e
        L9a:
            r.S r5 = r5.f6476j
            r.D r6 = r.AbstractC0787c.e(r6)
            r5.f(r6)
        La3:
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            java.util.concurrent.atomic.AtomicReference r6 = Q.p.f2656i     // Catch: java.lang.Throwable -> Lba
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> Lba
            Q.c r6 = (Q.C0176c) r6     // Catch: java.lang.Throwable -> Lba
            j.C r6 = r6.f2611h     // Catch: java.lang.Throwable -> Lba
            if (r6 == 0) goto Lbc
            boolean r6 = r6.h()     // Catch: java.lang.Throwable -> Lba
            if (r6 != r3) goto Lbc
            r1 = r3
            goto Lbc
        Lba:
            r6 = move-exception
            goto Lc3
        Lbc:
            monitor-exit(r5)
            if (r1 == 0) goto Lc2
            Q.p.a()
        Lc2:
            return
        Lc3:
            monitor-exit(r5)
            throw r6
    }
}
