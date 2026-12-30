package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w implements java.util.ListIterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2685d;

    /* renamed from: e  reason: collision with root package name */
    public int f2686e;

    /* renamed from: f  reason: collision with root package name */
    public int f2687f;

    /* renamed from: g  reason: collision with root package name */
    public int f2688g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.Object f2689h;

    public w(Q.s r2, int r3) {
            r1 = this;
            r0 = 0
            r1.f2685d = r0
            r1.<init>()
            r1.f2689h = r2
            int r3 = r3 + (-1)
            r1.f2686e = r3
            r3 = -1
            r1.f2687f = r3
            int r2 = r2.e()
            r1.f2688g = r2
            return
    }

    public w(q0.r r2, int r3, int r4) {
            r1 = this;
            r0 = 1
            r1.f2685d = r0
            r4 = r4 & 1
            r0 = 0
            if (r4 == 0) goto L9
            r3 = r0
        L9:
            int r4 = r2.f6341g
            r1.<init>(r2, r3, r0, r4)
            return
    }

    public w(q0.r r2, int r3, int r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f2685d = r0
            r1.<init>()
            r1.f2689h = r2
            r1.f2686e = r3
            r1.f2687f = r4
            r1.f2688g = r5
            return
    }

    public w(t1.C0915a r2, int r3) {
            r1 = this;
            r0 = 2
            r1.f2685d = r0
            java.lang.String r0 = "list"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f2689h = r2
            r1.f2686e = r3
            r3 = -1
            r1.f2687f = r3
            int r2 = t1.C0915a.c(r2)
            r1.f2688g = r2
            return
    }

    public w(t1.C0916b r2, int r3) {
            r1 = this;
            r0 = 3
            r1.f2685d = r0
            java.lang.String r0 = "list"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f2689h = r2
            r1.f2686e = r3
            r3 = -1
            r1.f2687f = r3
            int r2 = t1.C0916b.c(r2)
            r1.f2688g = r2
            return
    }

    public void a() {
            r2 = this;
            java.lang.Object r0 = r2.f2689h
            t1.a r0 = (t1.C0915a) r0
            t1.b r0 = r0.f7301h
            int r0 = t1.C0916b.c(r0)
            int r1 = r2.f2688g
            if (r0 != r1) goto Lf
            return
        Lf:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public final void add(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f2685d
            switch(r0) {
                case 0: goto L41;
                case 1: goto L39;
                case 2: goto L1f;
                default: goto L5;
            }
        L5:
            r2.b()
            int r0 = r2.f2686e
            int r1 = r0 + 1
            r2.f2686e = r1
            java.lang.Object r1 = r2.f2689h
            t1.b r1 = (t1.C0916b) r1
            r1.add(r0, r3)
            r3 = -1
            r2.f2687f = r3
            int r3 = t1.C0916b.c(r1)
            r2.f2688g = r3
            return
        L1f:
            r2.a()
            int r0 = r2.f2686e
            int r1 = r0 + 1
            r2.f2686e = r1
            java.lang.Object r1 = r2.f2689h
            t1.a r1 = (t1.C0915a) r1
            r1.add(r0, r3)
            r3 = -1
            r2.f2687f = r3
            int r3 = t1.C0915a.c(r1)
            r2.f2688g = r3
            return
        L39:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r3.<init>(r0)
            throw r3
        L41:
            r2.c()
            int r0 = r2.f2686e
            int r0 = r0 + 1
            java.lang.Object r1 = r2.f2689h
            Q.s r1 = (Q.s) r1
            r1.add(r0, r3)
            r3 = -1
            r2.f2687f = r3
            int r3 = r2.f2686e
            int r3 = r3 + 1
            r2.f2686e = r3
            int r3 = r1.e()
            r2.f2688g = r3
            return
    }

    public void b() {
            r2 = this;
            java.lang.Object r0 = r2.f2689h
            t1.b r0 = (t1.C0916b) r0
            int r0 = t1.C0916b.c(r0)
            int r1 = r2.f2688g
            if (r0 != r1) goto Ld
            return
        Ld:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    public void c() {
            r2 = this;
            java.lang.Object r0 = r2.f2689h
            Q.s r0 = (Q.s) r0
            int r0 = r0.e()
            int r1 = r2.f2688g
            if (r0 != r1) goto Ld
            return
        Ld:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            int r0 = r3.f2685d
            switch(r0) {
                case 0: goto L2b;
                case 1: goto L21;
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            t1.b r1 = (t1.C0916b) r1
            int r1 = r1.f7304e
            if (r0 >= r1) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            return r0
        L13:
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            t1.a r1 = (t1.C0915a) r1
            int r1 = r1.f7299f
            if (r0 >= r1) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            return r0
        L21:
            int r0 = r3.f2686e
            int r1 = r3.f2688g
            if (r0 >= r1) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            return r0
        L2b:
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            Q.s r1 = (Q.s) r1
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            if (r0 >= r1) goto L3a
            goto L3b
        L3a:
            r2 = 0
        L3b:
            return r2
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r2 = this;
            int r0 = r2.f2685d
            switch(r0) {
                case 0: goto L1f;
                case 1: goto L15;
                case 2: goto Ld;
                default: goto L5;
            }
        L5:
            int r0 = r2.f2686e
            if (r0 <= 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
        Ld:
            int r0 = r2.f2686e
            if (r0 <= 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        L15:
            int r0 = r2.f2686e
            int r1 = r2.f2687f
            if (r0 <= r1) goto L1d
            r0 = 1
            goto L1e
        L1d:
            r0 = 0
        L1e:
            return r0
        L1f:
            int r0 = r2.f2686e
            if (r0 < 0) goto L25
            r0 = 1
            goto L26
        L25:
            r0 = 0
        L26:
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            int r0 = r3.f2685d
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L44;
                case 2: goto L23;
                default: goto L5;
            }
        L5:
            r3.b()
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            t1.b r1 = (t1.C0916b) r1
            int r2 = r1.f7304e
            if (r0 >= r2) goto L1d
            int r2 = r0 + 1
            r3.f2686e = r2
            r3.f2687f = r0
            java.lang.Object[] r1 = r1.f7303d
            r0 = r1[r0]
            return r0
        L1d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L23:
            r3.a()
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            t1.a r1 = (t1.C0915a) r1
            int r2 = r1.f7299f
            if (r0 >= r2) goto L3e
            int r2 = r0 + 1
            r3.f2686e = r2
            r3.f2687f = r0
            java.lang.Object[] r2 = r1.f7297d
            int r1 = r1.f7298e
            int r1 = r1 + r0
            r0 = r2[r1]
            return r0
        L3e:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L44:
            java.lang.Object r0 = r3.f2689h
            q0.r r0 = (q0.r) r0
            java.lang.Object[] r0 = r0.f6338d
            int r1 = r3.f2686e
            int r2 = r1 + 1
            r3.f2686e = r2
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            D1.i.c(r0, r1)
            S.p r0 = (S.p) r0
            return r0
        L5a:
            r3.c()
            int r0 = r3.f2686e
            int r0 = r0 + 1
            r3.f2687f = r0
            java.lang.Object r1 = r3.f2689h
            Q.s r1 = (Q.s) r1
            int r2 = r1.size()
            Q.t.a(r0, r2)
            java.lang.Object r1 = r1.get(r0)
            r3.f2686e = r0
            return r1
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r2 = this;
            int r0 = r2.f2685d
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lb;
                case 2: goto L8;
                default: goto L5;
            }
        L5:
            int r0 = r2.f2686e
            return r0
        L8:
            int r0 = r2.f2686e
            return r0
        Lb:
            int r0 = r2.f2686e
            int r1 = r2.f2687f
            int r0 = r0 - r1
            return r0
        L11:
            int r0 = r2.f2686e
            int r0 = r0 + 1
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r3 = this;
            int r0 = r3.f2685d
            switch(r0) {
                case 0: goto L56;
                case 1: goto L40;
                case 2: goto L21;
                default: goto L5;
            }
        L5:
            r3.b()
            int r0 = r3.f2686e
            if (r0 <= 0) goto L1b
            int r0 = r0 + (-1)
            r3.f2686e = r0
            r3.f2687f = r0
            java.lang.Object r1 = r3.f2689h
            t1.b r1 = (t1.C0916b) r1
            java.lang.Object[] r1 = r1.f7303d
            r0 = r1[r0]
            return r0
        L1b:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L21:
            r3.a()
            int r0 = r3.f2686e
            if (r0 <= 0) goto L3a
            int r0 = r0 + (-1)
            r3.f2686e = r0
            r3.f2687f = r0
            java.lang.Object r1 = r3.f2689h
            t1.a r1 = (t1.C0915a) r1
            java.lang.Object[] r2 = r1.f7297d
            int r1 = r1.f7298e
            int r1 = r1 + r0
            r0 = r2[r1]
            return r0
        L3a:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L40:
            java.lang.Object r0 = r3.f2689h
            q0.r r0 = (q0.r) r0
            java.lang.Object[] r0 = r0.f6338d
            int r1 = r3.f2686e
            int r1 = r1 + (-1)
            r3.f2686e = r1
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            D1.i.c(r0, r1)
            S.p r0 = (S.p) r0
            return r0
        L56:
            r3.c()
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            Q.s r1 = (Q.s) r1
            int r2 = r1.size()
            Q.t.a(r0, r2)
            int r0 = r3.f2686e
            r3.f2687f = r0
            java.lang.Object r0 = r1.get(r0)
            int r1 = r3.f2686e
            int r1 = r1 + (-1)
            r3.f2686e = r1
            return r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r2 = this;
            int r0 = r2.f2685d
            switch(r0) {
                case 0: goto L17;
                case 1: goto Lf;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            int r0 = r2.f2686e
            int r0 = r0 + (-1)
            return r0
        La:
            int r0 = r2.f2686e
            int r0 = r0 + (-1)
            return r0
        Lf:
            int r0 = r2.f2686e
            int r1 = r2.f2687f
            int r0 = r0 - r1
            int r0 = r0 + (-1)
            return r0
        L17:
            int r0 = r2.f2686e
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r3 = this;
            int r0 = r3.f2685d
            switch(r0) {
                case 0: goto L55;
                case 1: goto L4d;
                case 2: goto L29;
                default: goto L5;
            }
        L5:
            r3.b()
            int r0 = r3.f2687f
            r1 = -1
            if (r0 == r1) goto L21
            java.lang.Object r2 = r3.f2689h
            t1.b r2 = (t1.C0916b) r2
            r2.b(r0)
            int r0 = r3.f2687f
            r3.f2686e = r0
            r3.f2687f = r1
            int r0 = t1.C0916b.c(r2)
            r3.f2688g = r0
            return
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Call next() or previous() before removing element from the iterator."
            r0.<init>(r1)
            throw r0
        L29:
            r3.a()
            int r0 = r3.f2687f
            r1 = -1
            if (r0 == r1) goto L45
            java.lang.Object r2 = r3.f2689h
            t1.a r2 = (t1.C0915a) r2
            r2.b(r0)
            int r0 = r3.f2687f
            r3.f2686e = r0
            r3.f2687f = r1
            int r0 = t1.C0915a.c(r2)
            r3.f2688g = r0
            return
        L45:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Call next() or previous() before removing element from the iterator."
            r0.<init>(r1)
            throw r0
        L4d:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
        L55:
            r3.c()
            int r0 = r3.f2686e
            java.lang.Object r1 = r3.f2689h
            Q.s r1 = (Q.s) r1
            r1.remove(r0)
            int r0 = r3.f2686e
            r2 = -1
            int r0 = r0 + r2
            r3.f2686e = r0
            r3.f2687f = r2
            int r0 = r1.e()
            r3.f2688g = r0
            return
    }

    @Override // java.util.ListIterator
    public final void set(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f2685d
            switch(r0) {
                case 0: goto L3d;
                case 1: goto L35;
                case 2: goto L1d;
                default: goto L5;
            }
        L5:
            r2.b()
            int r0 = r2.f2687f
            r1 = -1
            if (r0 == r1) goto L15
            java.lang.Object r1 = r2.f2689h
            t1.b r1 = (t1.C0916b) r1
            r1.set(r0, r3)
            return
        L15:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Call next() or previous() before replacing element from the iterator."
            r3.<init>(r0)
            throw r3
        L1d:
            r2.a()
            int r0 = r2.f2687f
            r1 = -1
            if (r0 == r1) goto L2d
            java.lang.Object r1 = r2.f2689h
            t1.a r1 = (t1.C0915a) r1
            r1.set(r0, r3)
            return
        L2d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Call next() or previous() before replacing element from the iterator."
            r3.<init>(r0)
            throw r3
        L35:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r3.<init>(r0)
            throw r3
        L3d:
            r2.c()
            int r0 = r2.f2687f
            if (r0 < 0) goto L52
            java.lang.Object r1 = r2.f2689h
            Q.s r1 = (Q.s) r1
            r1.set(r0, r3)
            int r3 = r1.e()
            r2.f2688g = r3
            return
        L52:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()"
            r3.<init>(r0)
            throw r3
    }
}
