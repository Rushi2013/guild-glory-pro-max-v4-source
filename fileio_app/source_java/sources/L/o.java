package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class o implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f1896d;

    /* renamed from: e  reason: collision with root package name */
    public int f1897e;

    /* renamed from: f  reason: collision with root package name */
    public int f1898f;

    public o() {
            r1 = this;
            r1.<init>()
            L.n r0 = L.n.f1891e
            java.lang.Object[] r0 = r0.f1895d
            r1.f1896d = r0
            return
    }

    public final void a(java.lang.Object[] r1, int r2, int r3) {
            r0 = this;
            r0.f1896d = r1
            r0.f1897e = r2
            r0.f1898f = r3
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1898f
            int r1 = r2.f1897e
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
