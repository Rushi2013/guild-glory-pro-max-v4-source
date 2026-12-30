package q0;
/* renamed from: q0.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0772y extends q0.Z {

    /* renamed from: O  reason: collision with root package name */
    public static final Z.C0206g f6356O = null;

    /* renamed from: M  reason: collision with root package name */
    public q0.InterfaceC0770w f6357M;

    /* renamed from: N  reason: collision with root package name */
    public q0.C0771x f6358N;

    static {
            Z.g r0 = Z.J.g()
            int r1 = Z.C0218t.f3289h
            long r1 = Z.C0218t.f3286e
            r0.e(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.k(r1)
            r1 = 1
            r0.l(r1)
            q0.C0772y.f6356O = r0
            return
    }

    public C0772y(q0.C0743D r2, q0.InterfaceC0770w r3) {
            r1 = this;
            r1.<init>(r2)
            r1.f6357M = r3
            q0.D r2 = r2.f6101f
            r0 = 0
            if (r2 == 0) goto Lf
            q0.x r0 = new q0.x
            r0.<init>(r1)
        Lf:
            r1.f6358N = r0
            S.p r3 = (S.p) r3
            S.p r2 = r3.f2861d
            int r2 = r2.f2863f
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L1c
            return
        L1c:
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
    }

    @Override // q0.Z
    public final void D0() {
            r1 = this;
            q0.x r0 = r1.f6358N
            if (r0 != 0) goto Lb
            q0.x r0 = new q0.x
            r0.<init>(r1)
            r1.f6358N = r0
        Lb:
            return
    }

    @Override // q0.Z
    public final q0.O G0() {
            r1 = this;
            q0.x r0 = r1.f6358N
            return r0
    }

    @Override // q0.Z
    public final S.p I0() {
            r1 = this;
            q0.w r0 = r1.f6357M
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            return r0
    }

    @Override // o0.InterfaceC0528D
    public final int N(int r3) {
            r2 = this;
            q0.w r0 = r2.f6357M
            q0.Z r1 = r2.f6265p
            D1.i.b(r1)
            int r3 = r0.f(r2, r1, r3)
            return r3
    }

    @Override // o0.InterfaceC0528D
    public final int Q(int r3) {
            r2 = this;
            q0.w r0 = r2.f6357M
            q0.Z r1 = r2.f6265p
            D1.i.b(r1)
            int r3 = r0.c(r2, r1, r3)
            return r3
    }

    @Override // o0.InterfaceC0528D
    public final int R(int r3) {
            r2 = this;
            q0.w r0 = r2.f6357M
            q0.Z r1 = r2.f6265p
            D1.i.b(r1)
            int r3 = r0.a(r2, r1, r3)
            return r3
    }

    @Override // q0.Z
    public final void U0(Z.InterfaceC0215p r2, c0.C0289b r3) {
            r1 = this;
            q0.Z r0 = r1.f6265p
            D1.i.b(r0)
            r0.A0(r2, r3)
            q0.D r3 = r1.f6264o
            q0.f0 r3 = q0.AbstractC0746G.a(r3)
            r0.w r3 = (r0.C0851w) r3
            boolean r3 = r3.getShowLayoutBounds()
            if (r3 == 0) goto L1b
            Z.g r3 = q0.C0772y.f6356O
            r1.B0(r2, r3)
        L1b:
            return
    }

    @Override // o0.InterfaceC0528D
    public final o0.AbstractC0537M a(long r3) {
            r2 = this;
            r2.h0(r3)
            q0.w r0 = r2.f6357M
            q0.Z r1 = r2.f6265p
            D1.i.b(r1)
            o0.F r3 = r0.h(r2, r1, r3)
            r2.X0(r3)
            r2.S0()
            return r2
    }

    @Override // o0.InterfaceC0528D
    public final int c(int r3) {
            r2 = this;
            q0.w r0 = r2.f6357M
            q0.Z r1 = r2.f6265p
            D1.i.b(r1)
            int r3 = r0.d(r2, r1, r3)
            return r3
    }

    @Override // o0.AbstractC0537M
    public final void c0(long r1, float r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.V0(r1, r3, r4)
            boolean r1 = r0.f6207j
            if (r1 == 0) goto L8
            goto L17
        L8:
            r0.T0()
            o0.F r1 = r0.r0()
            r1.j()
            q0.Z r1 = r0.f6265p
            D1.i.b(r1)
        L17:
            return
    }

    public final void f1(q0.InterfaceC0770w r2) {
            r1 = this;
            q0.w r0 = r1.f6357M
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1a
            r0 = r2
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            int r0 = r0.f2863f
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L14
            goto L1a
        L14:
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
        L1a:
            r1.f6357M = r2
            return
    }

    @Override // q0.N
    public final int k0(o0.C0560l r2) {
            r1 = this;
            q0.x r0 = r1.f6358N
            if (r0 == 0) goto L16
            java.util.LinkedHashMap r0 = r0.f6217t
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L13
            int r2 = r2.intValue()
            goto L1a
        L13:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L1a
        L16:
            int r2 = q0.AbstractC0754f.c(r1, r2)
        L1a:
            return r2
    }
}
