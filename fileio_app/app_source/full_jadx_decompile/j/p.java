package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4287a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f4288b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f4289c;

    /* renamed from: d  reason: collision with root package name */
    public int f4290d;

    /* renamed from: e  reason: collision with root package name */
    public int f4291e;

    /* renamed from: f  reason: collision with root package name */
    public int f4292f;

    public p() {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4287a = r0
            int[] r0 = j.k.f4272a
            r1.f4288b = r0
            r1.f4289c = r0
            r0 = 6
            int r0 = j.F.f(r0)
            r1.e(r0)
            return
    }

    public final void a() {
            r9 = this;
            r0 = 0
            r9.f4291e = r0
            long[] r0 = r9.f4287a
            long[] r1 = j.F.f4243a
            if (r0 == r1) goto L20
            s1.k.y0(r0)
            long[] r0 = r9.f4287a
            int r1 = r9.f4290d
            int r2 = r1 >> 3
            r1 = r1 & 7
            int r1 = r1 << 3
            r3 = r0[r2]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r1
            long r7 = ~r5
            long r3 = r3 & r7
            long r3 = r3 | r5
            r0[r2] = r3
        L20:
            int r0 = r9.f4290d
            int r0 = j.F.c(r0)
            int r1 = r9.f4291e
            int r0 = r0 - r1
            r9.f4292f = r0
            return
    }

    public final int b(int r10) {
            r9 = this;
            int r0 = r9.f4290d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4287a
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

    public final int c(int r14) {
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f4290d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f4287a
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
            int[] r11 = r13.f4288b
            r11 = r11[r10]
            if (r11 != r14) goto L54
            return r10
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
            if (r4 == 0) goto L65
            r14 = -1
            return r14
        L65:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
    }

    public final int d(int r3) {
            r2 = this;
            int r0 = r2.c(r3)
            if (r0 < 0) goto Lb
            int[] r3 = r2.f4289c
            r3 = r3[r0]
            return r3
        Lb:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Cannot find value for key "
            java.lang.String r3 = A.AbstractC0016m.d(r1, r3)
            r0.<init>(r3)
            throw r0
    }

    public final void e(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = j.F.e(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f4290d = r10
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
            r9.f4287a = r0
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
            int r0 = r9.f4290d
            int r0 = j.F.c(r0)
            int r1 = r9.f4291e
            int r0 = r0 - r1
            r9.f4292f = r0
            int[] r0 = new int[r10]
            r9.f4288b = r0
            int[] r10 = new int[r10]
            r9.f4289c = r10
            return
    }

    public final boolean equals(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.p
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.p r1 = (j.p) r1
            int r3 = r1.f4291e
            int r5 = r0.f4291e
            if (r3 == r5) goto L17
            return r4
        L17:
            int[] r3 = r0.f4288b
            int[] r5 = r0.f4289c
            long[] r6 = r0.f4287a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L61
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
            if (r11 == 0) goto L5c
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3d:
            if (r13 >= r11) goto L5a
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L56
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            int r15 = r1.d(r15)
            if (r14 == r15) goto L56
            return r4
        L56:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L3d
        L5a:
            if (r11 != r12) goto L61
        L5c:
            if (r8 == r7) goto L61
            int r8 = r8 + 1
            goto L23
        L61:
            return r2
    }

    public final void f(int r38, int r39) {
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
            int r5 = r0.f4290d
            r6 = r4 & r5
            r8 = 0
        L18:
            long[] r9 = r0.f4287a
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
            if (r20 == 0) goto L6a
            int r17 = java.lang.Long.numberOfTrailingZeros(r11)
            int r17 = r17 >> 3
            int r17 = r6 + r17
            r17 = r17 & r5
            int[] r13 = r0.f4288b
            r13 = r13[r17]
            if (r13 != r1) goto L63
            r1 = r0
            r0 = r17
            goto L29a
        L63:
            r17 = 1
            long r17 = r11 - r17
            long r11 = r11 & r17
            goto L48
        L6a:
            long r11 = ~r7
            r13 = 6
            long r11 = r11 << r13
            long r7 = r7 & r11
            long r7 = r7 & r14
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            r8 = 8
            if (r7 == 0) goto L2a6
            int r2 = r0.b(r4)
            int r5 = r0.f4292f
            r6 = 128(0x80, double:6.3E-322)
            r11 = 255(0xff, double:1.26E-321)
            if (r5 != 0) goto L93
            long[] r5 = r0.f4287a
            int r13 = r2 >> 3
            r13 = r5[r13]
            r5 = r2 & 7
            int r5 = r5 << 3
            long r13 = r13 >> r5
            long r13 = r13 & r11
            r16 = 254(0xfe, double:1.255E-321)
            int r5 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r5 != 0) goto L9a
        L93:
            r1 = r0
            r21 = r9
            r19 = 0
            goto L261
        L9a:
            int r2 = r0.f4290d
            if (r2 <= r8) goto L1da
            int r5 = r0.f4291e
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
            if (r2 > 0) goto L1d6
            long[] r2 = r0.f4287a
            int r5 = r0.f4290d
            int[] r8 = r0.f4288b
            int[] r9 = r0.f4289c
            j.F.a(r2, r5)
            r13 = -1
            r15 = 0
        Lc5:
            if (r15 == r5) goto L1c6
            int r18 = r15 >> 3
            r25 = r2[r18]
            r27 = r15 & 7
            int r27 = r27 << 3
            long r25 = r25 >> r27
            long r25 = r25 & r11
            int r28 = (r25 > r6 ? 1 : (r25 == r6 ? 0 : -1))
            if (r28 != 0) goto Ldf
            int r13 = r15 + 1
            r36 = r15
            r15 = r13
            r13 = r36
            goto Lc5
        Ldf:
            int r25 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r25 == 0) goto Le6
            int r15 = r15 + 1
            goto Lc5
        Le6:
            r25 = r8[r15]
            int r25 = java.lang.Integer.hashCode(r25)
            int r25 = r25 * r3
            int r26 = r25 << 16
            r25 = r25 ^ r26
            int r10 = r25 >>> 7
            int r28 = r0.b(r10)
            r10 = r10 & r5
            int r29 = r28 - r10
            r29 = r29 & r5
            r26 = 8
            int r3 = r29 / 8
            int r10 = r15 - r10
            r10 = r10 & r5
            int r10 = r10 / 8
            r30 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r3 != r10) goto L137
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
        L134:
            r6 = 128(0x80, double:6.3E-322)
            goto Lc5
        L137:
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
            if (r26 != 0) goto L177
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
            r1 = r9[r6]
            r9[r28] = r1
            r9[r6] = r0
            r1 = r6
            r18 = r9
            r0 = -1
            goto L1ab
        L177:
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
            if (r14 != r0) goto L18f
            int r1 = r6 + 1
            int r13 = j.F.b(r2, r1, r5)
            goto L190
        L18f:
            r13 = r14
        L190:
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
        L1ab:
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
            goto L134
        L1c6:
            r1 = r0
            r19 = 0
            int r0 = r1.f4290d
            int r0 = j.F.c(r0)
            int r2 = r1.f4291e
            int r0 = r0 - r2
            r1.f4292f = r0
            goto L25d
        L1d6:
            r1 = r0
        L1d7:
            r19 = 0
            goto L1de
        L1da:
            r1 = r0
            r21 = r9
            goto L1d7
        L1de:
            int r0 = r1.f4290d
            int r0 = j.F.d(r0)
            long[] r2 = r1.f4287a
            int[] r3 = r1.f4288b
            int[] r5 = r1.f4289c
            int r6 = r1.f4290d
            r1.e(r0)
            long[] r0 = r1.f4287a
            int[] r7 = r1.f4288b
            int[] r8 = r1.f4289c
            int r9 = r1.f4290d
            r10 = r19
        L1f9:
            if (r10 >= r6) goto L25d
            int r14 = r10 >> 3
            r14 = r2[r14]
            r16 = r10 & 7
            int r16 = r16 << 3
            long r14 = r14 >> r16
            long r14 = r14 & r11
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L24d
            r14 = r3[r10]
            int r15 = java.lang.Integer.hashCode(r14)
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r15 = r15 * r17
            int r16 = r15 << 16
            r15 = r15 ^ r16
            int r13 = r15 >>> 7
            int r13 = r1.b(r13)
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
            goto L254
        L24d:
            r18 = r2
            r27 = r3
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
        L254:
            int r10 = r10 + 1
            r2 = r18
            r3 = r27
            r11 = 255(0xff, double:1.26E-321)
            goto L1f9
        L25d:
            int r2 = r1.b(r4)
        L261:
            int r0 = r1.f4291e
            r3 = 1
            int r0 = r0 + r3
            r1.f4291e = r0
            int r0 = r1.f4292f
            long[] r4 = r1.f4287a
            int r5 = r2 >> 3
            r6 = r4[r5]
            r8 = r2 & 7
            int r8 = r8 << 3
            long r9 = r6 >> r8
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L27f
            goto L281
        L27f:
            r3 = r19
        L281:
            int r0 = r0 - r3
            r1.f4292f = r0
            int r0 = r1.f4290d
            long r9 = r11 << r8
            long r9 = ~r9
            long r6 = r6 & r9
            long r8 = r21 << r8
            long r6 = r6 | r8
            r4[r5] = r6
            int r3 = r2 + (-7)
            r3 = r3 & r0
            r0 = r0 & 7
            int r3 = r3 + r0
            int r0 = r3 >> 3
            r4[r0] = r6
            int r0 = ~r2
        L29a:
            if (r0 >= 0) goto L29d
            int r0 = ~r0
        L29d:
            int[] r2 = r1.f4288b
            r2[r0] = r38
            int[] r2 = r1.f4289c
            r2[r0] = r39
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
            int[] r1 = r0.f4288b
            int[] r2 = r0.f4289c
            long[] r3 = r0.f4287a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L52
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
            if (r10 == 0) goto L4c
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L2a:
            if (r12 >= r10) goto L4a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L46
            int r13 = r6 << 3
            int r13 = r13 + r12
            r14 = r1[r13]
            r13 = r2[r13]
            int r14 = java.lang.Integer.hashCode(r14)
            int r13 = java.lang.Integer.hashCode(r13)
            r13 = r13 ^ r14
            int r7 = r7 + r13
        L46:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2a
        L4a:
            if (r10 != r11) goto L53
        L4c:
            if (r6 == r4) goto L51
            int r6 = r6 + 1
            goto L10
        L51:
            r5 = r7
        L52:
            r7 = r5
        L53:
            return r7
    }

    public final java.lang.String toString() {
            r18 = this;
            r0 = r18
            int r1 = r0.f4291e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            int[] r2 = r0.f4288b
            int[] r3 = r0.f4289c
            long[] r4 = r0.f4287a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L6b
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
            if (r11 == 0) goto L66
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r6
        L38:
            if (r13 >= r11) goto L64
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L60
            int r14 = r7 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f4291e
            if (r8 >= r14) goto L60
            java.lang.String r14 = ", "
            r1.append(r14)
        L60:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L64:
            if (r11 != r12) goto L6b
        L66:
            if (r7 == r5) goto L6b
            int r7 = r7 + 1
            goto L1e
        L6b:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "s.append('}').toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
