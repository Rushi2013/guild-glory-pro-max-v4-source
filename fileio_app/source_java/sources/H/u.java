package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.u f1708c = null;

    static {
            H.u r0 = new H.u
            r1 = 0
            r2 = 3
            r0.<init>(r1, r1, r2)
            H.u.f1708c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4) {
            r0 = this;
            int r1 = r3.f1361n
            if (r1 != 0) goto L1a
            r3.z()
            r1 = 0
            r3.f1367t = r1
            int r2 = r3.m()
            int r4 = r3.f1355h
            int r2 = r2 - r4
            r3.f1368u = r2
            r3.f1356i = r1
            r3.f1357j = r1
            r3.f1362o = r1
            return
        L1a:
            java.lang.String r1 = "Cannot reset when inserting"
            G.C0089d.u(r1)
            r1 = 0
            throw r1
    }
}
