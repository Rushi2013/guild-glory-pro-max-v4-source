package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.j f1693c = null;

    static {
            H.j r0 = new H.j
            r1 = 0
            r2 = 3
            r0.<init>(r1, r1, r2)
            H.j.f1693c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
            D1.i.c(r2, r1)
        L5:
            int r1 = r3.f1369v
            if (r1 >= 0) goto Ld
            int r4 = r3.f1368u
            if (r4 > 0) goto Lf
        Ld:
            if (r1 != 0) goto L13
        Lf:
            r3.i()
            return
        L13:
            r3.D()
            int r1 = r3.f1369v
            int[] r4 = r3.f1349b
            int r1 = r3.p(r1)
            boolean r1 = G.C0089d.m(r4, r1)
            if (r1 == 0) goto L27
            r2.C()
        L27:
            r3.i()
            goto L5
    }
}
