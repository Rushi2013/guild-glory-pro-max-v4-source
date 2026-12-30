package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public float f6462q;

    /* renamed from: r  reason: collision with root package name */
    public float f6463r;

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r3 = r3.R(r4)
            float r4 = r1.f6463r
            r0 = 2143289344(0x7fc00000, float:NaN)
            boolean r4 = L0.e.a(r4, r0)
            if (r4 != 0) goto L15
            float r4 = r1.f6463r
            int r2 = r2.k(r4)
            goto L16
        L15:
            r2 = 0
        L16:
            if (r3 >= r2) goto L19
            r3 = r2
        L19:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r3 = r3.Q(r4)
            float r4 = r1.f6462q
            r0 = 2143289344(0x7fc00000, float:NaN)
            boolean r4 = L0.e.a(r4, r0)
            if (r4 != 0) goto L15
            float r4 = r1.f6462q
            int r2 = r2.k(r4)
            goto L16
        L15:
            r2 = 0
        L16:
            if (r3 >= r2) goto L19
            r3 = r2
        L19:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r3 = r3.c(r4)
            float r4 = r1.f6463r
            r0 = 2143289344(0x7fc00000, float:NaN)
            boolean r4 = L0.e.a(r4, r0)
            if (r4 != 0) goto L15
            float r4 = r1.f6463r
            int r2 = r2.k(r4)
            goto L16
        L15:
            r2 = 0
        L16:
            if (r3 >= r2) goto L19
            r3 = r2
        L19:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r2, o0.InterfaceC0528D r3, int r4) {
            r1 = this;
            int r3 = r3.N(r4)
            float r4 = r1.f6462q
            r0 = 2143289344(0x7fc00000, float:NaN)
            boolean r4 = L0.e.a(r4, r0)
            if (r4 != 0) goto L15
            float r4 = r1.f6462q
            int r2 = r2.k(r4)
            goto L16
        L15:
            r2 = 0
        L16:
            if (r3 >= r2) goto L19
            r3 = r2
        L19:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r6, o0.InterfaceC0528D r7, long r8) {
            r5 = this;
            float r0 = r5.f6462q
            r1 = 2143289344(0x7fc00000, float:NaN)
            boolean r0 = L0.e.a(r0, r1)
            r2 = 0
            if (r0 != 0) goto L22
            int r0 = L0.a.j(r8)
            if (r0 != 0) goto L22
            float r0 = r5.f6462q
            int r0 = r6.k(r0)
            int r3 = L0.a.h(r8)
            if (r0 <= r3) goto L1e
            r0 = r3
        L1e:
            if (r0 >= 0) goto L26
            r0 = r2
            goto L26
        L22:
            int r0 = L0.a.j(r8)
        L26:
            int r3 = L0.a.h(r8)
            float r4 = r5.f6463r
            boolean r1 = L0.e.a(r4, r1)
            if (r1 != 0) goto L4a
            int r1 = L0.a.i(r8)
            if (r1 != 0) goto L4a
            float r1 = r5.f6463r
            int r1 = r6.k(r1)
            int r4 = L0.a.g(r8)
            if (r1 <= r4) goto L45
            r1 = r4
        L45:
            if (r1 >= 0) goto L48
            goto L4e
        L48:
            r2 = r1
            goto L4e
        L4a:
            int r2 = L0.a.i(r8)
        L4e:
            int r8 = L0.a.g(r8)
            long r8 = F1.a.a(r0, r3, r2, r8)
            o0.M r7 = r7.a(r8)
            int r8 = r7.f5239d
            int r9 = r7.f5240e
            O0.n r0 = new O0.n
            r1 = 8
            r0.<init>(r7, r1)
            s1.u r7 = s1.u.f7170d
            o0.F r6 = r6.s(r8, r9, r7, r0)
            return r6
    }
}
