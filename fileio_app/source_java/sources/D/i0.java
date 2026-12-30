package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class i0 {

    /* renamed from: a  reason: collision with root package name */
    public static final float f709a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final S.q f710b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final float f711c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public static final float f712d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    public static final float f713e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    public static final m.C0468s f714f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final m.C0468s f715g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final m.C0468s f716h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final m.C0468s f717i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final m.C0468s f718j = null;

    static {
            r0 = 10
            float r0 = (float) r0
            D.i0.f709a = r0
            D.g0 r1 = D.g0.f694e
            S.q r1 = androidx.compose.ui.layout.a.a(r1)
            D.y r2 = D.C0074y.f892g
            androidx.compose.ui.semantics.AppendedSemanticsElement r3 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r4 = 1
            r3.<init>(r2, r4)
            S.q r1 = r1.i(r3)
            r2 = 0
            S.q r0 = androidx.compose.foundation.layout.b.k(r1, r2, r0, r4)
            D.i0.f710b = r0
            r0 = 240(0xf0, float:3.36E-43)
            float r0 = (float) r0
            D.i0.f711c = r0
            float r0 = F.i.f1101b
            D.i0.f712d = r0
            float r1 = F.i.f1102c
            r3 = 2
            float r3 = (float) r3
            float r0 = r0 * r3
            float r1 = r1 - r0
            D.i0.f713e = r1
            m.s r0 = new m.s
            r1 = 1045220557(0x3e4ccccd, float:0.2)
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            r0.<init>(r1, r2, r3)
            D.i0.f714f = r0
            m.s r0 = new m.s
            r3 = 1053609165(0x3ecccccd, float:0.4)
            r4 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r3, r2, r4)
            D.i0.f715g = r0
            m.s r0 = new m.s
            r4 = 1059481190(0x3f266666, float:0.65)
            r0.<init>(r2, r2, r4)
            D.i0.f716h = r0
            m.s r0 = new m.s
            r4 = 1036831949(0x3dcccccd, float:0.1)
            r5 = 1055286886(0x3ee66666, float:0.45)
            r0.<init>(r4, r2, r5)
            D.i0.f717i = r0
            m.s r0 = new m.s
            r0.<init>(r3, r2, r1)
            D.i0.f718j = r0
            return
    }

    public static final void a(float r32, int r33, int r34, long r35, long r37, G.C0113p r39, S.q r40) {
            r11 = r32
            r12 = r34
            r13 = r35
            r15 = r39
            r9 = 1
            r0 = -115871647(0xfffffffff917f061, float:-4.930702E34)
            r15.W(r0)
            r0 = r12 | 6
            r1 = r12 & 48
            if (r1 != 0) goto L21
            boolean r1 = r15.e(r13)
            if (r1 == 0) goto L1e
            r1 = 32
            goto L20
        L1e:
            r1 = 16
        L20:
            r0 = r0 | r1
        L21:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L31
            boolean r1 = r15.c(r11)
            if (r1 == 0) goto L2e
            r1 = 256(0x100, float:3.59E-43)
            goto L30
        L2e:
            r1 = 128(0x80, float:1.8E-43)
        L30:
            r0 = r0 | r1
        L31:
            r1 = r12 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L37
            r0 = r0 | 1024(0x400, float:1.435E-42)
        L37:
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r1 = r0 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r2) goto L51
            boolean r1 = r39.B()
            if (r1 != 0) goto L46
            goto L51
        L46:
            r39.P()
            r7 = r33
            r5 = r37
            r1 = r40
            goto L1de
        L51:
            r39.R()
            r1 = r12 & 1
            if (r1 == 0) goto L6c
            boolean r1 = r39.z()
            if (r1 == 0) goto L5f
            goto L6c
        L5f:
            r39.P()
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
            r22 = r33
            r6 = r37
            r5 = r40
        L6a:
            r4 = r0
            goto L7b
        L6c:
            S.n r1 = S.n.f2860a
            int r2 = D.AbstractC0051c0.f646a
            long r2 = Z.C0218t.f3287f
            r0 = r0 & (-7169(0xffffffffffffe3ff, float:NaN))
            int r4 = D.AbstractC0051c0.f647b
            r5 = r1
            r6 = r2
            r22 = r4
            goto L6a
        L7b:
            r39.q()
            G.T0 r0 = r0.AbstractC0833m0.f6831f
            java.lang.Object r0 = r15.k(r0)
            L0.b r0 = (L0.b) r0
            b0.g r3 = new b0.g
            float r17 = r0.H(r11)
            r18 = 0
            r20 = 0
            r21 = 26
            r16 = r3
            r19 = r22
            r16.<init>(r17, r18, r19, r20, r21)
            m.G r2 = m.AbstractC0455e.j(r39)
            r1 = 0
            java.lang.Integer r16 = java.lang.Integer.valueOf(r1)
            r0 = 5
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            y.s r18 = m.n0.f4863b
            A.s r0 = m.AbstractC0473x.f4932c
            r8 = 6660(0x1a04, float:9.333E-42)
            r10 = 2
            m.m0 r8 = m.AbstractC0455e.l(r8, r1, r0, r10)
            m.C r8 = m.AbstractC0455e.i(r8)
            r21 = 16
            r23 = 0
            r24 = 33208(0x81b8, float:4.6534E-41)
            r9 = r0
            r0 = r2
            r1 = r16
            r26 = r2
            r2 = r17
            r27 = r3
            r3 = r18
            r28 = r4
            r4 = r8
            r8 = r5
            r5 = r23
            r29 = r6
            r6 = r39
            r7 = r24
            r31 = r8
            r8 = r21
            m.D r4 = m.AbstractC0455e.e(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 1332(0x534, float:1.867E-42)
            r8 = 0
            m.m0 r1 = m.AbstractC0455e.l(r0, r8, r9, r10)
            m.C r1 = m.AbstractC0455e.i(r1)
            r2 = 1133445120(0x438f0000, float:286.0)
            r3 = r26
            m.D r7 = m.AbstractC0455e.c(r3, r2, r1, r15)
            m.K r1 = new m.K
            m.J r2 = new m.J
            r2.<init>()
            r2.f4675a = r0
            r5 = 0
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            m.I r6 = r2.a(r6, r8)
            m.s r9 = D.i0.f718j
            r6.f4673b = r9
            r6 = 1133576192(0x43910000, float:290.0)
            java.lang.Float r10 = java.lang.Float.valueOf(r6)
            r8 = 666(0x29a, float:9.33E-43)
            r2.a(r10, r8)
            r1.<init>(r2)
            m.C r1 = m.AbstractC0455e.i(r1)
            m.D r10 = m.AbstractC0455e.c(r3, r6, r1, r15)
            m.K r1 = new m.K
            m.J r2 = new m.J
            r2.<init>()
            r2.f4675a = r0
            java.lang.Float r0 = java.lang.Float.valueOf(r5)
            m.I r0 = r2.a(r0, r8)
            r0.f4673b = r9
            java.lang.Float r0 = java.lang.Float.valueOf(r6)
            int r5 = r2.f4675a
            r2.a(r0, r5)
            r1.<init>(r2)
            m.C r0 = m.AbstractC0455e.i(r1)
            m.D r6 = m.AbstractC0455e.c(r3, r6, r0, r15)
            n.Q r0 = n.Q.f4963g
            java.util.concurrent.atomic.AtomicInteger r1 = x0.j.f7828a
            androidx.compose.ui.semantics.AppendedSemanticsElement r1 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r2 = 1
            r1.<init>(r0, r2)
            r9 = r31
            S.q r0 = r9.i(r1)
            float r1 = D.i0.f713e
            S.q r8 = androidx.compose.foundation.layout.b.o(r0, r1)
            r0 = r29
            boolean r3 = r15.e(r0)
            r5 = r27
            boolean r16 = r15.h(r5)
            r3 = r3 | r16
            boolean r16 = r15.f(r4)
            r3 = r3 | r16
            boolean r16 = r15.f(r10)
            r3 = r3 | r16
            boolean r16 = r15.f(r6)
            r3 = r3 | r16
            boolean r16 = r15.f(r7)
            r3 = r3 | r16
            r29 = r0
            r2 = r28
            r0 = r2 & 896(0x380, float:1.256E-42)
            r1 = 256(0x100, float:3.59E-43)
            if (r0 != r1) goto L18b
            r1 = 1
            goto L18c
        L18b:
            r1 = 0
        L18c:
            r0 = r3 | r1
            r1 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r3 = 32
            if (r1 <= r3) goto L19c
            boolean r1 = r15.e(r13)
            if (r1 != 0) goto L1a0
        L19c:
            r1 = r2 & 48
            if (r1 != r3) goto L1a3
        L1a0:
            r25 = 1
            goto L1a5
        L1a3:
            r25 = 0
        L1a5:
            r0 = r0 | r25
            java.lang.Object r1 = r39.K()
            if (r0 != 0) goto L1b9
            G.W r0 = G.C0105l.f1474a
            if (r1 != r0) goto L1b2
            goto L1b9
        L1b2:
            r12 = r8
            r18 = r9
            r16 = r29
            r13 = 0
            goto L1d3
        L1b9:
            D.d0 r3 = new D.d0
            r16 = r29
            r0 = r3
            r1 = r16
            r11 = r3
            r3 = r5
            r5 = r10
            r12 = r8
            r10 = 0
            r8 = r32
            r18 = r9
            r13 = r10
            r9 = r35
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9)
            r15.e0(r11)
            r1 = r11
        L1d3:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            Y.f.b(r12, r1, r15, r13)
            r5 = r16
            r1 = r18
            r7 = r22
        L1de:
            G.s0 r9 = r39.t()
            if (r9 == 0) goto L1f2
            D.e0 r10 = new D.e0
            r0 = r10
            r2 = r35
            r4 = r32
            r8 = r34
            r0.<init>(r1, r2, r4, r5, r7, r8)
            r9.f1552d = r10
        L1f2:
            return
    }

    public static final void b(float r21, int r22, int r23, long r24, long r26, G.C0113p r28, S.q r29) {
            r8 = r23
            r2 = r24
            r4 = r26
            r0 = r28
            r1 = 1
            r6 = 567589233(0x21d4b971, float:1.4414765E-18)
            r0.W(r6)
            r6 = r8 & 6
            if (r6 != 0) goto L1e
            boolean r6 = r28.f(r29)
            if (r6 == 0) goto L1b
            r6 = 4
            goto L1c
        L1b:
            r6 = 2
        L1c:
            r6 = r6 | r8
            goto L1f
        L1e:
            r6 = r8
        L1f:
            r7 = r8 & 48
            if (r7 != 0) goto L2f
            boolean r7 = r0.e(r2)
            if (r7 == 0) goto L2c
            r7 = 32
            goto L2e
        L2c:
            r7 = 16
        L2e:
            r6 = r6 | r7
        L2f:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L3f
            boolean r7 = r0.e(r4)
            if (r7 == 0) goto L3c
            r7 = 256(0x100, float:3.59E-43)
            goto L3e
        L3c:
            r7 = 128(0x80, float:1.8E-43)
        L3e:
            r6 = r6 | r7
        L3f:
            r6 = r6 | 27648(0x6c00, float:3.8743E-41)
            r7 = r6 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r11) goto L57
            boolean r7 = r28.B()
            if (r7 != 0) goto L4e
            goto L57
        L4e:
            r28.P()
            r7 = r21
            r6 = r22
            goto L1d6
        L57:
            r28.R()
            r7 = r8 & 1
            if (r7 == 0) goto L6d
            boolean r7 = r28.z()
            if (r7 == 0) goto L65
            goto L6d
        L65:
            r28.P()
            r7 = r21
            r20 = r22
            goto L74
        L6d:
            int r7 = D.AbstractC0051c0.f646a
            float r11 = D.AbstractC0051c0.f648c
            r20 = r7
            r7 = r11
        L74:
            r28.q()
            m.G r11 = m.AbstractC0455e.j(r28)
            m.K r12 = new m.K
            m.J r13 = new m.J
            r13.<init>()
            r14 = 1800(0x708, float:2.522E-42)
            r13.f4675a = r14
            r15 = 0
            java.lang.Float r9 = java.lang.Float.valueOf(r15)
            r10 = 0
            m.I r9 = r13.a(r9, r10)
            m.s r10 = D.i0.f714f
            r9.f4673b = r10
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r10 = java.lang.Float.valueOf(r9)
            r1 = 750(0x2ee, float:1.051E-42)
            r13.a(r10, r1)
            r12.<init>(r13)
            m.C r1 = m.AbstractC0455e.i(r12)
            m.D r12 = m.AbstractC0455e.c(r11, r9, r1, r0)
            m.K r1 = new m.K
            m.J r10 = new m.J
            r10.<init>()
            r10.f4675a = r14
            java.lang.Float r13 = java.lang.Float.valueOf(r15)
            r15 = 333(0x14d, float:4.67E-43)
            m.I r13 = r10.a(r13, r15)
            m.s r15 = D.i0.f715g
            r13.f4673b = r15
            java.lang.Float r13 = java.lang.Float.valueOf(r9)
            r15 = 1183(0x49f, float:1.658E-42)
            r10.a(r13, r15)
            r1.<init>(r10)
            m.C r1 = m.AbstractC0455e.i(r1)
            m.D r15 = m.AbstractC0455e.c(r11, r9, r1, r0)
            m.K r1 = new m.K
            m.J r10 = new m.J
            r10.<init>()
            r10.f4675a = r14
            r13 = 0
            java.lang.Float r14 = java.lang.Float.valueOf(r13)
            r13 = 1000(0x3e8, float:1.401E-42)
            m.I r13 = r10.a(r14, r13)
            m.s r14 = D.i0.f716h
            r13.f4673b = r14
            java.lang.Float r13 = java.lang.Float.valueOf(r9)
            r14 = 1567(0x61f, float:2.196E-42)
            r10.a(r13, r14)
            r1.<init>(r10)
            m.C r1 = m.AbstractC0455e.i(r1)
            m.D r1 = m.AbstractC0455e.c(r11, r9, r1, r0)
            m.K r10 = new m.K
            m.J r13 = new m.J
            r13.<init>()
            r14 = 1800(0x708, float:2.522E-42)
            r13.f4675a = r14
            r19 = 0
            java.lang.Float r14 = java.lang.Float.valueOf(r19)
            r9 = 1267(0x4f3, float:1.775E-42)
            m.I r9 = r13.a(r14, r9)
            m.s r14 = D.i0.f717i
            r9.f4673b = r14
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r14 = java.lang.Float.valueOf(r9)
            r9 = 1800(0x708, float:2.522E-42)
            r13.a(r14, r9)
            r10.<init>(r13)
            m.C r9 = m.AbstractC0455e.i(r10)
            r10 = 1065353216(0x3f800000, float:1.0)
            m.D r13 = m.AbstractC0455e.c(r11, r10, r9, r0)
            S.q r9 = D.i0.f710b
            r14 = r29
            S.q r9 = r14.i(r9)
            n.Q r10 = n.Q.f4963g
            java.util.concurrent.atomic.AtomicInteger r11 = x0.j.f7828a
            androidx.compose.ui.semantics.AppendedSemanticsElement r11 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r8 = 1
            r11.<init>(r10, r8)
            S.q r9 = r9.i(r11)
            float r10 = D.i0.f711c
            float r11 = D.i0.f712d
            S.q r11 = androidx.compose.foundation.layout.b.p(r9, r10, r11)
            r9 = r6 & 7168(0x1c00, float:1.0045E-41)
            r10 = 2048(0x800, float:2.87E-42)
            if (r9 != r10) goto L15a
            r9 = r8
            goto L15b
        L15a:
            r9 = 0
        L15b:
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r6
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r10 != r8) goto L165
            r8 = 1
            goto L166
        L165:
            r8 = 0
        L166:
            r8 = r8 | r9
            boolean r9 = r0.f(r12)
            r8 = r8 | r9
            r9 = r6 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r9 <= r10) goto L17a
            boolean r9 = r0.e(r4)
            if (r9 != 0) goto L17e
        L17a:
            r9 = r6 & 384(0x180, float:5.38E-43)
            if (r9 != r10) goto L180
        L17e:
            r9 = 1
            goto L181
        L180:
            r9 = 0
        L181:
            r8 = r8 | r9
            boolean r9 = r0.f(r15)
            r8 = r8 | r9
            r9 = r6 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r10 = 32
            if (r9 <= r10) goto L195
            boolean r9 = r0.e(r2)
            if (r9 != 0) goto L199
        L195:
            r6 = r6 & 48
            if (r6 != r10) goto L19c
        L199:
            r18 = 1
            goto L19e
        L19c:
            r18 = 0
        L19e:
            r6 = r8 | r18
            boolean r8 = r0.f(r1)
            r6 = r6 | r8
            boolean r8 = r0.f(r13)
            r6 = r6 | r8
            java.lang.Object r8 = r28.K()
            if (r6 != 0) goto L1b8
            G.W r6 = G.C0105l.f1474a
            if (r8 != r6) goto L1b5
            goto L1b8
        L1b5:
            r2 = r11
            r6 = 0
            goto L1cf
        L1b8:
            D.h0 r8 = new D.h0
            r9 = r8
            r6 = 0
            r10 = r20
            r2 = r11
            r11 = r7
            r3 = r13
            r13 = r26
            r16 = r24
            r18 = r1
            r19 = r3
            r9.<init>(r10, r11, r12, r13, r15, r16, r18, r19)
            r0.e0(r8)
        L1cf:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            Y.f.b(r2, r8, r0, r6)
            r6 = r20
        L1d6:
            G.s0 r9 = r28.t()
            if (r9 == 0) goto L1ec
            D.e0 r10 = new D.e0
            r0 = r10
            r1 = r29
            r2 = r24
            r4 = r26
            r8 = r23
            r0.<init>(r1, r2, r4, r6, r7, r8)
            r9.f1552d = r10
        L1ec:
            return
    }

    public static final void c(b0.InterfaceC0275d r18, float r19, float r20, long r21, float r23, int r24) {
            long r0 = r18.g()
            float r0 = Y.i.d(r0)
            long r1 = r18.g()
            float r1 = Y.i.b(r1)
            r2 = 2
            float r2 = (float) r2
            float r3 = r1 / r2
            L0.k r4 = r18.getLayoutDirection()
            L0.k r5 = L0.k.f1917d
            r6 = 0
            if (r4 != r5) goto L1f
            r4 = 1
            goto L20
        L1f:
            r4 = r6
        L20:
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L27
            r7 = r19
            goto L29
        L27:
            float r7 = r5 - r20
        L29:
            float r7 = r7 * r0
            if (r4 == 0) goto L2f
            r5 = r20
            goto L31
        L2f:
            float r5 = r5 - r19
        L31:
            float r5 = r5 * r0
            r4 = r24
            boolean r6 = Z.J.p(r4, r6)
            if (r6 != 0) goto L84
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3f
            goto L84
        L3f:
            float r1 = r23 / r2
            float r0 = r0 - r1
            I1.a r2 = new I1.a
            r2.<init>(r1, r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r7)
            java.lang.Comparable r0 = a.AbstractC0220a.w(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r5)
            java.lang.Comparable r1 = a.AbstractC0220a.w(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r2 = r20 - r19
            float r2 = java.lang.Math.abs(r2)
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L99
            long r11 = Y.d.z(r0, r3)
            long r13 = Y.d.z(r1, r3)
            r17 = 480(0x1e0, float:6.73E-43)
            r8 = r18
            r9 = r21
            r15 = r23
            r16 = r24
            b0.InterfaceC0275d.b0(r8, r9, r11, r13, r15, r16, r17)
            goto L99
        L84:
            long r11 = Y.d.z(r7, r3)
            long r13 = Y.d.z(r5, r3)
            r16 = 0
            r17 = 496(0x1f0, float:6.95E-43)
            r8 = r18
            r9 = r21
            r15 = r23
            b0.InterfaceC0275d.b0(r8, r9, r11, r13, r15, r16, r17)
        L99:
            return
    }

    public static final void d(b0.InterfaceC0275d r14, float r15, float r16, long r17, b0.g r19) {
            r0 = 2
            float r0 = (float) r0
            r11 = r19
            float r1 = r11.f3759b
            float r1 = r1 / r0
            long r2 = r14.g()
            float r2 = Y.i.d(r2)
            float r0 = r0 * r1
            float r2 = r2 - r0
            long r6 = Y.d.z(r1, r1)
            long r8 = Y.d.E(r2, r2)
            r10 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            r13 = 3
            r1 = r14
            r2 = r17
            r4 = r15
            r5 = r16
            r11 = r19
            r1.T(r2, r4, r5, r6, r8, r10, r11, r12, r13)
            return
    }
}
