package w;
/* renamed from: w.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0945g {
    static {
            r0 = 40
            float r0 = (float) r0
            i0.c.b(r0, r0)
            return
    }

    public static final void a(java.lang.String r45, kotlin.jvm.functions.Function1 r46, S.q r47, boolean r48, boolean r49, z0.C1003G r50, w.P r51, w.O r52, boolean r53, int r54, int r55, A.C0021s r56, kotlin.jvm.functions.Function1 r57, q.C0735i r58, Z.J r59, kotlin.jvm.functions.Function3 r60, G.C0113p r61, int r62, int r63) {
            r1 = r45
            r2 = r46
            r7 = r51
            r15 = r53
            r0 = r61
            r6 = r62
            r5 = r63
            r3 = 945255183(0x3857730f, float:5.136715E-5)
            r0.W(r3)
            r3 = r6 & 6
            if (r3 != 0) goto L23
            boolean r3 = r0.f(r1)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r6
            goto L24
        L23:
            r3 = r6
        L24:
            r8 = r6 & 48
            if (r8 != 0) goto L34
            boolean r8 = r0.h(r2)
            if (r8 == 0) goto L31
            r8 = 32
            goto L33
        L31:
            r8 = 16
        L33:
            r3 = r3 | r8
        L34:
            r8 = r6 & 384(0x180, float:5.38E-43)
            r13 = r47
            if (r8 != 0) goto L46
            boolean r8 = r0.f(r13)
            if (r8 == 0) goto L43
            r8 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r8 = 128(0x80, float:1.8E-43)
        L45:
            r3 = r3 | r8
        L46:
            r3 = r3 | 27648(0x6c00, float:3.8743E-41)
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = r6 & r8
            r11 = 131072(0x20000, float:1.83671E-40)
            r12 = r50
            if (r9 != 0) goto L5d
            boolean r9 = r0.f(r12)
            if (r9 == 0) goto L5a
            r9 = r11
            goto L5c
        L5a:
            r9 = 65536(0x10000, float:9.1835E-41)
        L5c:
            r3 = r3 | r9
        L5d:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r6
            if (r9 != 0) goto L6e
            boolean r9 = r0.f(r7)
            if (r9 == 0) goto L6b
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L6d
        L6b:
            r9 = 524288(0x80000, float:7.34684E-40)
        L6d:
            r3 = r3 | r9
        L6e:
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r9
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r9 = r9 & r6
            if (r9 != 0) goto L82
            boolean r9 = r0.g(r15)
            if (r9 == 0) goto L7f
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            goto L81
        L7f:
            r9 = 33554432(0x2000000, float:9.403955E-38)
        L81:
            r3 = r3 | r9
        L82:
            r9 = 805306368(0x30000000, float:4.656613E-10)
            r9 = r9 & r6
            if (r9 != 0) goto L8a
            r9 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 | r9
        L8a:
            r9 = r5 | 3510(0xdb6, float:4.919E-42)
            r10 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto La0
            r10 = r59
            boolean r17 = r0.f(r10)
            if (r17 == 0) goto L9b
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L9d
        L9b:
            r17 = 8192(0x2000, float:1.148E-41)
        L9d:
            r9 = r9 | r17
            goto La2
        La0:
            r10 = r59
        La2:
            r8 = r8 & r5
            if (r8 != 0) goto Lb7
            r8 = r60
            boolean r17 = r0.h(r8)
            if (r17 == 0) goto Lb0
            r16 = r11
            goto Lb2
        Lb0:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r9 = r9 | r16
        Lb4:
            r16 = r9
            goto Lba
        Lb7:
            r8 = r60
            goto Lb4
        Lba:
            r9 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r9 & r3
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r11) goto Le9
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r16 & r9
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r9 != r11) goto Le9
            boolean r9 = r61.B()
            if (r9 != 0) goto Ld4
            goto Le9
        Ld4:
            r61.P()
            r4 = r48
            r5 = r49
            r8 = r52
            r10 = r54
            r11 = r55
            r12 = r56
            r13 = r57
            r14 = r58
            goto L29e
        Le9:
            r61.R()
            r9 = r6 & 1
            r11 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r19 = 1
            if (r9 == 0) goto L112
            boolean r9 = r61.z()
            if (r9 == 0) goto Lfc
            goto L112
        Lfc:
            r61.P()
            r3 = r3 & r11
            r35 = r49
            r36 = r52
            r37 = r54
            r38 = r55
            r39 = r56
            r40 = r57
            r41 = r58
            r11 = r3
            r3 = r48
            goto L132
        L112:
            w.O r9 = w.O.f7391g
            if (r15 == 0) goto L119
            r20 = r19
            goto L11c
        L119:
            r20 = 2147483647(0x7fffffff, float:NaN)
        L11c:
            r3 = r3 & r11
            A.s r11 = F0.G.f1223a
            w.e r21 = w.C0943e.f7503f
            r36 = r9
            r39 = r11
            r38 = r19
            r37 = r20
            r40 = r21
            r35 = 0
            r41 = 0
            r11 = r3
            r3 = r38
        L132:
            r61.q()
            java.lang.Object r9 = r61.K()
            G.W r4 = G.C0105l.f1474a
            G.W r14 = G.W.f1429i
            r5 = 6
            if (r9 != r4) goto L14e
            F0.y r9 = new F0.y
            r12 = 0
            r9.<init>(r1, r12, r5)
            G.j0 r9 = G.C0089d.J(r9, r14)
            r0.e0(r9)
        L14e:
            r13 = r9
            G.c0 r13 = (G.InterfaceC0088c0) r13
            java.lang.Object r9 = r13.getValue()
            F0.y r9 = (F0.y) r9
            long r5 = r9.f1290b
            F0.y r12 = new F0.y
            z0.f r8 = new z0.f
            r48 = r3
            r3 = 6
            r10 = 0
            r8.<init>(r1, r10, r3)
            z0.F r3 = r9.f1291c
            r12.<init>(r8, r5, r3)
            boolean r3 = r0.f(r12)
            java.lang.Object r5 = r61.K()
            if (r3 != 0) goto L175
            if (r5 != r4) goto L17f
        L175:
            A.g0 r5 = new A.g0
            r3 = 11
            r5.<init>(r12, r3, r13)
            r0.e0(r5)
        L17f:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            G.C0089d.g(r5, r0)
            r3 = r11 & 14
            r5 = 4
            if (r3 != r5) goto L18c
            r3 = r19
            goto L18d
        L18c:
            r3 = 0
        L18d:
            java.lang.Object r5 = r61.K()
            if (r3 != 0) goto L195
            if (r5 != r4) goto L19c
        L195:
            G.j0 r5 = G.C0089d.J(r1, r14)
            r0.e0(r5)
        L19c:
            G.c0 r5 = (G.InterfaceC0088c0) r5
            r51.getClass()
            F0.m r27 = new F0.m
            F0.o r3 = new F0.o
            int r6 = r7.f7398a
            r3.<init>(r6)
            r8 = -1
            boolean r6 = F0.o.a(r6, r8)
            if (r6 != 0) goto L1b2
            goto L1b3
        L1b2:
            r3 = r10
        L1b3:
            if (r3 == 0) goto L1b8
            int r3 = r3.f1271a
            goto L1b9
        L1b8:
            r3 = 0
        L1b9:
            java.lang.Boolean r6 = r7.f7399b
            if (r6 == 0) goto L1c2
            boolean r6 = r6.booleanValue()
            goto L1c4
        L1c2:
            r6 = r19
        L1c4:
            F0.p r9 = new F0.p
            int r14 = r7.f7400c
            r9.<init>(r14)
            r8 = 0
            boolean r14 = F0.p.a(r14, r8)
            if (r14 != 0) goto L1d3
            goto L1d4
        L1d3:
            r9 = r10
        L1d4:
            if (r9 == 0) goto L1da
            int r9 = r9.f1272a
            r14 = r9
            goto L1dc
        L1da:
            r14 = r19
        L1dc:
            F0.l r9 = new F0.l
            int r8 = r7.f7401d
            r9.<init>(r8)
            r10 = -1
            boolean r8 = F0.l.a(r8, r10)
            if (r8 != 0) goto L1eb
            goto L1ec
        L1eb:
            r9 = 0
        L1ec:
            if (r9 == 0) goto L1f3
            int r8 = r9.f1260a
            r18 = r8
            goto L1f5
        L1f3:
            r18 = r19
        L1f5:
            G0.b r8 = r7.f7403f
            if (r8 != 0) goto L1fb
            G0.b r8 = G0.b.f1652f
        L1fb:
            r20 = r8
            r21 = 0
            r8 = r27
            r9 = r53
            r10 = r3
            r3 = r11
            r11 = r6
            r6 = r12
            r12 = r14
            r14 = r13
            r13 = r18
            r42 = r14
            r1 = 32
            r14 = r20
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r24 = r15 ^ 1
            if (r15 == 0) goto L21b
            r26 = r19
            goto L21d
        L21b:
            r26 = r38
        L21d:
            if (r15 == 0) goto L222
            r25 = r19
            goto L224
        L222:
            r25 = r37
        L224:
            boolean r8 = r0.f(r5)
            r9 = r3 & 112(0x70, float:1.57E-43)
            if (r9 != r1) goto L22d
            goto L22f
        L22d:
            r19 = r21
        L22f:
            r1 = r8 | r19
            java.lang.Object r8 = r61.K()
            if (r1 != 0) goto L239
            if (r8 != r4) goto L245
        L239:
            P.h r8 = new P.h
            r1 = 12
            r9 = r42
            r8.<init>(r2, r9, r5, r1)
            r0.e0(r8)
        L245:
            r17 = r8
            kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17
            r1 = r3 & 896(0x380, float:1.256E-42)
            int r4 = r3 >> 6
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r4
            int r4 = r16 << 9
            r5 = 57344(0xe000, float:8.0356E-41)
            r8 = r4 & r5
            r1 = r1 | r8
            r8 = 458752(0x70000, float:6.42848E-40)
            r9 = r4 & r8
            r1 = r1 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r4
            r1 = r1 | r9
            r9 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r9
            r33 = r1 | r4
            int r1 = r3 >> 15
            r1 = r1 & 896(0x380, float:1.256E-42)
            r4 = r3 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r4
            r3 = r3 & r5
            r1 = r1 | r3
            r3 = r16 & r8
            r34 = r1 | r3
            r16 = r6
            r18 = r47
            r19 = r50
            r20 = r39
            r21 = r40
            r22 = r41
            r23 = r59
            r28 = r36
            r29 = r48
            r30 = r35
            r31 = r60
            r32 = r61
            w.N.c(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r4 = r48
            r5 = r35
            r8 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
        L29e:
            G.s0 r9 = r61.t()
            if (r9 == 0) goto L2c8
            w.f r6 = new w.f
            r0 = r6
            r1 = r45
            r2 = r46
            r3 = r47
            r43 = r6
            r6 = r50
            r7 = r51
            r44 = r9
            r9 = r53
            r15 = r59
            r16 = r60
            r17 = r62
            r18 = r63
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = r43
            r0 = r44
            r0.f1552d = r1
        L2c8:
            return
    }
}
