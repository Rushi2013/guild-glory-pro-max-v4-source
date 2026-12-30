package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends K.c {

    /* renamed from: e  reason: collision with root package name */
    public static final K.j f1811e = null;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object[] f1812d;

    static {
            K.j r0 = new K.j
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.<init>(r1)
            K.j.f1811e = r0
            return
    }

    public j(java.lang.Object[] r1) {
            r0 = this;
            r0.<init>()
            r0.f1812d = r1
            return
    }

    @Override // s1.a
    public final int a() {
            r1 = this;
            java.lang.Object[] r0 = r1.f1812d
            int r0 = r0.length
            return r0
    }

    @Override // K.c
    public final K.c b(int r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Object[] r0 = r6.f1812d
            int r1 = r0.length
            a.AbstractC0220a.m(r7, r1)
            int r1 = r0.length
            if (r7 != r1) goto Le
            K.c r7 = r6.c(r8)
            return r7
        Le:
            int r1 = r0.length
            r2 = 32
            r3 = 0
            if (r1 >= r2) goto L2b
            int r1 = r0.length
            int r1 = r1 + 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 6
            s1.k.v0(r0, r1, r3, r7, r2)
            int r2 = r7 + 1
            int r3 = r0.length
            s1.k.t0(r0, r1, r2, r7, r3)
            r1[r7] = r8
            K.j r7 = new K.j
            r7.<init>(r1)
            return r7
        L2b:
            int r1 = r0.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r4 = "copyOf(this, size)"
            D1.i.d(r1, r4)
            int r4 = r7 + 1
            int r5 = r0.length
            int r5 = r5 + (-1)
            s1.k.t0(r0, r1, r4, r7, r5)
            r1[r7] = r8
            r7 = 31
            r7 = r0[r7]
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r3] = r7
            K.f r7 = new K.f
            int r0 = r0.length
            int r0 = r0 + 1
            r7.<init>(r1, r8, r0, r3)
            return r7
    }

    @Override // K.c
    public final K.c c(java.lang.Object r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f1812d
            int r1 = r0.length
            r2 = 32
            if (r1 >= r2) goto L1c
            int r1 = r0.length
            int r1 = r1 + 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            D1.i.d(r1, r2)
            int r0 = r0.length
            r1[r0] = r5
            K.j r5 = new K.j
            r5.<init>(r1)
            return r5
        L1c:
            java.lang.Object[] r1 = new java.lang.Object[r2]
            r2 = 0
            r1[r2] = r5
            K.f r5 = new K.f
            int r3 = r0.length
            int r3 = r3 + 1
            r5.<init>(r0, r1, r3, r2)
            return r5
    }

    @Override // K.c
    public final K.c d(java.util.Collection r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f1812d
            int r1 = r0.length
            int r2 = r5.size()
            int r2 = r2 + r1
            r1 = 32
            if (r2 > r1) goto L36
            int r1 = r0.length
            int r2 = r5.size()
            int r2 = r2 + r1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r2 = "copyOf(this, newSize)"
            D1.i.d(r1, r2)
            int r0 = r0.length
            java.util.Iterator r5 = r5.iterator()
        L20:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r2 = r5.next()
            int r3 = r0 + 1
            r1[r0] = r2
            r0 = r3
            goto L20
        L30:
            K.j r5 = new K.j
            r5.<init>(r1)
            return r5
        L36:
            K.g r0 = r4.e()
            r0.addAll(r5)
            K.c r5 = r0.c()
            return r5
    }

    @Override // K.c
    public final K.g e() {
            r4 = this;
            K.g r0 = new K.g
            r1 = 0
            r2 = 0
            java.lang.Object[] r3 = r4.f1812d
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // K.c
    public final K.c f(K.b r10) {
            r9 = this;
            java.lang.Object[] r0 = r9.f1812d
            int r1 = r0.length
            int r2 = r0.length
            r3 = 0
            r6 = r0
            r4 = r3
            r5 = r4
        L8:
            if (r4 >= r2) goto L31
            r7 = r0[r4]
            java.lang.Object r8 = r10.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L27
            if (r5 != 0) goto L2e
            int r1 = r0.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            D1.i.d(r6, r1)
            r5 = 1
            r1 = r4
            goto L2e
        L27:
            if (r5 == 0) goto L2e
            int r8 = r1 + 1
            r6[r1] = r7
            r1 = r8
        L2e:
            int r4 = r4 + 1
            goto L8
        L31:
            int r10 = r0.length
            if (r1 != r10) goto L36
            r10 = r9
            goto L44
        L36:
            if (r1 != 0) goto L3b
            K.j r10 = K.j.f1811e
            goto L44
        L3b:
            K.j r10 = new K.j
            java.lang.Object[] r0 = s1.k.w0(r6, r3, r1)
            r10.<init>(r0)
        L44:
            return r10
    }

    @Override // K.c
    public final K.c g(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f1812d
            int r1 = r0.length
            a.AbstractC0220a.l(r5, r1)
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto Ld
            K.j r5 = K.j.f1811e
            return r5
        Ld:
            int r1 = r0.length
            int r1 = r1 - r2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            D1.i.d(r1, r2)
            int r2 = r5 + 1
            int r3 = r0.length
            s1.k.t0(r0, r1, r5, r2, r3)
            K.j r5 = new K.j
            r5.<init>(r1)
            return r5
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.a()
            a.AbstractC0220a.l(r2, r0)
            java.lang.Object[] r0 = r1.f1812d
            r2 = r0[r2]
            return r2
    }

    @Override // K.c
    public final K.c h(int r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Object[] r0 = r2.f1812d
            int r1 = r0.length
            a.AbstractC0220a.l(r3, r1)
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, size)"
            D1.i.d(r0, r1)
            r0[r3] = r4
            K.j r3 = new K.j
            r3.<init>(r0)
            return r3
    }

    @Override // s1.e, java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f1812d
            int r2 = s1.k.z0(r0, r2)
            return r2
    }

    @Override // s1.e, java.util.List
    public final int lastIndexOf(java.lang.Object r6) {
            r5 = this;
            java.lang.String r0 = "<this>"
            java.lang.Object[] r1 = r5.f1812d
            D1.i.e(r1, r0)
            r0 = -1
            if (r6 != 0) goto L1b
            int r6 = r1.length
            int r6 = r6 + r0
            if (r6 < 0) goto L30
        Le:
            int r2 = r6 + (-1)
            r3 = r1[r6]
            if (r3 != 0) goto L16
            r0 = r6
            goto L30
        L16:
            if (r2 >= 0) goto L19
            goto L30
        L19:
            r6 = r2
            goto Le
        L1b:
            int r2 = r1.length
            int r2 = r2 + r0
            if (r2 < 0) goto L30
        L1f:
            int r3 = r2 + (-1)
            r4 = r1[r2]
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L2b
            r0 = r2
            goto L30
        L2b:
            if (r3 >= 0) goto L2e
            goto L30
        L2e:
            r2 = r3
            goto L1f
        L30:
            return r0
    }

    @Override // s1.e, java.util.List
    public final java.util.ListIterator listIterator(int r4) {
            r3 = this;
            java.lang.Object[] r0 = r3.f1812d
            int r1 = r0.length
            a.AbstractC0220a.m(r4, r1)
            K.d r1 = new K.d
            int r2 = r0.length
            r1.<init>(r0, r4, r2)
            return r1
    }
}
