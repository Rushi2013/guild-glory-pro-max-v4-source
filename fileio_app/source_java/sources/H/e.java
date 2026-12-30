package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.e f1688c = null;

    static {
            H.e r0 = new H.e
            r1 = 2
            r2 = 1
            r3 = 0
            r0.<init>(r3, r1, r2)
            H.e.f1688c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r5, F0.n r6, G.H0 r7, G.C0120t r8) {
            r4 = this;
            r6 = 0
            java.lang.Object r6 = r5.d(r6)
            G.c r6 = (G.C0087c) r6
            r0 = 1
            java.lang.Object r5 = r5.d(r0)
            boolean r1 = r5 instanceof G.B0
            if (r1 == 0) goto L1c
            r1 = r5
            G.B0 r1 = (G.B0) r1
            G.A0 r1 = r1.f1300a
            java.lang.Object r8 = r8.f1558c
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            r8.add(r1)
        L1c:
            int r8 = r7.f1361n
            if (r8 != 0) goto L4a
            int r8 = r7.f1356i
            int r1 = r7.f1357j
            int r6 = r7.c(r6)
            int[] r2 = r7.f1349b
            int r3 = r6 + 1
            int r3 = r7.p(r3)
            int r2 = r7.f(r2, r3)
            r7.f1356i = r2
            r7.f1357j = r2
            r7.s(r0, r6)
            if (r8 < r2) goto L41
            int r8 = r8 + 1
            int r1 = r1 + 1
        L41:
            java.lang.Object[] r6 = r7.f1350c
            r6[r2] = r5
            r7.f1356i = r8
            r7.f1357j = r1
            return
        L4a:
            java.lang.String r5 = "Can only append a slot if not current inserting"
            G.C0089d.u(r5)
            r5 = 0
            throw r5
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
            java.lang.String r2 = "value"
            goto L18
        L14:
            java.lang.String r2 = super.c(r2)
        L18:
            return r2
    }
}
