package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final C.C0045h f749a = null;

    static {
            C.h r0 = new C.h
            r1 = 1034147594(0x3da3d70a, float:0.08)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r3 = 1042536202(0x3e23d70a, float:0.16)
            r0.<init>(r3, r2, r1, r2)
            D.k0.f749a = r0
            return
    }

    public static final void a(kotlin.jvm.functions.Function0 r35, O.o r36, S.q r37, kotlin.jvm.functions.Function2 r38, kotlin.jvm.functions.Function2 r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, Z.O r42, long r43, long r45, long r47, long r49, float r51, O0.w r52, G.C0113p r53, int r54, int r55) {
            r14 = r53
            r0 = 16
            r1 = 2
            r2 = -2081346864(0xffffffff83f12ad0, float:-1.4174536E-36)
            r14.W(r2)
            r2 = r54 & 6
            r15 = r35
            if (r2 != 0) goto L1d
            boolean r2 = r14.h(r15)
            if (r2 == 0) goto L19
            r2 = 4
            goto L1a
        L19:
            r2 = r1
        L1a:
            r2 = r54 | r2
            goto L1f
        L1d:
            r2 = r54
        L1f:
            r3 = r54 & 48
            r12 = r36
            if (r3 != 0) goto L30
            boolean r3 = r14.h(r12)
            if (r3 == 0) goto L2e
            r3 = 32
            goto L2f
        L2e:
            r3 = r0
        L2f:
            r2 = r2 | r3
        L30:
            r2 = r2 | 28032(0x6d80, float:3.9281E-41)
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r54 & r3
            r13 = r40
            if (r3 != 0) goto L46
            boolean r3 = r14.h(r13)
            if (r3 == 0) goto L43
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L45
        L43:
            r3 = 65536(0x10000, float:9.1835E-41)
        L45:
            r2 = r2 | r3
        L46:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r54 & r3
            r10 = r41
            if (r3 != 0) goto L5a
            boolean r3 = r14.h(r10)
            if (r3 == 0) goto L57
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L59
        L57:
            r3 = 524288(0x80000, float:7.34684E-40)
        L59:
            r2 = r2 | r3
        L5a:
            r3 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r54 & r3
            if (r3 != 0) goto L63
            r3 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 | r3
        L63:
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r54 & r3
            r8 = r43
            if (r3 != 0) goto L77
            boolean r3 = r14.e(r8)
            if (r3 == 0) goto L74
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto L76
        L74:
            r3 = 33554432(0x2000000, float:9.403955E-38)
        L76:
            r2 = r2 | r3
        L77:
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r54 & r3
            if (r3 != 0) goto L80
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2 = r2 | r3
        L80:
            r3 = r55 & 6
            if (r3 != 0) goto L87
            r1 = r55 | 2
            goto L89
        L87:
            r1 = r55
        L89:
            r3 = r55 & 48
            if (r3 != 0) goto L8e
            r1 = r1 | r0
        L8e:
            r0 = r1 | 3456(0xd80, float:4.843E-42)
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r1 & r2
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r3) goto Lbd
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r1 != r3) goto Lbd
            boolean r1 = r53.B()
            if (r1 != 0) goto La6
            goto Lbd
        La6:
            r53.P()
            r3 = r37
            r4 = r38
            r5 = r39
            r8 = r42
            r11 = r45
            r13 = r47
            r15 = r49
            r17 = r51
            r18 = r52
            goto L161
        Lbd:
            r53.R()
            r1 = r54 & 1
            r3 = -1908408321(0xffffffff8e3fffff, float:-2.3665825E-30)
            if (r1 == 0) goto Le8
            boolean r1 = r53.z()
            if (r1 == 0) goto Lce
            goto Le8
        Lce:
            r53.P()
            r1 = r2 & r3
            r0 = r0 & (-127(0xffffffffffffff81, float:NaN))
            r21 = r37
            r22 = r38
            r23 = r39
            r24 = r42
            r25 = r45
            r27 = r47
            r29 = r49
            r31 = r51
            r32 = r52
            goto L122
        Le8:
            S.n r1 = S.n.f2860a
            float r4 = D.AbstractC0046a.f636a
            int r4 = F.b.f1045a
            Z.O r4 = D.v0.a(r4, r14)
            int r5 = F.b.f1050f
            long r5 = D.E.c(r5, r14)
            r2 = r2 & r3
            int r3 = F.b.f1046b
            long r16 = D.E.c(r3, r14)
            int r3 = F.b.f1048d
            long r18 = D.E.c(r3, r14)
            r0 = r0 & (-127(0xffffffffffffff81, float:NaN))
            float r3 = D.AbstractC0046a.f636a
            O0.w r7 = new O0.w
            r7.<init>()
            r11 = 0
            r21 = r1
            r1 = r2
            r31 = r3
            r24 = r4
            r25 = r5
            r32 = r7
            r22 = r11
            r23 = r22
            r27 = r16
            r29 = r18
        L122:
            r53.q()
            r2 = 2147483646(0x7ffffffe, float:NaN)
            r19 = r1 & r2
            r0 = r0 & 8190(0x1ffe, float:1.1477E-41)
            r20 = r0
            r0 = r35
            r1 = r36
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r40
            r6 = r41
            r7 = r24
            r8 = r43
            r10 = r25
            r12 = r27
            r14 = r29
            r16 = r31
            r17 = r32
            r18 = r53
            D.AbstractC0064n.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r16, r17, r18, r19, r20)
            r3 = r21
            r4 = r22
            r5 = r23
            r8 = r24
            r11 = r25
            r13 = r27
            r15 = r29
            r17 = r31
            r18 = r32
        L161:
            G.s0 r9 = r53.t()
            if (r9 == 0) goto L187
            D.k r10 = new D.k
            r0 = r10
            r21 = 1
            r1 = r35
            r2 = r36
            r6 = r40
            r7 = r41
            r33 = r9
            r34 = r10
            r9 = r43
            r19 = r54
            r20 = r55
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r18, r19, r20, r21)
            r0 = r33
            r1 = r34
            r0.f1552d = r1
        L187:
            return
    }

    public static final void b(kotlin.jvm.functions.Function0 r19, S.q r20, boolean r21, Z.O r22, D.C0069t r23, D.k0 r24, r.H r25, q.C0735i r26, G.C0113p r27, int r28) {
            r2 = r20
            r14 = r21
            r15 = r23
            r1 = r25
            r0 = r26
            r13 = r27
            r12 = r28
            O.o r3 = o1.AbstractC0594c.f5420d
            r4 = 650121315(0x26c01063, float:1.3327118E-15)
            r13.W(r4)
            r4 = r12 & 6
            r5 = 4
            r11 = r19
            if (r4 != 0) goto L28
            boolean r4 = r13.h(r11)
            if (r4 == 0) goto L24
            goto L25
        L24:
            r5 = 2
        L25:
            r4 = r12 | r5
            goto L29
        L28:
            r4 = r12
        L29:
            r5 = r12 & 48
            if (r5 != 0) goto L39
            boolean r5 = r13.f(r2)
            if (r5 == 0) goto L36
            r5 = 32
            goto L38
        L36:
            r5 = 16
        L38:
            r4 = r4 | r5
        L39:
            r5 = r12 & 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L49
            boolean r5 = r13.g(r14)
            if (r5 == 0) goto L46
            goto L48
        L46:
            r6 = 128(0x80, float:1.8E-43)
        L48:
            r4 = r4 | r6
        L49:
            r5 = r12 & 3072(0xc00, float:4.305E-42)
            r10 = r22
            if (r5 != 0) goto L5b
            boolean r5 = r13.f(r10)
            if (r5 == 0) goto L58
            r5 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r5 = 1024(0x400, float:1.435E-42)
        L5a:
            r4 = r4 | r5
        L5b:
            r5 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L6b
            boolean r5 = r13.f(r15)
            if (r5 == 0) goto L68
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r5 = 8192(0x2000, float:1.148E-41)
        L6a:
            r4 = r4 | r5
        L6b:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r12
            r9 = r24
            if (r5 != 0) goto L7e
            boolean r5 = r13.f(r9)
            if (r5 == 0) goto L7b
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L7d
        L7b:
            r5 = 65536(0x10000, float:9.1835E-41)
        L7d:
            r4 = r4 | r5
        L7e:
            r5 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 & r12
            r6 = 0
            if (r5 != 0) goto L90
            boolean r5 = r13.f(r6)
            if (r5 == 0) goto L8d
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r5 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r4 = r4 | r5
        L90:
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 & r12
            if (r5 != 0) goto La1
            boolean r5 = r13.f(r1)
            if (r5 == 0) goto L9e
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto La0
        L9e:
            r5 = 4194304(0x400000, float:5.877472E-39)
        La0:
            r4 = r4 | r5
        La1:
            r5 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r5 & r12
            if (r5 != 0) goto Lb2
            boolean r5 = r13.f(r0)
            if (r5 == 0) goto Laf
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb1
        Laf:
            r5 = 33554432(0x2000000, float:9.403955E-38)
        Lb1:
            r4 = r4 | r5
        Lb2:
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r5 = r5 & r12
            if (r5 != 0) goto Lc3
            boolean r3 = r13.h(r3)
            if (r3 == 0) goto Lc0
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lc2
        Lc0:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        Lc2:
            r4 = r4 | r3
        Lc3:
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r4
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto Ld9
            boolean r3 = r27.B()
            if (r3 != 0) goto Ld3
            goto Ld9
        Ld3:
            r27.P()
            r2 = r13
            goto L187
        Ld9:
            r27.R()
            r3 = r12 & 1
            if (r3 == 0) goto Lea
            boolean r3 = r27.z()
            if (r3 == 0) goto Le7
            goto Lea
        Le7:
            r27.P()
        Lea:
            r27.q()
            r3 = -239156623(0xfffffffff1bec271, float:-1.889191E30)
            r13.U(r3)
            G.W r3 = G.C0105l.f1474a
            if (r0 != 0) goto L10a
            java.lang.Object r4 = r27.K()
            if (r4 != r3) goto L105
            q.i r4 = new q.i
            r4.<init>()
            r13.e0(r4)
        L105:
            q.i r4 = (q.C0735i) r4
            r16 = r4
            goto L10c
        L10a:
            r16 = r0
        L10c:
            r3 = 0
            r13.p(r3)
            if (r14 == 0) goto L116
            long r4 = r15.f857a
        L114:
            r6 = r4
            goto L119
        L116:
            long r4 = r15.f859c
            goto L114
        L119:
            if (r14 == 0) goto L11e
            long r4 = r15.f858b
            goto L120
        L11e:
            long r4 = r15.f860d
        L120:
            r8 = -239150048(0xfffffffff1bedc20, float:-1.8901845E30)
            r13.U(r8)
            r13.p(r3)
            float r8 = (float) r3
            D.y r3 = D.C0074y.f891f
            S.q r18 = x0.j.a(r2, r3)
            D.A r3 = new D.A
            r3.<init>(r4, r1)
            r0 = 956488494(0x3902db2e, float:1.2479417E-4)
            O.o r0 = O.t.b(r0, r3, r13)
            r3 = 0
            float r3 = (float) r3
            G.z r1 = D.z0.f906a
            java.lang.Object r17 = r13.k(r1)
            r2 = r17
            L0.e r2 = (L0.e) r2
            float r2 = r2.f1907d
            float r2 = r2 + r3
            G.z r3 = D.I.f572a
            r17 = r8
            Z.t r8 = new Z.t
            r8.<init>(r4)
            G.q0 r3 = r3.a(r8)
            L0.e r4 = new L0.e
            r4.<init>(r2)
            G.q0 r1 = r1.a(r4)
            G.q0[] r1 = new G.C0116q0[]{r3, r1}
            D.y0 r8 = new D.y0
            r3 = r8
            r4 = r18
            r5 = r22
            r14 = r8
            r8 = r2
            r9 = r16
            r10 = r21
            r11 = r19
            r12 = r17
            r2 = r13
            r13 = r0
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13)
            r0 = 1279702876(0x4c46b75c, float:5.209227E7)
            O.o r0 = O.t.b(r0, r14, r2)
            r3 = 56
            G.C0089d.b(r1, r0, r2, r3)
        L187:
            G.s0 r11 = r27.t()
            if (r11 == 0) goto L1a8
            D.B r12 = new D.B
            r10 = 0
            r0 = r12
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f1552d = r12
        L1a8:
            return
    }

    public static final void c(S.q r13, float r14, long r15, G.C0113p r17, int r18, int r19) {
            r2 = r14
            r3 = r15
            r0 = r17
            r5 = r18
            r1 = 75144485(0x47a9d25, float:2.9459516E-36)
            r0.W(r1)
            r1 = r19 & 1
            if (r1 == 0) goto L15
            r6 = r5 | 6
            r7 = r6
            r6 = r13
            goto L27
        L15:
            r6 = r5 & 6
            if (r6 != 0) goto L25
            r6 = r13
            boolean r7 = r0.f(r13)
            if (r7 == 0) goto L22
            r7 = 4
            goto L23
        L22:
            r7 = 2
        L23:
            r7 = r7 | r5
            goto L27
        L25:
            r6 = r13
            r7 = r5
        L27:
            r8 = r5 & 48
            r9 = 32
            if (r8 != 0) goto L38
            boolean r8 = r0.c(r14)
            if (r8 == 0) goto L35
            r8 = r9
            goto L37
        L35:
            r8 = 16
        L37:
            r7 = r7 | r8
        L38:
            r8 = r5 & 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r8 != 0) goto L49
            boolean r8 = r0.e(r3)
            if (r8 == 0) goto L46
            r8 = r10
            goto L48
        L46:
            r8 = 128(0x80, float:1.8E-43)
        L48:
            r7 = r7 | r8
        L49:
            r8 = r7 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r8 != r11) goto L5b
            boolean r8 = r17.B()
            if (r8 != 0) goto L56
            goto L5b
        L56:
            r17.P()
            r1 = r6
            goto Lb3
        L5b:
            r17.R()
            r8 = r5 & 1
            if (r8 == 0) goto L6e
            boolean r8 = r17.z()
            if (r8 == 0) goto L69
            goto L6e
        L69:
            r17.P()
        L6c:
            r1 = r6
            goto L72
        L6e:
            if (r1 == 0) goto L6c
            S.n r1 = S.n.f2860a
        L72:
            r17.q()
            androidx.compose.foundation.layout.FillElement r6 = androidx.compose.foundation.layout.b.f3476a
            S.q r6 = r1.i(r6)
            S.q r6 = androidx.compose.foundation.layout.b.f(r6, r14)
            r8 = r7 & 112(0x70, float:1.57E-43)
            r11 = 1
            r12 = 0
            if (r8 != r9) goto L87
            r8 = r11
            goto L88
        L87:
            r8 = r12
        L88:
            r9 = r7 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            if (r9 <= r10) goto L94
            boolean r9 = r0.e(r3)
            if (r9 != 0) goto L9a
        L94:
            r7 = r7 & 384(0x180, float:5.38E-43)
            if (r7 != r10) goto L99
            goto L9a
        L99:
            r11 = r12
        L9a:
            r7 = r8 | r11
            java.lang.Object r8 = r17.K()
            if (r7 != 0) goto La6
            G.W r7 = G.C0105l.f1474a
            if (r8 != r7) goto Lae
        La6:
            D.L r8 = new D.L
            r8.<init>(r14, r3)
            r0.e0(r8)
        Lae:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            Y.f.b(r6, r8, r0, r12)
        Lb3:
            G.s0 r7 = r17.t()
            if (r7 == 0) goto Lc7
            D.M r8 = new D.M
            r0 = r8
            r2 = r14
            r3 = r15
            r5 = r18
            r6 = r19
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f1552d = r8
        Lc7:
            return
    }

    public static final void d(kotlin.jvm.functions.Function0 r22, S.q r23, boolean r24, Z.O r25, D.C0069t r26, D.k0 r27, r.H r28, q.C0735i r29, G.C0113p r30, int r31) {
            r10 = r30
            r11 = r31
            r0 = 1
            O.o r1 = o1.AbstractC0594c.f5420d
            r2 = -2106428362(0xffffffff82727436, float:-1.7812703E-37)
            r10.W(r2)
            r2 = r11 & 6
            r12 = r22
            if (r2 != 0) goto L1e
            boolean r2 = r10.h(r12)
            if (r2 == 0) goto L1b
            r2 = 4
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r11
            goto L1f
        L1e:
            r2 = r11
        L1f:
            r3 = r2 | 432(0x1b0, float:6.05E-43)
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L27
            r3 = r2 | 1456(0x5b0, float:2.04E-42)
        L27:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L2d
            r3 = r3 | 8192(0x2000, float:1.148E-41)
        L2d:
            r2 = 115015680(0x6db0000, float:8.2378644E-35)
            r2 = r2 | r3
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 & r11
            if (r3 != 0) goto L41
            boolean r1 = r10.h(r1)
            if (r1 == 0) goto L3e
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L40
        L3e:
            r1 = 268435456(0x10000000, float:2.524355E-29)
        L40:
            r2 = r2 | r1
        L41:
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r1 & r2
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r3) goto L64
            boolean r1 = r30.B()
            if (r1 != 0) goto L51
            goto L64
        L51:
            r30.P()
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            goto Lf2
        L64:
            r30.R()
            r1 = r11 & 1
            r3 = -64513(0xffffffffffff03ff, float:NaN)
            if (r1 == 0) goto L89
            boolean r1 = r30.z()
            if (r1 == 0) goto L75
            goto L89
        L75:
            r30.P()
            r0 = r2 & r3
            r13 = r23
            r14 = r24
            r15 = r25
            r16 = r26
            r17 = r27
            r18 = r28
            r19 = r29
            goto Lcd
        L89:
            S.n r1 = S.n.f2860a
            r.H r4 = D.AbstractC0070u.f866a
            r4 = 5
            Z.O r4 = D.v0.a(r4, r10)
            G.T0 r5 = D.E.f560a
            java.lang.Object r5 = r10.k(r5)
            D.C r5 = (D.C) r5
            D.t r6 = r5.f503K
            if (r6 != 0) goto Lbd
            D.t r6 = new D.t
            long r18 = Z.C0218t.f3287f
            r7 = 26
            long r16 = D.E.b(r5, r7)
            r7 = 18
            long r7 = D.E.b(r5, r7)
            r9 = 1052938076(0x3ec28f5c, float:0.38)
            long r20 = Z.C0218t.b(r9, r7)
            r13 = r6
            r14 = r18
            r13.<init>(r14, r16, r18, r20)
            r5.f503K = r6
        Lbd:
            r2 = r2 & r3
            r.H r3 = D.AbstractC0070u.f866a
            r5 = 0
            r14 = r0
            r13 = r1
            r0 = r2
            r18 = r3
            r15 = r4
            r17 = r5
            r19 = r17
            r16 = r6
        Lcd:
            r30.q()
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r9 = r0 & r1
            r0 = r22
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r30
            b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
        Lf2:
            G.s0 r13 = r30.t()
            if (r13 == 0) goto L105
            D.B r14 = new D.B
            r10 = 1
            r0 = r14
            r1 = r22
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r13.f1552d = r14
        L105:
            return
    }
}
