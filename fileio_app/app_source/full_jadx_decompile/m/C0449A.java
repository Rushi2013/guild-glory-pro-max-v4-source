package m;
/* renamed from: m.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0449A implements m.InterfaceC0475z {

    /* renamed from: a  reason: collision with root package name */
    public final float f4640a;

    /* renamed from: b  reason: collision with root package name */
    public final m.P f4641b;

    public C0449A(float r5, float r6, float r7) {
            r4 = this;
            r4.<init>()
            r4.f4640a = r7
            m.P r7 = new m.P
            r7.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r7.f4693a = r0
            r1 = 4632233691727265792(0x4049000000000000, double:50.0)
            double r1 = java.lang.Math.sqrt(r1)
            r7.f4694b = r1
            r7.f4699g = r0
            r0 = 0
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 < 0) goto L3c
            r7.f4699g = r5
            r5 = 0
            r7.f4695c = r5
            double r1 = r1 * r1
            float r1 = (float) r1
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L34
            double r0 = (double) r6
            double r0 = java.lang.Math.sqrt(r0)
            r7.f4694b = r0
            r7.f4695c = r5
            r4.f4641b = r7
            return
        L34:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Spring stiffness constant must be positive."
            r5.<init>(r6)
            throw r5
        L3c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Damping ratio must be non-negative"
            r5.<init>(r6)
            throw r5
    }

    @Override // m.InterfaceC0475z
    public final float b(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            m.P r0 = r2.f4641b
            r0.f4693a = r6
            long r3 = r0.a(r5, r7, r3)
            r5 = 32
            long r3 = r3 >> r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            return r3
    }

    @Override // m.InterfaceC0475z
    public final float c(long r3, float r5, float r6, float r7) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 / r0
            m.P r0 = r2.f4641b
            r0.f4693a = r6
            long r3 = r0.a(r5, r7, r3)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            return r3
    }

    @Override // m.InterfaceC0475z
    public final long d(float r31, float r32, float r33) {
            r30 = this;
            r0 = r30
            m.P r1 = r0.f4641b
            double r2 = r1.f4694b
            double r2 = r2 * r2
            float r2 = (float) r2
            float r1 = r1.f4699g
            float r3 = r31 - r32
            float r4 = r0.f4640a
            float r3 = r3 / r4
            float r4 = r33 / r4
            r5 = 0
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L1d
            r1 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
            goto L2ca
        L1d:
            double r5 = (double) r2
            double r1 = (double) r1
            double r7 = (double) r4
            double r3 = (double) r3
            r9 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r9
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = r1 * r11
            double r15 = java.lang.Math.sqrt(r5)
            double r13 = r13 * r15
            double r15 = r13 * r13
            r17 = 4616189618054758400(0x4010000000000000, double:4.0)
            double r5 = r5 * r17
            double r15 = r15 - r5
            double r5 = -r13
            r13 = 0
            int r17 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r17 >= 0) goto L4b
            m.r r11 = new m.r
            double r18 = java.lang.Math.abs(r15)
            r20 = r9
            double r9 = java.lang.Math.sqrt(r18)
            r11.<init>(r13, r9)
            goto L56
        L4b:
            r20 = r9
            m.r r11 = new m.r
            double r9 = java.lang.Math.sqrt(r15)
            r11.<init>(r9, r13)
        L56:
            double r9 = r11.f4890a
            double r9 = r9 + r5
            r18 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r9 = r9 * r18
            r11.f4890a = r9
            double r9 = r11.f4891b
            double r9 = r9 * r18
            r11.f4891b = r9
            if (r17 >= 0) goto L76
            m.r r9 = new m.r
            double r15 = java.lang.Math.abs(r15)
            r12 = r11
            double r10 = java.lang.Math.sqrt(r15)
            r9.<init>(r13, r10)
            goto L80
        L76:
            r12 = r11
            m.r r9 = new m.r
            double r10 = java.lang.Math.sqrt(r15)
            r9.<init>(r10, r13)
        L80:
            double r10 = r9.f4890a
            r15 = -1
            double r13 = (double) r15
            double r10 = r10 * r13
            r22 = r1
            double r0 = r9.f4891b
            double r0 = r0 * r13
            double r10 = r10 + r5
            double r10 = r10 * r18
            r9.f4890a = r10
            double r0 = r0 * r18
            r9.f4891b = r0
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto La2
            int r5 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r5 != 0) goto La2
            r0 = 0
        L9f:
            r1 = r0
            goto L2ca
        La2:
            if (r2 >= 0) goto La5
            double r7 = -r7
        La5:
            double r0 = java.lang.Math.abs(r3)
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1c6
            r4 = r12
            double r2 = r4.f4890a
            double r13 = r9.f4890a
            double r22 = r2 * r0
            double r22 = r22 - r7
            double r7 = r2 - r13
            double r5 = r22 / r7
            double r0 = r0 - r5
            double r22 = r20 / r0
            double r22 = java.lang.Math.abs(r22)
            double r22 = java.lang.Math.log(r22)
            double r9 = r22 / r2
            double r22 = r20 / r5
            double r22 = java.lang.Math.abs(r22)
            double r22 = java.lang.Math.log(r22)
            double r11 = r22 / r13
            boolean r4 = java.lang.Double.isInfinite(r9)
            if (r4 != 0) goto Lf2
            boolean r4 = java.lang.Double.isNaN(r9)
            if (r4 != 0) goto Lf2
            boolean r4 = java.lang.Double.isInfinite(r11)
            if (r4 != 0) goto Lf3
            boolean r4 = java.lang.Double.isNaN(r11)
            if (r4 != 0) goto Lf3
            double r9 = java.lang.Math.max(r9, r11)
            goto Lf3
        Lf2:
            r9 = r11
        Lf3:
            double r11 = r0 * r2
            r31 = r9
            double r9 = -r5
            double r9 = r9 * r13
            double r9 = r11 / r9
            double r9 = java.lang.Math.log(r9)
            double r22 = r13 - r2
            double r9 = r9 / r22
            boolean r4 = java.lang.Double.isNaN(r9)
            if (r4 != 0) goto L10f
            r16 = 0
            int r4 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r4 > 0) goto L114
        L10f:
            r9 = r20
            r20 = r0
            goto L159
        L114:
            int r4 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r4 <= 0) goto L144
            double r22 = r2 * r9
            double r22 = java.lang.Math.exp(r22)
            double r22 = r22 * r0
            double r9 = r9 * r13
            double r9 = java.lang.Math.exp(r9)
            double r9 = r9 * r5
            double r9 = r9 + r22
            double r9 = -r9
            int r4 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r4 >= 0) goto L144
            r9 = 0
            int r4 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r4 <= 0) goto L13c
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 >= 0) goto L13c
            r9 = r20
            r16 = 0
            goto L140
        L13c:
            r16 = r31
            r9 = r20
        L140:
            double r9 = -r9
            r20 = r0
            goto L15c
        L144:
            r9 = r20
            double r16 = r5 * r13
            r20 = r0
            double r0 = r16 * r13
            double r0 = -r0
            double r16 = r11 * r2
            double r0 = r0 / r16
            double r0 = java.lang.Math.log(r0)
            double r0 = r0 / r7
            r16 = r0
            goto L15c
        L159:
            double r9 = -r9
            r16 = r31
        L15c:
            double r0 = r2 * r16
            double r0 = java.lang.Math.exp(r0)
            double r0 = r0 * r11
            double r7 = r5 * r13
            double r22 = r13 * r16
            double r22 = java.lang.Math.exp(r22)
            double r22 = r22 * r7
            double r22 = r22 + r0
            double r0 = java.lang.Math.abs(r22)
            r22 = 4547007122018943789(0x3f1a36e2eb1c432d, double:1.0E-4)
            int r0 = (r0 > r22 ? 1 : (r0 == r22 ? 0 : -1))
            if (r0 >= 0) goto L17e
            goto L2c0
        L17e:
            r0 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            r15 = 0
            r18 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
        L189:
            int r4 = (r18 > r0 ? 1 : (r18 == r0 ? 0 : -1))
            if (r4 <= 0) goto L2c0
            r0 = 100
            if (r15 >= r0) goto L2c0
            int r15 = r15 + 1
            double r0 = r2 * r16
            double r18 = java.lang.Math.exp(r0)
            double r18 = r18 * r20
            double r22 = r13 * r16
            double r24 = java.lang.Math.exp(r22)
            double r24 = r24 * r5
            double r24 = r24 + r18
            double r24 = r24 + r9
            double r0 = java.lang.Math.exp(r0)
            double r0 = r0 * r11
            double r18 = java.lang.Math.exp(r22)
            double r18 = r18 * r7
            double r18 = r18 + r0
            double r24 = r24 / r18
            double r0 = r16 - r24
            double r16 = r16 - r0
            double r18 = java.lang.Math.abs(r16)
            r16 = r0
            r0 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            goto L189
        L1c6:
            r4 = r12
            r9 = r20
            int r2 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r2 >= 0) goto L1e5
            double r2 = r4.f4890a
            double r5 = r2 * r0
            double r7 = r7 - r5
            double r4 = r4.f4891b
            double r7 = r7 / r4
            double r0 = r0 * r0
            double r7 = r7 * r7
            double r7 = r7 + r0
            double r0 = java.lang.Math.sqrt(r7)
            double r9 = r9 / r0
            double r0 = java.lang.Math.log(r9)
            double r16 = r0 / r2
            goto L2c0
        L1e5:
            double r2 = r4.f4890a
            double r4 = r2 * r0
            double r7 = r7 - r4
            double r11 = r9 / r0
            double r11 = java.lang.Math.abs(r11)
            double r11 = java.lang.Math.log(r11)
            double r11 = r11 / r2
            double r13 = r9 / r7
            double r13 = java.lang.Math.abs(r13)
            double r13 = java.lang.Math.log(r13)
            r20 = r13
            r6 = 0
        L202:
            r15 = 6
            if (r6 >= r15) goto L214
            double r20 = r20 / r2
            double r20 = java.lang.Math.abs(r20)
            double r20 = java.lang.Math.log(r20)
            double r20 = r13 - r20
            int r6 = r6 + 1
            goto L202
        L214:
            double r13 = r20 / r2
            boolean r6 = java.lang.Double.isInfinite(r11)
            if (r6 != 0) goto L233
            boolean r6 = java.lang.Double.isNaN(r11)
            if (r6 != 0) goto L233
            boolean r6 = java.lang.Double.isInfinite(r13)
            if (r6 != 0) goto L234
            boolean r6 = java.lang.Double.isNaN(r13)
            if (r6 != 0) goto L234
            double r11 = java.lang.Math.max(r11, r13)
            goto L234
        L233:
            r11 = r13
        L234:
            double r13 = r4 + r7
            double r13 = -r13
            double r20 = r2 * r7
            double r13 = r13 / r20
            double r20 = r2 * r13
            double r24 = java.lang.Math.exp(r20)
            double r24 = r24 * r0
            double r26 = r7 * r13
            double r20 = java.lang.Math.exp(r20)
            double r20 = r20 * r26
            r26 = r11
            double r11 = r20 + r24
            boolean r6 = java.lang.Double.isNaN(r13)
            if (r6 != 0) goto L27c
            r15 = 0
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 > 0) goto L25c
            goto L27c
        L25c:
            int r6 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r6 <= 0) goto L274
            double r11 = -r11
            int r6 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r6 >= 0) goto L274
            int r6 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r6 >= 0) goto L26f
            int r6 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r6 <= 0) goto L26f
            r13 = r15
            goto L271
        L26f:
            r13 = r26
        L271:
            double r9 = -r9
            r11 = r13
            goto L27f
        L274:
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r11 = r11 / r2
            double r11 = -r11
            double r13 = r0 / r7
            double r11 = r11 - r13
            goto L27f
        L27c:
            double r9 = -r9
            r11 = r26
        L27f:
            r16 = r11
            r6 = 0
            r11 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            r13 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
        L28c:
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 <= 0) goto L2c0
            r13 = 100
            if (r6 >= r13) goto L2c0
            int r6 = r6 + 1
            double r14 = r7 * r16
            double r14 = r14 + r0
            double r18 = r2 * r16
            double r20 = java.lang.Math.exp(r18)
            double r20 = r20 * r14
            double r20 = r20 + r9
            r14 = 1
            double r14 = (double) r14
            double r14 = r18 + r14
            double r14 = r14 * r7
            double r14 = r14 + r4
            double r18 = java.lang.Math.exp(r18)
            double r18 = r18 * r14
            double r20 = r20 / r18
            double r14 = r16 - r20
            double r16 = r16 - r14
            double r16 = java.lang.Math.abs(r16)
            r28 = r14
            r13 = r16
            r16 = r28
            goto L28c
        L2c0:
            r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r16
            long r0 = (long) r0
            goto L9f
        L2ca:
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 * r3
            return r1
    }

    @Override // m.InterfaceC0475z
    public final float e(float r1, float r2, float r3) {
            r0 = this;
            r1 = 0
            return r1
    }
}
