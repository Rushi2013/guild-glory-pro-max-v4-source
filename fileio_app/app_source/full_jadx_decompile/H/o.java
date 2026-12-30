package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.o f1702c = null;

    static {
            H.o r0 = new H.o
            r1 = 3
            r2 = 1
            r3 = 0
            r0.<init>(r3, r1, r2)
            H.o.f1702c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r7, F0.n r8, G.H0 r9, G.C0120t r10) {
            r6 = this;
            r0 = 1
            java.lang.Object r1 = r7.d(r0)
            G.F0 r1 = (G.F0) r1
            r2 = 0
            java.lang.Object r3 = r7.d(r2)
            G.c r3 = (G.C0087c) r3
            r4 = 2
            java.lang.Object r7 = r7.d(r4)
            H.c r7 = (H.C0133c) r7
            G.H0 r4 = r1.d()
            H.D r5 = r7.f1686j     // Catch: java.lang.Throwable -> L41
            boolean r5 = r5.S()     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L3a
            H.D r7 = r7.f1685i     // Catch: java.lang.Throwable -> L41
            r7.R(r8, r4, r10)     // Catch: java.lang.Throwable -> L41
            r4.e(r0)
            r9.d()
            r3.getClass()
            int r7 = r1.a(r3)
            r9.t(r1, r7)
            r9.j()
            return
        L3a:
            java.lang.String r7 = "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"
            G.C0089d.u(r7)     // Catch: java.lang.Throwable -> L41
            r7 = 0
            throw r7     // Catch: java.lang.Throwable -> L41
        L41:
            r7 = move-exception
            r4.e(r2)
            throw r7
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "anchor"
            goto L22
        La:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r2 = "from"
            goto L22
        L14:
            r0 = 2
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "fixups"
            goto L22
        L1e:
            java.lang.String r2 = super.c(r2)
        L22:
            return r2
    }
}
