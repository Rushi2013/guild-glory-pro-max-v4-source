package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final H0.d f8170a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8171b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8172c;

    public p(H0.d r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f8170a = r1
            r0.f8171b = r2
            r0.f8172c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.p r5 = (z0.p) r5
            H0.d r1 = r5.f8170a
            H0.d r3 = r4.f8170a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f8171b
            int r3 = r5.f8171b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f8172c
            int r5 = r5.f8172c
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            H0.d r0 = r3.f8170a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f8171b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r1 = r3.f8172c
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphIntrinsicInfo(intrinsics="
            r0.<init>(r1)
            H0.d r1 = r3.f8170a
            r0.append(r1)
            java.lang.String r1 = ", startIndex="
            r0.append(r1)
            int r1 = r3.f8171b
            r0.append(r1)
            java.lang.String r1 = ", endIndex="
            r0.append(r1)
            int r1 = r3.f8172c
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
