package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class e extends D1.g implements kotlin.jvm.functions.Function0 {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ int f3043l;

    public /* synthetic */ e(int r8, java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13, int r14) {
            r7 = this;
            r7.f3043l = r14
            r0 = r7
            r1 = r8
            r2 = r13
            r3 = r10
            r4 = r9
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r37 = this;
            r0 = r37
            int r1 = r0.f3043l
            switch(r1) {
                case 0: goto L70;
                case 1: goto L5a;
                case 2: goto L50;
                case 3: goto L46;
                case 4: goto L26;
                case 5: goto L10;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r0.f924e
            r0.w r1 = (r0.C0851w) r1
            Y.e r1 = r1.x()
            return r1
        L10:
            java.lang.Object r1 = r0.f924e
            r0.w r1 = (r0.C0851w) r1
            boolean r2 = r1.isFocused()
            if (r2 != 0) goto L20
            boolean r2 = r1.hasFocus()
            if (r2 == 0) goto L23
        L20:
            r1.clearFocus()
        L23:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L26:
            java.lang.Object r1 = r0.f924e
            android.view.View r1 = (android.view.View) r1
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L34
            r3 = 1
            u0.g.a(r1, r3)
        L34:
            r3 = 29
            r4 = 0
            if (r2 < r3) goto L45
            android.view.contentcapture.ContentCaptureSession r2 = u0.f.a(r1)
            if (r2 != 0) goto L40
            goto L45
        L40:
            u0.d r4 = new u0.d
            r4.<init>(r2, r1)
        L45:
            return r4
        L46:
            java.lang.Object r1 = r0.f924e
            b.F r1 = (b.F) r1
            r1.e()
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L50:
            java.lang.Object r1 = r0.f924e
            b.F r1 = (b.F) r1
            r1.e()
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L5a:
            java.lang.Object r1 = r0.f924e
            androidx.compose.ui.focus.b r1 = (androidx.compose.ui.focus.b) r1
            X.t r2 = r1.f3546f
            X.s r2 = r2.x0()
            X.s r3 = X.s.f3079f
            if (r2 != r3) goto L6d
            X.e r1 = r1.f3543c
            r1.invoke()
        L6d:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L70:
            java.lang.Object r1 = r0.f924e
            X.f r1 = (X.f) r1
            j.C r2 = r1.f3048e
            java.lang.Object[] r3 = r2.f4237b
            long[] r4 = r2.f4236a
            int r5 = r4.length
            int r5 = r5 + (-2)
            java.lang.String r8 = "visitChildren called on an unattached node"
            r13 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            j.C r6 = r1.f3046c
            r14 = 8
            r18 = 0
            if (r5 < 0) goto L210
            r7 = r18
        L8f:
            r9 = r4[r7]
            long r11 = ~r9
            long r11 = r11 << r13
            long r11 = r11 & r9
            long r11 = r11 & r15
            int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r11 == 0) goto L1f8
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            int r11 = 8 - r11
            r12 = r18
        La2:
            if (r12 >= r11) goto L1f0
            r22 = 255(0xff, double:1.26E-321)
            long r24 = r9 & r22
            r20 = 128(0x80, double:6.3E-322)
            int r24 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r24 >= 0) goto L1d9
            int r24 = r7 << 3
            int r24 = r24 + r12
            r24 = r3[r24]
            X.n r24 = (X.n) r24
            r15 = r24
            S.p r15 = (S.p) r15
            S.p r13 = r15.f2861d
            boolean r14 = r13.f2873p
            if (r14 == 0) goto L1d2
            r14 = 0
        Lc1:
            if (r13 == 0) goto L126
            boolean r0 = r13 instanceof X.t
            if (r0 == 0) goto Ld1
            X.t r13 = (X.t) r13
            r6.a(r13)
        Lcc:
            r26 = r3
            r27 = r4
            goto L121
        Ld1:
            int r0 = r13.f2863f
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto Lcc
            boolean r0 = r13 instanceof q0.AbstractC0761m
            if (r0 == 0) goto Lcc
            r0 = r13
            q0.m r0 = (q0.AbstractC0761m) r0
            S.p r0 = r0.f6326r
            r26 = r3
            r3 = r18
        Le4:
            if (r0 == 0) goto L115
            r27 = r4
            int r4 = r0.f2863f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L110
            int r3 = r3 + 1
            r4 = 1
            if (r3 != r4) goto Lf5
            r13 = r0
            goto L110
        Lf5:
            if (r14 != 0) goto L103
            I.d r14 = new I.d
            r28 = r3
            r4 = 16
            S.p[] r3 = new S.p[r4]
            r14.<init>(r3)
            goto L105
        L103:
            r28 = r3
        L105:
            if (r13 == 0) goto L10b
            r14.b(r13)
            r13 = 0
        L10b:
            r14.b(r0)
            r3 = r28
        L110:
            S.p r0 = r0.f2866i
            r4 = r27
            goto Le4
        L115:
            r27 = r4
            r0 = 1
            if (r3 != r0) goto L121
        L11a:
            r0 = r37
            r3 = r26
            r4 = r27
            goto Lc1
        L121:
            S.p r13 = q0.AbstractC0754f.f(r14)
            goto L11a
        L126:
            r26 = r3
            r27 = r4
            S.p r0 = r15.f2861d
            boolean r3 = r0.f2873p
            if (r3 == 0) goto L1cc
            I.d r3 = new I.d
            r4 = 16
            S.p[] r13 = new S.p[r4]
            r3.<init>(r13)
            S.p r4 = r0.f2866i
            if (r4 != 0) goto L141
            q0.AbstractC0754f.b(r3, r0)
            goto L144
        L141:
            r3.b(r4)
        L144:
            boolean r0 = r3.l()
            if (r0 == 0) goto L1d6
            int r0 = r3.f1755f
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r3.n(r0)
            S.p r0 = (S.p) r0
            int r4 = r0.f2864g
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L15e
            q0.AbstractC0754f.b(r3, r0)
            goto L144
        L15e:
            if (r0 == 0) goto L144
            int r4 = r0.f2863f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L1c5
            r4 = 0
        L167:
            if (r0 == 0) goto L144
            boolean r13 = r0 instanceof X.t
            if (r13 == 0) goto L175
            X.t r0 = (X.t) r0
            r6.a(r0)
        L172:
            r28 = r3
            goto L1c0
        L175:
            int r13 = r0.f2863f
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L172
            boolean r13 = r0 instanceof q0.AbstractC0761m
            if (r13 == 0) goto L172
            r13 = r0
            q0.m r13 = (q0.AbstractC0761m) r13
            S.p r13 = r13.f6326r
            r14 = r18
        L186:
            if (r13 == 0) goto L1b8
            int r15 = r13.f2863f
            r15 = r15 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L1b1
            int r14 = r14 + 1
            r15 = 1
            if (r14 != r15) goto L197
            r28 = r3
            r0 = r13
            goto L1b3
        L197:
            if (r4 != 0) goto L1a5
            I.d r4 = new I.d
            r28 = r3
            r15 = 16
            S.p[] r3 = new S.p[r15]
            r4.<init>(r3)
            goto L1a7
        L1a5:
            r28 = r3
        L1a7:
            if (r0 == 0) goto L1ad
            r4.b(r0)
            r0 = 0
        L1ad:
            r4.b(r13)
            goto L1b3
        L1b1:
            r28 = r3
        L1b3:
            S.p r13 = r13.f2866i
            r3 = r28
            goto L186
        L1b8:
            r28 = r3
            r3 = 1
            if (r14 != r3) goto L1c0
        L1bd:
            r3 = r28
            goto L167
        L1c0:
            S.p r0 = q0.AbstractC0754f.f(r4)
            goto L1bd
        L1c5:
            r28 = r3
            S.p r0 = r0.f2866i
            r3 = r28
            goto L15e
        L1cc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r8)
            throw r0
        L1d2:
            r26 = r3
            r27 = r4
        L1d6:
            r0 = 8
            goto L1de
        L1d9:
            r26 = r3
            r27 = r4
            r0 = r14
        L1de:
            long r9 = r9 >> r0
            int r12 = r12 + 1
            r14 = r0
            r3 = r26
            r4 = r27
            r13 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r0 = r37
            goto La2
        L1f0:
            r26 = r3
            r27 = r4
            r0 = r14
            if (r11 != r0) goto L210
            goto L1fc
        L1f8:
            r26 = r3
            r27 = r4
        L1fc:
            if (r7 == r5) goto L210
            int r7 = r7 + 1
            r0 = r37
            r3 = r26
            r4 = r27
            r13 = 7
            r14 = 8
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L8f
        L210:
            r2.b()
            j.C r0 = r1.f3047d
            java.lang.Object[] r3 = r0.f4237b
            long[] r4 = r0.f4236a
            int r5 = r4.length
            int r5 = r5 + (-2)
            j.C r7 = r1.f3049f
            if (r5 < 0) goto L44a
            r9 = r18
        L222:
            r10 = r4[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L42d
            int r12 = r9 - r5
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r14 = 8 - r12
            r12 = r18
        L23d:
            if (r12 >= r14) goto L41b
            r22 = 255(0xff, double:1.26E-321)
            long r26 = r10 & r22
            r20 = 128(0x80, double:6.3E-322)
            int r13 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r13 >= 0) goto L3fe
            int r13 = r9 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            X.c r13 = (X.c) r13
            r15 = r13
            S.p r15 = (S.p) r15
            r26 = r3
            S.p r3 = r15.f2861d
            r27 = r4
            boolean r4 = r3.f2873p
            r28 = r3
            X.s r3 = X.s.f3079f
            if (r4 != 0) goto L26c
            r13.L(r3)
            r36 = r0
            r34 = r1
            r33 = r2
            goto L408
        L26c:
            r31 = r18
            r4 = r28
            r28 = 1
            r29 = 0
            r30 = 0
        L276:
            if (r4 == 0) goto L308
            r32 = r3
            boolean r3 = r4 instanceof X.t
            if (r3 == 0) goto L299
            X.t r4 = (X.t) r4
            if (r29 == 0) goto L284
            r31 = 1
        L284:
            boolean r3 = r6.c(r4)
            if (r3 == 0) goto L28f
            r7.a(r4)
            r28 = r18
        L28f:
            r36 = r0
            r34 = r1
            r33 = r2
            r29 = r4
            goto L303
        L299:
            int r3 = r4.f2863f
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L2fd
            boolean r3 = r4 instanceof q0.AbstractC0761m
            if (r3 == 0) goto L2fd
            r3 = r4
            q0.m r3 = (q0.AbstractC0761m) r3
            S.p r3 = r3.f6326r
            r33 = r2
            r2 = r18
        L2ac:
            if (r3 == 0) goto L2ec
            r34 = r1
            int r1 = r3.f2863f
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L2e3
            int r2 = r2 + 1
            r1 = 1
            if (r2 != r1) goto L2bf
            r36 = r0
            r4 = r3
            goto L2e5
        L2bf:
            if (r30 != 0) goto L2cf
            I.d r1 = new I.d
            r36 = r0
            r35 = r2
            r2 = 16
            S.p[] r0 = new S.p[r2]
            r1.<init>(r0)
            goto L2d5
        L2cf:
            r36 = r0
            r35 = r2
            r1 = r30
        L2d5:
            if (r4 == 0) goto L2db
            r1.b(r4)
            r4 = 0
        L2db:
            r1.b(r3)
            r30 = r1
            r2 = r35
            goto L2e5
        L2e3:
            r36 = r0
        L2e5:
            S.p r3 = r3.f2866i
            r1 = r34
            r0 = r36
            goto L2ac
        L2ec:
            r36 = r0
            r34 = r1
            r0 = 1
            if (r2 != r0) goto L303
        L2f3:
            r3 = r32
            r2 = r33
            r1 = r34
            r0 = r36
            goto L276
        L2fd:
            r36 = r0
            r34 = r1
            r33 = r2
        L303:
            S.p r4 = q0.AbstractC0754f.f(r30)
            goto L2f3
        L308:
            r36 = r0
            r34 = r1
            r33 = r2
            r32 = r3
            S.p r0 = r15.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto L3f8
            I.d r1 = new I.d
            r2 = 16
            S.p[] r3 = new S.p[r2]
            r1.<init>(r3)
            S.p r2 = r0.f2866i
            if (r2 != 0) goto L327
            q0.AbstractC0754f.b(r1, r0)
            goto L32a
        L327:
            r1.b(r2)
        L32a:
            boolean r0 = r1.l()
            if (r0 == 0) goto L3dc
            int r0 = r1.f1755f
            r2 = 1
            int r0 = r0 - r2
            java.lang.Object r0 = r1.n(r0)
            S.p r0 = (S.p) r0
            int r2 = r0.f2864g
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L34a
            q0.AbstractC0754f.b(r1, r0)
        L343:
            r17 = r1
            r1 = 1
            r15 = 16
            goto L3d8
        L34a:
            if (r0 == 0) goto L343
            int r2 = r0.f2863f
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L3cd
            r2 = 0
        L353:
            if (r0 == 0) goto L3c9
            boolean r3 = r0 instanceof X.t
            if (r3 == 0) goto L372
            X.t r0 = (X.t) r0
            if (r29 == 0) goto L35f
            r31 = 1
        L35f:
            boolean r3 = r6.c(r0)
            if (r3 == 0) goto L36a
            r7.a(r0)
            r28 = r18
        L36a:
            r29 = r0
        L36c:
            r17 = r1
            r1 = 1
            r15 = 16
            goto L3c4
        L372:
            int r3 = r0.f2863f
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L36c
            boolean r3 = r0 instanceof q0.AbstractC0761m
            if (r3 == 0) goto L36c
            r3 = r0
            q0.m r3 = (q0.AbstractC0761m) r3
            S.p r3 = r3.f6326r
            r4 = r18
        L383:
            if (r3 == 0) goto L3ba
            int r15 = r3.f2863f
            r15 = r15 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L3b2
            int r4 = r4 + 1
            r15 = 1
            if (r4 != r15) goto L396
            r17 = r1
            r0 = r3
        L393:
            r15 = 16
            goto L3b5
        L396:
            if (r2 != 0) goto L3a4
            I.d r2 = new I.d
            r17 = r1
            r15 = 16
            S.p[] r1 = new S.p[r15]
            r2.<init>(r1)
            goto L3a8
        L3a4:
            r17 = r1
            r15 = 16
        L3a8:
            if (r0 == 0) goto L3ae
            r2.b(r0)
            r0 = 0
        L3ae:
            r2.b(r3)
            goto L3b5
        L3b2:
            r17 = r1
            goto L393
        L3b5:
            S.p r3 = r3.f2866i
            r1 = r17
            goto L383
        L3ba:
            r17 = r1
            r1 = 1
            r15 = 16
            if (r4 != r1) goto L3c4
        L3c1:
            r1 = r17
            goto L353
        L3c4:
            S.p r0 = q0.AbstractC0754f.f(r2)
            goto L3c1
        L3c9:
            r15 = 16
            goto L32a
        L3cd:
            r17 = r1
            r1 = 1
            r15 = 16
            S.p r0 = r0.f2866i
            r1 = r17
            goto L34a
        L3d8:
            r1 = r17
            goto L32a
        L3dc:
            r1 = 1
            r15 = 16
            if (r28 == 0) goto L3f5
            if (r31 == 0) goto L3e8
            X.s r0 = X.d.o(r13)
            goto L3f2
        L3e8:
            if (r29 == 0) goto L3ef
            X.s r3 = r29.x0()
            goto L3f1
        L3ef:
            r3 = r32
        L3f1:
            r0 = r3
        L3f2:
            r13.L(r0)
        L3f5:
            r0 = 8
            goto L40c
        L3f8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r8)
            throw r0
        L3fe:
            r36 = r0
            r34 = r1
            r33 = r2
            r26 = r3
            r27 = r4
        L408:
            r1 = 1
            r15 = 16
            goto L3f5
        L40c:
            long r10 = r10 >> r0
            int r12 = r12 + 1
            r3 = r26
            r4 = r27
            r2 = r33
            r1 = r34
            r0 = r36
            goto L23d
        L41b:
            r36 = r0
            r34 = r1
            r33 = r2
            r26 = r3
            r27 = r4
            r0 = 8
            r1 = 1
            r15 = 16
            if (r14 != r0) goto L450
            goto L43a
        L42d:
            r36 = r0
            r34 = r1
            r33 = r2
            r26 = r3
            r27 = r4
            r1 = 1
            r15 = 16
        L43a:
            if (r9 == r5) goto L450
            int r9 = r9 + 1
            r3 = r26
            r4 = r27
            r2 = r33
            r1 = r34
            r0 = r36
            goto L222
        L44a:
            r36 = r0
            r34 = r1
            r33 = r2
        L450:
            r36.b()
            java.lang.Object[] r0 = r6.f4237b
            long[] r1 = r6.f4236a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L4c1
            r3 = r18
        L45e:
            r4 = r1[r3]
            long r8 = ~r4
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r4
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L4b6
            int r8 = r3 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r14 = 8 - r8
            r8 = r18
        L479:
            if (r8 >= r14) goto L4ad
            r15 = 255(0xff, double:1.26E-321)
            long r22 = r4 & r15
            r19 = 128(0x80, double:6.3E-322)
            int r9 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            if (r9 >= 0) goto L4a6
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            X.t r9 = (X.t) r9
            boolean r13 = r9.f2873p
            if (r13 == 0) goto L4a6
            X.s r13 = r9.x0()
            r9.A0()
            X.s r10 = r9.x0()
            if (r13 != r10) goto L4a3
            boolean r10 = r7.c(r9)
            if (r10 == 0) goto L4a6
        L4a3:
            X.d.A(r9)
        L4a6:
            r9 = 8
            long r4 = r4 >> r9
            int r8 = r8 + 1
            r10 = 7
            goto L479
        L4ad:
            r9 = 8
            r15 = 255(0xff, double:1.26E-321)
            r19 = 128(0x80, double:6.3E-322)
            if (r14 != r9) goto L4c1
            goto L4bc
        L4b6:
            r9 = 8
            r15 = 255(0xff, double:1.26E-321)
            r19 = 128(0x80, double:6.3E-322)
        L4bc:
            if (r3 == r2) goto L4c1
            int r3 = r3 + 1
            goto L45e
        L4c1:
            r6.b()
            r7.b()
            r1 = r34
            X.e r0 = r1.f3045b
            r0.invoke()
            boolean r0 = r33.g()
            if (r0 == 0) goto L4f1
            boolean r0 = r36.g()
            if (r0 == 0) goto L4ea
            boolean r0 = r6.g()
            if (r0 == 0) goto L4e3
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L4e3:
            java.lang.String r0 = "Unprocessed FocusTarget nodes"
            Y.h.I(r0)
            r0 = 0
            throw r0
        L4ea:
            r0 = 0
            java.lang.String r1 = "Unprocessed FocusEvent nodes"
            Y.h.I(r1)
            throw r0
        L4f1:
            r0 = 0
            java.lang.String r1 = "Unprocessed FocusProperties nodes"
            Y.h.I(r1)
            throw r0
    }
}
