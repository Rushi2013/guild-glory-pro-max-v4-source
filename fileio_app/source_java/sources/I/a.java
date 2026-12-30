package I;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a implements java.util.List, E1.c {

    /* renamed from: d  reason: collision with root package name */
    public final I.d f1747d;

    public a(I.d r1) {
            r0 = this;
            r0.<init>()
            r0.f1747d = r1
            return
    }

    @Override // java.util.List
    public final void add(int r2, java.lang.Object r3) {
            r1 = this;
            I.d r0 = r1.f1747d
            r0.a(r2, r3)
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r2) {
            r1 = this;
            I.d r0 = r1.f1747d
            r0.b(r2)
            r2 = 1
            return r2
    }

    @Override // java.util.List
    public final boolean addAll(int r2, java.util.Collection r3) {
            r1 = this;
            I.d r0 = r1.f1747d
            boolean r2 = r0.e(r2, r3)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r3) {
            r2 = this;
            I.d r0 = r2.f1747d
            int r1 = r0.f1755f
            boolean r3 = r0.e(r1, r3)
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            I.d r0 = r1.f1747d
            r0.g()
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            I.d r0 = r1.f1747d
            boolean r2 = r0.h(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            I.d r0 = r2.f1747d
            r0.getClass()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r3.next()
            boolean r1 = r0.h(r1)
            if (r1 != 0) goto Lb
            r3 = 0
            goto L1e
        L1d:
            r3 = 1
        L1e:
            return r3
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            i0.c.e(r2, r1)
            I.d r0 = r1.f1747d
            java.lang.Object[] r0 = r0.f1753d
            r2 = r0[r2]
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            I.d r0 = r1.f1747d
            int r2 = r0.j(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            I.d r0 = r1.f1747d
            boolean r0 = r0.k()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r2 = this;
            I.c r0 = new I.c
            r1 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            I.d r0 = r3.f1747d
            int r1 = r0.f1755f
            if (r1 <= 0) goto L17
            int r1 = r1 + (-1)
            java.lang.Object[] r0 = r0.f1753d
        La:
            r2 = r0[r1]
            boolean r2 = D1.i.a(r4, r2)
            if (r2 == 0) goto L13
            goto L18
        L13:
            int r1 = r1 + (-1)
            if (r1 >= 0) goto La
        L17:
            r1 = -1
        L18:
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r2 = this;
            I.c r0 = new I.c
            r1 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            I.c r0 = new I.c
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r2) {
            r1 = this;
            i0.c.e(r2, r1)
            I.d r0 = r1.f1747d
            java.lang.Object r2 = r0.n(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            I.d r0 = r1.f1747d
            boolean r2 = r0.m(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r5) {
            r4 = this;
            I.d r0 = r4.f1747d
            r0.getClass()
            boolean r1 = r5.isEmpty()
            r2 = 0
            if (r1 == 0) goto Ld
            goto L28
        Ld:
            int r1 = r0.f1755f
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L15:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r5.next()
            r0.m(r3)
            goto L15
        L23:
            int r5 = r0.f1755f
            if (r1 == r5) goto L28
            r2 = 1
        L28:
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r5) {
            r4 = this;
            I.d r0 = r4.f1747d
            int r1 = r0.f1755f
            int r2 = r1 + (-1)
        L6:
            r3 = -1
            if (r3 >= r2) goto L19
            java.lang.Object[] r3 = r0.f1753d
            r3 = r3[r2]
            boolean r3 = r5.contains(r3)
            if (r3 != 0) goto L16
            r0.n(r2)
        L16:
            int r2 = r2 + (-1)
            goto L6
        L19:
            int r5 = r0.f1755f
            if (r1 == r5) goto L1f
            r5 = 1
            goto L20
        L1f:
            r5 = 0
        L20:
            return r5
    }

    @Override // java.util.List
    public final java.lang.Object set(int r3, java.lang.Object r4) {
            r2 = this;
            i0.c.e(r3, r2)
            I.d r0 = r2.f1747d
            java.lang.Object[] r0 = r0.f1753d
            r1 = r0[r3]
            r0[r3] = r4
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            I.d r0 = r1.f1747d
            int r0 = r0.f1755f
            return r0
    }

    @Override // java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            i0.c.f(r1, r2, r3)
            I.b r0 = new I.b
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = D1.h.a(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r1) {
            r0 = this;
            java.lang.Object[] r1 = D1.h.b(r0, r1)
            return r1
    }
}
