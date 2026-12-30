package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends s1.e implements java.util.RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public final s1.e f7159d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7160e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7161f;

    public d(s1.e r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "list"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f7159d = r2
            r1.f7160e = r3
            int r2 = r2.a()
            Y.h.i(r3, r4, r2)
            int r4 = r4 - r3
            r1.f7161f = r4
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            int r0 = r1.f7161f
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            int r0 = r4.f7161f
            if (r5 < 0) goto L10
            if (r5 >= r0) goto L10
            int r0 = r4.f7160e
            int r0 = r0 + r5
            s1.e r5 = r4.f7159d
            java.lang.Object r5 = r5.get(r0)
            return r5
        L10:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }
}
