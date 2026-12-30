package c0;
/* renamed from: c0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0289b {

    /* renamed from: a  reason: collision with root package name */
    public final c0.InterfaceC0291d f3784a;

    /* renamed from: b  reason: collision with root package name */
    public L0.b f3785b;

    /* renamed from: c  reason: collision with root package name */
    public L0.k f3786c;

    /* renamed from: d  reason: collision with root package name */
    public D1.j f3787d;

    /* renamed from: e  reason: collision with root package name */
    public final A.h0 f3788e;

    /* renamed from: f  reason: collision with root package name */
    public android.graphics.Outline f3789f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3790g;

    /* renamed from: h  reason: collision with root package name */
    public long f3791h;

    /* renamed from: i  reason: collision with root package name */
    public long f3792i;

    /* renamed from: j  reason: collision with root package name */
    public float f3793j;

    /* renamed from: k  reason: collision with root package name */
    public Z.H f3794k;

    /* renamed from: l  reason: collision with root package name */
    public Z.C0208i f3795l;

    /* renamed from: m  reason: collision with root package name */
    public Z.C0208i f3796m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f3797n;

    /* renamed from: o  reason: collision with root package name */
    public Z.C0206g f3798o;

    /* renamed from: p  reason: collision with root package name */
    public int f3799p;

    /* renamed from: q  reason: collision with root package name */
    public final C.F f3800q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3801r;

    /* renamed from: s  reason: collision with root package name */
    public long f3802s;

    /* renamed from: t  reason: collision with root package name */
    public long f3803t;

    /* renamed from: u  reason: collision with root package name */
    public long f3804u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3805v;

    /* renamed from: w  reason: collision with root package name */
    public android.graphics.RectF f3806w;

    static {
            int r0 = c0.AbstractC0297j.f3884a
            int r0 = c0.AbstractC0297j.f3884a
            return
    }

    public C0289b(c0.InterfaceC0291d r6) {
            r5 = this;
            r5.<init>()
            r5.f3784a = r6
            L0.c r0 = b0.AbstractC0274c.f3757a
            r5.f3785b = r0
            L0.k r0 = L0.k.f1917d
            r5.f3786c = r0
            c0.a r0 = c0.C0288a.f3781f
            r5.f3787d = r0
            A.h0 r0 = new A.h0
            r1 = 13
            r0.<init>(r1, r5)
            r5.f3788e = r0
            r0 = 1
            r5.f3790g = r0
            r0 = 0
            r5.f3791h = r0
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r5.f3792i = r2
            C.F r4 = new C.F
            r4.<init>()
            r5.f3800q = r4
            r4 = 0
            r6.K(r4)
            r5.f3802s = r0
            r5.f3803t = r0
            r5.f3804u = r2
            return
    }

    public final void a() {
            r13 = this;
            boolean r0 = r13.f3790g
            r1 = 0
            if (r0 == 0) goto L126
            boolean r0 = r13.f3805v
            c0.d r2 = r13.f3784a
            r3 = 0
            if (r0 != 0) goto L20
            float r0 = r2.A()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L16
            goto L20
        L16:
            r2.K(r1)
            r4 = 0
            r2.B(r3, r4)
            goto L126
        L20:
            Z.i r0 = r13.f3795l
            if (r0 == 0) goto La6
            android.graphics.RectF r4 = r13.f3806w
            if (r4 != 0) goto L2f
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r13.f3806w = r4
        L2f:
            android.graphics.Path r5 = r0.f3271a
            r5.computeBounds(r4, r1)
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 28
            r8 = 1
            if (r6 > r7) goto L4d
            boolean r7 = r5.isConvex()
            if (r7 == 0) goto L42
            goto L4d
        L42:
            android.graphics.Outline r5 = r13.f3789f
            if (r5 == 0) goto L49
            r5.setEmpty()
        L49:
            r13.f3797n = r8
            r7 = r3
            goto L6c
        L4d:
            android.graphics.Outline r7 = r13.f3789f
            if (r7 != 0) goto L58
            android.graphics.Outline r7 = new android.graphics.Outline
            r7.<init>()
            r13.f3789f = r7
        L58:
            r9 = 30
            if (r6 < r9) goto L62
            c0.k r5 = c0.k.f3885a
            r5.a(r7, r0)
            goto L65
        L62:
            r7.setConvexPath(r5)
        L65:
            boolean r5 = r7.canClip()
            r5 = r5 ^ r8
            r13.f3797n = r5
        L6c:
            r13.f3795l = r0
            if (r7 == 0) goto L78
            float r0 = r2.a()
            r7.setAlpha(r0)
            r3 = r7
        L78:
            float r0 = r4.width()
            int r0 = java.lang.Math.round(r0)
            float r4 = r4.height()
            int r4 = java.lang.Math.round(r4)
            long r4 = i0.c.c(r0, r4)
            r2.B(r3, r4)
            boolean r0 = r13.f3797n
            if (r0 == 0) goto L9f
            boolean r0 = r13.f3805v
            if (r0 == 0) goto L9f
            r2.K(r1)
            r2.o()
            goto L126
        L9f:
            boolean r0 = r13.f3805v
            r2.K(r0)
            goto L126
        La6:
            boolean r0 = r13.f3805v
            r2.K(r0)
            android.graphics.Outline r0 = r13.f3789f
            if (r0 != 0) goto Lb6
            android.graphics.Outline r0 = new android.graphics.Outline
            r0.<init>()
            r13.f3789f = r0
        Lb6:
            long r3 = r13.f3803t
            long r3 = i0.c.I(r3)
            long r5 = r13.f3791h
            long r7 = r13.f3792i
            r9 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 != 0) goto Lcb
            r9 = r3
            goto Lcc
        Lcb:
            r9 = r7
        Lcc:
            float r3 = Y.c.d(r5)
            int r4 = java.lang.Math.round(r3)
            float r3 = Y.c.e(r5)
            int r7 = java.lang.Math.round(r3)
            float r3 = Y.c.d(r5)
            float r8 = Y.i.d(r9)
            float r8 = r8 + r3
            int r8 = java.lang.Math.round(r8)
            float r3 = Y.c.e(r5)
            float r5 = Y.i.b(r9)
            float r5 = r5 + r3
            int r11 = java.lang.Math.round(r5)
            float r12 = r13.f3793j
            r3 = r0
            r5 = r7
            r6 = r8
            r7 = r11
            r8 = r12
            r3.setRoundRect(r4, r5, r6, r7, r8)
            float r3 = r2.a()
            r0.setAlpha(r3)
            float r3 = Y.i.d(r9)
            int r3 = java.lang.Math.round(r3)
            float r4 = Y.i.b(r9)
            int r4 = java.lang.Math.round(r4)
            long r5 = (long) r3
            r3 = 32
            long r5 = r5 << r3
            long r3 = (long) r4
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            long r3 = r3 | r5
            r2.B(r0, r3)
        L126:
            r13.f3790g = r1
            return
    }

    public final void b() {
            r15 = this;
            boolean r0 = r15.f3801r
            if (r0 == 0) goto L69
            int r0 = r15.f3799p
            if (r0 != 0) goto L69
            C.F r0 = r15.f3800q
            java.lang.Object r1 = r0.f332b
            c0.b r1 = (c0.C0289b) r1
            if (r1 == 0) goto L16
            r1.d()
            r1 = 0
            r0.f332b = r1
        L16:
            java.lang.Object r0 = r0.f334d
            j.C r0 = (j.C) r0
            if (r0 == 0) goto L64
            java.lang.Object[] r1 = r0.f4237b
            long[] r2 = r0.f4236a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L61
            r4 = 0
            r5 = r4
        L27:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L5c
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L41:
            if (r10 >= r8) goto L5a
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L56
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            c0.b r11 = (c0.C0289b) r11
            r11.d()
        L56:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L41
        L5a:
            if (r8 != r9) goto L61
        L5c:
            if (r5 == r3) goto L61
            int r5 = r5 + 1
            goto L27
        L61:
            r0.b()
        L64:
            c0.d r0 = r15.f3784a
            r0.o()
        L69:
            return
    }

    public final Z.H c() {
            r18 = this;
            r0 = r18
            Z.H r1 = r0.f3794k
            Z.i r2 = r0.f3795l
            if (r1 == 0) goto L9
            goto L72
        L9:
            if (r2 == 0) goto L13
            Z.E r1 = new Z.E
            r1.<init>(r2)
            r0.f3794k = r1
            goto L72
        L13:
            long r1 = r0.f3803t
            long r1 = i0.c.I(r1)
            long r3 = r0.f3791h
            long r5 = r0.f3792i
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 != 0) goto L27
            goto L28
        L27:
            r1 = r5
        L28:
            float r6 = Y.c.d(r3)
            float r7 = Y.c.e(r3)
            float r3 = Y.i.d(r1)
            float r8 = r3 + r6
            float r1 = Y.i.b(r1)
            float r9 = r1 + r7
            float r1 = r0.f3793j
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L66
            Z.G r2 = new Z.G
            long r3 = a.AbstractC0220a.a(r1, r1)
            float r1 = Y.a.b(r3)
            float r3 = Y.a.c(r3)
            long r16 = a.AbstractC0220a.a(r1, r3)
            Y.g r1 = new Y.g
            r5 = r1
            r10 = r16
            r12 = r16
            r14 = r16
            r5.<init>(r6, r7, r8, r9, r10, r12, r14, r16)
            r2.<init>(r1)
            r1 = r2
            goto L70
        L66:
            Z.F r1 = new Z.F
            Y.e r2 = new Y.e
            r2.<init>(r6, r7, r8, r9)
            r1.<init>(r2)
        L70:
            r0.f3794k = r1
        L72:
            return r1
    }

    public final void d() {
            r1 = this;
            int r0 = r1.f3799p
            int r0 = r0 + (-1)
            r1.f3799p = r0
            r1.b()
            return
    }

    public final void e() {
            r17 = this;
            r0 = r17
            r1 = 1
            C.F r2 = r0.f3800q
            java.lang.Object r3 = r2.f332b
            c0.b r3 = (c0.C0289b) r3
            r2.f333c = r3
            java.lang.Object r3 = r2.f334d
            j.C r3 = (j.C) r3
            if (r3 == 0) goto L2c
            boolean r4 = r3.h()
            if (r4 == 0) goto L2c
            java.lang.Object r4 = r2.f335e
            j.C r4 = (j.C) r4
            if (r4 != 0) goto L26
            int r4 = j.G.f4244a
            j.C r4 = new j.C
            r4.<init>()
            r2.f335e = r4
        L26:
            r4.i(r3)
            r3.b()
        L2c:
            r2.f331a = r1
            L0.b r3 = r0.f3785b
            L0.k r4 = r0.f3786c
            A.h0 r5 = r0.f3788e
            c0.d r6 = r0.f3784a
            r6.F(r3, r4, r0, r5)
            r3 = 0
            r2.f331a = r3
            java.lang.Object r4 = r2.f333c
            c0.b r4 = (c0.C0289b) r4
            if (r4 == 0) goto L45
            r4.d()
        L45:
            java.lang.Object r2 = r2.f335e
            j.C r2 = (j.C) r2
            if (r2 == 0) goto L96
            boolean r4 = r2.h()
            if (r4 == 0) goto L96
            java.lang.Object[] r4 = r2.f4237b
            long[] r5 = r2.f4236a
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L93
            r7 = r3
        L5b:
            r8 = r5[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L8f
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L75:
            if (r12 >= r10) goto L8d
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L8a
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            c0.b r13 = (c0.C0289b) r13
            r13.d()
        L8a:
            long r8 = r8 >> r11
            int r12 = r12 + r1
            goto L75
        L8d:
            if (r10 != r11) goto L93
        L8f:
            if (r7 == r6) goto L93
            int r7 = r7 + r1
            goto L5b
        L93:
            r2.b()
        L96:
            return
    }

    public final void f(long r3, long r5, float r7) {
            r2 = this;
            long r0 = r2.f3791h
            boolean r0 = Y.c.b(r0, r3)
            if (r0 == 0) goto L1a
            long r0 = r2.f3792i
            boolean r0 = Y.i.a(r0, r5)
            if (r0 == 0) goto L1a
            float r0 = r2.f3793j
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L1a
            Z.i r0 = r2.f3795l
            if (r0 == 0) goto L2e
        L1a:
            r0 = 0
            r2.f3794k = r0
            r2.f3795l = r0
            r0 = 1
            r2.f3790g = r0
            r0 = 0
            r2.f3797n = r0
            r2.f3791h = r3
            r2.f3792i = r5
            r2.f3793j = r7
            r2.a()
        L2e:
            return
    }
}
