package Y0;
/* renamed from: Y0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0180c {

    /* renamed from: a  reason: collision with root package name */
    public final android.view.DisplayCutout f3157a;

    public C0180c(android.view.DisplayCutout r1) {
            r0 = this;
            r0.<init>()
            r0.f3157a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r3 = 1
            return r3
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<Y0.c> r1 = Y0.C0180c.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            Y0.c r3 = (Y0.C0180c) r3
            android.view.DisplayCutout r0 = r2.f3157a
            android.view.DisplayCutout r3 = r3.f3157a
            boolean r3 = java.util.Objects.equals(r0, r3)
            return r3
        L1a:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r1 = this;
            android.view.DisplayCutout r0 = r1.f3157a
            int r0 = A0.z.a(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisplayCutoutCompat{"
            r0.<init>(r1)
            android.view.DisplayCutout r1 = r2.f3157a
            r0.append(r1)
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
