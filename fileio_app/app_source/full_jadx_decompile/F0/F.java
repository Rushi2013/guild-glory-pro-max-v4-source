package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f1221a;

    /* renamed from: b  reason: collision with root package name */
    public final D.N f1222b;

    public F(z0.C1011f r1, D.N r2) {
            r0 = this;
            r0.<init>()
            r0.f1221a = r1
            r0.f1222b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.F r5 = (F0.F) r5
            z0.f r1 = r5.f1221a
            z0.f r3 = r4.f1221a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            D.N r1 = r4.f1222b
            D.N r5 = r5.f1222b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            z0.f r0 = r2.f1221a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            D.N r1 = r2.f1222b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformedText(text="
            r0.<init>(r1)
            z0.f r1 = r2.f1221a
            r0.append(r1)
            java.lang.String r1 = ", offsetMapping="
            r0.append(r1)
            D.N r1 = r2.f1222b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
