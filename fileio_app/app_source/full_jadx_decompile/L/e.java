package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class e extends L.d {

    /* renamed from: g  reason: collision with root package name */
    public final O.q f1876g;

    /* renamed from: h  reason: collision with root package name */
    public java.lang.Object f1877h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1878i;

    /* renamed from: j  reason: collision with root package name */
    public int f1879j;

    public e(O.q r2, L.o[] r3) {
            r1 = this;
            L.n r0 = r2.f2264e
            r1.<init>(r0, r3)
            r1.f1876g = r2
            int r2 = r2.f2266g
            r1.f1879j = r2
            return
    }

    public final void c(int r6, L.n r7, java.lang.Object r8, int r9) {
            r5 = this;
            int r0 = r9 * 5
            L.o[] r1 = r5.f1873d
            r2 = 30
            if (r0 <= r2) goto L2b
            r6 = r1[r9]
            java.lang.Object[] r7 = r7.f1895d
            int r0 = r7.length
            r2 = 0
            r6.a(r7, r0, r2)
        L11:
            r6 = r1[r9]
            java.lang.Object[] r7 = r6.f1896d
            int r6 = r6.f1898f
            r6 = r7[r6]
            boolean r6 = D1.i.a(r6, r8)
            if (r6 != 0) goto L28
            r6 = r1[r9]
            int r7 = r6.f1898f
            int r7 = r7 + 2
            r6.f1898f = r7
            goto L11
        L28:
            r5.f1874e = r9
            return
        L2b:
            int r0 = a.AbstractC0220a.G(r6, r0)
            r2 = 1
            int r0 = r2 << r0
            boolean r3 = r7.h(r0)
            if (r3 == 0) goto L4e
            int r6 = r7.f(r0)
            r8 = r1[r9]
            java.lang.Object[] r0 = r7.f1895d
            int r7 = r7.f1892a
            int r7 = java.lang.Integer.bitCount(r7)
            int r7 = r7 * 2
            r8.a(r0, r7, r6)
            r5.f1874e = r9
            return
        L4e:
            int r0 = r7.t(r0)
            L.n r3 = r7.s(r0)
            r1 = r1[r9]
            java.lang.Object[] r4 = r7.f1895d
            int r7 = r7.f1892a
            int r7 = java.lang.Integer.bitCount(r7)
            int r7 = r7 * 2
            r1.a(r4, r7, r0)
            int r9 = r9 + r2
            r5.c(r6, r3, r8, r9)
            return
    }

    @Override // L.d, java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            O.q r0 = r2.f1876g
            int r0 = r0.f2266g
            int r1 = r2.f1879j
            if (r0 != r1) goto L28
            boolean r0 = r2.f1875f
            if (r0 == 0) goto L22
            L.o[] r0 = r2.f1873d
            int r1 = r2.f1874e
            r0 = r0[r1]
            java.lang.Object[] r1 = r0.f1896d
            int r0 = r0.f1898f
            r0 = r1[r0]
            r2.f1877h = r0
            r0 = 1
            r2.f1878i = r0
            java.lang.Object r0 = super.next()
            return r0
        L22:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L28:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // L.d, java.util.Iterator
    public final void remove() {
            r5 = this;
            boolean r0 = r5.f1878i
            if (r0 == 0) goto L49
            boolean r0 = r5.f1875f
            r1 = 0
            O.q r2 = r5.f1876g
            if (r0 == 0) goto L36
            if (r0 == 0) goto L30
            L.o[] r0 = r5.f1873d
            int r3 = r5.f1874e
            r0 = r0[r3]
            java.lang.Object[] r3 = r0.f1896d
            int r0 = r0.f1898f
            r0 = r3[r0]
            java.lang.Object r3 = r5.f1877h
            java.util.Map r4 = D1.w.c(r2)
            r4.remove(r3)
            if (r0 == 0) goto L29
            int r3 = r0.hashCode()
            goto L2a
        L29:
            r3 = r1
        L2a:
            L.n r4 = r2.f2264e
            r5.c(r3, r4, r0, r1)
            goto L3f
        L30:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L36:
            java.lang.Object r0 = r5.f1877h
            java.util.Map r3 = D1.w.c(r2)
            r3.remove(r0)
        L3f:
            r0 = 0
            r5.f1877h = r0
            r5.f1878i = r1
            int r0 = r2.f2266g
            r5.f1879j = r0
            return
        L49:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }
}
