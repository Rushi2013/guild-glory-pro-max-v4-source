package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class O extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public float f6455q;

    /* renamed from: r  reason: collision with root package name */
    public float f6456r;

    /* renamed from: s  reason: collision with root package name */
    public float f6457s;

    /* renamed from: t  reason: collision with root package name */
    public float f6458t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f6459u;

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            long r0 = r2.w0(r3)
            boolean r3 = L0.a.e(r0)
            if (r3 == 0) goto Lf
            int r3 = L0.a.g(r0)
            goto L17
        Lf:
            int r3 = r4.R(r5)
            int r3 = F1.a.x(r0, r3)
        L17:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            long r0 = r2.w0(r3)
            boolean r3 = L0.a.f(r0)
            if (r3 == 0) goto Lf
            int r3 = L0.a.h(r0)
            goto L17
        Lf:
            int r3 = r4.Q(r5)
            int r3 = F1.a.y(r0, r3)
        L17:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            long r0 = r2.w0(r3)
            boolean r3 = L0.a.e(r0)
            if (r3 == 0) goto Lf
            int r3 = L0.a.g(r0)
            goto L17
        Lf:
            int r3 = r4.c(r5)
            int r3 = F1.a.x(r0, r3)
        L17:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            long r0 = r2.w0(r3)
            boolean r3 = L0.a.f(r0)
            if (r3 == 0) goto Lf
            int r3 = L0.a.h(r0)
            goto L17
        Lf:
            int r3 = r4.N(r5)
            int r3 = F1.a.y(r0, r3)
        L17:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r8, o0.InterfaceC0528D r9, long r10) {
            r7 = this;
            long r0 = r7.w0(r8)
            boolean r2 = r7.f6459u
            if (r2 == 0) goto Le
            long r10 = F1.a.w(r10, r0)
            goto L74
        Le:
            float r2 = r7.f6455q
            r3 = 2143289344(0x7fc00000, float:NaN)
            boolean r2 = L0.e.a(r2, r3)
            if (r2 != 0) goto L1d
            int r2 = L0.a.j(r0)
            goto L28
        L1d:
            int r2 = L0.a.j(r10)
            int r4 = L0.a.h(r0)
            if (r2 <= r4) goto L28
            r2 = r4
        L28:
            float r4 = r7.f6457s
            boolean r4 = L0.e.a(r4, r3)
            if (r4 != 0) goto L35
            int r4 = L0.a.h(r0)
            goto L40
        L35:
            int r4 = L0.a.h(r10)
            int r5 = L0.a.j(r0)
            if (r4 >= r5) goto L40
            r4 = r5
        L40:
            float r5 = r7.f6456r
            boolean r5 = L0.e.a(r5, r3)
            if (r5 != 0) goto L4d
            int r5 = L0.a.i(r0)
            goto L58
        L4d:
            int r5 = L0.a.i(r10)
            int r6 = L0.a.g(r0)
            if (r5 <= r6) goto L58
            r5 = r6
        L58:
            float r6 = r7.f6458t
            boolean r3 = L0.e.a(r6, r3)
            if (r3 != 0) goto L65
            int r10 = L0.a.g(r0)
            goto L70
        L65:
            int r10 = L0.a.g(r10)
            int r11 = L0.a.i(r0)
            if (r10 >= r11) goto L70
            r10 = r11
        L70:
            long r10 = F1.a.a(r2, r4, r5, r10)
        L74:
            o0.M r9 = r9.a(r10)
            int r10 = r9.f5239d
            int r11 = r9.f5240e
            O0.n r0 = new O0.n
            r1 = 7
            r0.<init>(r9, r1)
            s1.u r9 = s1.u.f7170d
            o0.F r8 = r8.s(r10, r11, r9, r0)
            return r8
    }

    public final long w0(o0.InterfaceC0561m r8) {
            r7 = this;
            float r0 = r7.f6457s
            r1 = 2143289344(0x7fc00000, float:NaN)
            boolean r0 = L0.e.a(r0, r1)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r0 != 0) goto L18
            float r0 = r7.f6457s
            int r0 = r8.k(r0)
            if (r0 >= 0) goto L19
            r0 = r3
            goto L19
        L18:
            r0 = r2
        L19:
            float r4 = r7.f6458t
            boolean r4 = L0.e.a(r4, r1)
            if (r4 != 0) goto L2b
            float r4 = r7.f6458t
            int r4 = r8.k(r4)
            if (r4 >= 0) goto L2c
            r4 = r3
            goto L2c
        L2b:
            r4 = r2
        L2c:
            float r5 = r7.f6455q
            boolean r5 = L0.e.a(r5, r1)
            if (r5 != 0) goto L43
            float r5 = r7.f6455q
            int r5 = r8.k(r5)
            if (r5 <= r0) goto L3d
            r5 = r0
        L3d:
            if (r5 >= 0) goto L40
            r5 = r3
        L40:
            if (r5 == r2) goto L43
            goto L44
        L43:
            r5 = r3
        L44:
            float r6 = r7.f6456r
            boolean r1 = L0.e.a(r6, r1)
            if (r1 != 0) goto L5b
            float r1 = r7.f6456r
            int r8 = r8.k(r1)
            if (r8 <= r4) goto L55
            r8 = r4
        L55:
            if (r8 >= 0) goto L58
            r8 = r3
        L58:
            if (r8 == r2) goto L5b
            r3 = r8
        L5b:
            long r0 = F1.a.a(r5, r0, r3, r4)
            return r0
    }
}
