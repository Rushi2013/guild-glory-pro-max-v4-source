package l0;
/* renamed from: l0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0444a {

    /* renamed from: a  reason: collision with root package name */
    public long f4622a;

    /* renamed from: b  reason: collision with root package name */
    public float f4623b;

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof l0.C0444a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l0.a r8 = (l0.C0444a) r8
            long r3 = r7.f4622a
            long r5 = r8.f4622a
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L15
            return r2
        L15:
            float r1 = r7.f4623b
            float r8 = r8.f4623b
            int r8 = java.lang.Float.compare(r1, r8)
            if (r8 == 0) goto L20
            return r2
        L20:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f4622a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f4623b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DataPointAtTime(time="
            r0.<init>(r1)
            long r1 = r3.f4622a
            r0.append(r1)
            java.lang.String r1 = ", dataPoint="
            r0.append(r1)
            float r1 = r3.f4623b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
