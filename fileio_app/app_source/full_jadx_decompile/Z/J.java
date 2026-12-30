package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final E0.a f3203a = null;

    /* renamed from: b  reason: collision with root package name */
    public static java.lang.reflect.Method f3204b;

    /* renamed from: c  reason: collision with root package name */
    public static java.lang.reflect.Method f3205c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f3206d;

    static {
            E0.a r0 = new E0.a
            r1 = 8
            r0.<init>(r1)
            Z.J.f3203a = r0
            return
    }

    public static final android.graphics.RectF A(Y.e r4) {
            android.graphics.RectF r0 = new android.graphics.RectF
            float r1 = r4.f3097a
            float r2 = r4.f3098b
            float r3 = r4.f3099c
            float r4 = r4.f3100d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final int B(long r1) {
            float[] r0 = a0.C0224d.f3332a
            a0.q r0 = a0.C0224d.f3334c
            long r1 = Z.C0218t.a(r1, r0)
            r0 = 32
            long r1 = r1 >>> r0
            int r1 = (int) r1
            return r1
    }

    public static final android.graphics.Bitmap.Config C(int r3) {
            r0 = 0
            boolean r0 = o(r3, r0)
            if (r0 == 0) goto La
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            goto L40
        La:
            r0 = 1
            boolean r0 = o(r3, r0)
            if (r0 == 0) goto L14
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ALPHA_8
            goto L40
        L14:
            r0 = 2
            boolean r0 = o(r3, r0)
            if (r0 == 0) goto L1e
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565
            goto L40
        L1e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L30
            r2 = 3
            boolean r2 = o(r3, r2)
            if (r2 == 0) goto L30
            android.graphics.Bitmap$Config r3 = A0.AbstractC0036h.a()
            goto L40
        L30:
            if (r0 < r1) goto L3e
            r0 = 4
            boolean r3 = o(r3, r0)
            if (r3 == 0) goto L3e
            android.graphics.Bitmap$Config r3 = A0.AbstractC0036h.w()
            goto L40
        L3e:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L40:
            return r3
    }

    public static final Y.e D(android.graphics.RectF r4) {
            Y.e r0 = new Y.e
            float r1 = r4.left
            float r2 = r4.top
            float r3 = r4.right
            float r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final android.graphics.PorterDuff.Mode E(int r1) {
            r0 = 0
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lb
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.CLEAR
            goto Lc9
        Lb:
            r0 = 1
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L16
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC
            goto Lc9
        L16:
            r0 = 2
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L21
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST
            goto Lc9
        L21:
            r0 = 3
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L2c
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
            goto Lc9
        L2c:
            r0 = 4
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L37
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_OVER
            goto Lc9
        L37:
            r0 = 5
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L42
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            goto Lc9
        L42:
            r0 = 6
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L4d
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_IN
            goto Lc9
        L4d:
            r0 = 7
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L58
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OUT
            goto Lc9
        L58:
            r0 = 8
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L64
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_OUT
            goto Lc9
        L64:
            r0 = 9
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L6f
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto Lc9
        L6f:
            r0 = 10
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L7a
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DST_ATOP
            goto Lc9
        L7a:
            r0 = 11
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L85
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.XOR
            goto Lc9
        L85:
            r0 = 12
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L90
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.ADD
            goto Lc9
        L90:
            r0 = 14
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L9b
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SCREEN
            goto Lc9
        L9b:
            r0 = 15
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto La6
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.OVERLAY
            goto Lc9
        La6:
            r0 = 16
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lb1
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.DARKEN
            goto Lc9
        Lb1:
            r0 = 17
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lbc
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.LIGHTEN
            goto Lc9
        Lbc:
            r0 = 13
            boolean r1 = m(r1, r0)
            if (r1 == 0) goto Lc7
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto Lc9
        Lc7:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
        Lc9:
            return r1
    }

    public static final int F(float r3, float[] r4, int r5) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r2 = 2143289344(0x7fc00000, float:NaN)
            if (r1 >= 0) goto L11
            r1 = -1251999744(0xffffffffb5600000, float:-8.34465E-7)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Lf
        Ld:
            r3 = r0
            goto L1f
        Lf:
            r3 = r2
            goto L1f
        L11:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1f
            r1 = 1065353223(0x3f800007, float:1.0000008)
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto Lf
            goto Ld
        L1f:
            r4[r5] = r3
            boolean r3 = java.lang.Float.isNaN(r3)
            r3 = r3 ^ 1
            return r3
    }

    public static final Z.C0202c a(A.Z r2) {
            android.graphics.Canvas r0 = Z.AbstractC0203d.f3260a
            Z.c r0 = new Z.c
            r0.<init>()
            android.graphics.Canvas r1 = new android.graphics.Canvas
            java.lang.Object r2 = r2.f81e
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r1.<init>(r2)
            r0.f3257a = r1
            return r0
    }

    public static final long b(float r20, float r21, float r22, float r23, a0.AbstractC0223c r24) {
            r0 = r24
            r1 = 1
            r2 = 31
            boolean r3 = r24.c()
            r4 = 16
            r5 = 32
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            if (r3 == 0) goto L63
            int r0 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r0 >= 0) goto L1a
            r0 = r8
            goto L1c
        L1a:
            r0 = r23
        L1c:
            int r1 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r1 <= 0) goto L21
            r0 = r7
        L21:
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 * r1
            float r0 = r0 + r6
            int r0 = (int) r0
            int r0 = r0 << 24
            int r2 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r2 >= 0) goto L2e
            r2 = r8
            goto L30
        L2e:
            r2 = r20
        L30:
            int r3 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r3 <= 0) goto L35
            r2 = r7
        L35:
            float r2 = r2 * r1
            float r2 = r2 + r6
            int r2 = (int) r2
            int r2 = r2 << r4
            r0 = r0 | r2
            int r2 = (r21 > r8 ? 1 : (r21 == r8 ? 0 : -1))
            if (r2 >= 0) goto L40
            r2 = r8
            goto L42
        L40:
            r2 = r21
        L42:
            int r3 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r3 <= 0) goto L47
            r2 = r7
        L47:
            float r2 = r2 * r1
            float r2 = r2 + r6
            int r2 = (int) r2
            int r2 = r2 << 8
            r0 = r0 | r2
            int r2 = (r22 > r8 ? 1 : (r22 == r8 ? 0 : -1))
            if (r2 >= 0) goto L52
            goto L54
        L52:
            r8 = r22
        L54:
            int r2 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r2 <= 0) goto L59
            goto L5a
        L59:
            r7 = r8
        L5a:
            float r7 = r7 * r1
            float r7 = r7 + r6
            int r1 = (int) r7
            r0 = r0 | r1
            long r0 = (long) r0
            long r0 = r0 << r5
            int r2 = Z.C0218t.f3289h
            return r0
        L63:
            int r3 = a0.AbstractC0222b.f3328e
            long r9 = r0.f3330b
            long r9 = r9 >> r5
            int r3 = (int) r9
            r9 = 3
            if (r3 != r9) goto L1d4
            r3 = -1
            int r9 = r0.f3331c
            if (r9 == r3) goto L1cc
            r3 = 0
            float r10 = r0.b(r3)
            float r11 = r0.a(r3)
            int r12 = (r20 > r10 ? 1 : (r20 == r10 ? 0 : -1))
            if (r12 >= 0) goto L7f
            goto L81
        L7f:
            r10 = r20
        L81:
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 <= 0) goto L86
            goto L87
        L86:
            r11 = r10
        L87:
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            int r11 = r10 >>> 31
            int r12 = r10 >>> 23
            r13 = 255(0xff, float:3.57E-43)
            r12 = r12 & r13
            r14 = 8388607(0x7fffff, float:1.1754942E-38)
            r15 = r10 & r14
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r3 = -10
            r17 = 49
            r18 = 512(0x200, float:7.17E-43)
            if (r12 != r13) goto La9
            if (r15 == 0) goto La6
            r10 = r18
            goto La7
        La6:
            r10 = 0
        La7:
            r12 = r2
            goto Ld6
        La9:
            int r12 = r12 + (-112)
            if (r12 < r2) goto Lb1
            r12 = r17
            r10 = 0
            goto Ld6
        Lb1:
            if (r12 > 0) goto Lc6
            if (r12 < r3) goto Lc4
            r10 = r15 | r16
            int r12 = 1 - r12
            int r10 = r10 >> r12
            r12 = r10 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto Lc0
            int r10 = r10 + 8192
        Lc0:
            int r10 = r10 >> 13
        Lc2:
            r12 = 0
            goto Ld6
        Lc4:
            r10 = 0
            goto Lc2
        Lc6:
            int r15 = r15 >> 13
            r10 = r10 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto Ld5
            int r10 = r12 << 10
            r10 = r10 | r15
            int r10 = r10 + r1
            int r11 = r11 << 15
            r10 = r10 | r11
        Ld3:
            short r10 = (short) r10
            goto Ldd
        Ld5:
            r10 = r15
        Ld6:
            int r11 = r11 << 15
            int r12 = r12 << 10
            r11 = r11 | r12
            r10 = r10 | r11
            goto Ld3
        Ldd:
            float r11 = r0.b(r1)
            float r12 = r0.a(r1)
            int r15 = (r21 > r11 ? 1 : (r21 == r11 ? 0 : -1))
            if (r15 >= 0) goto Lea
            goto Lec
        Lea:
            r11 = r21
        Lec:
            int r15 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r15 <= 0) goto Lf1
            goto Lf2
        Lf1:
            r12 = r11
        Lf2:
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            int r12 = r11 >>> 31
            int r15 = r11 >>> 23
            r15 = r15 & r13
            r19 = r11 & r14
            if (r15 != r13) goto L107
            if (r19 == 0) goto L104
            r11 = r18
            goto L105
        L104:
            r11 = 0
        L105:
            r15 = r2
            goto L136
        L107:
            int r15 = r15 + (-112)
            if (r15 < r2) goto L10f
            r15 = r17
            r11 = 0
            goto L136
        L10f:
            if (r15 > 0) goto L124
            if (r15 < r3) goto L122
            r11 = r19 | r16
            int r15 = 1 - r15
            int r11 = r11 >> r15
            r15 = r11 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L11e
            int r11 = r11 + 8192
        L11e:
            int r11 = r11 >> 13
        L120:
            r15 = 0
            goto L136
        L122:
            r11 = 0
            goto L120
        L124:
            int r19 = r19 >> 13
            r11 = r11 & 4096(0x1000, float:5.74E-42)
            if (r11 == 0) goto L134
            int r11 = r15 << 10
            r11 = r11 | r19
            int r11 = r11 + r1
            int r12 = r12 << 15
            r11 = r11 | r12
        L132:
            short r11 = (short) r11
            goto L13d
        L134:
            r11 = r19
        L136:
            int r12 = r12 << 15
            int r15 = r15 << 10
            r12 = r12 | r15
            r11 = r11 | r12
            goto L132
        L13d:
            r12 = 2
            float r15 = r0.b(r12)
            float r0 = r0.a(r12)
            int r12 = (r22 > r15 ? 1 : (r22 == r15 ? 0 : -1))
            if (r12 >= 0) goto L14b
            goto L14d
        L14b:
            r15 = r22
        L14d:
            int r12 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r12 <= 0) goto L152
            goto L153
        L152:
            r0 = r15
        L153:
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            int r12 = r0 >>> 31
            int r15 = r0 >>> 23
            r15 = r15 & r13
            r14 = r14 & r0
            if (r15 != r13) goto L164
            if (r14 == 0) goto L16a
            r3 = r18
            goto L191
        L164:
            int r15 = r15 + (-112)
            if (r15 < r2) goto L16c
            r2 = r17
        L16a:
            r3 = 0
            goto L191
        L16c:
            if (r15 > 0) goto L181
            if (r15 < r3) goto L17f
            r0 = r14 | r16
            int r1 = r1 - r15
            int r0 = r0 >> r1
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L17a
            int r0 = r0 + 8192
        L17a:
            int r0 = r0 >> 13
            r3 = r0
            r2 = 0
            goto L191
        L17f:
            r2 = 0
            goto L16a
        L181:
            int r3 = r14 >> 13
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L190
            int r0 = r15 << 10
            r0 = r0 | r3
            int r0 = r0 + r1
            int r1 = r12 << 15
            r0 = r0 | r1
        L18e:
            short r0 = (short) r0
            goto L198
        L190:
            r2 = r15
        L191:
            int r0 = r12 << 15
            int r1 = r2 << 10
            r0 = r0 | r1
            r0 = r0 | r3
            goto L18e
        L198:
            int r1 = (r23 > r8 ? 1 : (r23 == r8 ? 0 : -1))
            if (r1 >= 0) goto L19d
            goto L19f
        L19d:
            r8 = r23
        L19f:
            int r1 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r1 <= 0) goto L1a4
            goto L1a5
        L1a4:
            r7 = r8
        L1a5:
            r1 = 1149222912(0x447fc000, float:1023.0)
            float r7 = r7 * r1
            float r7 = r7 + r6
            int r1 = (int) r7
            long r2 = (long) r10
            r6 = 65535(0xffff, double:3.23786E-319)
            long r2 = r2 & r6
            r8 = 48
            long r2 = r2 << r8
            long r10 = (long) r11
            long r10 = r10 & r6
            long r10 = r10 << r5
            long r2 = r2 | r10
            long r10 = (long) r0
            long r5 = r10 & r6
            long r4 = r5 << r4
            long r2 = r2 | r4
            long r0 = (long) r1
            r4 = 1023(0x3ff, double:5.054E-321)
            long r0 = r0 & r4
            r4 = 6
            long r0 = r0 << r4
            long r0 = r0 | r2
            long r2 = (long) r9
            r4 = 63
            long r2 = r2 & r4
            long r0 = r0 | r2
            int r2 = Z.C0218t.f3289h
            return r0
        L1cc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unknown color space, please use a color space in ColorSpaces"
            r0.<init>(r1)
            throw r0
        L1d4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Color only works with ColorSpaces with 3 components"
            r0.<init>(r1)
            throw r0
    }

    public static final long c(int r2) {
            long r0 = (long) r2
            r2 = 32
            long r0 = r0 << r2
            int r2 = Z.C0218t.f3289h
            return r0
    }

    public static final long d(long r1) {
            r0 = 32
            long r1 = r1 << r0
            int r0 = Z.C0218t.f3289h
            return r1
    }

    public static long e(int r1, int r2, int r3) {
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r1 | r0
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r1 = r1 | r2
            r2 = r3 & 255(0xff, float:3.57E-43)
            r1 = r1 | r2
            long r1 = c(r1)
            return r1
    }

    public static A.Z f(int r5, int r6, int r7) {
            a0.q r0 = a0.C0224d.f3334c
            android.graphics.Bitmap$Config r1 = C(r7)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            r4 = 1
            if (r2 < r3) goto L12
            android.graphics.Bitmap r5 = Z.AbstractC0210k.b(r5, r6, r7, r4, r0)
            goto L1a
        L12:
            r7 = 0
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createBitmap(r7, r5, r6, r1)
            r5.setHasAlpha(r4)
        L1a:
            A.Z r6 = new A.Z
            r7 = 15
            r6.<init>(r7, r5)
            return r6
    }

    public static final Z.C0206g g() {
            Z.g r0 = new Z.g
            android.graphics.Paint r1 = new android.graphics.Paint
            r2 = 7
            r1.<init>(r2)
            r0.<init>(r1)
            return r0
    }

    public static final Z.C0208i h() {
            Z.i r0 = new Z.i
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r0.<init>(r1)
            return r0
    }

    public static final long i(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = Z.T.f3253c
            return r4
    }

    public static final float j(float[] r3, int r4, float[] r5, int r6) {
            r0 = 4
            int r4 = r4 * r0
            r1 = r3[r4]
            r2 = r5[r6]
            float r1 = r1 * r2
            int r2 = r4 + 1
            r2 = r3[r2]
            int r0 = r0 + r6
            r0 = r5[r0]
            float r2 = r2 * r0
            float r2 = r2 + r1
            int r0 = r4 + 2
            r0 = r3[r0]
            r1 = 8
            int r1 = r1 + r6
            r1 = r5[r1]
            float r0 = r0 * r1
            float r0 = r0 + r2
            int r4 = r4 + 3
            r3 = r3[r4]
            r4 = 12
            int r4 = r4 + r6
            r4 = r5[r4]
            float r3 = r3 * r4
            float r3 = r3 + r0
            return r3
    }

    public static void l(android.graphics.Canvas r10, boolean r11) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Ld
            Z.s r0 = Z.C0217s.f3282a
            r0.a(r10, r11)
            goto L7f
        Ld:
            boolean r1 = Z.J.f3206d
            r2 = 0
            if (r1 != 0) goto L6d
            r1 = 28
            java.lang.String r3 = "insertInorderBarrier"
            java.lang.String r4 = "insertReorderBarrier"
            r5 = 1
            java.lang.Class<android.graphics.Canvas> r6 = android.graphics.Canvas.class
            if (r0 != r1) goto L4f
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.String r1 = "getDeclaredMethod"
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r8 = 0
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L6b
            java.lang.Class r9 = r9.getClass()     // Catch: java.lang.Throwable -> L6b
            java.lang.Class[] r7 = new java.lang.Class[]{r7, r9}     // Catch: java.lang.Throwable -> L6b
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r7)     // Catch: java.lang.Throwable -> L6b
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L6b
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r1}     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r1 = r0.invoke(r6, r1)     // Catch: java.lang.Throwable -> L6b
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch: java.lang.Throwable -> L6b
            Z.J.f3204b = r1     // Catch: java.lang.Throwable -> L6b
            java.lang.Class[] r1 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L6b
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1}     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r0 = r0.invoke(r6, r1)     // Catch: java.lang.Throwable -> L6b
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Throwable -> L6b
            Z.J.f3205c = r0     // Catch: java.lang.Throwable -> L6b
            goto L5b
        L4f:
            java.lang.reflect.Method r0 = r6.getDeclaredMethod(r4, r2)     // Catch: java.lang.Throwable -> L6b
            Z.J.f3204b = r0     // Catch: java.lang.Throwable -> L6b
            java.lang.reflect.Method r0 = r6.getDeclaredMethod(r3, r2)     // Catch: java.lang.Throwable -> L6b
            Z.J.f3205c = r0     // Catch: java.lang.Throwable -> L6b
        L5b:
            java.lang.reflect.Method r0 = Z.J.f3204b     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L60
            goto L63
        L60:
            r0.setAccessible(r5)     // Catch: java.lang.Throwable -> L6b
        L63:
            java.lang.reflect.Method r0 = Z.J.f3205c     // Catch: java.lang.Throwable -> L6b
            if (r0 != 0) goto L68
            goto L6b
        L68:
            r0.setAccessible(r5)     // Catch: java.lang.Throwable -> L6b
        L6b:
            Z.J.f3206d = r5
        L6d:
            if (r11 == 0) goto L76
            java.lang.reflect.Method r0 = Z.J.f3204b     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L76
            r0.invoke(r10, r2)     // Catch: java.lang.Throwable -> L7f
        L76:
            if (r11 != 0) goto L7f
            java.lang.reflect.Method r11 = Z.J.f3205c     // Catch: java.lang.Throwable -> L7f
            if (r11 == 0) goto L7f
            r11.invoke(r10, r2)     // Catch: java.lang.Throwable -> L7f
        L7f:
            return
    }

    public static final boolean m(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean n(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean o(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean p(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean q(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean r(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static long s() {
            long r0 = Z.C0218t.f3283b
            return r0
    }

    public static long t() {
            long r0 = Z.C0218t.f3284c
            return r0
    }

    public static final float u(long r7) {
            a0.c r0 = Z.C0218t.f(r7)
            long r1 = r0.f3330b
            long r3 = a0.AbstractC0222b.f3324a
            boolean r1 = a0.AbstractC0222b.a(r1, r3)
            if (r1 == 0) goto L50
            a0.q r0 = (a0.C0237q) r0
            float r1 = Z.C0218t.h(r7)
            double r1 = (double) r1
            a0.m r0 = r0.f3392p
            double r1 = r0.b(r1)
            float r3 = Z.C0218t.g(r7)
            double r3 = (double) r3
            double r3 = r0.b(r3)
            float r7 = Z.C0218t.e(r7)
            double r7 = (double) r7
            double r7 = r0.b(r7)
            r5 = 4596827742536767164(0x3fcb367a0f9096bc, double:0.2126)
            double r1 = r1 * r5
            r5 = 4604617168452267173(0x3fe6e2eb1c432ca5, double:0.7152)
            double r3 = r3 * r5
            double r3 = r3 + r1
            r0 = 4589866978952703325(0x3fb27bb2fec56d5d, double:0.0722)
            double r7 = r7 * r0
            double r7 = r7 + r3
            float r7 = (float) r7
            r8 = 0
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L48
            r7 = r8
        L48:
            r8 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 <= 0) goto L4f
            r7 = r8
        L4f:
            return r7
        L50:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "The specified color must be encoded in an RGB color space. The supplied color space is "
            r7.<init>(r8)
            long r0 = r0.f3330b
            java.lang.String r8 = a0.AbstractC0222b.b(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r7)
            throw r8
    }

    public static final void v(android.graphics.Matrix r21, float[] r22) {
            r0 = 0
            r1 = r22[r0]
            r2 = 1
            r3 = r22[r2]
            r4 = 2
            r5 = r22[r4]
            r6 = 3
            r7 = r22[r6]
            r8 = 4
            r9 = r22[r8]
            r10 = 5
            r11 = r22[r10]
            r12 = 6
            r13 = r22[r12]
            r14 = 7
            r15 = r22[r14]
            r16 = 8
            r17 = r22[r16]
            r18 = 12
            r18 = r22[r18]
            r19 = 13
            r19 = r22[r19]
            r20 = 15
            r20 = r22[r20]
            r22[r0] = r1
            r22[r2] = r9
            r22[r4] = r18
            r22[r6] = r3
            r22[r8] = r11
            r22[r10] = r19
            r22[r12] = r7
            r22[r14] = r15
            r22[r16] = r20
            r21.setValues(r22)
            r22[r0] = r1
            r22[r2] = r3
            r22[r4] = r5
            r22[r6] = r7
            r22[r8] = r9
            r22[r10] = r11
            r22[r12] = r13
            r22[r14] = r15
            r22[r16] = r17
            return
    }

    public static final void w(android.graphics.Matrix r18, float[] r19) {
            r18.getValues(r19)
            r0 = 0
            r1 = r19[r0]
            r2 = 1
            r3 = r19[r2]
            r4 = 2
            r5 = r19[r4]
            r6 = 3
            r7 = r19[r6]
            r8 = 4
            r9 = r19[r8]
            r10 = 5
            r11 = r19[r10]
            r12 = 6
            r13 = r19[r12]
            r14 = 7
            r15 = r19[r14]
            r16 = 8
            r17 = r19[r16]
            r19[r0] = r1
            r19[r2] = r7
            r0 = 0
            r19[r4] = r0
            r19[r6] = r13
            r19[r8] = r3
            r19[r10] = r9
            r19[r12] = r0
            r19[r14] = r15
            r19[r16] = r0
            r1 = 9
            r19[r1] = r0
            r1 = 10
            r2 = 1065353216(0x3f800000, float:1.0)
            r19[r1] = r2
            r1 = 11
            r19[r1] = r0
            r1 = 12
            r19[r1] = r5
            r1 = 13
            r19[r1] = r11
            r1 = 14
            r19[r1] = r0
            r0 = 15
            r19[r0] = r17
            return
    }

    public static final android.graphics.BlendMode x(int r1) {
            r0 = 0
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Ld
            android.graphics.BlendMode r1 = A0.j.c()
            goto L18a
        Ld:
            r0 = 1
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L1a
            android.graphics.BlendMode r1 = A0.j.w()
            goto L18a
        L1a:
            r0 = 2
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L27
            android.graphics.BlendMode r1 = Z.AbstractC0200a.C()
            goto L18a
        L27:
            r0 = 3
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L34
            android.graphics.BlendMode r1 = Z.AbstractC0200a.B()
            goto L18a
        L34:
            r0 = 4
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L41
            android.graphics.BlendMode r1 = Z.AbstractC0200a.D()
            goto L18a
        L41:
            r0 = 5
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L4e
            android.graphics.BlendMode r1 = Z.AbstractC0200a.j()
            goto L18a
        L4e:
            r0 = 6
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L5b
            android.graphics.BlendMode r1 = Z.AbstractC0200a.k()
            goto L18a
        L5b:
            r0 = 7
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L68
            android.graphics.BlendMode r1 = Z.AbstractC0200a.l()
            goto L18a
        L68:
            r0 = 8
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L76
            android.graphics.BlendMode r1 = Z.AbstractC0200a.m()
            goto L18a
        L76:
            r0 = 9
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L84
            android.graphics.BlendMode r1 = Z.AbstractC0200a.n()
            goto L18a
        L84:
            r0 = 10
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L92
            android.graphics.BlendMode r1 = Z.AbstractC0200a.z()
            goto L18a
        L92:
            r0 = 11
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto La0
            android.graphics.BlendMode r1 = Z.AbstractC0200a.o()
            goto L18a
        La0:
            r0 = 12
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lae
            android.graphics.BlendMode r1 = Z.AbstractC0200a.p()
            goto L18a
        Lae:
            r0 = 13
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lbc
            android.graphics.BlendMode r1 = Z.AbstractC0200a.q()
            goto L18a
        Lbc:
            r0 = 14
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lca
            android.graphics.BlendMode r1 = Z.AbstractC0200a.r()
            goto L18a
        Lca:
            r0 = 15
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Ld8
            android.graphics.BlendMode r1 = Z.AbstractC0200a.s()
            goto L18a
        Ld8:
            r0 = 16
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Le6
            android.graphics.BlendMode r1 = Z.AbstractC0200a.u()
            goto L18a
        Le6:
            r0 = 17
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto Lf4
            android.graphics.BlendMode r1 = Z.AbstractC0200a.v()
            goto L18a
        Lf4:
            r0 = 18
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L102
            android.graphics.BlendMode r1 = Z.AbstractC0200a.w()
            goto L18a
        L102:
            r0 = 19
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L110
            android.graphics.BlendMode r1 = A0.j.s()
            goto L18a
        L110:
            r0 = 20
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L11e
            android.graphics.BlendMode r1 = A0.j.A()
            goto L18a
        L11e:
            r0 = 21
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L12b
            android.graphics.BlendMode r1 = A0.j.C()
            goto L18a
        L12b:
            r0 = 22
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L138
            android.graphics.BlendMode r1 = A0.j.D()
            goto L18a
        L138:
            r0 = 23
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L145
            android.graphics.BlendMode r1 = Z.AbstractC0200a.d()
            goto L18a
        L145:
            r0 = 24
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L152
            android.graphics.BlendMode r1 = Z.AbstractC0200a.i()
            goto L18a
        L152:
            r0 = 25
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L15f
            android.graphics.BlendMode r1 = Z.AbstractC0200a.t()
            goto L18a
        L15f:
            r0 = 26
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L16c
            android.graphics.BlendMode r1 = Z.AbstractC0200a.x()
            goto L18a
        L16c:
            r0 = 27
            boolean r0 = m(r1, r0)
            if (r0 == 0) goto L179
            android.graphics.BlendMode r1 = Z.AbstractC0200a.y()
            goto L18a
        L179:
            r0 = 28
            boolean r1 = m(r1, r0)
            if (r1 == 0) goto L186
            android.graphics.BlendMode r1 = Z.AbstractC0200a.A()
            goto L18a
        L186:
            android.graphics.BlendMode r1 = Z.AbstractC0200a.B()
        L18a:
            return r1
    }

    public static final android.graphics.Rect y(L0.i r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r4.f1912a
            int r2 = r4.f1913b
            int r3 = r4.f1914c
            int r4 = r4.f1915d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final android.graphics.Rect z(Y.e r4) {
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r4.f3097a
            int r1 = (int) r1
            float r2 = r4.f3098b
            int r2 = (int) r2
            float r3 = r4.f3099c
            int r3 = (int) r3
            float r4 = r4.f3100d
            int r4 = (int) r4
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public abstract void k(float r1, long r2, Z.C0206g r4);
}
