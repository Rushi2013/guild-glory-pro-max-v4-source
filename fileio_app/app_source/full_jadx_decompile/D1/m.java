package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m implements D1.d {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Class f937d;

    public m(java.lang.Class r1) {
            r0 = this;
            r0.<init>()
            r0.f937d = r1
            return
    }

    @Override // D1.d
    public final java.lang.Class a() {
            r1 = this;
            java.lang.Class r0 = r1.f937d
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof D1.m
            if (r0 == 0) goto L12
            D1.m r2 = (D1.m) r2
            java.lang.Class r2 = r2.f937d
            java.lang.Class r0 = r1.f937d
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
            java.lang.Class r0 = r1.f937d
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.f937d
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = " (Kotlin reflection is not available)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
