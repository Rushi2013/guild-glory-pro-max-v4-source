package q0;
/* renamed from: q0.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0765q implements java.util.List, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final int f6335d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6336e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q0.r f6337f;

    public C0765q(q0.r r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f6337f = r1
            r0.f6335d = r2
            r0.f6336e = r3
            return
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

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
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
    public final java.lang.Object get(int r3) {
            r2 = this;
            q0.r r0 = r2.f6337f
            java.lang.Object[] r0 = r0.f6338d
            int r1 = r2.f6335d
            int r3 = r3 + r1
            r3 = r0[r3]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            D1.i.c(r3, r0)
            S.p r3 = (S.p) r3
            return r3
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof S.p
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            S.p r6 = (S.p) r6
            int r0 = r5.f6335d
            int r2 = r5.f6336e
            if (r0 > r2) goto L23
            r3 = r0
        Lf:
            q0.r r4 = r5.f6337f
            java.lang.Object[] r4 = r4.f6338d
            r4 = r4[r3]
            boolean r4 = D1.i.a(r4, r6)
            if (r4 == 0) goto L1e
            int r1 = r3 - r0
            goto L23
        L1e:
            if (r3 == r2) goto L23
            int r3 = r3 + 1
            goto Lf
        L23:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r4 = this;
            Q.w r0 = new Q.w
            int r1 = r4.f6335d
            int r2 = r4.f6336e
            q0.r r3 = r4.f6337f
            r0.<init>(r3, r1, r1, r2)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof S.p
            r1 = -1
            if (r0 != 0) goto L6
            return r1
        L6:
            S.p r5 = (S.p) r5
            int r0 = r4.f6336e
            int r2 = r4.f6335d
            if (r2 > r0) goto L22
        Le:
            q0.r r3 = r4.f6337f
            java.lang.Object[] r3 = r3.f6338d
            r3 = r3[r0]
            boolean r3 = D1.i.a(r3, r5)
            if (r3 == 0) goto L1d
            int r1 = r0 - r2
            goto L22
        L1d:
            if (r0 == r2) goto L22
            int r0 = r0 + (-1)
            goto Le
        L22:
            return r1
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r4 = this;
            Q.w r0 = new Q.w
            int r1 = r4.f6335d
            int r2 = r4.f6336e
            q0.r r3 = r4.f6337f
            r0.<init>(r3, r1, r1, r2)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r5) {
            r4 = this;
            Q.w r0 = new Q.w
            int r1 = r4.f6335d
            int r5 = r5 + r1
            int r2 = r4.f6336e
            q0.r r3 = r4.f6337f
            r0.<init>(r3, r5, r1, r2)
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
            r2 = this;
            int r0 = r2.f6336e
            int r1 = r2.f6335d
            int r0 = r0 - r1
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
    public final java.util.List subList(int r3, int r4) {
            r2 = this;
            q0.q r0 = new q0.q
            int r1 = r2.f6335d
            int r3 = r3 + r1
            int r1 = r1 + r4
            q0.r r4 = r2.f6337f
            r0.<init>(r4, r3, r1)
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
