package G0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements java.util.Collection, E1.a {

    /* renamed from: f  reason: collision with root package name */
    public static final G0.b f1652f = null;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.List f1653d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1654e;

    static {
            G0.b r0 = new G0.b
            s1.t r1 = s1.t.f7169d
            r0.<init>(r1)
            G0.b.f1652f = r0
            return
    }

    public b(java.util.List r1) {
            r0 = this;
            r0.<init>()
            r0.f1653d = r1
            int r1 = r1.size()
            r0.f1654e = r1
            return
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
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
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G0.a
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G0.a r2 = (G0.a) r2
            java.util.List r0 = r1.f1653d
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.util.List r0 = r1.f1653d
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.Collection
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof G0.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G0.b r4 = (G0.b) r4
            java.util.List r4 = r4.f1653d
            java.util.List r1 = r3.f1653d
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // java.util.Collection
    public final int hashCode() {
            r1 = this;
            java.util.List r0 = r1.f1653d
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            java.util.List r0 = r1.f1653d
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            java.util.List r0 = r1.f1653d
            java.util.Iterator r0 = r0.iterator()
            return r0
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
    public final boolean removeIf(java.util.function.Predicate r2) {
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
            int r0 = r1.f1654e
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = D1.h.a(r1)
            return r0
    }

    @Override // java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r1) {
            r0 = this;
            java.lang.Object[] r1 = D1.h.b(r0, r1)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LocaleList(localeList="
            r0.<init>(r1)
            java.util.List r1 = r2.f1653d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
