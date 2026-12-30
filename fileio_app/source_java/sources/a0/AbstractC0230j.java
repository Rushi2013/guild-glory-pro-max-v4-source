package a0;
/* renamed from: a0.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0230j {

    /* renamed from: a  reason: collision with root package name */
    public static final a0.C0239s f3361a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final a0.C0239s f3362b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final a0.C0239s f3363c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final a0.C0239s f3364d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final float[] f3365e = null;

    static {
            a0.s r0 = new a0.s
            r1 = 1050591279(0x3e9ec02f, float:0.31006)
            r2 = 1050795961(0x3ea1dfb9, float:0.31616)
            r0.<init>(r1, r2)
            a0.AbstractC0230j.f3361a = r0
            a0.s r0 = new a0.s
            r1 = 1051786153(0x3eb0fba9, float:0.34567)
            r2 = 1052216656(0x3eb78d50, float:0.3585)
            r0.<init>(r1, r2)
            a0.AbstractC0230j.f3362b = r0
            a0.s r0 = new a0.s
            r1 = 1050981182(0x3ea4b33e, float:0.32168)
            r2 = 1051517717(0x3eace315, float:0.33767)
            r0.<init>(r1, r2)
            a0.AbstractC0230j.f3363c = r0
            a0.s r0 = new a0.s
            r1 = 1050680198(0x3ea01b86, float:0.31271)
            r2 = 1051227471(0x3ea8754f, float:0.32902)
            r0.<init>(r1, r2)
            a0.AbstractC0230j.f3364d = r0
            r0 = 3
            float[] r0 = new float[r0]
            r0 = {x003e: FILL_ARRAY_DATA  , data: [1064752793, 1065353216, 1062420357} // fill-array
            a0.AbstractC0230j.f3365e = r0
            return
    }

    public static a0.AbstractC0223c a(a0.AbstractC0223c r12) {
            a0.s r3 = a0.AbstractC0230j.f3362b
            a0.a r0 = a0.C0221a.f3322b
            long r1 = r12.f3330b
            long r4 = a0.AbstractC0222b.f3324a
            boolean r1 = a0.AbstractC0222b.a(r1, r4)
            if (r1 == 0) goto L49
            r1 = r12
            a0.q r1 = (a0.C0237q) r1
            a0.s r2 = r1.f3380d
            boolean r4 = d(r2, r3)
            if (r4 == 0) goto L1a
            goto L49
        L1a:
            float[] r12 = r3.a()
            float[] r0 = r0.f3323a
            float[] r2 = r2.a()
            float[] r12 = c(r0, r2, r12)
            float[] r0 = r1.f3385i
            float[] r4 = h(r12, r0)
            a0.q r12 = new a0.q
            a0.r r9 = r1.f3383g
            r10 = -1
            java.lang.String r2 = r1.f3329a
            float[] r5 = r1.f3384h
            a0.i r6 = r1.f3387k
            a0.i r7 = r1.f3390n
            float r8 = r1.f3381e
            float r11 = r1.f3382f
            r0 = r12
            r1 = r2
            r2 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L49:
            return r12
    }

    public static float b(float[] r7) {
            r0 = 0
            r0 = r7[r0]
            r1 = 1
            r1 = r7[r1]
            r2 = 2
            r2 = r7[r2]
            r3 = 3
            r3 = r7[r3]
            r4 = 4
            r4 = r7[r4]
            r5 = 5
            r7 = r7[r5]
            float r5 = r0 * r3
            float r6 = r1 * r4
            float r6 = r6 + r5
            float r5 = r2 * r7
            float r5 = r5 + r6
            float r3 = r3 * r4
            float r5 = r5 - r3
            float r1 = r1 * r2
            float r5 = r5 - r1
            float r0 = r0 * r7
            float r5 = r5 - r0
            r7 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r7
            r7 = 0
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 >= 0) goto L29
            float r5 = -r5
        L29:
            return r5
    }

    public static final float[] c(float[] r5, float[] r6, float[] r7) {
            j(r5, r6)
            j(r5, r7)
            r0 = 0
            r1 = r7[r0]
            r2 = r6[r0]
            float r1 = r1 / r2
            r2 = 1
            r3 = r7[r2]
            r4 = r6[r2]
            float r3 = r3 / r4
            r4 = 2
            r7 = r7[r4]
            r6 = r6[r4]
            float r7 = r7 / r6
            r6 = 3
            float[] r6 = new float[r6]
            r6[r0] = r1
            r6[r2] = r3
            r6[r4] = r7
            float[] r7 = g(r5)
            float[] r5 = i(r6, r5)
            float[] r5 = h(r7, r5)
            return r5
    }

    public static final boolean d(a0.C0239s r3, a0.C0239s r4) {
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            float r1 = r3.f3401a
            float r2 = r4.f3401a
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 981668463(0x3a83126f, float:0.001)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L22
            float r3 = r3.f3402b
            float r4 = r4.f3402b
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 >= 0) goto L22
            goto L23
        L22:
            r0 = 0
        L23:
            return r0
    }

    public static final a0.C0227g e(a0.AbstractC0223c r4, a0.AbstractC0223c r5, int r6) {
            if (r4 != r5) goto L9
            a0.e r5 = new a0.e
            r6 = 1
            r5.<init>(r4, r4, r6)
            goto L2c
        L9:
            long r0 = a0.AbstractC0222b.f3324a
            long r2 = r4.f3330b
            boolean r2 = a0.AbstractC0222b.a(r2, r0)
            if (r2 == 0) goto L26
            long r2 = r5.f3330b
            boolean r0 = a0.AbstractC0222b.a(r2, r0)
            if (r0 == 0) goto L26
            a0.f r0 = new a0.f
            a0.q r4 = (a0.C0237q) r4
            a0.q r5 = (a0.C0237q) r5
            r0.<init>(r4, r5, r6)
        L24:
            r5 = r0
            goto L2c
        L26:
            a0.g r0 = new a0.g
            r0.<init>(r4, r5, r6)
            goto L24
        L2c:
            return r5
    }

    public static float f(float r0, float r1, float r2, float r3) {
            float r0 = r0 * r3
            float r1 = r1 * r2
            float r0 = r0 - r1
            return r0
    }

    public static final float[] g(float[] r24) {
            r0 = r24
            r1 = 0
            r2 = r0[r1]
            r3 = 3
            r4 = r0[r3]
            r5 = 6
            r6 = r0[r5]
            r7 = 1
            r8 = r0[r7]
            r9 = 4
            r10 = r0[r9]
            r11 = 7
            r12 = r0[r11]
            r13 = 2
            r14 = r0[r13]
            r15 = 5
            r16 = r0[r15]
            r17 = 8
            r18 = r0[r17]
            float r19 = r10 * r18
            float r20 = r12 * r16
            float r19 = r19 - r20
            float r20 = r12 * r14
            float r21 = r8 * r18
            float r20 = r20 - r21
            float r21 = r8 * r16
            float r22 = r10 * r14
            float r21 = r21 - r22
            float r22 = r2 * r19
            float r23 = r4 * r20
            float r23 = r23 + r22
            float r22 = r6 * r21
            float r22 = r22 + r23
            int r0 = r0.length
            float[] r0 = new float[r0]
            float r19 = r19 / r22
            r0[r1] = r19
            float r20 = r20 / r22
            r0[r7] = r20
            float r21 = r21 / r22
            r0[r13] = r21
            float r1 = r6 * r16
            float r7 = r4 * r18
            float r1 = r1 - r7
            float r1 = r1 / r22
            r0[r3] = r1
            float r18 = r18 * r2
            float r1 = r6 * r14
            float r18 = r18 - r1
            float r18 = r18 / r22
            r0[r9] = r18
            float r14 = r14 * r4
            float r16 = r16 * r2
            float r14 = r14 - r16
            float r14 = r14 / r22
            r0[r15] = r14
            float r1 = r4 * r12
            float r3 = r6 * r10
            float r1 = r1 - r3
            float r1 = r1 / r22
            r0[r5] = r1
            float r6 = r6 * r8
            float r12 = r12 * r2
            float r6 = r6 - r12
            float r6 = r6 / r22
            r0[r11] = r6
            float r2 = r2 * r10
            float r4 = r4 * r8
            float r2 = r2 - r4
            float r2 = r2 / r22
            r0[r17] = r2
            return r0
    }

    public static final float[] h(float[] r27, float[] r28) {
            r0 = 0
            r1 = r27[r0]
            r2 = r28[r0]
            float r3 = r1 * r2
            r4 = 3
            r5 = r27[r4]
            r6 = 1
            r7 = r28[r6]
            float r8 = r5 * r7
            float r8 = r8 + r3
            r3 = 6
            r9 = r27[r3]
            r10 = 2
            r11 = r28[r10]
            float r12 = r9 * r11
            float r12 = r12 + r8
            r8 = r27[r6]
            float r13 = r8 * r2
            r14 = 4
            r15 = r27[r14]
            float r16 = r15 * r7
            float r16 = r16 + r13
            r13 = 7
            r17 = r27[r13]
            float r18 = r17 * r11
            float r18 = r18 + r16
            r16 = r27[r10]
            float r2 = r2 * r16
            r19 = 5
            r20 = r27[r19]
            float r7 = r7 * r20
            float r7 = r7 + r2
            r2 = 8
            r21 = r27[r2]
            float r11 = r11 * r21
            float r11 = r11 + r7
            r7 = r28[r4]
            float r22 = r1 * r7
            r23 = r28[r14]
            float r24 = r5 * r23
            float r24 = r24 + r22
            r22 = r28[r19]
            float r25 = r9 * r22
            float r25 = r25 + r24
            float r24 = r8 * r7
            float r26 = r15 * r23
            float r26 = r26 + r24
            float r24 = r17 * r22
            float r24 = r24 + r26
            float r7 = r7 * r16
            float r23 = r23 * r20
            float r23 = r23 + r7
            float r22 = r22 * r21
            float r22 = r22 + r23
            r7 = r28[r3]
            float r1 = r1 * r7
            r23 = r28[r13]
            float r5 = r5 * r23
            float r5 = r5 + r1
            r1 = r28[r2]
            float r9 = r9 * r1
            float r9 = r9 + r5
            float r8 = r8 * r7
            float r15 = r15 * r23
            float r15 = r15 + r8
            float r17 = r17 * r1
            float r17 = r17 + r15
            float r16 = r16 * r7
            float r20 = r20 * r23
            float r20 = r20 + r16
            float r21 = r21 * r1
            float r21 = r21 + r20
            r1 = 9
            float[] r1 = new float[r1]
            r1[r0] = r12
            r1[r6] = r18
            r1[r10] = r11
            r1[r4] = r25
            r1[r14] = r24
            r1[r19] = r22
            r1[r3] = r9
            r1[r13] = r17
            r1[r2] = r21
            return r1
    }

    public static final float[] i(float[] r19, float[] r20) {
            r0 = 0
            r1 = r19[r0]
            r2 = r20[r0]
            float r2 = r2 * r1
            r3 = 1
            r4 = r19[r3]
            r5 = r20[r3]
            float r5 = r5 * r4
            r6 = 2
            r7 = r19[r6]
            r8 = r20[r6]
            float r8 = r8 * r7
            r9 = 3
            r10 = r20[r9]
            float r10 = r10 * r1
            r11 = 4
            r12 = r20[r11]
            float r12 = r12 * r4
            r13 = 5
            r14 = r20[r13]
            float r14 = r14 * r7
            r15 = 6
            r16 = r20[r15]
            float r1 = r1 * r16
            r16 = 7
            r17 = r20[r16]
            float r4 = r4 * r17
            r17 = 8
            r18 = r20[r17]
            float r7 = r7 * r18
            r15 = 9
            float[] r15 = new float[r15]
            r15[r0] = r2
            r15[r3] = r5
            r15[r6] = r8
            r15[r9] = r10
            r15[r11] = r12
            r15[r13] = r14
            r0 = 6
            r15[r0] = r1
            r15[r16] = r4
            r15[r17] = r7
            return r15
    }

    public static final void j(float[] r8, float[] r9) {
            r0 = 0
            r1 = r9[r0]
            r2 = 1
            r3 = r9[r2]
            r4 = 2
            r5 = r9[r4]
            r6 = r8[r0]
            float r6 = r6 * r1
            r7 = 3
            r7 = r8[r7]
            float r7 = r7 * r3
            float r7 = r7 + r6
            r6 = 6
            r6 = r8[r6]
            float r6 = r6 * r5
            float r6 = r6 + r7
            r9[r0] = r6
            r0 = r8[r2]
            float r0 = r0 * r1
            r6 = 4
            r6 = r8[r6]
            float r6 = r6 * r3
            float r6 = r6 + r0
            r0 = 7
            r0 = r8[r0]
            float r0 = r0 * r5
            float r0 = r0 + r6
            r9[r2] = r0
            r0 = r8[r4]
            float r0 = r0 * r1
            r1 = 5
            r1 = r8[r1]
            float r1 = r1 * r3
            float r1 = r1 + r0
            r0 = 8
            r8 = r8[r0]
            float r8 = r8 * r5
            float r8 = r8 + r1
            r9[r4] = r8
            return
    }
}
