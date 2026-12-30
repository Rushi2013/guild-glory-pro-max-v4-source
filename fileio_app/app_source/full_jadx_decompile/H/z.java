package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.z f1713c = null;

    static {
            H.z r0 = new H.z
            r1 = 2
            r2 = 1
            r3 = 0
            r0.<init>(r3, r1, r2)
            H.z.f1713c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            r3 = 0
            java.lang.Object r3 = r1.d(r3)
            r4 = 1
            java.lang.Object r1 = r1.d(r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r2 = r2.i()
            r1.invoke(r2, r3)
            return
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "value"
            goto L18
        La:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "block"
            goto L18
        L14:
            java.lang.String r2 = super.c(r2)
        L18:
            return r2
    }
}
