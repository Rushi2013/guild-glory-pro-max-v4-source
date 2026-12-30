package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class N extends o0.AbstractC0537M implements o0.InterfaceC0531G, q0.T {

    /* renamed from: i  reason: collision with root package name */
    public boolean f6206i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6207j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6208k;

    /* renamed from: l  reason: collision with root package name */
    public final o0.C0526B f6209l;

    /* renamed from: m  reason: collision with root package name */
    public j.v f6210m;

    /* renamed from: n  reason: collision with root package name */
    public j.v f6211n;

    public N() {
            r2 = this;
            r2.<init>()
            o0.B r0 = new o0.B
            r1 = 0
            r0.<init>(r1, r2)
            r2.f6209l = r0
            return
    }

    public static void u0(q0.Z r1) {
            q0.Z r0 = r1.f6265p
            if (r0 == 0) goto L7
            q0.D r0 = r0.f6264o
            goto L8
        L7:
            r0 = 0
        L8:
            q0.D r1 = r1.f6264o
            boolean r0 = D1.i.a(r0, r1)
            if (r0 != 0) goto L1a
            q0.K r1 = r1.f6121z
            q0.J r1 = r1.f6196r
            q0.E r1 = r1.f6174v
            r1.f()
            goto L2d
        L1a:
            q0.K r1 = r1.f6121z
            q0.J r1 = r1.f6196r
            q0.a r1 = r1.f()
            if (r1 == 0) goto L2d
            q0.J r1 = (q0.J) r1
            q0.E r1 = r1.f6174v
            if (r1 == 0) goto L2d
            r1.f()
        L2d:
            return
    }

    @Override // o0.InterfaceC0561m
    public boolean A() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // q0.T
    public final void C(boolean r1) {
            r0 = this;
            r0.f6206i = r1
            return
    }

    @Override // o0.InterfaceC0531G
    public final o0.InterfaceC0530F V(int r8, int r9, java.util.Map r10, kotlin.jvm.functions.Function1 r11) {
            r7 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r8 & r0
            if (r1 != 0) goto L15
            r0 = r0 & r9
            if (r0 != 0) goto L15
            q0.L r0 = new q0.L
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
        L15:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Size("
            r10.<init>(r11)
            r10.append(r8)
            java.lang.String r8 = " x "
            r10.append(r8)
            r10.append(r9)
            java.lang.String r8 = ") is out of range. Each dimension must be between 0 and 16777215."
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            Y.h.I(r8)
            r8 = 0
            throw r8
    }

    public abstract int k0(o0.C0560l r1);

    public final void l0(q0.j0 r55) {
            r54 = this;
            r0 = r54
            r1 = r55
            boolean r2 = r0.f6208k
            if (r2 == 0) goto L9
            return
        L9:
            o0.F r2 = r1.f6323d
            kotlin.jvm.functions.Function1 r2 = r2.k()
            if (r2 != 0) goto L14
            r5 = r0
            goto L498
        L14:
            j.v r2 = r0.f6211n
            if (r2 != 0) goto L1f
            j.v r2 = new j.v
            r2.<init>()
            r0.f6211n = r2
        L1f:
            j.v r3 = r0.f6210m
            if (r3 != 0) goto L2a
            j.v r3 = new j.v
            r3.<init>()
            r0.f6210m = r3
        L2a:
            java.lang.Object[] r4 = r3.f4318b
            float[] r5 = r3.f4319c
            long[] r6 = r3.f4317a
            int r7 = r6.length
            int r7 = r7 + (-2)
            r9 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r8 = 8
            if (r7 < 0) goto L3ef
            r10 = 0
        L3e:
            r11 = r6[r10]
            long r13 = ~r11
            long r13 = r13 << r9
            long r13 = r13 & r11
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L3cb
            int r13 = r10 - r7
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        L50:
            if (r14 >= r13) goto L3b7
            r20 = 255(0xff, double:1.26E-321)
            long r22 = r11 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r22 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            if (r22 >= 0) goto L384
            int r22 = r10 << 3
            int r22 = r22 + r14
            r9 = r4[r22]
            r22 = r5[r22]
            if (r9 == 0) goto L6b
            int r24 = r9.hashCode()
            goto L6d
        L6b:
            r24 = 0
        L6d:
            r25 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r24 = r24 * r25
            int r26 = r24 << 16
            r24 = r24 ^ r26
            int r8 = r24 >>> 7
            r15 = r24 & 127(0x7f, float:1.78E-43)
            r16 = r4
            int r4 = r2.f4320d
            r24 = r8 & r4
            r30 = r5
            r29 = 0
        L84:
            long[] r5 = r2.f4317a
            int r31 = r24 >> 3
            r32 = r24 & 7
            r33 = r6
            int r6 = r32 << 3
            r34 = r5[r31]
            long r34 = r34 >>> r6
            r32 = 1
            int r31 = r31 + 1
            r36 = r5[r31]
            int r5 = 64 - r6
            long r36 = r36 << r5
            long r5 = (long) r6
            long r5 = -r5
            r31 = 63
            long r5 = r5 >> r31
            long r5 = r36 & r5
            long r5 = r34 | r5
            long r0 = (long) r15
            r34 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r36 = r0 * r34
            r31 = r13
            r38 = r14
            long r13 = r5 ^ r36
            long r34 = r13 - r34
            long r13 = ~r13
            long r13 = r34 & r13
            r27 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r27
        Lc0:
            r34 = 0
            int r36 = (r13 > r34 ? 1 : (r13 == r34 ? 0 : -1))
            if (r36 == 0) goto Lf1
            int r34 = java.lang.Long.numberOfTrailingZeros(r13)
            int r34 = r34 >> 3
            int r34 = r24 + r34
            r34 = r34 & r4
            r36 = r15
            java.lang.Object[] r15 = r2.f4318b
            r15 = r15[r34]
            boolean r15 = D1.i.a(r15, r9)
            if (r15 == 0) goto Le8
            r1 = r2
            r39 = r3
            r44 = r7
            r14 = r10
            r47 = r11
            r0 = r34
            goto L356
        Le8:
            r34 = 1
            long r34 = r13 - r34
            long r13 = r13 & r34
            r15 = r36
            goto Lc0
        Lf1:
            r36 = r15
            long r13 = ~r5
            r15 = 6
            long r13 = r13 << r15
            long r5 = r5 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r13
            int r5 = (r5 > r34 ? 1 : (r5 == r34 ? 0 : -1))
            if (r5 == 0) goto L364
            int r4 = r2.b(r8)
            int r5 = r2.f4322f
            if (r5 != 0) goto L11e
            long[] r5 = r2.f4317a
            int r6 = r4 >> 3
            r13 = r5[r6]
            r5 = r4 & 7
            int r5 = r5 << 3
            long r5 = r13 >> r5
            r13 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r13
            r13 = 254(0xfe, double:1.255E-321)
            int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r5 != 0) goto L12a
        L11e:
            r49 = r0
            r1 = r2
            r39 = r3
            r44 = r7
            r14 = r10
            r47 = r11
            goto L31c
        L12a:
            int r4 = r2.f4320d
            r5 = 8
            if (r4 <= r5) goto L288
            int r5 = r2.f4321e
            long r5 = (long) r5
            r34 = 32
            long r5 = r5 * r34
            long r13 = (long) r4
            r36 = 25
            long r13 = r13 * r36
            r36 = -9223372036854775808
            long r4 = r5 ^ r36
            long r13 = r13 ^ r36
            int r4 = java.lang.Long.compare(r4, r13)
            if (r4 > 0) goto L288
            long[] r4 = r2.f4317a
            int r5 = r2.f4320d
            java.lang.Object[] r6 = r2.f4318b
            float[] r13 = r2.f4319c
            j.F.a(r4, r5)
            r39 = r3
            r3 = -1
            r15 = 0
        L157:
            if (r15 == r5) goto L26e
            int r24 = r15 >> 3
            r40 = r4[r24]
            r29 = r15 & 7
            int r29 = r29 << 3
            long r40 = r40 >> r29
            r20 = 255(0xff, double:1.26E-321)
            long r40 = r40 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r42 = (r40 > r18 ? 1 : (r40 == r18 ? 0 : -1))
            if (r42 != 0) goto L175
            int r3 = r15 + 1
            r53 = r15
            r15 = r3
            r3 = r53
            goto L157
        L175:
            r34 = 254(0xfe, double:1.255E-321)
            int r40 = (r40 > r34 ? 1 : (r40 == r34 ? 0 : -1))
            if (r40 == 0) goto L17e
            int r15 = r15 + 1
            goto L157
        L17e:
            r40 = r6[r15]
            if (r40 == 0) goto L187
            int r40 = r40.hashCode()
            goto L189
        L187:
            r40 = 0
        L189:
            int r40 = r40 * r25
            int r41 = r40 << 16
            r40 = r40 ^ r41
            int r14 = r40 >>> 7
            int r42 = r2.b(r14)
            r14 = r14 & r5
            int r43 = r42 - r14
            r43 = r43 & r5
            r44 = r7
            r26 = 8
            int r7 = r43 / 8
            int r14 = r15 - r14
            r14 = r14 & r5
            int r14 = r14 / 8
            r45 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            if (r7 != r14) goto L1d9
            r7 = r40 & 127(0x7f, float:1.78E-43)
            r14 = r10
            r47 = r11
            long r10 = (long) r7
            r42 = r4[r24]
            r49 = r0
            r20 = 255(0xff, double:1.26E-321)
            long r0 = r20 << r29
            long r0 = ~r0
            long r0 = r42 & r0
            long r10 = r10 << r29
            long r0 = r0 | r10
            r4[r24] = r0
            int r0 = r4.length
            int r0 = r0 + (-1)
            r1 = 0
            r10 = r4[r1]
            long r10 = r10 & r45
            long r10 = r10 | r36
            r4[r0] = r10
            int r15 = r15 + 1
            r10 = r14
        L1d1:
            r7 = r44
            r11 = r47
            r0 = r49
            goto L157
        L1d9:
            r49 = r0
            r14 = r10
            r47 = r11
            int r0 = r42 >> 3
            r10 = r4[r0]
            r1 = r42 & 7
            int r1 = r1 << 3
            long r51 = r10 >> r1
            r20 = 255(0xff, double:1.26E-321)
            long r51 = r51 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r7 = (r51 > r18 ? 1 : (r51 == r18 ? 0 : -1))
            if (r7 != 0) goto L222
            r3 = r40 & 127(0x7f, float:1.78E-43)
            r12 = r8
            long r7 = (long) r3
            r43 = r2
            long r2 = r20 << r1
            long r2 = ~r2
            long r2 = r2 & r10
            long r7 = r7 << r1
            long r1 = r2 | r7
            r4[r0] = r1
            r0 = r4[r24]
            long r2 = r20 << r29
            long r2 = ~r2
            long r0 = r0 & r2
            r2 = 128(0x80, double:6.3E-322)
            long r7 = r2 << r29
            long r0 = r0 | r7
            r4[r24] = r0
            r0 = r6[r15]
            r6[r42] = r0
            r0 = 0
            r6[r15] = r0
            r0 = r13[r15]
            r13[r42] = r0
            r0 = 0
            r13[r15] = r0
            r40 = r12
            r2 = r13
            r3 = r15
            r0 = -1
            goto L258
        L222:
            r43 = r2
            r12 = r8
            r2 = r40 & 127(0x7f, float:1.78E-43)
            long r7 = (long) r2
            r40 = r12
            r2 = r13
            r20 = 255(0xff, double:1.26E-321)
            long r12 = r20 << r1
            long r12 = ~r12
            long r10 = r10 & r12
            long r7 = r7 << r1
            long r7 = r7 | r10
            r4[r0] = r7
            r0 = -1
            if (r3 != r0) goto L23e
            int r1 = r15 + 1
            int r3 = j.F.b(r4, r1, r5)
        L23e:
            r1 = r6[r42]
            r6[r3] = r1
            r1 = r6[r15]
            r6[r42] = r1
            r1 = r6[r3]
            r6[r15] = r1
            r1 = r2[r42]
            r2[r3] = r1
            r1 = r2[r15]
            r2[r42] = r1
            r1 = r2[r3]
            r2[r15] = r1
            int r15 = r15 + (-1)
        L258:
            int r1 = r4.length
            int r1 = r1 + (-1)
            r7 = 0
            r10 = r4[r7]
            long r10 = r10 & r45
            long r10 = r10 | r36
            r4[r1] = r10
            int r15 = r15 + 1
            r13 = r2
            r10 = r14
            r8 = r40
            r2 = r43
            goto L1d1
        L26e:
            r49 = r0
            r1 = r2
            r44 = r7
            r40 = r8
            r14 = r10
            r47 = r11
            r7 = 0
            int r0 = r1.f4320d
            int r0 = j.F.c(r0)
            int r2 = r1.f4321e
            int r0 = r0 - r2
            r1.f4322f = r0
        L284:
            r0 = r40
            goto L318
        L288:
            r49 = r0
            r1 = r2
            r39 = r3
            r44 = r7
            r40 = r8
            r14 = r10
            r47 = r11
            r7 = 0
            int r0 = r1.f4320d
            int r0 = j.F.d(r0)
            long[] r2 = r1.f4317a
            java.lang.Object[] r3 = r1.f4318b
            float[] r4 = r1.f4319c
            int r5 = r1.f4320d
            r1.d(r0)
            long[] r0 = r1.f4317a
            java.lang.Object[] r6 = r1.f4318b
            float[] r8 = r1.f4319c
            int r10 = r1.f4320d
            r11 = r7
        L2af:
            if (r11 >= r5) goto L284
            int r12 = r11 >> 3
            r12 = r2[r12]
            r15 = r11 & 7
            int r15 = r15 << 3
            long r12 = r12 >> r15
            r20 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r20
            r17 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r12 >= 0) goto L308
            r12 = r3[r11]
            if (r12 == 0) goto L2cd
            int r13 = r12.hashCode()
            goto L2ce
        L2cd:
            r13 = r7
        L2ce:
            int r13 = r13 * r25
            int r15 = r13 << 16
            r13 = r13 ^ r15
            int r15 = r13 >>> 7
            int r15 = r1.b(r15)
            r13 = r13 & 127(0x7f, float:1.78E-43)
            r24 = r8
            long r7 = (long) r13
            int r13 = r15 >> 3
            r29 = r15 & 7
            int r29 = r29 << 3
            r34 = r0[r13]
            r36 = r2
            r37 = r3
            r20 = 255(0xff, double:1.26E-321)
            long r2 = r20 << r29
            long r2 = ~r2
            long r2 = r34 & r2
            long r7 = r7 << r29
            long r2 = r2 | r7
            r0[r13] = r2
            int r7 = r15 + (-7)
            r7 = r7 & r10
            r8 = 7
            r13 = r10 & 7
            int r7 = r7 + r13
            int r7 = r7 >> 3
            r0[r7] = r2
            r6[r15] = r12
            r2 = r4[r11]
            r24[r15] = r2
            goto L30e
        L308:
            r36 = r2
            r37 = r3
            r24 = r8
        L30e:
            int r11 = r11 + 1
            r8 = r24
            r2 = r36
            r3 = r37
            r7 = 0
            goto L2af
        L318:
            int r4 = r1.b(r0)
        L31c:
            int r0 = r1.f4321e
            int r0 = r0 + 1
            r1.f4321e = r0
            int r0 = r1.f4322f
            long[] r2 = r1.f4317a
            int r3 = r4 >> 3
            r5 = r2[r3]
            r7 = r4 & 7
            int r7 = r7 << 3
            long r10 = r5 >> r7
            r12 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r12
            r18 = 128(0x80, double:6.3E-322)
            int r8 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r8 != 0) goto L33a
            goto L33c
        L33a:
            r32 = 0
        L33c:
            int r0 = r0 - r32
            r1.f4322f = r0
            int r0 = r1.f4320d
            long r10 = r12 << r7
            long r10 = ~r10
            long r5 = r5 & r10
            long r7 = r49 << r7
            long r5 = r5 | r7
            r2[r3] = r5
            int r3 = r4 + (-7)
            r3 = r3 & r0
            r7 = 7
            r0 = r0 & r7
            int r3 = r3 + r0
            int r0 = r3 >> 3
            r2[r0] = r5
            int r0 = ~r4
        L356:
            if (r0 >= 0) goto L359
            int r0 = ~r0
        L359:
            java.lang.Object[] r2 = r1.f4318b
            r2[r0] = r9
            float[] r2 = r1.f4319c
            r2[r0] = r22
            r2 = 8
            goto L397
        L364:
            r1 = r2
            r39 = r3
            r44 = r7
            r0 = r8
            r14 = r10
            r47 = r11
            r2 = 8
            int r29 = r29 + 8
            int r24 = r24 + r29
            r24 = r24 & r4
            r2 = r1
            r13 = r31
            r6 = r33
            r15 = r36
            r14 = r38
            r0 = r54
            r1 = r55
            goto L84
        L384:
            r1 = r2
            r39 = r3
            r16 = r4
            r30 = r5
            r33 = r6
            r44 = r7
            r2 = r8
            r47 = r11
            r31 = r13
            r38 = r14
            r14 = r10
        L397:
            long r11 = r47 >> r2
            int r0 = r38 + 1
            r8 = r2
            r10 = r14
            r4 = r16
            r5 = r30
            r13 = r31
            r6 = r33
            r3 = r39
            r7 = r44
            r9 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = r0
            r2 = r1
            r0 = r54
            r1 = r55
            goto L50
        L3b7:
            r1 = r2
            r39 = r3
            r16 = r4
            r30 = r5
            r33 = r6
            r44 = r7
            r2 = r8
            r14 = r10
            r8 = r13
            if (r8 != r2) goto L3f2
            r10 = r14
            r7 = r44
            goto L3d4
        L3cb:
            r1 = r2
            r39 = r3
            r16 = r4
            r30 = r5
            r33 = r6
        L3d4:
            if (r10 == r7) goto L3f2
            int r10 = r10 + 1
            r0 = r54
            r2 = r1
            r4 = r16
            r5 = r30
            r6 = r33
            r3 = r39
            r8 = 8
            r9 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r1 = r55
            goto L3e
        L3ef:
            r1 = r2
            r39 = r3
        L3f2:
            r39.a()
            q0.D r0 = r54.q0()
            r0.w r0 = r0.f6107l
            if (r0 == 0) goto L415
            q0.h0 r0 = r0.getSnapshotObserver()
            if (r0 == 0) goto L415
            q0.e r2 = q0.C0753e.f6287g
            A.g0 r3 = new A.g0
            r4 = 7
            r5 = r54
            r6 = r55
            r3.<init>(r6, r4, r5)
            r0.a(r6, r2, r3)
        L412:
            r3 = r39
            goto L418
        L415:
            r5 = r54
            goto L412
        L418:
            java.lang.Object[] r0 = r3.f4318b
            long[] r2 = r3.f4317a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L495
            r4 = 0
        L422:
            r6 = r2[r4]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L489
            int r8 = r4 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r13 = r6
            r6 = 0
        L43d:
            if (r6 >= r8) goto L47f
            r15 = 255(0xff, double:1.26E-321)
            long r20 = r13 & r15
            r18 = 128(0x80, double:6.3E-322)
            int r7 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r7 >= 0) goto L478
            int r7 = r4 << 3
            int r7 = r7 + r6
            r7 = r0[r7]
            if (r7 != 0) goto L472
            r7 = 0
            int r9 = r1.c(r7)
            if (r9 < 0) goto L458
            goto L46f
        L458:
            q0.N r9 = r54.s0()
            if (r9 == 0) goto L46f
        L45e:
            j.v r10 = r9.f6210m
            if (r10 == 0) goto L469
            int r10 = r10.c(r7)
            if (r10 < 0) goto L469
            goto L46f
        L469:
            q0.N r9 = r9.s0()
            if (r9 != 0) goto L45e
        L46f:
            r9 = 8
            goto L47a
        L472:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L478:
            r7 = 0
            goto L46f
        L47a:
            long r13 = r13 >> r9
            int r6 = r6 + 1
            r10 = 7
            goto L43d
        L47f:
            r7 = 0
            r9 = 8
            r15 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
            if (r8 != r9) goto L495
            goto L490
        L489:
            r7 = 0
            r9 = 8
            r15 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
        L490:
            if (r4 == r3) goto L495
            int r4 = r4 + 1
            goto L422
        L495:
            r1.a()
        L498:
            return
    }

    public final int m0(o0.C0560l r5) {
            r4 = this;
            boolean r0 = r4.p0()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != 0) goto L9
            return r1
        L9:
            int r5 = r4.k0(r5)
            if (r5 != r1) goto L10
            return r1
        L10:
            long r0 = r4.f5243h
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            int r5 = r5 + r0
            return r5
    }

    public abstract q0.N n0();

    public abstract o0.InterfaceC0564p o0();

    public abstract boolean p0();

    public abstract q0.C0743D q0();

    public abstract o0.InterfaceC0530F r0();

    public abstract q0.N s0();

    public abstract long t0();

    public abstract void v0();
}
