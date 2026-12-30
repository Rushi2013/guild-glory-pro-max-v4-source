package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1834a;

    public /* synthetic */ i(int r1) {
            r0 = this;
            r0.<init>()
            r0.f1834a = r1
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
            java.lang.String r1 = "Ltr"
            goto L3f
        La:
            r0 = 2
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "Rtl"
            goto L3f
        L14:
            r0 = 3
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "Content"
            goto L3f
        L1e:
            r0 = 4
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L28
            java.lang.String r1 = "ContentOrLtr"
            goto L3f
        L28:
            r0 = 5
            boolean r0 = a(r1, r0)
            if (r0 == 0) goto L32
            java.lang.String r1 = "ContentOrRtl"
            goto L3f
        L32:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r1 = a(r1, r0)
            if (r1 == 0) goto L3d
            java.lang.String r1 = "Unspecified"
            goto L3f
        L3d:
            java.lang.String r1 = "Invalid"
        L3f:
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof K0.i
            r1 = 0
            if (r0 != 0) goto L6
            goto L10
        L6:
            K0.i r3 = (K0.i) r3
            int r3 = r3.f1834a
            int r0 = r2.f1834a
            if (r0 == r3) goto Lf
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f1834a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            int r0 = r1.f1834a
            java.lang.String r0 = b(r0)
            return r0
    }
}
