package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.A f1660c = null;

    static {
            H.A r0 = new H.A
            r1 = 0
            r2 = 2
            r3 = 1
            r0.<init>(r3, r1, r2)
            H.A.f1660c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r3 = 0
            int r1 = r1.c(r3)
        L5:
            if (r3 >= r1) goto Ld
            r2.C()
            int r3 = r3 + 1
            goto L5
        Ld:
            return
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "count"
            goto Le
        La:
            java.lang.String r2 = super.b(r2)
        Le:
            return r2
    }
}
