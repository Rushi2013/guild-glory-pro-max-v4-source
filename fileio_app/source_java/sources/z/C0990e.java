package z;
/* renamed from: z.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0990e {

    /* renamed from: a  reason: collision with root package name */
    public java.lang.String f8023a;

    /* renamed from: b  reason: collision with root package name */
    public z0.C1003G f8024b;

    /* renamed from: c  reason: collision with root package name */
    public E0.e f8025c;

    /* renamed from: d  reason: collision with root package name */
    public int f8026d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8027e;

    /* renamed from: f  reason: collision with root package name */
    public int f8028f;

    /* renamed from: g  reason: collision with root package name */
    public int f8029g;

    /* renamed from: h  reason: collision with root package name */
    public long f8030h;

    /* renamed from: i  reason: collision with root package name */
    public L0.b f8031i;

    /* renamed from: j  reason: collision with root package name */
    public z0.C1006a f8032j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f8033k;

    /* renamed from: l  reason: collision with root package name */
    public long f8034l;

    /* renamed from: m  reason: collision with root package name */
    public z.C0987b f8035m;

    /* renamed from: n  reason: collision with root package name */
    public z0.q f8036n;

    /* renamed from: o  reason: collision with root package name */
    public L0.k f8037o;

    /* renamed from: p  reason: collision with root package name */
    public long f8038p;

    /* renamed from: q  reason: collision with root package name */
    public int f8039q;

    /* renamed from: r  reason: collision with root package name */
    public int f8040r;

    public C0990e(java.lang.String r1, z0.C1003G r2, E0.e r3, int r4, boolean r5, int r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.f8023a = r1
            r0.f8024b = r2
            r0.f8025c = r3
            r0.f8026d = r4
            r0.f8027e = r5
            r0.f8028f = r6
            r0.f8029g = r7
            long r1 = z.AbstractC0986a.f7995a
            r0.f8030h = r1
            r1 = 0
            long r2 = i0.c.c(r1, r1)
            r0.f8034l = r2
            long r1 = F1.a.B(r1, r1, r1, r1)
            r0.f8038p = r1
            r1 = -1
            r0.f8039q = r1
            r0.f8040r = r1
            return
    }

    public final int a(int r4, L0.k r5) {
            r3 = this;
            int r0 = r3.f8039q
            int r1 = r3.f8040r
            if (r4 != r0) goto La
            r2 = -1
            if (r0 == r2) goto La
            return r1
        La:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            long r0 = F1.a.a(r1, r4, r1, r0)
            z0.a r5 = r3.b(r0, r5)
            float r5 = r5.b()
            int r5 = w.N.k(r5)
            r3.f8039q = r4
            r3.f8040r = r5
            return r5
    }

    public final z0.C1006a b(long r10, L0.k r12) {
            r9 = this;
            z0.q r12 = r9.d(r12)
            boolean r0 = r9.f8027e
            int r1 = r9.f8026d
            float r2 = r12.c()
            long r7 = Y.d.Q(r10, r0, r1, r2)
            boolean r10 = r9.f8027e
            int r11 = r9.f8026d
            int r0 = r9.f8028f
            r1 = 2
            r2 = 1
            if (r10 != 0) goto L22
            boolean r10 = i0.c.p(r11, r1)
            if (r10 == 0) goto L22
            r5 = r2
            goto L26
        L22:
            if (r0 >= r2) goto L25
            r0 = r2
        L25:
            r5 = r0
        L26:
            int r10 = r9.f8026d
            boolean r6 = i0.c.p(r10, r1)
            z0.a r10 = new z0.a
            r4 = r12
            H0.d r4 = (H0.d) r4
            r3 = r10
            r3.<init>(r4, r5, r6, r7)
            return r10
    }

    public final void c(L0.b r6) {
            r5 = this;
            L0.b r0 = r5.f8031i
            if (r6 == 0) goto L13
            int r1 = z.AbstractC0986a.f7996b
            float r1 = r6.b()
            float r2 = r6.q()
            long r1 = z.AbstractC0986a.a(r1, r2)
            goto L15
        L13:
            long r1 = z.AbstractC0986a.f7995a
        L15:
            if (r0 != 0) goto L1c
            r5.f8031i = r6
            r5.f8030h = r1
            return
        L1c:
            if (r6 == 0) goto L25
            long r3 = r5.f8030h
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            goto L44
        L25:
            r5.f8031i = r6
            r5.f8030h = r1
            r6 = 0
            r5.f8032j = r6
            r5.f8036n = r6
            r5.f8037o = r6
            r6 = -1
            r5.f8039q = r6
            r5.f8040r = r6
            r6 = 0
            long r0 = F1.a.B(r6, r6, r6, r6)
            r5.f8038p = r0
            long r0 = i0.c.c(r6, r6)
            r5.f8034l = r0
            r5.f8033k = r6
        L44:
            return
    }

    public final z0.q d(L0.k r10) {
            r9 = this;
            z0.q r0 = r9.f8036n
            if (r0 == 0) goto Le
            L0.k r1 = r9.f8037o
            if (r10 != r1) goto Le
            boolean r1 = r0.b()
            if (r1 == 0) goto L28
        Le:
            r9.f8037o = r10
            java.lang.String r3 = r9.f8023a
            z0.G r0 = r9.f8024b
            z0.G r4 = Y.h.E(r0, r10)
            L0.b r8 = r9.f8031i
            D1.i.b(r8)
            E0.e r7 = r9.f8025c
            s1.t r6 = s1.t.f7169d
            H0.d r0 = new H0.d
            r2 = r0
            r5 = r6
            r2.<init>(r3, r4, r5, r6, r7, r8)
        L28:
            r9.f8036n = r0
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphLayoutCache(paragraph="
            r0.<init>(r1)
            z0.a r1 = r6.f8032j
            if (r1 == 0) goto Le
            java.lang.String r1 = "<paragraph>"
            goto L10
        Le:
            java.lang.String r1 = "null"
        L10:
            r0.append(r1)
            java.lang.String r1 = ", lastDensity="
            r0.append(r1)
            long r1 = r6.f8030h
            int r3 = z.AbstractC0986a.f7996b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "InlineDensity(density="
            r3.<init>(r4)
            r4 = 32
            long r4 = r1 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r3.append(r4)
            java.lang.String r4 = ", fontScale="
            r3.append(r4)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r3.append(r1)
            r1 = 41
            r3.append(r1)
            java.lang.String r2 = r3.toString()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
