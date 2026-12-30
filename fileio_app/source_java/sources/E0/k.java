package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final int f988a;

    public /* synthetic */ k(int r1) {
            r0 = this;
            r0.<init>()
            r0.f988a = r1
            return
    }

    public static final boolean a(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static java.lang.String b(int r1) {
            r0 = 0
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto La
            java.lang.String r1 = "None"
            goto L2a
        La:
            r0 = 1
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "All"
            goto L2a
        L14:
            r0 = 2
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "Weight"
            goto L2a
        L1e:
            r0 = 3
            boolean r1 = a(r1, r0)
            if (r1 == 0) goto L28
            java.lang.String r1 = "Style"
            goto L2a
        L28:
            java.lang.String r1 = "Invalid"
        L2a:
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof E0.k
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            E0.k r3 = (E0.k) r3
            int r3 = r3.f988a
            int r0 = r2.f988a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f988a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            int r0 = r1.f988a
            java.lang.String r0 = b(r0)
            return r0
    }
}
