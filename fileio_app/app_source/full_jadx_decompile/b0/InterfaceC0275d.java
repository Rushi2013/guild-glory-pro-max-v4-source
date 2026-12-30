package b0;
/* renamed from: b0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0275d extends L0.b {
    static /* synthetic */ void K(b0.InterfaceC0275d r12, long r13, long r15, int r17) {
            r0 = r17 & 4
            r4 = 0
            if (r0 == 0) goto L10
            long r0 = r12.g()
            long r0 = i0(r0, r4)
            r6 = r0
            goto L11
        L10:
            r6 = r15
        L11:
            b0.f r9 = b0.C0277f.f3758b
            r0 = r17 & 64
            if (r0 == 0) goto L1a
            r0 = 3
        L18:
            r11 = r0
            goto L1c
        L1a:
            r0 = 0
            goto L18
        L1c:
            r8 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r1 = r12
            r2 = r13
            r1.X(r2, r4, r6, r8, r9, r10, r11)
            return
    }

    static /* synthetic */ void Y(b0.InterfaceC0275d r12, long r13, float r15, long r16, int r18) {
            r0 = r18 & 4
            if (r0 == 0) goto La
            long r0 = r12.v()
            r6 = r0
            goto Lc
        La:
            r6 = r16
        Lc:
            b0.f r9 = b0.C0277f.f3758b
            r11 = 3
            r8 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r2 = r12
            r3 = r13
            r5 = r15
            r2.F(r3, r5, r6, r8, r9, r10, r11)
            return
    }

    static /* synthetic */ void b0(b0.InterfaceC0275d r13, long r14, long r16, long r18, float r20, int r21, int r22) {
            r0 = r22 & 16
            if (r0 == 0) goto L7
            r0 = 0
            r9 = r0
            goto L9
        L7:
            r9 = r21
        L9:
            r12 = 3
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r1 = r13
            r2 = r14
            r4 = r16
            r6 = r18
            r8 = r20
            r1.p(r2, r4, r6, r8, r9, r10, r11, r12)
            return
    }

    static long i0(long r2, long r4) {
            float r0 = Y.i.d(r2)
            float r1 = Y.c.d(r4)
            float r0 = r0 - r1
            float r2 = Y.i.b(r2)
            float r3 = Y.c.e(r4)
            float r2 = r2 - r3
            long r2 = Y.d.E(r0, r2)
            return r2
    }

    static /* synthetic */ void o(b0.InterfaceC0275d r7, Z.I r8, Z.J r9, float r10, b0.g r11, int r12) {
            r0 = r12 & 4
            if (r0 == 0) goto L6
            r10 = 1065353216(0x3f800000, float:1.0)
        L6:
            r3 = r10
            r10 = r12 & 8
            if (r10 == 0) goto Ld
            b0.f r11 = b0.C0277f.f3758b
        Ld:
            r4 = r11
            r10 = r12 & 32
            if (r10 == 0) goto L15
            r10 = 3
        L13:
            r6 = r10
            goto L17
        L15:
            r10 = 0
            goto L13
        L17:
            r5 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.j(r1, r2, r3, r4, r5, r6)
            return
    }

    static void y(q0.C0745F r9, A.Z r10, Z.C0211l r11) {
            b0.f r2 = b0.C0277f.f3758b
            r5 = 3
            b0.b r0 = r9.f6130d
            r7 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            b0.a r9 = r0.f3753d
            Z.p r9 = r9.f3751c
            r6 = 1
            r1 = 0
            r4 = r11
            Z.g r11 = r0.c(r1, r2, r3, r4, r5, r6)
            r9.c(r10, r7, r11)
            return
    }

    void F(long r1, float r3, long r4, float r6, b0.AbstractC0274c r7, Z.C0211l r8, int r9);

    F0.n S();

    void T(long r1, float r3, float r4, long r5, long r7, float r9, b0.AbstractC0274c r10, Z.C0211l r11, int r12);

    void X(long r1, long r3, long r5, float r7, b0.AbstractC0274c r8, Z.C0211l r9, int r10);

    default long g() {
            r2 = this;
            F0.n r0 = r2.S()
            long r0 = r0.p()
            return r0
    }

    L0.k getLayoutDirection();

    void j(Z.I r1, Z.J r2, float r3, b0.AbstractC0274c r4, Z.C0211l r5, int r6);

    void j0(A.Z r1, long r2, long r4, long r6, long r8, float r10, b0.AbstractC0274c r11, Z.C0211l r12, int r13, int r14);

    void p(long r1, long r3, long r5, float r7, int r8, float r9, Z.C0211l r10, int r11);

    default long v() {
            r2 = this;
            F0.n r0 = r2.S()
            long r0 = r0.p()
            long r0 = Y.d.T(r0)
            return r0
    }
}
