package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n {

    /* renamed from: c  reason: collision with root package name */
    public static final K0.n f1842c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final K0.n f1843d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f1844a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1845b;

    static {
            K0.n r0 = new K0.n
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            K0.n.f1842c = r0
            K0.n r0 = new K0.n
            r1 = 1
            r0.<init>(r1, r1)
            K0.n.f1843d = r0
            return
    }

    public n(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f1844a = r1
            r0.f1845b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K0.n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.n r5 = (K0.n) r5
            int r1 = r5.f1844a
            int r3 = r4.f1844a
            if (r3 != r1) goto L1a
            boolean r1 = r4.f1845b
            boolean r5 = r5.f1845b
            if (r1 == r5) goto L19
            return r2
        L19:
            return r0
        L1a:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1844a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r2.f1845b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            K0.n r0 = K0.n.f1842c
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = "TextMotion.Static"
            goto L18
        Lb:
            K0.n r0 = K0.n.f1843d
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "TextMotion.Animated"
            goto L18
        L16:
            java.lang.String r0 = "Invalid"
        L18:
            return r0
    }
}
