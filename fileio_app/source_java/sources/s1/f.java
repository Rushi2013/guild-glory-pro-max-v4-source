package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class f implements java.util.Map, E1.a {
    @Override // java.util.Map
    public final void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object r4) {
            r3 = this;
            java.util.Set r0 = r3.entrySet()
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto Lc
            goto L27
        Lc:
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L27
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            boolean r1 = D1.i.a(r1, r4)
            if (r1 == 0) goto L10
            r2 = 1
        L27:
            return r2
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r3 = this;
            r0 = r3
            L.c r0 = (L.c) r0
            L.j r1 = new L.j
            r2 = 0
            r1.<init>(r0, r2)
            return r1
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof java.util.Map
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = r5
            L.c r1 = (L.c) r1
            java.util.Map r6 = (java.util.Map) r6
            int r3 = r6.size()
            int r1 = r1.f1872e
            if (r1 == r3) goto L18
            return r2
        L18:
            java.util.Set r6 = r6.entrySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r1 = r6 instanceof java.util.Collection
            if (r1 == 0) goto L2c
            r1 = r6
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2c
            goto L5b
        L2c:
            java.util.Iterator r6 = r6.iterator()
        L30:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 != 0) goto L3f
            goto L5a
        L3f:
            java.lang.Object r3 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.Object r4 = r5.get(r3)
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L52
            goto L5a
        L52:
            if (r4 != 0) goto L30
            boolean r1 = r5.containsKey(r3)
            if (r1 != 0) goto L30
        L5a:
            r0 = r2
        L5b:
            return r0
    }

    @Override // java.util.Map
    public final int hashCode() {
            r1 = this;
            java.util.Set r0 = r1.entrySet()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r1 = this;
            r0 = r1
            L.c r0 = (L.c) r0
            int r0 = r0.f1872e
            if (r0 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
            r3 = this;
            r0 = r3
            L.c r0 = (L.c) r0
            L.j r1 = new L.j
            r2 = 1
            r1.<init>(r0, r2)
            return r1
    }

    @Override // java.util.Map
    public final java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Map
    public final java.lang.Object remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.Map
    public final int size() {
            r1 = this;
            r0 = r1
            L.c r0 = (L.c) r0
            int r0 = r0.f1872e
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.Set r0 = r6.entrySet()
            r0.x0 r4 = new r0.x0
            r1 = 4
            r4.<init>(r1, r6)
            java.lang.String r2 = "{"
            java.lang.String r3 = "}"
            java.lang.String r1 = ", "
            r5 = 24
            java.lang.String r0 = s1.l.U(r0, r1, r2, r3, r4, r5)
            return r0
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
            r2 = this;
            r0 = r2
            L.c r0 = (L.c) r0
            L.l r1 = new L.l
            r1.<init>(r0)
            return r1
    }
}
