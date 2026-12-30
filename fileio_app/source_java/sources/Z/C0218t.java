package Z;
/* renamed from: Z.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0218t {

    /* renamed from: b  reason: collision with root package name */
    public static final long f3283b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final long f3284c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final long f3285d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final long f3286e = 0;

    /* renamed from: f  reason: collision with root package name */
    public static final long f3287f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final long f3288g = 0;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f3289h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f3290a;

    static {
            r0 = 4278190080(0xff000000, double:2.113706745E-314)
            long r0 = Z.J.d(r0)
            Z.C0218t.f3283b = r0
            r0 = 4282664004(0xff444444, double:2.115917157E-314)
            Z.J.d(r0)
            r0 = 4287137928(0xff888888, double:2.118127569E-314)
            Z.J.d(r0)
            r0 = 4291611852(0xffcccccc, double:2.1203379814E-314)
            Z.J.d(r0)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = Z.J.d(r0)
            Z.C0218t.f3284c = r0
            r0 = 4294901760(0xffff0000, double:2.121963412E-314)
            long r0 = Z.J.d(r0)
            Z.C0218t.f3285d = r0
            r0 = 4278255360(0xff00ff00, double:2.1137389975E-314)
            Z.J.d(r0)
            r0 = 4278190335(0xff0000ff, double:2.113706871E-314)
            long r0 = Z.J.d(r0)
            Z.C0218t.f3286e = r0
            r0 = 4294967040(0xffffff00, double:2.1219956645E-314)
            Z.J.d(r0)
            r0 = 4278255615(0xff00ffff, double:2.1137391235E-314)
            Z.J.d(r0)
            r0 = 4294902015(0xffff00ff, double:2.121963538E-314)
            Z.J.d(r0)
            r0 = 0
            long r0 = Z.J.c(r0)
            Z.C0218t.f3287f = r0
            a0.q r0 = a0.C0224d.f3350s
            r1 = 0
            long r0 = Z.J.b(r1, r1, r1, r1, r0)
            Z.C0218t.f3288g = r0
            return
    }

    public /* synthetic */ C0218t(long r1) {
            r0 = this;
            r0.<init>()
            r0.f3290a = r1
            return
    }

    public static final long a(long r5, a0.AbstractC0223c r7) {
            a0.c r0 = f(r5)
            int r1 = r0.f3331c
            int r2 = r7.f3331c
            r3 = r1 | r2
            r4 = 0
            if (r3 >= 0) goto L12
            a0.g r7 = a0.AbstractC0230j.e(r0, r7, r4)
            goto L27
        L12:
            j.r r3 = a0.AbstractC0228h.f3360a
            int r2 = r2 << 6
            r1 = r1 | r2
            java.lang.Object r2 = r3.e(r1)
            if (r2 != 0) goto L24
            a0.g r2 = a0.AbstractC0230j.e(r0, r7, r4)
            r3.h(r1, r2)
        L24:
            r7 = r2
            a0.g r7 = (a0.C0227g) r7
        L27:
            long r5 = r7.a(r5)
            return r5
    }

    public static long b(float r3, long r4) {
            float r0 = h(r4)
            float r1 = g(r4)
            float r2 = e(r4)
            a0.c r4 = f(r4)
            long r3 = Z.J.b(r0, r1, r2, r3, r4)
            return r3
    }

    public static final boolean c(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final float d(long r4) {
            r0 = 63
            long r0 = r0 & r4
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 56
            long r4 = r4 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r0
            double r4 = Y.f.D(r4)
            float r4 = (float) r4
            r5 = 1132396544(0x437f0000, float:255.0)
        L16:
            float r4 = r4 / r5
            goto L26
        L18:
            r0 = 6
            long r4 = r4 >>> r0
            r0 = 1023(0x3ff, double:5.054E-321)
            long r4 = r4 & r0
            double r4 = Y.f.D(r4)
            float r4 = (float) r4
            r5 = 1149222912(0x447fc000, float:1023.0)
            goto L16
        L26:
            return r4
    }

    public static final float e(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 32
            long r5 = r5 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = Y.f.D(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            goto L62
        L18:
            r0 = 16
            long r5 = r5 >>> r0
            r1 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r1
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r5
            int r6 = r6 >>> 10
            r2 = 31
            r6 = r6 & r2
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L46
            if (r5 == 0) goto L43
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = Z.z.f3295a
            float r5 = r5 - r6
            if (r1 != 0) goto L41
            goto L62
        L41:
            float r5 = -r5
            goto L62
        L43:
            r5 = 0
            r6 = r5
            goto L58
        L46:
            int r5 = r5 << 13
            if (r6 != r2) goto L55
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L51
            r2 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r2
        L51:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L58
        L55:
            int r6 = r6 + 112
            goto L51
        L58:
            int r0 = r1 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
        L62:
            return r5
    }

    public static final a0.AbstractC0223c f(long r2) {
            float[] r0 = a0.C0224d.f3332a
            r0 = 63
            long r2 = r2 & r0
            int r2 = (int) r2
            a0.c[] r3 = a0.C0224d.f3352u
            r2 = r3[r2]
            return r2
    }

    public static final float g(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 40
            long r5 = r5 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = Y.f.D(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            goto L62
        L18:
            r0 = 32
            long r5 = r5 >>> r0
            r0 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r0
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r5
            int r6 = r6 >>> 10
            r1 = 31
            r6 = r6 & r1
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L46
            if (r5 == 0) goto L43
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = Z.z.f3295a
            float r5 = r5 - r6
            if (r0 != 0) goto L41
            goto L62
        L41:
            float r5 = -r5
            goto L62
        L43:
            r5 = 0
            r6 = r5
            goto L58
        L46:
            int r5 = r5 << 13
            if (r6 != r1) goto L55
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L51
            r1 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r1
        L51:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L58
        L55:
            int r6 = r6 + 112
            goto L51
        L58:
            int r0 = r0 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
        L62:
            return r5
    }

    public static final float h(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 48
            if (r0 != 0) goto L18
            long r5 = r5 >>> r1
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = Y.f.D(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            goto L60
        L18:
            long r5 = r5 >>> r1
            r0 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r0
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r5
            int r6 = r6 >>> 10
            r1 = 31
            r6 = r6 & r1
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L44
            if (r5 == 0) goto L41
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = Z.z.f3295a
            float r5 = r5 - r6
            if (r0 != 0) goto L3f
            goto L60
        L3f:
            float r5 = -r5
            goto L60
        L41:
            r5 = 0
            r6 = r5
            goto L56
        L44:
            int r5 = r5 << 13
            if (r6 != r1) goto L53
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L4f
            r1 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r1
        L4f:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L56
        L53:
            int r6 = r6 + 112
            goto L4f
        L56:
            int r0 = r0 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
        L60:
            return r5
    }

    public static java.lang.String i(long r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Color("
            r0.<init>(r1)
            float r1 = h(r3)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = g(r3)
            r0.append(r2)
            r0.append(r1)
            float r2 = e(r3)
            r0.append(r2)
            r0.append(r1)
            float r2 = d(r3)
            r0.append(r2)
            r0.append(r1)
            a0.c r3 = f(r3)
            java.lang.String r3 = r3.f3329a
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof Z.C0218t
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            Z.t r7 = (Z.C0218t) r7
            long r2 = r7.f3290a
            long r4 = r6.f3290a
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L11
            goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f3290a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f3290a
            java.lang.String r0 = i(r0)
            return r0
    }
}
