package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g implements java.util.Iterator, v1.d, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public int f1858d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f1859e;

    /* renamed from: f  reason: collision with root package name */
    public v1.d f1860f;

    public final java.lang.RuntimeException a() {
            r3 = this;
            int r0 = r3.f1858d
            r1 = 4
            if (r0 == r1) goto L26
            r1 = 5
            if (r0 == r1) goto L1e
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected state of the iterator: "
            r1.<init>(r2)
            int r2 = r3.f1858d
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            goto L2b
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Iterator has failed."
            r0.<init>(r1)
            goto L2b
        L26:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
        L2b:
            return r0
    }

    public final void b(java.lang.Object r1, x1.h r2) {
            r0 = this;
            r0.f1859e = r1
            r1 = 3
            r0.f1858d = r1
            r0.f1860f = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
        L0:
            int r0 = r3.f1858d
            r1 = 0
            if (r0 == 0) goto L1d
            r2 = 1
            if (r0 == r2) goto L19
            r1 = 2
            if (r0 == r1) goto L18
            r1 = 3
            if (r0 == r1) goto L18
            r1 = 4
            if (r0 != r1) goto L13
            r0 = 0
            return r0
        L13:
            java.lang.RuntimeException r0 = r3.a()
            throw r0
        L18:
            return r2
        L19:
            D1.i.b(r1)
            throw r1
        L1d:
            r0 = 5
            r3.f1858d = r0
            v1.d r0 = r3.f1860f
            D1.i.b(r0)
            r3.f1860f = r1
            r1.m r1 = r1.C0871m.f7018a
            r0.r(r1)
            goto L0
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.j r0 = v1.j.f7354d
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f1858d
            if (r0 == 0) goto L21
            r1 = 1
            if (r0 == r1) goto L21
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L1b
            r1 = 3
            if (r0 != r1) goto L16
            r0 = 0
            r4.f1858d = r0
            java.lang.Object r0 = r4.f1859e
            r4.f1859e = r3
            return r0
        L16:
            java.lang.RuntimeException r0 = r4.a()
            throw r0
        L1b:
            r4.f1858d = r1
            D1.i.b(r3)
            throw r3
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r4.next()
            return r0
        L2c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r1) {
            r0 = this;
            Y.d.o0(r1)
            r1 = 4
            r0.f1858d = r1
            return
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
