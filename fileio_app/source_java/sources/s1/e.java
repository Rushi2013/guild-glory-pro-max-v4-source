package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class e extends s1.a implements java.util.List {
    public e() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.List
    public final void add(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public final boolean addAll(int r1, java.util.Collection r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof java.util.List
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String r1 = "other"
            D1.i.e(r6, r1)
            int r1 = r5.size()
            int r3 = r6.size()
            if (r1 == r3) goto L1d
        L1b:
            r0 = r2
            goto L3a
        L1d:
            java.util.Iterator r6 = r6.iterator()
            java.util.Iterator r1 = r5.iterator()
        L25:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r1.next()
            java.lang.Object r4 = r6.next()
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L25
            goto L1b
        L3a:
            return r0
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
            r3 = this;
            java.util.Iterator r0 = r3.iterator()
            r1 = 1
        L5:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1b
            java.lang.Object r2 = r0.next()
            int r1 = r1 * 31
            if (r2 == 0) goto L18
            int r2 = r2.hashCode()
            goto L19
        L18:
            r2 = 0
        L19:
            int r1 = r1 + r2
            goto L5
        L1b:
            return r1
    }

    public int indexOf(java.lang.Object r4) {
            r3 = this;
            java.util.Iterator r0 = r3.iterator()
            r1 = 0
        L5:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L19
            java.lang.Object r2 = r0.next()
            boolean r2 = D1.i.a(r2, r4)
            if (r2 == 0) goto L16
            goto L1a
        L16:
            int r1 = r1 + 1
            goto L5
        L19:
            r1 = -1
        L1a:
            return r1
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator iterator() {
            r2 = this;
            D1.a r0 = new D1.a
            r1 = 1
            r0.<init>(r1, r2)
            return r0
    }

    public int lastIndexOf(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.size()
            java.util.ListIterator r0 = r2.listIterator(r0)
        L8:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r0.previous()
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L8
            int r3 = r0.nextIndex()
            goto L1e
        L1d:
            r3 = -1
        L1e:
            return r3
    }

    public java.util.ListIterator listIterator() {
            r2 = this;
            s1.c r0 = new s1.c
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public java.util.ListIterator listIterator(int r2) {
            r1 = this;
            s1.c r0 = new s1.c
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public final java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public java.util.List subList(int r2, int r3) {
            r1 = this;
            s1.d r0 = new s1.d
            r0.<init>(r1, r2, r3)
            return r0
    }
}
