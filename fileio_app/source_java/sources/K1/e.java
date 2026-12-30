package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1854d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f1855e;

    /* renamed from: f  reason: collision with root package name */
    public int f1856f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Object f1857g;

    public e(B1.i r2) {
            r1 = this;
            r0 = 0
            r1.f1854d = r0
            r1.<init>()
            r1.f1857g = r2
            r2 = -2
            r1.f1856f = r2
            return
    }

    public e(j.C r3) {
            r2 = this;
            r0 = 2
            r2.f1854d = r0
            r2.<init>()
            r2.f1857g = r3
            r0 = -1
            r2.f1856f = r0
            j.A r0 = new j.A
            r1 = 0
            r0.<init>(r3, r2, r1)
            K1.g r3 = F1.a.R(r0)
            r2.f1855e = r3
            return
    }

    public e(java.lang.Object r2, java.util.Map r3) {
            r1 = this;
            r0 = 1
            r1.f1854d = r0
            r1.<init>()
            r1.f1855e = r2
            r1.f1857g = r3
            return
    }

    public void a() {
            r3 = this;
            int r0 = r3.f1856f
            r1 = -2
            java.lang.Object r2 = r3.f1857g
            B1.i r2 = (B1.i) r2
            if (r0 != r1) goto L12
            java.lang.Object r0 = r2.f315b
            D1.j r0 = (D1.j) r0
            java.lang.Object r0 = r0.invoke()
            goto L1d
        L12:
            java.lang.Object r0 = r2.f316c
            java.lang.Object r1 = r3.f1855e
            D1.i.b(r1)
            java.lang.Object r0 = r0.invoke(r1)
        L1d:
            r3.f1855e = r0
            if (r0 != 0) goto L23
            r0 = 0
            goto L24
        L23:
            r0 = 1
        L24:
            r3.f1856f = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1854d
            switch(r0) {
                case 0: goto L1e;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f1855e
            K1.g r0 = (K1.g) r0
            boolean r0 = r0.hasNext()
            return r0
        Le:
            int r0 = r2.f1856f
            java.lang.Object r1 = r2.f1857g
            java.util.Map r1 = (java.util.Map) r1
            int r1 = r1.size()
            if (r0 >= r1) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            return r0
        L1e:
            int r0 = r2.f1856f
            if (r0 >= 0) goto L25
            r2.a()
        L25:
            int r0 = r2.f1856f
            r1 = 1
            if (r0 != r1) goto L2b
            goto L2c
        L2b:
            r1 = 0
        L2c:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f1854d
            switch(r0) {
                case 0: goto L4c;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f1855e
            K1.g r0 = (K1.g) r0
            java.lang.Object r0 = r0.next()
            return r0
        Le:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r4.f1855e
            int r1 = r4.f1856f
            int r1 = r1 + 1
            r4.f1856f = r1
            java.lang.Object r1 = r4.f1857g
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L2d
            M.a r1 = (M.a) r1
            java.lang.Object r1 = r1.f1943b
            r4.f1855e = r1
            return r0
        L2d:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Hash code of an element ("
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ") has changed after it was added to the persistent set."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L46:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L4c:
            int r0 = r4.f1856f
            if (r0 >= 0) goto L53
            r4.a()
        L53:
            int r0 = r4.f1856f
            if (r0 == 0) goto L62
            java.lang.Object r0 = r4.f1855e
            java.lang.String r1 = "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence"
            D1.i.c(r0, r1)
            r1 = -1
            r4.f1856f = r1
            return r0
        L62:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r3 = this;
            int r0 = r3.f1854d
            switch(r0) {
                case 0: goto L1c;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            int r0 = r3.f1856f
            r1 = -1
            if (r0 == r1) goto L13
            java.lang.Object r2 = r3.f1857g
            j.C r2 = (j.C) r2
            r2.k(r0)
            r3.f1856f = r1
        L13:
            return
        L14:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
        L1c:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
