package j;
/* renamed from: j.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0373B implements E1.e, java.util.Set, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j.C f4234d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ j.C f4235e;

    public C0373B(j.C r1) {
            r0 = this;
            r0.f4235e = r1
            r0.<init>()
            r0.f4234d = r1
            return
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(java.lang.Object r2) {
            r1 = this;
            j.C r0 = r1.f4235e
            boolean r2 = r0.a(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(java.util.Collection r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r6, r0)
            j.C r0 = r5.f4235e
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Collection r6 = (java.util.Collection) r6
            int r1 = r0.f4239d
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.Iterator r6 = r6.iterator()
        L13:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L26
            java.lang.Object r2 = r6.next()
            int r3 = r0.d(r2)
            java.lang.Object[] r4 = r0.f4237b
            r4[r3] = r2
            goto L13
        L26:
            int r6 = r0.f4239d
            if (r1 == r6) goto L2c
            r6 = 1
            goto L2d
        L2c:
            r6 = 0
        L2d:
            return r6
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
            r1 = this;
            j.C r0 = r1.f4235e
            r0.b()
            return
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            j.C r0 = r1.f4234d
            boolean r2 = r0.c(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.next()
            j.C r1 = r2.f4234d
            boolean r0 = r1.c(r0)
            if (r0 != 0) goto Lb
            r3 = 0
            return r3
        L1f:
            r3 = 1
            return r3
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            j.C r0 = r1.f4234d
            boolean r0 = r0.g()
            return r0
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r2 = this;
            K1.e r0 = new K1.e
            j.C r1 = r2.f4235e
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            j.C r0 = r1.f4235e
            boolean r2 = r0.j(r2)
            return r2
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(java.util.Collection r19) {
            r18 = this;
            java.lang.String r0 = "elements"
            r1 = r19
            D1.i.e(r1, r0)
            r0 = r18
            j.C r2 = r0.f4235e
            int r3 = r2.f4239d
            java.util.Iterator r1 = r19.iterator()
        L11:
            boolean r4 = r1.hasNext()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto La2
            java.lang.Object r4 = r1.next()
            if (r4 == 0) goto L27
            r2.getClass()
            int r7 = r4.hashCode()
            goto L28
        L27:
            r7 = r6
        L28:
            r8 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r7 = r7 * r8
            int r8 = r7 << 16
            r7 = r7 ^ r8
            r8 = r7 & 127(0x7f, float:1.78E-43)
            int r9 = r2.f4238c
            int r7 = r7 >>> 7
            r7 = r7 & r9
        L36:
            long[] r10 = r2.f4236a
            int r11 = r7 >> 3
            r12 = r7 & 7
            int r12 = r12 << 3
            r13 = r10[r11]
            long r13 = r13 >>> r12
            int r11 = r11 + r5
            r15 = r10[r11]
            int r10 = 64 - r12
            long r10 = r15 << r10
            r15 = r6
            long r5 = (long) r12
            long r5 = -r5
            r12 = 63
            long r5 = r5 >> r12
            long r5 = r5 & r10
            long r5 = r5 | r13
            long r10 = (long) r8
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r10 = r10 * r12
            long r10 = r10 ^ r5
            long r12 = r10 - r12
            long r10 = ~r10
            long r10 = r10 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
        L62:
            r16 = 0
            int r14 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r14 == 0) goto L86
            int r14 = java.lang.Long.numberOfTrailingZeros(r10)
            int r14 = r14 >> 3
            int r14 = r14 + r7
            r14 = r14 & r9
            java.lang.Object[] r12 = r2.f4237b
            r12 = r12[r14]
            boolean r12 = D1.i.a(r12, r4)
            if (r12 == 0) goto L7b
            goto L95
        L7b:
            r12 = 1
            long r12 = r10 - r12
            long r10 = r10 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L62
        L86:
            long r10 = ~r5
            r12 = 6
            long r10 = r10 << r12
            long r5 = r5 & r10
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r10
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L9c
            r14 = -1
        L95:
            if (r14 < 0) goto L11
            r2.k(r14)
            goto L11
        L9c:
            int r6 = r15 + 8
            int r7 = r7 + r6
            r7 = r7 & r9
            r5 = 1
            goto L36
        La2:
            int r1 = r2.f4239d
            if (r3 == r1) goto La8
            r5 = 1
            goto La9
        La8:
            r5 = r6
        La9:
            return r5
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(java.util.Collection r18) {
            r17 = this;
            r0 = r18
            java.lang.String r1 = "elements"
            D1.i.e(r0, r1)
            r1 = r17
            j.C r2 = r1.f4235e
            long[] r3 = r2.f4236a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L57
            r6 = r5
            r7 = r6
        L15:
            r8 = r3[r6]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L51
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L2f:
            if (r12 >= r10) goto L4f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4b
            int r13 = r6 << 3
            int r13 = r13 + r12
            java.lang.Object[] r14 = r2.f4237b
            r14 = r14[r13]
            boolean r14 = r0.contains(r14)
            if (r14 != 0) goto L4b
            r2.k(r13)
            r7 = 1
        L4b:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2f
        L4f:
            if (r10 != r11) goto L58
        L51:
            if (r6 == r4) goto L56
            int r6 = r6 + 1
            goto L15
        L56:
            r5 = r7
        L57:
            r7 = r5
        L58:
            return r7
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
            r1 = this;
            j.C r0 = r1.f4234d
            int r0 = r0.f4239d
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = D1.h.a(r1)
            return r0
    }

    @Override // java.util.Set, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            D1.i.e(r2, r0)
            java.lang.Object[] r2 = D1.h.b(r1, r2)
            return r2
    }
}
