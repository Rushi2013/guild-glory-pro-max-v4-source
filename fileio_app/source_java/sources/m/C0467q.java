package m;
/* renamed from: m.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0467q {

    /* renamed from: s  reason: collision with root package name */
    public static float[] f4871s;

    /* renamed from: a  reason: collision with root package name */
    public final float f4872a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4873b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4874c;

    /* renamed from: d  reason: collision with root package name */
    public final float f4875d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4876e;

    /* renamed from: f  reason: collision with root package name */
    public final float f4877f;

    /* renamed from: g  reason: collision with root package name */
    public final float f4878g;

    /* renamed from: h  reason: collision with root package name */
    public float f4879h;

    /* renamed from: i  reason: collision with root package name */
    public float f4880i;

    /* renamed from: j  reason: collision with root package name */
    public final float[] f4881j;

    /* renamed from: k  reason: collision with root package name */
    public final float f4882k;

    /* renamed from: l  reason: collision with root package name */
    public final float f4883l;

    /* renamed from: m  reason: collision with root package name */
    public final float f4884m;

    /* renamed from: n  reason: collision with root package name */
    public final float f4885n;

    /* renamed from: o  reason: collision with root package name */
    public final float f4886o;

    /* renamed from: p  reason: collision with root package name */
    public final float f4887p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f4888q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f4889r;

    static {
            return
    }

    public C0467q(int r18, float r19, float r20, float r21, float r22, float r23, float r24) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r17.<init>()
            r0.f4872a = r2
            r0.f4873b = r3
            r0.f4874c = r4
            r0.f4875d = r5
            r0.f4876e = r6
            r0.f4877f = r7
            float r8 = r6 - r4
            float r9 = r7 - r5
            r10 = 1
            r11 = 0
            if (r1 == r10) goto L33
            r13 = 4
            if (r1 == r13) goto L35
            r13 = 5
            if (r1 == r13) goto L2f
        L2d:
            r13 = 0
            goto L3a
        L2f:
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 >= 0) goto L2d
        L33:
            r13 = r10
            goto L3a
        L35:
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 <= 0) goto L2d
            goto L33
        L3a:
            r0.f4888q = r13
            float r14 = (float) r10
            float r2 = r3 - r2
            float r14 = r14 / r2
            r0.f4882k = r14
            r3 = 3
            if (r3 != r1) goto L47
            r1 = r10
            goto L48
        L47:
            r1 = 0
        L48:
            r3 = 101(0x65, float:1.42E-43)
            if (r1 != 0) goto L5f
            float r15 = java.lang.Math.abs(r8)
            r16 = 981668463(0x3a83126f, float:0.001)
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 < 0) goto L5f
            float r15 = java.lang.Math.abs(r9)
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 >= 0) goto L62
        L5f:
            r7 = r10
            goto L151
        L62:
            float[] r2 = new float[r3]
            r0.f4881j = r2
            if (r13 == 0) goto L6a
            r3 = -1
            goto L6b
        L6a:
            r3 = r10
        L6b:
            float r3 = (float) r3
            float r3 = r3 * r8
            r0.f4883l = r3
            if (r13 == 0) goto L73
            r3 = r10
            goto L74
        L73:
            r3 = -1
        L74:
            float r3 = (float) r3
            float r9 = r9 * r3
            r0.f4884m = r9
            if (r13 == 0) goto L7b
            r4 = r6
        L7b:
            r0.f4885n = r4
            if (r13 == 0) goto L81
            r3 = r5
            goto L82
        L81:
            r3 = r7
        L82:
            r0.f4886o = r3
            float r3 = r5 - r7
            float[] r4 = E0.a.a()
            int r4 = r4.length
            r6 = r11
            r7 = r6
            r9 = r7
            r5 = 0
        L8f:
            if (r5 >= r4) goto Ld9
            r13 = 4636033603912859648(0x4056800000000000, double:90.0)
            double r11 = (double) r5
            double r11 = r11 * r13
            float[] r13 = E0.a.a()
            int r13 = r13.length
            int r13 = r13 - r10
            double r13 = (double) r13
            double r11 = r11 / r13
            double r11 = java.lang.Math.toRadians(r11)
            float r11 = (float) r11
            double r11 = (double) r11
            double r13 = java.lang.Math.sin(r11)
            float r13 = (float) r13
            double r11 = java.lang.Math.cos(r11)
            float r11 = (float) r11
            float r13 = r13 * r8
            float r11 = r11 * r3
            if (r5 <= 0) goto Lcb
            float r7 = r13 - r7
            r19 = r3
            double r2 = (double) r7
            float r7 = r11 - r9
            r20 = r11
            double r10 = (double) r7
            double r2 = java.lang.Math.hypot(r2, r10)
            float r2 = (float) r2
            float r6 = r6 + r2
            float[] r2 = E0.a.a()
            r2[r5] = r6
            goto Lcf
        Lcb:
            r19 = r3
            r20 = r11
        Lcf:
            int r5 = r5 + 1
            r3 = r19
            r9 = r20
            r7 = r13
            r10 = 1
            r11 = 0
            goto L8f
        Ld9:
            r0.f4878g = r6
            float[] r2 = E0.a.a()
            int r2 = r2.length
            r3 = 0
        Le1:
            if (r3 >= r2) goto Lef
            float[] r4 = E0.a.a()
            r5 = r4[r3]
            float r5 = r5 / r6
            r4[r3] = r5
            int r3 = r3 + 1
            goto Le1
        Lef:
            float[] r2 = r0.f4881j
            int r3 = r2.length
            r4 = 0
        Lf3:
            if (r4 >= r3) goto L148
            float r5 = (float) r4
            int r6 = r2.length
            r7 = 1
            int r6 = r6 - r7
            float r6 = (float) r6
            float r5 = r5 / r6
            float[] r6 = E0.a.a()
            int r7 = r6.length
            r8 = 0
            int r6 = java.util.Arrays.binarySearch(r6, r8, r7, r5)
            if (r6 < 0) goto L116
            float r5 = (float) r6
            float[] r6 = E0.a.a()
            int r6 = r6.length
            r7 = 1
            int r6 = r6 - r7
            float r6 = (float) r6
            float r5 = r5 / r6
            r2[r4] = r5
            r9 = -1
            r10 = 0
            goto L145
        L116:
            r7 = 1
            r9 = -1
            if (r6 != r9) goto L11e
            r10 = 0
            r2[r4] = r10
            goto L145
        L11e:
            r10 = 0
            int r6 = -r6
            int r11 = r6 + (-2)
            int r6 = r6 - r7
            float r7 = (float) r11
            float[] r13 = E0.a.a()
            r13 = r13[r11]
            float r5 = r5 - r13
            float[] r13 = E0.a.a()
            r6 = r13[r6]
            float[] r13 = E0.a.a()
            r11 = r13[r11]
            float r6 = r6 - r11
            float r5 = r5 / r6
            float r5 = r5 + r7
            float[] r6 = E0.a.a()
            int r6 = r6.length
            r7 = 1
            int r6 = r6 - r7
            float r6 = (float) r6
            float r5 = r5 / r6
            r2[r4] = r5
        L145:
            int r4 = r4 + 1
            goto Lf3
        L148:
            float r2 = r0.f4878g
            float r3 = r0.f4882k
            float r2 = r2 * r3
            r0.f4887p = r2
            r10 = r1
            goto L16e
        L151:
            double r4 = (double) r9
            double r10 = (double) r8
            double r4 = java.lang.Math.hypot(r4, r10)
            float r1 = (float) r4
            r0.f4878g = r1
            float r1 = r1 * r14
            r0.f4887p = r1
            float r8 = r8 / r2
            r0.f4885n = r8
            float r9 = r9 / r2
            r0.f4886o = r9
            float[] r1 = new float[r3]
            r0.f4881j = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f4883l = r1
            r0.f4884m = r1
            r10 = r7
        L16e:
            r0.f4889r = r10
            return
    }

    public final float a() {
            r6 = this;
            float r0 = r6.f4883l
            float r1 = r6.f4880i
            float r0 = r0 * r1
            float r1 = r6.f4884m
            float r1 = -r1
            float r2 = r6.f4879h
            float r1 = r1 * r2
            double r2 = (double) r0
            double r4 = (double) r1
            double r1 = java.lang.Math.hypot(r2, r4)
            float r1 = (float) r1
            float r2 = r6.f4887p
            float r2 = r2 / r1
            boolean r1 = r6.f4888q
            if (r1 == 0) goto L1a
            float r0 = -r0
        L1a:
            float r0 = r0 * r2
            return r0
    }

    public final float b() {
            r6 = this;
            float r0 = r6.f4883l
            float r1 = r6.f4880i
            float r0 = r0 * r1
            float r1 = r6.f4884m
            float r1 = -r1
            float r2 = r6.f4879h
            float r1 = r1 * r2
            double r2 = (double) r0
            double r4 = (double) r1
            double r2 = java.lang.Math.hypot(r2, r4)
            float r0 = (float) r2
            float r2 = r6.f4887p
            float r2 = r2 / r0
            boolean r0 = r6.f4888q
            if (r0 == 0) goto L1c
            float r0 = -r1
            float r0 = r0 * r2
            goto L1e
        L1c:
            float r0 = r1 * r2
        L1e:
            return r0
    }

    public final void c(float r5) {
            r4 = this;
            boolean r0 = r4.f4888q
            if (r0 == 0) goto L8
            float r0 = r4.f4873b
            float r0 = r0 - r5
            goto Lc
        L8:
            float r0 = r4.f4872a
            float r0 = r5 - r0
        Lc:
            float r5 = r4.f4882k
            float r0 = r0 * r5
            r5 = 0
            int r1 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r1 > 0) goto L15
            goto L2f
        L15:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r1 < 0) goto L1c
            goto L2f
        L1c:
            float[] r5 = r4.f4881j
            int r1 = r5.length
            int r1 = r1 + (-1)
            float r1 = (float) r1
            float r0 = r0 * r1
            int r1 = (int) r0
            float r2 = (float) r1
            float r0 = r0 - r2
            r2 = r5[r1]
            int r1 = r1 + 1
            r5 = r5[r1]
            float r5 = r5 - r2
            float r5 = r5 * r0
            float r5 = r5 + r2
        L2f:
            r0 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r5 = r5 * r0
            double r0 = (double) r5
            double r2 = java.lang.Math.sin(r0)
            float r5 = (float) r2
            r4.f4879h = r5
            double r0 = java.lang.Math.cos(r0)
            float r5 = (float) r0
            r4.f4880i = r5
            return
    }
}
