package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q extends java.util.AbstractMap implements java.util.Map, E1.d {

    /* renamed from: d  reason: collision with root package name */
    public N.b f2263d;

    /* renamed from: e  reason: collision with root package name */
    public L.n f2264e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f2265f;

    /* renamed from: g  reason: collision with root package name */
    public int f2266g;

    /* renamed from: h  reason: collision with root package name */
    public int f2267h;

    /* renamed from: i  reason: collision with root package name */
    public O.r f2268i;

    public q(O.r r2) {
            r1 = this;
            r1.<init>()
            N.b r0 = new N.b
            r0.<init>()
            r1.f2263d = r0
            L.n r0 = r2.f1871d
            r1.f2264e = r0
            int r0 = r2.f1872e
            r1.f2267h = r0
            r1.f2268i = r2
            return
    }

    public final O.r a() {
            r3 = this;
            L.n r0 = r3.f2264e
            O.r r1 = r3.f2268i
            L.n r2 = r1.f1871d
            if (r0 != r2) goto L9
            goto L19
        L9:
            N.b r0 = new N.b
            r0.<init>()
            r3.f2263d = r0
            O.r r1 = new O.r
            L.n r0 = r3.f2264e
            int r2 = r3.f2267h
            r1.<init>(r0, r2)
        L19:
            r3.f2268i = r1
            return r1
    }

    public final boolean b(java.lang.Object r4) {
            r3 = this;
            L.n r0 = r3.f2264e
            r1 = 0
            if (r4 == 0) goto La
            int r2 = r4.hashCode()
            goto Lb
        La:
            r2 = r1
        Lb:
            boolean r4 = r0.d(r2, r1, r4)
            return r4
    }

    public final java.lang.Object c(java.lang.Object r4) {
            r3 = this;
            L.n r0 = r3.f2264e
            r1 = 0
            if (r4 == 0) goto La
            int r2 = r4.hashCode()
            goto Lb
        La:
            r2 = r1
        Lb:
            java.lang.Object r4 = r0.g(r2, r1, r4)
            return r4
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
            r1 = this;
            L.n r0 = L.n.f1891e
            r1.f2264e = r0
            r0 = 0
            r1.e(r0)
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.p0 r2 = (G.AbstractC0114p0) r2
            boolean r2 = r1.b(r2)
            return r2
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.V0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.V0 r2 = (G.V0) r2
            boolean r2 = super.containsValue(r2)
            return r2
    }

    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            r3.f2265f = r0
            L.n r0 = r3.f2264e
            r1 = 0
            if (r4 == 0) goto Ld
            int r2 = r4.hashCode()
            goto Le
        Ld:
            r2 = r1
        Le:
            L.n r4 = r0.n(r2, r4, r1, r3)
            if (r4 != 0) goto L16
            L.n r4 = L.n.f1891e
        L16:
            r3.f2264e = r4
            java.lang.Object r4 = r3.f2265f
            return r4
    }

    public final void e(int r1) {
            r0 = this;
            r0.f2267h = r1
            int r1 = r0.f2266g
            int r1 = r1 + 1
            r0.f2266g = r1
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
            r2 = this;
            L.f r0 = new L.f
            r1 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.p0 r2 = (G.AbstractC0114p0) r2
            java.lang.Object r2 = r1.c(r2)
            G.V0 r2 = (G.V0) r2
            return r2
    }

    @Override // java.util.Map
    public final /* bridge */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L5
            return r3
        L5:
            G.p0 r2 = (G.AbstractC0114p0) r2
            G.V0 r3 = (G.V0) r3
            java.lang.Object r2 = super.getOrDefault(r2, r3)
            G.V0 r2 = (G.V0) r2
            return r2
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set keySet() {
            r2 = this;
            L.f r0 = new L.f
            r1 = 1
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            r0 = 0
            r7.f2265f = r0
            L.n r1 = r7.f2264e
            if (r8 == 0) goto Ld
            int r0 = r8.hashCode()
        Lb:
            r2 = r0
            goto Lf
        Ld:
            r0 = 0
            goto Lb
        Lf:
            r5 = 0
            r3 = r8
            r4 = r9
            r6 = r7
            L.n r8 = r1.l(r2, r3, r4, r5, r6)
            r7.f2264e = r8
            java.lang.Object r8 = r7.f2265f
            return r8
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map r7) {
            r6 = this;
            boolean r0 = r7 instanceof L.c
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r7
            L.c r0 = (L.c) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 != 0) goto L1c
            boolean r0 = r7 instanceof O.q
            if (r0 == 0) goto L14
            r0 = r7
            O.q r0 = (O.q) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L1d
            O.r r1 = r0.a()
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L44
            N.a r7 = new N.a
            r7.<init>()
            r0 = 0
            r7.f2049a = r0
            int r2 = r6.f2267h
            L.n r3 = r6.f2264e
            L.n r4 = r1.f1871d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"
            D1.i.c(r4, r5)
            L.n r0 = r3.m(r4, r0, r7, r6)
            r6.f2264e = r0
            int r0 = r1.f1872e
            int r0 = r0 + r2
            int r7 = r7.f2049a
            int r0 = r0 - r7
            if (r2 == r0) goto L47
            r6.e(r0)
            goto L47
        L44:
            super.putAll(r7)
        L47:
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ java.lang.Object remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.p0 r2 = (G.AbstractC0114p0) r2
            java.lang.Object r2 = r1.d(r2)
            G.V0 r2 = (G.V0) r2
            return r2
    }

    @Override // java.util.Map
    public final boolean remove(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f2267h
            L.n r1 = r8.f2264e
            r7 = 0
            if (r9 == 0) goto Lc
            int r2 = r9.hashCode()
            goto Ld
        Lc:
            r2 = r7
        Ld:
            r5 = 0
            r3 = r9
            r4 = r10
            r6 = r8
            L.n r9 = r1.o(r2, r3, r4, r5, r6)
            if (r9 != 0) goto L19
            L.n r9 = L.n.f1891e
        L19:
            r8.f2264e = r9
            int r9 = r8.f2267h
            if (r0 == r9) goto L20
            r7 = 1
        L20:
            return r7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
            r1 = this;
            int r0 = r1.f2267h
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection values() {
            r1 = this;
            L.i r0 = new L.i
            r0.<init>(r1)
            return r0
    }
}
