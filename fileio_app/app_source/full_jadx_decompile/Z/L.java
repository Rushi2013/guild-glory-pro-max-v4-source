package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class L implements L0.b {

    /* renamed from: d  reason: collision with root package name */
    public int f3207d;

    /* renamed from: e  reason: collision with root package name */
    public float f3208e;

    /* renamed from: f  reason: collision with root package name */
    public float f3209f;

    /* renamed from: g  reason: collision with root package name */
    public float f3210g;

    /* renamed from: h  reason: collision with root package name */
    public float f3211h;

    /* renamed from: i  reason: collision with root package name */
    public float f3212i;

    /* renamed from: j  reason: collision with root package name */
    public float f3213j;

    /* renamed from: k  reason: collision with root package name */
    public long f3214k;

    /* renamed from: l  reason: collision with root package name */
    public long f3215l;

    /* renamed from: m  reason: collision with root package name */
    public float f3216m;

    /* renamed from: n  reason: collision with root package name */
    public float f3217n;

    /* renamed from: o  reason: collision with root package name */
    public float f3218o;

    /* renamed from: p  reason: collision with root package name */
    public float f3219p;

    /* renamed from: q  reason: collision with root package name */
    public long f3220q;

    /* renamed from: r  reason: collision with root package name */
    public Z.O f3221r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3222s;

    /* renamed from: t  reason: collision with root package name */
    public int f3223t;

    /* renamed from: u  reason: collision with root package name */
    public long f3224u;

    /* renamed from: v  reason: collision with root package name */
    public L0.b f3225v;

    /* renamed from: w  reason: collision with root package name */
    public L0.k f3226w;

    /* renamed from: x  reason: collision with root package name */
    public Z.H f3227x;

    public final void a(float r2) {
            r1 = this;
            float r0 = r1.f3210g
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.f3207d
            r0 = r0 | 4
            r1.f3207d = r0
            r1.f3210g = r2
        Lf:
            return
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            L0.b r0 = r1.f3225v
            float r0 = r0.b()
            return r0
    }

    public final void c(long r3) {
            r2 = this;
            long r0 = r2.f3214k
            boolean r0 = Z.C0218t.c(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f3207d
            r0 = r0 | 64
            r2.f3207d = r0
            r2.f3214k = r3
        L10:
            return
    }

    public final void d(boolean r2) {
            r1 = this;
            boolean r0 = r1.f3222s
            if (r0 == r2) goto Lc
            int r0 = r1.f3207d
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r1.f3207d = r0
            r1.f3222s = r2
        Lc:
            return
    }

    public final void e(float r2) {
            r1 = this;
            float r0 = r1.f3208e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.f3207d
            r0 = r0 | 1
            r1.f3207d = r0
            r1.f3208e = r2
        Lf:
            return
    }

    public final void f(float r2) {
            r1 = this;
            float r0 = r1.f3209f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.f3207d
            r0 = r0 | 2
            r1.f3207d = r0
            r1.f3209f = r2
        Lf:
            return
    }

    public final void h(float r2) {
            r1 = this;
            float r0 = r1.f3213j
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.f3207d
            r0 = r0 | 32
            r1.f3207d = r0
            r1.f3213j = r2
        Lf:
            return
    }

    public final void i(Z.O r2) {
            r1 = this;
            Z.O r0 = r1.f3221r
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L10
            int r0 = r1.f3207d
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r1.f3207d = r0
            r1.f3221r = r2
        L10:
            return
    }

    public final void l(long r3) {
            r2 = this;
            long r0 = r2.f3215l
            boolean r0 = Z.C0218t.c(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f3207d
            r0 = r0 | 128(0x80, float:1.8E-43)
            r2.f3207d = r0
            r2.f3215l = r3
        L10:
            return
    }

    public final void m(long r3) {
            r2 = this;
            long r0 = r2.f3220q
            boolean r0 = Z.T.a(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.f3207d
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r2.f3207d = r0
            r2.f3220q = r3
        L10:
            return
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            L0.b r0 = r1.f3225v
            float r0 = r0.q()
            return r0
    }
}
