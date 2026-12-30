package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.g f1690c = null;

    static {
            H.g r0 = new H.g
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2, r2)
            H.g.f1690c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r2, F0.n r3, G.H0 r4, G.C0120t r5) {
            r1 = this;
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
            D1.i.c(r3, r4)
            r4 = 0
            java.lang.Object r2 = r2.d(r4)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r2.length
        Ld:
            if (r4 >= r5) goto L17
            r0 = r2[r4]
            r3.f(r0)
            int r4 = r4 + 1
            goto Ld
        L17:
            return
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "nodes"
            goto Le
        La:
            java.lang.String r2 = super.c(r2)
        Le:
            return r2
    }
}
