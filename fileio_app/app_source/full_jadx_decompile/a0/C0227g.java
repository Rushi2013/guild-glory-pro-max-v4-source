package a0;
/* renamed from: a0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0227g {

    /* renamed from: a  reason: collision with root package name */
    public final a0.AbstractC0223c f3356a;

    /* renamed from: b  reason: collision with root package name */
    public final a0.AbstractC0223c f3357b;

    /* renamed from: c  reason: collision with root package name */
    public final a0.AbstractC0223c f3358c;

    /* renamed from: d  reason: collision with root package name */
    public final float[] f3359d;

    public C0227g(a0.AbstractC0223c r12, a0.AbstractC0223c r13, int r14) {
            r11 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            long r4 = r12.f3330b
            long r6 = a0.AbstractC0222b.f3324a
            boolean r4 = a0.AbstractC0222b.a(r4, r6)
            if (r4 == 0) goto L13
            a0.c r4 = a0.AbstractC0230j.a(r12)
            goto L14
        L13:
            r4 = r12
        L14:
            long r8 = r13.f3330b
            boolean r5 = a0.AbstractC0222b.a(r8, r6)
            if (r5 == 0) goto L21
            a0.c r5 = a0.AbstractC0230j.a(r13)
            goto L22
        L21:
            r5 = r13
        L22:
            r8 = 0
            if (r14 != r3) goto L69
            long r9 = r12.f3330b
            boolean r14 = a0.AbstractC0222b.a(r9, r6)
            long r9 = r13.f3330b
            boolean r6 = a0.AbstractC0222b.a(r9, r6)
            if (r14 == 0) goto L36
            if (r6 == 0) goto L36
            goto L69
        L36:
            if (r14 != 0) goto L3a
            if (r6 == 0) goto L69
        L3a:
            if (r14 == 0) goto L3d
            goto L3e
        L3d:
            r12 = r13
        L3e:
            a0.q r12 = (a0.C0237q) r12
            float[] r7 = a0.AbstractC0230j.f3365e
            a0.s r12 = r12.f3380d
            if (r14 == 0) goto L4b
            float[] r14 = r12.a()
            goto L4c
        L4b:
            r14 = r7
        L4c:
            if (r6 == 0) goto L52
            float[] r7 = r12.a()
        L52:
            r12 = r14[r2]
            r6 = r7[r2]
            float r12 = r12 / r6
            r6 = r14[r1]
            r8 = r7[r1]
            float r6 = r6 / r8
            r14 = r14[r0]
            r7 = r7[r0]
            float r14 = r14 / r7
            float[] r8 = new float[r3]
            r8[r2] = r12
            r8[r1] = r6
            r8[r0] = r14
        L69:
            r11.<init>(r13, r4, r5, r8)
            return
    }

    public C0227g(a0.AbstractC0223c r1, a0.AbstractC0223c r2, a0.AbstractC0223c r3, float[] r4) {
            r0 = this;
            r0.<init>()
            r0.f3356a = r1
            r0.f3357b = r2
            r0.f3358c = r3
            r0.f3359d = r4
            return
    }

    public long a(long r10) {
            r9 = this;
            float r0 = Z.C0218t.h(r10)
            float r1 = Z.C0218t.g(r10)
            float r2 = Z.C0218t.e(r10)
            float r7 = Z.C0218t.d(r10)
            a0.c r10 = r9.f3357b
            long r3 = r10.d(r0, r1, r2)
            r11 = 32
            long r5 = r3 >> r11
            int r11 = (int) r5
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r10 = r10.e(r0, r1, r2)
            float[] r0 = r9.f3359d
            if (r0 == 0) goto L3e
            r1 = 0
            r1 = r0[r1]
            float r11 = r11 * r1
            r1 = 1
            r1 = r0[r1]
            float r3 = r3 * r1
            r1 = 2
            r0 = r0[r1]
            float r10 = r10 * r0
        L3e:
            r6 = r10
            r4 = r11
            r5 = r3
            a0.c r3 = r9.f3358c
            a0.c r8 = r9.f3356a
            long r10 = r3.f(r4, r5, r6, r7, r8)
            return r10
    }
}
