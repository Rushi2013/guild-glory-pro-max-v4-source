package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4306a;

    /* renamed from: b  reason: collision with root package name */
    public long[] f4307b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object[] f4308c;

    /* renamed from: d  reason: collision with root package name */
    public int f4309d;

    /* renamed from: e  reason: collision with root package name */
    public int f4310e;

    /* renamed from: f  reason: collision with root package name */
    public int f4311f;

    public final int a(int r10) {
            r9 = this;
            int r0 = r9.f4309d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4306a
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

    public final java.lang.Object b(long r16) {
            r15 = this;
            r0 = r15
            int r1 = java.lang.Long.hashCode(r16)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f4309d
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
        L14:
            long[] r5 = r0.f4306a
            int r6 = r1 >> 3
            r7 = r1 & 7
            int r7 = r7 << 3
            r8 = r5[r6]
            long r8 = r8 >>> r7
            int r6 = r6 + 1
            r10 = r5[r6]
            int r5 = 64 - r7
            long r5 = r10 << r5
            long r10 = (long) r7
            long r10 = -r10
            r7 = 63
            long r10 = r10 >> r7
            long r5 = r5 & r10
            long r5 = r5 | r8
            long r7 = (long) r2
            r9 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r9
            long r7 = r7 ^ r5
            long r9 = r7 - r9
            long r7 = ~r7
            long r7 = r7 & r9
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
        L40:
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r13 == 0) goto L5d
            int r11 = java.lang.Long.numberOfTrailingZeros(r7)
            int r11 = r11 >> 3
            int r11 = r11 + r1
            r11 = r11 & r3
            long[] r12 = r0.f4307b
            r13 = r12[r11]
            int r12 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r12 != 0) goto L57
            goto L67
        L57:
            r11 = 1
            long r11 = r7 - r11
            long r7 = r7 & r11
            goto L40
        L5d:
            long r7 = ~r5
            r13 = 6
            long r7 = r7 << r13
            long r5 = r5 & r7
            long r5 = r5 & r9
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 == 0) goto L70
            r11 = -1
        L67:
            if (r11 < 0) goto L6e
            java.lang.Object[] r1 = r0.f4308c
            r1 = r1[r11]
            goto L6f
        L6e:
            r1 = 0
        L6f:
            return r1
        L70:
            int r4 = r4 + 8
            int r1 = r1 + r4
            r1 = r1 & r3
            goto L14
    }

    public final void c(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = j.F.e(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f4309d = r10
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
            r9.f4306a = r0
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
            int r0 = r9.f4309d
            int r0 = j.F.c(r0)
            int r1 = r9.f4310e
            int r0 = r0 - r1
            r9.f4311f = r0
            long[] r0 = new long[r10]
            r9.f4307b = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f4308c = r10
            return
    }

    public final void d(long r38, j.x r40) {
            r37 = this;
            r0 = r37
            int r1 = java.lang.Long.hashCode(r38)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r3 = r1 << 16
            r1 = r1 ^ r3
            int r3 = r1 >>> 7
            r1 = r1 & 127(0x7f, float:1.78E-43)
            int r4 = r0.f4309d
            r5 = r3 & r4
            r7 = 0
        L16:
            long[] r8 = r0.f4306a
            int r9 = r5 >> 3
            r10 = r5 & 7
            int r10 = r10 << 3
            r11 = r8[r9]
            long r11 = r11 >>> r10
            r13 = 1
            int r9 = r9 + r13
            r14 = r8[r9]
            int r8 = 64 - r10
            long r8 = r14 << r8
            long r14 = (long) r10
            long r14 = -r14
            r10 = 63
            long r14 = r14 >> r10
            long r8 = r8 & r14
            long r8 = r8 | r11
            long r10 = (long) r1
            r14 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r16 = r10 * r14
            r18 = r7
            long r6 = r8 ^ r16
            long r14 = r6 - r14
            long r6 = ~r6
            long r6 = r6 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r14
        L46:
            r16 = 0
            int r19 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r19 == 0) goto L67
            int r16 = java.lang.Long.numberOfTrailingZeros(r6)
            int r16 = r16 >> 3
            int r16 = r5 + r16
            r16 = r16 & r4
            long[] r12 = r0.f4307b
            r20 = r12[r16]
            int r12 = (r20 > r38 ? 1 : (r20 == r38 ? 0 : -1))
            if (r12 != 0) goto L60
            goto L291
        L60:
            r16 = 1
            long r16 = r6 - r16
            long r6 = r6 & r16
            goto L46
        L67:
            long r6 = ~r8
            r12 = 6
            long r6 = r6 << r12
            long r6 = r6 & r8
            long r6 = r6 & r14
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            r7 = 8
            if (r6 == 0) goto L29a
            int r1 = r0.a(r3)
            int r4 = r0.f4311f
            r5 = 128(0x80, double:6.3E-322)
            r8 = 255(0xff, double:1.26E-321)
            if (r4 != 0) goto L90
            long[] r4 = r0.f4306a
            int r12 = r1 >> 3
            r14 = r4[r12]
            r4 = r1 & 7
            int r4 = r4 << 3
            long r14 = r14 >> r4
            long r14 = r14 & r8
            r20 = 254(0xfe, double:1.255E-321)
            int r4 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            if (r4 != 0) goto L96
        L90:
            r26 = r10
            r19 = 0
            goto L257
        L96:
            int r1 = r0.f4309d
            if (r1 <= r7) goto L1cb
            int r4 = r0.f4310e
            long r14 = (long) r4
            r22 = 32
            long r14 = r14 * r22
            r23 = r3
            long r2 = (long) r1
            r24 = 25
            long r2 = r2 * r24
            r24 = -9223372036854775808
            long r14 = r14 ^ r24
            long r1 = r2 ^ r24
            int r1 = java.lang.Long.compare(r14, r1)
            if (r1 > 0) goto L1c8
            long[] r1 = r0.f4306a
            int r2 = r0.f4309d
            long[] r3 = r0.f4307b
            java.lang.Object[] r4 = r0.f4308c
            j.F.a(r1, r2)
            r12 = -1
            r15 = 0
        Lc1:
            if (r15 == r2) goto L1b5
            int r18 = r15 >> 3
            r26 = r1[r18]
            r28 = r15 & 7
            int r28 = r28 << 3
            long r26 = r26 >> r28
            long r26 = r26 & r8
            int r29 = (r26 > r5 ? 1 : (r26 == r5 ? 0 : -1))
            if (r29 != 0) goto Ldb
            int r12 = r15 + 1
            r36 = r15
            r15 = r12
            r12 = r36
            goto Lc1
        Ldb:
            int r26 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r26 == 0) goto Le2
            int r15 = r15 + 1
            goto Lc1
        Le2:
            r26 = r3[r15]
            int r26 = java.lang.Long.hashCode(r26)
            r22 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r26 = r26 * r22
            int r27 = r26 << 16
            r26 = r26 ^ r27
            int r14 = r26 >>> 7
            int r29 = r0.a(r14)
            r14 = r14 & r2
            int r30 = r29 - r14
            r30 = r30 & r2
            int r5 = r30 / 8
            int r6 = r15 - r14
            r6 = r6 & r2
            int r6 = r6 / r7
            r32 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r5 != r6) goto L12b
            r5 = r26 & 127(0x7f, float:1.78E-43)
            long r5 = (long) r5
            r29 = r1[r18]
            long r13 = r8 << r28
            long r13 = ~r13
            long r13 = r29 & r13
            long r5 = r5 << r28
            long r5 = r5 | r13
            r1[r18] = r5
            int r5 = r1.length
            r6 = 1
            int r5 = r5 - r6
            r6 = 0
            r13 = r1[r6]
            r6 = r12
            long r13 = r13 & r32
            long r13 = r13 | r24
            r1[r5] = r13
            int r15 = r15 + 1
            r5 = 128(0x80, double:6.3E-322)
            r13 = 1
            goto Lc1
        L12b:
            r6 = r12
            int r5 = r29 >> 3
            r13 = r1[r5]
            r19 = r29 & 7
            int r19 = r19 << 3
            long r34 = r13 >> r19
            long r34 = r34 & r8
            r30 = 128(0x80, double:6.3E-322)
            int r34 = (r34 > r30 ? 1 : (r34 == r30 ? 0 : -1))
            if (r34 != 0) goto L16b
            r6 = r26 & 127(0x7f, float:1.78E-43)
            r34 = r13
            long r12 = (long) r6
            long r6 = r8 << r19
            long r6 = ~r6
            long r6 = r34 & r6
            long r12 = r12 << r19
            long r6 = r6 | r12
            r1[r5] = r6
            r5 = r1[r18]
            long r12 = r8 << r28
            long r12 = ~r12
            long r5 = r5 & r12
            r12 = 128(0x80, double:6.3E-322)
            long r34 = r12 << r28
            long r5 = r5 | r34
            r1[r18] = r5
            r5 = r3[r15]
            r3[r29] = r5
            r3[r15] = r16
            r5 = r4[r15]
            r4[r29] = r5
            r5 = 0
            r4[r15] = r5
            r12 = r15
            r5 = -1
            goto L1a0
        L16b:
            r34 = r13
            r7 = r26 & 127(0x7f, float:1.78E-43)
            long r12 = (long) r7
            r7 = r15
            long r14 = r8 << r19
            long r14 = ~r14
            long r14 = r34 & r14
            long r12 = r12 << r19
            long r12 = r12 | r14
            r1[r5] = r12
            r5 = -1
            if (r6 != r5) goto L185
            int r15 = r7 + 1
            int r12 = j.F.b(r1, r15, r2)
            goto L186
        L185:
            r12 = r6
        L186:
            r13 = r3[r29]
            r3[r12] = r13
            r13 = r3[r7]
            r3[r29] = r13
            r13 = r3[r12]
            r3[r7] = r13
            r6 = r4[r29]
            r4[r12] = r6
            r6 = r4[r7]
            r4[r29] = r6
            r6 = r4[r12]
            r4[r7] = r6
            int r15 = r7 + (-1)
        L1a0:
            int r6 = r1.length
            r7 = 1
            int r6 = r6 - r7
            r19 = 0
            r13 = r1[r19]
            long r13 = r13 & r32
            long r13 = r13 | r24
            r1[r6] = r13
            int r15 = r15 + r7
            r13 = r7
            r5 = 128(0x80, double:6.3E-322)
            r7 = 8
            goto Lc1
        L1b5:
            r19 = 0
            int r1 = r0.f4309d
            int r1 = j.F.c(r1)
            int r2 = r0.f4310e
            int r1 = r1 - r2
            r0.f4311f = r1
        L1c2:
            r26 = r10
            r2 = r23
            goto L253
        L1c8:
            r19 = 0
            goto L1ce
        L1cb:
            r23 = r3
            goto L1c8
        L1ce:
            int r1 = r0.f4309d
            int r1 = j.F.d(r1)
            long[] r2 = r0.f4306a
            long[] r3 = r0.f4307b
            java.lang.Object[] r4 = r0.f4308c
            int r5 = r0.f4309d
            r0.c(r1)
            long[] r1 = r0.f4306a
            long[] r6 = r0.f4307b
            java.lang.Object[] r7 = r0.f4308c
            int r12 = r0.f4309d
            r13 = r19
        L1e9:
            if (r13 >= r5) goto L1c2
            int r14 = r13 >> 3
            r14 = r2[r14]
            r16 = r13 & 7
            int r16 = r16 << 3
            long r14 = r14 >> r16
            long r14 = r14 & r8
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L23f
            r14 = r3[r13]
            int r16 = java.lang.Long.hashCode(r14)
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r16 = r16 * r17
            int r18 = r16 << 16
            r16 = r16 ^ r18
            int r8 = r16 >>> 7
            int r8 = r0.a(r8)
            r9 = r16 & 127(0x7f, float:1.78E-43)
            r16 = r2
            r18 = r3
            long r2 = (long) r9
            int r9 = r8 >> 3
            r22 = r8 & 7
            int r22 = r22 << 3
            r24 = r1[r9]
            r26 = r10
            r20 = 255(0xff, double:1.26E-321)
            long r10 = r20 << r22
            long r10 = ~r10
            long r10 = r24 & r10
            long r2 = r2 << r22
            long r2 = r2 | r10
            r1[r9] = r2
            int r9 = r8 + (-7)
            r9 = r9 & r12
            r10 = r12 & 7
            int r9 = r9 + r10
            int r9 = r9 >> 3
            r1[r9] = r2
            r6[r8] = r14
            r2 = r4[r13]
            r7[r8] = r2
            goto L248
        L23f:
            r16 = r2
            r18 = r3
            r26 = r10
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
        L248:
            int r13 = r13 + 1
            r2 = r16
            r3 = r18
            r10 = r26
            r8 = 255(0xff, double:1.26E-321)
            goto L1e9
        L253:
            int r1 = r0.a(r2)
        L257:
            r16 = r1
            int r1 = r0.f4310e
            r2 = 1
            int r1 = r1 + r2
            r0.f4310e = r1
            int r1 = r0.f4311f
            long[] r3 = r0.f4306a
            int r4 = r16 >> 3
            r5 = r3[r4]
            r7 = r16 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            r10 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r10
            r12 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 != 0) goto L277
            goto L279
        L277:
            r2 = r19
        L279:
            int r1 = r1 - r2
            r0.f4311f = r1
            int r1 = r0.f4309d
            long r8 = r10 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r26 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r2 = r16 + (-7)
            r2 = r2 & r1
            r1 = r1 & 7
            int r2 = r2 + r1
            int r1 = r2 >> 3
            r3[r1] = r5
        L291:
            long[] r1 = r0.f4307b
            r1[r16] = r38
            java.lang.Object[] r1 = r0.f4308c
            r1[r16] = r40
            return
        L29a:
            r17 = r2
            r2 = r3
            r3 = r7
            r19 = 0
            int r7 = r18 + 8
            int r5 = r5 + r7
            r5 = r5 & r4
            r3 = r2
            r2 = r17
            goto L16
    }

    public final boolean equals(java.lang.Object r28) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.t
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.t r1 = (j.t) r1
            int r3 = r1.f4310e
            int r5 = r0.f4310e
            if (r3 == r5) goto L17
            return r4
        L17:
            long[] r3 = r0.f4307b
            java.lang.Object[] r5 = r0.f4308c
            long[] r6 = r0.f4306a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L14c
            r8 = r4
        L23:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r14
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 == 0) goto L14e
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
        L3c:
            if (r4 >= r11) goto L13d
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r9 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L11f
            int r16 = r8 << 3
            int r16 = r16 + r4
            r14 = r3[r16]
            r12 = r5[r16]
            if (r12 != 0) goto L103
            java.lang.Object r12 = r1.b(r14)
            if (r12 != 0) goto Leb
            int r12 = java.lang.Long.hashCode(r14)
            r16 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r12 = r12 * r16
            int r16 = r12 << 16
            r12 = r12 ^ r16
            r2 = r12 & 127(0x7f, float:1.78E-43)
            int r0 = r1.f4309d
            int r12 = r12 >>> r13
            r12 = r12 & r0
            r19 = 0
        L6d:
            long[] r13 = r1.f4306a
            int r20 = r12 >> 3
            r21 = r12 & 7
            r22 = r3
            int r3 = r21 << 3
            r23 = r13[r20]
            long r23 = r23 >>> r3
            r16 = 1
            int r20 = r20 + 1
            r20 = r13[r20]
            int r13 = 64 - r3
            long r20 = r20 << r13
            r13 = r5
            r25 = r6
            long r5 = (long) r3
            long r5 = -r5
            r3 = 63
            long r5 = r5 >> r3
            long r5 = r20 & r5
            long r5 = r23 | r5
            r3 = r7
            r20 = r8
            long r7 = (long) r2
            r23 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r23
            long r7 = r7 ^ r5
            long r23 = r7 - r23
            long r7 = ~r7
            long r7 = r23 & r7
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r17
        La9:
            r23 = 0
            int r21 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r21 == 0) goto Ld2
            int r21 = java.lang.Long.numberOfTrailingZeros(r7)
            int r21 = r21 >> 3
            int r21 = r12 + r21
            r21 = r21 & r0
            r26 = r2
            long[] r2 = r1.f4307b
            r23 = r2[r21]
            int r2 = (r23 > r14 ? 1 : (r23 == r14 ? 0 : -1))
            if (r2 != 0) goto Lc9
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto Le4
        Lc9:
            r23 = 1
            long r23 = r7 - r23
            long r7 = r7 & r23
            r2 = r26
            goto La9
        Ld2:
            r26 = r2
            long r7 = ~r5
            r2 = 6
            long r7 = r7 << r2
            long r5 = r5 & r7
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r2 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
            if (r2 == 0) goto Lef
            r21 = -1
        Le4:
            if (r21 < 0) goto Le8
            r0 = 1
            goto Le9
        Le8:
            r0 = 0
        Le9:
            if (r0 != 0) goto Led
        Leb:
            r0 = 0
            goto L102
        Led:
            r0 = 0
            goto L11c
        Lef:
            r2 = 8
            int r19 = r19 + 8
            int r12 = r12 + r19
            r12 = r12 & r0
            r7 = r3
            r5 = r13
            r8 = r20
            r3 = r22
            r6 = r25
            r2 = r26
            goto L6d
        L102:
            return r0
        L103:
            r22 = r3
            r13 = r5
            r25 = r6
            r3 = r7
            r20 = r8
            r0 = 0
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.Object r2 = r1.b(r14)
            boolean r2 = r12.equals(r2)
            if (r2 != 0) goto L11c
            return r0
        L11c:
            r2 = 8
            goto L12a
        L11f:
            r22 = r3
            r13 = r5
            r25 = r6
            r3 = r7
            r20 = r8
            r7 = r14
            r0 = 0
            r2 = r12
        L12a:
            long r9 = r9 >> r2
            int r4 = r4 + 1
            r0 = r27
            r12 = r2
            r14 = r7
            r5 = r13
            r8 = r20
            r6 = r25
            r2 = 1
            r13 = 7
            r7 = r3
            r3 = r22
            goto L3c
        L13d:
            r22 = r3
            r13 = r5
            r25 = r6
            r3 = r7
            r20 = r8
            r2 = r12
            r0 = 0
            if (r11 != r2) goto L14c
            r4 = r20
            goto L156
        L14c:
            r0 = 1
            goto L166
        L14e:
            r22 = r3
            r0 = r4
            r13 = r5
            r25 = r6
            r3 = r7
            r4 = r8
        L156:
            if (r4 == r3) goto L14c
            int r8 = r4 + 1
            r4 = r0
            r7 = r3
            r5 = r13
            r3 = r22
            r6 = r25
            r2 = 1
            r0 = r27
            goto L23
        L166:
            return r0
    }

    public final int hashCode() {
            r17 = this;
            r0 = r17
            long[] r1 = r0.f4307b
            java.lang.Object[] r2 = r0.f4308c
            long[] r3 = r0.f4306a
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
            int r14 = java.lang.Long.hashCode(r14)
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
            int r1 = r0.f4310e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            long[] r2 = r0.f4307b
            java.lang.Object[] r3 = r0.f4308c
            long[] r4 = r0.f4306a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L7b
            r7 = 0
            r8 = 0
        L1d:
            r9 = r4[r7]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L75
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L37:
            if (r13 >= r11) goto L6e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L66
            int r14 = r7 << 3
            int r14 = r14 + r13
            r16 = r7
            r6 = r2[r14]
            r14 = r3[r14]
            r1.append(r6)
            java.lang.String r6 = "="
            r1.append(r6)
            if (r14 != r0) goto L57
            java.lang.String r14 = "(this)"
        L57:
            r1.append(r14)
            int r8 = r8 + 1
            int r6 = r0.f4310e
            if (r8 >= r6) goto L68
            java.lang.String r6 = ", "
            r1.append(r6)
            goto L68
        L66:
            r16 = r7
        L68:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            r7 = r16
            goto L37
        L6e:
            r16 = r7
            if (r11 != r12) goto L7b
            r6 = r16
            goto L76
        L75:
            r6 = r7
        L76:
            if (r6 == r5) goto L7b
            int r7 = r6 + 1
            goto L1d
        L7b:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "s.append('}').toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
