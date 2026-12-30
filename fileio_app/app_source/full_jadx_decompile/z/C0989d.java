package z;
/* renamed from: z.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0989d {

    /* renamed from: a  reason: collision with root package name */
    public z0.C1011f f8007a;

    /* renamed from: b  reason: collision with root package name */
    public z0.C1003G f8008b;

    /* renamed from: c  reason: collision with root package name */
    public E0.e f8009c;

    /* renamed from: d  reason: collision with root package name */
    public int f8010d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f8011e;

    /* renamed from: f  reason: collision with root package name */
    public int f8012f;

    /* renamed from: g  reason: collision with root package name */
    public int f8013g;

    /* renamed from: h  reason: collision with root package name */
    public java.util.List f8014h;

    /* renamed from: i  reason: collision with root package name */
    public z.C0987b f8015i;

    /* renamed from: j  reason: collision with root package name */
    public long f8016j;

    /* renamed from: k  reason: collision with root package name */
    public L0.b f8017k;

    /* renamed from: l  reason: collision with root package name */
    public A0.t f8018l;

    /* renamed from: m  reason: collision with root package name */
    public L0.k f8019m;

    /* renamed from: n  reason: collision with root package name */
    public z0.C1000D f8020n;

    /* renamed from: o  reason: collision with root package name */
    public int f8021o;

    /* renamed from: p  reason: collision with root package name */
    public int f8022p;

    public C0989d(z0.C1011f r1, z0.C1003G r2, E0.e r3, int r4, boolean r5, int r6, int r7, java.util.List r8) {
            r0 = this;
            r0.<init>()
            r0.f8007a = r1
            r0.f8008b = r2
            r0.f8009c = r3
            r0.f8010d = r4
            r0.f8011e = r5
            r0.f8012f = r6
            r0.f8013g = r7
            r0.f8014h = r8
            long r1 = z.AbstractC0986a.f7995a
            r0.f8016j = r1
            r1 = -1
            r0.f8021o = r1
            r0.f8022p = r1
            return
    }

    public final int a(int r4, L0.k r5) {
            r3 = this;
            int r0 = r3.f8021o
            int r1 = r3.f8022p
            if (r4 != r0) goto La
            r2 = -1
            if (r0 == r2) goto La
            return r1
        La:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            long r0 = F1.a.a(r1, r4, r1, r0)
            z0.m r5 = r3.b(r0, r5)
            float r5 = r5.f8157e
            int r5 = w.N.k(r5)
            r3.f8021o = r4
            r3.f8022p = r5
            return r5
    }

    public final z0.C1018m b(long r7, L0.k r9) {
            r6 = this;
            A0.t r1 = r6.d(r9)
            z0.m r9 = new z0.m
            boolean r0 = r6.f8011e
            int r2 = r6.f8010d
            float r3 = r1.c()
            long r2 = Y.d.Q(r7, r0, r2, r3)
            boolean r7 = r6.f8011e
            int r8 = r6.f8010d
            int r0 = r6.f8012f
            r4 = 2
            r5 = 1
            if (r7 != 0) goto L23
            boolean r7 = i0.c.p(r8, r4)
            if (r7 == 0) goto L23
            goto L27
        L23:
            if (r0 >= r5) goto L26
            r0 = r5
        L26:
            r5 = r0
        L27:
            int r7 = r6.f8010d
            boolean r7 = i0.c.p(r7, r4)
            r0 = r9
            r4 = r5
            r5 = r7
            r0.<init>(r1, r2, r4, r5)
            return r9
    }

    public final void c(L0.b r6) {
            r5 = this;
            L0.b r0 = r5.f8017k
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
            r5.f8017k = r6
            r5.f8016j = r1
            return
        L1c:
            if (r6 == 0) goto L25
            long r3 = r5.f8016j
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            goto L33
        L25:
            r5.f8017k = r6
            r5.f8016j = r1
            r6 = 0
            r5.f8018l = r6
            r5.f8020n = r6
            r6 = -1
            r5.f8022p = r6
            r5.f8021o = r6
        L33:
            return
    }

    public final A0.t d(L0.k r9) {
            r8 = this;
            A0.t r0 = r8.f8018l
            if (r0 == 0) goto Le
            L0.k r1 = r8.f8019m
            if (r9 != r1) goto Le
            boolean r1 = r0.b()
            if (r1 == 0) goto L2c
        Le:
            r8.f8019m = r9
            z0.f r3 = r8.f8007a
            z0.G r0 = r8.f8008b
            z0.G r4 = Y.h.E(r0, r9)
            L0.b r6 = r8.f8017k
            D1.i.b(r6)
            E0.e r7 = r8.f8009c
            java.util.List r9 = r8.f8014h
            if (r9 != 0) goto L25
            s1.t r9 = s1.t.f7169d
        L25:
            r5 = r9
            A0.t r0 = new A0.t
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
        L2c:
            r8.f8018l = r0
            return r0
    }

    public final z0.C1000D e(L0.k r17, long r18, z0.C1018m r20) {
            r16 = this;
            r0 = r16
            r1 = r20
            A0.t r2 = r1.f8153a
            float r2 = r2.c()
            float r3 = r1.f8156d
            float r2 = java.lang.Math.min(r2, r3)
            z0.D r3 = new z0.D
            z0.C r14 = new z0.C
            z0.f r5 = r0.f8007a
            z0.G r6 = r0.f8008b
            java.util.List r4 = r0.f8014h
            if (r4 != 0) goto L1e
            s1.t r4 = s1.t.f7169d
        L1e:
            r7 = r4
            int r8 = r0.f8012f
            boolean r9 = r0.f8011e
            int r10 = r0.f8010d
            L0.b r11 = r0.f8017k
            D1.i.b(r11)
            E0.e r13 = r0.f8009c
            r4 = r14
            r12 = r17
            r0 = r14
            r14 = r18
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            int r2 = w.N.k(r2)
            float r4 = r1.f8157e
            int r4 = w.N.k(r4)
            long r4 = i0.c.c(r2, r4)
            r6 = r18
            long r4 = F1.a.v(r6, r4)
            r3.<init>(r0, r1, r4)
            return r3
    }
}
