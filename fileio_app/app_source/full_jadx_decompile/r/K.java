package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K {

    /* renamed from: a  reason: collision with root package name */
    public float f6448a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6449b;

    /* renamed from: c  reason: collision with root package name */
    public r.C0806w f6450c;

    public K() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f6448a = r0
            r0 = 1
            r1.f6449b = r0
            r0 = 0
            r1.f6450c = r0
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof r.K
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.K r5 = (r.K) r5
            float r1 = r4.f6448a
            float r3 = r5.f6448a
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f6449b
            boolean r3 = r5.f6449b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            r.w r1 = r4.f6450c
            r.w r5 = r5.f6450c
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L29
            return r2
        L29:
            r5 = 0
            boolean r5 = D1.i.a(r5, r5)
            if (r5 != 0) goto L31
            return r2
        L31:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f6448a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f6449b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r.w r2 = r3.f6450c
            if (r2 != 0) goto L15
            r2 = 0
            goto L19
        L15:
            int r2 = r2.hashCode()
        L19:
            int r0 = r0 + r2
            int r0 = r0 * r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowColumnParentData(weight="
            r0.<init>(r1)
            float r1 = r2.f6448a
            r0.append(r1)
            java.lang.String r1 = ", fill="
            r0.append(r1)
            boolean r1 = r2.f6449b
            r0.append(r1)
            java.lang.String r1 = ", crossAxisAlignment="
            r0.append(r1)
            r.w r1 = r2.f6450c
            r0.append(r1)
            java.lang.String r1 = ", flowLayoutData=null)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
