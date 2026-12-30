package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i extends K.a {

    /* renamed from: f  reason: collision with root package name */
    public final K.g f1807f;

    /* renamed from: g  reason: collision with root package name */
    public int f1808g;

    /* renamed from: h  reason: collision with root package name */
    public K.k f1809h;

    /* renamed from: i  reason: collision with root package name */
    public int f1810i;

    public i(K.g r2, int r3) {
            r1 = this;
            int r0 = r2.a()
            r1.<init>(r3, r0)
            r1.f1807f = r2
            int r2 = r2.e()
            r1.f1808g = r2
            r2 = -1
            r1.f1810i = r2
            r1.b()
            return
    }

    public final void a() {
            r2 = this;
            int r0 = r2.f1808g
            K.g r1 = r2.f1807f
            int r1 = r1.e()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // K.a, java.util.ListIterator
    public final void add(java.lang.Object r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f1786d
            K.g r1 = r2.f1807f
            r1.add(r0, r3)
            int r3 = r2.f1786d
            int r3 = r3 + 1
            r2.f1786d = r3
            int r3 = r1.a()
            r2.f1787e = r3
            int r3 = r1.e()
            r2.f1808g = r3
            r3 = -1
            r2.f1810i = r3
            r2.b()
            return
    }

    public final void b() {
            r7 = this;
            K.g r0 = r7.f1807f
            java.lang.Object[] r1 = r0.f1802i
            if (r1 != 0) goto La
            r0 = 0
            r7.f1809h = r0
            return
        La:
            int r2 = r0.f1804k
            r3 = 1
            int r2 = r2 - r3
            r2 = r2 & (-32)
            int r4 = r7.f1786d
            if (r4 <= r2) goto L15
            r4 = r2
        L15:
            int r0 = r0.f1800g
            int r0 = r0 / 5
            int r0 = r0 + r3
            K.k r5 = r7.f1809h
            if (r5 != 0) goto L26
            K.k r3 = new K.k
            r3.<init>(r1, r4, r2, r0)
            r7.f1809h = r3
            goto L43
        L26:
            r5.f1786d = r4
            r5.f1787e = r2
            r5.f1813f = r0
            java.lang.Object[] r6 = r5.f1814g
            int r6 = r6.length
            if (r6 >= r0) goto L35
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r5.f1814g = r0
        L35:
            java.lang.Object[] r0 = r5.f1814g
            r6 = 0
            r0[r6] = r1
            if (r4 != r2) goto L3d
            r6 = r3
        L3d:
            r5.f1815h = r6
            int r4 = r4 - r6
            r5.b(r4, r3)
        L43:
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            r4.a()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3b
            int r0 = r4.f1786d
            r4.f1810i = r0
            K.k r1 = r4.f1809h
            K.g r2 = r4.f1807f
            if (r1 != 0) goto L1c
            java.lang.Object[] r1 = r2.f1803j
            int r2 = r0 + 1
            r4.f1786d = r2
            r0 = r1[r0]
            return r0
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            int r0 = r4.f1786d
            int r0 = r0 + 1
            r4.f1786d = r0
            java.lang.Object r0 = r1.next()
            return r0
        L2d:
            java.lang.Object[] r0 = r2.f1803j
            int r2 = r4.f1786d
            int r3 = r2 + 1
            r4.f1786d = r3
            int r1 = r1.f1787e
            int r2 = r2 - r1
            r0 = r0[r2]
            return r0
        L3b:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r4 = this;
            r4.a()
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L35
            int r0 = r4.f1786d
            int r1 = r0 + (-1)
            r4.f1810i = r1
            K.k r1 = r4.f1809h
            K.g r2 = r4.f1807f
            if (r1 != 0) goto L1e
            java.lang.Object[] r1 = r2.f1803j
            int r0 = r0 + (-1)
            r4.f1786d = r0
            r0 = r1[r0]
            return r0
        L1e:
            int r3 = r1.f1787e
            if (r0 <= r3) goto L2c
            java.lang.Object[] r1 = r2.f1803j
            int r0 = r0 + (-1)
            r4.f1786d = r0
            int r0 = r0 - r3
            r0 = r1[r0]
            return r0
        L2c:
            int r0 = r0 + (-1)
            r4.f1786d = r0
            java.lang.Object r0 = r1.previous()
            return r0
        L35:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // K.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r4 = this;
            r4.a()
            int r0 = r4.f1810i
            r1 = -1
            if (r0 == r1) goto L27
            K.g r2 = r4.f1807f
            r2.b(r0)
            int r0 = r4.f1810i
            int r3 = r4.f1786d
            if (r0 >= r3) goto L15
            r4.f1786d = r0
        L15:
            int r0 = r2.a()
            r4.f1787e = r0
            int r0 = r2.e()
            r4.f1808g = r0
            r4.f1810i = r1
            r4.b()
            return
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // K.a, java.util.ListIterator
    public final void set(java.lang.Object r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f1810i
            r1 = -1
            if (r0 == r1) goto L17
            K.g r1 = r2.f1807f
            r1.set(r0, r3)
            int r3 = r1.e()
            r2.f1808g = r3
            r2.b()
            return
        L17:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
    }
}
