package l;
/* renamed from: l.G  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0421G {

    /* renamed from: a  reason: collision with root package name */
    public final float f4540a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4541b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4542c;

    public C0421G(float r1, float r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f4540a = r1
            r0.f4541b = r2
            r0.f4542c = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof l.C0421G
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.G r8 = (l.C0421G) r8
            float r1 = r8.f4540a
            float r3 = r7.f4540a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r7.f4541b
            float r3 = r8.f4541b
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            long r3 = r7.f4542c
            long r5 = r8.f4542c
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 == 0) goto L2b
            return r2
        L2b:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f4540a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4541b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            long r1 = r3.f4542c
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlingInfo(initialVelocity="
            r0.<init>(r1)
            float r1 = r3.f4540a
            r0.append(r1)
            java.lang.String r1 = ", distance="
            r0.append(r1)
            float r1 = r3.f4541b
            r0.append(r1)
            java.lang.String r1 = ", duration="
            r0.append(r1)
            long r1 = r3.f4542c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
