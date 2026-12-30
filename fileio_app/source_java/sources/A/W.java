package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f67a;

    /* renamed from: b  reason: collision with root package name */
    public final long f68b;

    /* renamed from: c  reason: collision with root package name */
    public final z0.C1000D f69c;

    /* renamed from: d  reason: collision with root package name */
    public final D.N f70d;

    /* renamed from: e  reason: collision with root package name */
    public final A.k0 f71e;

    /* renamed from: f  reason: collision with root package name */
    public long f72f;

    /* renamed from: g  reason: collision with root package name */
    public final z0.C1011f f73g;

    /* renamed from: h  reason: collision with root package name */
    public final F0.y f74h;

    /* renamed from: i  reason: collision with root package name */
    public final w.p0 f75i;

    public W(F0.y r5, D.N r6, w.p0 r7, A.k0 r8) {
            r4 = this;
            z0.f r0 = r5.f1289a
            if (r7 == 0) goto L7
            z0.D r1 = r7.f7642a
            goto L8
        L7:
            r1 = 0
        L8:
            long r2 = r5.f1290b
            r4.<init>()
            r4.f67a = r0
            r4.f68b = r2
            r4.f69c = r1
            r4.f70d = r6
            r4.f71e = r8
            r4.f72f = r2
            r4.f73g = r0
            r4.f74h = r5
            r4.f75i = r7
            return
    }

    public final java.util.List a(kotlin.jvm.functions.Function1 r6) {
            r5 = this;
            r0 = 0
            long r1 = r5.f72f
            boolean r1 = z0.C1002F.b(r1)
            if (r1 == 0) goto L18
            java.lang.Object r6 = r6.invoke(r5)
            F0.i r6 = (F0.i) r6
            if (r6 == 0) goto L16
            java.util.List r6 = Y.f.v(r6)
            goto L3c
        L16:
            r6 = 0
            goto L3c
        L18:
            F0.a r6 = new F0.a
            java.lang.String r1 = ""
            r6.<init>(r1, r0)
            F0.x r1 = new F0.x
            long r2 = r5.f72f
            int r2 = z0.C1002F.e(r2)
            long r3 = r5.f72f
            int r3 = z0.C1002F.e(r3)
            r1.<init>(r2, r3)
            r2 = 2
            F0.i[] r2 = new F0.i[r2]
            r2[r0] = r6
            r6 = 1
            r2[r6] = r1
            java.util.List r6 = s1.m.H(r2)
        L3c:
            return r6
    }

    public final java.lang.Integer b() {
            r4 = this;
            z0.D r0 = r4.f69c
            if (r0 == 0) goto L20
            long r1 = r4.f72f
            int r1 = z0.C1002F.d(r1)
            D.N r2 = r4.f70d
            r2.a(r1)
            int r1 = r0.e(r1)
            r3 = 1
            int r0 = r0.d(r1, r3)
            r2.b(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
    }

    public final java.lang.Integer c() {
            r3 = this;
            z0.D r0 = r3.f69c
            if (r0 == 0) goto L1f
            long r1 = r3.f72f
            int r1 = z0.C1002F.e(r1)
            D.N r2 = r3.f70d
            r2.a(r1)
            int r1 = r0.e(r1)
            int r0 = r0.h(r1)
            r2.b(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L20
        L1f:
            r0 = 0
        L20:
            return r0
    }

    public final java.lang.Integer d() {
            r6 = this;
            z0.D r0 = r6.f69c
            if (r0 == 0) goto L44
            int r1 = r6.q()
        L8:
            z0.f r2 = r6.f67a
            java.lang.String r3 = r2.f8132a
            int r3 = r3.length()
            if (r1 < r3) goto L19
            java.lang.String r0 = r2.f8132a
            int r0 = r0.length()
            goto L3f
        L19:
            z0.f r2 = r6.f73g
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            int r2 = r2 + (-1)
            if (r1 <= r2) goto L26
            goto L27
        L26:
            r2 = r1
        L27:
            long r2 = r0.k(r2)
            int r4 = z0.C1002F.f8106c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            if (r2 > r1) goto L39
            int r1 = r1 + 1
            goto L8
        L39:
            D.N r0 = r6.f70d
            r0.b(r2)
            r0 = r2
        L3f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L45
        L44:
            r0 = 0
        L45:
            return r0
    }

    public final java.lang.Integer e() {
            r5 = this;
            z0.D r0 = r5.f69c
            if (r0 == 0) goto L34
            int r1 = r5.q()
        L8:
            if (r1 > 0) goto Lc
            r0 = 0
            goto L2f
        Lc:
            z0.f r2 = r5.f73g
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            int r2 = r2 + (-1)
            if (r1 <= r2) goto L19
            goto L1a
        L19:
            r2 = r1
        L1a:
            long r2 = r0.k(r2)
            int r4 = z0.C1002F.f8106c
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            if (r2 < r1) goto L29
            int r1 = r1 + (-1)
            goto L8
        L29:
            D.N r0 = r5.f70d
            r0.b(r2)
            r0 = r2
        L2f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L35
        L34:
            r0 = 0
        L35:
            return r0
    }

    public final boolean f() {
            r2 = this;
            z0.D r0 = r2.f69c
            if (r0 == 0) goto Ld
            int r1 = r2.q()
            K0.f r0 = r0.i(r1)
            goto Le
        Ld:
            r0 = 0
        Le:
            K0.f r1 = K0.f.f1827e
            if (r0 == r1) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
    }

    public final int g(z0.C1000D r7, int r8) {
            r6 = this;
            int r0 = r6.q()
            A.k0 r1 = r6.f71e
            java.lang.Float r2 = r1.f164a
            if (r2 != 0) goto L16
            Y.e r2 = r7.c(r0)
            float r2 = r2.f3097a
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.f164a = r2
        L16:
            int r0 = r7.e(r0)
            int r0 = r0 + r8
            if (r0 >= 0) goto L1f
            r7 = 0
            return r7
        L1f:
            z0.m r8 = r7.f8096b
            int r2 = r8.f8158f
            if (r0 < r2) goto L2e
            z0.f r7 = r6.f73g
            java.lang.String r7 = r7.f8132a
            int r7 = r7.length()
            return r7
        L2e:
            float r2 = r8.b(r0)
            r3 = 1
            float r4 = (float) r3
            float r2 = r2 - r4
            java.lang.Float r1 = r1.f164a
            D1.i.b(r1)
            float r4 = r1.floatValue()
            boolean r5 = r6.f()
            if (r5 == 0) goto L4c
            float r5 = r7.g(r0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 >= 0) goto L5a
        L4c:
            boolean r5 = r6.f()
            if (r5 != 0) goto L5f
            float r5 = r7.f(r0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L5f
        L5a:
            int r7 = r7.d(r0, r3)
            return r7
        L5f:
            float r7 = r1.floatValue()
            long r0 = Y.d.z(r7, r2)
            int r7 = r8.e(r0)
            D.N r8 = r6.f70d
            r8.b(r7)
            return r7
    }

    public final int h(w.p0 r6, int r7) {
            r5 = this;
            o0.p r0 = r6.f7643b
            if (r0 == 0) goto L11
            o0.p r1 = r6.f7644c
            if (r1 == 0) goto Le
            r2 = 1
            Y.e r0 = r1.W(r0, r2)
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L13
        L11:
            Y.e r0 = Y.e.f3096e
        L13:
            F0.y r1 = r5.f74h
            long r1 = r1.f1290b
            int r3 = z0.C1002F.f8106c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            D.N r2 = r5.f70d
            r2.a(r1)
            z0.D r6 = r6.f7642a
            Y.e r1 = r6.c(r1)
            float r3 = r0.c()
            float r0 = r0.b()
            long r3 = Y.d.E(r3, r0)
            float r0 = Y.i.b(r3)
            float r7 = (float) r7
            float r0 = r0 * r7
            float r7 = r1.f3098b
            float r0 = r0 + r7
            float r7 = r1.f3097a
            long r0 = Y.d.z(r7, r0)
            z0.m r6 = r6.f8096b
            int r6 = r6.e(r0)
            r2.b(r6)
            return r6
    }

    public final void i() {
            r7 = this;
            z0.f r0 = r7.f73g
            A.k0 r1 = r7.f71e
            r2 = 0
            r1.f164a = r2
            java.lang.String r3 = r0.f8132a
            int r3 = r3.length()
            if (r3 <= 0) goto L52
            boolean r3 = r7.f()
            r4 = -1
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r3 == 0) goto L37
            r1.f164a = r2
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L52
            java.lang.String r0 = r0.f8132a
            long r1 = r7.f72f
            int r3 = z0.C1002F.f8106c
            long r1 = r1 & r5
            int r1 = (int) r1
            int r0 = w.N.p(r0, r1)
            if (r0 == r4) goto L52
            r7.p(r0, r0)
            goto L52
        L37:
            r1.f164a = r2
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L52
            java.lang.String r0 = r0.f8132a
            long r1 = r7.f72f
            int r3 = z0.C1002F.f8106c
            long r1 = r1 & r5
            int r1 = (int) r1
            int r0 = w.N.m(r0, r1)
            if (r0 == r4) goto L52
            r7.p(r0, r0)
        L52:
            return
    }

    public final void j() {
            r4 = this;
            r0 = 0
            A.k0 r1 = r4.f71e
            r1.f164a = r0
            z0.f r0 = r4.f73g
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L32
            long r1 = r4.f72f
            int r1 = z0.C1002F.d(r1)
            java.lang.String r0 = r0.f8132a
            int r1 = w.N.n(r0, r1)
            long r2 = r4.f72f
            int r2 = z0.C1002F.d(r2)
            if (r1 != r2) goto L2f
            int r2 = r0.length()
            if (r1 == r2) goto L2f
            int r1 = r1 + 1
            int r1 = w.N.n(r0, r1)
        L2f:
            r4.p(r1, r1)
        L32:
            return
    }

    public final void k() {
            r4 = this;
            r0 = 0
            A.k0 r1 = r4.f71e
            r1.f164a = r0
            z0.f r0 = r4.f73g
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L2e
            long r1 = r4.f72f
            int r1 = z0.C1002F.e(r1)
            java.lang.String r0 = r0.f8132a
            int r1 = w.N.o(r0, r1)
            long r2 = r4.f72f
            int r2 = z0.C1002F.e(r2)
            if (r1 != r2) goto L2b
            if (r1 == 0) goto L2b
            int r1 = r1 + (-1)
            int r1 = w.N.o(r0, r1)
        L2b:
            r4.p(r1, r1)
        L2e:
            return
    }

    public final void l() {
            r7 = this;
            z0.f r0 = r7.f73g
            A.k0 r1 = r7.f71e
            r2 = 0
            r1.f164a = r2
            java.lang.String r3 = r0.f8132a
            int r3 = r3.length()
            if (r3 <= 0) goto L52
            boolean r3 = r7.f()
            r4 = -1
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r3 == 0) goto L37
            r1.f164a = r2
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L52
            java.lang.String r0 = r0.f8132a
            long r1 = r7.f72f
            int r3 = z0.C1002F.f8106c
            long r1 = r1 & r5
            int r1 = (int) r1
            int r0 = w.N.m(r0, r1)
            if (r0 == r4) goto L52
            r7.p(r0, r0)
            goto L52
        L37:
            r1.f164a = r2
            java.lang.String r1 = r0.f8132a
            int r1 = r1.length()
            if (r1 <= 0) goto L52
            java.lang.String r0 = r0.f8132a
            long r1 = r7.f72f
            int r3 = z0.C1002F.f8106c
            long r1 = r1 & r5
            int r1 = (int) r1
            int r0 = w.N.p(r0, r1)
            if (r0 == r4) goto L52
            r7.p(r0, r0)
        L52:
            return
    }

    public final void m() {
            r2 = this;
            r0 = 0
            A.k0 r1 = r2.f71e
            r1.f164a = r0
            z0.f r0 = r2.f73g
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            if (r0 <= 0) goto L1c
            java.lang.Integer r0 = r2.b()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r2.p(r0, r0)
        L1c:
            return
    }

    public final void n() {
            r2 = this;
            r0 = 0
            A.k0 r1 = r2.f71e
            r1.f164a = r0
            z0.f r0 = r2.f73g
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            if (r0 <= 0) goto L1c
            java.lang.Integer r0 = r2.c()
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()
            r2.p(r0, r0)
        L1c:
            return
    }

    public final void o() {
            r5 = this;
            z0.f r0 = r5.f73g
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            if (r0 <= 0) goto L22
            int r0 = z0.C1002F.f8106c
            r0 = 32
            long r1 = r5.f68b
            long r0 = r1 >> r0
            int r0 = (int) r0
            long r1 = r5.f72f
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            long r0 = Y.f.e(r0, r1)
            r5.f72f = r0
        L22:
            return
    }

    public final void p(int r1, int r2) {
            r0 = this;
            long r1 = Y.f.e(r1, r2)
            r0.f72f = r1
            return
    }

    public final int q() {
            r4 = this;
            long r0 = r4.f72f
            int r2 = z0.C1002F.f8106c
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            D.N r1 = r4.f70d
            r1.a(r0)
            return r0
    }
}
