package t1;
/* renamed from: t1.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0916b extends s1.g implements java.util.RandomAccess, java.io.Serializable {

    /* renamed from: g  reason: collision with root package name */
    public static final t1.C0916b f7302g = null;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f7303d;

    /* renamed from: e  reason: collision with root package name */
    public int f7304e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7305f;

    static {
            t1.b r0 = new t1.b
            r1 = 0
            r0.<init>(r1)
            r1 = 1
            r0.f7305f = r1
            t1.C0916b.f7302g = r0
            return
    }

    public C0916b(int r2) {
            r1 = this;
            r1.<init>()
            if (r2 < 0) goto La
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.f7303d = r2
            return
        La:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "capacity must be non-negative."
            r2.<init>(r0)
            throw r2
    }

    public static final /* synthetic */ int c(t1.C0916b r0) {
            int r0 = r0.modCount
            return r0
    }

    @Override // s1.g
    public final int a() {
            r1 = this;
            int r0 = r1.f7304e
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r4, java.lang.Object r5) {
            r3 = this;
            r3.f()
            int r0 = r3.f7304e
            if (r4 < 0) goto L17
            if (r4 > r0) goto L17
            int r0 = r3.modCount
            r1 = 1
            int r0 = r0 + r1
            r3.modCount = r0
            r3.g(r4, r1)
            java.lang.Object[] r0 = r3.f7303d
            r0[r4] = r5
            return
        L17:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r4) {
            r3 = this;
            r3.f()
            int r0 = r3.f7304e
            int r1 = r3.modCount
            r2 = 1
            int r1 = r1 + r2
            r3.modCount = r1
            r3.g(r0, r2)
            java.lang.Object[] r1 = r3.f7303d
            r1[r0] = r4
            return r2
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r4, java.util.Collection r5) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r5, r0)
            r3.f()
            int r0 = r3.f7304e
            if (r4 < 0) goto L1b
            if (r4 > r0) goto L1b
            int r0 = r5.size()
            r3.d(r4, r5, r0)
            if (r0 <= 0) goto L19
            r4 = 1
            goto L1a
        L19:
            r4 = 0
        L1a:
            return r4
        L1b:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            r2.f()
            int r0 = r3.size()
            int r1 = r2.f7304e
            r2.d(r1, r3, r0)
            if (r0 <= 0) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = 0
        L16:
            return r3
    }

    @Override // s1.g
    public final java.lang.Object b(int r5) {
            r4 = this;
            r4.f()
            int r0 = r4.f7304e
            if (r5 < 0) goto Le
            if (r5 >= r0) goto Le
            java.lang.Object r5 = r4.h(r5)
            return r5
        Le:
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
            r2.f()
            r0 = 0
            int r1 = r2.f7304e
            r2.i(r0, r1)
            return
    }

    public final void d(int r5, java.util.Collection r6, int r7) {
            r4 = this;
            int r0 = r4.modCount
            int r0 = r0 + 1
            r4.modCount = r0
            r4.g(r5, r7)
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        Le:
            if (r0 >= r7) goto L1d
            java.lang.Object[] r1 = r4.f7303d
            int r2 = r5 + r0
            java.lang.Object r3 = r6.next()
            r1[r2] = r3
            int r0 = r0 + 1
            goto Le
        L1d:
            return
    }

    public final void e(int r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.modCount
            r1 = 1
            int r0 = r0 + r1
            r2.modCount = r0
            r2.g(r3, r1)
            java.lang.Object[] r0 = r2.f7303d
            r0[r3] = r4
            return
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 == r3) goto L13
            boolean r0 = r4 instanceof java.util.List
            r1 = 0
            if (r0 == 0) goto L14
            java.util.List r4 = (java.util.List) r4
            java.lang.Object[] r0 = r3.f7303d
            int r2 = r3.f7304e
            boolean r4 = Y.h.d(r0, r1, r2, r4)
            if (r4 == 0) goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public final void f() {
            r1 = this;
            boolean r0 = r1.f7305f
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final void g(int r6, int r7) {
            r5 = this;
            int r0 = r5.f7304e
            int r0 = r0 + r7
            if (r0 < 0) goto L3c
            java.lang.Object[] r1 = r5.f7303d
            int r2 = r1.length
            if (r0 <= r2) goto L2d
            int r2 = r1.length
            int r3 = r2 >> 1
            int r2 = r2 + r3
            int r3 = r2 - r0
            if (r3 >= 0) goto L13
            r2 = r0
        L13:
            r3 = 2147483639(0x7ffffff7, float:NaN)
            int r4 = r2 - r3
            if (r4 <= 0) goto L22
            if (r0 <= r3) goto L21
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2 = r0
            goto L22
        L21:
            r2 = r3
        L22:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r1 = "copyOf(...)"
            D1.i.d(r0, r1)
            r5.f7303d = r0
        L2d:
            java.lang.Object[] r0 = r5.f7303d
            int r1 = r5.f7304e
            int r2 = r6 + r7
            s1.k.t0(r0, r0, r2, r6, r1)
            int r6 = r5.f7304e
            int r6 = r6 + r7
            r5.f7304e = r6
            return
        L3c:
            java.lang.OutOfMemoryError r6 = new java.lang.OutOfMemoryError
            r6.<init>()
            throw r6
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            int r0 = r4.f7304e
            if (r5 < 0) goto Lb
            if (r5 >= r0) goto Lb
            java.lang.Object[] r0 = r4.f7303d
            r5 = r0[r5]
            return r5
        Lb:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    public final java.lang.Object h(int r5) {
            r4 = this;
            int r0 = r4.modCount
            int r0 = r0 + 1
            r4.modCount = r0
            java.lang.Object[] r0 = r4.f7303d
            r1 = r0[r5]
            int r2 = r5 + 1
            int r3 = r4.f7304e
            s1.k.t0(r0, r0, r5, r2, r3)
            java.lang.Object[] r5 = r4.f7303d
            int r0 = r4.f7304e
            int r0 = r0 + (-1)
            java.lang.String r2 = "<this>"
            D1.i.e(r5, r2)
            r2 = 0
            r5[r0] = r2
            int r5 = r4.f7304e
            int r5 = r5 + (-1)
            r4.f7304e = r5
            return r1
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
            r6 = this;
            java.lang.Object[] r0 = r6.f7303d
            int r1 = r6.f7304e
            r2 = 1
            r3 = 0
            r4 = r3
        L7:
            if (r4 >= r1) goto L19
            r5 = r0[r4]
            int r2 = r2 * 31
            if (r5 == 0) goto L14
            int r5 = r5.hashCode()
            goto L15
        L14:
            r5 = r3
        L15:
            int r2 = r2 + r5
            int r4 = r4 + 1
            goto L7
        L19:
            return r2
    }

    public final void i(int r4, int r5) {
            r3 = this;
            if (r5 <= 0) goto L8
            int r0 = r3.modCount
            int r0 = r0 + 1
            r3.modCount = r0
        L8:
            java.lang.Object[] r0 = r3.f7303d
            int r1 = r4 + r5
            int r2 = r3.f7304e
            s1.k.t0(r0, r0, r4, r1, r2)
            java.lang.Object[] r4 = r3.f7303d
            int r0 = r3.f7304e
            int r1 = r0 - r5
            java.lang.String r2 = "<this>"
            D1.i.e(r4, r2)
        L1c:
            if (r1 >= r0) goto L24
            r2 = 0
            r4[r1] = r2
            int r1 = r1 + 1
            goto L1c
        L24:
            int r4 = r3.f7304e
            int r4 = r4 - r5
            r3.f7304e = r4
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.f7304e
            if (r0 >= r1) goto L13
            java.lang.Object[] r1 = r2.f7303d
            r1 = r1[r0]
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L10
            return r0
        L10:
            int r0 = r0 + 1
            goto L1
        L13:
            r3 = -1
            return r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f7304e
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    public final int j(int r6, int r7, java.util.Collection r8, boolean r9) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r0 >= r7) goto L20
            java.lang.Object[] r2 = r5.f7303d
            int r3 = r6 + r0
            r2 = r2[r3]
            boolean r2 = r8.contains(r2)
            if (r2 != r9) goto L1d
            java.lang.Object[] r2 = r5.f7303d
            int r4 = r1 + 1
            int r1 = r1 + r6
            int r0 = r0 + 1
            r3 = r2[r3]
            r2[r1] = r3
            r1 = r4
            goto L2
        L1d:
            int r0 = r0 + 1
            goto L2
        L20:
            int r8 = r7 - r1
            java.lang.Object[] r9 = r5.f7303d
            int r7 = r7 + r6
            int r0 = r5.f7304e
            int r6 = r6 + r1
            s1.k.t0(r9, r9, r6, r7, r0)
            java.lang.Object[] r6 = r5.f7303d
            int r7 = r5.f7304e
            int r9 = r7 - r8
            java.lang.String r0 = "<this>"
            D1.i.e(r6, r0)
        L36:
            if (r9 >= r7) goto L3e
            r0 = 0
            r6[r9] = r0
            int r9 = r9 + 1
            goto L36
        L3e:
            if (r8 <= 0) goto L46
            int r6 = r5.modCount
            int r6 = r6 + 1
            r5.modCount = r6
        L46:
            int r6 = r5.f7304e
            int r6 = r6 - r8
            r5.f7304e = r6
            return r8
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f7304e
            int r0 = r0 + (-1)
        L4:
            if (r0 < 0) goto L14
            java.lang.Object[] r1 = r2.f7303d
            r1 = r1[r0]
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L11
            return r0
        L11:
            int r0 = r0 + (-1)
            goto L4
        L14:
            r3 = -1
            return r3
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
            int r0 = r4.f7304e
            if (r5 < 0) goto Lc
            if (r5 > r0) goto Lc
            Q.w r0 = new Q.w
            r0.<init>(r4, r5)
            return r0
        Lc:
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
            r0.f()
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lc
            r0.b(r1)
        Lc:
            if (r1 < 0) goto L10
            r1 = 1
            goto L11
        L10:
            r1 = 0
        L11:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            r2.f()
            int r0 = r2.f7304e
            r1 = 0
            int r3 = r2.j(r1, r0, r3, r1)
            if (r3 <= 0) goto L12
            r1 = 1
        L12:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r4, r0)
            r3.f()
            int r0 = r3.f7304e
            r1 = 0
            r2 = 1
            int r4 = r3.j(r1, r0, r4, r2)
            if (r4 <= 0) goto L13
            r1 = r2
        L13:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r4, java.lang.Object r5) {
            r3 = this;
            r3.f()
            int r0 = r3.f7304e
            if (r4 < 0) goto L10
            if (r4 >= r0) goto L10
            java.lang.Object[] r0 = r3.f7303d
            r1 = r0[r4]
            r0[r4] = r5
            return r1
        L10:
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
            int r0 = r7.f7304e
            Y.h.i(r8, r9, r0)
            t1.a r0 = new t1.a
            java.lang.Object[] r2 = r7.f7303d
            int r4 = r9 - r8
            r5 = 0
            r1 = r0
            r3 = r8
            r6 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r3 = this;
            java.lang.Object[] r0 = r3.f7303d
            r1 = 0
            int r2 = r3.f7304e
            java.lang.Object[] r0 = s1.k.w0(r0, r1, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray(java.lang.Object[] r4) {
            r3 = this;
            java.lang.String r0 = "array"
            D1.i.e(r4, r0)
            int r0 = r4.length
            int r1 = r3.f7304e
            r2 = 0
            if (r0 >= r1) goto L1b
            java.lang.Object[] r0 = r3.f7303d
            java.lang.Class r4 = r4.getClass()
            java.lang.Object[] r4 = java.util.Arrays.copyOfRange(r0, r2, r1, r4)
            java.lang.String r0 = "copyOfRange(...)"
            D1.i.d(r4, r0)
            return r4
        L1b:
            java.lang.Object[] r0 = r3.f7303d
            s1.k.t0(r0, r4, r2, r2, r1)
            int r0 = r3.f7304e
            Y.f.C(r0, r4)
            return r4
    }

    @Override // java.util.AbstractCollection
    public final java.lang.String toString() {
            r3 = this;
            java.lang.Object[] r0 = r3.f7303d
            r1 = 0
            int r2 = r3.f7304e
            java.lang.String r0 = Y.h.e(r0, r1, r2, r3)
            return r0
    }
}
