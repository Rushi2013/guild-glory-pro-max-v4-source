package I;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements java.util.List, E1.c {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f1748d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1749e;

    /* renamed from: f  reason: collision with root package name */
    public int f1750f;

    public b(java.util.List r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f1748d = r1
            r0.f1749e = r2
            r0.f1750f = r3
            return
    }

    @Override // java.util.List
    public final void add(int r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f1749e
            int r2 = r2 + r0
            java.lang.Object r0 = r1.f1748d
            r0.add(r2, r3)
            int r2 = r1.f1750f
            int r2 = r2 + 1
            r1.f1750f = r2
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f1750f
            int r1 = r0 + 1
            r2.f1750f = r1
            java.lang.Object r1 = r2.f1748d
            r1.add(r0, r3)
            r3 = 1
            return r3
    }

    @Override // java.util.List
    public final boolean addAll(int r2, java.util.Collection r3) {
            r1 = this;
            int r0 = r1.f1749e
            int r2 = r2 + r0
            java.lang.Object r0 = r1.f1748d
            r0.addAll(r2, r3)
            int r2 = r1.f1750f
            int r0 = r3.size()
            int r0 = r0 + r2
            r1.f1750f = r0
            int r2 = r3.size()
            if (r2 <= 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = 0
        L1a:
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1748d
            int r1 = r2.f1750f
            r0.addAll(r1, r3)
            int r0 = r2.f1750f
            int r1 = r3.size()
            int r1 = r1 + r0
            r2.f1750f = r1
            int r3 = r3.size()
            if (r3 <= 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r3 = this;
            int r0 = r3.f1750f
            int r0 = r0 + (-1)
            int r1 = r3.f1749e
            if (r1 > r0) goto L12
        L8:
            java.lang.Object r2 = r3.f1748d
            r2.remove(r0)
            if (r0 == r1) goto L12
            int r0 = r0 + (-1)
            goto L8
        L12:
            r3.f1750f = r1
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f1750f
            int r1 = r3.f1749e
        L4:
            if (r1 >= r0) goto L17
            java.lang.Object r2 = r3.f1748d
            java.lang.Object r2 = r2.get(r1)
            boolean r2 = D1.i.a(r2, r4)
            if (r2 == 0) goto L14
            r4 = 1
            return r4
        L14:
            int r1 = r1 + 1
            goto L4
        L17:
            r4 = 0
            return r4
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L18:
            r2 = 1
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            i0.c.e(r2, r1)
            int r0 = r1.f1749e
            int r2 = r2 + r0
            java.lang.Object r0 = r1.f1748d
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1750f
            int r1 = r4.f1749e
            r2 = r1
        L5:
            if (r2 >= r0) goto L18
            java.lang.Object r3 = r4.f1748d
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = D1.i.a(r3, r5)
            if (r3 == 0) goto L15
            int r2 = r2 - r1
            return r2
        L15:
            int r2 = r2 + 1
            goto L5
        L18:
            r5 = -1
            return r5
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r2 = this;
            int r0 = r2.f1750f
            int r1 = r2.f1749e
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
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
            int r0 = r3.f1750f
            int r0 = r0 + (-1)
            int r1 = r3.f1749e
            if (r1 > r0) goto L1b
        L8:
            java.lang.Object r2 = r3.f1748d
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = D1.i.a(r2, r4)
            if (r2 == 0) goto L16
            int r0 = r0 - r1
            return r0
        L16:
            if (r0 == r1) goto L1b
            int r0 = r0 + (-1)
            goto L8
        L1b:
            r4 = -1
            return r4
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
            int r0 = r1.f1749e
            int r2 = r2 + r0
            java.lang.Object r0 = r1.f1748d
            java.lang.Object r2 = r0.remove(r2)
            int r0 = r1.f1750f
            int r0 = r0 + (-1)
            r1.f1750f = r0
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1750f
            int r1 = r4.f1749e
        L4:
            if (r1 >= r0) goto L20
            java.lang.Object r2 = r4.f1748d
            java.lang.Object r3 = r2.get(r1)
            boolean r3 = D1.i.a(r3, r5)
            if (r3 == 0) goto L1d
            r2.remove(r1)
            int r5 = r4.f1750f
            int r5 = r5 + (-1)
            r4.f1750f = r5
            r5 = 1
            return r5
        L1d:
            int r1 = r1 + 1
            goto L4
        L20:
            r5 = 0
            return r5
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r3) {
            r2 = this;
            int r0 = r2.f1750f
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L8:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r3.next()
            r2.remove(r1)
            goto L8
        L16:
            int r3 = r2.f1750f
            if (r0 == r3) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r6) {
            r5 = this;
            int r0 = r5.f1750f
            int r1 = r0 + (-1)
            int r2 = r5.f1749e
            if (r2 > r1) goto L22
        L8:
            java.lang.Object r3 = r5.f1748d
            java.lang.Object r4 = r3.get(r1)
            boolean r4 = r6.contains(r4)
            if (r4 != 0) goto L1d
            r3.remove(r1)
            int r3 = r5.f1750f
            int r3 = r3 + (-1)
            r5.f1750f = r3
        L1d:
            if (r1 == r2) goto L22
            int r1 = r1 + (-1)
            goto L8
        L22:
            int r6 = r5.f1750f
            if (r0 == r6) goto L28
            r6 = 1
            goto L29
        L28:
            r6 = 0
        L29:
            return r6
    }

    @Override // java.util.List
    public final java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            i0.c.e(r2, r1)
            int r0 = r1.f1749e
            int r2 = r2 + r0
            java.lang.Object r0 = r1.f1748d
            java.lang.Object r2 = r0.set(r2, r3)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r2 = this;
            int r0 = r2.f1750f
            int r1 = r2.f1749e
            int r0 = r0 - r1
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
