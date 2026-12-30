package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f3041a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f3041a = r1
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
            r0 = 1
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto La
            java.lang.String r1 = "Next"
            goto L53
        La:
            r0 = 2
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "Previous"
            goto L53
        L14:
            r0 = 3
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "Left"
            goto L53
        L1e:
            r0 = 4
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L28
            java.lang.String r1 = "Right"
            goto L53
        L28:
            r0 = 5
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L32
            java.lang.String r1 = "Up"
            goto L53
        L32:
            r0 = 6
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L3c
            java.lang.String r1 = "Down"
            goto L53
        L3c:
            r0 = 7
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L46
            java.lang.String r1 = "Enter"
            goto L53
        L46:
            r0 = 8
            boolean r1 = a(r1, r0)
            if (r1 == 0) goto L51
            java.lang.String r1 = "Exit"
            goto L53
        L51:
            java.lang.String r1 = "Invalid FocusDirection"
        L53:
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof X.b
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            X.b r3 = (X.b) r3
            int r3 = r3.f3041a
            int r0 = r2.f3041a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f3041a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            int r0 = r1.f3041a
            java.lang.String r0 = b(r0)
            return r0
    }
}
