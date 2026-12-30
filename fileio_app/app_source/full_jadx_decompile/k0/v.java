package k0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final int f4486a;

    public /* synthetic */ v(int r1) {
            r0 = this;
            r0.<init>()
            r0.f4486a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof k0.v
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            k0.v r3 = (k0.v) r3
            int r3 = r3.f4486a
            int r0 = r2.f4486a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f4486a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerKeyboardModifiers(packedValue="
            r0.<init>(r1)
            int r1 = r2.f4486a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
