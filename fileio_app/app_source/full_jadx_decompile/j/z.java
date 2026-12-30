package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4335a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object[] f4336b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object[] f4337c;

    /* renamed from: d  reason: collision with root package name */
    public int f4338d;

    /* renamed from: e  reason: collision with root package name */
    public int f4339e;

    /* renamed from: f  reason: collision with root package name */
    public int f4340f;

    public /* synthetic */ z() {
            r1 = this;
            r0 = 6
            r1.<init>(r0)
            return
    }

    public z(int r2) {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            r1.f4335a = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r1.f4336b = r0
            r1.f4337c = r0
            if (r2 < 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1c
            int r2 = j.F.f(r2)
            r1.f(r2)
            return
        L1c:
            java.lang.String r2 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r2)
            r2 = 0
            throw r2
    }

    public final void a() {
            r10 = this;
            r0 = 0
            r10.f4339e = r0
            long[] r1 = r10.f4335a
            long[] r2 = j.F.f4243a
            if (r1 == r2) goto L20
            s1.k.y0(r1)
            long[] r1 = r10.f4335a
            int r2 = r10.f4338d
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
            java.lang.Object[] r1 = r10.f4337c
            int r2 = r10.f4338d
            s1.k.x0(r1, r0, r2)
            java.lang.Object[] r1 = r10.f4336b
            int r2 = r10.f4338d
            s1.k.x0(r1, r0, r2)
            int r0 = r10.f4338d
            int r0 = j.F.c(r0)
            int r1 = r10.f4339e
            int r0 = r0 - r1
            r10.f4340f = r0
            return
    }

    public final boolean b(java.lang.Object r18) {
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
            int r5 = r0.f4338d
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f4335a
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
            java.lang.Object[] r15 = r0.f4336b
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

    public final int c(int r10) {
            r9 = this;
            int r0 = r9.f4338d
            r10 = r10 & r0
            r1 = 0
        L4:
            long[] r2 = r9.f4335a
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

    public final int d(java.lang.Object r33) {
            r32 = this;
            r0 = r32
            r1 = r33
            if (r1 == 0) goto Lb
            int r3 = r33.hashCode()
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
            int r6 = r0.f4338d
            r7 = r5 & r6
            r8 = 0
        L1c:
            long[] r9 = r0.f4335a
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
            java.lang.Object[] r15 = r0.f4336b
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
            if (r2 == 0) goto L28b
            int r1 = r0.c(r5)
            int r2 = r0.f4340f
            r6 = 128(0x80, double:6.3E-322)
            r8 = 255(0xff, double:1.26E-321)
            if (r2 != 0) goto L97
            long[] r2 = r0.f4335a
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
            r30 = r11
            r20 = 0
            goto L251
        L9d:
            int r1 = r0.f4338d
            if (r1 <= r3) goto L1c9
            int r2 = r0.f4339e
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
            if (r1 > 0) goto L1c9
            long[] r1 = r0.f4335a
            int r2 = r0.f4338d
            java.lang.Object[] r10 = r0.f4336b
            java.lang.Object[] r13 = r0.f4337c
            j.F.a(r1, r2)
            r15 = 0
            r23 = -1
        Lc7:
            if (r15 == r2) goto L1b8
            int r19 = r15 >> 3
            r21 = r1[r19]
            r24 = r15 & 7
            int r24 = r24 << 3
            long r21 = r21 >> r24
            long r21 = r21 & r8
            int r25 = (r21 > r6 ? 1 : (r21 == r6 ? 0 : -1))
            if (r25 != 0) goto Le0
            int r19 = r15 + 1
            r23 = r15
            r15 = r19
            goto Lc7
        Le0:
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 == 0) goto Le7
            int r15 = r15 + 1
            goto Lc7
        Le7:
            r21 = r10[r15]
            if (r21 == 0) goto Lf0
            int r21 = r21.hashCode()
            goto Lf2
        Lf0:
            r21 = 0
        Lf2:
            int r21 = r21 * r4
            int r22 = r21 << 16
            r21 = r21 ^ r22
            int r4 = r21 >>> 7
            int r25 = r0.c(r4)
            r4 = r4 & r2
            int r26 = r25 - r4
            r26 = r26 & r2
            int r14 = r26 / 8
            int r4 = r15 - r4
            r4 = r4 & r2
            int r4 = r4 / r3
            if (r14 != r4) goto L12f
            r4 = r21 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r4
            r25 = r1[r19]
            r27 = r15
            long r14 = r8 << r24
            long r14 = ~r14
            long r14 = r25 & r14
            long r3 = r3 << r24
            long r3 = r3 | r14
            r1[r19] = r3
            int r3 = r1.length
            r4 = 1
            int r3 = r3 - r4
            r4 = 0
            r19 = r1[r4]
            r4 = r27
            r1[r3] = r19
            int r3 = r4 + 1
            r15 = r3
            r3 = 8
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto Lc7
        L12f:
            r4 = r15
            int r3 = r25 >> 3
            r26 = r1[r3]
            r14 = r25 & 7
            int r14 = r14 << 3
            long r28 = r26 >> r14
            long r28 = r28 & r8
            int r20 = (r28 > r6 ? 1 : (r28 == r6 ? 0 : -1))
            if (r20 != 0) goto L16d
            r15 = r21 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r15
            r30 = r11
            long r11 = r8 << r14
            long r11 = ~r11
            long r11 = r26 & r11
            long r6 = r6 << r14
            long r6 = r6 | r11
            r1[r3] = r6
            r6 = r1[r19]
            long r11 = r8 << r24
            long r11 = ~r11
            long r6 = r6 & r11
            r11 = 128(0x80, double:6.3E-322)
            long r14 = r11 << r24
            long r6 = r6 | r14
            r1[r19] = r6
            r3 = r10[r4]
            r10[r25] = r3
            r3 = 0
            r10[r4] = r3
            r6 = r13[r4]
            r13[r25] = r6
            r13[r4] = r3
            r15 = r4
            r23 = r15
            r3 = -1
            goto L1a3
        L16d:
            r30 = r11
            r6 = r21 & 127(0x7f, float:1.78E-43)
            long r6 = (long) r6
            long r11 = r8 << r14
            long r11 = ~r11
            long r11 = r26 & r11
            long r6 = r6 << r14
            long r6 = r6 | r11
            r1[r3] = r6
            r14 = r23
            r3 = -1
            if (r14 != r3) goto L187
            int r15 = r4 + 1
            int r23 = j.F.b(r1, r15, r2)
            goto L189
        L187:
            r23 = r14
        L189:
            r6 = r10[r25]
            r10[r23] = r6
            r6 = r10[r4]
            r10[r25] = r6
            r6 = r10[r23]
            r10[r4] = r6
            r6 = r13[r25]
            r13[r23] = r6
            r6 = r13[r4]
            r13[r25] = r6
            r6 = r13[r23]
            r13[r4] = r6
            int r15 = r4 + (-1)
        L1a3:
            int r4 = r1.length
            r6 = 1
            int r4 = r4 - r6
            r20 = 0
            r11 = r1[r20]
            r1[r4] = r11
            int r15 = r15 + r6
            r11 = r30
            r3 = 8
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            r6 = 128(0x80, double:6.3E-322)
            goto Lc7
        L1b8:
            r30 = r11
            r20 = 0
            int r1 = r0.f4338d
            int r1 = j.F.c(r1)
            int r2 = r0.f4339e
            int r1 = r1 - r2
            r0.f4340f = r1
            goto L24d
        L1c9:
            r30 = r11
            r20 = 0
            int r1 = r0.f4338d
            int r1 = j.F.d(r1)
            long[] r2 = r0.f4335a
            java.lang.Object[] r3 = r0.f4336b
            java.lang.Object[] r4 = r0.f4337c
            int r6 = r0.f4338d
            r0.f(r1)
            long[] r1 = r0.f4335a
            java.lang.Object[] r7 = r0.f4336b
            java.lang.Object[] r10 = r0.f4337c
            int r11 = r0.f4338d
            r12 = r20
        L1e8:
            if (r12 >= r6) goto L24d
            int r13 = r12 >> 3
            r13 = r2[r13]
            r15 = r12 & 7
            int r15 = r15 << 3
            long r13 = r13 >> r15
            long r13 = r13 & r8
            r17 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r13 >= 0) goto L240
            r13 = r3[r12]
            if (r13 == 0) goto L206
            int r14 = r13.hashCode()
        L202:
            r15 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L209
        L206:
            r14 = r20
            goto L202
        L209:
            int r14 = r14 * r15
            int r17 = r14 << 16
            r14 = r14 ^ r17
            int r15 = r14 >>> 7
            int r15 = r0.c(r15)
            r14 = r14 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r14
            int r14 = r15 >> 3
            r19 = r15 & 7
            int r19 = r19 << 3
            r23 = r1[r14]
            r21 = r2
            r25 = r3
            r17 = 255(0xff, double:1.26E-321)
            long r2 = r17 << r19
            long r2 = ~r2
            long r2 = r23 & r2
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
            goto L244
        L240:
            r21 = r2
            r25 = r3
        L244:
            int r12 = r12 + 1
            r2 = r21
            r3 = r25
            r8 = 255(0xff, double:1.26E-321)
            goto L1e8
        L24d:
            int r1 = r0.c(r5)
        L251:
            int r2 = r0.f4339e
            r3 = 1
            int r2 = r2 + r3
            r0.f4339e = r2
            int r2 = r0.f4340f
            long[] r4 = r0.f4335a
            int r5 = r1 >> 3
            r6 = r4[r5]
            r8 = r1 & 7
            int r8 = r8 << 3
            long r9 = r6 >> r8
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L26f
            goto L271
        L26f:
            r3 = r20
        L271:
            int r2 = r2 - r3
            r0.f4340f = r2
            int r2 = r0.f4338d
            long r9 = r11 << r8
            long r9 = ~r9
            long r6 = r6 & r9
            long r8 = r30 << r8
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
        L28b:
            r2 = r3
            r20 = 0
            int r8 = r8 + r2
            int r7 = r7 + r8
            r7 = r7 & r6
            r3 = r19
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            goto L1c
    }

    public final java.lang.Object e(java.lang.Object r14) {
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
            int r3 = r13.f4338d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f4335a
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
            java.lang.Object[] r11 = r13.f4336b
            r11 = r11[r10]
            boolean r11 = D1.i.a(r11, r14)
            if (r11 == 0) goto L5c
            goto L6c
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
            if (r4 == 0) goto L75
            r10 = -1
        L6c:
            if (r10 < 0) goto L73
            java.lang.Object[] r14 = r13.f4337c
            r14 = r14[r10]
            goto L74
        L73:
            r14 = 0
        L74:
            return r14
        L75:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
    }

    public final boolean equals(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.z
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.z r1 = (j.z) r1
            int r3 = r1.f4339e
            int r5 = r0.f4339e
            if (r3 == r5) goto L17
            return r4
        L17:
            java.lang.Object[] r3 = r0.f4336b
            java.lang.Object[] r5 = r0.f4337c
            long[] r6 = r0.f4335a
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
            boolean r14 = r1.b(r15)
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
            r9.f4338d = r10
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
            r9.f4335a = r0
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
            int r0 = r9.f4338d
            int r0 = j.F.c(r0)
            int r1 = r9.f4339e
            int r0 = r0 - r1
            r9.f4340f = r0
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r9.f4336b = r0
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.f4337c = r10
            return
    }

    public final java.lang.Object g(java.lang.Object r14) {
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
            int r3 = r13.f4338d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f4335a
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
            java.lang.Object[] r11 = r13.f4336b
            r11 = r11[r10]
            boolean r11 = D1.i.a(r11, r14)
            if (r11 == 0) goto L5c
            goto L6c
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
            if (r4 == 0) goto L75
            r10 = -1
        L6c:
            if (r10 < 0) goto L73
            java.lang.Object r14 = r13.h(r10)
            return r14
        L73:
            r14 = 0
            return r14
        L75:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
    }

    public final java.lang.Object h(int r9) {
            r8 = this;
            int r0 = r8.f4339e
            int r0 = r0 + (-1)
            r8.f4339e = r0
            long[] r0 = r8.f4335a
            int r1 = r8.f4338d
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
            java.lang.Object[] r0 = r8.f4336b
            r1 = 0
            r0[r9] = r1
            java.lang.Object[] r0 = r8.f4337c
            r2 = r0[r9]
            r0[r9] = r1
            return r2
    }

    public final int hashCode() {
            r17 = this;
            r0 = r17
            java.lang.Object[] r1 = r0.f4336b
            java.lang.Object[] r2 = r0.f4337c
            long[] r3 = r0.f4335a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L5a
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
            if (r10 == 0) goto L54
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L2a:
            if (r12 >= r10) goto L52
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4e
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
            if (r13 == 0) goto L4b
            int r13 = r13.hashCode()
            goto L4c
        L4b:
            r13 = r5
        L4c:
            r13 = r13 ^ r14
            int r7 = r7 + r13
        L4e:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2a
        L52:
            if (r10 != r11) goto L5b
        L54:
            if (r6 == r4) goto L59
            int r6 = r6 + 1
            goto L10
        L59:
            r5 = r7
        L5a:
            r7 = r5
        L5b:
            return r7
    }

    public final void i(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.d(r3)
            if (r0 >= 0) goto L7
            int r0 = ~r0
        L7:
            java.lang.Object[] r1 = r2.f4336b
            r1[r0] = r3
            java.lang.Object[] r3 = r2.f4337c
            r3[r0] = r4
            return
    }

    public final java.lang.String toString() {
            r18 = this;
            r0 = r18
            int r1 = r0.f4339e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            java.lang.Object[] r2 = r0.f4336b
            java.lang.Object[] r3 = r0.f4337c
            long[] r4 = r0.f4335a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L75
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
            if (r11 == 0) goto L70
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r6
        L38:
            if (r13 >= r11) goto L6e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L6a
            int r14 = r7 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            java.lang.String r16 = "(this)"
            if (r15 != r0) goto L50
            r15 = r16
        L50:
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            if (r14 != r0) goto L5c
            r14 = r16
        L5c:
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f4339e
            if (r8 >= r14) goto L6a
            java.lang.String r14 = ", "
            r1.append(r14)
        L6a:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L6e:
            if (r11 != r12) goto L75
        L70:
            if (r7 == r5) goto L75
            int r7 = r7 + 1
            goto L1e
        L75:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "s.append('}').toString()"
            D1.i.d(r1, r2)
            return r1
    }
}
