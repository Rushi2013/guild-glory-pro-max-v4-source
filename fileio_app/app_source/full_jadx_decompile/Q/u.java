package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2664a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object f2665b;

    /* renamed from: c  reason: collision with root package name */
    public j.w f2666c;

    /* renamed from: d  reason: collision with root package name */
    public int f2667d;

    /* renamed from: e  reason: collision with root package name */
    public final A.Z f2668e;

    /* renamed from: f  reason: collision with root package name */
    public final j.z f2669f;

    /* renamed from: g  reason: collision with root package name */
    public final j.C f2670g;

    /* renamed from: h  reason: collision with root package name */
    public final I.d f2671h;

    /* renamed from: i  reason: collision with root package name */
    public final G.C0111o f2672i;

    /* renamed from: j  reason: collision with root package name */
    public int f2673j;

    /* renamed from: k  reason: collision with root package name */
    public final A.Z f2674k;

    /* renamed from: l  reason: collision with root package name */
    public final java.util.HashMap f2675l;

    public u(kotlin.jvm.functions.Function1 r2) {
            r1 = this;
            r1.<init>()
            r1.f2664a = r2
            r2 = -1
            r1.f2667d = r2
            A.Z r2 = new A.Z
            r0 = 9
            r2.<init>(r0)
            r1.f2668e = r2
            j.z r2 = new j.z
            r2.<init>()
            r1.f2669f = r2
            j.C r2 = new j.C
            r2.<init>()
            r1.f2670g = r2
            I.d r2 = new I.d
            r0 = 16
            G.F[] r0 = new G.F[r0]
            r2.<init>(r0)
            r1.f2671h = r2
            G.o r2 = new G.o
            r0 = 1
            r2.<init>(r0, r1)
            r1.f2672i = r2
            A.Z r2 = new A.Z
            r0 = 9
            r2.<init>(r0)
            r1.f2674k = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.f2675l = r2
            return
    }

    public final void a(java.lang.Object r21, A.h0 r22, kotlin.jvm.functions.Function0 r23) {
            r20 = this;
            r1 = r20
            r0 = r21
            java.lang.Object r2 = r1.f2665b
            j.w r3 = r1.f2666c
            int r4 = r1.f2667d
            r1.f2665b = r0
            j.z r5 = r1.f2669f
            java.lang.Object r0 = r5.e(r0)
            j.w r0 = (j.w) r0
            r1.f2666c = r0
            int r0 = r1.f2667d
            r5 = -1
            if (r0 != r5) goto L25
            Q.i r0 = Q.p.k()
            int r0 = r0.d()
            r1.f2667d = r0
        L25:
            G.o r0 = r1.f2672i
            I.d r5 = G.C0089d.A()
            r6 = 1
            r5.b(r0)     // Catch: java.lang.Throwable -> Lba
            r0 = r22
            r7 = r23
            Q.t.e(r7, r0)     // Catch: java.lang.Throwable -> Lba
            int r0 = r5.f1755f
            int r0 = r0 - r6
            r5.n(r0)
            java.lang.Object r0 = r1.f2665b
            D1.i.b(r0)
            int r5 = r1.f2667d
            j.w r7 = r1.f2666c
            if (r7 == 0) goto Lb3
            long[] r8 = r7.f4323a
            int r9 = r8.length
            int r9 = r9 + (-2)
            if (r9 < 0) goto Lb3
            r11 = 0
        L4f:
            r12 = r8[r11]
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto La9
            int r14 = r11 - r9
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r10 = 0
        L6c:
            if (r10 >= r14) goto La3
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r12 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L98
            int r16 = r11 << 3
            int r6 = r16 + r10
            java.lang.Object[] r15 = r7.f4324b
            r15 = r15[r6]
            r16 = r8
            int[] r8 = r7.f4325c
            r8 = r8[r6]
            if (r8 == r5) goto L8a
            r8 = 1
            goto L8b
        L8a:
            r8 = 0
        L8b:
            if (r8 == 0) goto L90
            r1.d(r0, r15)
        L90:
            if (r8 == 0) goto L95
            r7.e(r6)
        L95:
            r6 = 8
            goto L9b
        L98:
            r16 = r8
            r6 = r15
        L9b:
            long r12 = r12 >> r6
            int r10 = r10 + 1
            r15 = r6
            r8 = r16
            r6 = 1
            goto L6c
        La3:
            r16 = r8
            r6 = r15
            if (r14 != r6) goto Lb3
            goto Lab
        La9:
            r16 = r8
        Lab:
            if (r11 == r9) goto Lb3
            int r11 = r11 + 1
            r8 = r16
            r6 = 1
            goto L4f
        Lb3:
            r1.f2665b = r2
            r1.f2666c = r3
            r1.f2667d = r4
            return
        Lba:
            r0 = move-exception
            int r2 = r5.f1755f
            r3 = 1
            int r2 = r2 - r3
            r5.n(r2)
            throw r0
    }

    public final boolean b(java.util.Set r46) {
            r45 = this;
            r0 = r45
            r1 = r46
            java.util.HashMap r2 = r0.f2675l
            boolean r3 = r1 instanceof I.f
            G.W r4 = G.W.f1429i
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            I.d r6 = r0.f2671h
            r11 = 7
            r12 = 2
            r15 = 8
            r16 = 1
            r17 = 0
            A.Z r7 = r0.f2674k
            A.Z r8 = r0.f2668e
            j.C r9 = r0.f2670g
            if (r3 == 0) goto L388
            I.f r1 = (I.f) r1
            j.C r1 = r1.f1766d
            java.lang.Object[] r3 = r1.f4237b
            long[] r1 = r1.f4236a
            int r10 = r1.length
            int r10 = r10 - r12
            if (r10 < 0) goto L382
            r12 = r17
            r23 = r12
        L2e:
            r13 = r1[r12]
            r46 = r1
            long r0 = ~r13
            long r0 = r0 << r11
            long r0 = r0 & r13
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r24
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 == 0) goto L360
            int r0 = r12 - r10
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r0 = 8 - r0
            r1 = r17
        L49:
            if (r1 >= r0) goto L349
            r20 = 255(0xff, double:1.26E-321)
            long r26 = r13 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r26 = (r26 > r18 ? 1 : (r26 == r18 ? 0 : -1))
            if (r26 >= 0) goto L31b
            int r26 = r12 << 3
            int r26 = r26 + r1
            r15 = r3[r26]
            boolean r11 = r15 instanceof Q.y
            if (r11 == 0) goto L7f
            r11 = r15
            Q.y r11 = (Q.y) r11
            r28 = r3
            r3 = 2
            boolean r11 = r11.e(r3)
            if (r11 != 0) goto L81
            r31 = r0
            r32 = r1
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            goto L318
        L7f:
            r28 = r3
        L81:
            java.lang.Object r3 = r7.f81e
            j.z r3 = (j.z) r3
            boolean r3 = r3.b(r15)
            if (r3 == 0) goto L2a6
            java.lang.Object r3 = r7.f81e
            j.z r3 = (j.z) r3
            java.lang.Object r3 = r3.e(r15)
            if (r3 == 0) goto L2a6
            boolean r11 = r3 instanceof j.C
            if (r11 == 0) goto L20f
            j.C r3 = (j.C) r3
            java.lang.Object[] r11 = r3.f4237b
            long[] r3 = r3.f4236a
            r29 = r4
            int r4 = r3.length
            r22 = 2
            int r4 = r4 + (-2)
            r31 = r0
            r32 = r1
            if (r4 < 0) goto L1fb
            r30 = r7
            r7 = r17
        Lb0:
            r0 = r3[r7]
            r33 = r12
            r34 = r13
            long r12 = ~r0
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r0
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r24
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L1d8
            int r12 = r7 - r4
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r13 = r17
        Ld0:
            if (r13 >= r12) goto L1c3
            r20 = 255(0xff, double:1.26E-321)
            long r36 = r0 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r14 = (r36 > r18 ? 1 : (r36 == r18 ? 0 : -1))
            if (r14 >= 0) goto L1a1
            int r14 = r7 << 3
            int r14 = r14 + r13
            r14 = r11[r14]
            G.F r14 = (G.F) r14
            D1.i.c(r14, r5)
            r36 = r3
            java.lang.Object r3 = r2.get(r14)
            r37 = r11
            G.W r11 = r14.f1331f
            r38 = r5
            if (r11 != 0) goto Lf6
            r11 = r29
        Lf6:
            G.E r5 = r14.h()
            java.lang.Object r5 = r5.f1314f
            boolean r3 = r11.a(r5, r3)
            if (r3 != 0) goto L193
            java.lang.Object r3 = r8.f81e
            j.z r3 = (j.z) r3
            java.lang.Object r3 = r3.e(r14)
            if (r3 == 0) goto L17c
            boolean r5 = r3 instanceof j.C
            if (r5 == 0) goto L185
            j.C r3 = (j.C) r3
            java.lang.Object[] r5 = r3.f4237b
            long[] r3 = r3.f4236a
            int r11 = r3.length
            r14 = 2
            int r11 = r11 - r14
            if (r11 < 0) goto L17c
            r40 = r7
            r39 = r8
            r14 = r17
        L121:
            r7 = r3[r14]
            r41 = r2
            r42 = r3
            long r2 = ~r7
            r26 = 7
            long r2 = r2 << r26
            long r2 = r2 & r7
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r24
            int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r2 == 0) goto L16f
            int r2 = r14 - r11
            int r2 = ~r2
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r3 = r17
        L143:
            if (r3 >= r2) goto L168
            r20 = 255(0xff, double:1.26E-321)
            long r43 = r7 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r43 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r43 >= 0) goto L15f
            int r23 = r14 << 3
            int r23 = r23 + r3
            r43 = r10
            r10 = r5[r23]
            r9.a(r10)
            r23 = r16
        L15c:
            r10 = 8
            goto L162
        L15f:
            r43 = r10
            goto L15c
        L162:
            long r7 = r7 >> r10
            int r3 = r3 + 1
            r10 = r43
            goto L143
        L168:
            r43 = r10
            r10 = 8
            if (r2 != r10) goto L19e
            goto L171
        L16f:
            r43 = r10
        L171:
            if (r14 == r11) goto L19e
            int r14 = r14 + 1
            r2 = r41
            r3 = r42
            r10 = r43
            goto L121
        L17c:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            goto L19e
        L185:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            r9.a(r3)
            r23 = r16
            goto L19e
        L193:
            r41 = r2
            r40 = r7
            r39 = r8
            r43 = r10
            r6.b(r14)
        L19e:
            r2 = 8
            goto L1b0
        L1a1:
            r41 = r2
            r36 = r3
            r38 = r5
            r40 = r7
            r39 = r8
            r43 = r10
            r37 = r11
            goto L19e
        L1b0:
            long r0 = r0 >> r2
            int r13 = r13 + 1
            r3 = r36
            r11 = r37
            r5 = r38
            r8 = r39
            r7 = r40
            r2 = r41
            r10 = r43
            goto Ld0
        L1c3:
            r41 = r2
            r36 = r3
            r38 = r5
            r40 = r7
            r39 = r8
            r43 = r10
            r37 = r11
            r2 = 8
            if (r12 != r2) goto L209
            r0 = r40
            goto L1e5
        L1d8:
            r41 = r2
            r36 = r3
            r38 = r5
            r39 = r8
            r43 = r10
            r37 = r11
            r0 = r7
        L1e5:
            if (r0 == r4) goto L209
            int r7 = r0 + 1
            r12 = r33
            r13 = r34
            r3 = r36
            r11 = r37
            r5 = r38
            r8 = r39
            r2 = r41
            r10 = r43
            goto Lb0
        L1fb:
            r41 = r2
            r38 = r5
            r30 = r7
            r39 = r8
            r43 = r10
            r33 = r12
            r34 = r13
        L209:
            r2 = r39
            r0 = r41
            goto L2b8
        L20f:
            r31 = r0
            r32 = r1
            r41 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r39 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            G.F r3 = (G.F) r3
            r0 = r41
            java.lang.Object r1 = r0.get(r3)
            G.W r2 = r3.f1331f
            if (r2 != 0) goto L231
            r2 = r29
        L231:
            G.E r4 = r3.h()
            java.lang.Object r4 = r4.f1314f
            boolean r1 = r2.a(r4, r1)
            if (r1 != 0) goto L2a0
            r2 = r39
            java.lang.Object r1 = r2.f81e
            j.z r1 = (j.z) r1
            java.lang.Object r1 = r1.e(r3)
            if (r1 == 0) goto L2b8
            boolean r3 = r1 instanceof j.C
            if (r3 == 0) goto L29a
            j.C r1 = (j.C) r1
            java.lang.Object[] r3 = r1.f4237b
            long[] r1 = r1.f4236a
            int r4 = r1.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L2b8
            r5 = r17
        L25a:
            r7 = r1[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L295
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r11 = r17
        L275:
            if (r11 >= r10) goto L291
            r12 = 255(0xff, double:1.26E-321)
            long r36 = r7 & r12
            r12 = 128(0x80, double:6.3E-322)
            int r14 = (r36 > r12 ? 1 : (r36 == r12 ? 0 : -1))
            if (r14 >= 0) goto L28b
            int r12 = r5 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            r9.a(r12)
            r23 = r16
        L28b:
            r12 = 8
            long r7 = r7 >> r12
            int r11 = r11 + 1
            goto L275
        L291:
            r12 = 8
            if (r10 != r12) goto L2b8
        L295:
            if (r5 == r4) goto L2b8
            int r5 = r5 + 1
            goto L25a
        L29a:
            r9.a(r1)
            r23 = r16
            goto L2b8
        L2a0:
            r2 = r39
            r6.b(r3)
            goto L2b8
        L2a6:
            r31 = r0
            r32 = r1
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
        L2b8:
            java.lang.Object r1 = r2.f81e
            j.z r1 = (j.z) r1
            java.lang.Object r1 = r1.e(r15)
            if (r1 == 0) goto L318
            boolean r3 = r1 instanceof j.C
            if (r3 == 0) goto L313
            j.C r1 = (j.C) r1
            java.lang.Object[] r3 = r1.f4237b
            long[] r1 = r1.f4236a
            int r4 = r1.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L318
            r5 = r17
        L2d3:
            r7 = r1[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L30e
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L2ee:
            if (r10 >= r15) goto L30a
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L304
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L304:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L2ee
        L30a:
            r11 = 8
            if (r15 != r11) goto L318
        L30e:
            if (r5 == r4) goto L318
            int r5 = r5 + 1
            goto L2d3
        L313:
            r9.a(r1)
            r23 = r16
        L318:
            r1 = 8
            goto L330
        L31b:
            r31 = r0
            r32 = r1
            r0 = r2
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r43 = r10
            r33 = r12
            r34 = r13
            r1 = r15
        L330:
            long r13 = r34 >> r1
            int r3 = r32 + 1
            r15 = r1
            r8 = r2
            r1 = r3
            r3 = r28
            r4 = r29
            r7 = r30
            r12 = r33
            r5 = r38
            r10 = r43
            r11 = 7
            r2 = r0
            r0 = r31
            goto L49
        L349:
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r43 = r10
            r33 = r12
            r1 = r15
            r15 = r0
            r0 = r2
            r2 = r8
            if (r15 != r1) goto L385
            r1 = r33
            r10 = r43
            goto L36b
        L360:
            r0 = r2
            r28 = r3
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            r1 = r12
        L36b:
            if (r1 == r10) goto L385
            int r12 = r1 + 1
            r1 = r46
            r8 = r2
            r3 = r28
            r4 = r29
            r7 = r30
            r5 = r38
            r11 = 7
            r15 = 8
            r2 = r0
            r0 = r45
            goto L2e
        L382:
            r2 = r8
            r23 = r17
        L385:
            r1 = r2
            goto L629
        L388:
            r0 = r2
            r29 = r4
            r38 = r5
            r30 = r7
            r2 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r23 = r17
        L398:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L385
            java.lang.Object r3 = r1.next()
            boolean r4 = r3 instanceof Q.y
            if (r4 == 0) goto L3b5
            r4 = r3
            Q.y r4 = (Q.y) r4
            r5 = 2
            boolean r4 = r4.e(r5)
            if (r4 != 0) goto L3b5
            r46 = r1
            r1 = r2
            goto L624
        L3b5:
            r4 = r30
            java.lang.Object r5 = r4.f81e
            j.z r5 = (j.z) r5
            boolean r5 = r5.b(r3)
            if (r5 == 0) goto L5bb
            java.lang.Object r5 = r4.f81e
            j.z r5 = (j.z) r5
            java.lang.Object r5 = r5.e(r3)
            if (r5 == 0) goto L5bb
            boolean r7 = r5 instanceof j.C
            if (r7 == 0) goto L530
            j.C r5 = (j.C) r5
            java.lang.Object[] r7 = r5.f4237b
            long[] r5 = r5.f4236a
            int r8 = r5.length
            r10 = 2
            int r8 = r8 - r10
            if (r8 < 0) goto L520
            r10 = r17
        L3dc:
            r11 = r5[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r24
            int r13 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r13 == 0) goto L4fe
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r15 = 8 - r13
            r13 = r17
        L3f8:
            if (r13 >= r15) goto L4eb
            r20 = 255(0xff, double:1.26E-321)
            long r30 = r11 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r14 = (r30 > r18 ? 1 : (r30 == r18 ? 0 : -1))
            if (r14 >= 0) goto L4c9
            int r14 = r10 << 3
            int r14 = r14 + r13
            r14 = r7[r14]
            G.F r14 = (G.F) r14
            r46 = r1
            r1 = r38
            D1.i.c(r14, r1)
            java.lang.Object r1 = r0.get(r14)
            r30 = r4
            G.W r4 = r14.f1331f
            r28 = r5
            if (r4 != 0) goto L420
            r4 = r29
        L420:
            G.E r5 = r14.h()
            java.lang.Object r5 = r5.f1314f
            boolean r1 = r4.a(r5, r1)
            if (r1 != 0) goto L4bb
            java.lang.Object r1 = r2.f81e
            j.z r1 = (j.z) r1
            java.lang.Object r1 = r1.e(r14)
            if (r1 == 0) goto L4a6
            boolean r4 = r1 instanceof j.C
            if (r4 == 0) goto L4ad
            j.C r1 = (j.C) r1
            java.lang.Object[] r4 = r1.f4237b
            long[] r1 = r1.f4236a
            int r5 = r1.length
            r14 = 2
            int r5 = r5 - r14
            if (r5 < 0) goto L4a6
            r39 = r2
            r31 = r3
            r14 = r17
        L44b:
            r2 = r1[r14]
            r41 = r0
            r32 = r1
            long r0 = ~r2
            r26 = 7
            long r0 = r0 << r26
            long r0 = r0 & r2
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r24
            int r0 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            if (r0 == 0) goto L499
            int r0 = r14 - r5
            int r0 = ~r0
            int r0 = r0 >>> 31
            r1 = 8
            int r0 = 8 - r0
            r1 = r17
        L46d:
            if (r1 >= r0) goto L492
            r20 = 255(0xff, double:1.26E-321)
            long r33 = r2 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r33 = (r33 > r18 ? 1 : (r33 == r18 ? 0 : -1))
            if (r33 >= 0) goto L489
            int r23 = r14 << 3
            int r23 = r23 + r1
            r33 = r7
            r7 = r4[r23]
            r9.a(r7)
            r23 = r16
        L486:
            r7 = 8
            goto L48c
        L489:
            r33 = r7
            goto L486
        L48c:
            long r2 = r2 >> r7
            int r1 = r1 + 1
            r7 = r33
            goto L46d
        L492:
            r33 = r7
            r7 = 8
            if (r0 != r7) goto L4c6
            goto L49b
        L499:
            r33 = r7
        L49b:
            if (r14 == r5) goto L4c6
            int r14 = r14 + 1
            r1 = r32
            r7 = r33
            r0 = r41
            goto L44b
        L4a6:
            r41 = r0
            r39 = r2
            r31 = r3
            goto L4d5
        L4ad:
            r41 = r0
            r39 = r2
            r31 = r3
            r33 = r7
            r9.a(r1)
            r23 = r16
            goto L4c6
        L4bb:
            r41 = r0
            r39 = r2
            r31 = r3
            r33 = r7
            r6.b(r14)
        L4c6:
            r0 = 8
            goto L4d8
        L4c9:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
        L4d5:
            r33 = r7
            goto L4c6
        L4d8:
            long r11 = r11 >> r0
            int r13 = r13 + 1
            r1 = r46
            r5 = r28
            r4 = r30
            r3 = r31
            r7 = r33
            r2 = r39
            r0 = r41
            goto L3f8
        L4eb:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
            r33 = r7
            r0 = 8
            if (r15 != r0) goto L52a
            goto L50c
        L4fe:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            r28 = r5
            r33 = r7
        L50c:
            if (r10 == r8) goto L52a
            int r10 = r10 + 1
            r1 = r46
            r5 = r28
            r4 = r30
            r3 = r31
            r7 = r33
            r2 = r39
            r0 = r41
            goto L3dc
        L520:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
        L52a:
            r1 = r39
            r0 = r41
            goto L5c2
        L530:
            r41 = r0
            r46 = r1
            r39 = r2
            r31 = r3
            r30 = r4
            G.F r5 = (G.F) r5
            java.lang.Object r1 = r0.get(r5)
            G.W r2 = r5.f1331f
            if (r2 != 0) goto L546
            r2 = r29
        L546:
            G.E r3 = r5.h()
            java.lang.Object r3 = r3.f1314f
            boolean r1 = r2.a(r3, r1)
            if (r1 != 0) goto L5b5
            r1 = r39
            java.lang.Object r2 = r1.f81e
            j.z r2 = (j.z) r2
            java.lang.Object r2 = r2.e(r5)
            if (r2 == 0) goto L5c2
            boolean r3 = r2 instanceof j.C
            if (r3 == 0) goto L5af
            j.C r2 = (j.C) r2
            java.lang.Object[] r3 = r2.f4237b
            long[] r2 = r2.f4236a
            int r4 = r2.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L5c2
            r5 = r17
        L56f:
            r7 = r2[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L5aa
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L58a:
            if (r10 >= r15) goto L5a6
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L5a0
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L5a0:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L58a
        L5a6:
            r11 = 8
            if (r15 != r11) goto L5c2
        L5aa:
            if (r5 == r4) goto L5c2
            int r5 = r5 + 1
            goto L56f
        L5af:
            r9.a(r2)
            r23 = r16
            goto L5c2
        L5b5:
            r1 = r39
            r6.b(r5)
            goto L5c2
        L5bb:
            r46 = r1
            r1 = r2
            r31 = r3
            r30 = r4
        L5c2:
            java.lang.Object r2 = r1.f81e
            j.z r2 = (j.z) r2
            r3 = r31
            java.lang.Object r2 = r2.e(r3)
            if (r2 == 0) goto L624
            boolean r3 = r2 instanceof j.C
            if (r3 == 0) goto L61f
            j.C r2 = (j.C) r2
            java.lang.Object[] r3 = r2.f4237b
            long[] r2 = r2.f4236a
            int r4 = r2.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L624
            r5 = r17
        L5df:
            r7 = r2[r5]
            long r10 = ~r7
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L61a
            int r10 = r5 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r15 = 8 - r10
            r10 = r17
        L5fa:
            if (r10 >= r15) goto L616
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L610
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r9.a(r11)
            r23 = r16
        L610:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            goto L5fa
        L616:
            r11 = 8
            if (r15 != r11) goto L624
        L61a:
            if (r5 == r4) goto L624
            int r5 = r5 + 1
            goto L5df
        L61f:
            r9.a(r2)
            r23 = r16
        L624:
            r2 = r1
            r1 = r46
            goto L398
        L629:
            boolean r0 = r6.l()
            if (r0 == 0) goto L73d
            int r0 = r6.f1755f
            if (r0 <= 0) goto L737
            java.lang.Object[] r2 = r6.f1753d
            r3 = r17
        L637:
            r4 = r2[r3]
            G.F r4 = (G.F) r4
            Q.i r5 = Q.p.k()
            int r5 = r5.d()
            java.lang.Object r7 = r1.f81e
            j.z r7 = (j.z) r7
            java.lang.Object r7 = r7.e(r4)
            if (r7 == 0) goto L719
            boolean r8 = r7 instanceof j.C
            r9 = r45
            j.z r10 = r9.f2669f
            if (r8 == 0) goto L6f4
            j.C r7 = (j.C) r7
            java.lang.Object[] r8 = r7.f4237b
            long[] r7 = r7.f4236a
            int r11 = r7.length
            r12 = 2
            int r11 = r11 - r12
            if (r11 < 0) goto L6e2
            r13 = r17
        L662:
            r14 = r7[r13]
            r46 = r13
            long r12 = ~r14
            r16 = 7
            long r12 = r12 << r16
            long r12 = r12 & r14
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r24
            int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r12 == 0) goto L6cd
            int r13 = r46 - r11
            int r12 = ~r13
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r13 = r17
        L682:
            if (r13 >= r12) goto L6be
            r20 = 255(0xff, double:1.26E-321)
            long r28 = r14 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r26 = (r28 > r18 ? 1 : (r28 == r18 ? 0 : -1))
            if (r26 >= 0) goto L6b1
            int r26 = r46 << 3
            int r26 = r26 + r13
            r39 = r1
            r1 = r8[r26]
            java.lang.Object r26 = r10.e(r1)
            j.w r26 = (j.w) r26
            r28 = r2
            if (r26 != 0) goto L6a9
            j.w r2 = new j.w
            r2.<init>()
            r10.i(r1, r2)
            goto L6ab
        L6a9:
            r2 = r26
        L6ab:
            r9.c(r4, r5, r1, r2)
        L6ae:
            r1 = 8
            goto L6b6
        L6b1:
            r39 = r1
            r28 = r2
            goto L6ae
        L6b6:
            long r14 = r14 >> r1
            int r13 = r13 + 1
            r2 = r28
            r1 = r39
            goto L682
        L6be:
            r39 = r1
            r28 = r2
            r1 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            if (r12 != r1) goto L72c
        L6ca:
            r2 = r46
            goto L6d8
        L6cd:
            r39 = r1
            r28 = r2
            r1 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            goto L6ca
        L6d8:
            if (r2 == r11) goto L72c
            int r13 = r2 + 1
            r2 = r28
            r1 = r39
            r12 = 2
            goto L662
        L6e2:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L72c
        L6f4:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.Object r2 = r10.e(r7)
            j.w r2 = (j.w) r2
            if (r2 != 0) goto L715
            j.w r2 = new j.w
            r2.<init>()
            r10.i(r7, r2)
        L715:
            r9.c(r4, r5, r7, r2)
            goto L72c
        L719:
            r39 = r1
            r28 = r2
            r1 = 8
            r16 = 7
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r9 = r45
        L72c:
            int r3 = r3 + 1
            if (r3 < r0) goto L731
            goto L739
        L731:
            r2 = r28
            r1 = r39
            goto L637
        L737:
            r9 = r45
        L739:
            r6.g()
            goto L73f
        L73d:
            r9 = r45
        L73f:
            return r23
    }

    public final void c(java.lang.Object r21, int r22, java.lang.Object r23, j.w r24) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r24
            int r4 = r0.f2673j
            if (r4 <= 0) goto Ld
            return
        Ld:
            int r4 = r3.b(r1)
            if (r4 >= 0) goto L16
            int r4 = ~r4
            r6 = -1
            goto L1a
        L16:
            int[] r6 = r3.f4325c
            r6 = r6[r4]
        L1a:
            java.lang.Object[] r7 = r3.f4324b
            r7[r4] = r1
            int[] r3 = r3.f4325c
            r3[r4] = r2
            boolean r3 = r1 instanceof G.F
            r4 = 2
            if (r3 == 0) goto L8f
            if (r6 == r2) goto L8f
            r2 = r1
            G.F r2 = (G.F) r2
            G.E r2 = r2.h()
            java.util.HashMap r3 = r0.f2675l
            java.lang.Object r7 = r2.f1314f
            r3.put(r1, r7)
            j.w r2 = r2.f1313e
            A.Z r3 = r0.f2674k
            r3.y(r1)
            java.lang.Object[] r7 = r2.f4324b
            long[] r2 = r2.f4323a
            int r8 = r2.length
            int r8 = r8 - r4
            if (r8 < 0) goto L8f
            r10 = 0
        L47:
            r11 = r2[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L8a
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L61:
            if (r15 >= r13) goto L88
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L84
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            r9 = r16
            Q.x r9 = (Q.x) r9
            boolean r5 = r9 instanceof Q.y
            if (r5 == 0) goto L81
            r5 = r9
            Q.y r5 = (Q.y) r5
            r5.f(r4)
        L81:
            r3.n(r9, r1)
        L84:
            long r11 = r11 >> r14
            int r15 = r15 + 1
            goto L61
        L88:
            if (r13 != r14) goto L8f
        L8a:
            if (r10 == r8) goto L8f
            int r10 = r10 + 1
            goto L47
        L8f:
            r2 = -1
            if (r6 != r2) goto La3
            boolean r2 = r1 instanceof Q.y
            if (r2 == 0) goto L9c
            r2 = r1
            Q.y r2 = (Q.y) r2
            r2.f(r4)
        L9c:
            A.Z r2 = r0.f2668e
            r3 = r23
            r2.n(r1, r3)
        La3:
            return
    }

    public final void d(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            A.Z r0 = r1.f2668e
            r0.x(r3, r2)
            boolean r2 = r3 instanceof G.F
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r0.f81e
            j.z r2 = (j.z) r2
            boolean r2 = r2.b(r3)
            if (r2 != 0) goto L1d
            A.Z r2 = r1.f2674k
            r2.y(r3)
            java.util.HashMap r2 = r1.f2675l
            r2.remove(r3)
        L1d:
            return
    }

    public final void e() {
            r33 = this;
            r0 = r33
            q0.e r1 = q0.C0753e.f6291k
            j.z r2 = r0.f2669f
            long[] r3 = r2.f4335a
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L125
            r6 = 0
        Le:
            r7 = r3[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r12
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 == 0) goto L116
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r14 = 0
        L28:
            if (r14 >= r9) goto L105
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r7 & r15
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto Le2
            int r17 = r6 << 3
            int r5 = r17 + r14
            java.lang.Object[] r15 = r2.f4336b
            r15 = r15[r5]
            java.lang.Object[] r10 = r2.f4337c
            r10 = r10[r5]
            j.w r10 = (j.w) r10
            java.lang.Object r17 = r1.invoke(r15)
            java.lang.Boolean r17 = (java.lang.Boolean) r17
            boolean r23 = r17.booleanValue()
            if (r23 == 0) goto Lc8
            java.lang.Object[] r12 = r10.f4324b
            int[] r13 = r10.f4325c
            long[] r10 = r10.f4323a
            int r11 = r10.length
            int r11 = r11 + (-2)
            r26 = r1
            r27 = r3
            r28 = r4
            if (r11 < 0) goto Lbc
            r1 = 0
        L60:
            r3 = r10[r1]
            r29 = r9
            r30 = r10
            long r9 = ~r3
            r25 = 7
            long r9 = r9 << r25
            long r9 = r9 & r3
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r23
            int r9 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r9 == 0) goto Lad
            int r9 = r1 - r11
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = 0
        L81:
            if (r10 >= r9) goto La4
            r21 = 255(0xff, double:1.26E-321)
            long r31 = r3 & r21
            int r31 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r31 >= 0) goto L9b
            int r31 = r1 << 3
            int r31 = r31 + r10
            r32 = r6
            r6 = r12[r31]
            r31 = r13[r31]
            r0.d(r15, r6)
        L98:
            r6 = 8
            goto L9e
        L9b:
            r32 = r6
            goto L98
        L9e:
            long r3 = r3 >> r6
            int r10 = r10 + 1
            r6 = r32
            goto L81
        La4:
            r32 = r6
            r6 = 8
            r21 = 255(0xff, double:1.26E-321)
            if (r9 != r6) goto Ld6
            goto Lb1
        Lad:
            r32 = r6
            r21 = 255(0xff, double:1.26E-321)
        Lb1:
            if (r1 == r11) goto Ld6
            int r1 = r1 + 1
            r9 = r29
            r10 = r30
            r6 = r32
            goto L60
        Lbc:
            r32 = r6
            r29 = r9
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r25 = 7
            goto Ld6
        Lc8:
            r26 = r1
            r27 = r3
            r28 = r4
            r32 = r6
            r29 = r9
            r25 = r11
            r23 = r12
        Ld6:
            boolean r1 = r17.booleanValue()
            if (r1 == 0) goto Ldf
            r2.h(r5)
        Ldf:
            r1 = 8
            goto Lf1
        Le2:
            r26 = r1
            r27 = r3
            r28 = r4
            r32 = r6
            r29 = r9
            r25 = r11
            r23 = r12
            r1 = r10
        Lf1:
            long r7 = r7 >> r1
            int r14 = r14 + 1
            r10 = r1
            r12 = r23
            r11 = r25
            r1 = r26
            r3 = r27
            r4 = r28
            r9 = r29
            r6 = r32
            goto L28
        L105:
            r26 = r1
            r27 = r3
            r28 = r4
            r32 = r6
            r1 = r10
            r10 = r9
            if (r10 != r1) goto L125
            r4 = r28
            r5 = r32
            goto L11b
        L116:
            r26 = r1
            r27 = r3
            r5 = r6
        L11b:
            if (r5 == r4) goto L125
            int r6 = r5 + 1
            r1 = r26
            r3 = r27
            goto Le
        L125:
            return
    }
}
