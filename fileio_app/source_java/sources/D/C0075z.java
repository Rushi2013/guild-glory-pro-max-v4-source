package D;
/* renamed from: D.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0075z extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f904e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f905f;

    public /* synthetic */ C0075z(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f904e = r1
            r0.f905f = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    public C0075z(D.D0 r2) {
            r1 = this;
            r0 = 1
            r1.f904e = r0
            O.o r0 = o1.AbstractC0594c.f5417a
            r1.f905f = r2
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0075z(kotlin.jvm.functions.Function2 r2) {
            r1 = this;
            r0 = 4
            r1.f904e = r0
            D1.j r2 = (D1.j) r2
            r1.f905f = r2
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0075z(r.H r2) {
            r1 = this;
            r0 = 0
            r1.f904e = r0
            O.o r0 = o1.AbstractC0594c.f5417a
            r1.f905f = r2
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r24, java.lang.Object r25) {
            r23 = this;
            r1 = r23
            r0 = r25
            r4 = 255(0xff, double:1.26E-321)
            r6 = 8
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r9 = 7
            r10 = 0
            r11 = 2
            r12 = 3
            r13 = 0
            r14 = 1
            int r15 = r1.f904e
            switch(r15) {
                case 0: goto L3b5;
                case 1: goto L38d;
                case 2: goto L2cc;
                case 3: goto L23a;
                case 4: goto L1ff;
                case 5: goto L1a3;
                case 6: goto L136;
                case 7: goto L10c;
                case 8: goto Lf0;
                case 9: goto Lcf;
                case 10: goto L9d;
                case 11: goto L7b;
                case 12: goto L69;
                default: goto L18;
            }
        L18:
            r2 = r24
            android.graphics.RectF r2 = (android.graphics.RectF) r2
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            Y.e r2 = Z.J.D(r2)
            Y.e r0 = Z.J.D(r0)
            java.lang.Object r3 = r1.f905f
            A.s r3 = (A.C0021s) r3
            int r3 = r3.f186a
            switch(r3) {
                case 10: goto L60;
                default: goto L2f;
            }
        L2f:
            long r2 = r2.a()
            r0.getClass()
            float r4 = Y.c.d(r2)
            float r5 = r0.f3097a
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L64
            float r4 = Y.c.d(r2)
            float r5 = r0.f3099c
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L64
            float r4 = Y.c.e(r2)
            float r5 = r0.f3098b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L64
            float r2 = Y.c.e(r2)
            float r0 = r0.f3100d
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L64
            r13 = r14
            goto L64
        L60:
            boolean r13 = r2.f(r0)
        L64:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            return r0
        L69:
            r2 = r24
            k0.s r2 = (k0.s) r2
            Y.c r0 = (Y.c) r0
            long r2 = r0.f3093a
            java.lang.Object r0 = r1.f905f
            w.Z r0 = (w.Z) r0
            r0.d(r2)
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L7b:
            r2 = r24
            G.p r2 = (G.C0113p) r2
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r0 = r0 & r12
            if (r0 != r11) goto L93
            boolean r0 = r2.B()
            if (r0 != 0) goto L8f
            goto L93
        L8f:
            r2.P()
            goto L9a
        L93:
            java.lang.Object r0 = r1.f905f
            r0.a r0 = (r0.AbstractC0808a) r0
            r0.a(r13, r2)
        L9a:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L9d:
            r2 = r24
            Z.p r2 = (Z.InterfaceC0215p) r2
            c0.b r0 = (c0.C0289b) r0
            java.lang.Object r3 = r1.f905f
            q0.Z r3 = (q0.Z) r3
            q0.D r4 = r3.f6264o
            boolean r4 = r4.E()
            if (r4 == 0) goto Lca
            q0.D r4 = r3.f6264o
            q0.f0 r4 = q0.AbstractC0746G.a(r4)
            r0.w r4 = (r0.C0851w) r4
            q0.h0 r4 = r4.getSnapshotObserver()
            Z.L r5 = q0.Z.f6253H
            q0.e r5 = q0.C0753e.f6288h
            n.o r6 = new n.o
            r6.<init>(r3, r2, r0, r12)
            r4.a(r3, r5, r6)
            r3.f6262F = r13
            goto Lcc
        Lca:
            r3.f6262F = r14
        Lcc:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        Lcf:
            r2 = r24
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r3 = r1.f905f
            p.l0 r3 = (p.C0656l0) r3
            M1.w r4 = r3.k0()
            p.j0 r5 = new p.j0
            r5.<init>(r3, r2, r0, r10)
            M1.AbstractC0157x.p(r4, r10, r13, r5, r12)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        Lf0:
            r2 = r24
            l.u r2 = (l.u) r2
            l.u r0 = (l.u) r0
            l.u r3 = l.u.f4604f
            if (r2 != r3) goto L107
            if (r0 != r3) goto L107
            java.lang.Object r0 = r1.f905f
            l.E r0 = (l.C0419E) r0
            l.L r0 = r0.f4537a
            boolean r0 = r0.f4550b
            if (r0 != 0) goto L107
            r13 = r14
        L107:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r13)
            return r0
        L10c:
            r2 = r24
            S.q r2 = (S.q) r2
            S.o r0 = (S.o) r0
            boolean r3 = r0 instanceof S.l
            if (r3 == 0) goto L131
            S.l r0 = (S.l) r0
            D1.j r0 = r0.f2858b
            D1.w.d(r12, r0)
            S.n r3 = S.n.f2860a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            java.lang.Object r5 = r1.f905f
            G.p r5 = (G.C0113p) r5
            java.lang.Object r0 = r0.invoke(r3, r5, r4)
            S.q r0 = (S.q) r0
            S.q r0 = S.a.c(r5, r0)
        L131:
            S.q r0 = r2.i(r0)
            return r0
        L136:
            r2 = r24
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            v1.g r0 = (v1.g) r0
            v1.h r3 = r0.getKey()
            java.lang.Object r4 = r1.f905f
            Q1.t r4 = (Q1.t) r4
            v1.i r4 = r4.f2761h
            v1.g r4 = r4.j(r3)
            M1.t r5 = M1.C0153t.f2034e
            if (r3 == r5) goto L15e
            if (r0 == r4) goto L157
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L159
        L157:
            int r0 = r2 + 1
        L159:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L178
        L15e:
            M1.U r4 = (M1.U) r4
            M1.U r0 = (M1.U) r0
        L162:
            if (r0 != 0) goto L165
            goto L16e
        L165:
            if (r0 != r4) goto L169
        L167:
            r10 = r0
            goto L16e
        L169:
            boolean r3 = r0 instanceof R1.r
            if (r3 != 0) goto L19e
            goto L167
        L16e:
            if (r10 != r4) goto L179
            if (r4 != 0) goto L173
            goto L174
        L173:
            int r2 = r2 + r14
        L174:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L178:
            return r0
        L179:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r3 = ", expected child of "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L19e:
            M1.U r0 = r0.getParent()
            goto L162
        L1a3:
            r2 = r24
            java.util.Set r2 = (java.util.Set) r2
            Q.i r0 = (Q.i) r0
        L1a9:
            java.lang.Object r0 = r1.f905f
            Q.v r0 = (Q.v) r0
            java.util.concurrent.atomic.AtomicReference r3 = r0.f2677b
            java.lang.Object r4 = r3.get()
            if (r4 != 0) goto L1b9
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            goto L1d7
        L1b9:
            boolean r5 = r4 instanceof java.util.Set
            if (r5 == 0) goto L1c8
            java.util.Set[] r5 = new java.util.Set[r11]
            r5[r13] = r4
            r5[r14] = r2
            java.util.List r5 = s1.m.H(r5)
            goto L1d7
        L1c8:
            boolean r5 = r4 instanceof java.util.List
            if (r5 == 0) goto L1f9
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r6 = Y.f.v(r2)
            java.util.ArrayList r5 = s1.l.Y(r5, r6)
        L1d7:
            boolean r6 = r3.compareAndSet(r4, r5)
            if (r6 == 0) goto L1f2
            boolean r2 = Q.v.a(r0)
            if (r2 == 0) goto L1ef
            A.K r2 = new A.K
            r3 = 11
            r2.<init>(r3, r0)
            D1.j r0 = r0.f2676a
            r0.invoke(r2)
        L1ef:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L1f2:
            java.lang.Object r6 = r3.get()
            if (r6 == r4) goto L1d7
            goto L1a9
        L1f9:
            java.lang.String r0 = "Unexpected notification"
            G.C0089d.v(r0)
            throw r10
        L1ff:
            r2 = r24
            P.b r2 = (P.b) r2
            java.lang.Object r3 = r1.f905f
            D1.j r3 = (D1.j) r3
            java.lang.Object r0 = r3.invoke(r2, r0)
            java.util.List r0 = (java.util.List) r0
            int r3 = r0.size()
        L211:
            if (r13 >= r3) goto L22e
            java.lang.Object r4 = r0.get(r13)
            if (r4 == 0) goto L22c
            P.k r5 = r2.f2431e
            if (r5 == 0) goto L22c
            boolean r4 = r5.b(r4)
            if (r4 == 0) goto L224
            goto L22c
        L224:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "item can't be saved"
            r0.<init>(r2)
            throw r0
        L22c:
            int r13 = r13 + r14
            goto L211
        L22e:
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L239
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r0)
        L239:
            return r10
        L23a:
            r10 = r24
            java.util.Set r10 = (java.util.Set) r10
            Q.i r0 = (Q.i) r0
            boolean r0 = r10 instanceof I.f
            r15 = 4
            if (r0 == 0) goto L297
            r0 = r10
            I.f r0 = (I.f) r0
            j.C r0 = r0.f1766d
            java.lang.Object[] r13 = r0.f4237b
            long[] r0 = r0.f4236a
            int r14 = r0.length
            int r14 = r14 - r11
            if (r14 < 0) goto L2c9
            r24 = r13
            r11 = 0
        L255:
            r12 = r0[r11]
            long r2 = ~r12
            long r2 = r2 << r9
            long r2 = r2 & r12
            long r2 = r2 & r7
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 == 0) goto L290
            int r2 = r11 - r14
            int r2 = ~r2
            int r2 = r2 >>> 31
            int r2 = 8 - r2
            r3 = 0
        L267:
            if (r3 >= r2) goto L28c
            long r19 = r12 & r4
            r17 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r19 >= 0) goto L286
            r16 = 3
            int r19 = r11 << 3
            int r19 = r19 + r3
            r4 = r24[r19]
            boolean r5 = r4 instanceof Q.y
            if (r5 == 0) goto L2c2
            Q.y r4 = (Q.y) r4
            boolean r4 = r4.e(r15)
            if (r4 == 0) goto L286
            goto L2c2
        L286:
            long r12 = r12 >> r6
            r4 = 1
            int r3 = r3 + r4
            r4 = 255(0xff, double:1.26E-321)
            goto L267
        L28c:
            r4 = 1
            if (r2 != r6) goto L2c9
            goto L291
        L290:
            r4 = 1
        L291:
            if (r11 == r14) goto L2c9
            int r11 = r11 + r4
            r4 = 255(0xff, double:1.26E-321)
            goto L255
        L297:
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L2a8
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L2a8
            goto L2c9
        L2a8:
            java.util.Iterator r0 = r0.iterator()
        L2ac:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2c9
            java.lang.Object r2 = r0.next()
            boolean r3 = r2 instanceof Q.y
            if (r3 == 0) goto L2c2
            Q.y r2 = (Q.y) r2
            boolean r2 = r2.e(r15)
            if (r2 == 0) goto L2ac
        L2c2:
            java.lang.Object r0 = r1.f905f
            O1.b r0 = (O1.b) r0
            r0.m(r10)
        L2c9:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L2cc:
            r2 = r24
            java.util.Set r2 = (java.util.Set) r2
            Q.i r0 = (Q.i) r0
            java.lang.Object r0 = r1.f905f
            G.z0 r0 = (G.z0) r0
            java.lang.Object r3 = r0.f1631b
            monitor-enter(r3)
            P1.G r4 = r0.f1647r     // Catch: java.lang.Throwable -> L331
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L331
            G.t0 r4 = (G.EnumC0121t0) r4     // Catch: java.lang.Throwable -> L331
            G.t0 r5 = G.EnumC0121t0.f1569h     // Catch: java.lang.Throwable -> L331
            int r4 = r4.compareTo(r5)     // Catch: java.lang.Throwable -> L331
            if (r4 < 0) goto L37e
            j.C r4 = r0.f1636g     // Catch: java.lang.Throwable -> L331
            boolean r5 = r2 instanceof I.f     // Catch: java.lang.Throwable -> L331
            if (r5 == 0) goto L357
            I.f r2 = (I.f) r2     // Catch: java.lang.Throwable -> L331
            j.C r2 = r2.f1766d     // Catch: java.lang.Throwable -> L331
            java.lang.Object[] r5 = r2.f4237b     // Catch: java.lang.Throwable -> L331
            long[] r2 = r2.f4236a     // Catch: java.lang.Throwable -> L331
            int r10 = r2.length     // Catch: java.lang.Throwable -> L331
            int r10 = r10 - r11
            if (r10 < 0) goto L37a
            r11 = 0
        L2fc:
            r12 = r2[r11]     // Catch: java.lang.Throwable -> L331
            long r14 = ~r12     // Catch: java.lang.Throwable -> L331
            long r14 = r14 << r9
            long r14 = r14 & r12
            long r14 = r14 & r7
            int r14 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r14 == 0) goto L348
            int r14 = r11 - r10
            int r14 = ~r14     // Catch: java.lang.Throwable -> L331
            int r14 = r14 >>> 31
            int r14 = 8 - r14
            r15 = 0
        L30e:
            if (r15 >= r14) goto L340
            r19 = 255(0xff, double:1.26E-321)
            long r21 = r12 & r19
            r17 = 128(0x80, double:6.3E-322)
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 >= 0) goto L336
            r16 = 3
            int r21 = r11 << 3
            int r21 = r21 + r15
            r7 = r5[r21]     // Catch: java.lang.Throwable -> L331
            boolean r8 = r7 instanceof Q.y     // Catch: java.lang.Throwable -> L331
            if (r8 == 0) goto L333
            r8 = r7
            Q.y r8 = (Q.y) r8     // Catch: java.lang.Throwable -> L331
            r9 = 1
            boolean r8 = r8.e(r9)     // Catch: java.lang.Throwable -> L331
            if (r8 != 0) goto L333
            goto L336
        L331:
            r0 = move-exception
            goto L38b
        L333:
            r4.a(r7)     // Catch: java.lang.Throwable -> L331
        L336:
            long r12 = r12 >> r6
            r7 = 1
            int r15 = r15 + r7
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r9 = 7
            goto L30e
        L340:
            r7 = 1
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            if (r14 != r6) goto L37a
            goto L34d
        L348:
            r7 = 1
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
        L34d:
            if (r11 == r10) goto L37a
            int r11 = r11 + r7
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r9 = 7
            goto L2fc
        L357:
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L331
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L331
        L35d:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Throwable -> L331
            if (r5 == 0) goto L37a
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Throwable -> L331
            boolean r6 = r5 instanceof Q.y     // Catch: java.lang.Throwable -> L331
            if (r6 == 0) goto L376
            r6 = r5
            Q.y r6 = (Q.y) r6     // Catch: java.lang.Throwable -> L331
            r7 = 1
            boolean r6 = r6.e(r7)     // Catch: java.lang.Throwable -> L331
            if (r6 != 0) goto L376
            goto L35d
        L376:
            r4.a(r5)     // Catch: java.lang.Throwable -> L331
            goto L35d
        L37a:
            M1.e r10 = r0.t()     // Catch: java.lang.Throwable -> L331
        L37e:
            monitor-exit(r3)
            if (r10 == 0) goto L388
            r1.m r0 = r1.C0871m.f7018a
            M1.f r10 = (M1.C0140f) r10
            r10.r(r0)
        L388:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L38b:
            monitor-exit(r3)
            throw r0
        L38d:
            r2 = r24
            G.p r2 = (G.C0113p) r2
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3 = 3
            r0 = r0 & r3
            if (r0 != r11) goto L3a6
            boolean r0 = r2.B()
            if (r0 != 0) goto L3a2
            goto L3a6
        L3a2:
            r2.P()
            goto L3b2
        L3a6:
            java.lang.Object r0 = r1.f905f
            D.D0 r0 = (D.D0) r0
            z0.G r0 = r0.f554j
            O.o r3 = o1.AbstractC0594c.f5417a
            r4 = 0
            D.C0.a(r0, r3, r2, r4)
        L3b2:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L3b5:
            r2 = r24
            G.p r2 = (G.C0113p) r2
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3 = 3
            r0 = r0 & r3
            if (r0 != r11) goto L3ce
            boolean r0 = r2.B()
            if (r0 != 0) goto L3ca
            goto L3ce
        L3ca:
            r2.P()
            goto L43d
        L3ce:
            float r0 = D.AbstractC0070u.f867b
            float r3 = D.AbstractC0070u.f868c
            S.q r0 = androidx.compose.foundation.layout.b.c(r0, r3)
            java.lang.Object r3 = r1.f905f
            r.H r3 = (r.H) r3
            S.q r0 = androidx.compose.foundation.layout.b.h(r0, r3)
            r.e r3 = r.AbstractC0794j.f6505d
            S.h r4 = S.b.f2843n
            r5 = 54
            r.M r3 = r.L.a(r3, r4, r2, r5)
            int r4 = r2.f1510P
            G.n0 r5 = r2.m()
            S.q r0 = S.a.d(r2, r0)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r2.Y()
            boolean r7 = r2.f1509O
            if (r7 == 0) goto L404
            r2.l(r6)
            goto L407
        L404:
            r2.h0()
        L407:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r2, r3, r6)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r2, r5, r3)
            q0.h r3 = q0.C0757i.f6321f
            boolean r5 = r2.f1509O
            if (r5 != 0) goto L425
            java.lang.Object r5 = r2.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = D1.i.a(r5, r6)
            if (r5 != 0) goto L428
        L425:
            A.AbstractC0016m.k(r4, r2, r4, r3)
        L428:
            q0.h r3 = q0.C0757i.f6318c
            G.C0089d.Q(r2, r0, r3)
            r.N r0 = r.N.f6454a
            r3 = 6
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            O.o r4 = o1.AbstractC0594c.f5420d
            r4.invoke(r0, r2, r3)
            r0 = 1
            r2.p(r0)
        L43d:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
