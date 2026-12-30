package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f3198a;

    public /* synthetic */ D(float[] r1) {
            r0 = this;
            r0.<init>()
            r0.f3198a = r1
            return
    }

    public static float[] a() {
            r0 = 16
            float[] r0 = new float[r0]
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0[r1] = r2
            r1 = 1
            r3 = 0
            r0[r1] = r3
            r1 = 2
            r0[r1] = r3
            r1 = 3
            r0[r1] = r3
            r1 = 4
            r0[r1] = r3
            r1 = 5
            r0[r1] = r2
            r1 = 6
            r0[r1] = r3
            r1 = 7
            r0[r1] = r3
            r1 = 8
            r0[r1] = r3
            r1 = 9
            r0[r1] = r3
            r1 = 10
            r0[r1] = r2
            r1 = 11
            r0[r1] = r3
            r1 = 12
            r0[r1] = r3
            r1 = 13
            r0[r1] = r3
            r1 = 14
            r0[r1] = r3
            r1 = 15
            r0[r1] = r2
            return r0
    }

    public static final long b(long r4, float[] r6) {
            float r0 = Y.c.d(r4)
            float r4 = Y.c.e(r4)
            r5 = 3
            r5 = r6[r5]
            float r5 = r5 * r0
            r1 = 7
            r1 = r6[r1]
            float r1 = r1 * r4
            float r1 = r1 + r5
            r5 = 15
            r5 = r6[r5]
            float r1 = r1 + r5
            r5 = 1
            float r2 = (float) r5
            float r2 = r2 / r1
            boolean r1 = java.lang.Float.isInfinite(r2)
            if (r1 != 0) goto L26
            boolean r1 = java.lang.Float.isNaN(r2)
            if (r1 != 0) goto L26
            goto L27
        L26:
            r2 = 0
        L27:
            r1 = 0
            r1 = r6[r1]
            float r1 = r1 * r0
            r3 = 4
            r3 = r6[r3]
            float r3 = r3 * r4
            float r3 = r3 + r1
            r1 = 12
            r1 = r6[r1]
            float r3 = r3 + r1
            float r3 = r3 * r2
            r5 = r6[r5]
            float r5 = r5 * r0
            r0 = 5
            r0 = r6[r0]
            float r0 = r0 * r4
            float r0 = r0 + r5
            r4 = 13
            r4 = r6[r4]
            float r0 = r0 + r4
            float r0 = r0 * r2
            long r4 = Y.d.z(r3, r0)
            return r4
    }

    public static final void c(float[] r10, Y.b r11) {
            float r0 = r11.f3089a
            float r1 = r11.f3090b
            long r0 = Y.d.z(r0, r1)
            long r0 = b(r0, r10)
            float r2 = r11.f3089a
            float r3 = r11.f3092d
            long r2 = Y.d.z(r2, r3)
            long r2 = b(r2, r10)
            float r4 = r11.f3091c
            float r5 = r11.f3090b
            long r4 = Y.d.z(r4, r5)
            long r4 = b(r4, r10)
            float r6 = r11.f3091c
            float r7 = r11.f3092d
            long r6 = Y.d.z(r6, r7)
            long r6 = b(r6, r10)
            float r10 = Y.c.d(r0)
            float r8 = Y.c.d(r2)
            float r10 = java.lang.Math.min(r10, r8)
            float r8 = Y.c.d(r4)
            float r9 = Y.c.d(r6)
            float r8 = java.lang.Math.min(r8, r9)
            float r10 = java.lang.Math.min(r10, r8)
            r11.f3089a = r10
            float r10 = Y.c.e(r0)
            float r8 = Y.c.e(r2)
            float r10 = java.lang.Math.min(r10, r8)
            float r8 = Y.c.e(r4)
            float r9 = Y.c.e(r6)
            float r8 = java.lang.Math.min(r8, r9)
            float r10 = java.lang.Math.min(r10, r8)
            r11.f3090b = r10
            float r10 = Y.c.d(r0)
            float r8 = Y.c.d(r2)
            float r10 = java.lang.Math.max(r10, r8)
            float r8 = Y.c.d(r4)
            float r9 = Y.c.d(r6)
            float r8 = java.lang.Math.max(r8, r9)
            float r10 = java.lang.Math.max(r10, r8)
            r11.f3091c = r10
            float r10 = Y.c.e(r0)
            float r0 = Y.c.e(r2)
            float r10 = java.lang.Math.max(r10, r0)
            float r0 = Y.c.e(r4)
            float r1 = Y.c.e(r6)
            float r0 = java.lang.Math.max(r0, r1)
            float r10 = java.lang.Math.max(r10, r0)
            r11.f3092d = r10
            return
    }

    public static final void d(float[] r6) {
            r0 = 0
            r1 = r0
        L2:
            r2 = 4
            if (r1 >= r2) goto L19
            r3 = r0
        L6:
            if (r3 >= r2) goto L16
            if (r1 != r3) goto Ld
            r4 = 1065353216(0x3f800000, float:1.0)
            goto Le
        Ld:
            r4 = 0
        Le:
            int r5 = r3 * 4
            int r5 = r5 + r1
            r6[r5] = r4
            int r3 = r3 + 1
            goto L6
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            return
    }

    public static final void e(float[] r20, float r21) {
            r0 = r21
            double r0 = (double) r0
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r2 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 0
            r3 = r20[r1]
            r4 = 4
            r5 = r20[r4]
            float r6 = r2 * r3
            float r7 = r0 * r5
            float r7 = r7 + r6
            float r6 = -r0
            float r3 = r3 * r6
            float r5 = r5 * r2
            float r5 = r5 + r3
            r3 = 1
            r8 = r20[r3]
            r9 = 5
            r10 = r20[r9]
            float r11 = r2 * r8
            float r12 = r0 * r10
            float r12 = r12 + r11
            float r8 = r8 * r6
            float r10 = r10 * r2
            float r10 = r10 + r8
            r8 = 2
            r11 = r20[r8]
            r13 = 6
            r14 = r20[r13]
            float r15 = r2 * r11
            float r16 = r0 * r14
            float r16 = r16 + r15
            float r11 = r11 * r6
            float r14 = r14 * r2
            float r14 = r14 + r11
            r11 = 3
            r15 = r20[r11]
            r17 = 7
            r18 = r20[r17]
            float r19 = r2 * r15
            float r0 = r0 * r18
            float r0 = r0 + r19
            float r6 = r6 * r15
            float r2 = r2 * r18
            float r2 = r2 + r6
            r20[r1] = r7
            r20[r3] = r12
            r20[r8] = r16
            r20[r11] = r0
            r20[r4] = r5
            r20[r9] = r10
            r20[r13] = r14
            r20[r17] = r2
            return
    }

    public static final void f(float[] r2, float r3, float r4, float r5) {
            r0 = 0
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 1
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 2
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 3
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r3 = 4
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 5
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 6
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 7
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 8
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 9
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 10
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 11
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            return
    }

    public static final void g(float[] r21, float[] r22) {
            r0 = r21
            r1 = r22
            r2 = 0
            float r3 = Z.J.j(r0, r2, r1, r2)
            r4 = 1
            float r5 = Z.J.j(r0, r2, r1, r4)
            r6 = 2
            float r7 = Z.J.j(r0, r2, r1, r6)
            r8 = 3
            float r9 = Z.J.j(r0, r2, r1, r8)
            float r10 = Z.J.j(r0, r4, r1, r2)
            float r11 = Z.J.j(r0, r4, r1, r4)
            float r12 = Z.J.j(r0, r4, r1, r6)
            float r13 = Z.J.j(r0, r4, r1, r8)
            float r14 = Z.J.j(r0, r6, r1, r2)
            float r15 = Z.J.j(r0, r6, r1, r4)
            float r16 = Z.J.j(r0, r6, r1, r6)
            float r17 = Z.J.j(r0, r6, r1, r8)
            float r18 = Z.J.j(r0, r8, r1, r2)
            float r19 = Z.J.j(r0, r8, r1, r4)
            float r20 = Z.J.j(r0, r8, r1, r6)
            float r1 = Z.J.j(r0, r8, r1, r8)
            r0[r2] = r3
            r0[r4] = r5
            r0[r6] = r7
            r0[r8] = r9
            r2 = 4
            r0[r2] = r10
            r2 = 5
            r0[r2] = r11
            r2 = 6
            r0[r2] = r12
            r2 = 7
            r0[r2] = r13
            r2 = 8
            r0[r2] = r14
            r2 = 9
            r0[r2] = r15
            r2 = 10
            r0[r2] = r16
            r2 = 11
            r0[r2] = r17
            r2 = 12
            r0[r2] = r18
            r2 = 13
            r0[r2] = r19
            r2 = 14
            r0[r2] = r20
            r2 = 15
            r0[r2] = r1
            return
    }

    public static final void h(float[] r7, float r8, float r9, float r10) {
            r0 = 0
            r0 = r7[r0]
            float r0 = r0 * r8
            r1 = 4
            r1 = r7[r1]
            float r1 = r1 * r9
            float r1 = r1 + r0
            r0 = 8
            r0 = r7[r0]
            float r0 = r0 * r10
            float r0 = r0 + r1
            r1 = 12
            r2 = r7[r1]
            float r0 = r0 + r2
            r2 = 1
            r2 = r7[r2]
            float r2 = r2 * r8
            r3 = 5
            r3 = r7[r3]
            float r3 = r3 * r9
            float r3 = r3 + r2
            r2 = 9
            r2 = r7[r2]
            float r2 = r2 * r10
            float r2 = r2 + r3
            r3 = 13
            r4 = r7[r3]
            float r2 = r2 + r4
            r4 = 2
            r4 = r7[r4]
            float r4 = r4 * r8
            r5 = 6
            r5 = r7[r5]
            float r5 = r5 * r9
            float r5 = r5 + r4
            r4 = 10
            r4 = r7[r4]
            float r4 = r4 * r10
            float r4 = r4 + r5
            r5 = 14
            r6 = r7[r5]
            float r4 = r4 + r6
            r6 = 3
            r6 = r7[r6]
            float r6 = r6 * r8
            r8 = 7
            r8 = r7[r8]
            float r8 = r8 * r9
            float r8 = r8 + r6
            r9 = 11
            r9 = r7[r9]
            float r9 = r9 * r10
            float r9 = r9 + r8
            r8 = 15
            r10 = r7[r8]
            float r9 = r9 + r10
            r7[r1] = r0
            r7[r3] = r2
            r7[r5] = r4
            r7[r8] = r9
            return
    }

    public static /* synthetic */ void i(float[] r1, float r2, float r3) {
            r0 = 0
            h(r1, r2, r3, r0)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Z.D
            r1 = 0
            if (r0 != 0) goto L6
            goto L14
        L6:
            Z.D r3 = (Z.D) r3
            float[] r3 = r3.f3198a
            float[] r0 = r2.f3198a
            boolean r3 = D1.i.a(r0, r3)
            if (r3 != 0) goto L13
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float[] r0 = r1.f3198a
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |"
            r0.<init>(r1)
            r1 = 0
            float[] r2 = r5.f3198a
            r1 = r2[r1]
            r0.append(r1)
            r1 = 32
            r0.append(r1)
            r3 = 1
            r3 = r2[r3]
            r0.append(r3)
            r0.append(r1)
            r3 = 2
            r3 = r2[r3]
            r0.append(r3)
            r0.append(r1)
            r3 = 3
            r3 = r2[r3]
            r0.append(r3)
            java.lang.String r3 = "|\n            |"
            r0.append(r3)
            r4 = 4
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 5
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 6
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 7
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r3)
            r4 = 8
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 9
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 10
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r1)
            r4 = 11
            r4 = r2[r4]
            r0.append(r4)
            r0.append(r3)
            r3 = 12
            r3 = r2[r3]
            r0.append(r3)
            r0.append(r1)
            r3 = 13
            r3 = r2[r3]
            r0.append(r3)
            r0.append(r1)
            r3 = 14
            r3 = r2[r3]
            r0.append(r3)
            r0.append(r1)
            r1 = 15
            r1 = r2[r1]
            r0.append(r1)
            java.lang.String r1 = "|\n        "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = L1.h.k0(r0)
            return r0
    }
}
