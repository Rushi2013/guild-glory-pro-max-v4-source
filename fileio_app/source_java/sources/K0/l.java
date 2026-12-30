package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l {

    /* renamed from: c  reason: collision with root package name */
    public static final K0.l f1836c = null;

    /* renamed from: a  reason: collision with root package name */
    public final float f1837a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1838b;

    static {
            K0.l r0 = new K0.l
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r0.<init>(r1, r2)
            K0.l.f1836c = r0
            return
    }

    public l(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f1837a = r1
            r0.f1838b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K0.l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.l r5 = (K0.l) r5
            float r1 = r5.f1837a
            float r3 = r4.f1837a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L1d
            float r1 = r4.f1838b
            float r5 = r5.f1838b
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f1837a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f1838b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextGeometricTransform(scaleX="
            r0.<init>(r1)
            float r1 = r3.f1837a
            r0.append(r1)
            java.lang.String r1 = ", skewX="
            r0.append(r1)
            float r1 = r3.f1838b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
