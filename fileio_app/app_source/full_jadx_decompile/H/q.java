package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.q f1704c = null;

    static {
            H.q r0 = new H.q
            r1 = 0
            r2 = 2
            r3 = 3
            r0.<init>(r3, r1, r2)
            H.q.f1704c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r2, F0.n r3, G.H0 r4, G.C0120t r5) {
            r1 = this;
            r4 = 0
            int r4 = r2.c(r4)
            r5 = 1
            int r5 = r2.c(r5)
            r0 = 2
            int r2 = r2.c(r0)
            java.lang.Object r3 = r3.f1268a
            q0.D r3 = (q0.C0743D) r3
            r3.H(r4, r5, r2)
            return
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "from"
            goto L22
        La:
            r0 = 1
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "to"
            goto L22
        L14:
            r0 = 2
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "count"
            goto L22
        L1e:
            java.lang.String r2 = super.b(r2)
        L22:
            return r2
    }
}
