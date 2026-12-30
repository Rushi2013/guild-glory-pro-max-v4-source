package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.n f1701c = null;

    static {
            H.n r0 = new H.n
            r1 = 2
            r2 = 1
            r3 = 0
            r0.<init>(r3, r1, r2)
            H.n.f1701c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r2 = 1
            java.lang.Object r2 = r1.d(r2)
            G.F0 r2 = (G.F0) r2
            r4 = 0
            java.lang.Object r1 = r1.d(r4)
            G.c r1 = (G.C0087c) r1
            r3.d()
            r1.getClass()
            int r1 = r2.a(r1)
            r3.t(r2, r1)
            r3.j()
            return
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "anchor"
            goto L18
        La:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "from"
            goto L18
        L14:
            java.lang.String r2 = super.c(r2)
        L18:
            return r2
    }
}
