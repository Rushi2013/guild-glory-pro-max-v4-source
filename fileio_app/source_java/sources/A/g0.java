package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g0 extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f145e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f146f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f147g;

    public /* synthetic */ g0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f145e = r2
            r0.f146f = r1
            r0.f147g = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r19 = this;
            r0 = r19
            r1 = 3
            r2 = 2
            r3 = 8
            r4 = 0
            r7 = 0
            r8 = 1
            r1.m r9 = r1.C0871m.f7018a
            java.lang.Object r10 = r0.f147g
            java.lang.Object r11 = r0.f146f
            int r12 = r0.f145e
            switch(r12) {
                case 0: goto L277;
                case 1: goto L234;
                case 2: goto L22a;
                case 3: goto L21f;
                case 4: goto L212;
                case 5: goto L18c;
                case 6: goto L13c;
                case 7: goto L124;
                case 8: goto L117;
                case 9: goto L6f;
                case 10: goto L50;
                case 11: goto L28;
                default: goto L15;
            }
        L15:
            w.Q r11 = (w.Q) r11
            F0.m r10 = (F0.m) r10
            int r1 = r10.f1266e
            F0.l r2 = new F0.l
            r2.<init>(r1)
            w.r r1 = r11.f7424u
            r1.invoke(r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        L28:
            F0.y r11 = (F0.y) r11
            G.c0 r10 = (G.InterfaceC0088c0) r10
            java.lang.Object r1 = r10.getValue()
            F0.y r1 = (F0.y) r1
            long r1 = r1.f1290b
            long r3 = r11.f1290b
            boolean r1 = z0.C1002F.a(r3, r1)
            if (r1 == 0) goto L4c
            java.lang.Object r1 = r10.getValue()
            F0.y r1 = (F0.y) r1
            z0.F r1 = r1.f1291c
            z0.F r2 = r11.f1291c
            boolean r1 = D1.i.a(r2, r1)
            if (r1 != 0) goto L4f
        L4c:
            r10.setValue(r11)
        L4f:
            return r9
        L50:
            Y.e r11 = (Y.e) r11
            if (r11 != 0) goto L6d
            q0.Z r10 = (q0.Z) r10
            S.p r1 = r10.I0()
            boolean r1 = r1.f2873p
            if (r1 == 0) goto L5f
            goto L60
        L5f:
            r10 = r7
        L60:
            if (r10 == 0) goto L6e
            long r1 = r10.f5241f
            long r1 = i0.c.I(r1)
            Y.e r7 = Y.f.d(r4, r1)
            goto L6e
        L6d:
            r7 = r11
        L6e:
            return r7
        L6f:
            r0.P0 r11 = (r0.P0) r11
            x0.g r1 = r11.f6673h
            x0.g r2 = r11.f6674i
            java.lang.Float r3 = r11.f6671f
            java.lang.Float r4 = r11.f6672g
            r5 = 0
            if (r1 == 0) goto L90
            if (r3 == 0) goto L90
            D1.j r6 = r1.f7795a
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r3 = r3.floatValue()
            float r6 = r6 - r3
            goto L91
        L90:
            r6 = r5
        L91:
            if (r2 == 0) goto La7
            if (r4 == 0) goto La7
            D1.j r3 = r2.f7795a
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r4 = r4.floatValue()
            float r3 = r3 - r4
            goto La8
        La7:
            r3 = r5
        La8:
            int r4 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r4 != 0) goto Lb1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto Lb1
            goto Lfe
        Lb1:
            int r3 = r11.f6669d
            r0.I r10 = (r0.I) r10
            int r3 = r10.w(r3)
            j.r r4 = r10.l()
            int r5 = r10.f6625n
            java.lang.Object r4 = r4.e(r5)
            r0.R0 r4 = (r0.R0) r4
            if (r4 == 0) goto Ld4
            Z0.e r5 = r10.f6626o     // Catch: java.lang.IllegalStateException -> Ld4
            if (r5 == 0) goto Ld4
            android.graphics.Rect r4 = r10.c(r4)     // Catch: java.lang.IllegalStateException -> Ld4
            android.view.accessibility.AccessibilityNodeInfo r5 = r5.f3310a     // Catch: java.lang.IllegalStateException -> Ld4
            r5.setBoundsInScreen(r4)     // Catch: java.lang.IllegalStateException -> Ld4
        Ld4:
            r0.w r4 = r10.f6615d
            r4.invalidate()
            j.r r4 = r10.l()
            java.lang.Object r4 = r4.e(r3)
            r0.R0 r4 = (r0.R0) r4
            if (r4 == 0) goto Lfe
            x0.m r4 = r4.f6679a
            if (r4 == 0) goto Lfe
            q0.D r4 = r4.f7833c
            if (r4 == 0) goto Lfe
            if (r1 == 0) goto Lf4
            j.r r5 = r10.f6628q
            r5.h(r3, r1)
        Lf4:
            if (r2 == 0) goto Lfb
            j.r r5 = r10.f6629r
            r5.h(r3, r2)
        Lfb:
            r10.s(r4)
        Lfe:
            if (r1 == 0) goto L10a
            D1.j r1 = r1.f7795a
            java.lang.Object r1 = r1.invoke()
            java.lang.Float r1 = (java.lang.Float) r1
            r11.f6671f = r1
        L10a:
            if (r2 == 0) goto L116
            D1.j r1 = r2.f7795a
            java.lang.Object r1 = r1.invoke()
            java.lang.Float r1 = (java.lang.Float) r1
            r11.f6672g = r1
        L116:
            return r9
        L117:
            r0.w r11 = (r0.C0851w) r11
            android.view.KeyEvent r10 = (android.view.KeyEvent) r10
            boolean r1 = r0.C0851w.e(r11, r10)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L124:
            q0.j0 r11 = (q0.j0) r11
            o0.F r1 = r11.f6323d
            kotlin.jvm.functions.Function1 r1 = r1.k()
            if (r1 == 0) goto L13b
            q0.N r10 = (q0.N) r10
            r10.getClass()
            q0.M r2 = new q0.M
            r2.<init>(r10)
            r1.invoke(r2)
        L13b:
            return r9
        L13c:
            q0.K r11 = (q0.K) r11
            q0.Z r1 = r11.a()
            q0.Z r1 = r1.f6266q
            if (r1 == 0) goto L14a
            o0.B r1 = r1.f6209l
            if (r1 != 0) goto L156
        L14a:
            q0.D r1 = r11.f6179a
            q0.f0 r1 = q0.AbstractC0746G.a(r1)
            r0.w r1 = (r0.C0851w) r1
            o0.L r1 = r1.getPlacementScope()
        L156:
            q0.J r10 = (q0.J) r10
            kotlin.jvm.functions.Function1 r2 = r10.f6155C
            if (r2 != 0) goto L174
            q0.Z r2 = r11.a()
            long r3 = r10.f6156D
            float r5 = r10.f6157E
            r1.getClass()
            o0.AbstractC0536L.a(r1, r2)
            long r10 = r2.f5243h
            long r3 = L0.h.c(r3, r10)
            r2.c0(r3, r5, r7)
            goto L18b
        L174:
            q0.Z r3 = r11.a()
            long r4 = r10.f6156D
            float r6 = r10.f6157E
            r1.getClass()
            o0.AbstractC0536L.a(r1, r3)
            long r7 = r3.f5243h
            long r4 = L0.h.c(r4, r7)
            r3.c0(r4, r6, r2)
        L18b:
            return r9
        L18c:
            q0.D r11 = (q0.C0743D) r11
            G.t r1 = r11.f6120y
            java.lang.Object r2 = r1.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r2 = r2 & r3
            if (r2 == 0) goto L211
            java.lang.Object r1 = r1.f1560e
            q0.n0 r1 = (q0.n0) r1
        L19d:
            if (r1 == 0) goto L211
            int r2 = r1.f2863f
            r2 = r2 & r3
            if (r2 == 0) goto L20e
            r2 = r1
            r4 = r7
        L1a6:
            if (r2 == 0) goto L20e
            boolean r5 = r2 instanceof q0.m0
            if (r5 == 0) goto L1d4
            q0.m0 r2 = (q0.m0) r2
            boolean r5 = r2.O()
            r11 = r10
            D1.t r11 = (D1.t) r11
            if (r5 == 0) goto L1c0
            x0.i r5 = new x0.i
            r5.<init>()
            r11.f943d = r5
            r5.f7827f = r8
        L1c0:
            boolean r5 = r2.R()
            if (r5 == 0) goto L1cc
            java.lang.Object r5 = r11.f943d
            x0.i r5 = (x0.i) r5
            r5.f7826e = r8
        L1cc:
            java.lang.Object r5 = r11.f943d
            x0.i r5 = (x0.i) r5
            r2.C(r5)
            goto L209
        L1d4:
            int r5 = r2.f2863f
            r5 = r5 & r3
            if (r5 == 0) goto L209
            boolean r5 = r2 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L209
            r5 = r2
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r11 = 0
        L1e3:
            if (r5 == 0) goto L206
            int r12 = r5.f2863f
            r12 = r12 & r3
            if (r12 == 0) goto L203
            int r11 = r11 + r8
            if (r11 != r8) goto L1ef
            r2 = r5
            goto L203
        L1ef:
            if (r4 != 0) goto L1fa
            I.d r4 = new I.d
            r12 = 16
            S.p[] r12 = new S.p[r12]
            r4.<init>(r12)
        L1fa:
            if (r2 == 0) goto L200
            r4.b(r2)
            r2 = r7
        L200:
            r4.b(r5)
        L203:
            S.p r5 = r5.f2866i
            goto L1e3
        L206:
            if (r11 != r8) goto L209
            goto L1a6
        L209:
            S.p r2 = q0.AbstractC0754f.f(r4)
            goto L1a6
        L20e:
            S.p r1 = r1.f2865h
            goto L19d
        L211:
            return r9
        L212:
            G.z r1 = o0.AbstractC0535K.f5237a
            n.F r10 = (n.F) r10
            java.lang.Object r1 = q0.AbstractC0754f.i(r10, r1)
            D1.t r11 = (D1.t) r11
            r11.f943d = r1
            return r9
        L21f:
            X.t r10 = (X.t) r10
            X.l r1 = r10.w0()
            D1.t r11 = (D1.t) r11
            r11.f943d = r1
            return r9
        L22a:
            W.b r11 = (W.b) r11
            kotlin.jvm.functions.Function1 r1 = r11.f3010t
            W.c r10 = (W.c) r10
            r1.invoke(r10)
            return r9
        L234:
            j.C r11 = (j.C) r11
            java.lang.Object[] r4 = r11.f4237b
            long[] r5 = r11.f4236a
            int r7 = r5.length
            int r7 = r7 - r2
            if (r7 < 0) goto L276
            r2 = 0
        L23f:
            r11 = r5[r2]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L272
            int r13 = r2 - r7
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        L257:
            if (r14 >= r13) goto L270
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r11
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L26d
            int r15 = r2 << 3
            int r15 = r15 + r14
            r15 = r4[r15]
            r6 = r10
            G.u r6 = (G.C0122u) r6
            r6.x(r15)
        L26d:
            long r11 = r11 >> r3
            int r14 = r14 + r8
            goto L257
        L270:
            if (r13 != r3) goto L276
        L272:
            if (r2 == r7) goto L276
            int r2 = r2 + r8
            goto L23f
        L276:
            return r9
        L277:
            G.c0 r10 = (G.InterfaceC0088c0) r10
            java.lang.Object r3 = r10.getValue()
            L0.j r3 = (L0.j) r3
            long r9 = r3.f1916a
            A.b0 r11 = (A.b0) r11
            Y.c r3 = r11.g()
            r12 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r3 == 0) goto L353
            w.Q r6 = r11.f94d
            if (r6 == 0) goto L296
            w.Y r6 = r6.f7404a
            z0.f r7 = r6.f7468a
        L296:
            if (r7 == 0) goto L353
            java.lang.String r6 = r7.f8132a
            int r6 = r6.length()
            if (r6 != 0) goto L2a2
            goto L353
        L2a2:
            G.j0 r6 = r11.f105o
            java.lang.Object r6 = r6.getValue()
            w.F r6 = (w.EnumC0935F) r6
            r7 = -1
            if (r6 != 0) goto L2af
            r6 = r7
            goto L2b7
        L2af:
            int[] r14 = A.e0.f133a
            int r6 = r6.ordinal()
            r6 = r14[r6]
        L2b7:
            if (r6 == r7) goto L353
            r7 = 32
            if (r6 == r8) goto L2d8
            if (r6 == r2) goto L2d8
            if (r6 != r1) goto L2d2
            F0.y r1 = r11.j()
            long r14 = r1.f1290b
            int r1 = z0.C1002F.f8106c
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r17
        L2d0:
            int r1 = (int) r14
            goto L2e2
        L2d2:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        L2d8:
            F0.y r1 = r11.j()
            long r14 = r1.f1290b
            int r1 = z0.C1002F.f8106c
            long r14 = r14 >> r7
            goto L2d0
        L2e2:
            w.Q r6 = r11.f94d
            if (r6 == 0) goto L353
            w.p0 r6 = r6.d()
            if (r6 != 0) goto L2ed
            goto L353
        L2ed:
            w.Q r8 = r11.f94d
            if (r8 == 0) goto L353
            w.Y r8 = r8.f7404a
            z0.f r8 = r8.f7468a
            if (r8 != 0) goto L2f8
            goto L353
        L2f8:
            D.N r11 = r11.f92b
            r11.a(r1)
            java.lang.String r8 = r8.f8132a
            int r8 = r8.length()
            r11 = 0
            int r1 = a.AbstractC0220a.u(r1, r11, r8)
            long r14 = r3.f3093a
            long r14 = r6.d(r14)
            float r3 = Y.c.d(r14)
            z0.D r6 = r6.f7642a
            int r1 = r6.e(r1)
            float r8 = r6.f(r1)
            float r11 = r6.g(r1)
            float r14 = java.lang.Math.min(r8, r11)
            float r8 = java.lang.Math.max(r8, r11)
            float r8 = a.AbstractC0220a.t(r3, r14, r8)
            boolean r4 = L0.j.a(r9, r4)
            if (r4 != 0) goto L341
            float r3 = r3 - r8
            float r3 = java.lang.Math.abs(r3)
            long r4 = r9 >> r7
            int r4 = (int) r4
            int r4 = r4 / r2
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L341
            goto L353
        L341:
            z0.m r3 = r6.f8096b
            float r4 = r3.d(r1)
            float r1 = r3.b(r1)
            float r1 = r1 - r4
            float r2 = (float) r2
            float r1 = r1 / r2
            float r1 = r1 + r4
            long r12 = Y.d.z(r8, r1)
        L353:
            Y.c r1 = new Y.c
            r1.<init>(r12)
            return r1
    }
}
