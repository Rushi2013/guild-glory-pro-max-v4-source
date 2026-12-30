package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i extends java.util.AbstractCollection implements java.util.Collection, E1.b {

    /* renamed from: d  reason: collision with root package name */
    public final O.q f1884d;

    public i(O.q r1) {
            r0 = this;
            r0.<init>()
            r0.f1884d = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r1 = this;
            O.q r0 = r1.f1884d
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            O.q r0 = r1.f1884d
            boolean r2 = r0.containsValue(r2)
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r6 = this;
            L.h r0 = new L.h
            r1 = 8
            L.o[] r2 = new L.o[r1]
            r3 = 0
        L7:
            if (r3 >= r1) goto L14
            L.p r4 = new L.p
            r5 = 2
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L7
        L14:
            O.q r1 = r6.f1884d
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
            r1 = this;
            O.q r0 = r1.f1884d
            r0.getClass()
            int r0 = r0.f2267h
            return r0
    }
}
