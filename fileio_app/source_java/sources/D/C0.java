package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C0 {

    /* renamed from: a  reason: collision with root package name */
    public static final G.C0130z f531a = null;

    static {
            G.W r0 = G.W.f1429i
            D.D r1 = D.D.f542p
            G.z r2 = new G.z
            r2.<init>(r0, r1)
            D.C0.f531a = r2
            return
    }

    public static final void a(z0.C1003G r3, O.o r4, G.C0113p r5, int r6) {
            r0 = -460300127(0xffffffffe49060a1, float:-2.1306352E22)
            r5.W(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L15
            boolean r0 = r5.f(r3)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r6
            goto L16
        L15:
            r0 = r6
        L16:
            r1 = r6 & 48
            if (r1 != 0) goto L26
            boolean r1 = r5.h(r4)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L37
            boolean r1 = r5.B()
            if (r1 != 0) goto L33
            goto L37
        L33:
            r5.P()
            goto L4f
        L37:
            G.z r1 = D.C0.f531a
            java.lang.Object r2 = r5.k(r1)
            z0.G r2 = (z0.C1003G) r2
            z0.G r2 = r2.d(r3)
            G.q0 r1 = r1.a(r2)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            G.C0089d.a(r1, r4, r5, r0)
        L4f:
            G.s0 r5 = r5.t()
            if (r5 == 0) goto L5d
            D.A0 r0 = new D.A0
            r1 = 0
            r0.<init>(r6, r1, r3, r4)
            r5.f1552d = r0
        L5d:
            return
    }

    public static final void b(java.lang.String r37, S.q r38, long r39, long r41, E0.j r43, E0.l r44, E0.r r45, long r46, K0.h r48, K0.g r49, long r50, int r52, boolean r53, int r54, int r55, kotlin.jvm.functions.Function1 r56, z0.C1003G r57, G.C0113p r58, int r59, int r60, int r61) {
            r3 = r39
            r0 = r58
            r14 = r59
            r15 = r60
            r13 = r61
            r1 = -2055108902(0xffffffff858186da, float:-1.2180638E-35)
            r0.W(r1)
            r1 = r14 & 6
            if (r1 != 0) goto L21
            r1 = r37
            boolean r6 = r0.f(r1)
            if (r6 == 0) goto L1e
            r6 = 4
            goto L1f
        L1e:
            r6 = 2
        L1f:
            r6 = r6 | r14
            goto L24
        L21:
            r1 = r37
            r6 = r14
        L24:
            r7 = r13 & 2
            if (r7 == 0) goto L2d
            r6 = r6 | 48
        L2a:
            r10 = r38
            goto L3f
        L2d:
            r10 = r14 & 48
            if (r10 != 0) goto L2a
            r10 = r38
            boolean r11 = r0.f(r10)
            if (r11 == 0) goto L3c
            r11 = 32
            goto L3e
        L3c:
            r11 = 16
        L3e:
            r6 = r6 | r11
        L3f:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L4f
            boolean r11 = r0.e(r3)
            if (r11 == 0) goto L4c
            r11 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r11 = 128(0x80, float:1.8E-43)
        L4e:
            r6 = r6 | r11
        L4f:
            r11 = r13 & 8
            r16 = 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L5a
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r8 = r41
            goto L6d
        L5a:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            r8 = r41
            if (r2 != 0) goto L6d
            boolean r19 = r0.e(r8)
            if (r19 == 0) goto L69
            r19 = 2048(0x800, float:2.87E-42)
            goto L6b
        L69:
            r19 = r16
        L6b:
            r6 = r6 | r19
        L6d:
            r2 = r6 | 24576(0x6000, float:3.4438E-41)
            r20 = r13 & 32
            r21 = 221184(0x36000, float:3.09945E-40)
            if (r20 == 0) goto L7b
            r2 = r6 | r21
        L78:
            r6 = r44
            goto L8f
        L7b:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r14
            if (r6 != 0) goto L78
            r6 = r44
            boolean r22 = r0.f(r6)
            if (r22 == 0) goto L8b
            r22 = 131072(0x20000, float:1.83671E-40)
            goto L8d
        L8b:
            r22 = 65536(0x10000, float:9.1835E-41)
        L8d:
            r2 = r2 | r22
        L8f:
            r22 = r13 & 64
            r23 = 1572864(0x180000, float:2.204052E-39)
            if (r22 == 0) goto L9a
            r2 = r2 | r23
            r5 = r45
            goto Lad
        L9a:
            r24 = r14 & r23
            r5 = r45
            if (r24 != 0) goto Lad
            boolean r25 = r0.f(r5)
            if (r25 == 0) goto La9
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto Lab
        La9:
            r25 = 524288(0x80000, float:7.34684E-40)
        Lab:
            r2 = r2 | r25
        Lad:
            r12 = r13 & 128(0x80, float:1.8E-43)
            r26 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto Lb8
            r2 = r2 | r26
            r5 = r46
            goto Lcb
        Lb8:
            r26 = r14 & r26
            r5 = r46
            if (r26 != 0) goto Lcb
            boolean r26 = r0.e(r5)
            if (r26 == 0) goto Lc7
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc9
        Lc7:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lc9:
            r2 = r2 | r26
        Lcb:
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r2 | r26
            r1 = r13 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lda
            r26 = 905969664(0x36000000, float:1.9073486E-6)
            r26 = r2 | r26
        Ld7:
            r2 = r49
            goto Lee
        Lda:
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 & r14
            if (r2 != 0) goto Ld7
            r2 = r49
            boolean r27 = r0.f(r2)
            if (r27 == 0) goto Lea
            r27 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lec
        Lea:
            r27 = 268435456(0x10000000, float:2.524355E-29)
        Lec:
            r26 = r26 | r27
        Lee:
            r2 = r13 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lf7
            r17 = r15 | 6
            r5 = r50
            goto L10d
        Lf7:
            r27 = r15 & 6
            r5 = r50
            if (r27 != 0) goto L10b
            boolean r27 = r0.e(r5)
            if (r27 == 0) goto L106
            r24 = 4
            goto L108
        L106:
            r24 = 2
        L108:
            r17 = r15 | r24
            goto L10d
        L10b:
            r17 = r15
        L10d:
            r5 = r13 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L116
            r17 = r17 | 48
        L113:
            r6 = r17
            goto L12d
        L116:
            r6 = r15 & 48
            if (r6 != 0) goto L12a
            r6 = r52
            boolean r24 = r0.d(r6)
            if (r24 == 0) goto L125
            r18 = 32
            goto L127
        L125:
            r18 = 16
        L127:
            r17 = r17 | r18
            goto L113
        L12a:
            r6 = r52
            goto L113
        L12d:
            r8 = r6 | 384(0x180, float:5.38E-43)
            r9 = r13 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L138
            r8 = r6 | 3456(0xd80, float:4.843E-42)
        L135:
            r6 = r54
            goto L14b
        L138:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L135
            r6 = r54
            boolean r17 = r0.d(r6)
            if (r17 == 0) goto L147
            r25 = 2048(0x800, float:2.87E-42)
            goto L149
        L147:
            r25 = r16
        L149:
            r8 = r8 | r25
        L14b:
            r16 = r8 | r21
            r17 = r15 & r23
            if (r17 != 0) goto L156
            r16 = 745472(0xb6000, float:1.044629E-39)
            r16 = r8 | r16
        L156:
            r8 = 306783379(0x12492493, float:6.34695E-28)
            r8 = r26 & r8
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r6) goto L193
            r6 = 599187(0x92493, float:8.3964E-40)
            r6 = r16 & r6
            r8 = 599186(0x92492, float:8.39638E-40)
            if (r6 != r8) goto L193
            boolean r6 = r58.B()
            if (r6 != 0) goto L171
            goto L193
        L171:
            r58.P()
            r5 = r41
            r7 = r43
            r8 = r44
            r9 = r45
            r12 = r48
            r13 = r49
            r21 = r50
            r16 = r52
            r17 = r53
            r18 = r54
            r19 = r55
            r20 = r56
            r23 = r57
            r2 = r10
            r10 = r46
            goto L2d3
        L193:
            r58.R()
            r6 = r14 & 1
            r8 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r6 == 0) goto L1c9
            boolean r6 = r58.z()
            if (r6 == 0) goto L1a4
            goto L1c9
        L1a4:
            r58.P()
            r1 = r16 & r8
            r6 = r41
            r11 = r43
            r17 = r44
            r18 = r45
            r19 = r46
            r2 = r49
            r21 = r50
            r5 = r52
            r8 = r53
            r9 = r54
            r12 = r55
            r16 = r56
            r23 = r57
            r24 = r1
            r1 = r48
            goto L21c
        L1c9:
            if (r7 == 0) goto L1ce
            S.n r6 = S.n.f2860a
            r10 = r6
        L1ce:
            if (r11 == 0) goto L1d3
            long r6 = L0.m.f1922c
            goto L1d5
        L1d3:
            r6 = r41
        L1d5:
            r11 = 0
            if (r20 == 0) goto L1db
            r17 = r11
            goto L1dd
        L1db:
            r17 = r44
        L1dd:
            if (r22 == 0) goto L1e2
            r18 = r11
            goto L1e4
        L1e2:
            r18 = r45
        L1e4:
            if (r12 == 0) goto L1e9
            long r19 = L0.m.f1922c
            goto L1eb
        L1e9:
            r19 = r46
        L1eb:
            if (r1 == 0) goto L1ef
            r1 = r11
            goto L1f1
        L1ef:
            r1 = r49
        L1f1:
            if (r2 == 0) goto L1f6
            long r21 = L0.m.f1922c
            goto L1f8
        L1f6:
            r21 = r50
        L1f8:
            r2 = 1
            if (r5 == 0) goto L1fd
            r5 = r2
            goto L1ff
        L1fd:
            r5 = r52
        L1ff:
            if (r9 == 0) goto L205
            r9 = 2147483647(0x7fffffff, float:NaN)
            goto L207
        L205:
            r9 = r54
        L207:
            G.z r12 = D.C0.f531a
            java.lang.Object r12 = r0.k(r12)
            z0.G r12 = (z0.C1003G) r12
            r8 = r16 & r8
            r24 = r8
            r16 = r11
            r23 = r12
            r8 = r2
            r12 = r8
            r2 = r1
            r1 = r16
        L21c:
            r58.q()
            r13 = -1827892941(0xffffffff930c9133, float:-1.7742073E-27)
            r0.U(r13)
            r27 = 16
            int r13 = (r3 > r27 ? 1 : (r3 == r27 ? 0 : -1))
            if (r13 == 0) goto L22f
            r29 = r39
            r3 = 0
            goto L24f
        L22f:
            r4 = -1827892168(0xffffffff930c9438, float:-1.7743562E-27)
            r0.U(r4)
            long r29 = r23.b()
            int r4 = (r29 > r27 ? 1 : (r29 == r27 ? 0 : -1))
            if (r4 == 0) goto L23f
        L23d:
            r3 = 0
            goto L24c
        L23f:
            G.z r4 = D.I.f572a
            java.lang.Object r4 = r0.k(r4)
            Z.t r4 = (Z.C0218t) r4
            long r3 = r4.f3290a
            r29 = r3
            goto L23d
        L24c:
            r0.p(r3)
        L24f:
            r0.p(r3)
            if (r2 == 0) goto L257
            int r3 = r2.f1829a
            goto L259
        L257:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
        L259:
            r4 = 16609104(0xfd6f50, float:2.3274312E-38)
            r41 = r23
            r42 = r29
            r44 = r6
            r46 = r17
            r47 = r11
            r48 = r18
            r49 = r19
            r51 = r1
            r52 = r3
            r53 = r21
            r55 = r4
            z0.G r3 = z0.C1003G.e(r41, r42, r44, r46, r47, r48, r49, r51, r52, r53, r55)
            r4 = r26 & 126(0x7e, float:1.77E-43)
            int r13 = r24 >> 6
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r13
            int r13 = r24 << 9
            r24 = 57344(0xe000, float:8.0356E-41)
            r24 = r13 & r24
            r4 = r4 | r24
            r24 = 458752(0x70000, float:6.42848E-40)
            r24 = r13 & r24
            r4 = r4 | r24
            r24 = 3670016(0x380000, float:5.142788E-39)
            r24 = r13 & r24
            r4 = r4 | r24
            r24 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r24
            r4 = r4 | r13
            r13 = 256(0x100, float:3.59E-43)
            r24 = 0
            r41 = r37
            r42 = r10
            r43 = r3
            r44 = r16
            r45 = r5
            r46 = r8
            r47 = r9
            r48 = r12
            r49 = r24
            r50 = r58
            r51 = r4
            r52 = r13
            w.N.a(r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            r13 = r2
            r2 = r10
            r33 = r12
            r12 = r1
            r34 = r16
            r16 = r5
            r5 = r6
            r7 = r11
            r10 = r19
            r19 = r33
            r20 = r34
            r35 = r17
            r17 = r8
            r8 = r35
            r36 = r18
            r18 = r9
            r9 = r36
        L2d3:
            G.s0 r3 = r58.t()
            if (r3 == 0) goto L2f7
            D.B0 r4 = new D.B0
            r0 = r4
            r1 = r37
            r31 = r3
            r32 = r4
            r3 = r39
            r14 = r21
            r21 = r23
            r22 = r59
            r23 = r60
            r24 = r61
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r0 = r31
            r1 = r32
            r0.f1552d = r1
        L2f7:
            return
    }
}
