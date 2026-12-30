package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public int f6434q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6435r;

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.R(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r2 = r1.f6434q
            r0 = 1
            if (r2 != r0) goto La
            int r2 = r3.N(r4)
            goto Le
        La:
            int r2 = r3.Q(r4)
        Le:
            return r2
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.c(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r2 = r1.f6434q
            r0 = 1
            if (r2 != r0) goto La
            int r2 = r3.N(r4)
            goto Le
        La:
            int r2 = r3.Q(r4)
        Le:
            return r2
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r4, o0.InterfaceC0528D r5, long r6) {
            r3 = this;
            int r0 = r3.f6434q
            r1 = 1
            if (r0 != r1) goto Le
            int r0 = L0.a.g(r6)
            int r0 = r5.N(r0)
            goto L16
        Le:
            int r0 = L0.a.g(r6)
            int r0 = r5.Q(r0)
        L16:
            r1 = 0
            if (r0 >= 0) goto L1a
            r0 = r1
        L1a:
            if (r0 < 0) goto L40
            r2 = 2147483647(0x7fffffff, float:NaN)
            long r0 = F1.a.B(r0, r0, r1, r2)
            boolean r2 = r3.f6435r
            if (r2 == 0) goto L2b
            long r0 = F1.a.w(r6, r0)
        L2b:
            o0.M r5 = r5.a(r0)
            int r6 = r5.f5239d
            int r7 = r5.f5240e
            O0.n r0 = new O0.n
            r1 = 6
            r0.<init>(r5, r1)
            s1.u r5 = s1.u.f7170d
            o0.F r4 = r4.s(r6, r7, r5, r0)
            return r4
        L40:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "width("
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r5 = ") must be >= 0"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            F1.a.g0(r4)
            r4 = 0
            throw r4
    }
}
