package m;
/* renamed from: m.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0468s implements m.InterfaceC0472w {

    /* renamed from: a  reason: collision with root package name */
    public final float f4896a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4897b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4898c;

    /* renamed from: d  reason: collision with root package name */
    public final float f4899d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4900e;

    public C0468s(float r23, float r24, float r25) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r22.<init>()
            r0.f4896a = r1
            r0.f4897b = r2
            r0.f4898c = r3
            boolean r4 = java.lang.Float.isNaN(r23)
            if (r4 != 0) goto Lf0
            boolean r4 = java.lang.Float.isNaN(r24)
            if (r4 != 0) goto Lf0
            boolean r4 = java.lang.Float.isNaN(r25)
            if (r4 != 0) goto Lf0
            r4 = 1065353216(0x3f800000, float:1.0)
            boolean r5 = java.lang.Float.isNaN(r4)
            if (r5 != 0) goto Lf0
            r1 = 5
            float[] r1 = new float[r1]
            r3 = 0
            float r5 = r2 - r3
            r6 = 1077936128(0x40400000, float:3.0)
            float r5 = r5 * r6
            float r7 = r4 - r2
            float r7 = r7 * r6
            double r8 = (double) r5
            double r10 = (double) r7
            double r12 = (double) r3
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r16 = r10 * r14
            double r18 = r8 - r16
            double r18 = r18 + r12
            r20 = 0
            int r20 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            r6 = 0
            if (r20 != 0) goto L5c
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 != 0) goto L4f
            r8 = r6
            goto L90
        L4f:
            double r8 = r16 - r12
            double r12 = r12 * r14
            double r16 = r16 - r12
            double r8 = r8 / r16
            float r8 = (float) r8
            int r8 = Z.J.F(r8, r1, r6)
            goto L90
        L5c:
            double r14 = r10 * r10
            double r12 = r12 * r8
            double r14 = r14 - r12
            double r12 = java.lang.Math.sqrt(r14)
            double r12 = -r12
            double r8 = -r8
            double r8 = r8 + r10
            double r10 = r12 + r8
            double r10 = -r10
            double r10 = r10 / r18
            float r10 = (float) r10
            int r10 = Z.J.F(r10, r1, r6)
            double r12 = r12 - r8
            double r12 = r12 / r18
            float r8 = (float) r12
            int r8 = Z.J.F(r8, r1, r10)
            int r8 = r8 + r10
            r9 = 1
            if (r8 <= r9) goto L90
            r10 = r1[r6]
            r11 = r1[r9]
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 <= 0) goto L8a
            r1[r6] = r11
            r1[r9] = r10
            goto L90
        L8a:
            int r9 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r9 != 0) goto L90
            int r8 = r8 + (-1)
        L90:
            float r9 = r7 - r5
            r10 = 1073741824(0x40000000, float:2.0)
            float r9 = r9 * r10
            float r7 = r3 - r7
            float r7 = r7 * r10
            float r11 = -r9
            float r7 = r7 - r9
            float r11 = r11 / r7
            int r7 = Z.J.F(r11, r1, r8)
            int r7 = r7 + r8
            float r8 = java.lang.Math.min(r3, r4)
            float r9 = java.lang.Math.max(r3, r4)
        La8:
            if (r6 >= r7) goto Lca
            r11 = r1[r6]
            float r12 = r2 - r4
            r13 = 1077936128(0x40400000, float:3.0)
            float r12 = r12 * r13
            float r12 = r12 + r4
            float r12 = r12 - r3
            float r14 = r2 * r10
            float r14 = r4 - r14
            float r14 = r14 + r3
            float r14 = r14 * r13
            float r12 = r12 * r11
            float r12 = r12 + r14
            float r12 = r12 * r11
            float r12 = r12 + r5
            float r12 = r12 * r11
            float r12 = r12 + r3
            float r8 = java.lang.Math.min(r8, r12)
            float r9 = java.lang.Math.max(r9, r12)
            int r6 = r6 + 1
            goto La8
        Lca:
            int r1 = java.lang.Float.floatToRawIntBits(r8)
            long r1 = (long) r1
            int r3 = java.lang.Float.floatToRawIntBits(r9)
            long r3 = (long) r3
            r5 = 32
            long r1 = r1 << r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            long r1 = r1 | r3
            long r3 = r1 >> r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r0.f4899d = r3
            long r1 = r1 & r6
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r0.f4900e = r1
            return
        Lf0:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = ", "
            r4.append(r1)
            r4.append(r2)
            r4.append(r1)
            r4.append(r3)
            java.lang.String r1 = ", 1.0."
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
    }

    @Override // m.InterfaceC0472w
    public final float a(float r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto L27c
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 >= 0) goto L27c
            float r4 = r2 - r1
            float r5 = r0.f4896a
            float r6 = r5 - r1
            float r7 = r0.f4898c
            float r8 = r7 - r1
            float r9 = r3 - r1
            double r10 = (double) r4
            double r12 = (double) r6
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r12 = r12 * r14
            double r12 = r10 - r12
            double r14 = (double) r8
            double r12 = r12 + r14
            r14 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r12 = r12 * r14
            float r3 = r6 - r4
            double r2 = (double) r3
            double r2 = r2 * r14
            float r4 = -r4
            double r14 = (double) r4
            float r6 = r6 - r8
            r4 = r7
            double r6 = (double) r6
            r18 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r6 = r6 * r18
            double r6 = r6 + r14
            double r8 = (double) r9
            double r6 = r6 + r8
            r8 = 0
            double r14 = r6 - r8
            double r14 = java.lang.Math.abs(r14)
            r20 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r14 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            r15 = 1073741824(0x40000000, float:2.0)
            r22 = 1065353223(0x3f800007, float:1.0000008)
            r23 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            r24 = 2143289344(0x7fc00000, float:NaN)
            if (r14 >= 0) goto Ld7
            double r6 = r12 - r8
            double r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 >= 0) goto L88
            double r6 = r2 - r8
            double r6 = java.lang.Math.abs(r6)
            int r6 = (r6 > r20 ? 1 : (r6 == r20 ? 0 : -1))
            if (r6 >= 0) goto L67
            goto L224
        L67:
            double r6 = -r10
            double r6 = r6 / r2
            float r2 = (float) r6
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto L78
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 < 0) goto L75
        L73:
            r2 = 0
            goto L84
        L75:
            r2 = r24
            goto L84
        L78:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L84
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 > 0) goto L75
        L82:
            r2 = 1065353216(0x3f800000, float:1.0)
        L84:
            r24 = r2
            goto L224
        L88:
            double r6 = r2 * r2
            r8 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r8 = r8 * r12
            double r8 = r8 * r10
            double r6 = r6 - r8
            double r6 = java.lang.Math.sqrt(r6)
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r12 = r12 * r8
            double r8 = r6 - r2
            double r8 = r8 / r12
            float r8 = (float) r8
            r9 = 0
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 >= 0) goto La8
            int r8 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r8 < 0) goto La5
            r8 = 0
            goto Lb4
        La5:
            r8 = r24
            goto Lb4
        La8:
            r9 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 <= 0) goto Lb4
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 > 0) goto La5
            r8 = 1065353216(0x3f800000, float:1.0)
        Lb4:
            boolean r9 = java.lang.Float.isNaN(r8)
            if (r9 != 0) goto Lbe
        Lba:
            r24 = r8
            goto L224
        Lbe:
            double r2 = -r2
            double r2 = r2 - r6
            double r2 = r2 / r12
            float r2 = (float) r2
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto Lcc
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 < 0) goto L75
            goto L73
        Lcc:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L84
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 > 0) goto L75
            goto L82
        Ld7:
            double r12 = r12 / r6
            double r2 = r2 / r6
            double r10 = r10 / r6
            r6 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r20 = r2 * r6
            double r6 = r12 * r12
            double r20 = r20 - r6
            r6 = 4621256167635550208(0x4022000000000000, double:9.0)
            double r20 = r20 / r6
            r16 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r16 = r16 * r12
            double r16 = r16 * r12
            double r16 = r16 * r12
            double r6 = r6 * r12
            double r6 = r6 * r2
            double r16 = r16 - r6
            r2 = 4628293042053316608(0x403b000000000000, double:27.0)
            double r10 = r10 * r2
            double r10 = r10 + r16
            r2 = 4632796641680687104(0x404b000000000000, double:54.0)
            double r10 = r10 / r2
            double r2 = r10 * r10
            double r6 = r20 * r20
            double r6 = r6 * r20
            double r2 = r2 + r6
            r16 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r12 = r12 / r16
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L1af
            double r2 = -r6
            double r2 = java.lang.Math.sqrt(r2)
            double r6 = -r10
            double r6 = r6 / r2
            r8 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L117
            r6 = r8
        L117:
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 <= 0) goto L11e
            r6 = r8
        L11e:
            double r6 = java.lang.Math.acos(r6)
            float r2 = (float) r2
            float r2 = F1.a.G(r2)
            float r2 = r2 * r15
            double r2 = (double) r2
            r8 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r10 = r6 / r8
            double r8 = java.lang.Math.cos(r10)
            double r8 = r8 * r2
            double r8 = r8 - r12
            float r8 = (float) r8
            r9 = 0
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 >= 0) goto L142
            int r8 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r8 < 0) goto L13f
            r8 = 0
            goto L14e
        L13f:
            r8 = r24
            goto L14e
        L142:
            r9 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 <= 0) goto L14e
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 > 0) goto L13f
            r8 = 1065353216(0x3f800000, float:1.0)
        L14e:
            boolean r9 = java.lang.Float.isNaN(r8)
            if (r9 != 0) goto L156
            goto Lba
        L156:
            r8 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r8 = r8 + r6
            r10 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r8 = r8 / r10
            double r8 = java.lang.Math.cos(r8)
            double r8 = r8 * r2
            double r8 = r8 - r12
            float r8 = (float) r8
            r9 = 0
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 >= 0) goto L174
            int r8 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r8 < 0) goto L171
            r8 = 0
            goto L180
        L171:
            r8 = r24
            goto L180
        L174:
            r9 = 1065353216(0x3f800000, float:1.0)
            int r10 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r10 <= 0) goto L180
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 > 0) goto L171
            r8 = 1065353216(0x3f800000, float:1.0)
        L180:
            boolean r9 = java.lang.Float.isNaN(r8)
            if (r9 != 0) goto L188
            goto Lba
        L188:
            r8 = 4623263855806786840(0x402921fb54442d18, double:12.566370614359172)
            double r6 = r6 + r8
            r8 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r6 = r6 / r8
            double r6 = java.lang.Math.cos(r6)
            double r6 = r6 * r2
            double r6 = r6 - r12
            float r2 = (float) r6
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto L1a3
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 < 0) goto L75
            goto L73
        L1a3:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L84
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 > 0) goto L75
            goto L82
        L1af:
            if (r8 != 0) goto L1f7
            float r2 = (float) r10
            float r2 = F1.a.G(r2)
            float r2 = -r2
            float r3 = r2 * r15
            float r6 = (float) r12
            float r3 = r3 - r6
            r7 = 0
            int r8 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r8 >= 0) goto L1c9
            int r3 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
            if (r3 < 0) goto L1c6
            r3 = 0
            goto L1d5
        L1c6:
            r3 = r24
            goto L1d5
        L1c9:
            r7 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r8 <= 0) goto L1d5
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 > 0) goto L1c6
            r3 = 1065353216(0x3f800000, float:1.0)
        L1d5:
            boolean r7 = java.lang.Float.isNaN(r3)
            if (r7 != 0) goto L1de
            r24 = r3
            goto L224
        L1de:
            float r2 = -r2
            float r2 = r2 - r6
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto L1eb
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 < 0) goto L75
            goto L73
        L1eb:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L84
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 > 0) goto L75
            goto L82
        L1f7:
            double r2 = java.lang.Math.sqrt(r2)
            double r6 = -r10
            double r6 = r6 + r2
            float r6 = (float) r6
            float r6 = F1.a.G(r6)
            double r10 = r10 + r2
            float r2 = (float) r10
            float r2 = F1.a.G(r2)
            float r6 = r6 - r2
            double r2 = (double) r6
            double r2 = r2 - r12
            float r2 = (float) r2
            r3 = 0
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 >= 0) goto L218
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 < 0) goto L75
            r2 = r3
            goto L84
        L218:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L84
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 > 0) goto L75
            goto L82
        L224:
            boolean r2 = java.lang.Float.isNaN(r24)
            float r3 = r0.f4897b
            if (r2 != 0) goto L252
            r1 = 1051372203(0x3eaaaaab, float:0.33333334)
            r2 = 1065353216(0x3f800000, float:1.0)
            float r4 = r3 - r2
            float r4 = r4 + r1
            float r15 = r15 * r3
            float r1 = r2 - r15
            float r4 = r4 * r24
            float r4 = r4 + r1
            float r4 = r4 * r24
            float r4 = r4 + r3
            r1 = 1077936128(0x40400000, float:3.0)
            float r4 = r4 * r1
            float r4 = r4 * r24
            float r1 = r0.f4899d
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto L249
            r4 = r1
        L249:
            float r1 = r0.f4900e
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L250
            goto L27c
        L250:
            r1 = r4
            goto L27c
        L252:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "The cubic curve with parameters ("
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = ", "
            r6.append(r5)
            r6.append(r3)
            r6.append(r5)
            r6.append(r4)
            java.lang.String r3 = ", 1.0) has no solution at "
            r6.append(r3)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            r2.<init>(r1)
            throw r2
        L27c:
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof m.C0468s
            if (r0 == 0) goto L20
            m.s r3 = (m.C0468s) r3
            float r0 = r3.f4896a
            float r1 = r2.f4896a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L20
            float r0 = r2.f4897b
            float r1 = r3.f4897b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            float r0 = r2.f4898c
            float r3 = r3.f4898c
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L20
            r3 = 1
            goto L21
        L20:
            r3 = 0
        L21:
            return r3
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f4896a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4897b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4898c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CubicBezierEasing(a="
            r0.<init>(r1)
            float r1 = r2.f4896a
            r0.append(r1)
            java.lang.String r1 = ", b="
            r0.append(r1)
            float r1 = r2.f4897b
            r0.append(r1)
            java.lang.String r1 = ", c="
            r0.append(r1)
            float r1 = r2.f4898c
            r0.append(r1)
            java.lang.String r1 = ", d=1.0)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
