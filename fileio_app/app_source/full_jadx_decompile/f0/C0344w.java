package f0;
/* renamed from: f0.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0344w extends f0.AbstractC0342u {

    /* renamed from: b  reason: collision with root package name */
    public final f0.C0323b f4142b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.String f4143c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4144d;

    /* renamed from: e  reason: collision with root package name */
    public final f0.C0322a f4145e;

    /* renamed from: f  reason: collision with root package name */
    public D1.j f4146f;

    /* renamed from: g  reason: collision with root package name */
    public final G.C0102j0 f4147g;

    /* renamed from: h  reason: collision with root package name */
    public Z.C0211l f4148h;

    /* renamed from: i  reason: collision with root package name */
    public final G.C0102j0 f4149i;

    /* renamed from: j  reason: collision with root package name */
    public long f4150j;

    /* renamed from: k  reason: collision with root package name */
    public float f4151k;

    /* renamed from: l  reason: collision with root package name */
    public float f4152l;

    /* renamed from: m  reason: collision with root package name */
    public final f0.C0343v f4153m;

    public C0344w(f0.C0323b r4) {
            r3 = this;
            r3.<init>()
            r3.f4142b = r4
            f0.v r0 = new f0.v
            r1 = 0
            r0.<init>(r3, r1)
            r4.f4041i = r0
            java.lang.String r4 = ""
            r3.f4143c = r4
            r4 = 1
            r3.f4144d = r4
            f0.a r4 = new f0.a
            r4.<init>()
            r3.f4145e = r4
            f0.f r4 = f0.C0327f.f4086g
            r3.f4146f = r4
            G.W r4 = G.W.f1429i
            r0 = 0
            G.j0 r0 = G.C0089d.J(r0, r4)
            r3.f4147g = r0
            Y.i r0 = new Y.i
            r1 = 0
            r0.<init>(r1)
            G.j0 r4 = G.C0089d.J(r0, r4)
            r3.f4149i = r4
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r3.f4150j = r0
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f4151k = r4
            r3.f4152l = r4
            f0.v r4 = new f0.v
            r0 = 1
            r4.<init>(r3, r0)
            r3.f4153m = r4
            return
    }

    @Override // f0.AbstractC0342u
    public final void a(b0.InterfaceC0275d r3) {
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r2.e(r3, r0, r1)
            return
    }

    public final void e(b0.InterfaceC0275d r34, float r35, Z.C0211l r36) {
            r33 = this;
            r0 = r33
            r1 = r36
            r2 = 32
            r3 = 3
            r5 = 1
            f0.b r6 = r0.f4142b
            boolean r7 = r6.f4036d
            r8 = 5
            G.j0 r9 = r0.f4147g
            if (r7 == 0) goto L49
            long r10 = r6.f4037e
            r12 = 16
            int r7 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r7 == 0) goto L49
            java.lang.Object r7 = r9.getValue()
            Z.l r7 = (Z.C0211l) r7
            int r10 = f0.AbstractC0346y.f4164a
            if (r7 == 0) goto L32
            int r7 = r7.f3277c
            boolean r10 = Z.J.m(r7, r8)
            if (r10 != 0) goto L34
            boolean r7 = Z.J.m(r7, r3)
            if (r7 == 0) goto L49
            goto L34
        L32:
            if (r7 != 0) goto L49
        L34:
            if (r1 == 0) goto L45
            int r7 = r1.f3277c
            boolean r10 = Z.J.m(r7, r8)
            if (r10 != 0) goto L47
            boolean r7 = Z.J.m(r7, r3)
            if (r7 == 0) goto L49
            goto L47
        L45:
            if (r1 != 0) goto L49
        L47:
            r7 = r5
            goto L4a
        L49:
            r7 = 0
        L4a:
            boolean r10 = r0.f4144d
            f0.a r12 = r0.f4145e
            if (r10 != 0) goto L9c
            long r13 = r0.f4150j
            long r3 = r34.g()
            boolean r3 = Y.i.a(r13, r3)
            if (r3 == 0) goto L9c
            A.Z r3 = r12.f4029a
            if (r3 == 0) goto L91
            java.lang.Object r3 = r3.f81e
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ALPHA_8
            if (r3 != r4) goto L6e
            r3 = r5
            goto L92
        L6e:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.RGB_565
            if (r3 != r4) goto L74
            r3 = 2
            goto L92
        L74:
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_4444
            if (r3 != r4) goto L79
            goto L91
        L79:
            int r4 = android.os.Build.VERSION.SDK_INT
            r13 = 26
            if (r4 < r13) goto L87
            android.graphics.Bitmap$Config r14 = A0.AbstractC0036h.a()
            if (r3 != r14) goto L87
            r3 = 3
            goto L92
        L87:
            if (r4 < r13) goto L91
            android.graphics.Bitmap$Config r4 = A0.AbstractC0036h.w()
            if (r3 != r4) goto L91
            r3 = 4
            goto L92
        L91:
            r3 = 0
        L92:
            boolean r3 = Z.J.o(r7, r3)
            if (r3 != 0) goto L99
            goto L9c
        L99:
            r10 = r12
            goto L1b2
        L9c:
            boolean r3 = Z.J.o(r7, r5)
            if (r3 == 0) goto Lc4
            long r3 = r6.f4037e
            Z.l r5 = new Z.l
            int r6 = android.os.Build.VERSION.SDK_INT
            r10 = 29
            if (r6 < r10) goto Lb3
            Z.m r6 = Z.C0212m.f3278a
            android.graphics.BlendModeColorFilter r6 = r6.a(r3, r8)
            goto Lc0
        Lb3:
            android.graphics.PorterDuffColorFilter r6 = new android.graphics.PorterDuffColorFilter
            int r10 = Z.J.B(r3)
            android.graphics.PorterDuff$Mode r13 = Z.J.E(r8)
            r6.<init>(r10, r13)
        Lc0:
            r5.<init>(r3, r8, r6)
            goto Lc5
        Lc4:
            r5 = 0
        Lc5:
            r0.f4148h = r5
            long r3 = r34.g()
            float r3 = Y.i.d(r3)
            G.j0 r4 = r0.f4149i
            java.lang.Object r5 = r4.getValue()
            Y.i r5 = (Y.i) r5
            long r5 = r5.f3111a
            float r5 = Y.i.d(r5)
            float r3 = r3 / r5
            r0.f4151k = r3
            long r5 = r34.g()
            float r3 = Y.i.b(r5)
            java.lang.Object r4 = r4.getValue()
            Y.i r4 = (Y.i) r4
            long r4 = r4.f3111a
            float r4 = Y.i.b(r4)
            float r3 = r3 / r4
            r0.f4152l = r3
            long r3 = r34.g()
            float r3 = Y.i.d(r3)
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            long r4 = r34.g()
            float r4 = Y.i.b(r4)
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            long r3 = i0.c.c(r3, r4)
            L0.k r5 = r34.getLayoutDirection()
            A.Z r6 = r12.f4029a
            Z.c r8 = r12.f4030b
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r6 == 0) goto L14d
            if (r8 == 0) goto L14d
            r15 = r12
            long r11 = r3 >> r2
            int r11 = (int) r11
            java.lang.Object r12 = r6.f81e
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            int r10 = r12.getWidth()
            if (r11 > r10) goto L14b
            long r10 = r3 & r13
            int r10 = (int) r10
            int r11 = r12.getHeight()
            if (r10 > r11) goto L14b
            r10 = r15
            int r11 = r10.f4032d
            boolean r11 = Z.J.o(r11, r7)
            if (r11 != 0) goto L162
            goto L14e
        L14b:
            r10 = r15
            goto L14e
        L14d:
            r10 = r12
        L14e:
            long r11 = r3 >> r2
            int r6 = (int) r11
            long r11 = r3 & r13
            int r8 = (int) r11
            A.Z r6 = Z.J.f(r6, r8, r7)
            Z.c r8 = Z.J.a(r6)
            r10.f4029a = r6
            r10.f4030b = r8
            r10.f4032d = r7
        L162:
            r10.f4031c = r3
            long r3 = i0.c.I(r3)
            b0.b r7 = r10.f4033e
            b0.a r11 = r7.f3753d
            L0.b r12 = r11.f3749a
            L0.k r13 = r11.f3750b
            Z.p r14 = r11.f3751c
            r16 = r3
            long r2 = r11.f3752d
            r4 = r34
            r11.f3749a = r4
            r11.f3750b = r5
            r11.f3751c = r8
            r4 = r16
            r11.f3752d = r4
            r8.h()
            long r17 = Z.C0218t.f3283b
            r21 = 62
            r19 = 0
            r16 = r7
            b0.InterfaceC0275d.K(r16, r17, r19, r21)
            f0.v r4 = r0.f4153m
            r4.invoke(r7)
            r8.b()
            b0.a r4 = r7.f3753d
            r4.f3749a = r12
            r4.f3750b = r13
            r4.f3751c = r14
            r4.f3752d = r2
            java.lang.Object r2 = r6.f81e
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r2.prepareToDraw()
            r2 = 0
            r0.f4144d = r2
            long r2 = r34.g()
            r0.f4150j = r2
        L1b2:
            if (r1 == 0) goto L1b7
        L1b4:
            r30 = r1
            goto L1c9
        L1b7:
            java.lang.Object r1 = r9.getValue()
            Z.l r1 = (Z.C0211l) r1
            if (r1 == 0) goto L1c6
            java.lang.Object r1 = r9.getValue()
            Z.l r1 = (Z.C0211l) r1
            goto L1b4
        L1c6:
            Z.l r1 = r0.f4148h
            goto L1b4
        L1c9:
            A.Z r1 = r10.f4029a
            if (r1 == 0) goto L1f3
            long r2 = r10.f4031c
            r4 = 858(0x35a, float:1.202E-42)
            r5 = 32
            r4 = r4 & r5
            if (r4 == 0) goto L1db
            r4 = 1065353216(0x3f800000, float:1.0)
            r28 = r4
            goto L1dd
        L1db:
            r28 = r35
        L1dd:
            b0.f r29 = b0.C0277f.f3758b
            r32 = 1
            r20 = 0
            r24 = 0
            r31 = 3
            r18 = r34
            r19 = r1
            r22 = r2
            r26 = r2
            r18.j0(r19, r20, r22, r24, r26, r28, r29, r30, r31, r32)
            return
        L1f3:
            java.lang.String r1 = "drawCachedImage must be invoked first before attempting to draw the result into another destination"
            Y.h.I(r1)
            r1 = 0
            throw r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Params: \tname: "
            r0.<init>(r1)
            java.lang.String r1 = r4.f4143c
            r0.append(r1)
            java.lang.String r1 = "\n\tviewportWidth: "
            r0.append(r1)
            G.j0 r1 = r4.f4149i
            java.lang.Object r2 = r1.getValue()
            Y.i r2 = (Y.i) r2
            long r2 = r2.f3111a
            float r2 = Y.i.d(r2)
            r0.append(r2)
            java.lang.String r2 = "\n\tviewportHeight: "
            r0.append(r2)
            java.lang.Object r1 = r1.getValue()
            Y.i r1 = (Y.i) r1
            long r1 = r1.f3111a
            float r1 = Y.i.b(r1)
            r0.append(r1)
            java.lang.String r1 = "\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r0, r1)
            return r0
    }
}
