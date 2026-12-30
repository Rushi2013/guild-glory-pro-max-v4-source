package j;
/* renamed from: j.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0376c implements java.util.Set {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j.C0379f f4257d;

    public C0376c(j.C0379f r1) {
            r0 = this;
            r0.<init>()
            r0.f4257d = r1
            return
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(java.util.Collection r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
            r1 = this;
            j.f r0 = r1.f4257d
            r0.clear()
            return
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            j.f r0 = r1.f4257d
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            j.f r0 = r1.f4257d
            boolean r2 = r0.i(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            j.f r0 = r5.f4257d
            r1 = 1
            if (r5 != r6) goto L6
            goto L1d
        L6:
            boolean r2 = r6 instanceof java.util.Set
            r3 = 0
            if (r2 == 0) goto L1c
            java.util.Set r6 = (java.util.Set) r6
            int r2 = r0.f4247f     // Catch: java.lang.Throwable -> L1c
            int r4 = r6.size()     // Catch: java.lang.Throwable -> L1c
            if (r2 != r4) goto L1c
            boolean r6 = r0.i(r6)     // Catch: java.lang.Throwable -> L1c
            if (r6 == 0) goto L1c
            goto L1d
        L1c:
            r1 = r3
        L1d:
            return r1
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
            r5 = this;
            j.f r0 = r5.f4257d
            int r1 = r0.f4247f
            int r1 = r1 + (-1)
            r2 = 0
            r3 = r2
        L8:
            if (r1 < 0) goto L1a
            java.lang.Object r4 = r0.e(r1)
            if (r4 != 0) goto L12
            r4 = r2
            goto L16
        L12:
            int r4 = r4.hashCode()
        L16:
            int r3 = r3 + r4
            int r1 = r1 + (-1)
            goto L8
        L1a:
            return r3
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            j.f r0 = r1.f4257d
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r3 = this;
            j.b r0 = new j.b
            j.f r1 = r3.f4257d
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            j.f r0 = r1.f4257d
            int r2 = r0.c(r2)
            if (r2 < 0) goto Ld
            r0.f(r2)
            r2 = 1
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection r2) {
            r1 = this;
            j.f r0 = r1.f4257d
            boolean r2 = r0.j(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection r5) {
            r4 = this;
            j.f r0 = r4.f4257d
            int r1 = r0.f4247f
            int r2 = r1 + (-1)
        L6:
            if (r2 < 0) goto L18
            java.lang.Object r3 = r0.e(r2)
            boolean r3 = r5.contains(r3)
            if (r3 != 0) goto L15
            r0.f(r2)
        L15:
            int r2 = r2 + (-1)
            goto L6
        L18:
            int r5 = r0.f4247f
            if (r1 == r5) goto L1e
            r5 = 1
            goto L1f
        L1e:
            r5 = 0
        L1f:
            return r5
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
            r1 = this;
            j.f r0 = r1.f4257d
            int r0 = r0.f4247f
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final java.lang.Object[] toArray() {
            r5 = this;
            j.f r0 = r5.f4257d
            int r1 = r0.f4247f
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
        L7:
            if (r3 >= r1) goto L12
            java.lang.Object r4 = r0.e(r3)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L7
        L12:
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r5) {
            r4 = this;
            j.f r0 = r4.f4257d
            int r1 = r0.f4247f
            int r2 = r5.length
            if (r2 >= r1) goto L15
            java.lang.Class r5 = r5.getClass()
            java.lang.Class r5 = r5.getComponentType()
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r1)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
        L15:
            r2 = 0
        L16:
            if (r2 >= r1) goto L21
            java.lang.Object r3 = r0.e(r2)
            r5[r2] = r3
            int r2 = r2 + 1
            goto L16
        L21:
            int r0 = r5.length
            if (r0 <= r1) goto L27
            r0 = 0
            r5[r1] = r0
        L27:
            return r5
    }
}
