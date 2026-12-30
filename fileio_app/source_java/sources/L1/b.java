package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public int f1927d;

    /* renamed from: e  reason: collision with root package name */
    public int f1928e;

    /* renamed from: f  reason: collision with root package name */
    public int f1929f;

    /* renamed from: g  reason: collision with root package name */
    public I1.d f1930g;

    /* renamed from: h  reason: collision with root package name */
    public int f1931h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ L1.c f1932i;

    public b(L1.c r3) {
            r2 = this;
            r2.<init>()
            r2.f1932i = r3
            r0 = -1
            r2.f1927d = r0
            int r0 = r3.f1934b
            java.lang.CharSequence r3 = r3.f1933a
            int r3 = r3.length()
            r1 = 0
            int r3 = a.AbstractC0220a.u(r0, r1, r3)
            r2.f1928e = r3
            r2.f1929f = r3
            return
    }

    public final void a() {
            r8 = this;
            int r0 = r8.f1929f
            r1 = 0
            if (r0 >= 0) goto Lb
            r8.f1927d = r1
            r0 = 0
            r8.f1930g = r0
            goto L75
        Lb:
            L1.c r2 = r8.f1932i
            int r3 = r2.f1935c
            java.lang.CharSequence r4 = r2.f1933a
            r5 = -1
            r6 = 1
            if (r3 <= 0) goto L1c
            int r7 = r8.f1931h
            int r7 = r7 + r6
            r8.f1931h = r7
            if (r7 >= r3) goto L22
        L1c:
            int r3 = r4.length()
            if (r0 <= r3) goto L32
        L22:
            I1.d r0 = new I1.d
            int r1 = r8.f1928e
            int r2 = L1.g.r0(r4)
            r0.<init>(r1, r2, r6)
            r8.f1930g = r0
            r8.f1929f = r5
            goto L73
        L32:
            L1.o r0 = r2.f1936d
            int r2 = r8.f1929f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r4, r2)
            r1.g r0 = (r1.C0865g) r0
            if (r0 != 0) goto L52
            I1.d r0 = new I1.d
            int r1 = r8.f1928e
            int r2 = L1.g.r0(r4)
            r0.<init>(r1, r2, r6)
            r8.f1930g = r0
            r8.f1929f = r5
            goto L73
        L52:
            java.lang.Object r2 = r0.f7011d
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f7012e
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r3 = r8.f1928e
            I1.d r3 = a.AbstractC0220a.O(r3, r2)
            r8.f1930g = r3
            int r2 = r2 + r0
            r8.f1928e = r2
            if (r0 != 0) goto L70
            r1 = r6
        L70:
            int r2 = r2 + r1
            r8.f1929f = r2
        L73:
            r8.f1927d = r6
        L75:
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1927d
            r1 = -1
            if (r0 != r1) goto L8
            r2.a()
        L8:
            int r0 = r2.f1927d
            r1 = 1
            if (r0 != r1) goto Le
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            int r0 = r3.f1927d
            r1 = -1
            if (r0 != r1) goto L8
            r3.a()
        L8:
            int r0 = r3.f1927d
            if (r0 == 0) goto L19
            I1.d r0 = r3.f1930g
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.ranges.IntRange"
            D1.i.c(r0, r2)
            r2 = 0
            r3.f1930g = r2
            r3.f1927d = r1
            return r0
        L19:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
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
