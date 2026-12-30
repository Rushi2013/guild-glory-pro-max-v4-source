package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.r f1705c = null;

    static {
            H.r r0 = new H.r
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2, r2)
            H.r.f1705c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r2 = 0
            java.lang.Object r1 = r1.d(r2)
            G.A0 r1 = (G.A0) r1
            java.lang.Object r2 = r4.f1558c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            return
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "value"
            goto Le
        La:
            java.lang.String r2 = super.c(r2)
        Le:
            return r2
    }
}
