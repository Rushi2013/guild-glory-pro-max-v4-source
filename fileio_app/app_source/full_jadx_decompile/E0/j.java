package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final int f987a;

    public /* synthetic */ j(int r1) {
            r0 = this;
            r0.<init>()
            r0.f987a = r1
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

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof E0.j
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            E0.j r3 = (E0.j) r3
            int r3 = r3.f987a
            int r0 = r2.f987a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f987a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            r0 = 0
            int r1 = r2.f987a
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto Lc
            java.lang.String r0 = "Normal"
            goto L18
        Lc:
            r0 = 1
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "Italic"
            goto L18
        L16:
            java.lang.String r0 = "Invalid"
        L18:
            return r0
    }
}
