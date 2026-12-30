package F1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a implements B0.e {

    /* renamed from: d  reason: collision with root package name */
    public static f0.C0326e f1294d = null;

    /* renamed from: e  reason: collision with root package name */
    public static f0.C0326e f1295e = null;

    /* renamed from: f  reason: collision with root package name */
    public static f0.C0326e f1296f = null;

    /* renamed from: g  reason: collision with root package name */
    public static f0.C0326e f1297g = null;

    /* renamed from: h  reason: collision with root package name */
    public static f0.C0326e f1298h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final int f1299i = 66305;

    public static android.os.Handler A(android.os.Looper r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Lb
            android.os.Handler r4 = Q0.f.a(r4)
            return r4
        Lb:
            java.lang.Class<android.os.Handler> r0 = android.os.Handler.class
            java.lang.Class<android.os.Looper> r1 = android.os.Looper.class
            java.lang.Class<android.os.Handler$Callback> r2 = android.os.Handler.Callback.class
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            java.lang.Class[] r1 = new java.lang.Class[]{r1, r2, r3}     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            r2 = 0
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r2, r1}     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            android.os.Handler r0 = (android.os.Handler) r0     // Catch: java.lang.reflect.InvocationTargetException -> L29 java.lang.NoSuchMethodException -> L2b java.lang.InstantiationException -> L2d java.lang.IllegalAccessException -> L2f
            return r0
        L29:
            r4 = move-exception
            goto L31
        L2b:
            r0 = move-exception
            goto L49
        L2d:
            r0 = move-exception
            goto L49
        L2f:
            r0 = move-exception
            goto L49
        L31:
            java.lang.Throwable r4 = r4.getCause()
            boolean r0 = r4 instanceof java.lang.RuntimeException
            if (r0 != 0) goto L46
            boolean r0 = r4 instanceof java.lang.Error
            if (r0 == 0) goto L40
            java.lang.Error r4 = (java.lang.Error) r4
            throw r4
        L40:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r4)
            throw r0
        L46:
            java.lang.RuntimeException r4 = (java.lang.RuntimeException) r4
            throw r4
        L49:
            java.lang.String r1 = "HandlerCompat"
            java.lang.String r2 = "Unable to invoke Handler(Looper, Callback, boolean) constructor"
            android.util.Log.w(r1, r2, r0)
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r4)
            return r0
    }

    public static final long B(int r8, int r9, int r10, int r11) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r11 != r0) goto L7
            r1 = r10
            goto L8
        L7:
            r1 = r11
        L8:
            int r2 = o(r1)
            if (r9 != r0) goto L10
            r0 = r8
            goto L11
        L10:
            r0 = r9
        L11:
            int r3 = o(r0)
            int r2 = r2 + r3
            r4 = 31
            if (r2 > r4) goto L5d
            r0 = 1
            int r9 = r9 + r0
            int r1 = r9 >> 31
            int r1 = ~r1
            r9 = r9 & r1
            int r11 = r11 + r0
            int r1 = r11 >> 31
            int r1 = ~r1
            r11 = r11 & r1
            r1 = 13
            r2 = 3
            r4 = 0
            r5 = 2
            if (r3 == r1) goto L3e
            r1 = 18
            if (r3 == r1) goto L3d
            r1 = 15
            if (r3 == r1) goto L3b
            r1 = 16
            if (r3 == r1) goto L39
            goto L3e
        L39:
            r4 = r5
            goto L3e
        L3b:
            r4 = r0
            goto L3e
        L3d:
            r4 = r2
        L3e:
            r1 = r4 & 1
            int r1 = r1 << r0
            r3 = r4 & 2
            int r0 = r3 >> 1
            int r0 = r0 * r2
            int r0 = r0 + r1
            int r1 = r0 + 15
            int r0 = r0 + 46
            long r2 = (long) r4
            long r6 = (long) r8
            long r4 = r6 << r5
            long r2 = r2 | r4
            long r8 = (long) r9
            r4 = 33
            long r8 = r8 << r4
            long r8 = r8 | r2
            long r2 = (long) r10
            long r1 = r2 << r1
            long r8 = r8 | r1
            long r10 = (long) r11
            long r10 = r10 << r0
            long r8 = r8 | r10
            return r8
        L5d:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Can't represent a width of "
            r9.<init>(r10)
            r9.append(r0)
            java.lang.String r10 = " and height of "
            r9.append(r10)
            r9.append(r1)
            java.lang.String r10 = " in Constraints"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
    }

    public static final E0.f C(android.content.Context r4) {
            E0.f r0 = new E0.f
            E0.a r1 = new E0.a
            r2 = 0
            r1.<init>(r2)
            r4.getApplicationContext()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L18
            E0.m r2 = E0.m.f997a
            int r4 = r2.a(r4)
            goto L19
        L18:
            r4 = 0
        L19:
            E0.b r2 = new E0.b
            r2.<init>(r4)
            r0.<init>(r1, r2)
            return r0
    }

    public static final A.Z D(W.c r20, float r21) {
            r0 = r20
            r3 = r21
            double r1 = (double) r3
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            int r1 = r1 * 2
            A.Z r2 = a.AbstractC0220a.f3314a
            Z.c r4 = a.AbstractC0220a.f3315b
            b0.b r5 = a.AbstractC0220a.f3316c
            if (r2 == 0) goto L2b
            if (r4 == 0) goto L2b
            java.lang.Object r6 = r2.f81e
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            int r7 = r6.getWidth()
            if (r1 > r7) goto L2b
            int r6 = r6.getHeight()
            if (r1 <= r6) goto L28
            goto L2b
        L28:
            r7 = r2
            r8 = r4
            goto L39
        L2b:
            r2 = 1
            A.Z r2 = Z.J.f(r1, r1, r2)
            a.AbstractC0220a.f3314a = r2
            Z.c r4 = Z.J.a(r2)
            a.AbstractC0220a.f3315b = r4
            goto L28
        L39:
            if (r5 != 0) goto L43
            b0.b r1 = new b0.b
            r1.<init>()
            a.AbstractC0220a.f3316c = r1
            goto L44
        L43:
            r1 = r5
        L44:
            W.a r2 = r0.f3011d
            L0.k r2 = r2.getLayoutDirection()
            java.lang.Object r4 = r7.f81e
            android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
            int r5 = r4.getWidth()
            float r5 = (float) r5
            int r4 = r4.getHeight()
            float r4 = (float) r4
            long r4 = Y.d.E(r5, r4)
            b0.a r15 = r1.f3753d
            L0.b r6 = r15.f3749a
            L0.k r14 = r15.f3750b
            Z.p r12 = r15.f3751c
            long r10 = r15.f3752d
            r15.f3749a = r0
            r15.f3750b = r2
            r15.f3751c = r8
            r15.f3752d = r4
            r8.h()
            long r4 = Z.C0218t.f3283b
            long r16 = r1.g()
            r0 = 58
            r9 = r1
            r18 = r10
            r10 = r4
            r4 = r12
            r12 = r16
            r5 = r14
            r14 = r0
            b0.InterfaceC0275d.K(r9, r10, r12, r14)
            r16 = 4278190080(0xff000000, double:2.113706745E-314)
            long r10 = Z.J.d(r16)
            long r12 = Y.d.E(r3, r3)
            r14 = 120(0x78, float:1.68E-43)
            b0.InterfaceC0275d.K(r9, r10, r12, r14)
            long r9 = Z.J.d(r16)
            long r11 = Y.d.z(r3, r3)
            r13 = 120(0x78, float:1.68E-43)
            r0 = r1
            r1 = r9
            r3 = r21
            r10 = r4
            r9 = r5
            r4 = r11
            r11 = r6
            r6 = r13
            b0.InterfaceC0275d.Y(r0, r1, r3, r4, r6)
            r8.b()
            r15.f3749a = r11
            r15.f3750b = r9
            r15.f3751c = r10
            r0 = r18
            r15.f3752d = r0
            return r7
    }

    public static final boolean E(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean F(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final float G(float r4) {
            int r0 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r0
            r2 = 8589934591(0x1ffffffff, double:4.2439915814E-314)
            long r0 = r0 & r2
            r2 = 3
            long r2 = (long) r2
            long r0 = r0 / r2
            int r0 = (int) r0
            r1 = 709952852(0x2a510554, float:1.8564778E-13)
            int r0 = r0 + r1
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r0 * r0
            float r1 = r4 / r1
            float r1 = r0 - r1
            r2 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r1 = r1 * r2
            float r0 = r0 - r1
            float r1 = r0 * r0
            float r4 = r4 / r1
            float r4 = r0 - r4
            float r4 = r4 * r2
            float r0 = r0 - r4
            return r0
    }

    public static final f0.C0326e H() {
            f0.e r0 = F1.a.f1294d
            if (r0 == 0) goto L5
            return r0
        L5:
            f0.d r0 = new f0.d
            java.lang.String r1 = "Rounded.ArrowForward"
            r0.<init>(r1)
            int r1 = f0.AbstractC0346y.f4164a
            Z.Q r1 = new Z.Q
            long r2 = Z.C0218t.f3283b
            r1.<init>(r2)
            G.R0 r2 = new G.R0
            r3 = 1
            r2.<init>(r3)
            r3 = 1084227584(0x40a00000, float:5.0)
            r4 = 1095761920(0x41500000, float:13.0)
            r2.h(r3, r4)
            r4 = 1093843026(0x4132b852, float:11.17)
            r2.e(r4)
            r4 = -1063507722(0xffffffffc09c28f6, float:-4.88)
            r5 = 1083975926(0x409c28f6, float:4.88)
            r2.g(r4, r5)
            r7 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r8 = 1065604874(0x3f83d70a, float:1.03)
            r5 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r6 = 1053273620(0x3ec7ae14, float:0.39)
            r9 = 0
            r10 = 1068876431(0x3fb5c28f, float:1.42)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r7 = 1065520988(0x3f828f5c, float:1.02)
            r8 = 1053273620(0x3ec7ae14, float:0.39)
            r5 = 1053273620(0x3ec7ae14, float:0.39)
            r9 = 1068792545(0x3fb47ae1, float:1.41)
            r10 = 0
            r4.c(r5, r6, r7, r8, r9, r10)
            r4 = 1087562056(0x40d2e148, float:6.59)
            r5 = -1059921592(0xffffffffc0d2e148, float:-6.59)
            r2.g(r4, r5)
            r7 = 1053273620(0x3ec7ae14, float:0.39)
            r8 = -1081962660(0xffffffffbf828f5c, float:-1.02)
            r5 = 1053273620(0x3ec7ae14, float:0.39)
            r6 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r9 = 0
            r10 = -1078691103(0xffffffffbfb47ae1, float:-1.41)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r4 = -1059942564(0xffffffffc0d28f5c, float:-6.58)
            r5 = -1059900621(0xffffffffc0d33333, float:-6.6)
            r2.g(r4, r5)
            r7 = -1081962660(0xffffffffbf828f5c, float:-1.02)
            r8 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r5 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r9 = -1078691103(0xffffffffbfb47ae1, float:-1.41)
            r10 = 0
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r7 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r8 = 1065520988(0x3f828f5c, float:1.02)
            r6 = 1053273620(0x3ec7ae14, float:0.39)
            r9 = 0
            r10 = 1068792545(0x3fb47ae1, float:1.41)
            r4.c(r5, r6, r7, r8, r9, r10)
            r4 = 1098996777(0x41815c29, float:16.17)
            r5 = 1093664768(0x41300000, float:11.0)
            r2.f(r4, r5)
            r2.d(r3)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = 1055286886(0x3ee66666, float:0.45)
            r5 = -1089680179(0xffffffffbf0ccccd, float:-0.55)
            r6 = 0
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            r10 = 1065353216(0x3f800000, float:1.0)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r3 = 1055286886(0x3ee66666, float:0.45)
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.i(r3, r4, r4, r4)
            r2.a()
            java.util.ArrayList r2 = r2.f1414d
            f0.C0325d.a(r0, r2, r1)
            f0.e r0 = r0.b()
            F1.a.f1294d = r0
            return r0
    }

    public static final f0.C0326e I() {
            f0.e r0 = F1.a.f1295e
            if (r0 == 0) goto L5
            return r0
        L5:
            f0.d r0 = new f0.d
            java.lang.String r1 = "Rounded.Close"
            r0.<init>(r1)
            int r1 = f0.AbstractC0346y.f4164a
            Z.Q r1 = new Z.Q
            long r2 = Z.C0218t.f3283b
            r1.<init>(r2)
            G.R0 r2 = new G.R0
            r3 = 1
            r2.<init>(r3)
            r3 = 1100113510(0x41926666, float:18.3)
            r4 = 1085716562(0x40b6b852, float:5.71)
            r2.h(r3, r4)
            r7 = -1081962660(0xffffffffbf828f5c, float:-1.02)
            r8 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r5 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r6 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r9 = -1078691103(0xffffffffbfb47ae1, float:-1.41)
            r10 = 0
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r3 = 1094713344(0x41400000, float:12.0)
            r11 = 1093234852(0x412970a4, float:10.59)
            r2.f(r3, r11)
            r4 = 1088652575(0x40e3851f, float:7.11)
            r12 = 1085695590(0x40b66666, float:5.7)
            r2.f(r4, r12)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r7 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r8 = 1065520988(0x3f828f5c, float:1.02)
            r6 = 1053273620(0x3ec7ae14, float:0.39)
            r9 = 0
            r10 = 1068792545(0x3fb47ae1, float:1.41)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.f(r11, r3)
            r4 = 1099374264(0x41871eb8, float:16.89)
            r2.f(r12, r4)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r7 = 1065520988(0x3f828f5c, float:1.02)
            r8 = 1053273620(0x3ec7ae14, float:0.39)
            r5 = 1053273620(0x3ec7ae14, float:0.39)
            r9 = 1068792545(0x3fb47ae1, float:1.41)
            r10 = 0
            r4.c(r5, r6, r7, r8, r9, r10)
            r11 = 1096191836(0x41568f5c, float:13.41)
            r2.f(r3, r11)
            r12 = 1083996897(0x409c7ae1, float:4.89)
            r2.g(r12, r12)
            r4.c(r5, r6, r7, r8, r9, r10)
            r7 = 1053273620(0x3ec7ae14, float:0.39)
            r8 = -1081962660(0xffffffffbf828f5c, float:-1.02)
            r6 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r9 = 0
            r10 = -1078691103(0xffffffffbfb47ae1, float:-1.41)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.f(r11, r3)
            r3 = -1063486751(0xffffffffc09c7ae1, float:-4.89)
            r2.g(r12, r3)
            r7 = 1052938076(0x3ec28f5c, float:0.38)
            r5 = 1052938076(0x3ec28f5c, float:0.38)
            r6 = -1094545572(0xffffffffbec28f5c, float:-0.38)
            r10 = -1078774989(0xffffffffbfb33333, float:-1.4)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.a()
            java.util.ArrayList r2 = r2.f1414d
            f0.C0325d.a(r0, r2, r1)
            f0.e r0 = r0.b()
            F1.a.f1295e = r0
            return r0
    }

    public static final f0.C0326e J() {
            f0.e r0 = F1.a.f1296f
            if (r0 == 0) goto L5
            return r0
        L5:
            f0.d r0 = new f0.d
            java.lang.String r1 = "Rounded.Dns"
            r0.<init>(r1)
            int r1 = f0.AbstractC0346y.f4164a
            Z.Q r1 = new Z.Q
            long r2 = Z.C0218t.f3283b
            r1.<init>(r2)
            G.R0 r2 = new G.R0
            r3 = 1
            r2.<init>(r3)
            r3 = 1100480512(0x41980000, float:19.0)
            r4 = 1095761920(0x41500000, float:13.0)
            r2.h(r3, r4)
            r11 = 1084227584(0x40a00000, float:5.0)
            r2.d(r11)
            r7 = -1073741824(0xffffffffc0000000, float:-2.0)
            r8 = 1063675494(0x3f666666, float:0.9)
            r5 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r6 = 0
            r9 = -1073741824(0xffffffffc0000000, float:-2.0)
            r10 = 1073741824(0x40000000, float:2.0)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r12 = 1082130432(0x40800000, float:4.0)
            r2.k(r12)
            r7 = 1063675494(0x3f666666, float:0.9)
            r8 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = 1066192077(0x3f8ccccd, float:1.1)
            r9 = 1073741824(0x40000000, float:2.0)
            r4.c(r5, r6, r7, r8, r9, r10)
            r13 = 1096810496(0x41600000, float:14.0)
            r2.e(r13)
            r7 = 1073741824(0x40000000, float:2.0)
            r8 = -1083808154(0xffffffffbf666666, float:-0.9)
            r5 = 1066192077(0x3f8ccccd, float:1.1)
            r6 = 0
            r10 = -1073741824(0xffffffffc0000000, float:-2.0)
            r4.c(r5, r6, r7, r8, r9, r10)
            r4 = -1065353216(0xffffffffc0800000, float:-4.0)
            r2.k(r4)
            r7 = -1083808154(0xffffffffbf666666, float:-0.9)
            r8 = -1073741824(0xffffffffc0000000, float:-2.0)
            r5 = 0
            r6 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r9 = -1073741824(0xffffffffc0000000, float:-2.0)
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.a()
            r14 = 1088421888(0x40e00000, float:7.0)
            r2.h(r14, r3)
            r7 = -1073741824(0xffffffffc0000000, float:-2.0)
            r8 = -1083808154(0xffffffffbf666666, float:-0.9)
            r5 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r6 = 0
            r4.c(r5, r6, r7, r8, r9, r10)
            r15 = 1063675494(0x3f666666, float:0.9)
            r9 = 1073741824(0x40000000, float:2.0)
            r2.i(r15, r10, r9, r10)
            r2.i(r9, r15, r9, r9)
            r2.i(r8, r9, r10, r9)
            r2.a()
            r4 = 1077936128(0x40400000, float:3.0)
            r2.h(r3, r4)
            r2.d(r11)
            r3 = 1063675494(0x3f666666, float:0.9)
            r16 = -1073741824(0xffffffffc0000000, float:-2.0)
            r17 = 1073741824(0x40000000, float:2.0)
            r4 = r2
            r8 = r3
            r3 = r9
            r9 = r16
            r10 = r17
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.k(r12)
            r7 = 1063675494(0x3f666666, float:0.9)
            r8 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = 1066192077(0x3f8ccccd, float:1.1)
            r9 = 1073741824(0x40000000, float:2.0)
            r10 = 1073741824(0x40000000, float:2.0)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.e(r13)
            r7 = 1073741824(0x40000000, float:2.0)
            r8 = -1083808154(0xffffffffbf666666, float:-0.9)
            r5 = 1066192077(0x3f8ccccd, float:1.1)
            r6 = 0
            r10 = -1073741824(0xffffffffc0000000, float:-2.0)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.j(r11)
            r7 = -1083808154(0xffffffffbf666666, float:-0.9)
            r8 = -1073741824(0xffffffffc0000000, float:-2.0)
            r5 = 0
            r6 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r9 = -1073741824(0xffffffffc0000000, float:-2.0)
            r4.c(r5, r6, r7, r8, r9, r10)
            r2.a()
            r4 = 1091567616(0x41100000, float:9.0)
            r2.h(r14, r4)
            r7 = -1073741824(0xffffffffc0000000, float:-2.0)
            r8 = -1083808154(0xffffffffbf666666, float:-0.9)
            r5 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r6 = 0
            r4 = r2
            r4.c(r5, r6, r7, r8, r9, r10)
            r4 = -1073741824(0xffffffffc0000000, float:-2.0)
            r2.i(r15, r4, r3, r4)
            r2.i(r3, r15, r3, r3)
            r5 = -1083808154(0xffffffffbf666666, float:-0.9)
            r2.i(r5, r3, r4, r3)
            r2.a()
            java.util.ArrayList r2 = r2.f1414d
            f0.C0325d.a(r0, r2, r1)
            f0.e r0 = r0.b()
            F1.a.f1296f = r0
            return r0
    }

    public static final float K(android.text.Layout r4, int r5, android.graphics.Paint r6) {
            float r0 = r4.getLineLeft(r5)
            A0.G r1 = A0.I.f258a
            int r1 = r4.getEllipsisCount(r5)
            r2 = 0
            if (r1 <= 0) goto L5a
            int r1 = r4.getParagraphDirection(r5)
            r3 = 1
            if (r1 != r3) goto L5a
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L5a
            int r1 = r4.getLineStart(r5)
            int r2 = r4.getEllipsisStart(r5)
            int r2 = r2 + r1
            float r1 = r4.getPrimaryHorizontal(r2)
            float r1 = r1 - r0
            java.lang.String r2 = "…"
            float r6 = r6.measureText(r2)
            float r6 = r6 + r1
            android.text.Layout$Alignment r5 = r4.getParagraphAlignment(r5)
            if (r5 != 0) goto L35
            r5 = -1
            goto L3d
        L35:
            int[] r1 = C0.d.f434a
            int r5 = r5.ordinal()
            r5 = r1[r5]
        L3d:
            if (r5 != r3) goto L4e
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
        L4c:
            float r4 = r4 + r5
            goto L59
        L4e:
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r6
            goto L4c
        L59:
            return r4
        L5a:
            return r2
    }

    public static final float L(android.text.Layout r3, int r4, android.graphics.Paint r5) {
            A0.G r0 = A0.I.f258a
            int r0 = r3.getEllipsisCount(r4)
            if (r0 <= 0) goto L6e
            int r0 = r3.getParagraphDirection(r4)
            r1 = -1
            if (r0 != r1) goto L6e
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r2 = r3.getLineRight(r4)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6e
            int r0 = r3.getLineStart(r4)
            int r2 = r3.getEllipsisStart(r4)
            int r2 = r2 + r0
            float r0 = r3.getPrimaryHorizontal(r2)
            float r2 = r3.getLineRight(r4)
            float r2 = r2 - r0
            java.lang.String r0 = "…"
            float r5 = r5.measureText(r0)
            float r5 = r5 + r2
            android.text.Layout$Alignment r0 = r3.getParagraphAlignment(r4)
            if (r0 != 0) goto L3c
            goto L44
        L3c:
            int[] r1 = C0.d.f434a
            int r0 = r0.ordinal()
            r1 = r1[r0]
        L44:
            r0 = 1
            if (r1 != r0) goto L5c
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r4 = r3.getLineRight(r4)
            float r0 = r0 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r5
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
        L5a:
            float r0 = r0 - r3
            goto L6d
        L5c:
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r4 = r3.getLineRight(r4)
            float r0 = r0 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r5
            goto L5a
        L6d:
            return r0
        L6e:
            r3 = 0
            return r3
    }

    public static final f0.C0326e M() {
            r0 = 1099133092(0x418370a4, float:16.43)
            r1 = 1103101952(0x41c00000, float:24.0)
            r2 = 1080033280(0x40600000, float:3.5)
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 1063675494(0x3f666666, float:0.9)
            r5 = -1073741824(0xffffffffc0000000, float:-2.0)
            r6 = 1095761920(0x41500000, float:13.0)
            r7 = 1099431936(0x41880000, float:17.0)
            r8 = 1099956224(0x41900000, float:18.0)
            r9 = 1094713344(0x41400000, float:12.0)
            r10 = 0
            f0.e r11 = F1.a.f1297g
            if (r11 == 0) goto L1c
            return r11
        L1c:
            f0.d r11 = new f0.d
            java.lang.String r12 = "Rounded.Groups"
            r11.<init>(r12)
            int r12 = f0.AbstractC0346y.f4164a
            Z.Q r12 = new Z.Q
            long r13 = Z.C0218t.f3283b
            r12.<init>(r13)
            G.R0 r13 = new G.R0
            r14 = 1
            r13.<init>(r14)
            r14 = 1095499776(0x414c0000, float:12.75)
            r13.h(r9, r14)
            r18 = 1078229729(0x40447ae1, float:3.07)
            r19 = 1053273620(0x3ec7ae14, float:0.39)
            r20 = 1082633748(0x4087ae14, float:4.24)
            r21 = 1063675494(0x3f666666, float:0.9)
            r16 = 1070638039(0x3fd0a3d7, float:1.63)
            r17 = 0
            r15 = r13
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = 1071728558(0x3fe147ae, float:1.76)
            r19 = 1070050836(0x3fc7ae14, float:1.56)
            r20 = 1071728558(0x3fe147ae, float:1.76)
            r21 = 1076803666(0x402eb852, float:2.73)
            r16 = 1066024305(0x3f8a3d71, float:1.08)
            r17 = 1056293519(0x3ef5c28f, float:0.48)
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.f(r8, r7)
            r18 = -1092196762(0xffffffffbee66666, float:-0.45)
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = -1082130432(0xffffffffbf800000, float:-1.0)
            r21 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r17 = 1057803469(0x3f0ccccd, float:0.55)
            r15.c(r16, r17, r18, r19, r20, r21)
            r14 = 1088421888(0x40e00000, float:7.0)
            r13.d(r14)
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
            r19 = -1092196762(0xffffffffbee66666, float:-0.45)
            r21 = -1082130432(0xffffffffbf800000, float:-1.0)
            r16 = -1089680179(0xffffffffbf0ccccd, float:-0.55)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r14 = -1088673546(0xffffffffbf1c28f6, float:-0.61)
            r13.g(r10, r14)
            r18 = 1059984507(0x3f2e147b, float:0.68)
            r19 = -1072651305(0xffffffffc010a3d7, float:-2.26)
            r20 = 1071728558(0x3fe147ae, float:1.76)
            r21 = -1070679982(0xffffffffc02eb852, float:-2.73)
            r16 = 0
            r17 = -1080620483(0xffffffffbf970a3d, float:-1.18)
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = 1093004165(0x4125eb85, float:10.37)
            r19 = 1095499776(0x414c0000, float:12.75)
            r20 = 1094713344(0x41400000, float:12.0)
            r21 = 1095499776(0x414c0000, float:12.75)
            r16 = 1091494216(0x410ee148, float:8.93)
            r17 = 1095908721(0x41523d71, float:13.14)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.a()
            r14 = 1082130432(0x40800000, float:4.0)
            r13.h(r14, r6)
            r18 = 1073741824(0x40000000, float:2.0)
            r19 = -1083808154(0xffffffffbf666666, float:-0.9)
            r20 = 1073741824(0x40000000, float:2.0)
            r21 = -1073741824(0xffffffffc0000000, float:-2.0)
            r16 = 1066192077(0x3f8ccccd, float:1.1)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = -1083808154(0xffffffffbf666666, float:-0.9)
            r19 = -1073741824(0xffffffffc0000000, float:-2.0)
            r20 = -1073741824(0xffffffffc0000000, float:-2.0)
            r16 = 0
            r17 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.i(r5, r4, r5, r3)
            r18 = 1077516698(0x4039999a, float:2.9)
            r19 = 1095761920(0x41500000, float:13.0)
            r20 = 1082130432(0x40800000, float:4.0)
            r21 = 1095761920(0x41500000, float:13.0)
            r16 = 1073741824(0x40000000, float:2.0)
            r17 = 1094818202(0x4141999a, float:12.1)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.a()
            r14 = 1084500214(0x40a428f6, float:5.13)
            r15 = 1096915354(0x4161999a, float:14.1)
            r13.h(r14, r15)
            r18 = 1082948321(0x408c7ae1, float:4.39)
            r19 = 1096810496(0x41600000, float:14.0)
            r21 = 1096810496(0x41600000, float:14.0)
            r16 = 1083724268(0x409851ec, float:4.76)
            r17 = 1096852439(0x4160a3d7, float:14.04)
            r15 = r13
            r15.b(r16, r17, r18, r19, r20, r21)
            r18 = -1074329027(0xffffffffbff70a3d, float:-1.93)
            r19 = 1045891645(0x3e570a3d, float:0.21)
            r20 = -1070470267(0xffffffffc031eb85, float:-2.78)
            r21 = 1058306785(0x3f147ae1, float:0.58)
            r16 = -1082298204(0xffffffffbf7d70a4, float:-0.99)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = 0
            r19 = 1098509189(0x4179eb85, float:15.62)
            r20 = 0
            r21 = 1099133092(0x418370a4, float:16.43)
            r16 = 1056293519(0x3ef5c28f, float:0.48)
            r17 = 1097754214(0x416e6666, float:14.9)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.f(r10, r7)
            r18 = 1055286886(0x3ee66666, float:0.45)
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r17 = 1057803469(0x3f0ccccd, float:0.55)
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.g(r2, r10)
            r7 = -1077013381(0xffffffffbfce147b, float:-1.61)
            r13.k(r7)
            r18 = 1083661353(0x40975c29, float:4.73)
            r19 = 1097628385(0x416c7ae1, float:14.78)
            r20 = 1084500214(0x40a428f6, float:5.13)
            r21 = 1096915354(0x4161999a, float:14.1)
            r16 = 1083179008(0x40900000, float:4.5)
            r17 = 1098446275(0x4178f5c3, float:15.56)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.a()
            r7 = 1101004800(0x41a00000, float:20.0)
            r13.h(r7, r6)
            r18 = 1073741824(0x40000000, float:2.0)
            r19 = -1083808154(0xffffffffbf666666, float:-0.9)
            r20 = 1073741824(0x40000000, float:2.0)
            r21 = -1073741824(0xffffffffc0000000, float:-2.0)
            r16 = 1066192077(0x3f8ccccd, float:1.1)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = -1083808154(0xffffffffbf666666, float:-0.9)
            r19 = -1073741824(0xffffffffc0000000, float:-2.0)
            r20 = -1073741824(0xffffffffc0000000, float:-2.0)
            r16 = 0
            r17 = -1081291571(0xffffffffbf8ccccd, float:-1.1)
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.i(r5, r4, r5, r3)
            r18 = 1100428083(0x41973333, float:18.9)
            r19 = 1095761920(0x41500000, float:13.0)
            r20 = 1101004800(0x41a00000, float:20.0)
            r21 = 1095761920(0x41500000, float:13.0)
            r16 = 1099956224(0x41900000, float:18.0)
            r17 = 1094818202(0x4141999a, float:12.1)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.a()
            r13.h(r1, r0)
            r18 = -1091190129(0xffffffffbef5c28f, float:-0.48)
            r19 = -1077684470(0xffffffffbfc3d70a, float:-1.53)
            r20 = -1080284938(0xffffffffbf9c28f6, float:-1.22)
            r21 = -1075000115(0xffffffffbfeccccd, float:-1.85)
            r16 = 0
            r17 = -1085318103(0xffffffffbf4f5c29, float:-0.81)
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = 1101523845(0x41a7eb85, float:20.99)
            r19 = 1096810496(0x41600000, float:14.0)
            r20 = 1101004800(0x41a00000, float:20.0)
            r21 = 1096810496(0x41600000, float:14.0)
            r16 = 1102016676(0x41af70a4, float:21.93)
            r17 = 1097030697(0x41635c29, float:14.21)
            r15.b(r16, r17, r18, r19, r20, r21)
            r18 = -1086156964(0xffffffffbf428f5c, float:-0.76)
            r19 = 1025758986(0x3d23d70a, float:0.04)
            r20 = -1081039913(0xffffffffbf90a3d7, float:-1.13)
            r21 = 1036831949(0x3dcccccd, float:0.1)
            r16 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = 1059145646(0x3f2147ae, float:0.63)
            r19 = 1069211976(0x3fbae148, float:1.46)
            r20 = 1059145646(0x3f2147ae, float:0.63)
            r21 = 1074958172(0x40128f5c, float:2.29)
            r16 = 1053609165(0x3ecccccd, float:0.4)
            r17 = 1059984507(0x3f2e147b, float:0.68)
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.j(r8)
            r13.g(r2, r10)
            r18 = 1065353216(0x3f800000, float:1.0)
            r19 = -1092196762(0xffffffffbee66666, float:-0.45)
            r20 = 1065353216(0x3f800000, float:1.0)
            r21 = -1082130432(0xffffffffbf800000, float:-1.0)
            r16 = 1057803469(0x3f0ccccd, float:0.55)
            r17 = 0
            r15.c(r16, r17, r18, r19, r20, r21)
            r13.f(r1, r0)
            r13.a()
            r0 = 1086324736(0x40c00000, float:6.0)
            r13.h(r9, r0)
            r18 = 1077936128(0x40400000, float:3.0)
            r19 = 1068205343(0x3fab851f, float:1.34)
            r20 = 1077936128(0x40400000, float:3.0)
            r21 = 1077936128(0x40400000, float:3.0)
            r16 = 1070889697(0x3fd47ae1, float:1.66)
            r15.c(r16, r17, r18, r19, r20, r21)
            r18 = -1079278305(0xffffffffbfab851f, float:-1.34)
            r19 = 1077936128(0x40400000, float:3.0)
            r20 = -1069547520(0xffffffffc0400000, float:-3.0)
            r16 = 0
            r17 = 1070889697(0x3fd47ae1, float:1.66)
            r15.c(r16, r17, r18, r19, r20, r21)
            r0 = -1079278305(0xffffffffbfab851f, float:-1.34)
            r1 = -1069547520(0xffffffffc0400000, float:-3.0)
            r13.i(r1, r0, r1, r1)
            r18 = 1092972708(0x412570a4, float:10.34)
            r19 = 1086324736(0x40c00000, float:6.0)
            r20 = 1094713344(0x41400000, float:12.0)
            r21 = 1086324736(0x40c00000, float:6.0)
            r16 = 1091567616(0x41100000, float:9.0)
            r17 = 1089134920(0x40eae148, float:7.34)
            r15.b(r16, r17, r18, r19, r20, r21)
            r13.a()
            java.util.ArrayList r0 = r13.f1414d
            f0.C0325d.a(r11, r0, r12)
            f0.e r0 = r11.b()
            F1.a.f1297g = r0
            return r0
    }

    public static final long N(double r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r2 = V(r2, r0)
            return r2
    }

    public static final long O(int r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r0 = V(r2, r0)
            return r0
    }

    public static final boolean P(k0.C0401i r5) {
            java.lang.Object r5 = r5.f4443a
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L1d
            java.lang.Object r3 = r5.get(r2)
            k0.s r3 = (k0.s) r3
            int r3 = r3.f4467i
            r4 = 2
            boolean r3 = k0.q.e(r3, r4)
            if (r3 != 0) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L8
        L1d:
            r1 = 1
        L1e:
            return r1
    }

    public static final boolean Q(long r2) {
            L0.n[] r0 = L0.m.f1921b
            r0 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r2 = r2 & r0
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public static K1.g R(kotlin.jvm.functions.Function2 r1) {
            K1.g r0 = new K1.g
            r0.<init>()
            v1.d r1 = Y.h.l(r1, r0, r0)
            r0.f1860f = r1
            return r0
    }

    public static java.nio.MappedByteBuffer S(android.content.Context r8, android.net.Uri r9) {
            android.content.ContentResolver r8 = r8.getContentResolver()
            r0 = 0
            java.lang.String r1 = "r"
            android.os.ParcelFileDescriptor r8 = r8.openFileDescriptor(r9, r1, r0)     // Catch: java.io.IOException -> L48
            if (r8 != 0) goto L13
            if (r8 == 0) goto L12
            r8.close()     // Catch: java.io.IOException -> L48
        L12:
            return r0
        L13:
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L33
            java.io.FileDescriptor r1 = r8.getFileDescriptor()     // Catch: java.lang.Throwable -> L33
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L33
            java.nio.channels.FileChannel r2 = r9.getChannel()     // Catch: java.lang.Throwable -> L35
            long r6 = r2.size()     // Catch: java.lang.Throwable -> L35
            java.nio.channels.FileChannel$MapMode r3 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.lang.Throwable -> L35
            r4 = 0
            java.nio.MappedByteBuffer r1 = r2.map(r3, r4, r6)     // Catch: java.lang.Throwable -> L35
            r9.close()     // Catch: java.lang.Throwable -> L33
            r8.close()     // Catch: java.io.IOException -> L48
            return r1
        L33:
            r9 = move-exception
            goto L3f
        L35:
            r1 = move-exception
            r9.close()     // Catch: java.lang.Throwable -> L3a
            goto L3e
        L3a:
            r9 = move-exception
            r1.addSuppressed(r9)     // Catch: java.lang.Throwable -> L33
        L3e:
            throw r1     // Catch: java.lang.Throwable -> L33
        L3f:
            r8.close()     // Catch: java.lang.Throwable -> L43
            goto L47
        L43:
            r8 = move-exception
            r9.addSuppressed(r8)     // Catch: java.io.IOException -> L48
        L47:
            throw r9     // Catch: java.io.IOException -> L48
        L48:
            return r0
    }

    public static final long U(int r4, int r5, long r6) {
            int r0 = L0.a.j(r6)
            int r0 = r0 + r4
            r1 = 0
            if (r0 >= 0) goto L9
            r0 = r1
        L9:
            int r2 = L0.a.h(r6)
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r3) goto L13
            goto L17
        L13:
            int r2 = r2 + r4
            if (r2 >= 0) goto L17
            r2 = r1
        L17:
            int r4 = L0.a.i(r6)
            int r4 = r4 + r5
            if (r4 >= 0) goto L1f
            r4 = r1
        L1f:
            int r6 = L0.a.g(r6)
            if (r6 != r3) goto L26
            goto L2c
        L26:
            int r6 = r6 + r5
            if (r6 >= 0) goto L2a
            goto L2b
        L2a:
            r1 = r6
        L2b:
            r6 = r1
        L2c:
            long r4 = a(r0, r2, r4, r6)
            return r4
    }

    public static final long V(float r4, long r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r5 | r0
            L0.n[] r6 = L0.m.f1921b
            return r4
    }

    public static int Z(double r2) {
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto L22
            r0 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L13
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L21
        L13:
            r0 = -4476578029606273024(0xc1e0000000000000, double:-2.147483648E9)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L21
        L1c:
            long r2 = java.lang.Math.round(r2)
            int r2 = (int) r2
        L21:
            return r2
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot round NaN value."
            r2.<init>(r3)
            throw r2
    }

    public static final long a(int r5, int r6, int r7, int r8) {
            r0 = 0
            r1 = 1
            if (r6 < r5) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            r3 = 41
            r4 = 0
            if (r2 == 0) goto L5b
            if (r8 < r7) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r0
        L11:
            if (r2 == 0) goto L3e
            if (r5 < 0) goto L18
            if (r7 < 0) goto L18
            r0 = r1
        L18:
            if (r0 == 0) goto L1f
            long r5 = B(r5, r6, r7, r8)
            return r5
        L1f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "minWidth("
            r6.<init>(r8)
            r6.append(r5)
            java.lang.String r5 = ") and minHeight("
            r6.append(r5)
            r6.append(r7)
            java.lang.String r5 = ") must be >= 0"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            g0(r5)
            throw r4
        L3e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "maxHeight("
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r6 = ") must be >= than minHeight("
            r5.append(r6)
            r5.append(r7)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            g0(r5)
            throw r4
        L5b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "maxWidth("
            r7.<init>(r8)
            r7.append(r6)
            java.lang.String r6 = ") must be >= than minWidth("
            r7.append(r6)
            r7.append(r5)
            r7.append(r3)
            java.lang.String r5 = r7.toString()
            g0(r5)
            throw r4
    }

    public static int a0(float r1) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto Lb
            int r1 = java.lang.Math.round(r1)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot round NaN value."
            r1.<init>(r0)
            throw r1
    }

    public static /* synthetic */ long b(int r2, int r3, int r4) {
            r0 = r4 & 2
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L8
            r2 = r1
        L8:
            r4 = r4 & 8
            if (r4 == 0) goto Ld
            r3 = r1
        Ld:
            r4 = 0
            long r2 = a(r4, r2, r4, r3)
            return r2
    }

    public static final void b0(android.text.Spannable r2, long r3, int r5, int r6) {
            r0 = 16
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L14
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r3 = Z.J.B(r3)
            r0.<init>(r3)
            r3 = 33
            r2.setSpan(r0, r5, r6, r3)
        L14:
            return
    }

    public static final void c(A.InterfaceC0018o r11, S.d r12, O.o r13, G.C0113p r14, int r15) {
            r0 = 476043083(0x1c5fd74b, float:7.406277E-22)
            r14.W(r0)
            r0 = r15 & 6
            r1 = 4
            if (r0 != 0) goto L1f
            r0 = r15 & 8
            if (r0 != 0) goto L14
            boolean r0 = r14.f(r11)
            goto L18
        L14:
            boolean r0 = r14.h(r11)
        L18:
            if (r0 == 0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r15
            goto L20
        L1f:
            r0 = r15
        L20:
            r2 = r15 & 48
            r3 = 32
            if (r2 != 0) goto L31
            boolean r2 = r14.f(r12)
            if (r2 == 0) goto L2e
            r2 = r3
            goto L30
        L2e:
            r2 = 16
        L30:
            r0 = r0 | r2
        L31:
            r2 = r15 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L41
            boolean r2 = r14.h(r13)
            if (r2 == 0) goto L3e
            r2 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r2 = 128(0x80, float:1.8E-43)
        L40:
            r0 = r0 | r2
        L41:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L52
            boolean r2 = r14.B()
            if (r2 != 0) goto L4e
            goto L52
        L4e:
            r14.P()
            goto L9b
        L52:
            r2 = r0 & 112(0x70, float:1.57E-43)
            r4 = 0
            r5 = 1
            if (r2 != r3) goto L5a
            r2 = r5
            goto L5b
        L5a:
            r2 = r4
        L5b:
            r3 = r0 & 14
            if (r3 == r1) goto L69
            r1 = r0 & 8
            if (r1 == 0) goto L6a
            boolean r1 = r14.f(r11)
            if (r1 == 0) goto L6a
        L69:
            r4 = r5
        L6a:
            r1 = r2 | r4
            java.lang.Object r2 = r14.K()
            if (r1 != 0) goto L76
            G.W r1 = G.C0105l.f1474a
            if (r2 != r1) goto L7e
        L76:
            A.n r2 = new A.n
            r2.<init>(r12, r11)
            r14.e0(r2)
        L7e:
            r3 = r2
            A.n r3 = (A.C0017n) r3
            O0.F r1 = new O0.F
            r7 = 1
            r9 = 1
            r5 = 0
            r6 = 1
            r8 = 1
            r10 = 0
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            int r0 = r0 << 3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r8 = r0 | 384(0x180, float:5.38E-43)
            r9 = 2
            r4 = 0
            r5 = r1
            r6 = r13
            r7 = r14
            O0.o.a(r3, r4, r5, r6, r7, r8, r9)
        L9b:
            G.s0 r14 = r14.t()
            if (r14 == 0) goto Lae
            A.a r6 = new A.a
            r5 = 0
            r0 = r6
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f1552d = r6
        Lae:
            return
    }

    public static final void c0(android.text.Spannable r6, long r7, L0.b r9, int r10, int r11) {
            long r0 = L0.m.b(r7)
            r2 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = L0.n.a(r0, r2)
            r3 = 33
            if (r2 == 0) goto L23
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            float r7 = r9.I(r7)
            int r7 = a0(r7)
            r8 = 0
            r0.<init>(r7, r8)
            r6.setSpan(r0, r10, r11, r3)
            goto L3a
        L23:
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r9 = L0.n.a(r0, r4)
            if (r9 == 0) goto L3a
            android.text.style.RelativeSizeSpan r9 = new android.text.style.RelativeSizeSpan
            float r7 = L0.m.c(r7)
            r9.<init>(r7)
            r6.setSpan(r9, r10, r11, r3)
        L3a:
            return
    }

    public static final void d(A.InterfaceC0018o r17, boolean r18, K0.f r19, boolean r20, long r21, S.q r23, G.C0113p r24, int r25) {
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r23
            r12 = r24
            r13 = r25
            r0 = 1
            r1 = -843755800(0xffffffffcdb54ee8, float:-3.802309E8)
            r12.W(r1)
            r1 = r13 & 6
            r2 = 4
            if (r1 != 0) goto L2e
            r1 = r13 & 8
            if (r1 != 0) goto L23
            boolean r1 = r12.f(r7)
            goto L27
        L23:
            boolean r1 = r12.h(r7)
        L27:
            if (r1 == 0) goto L2b
            r1 = r2
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r13
            goto L2f
        L2e:
            r1 = r13
        L2f:
            r3 = r13 & 48
            if (r3 != 0) goto L3f
            boolean r3 = r12.g(r8)
            if (r3 == 0) goto L3c
            r3 = 32
            goto L3e
        L3c:
            r3 = 16
        L3e:
            r1 = r1 | r3
        L3f:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4f
            boolean r3 = r12.f(r9)
            if (r3 == 0) goto L4c
            r3 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r3 = 128(0x80, float:1.8E-43)
        L4e:
            r1 = r1 | r3
        L4f:
            r3 = r13 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L5f
            boolean r3 = r12.g(r10)
            if (r3 == 0) goto L5c
            r3 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r3 = 1024(0x400, float:1.435E-42)
        L5e:
            r1 = r1 | r3
        L5f:
            r3 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L65
            r1 = r1 | 8192(0x2000, float:1.148E-41)
        L65:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r13
            if (r3 != 0) goto L76
            boolean r3 = r12.f(r11)
            if (r3 == 0) goto L73
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L75
        L73:
            r3 = 65536(0x10000, float:9.1835E-41)
        L75:
            r1 = r1 | r3
        L76:
            r3 = 74899(0x12493, float:1.04956E-40)
            r3 = r3 & r1
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r3 != r5) goto L8d
            boolean r3 = r24.B()
            if (r3 != 0) goto L86
            goto L8d
        L86:
            r24.P()
            r5 = r21
            goto L13b
        L8d:
            r24.R()
            r3 = r13 & 1
            r5 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto La5
            boolean r3 = r24.z()
            if (r3 == 0) goto L9e
            goto La5
        L9e:
            r24.P()
            r1 = r1 & r5
            r14 = r21
            goto Lac
        La5:
            r1 = r1 & r5
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r14 = r5
        Lac:
            r24.q()
            K0.f r3 = K0.f.f1827e
            K0.f r5 = K0.f.f1826d
            r6 = 0
            if (r8 == 0) goto Lc5
            float r16 = A.G.f24a
            if (r9 != r5) goto Lbc
            if (r10 == 0) goto Lc0
        Lbc:
            if (r9 != r3) goto Lc2
            if (r10 == 0) goto Lc2
        Lc0:
            r3 = r0
            goto Lc3
        Lc2:
            r3 = r6
        Lc3:
            r5 = r3
            goto Ld7
        Lc5:
            float r16 = A.G.f24a
            if (r9 != r5) goto Lcb
            if (r10 == 0) goto Lcf
        Lcb:
            if (r9 != r3) goto Ld1
            if (r10 == 0) goto Ld1
        Lcf:
            r3 = r0
            goto Ld2
        Ld1:
            r3 = r6
        Ld2:
            if (r3 != 0) goto Ld6
            r5 = r0
            goto Ld7
        Ld6:
            r5 = r6
        Ld7:
            if (r5 == 0) goto Ldc
            S.f r3 = S.a.f2829b
            goto Lde
        Ldc:
            S.f r3 = S.a.f2828a
        Lde:
            r4 = r1 & 14
            if (r4 == r2) goto Lef
            r2 = r1 & 8
            if (r2 == 0) goto Led
            boolean r2 = r12.h(r7)
            if (r2 == 0) goto Led
            goto Lef
        Led:
            r2 = r6
            goto Lf0
        Lef:
            r2 = r0
        Lf0:
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = 32
            if (r1 != r0) goto Lf8
            r0 = 1
            goto Lf9
        Lf8:
            r0 = r6
        Lf9:
            r0 = r0 | r2
            boolean r1 = r12.g(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r24.K()
            if (r0 != 0) goto L109
            G.W r0 = G.C0105l.f1474a
            if (r1 != r0) goto L111
        L109:
            A.f r1 = new A.f
            r1.<init>(r7, r8, r5)
            r12.e0(r1)
        L111:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            S.q r6 = x0.j.a(r11, r1)
            G.T0 r0 = r0.AbstractC0833m0.f6842q
            java.lang.Object r0 = r12.k(r0)
            r1 = r0
            r0.W0 r1 = (r0.W0) r1
            A.d r2 = new A.d
            r0 = r2
            r9 = r2
            r8 = r3
            r2 = r14
            r10 = r4
            r4 = r5
            r5 = r6
            r6 = r17
            r0.<init>(r1, r2, r4, r5, r6)
            r0 = 280174801(0x10b320d1, float:7.065361E-29)
            O.o r0 = O.t.b(r0, r9, r12)
            r1 = r10 | 384(0x180, float:5.38E-43)
            c(r7, r8, r0, r12, r1)
            r5 = r14
        L13b:
            G.s0 r9 = r24.t()
            if (r9 == 0) goto L155
            A.e r10 = new A.e
            r0 = r10
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r7 = r23
            r8 = r25
            r0.<init>(r1, r2, r3, r4, r5, r7, r8)
            r9.f1552d = r10
        L155:
            return
    }

    public static final void d0(H.D r3, int r4, int r5) {
            r0 = 1
            int r0 = r0 << r4
            int r1 = r3.f1670o
            r2 = r1 & r0
            if (r2 != 0) goto L1a
            r0 = r0 | r1
            r3.f1670o = r0
            int[] r0 = r3.f1666k
            int r1 = r3.f1667l
            H.C r3 = r3.U()
            int r3 = r3.f1662a
            int r1 = r1 - r3
            int r1 = r1 + r4
            r0[r1] = r5
            return
        L1a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Already pushed argument "
            r5.<init>(r0)
            H.C r3 = r3.U()
            java.lang.String r3 = r3.b(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            G.C0089d.S(r3)
            r3 = 0
            throw r3
    }

    public static final void e(S.q r3, kotlin.jvm.functions.Function0 r4, boolean r5, G.C0113p r6, int r7) {
            r0 = 2111672474(0x7ddd909a, float:3.6813775E37)
            r6.W(r0)
            r0 = r7 & 6
            if (r0 != 0) goto L15
            boolean r0 = r6.f(r3)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r7
            goto L16
        L15:
            r0 = r7
        L16:
            r1 = r7 & 48
            if (r1 != 0) goto L26
            boolean r1 = r6.h(r4)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r7 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r6.g(r5)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L47
            boolean r0 = r6.B()
            if (r0 != 0) goto L43
            goto L47
        L43:
            r6.P()
            goto L5d
        L47:
            float r0 = A.G.f24a
            float r1 = A.G.f25b
            S.q r0 = androidx.compose.foundation.layout.b.p(r3, r0, r1)
            A.j r1 = new A.j
            r1.<init>(r4, r5)
            r0.n r2 = r0.C0834n.f6859k
            S.q r0 = S.a.b(r0, r2, r1)
            r.AbstractC0787c.a(r6, r0)
        L5d:
            G.s0 r6 = r6.t()
            if (r6 == 0) goto L6a
            A.g r0 = new A.g
            r0.<init>(r3, r4, r5, r7)
            r6.f1552d = r0
        L6a:
            return
    }

    public static final void e0(H.D r3, int r4, java.lang.Object r5) {
            r0 = 1
            int r0 = r0 << r4
            int r1 = r3.f1671p
            r2 = r1 & r0
            if (r2 != 0) goto L1a
            r0 = r0 | r1
            r3.f1671p = r0
            java.lang.Object[] r0 = r3.f1668m
            int r1 = r3.f1669n
            H.C r3 = r3.U()
            int r3 = r3.f1663b
            int r1 = r1 - r3
            int r1 = r1 + r4
            r0[r1] = r5
            return
        L1a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Already pushed argument "
            r5.<init>(r0)
            H.C r3 = r3.U()
            java.lang.String r3 = r3.c(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            G.C0089d.S(r3)
            r3 = 0
            throw r3
    }

    public static final void f(S.q r7, O.o r8, G.C0113p r9, int r10) {
            r0 = -2105228848(0xffffffff8284c1d0, float:-1.95069E-37)
            r9.W(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L15
            boolean r0 = r9.f(r7)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r10
            goto L16
        L15:
            r0 = r10
        L16:
            r1 = r10 & 48
            if (r1 != 0) goto L26
            boolean r1 = r9.h(r8)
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
            boolean r1 = r9.B()
            if (r1 != 0) goto L33
            goto L37
        L33:
            r9.P()
            goto L9e
        L37:
            A.T r1 = A.T.f58a
            int r2 = r0 >> 3
            r2 = r2 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            int r2 = r9.f1510P
            G.n0 r3 = r9.m()
            S.q r4 = S.a.d(r9, r7)
            q0.i r5 = q0.InterfaceC0758j.f6322c
            r5.getClass()
            q0.n r5 = q0.C0757i.f6317b
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            r9.Y()
            boolean r6 = r9.f1509O
            if (r6 == 0) goto L66
            r9.l(r5)
            goto L69
        L66:
            r9.h0()
        L69:
            q0.h r5 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r1, r5)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r3, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r3 = r9.f1509O
            if (r3 != 0) goto L87
            java.lang.Object r3 = r9.K()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r5)
            if (r3 != 0) goto L8a
        L87:
            A.AbstractC0016m.k(r2, r9, r2, r1)
        L8a:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r4, r1)
            int r0 = r0 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r9, r0)
            r0 = 1
            r9.p(r0)
        L9e:
            G.s0 r9 = r9.t()
            if (r9 == 0) goto Lac
            A.U r0 = new A.U
            r1 = 0
            r0.<init>(r7, r8, r10, r1)
            r9.f1552d = r0
        Lac:
            return
    }

    public static void f0(kotlin.jvm.functions.Function2 r1, M1.AbstractC0135a r2, M1.AbstractC0135a r3) {
            v1.d r1 = Y.h.l(r1, r2, r3)     // Catch: java.lang.Throwable -> Lf
            v1.d r1 = Y.h.w(r1)     // Catch: java.lang.Throwable -> Lf
            r1.m r2 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> Lf
            r0 = 0
            R1.a.h(r1, r2, r0)     // Catch: java.lang.Throwable -> Lf
            return
        Lf:
            r1 = move-exception
            r1.i r2 = Y.d.O(r1)
            r3.r(r2)
            throw r1
    }

    public static final void g0(java.lang.String r1) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
    }

    public static final java.lang.Object h(k0.C0390A r7, x1.a r8) {
            boolean r0 = r8 instanceof A.C0025w
            if (r0 == 0) goto L13
            r0 = r8
            A.w r0 = (A.C0025w) r0
            int r1 = r0.f203i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f203i = r1
            goto L18
        L13:
            A.w r0 = new A.w
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f202h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f203i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            k0.A r7 = r0.f201g
            Y.d.o0(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            Y.d.o0(r8)
        L34:
            k0.j r8 = k0.EnumC0402j.f4447e
            r0.f201g = r7
            r0.f203i = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L41
            goto L5d
        L41:
            k0.i r8 = (k0.C0401i) r8
            java.lang.Object r2 = r8.f4443a
            int r4 = r2.size()
            r5 = 0
        L4a:
            if (r5 >= r4) goto L5c
            java.lang.Object r6 = r2.get(r5)
            k0.s r6 = (k0.s) r6
            boolean r6 = k0.q.a(r6)
            if (r6 != 0) goto L59
            goto L34
        L59:
            int r5 = r5 + 1
            goto L4a
        L5c:
            r1 = r8
        L5d:
            return r1
    }

    public static java.lang.String h0(int r1) {
            r0 = 1
            boolean r0 = F(r1, r0)
            if (r0 == 0) goto La
            java.lang.String r1 = "Hyphens.None"
            goto L21
        La:
            r0 = 2
            boolean r0 = F(r1, r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "Hyphens.Auto"
            goto L21
        L14:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r1 = F(r1, r0)
            if (r1 == 0) goto L1f
            java.lang.String r1 = "Hyphens.Unspecified"
            goto L21
        L1f:
            java.lang.String r1 = "Invalid"
        L21:
            return r1
    }

    public static final int i(int r3) {
            r0 = 8191(0x1fff, float:1.1478E-41)
            if (r3 >= r0) goto L8
            r3 = 262142(0x3fffe, float:3.67339E-40)
            goto L1f
        L8:
            r0 = 32767(0x7fff, float:4.5916E-41)
            if (r3 >= r0) goto L10
            r3 = 65534(0xfffe, float:9.1833E-41)
            goto L1f
        L10:
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r3 >= r0) goto L18
            r3 = 32766(0x7ffe, float:4.5915E-41)
            goto L1f
        L18:
            r0 = 262143(0x3ffff, float:3.6734E-40)
            if (r3 >= r0) goto L20
            r3 = 8190(0x1ffe, float:1.1477E-41)
        L1f:
            return r3
        L20:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Can't represent a size of "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " in Constraints"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static java.lang.String i0(int r8) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LineBreak(strategy="
            r0.<init>(r1)
            r1 = r8 & 255(0xff, float:3.57E-43)
            r2 = 1
            boolean r3 = a.AbstractC0220a.y(r1, r2)
            r4 = 3
            java.lang.String r5 = "Invalid"
            r6 = 0
            r7 = 2
            if (r3 == 0) goto L18
            java.lang.String r1 = "Strategy.Simple"
            goto L34
        L18:
            boolean r3 = a.AbstractC0220a.y(r1, r7)
            if (r3 == 0) goto L21
            java.lang.String r1 = "Strategy.HighQuality"
            goto L34
        L21:
            boolean r3 = a.AbstractC0220a.y(r1, r4)
            if (r3 == 0) goto L2a
            java.lang.String r1 = "Strategy.Balanced"
            goto L34
        L2a:
            boolean r1 = a.AbstractC0220a.y(r1, r6)
            if (r1 == 0) goto L33
            java.lang.String r1 = "Strategy.Unspecified"
            goto L34
        L33:
            r1 = r5
        L34:
            r0.append(r1)
            java.lang.String r1 = ", strictness="
            r0.append(r1)
            int r1 = r8 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            boolean r3 = i0.c.o(r1, r2)
            if (r3 == 0) goto L49
            java.lang.String r1 = "Strictness.None"
            goto L6f
        L49:
            boolean r3 = i0.c.o(r1, r7)
            if (r3 == 0) goto L52
            java.lang.String r1 = "Strictness.Loose"
            goto L6f
        L52:
            boolean r3 = i0.c.o(r1, r4)
            if (r3 == 0) goto L5b
            java.lang.String r1 = "Strictness.Normal"
            goto L6f
        L5b:
            r3 = 4
            boolean r3 = i0.c.o(r1, r3)
            if (r3 == 0) goto L65
            java.lang.String r1 = "Strictness.Strict"
            goto L6f
        L65:
            boolean r1 = i0.c.o(r1, r6)
            if (r1 == 0) goto L6e
            java.lang.String r1 = "Strictness.Unspecified"
            goto L6f
        L6e:
            r1 = r5
        L6f:
            r0.append(r1)
            java.lang.String r1 = ", wordBreak="
            r0.append(r1)
            int r8 = r8 >> 16
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r8 != r2) goto L80
            java.lang.String r5 = "WordBreak.None"
            goto L89
        L80:
            if (r8 != r7) goto L85
            java.lang.String r5 = "WordBreak.Phrase"
            goto L89
        L85:
            if (r8 != 0) goto L89
            java.lang.String r5 = "WordBreak.Unspecified"
        L89:
            r0.append(r5)
            r8 = 41
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
    }

    public static final long j0(long r4, long r6) {
            int r0 = z0.C1002F.e(r4)
            int r1 = z0.C1002F.d(r4)
            int r2 = z0.C1002F.e(r6)
            int r3 = z0.C1002F.d(r4)
            if (r2 >= r3) goto L6a
            int r2 = z0.C1002F.e(r4)
            int r3 = z0.C1002F.d(r6)
            if (r2 >= r3) goto L6a
            int r2 = z0.C1002F.e(r6)
            int r3 = z0.C1002F.e(r4)
            if (r2 > r3) goto L36
            int r2 = z0.C1002F.d(r4)
            int r3 = z0.C1002F.d(r6)
            if (r2 > r3) goto L36
            int r0 = z0.C1002F.e(r6)
            r1 = r0
            goto L7a
        L36:
            int r2 = z0.C1002F.e(r4)
            int r3 = z0.C1002F.e(r6)
            if (r2 > r3) goto L50
            int r2 = z0.C1002F.d(r6)
            int r4 = z0.C1002F.d(r4)
            if (r2 > r4) goto L50
            int r4 = z0.C1002F.c(r6)
        L4e:
            int r1 = r1 - r4
            goto L7a
        L50:
            int r4 = z0.C1002F.e(r6)
            int r5 = z0.C1002F.d(r6)
            if (r0 >= r5) goto L65
            if (r4 > r0) goto L65
            int r0 = z0.C1002F.e(r6)
            int r4 = z0.C1002F.c(r6)
            goto L4e
        L65:
            int r1 = z0.C1002F.e(r6)
            goto L7a
        L6a:
            int r4 = z0.C1002F.e(r6)
            if (r1 <= r4) goto L7a
            int r4 = z0.C1002F.c(r6)
            int r0 = r0 - r4
            int r4 = z0.C1002F.c(r6)
            goto L4e
        L7a:
            long r4 = Y.f.e(r0, r1)
            return r4
    }

    public static final java.lang.Object m(k0.C0390A r16, A.Z r17, A.C0015l r18, k0.C0401i r19, x1.a r20) {
            r0 = r16
            r7 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r8 = 0
            r9 = 1
            boolean r4 = r3 instanceof A.C0026x
            if (r4 == 0) goto L20
            r4 = r3
            A.x r4 = (A.C0026x) r4
            int r5 = r4.f207j
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r5 & r6
            if (r10 == 0) goto L20
            int r5 = r5 - r6
            r4.f207j = r5
        L1e:
            r10 = r4
            goto L26
        L20:
            A.x r4 = new A.x
            r4.<init>(r3)
            goto L1e
        L26:
            java.lang.Object r3 = r10.f206i
            w1.a r11 = w1.a.f7763d
            int r4 = r10.f207j
            r12 = 2
            if (r4 == 0) goto L78
            if (r4 == r9) goto L47
            if (r4 != r12) goto L3f
            A.Z r0 = r10.f205h
            k0.A r1 = r10.f204g
            Y.d.o0(r3)
            r7 = r0
            r0 = r1
            r2 = r8
            goto L147
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L47:
            A.Z r0 = r10.f205h
            k0.A r1 = r10.f204g
            Y.d.o0(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            if (r2 == 0) goto L73
            k0.C r1 = r1.f4407h
            k0.i r1 = r1.f4415v
            java.lang.Object r1 = r1.f4443a
            int r2 = r1.size()
        L60:
            if (r8 >= r2) goto L73
            java.lang.Object r3 = r1.get(r8)
            k0.s r3 = (k0.s) r3
            boolean r4 = k0.q.b(r3)
            if (r4 == 0) goto L71
            r3.a()
        L71:
            int r8 = r8 + r9
            goto L60
        L73:
            r0.getClass()
            goto L171
        L78:
            Y.d.o0(r3)
            java.lang.Object r3 = r1.f167f
            k0.s r3 = (k0.s) r3
            java.lang.Object r4 = r2.f4443a
            java.lang.Object r4 = r4.get(r8)
            k0.s r4 = (k0.s) r4
            if (r3 == 0) goto Lc9
            long r5 = r4.f4460b
            long r13 = r3.f4460b
            long r5 = r5 - r13
            java.lang.Object r13 = r1.f166e
            r0.W0 r13 = (r0.W0) r13
            long r14 = r13.e()
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 >= 0) goto Lc9
            float r5 = p.AbstractC0620C.f5572a
            int r5 = r3.f4467i
            boolean r5 = k0.q.e(r5, r12)
            if (r5 == 0) goto Lac
            float r5 = r13.a()
            float r6 = p.AbstractC0620C.f5572a
            float r5 = r5 * r6
            goto Lb0
        Lac:
            float r5 = r13.a()
        Lb0:
            long r13 = r3.f4461c
            long r8 = r4.f4461c
            long r8 = Y.c.g(r13, r8)
            float r3 = Y.c.c(r8)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto Lc7
            int r3 = r1.f165d
            r5 = 1
            int r3 = r3 + r5
            r1.f165d = r3
            goto Lcc
        Lc7:
            r5 = 1
            goto Lca
        Lc9:
            r5 = r9
        Lca:
            r1.f165d = r5
        Lcc:
            r1.f167f = r4
            java.lang.Object r2 = r2.f4443a
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            r8 = r2
            k0.s r8 = (k0.s) r8
            int r1 = r1.f165d
            if (r1 == r5) goto Le5
            if (r1 == r12) goto Le2
            A.s r1 = A.C0022t.f191f
        Le0:
            r9 = r1
            goto Le8
        Le2:
            A.s r1 = A.C0022t.f190e
            goto Le0
        Le5:
            A.s r1 = A.C0022t.f189d
            goto Le0
        Le8:
            long r1 = r8.f4461c
            java.lang.Object r3 = r7.f81e
            A.b0 r3 = (A.b0) r3
            boolean r4 = r3.h()
            if (r4 == 0) goto L12f
            F0.y r4 = r3.j()
            z0.f r4 = r4.f1289a
            java.lang.String r4 = r4.f8132a
            int r4 = r4.length()
            if (r4 != 0) goto L103
            goto L12f
        L103:
            w.Q r4 = r3.f94d
            if (r4 == 0) goto L12f
            w.p0 r4 = r4.d()
            if (r4 != 0) goto L10e
            goto L12f
        L10e:
            X.p r4 = r3.f99i
            if (r4 == 0) goto L117
            X.i r5 = X.i.f3056i
            r4.a(r5)
        L117:
            r3.f102l = r1
            r1 = -1
            r3.f107q = r1
            r1 = 1
            r3.f(r1)
            F0.y r2 = r3.j()
            long r3 = r3.f102l
            r5 = 1
            r1 = r17
            r6 = r9
            r1.D(r2, r3, r5, r6)
            r5 = 1
            goto L130
        L12f:
            r5 = 0
        L130:
            if (r5 == 0) goto L171
            A.y r1 = new A.y
            r2 = 0
            r1.<init>(r7, r2, r9)
            r10.f204g = r0
            r10.f205h = r7
            r10.f207j = r12
            long r3 = r8.f4459a
            java.lang.Object r3 = p.AbstractC0620C.c(r0, r3, r1, r10)
            if (r3 != r11) goto L147
            goto L173
        L147:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r1 = r3.booleanValue()
            if (r1 == 0) goto L16e
            k0.C r0 = r0.f4407h
            k0.i r0 = r0.f4415v
            java.lang.Object r0 = r0.f4443a
            int r1 = r0.size()
            r8 = r2
        L15a:
            if (r8 >= r1) goto L16e
            java.lang.Object r2 = r0.get(r8)
            k0.s r2 = (k0.s) r2
            boolean r3 = k0.q.b(r2)
            if (r3 == 0) goto L16b
            r2.a()
        L16b:
            r2 = 1
            int r8 = r8 + r2
            goto L15a
        L16e:
            r7.getClass()
        L171:
            r1.m r11 = r1.C0871m.f7018a
        L173:
            return r11
    }

    public static final java.lang.Object n(k0.C0390A r11, w.Z r12, k0.C0401i r13, x1.a r14) {
            r0 = 1
            r1 = 0
            boolean r2 = r14 instanceof A.B
            if (r2 == 0) goto L15
            r2 = r14
            A.B r2 = (A.B) r2
            int r3 = r2.f11k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f11k = r3
            goto L1a
        L15:
            A.B r2 = new A.B
            r2.<init>(r14)
        L1a:
            java.lang.Object r14 = r2.f10j
            w1.a r3 = w1.a.f7763d
            int r4 = r2.f11k
            r5 = 2
            if (r4 == 0) goto L48
            if (r4 == r0) goto L3b
            if (r4 != r5) goto L33
            w.Z r12 = r2.f8h
            k0.A r11 = r2.f7g
            Y.d.o0(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            goto Lb2
        L30:
            r11 = move-exception
            goto Le1
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            k0.s r11 = r2.f9i
            w.Z r12 = r2.f8h
            k0.A r13 = r2.f7g
            Y.d.o0(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            r10 = r13
            r13 = r11
            r11 = r10
            goto L65
        L48:
            Y.d.o0(r14)
            java.lang.Object r13 = r13.f4443a     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r13 = s1.l.P(r13)     // Catch: java.util.concurrent.CancellationException -> L30
            k0.s r13 = (k0.s) r13     // Catch: java.util.concurrent.CancellationException -> L30
            long r6 = r13.f4459a     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f7g = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f8h = r12     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f9i = r13     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f11k = r0     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = p.AbstractC0620C.b(r11, r6, r2)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r3) goto L65
            goto Le0
        L65:
            k0.s r14 = (k0.s) r14     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 == 0) goto Lde
            long r6 = r14.f4461c     // Catch: java.util.concurrent.CancellationException -> L30
            r0.W0 r4 = r11.d()     // Catch: java.util.concurrent.CancellationException -> L30
            int r8 = r13.f4467i     // Catch: java.util.concurrent.CancellationException -> L30
            float r9 = p.AbstractC0620C.f5572a     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r8 = k0.q.e(r8, r5)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r8 == 0) goto L81
            float r4 = r4.a()     // Catch: java.util.concurrent.CancellationException -> L30
            float r8 = p.AbstractC0620C.f5572a     // Catch: java.util.concurrent.CancellationException -> L30
            float r4 = r4 * r8
            goto L85
        L81:
            float r4 = r4.a()     // Catch: java.util.concurrent.CancellationException -> L30
        L85:
            long r8 = r13.f4461c     // Catch: java.util.concurrent.CancellationException -> L30
            long r8 = Y.c.g(r8, r6)     // Catch: java.util.concurrent.CancellationException -> L30
            float r13 = Y.c.c(r8)     // Catch: java.util.concurrent.CancellationException -> L30
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 >= 0) goto L95
            r13 = r0
            goto L96
        L95:
            r13 = r1
        L96:
            if (r13 == 0) goto Lde
            r12.c(r6)     // Catch: java.util.concurrent.CancellationException -> L30
            long r13 = r14.f4459a     // Catch: java.util.concurrent.CancellationException -> L30
            A.C r4 = new A.C     // Catch: java.util.concurrent.CancellationException -> L30
            r4.<init>(r12, r1)     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f7g = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f8h = r12     // Catch: java.util.concurrent.CancellationException -> L30
            r6 = 0
            r2.f9i = r6     // Catch: java.util.concurrent.CancellationException -> L30
            r2.f11k = r5     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = p.AbstractC0620C.c(r11, r13, r4, r2)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r3) goto Lb2
            goto Le0
        Lb2:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r13 = r14.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L30
            if (r13 == 0) goto Ldb
            k0.C r11 = r11.f4407h     // Catch: java.util.concurrent.CancellationException -> L30
            k0.i r11 = r11.f4415v     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r11 = r11.f4443a     // Catch: java.util.concurrent.CancellationException -> L30
            int r13 = r11.size()     // Catch: java.util.concurrent.CancellationException -> L30
        Lc4:
            if (r1 >= r13) goto Ld7
            java.lang.Object r14 = r11.get(r1)     // Catch: java.util.concurrent.CancellationException -> L30
            k0.s r14 = (k0.s) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r2 = k0.q.b(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r2 == 0) goto Ld5
            r14.a()     // Catch: java.util.concurrent.CancellationException -> L30
        Ld5:
            int r1 = r1 + r0
            goto Lc4
        Ld7:
            r12.a()     // Catch: java.util.concurrent.CancellationException -> L30
            goto Lde
        Ldb:
            r12.onCancel()     // Catch: java.util.concurrent.CancellationException -> L30
        Lde:
            r1.m r3 = r1.C0871m.f7018a
        Le0:
            return r3
        Le1:
            r12.onCancel()
            throw r11
    }

    public static final int o(int r1) {
            r0 = 8191(0x1fff, float:1.1478E-41)
            if (r1 >= r0) goto L7
            r1 = 13
            goto L20
        L7:
            r0 = 32767(0x7fff, float:4.5916E-41)
            if (r1 >= r0) goto Le
            r1 = 15
            goto L20
        Le:
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r1 >= r0) goto L16
            r1 = 16
            goto L20
        L16:
            r0 = 262143(0x3ffff, float:3.6734E-40)
            if (r1 >= r0) goto L1e
            r1 = 18
            goto L20
        L1e:
            r1 = 255(0xff, float:3.57E-43)
        L20:
            return r1
    }

    public static void s(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static final void t(java.io.Closeable r0, java.lang.Throwable r1) {
            if (r0 == 0) goto L10
            if (r1 != 0) goto L8
            r0.close()
            goto L10
        L8:
            r0.close()     // Catch: java.lang.Throwable -> Lc
            goto L10
        Lc:
            r0 = move-exception
            Y.f.h(r1, r0)
        L10:
            return
    }

    public static void u(java.io.Closeable r0) {
            if (r0 == 0) goto L5
            r0.close()     // Catch: java.io.IOException -> L5
        L5:
            return
    }

    public static final long v(long r3, long r5) {
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            int r1 = L0.a.j(r3)
            int r2 = L0.a.h(r3)
            int r0 = a.AbstractC0220a.u(r0, r1, r2)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            int r6 = L0.a.i(r3)
            int r3 = L0.a.g(r3)
            int r3 = a.AbstractC0220a.u(r5, r6, r3)
            long r3 = i0.c.c(r0, r3)
            return r3
    }

    public static final long w(long r5, long r7) {
            int r0 = L0.a.j(r7)
            int r1 = L0.a.j(r5)
            int r2 = L0.a.h(r5)
            int r0 = a.AbstractC0220a.u(r0, r1, r2)
            int r1 = L0.a.h(r7)
            int r2 = L0.a.j(r5)
            int r3 = L0.a.h(r5)
            int r1 = a.AbstractC0220a.u(r1, r2, r3)
            int r2 = L0.a.i(r7)
            int r3 = L0.a.i(r5)
            int r4 = L0.a.g(r5)
            int r2 = a.AbstractC0220a.u(r2, r3, r4)
            int r7 = L0.a.g(r7)
            int r8 = L0.a.i(r5)
            int r5 = L0.a.g(r5)
            int r5 = a.AbstractC0220a.u(r7, r8, r5)
            long r5 = a(r0, r1, r2, r5)
            return r5
    }

    public static final int x(long r1, int r3) {
            int r0 = L0.a.i(r1)
            int r1 = L0.a.g(r1)
            int r1 = a.AbstractC0220a.u(r3, r0, r1)
            return r1
    }

    public static final int y(long r1, int r3) {
            int r0 = L0.a.j(r1)
            int r1 = L0.a.h(r1)
            int r1 = a.AbstractC0220a.u(r3, r0, r1)
            return r1
    }

    public static boolean z(java.io.File r5, java.io.InputStream r6) {
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskWrites()
            r1 = 0
            r2 = 0
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r3.<init>(r5, r1)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r5 = 1024(0x400, float:1.435E-42)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
        Lf:
            int r2 = r6.read(r5)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            r4 = -1
            if (r2 == r4) goto L20
            r3.write(r5, r1, r2)     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            goto Lf
        L1a:
            r5 = move-exception
            r2 = r3
            goto L4c
        L1d:
            r5 = move-exception
            r2 = r3
            goto L2b
        L20:
            u(r3)
            android.os.StrictMode.setThreadPolicy(r0)
            r5 = 1
            return r5
        L28:
            r5 = move-exception
            goto L4c
        L2a:
            r5 = move-exception
        L2b:
            java.lang.String r6 = "TypefaceCompatUtil"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r3.<init>()     // Catch: java.lang.Throwable -> L28
            java.lang.String r4 = "Error copying resource contents to temp file: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L28
            r3.append(r5)     // Catch: java.lang.Throwable -> L28
            java.lang.String r5 = r3.toString()     // Catch: java.lang.Throwable -> L28
            android.util.Log.e(r6, r5)     // Catch: java.lang.Throwable -> L28
            u(r2)
            android.os.StrictMode.setThreadPolicy(r0)
            return r1
        L4c:
            u(r2)
            android.os.StrictMode.setThreadPolicy(r0)
            throw r5
    }

    public abstract int T(int r1);

    public abstract int W(int r1);

    public abstract void X(P0.f r1, P0.f r2);

    public abstract void Y(P0.f r1, java.lang.Thread r2);

    @Override // B0.e
    public int g(int r1) {
            r0 = this;
            int r1 = r0.W(r1)
            return r1
    }

    @Override // B0.e
    public int j(int r1) {
            r0 = this;
            int r1 = r0.T(r1)
            return r1
    }

    @Override // B0.e
    public int k(int r3) {
            r2 = this;
            int r3 = r2.T(r3)
            r0 = -1
            if (r3 != r0) goto L8
            return r0
        L8:
            int r1 = r2.T(r3)
            if (r1 != r0) goto Lf
            r3 = r0
        Lf:
            return r3
    }

    @Override // B0.e
    public int l(int r3) {
            r2 = this;
            int r3 = r2.W(r3)
            r0 = -1
            if (r3 != r0) goto L8
            return r0
        L8:
            int r1 = r2.W(r3)
            if (r1 != r0) goto Lf
            r3 = r0
        Lf:
            return r3
    }

    public abstract boolean p(P0.g r1, P0.c r2);

    public abstract boolean q(P0.g r1, java.lang.Object r2, java.lang.Object r3);

    public abstract boolean r(P0.g r1, P0.f r2, P0.f r3);
}
