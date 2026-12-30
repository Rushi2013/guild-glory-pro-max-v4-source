package f0;
/* renamed from: f0.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0330i extends f0.AbstractC0341t {

    /* renamed from: b  reason: collision with root package name */
    public final float f4108b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4109c;

    /* renamed from: d  reason: collision with root package name */
    public final float f4110d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4111e;

    /* renamed from: f  reason: collision with root package name */
    public final float f4112f;

    /* renamed from: g  reason: collision with root package name */
    public final float f4113g;

    public C0330i(float r3, float r4, float r5, float r6, float r7, float r8) {
            r2 = this;
            r0 = 2
            r1 = 1
            r2.<init>(r0, r1)
            r2.f4108b = r3
            r2.f4109c = r4
            r2.f4110d = r5
            r2.f4111e = r6
            r2.f4112f = r7
            r2.f4113g = r8
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof f0.C0330i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            f0.i r5 = (f0.C0330i) r5
            float r1 = r5.f4108b
            float r3 = r4.f4108b
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f4109c
            float r3 = r5.f4109c
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.f4110d
            float r3 = r5.f4110d
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r4.f4111e
            float r3 = r5.f4111e
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L38
            return r2
        L38:
            float r1 = r4.f4112f
            float r3 = r5.f4112f
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L43
            return r2
        L43:
            float r1 = r4.f4113g
            float r5 = r5.f4113g
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f4108b
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4109c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4110d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4111e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4112f
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f4113g
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CurveTo(x1="
            r0.<init>(r1)
            float r1 = r3.f4108b
            r0.append(r1)
            java.lang.String r1 = ", y1="
            r0.append(r1)
            float r1 = r3.f4109c
            r0.append(r1)
            java.lang.String r1 = ", x2="
            r0.append(r1)
            float r1 = r3.f4110d
            r0.append(r1)
            java.lang.String r1 = ", y2="
            r0.append(r1)
            float r1 = r3.f4111e
            r0.append(r1)
            java.lang.String r1 = ", x3="
            r0.append(r1)
            float r1 = r3.f4112f
            r0.append(r1)
            java.lang.String r1 = ", y3="
            r0.append(r1)
            float r1 = r3.f4113g
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
