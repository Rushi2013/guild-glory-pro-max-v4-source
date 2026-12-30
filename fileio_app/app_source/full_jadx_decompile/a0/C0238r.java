package a0;
/* renamed from: a0.r  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0238r {

    /* renamed from: a  reason: collision with root package name */
    public final double f3394a;

    /* renamed from: b  reason: collision with root package name */
    public final double f3395b;

    /* renamed from: c  reason: collision with root package name */
    public final double f3396c;

    /* renamed from: d  reason: collision with root package name */
    public final double f3397d;

    /* renamed from: e  reason: collision with root package name */
    public final double f3398e;

    /* renamed from: f  reason: collision with root package name */
    public final double f3399f;

    /* renamed from: g  reason: collision with root package name */
    public final double f3400g;

    public /* synthetic */ C0238r(double r16, double r18, double r20, double r22, double r24) {
            r15 = this;
            r13 = 0
            r11 = 0
            r0 = r15
            r1 = r16
            r3 = r18
            r5 = r20
            r7 = r22
            r9 = r24
            r0.<init>(r1, r3, r5, r7, r9, r11, r13)
            return
    }

    public C0238r(double r2, double r4, double r6, double r8, double r10, double r12, double r14) {
            r1 = this;
            r1.<init>()
            r1.f3394a = r2
            r1.f3395b = r4
            r1.f3396c = r6
            r1.f3397d = r8
            r1.f3398e = r10
            r1.f3399f = r12
            r1.f3400g = r14
            boolean r0 = java.lang.Double.isNaN(r4)
            if (r0 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r6)
            if (r6 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r8)
            if (r6 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r10)
            if (r6 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r12)
            if (r6 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r14)
            if (r6 != 0) goto Lb4
            boolean r6 = java.lang.Double.isNaN(r2)
            if (r6 != 0) goto Lb4
            r6 = 0
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 < 0) goto La0
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 > 0) goto La0
            int r14 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r14 != 0) goto L5c
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 == 0) goto L54
            int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r14 == 0) goto L54
            goto L5c
        L54:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter a or g is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L5c:
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L6d
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 == 0) goto L65
            goto L6d
        L65:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter c is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L6d:
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 != 0) goto L72
            goto L76
        L72:
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 != 0) goto L83
        L76:
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 == 0) goto L7b
            goto L83
        L7b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter a or g is zero, and c is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L83:
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 < 0) goto L98
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L90
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L90
            return
        L90:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The transfer function must be positive or increasing"
            r2.<init>(r3)
            throw r2
        L98:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The transfer function must be increasing"
            r2.<init>(r3)
            throw r2
        La0:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Parameter d must be in the range [0..1], was "
            r3.<init>(r4)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lb4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameters cannot be NaN"
            r2.<init>(r3)
            throw r2
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof a0.C0238r
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            a0.r r8 = (a0.C0238r) r8
            double r3 = r8.f3394a
            double r5 = r7.f3394a
            int r1 = java.lang.Double.compare(r5, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.f3395b
            double r5 = r8.f3395b
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L22
            return r2
        L22:
            double r3 = r7.f3396c
            double r5 = r8.f3396c
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            double r3 = r7.f3397d
            double r5 = r8.f3397d
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L38
            return r2
        L38:
            double r3 = r7.f3398e
            double r5 = r8.f3398e
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L43
            return r2
        L43:
            double r3 = r7.f3399f
            double r5 = r8.f3399f
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L4e
            return r2
        L4e:
            double r3 = r7.f3400g
            double r5 = r8.f3400g
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L59
            return r2
        L59:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            double r0 = r4.f3394a
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r4.f3395b
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f3396c
            int r0 = java.lang.Double.hashCode(r2)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r4.f3397d
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f3398e
            int r0 = java.lang.Double.hashCode(r2)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r4.f3399f
            int r1 = java.lang.Double.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            double r2 = r4.f3400g
            int r0 = java.lang.Double.hashCode(r2)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransferParameters(gamma="
            r0.<init>(r1)
            double r1 = r3.f3394a
            r0.append(r1)
            java.lang.String r1 = ", a="
            r0.append(r1)
            double r1 = r3.f3395b
            r0.append(r1)
            java.lang.String r1 = ", b="
            r0.append(r1)
            double r1 = r3.f3396c
            r0.append(r1)
            java.lang.String r1 = ", c="
            r0.append(r1)
            double r1 = r3.f3397d
            r0.append(r1)
            java.lang.String r1 = ", d="
            r0.append(r1)
            double r1 = r3.f3398e
            r0.append(r1)
            java.lang.String r1 = ", e="
            r0.append(r1)
            double r1 = r3.f3399f
            r0.append(r1)
            java.lang.String r1 = ", f="
            r0.append(r1)
            double r1 = r3.f3400g
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
