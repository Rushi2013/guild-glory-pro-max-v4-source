package A;
/* renamed from: A.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0015l implements t.t {

    /* renamed from: d  reason: collision with root package name */
    public int f165d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f166e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f167f;

    public void a(int r4) {
            r3 = this;
            if (r4 < 0) goto L7
            int r0 = r3.f165d
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index "
            java.lang.String r2 = ", size "
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r1, r4, r2)
            int r1 = r3.f165d
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // t.t
    public int b(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f166e
            j.w r0 = (j.w) r0
            int r2 = r0.c(r2)
            if (r2 < 0) goto Lf
            int[] r0 = r0.f4325c
            r2 = r0[r2]
            goto L10
        Lf:
            r2 = -1
        L10:
            return r2
    }

    public t.C0906h c(int r4) {
            r3 = this;
            r3.a(r4)
            java.lang.Object r0 = r3.f167f
            t.h r0 = (t.C0906h) r0
            if (r0 == 0) goto L13
            int r1 = r0.f7243b
            int r2 = r0.f7242a
            int r1 = r1 + r2
            if (r4 >= r1) goto L13
            if (r2 > r4) goto L13
            goto L24
        L13:
            java.lang.Object r0 = r3.f166e
            I.d r0 = (I.d) r0
            int r4 = Y.f.g(r4, r0)
            java.lang.Object[] r0 = r0.f1753d
            r4 = r0[r4]
            r0 = r4
            t.h r0 = (t.C0906h) r0
            r3.f167f = r0
        L24:
            return r0
    }
}
