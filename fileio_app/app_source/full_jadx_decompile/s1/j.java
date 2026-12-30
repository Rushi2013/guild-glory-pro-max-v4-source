package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends s1.g {

    /* renamed from: g  reason: collision with root package name */
    public static final java.lang.Object[] f7164g = null;

    /* renamed from: d  reason: collision with root package name */
    public int f7165d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object[] f7166e;

    /* renamed from: f  reason: collision with root package name */
    public int f7167f;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            s1.j.f7164g = r0
            return
    }

    public j() {
            r1 = this;
            r1.<init>()
            java.lang.Object[] r0 = s1.j.f7164g
            r1.f7166e = r0
            return
    }

    @Override // s1.g
    public final int a() {
            r1 = this;
            int r0 = r1.f7167f
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f7167f
            if (r8 < 0) goto La1
            if (r8 > r0) goto La1
            if (r8 != r0) goto Lc
            r7.addLast(r9)
            return
        Lc:
            if (r8 != 0) goto L12
            r7.addFirst(r9)
            return
        L12:
            r7.i()
            int r0 = r7.f7167f
            r1 = 1
            int r0 = r0 + r1
            r7.d(r0)
            int r0 = r7.f7165d
            int r0 = r0 + r8
            int r0 = r7.h(r0)
            int r2 = r7.f7167f
            int r3 = r2 + 1
            int r3 = r3 >> r1
            r4 = 0
            if (r8 >= r3) goto L72
            java.lang.String r8 = "<this>"
            if (r0 != 0) goto L35
            java.lang.Object[] r0 = r7.f7166e
            D1.i.e(r0, r8)
            int r0 = r0.length
        L35:
            int r0 = r0 - r1
            int r2 = r7.f7165d
            if (r2 != 0) goto L42
            java.lang.Object[] r2 = r7.f7166e
            D1.i.e(r2, r8)
            int r8 = r2.length
            int r8 = r8 - r1
            goto L44
        L42:
            int r8 = r2 + (-1)
        L44:
            int r2 = r7.f7165d
            if (r0 < r2) goto L56
            java.lang.Object[] r3 = r7.f7166e
            r4 = r3[r2]
            r3[r8] = r4
            int r4 = r2 + 1
            int r5 = r0 + 1
            s1.k.t0(r3, r3, r2, r4, r5)
            goto L6b
        L56:
            java.lang.Object[] r3 = r7.f7166e
            int r5 = r2 + (-1)
            int r6 = r3.length
            s1.k.t0(r3, r3, r5, r2, r6)
            java.lang.Object[] r2 = r7.f7166e
            int r3 = r2.length
            int r3 = r3 - r1
            r5 = r2[r4]
            r2[r3] = r5
            int r3 = r0 + 1
            s1.k.t0(r2, r2, r4, r1, r3)
        L6b:
            java.lang.Object[] r2 = r7.f7166e
            r2[r0] = r9
            r7.f7165d = r8
            goto L9b
        L72:
            int r8 = r7.f7165d
            int r2 = r2 + r8
            int r8 = r7.h(r2)
            if (r0 >= r8) goto L83
            java.lang.Object[] r2 = r7.f7166e
            int r3 = r0 + 1
            s1.k.t0(r2, r2, r3, r0, r8)
            goto L97
        L83:
            java.lang.Object[] r2 = r7.f7166e
            s1.k.t0(r2, r2, r1, r4, r8)
            java.lang.Object[] r8 = r7.f7166e
            int r2 = r8.length
            int r2 = r2 - r1
            r2 = r8[r2]
            r8[r4] = r2
            int r2 = r0 + 1
            int r3 = r8.length
            int r3 = r3 - r1
            s1.k.t0(r8, r8, r2, r0, r3)
        L97:
            java.lang.Object[] r8 = r7.f7166e
            r8[r0] = r9
        L9b:
            int r8 = r7.f7167f
            int r8 = r8 + r1
            r7.f7167f = r8
            return
        La1:
            java.lang.IndexOutOfBoundsException r9 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r8 = A.AbstractC0016m.e(r1, r8, r2, r0)
            r9.<init>(r8)
            throw r9
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            r0.addLast(r1)
            r1 = 1
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int r9, java.util.Collection r10) {
            r8 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r10, r0)
            int r0 = r8.f7167f
            if (r9 < 0) goto Ldb
            if (r9 > r0) goto Ldb
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            return r1
        L13:
            int r0 = r8.f7167f
            if (r9 != r0) goto L1c
            boolean r9 = r8.addAll(r10)
            return r9
        L1c:
            r8.i()
            int r0 = r8.f7167f
            int r2 = r10.size()
            int r2 = r2 + r0
            r8.d(r2)
            int r0 = r8.f7165d
            int r2 = r8.f7167f
            int r2 = r2 + r0
            int r0 = r8.h(r2)
            int r2 = r8.f7165d
            int r2 = r2 + r9
            int r2 = r8.h(r2)
            int r3 = r10.size()
            int r4 = r8.f7167f
            r5 = 1
            int r4 = r4 + r5
            int r4 = r4 >> r5
            if (r9 >= r4) goto L95
            int r9 = r8.f7165d
            int r0 = r9 - r3
            if (r2 < r9) goto L6e
            if (r0 < 0) goto L52
            java.lang.Object[] r1 = r8.f7166e
            s1.k.t0(r1, r1, r0, r9, r2)
            goto L8a
        L52:
            java.lang.Object[] r4 = r8.f7166e
            int r6 = r4.length
            int r0 = r0 + r6
            int r6 = r2 - r9
            int r7 = r4.length
            int r7 = r7 - r0
            if (r7 < r6) goto L60
            s1.k.t0(r4, r4, r0, r9, r2)
            goto L8a
        L60:
            int r6 = r9 + r7
            s1.k.t0(r4, r4, r0, r9, r6)
            java.lang.Object[] r9 = r8.f7166e
            int r4 = r8.f7165d
            int r4 = r4 + r7
            s1.k.t0(r9, r9, r1, r4, r2)
            goto L8a
        L6e:
            java.lang.Object[] r4 = r8.f7166e
            int r6 = r4.length
            s1.k.t0(r4, r4, r0, r9, r6)
            if (r3 < r2) goto L7e
            java.lang.Object[] r9 = r8.f7166e
            int r4 = r9.length
            int r4 = r4 - r3
            s1.k.t0(r9, r9, r4, r1, r2)
            goto L8a
        L7e:
            java.lang.Object[] r9 = r8.f7166e
            int r4 = r9.length
            int r4 = r4 - r3
            s1.k.t0(r9, r9, r4, r1, r3)
            java.lang.Object[] r9 = r8.f7166e
            s1.k.t0(r9, r9, r1, r3, r2)
        L8a:
            r8.f7165d = r0
            int r2 = r2 - r3
            int r9 = r8.f(r2)
            r8.c(r9, r10)
            goto Lda
        L95:
            int r9 = r2 + r3
            if (r2 >= r0) goto Lb9
            int r3 = r3 + r0
            java.lang.Object[] r4 = r8.f7166e
            int r6 = r4.length
            if (r3 > r6) goto La3
            s1.k.t0(r4, r4, r9, r2, r0)
            goto Ld7
        La3:
            int r6 = r4.length
            if (r9 < r6) goto Lac
            int r1 = r4.length
            int r9 = r9 - r1
            s1.k.t0(r4, r4, r9, r2, r0)
            goto Ld7
        Lac:
            int r6 = r4.length
            int r3 = r3 - r6
            int r3 = r0 - r3
            s1.k.t0(r4, r4, r1, r3, r0)
            java.lang.Object[] r0 = r8.f7166e
            s1.k.t0(r0, r0, r9, r2, r3)
            goto Ld7
        Lb9:
            java.lang.Object[] r4 = r8.f7166e
            s1.k.t0(r4, r4, r3, r1, r0)
            java.lang.Object[] r0 = r8.f7166e
            int r4 = r0.length
            if (r9 < r4) goto Lca
            int r1 = r0.length
            int r9 = r9 - r1
            int r1 = r0.length
            s1.k.t0(r0, r0, r9, r2, r1)
            goto Ld7
        Lca:
            int r4 = r0.length
            int r4 = r4 - r3
            int r6 = r0.length
            s1.k.t0(r0, r0, r1, r4, r6)
            java.lang.Object[] r0 = r8.f7166e
            int r1 = r0.length
            int r1 = r1 - r3
            s1.k.t0(r0, r0, r9, r2, r1)
        Ld7:
            r8.c(r2, r10)
        Lda:
            return r5
        Ldb:
            java.lang.IndexOutOfBoundsException r10 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r9 = A.AbstractC0016m.e(r1, r9, r2, r0)
            r10.<init>(r9)
            throw r10
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto Ld
            r3 = 0
            return r3
        Ld:
            r2.i()
            int r0 = r2.a()
            int r1 = r3.size()
            int r1 = r1 + r0
            r2.d(r1)
            int r0 = r2.f7165d
            int r1 = r2.a()
            int r1 = r1 + r0
            int r0 = r2.h(r1)
            r2.c(r0, r3)
            r3 = 1
            return r3
    }

    public final void addFirst(java.lang.Object r3) {
            r2 = this;
            r2.i()
            int r0 = r2.f7167f
            int r0 = r0 + 1
            r2.d(r0)
            int r0 = r2.f7165d
            if (r0 != 0) goto L16
            java.lang.Object[] r0 = r2.f7166e
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            int r0 = r0.length
        L16:
            int r0 = r0 + (-1)
            r2.f7165d = r0
            java.lang.Object[] r1 = r2.f7166e
            r1[r0] = r3
            int r3 = r2.f7167f
            int r3 = r3 + 1
            r2.f7167f = r3
            return
    }

    public final void addLast(java.lang.Object r4) {
            r3 = this;
            r3.i()
            int r0 = r3.a()
            int r0 = r0 + 1
            r3.d(r0)
            java.lang.Object[] r0 = r3.f7166e
            int r1 = r3.f7165d
            int r2 = r3.a()
            int r2 = r2 + r1
            int r1 = r3.h(r2)
            r0[r1] = r4
            int r4 = r3.a()
            int r4 = r4 + 1
            r3.f7167f = r4
            return
    }

    @Override // s1.g
    public final java.lang.Object b(int r9) {
            r8 = this;
            int r0 = r8.f7167f
            if (r9 < 0) goto L8f
            if (r9 >= r0) goto L8f
            int r0 = s1.m.G(r8)
            if (r9 != r0) goto L11
            java.lang.Object r9 = r8.removeLast()
            return r9
        L11:
            if (r9 != 0) goto L18
            java.lang.Object r9 = r8.removeFirst()
            return r9
        L18:
            r8.i()
            int r0 = r8.f7165d
            int r0 = r0 + r9
            int r0 = r8.h(r0)
            java.lang.Object[] r1 = r8.f7166e
            r2 = r1[r0]
            int r3 = r8.f7167f
            r4 = 1
            int r3 = r3 >> r4
            r5 = 0
            r6 = 0
            if (r9 >= r3) goto L59
            int r9 = r8.f7165d
            if (r0 < r9) goto L38
            int r3 = r9 + 1
            s1.k.t0(r1, r1, r3, r9, r0)
            goto L4c
        L38:
            s1.k.t0(r1, r1, r4, r6, r0)
            java.lang.Object[] r9 = r8.f7166e
            int r0 = r9.length
            int r0 = r0 - r4
            r0 = r9[r0]
            r9[r6] = r0
            int r0 = r8.f7165d
            int r1 = r0 + 1
            int r3 = r9.length
            int r3 = r3 - r4
            s1.k.t0(r9, r9, r1, r0, r3)
        L4c:
            java.lang.Object[] r9 = r8.f7166e
            int r0 = r8.f7165d
            r9[r0] = r5
            int r9 = r8.e(r0)
            r8.f7165d = r9
            goto L89
        L59:
            int r9 = r8.f7165d
            int r1 = s1.m.G(r8)
            int r1 = r1 + r9
            int r9 = r8.h(r1)
            if (r0 > r9) goto L70
            java.lang.Object[] r1 = r8.f7166e
            int r3 = r0 + 1
            int r6 = r9 + 1
            s1.k.t0(r1, r1, r0, r3, r6)
            goto L85
        L70:
            java.lang.Object[] r1 = r8.f7166e
            int r3 = r0 + 1
            int r7 = r1.length
            s1.k.t0(r1, r1, r0, r3, r7)
            java.lang.Object[] r0 = r8.f7166e
            int r1 = r0.length
            int r1 = r1 - r4
            r3 = r0[r6]
            r0[r1] = r3
            int r1 = r9 + 1
            s1.k.t0(r0, r0, r6, r4, r1)
        L85:
            java.lang.Object[] r0 = r8.f7166e
            r0[r9] = r5
        L89:
            int r9 = r8.f7167f
            int r9 = r9 - r4
            r8.f7167f = r9
            return r2
        L8f:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r9 = A.AbstractC0016m.e(r2, r9, r3, r0)
            r1.<init>(r9)
            throw r1
    }

    public final void c(int r5, java.util.Collection r6) {
            r4 = this;
            java.util.Iterator r0 = r6.iterator()
            java.lang.Object[] r1 = r4.f7166e
            int r1 = r1.length
        L7:
            if (r5 >= r1) goto L1a
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object[] r2 = r4.f7166e
            java.lang.Object r3 = r0.next()
            r2[r5] = r3
            int r5 = r5 + 1
            goto L7
        L1a:
            int r5 = r4.f7165d
            r1 = 0
        L1d:
            if (r1 >= r5) goto L30
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object[] r2 = r4.f7166e
            java.lang.Object r3 = r0.next()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L1d
        L30:
            int r5 = r4.a()
            int r6 = r6.size()
            int r6 = r6 + r5
            r4.f7167f = r6
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L19
            r2.i()
            int r0 = r2.f7165d
            int r1 = r2.a()
            int r1 = r1 + r0
            int r0 = r2.h(r1)
            int r1 = r2.f7165d
            r2.g(r1, r0)
        L19:
            r0 = 0
            r2.f7165d = r0
            r2.f7167f = r0
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    public final void d(int r5) {
            r4 = this;
            if (r5 < 0) goto L45
            java.lang.Object[] r0 = r4.f7166e
            int r1 = r0.length
            if (r5 > r1) goto L8
            return
        L8:
            java.lang.Object[] r1 = s1.j.f7164g
            if (r0 != r1) goto L16
            r0 = 10
            if (r5 >= r0) goto L11
            r5 = r0
        L11:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r4.f7166e = r5
            return
        L16:
            int r1 = r0.length
            int r2 = r1 >> 1
            int r1 = r1 + r2
            int r2 = r1 - r5
            if (r2 >= 0) goto L1f
            r1 = r5
        L1f:
            r2 = 2147483639(0x7ffffff7, float:NaN)
            int r3 = r1 - r2
            if (r3 <= 0) goto L2e
            if (r5 <= r2) goto L2d
            r5 = 2147483647(0x7fffffff, float:NaN)
            r1 = r5
            goto L2e
        L2d:
            r1 = r2
        L2e:
            java.lang.Object[] r5 = new java.lang.Object[r1]
            int r1 = r4.f7165d
            int r2 = r0.length
            r3 = 0
            s1.k.t0(r0, r5, r3, r1, r2)
            java.lang.Object[] r0 = r4.f7166e
            int r1 = r0.length
            int r2 = r4.f7165d
            int r1 = r1 - r2
            s1.k.t0(r0, r5, r1, r3, r2)
            r4.f7165d = r3
            r4.f7166e = r5
            return
        L45:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Deque is too big."
            r5.<init>(r0)
            throw r5
    }

    public final int e(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f7166e
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            int r0 = r0.length
            int r0 = r0 + (-1)
            if (r3 != r0) goto Le
            r3 = 0
            goto L10
        Le:
            int r3 = r3 + 1
        L10:
            return r3
    }

    public final int f(int r2) {
            r1 = this;
            if (r2 >= 0) goto L6
            java.lang.Object[] r0 = r1.f7166e
            int r0 = r0.length
            int r2 = r2 + r0
        L6:
            return r2
    }

    public final java.lang.Object first() {
            r2 = this;
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.Object[] r0 = r2.f7166e
            int r1 = r2.f7165d
            r0 = r0[r1]
            return r0
        Ld:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
    }

    public final void g(int r3, int r4) {
            r2 = this;
            if (r3 >= r4) goto L8
            java.lang.Object[] r0 = r2.f7166e
            s1.k.x0(r0, r3, r4)
            goto L14
        L8:
            java.lang.Object[] r0 = r2.f7166e
            int r1 = r0.length
            s1.k.x0(r0, r3, r1)
            java.lang.Object[] r3 = r2.f7166e
            r0 = 0
            s1.k.x0(r3, r0, r4)
        L14:
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r5) {
            r4 = this;
            int r0 = r4.a()
            if (r5 < 0) goto L14
            if (r5 >= r0) goto L14
            java.lang.Object[] r0 = r4.f7166e
            int r1 = r4.f7165d
            int r1 = r1 + r5
            int r5 = r4.h(r1)
            r5 = r0[r5]
            return r5
        L14:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index: "
            java.lang.String r3 = ", size: "
            java.lang.String r5 = A.AbstractC0016m.e(r2, r5, r3, r0)
            r1.<init>(r5)
            throw r1
    }

    public final int h(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f7166e
            int r1 = r0.length
            if (r3 < r1) goto L7
            int r0 = r0.length
            int r3 = r3 - r0
        L7:
            return r3
    }

    public final void i() {
            r1 = this;
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f7165d
            int r1 = r4.a()
            int r1 = r1 + r0
            int r0 = r4.h(r1)
            int r1 = r4.f7165d
            if (r1 >= r0) goto L22
        Lf:
            if (r1 >= r0) goto L50
            java.lang.Object[] r2 = r4.f7166e
            r2 = r2[r1]
            boolean r2 = D1.i.a(r5, r2)
            if (r2 == 0) goto L1f
            int r5 = r4.f7165d
        L1d:
            int r1 = r1 - r5
            return r1
        L1f:
            int r1 = r1 + 1
            goto Lf
        L22:
            if (r1 < r0) goto L50
            java.lang.Object[] r2 = r4.f7166e
            int r2 = r2.length
        L27:
            if (r1 >= r2) goto L39
            java.lang.Object[] r3 = r4.f7166e
            r3 = r3[r1]
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L36
            int r5 = r4.f7165d
            goto L1d
        L36:
            int r1 = r1 + 1
            goto L27
        L39:
            r1 = 0
        L3a:
            if (r1 >= r0) goto L50
            java.lang.Object[] r2 = r4.f7166e
            r2 = r2[r1]
            boolean r2 = D1.i.a(r5, r2)
            if (r2 == 0) goto L4d
            java.lang.Object[] r5 = r4.f7166e
            int r5 = r5.length
            int r1 = r1 + r5
            int r5 = r4.f7165d
            goto L1d
        L4d:
            int r1 = r1 + 1
            goto L3a
        L50:
            r5 = -1
            return r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.a()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f7165d
            int r1 = r4.f7167f
            int r1 = r1 + r0
            int r0 = r4.h(r1)
            int r1 = r4.f7165d
            r2 = -1
            if (r1 >= r0) goto L25
            int r0 = r0 + (-1)
            if (r1 > r0) goto L5f
        L12:
            java.lang.Object[] r3 = r4.f7166e
            r3 = r3[r0]
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L20
            int r5 = r4.f7165d
        L1e:
            int r0 = r0 - r5
            return r0
        L20:
            if (r0 == r1) goto L5f
            int r0 = r0 + (-1)
            goto L12
        L25:
            if (r1 <= r0) goto L5f
            int r0 = r0 + (-1)
        L29:
            if (r2 >= r0) goto L3f
            java.lang.Object[] r1 = r4.f7166e
            r1 = r1[r0]
            boolean r1 = D1.i.a(r5, r1)
            if (r1 == 0) goto L3c
            java.lang.Object[] r5 = r4.f7166e
            int r5 = r5.length
            int r0 = r0 + r5
            int r5 = r4.f7165d
            goto L1e
        L3c:
            int r0 = r0 + (-1)
            goto L29
        L3f:
            java.lang.Object[] r0 = r4.f7166e
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r4.f7165d
            if (r1 > r0) goto L5f
        L4d:
            java.lang.Object[] r3 = r4.f7166e
            r3 = r3[r0]
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L5a
            int r5 = r4.f7165d
            goto L1e
        L5a:
            if (r0 == r1) goto L5f
            int r0 = r0 + (-1)
            goto L4d
        L5f:
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 != r0) goto L9
            r2 = 0
            return r2
        L9:
            r1.b(r2)
            r2 = 1
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection r11) {
            r10 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r11, r0)
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 != 0) goto L8f
            java.lang.Object[] r0 = r10.f7166e
            int r0 = r0.length
            if (r0 != 0) goto L13
            goto L8f
        L13:
            int r0 = r10.f7165d
            int r2 = r10.f7167f
            int r2 = r2 + r0
            int r0 = r10.h(r2)
            int r2 = r10.f7165d
            r3 = 1
            if (r2 >= r0) goto L40
            r4 = r2
        L22:
            if (r2 >= r0) goto L3a
            java.lang.Object[] r5 = r10.f7166e
            r5 = r5[r2]
            boolean r6 = r11.contains(r5)
            if (r6 != 0) goto L36
            java.lang.Object[] r6 = r10.f7166e
            int r7 = r4 + 1
            r6[r4] = r5
            r4 = r7
            goto L37
        L36:
            r1 = r3
        L37:
            int r2 = r2 + 1
            goto L22
        L3a:
            java.lang.Object[] r11 = r10.f7166e
            s1.k.x0(r11, r4, r0)
            goto L81
        L40:
            java.lang.Object[] r4 = r10.f7166e
            int r4 = r4.length
            r6 = r1
            r5 = r2
        L45:
            r7 = 0
            if (r2 >= r4) goto L60
            java.lang.Object[] r8 = r10.f7166e
            r9 = r8[r2]
            r8[r2] = r7
            boolean r7 = r11.contains(r9)
            if (r7 != 0) goto L5c
            java.lang.Object[] r7 = r10.f7166e
            int r8 = r5 + 1
            r7[r5] = r9
            r5 = r8
            goto L5d
        L5c:
            r6 = r3
        L5d:
            int r2 = r2 + 1
            goto L45
        L60:
            int r2 = r10.h(r5)
            r4 = r2
        L65:
            if (r1 >= r0) goto L80
            java.lang.Object[] r2 = r10.f7166e
            r5 = r2[r1]
            r2[r1] = r7
            boolean r2 = r11.contains(r5)
            if (r2 != 0) goto L7c
            java.lang.Object[] r2 = r10.f7166e
            r2[r4] = r5
            int r4 = r10.e(r4)
            goto L7d
        L7c:
            r6 = r3
        L7d:
            int r1 = r1 + 1
            goto L65
        L80:
            r1 = r6
        L81:
            if (r1 == 0) goto L8f
            r10.i()
            int r11 = r10.f7165d
            int r4 = r4 - r11
            int r11 = r10.f(r4)
            r10.f7167f = r11
        L8f:
            return r1
    }

    public final java.lang.Object removeFirst() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L21
            r4.i()
            java.lang.Object[] r0 = r4.f7166e
            int r1 = r4.f7165d
            r2 = r0[r1]
            r3 = 0
            r0[r1] = r3
            int r0 = r4.e(r1)
            r4.f7165d = r0
            int r0 = r4.a()
            int r0 = r0 + (-1)
            r4.f7167f = r0
            return r2
        L21:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object removeLast() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L24
            r4.i()
            int r0 = r4.f7165d
            int r1 = s1.m.G(r4)
            int r1 = r1 + r0
            int r0 = r4.h(r1)
            java.lang.Object[] r1 = r4.f7166e
            r2 = r1[r0]
            r3 = 0
            r1[r0] = r3
            int r0 = r4.a()
            int r0 = r0 + (-1)
            r4.f7167f = r0
            return r2
        L24:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.AbstractList
    public final void removeRange(int r8, int r9) {
            r7 = this;
            int r0 = r7.f7167f
            Y.h.i(r8, r9, r0)
            int r0 = r9 - r8
            if (r0 != 0) goto La
            return
        La:
            int r1 = r7.f7167f
            if (r0 != r1) goto L12
            r7.clear()
            return
        L12:
            r1 = 1
            if (r0 != r1) goto L19
            r7.b(r8)
            return
        L19:
            r7.i()
            int r2 = r7.f7167f
            int r2 = r2 - r9
            if (r8 >= r2) goto L64
            int r2 = r7.f7165d
            int r3 = r8 + (-1)
            int r3 = r3 + r2
            int r2 = r7.h(r3)
            int r3 = r7.f7165d
            int r9 = r9 - r1
            int r9 = r9 + r3
            int r9 = r7.h(r9)
        L32:
            if (r8 <= 0) goto L55
            int r1 = r2 + 1
            int r3 = r9 + 1
            int r3 = java.lang.Math.min(r1, r3)
            int r3 = java.lang.Math.min(r8, r3)
            java.lang.Object[] r4 = r7.f7166e
            int r9 = r9 - r3
            int r5 = r9 + 1
            int r2 = r2 - r3
            int r6 = r2 + 1
            s1.k.t0(r4, r4, r5, r6, r1)
            int r2 = r7.f(r2)
            int r9 = r7.f(r9)
            int r8 = r8 - r3
            goto L32
        L55:
            int r8 = r7.f7165d
            int r8 = r8 + r0
            int r8 = r7.h(r8)
            int r9 = r7.f7165d
            r7.g(r9, r8)
            r7.f7165d = r8
            goto La8
        L64:
            int r1 = r7.f7165d
            int r1 = r1 + r9
            int r1 = r7.h(r1)
            int r2 = r7.f7165d
            int r2 = r2 + r8
            int r8 = r7.h(r2)
            int r2 = r7.f7167f
        L74:
            int r2 = r2 - r9
            if (r2 <= 0) goto L96
            java.lang.Object[] r9 = r7.f7166e
            int r3 = r9.length
            int r3 = r3 - r1
            int r9 = r9.length
            int r9 = r9 - r8
            int r9 = java.lang.Math.min(r3, r9)
            int r9 = java.lang.Math.min(r2, r9)
            java.lang.Object[] r3 = r7.f7166e
            int r4 = r1 + r9
            s1.k.t0(r3, r3, r8, r1, r4)
            int r1 = r7.h(r4)
            int r8 = r8 + r9
            int r8 = r7.h(r8)
            goto L74
        L96:
            int r8 = r7.f7165d
            int r9 = r7.f7167f
            int r9 = r9 + r8
            int r8 = r7.h(r9)
            int r9 = r8 - r0
            int r9 = r7.f(r9)
            r7.g(r9, r8)
        La8:
            int r8 = r7.f7167f
            int r8 = r8 - r0
            r7.f7167f = r8
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection r11) {
            r10 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r11, r0)
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 != 0) goto L8f
            java.lang.Object[] r0 = r10.f7166e
            int r0 = r0.length
            if (r0 != 0) goto L13
            goto L8f
        L13:
            int r0 = r10.f7165d
            int r2 = r10.f7167f
            int r2 = r2 + r0
            int r0 = r10.h(r2)
            int r2 = r10.f7165d
            r3 = 1
            if (r2 >= r0) goto L40
            r4 = r2
        L22:
            if (r2 >= r0) goto L3a
            java.lang.Object[] r5 = r10.f7166e
            r5 = r5[r2]
            boolean r6 = r11.contains(r5)
            if (r6 == 0) goto L36
            java.lang.Object[] r6 = r10.f7166e
            int r7 = r4 + 1
            r6[r4] = r5
            r4 = r7
            goto L37
        L36:
            r1 = r3
        L37:
            int r2 = r2 + 1
            goto L22
        L3a:
            java.lang.Object[] r11 = r10.f7166e
            s1.k.x0(r11, r4, r0)
            goto L81
        L40:
            java.lang.Object[] r4 = r10.f7166e
            int r4 = r4.length
            r6 = r1
            r5 = r2
        L45:
            r7 = 0
            if (r2 >= r4) goto L60
            java.lang.Object[] r8 = r10.f7166e
            r9 = r8[r2]
            r8[r2] = r7
            boolean r7 = r11.contains(r9)
            if (r7 == 0) goto L5c
            java.lang.Object[] r7 = r10.f7166e
            int r8 = r5 + 1
            r7[r5] = r9
            r5 = r8
            goto L5d
        L5c:
            r6 = r3
        L5d:
            int r2 = r2 + 1
            goto L45
        L60:
            int r2 = r10.h(r5)
            r4 = r2
        L65:
            if (r1 >= r0) goto L80
            java.lang.Object[] r2 = r10.f7166e
            r5 = r2[r1]
            r2[r1] = r7
            boolean r2 = r11.contains(r5)
            if (r2 == 0) goto L7c
            java.lang.Object[] r2 = r10.f7166e
            r2[r4] = r5
            int r4 = r10.e(r4)
            goto L7d
        L7c:
            r6 = r3
        L7d:
            int r1 = r1 + 1
            goto L65
        L80:
            r1 = r6
        L81:
            if (r1 == 0) goto L8f
            r10.i()
            int r11 = r10.f7165d
            int r4 = r4 - r11
            int r11 = r10.f(r4)
            r10.f7167f = r11
        L8f:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.a()
            if (r4 < 0) goto L16
            if (r4 >= r0) goto L16
            int r0 = r3.f7165d
            int r0 = r0 + r4
            int r4 = r3.h(r0)
            java.lang.Object[] r0 = r3.f7166e
            r1 = r0[r4]
            r0[r4] = r5
            return r1
        L16:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r0)
            r5.<init>(r4)
            throw r5
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r1 = this;
            int r0 = r1.a()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r0 = r1.toArray(r0)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray(java.lang.Object[] r6) {
            r5 = this;
            java.lang.String r0 = "array"
            D1.i.e(r6, r0)
            int r0 = r6.length
            int r1 = r5.f7167f
            if (r0 < r1) goto Lb
            goto L1e
        Lb:
            java.lang.Class r6 = r6.getClass()
            java.lang.Class r6 = r6.getComponentType()
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r1)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>"
            D1.i.c(r6, r0)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
        L1e:
            int r0 = r5.f7165d
            int r1 = r5.f7167f
            int r1 = r1 + r0
            int r0 = r5.h(r1)
            int r1 = r5.f7165d
            if (r1 >= r0) goto L32
            java.lang.Object[] r2 = r5.f7166e
            r3 = 2
            s1.k.v0(r2, r6, r1, r0, r3)
            goto L4a
        L32:
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L4a
            java.lang.Object[] r1 = r5.f7166e
            int r2 = r5.f7165d
            int r3 = r1.length
            r4 = 0
            s1.k.t0(r1, r6, r4, r2, r3)
            java.lang.Object[] r1 = r5.f7166e
            int r2 = r1.length
            int r3 = r5.f7165d
            int r2 = r2 - r3
            s1.k.t0(r1, r6, r2, r4, r0)
        L4a:
            int r0 = r5.f7167f
            Y.f.C(r0, r6)
            return r6
    }
}
