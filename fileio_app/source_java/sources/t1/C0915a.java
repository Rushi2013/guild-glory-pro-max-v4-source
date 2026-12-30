package t1;
/* renamed from: t1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0915a extends s1.g implements java.util.RandomAccess, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f7297d;

    /* renamed from: e  reason: collision with root package name */
    public final int f7298e;

    /* renamed from: f  reason: collision with root package name */
    public int f7299f;

    /* renamed from: g  reason: collision with root package name */
    public final t1.C0915a f7300g;

    /* renamed from: h  reason: collision with root package name */
    public final t1.C0916b f7301h;

    public C0915a(java.lang.Object[] r2, int r3, int r4, t1.C0915a r5, t1.C0916b r6) {
            r1 = this;
            java.lang.String r0 = "backing"
            D1.i.e(r2, r0)
            java.lang.String r0 = "root"
            D1.i.e(r6, r0)
            r1.<init>()
            r1.f7297d = r2
            r1.f7298e = r3
            r1.f7299f = r4
            r1.f7300g = r5
            r1.f7301h = r6
            int r2 = t1.C0916b.c(r6)
            r1.modCount = r2
            return
    }

    public static final /* synthetic */ int c(t1.C0915a r0) {
            int r0 = r0.modCount
            return r0
    }

    @Override // s1.g
    public final int a() {
            r1 = this;
            r1.f()
            int r0 = r1.f7299f
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r4, java.lang.Object r5) {
            r3 = this;
            r3.g()
            r3.f()
            int r0 = r3.f7299f
            if (r4 < 0) goto L13
            if (r4 > r0) goto L13
            int r0 = r3.f7298e
            int r0 = r0 + r4
            r3.e(r0, r5)
            return
        L13:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            r2.g()
            r2.f()
            int r0 = r2.f7298e
            int r1 = r2.f7299f
            int r0 = r0 + r1
            r2.e(r0, r3)
            r3 = 1
            return r3
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r4, java.util.Collection r5) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r5, r0)
            r3.g()
            r3.f()
            int r0 = r3.f7299f
            if (r4 < 0) goto L21
            if (r4 > r0) goto L21
            int r0 = r5.size()
            int r1 = r3.f7298e
            int r1 = r1 + r4
            r3.d(r1, r5, r0)
            if (r0 <= 0) goto L1f
            r4 = 1
            goto L20
        L1f:
            r4 = 0
        L20:
            return r4
        L21:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r4, r0)
            r3.g()
            r3.f()
            int r0 = r4.size()
            int r1 = r3.f7298e
            int r2 = r3.f7299f
            int r1 = r1 + r2
            r3.d(r1, r4, r0)
            if (r0 <= 0) goto L1b
            r4 = 1
            goto L1c
        L1b:
            r4 = 0
        L1c:
            return r4
    }

    @Override // s1.g
    public final java.lang.Object b(int r5) {
            r4 = this;
            r4.g()
            r4.f()
            int r0 = r4.f7299f
            if (r5 < 0) goto L14
            if (r5 >= r0) goto L14
            int r0 = r4.f7298e
            int r0 = r0 + r5
            java.lang.Object r5 = r4.h(r0)
            return r5
        L14:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r2 = this;
            r2.g()
            r2.f()
            int r0 = r2.f7298e
            int r1 = r2.f7299f
            r2.i(r0, r1)
            return
    }

    public final void d(int r3, java.util.Collection r4, int r5) {
            r2 = this;
            int r0 = r2.modCount
            int r0 = r0 + 1
            r2.modCount = r0
            t1.b r0 = r2.f7301h
            t1.a r1 = r2.f7300g
            if (r1 == 0) goto L10
            r1.d(r3, r4, r5)
            goto L15
        L10:
            t1.b r1 = t1.C0916b.f7302g
            r0.d(r3, r4, r5)
        L15:
            java.lang.Object[] r3 = r0.f7303d
            r2.f7297d = r3
            int r3 = r2.f7299f
            int r3 = r3 + r5
            r2.f7299f = r3
            return
    }

    public final void e(int r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.modCount
            int r0 = r0 + 1
            r2.modCount = r0
            t1.b r0 = r2.f7301h
            t1.a r1 = r2.f7300g
            if (r1 == 0) goto L10
            r1.e(r3, r4)
            goto L15
        L10:
            t1.b r1 = t1.C0916b.f7302g
            r0.e(r3, r4)
        L15:
            java.lang.Object[] r3 = r0.f7303d
            r2.f7297d = r3
            int r3 = r2.f7299f
            int r3 = r3 + 1
            r2.f7299f = r3
            return
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r3.f()
            if (r4 == r3) goto L1a
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L18
            java.util.List r4 = (java.util.List) r4
            java.lang.Object[] r0 = r3.f7297d
            int r1 = r3.f7298e
            int r2 = r3.f7299f
            boolean r4 = Y.h.d(r0, r1, r2, r4)
            if (r4 == 0) goto L18
            goto L1a
        L18:
            r4 = 0
            goto L1b
        L1a:
            r4 = 1
        L1b:
            return r4
    }

    public final void f() {
            r2 = this;
            t1.b r0 = r2.f7301h
            int r0 = t1.C0916b.c(r0)
            int r1 = r2.modCount
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    public final void g() {
            r1 = this;
            t1.b r0 = r1.f7301h
            boolean r0 = r0.f7305f
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            r4.f()
            int r0 = r4.f7299f
            if (r5 < 0) goto L11
            if (r5 >= r0) goto L11
            java.lang.Object[] r0 = r4.f7297d
            int r1 = r4.f7298e
            int r1 = r1 + r5
            r5 = r0[r1]
            return r5
        L11:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    public final java.lang.Object h(int r2) {
            r1 = this;
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            t1.a r0 = r1.f7300g
            if (r0 == 0) goto Lf
            java.lang.Object r2 = r0.h(r2)
            goto L17
        Lf:
            t1.b r0 = t1.C0916b.f7302g
            t1.b r0 = r1.f7301h
            java.lang.Object r2 = r0.h(r2)
        L17:
            int r0 = r1.f7299f
            int r0 = r0 + (-1)
            r1.f7299f = r0
            return r2
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r6 = this;
            r6.f()
            java.lang.Object[] r0 = r6.f7297d
            int r1 = r6.f7299f
            r2 = 1
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r1) goto L1f
            int r5 = r6.f7298e
            int r5 = r5 + r4
            r5 = r0[r5]
            int r2 = r2 * 31
            if (r5 == 0) goto L1a
            int r5 = r5.hashCode()
            goto L1b
        L1a:
            r5 = r3
        L1b:
            int r2 = r2 + r5
            int r4 = r4 + 1
            goto La
        L1f:
            return r2
    }

    public final void i(int r2, int r3) {
            r1 = this;
            if (r3 <= 0) goto L8
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
        L8:
            t1.a r0 = r1.f7300g
            if (r0 == 0) goto L10
            r0.i(r2, r3)
            goto L17
        L10:
            t1.b r0 = t1.C0916b.f7302g
            t1.b r0 = r1.f7301h
            r0.i(r2, r3)
        L17:
            int r2 = r1.f7299f
            int r2 = r2 - r3
            r1.f7299f = r2
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r4) {
            r3 = this;
            r3.f()
            r0 = 0
        L4:
            int r1 = r3.f7299f
            if (r0 >= r1) goto L19
            java.lang.Object[] r1 = r3.f7297d
            int r2 = r3.f7298e
            int r2 = r2 + r0
            r1 = r1[r2]
            boolean r1 = D1.i.a(r1, r4)
            if (r1 == 0) goto L16
            return r0
        L16:
            int r0 = r0 + 1
            goto L4
        L19:
            r4 = -1
            return r4
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
            r1 = this;
            r1.f()
            int r0 = r1.f7299f
            if (r0 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    public final int j(int r2, int r3, java.util.Collection r4, boolean r5) {
            r1 = this;
            t1.a r0 = r1.f7300g
            if (r0 == 0) goto L9
            int r2 = r0.j(r2, r3, r4, r5)
            goto L11
        L9:
            t1.b r0 = t1.C0916b.f7302g
            t1.b r0 = r1.f7301h
            int r2 = r0.j(r2, r3, r4, r5)
        L11:
            if (r2 <= 0) goto L19
            int r3 = r1.modCount
            int r3 = r3 + 1
            r1.modCount = r3
        L19:
            int r3 = r1.f7299f
            int r3 = r3 - r2
            r1.f7299f = r3
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r3.f()
            int r0 = r3.f7299f
            int r0 = r0 + (-1)
        L7:
            if (r0 < 0) goto L1a
            java.lang.Object[] r1 = r3.f7297d
            int r2 = r3.f7298e
            int r2 = r2 + r0
            r1 = r1[r2]
            boolean r1 = D1.i.a(r1, r4)
            if (r1 == 0) goto L17
            return r0
        L17:
            int r0 = r0 + (-1)
            goto L7
        L1a:
            r4 = -1
            return r4
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator listIterator(int r5) {
            r4 = this;
            r4.f()
            int r0 = r4.f7299f
            if (r5 < 0) goto Lf
            if (r5 > r0) goto Lf
            Q.w r0 = new Q.w
            r0.<init>(r4, r5)
            return r0
        Lf:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            r0.g()
            r0.f()
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lf
            r0.b(r1)
        Lf:
            if (r1 < 0) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r4, r0)
            r3.g()
            r3.f()
            int r0 = r3.f7299f
            int r1 = r3.f7298e
            r2 = 0
            int r4 = r3.j(r1, r0, r4, r2)
            if (r4 <= 0) goto L17
            r2 = 1
        L17:
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r4, r0)
            r3.g()
            r3.f()
            int r0 = r3.f7299f
            int r1 = r3.f7298e
            r2 = 1
            int r4 = r3.j(r1, r0, r4, r2)
            if (r4 <= 0) goto L17
            goto L18
        L17:
            r2 = 0
        L18:
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r4, java.lang.Object r5) {
            r3 = this;
            r3.g()
            r3.f()
            int r0 = r3.f7299f
            if (r4 < 0) goto L18
            if (r4 >= r0) goto L18
            java.lang.Object[] r0 = r3.f7297d
            int r1 = r3.f7298e
            int r2 = r1 + r4
            r2 = r0[r2]
            int r1 = r1 + r4
            r0[r1] = r5
            return r2
        L18:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.List subList(int r8, int r9) {
            r7 = this;
            int r0 = r7.f7299f
            Y.h.i(r8, r9, r0)
            t1.a r0 = new t1.a
            java.lang.Object[] r2 = r7.f7297d
            int r1 = r7.f7298e
            int r3 = r1 + r8
            int r4 = r9 - r8
            t1.b r6 = r7.f7301h
            r1 = r0
            r5 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r3 = this;
            r3.f()
            java.lang.Object[] r0 = r3.f7297d
            int r1 = r3.f7299f
            int r2 = r3.f7298e
            int r1 = r1 + r2
            java.lang.Object[] r0 = s1.k.w0(r0, r2, r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray(java.lang.Object[] r5) {
            r4 = this;
            java.lang.String r0 = "array"
            D1.i.e(r5, r0)
            r4.f()
            int r0 = r5.length
            int r1 = r4.f7299f
            int r2 = r4.f7298e
            if (r0 >= r1) goto L20
            java.lang.Object[] r0 = r4.f7297d
            int r1 = r1 + r2
            java.lang.Class r5 = r5.getClass()
            java.lang.Object[] r5 = java.util.Arrays.copyOfRange(r0, r2, r1, r5)
            java.lang.String r0 = "copyOfRange(...)"
            D1.i.d(r5, r0)
            return r5
        L20:
            java.lang.Object[] r0 = r4.f7297d
            r3 = 0
            int r1 = r1 + r2
            s1.k.t0(r0, r5, r3, r2, r1)
            int r0 = r4.f7299f
            Y.f.C(r0, r5)
            return r5
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r3 = this;
            r3.f()
            java.lang.Object[] r0 = r3.f7297d
            int r1 = r3.f7298e
            int r2 = r3.f7299f
            java.lang.String r0 = Y.h.e(r0, r1, r2, r3)
            return r0
    }
}
