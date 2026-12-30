package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.Iterator f1848d;

    /* renamed from: e  reason: collision with root package name */
    public int f1849e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f1850f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ K1.d f1851g;

    public c(K1.d r2) {
            r1 = this;
            r1.<init>()
            r1.f1851g = r2
            java.lang.Object r2 = r2.f1853b
            B1.i r2 = (B1.i) r2
            K1.l r0 = new K1.l
            r0.<init>(r2)
            r1.f1848d = r0
            r2 = -1
            r1.f1849e = r2
            return
    }

    public final void a() {
            r2 = this;
        L0:
            java.util.Iterator r0 = r2.f1848d
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r0 = r0.next()
            K1.d r1 = r2.f1851g
            r1.getClass()
            K1.k r1 = K1.k.f1862f
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L0
            r2.f1850f = r0
            r0 = 1
            r2.f1849e = r0
            return
        L25:
            r0 = 0
            r2.f1849e = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1849e
            r1 = -1
            if (r0 != r1) goto L8
            r2.a()
        L8:
            int r0 = r2.f1849e
            r1 = 1
            if (r0 != r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            int r0 = r3.f1849e
            r1 = -1
            if (r0 != r1) goto L8
            r3.a()
        L8:
            int r0 = r3.f1849e
            if (r0 == 0) goto L14
            java.lang.Object r0 = r3.f1850f
            r2 = 0
            r3.f1850f = r2
            r3.f1849e = r1
            return r0
        L14:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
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
