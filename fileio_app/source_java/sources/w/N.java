package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class N {

    /* renamed from: a  reason: collision with root package name */
    public static final w.K f7388a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final k0.C0393a f7389b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final D.N f7390c = null;

    static {
            w.K r0 = new w.K
            r1 = 1
            r0.<init>(r1)
            w.N.f7388a = r0
            k0.a r0 = new k0.a
            r1 = 1008(0x3f0, float:1.413E-42)
            r0.<init>(r1)
            w.N.f7389b = r0
            D.N r0 = new D.N
            r1 = 0
            r0.<init>(r1, r1)
            w.N.f7390c = r0
            return
    }

    public static final void a(java.lang.String r24, S.q r25, z0.C1003G r26, kotlin.jvm.functions.Function1 r27, int r28, boolean r29, int r30, int r31, A.Z r32, G.C0113p r33, int r34, int r35) {
            r9 = r24
            r8 = r30
            r7 = r33
            r6 = r34
            r5 = r35
            r0 = -1186827822(0xffffffffb94271d2, float:-1.8543683E-4)
            r7.W(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L1f
            boolean r0 = r7.f(r9)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r6
            goto L20
        L1f:
            r0 = r6
        L20:
            r1 = r6 & 48
            r4 = r25
            if (r1 != 0) goto L32
            boolean r1 = r7.f(r4)
            if (r1 == 0) goto L2f
            r1 = 32
            goto L31
        L2f:
            r1 = 16
        L31:
            r0 = r0 | r1
        L32:
            r1 = r6 & 384(0x180, float:5.38E-43)
            r3 = r26
            if (r1 != 0) goto L44
            boolean r1 = r7.f(r3)
            if (r1 == 0) goto L41
            r1 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r1 = 128(0x80, float:1.8E-43)
        L43:
            r0 = r0 | r1
        L44:
            r1 = r5 & 8
            if (r1 == 0) goto L4d
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L4a:
            r2 = r27
            goto L5f
        L4d:
            r2 = r6 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L4a
            r2 = r27
            boolean r10 = r7.h(r2)
            if (r10 == 0) goto L5c
            r10 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r10 = 1024(0x400, float:1.435E-42)
        L5e:
            r0 = r0 | r10
        L5f:
            r10 = r5 & 16
            if (r10 == 0) goto L68
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L65:
            r11 = r28
            goto L7a
        L68:
            r11 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L65
            r11 = r28
            boolean r12 = r7.d(r11)
            if (r12 == 0) goto L77
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L79
        L77:
            r12 = 8192(0x2000, float:1.148E-41)
        L79:
            r0 = r0 | r12
        L7a:
            r12 = r5 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto L84
            r0 = r0 | r13
        L81:
            r13 = r29
            goto L95
        L84:
            r13 = r13 & r6
            if (r13 != 0) goto L81
            r13 = r29
            boolean r14 = r7.g(r13)
            if (r14 == 0) goto L92
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L94
        L92:
            r14 = 65536(0x10000, float:9.1835E-41)
        L94:
            r0 = r0 | r14
        L95:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r6
            if (r14 != 0) goto La6
            boolean r14 = r7.d(r8)
            if (r14 == 0) goto La3
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto La5
        La3:
            r14 = 524288(0x80000, float:7.34684E-40)
        La5:
            r0 = r0 | r14
        La6:
            r14 = r5 & 128(0x80, float:1.8E-43)
            r15 = 12582912(0xc00000, float:1.7632415E-38)
            if (r14 == 0) goto Lb0
            r0 = r0 | r15
        Lad:
            r15 = r31
            goto Lc2
        Lb0:
            r15 = r15 & r6
            if (r15 != 0) goto Lad
            r15 = r31
            boolean r16 = r7.d(r15)
            if (r16 == 0) goto Lbe
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc0
        Lbe:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lc0:
            r0 = r0 | r16
        Lc2:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 | r16
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r16
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto Le4
            boolean r0 = r33.B()
            if (r0 != 0) goto Ld7
            goto Le4
        Ld7:
            r33.P()
            r4 = r27
            r20 = r32
            r12 = r7
            r5 = r11
            r6 = r13
            r8 = r15
            goto L1ef
        Le4:
            r20 = 0
            if (r1 == 0) goto Leb
            r21 = r20
            goto Led
        Leb:
            r21 = r27
        Led:
            if (r10 == 0) goto Lf2
            r22 = 1
            goto Lf4
        Lf2:
            r22 = r11
        Lf4:
            if (r12 == 0) goto Lf9
            r23 = 1
            goto Lfb
        Lf9:
            r23 = r13
        Lfb:
            if (r14 == 0) goto Lff
            r1 = 1
            goto L100
        Lff:
            r1 = r15
        L100:
            s(r1, r8)
            G.z r0 = A.Q.f55a
            java.lang.Object r0 = r7.k(r0)
            if (r0 != 0) goto L20c
            r0 = -1588686502(0xffffffffa14e915a, float:-6.9987886E-19)
            r7.U(r0)
            r0 = 0
            r7.p(r0)
            if (r21 == 0) goto L162
            r10 = -1588564052(0xffffffffa1506fac, float:-7.062094E-19)
            r7.U(r10)
            r13 = 0
            r14 = 0
            r11 = 0
            r12 = 0
            r15 = 131071(0x1ffff, float:1.8367E-40)
            r10 = r25
            S.q r15 = androidx.compose.ui.graphics.a.b(r10, r11, r12, r13, r14, r15)
            z0.f r11 = new z0.f
            r10 = 0
            r12 = 6
            r11.<init>(r9, r10, r12)
            G.T0 r10 = r0.AbstractC0833m0.f6834i
            java.lang.Object r10 = r7.k(r10)
            r13 = r10
            E0.e r13 = (E0.e) r13
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement r14 = new androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement
            r10 = r14
            r12 = r26
            r2 = r14
            r14 = r21
            r0 = r15
            r15 = r22
            r16 = r23
            r17 = r30
            r18 = r1
            r19 = r20
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            S.n r10 = S.n.f2860a
            S.q r0 = r0.i(r10)
            S.q r0 = r0.i(r2)
            r2 = 0
            r7.p(r2)
            r15 = r1
            r12 = r7
            r14 = 1
            goto L19e
        L162:
            r2 = r0
            r0 = -1587866335(0xffffffffa15b1521, float:-7.422805E-19)
            r7.U(r0)
            r13 = 0
            r14 = 0
            r11 = 0
            r12 = 0
            r15 = 131071(0x1ffff, float:1.8367E-40)
            r10 = r25
            S.q r10 = androidx.compose.ui.graphics.a.b(r10, r11, r12, r13, r14, r15)
            androidx.compose.foundation.text.modifiers.TextStringSimpleElement r11 = new androidx.compose.foundation.text.modifiers.TextStringSimpleElement
            G.T0 r0 = r0.AbstractC0833m0.f6834i
            java.lang.Object r0 = r7.k(r0)
            r12 = r0
            E0.e r12 = (E0.e) r12
            r13 = r2
            r0 = r11
            r15 = r1
            r1 = r24
            r14 = 1
            r2 = r26
            r3 = r12
            r4 = r22
            r5 = r23
            r6 = r30
            r12 = r7
            r7 = r15
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            S.q r0 = r10.i(r11)
            r12.p(r13)
        L19e:
            w.E r1 = w.C0934E.f7369a
            int r2 = r12.f1510P
            S.q r0 = S.a.d(r12, r0)
            G.n0 r3 = r33.m()
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r33.Y()
            boolean r5 = r12.f1509O
            if (r5 == 0) goto L1bc
            r12.l(r4)
            goto L1bf
        L1bc:
            r33.h0()
        L1bf:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r12, r1, r4)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r12, r3, r1)
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r12, r0, r1)
            q0.h r0 = q0.C0757i.f6321f
            boolean r1 = r12.f1509O
            if (r1 != 0) goto L1e2
            java.lang.Object r1 = r33.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L1e5
        L1e2:
            A.AbstractC0016m.k(r2, r12, r2, r0)
        L1e5:
            r12.p(r14)
            r8 = r15
            r4 = r21
            r5 = r22
            r6 = r23
        L1ef:
            G.s0 r12 = r33.t()
            if (r12 == 0) goto L20b
            w.h r13 = new w.h
            r0 = r13
            r1 = r24
            r2 = r25
            r3 = r26
            r7 = r30
            r9 = r20
            r10 = r34
            r11 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f1552d = r13
        L20b:
            return
        L20c:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }

    public static final void b(A.b0 r11, O.o r12, G.C0113p r13, int r14) {
            r0 = -1985516685(0xffffffff89a76b73, float:-4.0304832E-33)
            r13.W(r0)
            r0 = r14 & 6
            if (r0 != 0) goto L15
            boolean r0 = r13.h(r11)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r14
            goto L16
        L15:
            r0 = r14
        L16:
            r1 = r14 & 48
            if (r1 != 0) goto L26
            boolean r1 = r13.h(r12)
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
            boolean r1 = r13.B()
            if (r1 != 0) goto L33
            goto L37
        L33:
            r13.P()
            goto L73
        L37:
            java.lang.Object r1 = r13.K()
            G.W r2 = G.C0105l.f1474a
            if (r1 != r2) goto L47
            o.o r1 = new o.o
            r1.<init>()
            r13.e0(r1)
        L47:
            r3 = r1
            o.o r3 = (o.C0523o) r3
            java.lang.Object r1 = r13.K()
            if (r1 != r2) goto L59
            w.i r1 = new w.i
            r2 = 0
            r1.<init>(r2, r3)
            r13.e0(r1)
        L59:
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            A.y r5 = new A.y
            r1 = 1
            r5.<init>(r11, r1, r3)
            boolean r7 = r11.h()
            int r0 = r0 << 12
            r1 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r1
            r10 = r0 | 54
            r6 = 0
            r8 = r12
            r9 = r13
            Y.d.m(r3, r4, r5, r6, r7, r8, r9, r10)
        L73:
            G.s0 r13 = r13.t()
            if (r13 == 0) goto L82
            D.A0 r0 = new D.A0
            r1 = 10
            r0.<init>(r14, r1, r11, r12)
            r13.f1552d = r0
        L82:
            return
    }

    public static final void c(F0.y r88, kotlin.jvm.functions.Function1 r89, S.q r90, z0.C1003G r91, A.C0021s r92, kotlin.jvm.functions.Function1 r93, q.C0735i r94, Z.J r95, boolean r96, int r97, int r98, F0.m r99, w.O r100, boolean r101, boolean r102, kotlin.jvm.functions.Function3 r103, G.C0113p r104, int r105, int r106) {
            r15 = r88
            r14 = r89
            r13 = r90
            r12 = r91
            r11 = r92
            r10 = r94
            r9 = r96
            r8 = r97
            r7 = r99
            r6 = r100
            r5 = r101
            r4 = r102
            r3 = r104
            r2 = r105
            r1 = r106
            r0 = -958708118(0xffffffffc6db466a, float:-28067.207)
            r3.W(r0)
            r0 = r2 & 6
            if (r0 != 0) goto L33
            boolean r0 = r3.f(r15)
            if (r0 == 0) goto L30
            r0 = 4
            goto L31
        L30:
            r0 = 2
        L31:
            r0 = r0 | r2
            goto L34
        L33:
            r0 = r2
        L34:
            r17 = r2 & 48
            r18 = 16
            if (r17 != 0) goto L47
            boolean r17 = r3.h(r14)
            if (r17 == 0) goto L43
            r17 = 32
            goto L45
        L43:
            r17 = r18
        L45:
            r0 = r0 | r17
        L47:
            r15 = 384(0x180, float:5.38E-43)
            r14 = r2 & 384(0x180, float:5.38E-43)
            r17 = 256(0x100, float:3.59E-43)
            if (r14 != 0) goto L5b
            boolean r14 = r3.f(r13)
            if (r14 == 0) goto L58
            r14 = r17
            goto L5a
        L58:
            r14 = 128(0x80, float:1.8E-43)
        L5a:
            r0 = r0 | r14
        L5b:
            r14 = r2 & 3072(0xc00, float:4.305E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r14 != 0) goto L6d
            boolean r14 = r3.f(r12)
            if (r14 == 0) goto L6a
            r14 = 2048(0x800, float:2.87E-42)
            goto L6c
        L6a:
            r14 = r19
        L6c:
            r0 = r0 | r14
        L6d:
            r14 = r2 & 24576(0x6000, float:3.4438E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r14 != 0) goto L7f
            boolean r14 = r3.f(r11)
            if (r14 == 0) goto L7c
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L7e
        L7c:
            r14 = r21
        L7e:
            r0 = r0 | r14
        L7f:
            r14 = 196608(0x30000, float:2.75506E-40)
            r28 = r2 & r14
            r29 = 65536(0x10000, float:9.1835E-41)
            r30 = 131072(0x20000, float:1.83671E-40)
            r15 = r93
            if (r28 != 0) goto L98
            boolean r31 = r3.h(r15)
            if (r31 == 0) goto L94
            r31 = r30
            goto L96
        L94:
            r31 = r29
        L96:
            r0 = r0 | r31
        L98:
            r31 = 1572864(0x180000, float:2.204052E-39)
            r31 = r2 & r31
            if (r31 != 0) goto Lab
            boolean r31 = r3.f(r10)
            if (r31 == 0) goto La7
            r31 = 1048576(0x100000, float:1.469368E-39)
            goto La9
        La7:
            r31 = 524288(0x80000, float:7.34684E-40)
        La9:
            r0 = r0 | r31
        Lab:
            r31 = 12582912(0xc00000, float:1.7632415E-38)
            r31 = r2 & r31
            r14 = r95
            if (r31 != 0) goto Lc0
            boolean r32 = r3.f(r14)
            if (r32 == 0) goto Lbc
            r32 = 8388608(0x800000, float:1.1754944E-38)
            goto Lbe
        Lbc:
            r32 = 4194304(0x400000, float:5.877472E-39)
        Lbe:
            r0 = r0 | r32
        Lc0:
            r32 = 100663296(0x6000000, float:2.4074124E-35)
            r32 = r2 & r32
            if (r32 != 0) goto Ld3
            boolean r32 = r3.g(r9)
            if (r32 == 0) goto Lcf
            r32 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld1
        Lcf:
            r32 = 33554432(0x2000000, float:9.403955E-38)
        Ld1:
            r0 = r0 | r32
        Ld3:
            r32 = 805306368(0x30000000, float:4.656613E-10)
            r32 = r2 & r32
            if (r32 != 0) goto Le6
            boolean r32 = r3.d(r8)
            if (r32 == 0) goto Le2
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto Le4
        Le2:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        Le4:
            r0 = r0 | r32
        Le6:
            r32 = r1 & 6
            r15 = r98
            if (r32 != 0) goto Lfa
            boolean r32 = r3.d(r15)
            if (r32 == 0) goto Lf5
            r32 = 4
            goto Lf7
        Lf5:
            r32 = 2
        Lf7:
            r32 = r1 | r32
            goto Lfc
        Lfa:
            r32 = r1
        Lfc:
            r33 = r1 & 48
            if (r33 != 0) goto L10a
            boolean r33 = r3.f(r7)
            if (r33 == 0) goto L108
            r18 = 32
        L108:
            r32 = r32 | r18
        L10a:
            r10 = 384(0x180, float:5.38E-43)
            r14 = r1 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L11b
            boolean r14 = r3.f(r6)
            if (r14 == 0) goto L117
            goto L119
        L117:
            r17 = 128(0x80, float:1.8E-43)
        L119:
            r32 = r32 | r17
        L11b:
            r14 = r1 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L129
            boolean r14 = r3.g(r5)
            if (r14 == 0) goto L127
            r19 = 2048(0x800, float:2.87E-42)
        L127:
            r32 = r32 | r19
        L129:
            r14 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L137
            boolean r14 = r3.g(r4)
            if (r14 == 0) goto L135
            r21 = 16384(0x4000, float:2.2959E-41)
        L135:
            r32 = r32 | r21
        L137:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r1
            if (r14 != 0) goto L14b
            r14 = r103
            boolean r17 = r3.h(r14)
            if (r17 == 0) goto L146
            r29 = r30
        L146:
            r32 = r32 | r29
        L148:
            r6 = r32
            goto L14e
        L14b:
            r14 = r103
            goto L148
        L14e:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r0 & r17
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 != r1) goto L16e
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r6
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r10) goto L16e
            boolean r1 = r104.B()
            if (r1 != 0) goto L168
            goto L16e
        L168:
            r104.P()
            r1 = r3
            goto La9b
        L16e:
            r104.R()
            r1 = 1
            r10 = r2 & 1
            if (r10 == 0) goto L180
            boolean r1 = r104.z()
            if (r1 == 0) goto L17d
            goto L180
        L17d:
            r104.P()
        L180:
            r104.q()
            java.lang.Object r1 = r104.K()
            G.W r10 = G.C0105l.f1474a
            if (r1 != r10) goto L193
            X.p r1 = new X.p
            r1.<init>()
            r3.e0(r1)
        L193:
            X.p r1 = (X.p) r1
            r29 = r1
            java.lang.Object r1 = r104.K()
            if (r1 != r10) goto L1a7
            y.w r1 = y.x.f7976a
            y.f r1 = new y.f
            r1.<init>()
            r3.e0(r1)
        L1a7:
            y.f r1 = (y.C0981f) r1
            java.lang.Object r2 = r104.K()
            if (r2 != r10) goto L1b7
            F0.z r2 = new F0.z
            r2.<init>(r1)
            r3.e0(r2)
        L1b7:
            F0.z r2 = (F0.z) r2
            r30 = r1
            G.T0 r1 = r0.AbstractC0833m0.f6831f
            java.lang.Object r1 = r3.k(r1)
            L0.b r1 = (L0.b) r1
            r31 = r1
            G.T0 r1 = r0.AbstractC0833m0.f6834i
            java.lang.Object r1 = r3.k(r1)
            E0.e r1 = (E0.e) r1
            r32 = r1
            G.z r1 = A.m0.f170a
            java.lang.Object r1 = r3.k(r1)
            A.l0 r1 = (A.l0) r1
            long r4 = r1.f169b
            G.T0 r1 = r0.AbstractC0833m0.f6832g
            java.lang.Object r1 = r3.k(r1)
            X.h r1 = (X.h) r1
            r33 = r1
            G.T0 r1 = r0.AbstractC0833m0.f6843r
            java.lang.Object r1 = r3.k(r1)
            r0.c1 r1 = (r0.c1) r1
            r34 = r1
            G.T0 r1 = r0.AbstractC0833m0.f6839n
            java.lang.Object r1 = r3.k(r1)
            r0.S0 r1 = (r0.S0) r1
            r35 = r2
            r2 = 1
            if (r8 != r2) goto L203
            if (r9 != 0) goto L203
            boolean r2 = r7.f1262a
            if (r2 == 0) goto L203
            p.N r2 = p.EnumC0631N.f5647e
            goto L205
        L203:
            p.N r2 = p.EnumC0631N.f5646d
        L205:
            java.lang.Object[] r17 = new java.lang.Object[]{r2}
            y.s r18 = w.n0.f7603f
            boolean r19 = r3.f(r2)
            r36 = r4
            java.lang.Object r4 = r104.K()
            if (r19 != 0) goto L219
            if (r4 != r10) goto L222
        L219:
            w.i r4 = new w.i
            r5 = 2
            r4.<init>(r5, r2)
            r3.e0(r4)
        L222:
            r2 = r4
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r20 = 0
            r21 = 4
            r16 = r17
            r17 = r18
            r18 = r2
            r19 = r104
            java.lang.Object r2 = i0.c.G(r16, r17, r18, r19, r20, r21)
            r5 = r2
            w.n0 r5 = (w.n0) r5
            r4 = r0 & 14
            r2 = 4
            if (r4 != r2) goto L240
            r16 = 1
            goto L242
        L240:
            r16 = 0
        L242:
            r17 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r17
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r2) goto L24d
            r0 = 1
            goto L24e
        L24d:
            r0 = 0
        L24e:
            r0 = r16 | r0
            java.lang.Object r2 = r104.K()
            r18 = r4
            r16 = r6
            r6 = r88
            z0.F r4 = r6.f1291c
            z0.f r14 = r6.f1289a
            if (r0 != 0) goto L268
            if (r2 != r10) goto L263
            goto L268
        L263:
            r19 = r5
            r20 = 32
            goto L2d4
        L268:
            F0.F r0 = l(r11, r14)
            if (r4 == 0) goto L2cc
            D.N r2 = r0.f1222b
            int r19 = z0.C1002F.f8106c
            r19 = r5
            long r5 = r4.f8107a
            r20 = 32
            long r7 = r5 >> r20
            int r7 = (int) r7
            r2.a(r7)
            r38 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r38
            int r5 = (int) r5
            r2.a(r5)
            int r6 = java.lang.Math.min(r7, r5)
            int r5 = java.lang.Math.max(r7, r5)
            z0.c r7 = new z0.c
            z0.f r0 = r0.f1221a
            r7.<init>(r0)
            z0.z r0 = new z0.z
            r38 = r0
            K0.h r55 = K0.h.f1831c
            r52 = 0
            r57 = 61439(0xefff, float:8.6094E-41)
            r39 = 0
            r41 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r50 = 0
            r51 = 0
            r53 = 0
            r56 = 0
            r38.<init>(r39, r41, r43, r44, r45, r46, r47, r48, r50, r51, r52, r53, r55, r56, r57)
            r7.a(r0, r6, r5)
            z0.f r0 = r7.c()
            F0.F r5 = new F0.F
            r5.<init>(r0, r2)
            r2 = r5
            goto L2d1
        L2cc:
            r19 = r5
            r20 = 32
            r2 = r0
        L2d1:
            r3.e0(r2)
        L2d4:
            r8 = r2
            F0.F r8 = (F0.F) r8
            z0.f r7 = r8.f1221a
            G.s0 r6 = r104.y()
            if (r6 == 0) goto Lad6
            int r0 = r6.f1549a
            r2 = 1
            r0 = r0 | r2
            r6.f1549a = r0
            boolean r0 = r3.f(r1)
            java.lang.Object r5 = r104.K()
            r21 = r6
            s1.t r6 = s1.t.f7169d
            if (r0 != 0) goto L313
            if (r5 != r10) goto L2f6
            goto L313
        L2f6:
            r67 = r4
            r72 = r7
            r73 = r8
            r15 = r9
            r70 = r16
            r66 = r18
            r68 = r19
            r58 = r29
            r59 = r30
            r60 = r33
            r61 = r34
            r63 = r35
            r64 = r36
            r9 = r3
            r16 = r6
            goto L367
        L313:
            w.Q r5 = new w.Q
            w.Y r0 = new w.Y
            r25 = 1
            r26 = 1
            r38 = 2147483647(0x7fffffff, float:NaN)
            r22 = r0
            r2 = 0
            r62 = r1
            r58 = r29
            r59 = r30
            r60 = r33
            r61 = r34
            r1 = r7
            r63 = r35
            r2 = r91
            r3 = r38
            r67 = r4
            r66 = r18
            r64 = r36
            r4 = r25
            r69 = r5
            r68 = r19
            r5 = r96
            r70 = r16
            r71 = r21
            r16 = r6
            r6 = r26
            r72 = r7
            r7 = r31
            r73 = r8
            r8 = r32
            r15 = r9
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r3 = r22
            r1 = r62
            r2 = r69
            r0 = r71
            r2.<init>(r3, r0, r1)
            r9 = r104
            r9.e0(r2)
            r5 = r2
        L367:
            r8 = r5
            w.Q r8 = (w.Q) r8
            r7 = r89
            r8.f7422s = r7
            r0 = r64
            r8.f7426w = r0
            F0.n r0 = r8.f7421r
            r6 = r100
            r0.f1268a = r6
            r5 = r60
            r0.f1270c = r5
            r8.f7413j = r14
            w.Y r0 = r8.f7404a
            z0.f r1 = r0.f7468a
            r2 = r72
            boolean r1 = D1.i.a(r1, r2)
            r4 = 1
            r3 = 1
            if (r1 == 0) goto L3d4
            z0.G r1 = r0.f7469b
            boolean r1 = D1.i.a(r1, r12)
            if (r1 == 0) goto L3d4
            boolean r1 = r0.f7472e
            if (r1 != r15) goto L3d4
            int r1 = r0.f7473f
            boolean r1 = i0.c.p(r1, r4)
            if (r1 == 0) goto L3d4
            int r1 = r0.f7470c
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r4) goto L3d4
            int r1 = r0.f7471d
            if (r1 != r3) goto L3d4
            L0.b r1 = r0.f7474g
            r4 = r31
            boolean r1 = D1.i.a(r1, r4)
            if (r1 == 0) goto L3d1
            java.util.List r1 = r0.f7476i
            r6 = r16
            boolean r1 = D1.i.a(r1, r6)
            if (r1 == 0) goto L3cf
            E0.e r1 = r0.f7475h
            r16 = r6
            r6 = r32
            if (r1 == r6) goto L3c8
            goto L3d7
        L3c8:
            r19 = r4
            r74 = r5
            r15 = r9
            r9 = r8
            goto L401
        L3cf:
            r16 = r6
        L3d1:
            r6 = r32
            goto L3d7
        L3d4:
            r4 = r31
            goto L3d1
        L3d7:
            w.Y r20 = new w.Y
            r0 = r20
            r1 = r2
            r2 = r91
            r18 = r3
            r3 = 2147483647(0x7fffffff, float:NaN)
            r19 = r4
            r21 = 1
            r4 = r18
            r74 = r5
            r5 = r96
            r18 = r16
            r16 = r6
            r6 = r21
            r7 = r19
            r75 = r8
            r8 = r16
            r15 = r9
            r9 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r9 = r75
        L401:
            w.Y r1 = r9.f7404a
            r8 = 1
            if (r1 == r0) goto L408
            r9.f7419p = r8
        L408:
            r9.f7404a = r0
            F0.E r0 = r9.f7408e
            y.s r1 = r9.f7407d
            java.lang.Object r2 = r1.f7950f
            F0.j r2 = (F0.j) r2
            z0.F r2 = r2.c()
            r3 = r67
            boolean r2 = D1.i.a(r3, r2)
            java.lang.Object r4 = r1.f7949e
            F0.y r4 = (F0.y) r4
            z0.f r4 = r4.f1289a
            boolean r4 = D1.i.a(r4, r14)
            r7 = r88
            long r5 = r7.f1290b
            if (r4 != 0) goto L437
            F0.j r4 = new F0.j
            r4.<init>(r14, r5)
            r1.f7950f = r4
            r75 = r9
            r4 = 0
            goto L459
        L437:
            java.lang.Object r4 = r1.f7949e
            F0.y r4 = (F0.y) r4
            r75 = r9
            long r8 = r4.f1290b
            boolean r4 = z0.C1002F.a(r8, r5)
            if (r4 != 0) goto L457
            java.lang.Object r4 = r1.f7950f
            F0.j r4 = (F0.j) r4
            int r8 = z0.C1002F.e(r5)
            int r5 = z0.C1002F.d(r5)
            r4.f(r8, r5)
            r4 = 1
        L455:
            r8 = 0
            goto L459
        L457:
            r4 = 0
            goto L455
        L459:
            r5 = -1
            if (r3 != 0) goto L465
            java.lang.Object r3 = r1.f7950f
            F0.j r3 = (F0.j) r3
            r3.f1258d = r5
            r3.f1259e = r5
            goto L47c
        L465:
            long r5 = r3.f8107a
            boolean r3 = z0.C1002F.b(r5)
            if (r3 != 0) goto L47c
            java.lang.Object r3 = r1.f7950f
            F0.j r3 = (F0.j) r3
            int r14 = z0.C1002F.e(r5)
            int r5 = z0.C1002F.d(r5)
            r3.e(r14, r5)
        L47c:
            r5 = 0
            r14 = 0
            if (r8 != 0) goto L488
            if (r4 != 0) goto L486
            if (r2 != 0) goto L486
            goto L488
        L486:
            r2 = r7
            goto L496
        L488:
            java.lang.Object r2 = r1.f7950f
            F0.j r2 = (F0.j) r2
            r3 = -1
            r2.f1258d = r3
            r2.f1259e = r3
            r2 = 3
            F0.y r2 = F0.y.a(r7, r14, r5, r2)
        L496:
            java.lang.Object r3 = r1.f7949e
            F0.y r3 = (F0.y) r3
            r1.f7949e = r2
            if (r0 == 0) goto L4a1
            r0.a(r3, r2)
        L4a1:
            java.lang.Object r0 = r104.K()
            if (r0 != r10) goto L4af
            w.q0 r0 = new w.q0
            r0.<init>()
            r15.e0(r0)
        L4af:
            r9 = r0
            w.q0 r9 = (w.q0) r9
            long r0 = java.lang.System.currentTimeMillis()
            boolean r2 = r9.f7669f
            if (r2 != 0) goto L4ca
            java.lang.Long r2 = r9.f7668e
            if (r2 == 0) goto L4c2
            long r5 = r2.longValue()
        L4c2:
            r2 = 5000(0x1388, float:7.006E-42)
            long r2 = (long) r2
            long r5 = r5 + r2
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto L4d3
        L4ca:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r9.f7668e = r0
            r9.a(r7)
        L4d3:
            java.lang.Object r0 = r104.K()
            if (r0 != r10) goto L4e1
            A.b0 r0 = new A.b0
            r0.<init>(r9)
            r15.e0(r0)
        L4e1:
            r8 = r0
            A.b0 r8 = (A.b0) r8
            r6 = r73
            D.N r5 = r6.f1222b
            r8.f92b = r5
            r4 = r75
            w.r r0 = r4.f7423t
            r8.f93c = r0
            r8.f94d = r4
            G.j0 r0 = r8.f95e
            r0.setValue(r7)
            G.T0 r0 = r0.AbstractC0833m0.f6829d
            java.lang.Object r0 = r15.k(r0)
            r0.j0 r0 = (r0.InterfaceC0827j0) r0
            r8.f96f = r0
            G.T0 r0 = r0.AbstractC0833m0.f6840o
            java.lang.Object r0 = r15.k(r0)
            r0.T0 r0 = (r0.T0) r0
            r8.f97g = r0
            G.T0 r0 = r0.AbstractC0833m0.f6835j
            java.lang.Object r0 = r15.k(r0)
            g0.a r0 = (g0.InterfaceC0350a) r0
            r8.f98h = r0
            r3 = r58
            r8.f99i = r3
            r16 = 1
            r18 = r102 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r18)
            G.j0 r1 = r8.f100j
            r1.setValue(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r101)
            G.j0 r1 = r8.f101k
            r1.setValue(r0)
            java.lang.Object r0 = r104.K()
            if (r0 != r10) goto L542
            R1.d r0 = G.C0089d.x(r104)
            G.y r1 = new G.y
            r1.<init>(r0)
            r15.e0(r1)
            r0 = r1
        L542:
            G.y r0 = (G.C0129y) r0
            R1.d r2 = r0.f1614d
            java.lang.Object r0 = r104.K()
            if (r0 != r10) goto L554
            u.c r0 = new u.c
            r0.<init>()
            r15.e0(r0)
        L554:
            r1 = r0
            u.c r1 = (u.C0919c) r1
            S.n r0 = S.n.f2860a
            boolean r20 = r15.h(r4)
            r14 = r70
            r11 = r14 & 7168(0x1c00, float:1.0045E-41)
            r22 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r11 != r0) goto L56a
            r0 = r16
            goto L56b
        L56a:
            r0 = 0
        L56b:
            r0 = r20 | r0
            r12 = r14 & r17
            r58 = r3
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r12 != r3) goto L578
            r3 = r16
            goto L579
        L578:
            r3 = 0
        L579:
            r0 = r0 | r3
            r3 = r63
            boolean r17 = r15.h(r3)
            r0 = r0 | r17
            r17 = r11
            r13 = r66
            r11 = 4
            if (r13 != r11) goto L58c
            r20 = r16
            goto L58e
        L58c:
            r20 = 0
        L58e:
            r0 = r0 | r20
            r20 = r14 & 112(0x70, float:1.57E-43)
            r11 = r20 ^ 48
            r66 = r13
            r13 = 32
            if (r11 <= r13) goto L5a8
            r13 = r99
            boolean r20 = r15.f(r13)
            r63 = r3
            if (r20 != 0) goto L5a5
            goto L5ac
        L5a5:
            r73 = r6
            goto L5b4
        L5a8:
            r13 = r99
            r63 = r3
        L5ac:
            r3 = r14 & 48
            r73 = r6
            r6 = 32
            if (r3 != r6) goto L5b7
        L5b4:
            r3 = r16
            goto L5b8
        L5b7:
            r3 = 0
        L5b8:
            r0 = r0 | r3
            boolean r3 = r15.h(r5)
            r0 = r0 | r3
            boolean r3 = r15.h(r2)
            r0 = r0 | r3
            boolean r3 = r15.h(r1)
            r0 = r0 | r3
            boolean r3 = r15.h(r8)
            r0 = r0 | r3
            java.lang.Object r3 = r104.K()
            if (r0 != 0) goto L5ee
            if (r3 != r10) goto L5d6
            goto L5ee
        L5d6:
            r13 = r94
            r20 = r1
            r29 = r5
            r31 = r8
            r16 = r9
            r77 = r10
            r24 = r12
            r70 = r14
            r30 = r22
            r23 = r58
            r76 = r73
            r14 = r4
            goto L629
        L5ee:
            w.t r6 = new w.t
            r3 = r22
            r0 = r6
            r20 = r1
            r1 = r4
            r22 = r2
            r2 = r101
            r24 = r12
            r23 = r58
            r12 = r3
            r3 = r102
            r25 = r4
            r4 = r63
            r29 = r5
            r5 = r88
            r30 = r12
            r76 = r73
            r12 = r6
            r6 = r99
            r7 = r29
            r31 = r8
            r16 = r9
            r70 = r14
            r14 = r25
            r9 = r22
            r13 = r94
            r77 = r10
            r10 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15.e0(r12)
            r3 = r12
        L629:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            S.q r0 = androidx.compose.ui.focus.a.a(r23)
            S.q r0 = androidx.compose.ui.focus.a.b(r0, r3)
            r12 = r101
            S.q r10 = androidx.compose.foundation.c.a(r0, r12, r13)
            if (r12 == 0) goto L63f
            if (r102 != 0) goto L63f
            r0 = 1
            goto L640
        L63f:
            r0 = 0
        L640:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            G.c0 r9 = G.C0089d.M(r0, r15)
            r1.m r7 = r1.C0871m.f7018a
            boolean r0 = r15.f(r9)
            boolean r1 = r15.h(r14)
            r0 = r0 | r1
            r8 = r63
            boolean r1 = r15.h(r8)
            r0 = r0 | r1
            r6 = r31
            boolean r1 = r15.h(r6)
            r0 = r0 | r1
            r1 = 32
            r5 = r99
            if (r11 <= r1) goto L66d
            boolean r2 = r15.f(r5)
            if (r2 != 0) goto L671
        L66d:
            r2 = r70 & 48
            if (r2 != r1) goto L673
        L671:
            r1 = 1
            goto L674
        L673:
            r1 = 0
        L674:
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            r4 = r77
            if (r0 != 0) goto L689
            if (r1 != r4) goto L680
            goto L689
        L680:
            r63 = r8
            r25 = r9
            r31 = r10
            r10 = r4
            r8 = r6
            goto L6a7
        L689:
            w.k r3 = new w.k
            r22 = 0
            r0 = r3
            r1 = r14
            r2 = r9
            r25 = r9
            r9 = r3
            r3 = r8
            r31 = r10
            r10 = r4
            r4 = r6
            r63 = r8
            r8 = r5
            r5 = r99
            r8 = r6
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r15.e0(r9)
            r1 = r9
        L6a7:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            G.C0089d.e(r15, r7, r1)
            boolean r0 = r15.h(r14)
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L6bb
            if (r1 != r10) goto L6b9
            goto L6bb
        L6b9:
            r9 = 1
            goto L6c4
        L6bb:
            w.r r1 = new w.r
            r9 = 1
            r1.<init>(r14, r9)
            r15.e0(r1)
        L6c4:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 8675309(0x845fed, float:1.2156697E-38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            A.E r2 = new A.E
            r3 = 0
            r2.<init>(r1, r3)
            r7 = r30
            S.q r6 = k0.w.a(r7, r0, r2)
            boolean r0 = r15.h(r14)
            r5 = r24
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r5 != r1) goto L6e5
            r1 = r9
            goto L6e6
        L6e5:
            r1 = 0
        L6e6:
            r0 = r0 | r1
            r4 = r17
            r1 = 2048(0x800, float:2.87E-42)
            if (r4 != r1) goto L6ef
            r1 = r9
            goto L6f0
        L6ef:
            r1 = 0
        L6f0:
            r0 = r0 | r1
            r3 = r29
            boolean r1 = r15.h(r3)
            r0 = r0 | r1
            boolean r1 = r15.h(r8)
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L710
            if (r1 != r10) goto L706
            goto L710
        L706:
            r29 = r3
            r22 = r4
            r78 = r5
            r17 = r11
            r11 = r6
            goto L72f
        L710:
            w.v r2 = new w.v
            r0 = r2
            r1 = r14
            r9 = r2
            r2 = r23
            r29 = r3
            r3 = r102
            r17 = r11
            r11 = r4
            r4 = r101
            r78 = r5
            r5 = r8
            r22 = r11
            r11 = r6
            r6 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r15.e0(r9)
            r1 = r9
        L72f:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.n r9 = r0.C0834n.f6859k
            if (r12 == 0) goto L73f
            A.J r0 = new A.J
            r0.<init>(r1, r13)
            S.q r6 = S.a.b(r11, r9, r0)
            goto L740
        L73f:
            r6 = r11
        L740:
            A.A r0 = new A.A
            A.Z r1 = r8.f111u
            A.X r2 = r8.f110t
            r3 = 0
            r0.<init>(r1, r2, r3)
            androidx.compose.ui.input.pointer.SuspendPointerInputElement r3 = new androidx.compose.ui.input.pointer.SuspendPointerInputElement
            r4 = 4
            r3.<init>(r1, r2, r0, r4)
            S.q r0 = r6.i(r3)
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r1 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierElement
            r11 = 0
            r1.<init>(r11)
            S.q r6 = r0.i(r1)
            boolean r0 = r15.h(r14)
            r5 = r66
            if (r5 != r4) goto L768
            r1 = 1
            goto L769
        L768:
            r1 = r11
        L769:
            r0 = r0 | r1
            r4 = r29
            boolean r1 = r15.h(r4)
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L77d
            if (r1 != r10) goto L77a
            goto L77d
        L77a:
            r3 = r88
            goto L789
        L77d:
            P.h r1 = new P.h
            r0 = 13
            r3 = r88
            r1.<init>(r14, r3, r4, r0)
            r15.e0(r1)
        L789:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            S.q r21 = androidx.compose.ui.draw.a.a(r7, r1)
            boolean r0 = r15.h(r14)
            r2 = r22
            r1 = 2048(0x800, float:2.87E-42)
            if (r2 != r1) goto L79b
            r1 = 1
            goto L79c
        L79b:
            r1 = r11
        L79c:
            r0 = r0 | r1
            r1 = r61
            boolean r22 = r15.f(r1)
            r0 = r0 | r22
            boolean r22 = r15.h(r8)
            r0 = r0 | r22
            r11 = 4
            if (r5 != r11) goto L7b0
            r11 = 1
            goto L7b1
        L7b0:
            r11 = 0
        L7b1:
            r0 = r0 | r11
            boolean r11 = r15.h(r4)
            r0 = r0 | r11
            java.lang.Object r11 = r104.K()
            if (r0 != 0) goto L7cb
            if (r11 != r10) goto L7c0
            goto L7cb
        L7c0:
            r22 = r1
            r30 = r4
            r13 = r5
            r79 = r6
            r29 = r9
            r9 = r2
            goto L7e8
        L7cb:
            w.u r11 = new w.u
            r0 = r11
            r22 = r1
            r1 = r14
            r29 = r9
            r9 = r2
            r2 = r101
            r3 = r22
            r30 = r4
            r4 = r8
            r13 = r5
            r5 = r88
            r79 = r6
            r6 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r15.e0(r11)
        L7e8:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            S.q r11 = androidx.compose.ui.layout.a.b(r7, r11)
            r2 = r76
            boolean r0 = r15.h(r2)
            r1 = 4
            if (r13 != r1) goto L7f9
            r1 = 1
            goto L7fa
        L7f9:
            r1 = 0
        L7fa:
            r0 = r0 | r1
            r1 = 2048(0x800, float:2.87E-42)
            if (r9 != r1) goto L801
            r1 = 1
            goto L802
        L801:
            r1 = 0
        L802:
            r0 = r0 | r1
            r1 = 0
            boolean r3 = r15.g(r1)
            r0 = r0 | r3
            r3 = r78
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r1) goto L811
            r1 = 1
            goto L812
        L811:
            r1 = 0
        L812:
            r0 = r0 | r1
            boolean r1 = r15.h(r14)
            r0 = r0 | r1
            r9 = r30
            boolean r1 = r15.h(r9)
            r0 = r0 | r1
            boolean r1 = r15.h(r8)
            r0 = r0 | r1
            r6 = r17
            r1 = 32
            r5 = r8
            r8 = r99
            if (r6 <= r1) goto L833
            boolean r3 = r15.f(r8)
            if (r3 != 0) goto L837
        L833:
            r3 = r70 & 48
            if (r3 != r1) goto L839
        L837:
            r1 = 1
            goto L83a
        L839:
            r1 = 0
        L83a:
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L857
            if (r1 != r10) goto L844
            goto L857
        L844:
            r27 = r5
            r80 = r6
            r77 = r10
            r17 = r11
            r66 = r13
            r28 = r25
            r81 = r63
            r10 = 1
            r13 = r7
            r25 = r9
            goto L883
        L857:
            w.x r4 = new w.x
            r0 = r4
            r1 = r2
            r2 = r88
            r3 = r101
            r17 = r11
            r11 = r4
            r4 = r102
            r27 = r5
            r5 = r99
            r80 = r6
            r6 = r14
            r66 = r13
            r13 = r7
            r7 = r9
            r81 = r63
            r8 = r27
            r77 = r10
            r28 = r25
            r10 = 1
            r25 = r9
            r9 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r15.e0(r11)
            r1 = r11
        L883:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.util.concurrent.atomic.AtomicInteger r0 = x0.j.f7828a
            androidx.compose.ui.semantics.AppendedSemanticsElement r11 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r11.<init>(r1, r10)
            if (r12 == 0) goto L8bd
            if (r102 != 0) goto L8bd
            r1 = r22
            r0.d1 r1 = (r0.d1) r1
            boolean r0 = r1.a()
            if (r0 == 0) goto L8bd
            G.j0 r0 = r14.f7427x
            java.lang.Object r0 = r0.getValue()
            z0.F r0 = (z0.C1002F) r0
            long r0 = r0.f8107a
            boolean r0 = z0.C1002F.b(r0)
            if (r0 == 0) goto L8bd
            G.j0 r0 = r14.f7428y
            java.lang.Object r0 = r0.getValue()
            z0.F r0 = (z0.C1002F) r0
            long r0 = r0.f8107a
            boolean r0 = z0.C1002F.b(r0)
            if (r0 != 0) goto L8bb
            goto L8bd
        L8bb:
            r0 = r10
            goto L8be
        L8bd:
            r0 = 0
        L8be:
            float r1 = w.b0.f7486a
            if (r0 == 0) goto L8db
            l.d r6 = new l.d
            r5 = 1
            r0 = r6
            r1 = r95
            r2 = r14
            r3 = r88
            r4 = r25
            r0.<init>(r1, r2, r3, r4, r5)
            r9 = r29
            S.q r0 = S.a.b(r13, r9, r6)
            r8 = r27
            r27 = r0
            goto L8e1
        L8db:
            r9 = r29
            r8 = r27
            r27 = r13
        L8e1:
            boolean r0 = r15.h(r8)
            java.lang.Object r1 = r104.K()
            r7 = r77
            if (r0 != 0) goto L8ef
            if (r1 != r7) goto L8f8
        L8ef:
            w.l r1 = new w.l
            r0 = 0
            r1.<init>(r8, r0)
            r15.e0(r1)
        L8f8:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            G.C0089d.d(r8, r1, r15)
            boolean r0 = r15.h(r14)
            r2 = r81
            boolean r1 = r15.h(r2)
            r0 = r0 | r1
            r1 = r66
            r3 = 4
            if (r1 != r3) goto L90f
            r1 = r10
            goto L910
        L90f:
            r1 = 0
        L910:
            r0 = r0 | r1
            r6 = r80
            r1 = 32
            r5 = r99
            if (r6 <= r1) goto L91f
            boolean r3 = r15.f(r5)
            if (r3 != 0) goto L923
        L91f:
            r3 = r70 & 48
            if (r3 != r1) goto L925
        L923:
            r1 = r10
            goto L926
        L925:
            r1 = 0
        L926:
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L934
            if (r1 != r7) goto L930
            goto L934
        L930:
            r30 = r11
            r11 = r5
            goto L94b
        L934:
            m.a r4 = new m.a
            r29 = 4
            r0 = r4
            r1 = r14
            r3 = r88
            r10 = r4
            r4 = r99
            r30 = r11
            r11 = r5
            r5 = r29
            r0.<init>(r1, r2, r3, r4, r5)
            r15.e0(r10)
            r1 = r10
        L94b:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            G.C0089d.d(r11, r1, r15)
            r10 = r97
            r5 = 1
            if (r10 != r5) goto L958
            r29 = r5
            goto L95a
        L958:
            r29 = 0
        L95a:
            int r4 = r11.f1266e
            w.e0 r3 = new w.e0
            w.r r2 = r14.f7423t
            r0 = r3
            r1 = r14
            r32 = r2
            r2 = r8
            r10 = r3
            r3 = r88
            r33 = r4
            r4 = r18
            r18 = r5
            r5 = r29
            r12 = r6
            r6 = r25
            r82 = r7
            r7 = r16
            r83 = r8
            r8 = r32
            r11 = r9
            r9 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            S.q r6 = S.a.b(r13, r11, r10)
            java.lang.Object r0 = r28.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r7 = r0.booleanValue()
            boolean r0 = r15.h(r14)
            r1 = 32
            r8 = r11
            r11 = r99
            if (r12 <= r1) goto L9a0
            boolean r2 = r15.f(r11)
            if (r2 != 0) goto L9a4
        L9a0:
            r2 = r70 & 48
            if (r2 != r1) goto L9a7
        L9a4:
            r1 = r18
            goto L9a8
        L9a7:
            r1 = 0
        L9a8:
            r0 = r0 | r1
            r9 = r59
            boolean r1 = r15.h(r9)
            r0 = r0 | r1
            java.lang.Object r1 = r104.K()
            if (r0 != 0) goto L9ba
            r0 = r82
            if (r1 != r0) goto L9cb
        L9ba:
            O0.c r10 = new O0.c
            r5 = 2
            r0 = r10
            r1 = r14
            r2 = r23
            r3 = r99
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r15.e0(r10)
            r1 = r10
        L9cb:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            S.q r0 = androidx.compose.foundation.text.handwriting.a.a(r1, r7)
            r12 = r90
            r10 = r83
            S.q r1 = androidx.compose.foundation.text.input.internal.a.a(r12, r9, r14, r10)
            S.q r0 = r1.i(r0)
            r1 = r31
            S.q r0 = r0.i(r1)
            r0.c0 r1 = new r0.c0
            r2 = 5
            r3 = r74
            r1.<init>(r3, r2, r14)
            S.q r0 = androidx.compose.ui.input.key.a.b(r0, r1)
            r0.c0 r1 = new r0.c0
            r2 = 4
            r1.<init>(r14, r2, r10)
            S.q r0 = androidx.compose.ui.input.key.a.b(r0, r1)
            S.q r0 = r0.i(r6)
            w.l0 r1 = new w.l0
            r9 = r94
            r7 = r101
            r6 = r68
            r1.<init>(r6, r7, r9)
            S.q r0 = S.a.b(r0, r8, r1)
            r1 = r79
            S.q r0 = r0.i(r1)
            r1 = r30
            S.q r0 = r0.i(r1)
            w.r r1 = new w.r
            r2 = 0
            r1.<init>(r14, r2)
            S.q r5 = androidx.compose.ui.layout.a.b(r0, r1)
            if (r7 == 0) goto La43
            boolean r0 = r14.b()
            if (r0 == 0) goto La43
            G.j0 r0 = r14.f7420q
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La43
            r1 = r22
            r0.d1 r1 = (r0.d1) r1
            boolean r0 = r1.a()
            if (r0 == 0) goto La43
            goto La45
        La43:
            r18 = 0
        La45:
            if (r18 == 0) goto La5a
            boolean r0 = n.U.a()
            if (r0 != 0) goto La4f
            r0 = r13
            goto La59
        La4f:
            A.j0 r0 = new A.j0
            r1 = 0
            r0.<init>(r1, r10)
            S.q r0 = S.a.b(r13, r8, r0)
        La59:
            r13 = r0
        La5a:
            w.q r8 = new w.q
            r0 = r8
            r1 = r103
            r2 = r14
            r3 = r91
            r4 = r98
            r14 = r5
            r5 = r97
            r7 = r88
            r84 = r8
            r8 = r92
            r9 = r27
            r31 = r10
            r10 = r21
            r11 = r17
            r12 = r13
            r13 = r20
            r85 = r14
            r14 = r31
            r15 = r18
            r16 = r102
            r17 = r93
            r18 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = -374338080(0xffffffffe9b00de0, float:-2.6604558E25)
            r1 = r104
            r2 = r84
            O.o r0 = O.t.b(r0, r2, r1)
            r2 = r31
            r3 = r85
            r4 = 384(0x180, float:5.38E-43)
            d(r3, r2, r0, r1, r4)
        La9b:
            G.s0 r15 = r104.t()
            if (r15 == 0) goto Lad5
            w.f r14 = new w.f
            r0 = r14
            r1 = r88
            r2 = r89
            r3 = r90
            r4 = r91
            r5 = r92
            r6 = r93
            r7 = r94
            r8 = r95
            r9 = r96
            r10 = r97
            r11 = r98
            r12 = r99
            r13 = r100
            r86 = r14
            r14 = r101
            r87 = r15
            r15 = r102
            r16 = r103
            r17 = r105
            r18 = r106
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = r86
            r0 = r87
            r0.f1552d = r1
        Lad5:
            return
        Lad6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "no recompose scope found"
            r0.<init>(r1)
            throw r0
    }

    public static final void d(S.q r8, A.b0 r9, O.o r10, G.C0113p r11, int r12) {
            r0 = -20551815(0xfffffffffec66779, float:-1.318622E38)
            r11.W(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L15
            boolean r0 = r11.f(r8)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r12
            goto L16
        L15:
            r0 = r12
        L16:
            r1 = r12 & 48
            if (r1 != 0) goto L26
            boolean r1 = r11.h(r9)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r11.h(r10)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L47
            boolean r1 = r11.B()
            if (r1 != 0) goto L43
            goto L47
        L43:
            r11.P()
            goto L9d
        L47:
            S.i r1 = S.b.f2833d
            r2 = 1
            o0.E r1 = r.AbstractC0798n.e(r1, r2)
            int r3 = r11.f1510P
            G.n0 r4 = r11.m()
            S.q r5 = S.a.d(r11, r8)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r11.Y()
            boolean r7 = r11.f1509O
            if (r7 == 0) goto L6a
            r11.l(r6)
            goto L6d
        L6a:
            r11.h0()
        L6d:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r11, r1, r6)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r11, r4, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r4 = r11.f1509O
            if (r4 != 0) goto L8b
            java.lang.Object r4 = r11.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = D1.i.a(r4, r6)
            if (r4 != 0) goto L8e
        L8b:
            A.AbstractC0016m.k(r3, r11, r3, r1)
        L8e:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r11, r5, r1)
            int r0 = r0 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            b(r9, r10, r11, r0)
            r11.p(r2)
        L9d:
            G.s0 r11 = r11.t()
            if (r11 == 0) goto Lb1
            A.a r6 = new A.a
            r5 = 9
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r11.f1552d = r6
        Lb1:
            return
    }

    public static final void e(A.b0 r15, G.C0113p r16, int r17) {
            r0 = r15
            r7 = r16
            r8 = r17
            r1 = 1
            r9 = 0
            r2 = -1436003720(0xffffffffaa685278, float:-2.0634351E-13)
            r7.W(r2)
            r10 = 6
            r2 = r8 & 6
            r3 = 2
            if (r2 != 0) goto L1e
            boolean r2 = r7.h(r15)
            if (r2 == 0) goto L1b
            r2 = 4
            goto L1c
        L1b:
            r2 = r3
        L1c:
            r2 = r2 | r8
            goto L1f
        L1e:
            r2 = r8
        L1f:
            r2 = r2 & 3
            if (r2 != r3) goto L2f
            boolean r2 = r16.B()
            if (r2 != 0) goto L2a
            goto L2f
        L2a:
            r16.P()
            goto L127
        L2f:
            w.Q r2 = r0.f94d
            if (r2 == 0) goto L11e
            G.j0 r2 = r2.f7418o
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != r1) goto L11e
            w.Q r2 = r0.f94d
            r4 = 0
            if (r2 == 0) goto L4b
            w.Y r2 = r2.f7404a
            z0.f r2 = r2.f7468a
            goto L4c
        L4b:
            r2 = r4
        L4c:
            if (r2 == 0) goto L11e
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            if (r2 <= 0) goto L11e
            r2 = -285446808(0xffffffffeefc6d68, float:-3.9061243E28)
            r7.U(r2)
            boolean r2 = r7.f(r15)
            java.lang.Object r5 = r16.K()
            G.W r6 = G.C0105l.f1474a
            if (r2 != 0) goto L6a
            if (r5 != r6) goto L72
        L6a:
            A.X r5 = new A.X
            r5.<init>(r15, r9)
            r7.e0(r5)
        L72:
            w.Z r5 = (w.Z) r5
            G.T0 r2 = r0.AbstractC0833m0.f6831f
            java.lang.Object r2 = r7.k(r2)
            L0.b r2 = (L0.b) r2
            D.N r11 = r0.f92b
            F0.y r12 = r15.j()
            long r12 = r12.f1290b
            int r14 = z0.C1002F.f8106c
            r14 = 32
            long r12 = r12 >> r14
            int r12 = (int) r12
            r11.a(r12)
            w.Q r11 = r0.f94d
            if (r11 == 0) goto L96
            w.p0 r11 = r11.d()
            goto L97
        L96:
            r11 = r4
        L97:
            D1.i.b(r11)
            z0.D r11 = r11.f7642a
            z0.C r13 = r11.f8095a
            z0.f r13 = r13.f8085a
            java.lang.String r13 = r13.f8132a
            int r13 = r13.length()
            int r12 = a.AbstractC0220a.u(r12, r9, r13)
            Y.e r11 = r11.c(r12)
            float r12 = w.b0.f7486a
            float r2 = r2.H(r12)
            float r3 = (float) r3
            float r2 = r2 / r3
            float r3 = r11.f3097a
            float r2 = r2 + r3
            float r3 = r11.f3100d
            long r2 = Y.d.z(r2, r3)
            boolean r11 = r7.e(r2)
            java.lang.Object r12 = r16.K()
            if (r11 != 0) goto Lcb
            if (r12 != r6) goto Ld3
        Lcb:
            w.y r12 = new w.y
            r12.<init>(r2)
            r7.e0(r12)
        Ld3:
            r11 = r12
            A.o r11 = (A.InterfaceC0018o) r11
            S.n r12 = S.n.f2860a
            boolean r13 = r7.h(r5)
            boolean r14 = r7.h(r15)
            r13 = r13 | r14
            java.lang.Object r14 = r16.K()
            if (r13 != 0) goto Le9
            if (r14 != r6) goto Lf1
        Le9:
            w.C r14 = new w.C
            r14.<init>(r5, r15, r4)
            r7.e0(r14)
        Lf1:
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            S.q r4 = k0.w.a(r12, r5, r14)
            boolean r5 = r7.e(r2)
            java.lang.Object r12 = r16.K()
            if (r5 != 0) goto L103
            if (r12 != r6) goto L10b
        L103:
            w.b r12 = new w.b
            r12.<init>(r2, r1)
            r7.e0(r12)
        L10b:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            S.q r2 = x0.j.a(r4, r12)
            r6 = 0
            r3 = 0
            r1 = r11
            r5 = r16
            w.AbstractC0942d.a(r1, r2, r3, r5, r6)
            r7.p(r9)
            goto L127
        L11e:
            r1 = -284257090(0xffffffffef0e94be, float:-4.412669E28)
            r7.U(r1)
            r7.p(r9)
        L127:
            G.s0 r1 = r16.t()
            if (r1 == 0) goto L134
            O0.u r2 = new O0.u
            r2.<init>(r8, r10, r15)
            r1.f1552d = r2
        L134:
            return
    }

    public static final void f(A.b0 r10, boolean r11, G.C0113p r12, int r13) {
            r0 = 626339208(0x25552d88, float:1.8490232E-16)
            r12.W(r0)
            r0 = r13 & 6
            if (r0 != 0) goto L15
            boolean r0 = r12.h(r10)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r13
            goto L16
        L15:
            r0 = r13
        L16:
            r1 = r13 & 48
            r2 = 32
            if (r1 != 0) goto L27
            boolean r1 = r12.g(r11)
            if (r1 == 0) goto L24
            r1 = r2
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
        L27:
            r1 = r0 & 19
            r3 = 18
            if (r1 != r3) goto L39
            boolean r1 = r12.B()
            if (r1 != 0) goto L34
            goto L39
        L34:
            r12.P()
            goto L160
        L39:
            r1 = 0
            if (r11 == 0) goto L154
            r3 = -1286242594(0xffffffffb3557ede, float:-4.9708312E-8)
            r12.U(r3)
            w.Q r3 = r10.f94d
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L5b
            w.p0 r3 = r3.d()
            if (r3 == 0) goto L5b
            z0.D r3 = r3.f7642a
            w.Q r6 = r10.f94d
            if (r6 == 0) goto L57
            boolean r6 = r6.f7419p
            goto L58
        L57:
            r6 = r5
        L58:
            if (r6 != 0) goto L5b
            r4 = r3
        L5b:
            if (r4 != 0) goto L68
            r0 = -1285984396(0xffffffffb3596f74, float:-5.0625616E-8)
            r12.U(r0)
        L63:
            r12.p(r1)
            goto L150
        L68:
            r3 = -1285984395(0xffffffffb3596f75, float:-5.062562E-8)
            r12.U(r3)
            F0.y r3 = r10.j()
            long r6 = r3.f1290b
            boolean r3 = z0.C1002F.b(r6)
            if (r3 != 0) goto L10c
            r3 = -1680616096(0xffffffff9bd3d560, float:-3.5044912E-22)
            r12.U(r3)
            D.N r3 = r10.f92b
            F0.y r6 = r10.j()
            long r6 = r6.f1290b
            long r6 = r6 >> r2
            int r2 = (int) r6
            r3.a(r2)
            D.N r3 = r10.f92b
            F0.y r6 = r10.j()
            long r6 = r6.f1290b
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            int r6 = (int) r6
            r3.a(r6)
            K0.f r2 = r4.a(r2)
            int r6 = r6 - r5
            int r3 = java.lang.Math.max(r6, r1)
            K0.f r3 = r4.a(r3)
            w.Q r4 = r10.f94d
            if (r4 == 0) goto Ld1
            G.j0 r4 = r4.f7416m
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != r5) goto Ld1
            r4 = -1680216289(0xffffffff9bd9ef1f, float:-3.6054167E-22)
            r12.U(r4)
            int r4 = r0 << 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | 6
            a.AbstractC0220a.e(r5, r2, r10, r12, r4)
            r12.p(r1)
            goto Lda
        Ld1:
            r2 = -1679975078(0xffffffff9bdd9d5a, float:-3.666307E-22)
            r12.U(r2)
            r12.p(r1)
        Lda:
            w.Q r2 = r10.f94d
            if (r2 == 0) goto Lff
            G.j0 r2 = r2.f7417n
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != r5) goto Lff
            r2 = -1679895904(0xffffffff9bded2a0, float:-3.6862932E-22)
            r12.U(r2)
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            a.AbstractC0220a.e(r1, r3, r10, r12, r0)
            r12.p(r1)
            goto L108
        Lff:
            r0 = -1679655654(0xffffffff9be27d1a, float:-3.7469409E-22)
            r12.U(r0)
            r12.p(r1)
        L108:
            r12.p(r1)
            goto L115
        L10c:
            r0 = -1679637798(0xffffffff9be2c2da, float:-3.7514484E-22)
            r12.U(r0)
            r12.p(r1)
        L115:
            w.Q r0 = r10.f94d
            if (r0 == 0) goto L63
            F0.y r2 = r10.f108r
            z0.f r2 = r2.f1289a
            java.lang.String r2 = r2.f8132a
            F0.y r3 = r10.j()
            z0.f r3 = r3.f1289a
            java.lang.String r3 = r3.f8132a
            boolean r2 = D1.i.a(r2, r3)
            G.j0 r3 = r0.f7415l
            if (r2 != 0) goto L134
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r3.setValue(r2)
        L134:
            boolean r0 = r0.b()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L14b
            r10.o()
            goto L63
        L14b:
            r10.k()
            goto L63
        L150:
            r12.p(r1)
            goto L160
        L154:
            r0 = 651305535(0x26d2223f, float:1.458096E-15)
            r12.U(r0)
            r12.p(r1)
            r10.k()
        L160:
            G.s0 r12 = r12.t()
            if (r12 == 0) goto L16d
            c.d r0 = new c.d
            r0.<init>(r10, r11, r13)
            r12.f1552d = r0
        L16d:
            return
    }

    public static final void g(w.Q r6) {
            F0.E r0 = r6.f7408e
            r1 = 0
            if (r0 == 0) goto L2d
            y.s r2 = r6.f7407d
            java.lang.Object r2 = r2.f7949e
            F0.y r2 = (F0.y) r2
            r3 = 3
            r4 = 0
            F0.y r2 = F0.y.a(r2, r1, r4, r3)
            w.r r3 = r6.f7423t
            r3.invoke(r2)
            F0.z r2 = r0.f1219a
            java.util.concurrent.atomic.AtomicReference r3 = r2.f1293b
        L1b:
            boolean r4 = r3.compareAndSet(r0, r1)
            if (r4 == 0) goto L27
            F0.t r0 = r2.f1292a
            r0.f()
            goto L2d
        L27:
            java.lang.Object r4 = r3.get()
            if (r4 == r0) goto L1b
        L2d:
            r6.f7408e = r1
            return
    }

    public static final Y.e h(L0.b r1, int r2, F0.F r3, z0.C1000D r4, boolean r5, int r6) {
            if (r4 == 0) goto Lc
            D.N r3 = r3.f1222b
            r3.a(r2)
            Y.e r2 = r4.c(r2)
            goto Le
        Lc:
            Y.e r2 = Y.e.f3096e
        Le:
            float r3 = w.b0.f7486a
            int r1 = r1.k(r3)
            float r3 = r2.f3097a
            if (r5 == 0) goto L1d
            float r4 = (float) r6
            float r4 = r4 - r3
            float r0 = (float) r1
            float r4 = r4 - r0
            goto L1e
        L1d:
            r4 = r3
        L1e:
            if (r5 == 0) goto L23
            float r1 = (float) r6
            float r1 = r1 - r3
            goto L25
        L23:
            float r1 = (float) r1
            float r1 = r1 + r3
        L25:
            Y.e r3 = new Y.e
            float r5 = r2.f3098b
            float r2 = r2.f3100d
            r3.<init>(r4, r5, r1, r2)
            return r3
    }

    public static final boolean i(android.view.KeyEvent r2, int r3) {
            long r0 = i0.c.u(r2)
            r2 = 32
            long r0 = r0 >> r2
            int r2 = (int) r0
            if (r2 != r3) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    public static final void j(F0.z r5, w.Q r6, F0.y r7, F0.m r8, D.N r9) {
            D1.t r0 = new D1.t
            r0.<init>()
            P.h r1 = new P.h
            y.s r2 = r6.f7407d
            w.r r3 = r6.f7423t
            r4 = 14
            r1.<init>(r2, r3, r0, r4)
            F0.t r2 = r5.f1292a
            w.r r3 = r6.f7424u
            r2.d(r7, r8, r1, r3)
            F0.E r8 = new F0.E
            r8.<init>(r5, r2)
            java.util.concurrent.atomic.AtomicReference r5 = r5.f1293b
            r5.set(r8)
            r0.f943d = r8
            r6.f7408e = r8
            q(r6, r7, r9)
            return
    }

    public static final int k(float r2) {
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            float r2 = (float) r0
            int r2 = java.lang.Math.round(r2)
            return r2
    }

    public static final F0.F l(A.C0021s r6, z0.C1011f r7) {
            r6.getClass()
            java.lang.String r6 = r7.f8132a
            int r6 = r6.length()
            java.lang.String r0 = r7.f8132a
            int r1 = r0.length()
            r2 = 100
            int r3 = java.lang.Math.min(r6, r2)
            r4 = 0
            r5 = r4
        L17:
            if (r5 >= r3) goto L1f
            t(r5, r1, r5)
            int r5 = r5 + 1
            goto L17
        L1f:
            t(r6, r1, r6)
            int r2 = java.lang.Math.min(r1, r2)
        L26:
            if (r4 >= r2) goto L2e
            u(r4, r6, r4)
            int r4 = r4 + 1
            goto L26
        L2e:
            u(r1, r6, r1)
            F0.F r6 = new F0.F
            D.N r1 = new D.N
            int r2 = r0.length()
            int r0 = r0.length()
            r1.<init>(r2, r0)
            r6.<init>(r7, r1)
            return r6
    }

    public static final int m(java.lang.String r9, int r10) {
            boolean r0 = c1.i.c()
            r1 = 0
            if (r0 == 0) goto L13
            c1.i r0 = c1.i.a()
            int r2 = r0.b()
            r3 = 1
            if (r2 != r3) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L6f
            c1.f r0 = r0.f3915e
            F0.n r2 = r0.f3905b
            r2.getClass()
            r0 = -1
            if (r10 < 0) goto L66
            int r3 = r9.length()
            if (r10 < r3) goto L27
            goto L66
        L27:
            boolean r3 = r9 instanceof android.text.Spanned
            r4 = 0
            if (r3 == 0) goto L43
            r3 = r9
            android.text.Spanned r3 = (android.text.Spanned) r3
            int r5 = r10 + 1
            java.lang.Class<c1.v> r6 = c1.v.class
            java.lang.Object[] r5 = r3.getSpans(r10, r5, r6)
            c1.v[] r5 = (c1.v[]) r5
            int r6 = r5.length
            if (r6 <= 0) goto L43
            r2 = r5[r4]
            int r2 = r3.getSpanEnd(r2)
            goto L67
        L43:
            int r3 = r10 + (-16)
            int r4 = java.lang.Math.max(r4, r3)
            int r3 = r9.length()
            int r5 = r10 + 16
            int r5 = java.lang.Math.min(r3, r5)
            c1.p r8 = new c1.p
            r8.<init>(r10)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r7 = 1
            r3 = r9
            java.lang.Object r2 = r2.u(r3, r4, r5, r6, r7, r8)
            c1.p r2 = (c1.p) r2
            int r2 = r2.f3929f
            goto L67
        L66:
            r2 = r0
        L67:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r2 != r0) goto L6e
            goto L6f
        L6e:
            r1 = r3
        L6f:
            if (r1 == 0) goto L76
            int r9 = r1.intValue()
            return r9
        L76:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r9)
            int r9 = r0.following(r10)
            return r9
    }

    public static final int n(java.lang.CharSequence r3, int r4) {
            int r0 = r3.length()
        L4:
            if (r4 >= r0) goto L12
            char r1 = r3.charAt(r4)
            r2 = 10
            if (r1 != r2) goto Lf
            return r4
        Lf:
            int r4 = r4 + 1
            goto L4
        L12:
            int r3 = r3.length()
            return r3
    }

    public static final int o(java.lang.CharSequence r2, int r3) {
        L0:
            if (r3 <= 0) goto L10
            int r0 = r3 + (-1)
            char r0 = r2.charAt(r0)
            r1 = 10
            if (r0 != r1) goto Ld
            return r3
        Ld:
            int r3 = r3 + (-1)
            goto L0
        L10:
            r2 = 0
            return r2
    }

    public static final int p(java.lang.String r11, int r12) {
            boolean r0 = c1.i.c()
            r1 = 0
            if (r0 == 0) goto L13
            c1.i r0 = c1.i.a()
            int r2 = r0.b()
            r3 = 1
            if (r2 != r3) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L75
            int r2 = r12 + (-1)
            r3 = 0
            int r2 = java.lang.Math.max(r3, r2)
            c1.f r0 = r0.f3915e
            F0.n r4 = r0.f3905b
            r4.getClass()
            r0 = -1
            if (r2 < 0) goto L6c
            int r5 = r11.length()
            if (r2 < r5) goto L2e
            goto L6c
        L2e:
            boolean r5 = r11 instanceof android.text.Spanned
            if (r5 == 0) goto L49
            r5 = r11
            android.text.Spanned r5 = (android.text.Spanned) r5
            int r6 = r2 + 1
            java.lang.Class<c1.v> r7 = c1.v.class
            java.lang.Object[] r6 = r5.getSpans(r2, r6, r7)
            c1.v[] r6 = (c1.v[]) r6
            int r7 = r6.length
            if (r7 <= 0) goto L49
            r2 = r6[r3]
            int r2 = r5.getSpanStart(r2)
            goto L6d
        L49:
            int r5 = r2 + (-16)
            int r6 = java.lang.Math.max(r3, r5)
            int r3 = r11.length()
            int r5 = r2 + 16
            int r7 = java.lang.Math.min(r3, r5)
            c1.p r10 = new c1.p
            r10.<init>(r2)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r9 = 1
            r5 = r11
            java.lang.Object r2 = r4.u(r5, r6, r7, r8, r9, r10)
            c1.p r2 = (c1.p) r2
            int r2 = r2.f3928e
            goto L6d
        L6c:
            r2 = r0
        L6d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            if (r2 != r0) goto L74
            goto L75
        L74:
            r1 = r3
        L75:
            if (r1 == 0) goto L7c
            int r11 = r1.intValue()
            return r11
        L7c:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r11)
            int r11 = r0.preceding(r12)
            return r11
    }

    public static final void q(w.Q r11, F0.y r12, D.N r13) {
            Q.i r0 = Q.t.c()
            if (r0 == 0) goto Lb
            kotlin.jvm.functions.Function1 r1 = r0.f()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            Q.i r2 = Q.t.d(r0)
            w.p0 r3 = r11.d()     // Catch: java.lang.Throwable -> L3d
            if (r3 != 0) goto L1a
            Q.t.f(r0, r2, r1)
            return
        L1a:
            F0.E r8 = r11.f7408e     // Catch: java.lang.Throwable -> L3d
            if (r8 != 0) goto L22
            Q.t.f(r0, r2, r1)
            return
        L22:
            o0.p r7 = r11.c()     // Catch: java.lang.Throwable -> L3d
            if (r7 != 0) goto L2c
            Q.t.f(r0, r2, r1)
            return
        L2c:
            w.Y r5 = r11.f7404a     // Catch: java.lang.Throwable -> L3d
            z0.D r6 = r3.f7642a     // Catch: java.lang.Throwable -> L3d
            boolean r9 = r11.b()     // Catch: java.lang.Throwable -> L3d
            r4 = r12
            r10 = r13
            r(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3d
            Q.t.f(r0, r2, r1)
            return
        L3d:
            r11 = move-exception
            Q.t.f(r0, r2, r1)
            throw r11
    }

    public static void r(F0.y r2, w.Y r3, z0.C1000D r4, o0.InterfaceC0564p r5, F0.E r6, boolean r7, D.N r8) {
            if (r7 != 0) goto L3
            return
        L3:
            long r0 = r2.f1290b
            int r2 = z0.C1002F.d(r0)
            r8.a(r2)
            z0.C r7 = r4.f8095a
            z0.f r7 = r7.f8085a
            java.lang.String r7 = r7.f8132a
            int r7 = r7.length()
            if (r2 >= r7) goto L1d
            Y.e r2 = r4.b(r2)
            goto L41
        L1d:
            if (r2 == 0) goto L26
            int r2 = r2 + (-1)
            Y.e r2 = r4.b(r2)
            goto L41
        L26:
            L0.b r2 = r3.f7474g
            E0.e r4 = r3.f7475h
            z0.G r3 = r3.f7469b
            long r2 = w.c0.b(r3, r2, r4)
            Y.e r4 = new Y.e
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r7
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            r4.<init>(r3, r3, r7, r2)
            r2 = r4
        L41:
            float r3 = r2.f3097a
            float r4 = r2.f3098b
            long r3 = Y.d.z(r3, r4)
            long r3 = r5.M(r3)
            float r5 = Y.c.d(r3)
            float r3 = Y.c.e(r3)
            long r3 = Y.d.z(r5, r3)
            float r5 = r2.c()
            float r2 = r2.b()
            long r7 = Y.d.E(r5, r2)
            Y.e r2 = Y.f.d(r3, r7)
            F0.z r3 = r6.f1219a
            java.util.concurrent.atomic.AtomicReference r3 = r3.f1293b
            java.lang.Object r3 = r3.get()
            F0.E r3 = (F0.E) r3
            boolean r3 = D1.i.a(r3, r6)
            if (r3 == 0) goto L7e
            F0.t r3 = r6.f1220b
            r3.a(r2)
        L7e:
            return
    }

    public static final void s(int r2, int r3) {
            if (r2 <= 0) goto L19
            if (r3 <= 0) goto L19
            if (r2 > r3) goto L7
            return
        L7:
            java.lang.String r0 = "minLines "
            java.lang.String r1 = " must be less than or equal to maxLines "
            java.lang.String r2 = A.AbstractC0016m.e(r0, r2, r1, r3)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L19:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "both minLines "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " and maxLines "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = " must be greater than zero"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final void t(int r2, int r3, int r4) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetMapping.originalToTransformed returned invalid mapping: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " -> "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = " is not in range of transformed text [0, "
            r0.append(r2)
            r2 = 93
            java.lang.String r2 = A.AbstractC0016m.g(r0, r3, r2)
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final void u(int r2, int r3, int r4) {
            if (r2 < 0) goto L5
            if (r2 > r3) goto L5
            return
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetMapping.transformedToOriginal returned invalid mapping: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " -> "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = " is not in range of original text [0, "
            r0.append(r2)
            r2 = 93
            java.lang.String r2 = A.AbstractC0016m.g(r0, r3, r2)
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
