package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends O1.h {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Throwable f2417a;

    public g(java.lang.Throwable r1) {
            r0 = this;
            r0.<init>()
            r0.f2417a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof O1.g
            if (r0 == 0) goto L12
            O1.g r2 = (O1.g) r2
            java.lang.Throwable r2 = r2.f2417a
            java.lang.Throwable r0 = r1.f2417a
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
            java.lang.Throwable r0 = r1.f2417a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // O1.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Closed("
            r0.<init>(r1)
            java.lang.Throwable r1 = r2.f2417a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
