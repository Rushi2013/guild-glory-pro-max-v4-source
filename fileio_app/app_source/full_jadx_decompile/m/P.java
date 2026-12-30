package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P {

    /* renamed from: a  reason: collision with root package name */
    public float f4693a;

    /* renamed from: b  reason: collision with root package name */
    public double f4694b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4695c;

    /* renamed from: d  reason: collision with root package name */
    public double f4696d;

    /* renamed from: e  reason: collision with root package name */
    public double f4697e;

    /* renamed from: f  reason: collision with root package name */
    public double f4698f;

    /* renamed from: g  reason: collision with root package name */
    public float f4699g;

    public final long a(float r17, float r18, long r19) {
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r0.f4695c
            r3 = 1
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto Lc
            goto L52
        Lc:
            float r2 = r0.f4693a
            r5 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L12f
            float r2 = r0.f4699g
            double r5 = (double) r2
            double r5 = r5 * r5
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L3c
            float r2 = -r2
            double r7 = (double) r2
            double r9 = r0.f4694b
            double r7 = r7 * r9
            double r11 = (double) r3
            double r5 = r5 - r11
            double r11 = java.lang.Math.sqrt(r5)
            double r11 = r11 * r9
            double r11 = r11 + r7
            r0.f4696d = r11
            float r2 = r0.f4699g
            float r2 = -r2
            double r7 = (double) r2
            double r9 = r0.f4694b
            double r7 = r7 * r9
            double r5 = java.lang.Math.sqrt(r5)
            double r5 = r5 * r9
            double r7 = r7 - r5
            r0.f4697e = r7
            goto L50
        L3c:
            r7 = 0
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 < 0) goto L50
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L50
            double r7 = r0.f4694b
            double r9 = (double) r3
            double r9 = r9 - r5
            double r5 = java.lang.Math.sqrt(r9)
            double r5 = r5 * r7
            r0.f4698f = r5
        L50:
            r0.f4695c = r3
        L52:
            float r2 = r0.f4693a
            float r2 = r17 - r2
            r5 = r19
            double r5 = (double) r5
            r7 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r5 = r5 / r7
            float r7 = r0.f4699g
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 <= 0) goto L96
            double r2 = (double) r2
            double r7 = r0.f4697e
            double r9 = r7 * r2
            double r11 = (double) r1
            double r9 = r9 - r11
            double r11 = r0.f4696d
            double r11 = r7 - r11
            double r9 = r9 / r11
            double r2 = r2 - r9
            double r7 = r7 * r5
            double r7 = java.lang.Math.exp(r7)
            double r7 = r7 * r2
            double r11 = r0.f4696d
            double r11 = r11 * r5
            double r11 = java.lang.Math.exp(r11)
            double r11 = r11 * r9
            double r11 = r11 + r7
            double r7 = r0.f4697e
            double r2 = r2 * r7
            double r7 = r7 * r5
            double r7 = java.lang.Math.exp(r7)
            double r7 = r7 * r2
            double r1 = r0.f4696d
            double r9 = r9 * r1
            double r1 = r1 * r5
            double r1 = java.lang.Math.exp(r1)
            double r1 = r1 * r9
            double r1 = r1 + r7
            goto L112
        L96:
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 != 0) goto Lc1
            double r3 = (double) r1
            double r7 = r0.f4694b
            double r1 = (double) r2
            double r9 = r7 * r1
            double r9 = r9 + r3
            double r3 = r9 * r5
            double r3 = r3 + r1
            double r1 = -r7
            double r1 = r1 * r5
            double r1 = java.lang.Math.exp(r1)
            double r11 = r1 * r3
            double r1 = r0.f4694b
            double r1 = -r1
            double r1 = r1 * r5
            double r1 = java.lang.Math.exp(r1)
            double r1 = r1 * r3
            double r3 = r0.f4694b
            double r3 = -r3
            double r1 = r1 * r3
            double r3 = r3 * r5
            double r3 = java.lang.Math.exp(r3)
            double r3 = r3 * r9
            double r1 = r1 + r3
            goto L112
        Lc1:
            double r3 = (double) r3
            double r8 = r0.f4698f
            double r3 = r3 / r8
            double r8 = (double) r7
            double r10 = r0.f4694b
            double r8 = r8 * r10
            double r12 = (double) r2
            double r8 = r8 * r12
            double r1 = (double) r1
            double r8 = r8 + r1
            double r8 = r8 * r3
            float r1 = -r7
            double r1 = (double) r1
            double r1 = r1 * r10
            double r1 = r1 * r5
            double r1 = java.lang.Math.exp(r1)
            double r3 = r0.f4698f
            double r3 = r3 * r5
            double r3 = java.lang.Math.cos(r3)
            double r3 = r3 * r12
            double r10 = r0.f4698f
            double r10 = r10 * r5
            double r10 = java.lang.Math.sin(r10)
            double r10 = r10 * r8
            double r10 = r10 + r3
            double r1 = r1 * r10
            double r3 = r0.f4694b
            double r10 = -r3
            double r10 = r10 * r1
            float r7 = r0.f4699g
            double r14 = (double) r7
            double r10 = r10 * r14
            float r7 = -r7
            double r14 = (double) r7
            double r14 = r14 * r3
            double r14 = r14 * r5
            double r3 = java.lang.Math.exp(r14)
            double r14 = r0.f4698f
            r17 = r1
            double r1 = -r14
            double r1 = r1 * r12
            double r14 = r14 * r5
            double r12 = java.lang.Math.sin(r14)
            double r12 = r12 * r1
            double r1 = r0.f4698f
            double r8 = r8 * r1
            double r1 = r1 * r5
            double r1 = java.lang.Math.cos(r1)
            double r1 = r1 * r8
            double r1 = r1 + r12
            double r1 = r1 * r3
            double r1 = r1 + r10
            r11 = r17
        L112:
            float r3 = r0.f4693a
            double r3 = (double) r3
            double r11 = r11 + r3
            float r3 = (float) r11
            float r1 = (float) r1
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r4 = (long) r1
            r1 = 32
            long r1 = r2 << r1
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r4 & r6
            long r1 = r1 | r3
            return r1
        L12f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Error: Final position of the spring must be set before the animation starts"
            r1.<init>(r2)
            throw r1
    }
}
