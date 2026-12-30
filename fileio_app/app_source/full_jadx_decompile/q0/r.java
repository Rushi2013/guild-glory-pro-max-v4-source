package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r implements java.util.List, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f6338d;

    /* renamed from: e  reason: collision with root package name */
    public long[] f6339e;

    /* renamed from: f  reason: collision with root package name */
    public int f6340f;

    /* renamed from: g  reason: collision with root package name */
    public int f6341g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6342h;

    public r() {
            r2 = this;
            r2.<init>()
            r0 = 16
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2.f6338d = r1
            long[] r0 = new long[r0]
            r2.f6339e = r0
            r0 = -1
            r2.f6340f = r0
            r0 = 1
            r2.f6342h = r0
            return
    }

    public final long a() {
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = q0.AbstractC0754f.a(r0, r1)
            int r2 = r7.f6340f
            int r2 = r2 + 1
            int r3 = s1.m.G(r7)
            if (r2 > r3) goto L39
        L11:
            long[] r4 = r7.f6339e
            r5 = r4[r2]
            int r4 = q0.AbstractC0754f.h(r5, r0)
            if (r4 >= 0) goto L1c
            r0 = r5
        L1c:
            r4 = 32
            long r4 = r0 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L34
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            int r4 = (int) r4
            if (r4 == 0) goto L34
            return r0
        L34:
            if (r2 == r3) goto L39
            int r2 = r2 + 1
            goto L11
        L39:
            return r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public final boolean addAll(int r1, java.util.Collection r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    public final void b(S.p r5, float r6, boolean r7, kotlin.jvm.functions.Function0 r8) {
            r4 = this;
            int r0 = r4.f6340f
            int r1 = r0 + 1
            r4.f6340f = r1
            java.lang.Object[] r2 = r4.f6338d
            int r3 = r2.length
            if (r1 < r3) goto L24
            int r1 = r2.length
            int r1 = r1 + 16
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r3 = "copyOf(this, newSize)"
            D1.i.d(r2, r3)
            r4.f6338d = r2
            long[] r2 = r4.f6339e
            long[] r1 = java.util.Arrays.copyOf(r2, r1)
            D1.i.d(r1, r3)
            r4.f6339e = r1
        L24:
            java.lang.Object[] r1 = r4.f6338d
            int r2 = r4.f6340f
            r1[r2] = r5
            long[] r5 = r4.f6339e
            long r6 = q0.AbstractC0754f.a(r6, r7)
            r5[r2] = r6
            r4.c()
            r8.invoke()
            r4.f6340f = r0
            return
    }

    public final void c() {
            r4 = this;
            int r0 = r4.f6340f
            int r0 = r0 + 1
            int r1 = s1.m.G(r4)
            if (r0 > r1) goto L14
        La:
            java.lang.Object[] r2 = r4.f6338d
            r3 = 0
            r2[r0] = r3
            if (r0 == r1) goto L14
            int r0 = r0 + 1
            goto La
        L14:
            int r0 = r4.f6340f
            int r0 = r0 + 1
            r4.f6341g = r0
            return
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            r0 = -1
            r1.f6340f = r0
            r1.c()
            r0 = 1
            r1.f6342h = r0
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S.p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            S.p r3 = (S.p) r3
            int r3 = r2.indexOf(r3)
            r0 = -1
            if (r3 == r0) goto L10
            r1 = 1
        L10:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            S.p r0 = (S.p) r0
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L1a:
            r2 = 1
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f6338d
            r2 = r0[r2]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            D1.i.c(r2, r0)
            S.p r2 = (S.p) r2
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof S.p
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            S.p r5 = (S.p) r5
            int r0 = s1.m.G(r4)
            if (r0 < 0) goto L20
            r2 = 0
        Lf:
            java.lang.Object[] r3 = r4.f6338d
            r3 = r3[r2]
            boolean r3 = D1.i.a(r3, r5)
            if (r3 == 0) goto L1b
            r1 = r2
            goto L20
        L1b:
            if (r2 == r0) goto L20
            int r2 = r2 + 1
            goto Lf
        L20:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f6341g
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r3 = this;
            Q.w r0 = new Q.w
            r1 = 7
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof S.p
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            S.p r4 = (S.p) r4
            int r0 = s1.m.G(r3)
        Lc:
            if (r1 >= r0) goto L1d
            java.lang.Object[] r2 = r3.f6338d
            r2 = r2[r0]
            boolean r2 = D1.i.a(r2, r4)
            if (r2 == 0) goto L1a
            r1 = r0
            goto L1d
        L1a:
            int r0 = r0 + (-1)
            goto Lc
        L1d:
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r3 = this;
            Q.w r0 = new Q.w
            r1 = 7
            r2 = 0
            r0.<init>(r3, r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r3) {
            r2 = this;
            Q.w r0 = new Q.w
            r1 = 6
            r0.<init>(r2, r3, r1)
            return r0
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public final void replaceAll(java.util.function.UnaryOperator r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            int r0 = r1.f6341g
            return r0
    }

    @Override // java.util.List
    public final void sort(java.util.Comparator r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            q0.q r0 = new q0.q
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
