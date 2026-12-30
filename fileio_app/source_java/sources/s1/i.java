package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements java.util.Collection, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object[] f7162d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f7163e;

    public i(java.lang.Object[] r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f7162d = r1
            r0.f7163e = r2
            return
    }

    @Override // java.util.Collection
    public final boolean add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Collection
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "<this>"
            java.lang.Object[] r1 = r2.f7162d
            D1.i.e(r1, r0)
            int r3 = s1.k.z0(r1, r3)
            if (r3 < 0) goto Lf
            r3 = 1
            goto L10
        Lf:
            r3 = 0
        L10:
            return r3
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L27
        L12:
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L16
            r1 = 0
        L27:
            return r1
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            java.lang.Object[] r0 = r1.f7162d
            int r0 = r0.length
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r3 = this;
            java.lang.Object[] r0 = r3.f7162d
            D1.a r1 = new D1.a
            r2 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final boolean retainAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Collection
    public final int size() {
            r1 = this;
            java.lang.Object[] r0 = r1.f7162d
            int r0 = r0.length
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r3 = this;
            java.lang.Object[] r0 = r3.f7162d
            boolean r1 = r3.f7163e
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            if (r1 == 0) goto L13
            java.lang.Class r1 = r0.getClass()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L13
            goto L1d
        L13:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1, r2)
            java.lang.String r1 = "copyOf(...)"
            D1.i.d(r0, r1)
        L1d:
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            D1.i.e(r2, r0)
            java.lang.Object[] r2 = D1.h.b(r1, r2)
            return r2
    }
}
