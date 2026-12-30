package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4301a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f4302b;

    /* renamed from: c  reason: collision with root package name */
    public int f4303c;

    /* renamed from: d  reason: collision with root package name */
    public int f4304d;

    /* renamed from: e  reason: collision with root package name */
    public int f4305e;

    public /* synthetic */ s() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public s(int r2) {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4301a = r0
            int[] r0 = j.k.f4272a
            r1.f4302b = r0
            if (r2 < 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1a
            int r2 = j.F.f(r2)
            r1.e(r2)
            return
        L1a:
            java.lang.String r2 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final boolean a(int r38) {
            r37 = this;
            r0 = r37
            r1 = r38
            int r2 = r0.f4304d
            int r3 = java.lang.Integer.hashCode(r38)
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r5 = r3 << 16
            r3 = r3 ^ r5
            int r5 = r3 >>> 7
            r3 = r3 & 127(0x7f, float:1.78E-43)
            int r6 = r0.f4303c
            r7 = r5 & r6
            r9 = 0
        L1a:
            long[] r10 = r0.f4301a
            int r11 = r7 >> 3
            r12 = r7 & 7
            int r12 = r12 << 3
            r13 = r10[r11]
            long r13 = r13 >>> r12
            r15 = 1
            int r11 = r11 + r15
            r16 = r10[r11]
            int r10 = 64 - r12
            long r10 = r16 << r10
            r17 = r9
            long r8 = (long) r12
            long r8 = -r8
            r12 = 63
            long r8 = r8 >> r12
            long r8 = r8 & r10
            long r8 = r8 | r13
            long r10 = (long) r3
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r18 = r10 * r12
            r20 = r5
            long r4 = r8 ^ r18
            long r12 = r4 - r12
            long r4 = ~r4
            long r4 = r4 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r12
        L4c:
            r18 = 0
            int r21 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r21 == 0) goto L6e
            int r18 = java.lang.Long.numberOfTrailingZeros(r4)
            int r18 = r18 >> 3
            int r18 = r7 + r18
            r18 = r18 & r6
            int[] r14 = r0.f4302b
            r14 = r14[r18]
            if (r14 != r1) goto L67
            r35 = r2
            r2 = r15
            goto L26a
        L67:
            r18 = 1
            long r18 = r4 - r18
            long r4 = r4 & r18
            goto L4c
        L6e:
            long r4 = ~r8
            r14 = 6
            long r4 = r4 << r14
            long r4 = r4 & r8
            long r4 = r4 & r12
            int r4 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            r5 = 8
            if (r4 == 0) goto L278
            r4 = r20
            int r3 = r0.d(r4)
            int r6 = r0.f4305e
            r7 = 128(0x80, double:6.3E-322)
            r12 = 255(0xff, double:1.26E-321)
            if (r6 != 0) goto L9b
            long[] r6 = r0.f4301a
            int r9 = r3 >> 3
            r17 = r6[r9]
            r6 = r3 & 7
            int r6 = r6 << 3
            long r17 = r17 >> r6
            long r17 = r17 & r12
            r19 = 254(0xfe, double:1.255E-321)
            int r6 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r6 != 0) goto La1
        L9b:
            r35 = r2
            r22 = r10
            goto L232
        La1:
            int r3 = r0.f4303c
            if (r3 <= r5) goto L1be
            int r6 = r0.f4304d
            long r5 = (long) r6
            r17 = 32
            long r5 = r5 * r17
            r22 = r10
            long r9 = (long) r3
            r17 = 25
            long r9 = r9 * r17
            r17 = -9223372036854775808
            long r5 = r5 ^ r17
            long r9 = r9 ^ r17
            int r3 = java.lang.Long.compare(r5, r9)
            if (r3 > 0) goto L1ba
            long[] r3 = r0.f4301a
            int r5 = r0.f4303c
            int[] r6 = r0.f4302b
            j.F.a(r3, r5)
            r9 = 0
            r14 = -1
        Lca:
            if (r9 == r5) goto L1aa
            int r24 = r9 >> 3
            r25 = r3[r24]
            r27 = r9 & 7
            int r27 = r27 << 3
            long r25 = r25 >> r27
            long r25 = r25 & r12
            int r28 = (r25 > r7 ? 1 : (r25 == r7 ? 0 : -1))
            if (r28 != 0) goto Le4
            int r14 = r9 + 1
            r36 = r14
            r14 = r9
            r9 = r36
            goto Lca
        Le4:
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto Leb
            int r9 = r9 + 1
            goto Lca
        Leb:
            r25 = r6[r9]
            int r25 = java.lang.Integer.hashCode(r25)
            r21 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r25 = r25 * r21
            r11 = r14
            int r21 = r25 << 16
            r21 = r25 ^ r21
            int r14 = r21 >>> 7
            int r28 = r0.d(r14)
            r14 = r14 & r5
            int r29 = r28 - r14
            r29 = r29 & r5
            r26 = 8
            int r10 = r29 / 8
            int r14 = r9 - r14
            r14 = r14 & r5
            int r14 = r14 / 8
            r26 = r9
            r30 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r10 != r14) goto L138
            r10 = r21 & 127(0x7f, float:1.78E-43)
            long r9 = (long) r10
            r28 = r3[r24]
            long r7 = r12 << r27
            long r7 = ~r7
            long r7 = r28 & r7
            long r9 = r9 << r27
            long r7 = r7 | r9
            r3[r24] = r7
            int r7 = r3.length
            int r7 = r7 - r15
            r8 = 0
            r9 = r3[r8]
            long r8 = r9 & r30
            long r8 = r8 | r17
            r3[r7] = r8
            int r9 = r26 + 1
            r14 = r11
        L135:
            r7 = 128(0x80, double:6.3E-322)
            goto Lca
        L138:
            int r7 = r28 >> 3
            r8 = r3[r7]
            r10 = r28 & 7
            int r10 = r10 << 3
            long r34 = r8 >> r10
            long r34 = r34 & r12
            r32 = 128(0x80, double:6.3E-322)
            int r29 = (r34 > r32 ? 1 : (r34 == r32 ? 0 : -1))
            if (r29 != 0) goto L171
            r11 = r21 & 127(0x7f, float:1.78E-43)
            long r14 = (long) r11
            r35 = r2
            long r1 = r12 << r10
            long r1 = ~r1
            long r1 = r1 & r8
            long r8 = r14 << r10
            long r1 = r1 | r8
            r3[r7] = r1
            r1 = r3[r24]
            long r7 = r12 << r27
            long r7 = ~r7
            long r1 = r1 & r7
            r7 = 128(0x80, double:6.3E-322)
            long r9 = r7 << r27
            long r1 = r1 | r9
            r3[r24] = r1
            r1 = r6[r26]
            r6[r28] = r1
            r1 = 0
            r6[r26] = r1
            r9 = r26
            r14 = r9
            r1 = -1
            goto L197
        L171:
            r35 = r2
            r1 = r21 & 127(0x7f, float:1.78E-43)
            long r1 = (long) r1
            long r14 = r12 << r10
            long r14 = ~r14
            long r8 = r8 & r14
            long r1 = r1 << r10
            long r1 = r1 | r8
            r3[r7] = r1
            r1 = -1
            if (r11 != r1) goto L188
            int r9 = r26 + 1
            int r14 = j.F.b(r3, r9, r5)
            goto L189
        L188:
            r14 = r11
        L189:
            r2 = r6[r28]
            r6[r14] = r2
            r2 = r6[r26]
            r6[r28] = r2
            r2 = r6[r14]
            r6[r26] = r2
            int r9 = r26 + (-1)
        L197:
            int r2 = r3.length
            r7 = 1
            int r2 = r2 - r7
            r8 = 0
            r10 = r3[r8]
            long r10 = r10 & r30
            long r10 = r10 | r17
            r3[r2] = r10
            int r9 = r9 + r7
            r1 = r38
            r15 = r7
            r2 = r35
            goto L135
        L1aa:
            r35 = r2
            r8 = 0
            int r1 = r0.f4303c
            int r1 = j.F.c(r1)
            int r2 = r0.f4304d
            int r1 = r1 - r2
            r0.f4305e = r1
            goto L22b
        L1ba:
            r35 = r2
        L1bc:
            r8 = 0
            goto L1c3
        L1be:
            r35 = r2
            r22 = r10
            goto L1bc
        L1c3:
            int r1 = r0.f4303c
            int r1 = j.F.d(r1)
            long[] r2 = r0.f4301a
            int[] r3 = r0.f4302b
            int r5 = r0.f4303c
            r0.e(r1)
            long[] r1 = r0.f4301a
            int[] r6 = r0.f4302b
            int r7 = r0.f4303c
            r9 = r8
        L1d9:
            if (r9 >= r5) goto L22b
            int r10 = r9 >> 3
            r10 = r2[r10]
            r14 = r9 & 7
            int r14 = r14 << 3
            long r10 = r10 >> r14
            long r10 = r10 & r12
            r14 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 >= 0) goto L225
            r10 = r3[r9]
            int r11 = java.lang.Integer.hashCode(r10)
            r14 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r11 = r11 * r14
            int r15 = r11 << 16
            r11 = r11 ^ r15
            int r15 = r11 >>> 7
            int r15 = r0.d(r15)
            r11 = r11 & 127(0x7f, float:1.78E-43)
            r17 = r9
            long r8 = (long) r11
            int r11 = r15 >> 3
            r18 = r15 & 7
            int r18 = r18 << 3
            r19 = r1[r11]
            r24 = r15
            long r14 = r12 << r18
            long r14 = ~r14
            long r14 = r19 & r14
            long r8 = r8 << r18
            long r8 = r8 | r14
            r1[r11] = r8
            int r15 = r24 + (-7)
            r11 = r15 & r7
            r14 = r7 & 7
            int r11 = r11 + r14
            int r11 = r11 >> 3
            r1[r11] = r8
            r6[r24] = r10
            goto L227
        L225:
            r17 = r9
        L227:
            int r9 = r17 + 1
            r8 = 0
            goto L1d9
        L22b:
            int r1 = r0.d(r4)
            r18 = r1
            goto L234
        L232:
            r18 = r3
        L234:
            int r1 = r0.f4304d
            r2 = 1
            int r1 = r1 + r2
            r0.f4304d = r1
            int r1 = r0.f4305e
            long[] r3 = r0.f4301a
            int r4 = r18 >> 3
            r5 = r3[r4]
            r7 = r18 & 7
            int r7 = r7 << 3
            long r8 = r5 >> r7
            long r8 = r8 & r12
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L251
            r8 = r2
            goto L252
        L251:
            r8 = 0
        L252:
            int r1 = r1 - r8
            r0.f4305e = r1
            int r1 = r0.f4303c
            long r8 = r12 << r7
            long r8 = ~r8
            long r5 = r5 & r8
            long r7 = r22 << r7
            long r5 = r5 | r7
            r3[r4] = r5
            int r4 = r18 + (-7)
            r4 = r4 & r1
            r1 = r1 & 7
            int r4 = r4 + r1
            int r1 = r4 >> 3
            r3[r1] = r5
        L26a:
            int[] r1 = r0.f4302b
            r1[r18] = r38
            int r1 = r0.f4304d
            r5 = r35
            if (r1 == r5) goto L276
            r8 = r2
            goto L277
        L276:
            r8 = 0
        L277:
            return r8
        L278:
            r1 = r5
            r4 = r20
            r5 = r2
            int r9 = r17 + 8
            int r7 = r7 + r9
            r7 = r7 & r6
            r1 = r38
            r5 = r4
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L1a
    }

    public final void b() {
            r9 = this;
            r0 = 0
            r9.f4304d = r0
            long[] r0 = r9.f4301a
            long[] r1 = j.F.f4243a
            if (r0 == r1) goto L20
            s1.k.y0(r0)
            long[] r0 = r9.f4301a
            int r1 = r9.f4303c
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
            int r0 = r9.f4303c
            int r0 = j.F.c(r0)
            int r1 = r9.f4304d
            int r0 = r0 - r1
            r9.f4305e = r0
            return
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
            int r3 = r0.f4303c
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f4301a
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
            int[] r14 = r0.f4302b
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
            int r0 = r9.f4303c
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4301a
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
            r9.f4303c = r10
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
            r9.f4301a = r0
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
            int r0 = r9.f4303c
            int r0 = j.F.c(r0)
            int r1 = r9.f4304d
            int r0 = r0 - r1
            r9.f4305e = r0
            int[] r10 = new int[r10]
            r9.f4302b = r10
            return
    }

    public final boolean equals(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.s
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.s r1 = (j.s) r1
            int r3 = r1.f4304d
            int r5 = r0.f4304d
            if (r3 == r5) goto L17
            return r4
        L17:
            int[] r3 = r0.f4302b
            long[] r5 = r0.f4301a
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

    public final void f(int r9) {
            r8 = this;
            int r0 = r8.f4304d
            int r0 = r0 + (-1)
            r8.f4304d = r0
            long[] r0 = r8.f4301a
            int r1 = r8.f4303c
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
            int r9 = r9 + (-7)
            r9 = r9 & r1
            r1 = r1 & 7
            int r9 = r9 + r1
            int r9 = r9 >> 3
            r0[r9] = r3
            return
    }

    public final int hashCode() {
            r15 = this;
            int[] r0 = r15.f4302b
            long[] r1 = r15.f4301a
            int r2 = r1.length
            int r2 = r2 + (-2)
            r3 = 0
            if (r2 < 0) goto L48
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
            if (r8 == 0) goto L42
            int r8 = r4 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r3
        L26:
            if (r10 >= r8) goto L40
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L3c
            int r11 = r4 << 3
            int r11 = r11 + r10
            r11 = r0[r11]
            int r11 = java.lang.Integer.hashCode(r11)
            int r11 = r11 + r5
            r5 = r11
        L3c:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L26
        L40:
            if (r8 != r9) goto L49
        L42:
            if (r4 == r2) goto L47
            int r4 = r4 + 1
            goto Lc
        L47:
            r3 = r5
        L48:
            r5 = r3
        L49:
            return r5
    }

    public final java.lang.String toString() {
            r17 = this;
            r0 = r17
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "["
            r1.append(r2)
            int[] r2 = r0.f4302b
            long[] r3 = r0.f4301a
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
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
            if (r10 == 0) goto L5d
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L32:
            if (r12 >= r10) goto L5b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L57
            int r13 = r6 << 3
            int r13 = r13 + r12
            r13 = r2[r13]
            r14 = -1
            if (r7 != r14) goto L4b
            java.lang.String r2 = "..."
            r1.append(r2)
            goto L67
        L4b:
            if (r7 == 0) goto L52
            java.lang.String r14 = ", "
            r1.append(r14)
        L52:
            r1.append(r13)
            int r7 = r7 + 1
        L57:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L32
        L5b:
            if (r10 != r11) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L18
        L62:
            java.lang.String r2 = "]"
            r1.append(r2)
        L67:
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
