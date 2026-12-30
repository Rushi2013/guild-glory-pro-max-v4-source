package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class S {
    static {
            D.D r0 = D.D.f537k
            G.U r1 = new G.U
            r1.<init>(r0)
            return
    }

    public static final void a(D.C r11, D.u0 r12, D.D0 r13, G.C0113p r14, int r15) {
            O.o r0 = o1.AbstractC0594c.f5417a
            r1 = -2127166334(0xffffffff81360482, float:-3.3431355E-38)
            r14.W(r1)
            r1 = r15 & 6
            if (r1 != 0) goto L17
            boolean r1 = r14.f(r11)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = 2
        L15:
            r1 = r1 | r15
            goto L18
        L17:
            r1 = r15
        L18:
            r2 = r15 & 48
            if (r2 != 0) goto L28
            boolean r2 = r14.f(r12)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r1 = r1 | r2
        L28:
            r2 = r15 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L38
            boolean r2 = r14.f(r13)
            if (r2 == 0) goto L35
            r2 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r2 = 128(0x80, float:1.8E-43)
        L37:
            r1 = r1 | r2
        L38:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L48
            boolean r0 = r14.h(r0)
            if (r0 == 0) goto L45
            r0 = 2048(0x800, float:2.87E-42)
            goto L47
        L45:
            r0 = 1024(0x400, float:1.435E-42)
        L47:
            r1 = r1 | r0
        L48:
            r0 = r1 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L59
            boolean r0 = r14.B()
            if (r0 != 0) goto L55
            goto L59
        L55:
            r14.P()
            goto Lcf
        L59:
            r14.R()
            r0 = r15 & 1
            if (r0 == 0) goto L6a
            boolean r0 = r14.z()
            if (r0 == 0) goto L67
            goto L6a
        L67:
            r14.P()
        L6a:
            r14.q()
            r0 = 7
            r1 = 0
            n.J r0 = D.l0.a(r1, r0, r14, r1)
            long r1 = r11.f505a
            boolean r3 = r14.e(r1)
            java.lang.Object r4 = r14.K()
            if (r3 != 0) goto L83
            G.W r3 = G.C0105l.f1474a
            if (r4 != r3) goto L92
        L83:
            A.l0 r4 = new A.l0
            r3 = 1053609165(0x3ecccccd, float:0.4)
            long r5 = Z.C0218t.b(r3, r1)
            r4.<init>(r1, r5)
            r14.e0(r4)
        L92:
            A.l0 r4 = (A.l0) r4
            G.T0 r1 = D.E.f560a
            G.q0 r5 = r1.a(r11)
            G.T0 r1 = androidx.compose.foundation.d.f3442a
            G.q0 r6 = r1.a(r0)
            G.T0 r0 = C.B.f320a
            D.F r1 = D.F.f563a
            G.q0 r7 = r0.a(r1)
            G.T0 r0 = D.v0.f876a
            G.q0 r8 = r0.a(r12)
            G.z r0 = A.m0.f170a
            G.q0 r9 = r0.a(r4)
            G.T0 r0 = D.E0.f562a
            G.q0 r10 = r0.a(r13)
            G.q0[] r0 = new G.C0116q0[]{r5, r6, r7, r8, r9, r10}
            D.z r1 = new D.z
            r1.<init>(r13)
            r2 = -1066563262(0xffffffffc06d8942, float:-3.7115026)
            O.o r1 = O.t.b(r2, r1, r14)
            r2 = 56
            G.C0089d.b(r0, r1, r14, r2)
        Lcf:
            G.s0 r14 = r14.t()
            if (r14 == 0) goto Ldc
            A.a r0 = new A.a
            r0.<init>(r11, r12, r13, r15)
            r14.f1552d = r0
        Ldc:
            return
    }
}
