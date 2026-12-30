package o0;
/* renamed from: o0.X  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0547X implements java.util.Collection, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.Set f5260d;

    public C0547X() {
            r1 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.<init>()
            r1.f5260d = r0
            return
    }

    @Override // java.util.Collection
    public final boolean add(java.lang.Object r2) {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.add(r2)
            return r2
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
            r1 = this;
            java.util.Set r0 = r1.f5260d
            r0.clear()
            return
    }

    @Override // java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    @Override // java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.remove(r2)
            return r2
    }

    @Override // java.util.Collection
    public final boolean removeAll(java.util.Collection r2) {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.remove(r2)
            return r2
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
            java.util.Set r0 = r1.f5260d
            boolean r2 = r0.retainAll(r2)
            return r2
    }

    @Override // java.util.Collection
    public final int size() {
            r1 = this;
            java.util.Set r0 = r1.f5260d
            int r0 = r0.size()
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
}
