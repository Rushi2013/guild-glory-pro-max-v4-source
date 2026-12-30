package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class d implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final L.o[] f1873d;

    /* renamed from: e  reason: collision with root package name */
    public int f1874e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1875f;

    public d(L.n r3, L.o[] r4) {
            r2 = this;
            r2.<init>()
            r2.f1873d = r4
            r0 = 1
            r2.f1875f = r0
            r0 = 0
            r4 = r4[r0]
            java.lang.Object[] r1 = r3.f1895d
            int r3 = r3.f1892a
            int r3 = java.lang.Integer.bitCount(r3)
            int r3 = r3 * 2
            r4.a(r1, r3, r0)
            r2.f1874e = r0
            r2.a()
            return
    }

    public final void a() {
            r9 = this;
            int r0 = r9.f1874e
            L.o[] r1 = r9.f1873d
            r2 = r1[r0]
            int r3 = r2.f1898f
            int r2 = r2.f1897e
            if (r3 >= r2) goto Ld
            return
        Ld:
            r2 = -1
            r3 = 0
            if (r2 >= r0) goto L49
            int r4 = r9.b(r0)
            if (r4 != r2) goto L29
            r5 = r1[r0]
            int r6 = r5.f1898f
            java.lang.Object[] r7 = r5.f1896d
            int r8 = r7.length
            if (r6 >= r8) goto L29
            int r4 = r7.length
            int r6 = r6 + 1
            r5.f1898f = r6
            int r4 = r9.b(r0)
        L29:
            if (r4 == r2) goto L2e
            r9.f1874e = r4
            return
        L2e:
            if (r0 <= 0) goto L3d
            int r2 = r0 + (-1)
            r2 = r1[r2]
            int r4 = r2.f1898f
            java.lang.Object[] r5 = r2.f1896d
            int r5 = r5.length
            int r4 = r4 + 1
            r2.f1898f = r4
        L3d:
            r2 = r1[r0]
            L.n r4 = L.n.f1891e
            java.lang.Object[] r4 = r4.f1895d
            r2.a(r4, r3, r3)
            int r0 = r0 + (-1)
            goto Ld
        L49:
            r9.f1875f = r3
            return
    }

    public final int b(int r5) {
            r4 = this;
            L.o[] r0 = r4.f1873d
            r1 = r0[r5]
            int r2 = r1.f1898f
            int r3 = r1.f1897e
            if (r2 >= r3) goto Lb
            return r5
        Lb:
            java.lang.Object[] r1 = r1.f1896d
            int r3 = r1.length
            if (r2 >= r3) goto L41
            int r3 = r1.length
            r1 = r1[r2]
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>"
            D1.i.c(r1, r2)
            L.n r1 = (L.n) r1
            r2 = 6
            r3 = 0
            if (r5 != r2) goto L29
            int r2 = r5 + 1
            r0 = r0[r2]
            java.lang.Object[] r1 = r1.f1895d
            int r2 = r1.length
            r0.a(r1, r2, r3)
            goto L3a
        L29:
            int r2 = r5 + 1
            r0 = r0[r2]
            java.lang.Object[] r2 = r1.f1895d
            int r1 = r1.f1892a
            int r1 = java.lang.Integer.bitCount(r1)
            int r1 = r1 * 2
            r0.a(r2, r1, r3)
        L3a:
            int r5 = r5 + 1
            int r5 = r4.b(r5)
            return r5
        L41:
            r5 = -1
            return r5
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            boolean r0 = r1.f1875f
            return r0
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
            r2 = this;
            boolean r0 = r2.f1875f
            if (r0 == 0) goto L12
            L.o[] r0 = r2.f1873d
            int r1 = r2.f1874e
            r0 = r0[r1]
            java.lang.Object r0 = r0.next()
            r2.a()
            return r0
        L12:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
