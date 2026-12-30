package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends java.util.AbstractSet implements java.util.Set, E1.e {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1880d;

    /* renamed from: e  reason: collision with root package name */
    public final O.q f1881e;

    public /* synthetic */ f(int r1, O.q r2) {
            r0 = this;
            r0.f1880d = r1
            r0.<init>()
            r0.f1881e = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1880d
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        Lb:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r1 = this;
            int r0 = r1.f1880d
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            O.q r0 = r1.f1881e
            r0.clear()
            return
        Lb:
            O.q r0 = r1.f1881e
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f1880d
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            O.q r0 = r3.f1881e
            boolean r4 = r0.containsKey(r4)
            return r4
        Lc:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L12
            goto L42
        L12:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 == 0) goto L18
            r0 = r4
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 != 0) goto L1c
            goto L42
        L1c:
            java.lang.Object r0 = r4.getKey()
            O.q r2 = r3.f1881e
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L31
            java.lang.Object r4 = r4.getValue()
            boolean r1 = r0.equals(r4)
            goto L42
        L31:
            java.lang.Object r0 = r4.getValue()
            if (r0 != 0) goto L42
            java.lang.Object r4 = r4.getKey()
            boolean r4 = r2.containsKey(r4)
            if (r4 == 0) goto L42
            r1 = 1
        L42:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r6 = this;
            int r0 = r6.f1880d
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            L.h r0 = new L.h
            r1 = 8
            L.o[] r2 = new L.o[r1]
            r3 = 0
        Lc:
            if (r3 >= r1) goto L19
            L.p r4 = new L.p
            r5 = 1
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Lc
        L19:
            O.q r1 = r6.f1881e
            r0.<init>(r1, r2)
            return r0
        L1f:
            L.g r0 = new L.g
            O.q r1 = r6.f1881e
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f1880d
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            O.q r0 = r2.f1881e
            boolean r1 = r0.containsKey(r3)
            if (r1 == 0) goto L12
            r0.remove(r3)
            r3 = 1
            goto L13
        L12:
            r3 = 0
        L13:
            return r3
        L14:
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L1a
            goto L32
        L1a:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L20
            r0 = r3
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 != 0) goto L24
            goto L32
        L24:
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            O.q r1 = r2.f1881e
            boolean r1 = r1.remove(r0, r3)
        L32:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r1 = this;
            int r0 = r1.f1880d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            O.q r0 = r1.f1881e
            r0.getClass()
            int r0 = r0.f2267h
            goto L14
        Ld:
            O.q r0 = r1.f1881e
            r0.getClass()
            int r0 = r0.f2267h
        L14:
            return r0
    }
}
