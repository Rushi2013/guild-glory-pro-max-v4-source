package x0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final int f7794a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.<init>()
            r0.f7794a = r1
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
            boolean r0 = r3 instanceof x0.f
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            x0.f r3 = (x0.f) r3
            int r3 = r3.f7794a
            int r0 = r2.f7794a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f7794a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            int r0 = r2.f7794a
            r1 = 0
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto Lc
            java.lang.String r0 = "Button"
            goto L4a
        Lc:
            r1 = 1
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto L16
            java.lang.String r0 = "Checkbox"
            goto L4a
        L16:
            r1 = 2
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto L20
            java.lang.String r0 = "Switch"
            goto L4a
        L20:
            r1 = 3
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto L2a
            java.lang.String r0 = "RadioButton"
            goto L4a
        L2a:
            r1 = 4
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto L34
            java.lang.String r0 = "Tab"
            goto L4a
        L34:
            r1 = 5
            boolean r1 = a(r0, r1)
            if (r1 == 0) goto L3e
            java.lang.String r0 = "Image"
            goto L4a
        L3e:
            r1 = 6
            boolean r0 = a(r0, r1)
            if (r0 == 0) goto L48
            java.lang.String r0 = "DropdownList"
            goto L4a
        L48:
            java.lang.String r0 = "Unknown"
        L4a:
            return r0
    }
}
