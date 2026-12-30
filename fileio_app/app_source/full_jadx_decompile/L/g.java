package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1882d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.Iterator f1883e;

    public g(O.q r5) {
            r4 = this;
            r0 = 0
            r4.f1882d = r0
            r4.<init>()
            r0 = 8
            L.o[] r1 = new L.o[r0]
            r2 = 0
        Lb:
            if (r2 >= r0) goto L17
            L.q r3 = new L.q
            r3.<init>(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto Lb
        L17:
            L.e r0 = new L.e
            r0.<init>(r5, r1)
            r4.f1883e = r0
            return
    }

    public g(f0.C0345x r2) {
            r1 = this;
            r0 = 1
            r1.f1882d = r0
            r1.<init>()
            java.util.List r2 = r2.f4163m
            java.util.Iterator r2 = r2.iterator()
            r1.f1883e = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f1882d
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            java.util.Iterator r0 = r1.f1883e
            boolean r0 = r0.hasNext()
            return r0
        Lc:
            java.util.Iterator r0 = r1.f1883e
            L.e r0 = (L.e) r0
            boolean r0 = r0.f1875f
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r1 = this;
            int r0 = r1.f1882d
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.util.Iterator r0 = r1.f1883e
            java.lang.Object r0 = r0.next()
            f0.z r0 = (f0.AbstractC0347z) r0
            return r0
        Le:
            java.util.Iterator r0 = r1.f1883e
            L.e r0 = (L.e) r0
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            int r0 = r2.f1882d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
        Ld:
            java.util.Iterator r0 = r2.f1883e
            L.e r0 = (L.e) r0
            r0.remove()
            return
    }
}
