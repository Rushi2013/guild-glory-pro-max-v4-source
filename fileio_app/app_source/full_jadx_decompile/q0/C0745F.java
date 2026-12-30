package q0;
/* renamed from: q0.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0745F implements b0.InterfaceC0275d {

    /* renamed from: d  reason: collision with root package name */
    public final b0.C0273b f6130d;

    /* renamed from: e  reason: collision with root package name */
    public q0.InterfaceC0763o f6131e;

    public C0745F() {
            r1 = this;
            b0.b r0 = new b0.b
            r0.<init>()
            r1.<init>()
            r1.f6130d = r0
            return
    }

    @Override // L0.b
    public final long B(long r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            long r2 = r0.B(r2)
            return r2
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            b0.b r0 = r2.f6130d
            long r0 = r0.D(r3)
            return r0
    }

    @Override // L0.b
    public final long E(long r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            long r2 = r0.E(r2)
            return r2
    }

    @Override // b0.InterfaceC0275d
    public final void F(long r12, float r14, long r15, float r17, b0.AbstractC0274c r18, Z.C0211l r19, int r20) {
            r11 = this;
            r0 = r11
            b0.b r1 = r0.f6130d
            r2 = r12
            r4 = r14
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.F(r2, r4, r5, r7, r8, r9, r10)
            return
    }

    @Override // L0.b
    public final float H(float r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r0 = r0.b()
            float r0 = r0 * r2
            return r0
    }

    @Override // L0.b
    public final float I(long r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r2 = r0.I(r2)
            return r2
    }

    @Override // b0.InterfaceC0275d
    public final F0.n S() {
            r1 = this;
            b0.b r0 = r1.f6130d
            F0.n r0 = r0.f3754e
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void T(long r15, float r17, float r18, long r19, long r21, float r23, b0.AbstractC0274c r24, Z.C0211l r25, int r26) {
            r14 = this;
            r0 = r14
            b0.b r1 = r0.f6130d
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r8 = r21
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1.T(r2, r4, r5, r6, r8, r10, r11, r12, r13)
            return
    }

    @Override // L0.b
    public final long U(float r3) {
            r2 = this;
            b0.b r0 = r2.f6130d
            long r0 = r0.U(r3)
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void X(long r13, long r15, long r17, float r19, b0.AbstractC0274c r20, Z.C0211l r21, int r22) {
            r12 = this;
            r0 = r12
            b0.b r1 = r0.f6130d
            r2 = r13
            r4 = r15
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r1.X(r2, r4, r6, r8, r9, r10, r11)
            return
    }

    public final void a() {
            r12 = this;
            b0.b r0 = r12.f6130d
            F0.n r1 = r0.f3754e
            Z.p r1 = r1.h()
            q0.o r2 = r12.f6131e
            D1.i.b(r2)
            r3 = r2
            S.p r3 = (S.p) r3
            S.p r4 = r3.f2861d
            S.p r4 = r4.f2866i
            r9 = 4
            r10 = 0
            if (r4 != 0) goto L1a
        L18:
            r4 = r10
            goto L31
        L1a:
            int r5 = r4.f2864g
            r5 = r5 & r9
            if (r5 != 0) goto L20
            goto L18
        L20:
            if (r4 == 0) goto L18
            int r5 = r4.f2863f
            r6 = r5 & 2
            if (r6 == 0) goto L29
            goto L18
        L29:
            r5 = r5 & 4
            if (r5 == 0) goto L2e
            goto L31
        L2e:
            S.p r4 = r4.f2866i
            goto L20
        L31:
            if (r4 == 0) goto L9e
            r11 = r10
        L34:
            if (r4 == 0) goto Lb8
            boolean r2 = r4 instanceof q0.InterfaceC0763o
            if (r2 == 0) goto L62
            r7 = r4
            q0.o r7 = (q0.InterfaceC0763o) r7
            F0.n r2 = r0.f3754e
            java.lang.Object r2 = r2.f1268a
            r8 = r2
            c0.b r8 = (c0.C0289b) r8
            q0.Z r6 = q0.AbstractC0754f.r(r7, r9)
            long r2 = r6.f5241f
            long r4 = i0.c.I(r2)
            q0.D r2 = r6.f6264o
            r2.getClass()
            q0.f0 r2 = q0.AbstractC0746G.a(r2)
            r0.w r2 = (r0.C0851w) r2
            q0.F r2 = r2.getSharedDrawScope()
            r3 = r1
            r2.c(r3, r4, r6, r7, r8)
            goto L99
        L62:
            int r2 = r4.f2863f
            r2 = r2 & r9
            if (r2 == 0) goto L99
            boolean r2 = r4 instanceof q0.AbstractC0761m
            if (r2 == 0) goto L99
            r2 = r4
            q0.m r2 = (q0.AbstractC0761m) r2
            S.p r2 = r2.f6326r
            r3 = 0
        L71:
            r5 = 1
            if (r2 == 0) goto L96
            int r6 = r2.f2863f
            r6 = r6 & r9
            if (r6 == 0) goto L93
            int r3 = r3 + 1
            if (r3 != r5) goto L7f
            r4 = r2
            goto L93
        L7f:
            if (r11 != 0) goto L8a
            I.d r11 = new I.d
            r5 = 16
            S.p[] r5 = new S.p[r5]
            r11.<init>(r5)
        L8a:
            if (r4 == 0) goto L90
            r11.b(r4)
            r4 = r10
        L90:
            r11.b(r2)
        L93:
            S.p r2 = r2.f2866i
            goto L71
        L96:
            if (r3 != r5) goto L99
            goto L34
        L99:
            S.p r4 = q0.AbstractC0754f.f(r11)
            goto L34
        L9e:
            q0.Z r2 = q0.AbstractC0754f.r(r2, r9)
            S.p r4 = r2.I0()
            S.p r3 = r3.f2861d
            if (r4 != r3) goto Laf
            q0.Z r2 = r2.f6265p
            D1.i.b(r2)
        Laf:
            F0.n r0 = r0.f3754e
            java.lang.Object r0 = r0.f1268a
            c0.b r0 = (c0.C0289b) r0
            r2.U0(r1, r0)
        Lb8:
            return
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r0 = r0.b()
            return r0
    }

    public final void c(Z.InterfaceC0215p r10, long r11, q0.Z r13, q0.InterfaceC0763o r14, c0.C0289b r15) {
            r9 = this;
            q0.o r0 = r9.f6131e
            r9.f6131e = r14
            q0.D r1 = r13.f6264o
            L0.k r1 = r1.f6116u
            b0.b r2 = r9.f6130d
            F0.n r3 = r2.f3754e
            L0.b r3 = r3.j()
            F0.n r2 = r2.f3754e
            L0.k r4 = r2.n()
            Z.p r5 = r2.h()
            long r6 = r2.p()
            java.lang.Object r8 = r2.f1268a
            c0.b r8 = (c0.C0289b) r8
            r2.x(r13)
            r2.z(r1)
            r2.w(r10)
            r2.A(r11)
            r2.f1268a = r15
            r10.h()
            r14.e(r9)     // Catch: java.lang.Throwable -> L4a
            r10.b()
            r2.x(r3)
            r2.z(r4)
            r2.w(r5)
            r2.A(r6)
            r2.f1268a = r8
            r9.f6131e = r0
            return
        L4a:
            r11 = move-exception
            r10.b()
            r2.x(r3)
            r2.z(r4)
            r2.w(r5)
            r2.A(r6)
            r2.f1268a = r8
            throw r11
    }

    public final void d(Z.C0208i r9, long r10, float r12, b0.AbstractC0274c r13, Z.C0211l r14, int r15) {
            r8 = this;
            b0.b r0 = r8.f6130d
            b0.a r1 = r0.f3753d
            Z.p r7 = r1.f3751c
            r1 = r10
            r3 = r13
            r4 = r12
            r5 = r14
            r6 = r15
            Z.g r10 = b0.C0273b.a(r0, r1, r3, r4, r5, r6)
            r7.d(r9, r10)
            return
    }

    @Override // L0.b
    public final float d0(int r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r2 = r0.d0(r2)
            return r2
    }

    public final void e(Z.J r14, long r15, long r17, float r19, b0.AbstractC0274c r20, Z.C0211l r21, int r22) {
            r13 = this;
            r0 = r13
            b0.b r1 = r0.f6130d
            b0.a r2 = r1.f3753d
            Z.p r8 = r2.f3751c
            float r9 = Y.c.d(r15)
            float r10 = Y.c.e(r15)
            float r2 = Y.c.d(r15)
            float r3 = Y.i.d(r17)
            float r11 = r3 + r2
            float r2 = Y.c.e(r15)
            float r3 = Y.i.b(r17)
            float r12 = r3 + r2
            r7 = 1
            r2 = r14
            r3 = r20
            r4 = r19
            r5 = r21
            r6 = r22
            Z.g r1 = r1.c(r2, r3, r4, r5, r6, r7)
            r14 = r8
            r15 = r9
            r16 = r10
            r17 = r11
            r18 = r12
            r19 = r1
            r14.m(r15, r16, r17, r18, r19)
            return
    }

    @Override // L0.b
    public final float e0(long r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r2 = r0.e0(r2)
            return r2
    }

    @Override // L0.b
    public final float f0(float r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r0 = r0.b()
            float r2 = r2 / r0
            return r2
    }

    @Override // b0.InterfaceC0275d
    public final long g() {
            r2 = this;
            b0.b r0 = r2.f6130d
            long r0 = r0.g()
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final L0.k getLayoutDirection() {
            r1 = this;
            b0.b r0 = r1.f6130d
            b0.a r0 = r0.f3753d
            L0.k r0 = r0.f3750b
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void j(Z.I r8, Z.J r9, float r10, b0.AbstractC0274c r11, Z.C0211l r12, int r13) {
            r7 = this;
            b0.b r0 = r7.f6130d
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.j(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // b0.InterfaceC0275d
    public final void j0(A.Z r17, long r18, long r20, long r22, long r24, float r26, b0.AbstractC0274c r27, Z.C0211l r28, int r29, int r30) {
            r16 = this;
            r0 = r16
            b0.b r1 = r0.f6130d
            r2 = r17
            r3 = r18
            r5 = r20
            r7 = r22
            r9 = r24
            r11 = r26
            r12 = r27
            r13 = r28
            r14 = r29
            r15 = r30
            r1.j0(r2, r3, r5, r7, r9, r11, r12, r13, r14, r15)
            return
    }

    @Override // L0.b
    public final int k(float r2) {
            r1 = this;
            b0.b r0 = r1.f6130d
            int r2 = r0.k(r2)
            return r2
    }

    @Override // b0.InterfaceC0275d
    public final void p(long r14, long r16, long r18, float r20, int r21, float r22, Z.C0211l r23, int r24) {
            r13 = this;
            r0 = r13
            b0.b r1 = r0.f6130d
            r2 = r14
            r4 = r16
            r6 = r18
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r1.p(r2, r4, r6, r8, r9, r10, r11, r12)
            return
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            b0.b r0 = r1.f6130d
            float r0 = r0.q()
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final long v() {
            r2 = this;
            b0.b r0 = r2.f6130d
            long r0 = r0.v()
            return r0
    }
}
