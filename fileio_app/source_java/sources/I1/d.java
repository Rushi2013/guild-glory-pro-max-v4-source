package I1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends I1.b {

    /* renamed from: g  reason: collision with root package name */
    public static final I1.d f1777g = null;

    static {
            I1.d r0 = new I1.d
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2, r1)
            I1.d.f1777g = r0
            return
    }

    @Override // I1.b
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof I1.d
            if (r0 == 0) goto L23
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L13
            r0 = r3
            I1.d r0 = (I1.d) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L21
        L13:
            I1.d r3 = (I1.d) r3
            int r0 = r3.f1770d
            int r1 = r2.f1770d
            if (r1 != r0) goto L23
            int r3 = r3.f1771e
            int r0 = r2.f1771e
            if (r0 != r3) goto L23
        L21:
            r3 = 1
            goto L24
        L23:
            r3 = 0
        L24:
            return r3
    }

    @Override // I1.b
    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L8
            r0 = -1
            goto Lf
        L8:
            int r0 = r2.f1770d
            int r0 = r0 * 31
            int r1 = r2.f1771e
            int r0 = r0 + r1
        Lf:
            return r0
    }

    @Override // I1.b
    public final boolean isEmpty() {
            r2 = this;
            int r0 = r2.f1770d
            int r1 = r2.f1771e
            if (r0 <= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // I1.b
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r2.f1770d
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            int r1 = r2.f1771e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
