package a0;
/* renamed from: a0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0226f extends a0.C0227g {

    /* renamed from: e  reason: collision with root package name */
    public final a0.C0237q f3353e;

    /* renamed from: f  reason: collision with root package name */
    public final a0.C0237q f3354f;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f3355g;

    public C0226f(a0.C0237q r17, a0.C0237q r18, int r19) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 3
            r7 = 0
            r0.<init>(r2, r1, r2, r7)
            r0.f3353e = r1
            r0.f3354f = r2
            a0.s r7 = r2.f3380d
            a0.s r8 = r1.f3380d
            boolean r7 = a0.AbstractC0230j.d(r8, r7)
            float[] r1 = r1.f3385i
            float[] r9 = r2.f3386j
            if (r7 == 0) goto L25
            float[] r1 = a0.AbstractC0230j.h(r9, r1)
            goto L8c
        L25:
            float[] r7 = r8.a()
            a0.s r10 = r2.f3380d
            float[] r11 = r10.a()
            a0.s r12 = a0.AbstractC0230j.f3362b
            boolean r8 = a0.AbstractC0230j.d(r8, r12)
            float[] r13 = a0.AbstractC0230j.f3365e
            a0.a r14 = a0.C0221a.f3322b
            float[] r14 = r14.f3323a
            java.lang.String r15 = "copyOf(this, size)"
            if (r8 != 0) goto L4e
            float[] r8 = java.util.Arrays.copyOf(r13, r6)
            D1.i.d(r8, r15)
            float[] r8 = a0.AbstractC0230j.c(r14, r7, r8)
            float[] r1 = a0.AbstractC0230j.h(r8, r1)
        L4e:
            boolean r8 = a0.AbstractC0230j.d(r10, r12)
            if (r8 != 0) goto L69
            float[] r8 = java.util.Arrays.copyOf(r13, r6)
            D1.i.d(r8, r15)
            float[] r8 = a0.AbstractC0230j.c(r14, r11, r8)
            float[] r2 = r2.f3385i
            float[] r2 = a0.AbstractC0230j.h(r8, r2)
            float[] r9 = a0.AbstractC0230j.g(r2)
        L69:
            r2 = r19
            if (r2 != r6) goto L88
            r2 = r7[r5]
            r8 = r11[r5]
            float r2 = r2 / r8
            r8 = r7[r4]
            r10 = r11[r4]
            float r8 = r8 / r10
            r7 = r7[r3]
            r10 = r11[r3]
            float r7 = r7 / r10
            float[] r6 = new float[r6]
            r6[r5] = r2
            r6[r4] = r8
            r6[r3] = r7
            float[] r1 = a0.AbstractC0230j.i(r6, r1)
        L88:
            float[] r1 = a0.AbstractC0230j.h(r9, r1)
        L8c:
            r0.f3355g = r1
            return
    }

    @Override // a0.C0227g
    public final long a(long r8) {
            r7 = this;
            float r0 = Z.C0218t.h(r8)
            float r1 = Z.C0218t.g(r8)
            float r2 = Z.C0218t.e(r8)
            float r8 = Z.C0218t.d(r8)
            a0.q r9 = r7.f3353e
            double r3 = (double) r0
            a0.m r9 = r9.f3392p
            double r3 = r9.b(r3)
            float r0 = (float) r3
            double r3 = (double) r1
            double r3 = r9.b(r3)
            float r1 = (float) r3
            double r2 = (double) r2
            double r2 = r9.b(r2)
            float r9 = (float) r2
            float[] r2 = r7.f3355g
            r3 = 0
            r3 = r2[r3]
            float r3 = r3 * r0
            r4 = 3
            r4 = r2[r4]
            float r4 = r4 * r1
            float r4 = r4 + r3
            r3 = 6
            r3 = r2[r3]
            float r3 = r3 * r9
            float r3 = r3 + r4
            r4 = 1
            r4 = r2[r4]
            float r4 = r4 * r0
            r5 = 4
            r5 = r2[r5]
            float r5 = r5 * r1
            float r5 = r5 + r4
            r4 = 7
            r4 = r2[r4]
            float r4 = r4 * r9
            float r4 = r4 + r5
            r5 = 2
            r5 = r2[r5]
            float r5 = r5 * r0
            r0 = 5
            r0 = r2[r0]
            float r0 = r0 * r1
            float r0 = r0 + r5
            r1 = 8
            r1 = r2[r1]
            float r1 = r1 * r9
            float r1 = r1 + r0
            a0.q r9 = r7.f3354f
            a0.m r0 = r9.f3389m
            double r2 = (double) r3
            double r2 = r0.b(r2)
            float r0 = (float) r2
            double r2 = (double) r4
            a0.m r4 = r9.f3389m
            double r2 = r4.b(r2)
            float r2 = (float) r2
            double r5 = (double) r1
            double r3 = r4.b(r5)
            float r1 = (float) r3
            long r8 = Z.J.b(r0, r2, r1, r8, r9)
            return r8
    }
}
