package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.t f1707c = null;

    static {
            H.t r0 = new H.t
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2, r1)
            H.t.f1707c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r3 = 0
            int r3 = r1.c(r3)
            r4 = 1
            int r1 = r1.c(r4)
            java.lang.Object r2 = r2.f1268a
            q0.D r2 = (q0.C0743D) r2
            r2.M(r3, r1)
            return
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "removeIndex"
            goto L18
        La:
            r0 = 1
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "count"
            goto L18
        L14:
            java.lang.String r2 = super.b(r2)
        L18:
            return r2
    }
}
