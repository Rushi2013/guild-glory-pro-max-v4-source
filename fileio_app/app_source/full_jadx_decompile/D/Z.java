package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class Z {

    /* renamed from: a  reason: collision with root package name */
    public static final float f630a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final float f631b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public static final float f632c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public static final float f633d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    public static final float f634e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    public static final float f635f = 0.0f;

    static {
            r0 = 48
            float r0 = (float) r0
            D.Z.f630a = r0
            D.Z.f631b = r0
            r0 = 12
            float r0 = (float) r0
            D.Z.f632c = r0
            r0 = 8
            float r0 = (float) r0
            D.Z.f633d = r0
            r0 = 112(0x70, float:1.57E-43)
            float r0 = (float) r0
            D.Z.f634e = r0
            r0 = 280(0x118, float:3.92E-43)
            float r0 = (float) r0
            D.Z.f635f = r0
            return
    }

    public static final void a(S.q r26, m.L r27, G.InterfaceC0088c0 r28, n.o0 r29, Z.O r30, long r31, float r33, float r34, O.o r35, G.C0113p r36, int r37) {
            r1 = r26
            r8 = r27
            r9 = r29
            r10 = r35
            r0 = r36
            r15 = r37
            r2 = 48
            r3 = -151448888(0xfffffffff6f912c8, float:-2.525904E33)
            r0.W(r3)
            r12 = 6
            r3 = r15 & 6
            if (r3 != 0) goto L24
            boolean r3 = r0.f(r1)
            if (r3 == 0) goto L21
            r3 = 4
            goto L22
        L21:
            r3 = 2
        L22:
            r3 = r3 | r15
            goto L25
        L24:
            r3 = r15
        L25:
            r6 = r15 & 48
            if (r6 != 0) goto L3e
            r6 = r15 & 64
            if (r6 != 0) goto L32
            boolean r6 = r0.f(r8)
            goto L36
        L32:
            boolean r6 = r0.h(r8)
        L36:
            if (r6 == 0) goto L3b
            r6 = 32
            goto L3d
        L3b:
            r6 = 16
        L3d:
            r3 = r3 | r6
        L3e:
            r6 = r15 & 384(0x180, float:5.38E-43)
            r14 = r28
            if (r6 != 0) goto L50
            boolean r6 = r0.f(r14)
            if (r6 == 0) goto L4d
            r6 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r6 = 128(0x80, float:1.8E-43)
        L4f:
            r3 = r3 | r6
        L50:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L60
            boolean r6 = r0.f(r9)
            if (r6 == 0) goto L5d
            r6 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r6 = 1024(0x400, float:1.435E-42)
        L5f:
            r3 = r3 | r6
        L60:
            r6 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L74
            r6 = r30
            boolean r16 = r0.f(r6)
            if (r16 == 0) goto L6f
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r16 = 8192(0x2000, float:1.148E-41)
        L71:
            r3 = r3 | r16
            goto L76
        L74:
            r6 = r30
        L76:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r15 & r16
            r13 = r31
            if (r16 != 0) goto L8b
            boolean r17 = r0.e(r13)
            if (r17 == 0) goto L87
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L89
        L87:
            r17 = 65536(0x10000, float:9.1835E-41)
        L89:
            r3 = r3 | r17
        L8b:
            r17 = 1572864(0x180000, float:2.204052E-39)
            r17 = r15 & r17
            r7 = r33
            if (r17 != 0) goto La0
            boolean r18 = r0.c(r7)
            if (r18 == 0) goto L9c
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L9e
        L9c:
            r18 = 524288(0x80000, float:7.34684E-40)
        L9e:
            r3 = r3 | r18
        La0:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r15 & r18
            r4 = r34
            if (r19 != 0) goto Lb5
            boolean r20 = r0.c(r4)
            if (r20 == 0) goto Lb1
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb3
        Lb1:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lb3:
            r3 = r3 | r20
        Lb5:
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = r15 & r20
            r11 = 0
            if (r20 != 0) goto Lc9
            boolean r20 = r0.f(r11)
            if (r20 == 0) goto Lc5
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc7
        Lc5:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        Lc7:
            r3 = r3 | r20
        Lc9:
            r20 = 805306368(0x30000000, float:4.656613E-10)
            r20 = r15 & r20
            if (r20 != 0) goto Ldc
            boolean r20 = r0.h(r10)
            if (r20 == 0) goto Ld8
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lda
        Ld8:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        Lda:
            r3 = r3 | r20
        Ldc:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r3 & r20
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r5) goto Lf3
            boolean r5 = r36.B()
            if (r5 != 0) goto Led
            goto Lf3
        Led:
            r36.P()
            r2 = r1
            goto L2bd
        Lf3:
            int r5 = r3 >> 3
            r5 = r5 & 14
            r2 = r2 | r5
            int r5 = m.l0.f4851a
            r5 = r2 & 14
            r5 = r5 ^ r12
            r11 = 4
            if (r5 <= r11) goto L106
            boolean r5 = r0.f(r8)
            if (r5 != 0) goto L109
        L106:
            r2 = r2 & r12
            if (r2 != r11) goto L10b
        L109:
            r2 = 1
            goto L10c
        L10b:
            r2 = 0
        L10c:
            java.lang.Object r5 = r36.K()
            G.W r11 = G.C0105l.f1474a
            if (r2 != 0) goto L116
            if (r5 != r11) goto L121
        L116:
            m.h0 r5 = new m.h0
            java.lang.String r2 = "DropDownMenu"
            r12 = 0
            r5.<init>(r8, r12, r2)
            r0.e0(r5)
        L121:
            m.h0 r5 = (m.h0) r5
            r2 = 1030875195(0x3d71e83b, float:0.059059363)
            r0.U(r2)
            G.j0 r2 = r8.f4680c
            java.lang.Object r2 = r2.getValue()
            r12 = 0
            r5.a(r2, r0, r12)
            r0.p(r12)
            boolean r2 = r0.f(r5)
            java.lang.Object r12 = r36.K()
            if (r2 != 0) goto L142
            if (r12 != r11) goto L14b
        L142:
            m.k0 r12 = new m.k0
            r2 = 0
            r12.<init>(r5, r2)
            r0.e0(r12)
        L14b:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            G.C0089d.d(r5, r12, r0)
            y.s r2 = m.n0.f4862a
            java.lang.Object r2 = r5.c()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r12 = 2139028452(0x7f7efbe4, float:3.389318E38)
            r0.U(r12)
            r23 = 1061997773(0x3f4ccccd, float:0.8)
            r24 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L16d
            r2 = r24
        L16b:
            r12 = 0
            goto L170
        L16d:
            r2 = r23
            goto L16b
        L170:
            r0.p(r12)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            G.j0 r12 = r5.f4829d
            java.lang.Object r25 = r12.getValue()
            java.lang.Boolean r25 = (java.lang.Boolean) r25
            boolean r25 = r25.booleanValue()
            r4 = 2139028452(0x7f7efbe4, float:3.389318E38)
            r0.U(r4)
            if (r25 == 0) goto L18d
            r23 = r24
        L18d:
            r4 = 0
            r0.p(r4)
            java.lang.Float r4 = java.lang.Float.valueOf(r23)
            m.b0 r6 = r5.f()
            r7 = 1033023423(0x3d92afbf, float:0.07162427)
            r0.U(r7)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r6 = r6.a(r7, r13)
            if (r6 == 0) goto L1b5
            m.s r6 = m.AbstractC0473x.f4931b
            r14 = 120(0x78, float:1.68E-43)
            r1 = 0
            r15 = 2
            m.m0 r6 = m.AbstractC0455e.l(r14, r1, r6, r15)
            r14 = 1
            goto L1c0
        L1b5:
            r1 = 0
            r6 = 74
            r1 = 0
            r14 = 1
            r15 = 4
            m.m0 r6 = m.AbstractC0455e.l(r14, r6, r1, r15)
            r1 = 0
        L1c0:
            r0.p(r1)
            m.d0 r6 = m.l0.b(r5, r2, r4, r6, r0)
            java.lang.Object r1 = r5.c()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r2 = -249413128(0xfffffffff12241f8, float:-8.034612E29)
            r0.U(r2)
            r4 = 0
            if (r1 == 0) goto L1de
            r1 = r24
        L1dc:
            r15 = 0
            goto L1e0
        L1de:
            r1 = r4
            goto L1dc
        L1e0:
            r0.p(r15)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r0.U(r2)
            if (r12 == 0) goto L1f8
        L1f6:
            r2 = 0
            goto L1fb
        L1f8:
            r24 = r4
            goto L1f6
        L1fb:
            r0.p(r2)
            java.lang.Float r4 = java.lang.Float.valueOf(r24)
            m.b0 r12 = r5.f()
            r15 = -1355418157(0xffffffffaf35f5d3, float:-1.6549188E-10)
            r0.U(r15)
            boolean r7 = r12.a(r7, r13)
            if (r7 == 0) goto L21b
            r7 = 30
            r12 = 6
            r13 = 0
            m.m0 r7 = m.AbstractC0455e.l(r7, r2, r13, r12)
            goto L223
        L21b:
            r12 = 6
            r13 = 0
            r7 = 75
            m.m0 r7 = m.AbstractC0455e.l(r7, r2, r13, r12)
        L223:
            r0.p(r2)
            m.d0 r7 = m.l0.b(r5, r1, r4, r7, r0)
            G.T0 r1 = r0.AbstractC0858z0.f7007a
            java.lang.Object r1 = r0.k(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            boolean r2 = r0.g(r1)
            boolean r4 = r0.f(r6)
            r2 = r2 | r4
            r4 = r3 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r4 == r5) goto L252
            r4 = r3 & 64
            if (r4 == 0) goto L250
            boolean r4 = r0.h(r8)
            if (r4 == 0) goto L250
            goto L252
        L250:
            r12 = 0
            goto L253
        L252:
            r12 = r14
        L253:
            r2 = r2 | r12
            boolean r4 = r0.f(r7)
            r2 = r2 | r4
            r4 = r3 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r4 != r5) goto L260
            goto L261
        L260:
            r14 = 0
        L261:
            r2 = r2 | r14
            java.lang.Object r4 = r36.K()
            if (r2 != 0) goto L26d
            if (r4 != r11) goto L26b
            goto L26d
        L26b:
            r12 = r3
            goto L27d
        L26d:
            D.V r11 = new D.V
            r2 = r11
            r12 = r3
            r3 = r1
            r4 = r27
            r5 = r28
            r2.<init>(r3, r4, r5, r6, r7)
            r0.e0(r11)
            r4 = r11
        L27d:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            S.q r11 = androidx.compose.ui.graphics.a.a(r4)
            D.W r1 = new D.W
            r3 = 0
            r2 = r26
            r1.<init>(r2, r9, r10, r3)
            r3 = 1573559053(0x5dca9b0d, float:1.8249096E18)
            O.o r19 = O.t.b(r3, r1, r0)
            int r1 = r12 >> 9
            r3 = r1 & 112(0x70, float:1.57E-43)
            r3 = r3 | r18
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r3 = 6
            int r3 = r12 >> 6
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r3
            r1 = r1 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r3
            r1 = r1 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r4
            r21 = r1 | r3
            r22 = 8
            r15 = 0
            r12 = r30
            r13 = r31
            r17 = r33
            r18 = r34
            r20 = r36
            D.z0.a(r11, r12, r13, r15, r17, r18, r19, r20, r21, r22)
        L2bd:
            G.s0 r12 = r36.t()
            if (r12 == 0) goto L2df
            D.X r13 = new D.X
            r0 = r13
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            r12.f1552d = r13
        L2df:
            return
    }

    public static final void b(O.o r18, kotlin.jvm.functions.Function0 r19, S.q r20, kotlin.jvm.functions.Function2 r21, kotlin.jvm.functions.Function2 r22, boolean r23, D.U r24, r.H r25, q.C0735i r26, G.C0113p r27, int r28) {
            r8 = r25
            r0 = r27
            r10 = r28
            r1 = -1564716777(0xffffffffa2bc5117, float:-5.104336E-18)
            r0.W(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L1d
            r1 = r18
            boolean r2 = r0.h(r1)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = 2
        L1b:
            r2 = r2 | r10
            goto L20
        L1d:
            r1 = r18
            r2 = r10
        L20:
            r3 = r10 & 48
            r9 = r19
            if (r3 != 0) goto L32
            boolean r3 = r0.h(r9)
            if (r3 == 0) goto L2f
            r3 = 32
            goto L31
        L2f:
            r3 = 16
        L31:
            r2 = r2 | r3
        L32:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r7 = r20
            if (r3 != 0) goto L44
            boolean r3 = r0.f(r7)
            if (r3 == 0) goto L41
            r3 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r3 = 128(0x80, float:1.8E-43)
        L43:
            r2 = r2 | r3
        L44:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r6 = r21
            if (r3 != 0) goto L56
            boolean r3 = r0.h(r6)
            if (r3 == 0) goto L53
            r3 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r3 = 1024(0x400, float:1.435E-42)
        L55:
            r2 = r2 | r3
        L56:
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            r5 = r22
            if (r3 != 0) goto L68
            boolean r3 = r0.h(r5)
            if (r3 == 0) goto L65
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L67
        L65:
            r3 = 8192(0x2000, float:1.148E-41)
        L67:
            r2 = r2 | r3
        L68:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r10
            r4 = r23
            if (r3 != 0) goto L7b
            boolean r3 = r0.g(r4)
            if (r3 == 0) goto L78
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L7a
        L78:
            r3 = 65536(0x10000, float:9.1835E-41)
        L7a:
            r2 = r2 | r3
        L7b:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r10
            if (r3 != 0) goto L8f
            r3 = r24
            boolean r11 = r0.f(r3)
            if (r11 == 0) goto L8b
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L8d
        L8b:
            r11 = 524288(0x80000, float:7.34684E-40)
        L8d:
            r2 = r2 | r11
            goto L91
        L8f:
            r3 = r24
        L91:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 & r10
            if (r11 != 0) goto La2
            boolean r11 = r0.f(r8)
            if (r11 == 0) goto L9f
            r11 = 8388608(0x800000, float:1.1754944E-38)
            goto La1
        L9f:
            r11 = 4194304(0x400000, float:5.877472E-39)
        La1:
            r2 = r2 | r11
        La2:
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = r11 & r10
            r15 = r26
            if (r11 != 0) goto Lb5
            boolean r11 = r0.f(r15)
            if (r11 == 0) goto Lb2
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb4
        Lb2:
            r11 = 33554432(0x2000000, float:9.403955E-38)
        Lb4:
            r2 = r2 | r11
        Lb5:
            r11 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r2 & r11
            r11 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r11) goto Lca
            boolean r2 = r27.B()
            if (r2 != 0) goto Lc5
            goto Lca
        Lc5:
            r27.P()
            goto L173
        Lca:
            r2 = 1
            r11 = 6
            n.J r13 = D.l0.a(r11, r11, r0, r2)
            r16 = 0
            r17 = 0
            r11 = r20
            r12 = r26
            r14 = r23
            r15 = r16
            r16 = r17
            r17 = r19
            S.q r11 = androidx.compose.foundation.a.d(r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.foundation.layout.FillElement r12 = androidx.compose.foundation.layout.b.f3476a
            S.q r11 = r11.i(r12)
            float r12 = D.Z.f631b
            float r13 = D.Z.f635f
            float r14 = D.Z.f634e
            r15 = 8
            S.q r11 = androidx.compose.foundation.layout.b.r(r11, r14, r12, r13, r15)
            S.q r11 = androidx.compose.foundation.layout.b.h(r11, r8)
            S.h r12 = S.b.f2843n
            r.b r13 = r.AbstractC0794j.f6502a
            r14 = 48
            r.M r12 = r.L.a(r13, r12, r0, r14)
            int r13 = r0.f1510P
            G.n0 r15 = r27.m()
            S.q r11 = S.a.d(r0, r11)
            q0.i r16 = q0.InterfaceC0758j.f6322c
            r16.getClass()
            q0.n r2 = q0.C0757i.f6317b
            r27.Y()
            boolean r14 = r0.f1509O
            if (r14 == 0) goto L120
            r0.l(r2)
            goto L123
        L120:
            r27.h0()
        L123:
            q0.h r2 = q0.C0757i.f6320e
            G.C0089d.Q(r0, r12, r2)
            q0.h r2 = q0.C0757i.f6319d
            G.C0089d.Q(r0, r15, r2)
            q0.h r2 = q0.C0757i.f6321f
            boolean r12 = r0.f1509O
            if (r12 != 0) goto L141
            java.lang.Object r12 = r27.K()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            boolean r12 = D1.i.a(r12, r14)
            if (r12 != 0) goto L144
        L141:
            A.AbstractC0016m.k(r13, r0, r13, r2)
        L144:
            q0.h r2 = q0.C0757i.f6318c
            G.C0089d.Q(r0, r11, r2)
            G.T0 r2 = D.E0.f562a
            java.lang.Object r2 = r0.k(r2)
            D.D0 r2 = (D.D0) r2
            z0.G r11 = r2.f557m
            D.Y r12 = new D.Y
            r13 = 1
            r2 = r12
            r3 = r21
            r4 = r24
            r5 = r23
            r6 = r22
            r7 = r18
            r2.<init>(r3, r4, r5, r6, r7)
            r2 = 1065051884(0x3f7b66ec, float:0.9820392)
            O.o r2 = O.t.b(r2, r12, r0)
            r3 = 48
            D.C0.a(r11, r2, r0, r3)
            r0.p(r13)
        L173:
            G.s0 r12 = r27.t()
            if (r12 == 0) goto L196
            D.r r13 = new D.r
            r11 = 1
            r0 = r13
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f1552d = r13
        L196:
            return
    }
}
