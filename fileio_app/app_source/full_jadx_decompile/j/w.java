package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4323a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object[] f4324b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f4325c;

    /* renamed from: d  reason: collision with root package name */
    public int f4326d;

    /* renamed from: e  reason: collision with root package name */
    public int f4327e;

    /* renamed from: f  reason: collision with root package name */
    public int f4328f;

    public /* synthetic */ w() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public w(int r2) {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4323a = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4324b = r0
            int[] r0 = j.k.f4272a
            r1.f4325c = r0
            if (r2 < 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L1e
            int r2 = j.F.f(r2)
            r1.d(r2)
            return
        L1e:
            java.lang.String r2 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final int a(int r10) {
            r9 = this;
            int r0 = r9.f4326d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4323a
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

    public final int b(java.lang.Object r38) {
            r37 = this;
            r0 = r37
            r1 = r38
            if (r1 == 0) goto Lb
            int r3 = r38.hashCode()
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
            int r6 = r0.f4326d
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f4323a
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
            java.lang.Object[] r15 = r0.f4324b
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
            if (r2 == 0) goto L299
            int r1 = r0.a(r5)
            int r2 = r0.f4328f
            r6 = 128(0x80, double:6.3E-322)
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L97
            long[] r2 = r0.f4323a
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
            r35 = r11
            r20 = 0
            goto L25f
        L9d:
            int r1 = r0.f4326d
            if (r1 <= r3) goto L1d7
            int r2 = r0.f4327e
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
            if (r1 > 0) goto L1d7
            long[] r1 = r0.f4323a
            int r2 = r0.f4326d
            java.lang.Object[] r10 = r0.f4324b
            int[] r13 = r0.f4325c
            j.F.a(r1, r2)
            r15 = 0
            r23 = -1
        Lc7:
            if (r15 == r2) goto L1c6
            int r19 = r15 >> 3
            r24 = r1[r19]
            r26 = r15 & 7
            int r26 = r26 << 3
            long r24 = r24 >> r26
            long r24 = r24 & r8
            int r27 = (r24 > r6 ? 1 : (r24 == r6 ? 0 : -1))
            if (r27 != 0) goto Le0
            int r19 = r15 + 1
            r23 = r15
            r15 = r19
            goto Lc7
        Le0:
            int r24 = (r24 > r17 ? 1 : (r24 == r17 ? 0 : -1))
            if (r24 == 0) goto Le7
            int r15 = r15 + 1
            goto Lc7
        Le7:
            r24 = r10[r15]
            if (r24 == 0) goto Lf0
            int r24 = r24.hashCode()
            goto Lf2
        Lf0:
            r24 = 0
        Lf2:
            int r24 = r24 * r4
            int r25 = r24 << 16
            r24 = r24 ^ r25
            int r4 = r24 >>> 7
            int r27 = r0.a(r4)
            r4 = r4 & r2
            int r28 = r27 - r4
            r28 = r28 & r2
            int r14 = r28 / 8
            int r4 = r15 - r4
            r4 = r4 & r2
            int r4 = r4 / r3
            r28 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r14 != r4) goto L138
            r4 = r24 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r4
            r30 = r1[r19]
            r32 = r15
            long r14 = r8 << r26
            long r14 = ~r14
            long r14 = r30 & r14
            long r3 = r3 << r26
            long r3 = r3 | r14
            r1[r19] = r3
            int r3 = r1.length
            r4 = 1
            int r3 = r3 - r4
            r4 = 0
            r19 = r1[r4]
            r4 = r32
            long r19 = r19 & r28
            long r19 = r19 | r21
            r1[r3] = r19
            int r3 = r4 + 1
            r15 = r3
            r3 = 8
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto Lc7
        L138:
            r4 = r15
            int r3 = r27 >> 3
            r30 = r1[r3]
            r14 = r27 & 7
            int r14 = r14 << 3
            long r33 = r30 >> r14
            long r33 = r33 & r8
            int r20 = (r33 > r6 ? 1 : (r33 == r6 ? 0 : -1))
            if (r20 != 0) goto L176
            r15 = r24 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r15
            r35 = r11
            long r11 = r8 << r14
            long r11 = ~r11
            long r11 = r30 & r11
            long r6 = r6 << r14
            long r6 = r6 | r11
            r1[r3] = r6
            r6 = r1[r19]
            long r11 = r8 << r26
            long r11 = ~r11
            long r6 = r6 & r11
            r11 = 128(0x80, double:6.3E-322)
            long r14 = r11 << r26
            long r6 = r6 | r14
            r1[r19] = r6
            r3 = r10[r4]
            r10[r27] = r3
            r3 = 0
            r10[r4] = r3
            r3 = r13[r4]
            r13[r27] = r3
            r3 = 0
            r13[r4] = r3
            r23 = r4
            r3 = -1
            goto L1ac
        L176:
            r35 = r11
            r6 = r24 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r6
            long r11 = r8 << r14
            long r11 = ~r11
            long r11 = r30 & r11
            long r6 = r6 << r14
            long r6 = r6 | r11
            r1[r3] = r6
            r14 = r23
            r3 = -1
            if (r14 != r3) goto L190
            int r6 = r4 + 1
            int r23 = j.F.b(r1, r6, r2)
            goto L192
        L190:
            r23 = r14
        L192:
            r6 = r10[r27]
            r10[r23] = r6
            r6 = r10[r4]
            r10[r27] = r6
            r6 = r10[r23]
            r10[r4] = r6
            r6 = r13[r27]
            r13[r23] = r6
            r6 = r13[r4]
            r13[r27] = r6
            r6 = r13[r23]
            r13[r4] = r6
            int r4 = r4 + (-1)
        L1ac:
            int r6 = r1.length
            r7 = 1
            int r6 = r6 - r7
            r20 = 0
            r11 = r1[r20]
            long r11 = r11 & r28
            long r11 = r11 | r21
            r1[r6] = r11
            int r15 = r4 + 1
            r11 = r35
            r3 = 8
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            r6 = 128(0x80, double:6.3E-322)
            goto Lc7
        L1c6:
            r35 = r11
            r20 = 0
            int r1 = r0.f4326d
            int r1 = j.F.c(r1)
            int r2 = r0.f4327e
            int r1 = r1 - r2
            r0.f4328f = r1
            goto L25b
        L1d7:
            r35 = r11
            r20 = 0
            int r1 = r0.f4326d
            int r1 = j.F.d(r1)
            long[] r2 = r0.f4323a
            java.lang.Object[] r3 = r0.f4324b
            int[] r4 = r0.f4325c
            int r6 = r0.f4326d
            r0.d(r1)
            long[] r1 = r0.f4323a
            java.lang.Object[] r7 = r0.f4324b
            int[] r10 = r0.f4325c
            int r11 = r0.f4326d
            r12 = r20
        L1f6:
            if (r12 >= r6) goto L25b
            int r13 = r12 >> 3
            r13 = r2[r13]
            r15 = r12 & 7
            int r15 = r15 << 3
            long r13 = r13 >> r15
            long r13 = r13 & r8
            r17 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r13 >= 0) goto L24e
            r13 = r3[r12]
            if (r13 == 0) goto L214
            int r14 = r13.hashCode()
        L210:
            r15 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L217
        L214:
            r14 = r20
            goto L210
        L217:
            int r14 = r14 * r15
            int r17 = r14 << 16
            r14 = r14 ^ r17
            int r15 = r14 >>> 7
            int r15 = r0.a(r15)
            r14 = r14 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r14
            int r14 = r15 >> 3
            r19 = r15 & 7
            int r19 = r19 << 3
            r21 = r1[r14]
            r23 = r2
            r24 = r3
            r17 = 255(0xff, double:1.26E-321)
            long r2 = r17 << r19
            long r2 = ~r2
            long r2 = r21 & r2
            long r8 = r8 << r19
            long r2 = r2 | r8
            r1[r14] = r2
            int r8 = r15 + (-7)
            r8 = r8 & r11
            r9 = r11 & 7
            int r8 = r8 + r9
            int r8 = r8 >> 3
            r1[r8] = r2
            r7[r15] = r13
            r2 = r4[r12]
            r10[r15] = r2
            goto L252
        L24e:
            r23 = r2
            r24 = r3
        L252:
            int r12 = r12 + 1
            r2 = r23
            r3 = r24
            r8 = 255(0xff, double:1.26E-321)
            goto L1f6
        L25b:
            int r1 = r0.a(r5)
        L25f:
            int r2 = r0.f4327e
            r3 = 1
            int r2 = r2 + r3
            r0.f4327e = r2
            int r2 = r0.f4328f
            long[] r4 = r0.f4323a
            int r5 = r1 >> 3
            r6 = r4[r5]
            r8 = r1 & 7
            int r8 = r8 << 3
            long r9 = r6 >> r8
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L27d
            goto L27f
        L27d:
            r3 = r20
        L27f:
            int r2 = r2 - r3
            r0.f4328f = r2
            int r2 = r0.f4326d
            long r9 = r11 << r8
            long r9 = ~r9
            long r6 = r6 & r9
            long r8 = r35 << r8
            long r6 = r6 | r8
            r4[r5] = r6
            int r3 = r1 + (-7)
            r3 = r3 & r2
            r2 = r2 & 7
            int r3 = r3 + r2
            int r2 = r3 >> 3
            r4[r2] = r6
            int r1 = ~r1
            return r1
        L299:
            r2 = r3
            r20 = 0
            int r8 = r8 + r2
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L1c
    }

    public final int c(java.lang.Object r14) {
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f4326d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f4323a
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L43:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L62
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f4324b
            r11 = r11[r10]
            boolean r11 = D1.i.a(r11, r14)
            if (r11 == 0) goto L5c
            return r10
        L5c:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L43
        L62:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6d
            r14 = -1
            return r14
        L6d:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
    }

    public final void d(int r10) {
            r9 = this;
            if (r10 <= 0) goto Lc
            int r10 = j.F.e(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto Ld
        Lc:
            r10 = 0
        Ld:
            r9.f4326d = r10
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
            r9.f4323a = r0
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
            int r0 = r9.f4326d
            int r0 = j.F.c(r0)
            int r1 = r9.f4327e
            int r0 = r0 - r1
            r9.f4328f = r0
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r9.f4324b = r0
            int[] r10 = new int[r10]
            r9.f4325c = r10
            return
    }

    public final void e(int r9) {
            r8 = this;
            int r0 = r8.f4327e
            int r0 = r0 + (-1)
            r8.f4327e = r0
            long[] r0 = r8.f4323a
            int r1 = r8.f4326d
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
            java.lang.Object[] r0 = r8.f4324b
            r1 = 0
            r0[r9] = r1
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
            boolean r3 = r1 instanceof j.w
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.w r1 = (j.w) r1
            int r3 = r1.f4327e
            int r5 = r0.f4327e
            if (r3 == r5) goto L17
            return r4
        L17:
            java.lang.Object[] r3 = r0.f4324b
            int[] r5 = r0.f4325c
            long[] r6 = r0.f4323a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L80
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
            if (r11 == 0) goto L7b
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3d:
            if (r13 >= r11) goto L79
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L75
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            int r16 = r1.c(r15)
            if (r16 < 0) goto L5c
            int[] r15 = r1.f4325c
            r15 = r15[r16]
            if (r14 == r15) goto L75
            return r4
        L5c:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "There is no key "
            r2.<init>(r3)
            r2.append(r15)
            java.lang.String r3 = " in the map"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L75:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L3d
        L79:
            if (r11 != r12) goto L80
        L7b:
            if (r8 == r7) goto L80
            int r8 = r8 + 1
            goto L23
        L80:
            return r2
    }

    public final void f(int r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.b(r4)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r2.f4324b
            r1[r0] = r4
            int[] r4 = r2.f4325c
            r4[r0] = r3
            return
    }

    public final int hashCode() {
            r17 = this;
            r0 = r17
            java.lang.Object[] r1 = r0.f4324b
            int[] r2 = r0.f4325c
            long[] r3 = r0.f4323a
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
            if (r14 == 0) goto L43
            int r14 = r14.hashCode()
            goto L44
        L43:
            r14 = r5
        L44:
            int r13 = java.lang.Integer.hashCode(r13)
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
            int r1 = r0.f4327e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            java.lang.Object[] r2 = r0.f4324b
            int[] r3 = r0.f4325c
            long[] r4 = r0.f4323a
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
            if (r15 != r0) goto L4e
            java.lang.String r15 = "(this)"
        L4e:
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f4327e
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
