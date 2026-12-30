package j;
/* renamed from: j.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0380g implements java.util.Collection, java.util.Set, E1.b, E1.e {

    /* renamed from: d  reason: collision with root package name */
    public int[] f4266d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object[] f4267e;

    /* renamed from: f  reason: collision with root package name */
    public int f4268f;

    public C0380g(int r2) {
            r1 = this;
            r1.<init>()
            int[] r0 = k.AbstractC0389a.f4400a
            r1.f4266d = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4267e = r0
            if (r2 <= 0) goto L10
            j.n.a(r1, r2)
        L10:
            return
    }

    public final java.lang.Object a(int r9) {
            r8 = this;
            int r0 = r8.f4268f
            java.lang.Object[] r1 = r8.f4267e
            r2 = r1[r9]
            r3 = 1
            if (r0 > r3) goto Ld
            r8.clear()
            goto L58
        Ld:
            int r3 = r0 + (-1)
            int[] r4 = r8.f4266d
            int r5 = r4.length
            r6 = 8
            if (r5 <= r6) goto L41
            int r5 = r4.length
            int r5 = r5 / 3
            if (r0 >= r5) goto L41
            if (r0 <= r6) goto L21
            int r5 = r0 >> 1
            int r6 = r0 + r5
        L21:
            j.n.a(r8, r6)
            if (r9 <= 0) goto L32
            int[] r5 = r8.f4266d
            r6 = 0
            r7 = 6
            s1.k.u0(r4, r5, r6, r9, r7)
            java.lang.Object[] r5 = r8.f4267e
            s1.k.v0(r1, r5, r6, r9, r7)
        L32:
            if (r9 >= r3) goto L52
            int[] r5 = r8.f4266d
            int r6 = r9 + 1
            s1.k.s0(r4, r5, r9, r6, r0)
            java.lang.Object[] r4 = r8.f4267e
            s1.k.t0(r1, r4, r9, r6, r0)
            goto L52
        L41:
            if (r9 >= r3) goto L4d
            int r1 = r9 + 1
            s1.k.s0(r4, r4, r9, r1, r0)
            java.lang.Object[] r4 = r8.f4267e
            s1.k.t0(r4, r4, r9, r1, r0)
        L4d:
            java.lang.Object[] r9 = r8.f4267e
            r1 = 0
            r9[r3] = r1
        L52:
            int r9 = r8.f4268f
            if (r0 != r9) goto L59
            r8.f4268f = r3
        L58:
            return r2
        L59:
            java.util.ConcurrentModificationException r9 = new java.util.ConcurrentModificationException
            r9.<init>()
            throw r9
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f4268f
            r1 = 0
            if (r11 != 0) goto Lc
            r2 = 0
            int r2 = j.n.b(r10, r2, r1)
            r3 = r1
            goto L17
        Lc:
            int r2 = r11.hashCode()
            int r3 = j.n.b(r10, r11, r2)
            r9 = r3
            r3 = r2
            r2 = r9
        L17:
            if (r2 < 0) goto L1a
            goto L70
        L1a:
            int r2 = ~r2
            int[] r4 = r10.f4266d
            int r5 = r4.length
            if (r0 < r5) goto L4e
            r5 = 8
            if (r0 < r5) goto L28
            int r5 = r0 >> 1
            int r5 = r5 + r0
            goto L2d
        L28:
            r6 = 4
            if (r0 < r6) goto L2c
            goto L2d
        L2c:
            r5 = r6
        L2d:
            java.lang.Object[] r6 = r10.f4267e
            j.n.a(r10, r5)
            int r5 = r10.f4268f
            if (r0 != r5) goto L48
            int[] r5 = r10.f4266d
            int r7 = r5.length
            if (r7 != 0) goto L3c
            goto L4e
        L3c:
            int r7 = r4.length
            r8 = 6
            s1.k.u0(r4, r5, r1, r7, r8)
            java.lang.Object[] r4 = r10.f4267e
            int r5 = r6.length
            s1.k.v0(r6, r4, r1, r5, r8)
            goto L4e
        L48:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
        L4e:
            if (r2 >= r0) goto L5c
            int[] r1 = r10.f4266d
            int r4 = r2 + 1
            s1.k.s0(r1, r1, r4, r2, r0)
            java.lang.Object[] r1 = r10.f4267e
            s1.k.t0(r1, r1, r4, r2, r0)
        L5c:
            int r1 = r10.f4268f
            if (r0 != r1) goto L71
            int[] r0 = r10.f4266d
            int r4 = r0.length
            if (r2 >= r4) goto L71
            r0[r2] = r3
            java.lang.Object[] r0 = r10.f4267e
            r0[r2] = r11
            r11 = 1
            int r1 = r1 + r11
            r10.f4268f = r1
            r1 = r11
        L70:
            return r1
        L71:
            java.util.ConcurrentModificationException r11 = new java.util.ConcurrentModificationException
            r11.<init>()
            throw r11
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection r8) {
            r7 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r8, r0)
            int r0 = r7.f4268f
            int r1 = r8.size()
            int r1 = r1 + r0
            int r0 = r7.f4268f
            int[] r2 = r7.f4266d
            int r3 = r2.length
            r4 = 0
            if (r3 >= r1) goto L2a
            java.lang.Object[] r3 = r7.f4267e
            j.n.a(r7, r1)
            int r1 = r7.f4268f
            if (r1 <= 0) goto L2a
            int[] r5 = r7.f4266d
            r6 = 6
            s1.k.u0(r2, r5, r4, r1, r6)
            java.lang.Object[] r1 = r7.f4267e
            int r2 = r7.f4268f
            s1.k.v0(r3, r1, r4, r2, r6)
        L2a:
            int r1 = r7.f4268f
            if (r1 != r0) goto L43
            java.util.Iterator r8 = r8.iterator()
        L32:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r8.next()
            boolean r0 = r7.add(r0)
            r4 = r4 | r0
            goto L32
        L42:
            return r4
        L43:
            java.util.ConcurrentModificationException r8 = new java.util.ConcurrentModificationException
            r8.<init>()
            throw r8
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
            r1 = this;
            int r0 = r1.f4268f
            if (r0 == 0) goto Lf
            int[] r0 = k.AbstractC0389a.f4400a
            r1.f4266d = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4267e = r0
            r0 = 0
            r1.f4268f = r0
        Lf:
            int r0 = r1.f4268f
            if (r0 != 0) goto L14
            return
        L14:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L9
            r3 = 0
            int r3 = j.n.b(r2, r3, r0)
            goto L11
        L9:
            int r1 = r3.hashCode()
            int r3 = j.n.b(r2, r3, r1)
        L11:
            if (r3 < 0) goto L14
            r0 = 1
        L14:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L9
            r2 = 0
            goto L1c
        L1b:
            r2 = 1
        L1c:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            goto L2c
        L4:
            boolean r1 = r7 instanceof java.util.Set
            r2 = 0
            if (r1 == 0) goto L14
            int r1 = r6.f4268f
            r3 = r7
            java.util.Set r3 = (java.util.Set) r3
            int r3 = r3.size()
            if (r1 == r3) goto L16
        L14:
            r0 = r2
            goto L2c
        L16:
            int r1 = r6.f4268f     // Catch: java.lang.Throwable -> L14
            r3 = r2
        L19:
            if (r3 >= r1) goto L2c
            java.lang.Object[] r4 = r6.f4267e     // Catch: java.lang.Throwable -> L14
            r4 = r4[r3]     // Catch: java.lang.Throwable -> L14
            r5 = r7
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> L14
            boolean r4 = r5.contains(r4)     // Catch: java.lang.Throwable -> L14
            if (r4 != 0) goto L29
            goto L14
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
            r5 = this;
            int[] r0 = r5.f4266d
            int r1 = r5.f4268f
            r2 = 0
            r3 = r2
        L6:
            if (r2 >= r1) goto Le
            r4 = r0[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L6
        Le:
            return r3
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f4268f
            if (r0 > 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r1 = this;
            j.b r0 = new j.b
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L9
            r3 = 0
            int r3 = j.n.b(r2, r3, r0)
            goto L11
        L9:
            int r1 = r3.hashCode()
            int r3 = j.n.b(r2, r3, r1)
        L11:
            if (r3 < 0) goto L17
            r2.a(r3)
            r0 = 1
        L17:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        La:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r3.next()
            boolean r1 = r2.remove(r1)
            r0 = r0 | r1
            goto La
        L1a:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(java.util.Collection r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r6, r0)
            int r0 = r5.f4268f
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
        La:
            r3 = -1
            if (r3 >= r0) goto L21
            r3 = r6
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object[] r4 = r5.f4267e
            r4 = r4[r0]
            boolean r3 = s1.l.O(r3, r4)
            if (r3 != 0) goto L1e
            r5.a(r0)
            r2 = r1
        L1e:
            int r0 = r0 + (-1)
            goto La
        L21:
            return r2
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
            r1 = this;
            int r0 = r1.f4268f
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray() {
            r3 = this;
            java.lang.Object[] r0 = r3.f4267e
            r1 = 0
            int r2 = r3.f4268f
            java.lang.Object[] r0 = s1.k.w0(r0, r1, r2)
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public final java.lang.Object[] toArray(java.lang.Object[] r4) {
            r3 = this;
            java.lang.String r0 = "array"
            D1.i.e(r4, r0)
            int r0 = r3.f4268f
            int r1 = r4.length
            if (r1 >= r0) goto L19
            java.lang.Class r4 = r4.getClass()
            java.lang.Class r4 = r4.getComponentType()
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            goto L1f
        L19:
            int r1 = r4.length
            if (r1 <= r0) goto L1f
            r1 = 0
            r4[r0] = r1
        L1f:
            java.lang.Object[] r0 = r3.f4267e
            int r1 = r3.f4268f
            r2 = 0
            s1.k.t0(r0, r4, r2, r2, r1)
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r0 = "{}"
            goto L43
        L9:
            int r0 = r4.f4268f
            int r0 = r0 * 14
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r4.f4268f
            r2 = 0
        L1a:
            if (r2 >= r0) goto L35
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            java.lang.Object[] r3 = r4.f4267e
            r3 = r3[r2]
            if (r3 == r4) goto L2d
            r1.append(r3)
            goto L32
        L2d:
            java.lang.String r3 = "(this Set)"
            r1.append(r3)
        L32:
            int r2 = r2 + 1
            goto L1a
        L35:
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "StringBuilder(capacity).…builderAction).toString()"
            D1.i.d(r0, r1)
        L43:
            return r0
    }
}
