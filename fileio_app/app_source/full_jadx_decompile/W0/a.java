package W0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public java.lang.String f3025a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.String f3026b;

    /* renamed from: c  reason: collision with root package name */
    public java.util.List f3027c;

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof W0.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            W0.a r5 = (W0.a) r5
            java.lang.String r1 = r5.f3025a
            java.lang.String r3 = r4.f3025a
            boolean r1 = java.util.Objects.equals(r3, r1)
            if (r1 == 0) goto L2b
            java.lang.String r1 = r4.f3026b
            java.lang.String r3 = r5.f3026b
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            java.util.List r1 = r4.f3027c
            java.util.List r5 = r5.f3027c
            boolean r5 = java.util.Objects.equals(r1, r5)
            if (r5 == 0) goto L2b
            goto L2c
        L2b:
            r0 = r2
        L2c:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f3026b
            java.util.List r1 = r3.f3027c
            java.lang.String r2 = r3.f3025a
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0, r1}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
