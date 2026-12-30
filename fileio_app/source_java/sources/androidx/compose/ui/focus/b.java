package androidx.compose.ui.focus;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements X.h {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0840q f3541a;

    /* renamed from: b  reason: collision with root package name */
    public final r0.C0838p f3542b;

    /* renamed from: c  reason: collision with root package name */
    public final X.e f3543c;

    /* renamed from: d  reason: collision with root package name */
    public final X.e f3544d;

    /* renamed from: e  reason: collision with root package name */
    public final r0.r f3545e;

    /* renamed from: f  reason: collision with root package name */
    public final X.t f3546f;

    /* renamed from: g  reason: collision with root package name */
    public final X.f f3547g;

    /* renamed from: h  reason: collision with root package name */
    public final A.V f3548h;

    /* renamed from: i  reason: collision with root package name */
    public final S.q f3549i;

    /* renamed from: j  reason: collision with root package name */
    public j.u f3550j;

    public b(r0.C0838p r9, r0.C0840q r10, r0.C0838p r11, X.e r12, X.e r13, r0.r r14) {
            r8 = this;
            r8.<init>()
            r8.f3541a = r10
            r8.f3542b = r11
            r8.f3543c = r12
            r8.f3544d = r13
            r8.f3545e = r14
            X.t r10 = new X.t
            r10.<init>()
            r8.f3546f = r10
            X.f r10 = new X.f
            X.e r11 = new X.e
            java.lang.Class<androidx.compose.ui.focus.b> r3 = androidx.compose.ui.focus.b.class
            java.lang.String r4 = "invalidateOwnerFocusState"
            r1 = 0
            java.lang.String r5 = "invalidateOwnerFocusState()V"
            r6 = 0
            r7 = 1
            r0 = r11
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.<init>(r9, r11)
            r8.f3547g = r10
            A.V r9 = new A.V
            r9.<init>()
            r8.f3548h = r9
            androidx.compose.ui.focus.FocusPropertiesElement r9 = new androidx.compose.ui.focus.FocusPropertiesElement
            X.m r10 = new X.m
            r10.<init>()
            r9.<init>(r10)
            androidx.compose.ui.focus.FocusOwnerImpl$modifier$2 r10 = new androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
            r10.<init>(r8)
            S.q r9 = r9.i(r10)
            r8.f3549i = r9
            return
    }

    public final boolean a(int r5, boolean r6, boolean r7) {
            r4 = this;
            A.V r0 = r4.f3548h
            X.g r1 = X.g.f3051g
            boolean r2 = r0.f64b     // Catch: java.lang.Throwable -> Lc
            if (r2 == 0) goto Le
            A.V.a(r0)     // Catch: java.lang.Throwable -> Lc
            goto Le
        Lc:
            r5 = move-exception
            goto L40
        Le:
            r2 = 1
            r0.f64b = r2     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r3 = r0.f66d     // Catch: java.lang.Throwable -> Lc
            I.d r3 = (I.d) r3     // Catch: java.lang.Throwable -> Lc
            r3.b(r1)     // Catch: java.lang.Throwable -> Lc
            X.t r1 = r4.f3546f
            if (r6 != 0) goto L2f
            int r5 = X.d.u(r1, r5)     // Catch: java.lang.Throwable -> Lc
            int r5 = m.AbstractC0457g.c(r5)     // Catch: java.lang.Throwable -> Lc
            if (r5 == r2) goto L2d
            r3 = 2
            if (r5 == r3) goto L2d
            r3 = 3
            if (r5 == r3) goto L2d
            goto L2f
        L2d:
            r5 = 0
            goto L33
        L2f:
            boolean r5 = X.d.e(r1, r6, r2)     // Catch: java.lang.Throwable -> Lc
        L33:
            A.V.b(r0)
            if (r5 == 0) goto L3f
            if (r7 == 0) goto L3f
            X.e r6 = r4.f3543c
            r6.invoke()
        L3f:
            return r5
        L40:
            A.V.b(r0)
            throw r5
    }

    public final boolean b(android.view.KeyEvent r41, kotlin.jvm.functions.Function0 r42) {
            r40 = this;
            r0 = r40
            r1 = r41
            X.f r2 = r0.f3547g
            boolean r2 = r2.a()
            r3 = 0
            if (r2 == 0) goto L15
            java.lang.String r1 = "FocusRelatedWarning: Dispatching key event while focus system is invalidated."
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r1)
            return r3
        L15:
            long r4 = i0.c.u(r41)
            int r2 = i0.c.A(r41)
            r6 = 2
            boolean r6 = Y.h.o(r2, r6)
            r8 = 3
            r9 = 1
            r15 = 6
            r16 = 1
            r18 = 0
            r20 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r22 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            r24 = 63
            r25 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            if (r6 == 0) goto L2cc
            j.u r2 = r0.f3550j
            if (r2 != 0) goto L45
            j.u r2 = new j.u
            r2.<init>(r8)
            r0.f3550j = r2
        L45:
            r6 = r2
            int r2 = java.lang.Long.hashCode(r4)
            int r2 = r2 * r25
            int r26 = r2 << 16
            r2 = r2 ^ r26
            int r7 = r2 >>> 7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r3 = r6.f4314c
            r27 = r7 & r3
            r28 = r27
            r27 = 0
        L5c:
            long[] r14 = r6.f4312a
            int r29 = r28 >> 3
            r30 = r28 & 7
            int r10 = r30 << 3
            r31 = r14[r29]
            long r31 = r31 >>> r10
            int r29 = r29 + 1
            r29 = r14[r29]
            int r11 = 64 - r10
            long r29 = r29 << r11
            long r10 = (long) r10
            long r10 = -r10
            long r10 = r10 >> r24
            long r10 = r29 & r10
            long r10 = r31 | r10
            long r12 = (long) r2
            long r31 = r12 * r22
            long r8 = r10 ^ r31
            long r31 = r8 - r22
            long r8 = ~r8
            long r8 = r31 & r8
            long r8 = r8 & r20
        L84:
            int r31 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r31 == 0) goto La4
            int r31 = java.lang.Long.numberOfTrailingZeros(r8)
            r14 = 3
            int r31 = r31 >> 3
            int r31 = r28 + r31
            r31 = r31 & r3
            long[] r14 = r6.f4313b
            r33 = r14[r31]
            int r14 = (r33 > r4 ? 1 : (r33 == r4 ? 0 : -1))
            if (r14 != 0) goto L9f
            r35 = r4
            goto L2b2
        L9f:
            long r33 = r8 - r16
            long r8 = r8 & r33
            goto L84
        La4:
            long r8 = ~r10
            long r8 = r8 << r15
            long r8 = r8 & r10
            long r8 = r8 & r20
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 == 0) goto L2ba
            int r2 = r6.b(r7)
            int r3 = r6.f4316e
            r8 = 128(0x80, double:6.3E-322)
            if (r3 != 0) goto Lcb
            long[] r3 = r6.f4312a
            int r10 = r2 >> 3
            r10 = r3[r10]
            r3 = r2 & 7
            r14 = 3
            int r3 = r3 << r14
            long r10 = r10 >> r3
            r15 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r15
            r15 = 254(0xfe, double:1.255E-321)
            int r3 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r3 != 0) goto Ld1
        Lcb:
            r35 = r4
            r37 = r12
            goto L277
        Ld1:
            int r2 = r6.f4314c
            r3 = 8
            if (r2 <= r3) goto L1fc
            int r3 = r6.f4315d
            long r10 = (long) r3
            r15 = 32
            long r10 = r10 * r15
            long r2 = (long) r2
            r15 = 25
            long r2 = r2 * r15
            r15 = -9223372036854775808
            long r10 = r10 ^ r15
            long r2 = r2 ^ r15
            int r2 = java.lang.Long.compare(r10, r2)
            if (r2 > 0) goto L1fc
            long[] r2 = r6.f4312a
            int r3 = r6.f4314c
            long[] r10 = r6.f4313b
            j.F.a(r2, r3)
            r11 = 0
            r14 = -1
        Lf6:
            if (r11 == r3) goto L1eb
            int r17 = r11 >> 3
            r20 = r2[r17]
            r22 = r11 & 7
            r23 = 3
            int r22 = r22 << 3
            long r20 = r20 >> r22
            r27 = 255(0xff, double:1.26E-321)
            long r20 = r20 & r27
            int r24 = (r20 > r8 ? 1 : (r20 == r8 ? 0 : -1))
            if (r24 != 0) goto L114
            int r14 = r11 + 1
            r39 = r14
            r14 = r11
            r11 = r39
            goto Lf6
        L114:
            r27 = 254(0xfe, double:1.255E-321)
            int r20 = (r20 > r27 ? 1 : (r20 == r27 ? 0 : -1))
            if (r20 == 0) goto L11d
            int r11 = r11 + 1
            goto Lf6
        L11d:
            r20 = r10[r11]
            int r20 = java.lang.Long.hashCode(r20)
            int r20 = r20 * r25
            int r21 = r20 << 16
            r20 = r20 ^ r21
            int r8 = r20 >>> 7
            int r9 = r6.b(r8)
            r8 = r8 & r3
            int r21 = r9 - r8
            r21 = r21 & r3
            r24 = 8
            int r15 = r21 / 8
            int r8 = r11 - r8
            r8 = r8 & r3
            int r8 = r8 / 8
            r33 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r15 != r8) goto L16c
            r8 = r20 & 127(0x7f, float:1.78E-43)
            long r8 = (long) r8
            r15 = r2[r17]
            r20 = 255(0xff, double:1.26E-321)
            long r0 = r20 << r22
            long r0 = ~r0
            long r0 = r0 & r15
            long r8 = r8 << r22
            long r0 = r0 | r8
            r2[r17] = r0
            int r0 = r2.length
            r1 = 1
            int r0 = r0 - r1
            r1 = 0
            r8 = r2[r1]
            long r8 = r8 & r33
            r15 = -9223372036854775808
            long r8 = r8 | r15
            r2[r0] = r8
            int r11 = r11 + 1
            r0 = r40
            r1 = r41
            r8 = 128(0x80, double:6.3E-322)
            r15 = -9223372036854775808
            goto Lf6
        L16c:
            int r0 = r9 >> 3
            r15 = r2[r0]
            r1 = r9 & 7
            r8 = 3
            int r1 = r1 << r8
            long r23 = r15 >> r1
            r29 = 255(0xff, double:1.26E-321)
            long r23 = r23 & r29
            r27 = 128(0x80, double:6.3E-322)
            int r21 = (r23 > r27 ? 1 : (r23 == r27 ? 0 : -1))
            if (r21 != 0) goto L1a6
            r14 = r20 & 127(0x7f, float:1.78E-43)
            r21 = r9
            long r8 = (long) r14
            r35 = r4
            long r4 = r29 << r1
            long r4 = ~r4
            long r4 = r4 & r15
            long r8 = r8 << r1
            long r4 = r4 | r8
            r2[r0] = r4
            r0 = r2[r17]
            long r4 = r29 << r22
            long r4 = ~r4
            long r0 = r0 & r4
            r4 = 128(0x80, double:6.3E-322)
            long r8 = r4 << r22
            long r0 = r0 | r8
            r2[r17] = r0
            r0 = r10[r11]
            r10[r21] = r0
            r10[r11] = r18
            r14 = r11
            r37 = r12
            goto L1d0
        L1a6:
            r35 = r4
            r21 = r9
            r4 = r20 & 127(0x7f, float:1.78E-43)
            long r4 = (long) r4
            r37 = r12
            r8 = 255(0xff, double:1.26E-321)
            long r12 = r8 << r1
            long r8 = ~r12
            long r8 = r8 & r15
            long r4 = r4 << r1
            long r4 = r4 | r8
            r2[r0] = r4
            r0 = -1
            if (r14 != r0) goto L1c2
            int r0 = r11 + 1
            int r14 = j.F.b(r2, r0, r3)
        L1c2:
            r0 = r10[r21]
            r10[r14] = r0
            r0 = r10[r11]
            r10[r21] = r0
            r0 = r10[r14]
            r10[r11] = r0
            int r11 = r11 + (-1)
        L1d0:
            int r0 = r2.length
            r1 = 1
            int r0 = r0 - r1
            r4 = 0
            r8 = r2[r4]
            long r4 = r8 & r33
            r8 = -9223372036854775808
            long r4 = r4 | r8
            r2[r0] = r4
            int r11 = r11 + r1
            r0 = r40
            r1 = r41
            r15 = r8
            r4 = r35
            r12 = r37
            r8 = 128(0x80, double:6.3E-322)
            goto Lf6
        L1eb:
            r35 = r4
            r37 = r12
            int r0 = r6.f4314c
            int r0 = j.F.c(r0)
            int r1 = r6.f4315d
            int r0 = r0 - r1
            r6.f4316e = r0
            goto L270
        L1fc:
            r35 = r4
            r37 = r12
            int r0 = r6.f4314c
            int r0 = j.F.d(r0)
            long[] r1 = r6.f4312a
            long[] r2 = r6.f4313b
            int r3 = r6.f4314c
            r6.c(r0)
            long[] r0 = r6.f4312a
            long[] r4 = r6.f4313b
            int r5 = r6.f4314c
            r8 = 0
        L216:
            if (r8 >= r3) goto L270
            int r9 = r8 >> 3
            r9 = r1[r9]
            r11 = r8 & 7
            r12 = 3
            int r11 = r11 << r12
            long r9 = r9 >> r11
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L265
            r9 = r2[r8]
            int r11 = java.lang.Long.hashCode(r9)
            int r11 = r11 * r25
            int r12 = r11 << 16
            r11 = r11 ^ r12
            int r12 = r11 >>> 7
            int r12 = r6.b(r12)
            r11 = r11 & 127(0x7f, float:1.78E-43)
            long r14 = (long) r11
            int r11 = r12 >> 3
            r13 = r12 & 7
            r16 = 3
            int r13 = r13 << 3
            r17 = r0[r11]
            r21 = r1
            r22 = r2
            r19 = 255(0xff, double:1.26E-321)
            long r1 = r19 << r13
            long r1 = ~r1
            long r1 = r17 & r1
            long r13 = r14 << r13
            long r1 = r1 | r13
            r0[r11] = r1
            int r11 = r12 + (-7)
            r11 = r11 & r5
            r13 = r5 & 7
            int r11 = r11 + r13
            r13 = 3
            int r11 = r11 >> r13
            r0[r11] = r1
            r4[r12] = r9
            goto L269
        L265:
            r21 = r1
            r22 = r2
        L269:
            int r8 = r8 + 1
            r1 = r21
            r2 = r22
            goto L216
        L270:
            int r0 = r6.b(r7)
            r31 = r0
            goto L279
        L277:
            r31 = r2
        L279:
            int r0 = r6.f4315d
            r1 = 1
            int r0 = r0 + r1
            r6.f4315d = r0
            int r0 = r6.f4316e
            long[] r1 = r6.f4312a
            int r2 = r31 >> 3
            r3 = r1[r2]
            r5 = r31 & 7
            r7 = 3
            int r5 = r5 << r7
            long r7 = r3 >> r5
            r9 = 255(0xff, double:1.26E-321)
            long r7 = r7 & r9
            r11 = 128(0x80, double:6.3E-322)
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L298
            r7 = 1
            goto L299
        L298:
            r7 = 0
        L299:
            int r0 = r0 - r7
            r6.f4316e = r0
            int r0 = r6.f4314c
            long r7 = r9 << r5
            long r7 = ~r7
            long r3 = r3 & r7
            long r7 = r37 << r5
            long r3 = r3 | r7
            r1[r2] = r3
            int r2 = r31 + (-7)
            r2 = r2 & r0
            r0 = r0 & 7
            int r2 = r2 + r0
            r0 = 3
            int r0 = r2 >> 3
            r1[r0] = r3
        L2b2:
            long[] r0 = r6.f4313b
            r0[r31] = r35
        L2b6:
            r1 = r40
            goto L37e
        L2ba:
            r35 = r4
            r0 = 8
            int r27 = r27 + 8
            int r28 = r28 + r27
            r28 = r28 & r3
            r0 = r40
            r1 = r41
            r8 = 3
            r9 = 1
            goto L5c
        L2cc:
            r35 = r4
            r0 = r9
            boolean r1 = Y.h.o(r2, r0)
            if (r1 == 0) goto L2b6
            r1 = r40
            j.u r2 = r1.f3550j
            if (r2 == 0) goto L37c
            r3 = r35
            boolean r2 = r2.a(r3)
            if (r2 != r0) goto L37c
            j.u r0 = r1.f3550j
            if (r0 == 0) goto L37e
            int r2 = java.lang.Long.hashCode(r3)
            int r2 = r2 * r25
            int r5 = r2 << 16
            r2 = r2 ^ r5
            r5 = r2 & 127(0x7f, float:1.78E-43)
            int r6 = r0.f4314c
            int r2 = r2 >>> 7
            r2 = r2 & r6
            r7 = 0
        L2f8:
            long[] r8 = r0.f4312a
            int r9 = r2 >> 3
            r10 = r2 & 7
            r11 = 3
            int r10 = r10 << r11
            r11 = r8[r9]
            long r11 = r11 >>> r10
            r13 = 1
            int r9 = r9 + r13
            r27 = r8[r9]
            int r8 = 64 - r10
            long r8 = r27 << r8
            long r14 = (long) r10
            long r14 = -r14
            long r14 = r14 >> r24
            long r8 = r8 & r14
            long r8 = r8 | r11
            long r10 = (long) r5
            long r10 = r10 * r22
            long r10 = r10 ^ r8
            long r14 = r10 - r22
            long r10 = ~r10
            long r10 = r10 & r14
            long r10 = r10 & r20
        L31b:
            int r12 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r12 == 0) goto L335
            int r12 = java.lang.Long.numberOfTrailingZeros(r10)
            r14 = 3
            int r12 = r12 >> r14
            int r12 = r12 + r2
            r12 = r12 & r6
            long[] r15 = r0.f4313b
            r27 = r15[r12]
            int r15 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r15 != 0) goto L330
            goto L340
        L330:
            long r27 = r10 - r16
            long r10 = r10 & r27
            goto L31b
        L335:
            long r10 = ~r8
            r12 = 6
            long r10 = r10 << r12
            long r8 = r8 & r10
            long r8 = r8 & r20
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 == 0) goto L36f
            r12 = -1
        L340:
            if (r12 < 0) goto L37e
            int r2 = r0.f4315d
            r3 = 1
            int r2 = r2 - r3
            r0.f4315d = r2
            long[] r2 = r0.f4312a
            int r0 = r0.f4314c
            int r3 = r12 >> 3
            r4 = r12 & 7
            r5 = 3
            int r4 = r4 << r5
            r5 = r2[r3]
            r8 = 255(0xff, double:1.26E-321)
            long r7 = r8 << r4
            long r7 = ~r7
            long r5 = r5 & r7
            r10 = 254(0xfe, double:1.255E-321)
            long r7 = r10 << r4
            long r4 = r5 | r7
            r2[r3] = r4
            int r12 = r12 + (-7)
            r3 = r12 & r0
            r0 = r0 & 7
            int r3 = r3 + r0
            r13 = 3
            int r0 = r3 >> 3
            r2[r0] = r4
            goto L37e
        L36f:
            r8 = 255(0xff, double:1.26E-321)
            r10 = 254(0xfe, double:1.255E-321)
            r13 = 3
            r14 = 8
            int r7 = r7 + r14
            int r2 = r2 + r7
            r2 = r2 & r6
            r15 = r12
            goto L2f8
        L37c:
            r0 = 0
            return r0
        L37e:
            X.t r0 = r1.f3546f
            X.t r2 = X.d.g(r0)
            r3 = 0
            r4 = 16
            java.lang.String r5 = "visitAncestors called on an unattached node"
            if (r2 == 0) goto L3b5
            S.p r6 = r2.f2861d
            boolean r7 = r6.f2873p
            if (r7 == 0) goto L3af
            int r7 = r6.f2864g
            r7 = r7 & 9216(0x2400, float:1.2914E-41)
            if (r7 == 0) goto L3ab
            S.p r6 = r6.f2866i
            r7 = r3
        L39a:
            if (r6 == 0) goto L3ac
            int r8 = r6.f2863f
            r9 = r8 & 9216(0x2400, float:1.2914E-41)
            if (r9 == 0) goto L3a8
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L3a7
            goto L3ac
        L3a7:
            r7 = r6
        L3a8:
            S.p r6 = r6.f2866i
            goto L39a
        L3ab:
            r7 = r3
        L3ac:
            if (r7 != 0) goto L4d7
            goto L3b5
        L3af:
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            Y.h.I(r0)
            throw r3
        L3b5:
            if (r2 == 0) goto L449
            S.p r6 = r2.f2861d
            boolean r7 = r6.f2873p
            if (r7 == 0) goto L443
            q0.D r2 = q0.AbstractC0754f.t(r2)
        L3c1:
            if (r2 == 0) goto L438
            G.t r7 = r2.f6120y
            java.lang.Object r7 = r7.f1561f
            S.p r7 = (S.p) r7
            int r7 = r7.f2864g
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L427
        L3cf:
            if (r6 == 0) goto L427
            int r7 = r6.f2863f
            r7 = r7 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L424
            r8 = r3
            r7 = r6
        L3d9:
            if (r7 == 0) goto L424
            boolean r9 = r7 instanceof i0.d
            if (r9 == 0) goto L3e1
            goto L439
        L3e1:
            int r9 = r7.f2863f
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L41f
            boolean r9 = r7 instanceof q0.AbstractC0761m
            if (r9 == 0) goto L41f
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = 0
        L3f4:
            if (r10 == 0) goto L418
            int r11 = r10.f2863f
            r11 = r11 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto L415
            int r7 = r7 + 1
            r11 = 1
            if (r7 != r11) goto L403
            r8 = r10
            goto L415
        L403:
            if (r9 != 0) goto L40c
            I.d r9 = new I.d
            S.p[] r11 = new S.p[r4]
            r9.<init>(r11)
        L40c:
            if (r8 == 0) goto L412
            r9.b(r8)
            r8 = r3
        L412:
            r9.b(r10)
        L415:
            S.p r10 = r10.f2866i
            goto L3f4
        L418:
            r10 = 1
            if (r7 != r10) goto L41e
            r7 = r8
            r8 = r9
            goto L3d9
        L41e:
            r8 = r9
        L41f:
            S.p r7 = q0.AbstractC0754f.f(r8)
            goto L3d9
        L424:
            S.p r6 = r6.f2865h
            goto L3cf
        L427:
            q0.D r2 = r2.s()
            if (r2 == 0) goto L436
            G.t r6 = r2.f6120y
            if (r6 == 0) goto L436
            java.lang.Object r6 = r6.f1560e
            q0.n0 r6 = (q0.n0) r6
            goto L3c1
        L436:
            r6 = r3
            goto L3c1
        L438:
            r7 = r3
        L439:
            i0.d r7 = (i0.d) r7
            if (r7 == 0) goto L449
            S.p r7 = (S.p) r7
            S.p r7 = r7.f2861d
            goto L4d7
        L443:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L449:
            S.p r2 = r0.f2861d
            boolean r6 = r2.f2873p
            if (r6 == 0) goto L665
            S.p r2 = r2.f2865h
            q0.D r0 = q0.AbstractC0754f.t(r0)
        L455:
            if (r0 == 0) goto L4cc
            G.t r6 = r0.f6120y
            java.lang.Object r6 = r6.f1561f
            S.p r6 = (S.p) r6
            int r6 = r6.f2864g
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L4bb
        L463:
            if (r2 == 0) goto L4bb
            int r6 = r2.f2863f
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L4b8
            r6 = r2
            r7 = r3
        L46d:
            if (r6 == 0) goto L4b8
            boolean r8 = r6 instanceof i0.d
            if (r8 == 0) goto L475
            goto L4cd
        L475:
            int r8 = r6.f2863f
            r8 = r8 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L4b3
            boolean r8 = r6 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L4b3
            r8 = r6
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = 0
        L488:
            if (r9 == 0) goto L4ac
            int r10 = r9.f2863f
            r10 = r10 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L4a9
            int r6 = r6 + 1
            r10 = 1
            if (r6 != r10) goto L497
            r7 = r9
            goto L4a9
        L497:
            if (r8 != 0) goto L4a0
            I.d r8 = new I.d
            S.p[] r10 = new S.p[r4]
            r8.<init>(r10)
        L4a0:
            if (r7 == 0) goto L4a6
            r8.b(r7)
            r7 = r3
        L4a6:
            r8.b(r9)
        L4a9:
            S.p r9 = r9.f2866i
            goto L488
        L4ac:
            r9 = 1
            if (r6 != r9) goto L4b2
            r6 = r7
            r7 = r8
            goto L46d
        L4b2:
            r7 = r8
        L4b3:
            S.p r6 = q0.AbstractC0754f.f(r7)
            goto L46d
        L4b8:
            S.p r2 = r2.f2865h
            goto L463
        L4bb:
            q0.D r0 = r0.s()
            if (r0 == 0) goto L4ca
            G.t r2 = r0.f6120y
            if (r2 == 0) goto L4ca
            java.lang.Object r2 = r2.f1560e
            q0.n0 r2 = (q0.n0) r2
            goto L455
        L4ca:
            r2 = r3
            goto L455
        L4cc:
            r6 = r3
        L4cd:
            i0.d r6 = (i0.d) r6
            if (r6 == 0) goto L4d6
            S.p r6 = (S.p) r6
            S.p r7 = r6.f2861d
            goto L4d7
        L4d6:
            r7 = r3
        L4d7:
            if (r7 == 0) goto L65c
            S.p r0 = r7.f2861d
            boolean r2 = r0.f2873p
            if (r2 == 0) goto L65e
            S.p r0 = r0.f2865h
            q0.D r2 = q0.AbstractC0754f.t(r7)
            r5 = r3
        L4e6:
            if (r2 == 0) goto L566
            G.t r6 = r2.f6120y
            java.lang.Object r6 = r6.f1561f
            S.p r6 = (S.p) r6
            int r6 = r6.f2864g
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L555
        L4f4:
            if (r0 == 0) goto L555
            int r6 = r0.f2863f
            r6 = r6 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L552
            r6 = r0
            r8 = r3
        L4fe:
            if (r6 == 0) goto L552
            boolean r9 = r6 instanceof i0.d
            if (r9 == 0) goto L50f
            if (r5 != 0) goto L50b
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L50b:
            r5.add(r6)
            goto L54d
        L50f:
            int r9 = r6.f2863f
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L54d
            boolean r9 = r6 instanceof q0.AbstractC0761m
            if (r9 == 0) goto L54d
            r9 = r6
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = r9
            r9 = r8
            r8 = r6
            r6 = 0
        L522:
            if (r10 == 0) goto L546
            int r11 = r10.f2863f
            r11 = r11 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto L543
            int r6 = r6 + 1
            r11 = 1
            if (r6 != r11) goto L531
            r8 = r10
            goto L543
        L531:
            if (r9 != 0) goto L53a
            I.d r9 = new I.d
            S.p[] r11 = new S.p[r4]
            r9.<init>(r11)
        L53a:
            if (r8 == 0) goto L540
            r9.b(r8)
            r8 = r3
        L540:
            r9.b(r10)
        L543:
            S.p r10 = r10.f2866i
            goto L522
        L546:
            r10 = 1
            if (r6 != r10) goto L54c
            r6 = r8
            r8 = r9
            goto L4fe
        L54c:
            r8 = r9
        L54d:
            S.p r6 = q0.AbstractC0754f.f(r8)
            goto L4fe
        L552:
            S.p r0 = r0.f2865h
            goto L4f4
        L555:
            q0.D r2 = r2.s()
            if (r2 == 0) goto L564
            G.t r0 = r2.f6120y
            if (r0 == 0) goto L564
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto L4e6
        L564:
            r0 = r3
            goto L4e6
        L566:
            if (r5 == 0) goto L587
            int r0 = r5.size()
            r2 = -1
            int r0 = r0 + r2
            if (r0 < 0) goto L587
        L570:
            int r2 = r0 + (-1)
            java.lang.Object r0 = r5.get(r0)
            i0.d r0 = (i0.d) r0
            r6 = r41
            boolean r0 = r0.n(r6)
            if (r0 == 0) goto L582
            r0 = 1
            return r0
        L582:
            if (r2 >= 0) goto L585
            goto L589
        L585:
            r0 = r2
            goto L570
        L587:
            r6 = r41
        L589:
            S.p r0 = r7.f2861d
            r2 = r3
        L58c:
            if (r0 == 0) goto L5dd
            boolean r8 = r0 instanceof i0.d
            if (r8 == 0) goto L59c
            i0.d r0 = (i0.d) r0
            boolean r0 = r0.n(r6)
            if (r0 == 0) goto L5d8
            r0 = 1
            return r0
        L59c:
            int r8 = r0.f2863f
            r8 = r8 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L5d8
            boolean r8 = r0 instanceof q0.AbstractC0761m
            if (r8 == 0) goto L5d8
            r8 = r0
            q0.m r8 = (q0.AbstractC0761m) r8
            S.p r8 = r8.f6326r
            r9 = r8
            r8 = r2
            r2 = 0
        L5ae:
            if (r9 == 0) goto L5d2
            int r10 = r9.f2863f
            r10 = r10 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L5cf
            int r2 = r2 + 1
            r10 = 1
            if (r2 != r10) goto L5bd
            r0 = r9
            goto L5cf
        L5bd:
            if (r8 != 0) goto L5c6
            I.d r8 = new I.d
            S.p[] r10 = new S.p[r4]
            r8.<init>(r10)
        L5c6:
            if (r0 == 0) goto L5cc
            r8.b(r0)
            r0 = r3
        L5cc:
            r8.b(r9)
        L5cf:
            S.p r9 = r9.f2866i
            goto L5ae
        L5d2:
            r9 = 1
            if (r2 != r9) goto L5d7
            r2 = r8
            goto L58c
        L5d7:
            r2 = r8
        L5d8:
            S.p r0 = q0.AbstractC0754f.f(r2)
            goto L58c
        L5dd:
            java.lang.Object r0 = r42.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5eb
            r0 = 1
            return r0
        L5eb:
            r0 = 1
            S.p r2 = r7.f2861d
            r7 = r3
        L5ef:
            if (r2 == 0) goto L641
            boolean r8 = r2 instanceof i0.d
            if (r8 == 0) goto L5fe
            i0.d r2 = (i0.d) r2
            boolean r2 = r2.r(r6)
            if (r2 == 0) goto L63b
            return r0
        L5fe:
            int r0 = r2.f2863f
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L63b
            boolean r0 = r2 instanceof q0.AbstractC0761m
            if (r0 == 0) goto L63b
            r0 = r2
            q0.m r0 = (q0.AbstractC0761m) r0
            S.p r0 = r0.f6326r
            r8 = r7
            r7 = r2
            r2 = 0
        L610:
            if (r0 == 0) goto L634
            int r9 = r0.f2863f
            r9 = r9 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L631
            int r2 = r2 + 1
            r9 = 1
            if (r2 != r9) goto L61f
            r7 = r0
            goto L631
        L61f:
            if (r8 != 0) goto L628
            I.d r8 = new I.d
            S.p[] r9 = new S.p[r4]
            r8.<init>(r9)
        L628:
            if (r7 == 0) goto L62e
            r8.b(r7)
            r7 = r3
        L62e:
            r8.b(r0)
        L631:
            S.p r0 = r0.f2866i
            goto L610
        L634:
            r0 = 1
            if (r2 != r0) goto L63a
            r2 = r7
            r7 = r8
            goto L5ef
        L63a:
            r7 = r8
        L63b:
            S.p r2 = q0.AbstractC0754f.f(r7)
            r0 = 1
            goto L5ef
        L641:
            if (r5 == 0) goto L65c
            int r0 = r5.size()
            r2 = 0
        L648:
            if (r2 >= r0) goto L65c
            java.lang.Object r3 = r5.get(r2)
            i0.d r3 = (i0.d) r3
            boolean r3 = r3.r(r6)
            if (r3 == 0) goto L658
            r3 = 1
            return r3
        L658:
            r3 = 1
            int r2 = r2 + 1
            goto L648
        L65c:
            r0 = 0
            goto L664
        L65e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
        L664:
            return r0
        L665:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r5)
            throw r0
    }

    public final java.lang.Boolean c(int r19, Y.e r20, kotlin.jvm.functions.Function1 r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            X.t r4 = r0.f3546f
            X.t r5 = X.d.g(r4)
            r0.r r6 = r0.f3545e
            r7 = 8
            r8 = 7
            r9 = 4
            r10 = 3
            r11 = 6
            r12 = 5
            r13 = 2
            r14 = 1
            if (r5 == 0) goto Ld4
            java.lang.Object r16 = r6.get()
            L0.k r16 = (L0.k) r16
            X.l r15 = r5.w0()
            boolean r17 = X.b.a(r1, r14)
            if (r17 == 0) goto L2f
            X.p r15 = r15.f3062b
            goto Lb0
        L2f:
            boolean r17 = X.b.a(r1, r13)
            if (r17 == 0) goto L39
            X.p r15 = r15.f3063c
            goto Lb0
        L39:
            boolean r17 = X.b.a(r1, r12)
            if (r17 == 0) goto L43
            X.p r15 = r15.f3064d
            goto Lb0
        L43:
            boolean r17 = X.b.a(r1, r11)
            if (r17 == 0) goto L4d
            X.p r15 = r15.f3065e
            goto Lb0
        L4d:
            boolean r17 = X.b.a(r1, r10)
            if (r17 == 0) goto L72
            int r11 = r16.ordinal()
            if (r11 == 0) goto L64
            if (r11 != r14) goto L5e
            X.p r11 = r15.f3069i
            goto L66
        L5e:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L64:
            X.p r11 = r15.f3068h
        L66:
            X.p r12 = X.p.f3073b
            if (r11 != r12) goto L6b
            r11 = 0
        L6b:
            if (r11 != 0) goto L70
            X.p r15 = r15.f3066f
            goto Lb0
        L70:
            r15 = r11
            goto Lb0
        L72:
            boolean r11 = X.b.a(r1, r9)
            if (r11 == 0) goto L95
            int r11 = r16.ordinal()
            if (r11 == 0) goto L89
            if (r11 != r14) goto L83
            X.p r11 = r15.f3068h
            goto L8b
        L83:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L89:
            X.p r11 = r15.f3069i
        L8b:
            X.p r12 = X.p.f3073b
            if (r11 != r12) goto L90
            r11 = 0
        L90:
            if (r11 != 0) goto L70
            X.p r15 = r15.f3067g
            goto Lb0
        L95:
            boolean r11 = X.b.a(r1, r8)
            if (r11 == 0) goto La3
            X.i r11 = r15.f3070j
            r11.getClass()
            X.p r15 = X.p.f3073b
            goto Lb0
        La3:
            boolean r11 = X.b.a(r1, r7)
            if (r11 == 0) goto Lcc
            X.i r11 = r15.f3071k
            r11.getClass()
            X.p r15 = X.p.f3073b
        Lb0:
            X.p r11 = X.p.f3074c
            boolean r11 = D1.i.a(r15, r11)
            if (r11 == 0) goto Lba
            r11 = 0
            return r11
        Lba:
            r11 = 0
            X.p r12 = X.p.f3073b
            boolean r12 = D1.i.a(r15, r12)
            if (r12 != 0) goto Ld6
            boolean r1 = r15.a(r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        Lcc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "invalid FocusDirection"
            r1.<init>(r2)
            throw r1
        Ld4:
            r11 = 0
            r5 = r11
        Ld6:
            java.lang.Object r6 = r6.get()
            L0.k r6 = (L0.k) r6
            P.h r12 = new P.h
            r12.<init>(r5, r0, r3)
            boolean r3 = X.b.a(r1, r14)
            if (r3 == 0) goto Le9
            r3 = r14
            goto Led
        Le9:
            boolean r3 = X.b.a(r1, r13)
        Led:
            if (r3 == 0) goto L112
            boolean r2 = X.b.a(r1, r14)
            if (r2 == 0) goto Lfa
            boolean r1 = X.d.k(r4, r12)
            goto L104
        Lfa:
            boolean r1 = X.b.a(r1, r13)
            if (r1 == 0) goto L10a
            boolean r1 = X.d.a(r4, r12)
        L104:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r1)
            goto L211
        L10a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This function should only be used for 1-D focus search"
            r1.<init>(r2)
            throw r1
        L112:
            boolean r3 = X.b.a(r1, r10)
            if (r3 == 0) goto L11a
            r3 = r14
            goto L11e
        L11a:
            boolean r3 = X.b.a(r1, r9)
        L11e:
            if (r3 == 0) goto L122
            r3 = r14
            goto L127
        L122:
            r3 = 5
            boolean r3 = X.b.a(r1, r3)
        L127:
            if (r3 == 0) goto L12b
            r3 = r14
            goto L130
        L12b:
            r3 = 6
            boolean r3 = X.b.a(r1, r3)
        L130:
            if (r3 == 0) goto L138
            java.lang.Boolean r15 = X.d.L(r1, r12, r4, r2)
            goto L211
        L138:
            boolean r3 = X.b.a(r1, r8)
            if (r3 == 0) goto L15d
            int r1 = r6.ordinal()
            if (r1 == 0) goto L14e
            if (r1 != r14) goto L148
            r9 = r10
            goto L14e
        L148:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L14e:
            X.t r1 = X.d.g(r4)
            if (r1 == 0) goto L15a
            java.lang.Boolean r15 = X.d.L(r9, r12, r1, r2)
            goto L211
        L15a:
            r15 = r11
            goto L211
        L15d:
            boolean r2 = X.b.a(r1, r7)
            if (r2 == 0) goto L212
            X.t r1 = X.d.g(r4)
            r2 = 0
            if (r1 == 0) goto L1f9
            S.p r3 = r1.f2861d
            boolean r5 = r3.f2873p
            if (r5 == 0) goto L1f1
            S.p r3 = r3.f2865h
            q0.D r1 = q0.AbstractC0754f.t(r1)
        L176:
            if (r1 == 0) goto L1f9
            G.t r5 = r1.f6120y
            java.lang.Object r5 = r5.f1561f
            S.p r5 = (S.p) r5
            int r5 = r5.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L1e0
        L184:
            if (r3 == 0) goto L1e0
            int r5 = r3.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L1dd
            r5 = r3
            r6 = r11
        L18e:
            if (r5 == 0) goto L1dd
            boolean r7 = r5 instanceof X.t
            if (r7 == 0) goto L1a0
            X.t r5 = (X.t) r5
            X.l r7 = r5.w0()
            boolean r7 = r7.f3061a
            if (r7 == 0) goto L1d8
            r15 = r5
            goto L1fa
        L1a0:
            int r7 = r5.f2863f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L1d8
            boolean r7 = r5 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L1d8
            r7 = r5
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = r2
        L1b0:
            if (r7 == 0) goto L1d5
            int r9 = r7.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L1d2
            int r8 = r8 + 1
            if (r8 != r14) goto L1be
            r5 = r7
            goto L1d2
        L1be:
            if (r6 != 0) goto L1c9
            I.d r6 = new I.d
            r9 = 16
            S.p[] r9 = new S.p[r9]
            r6.<init>(r9)
        L1c9:
            if (r5 == 0) goto L1cf
            r6.b(r5)
            r5 = r11
        L1cf:
            r6.b(r7)
        L1d2:
            S.p r7 = r7.f2866i
            goto L1b0
        L1d5:
            if (r8 != r14) goto L1d8
            goto L18e
        L1d8:
            S.p r5 = q0.AbstractC0754f.f(r6)
            goto L18e
        L1dd:
            S.p r3 = r3.f2865h
            goto L184
        L1e0:
            q0.D r1 = r1.s()
            if (r1 == 0) goto L1ef
            G.t r3 = r1.f6120y
            if (r3 == 0) goto L1ef
            java.lang.Object r3 = r3.f1560e
            q0.n0 r3 = (q0.n0) r3
            goto L176
        L1ef:
            r3 = r11
            goto L176
        L1f1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "visitAncestors called on an unattached node"
            r1.<init>(r2)
            throw r1
        L1f9:
            r15 = r11
        L1fa:
            if (r15 == 0) goto L20d
            boolean r1 = r15.equals(r4)
            if (r1 == 0) goto L203
            goto L20d
        L203:
            java.lang.Object r1 = r12.invoke(r15)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r2 = r1.booleanValue()
        L20d:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r2)
        L211:
            return r15
        L212:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Focus search invoked with invalid FocusDirection "
            r3.<init>(r4)
            java.lang.String r1 = X.b.b(r19)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public final boolean d(int r6) {
            r5 = this;
            D1.t r0 = new D1.t
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.f943d = r1
            X.e r1 = r5.f3544d
            java.lang.Object r1 = r1.invoke()
            Y.e r1 = (Y.e) r1
            D.f0 r2 = new D.f0
            r3 = 2
            r2.<init>(r6, r3, r0)
            java.lang.Boolean r1 = r5.c(r6, r1, r2)
            r2 = 0
            if (r1 == 0) goto L73
            java.lang.Object r3 = r0.f943d
            if (r3 != 0) goto L23
            goto L73
        L23:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = r1.equals(r3)
            r4 = 1
            if (r1 == 0) goto L35
            java.lang.Object r0 = r0.f943d
            boolean r0 = D1.i.a(r0, r3)
            if (r0 == 0) goto L35
            return r4
        L35:
            boolean r0 = X.b.a(r6, r4)
            if (r0 == 0) goto L3d
            r0 = r4
            goto L42
        L3d:
            r0 = 2
            boolean r0 = X.b.a(r6, r0)
        L42:
            if (r0 == 0) goto L61
            boolean r0 = r5.a(r6, r2, r2)
            if (r0 == 0) goto L60
            X.j r0 = new X.j
            r1 = 0
            r0.<init>(r6, r1)
            r1 = 0
            java.lang.Boolean r6 = r5.c(r6, r1, r0)
            if (r6 == 0) goto L5c
            boolean r6 = r6.booleanValue()
            goto L5d
        L5c:
            r6 = r2
        L5d:
            if (r6 == 0) goto L60
            r2 = r4
        L60:
            return r2
        L61:
            X.b r0 = new X.b
            r0.<init>(r6)
            r0.p r6 = r5.f3542b
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L73:
            return r2
    }
}
