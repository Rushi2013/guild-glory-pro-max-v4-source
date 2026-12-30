package I;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements java.util.RandomAccess {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object[] f1753d;

    /* renamed from: e  reason: collision with root package name */
    public I.a f1754e;

    /* renamed from: f  reason: collision with root package name */
    public int f1755f;

    public d(java.lang.Object[] r1) {
            r0 = this;
            r0.<init>()
            r0.f1753d = r1
            r1 = 0
            r0.f1755f = r1
            return
    }

    public final void a(int r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f1755f
            int r0 = r0 + 1
            r3.i(r0)
            java.lang.Object[] r0 = r3.f1753d
            int r1 = r3.f1755f
            if (r4 == r1) goto L12
            int r2 = r4 + 1
            s1.k.t0(r0, r0, r2, r4, r1)
        L12:
            r0[r4] = r5
            int r4 = r3.f1755f
            int r4 = r4 + 1
            r3.f1755f = r4
            return
    }

    public final void b(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f1755f
            int r0 = r0 + 1
            r2.i(r0)
            java.lang.Object[] r0 = r2.f1753d
            int r1 = r2.f1755f
            r0[r1] = r3
            int r1 = r1 + 1
            r2.f1755f = r1
            return
    }

    public final void c(int r5, I.d r6) {
            r4 = this;
            boolean r0 = r6.k()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r4.f1755f
            int r1 = r6.f1755f
            int r0 = r0 + r1
            r4.i(r0)
            java.lang.Object[] r0 = r4.f1753d
            int r1 = r4.f1755f
            if (r5 == r1) goto L1b
            int r2 = r6.f1755f
            int r2 = r2 + r5
            s1.k.t0(r0, r0, r2, r5, r1)
        L1b:
            java.lang.Object[] r1 = r6.f1753d
            int r2 = r6.f1755f
            r3 = 0
            s1.k.t0(r1, r0, r5, r3, r2)
            int r5 = r4.f1755f
            int r6 = r6.f1755f
            int r5 = r5 + r6
            r4.f1755f = r5
            return
    }

    public final void d(int r6, java.util.List r7) {
            r5 = this;
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L7
            return
        L7:
            int r0 = r5.f1755f
            int r1 = r7.size()
            int r1 = r1 + r0
            r5.i(r1)
            java.lang.Object[] r0 = r5.f1753d
            int r1 = r5.f1755f
            if (r6 == r1) goto L21
            int r1 = r7.size()
            int r1 = r1 + r6
            int r2 = r5.f1755f
            s1.k.t0(r0, r0, r1, r6, r2)
        L21:
            int r1 = r7.size()
            r2 = 0
        L26:
            if (r2 >= r1) goto L33
            int r3 = r6 + r2
            java.lang.Object r4 = r7.get(r2)
            r0[r3] = r4
            int r2 = r2 + 1
            goto L26
        L33:
            int r6 = r5.f1755f
            int r7 = r7.size()
            int r7 = r7 + r6
            r5.f1755f = r7
            return
    }

    public final boolean e(int r6, java.util.Collection r7) {
            r5 = this;
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r5.f1755f
            int r2 = r7.size()
            int r2 = r2 + r0
            r5.i(r2)
            java.lang.Object[] r0 = r5.f1753d
            int r2 = r5.f1755f
            if (r6 == r2) goto L22
            int r2 = r7.size()
            int r2 = r2 + r6
            int r3 = r5.f1755f
            s1.k.t0(r0, r0, r2, r6, r3)
        L22:
            r2 = r7
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L41
            java.lang.Object r3 = r2.next()
            int r4 = r1 + 1
            if (r1 < 0) goto L3c
            int r1 = r1 + r6
            r0[r1] = r3
            r1 = r4
            goto L29
        L3c:
            s1.m.J()
            r6 = 0
            throw r6
        L41:
            int r6 = r5.f1755f
            int r7 = r7.size()
            int r7 = r7 + r6
            r5.f1755f = r7
            r6 = 1
            return r6
    }

    public final java.util.List f() {
            r1 = this;
            I.a r0 = r1.f1754e
            if (r0 != 0) goto Lb
            I.a r0 = new I.a
            r0.<init>(r1)
            r1.f1754e = r0
        Lb:
            return r0
    }

    public final void g() {
            r3 = this;
            java.lang.Object[] r0 = r3.f1753d
            int r1 = r3.f1755f
            int r1 = r1 + (-1)
        L6:
            r2 = -1
            if (r2 >= r1) goto Lf
            r2 = 0
            r0[r1] = r2
            int r1 = r1 + (-1)
            goto L6
        Lf:
            r0 = 0
            r3.f1755f = r0
            return
    }

    public final boolean h(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f1755f
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            if (r0 < 0) goto L18
            r3 = r2
        L8:
            java.lang.Object[] r4 = r5.f1753d
            r4 = r4[r3]
            boolean r4 = D1.i.a(r4, r6)
            if (r4 == 0) goto L13
            return r1
        L13:
            if (r3 == r0) goto L18
            int r3 = r3 + 1
            goto L8
        L18:
            return r2
    }

    public final void i(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f1753d
            int r1 = r0.length
            if (r1 >= r3) goto L17
            int r1 = r0.length
            int r1 = r1 * 2
            int r3 = java.lang.Math.max(r3, r1)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            D1.i.d(r3, r0)
            r2.f1753d = r3
        L17:
            return
    }

    public final int j(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1755f
            if (r0 <= 0) goto L14
            java.lang.Object[] r1 = r4.f1753d
            r2 = 0
        L7:
            r3 = r1[r2]
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L10
            return r2
        L10:
            int r2 = r2 + 1
            if (r2 < r0) goto L7
        L14:
            r5 = -1
            return r5
    }

    public final boolean k() {
            r1 = this;
            int r0 = r1.f1755f
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean l() {
            r1 = this;
            int r0 = r1.f1755f
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean m(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.j(r1)
            if (r1 < 0) goto Lb
            r0.n(r1)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final java.lang.Object n(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f1753d
            r1 = r0[r5]
            int r2 = r4.f1755f
            int r3 = r2 + (-1)
            if (r5 == r3) goto Lf
            int r3 = r5 + 1
            s1.k.t0(r0, r0, r5, r3, r2)
        Lf:
            int r5 = r4.f1755f
            int r5 = r5 + (-1)
            r4.f1755f = r5
            r2 = 0
            r0[r5] = r2
            return r1
    }

    public final void o(int r4, int r5) {
            r3 = this;
            if (r5 <= r4) goto L21
            int r0 = r3.f1755f
            if (r5 >= r0) goto Lb
            java.lang.Object[] r1 = r3.f1753d
            s1.k.t0(r1, r1, r4, r5, r0)
        Lb:
            int r0 = r3.f1755f
            int r5 = r5 - r4
            int r4 = r0 - r5
            int r0 = r0 + (-1)
            if (r4 > r0) goto L1f
            r5 = r4
        L15:
            java.lang.Object[] r1 = r3.f1753d
            r2 = 0
            r1[r5] = r2
            if (r5 == r0) goto L1f
            int r5 = r5 + 1
            goto L15
        L1f:
            r3.f1755f = r4
        L21:
            return
    }

    public final void p(java.util.Comparator r4) {
            r3 = this;
            java.lang.Object[] r0 = r3.f1753d
            int r1 = r3.f1755f
            r2 = 0
            java.util.Arrays.sort(r0, r2, r1, r4)
            return
    }
}
