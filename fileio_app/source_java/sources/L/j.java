package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends s1.h {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1885d;

    /* renamed from: e  reason: collision with root package name */
    public final L.c f1886e;

    public /* synthetic */ j(L.c r1, int r2) {
            r0 = this;
            r0.f1885d = r2
            r0.f1886e = r1
            r0.<init>()
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            int r0 = r1.f1885d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            L.c r0 = r1.f1886e
            r0.getClass()
            int r0 = r0.f1872e
            return r0
        Ld:
            L.c r0 = r1.f1886e
            r0.getClass()
            int r0 = r0.f1872e
            return r0
    }

    @Override // s1.a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f1885d
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            L.c r0 = r3.f1886e
            boolean r4 = r0.containsKey(r4)
            return r4
        Lc:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L12
            goto L3d
        L12:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            if (r4 != 0) goto L17
            goto L3d
        L17:
            java.lang.Object r0 = r4.getKey()
            L.c r2 = r3.f1886e
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L2c
            java.lang.Object r4 = r4.getValue()
            boolean r1 = r0.equals(r4)
            goto L3d
        L2c:
            java.lang.Object r0 = r4.getValue()
            if (r0 != 0) goto L3d
            java.lang.Object r4 = r4.getKey()
            boolean r4 = r2.containsKey(r4)
            if (r4 == 0) goto L3d
            r1 = 1
        L3d:
            return r1
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r7 = this;
            int r0 = r7.f1885d
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            L.k r0 = new L.k
            L.c r1 = r7.f1886e
            r2 = 8
            L.o[] r3 = new L.o[r2]
            r4 = 0
        Le:
            if (r4 >= r2) goto L1b
            L.p r5 = new L.p
            r6 = 1
            r5.<init>(r6)
            r3[r4] = r5
            int r4 = r4 + 1
            goto Le
        L1b:
            L.n r1 = r1.f1871d
            r0.<init>(r1, r3)
            return r0
        L21:
            L.k r0 = new L.k
            L.c r1 = r7.f1886e
            r2 = 8
            L.o[] r3 = new L.o[r2]
            r4 = 0
        L2a:
            if (r4 >= r2) goto L37
            L.p r5 = new L.p
            r6 = 0
            r5.<init>(r6)
            r3[r4] = r5
            int r4 = r4 + 1
            goto L2a
        L37:
            L.n r1 = r1.f1871d
            r0.<init>(r1, r3)
            return r0
    }
}
