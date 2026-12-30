package l;
/* renamed from: l.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0438l implements o0.InterfaceC0565q {

    /* renamed from: a  reason: collision with root package name */
    public final m.a0 f4581a;

    /* renamed from: b  reason: collision with root package name */
    public final G.InterfaceC0088c0 f4582b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l.C0439m f4583c;

    public C0438l(l.C0439m r1, m.a0 r2, G.InterfaceC0088c0 r3) {
            r0 = this;
            r0.<init>()
            r0.f4583c = r1
            r0.f4581a = r2
            r0.f4582b = r3
            return
    }

    @Override // o0.InterfaceC0565q
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.R(r3)
            return r1
    }

    @Override // o0.InterfaceC0565q
    public final int c(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.Q(r3)
            return r1
    }

    @Override // o0.InterfaceC0565q
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.c(r3)
            return r1
    }

    @Override // o0.InterfaceC0565q
    public final int f(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.N(r3)
            return r1
    }

    @Override // o0.InterfaceC0565q
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r5, o0.InterfaceC0528D r6, long r7) {
            r4 = this;
            o0.M r6 = r6.a(r7)
            A.y r7 = new A.y
            l.m r8 = r4.f4583c
            r0 = 13
            r7.<init>(r8, r0, r4)
            A.h0 r0 = new A.h0
            r1 = 16
            r0.<init>(r1, r8)
            m.a0 r1 = r4.f4581a
            m.Z r7 = r1.a(r7, r0)
            boolean r0 = r5.A()
            if (r0 == 0) goto L29
            int r7 = r6.f5239d
            int r0 = r6.f5240e
            long r0 = i0.c.c(r7, r0)
            goto L31
        L29:
            java.lang.Object r7 = r7.getValue()
            L0.j r7 = (L0.j) r7
            long r0 = r7.f1916a
        L31:
            r7 = 32
            long r2 = r0 >> r7
            int r7 = (int) r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            l.k r3 = new l.k
            r3.<init>(r8, r6, r0)
            s1.u r6 = s1.u.f7170d
            o0.F r5 = r5.s(r7, r2, r6, r3)
            return r5
    }
}
