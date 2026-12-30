package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends L.a {

    /* renamed from: f  reason: collision with root package name */
    public final L.g f1868f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f1869g;

    public b(L.g r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>(r2, r3)
            r0.f1868f = r1
            r0.f1869g = r3
            return
    }

    @Override // L.a, java.util.Map.Entry
    public final java.lang.Object getValue() {
            r1 = this;
            java.lang.Object r0 = r1.f1869g
            return r0
    }

    @Override // L.a, java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = r6.f1869g
            r6.f1869g = r7
            L.g r1 = r6.f1868f
            java.util.Iterator r1 = r1.f1883e
            L.e r1 = (L.e) r1
            O.q r2 = r1.f1876g
            java.lang.Object r3 = r6.f1866d
            boolean r4 = r2.containsKey(r3)
            if (r4 != 0) goto L15
            goto L46
        L15:
            boolean r4 = r1.f1875f
            if (r4 == 0) goto L3f
            if (r4 == 0) goto L39
            L.o[] r4 = r1.f1873d
            int r5 = r1.f1874e
            r4 = r4[r5]
            java.lang.Object[] r5 = r4.f1896d
            int r4 = r4.f1898f
            r4 = r5[r4]
            r2.put(r3, r7)
            r7 = 0
            if (r4 == 0) goto L32
            int r3 = r4.hashCode()
            goto L33
        L32:
            r3 = r7
        L33:
            L.n r5 = r2.f2264e
            r1.c(r3, r5, r4, r7)
            goto L42
        L39:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            r7.<init>()
            throw r7
        L3f:
            r2.put(r3, r7)
        L42:
            int r7 = r2.f2266g
            r1.f1879j = r7
        L46:
            return r0
    }
}
