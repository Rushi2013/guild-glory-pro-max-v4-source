package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class L implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1379d;

    /* renamed from: e  reason: collision with root package name */
    public final G.F0 f1380e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1381f;

    /* renamed from: g  reason: collision with root package name */
    public int f1382g;

    /* renamed from: h  reason: collision with root package name */
    public int f1383h;

    public L(G.F0 r2, int r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f1379d = r0
            r1.<init>()
            r1.f1380e = r2
            r1.f1381f = r4
            r1.f1382g = r3
            int r3 = r2.f1339j
            r1.f1383h = r3
            boolean r2 = r2.f1338i
            if (r2 != 0) goto L15
            return
        L15:
            java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
            r2.<init>()
            throw r2
    }

    public L(G.F0 r1, int r2, G.M r3, G.C0089d r4) {
            r0 = this;
            r3 = 1
            r0.f1379d = r3
            r0.<init>()
            r0.f1380e = r1
            r0.f1381f = r2
            int r1 = r1.f1339j
            r0.f1382g = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1379d
            switch(r0) {
                case 0: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            throw r0
        L7:
            int r0 = r2.f1382g
            int r1 = r2.f1381f
            if (r0 >= r1) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f1379d
            switch(r0) {
                case 0: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            throw r0
        L7:
            G.F0 r0 = r4.f1380e
            int r1 = r0.f1339j
            int r2 = r4.f1383h
            if (r1 != r2) goto L20
            int r1 = r4.f1382g
            int[] r3 = r0.f1333d
            int r3 = G.C0089d.j(r3, r1)
            int r3 = r3 + r1
            r4.f1382g = r3
            G.G0 r3 = new G.G0
            r3.<init>(r0, r1, r2)
            return r3
        L20:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            int r0 = r2.f1379d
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
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
