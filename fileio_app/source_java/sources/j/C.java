package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4236a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object[] f4237b;

    /* renamed from: c  reason: collision with root package name */
    public int f4238c;

    /* renamed from: d  reason: collision with root package name */
    public int f4239d;

    /* renamed from: e  reason: collision with root package name */
    public int f4240e;

    public /* synthetic */ C() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public C(int r2) {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4236a = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4237b = r0
            if (r2 < 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1a
            int r2 = j.F.f(r2)
            r1.f(r2)
            return
        L1a:
            java.lang.String r2 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final boolean a(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f4239d
            int r1 = r3.d(r4)
            java.lang.Object[] r2 = r3.f4237b
            r2[r1] = r4
            int r4 = r3.f4239d
            if (r4 == r0) goto L10
            r4 = 1
            goto L11
        L10:
            r4 = 0
        L11:
            return r4
    }

    public final void b() {
            r10 = this;
            r0 = 0
            r10.f4239d = r0
            long[] r1 = r10.f4236a
            long[] r2 = j.F.f4243a
            if (r1 == r2) goto L20
            s1.k.y0(r1)
            long[] r1 = r10.f4236a
            int r2 = r10.f4238c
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
            java.lang.Object[] r1 = r10.f4237b
            int r2 = r10.f4238c
            s1.k.x0(r1, r0, r2)
            int r0 = r10.f4238c
            int r0 = j.F.c(r0)
            int r1 = r10.f4239d
            int r0 = r0 - r1
            r10.f4240e = r0
            return
    }

    public final boolean c(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r18.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f4238c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f4236a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f4237b
            r15 = r15[r11]
            boolean r15 = D1.i.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L75
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            return r2
        L75:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
    }

    public final int d(java.lang.Object r37) {
            r36 = this;
            r0 = r36
            r1 = r37
            if (r1 == 0) goto Lb
            int r3 = r37.hashCode()
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r5 = r3 << 16
            r3 = r3 ^ r5
            int r5 = r3 >>> 7
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r6 = r0.f4238c
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f4236a
            int r10 = r7 >> 3
            r11 = r7 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            r14 = 1
            int r10 = r10 + r14
            r15 = r9[r10]
            int r9 = 64 - r11
            long r9 = r15 << r9
            long r14 = (long) r11
            long r14 = -r14
            r11 = 63
            long r14 = r14 >> r11
            long r9 = r9 & r14
            long r9 = r9 | r12
            long r11 = (long) r3
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r17 = r11 * r13
            r19 = r3
            long r2 = r9 ^ r17
            long r13 = r2 - r13
            long r2 = ~r2
            long r2 = r2 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r13
        L4c:
            r17 = 0
            int r20 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r20 == 0) goto L6e
            int r17 = java.lang.Long.numberOfTrailingZeros(r2)
            int r17 = r17 >> 3
            int r17 = r7 + r17
            r17 = r17 & r6
            java.lang.Object[] r15 = r0.f4237b
            r15 = r15[r17]
            boolean r15 = D1.i.a(r15, r1)
            if (r15 == 0) goto L67
            return r17
        L67:
            r17 = 1
            long r17 = r2 - r17
            long r2 = r2 & r17
            goto L4c
        L6e:
            long r2 = ~r9
            r15 = 6
            long r2 = r2 << r15
            long r2 = r2 & r9
            long r2 = r2 & r13
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            r3 = 8
            if (r2 == 0) goto L269
            int r1 = r0.e(r5)
            int r2 = r0.f4240e
            r6 = 128(0x80, double:6.3E-322)
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L97
            long[] r2 = r0.f4236a
            int r10 = r1 >> 3
            r13 = r2[r10]
            r2 = r1 & 7
            int r2 = r2 << 3
            long r13 = r13 >> r2
            long r13 = r13 & r8
            r17 = 254(0xfe, double:1.255E-321)
            int r2 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r2 != 0) goto L9d
        L97:
            r33 = r11
            r20 = 0
            goto L230
        L9d:
            int r1 = r0.f4238c
            if (r1 <= r3) goto L1bc
            int r2 = r0.f4239d
            long r13 = (long) r2
            r21 = 32
            long r13 = r13 * r21
            long r1 = (long) r1
            r21 = 25
            long r1 = r1 * r21
            r21 = -9223372036854775808
            long r13 = r13 ^ r21
            long r1 = r1 ^ r21
            int r1 = java.lang.Long.compare(r13, r1)
            if (r1 > 0) goto L1bc
            long[] r1 = r0.f4236a
            int r2 = r0.f4238c
            java.lang.Object[] r10 = r0.f4237b
            j.F.a(r1, r2)
            r14 = 0
            r15 = -1
        Lc4:
            if (r14 == r2) goto L1ab
            int r19 = r14 >> 3
            r23 = r1[r19]
            r25 = r14 & 7
            int r25 = r25 << 3
            long r23 = r23 >> r25
            long r23 = r23 & r8
            int r26 = (r23 > r6 ? 1 : (r23 == r6 ? 0 : -1))
            if (r26 != 0) goto Lde
            int r15 = r14 + 1
            r35 = r15
            r15 = r14
            r14 = r35
            goto Lc4
        Lde:
            int r23 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r23 == 0) goto Le5
            int r14 = r14 + 1
            goto Lc4
        Le5:
            r23 = r10[r14]
            if (r23 == 0) goto Lee
            int r23 = r23.hashCode()
            goto Lf0
        Lee:
            r23 = 0
        Lf0:
            int r23 = r23 * r4
            int r24 = r23 << 16
            r23 = r23 ^ r24
            int r4 = r23 >>> 7
            int r26 = r0.e(r4)
            r4 = r4 & r2
            int r27 = r26 - r4
            r27 = r27 & r2
            int r13 = r27 / 8
            int r4 = r14 - r4
            r4 = r4 & r2
            int r4 = r4 / r3
            r27 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r13 != r4) goto L134
            r4 = r23 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r4
            r29 = r1[r19]
            long r6 = r8 << r25
            long r6 = ~r6
            long r6 = r29 & r6
            long r3 = r3 << r25
            long r3 = r3 | r6
            r1[r19] = r3
            int r3 = r1.length
            r4 = 1
            int r3 = r3 - r4
            r4 = 0
            r6 = r1[r4]
            r4 = r15
            long r6 = r6 & r27
            long r6 = r6 | r21
            r1[r3] = r6
            int r14 = r14 + 1
        L12c:
            r3 = 8
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            r6 = 128(0x80, double:6.3E-322)
            goto Lc4
        L134:
            r4 = r15
            int r3 = r26 >> 3
            r6 = r1[r3]
            r20 = r26 & 7
            int r20 = r20 << 3
            long r29 = r6 >> r20
            long r29 = r29 & r8
            r31 = 128(0x80, double:6.3E-322)
            int r29 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r29 != 0) goto L16f
            r4 = r23 & 127(0x7f, float:1.78E-43)
            r30 = r14
            long r13 = (long) r4
            r33 = r11
            long r11 = r8 << r20
            long r11 = ~r11
            long r6 = r6 & r11
            long r11 = r13 << r20
            long r6 = r6 | r11
            r1[r3] = r6
            r3 = r1[r19]
            long r6 = r8 << r25
            long r6 = ~r6
            long r3 = r3 & r6
            r6 = 128(0x80, double:6.3E-322)
            long r11 = r6 << r25
            long r3 = r3 | r11
            r1[r19] = r3
            r3 = r10[r30]
            r10[r26] = r3
            r3 = 0
            r10[r30] = r3
            r14 = r30
            r3 = -1
            goto L198
        L16f:
            r33 = r11
            r30 = r14
            r11 = r23 & 127(0x7f, float:1.78E-43)
            long r11 = (long) r11
            long r13 = r8 << r20
            long r13 = ~r13
            long r6 = r6 & r13
            long r11 = r11 << r20
            long r6 = r6 | r11
            r1[r3] = r6
            r3 = -1
            if (r4 != r3) goto L188
            int r14 = r30 + 1
            int r4 = j.F.b(r1, r14, r2)
        L188:
            r6 = r10[r26]
            r10[r4] = r6
            r6 = r10[r30]
            r10[r26] = r6
            r6 = r10[r4]
            r10[r30] = r6
            int r14 = r30 + (-1)
            r30 = r4
        L198:
            int r4 = r1.length
            r6 = 1
            int r4 = r4 - r6
            r20 = 0
            r11 = r1[r20]
            long r11 = r11 & r27
            long r11 = r11 | r21
            r1[r4] = r11
            int r14 = r14 + r6
            r15 = r30
            r11 = r33
            goto L12c
        L1ab:
            r33 = r11
            r20 = 0
            int r1 = r0.f4238c
            int r1 = j.F.c(r1)
            int r2 = r0.f4239d
            int r1 = r1 - r2
            r0.f4240e = r1
            goto L22c
        L1bc:
            r33 = r11
            r20 = 0
            int r1 = r0.f4238c
            int r1 = j.F.d(r1)
            long[] r2 = r0.f4236a
            java.lang.Object[] r3 = r0.f4237b
            int r4 = r0.f4238c
            r0.f(r1)
            long[] r1 = r0.f4236a
            java.lang.Object[] r6 = r0.f4237b
            int r7 = r0.f4238c
            r10 = r20
        L1d7:
            if (r10 >= r4) goto L22c
            int r11 = r10 >> 3
            r11 = r2[r11]
            r13 = r10 & 7
            int r13 = r13 << 3
            long r11 = r11 >> r13
            long r11 = r11 & r8
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L227
            r11 = r3[r10]
            if (r11 == 0) goto L1f5
            int r12 = r11.hashCode()
        L1f1:
            r13 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L1f8
        L1f5:
            r12 = r20
            goto L1f1
        L1f8:
            int r12 = r12 * r13
            int r14 = r12 << 16
            r12 = r12 ^ r14
            int r14 = r12 >>> 7
            int r14 = r0.e(r14)
            r12 = r12 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r12
            int r12 = r14 >> 3
            r15 = r14 & 7
            int r15 = r15 << 3
            r21 = r1[r12]
            r37 = r14
            r17 = 255(0xff, double:1.26E-321)
            long r13 = r17 << r15
            long r13 = ~r13
            long r13 = r21 & r13
            long r8 = r8 << r15
            long r8 = r8 | r13
            r1[r12] = r8
            int r14 = r37 + (-7)
            r12 = r14 & r7
            r13 = r7 & 7
            int r12 = r12 + r13
            int r12 = r12 >> 3
            r1[r12] = r8
            r6[r37] = r11
        L227:
            int r10 = r10 + 1
            r8 = 255(0xff, double:1.26E-321)
            goto L1d7
        L22c:
            int r1 = r0.e(r5)
        L230:
            int r2 = r0.f4239d
            r3 = 1
            int r2 = r2 + r3
            r0.f4239d = r2
            int r2 = r0.f4240e
            long[] r4 = r0.f4236a
            int r5 = r1 >> 3
            r6 = r4[r5]
            r8 = r1 & 7
            int r8 = r8 << 3
            long r9 = r6 >> r8
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L24e
            goto L250
        L24e:
            r3 = r20
        L250:
            int r2 = r2 - r3
            r0.f4240e = r2
            int r2 = r0.f4238c
            long r9 = r11 << r8
            long r9 = ~r9
            long r6 = r6 & r9
            long r8 = r33 << r8
            long r6 = r6 | r8
            r4[r5] = r6
            int r3 = r1 + (-7)
            r3 = r3 & r2
            r2 = r2 & 7
            int r3 = r3 + r2
            int r2 = r3 >> 3
            r4[r2] = r6
            return r1
        L269:
            r2 = r3
            r20 = 0
            int r8 = r8 + r2
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L1c
    }

    public final int e(int r10) {
            r9 = this;
            int r0 = r9.f4238c
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4236a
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

    public final boolean equals(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.C
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.C r1 = (j.C) r1
            int r3 = r1.f4239d
            int r5 = r0.f4239d
            if (r3 == r5) goto L17
            return r4
        L17:
            java.lang.Object[] r3 = r0.f4237b
            long[] r5 = r0.f4236a
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L5d
            r7 = r4
        L21:
            r8 = r5[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L58
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L3b:
            if (r12 >= r10) goto L56
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L52
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            boolean r13 = r1.c(r13)
            if (r13 != 0) goto L52
            return r4
        L52:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3b
        L56:
            if (r10 != r11) goto L5d
        L58:
            if (r7 == r6) goto L5d
            int r7 = r7 + 1
            goto L21
        L5d:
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
            r9.f4238c = r10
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
            r9.f4236a = r0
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
            int r0 = r9.f4238c
            int r0 = j.F.c(r0)
            int r1 = r9.f4239d
            int r0 = r0 - r1
            r9.f4240e = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f4237b = r10
            return
    }

    public final boolean g() {
            r1 = this;
            int r0 = r1.f4239d
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean h() {
            r1 = this;
            int r0 = r1.f4239d
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int hashCode() {
            r15 = this;
            java.lang.Object[] r0 = r15.f4237b
            long[] r1 = r15.f4236a
            int r2 = r1.length
            int r2 = r2 + (-2)
            r3 = 0
            if (r2 < 0) goto L4b
            r4 = r3
            r5 = r4
        Lc:
            r6 = r1[r4]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L45
            int r8 = r4 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r3
        L26:
            if (r10 >= r8) goto L43
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L3f
            int r11 = r4 << 3
            int r11 = r11 + r10
            r11 = r0[r11]
            if (r11 == 0) goto L3d
            int r11 = r11.hashCode()
            goto L3e
        L3d:
            r11 = r3
        L3e:
            int r5 = r5 + r11
        L3f:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L26
        L43:
            if (r8 != r9) goto L4c
        L45:
            if (r4 == r2) goto L4a
            int r4 = r4 + 1
            goto Lc
        L4a:
            r3 = r5
        L4b:
            r5 = r3
        L4c:
            return r5
    }

    public final void i(j.C r14) {
            r13 = this;
            java.lang.String r0 = "elements"
            D1.i.e(r14, r0)
            java.lang.Object[] r0 = r14.f4237b
            long[] r14 = r14.f4236a
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L4d
            r2 = 0
            r3 = r2
        L10:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L48
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2a:
            if (r8 >= r6) goto L46
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L42
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            int r10 = r13.d(r9)
            java.lang.Object[] r11 = r13.f4237b
            r11[r10] = r9
        L42:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2a
        L46:
            if (r6 != r7) goto L4d
        L48:
            if (r3 == r1) goto L4d
            int r3 = r3 + 1
            goto L10
        L4d:
            return
    }

    public final boolean j(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r18.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f4238c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f4236a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r13 = r7[r8]
            int r7 = 64 - r9
            long r7 = r13 << r7
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L48:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L67
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f4237b
            r15 = r15[r11]
            boolean r15 = D1.i.a(r15, r1)
            if (r15 == 0) goto L61
            goto L71
        L61:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L48
        L67:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L7a
            r11 = -1
        L71:
            if (r11 < 0) goto L74
            r2 = r12
        L74:
            if (r2 == 0) goto L79
            r0.k(r11)
        L79:
            return r2
        L7a:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
    }

    public final void k(int r9) {
            r8 = this;
            int r0 = r8.f4239d
            int r0 = r0 + (-1)
            r8.f4239d = r0
            long[] r0 = r8.f4236a
            int r1 = r8.f4238c
            int r2 = r9 >> 3
            r3 = r9 & 7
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
            int r2 = r9 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r0[r1] = r3
            java.lang.Object[] r0 = r8.f4237b
            r1 = 0
            r0[r9] = r1
            return
    }

    public final java.lang.String toString() {
            r17 = this;
            r0 = r17
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "["
            r1.append(r2)
            java.lang.Object[] r2 = r0.f4237b
            long[] r3 = r0.f4236a
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L6b
            r5 = 0
            r6 = r5
            r7 = r6
        L18:
            r8 = r3[r6]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L66
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L32:
            if (r12 >= r10) goto L64
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L60
            int r13 = r6 << 3
            int r13 = r13 + r12
            r13 = r2[r13]
            r14 = -1
            if (r7 != r14) goto L4b
            java.lang.String r2 = "..."
            r1.append(r2)
            goto L70
        L4b:
            if (r7 == 0) goto L52
            java.lang.String r14 = ", "
            r1.append(r14)
        L52:
            if (r13 != r0) goto L57
            java.lang.String r13 = "(this)"
            goto L5b
        L57:
            java.lang.String r13 = java.lang.String.valueOf(r13)
        L5b:
            r1.append(r13)
            int r7 = r7 + 1
        L60:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L32
        L64:
            if (r10 != r11) goto L6b
        L66:
            if (r6 == r4) goto L6b
            int r6 = r6 + 1
            goto L18
        L6b:
            java.lang.String r2 = "]"
            r1.append(r2)
        L70:
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
