package r1;
/* renamed from: r1.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0867i implements java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Throwable f7013d;

    public C0867i(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "exception"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f7013d = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof r1.C0867i
            if (r0 == 0) goto L12
            r1.i r2 = (r1.C0867i) r2
            java.lang.Throwable r2 = r2.f7013d
            java.lang.Throwable r0 = r1.f7013d
            boolean r2 = D1.i.a(r0, r2)
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Throwable r0 = r1.f7013d
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failure("
            r0.<init>(r1)
            java.lang.Throwable r1 = r2.f7013d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
