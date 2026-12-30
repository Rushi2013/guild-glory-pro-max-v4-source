package l;
/* renamed from: l.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0427a {

    /* renamed from: a  reason: collision with root package name */
    public final float f4552a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4553b;

    public C0427a(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f4552a = r1
            r0.f4553b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof l.C0427a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.a r5 = (l.C0427a) r5
            float r1 = r5.f4552a
            float r3 = r4.f4552a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.f4553b
            float r5 = r5.f4553b
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f4552a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f4553b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlingResult(distanceCoefficient="
            r0.<init>(r1)
            float r1 = r3.f4552a
            r0.append(r1)
            java.lang.String r1 = ", velocityCoefficient="
            r0.append(r1)
            float r1 = r3.f4553b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
