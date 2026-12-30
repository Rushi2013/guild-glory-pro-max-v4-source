package D;
/* renamed from: D.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0068s {

    /* renamed from: a  reason: collision with root package name */
    public static final O0.F f850a = null;

    static {
            O0.F r0 = new O0.F
            r1 = 14
            r2 = 1
            r0.<init>(r1, r2)
            D.AbstractC0068s.f850a = r0
            return
    }

    public static final void a(boolean r30, kotlin.jvm.functions.Function0 r31, S.q r32, long r33, n.o0 r35, O0.F r36, Z.O r37, long r38, float r40, float r41, O.o r42, G.C0113p r43, int r44, int r45) {
            r0 = r43
            r14 = r44
            r1 = 0
            r2 = 1
            r3 = 1431928300(0x55597dec, float:1.4945928E13)
            r0.W(r3)
            r3 = r14 & 6
            if (r3 != 0) goto L1d
            r3 = r30
            boolean r4 = r0.g(r3)
            if (r4 == 0) goto L1a
            r4 = 4
            goto L1b
        L1a:
            r4 = 2
        L1b:
            r4 = r4 | r14
            goto L20
        L1d:
            r3 = r30
            r4 = r14
        L20:
            r5 = r14 & 48
            r6 = 32
            r7 = 16
            if (r5 != 0) goto L35
            r5 = r31
            boolean r8 = r0.h(r5)
            if (r8 == 0) goto L32
            r8 = r6
            goto L33
        L32:
            r8 = r7
        L33:
            r4 = r4 | r8
            goto L37
        L35:
            r5 = r31
        L37:
            r8 = r4 | 3456(0xd80, float:4.843E-42)
            r9 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L3f
            r8 = r4 | 11648(0x2d80, float:1.6322E-41)
        L3f:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 | r8
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r14
            if (r9 != 0) goto L4a
            r4 = 720896(0xb0000, float:1.01019E-39)
            r4 = r4 | r8
        L4a:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r14
            if (r8 != 0) goto L52
            r8 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 | r8
        L52:
            r8 = 905969664(0x36000000, float:1.9073486E-6)
            r4 = r4 | r8
            r8 = r45 | 6
            r9 = r45 & 48
            r13 = r42
            if (r9 != 0) goto L65
            boolean r9 = r0.h(r13)
            if (r9 == 0) goto L64
            r7 = r6
        L64:
            r8 = r8 | r7
        L65:
            r7 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r7 & r4
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r9) goto L90
            r7 = r8 & 19
            r8 = 18
            if (r7 != r8) goto L90
            boolean r7 = r43.B()
            if (r7 != 0) goto L7b
            goto L90
        L7b:
            r43.P()
            r3 = r32
            r4 = r33
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r11 = r40
            r12 = r41
            goto L1ad
        L90:
            r43.R()
            r7 = r14 & 1
            r8 = -33087489(0xfffffffffe071fff, float:-4.490298E37)
            if (r7 == 0) goto Lb6
            boolean r7 = r43.z()
            if (r7 == 0) goto La1
            goto Lb6
        La1:
            r43.P()
            r4 = r4 & r8
            r7 = r32
            r2 = r33
            r6 = r35
            r9 = r36
            r10 = r37
            r26 = r38
            r8 = r40
            r11 = r41
            goto Le7
        Lb6:
            S.n r7 = S.n.f2860a
            float r9 = (float) r1
            int r10 = java.lang.Float.floatToRawIntBits(r9)
            long r10 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r2 = (long) r9
            long r9 = r10 << r6
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r15
            long r2 = r2 | r9
            n.o0 r6 = Y.d.i0(r43)
            O0.F r9 = D.AbstractC0068s.f850a
            float r10 = D.T.f597a
            int r10 = F.g.f1068b
            Z.O r10 = D.v0.a(r10, r0)
            r11 = 37
            long r15 = D.E.c(r11, r0)
            r4 = r4 & r8
            float r8 = D.T.f597a
            float r11 = D.T.f598b
            r26 = r15
        Le7:
            r43.q()
            java.lang.Object r15 = r43.K()
            G.W r12 = G.C0105l.f1474a
            if (r15 != r12) goto Lfc
            m.L r15 = new m.L
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r15.<init>(r1)
            r0.e0(r15)
        Lfc:
            r1 = r15
            m.L r1 = (m.L) r1
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r30)
            G.j0 r5 = r1.f4680c
            r5.setValue(r15)
            G.j0 r5 = r1.f4679b
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L124
            G.j0 r5 = r1.f4680c
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1a5
        L124:
            java.lang.Object r5 = r43.K()
            if (r5 != r12) goto L13a
            long r13 = Z.T.f3252b
            Z.T r5 = new Z.T
            r5.<init>(r13)
            G.W r13 = G.W.f1429i
            G.j0 r5 = G.C0089d.J(r5, r13)
            r0.e0(r5)
        L13a:
            G.c0 r5 = (G.InterfaceC0088c0) r5
            G.T0 r13 = r0.AbstractC0833m0.f6831f
            java.lang.Object r13 = r0.k(r13)
            L0.b r13 = (L0.b) r13
            r14 = r4 & 7168(0x1c00, float:1.0045E-41)
            r15 = 2048(0x800, float:2.87E-42)
            if (r14 != r15) goto L14c
            r14 = 1
            goto L14d
        L14c:
            r14 = 0
        L14d:
            boolean r15 = r0.f(r13)
            r14 = r14 | r15
            java.lang.Object r15 = r43.K()
            if (r14 != 0) goto L15a
            if (r15 != r12) goto L168
        L15a:
            E.d r15 = new E.d
            D.q r12 = new D.q
            r14 = 0
            r12.<init>(r5, r14)
            r15.<init>(r2, r13, r12)
            r0.e0(r15)
        L168:
            r12 = r15
            E.d r12 = (E.d) r12
            D.o r13 = new D.o
            r15 = r13
            r16 = r7
            r17 = r1
            r18 = r5
            r19 = r6
            r20 = r10
            r21 = r26
            r23 = r8
            r24 = r11
            r25 = r42
            r15.<init>(r16, r17, r18, r19, r20, r21, r23, r24, r25)
            r1 = 2126968933(0x7ec6f865, float:1.3223844E38)
            O.o r1 = O.t.b(r1, r13, r0)
            r5 = r4 & 112(0x70, float:1.57E-43)
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            int r4 = r4 >> 9
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | r5
            r5 = 0
            r32 = r12
            r33 = r31
            r34 = r9
            r35 = r1
            r36 = r43
            r37 = r4
            r38 = r5
            O0.o.a(r32, r33, r34, r35, r36, r37, r38)
        L1a5:
            r4 = r2
            r3 = r7
            r7 = r9
            r12 = r11
            r11 = r8
            r8 = r10
            r9 = r26
        L1ad:
            G.s0 r15 = r43.t()
            if (r15 == 0) goto L1cd
            D.p r14 = new D.p
            r0 = r14
            r1 = r30
            r2 = r31
            r13 = r42
            r28 = r14
            r14 = r44
            r29 = r15
            r15 = r45
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r11, r12, r13, r14, r15)
            r1 = r28
            r0 = r29
            r0.f1552d = r1
        L1cd:
            return
    }

    public static final void b(O.o r27, kotlin.jvm.functions.Function0 r28, S.q r29, kotlin.jvm.functions.Function2 r30, kotlin.jvm.functions.Function2 r31, boolean r32, D.U r33, r.H r34, q.C0735i r35, G.C0113p r36, int r37) {
            r11 = r36
            r0 = 1
            r1 = 1826340448(0x6cdbbe60, float:2.1252302E27)
            r11.W(r1)
            r1 = r37 & 6
            r12 = r27
            if (r1 != 0) goto L1b
            boolean r1 = r11.h(r12)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r37 | r1
            goto L1d
        L1b:
            r1 = r37
        L1d:
            r2 = r37 & 48
            r13 = r28
            if (r2 != 0) goto L2f
            boolean r2 = r11.h(r13)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r1 = r1 | r2
        L2f:
            r2 = 224640(0x36d80, float:3.14788E-40)
            r2 = r2 | r1
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r37 & r3
            if (r3 != 0) goto L3d
            r2 = 748928(0xb6d80, float:1.049472E-39)
            r2 = r2 | r1
        L3d:
            r1 = 113246208(0x6c00000, float:7.2222373E-35)
            r1 = r1 | r2
            r2 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r2 & r1
            r3 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r3) goto L63
            boolean r2 = r36.B()
            if (r2 != 0) goto L50
            goto L63
        L50:
            r36.P()
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r7 = r33
            r8 = r34
            r9 = r35
            goto L110
        L63:
            r36.R()
            r2 = r37 & 1
            r3 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r2 == 0) goto L88
            boolean r2 = r36.z()
            if (r2 == 0) goto L74
            goto L88
        L74:
            r36.P()
            r0 = r1 & r3
            r14 = r29
            r15 = r30
            r16 = r31
            r17 = r32
            r18 = r33
            r19 = r34
            r20 = r35
            goto Le7
        L88:
            S.n r2 = S.n.f2860a
            float r4 = D.T.f597a
            G.T0 r4 = D.E.f560a
            java.lang.Object r4 = r11.k(r4)
            D.C r4 = (D.C) r4
            D.U r5 = r4.f504L
            if (r5 != 0) goto Ld6
            D.U r5 = new D.U
            int r6 = F.f.f1064i
            long r15 = D.E.b(r4, r6)
            int r6 = F.f.f1065j
            long r17 = D.E.b(r4, r6)
            int r6 = F.f.f1066k
            long r19 = D.E.b(r4, r6)
            int r6 = F.f.f1061f
            long r6 = D.E.b(r4, r6)
            float r8 = F.f.f1056a
            long r21 = Z.C0218t.b(r8, r6)
            int r6 = F.f.f1062g
            long r6 = D.E.b(r4, r6)
            float r8 = F.f.f1057b
            long r23 = Z.C0218t.b(r8, r6)
            int r6 = F.f.f1063h
            long r6 = D.E.b(r4, r6)
            float r8 = F.f.f1058c
            long r25 = Z.C0218t.b(r8, r6)
            r14 = r5
            r14.<init>(r15, r17, r19, r21, r23, r25)
            r4.f504L = r5
        Ld6:
            r1 = r1 & r3
            r.H r3 = D.T.f599c
            r4 = 0
            r17 = r0
            r0 = r1
            r14 = r2
            r19 = r3
            r15 = r4
            r16 = r15
            r20 = r16
            r18 = r5
        Le7:
            r36.q()
            r1 = 268435454(0xffffffe, float:2.5243546E-29)
            r10 = r0 & r1
            r0 = r27
            r1 = r28
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r36
            D.Z.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
        L110:
            G.s0 r14 = r36.t()
            if (r14 == 0) goto L125
            D.r r15 = new D.r
            r11 = 0
            r0 = r15
            r1 = r27
            r2 = r28
            r10 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r14.f1552d = r15
        L125:
            return
    }
}
