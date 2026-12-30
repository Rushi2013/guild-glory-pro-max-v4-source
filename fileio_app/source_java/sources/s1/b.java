package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public int f7156d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f7157e;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            int r0 = r3.f7156d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 == r2) goto L14
            r2 = 2
            if (r0 != r2) goto Lc
            goto L21
        Lc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "hasNext called when the iterator is in the FAILED state."
            r0.<init>(r1)
            throw r0
        L14:
            r1 = r2
            goto L21
        L16:
            r0 = 3
            r3.f7156d = r0
            r3.a()
            int r0 = r3.f7156d
            if (r0 != r2) goto L21
            goto L14
        L21:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f7156d
            r1 = 1
            r2 = 0
            if (r0 != r1) goto Lb
            r4.f7156d = r2
            java.lang.Object r0 = r4.f7157e
            return r0
        Lb:
            r3 = 2
            if (r0 == r3) goto L1d
            r0 = 3
            r4.f7156d = r0
            r4.a()
            int r0 = r4.f7156d
            if (r0 != r1) goto L1d
            r4.f7156d = r2
            java.lang.Object r0 = r4.f7157e
            return r0
        L1d:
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
