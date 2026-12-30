package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final z0.t f8184a;

    public u(z0.t r1) {
            r0 = this;
            r0.<init>()
            r0.f8184a = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.u
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.u r5 = (z0.u) r5
            z0.t r1 = r5.f8184a
            z0.t r3 = r4.f8184a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            r5.getClass()
            r5 = 0
            boolean r5 = D1.i.a(r5, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            z0.t r0 = r1.f8184a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlatformTextStyle(spanStyle=null, paragraphSyle="
            r0.<init>(r1)
            z0.t r1 = r2.f8184a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
