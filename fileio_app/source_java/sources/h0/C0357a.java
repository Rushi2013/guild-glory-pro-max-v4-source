package h0;
/* renamed from: h0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0357a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4173a;

    public /* synthetic */ C0357a(int r1) {
            r0 = this;
            r0.<init>()
            r0.f4173a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof h0.C0357a
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            h0.a r3 = (h0.C0357a) r3
            int r3 = r3.f4173a
            int r0 = r2.f4173a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f4173a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            r0 = 1
            int r1 = r2.f4173a
            if (r1 != r0) goto L8
            java.lang.String r0 = "Touch"
            goto L10
        L8:
            r0 = 2
            if (r1 != r0) goto Le
            java.lang.String r0 = "Keyboard"
            goto L10
        Le:
            java.lang.String r0 = "Error"
        L10:
            return r0
    }
}
