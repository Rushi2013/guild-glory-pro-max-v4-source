package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2366a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2367b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2368c;

    public w() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f2366a = r0
            r1.f2367b = r0
            r1.f2368c = r0
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O0.w
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O0.w r5 = (O0.w) r5
            boolean r1 = r5.f2366a
            boolean r3 = r4.f2366a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f2367b
            boolean r3 = r5.f2367b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f2368c
            boolean r5 = r5.f2368c
            if (r1 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            boolean r0 = r4.f2366a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r4.f2367b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r2 = 1
            int r3 = m.AbstractC0457g.c(r2)
            int r3 = r3 + r0
            int r3 = r3 * r1
            boolean r0 = r4.f2368c
            int r0 = A.AbstractC0016m.c(r3, r1, r0)
            int r1 = java.lang.Boolean.hashCode(r2)
            int r1 = r1 + r0
            return r1
    }
}
