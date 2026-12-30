package W;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends S.p implements q0.InterfaceC0770w, q0.InterfaceC0763o {

    /* renamed from: q  reason: collision with root package name */
    public f0.C0320A f3017q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3018r;

    /* renamed from: s  reason: collision with root package name */
    public S.d f3019s;

    /* renamed from: t  reason: collision with root package name */
    public o0.C0532H f3020t;

    /* renamed from: u  reason: collision with root package name */
    public float f3021u;

    /* renamed from: v  reason: collision with root package name */
    public Z.C0211l f3022v;

    public static boolean x0(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r0 = Y.i.a(r2, r0)
            if (r0 != 0) goto L1d
            float r2 = Y.i.b(r2)
            boolean r3 = java.lang.Float.isInfinite(r2)
            if (r3 != 0) goto L1d
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            return r2
    }

    public static boolean y0(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r0 = Y.i.a(r2, r0)
            if (r0 != 0) goto L1d
            float r2 = Y.i.d(r2)
            boolean r3 = java.lang.Float.isInfinite(r2)
            if (r3 != 0) goto L1d
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L1d
            r2 = 1
            goto L1e
        L1d:
            r2 = 0
        L1e:
            return r2
    }

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            boolean r3 = r2.w0()
            if (r3 == 0) goto L1e
            r3 = 13
            r0 = 0
            long r0 = F1.a.b(r5, r0, r3)
            long r0 = r2.z0(r0)
            int r3 = r4.R(r5)
            int r4 = L0.a.i(r0)
            int r3 = java.lang.Math.max(r4, r3)
            goto L22
        L1e:
            int r3 = r4.R(r5)
        L22:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            boolean r3 = r2.w0()
            if (r3 == 0) goto L1d
            r3 = 7
            r0 = 0
            long r0 = F1.a.b(r0, r5, r3)
            long r0 = r2.z0(r0)
            int r3 = r4.Q(r5)
            int r4 = L0.a.j(r0)
            int r3 = java.lang.Math.max(r4, r3)
            goto L21
        L1d:
            int r3 = r4.Q(r5)
        L21:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            boolean r3 = r2.w0()
            if (r3 == 0) goto L1e
            r3 = 13
            r0 = 0
            long r0 = F1.a.b(r5, r0, r3)
            long r0 = r2.z0(r0)
            int r3 = r4.c(r5)
            int r4 = L0.a.i(r0)
            int r3 = java.lang.Math.max(r4, r3)
            goto L22
        L1e:
            int r3 = r4.c(r5)
        L22:
            return r3
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r15) {
            r14 = this;
            f0.A r0 = r14.f3017q
            long r0 = r0.b()
            boolean r2 = y0(r0)
            b0.b r3 = r15.f6130d
            if (r2 == 0) goto L13
            float r2 = Y.i.d(r0)
            goto L1b
        L13:
            long r4 = r3.g()
            float r2 = Y.i.d(r4)
        L1b:
            boolean r4 = x0(r0)
            if (r4 == 0) goto L26
            float r0 = Y.i.b(r0)
            goto L2e
        L26:
            long r0 = r3.g()
            float r0 = Y.i.b(r0)
        L2e:
            long r0 = Y.d.E(r2, r0)
            long r4 = r3.g()
            float r2 = Y.i.d(r4)
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L40
            goto L4c
        L40:
            long r5 = r3.g()
            float r2 = Y.i.b(r5)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L50
        L4c:
            r0 = 0
        L4e:
            r6 = r0
            goto L5f
        L50:
            o0.H r2 = r14.f3020t
            long r4 = r3.g()
            long r4 = r2.a(r0, r4)
            long r0 = o0.AbstractC0542S.i(r0, r4)
            goto L4e
        L5f:
            S.d r8 = r14.f3019s
            float r0 = Y.i.d(r6)
            int r0 = java.lang.Math.round(r0)
            float r1 = Y.i.b(r6)
            int r1 = java.lang.Math.round(r1)
            long r9 = i0.c.c(r0, r1)
            long r0 = r3.g()
            float r0 = Y.i.d(r0)
            int r0 = java.lang.Math.round(r0)
            long r1 = r3.g()
            float r1 = Y.i.b(r1)
            int r1 = java.lang.Math.round(r1)
            long r11 = i0.c.c(r0, r1)
            L0.k r13 = r15.getLayoutDirection()
            long r0 = r8.a(r9, r11, r13)
            r2 = 32
            long r4 = r0 >> r2
            int r2 = (int) r4
            float r2 = (float) r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = (float) r0
            F0.n r1 = r3.f3754e
            java.lang.Object r1 = r1.f1269b
            A.Z r1 = (A.Z) r1
            r1.C(r2, r0)
            f0.A r4 = r14.f3017q     // Catch: java.lang.Throwable -> Lc9
            float r8 = r14.f3021u     // Catch: java.lang.Throwable -> Lc9
            Z.l r9 = r14.f3022v     // Catch: java.lang.Throwable -> Lc9
            r5 = r15
            r4.a(r5, r6, r8, r9)     // Catch: java.lang.Throwable -> Lc9
            F0.n r1 = r3.f3754e
            java.lang.Object r1 = r1.f1269b
            A.Z r1 = (A.Z) r1
            float r2 = -r2
            float r0 = -r0
            r1.C(r2, r0)
            r15.a()
            return
        Lc9:
            r15 = move-exception
            F0.n r1 = r3.f3754e
            java.lang.Object r1 = r1.f1269b
            A.Z r1 = (A.Z) r1
            float r2 = -r2
            float r0 = -r0
            r1.C(r2, r0)
            throw r15
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            boolean r3 = r2.w0()
            if (r3 == 0) goto L1d
            r3 = 7
            r0 = 0
            long r0 = F1.a.b(r0, r5, r3)
            long r0 = r2.z0(r0)
            int r3 = r4.N(r5)
            int r4 = L0.a.j(r0)
            int r3 = java.lang.Math.max(r4, r3)
            goto L21
        L1d:
            int r3 = r4.N(r5)
        L21:
            return r3
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r3, o0.InterfaceC0528D r4, long r5) {
            r2 = this;
            long r5 = r2.z0(r5)
            o0.M r4 = r4.a(r5)
            int r5 = r4.f5239d
            int r6 = r4.f5240e
            O0.n r0 = new O0.n
            r1 = 1
            r0.<init>(r4, r1)
            s1.u r4 = s1.u.f7170d
            o0.F r3 = r3.s(r5, r6, r4, r0)
            return r3
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterModifier(painter="
            r0.<init>(r1)
            f0.A r1 = r2.f3017q
            r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            r0.append(r1)
            boolean r1 = r2.f3018r
            r0.append(r1)
            java.lang.String r1 = ", alignment="
            r0.append(r1)
            S.d r1 = r2.f3019s
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f3021u
            r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            r0.append(r1)
            Z.l r1 = r2.f3022v
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final boolean w0() {
            r4 = this;
            boolean r0 = r4.f3018r
            if (r0 == 0) goto L15
            f0.A r0 = r4.f3017q
            long r0 = r0.b()
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    public final long z0(long r11) {
            r10 = this;
            boolean r0 = L0.a.d(r11)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L10
            boolean r0 = L0.a.c(r11)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            boolean r3 = L0.a.f(r11)
            if (r3 == 0) goto L1e
            boolean r3 = L0.a.e(r11)
            if (r3 == 0) goto L1e
            r1 = r2
        L1e:
            boolean r2 = r10.w0()
            if (r2 != 0) goto L26
            if (r0 != 0) goto L28
        L26:
            if (r1 == 0) goto L3a
        L28:
            int r5 = L0.a.h(r11)
            int r7 = L0.a.g(r11)
            r6 = 0
            r8 = 0
            r9 = 10
            r3 = r11
            long r11 = L0.a.a(r3, r5, r6, r7, r8, r9)
            return r11
        L3a:
            f0.A r0 = r10.f3017q
            long r0 = r0.b()
            boolean r2 = y0(r0)
            if (r2 == 0) goto L4f
            float r2 = Y.i.d(r0)
            int r2 = java.lang.Math.round(r2)
            goto L53
        L4f:
            int r2 = L0.a.j(r11)
        L53:
            boolean r3 = x0(r0)
            if (r3 == 0) goto L62
            float r0 = Y.i.b(r0)
            int r0 = java.lang.Math.round(r0)
            goto L66
        L62:
            int r0 = L0.a.i(r11)
        L66:
            int r1 = F1.a.y(r11, r2)
            int r0 = F1.a.x(r11, r0)
            float r1 = (float) r1
            float r0 = (float) r0
            long r0 = Y.d.E(r1, r0)
            boolean r2 = r10.w0()
            if (r2 != 0) goto L7b
            goto Ld4
        L7b:
            f0.A r2 = r10.f3017q
            long r2 = r2.b()
            boolean r2 = y0(r2)
            if (r2 != 0) goto L8c
            float r2 = Y.i.d(r0)
            goto L96
        L8c:
            f0.A r2 = r10.f3017q
            long r2 = r2.b()
            float r2 = Y.i.d(r2)
        L96:
            f0.A r3 = r10.f3017q
            long r3 = r3.b()
            boolean r3 = x0(r3)
            if (r3 != 0) goto La7
            float r3 = Y.i.b(r0)
            goto Lb1
        La7:
            f0.A r3 = r10.f3017q
            long r3 = r3.b()
            float r3 = Y.i.b(r3)
        Lb1:
            long r2 = Y.d.E(r2, r3)
            float r4 = Y.i.d(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto Lbf
            goto Lc7
        Lbf:
            float r4 = Y.i.b(r0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto Lca
        Lc7:
            r0 = 0
            goto Ld4
        Lca:
            o0.H r4 = r10.f3020t
            long r0 = r4.a(r2, r0)
            long r0 = o0.AbstractC0542S.i(r2, r0)
        Ld4:
            float r2 = Y.i.d(r0)
            int r2 = java.lang.Math.round(r2)
            int r5 = F1.a.y(r11, r2)
            float r0 = Y.i.b(r0)
            int r0 = java.lang.Math.round(r0)
            int r7 = F1.a.x(r11, r0)
            r6 = 0
            r8 = 0
            r9 = 10
            r3 = r11
            long r11 = L0.a.a(r3, r5, r6, r7, r8, r9)
            return r11
    }
}
