package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends K.a {

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object[] f1805f;

    /* renamed from: g  reason: collision with root package name */
    public final K.k f1806g;

    public h(java.lang.Object[] r1, java.lang.Object[] r2, int r3, int r4, int r5) {
            r0 = this;
            r0.<init>(r3, r4)
            r0.f1805f = r2
            int r4 = r4 + (-1)
            r2 = r4 & (-32)
            if (r3 <= r2) goto Lc
            r3 = r2
        Lc:
            K.k r4 = new K.k
            r4.<init>(r1, r3, r2, r5)
            r0.f1806g = r4
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            K.k r0 = r3.f1806g
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            int r1 = r3.f1786d
            int r1 = r1 + 1
            r3.f1786d = r1
            java.lang.Object r0 = r0.next()
            return r0
        L19:
            int r1 = r3.f1786d
            int r2 = r1 + 1
            r3.f1786d = r2
            int r0 = r0.f1787e
            int r1 = r1 - r0
            java.lang.Object[] r0 = r3.f1805f
            r0 = r0[r1]
            return r0
        L27:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r3 = this;
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L21
            int r0 = r3.f1786d
            K.k r1 = r3.f1806g
            int r2 = r1.f1787e
            if (r0 <= r2) goto L18
            int r0 = r0 + (-1)
            r3.f1786d = r0
            int r0 = r0 - r2
            java.lang.Object[] r1 = r3.f1805f
            r0 = r1[r0]
            return r0
        L18:
            int r0 = r0 + (-1)
            r3.f1786d = r0
            java.lang.Object r0 = r1.previous()
            return r0
        L21:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }
}
