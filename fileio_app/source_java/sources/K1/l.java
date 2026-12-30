package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.Iterator f1864d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ B1.i f1865e;

    public l(B1.i r1) {
            r0 = this;
            r0.<init>()
            r0.f1865e = r1
            java.lang.Object r1 = r1.f315b
            K1.f r1 = (K1.f) r1
            java.util.Iterator r1 = r1.iterator()
            r0.f1864d = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            java.util.Iterator r0 = r1.f1864d
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            B1.i r0 = r2.f1865e
            java.lang.Object r0 = r0.f316c
            D1.j r0 = (D1.j) r0
            java.util.Iterator r1 = r2.f1864d
            java.lang.Object r1 = r1.next()
            java.lang.Object r0 = r0.invoke(r1)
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
