package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4295a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f4296b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object[] f4297c;

    /* renamed from: d  reason: collision with root package name */
    public int f4298d;

    /* renamed from: e  reason: collision with root package name */
    public int f4299e;

    /* renamed from: f  reason: collision with root package name */
    public int f4300f;

    public /* synthetic */ r() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public r(int r2) {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4295a = r0
            int[] r0 = j.k.f4272a
            r1.f4296b = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4297c = r0
            if (r2 < 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L1e
            int r2 = j.F.f(r2)
            r1.f(r2)
            return
        L1e:
            java.lang.String r2 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final void a() {
            r10 = this;
            r0 = 0
            r10.f4299e = r0
            long[] r1 = r10.f4295a
            long[] r2 = j.F.f4243a
            if (r1 == r2) goto L20
            s1.k.y0(r1)
            long[] r1 = r10.f4295a
            int r2 = r10.f4298d
            int r3 = r2 >> 3
            r2 = r2 & 7
            int r2 = r2 << 3
            r4 = r1[r3]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r2
            long r8 = ~r6
            long r4 = r4 & r8
            long r4 = r4 | r6
            r1[r3] = r4
        L20:
            java.lang.Object[] r1 = r10.f4297c
            int r2 = r10.f4298d
            s1.k.x0(r1, r0, r2)
            int r0 = r10.f4298d
            int r0 = j.F.c(r0)
            int r1 = r10.f4299e
            int r0 = r0 - r1
            r10.f4300f = r0
            return
    }

    public final boolean b(int r19) {
            r18 = this;
            r0 = r18
            int r1 = java.lang.Integer.hashCode(r19)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f4298d
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f4295a
            int r7 = r1 >> 3
            r8 = r1 & 7
            int r8 = r8 << 3
            r9 = r6[r7]
            long r9 = r9 >>> r8
            r11 = 1
            int r7 = r7 + r11
            r12 = r6[r7]
            int r6 = 64 - r8
            long r6 = r12 << r6
            long r12 = (long) r8
            long r12 = -r12
            r8 = 63
            long r12 = r12 >> r8
            long r6 = r6 & r12
            long r6 = r6 | r9
            long r8 = (long) r2
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r8 = r8 * r12
            long r8 = r8 ^ r6
            long r12 = r8 - r12
            long r8 = ~r8
            long r8 = r8 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
        L42:
            r14 = 0
            int r10 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r10 == 0) goto L60
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            int[] r14 = r0.f4296b
            r14 = r14[r10]
            r15 = r19
            if (r14 != r15) goto L59
            goto L6a
        L59:
            r16 = 1
            long r16 = r8 - r16
            long r8 = r8 & r16
            goto L42
        L60:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L6e
            r10 = -1
        L6a:
            if (r10 < 0) goto L6d
            r4 = r11
        L6d:
            return r4
        L6e:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
    }

    public final boolean c(int r19) {
            r18 = this;
            r0 = r18
            int r1 = java.lang.Integer.hashCode(r19)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f4298d
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f4295a
            int r7 = r1 >> 3
            r8 = r1 & 7
            int r8 = r8 << 3
            r9 = r6[r7]
            long r9 = r9 >>> r8
            r11 = 1
            int r7 = r7 + r11
            r12 = r6[r7]
            int r6 = 64 - r8
            long r6 = r12 << r6
            long r12 = (long) r8
            long r12 = -r12
            r8 = 63
            long r12 = r12 >> r8
            long r6 = r6 & r12
            long r6 = r6 | r9
            long r8 = (long) r2
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r8 = r8 * r12
            long r8 = r8 ^ r6
            long r12 = r8 - r12
            long r8 = ~r8
            long r8 = r8 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
        L42:
            r14 = 0
            int r10 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r10 == 0) goto L60
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            int[] r14 = r0.f4296b
            r14 = r14[r10]
            r15 = r19
            if (r14 != r15) goto L59
            goto L6a
        L59:
            r16 = 1
            long r16 = r8 - r16
            long r8 = r8 & r16
            goto L42
        L60:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L6e
            r10 = -1
        L6a:
            if (r10 < 0) goto L6d
            r4 = r11
        L6d:
            return r4
        L6e:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
    }

    public final int d(int r10) {
            r9 = this;
            int r0 = r9.f4298d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4295a
            int r3 = r10 >> 3
            r4 = r10 & 7
            int r4 = r4 << 3
            r5 = r2[r3]
            long r5 = r5 >>> r4
            int r3 = r3 + 1
            r7 = r2[r3]
            int r2 = 64 - r4
            long r2 = r7 << r2
            long r7 = (long) r4
            long r7 = -r7
            r4 = 63
            long r7 = r7 >> r4
            long r2 = r2 & r7
            long r2 = r2 | r5
            long r4 = ~r2
            r6 = 7
            long r4 = r4 << r6
            long r2 = r2 & r4
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r4
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L37
            int r1 = java.lang.Long.numberOfTrailingZeros(r2)
            int r1 = r1 >> 3
            int r10 = r10 + r1
            r10 = r10 & r0
            return r10
        L37:
            int r1 = r1 + 8
            int r10 = r10 + r1
            r10 = r10 & r0
            goto L4
    }

    public final java.lang.Object e(int r14) {
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f4298d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f4295a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f4296b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6d
            r10 = -1
        L64:
            if (r10 < 0) goto L6b
            java.lang.Object[] r14 = r13.f4297c
            r14 = r14[r10]
            goto L6c
        L6b:
            r14 = 0
        L6c:
            return r14
        L6d:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }

    public final boolean equals(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.r
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.r r1 = (j.r) r1
            int r3 = r1.f4299e
            int r5 = r0.f4299e
            if (r3 == r5) goto L17
            return r4
        L17:
            int[] r3 = r0.f4296b
            java.lang.Object[] r5 = r0.f4297c
            long[] r6 = r0.f4295a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L74
            r8 = r4
        L23:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L6f
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3d:
            if (r13 >= r11) goto L6d
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L69
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            if (r14 != 0) goto L5e
            java.lang.Object r14 = r1.e(r15)
            if (r14 != 0) goto L5d
            boolean r14 = r1.c(r15)
            if (r14 != 0) goto L69
        L5d:
            return r4
        L5e:
            java.lang.Object r15 = r1.e(r15)
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L69
            return r4
        L69:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L3d
        L6d:
            if (r11 != r12) goto L74
        L6f:
            if (r8 == r7) goto L74
            int r8 = r8 + 1
            goto L23
        L74:
            return r2
    }

    public final void f(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = j.F.e(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f4298d = r10
            if (r10 != 0) goto L14
            long[] r0 = j.F.f4243a
            goto L1f
        L14:
            int r0 = r10 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            s1.k.y0(r0)
        L1f:
            r9.f4295a = r0
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r0[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r7 = ~r5
            long r2 = r3 & r7
            long r2 = r2 | r5
            r0[r1] = r2
            int r0 = r9.f4298d
            int r0 = j.F.c(r0)
            int r1 = r9.f4299e
            int r0 = r0 - r1
            r9.f4300f = r0
            int[] r0 = new int[r10]
            r9.f4296b = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f4297c = r10
            return
    }

    public final java.lang.Object g(int r14) {
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f4298d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f4295a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r9 = r4[r5]
            int r4 = 64 - r6
            long r4 = r9 << r4
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3f:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5a
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f4296b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            goto L64
        L54:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3f
        L5a:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L97
            r10 = -1
        L64:
            r14 = 0
            if (r10 < 0) goto L96
            int r0 = r13.f4299e
            int r0 = r0 + (-1)
            r13.f4299e = r0
            long[] r0 = r13.f4295a
            int r1 = r13.f4298d
            int r2 = r10 >> 3
            r3 = r10 & 7
            int r3 = r3 << 3
            r4 = r0[r2]
            r6 = 255(0xff, double:1.26E-321)
            long r6 = r6 << r3
            long r6 = ~r6
            long r4 = r4 & r6
            r6 = 254(0xfe, double:1.255E-321)
            long r6 = r6 << r3
            long r3 = r4 | r6
            r0[r2] = r3
            int r2 = r10 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r0[r1] = r3
            java.lang.Object[] r0 = r13.f4297c
            r1 = r0[r10]
            r0[r10] = r14
            return r1
        L96:
            return r14
        L97:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }

    public final void h(int r38, java.lang.Object r39) {
            r37 = this;
            r0 = r37
            r1 = r38
            int r2 = java.lang.Integer.hashCode(r38)
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r2 = r2 * r3
            int r4 = r2 << 16
            r2 = r2 ^ r4
            int r4 = r2 >>> 7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f4298d
            r6 = r4 & r5
            r8 = 0
        L18:
            long[] r9 = r0.f4295a
            int r10 = r6 >> 3
            r11 = r6 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            r14 = 1
            int r10 = r10 + r14
            r15 = r9[r10]
            int r9 = 64 - r11
            long r9 = r15 << r9
            r16 = r8
            long r7 = (long) r11
            long r7 = -r7
            r11 = 63
            long r7 = r7 >> r11
            long r7 = r7 & r9
            long r7 = r7 | r12
            long r9 = (long) r2
            r11 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r17 = r9 * r11
            long r14 = r7 ^ r17
            long r11 = r14 - r11
            long r14 = ~r14
            long r11 = r11 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r14
        L48:
            r17 = 0
            int r20 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r20 == 0) goto L68
            int r17 = java.lang.Long.numberOfTrailingZeros(r11)
            int r17 = r17 >> 3
            int r17 = r6 + r17
            r17 = r17 & r5
            int[] r13 = r0.f4296b
            r13 = r13[r17]
            if (r13 != r1) goto L61
            r1 = r0
            goto L29d
        L61:
            r17 = 1
            long r17 = r11 - r17
            long r11 = r11 & r17
            goto L48
        L68:
            long r11 = ~r7
            r13 = 6
            long r11 = r11 << r13
            long r7 = r7 & r11
            long r7 = r7 & r14
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            r8 = 8
            if (r7 == 0) goto L2a6
            int r2 = r0.d(r4)
            int r5 = r0.f4300f
            r6 = 128(0x80, double:6.3E-322)
            r11 = 255(0xff, double:1.26E-321)
            if (r5 != 0) goto L91
            long[] r5 = r0.f4295a
            int r13 = r2 >> 3
            r13 = r5[r13]
            r5 = r2 & 7
            int r5 = r5 << 3
            long r13 = r13 >> r5
            long r13 = r13 & r11
            r16 = 254(0xfe, double:1.255E-321)
            int r5 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r5 != 0) goto L98
        L91:
            r1 = r0
            r21 = r9
            r19 = 0
            goto L263
        L98:
            int r2 = r0.f4298d
            if (r2 <= r8) goto L1d9
            int r5 = r0.f4299e
            long r13 = (long) r5
            r21 = 32
            long r13 = r13 * r21
            r21 = r9
            long r8 = (long) r2
            r23 = 25
            long r8 = r8 * r23
            r23 = -9223372036854775808
            long r13 = r13 ^ r23
            long r8 = r8 ^ r23
            int r2 = java.lang.Long.compare(r13, r8)
            if (r2 > 0) goto L1d5
            long[] r2 = r0.f4295a
            int r5 = r0.f4298d
            int[] r8 = r0.f4296b
            java.lang.Object[] r9 = r0.f4297c
            j.F.a(r2, r5)
            r13 = -1
            r15 = 0
        Lc3:
            if (r15 == r5) goto L1c5
            int r18 = r15 >> 3
            r25 = r2[r18]
            r27 = r15 & 7
            int r27 = r27 << 3
            long r25 = r25 >> r27
            long r25 = r25 & r11
            int r28 = (r25 > r6 ? 1 : (r25 == r6 ? 0 : -1))
            if (r28 != 0) goto Ldd
            int r13 = r15 + 1
            r36 = r15
            r15 = r13
            r13 = r36
            goto Lc3
        Ldd:
            int r25 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r25 == 0) goto Le4
            int r15 = r15 + 1
            goto Lc3
        Le4:
            r25 = r8[r15]
            int r25 = java.lang.Integer.hashCode(r25)
            int r25 = r25 * r3
            int r26 = r25 << 16
            r25 = r25 ^ r26
            int r10 = r25 >>> 7
            int r28 = r0.d(r10)
            r10 = r10 & r5
            int r29 = r28 - r10
            r29 = r29 & r5
            r26 = 8
            int r3 = r29 / 8
            int r10 = r15 - r10
            r10 = r10 & r5
            int r10 = r10 / 8
            r30 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r3 != r10) goto L135
            r3 = r25 & 127(0x7f, float:1.78E-43)
            r26 = r15
            long r14 = (long) r3
            r32 = r2[r18]
            long r6 = r11 << r27
            long r6 = ~r6
            long r6 = r32 & r6
            long r14 = r14 << r27
            long r6 = r6 | r14
            r2[r18] = r6
            int r3 = r2.length
            r6 = 1
            int r3 = r3 - r6
            r14 = r13
            r6 = 0
            r18 = r2[r6]
            r6 = r26
            long r18 = r18 & r30
            long r18 = r18 | r23
            r2[r3] = r18
            int r3 = r6 + 1
            r15 = r3
            r13 = r14
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
        L132:
            r6 = 128(0x80, double:6.3E-322)
            goto Lc3
        L135:
            r14 = r13
            r6 = r15
            int r3 = r28 >> 3
            r19 = r2[r3]
            r7 = r28 & 7
            int r7 = r7 << 3
            long r32 = r19 >> r7
            long r32 = r32 & r11
            r34 = 128(0x80, double:6.3E-322)
            int r26 = (r32 > r34 ? 1 : (r32 == r34 ? 0 : -1))
            if (r26 != 0) goto L176
            r14 = r25 & 127(0x7f, float:1.78E-43)
            long r13 = (long) r14
            long r0 = r11 << r7
            long r0 = ~r0
            long r0 = r19 & r0
            long r13 = r13 << r7
            long r0 = r0 | r13
            r2[r3] = r0
            r0 = r2[r18]
            long r13 = r11 << r27
            long r13 = ~r13
            long r0 = r0 & r13
            r13 = 128(0x80, double:6.3E-322)
            long r19 = r13 << r27
            long r0 = r0 | r19
            r2[r18] = r0
            r0 = r8[r6]
            r8[r28] = r0
            r0 = 0
            r8[r6] = r0
            r0 = r9[r6]
            r9[r28] = r0
            r0 = 0
            r9[r6] = r0
            r1 = r6
            r18 = r9
            r0 = -1
            goto L1aa
        L176:
            r0 = r25 & 127(0x7f, float:1.78E-43)
            long r0 = (long) r0
            r18 = r9
            long r9 = r11 << r7
            long r9 = ~r9
            long r9 = r19 & r9
            long r0 = r0 << r7
            long r0 = r0 | r9
            r2[r3] = r0
            r0 = -1
            if (r14 != r0) goto L18e
            int r1 = r6 + 1
            int r13 = j.F.b(r2, r1, r5)
            goto L18f
        L18e:
            r13 = r14
        L18f:
            r1 = r8[r28]
            r8[r13] = r1
            r1 = r8[r6]
            r8[r28] = r1
            r1 = r8[r13]
            r8[r6] = r1
            r1 = r18[r28]
            r18[r13] = r1
            r1 = r18[r6]
            r18[r28] = r1
            r1 = r18[r13]
            r18[r6] = r1
            int r1 = r6 + (-1)
            r6 = r13
        L1aa:
            int r3 = r2.length
            r7 = 1
            int r3 = r3 - r7
            r19 = 0
            r9 = r2[r19]
            long r9 = r9 & r30
            long r9 = r9 | r23
            r2[r3] = r9
            int r15 = r1 + 1
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            r0 = r37
            r1 = r38
            r13 = r6
            r9 = r18
            goto L132
        L1c5:
            r1 = r0
            r19 = 0
            int r0 = r1.f4298d
            int r0 = j.F.c(r0)
            int r2 = r1.f4299e
            int r0 = r0 - r2
            r1.f4300f = r0
            goto L25c
        L1d5:
            r1 = r0
        L1d6:
            r19 = 0
            goto L1dd
        L1d9:
            r1 = r0
            r21 = r9
            goto L1d6
        L1dd:
            int r0 = r1.f4298d
            int r0 = j.F.d(r0)
            long[] r2 = r1.f4295a
            int[] r3 = r1.f4296b
            java.lang.Object[] r5 = r1.f4297c
            int r6 = r1.f4298d
            r1.f(r0)
            long[] r0 = r1.f4295a
            int[] r7 = r1.f4296b
            java.lang.Object[] r8 = r1.f4297c
            int r9 = r1.f4298d
            r10 = r19
        L1f8:
            if (r10 >= r6) goto L25c
            int r14 = r10 >> 3
            r14 = r2[r14]
            r16 = r10 & 7
            int r16 = r16 << 3
            long r14 = r14 >> r16
            long r14 = r14 & r11
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L24c
            r14 = r3[r10]
            int r15 = java.lang.Integer.hashCode(r14)
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r15 = r15 * r17
            int r16 = r15 << 16
            r15 = r15 ^ r16
            int r13 = r15 >>> 7
            int r13 = r1.d(r13)
            r15 = r15 & 127(0x7f, float:1.78E-43)
            long r11 = (long) r15
            int r15 = r13 >> 3
            r16 = r13 & 7
            int r16 = r16 << 3
            r25 = r0[r15]
            r18 = r2
            r27 = r3
            r23 = 255(0xff, double:1.26E-321)
            long r2 = r23 << r16
            long r2 = ~r2
            long r2 = r25 & r2
            long r11 = r11 << r16
            long r2 = r2 | r11
            r0[r15] = r2
            int r11 = r13 + (-7)
            r11 = r11 & r9
            r12 = r9 & 7
            int r11 = r11 + r12
            int r11 = r11 >> 3
            r0[r11] = r2
            r7[r13] = r14
            r2 = r5[r10]
            r8[r13] = r2
            goto L253
        L24c:
            r18 = r2
            r27 = r3
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
        L253:
            int r10 = r10 + 1
            r2 = r18
            r3 = r27
            r11 = 255(0xff, double:1.26E-321)
            goto L1f8
        L25c:
            int r0 = r1.d(r4)
            r17 = r0
            goto L265
        L263:
            r17 = r2
        L265:
            int r0 = r1.f4299e
            r2 = 1
            int r0 = r0 + r2
            r1.f4299e = r0
            int r0 = r1.f4300f
            long[] r3 = r1.f4295a
            int r4 = r17 >> 3
            r5 = r3[r4]
            r7 = r17 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            r10 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r10
            r12 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 != 0) goto L283
            goto L285
        L283:
            r2 = r19
        L285:
            int r0 = r0 - r2
            r1.f4300f = r0
            int r0 = r1.f4298d
            long r8 = r10 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r21 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r2 = r17 + (-7)
            r2 = r2 & r0
            r0 = r0 & 7
            int r2 = r2 + r0
            int r0 = r2 >> 3
            r3[r0] = r5
        L29d:
            int[] r0 = r1.f4296b
            r0[r17] = r38
            java.lang.Object[] r0 = r1.f4297c
            r0[r17] = r39
            return
        L2a6:
            r1 = r0
            r17 = r3
            r0 = r8
            r19 = 0
            int r8 = r16 + 8
            int r6 = r6 + r8
            r6 = r6 & r5
            r0 = r1
            r1 = r38
            goto L18
    }

    public final int hashCode() {
            r17 = this;
            r0 = r17
            int[] r1 = r0.f4296b
            java.lang.Object[] r2 = r0.f4297c
            long[] r3 = r0.f4295a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L56
            r6 = r5
            r7 = r6
        L10:
            r8 = r3[r6]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L50
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L2a:
            if (r12 >= r10) goto L4e
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4a
            int r13 = r6 << 3
            int r13 = r13 + r12
            r14 = r1[r13]
            r13 = r2[r13]
            int r14 = java.lang.Integer.hashCode(r14)
            if (r13 == 0) goto L47
            int r13 = r13.hashCode()
            goto L48
        L47:
            r13 = r5
        L48:
            r13 = r13 ^ r14
            int r7 = r7 + r13
        L4a:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2a
        L4e:
            if (r10 != r11) goto L57
        L50:
            if (r6 == r4) goto L55
            int r6 = r6 + 1
            goto L10
        L55:
            r5 = r7
        L56:
            r7 = r5
        L57:
            return r7
    }

    public final java.lang.String toString() {
            r18 = this;
            r0 = r18
            int r1 = r0.f4299e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            int[] r2 = r0.f4296b
            java.lang.Object[] r3 = r0.f4297c
            long[] r4 = r0.f4295a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L6f
            r6 = 0
            r7 = r6
            r8 = r7
        L1e:
            r9 = r4[r7]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L6a
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r6
        L38:
            if (r13 >= r11) goto L68
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L64
            int r14 = r7 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            if (r14 != r0) goto L56
            java.lang.String r14 = "(this)"
        L56:
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f4299e
            if (r8 >= r14) goto L64
            java.lang.String r14 = ", "
            r1.append(r14)
        L64:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L68:
            if (r11 != r12) goto L6f
        L6a:
            if (r7 == r5) goto L6f
            int r7 = r7 + 1
            goto L1e
        L6f:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "s.append('}').toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
