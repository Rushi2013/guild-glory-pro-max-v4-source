package A;
/* renamed from: A.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0027y extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f208e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f209f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f210g;

    public /* synthetic */ C0027y(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f208e = r2
            r0.f209f = r1
            r0.f210g = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = 4
            r1 = 0
            r3 = 7
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 1
            int r10 = r12.f208e
            switch(r10) {
                case 0: goto L537;
                case 1: goto L498;
                case 2: goto L481;
                case 3: goto L3c2;
                case 4: goto L39a;
                case 5: goto L381;
                case 6: goto L34f;
                case 7: goto L33c;
                case 8: goto L32a;
                case 9: goto L314;
                case 10: goto L302;
                case 11: goto L2f0;
                case 12: goto L2ca;
                case 13: goto L271;
                case 14: goto L255;
                case 15: goto L23d;
                case 16: goto L228;
                case 17: goto L218;
                case 18: goto L203;
                case 19: goto L1f3;
                case 20: goto L1d8;
                case 21: goto L1c6;
                case 22: goto L127;
                case 23: goto Le4;
                case 24: goto Lc9;
                case 25: goto L99;
                case 26: goto L81;
                case 27: goto L6a;
                case 28: goto L53;
                default: goto Lf;
            }
        Lf:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f209f
            r0.y0 r13 = (r0.C0856y0) r13
            java.lang.Object r0 = r13.f7002c
            monitor-enter(r0)
            r13.f7004e = r9     // Catch: java.lang.Throwable -> L3b
            I.d r1 = r13.f7003d     // Catch: java.lang.Throwable -> L3b
            int r2 = r1.f1755f     // Catch: java.lang.Throwable -> L3b
            if (r2 <= 0) goto L3d
            java.lang.Object[] r1 = r1.f1753d     // Catch: java.lang.Throwable -> L3b
        L22:
            r3 = r1[r8]     // Catch: java.lang.Throwable -> L3b
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L3b
            F0.q r3 = (F0.q) r3     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L37
            y.A r4 = r3.f1274b     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L37
            r3.a(r4)     // Catch: java.lang.Throwable -> L3b
            r3.f1274b = r7     // Catch: java.lang.Throwable -> L3b
        L37:
            int r8 = r8 + r9
            if (r8 < r2) goto L22
            goto L3d
        L3b:
            r13 = move-exception
            goto L51
        L3d:
            I.d r13 = r13.f7003d     // Catch: java.lang.Throwable -> L3b
            r13.g()     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r0)
            java.lang.Object r13 = r12.f210g
            r0.X r13 = (r0.X) r13
            F0.z r13 = r13.f6721e
            F0.t r13 = r13.f1292a
            r13.f()
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L51:
            monitor-exit(r0)
            throw r13
        L53:
            M1.w r13 = (M1.InterfaceC0156w) r13
            r0.y0 r13 = new r0.y0
            A.K r0 = new A.K
            java.lang.Object r1 = r12.f210g
            r0.X r1 = (r0.X) r1
            r2 = 27
            r0.<init>(r2, r1)
            java.lang.Object r1 = r12.f209f
            y.y r1 = (y.y) r1
            r13.<init>(r1, r0)
            return r13
        L6a:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            android.content.Context r13 = (android.content.Context) r13
            android.content.Context r0 = r13.getApplicationContext()
            java.lang.Object r1 = r12.f210g
            r0.U r1 = (r0.U) r1
            r0.registerComponentCallbacks(r1)
            m.H r0 = new m.H
            r0.<init>(r13, r3, r1)
            return r0
        L81:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            android.content.Context r13 = (android.content.Context) r13
            android.content.Context r0 = r13.getApplicationContext()
            java.lang.Object r1 = r12.f210g
            r0.T r1 = (r0.T) r1
            r0.registerComponentCallbacks(r1)
            m.H r0 = new m.H
            r2 = 6
            r0.<init>(r13, r2, r1)
            return r0
        L99:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            r.U r13 = (r.U) r13
            int r0 = r13.f6485s
            java.lang.Object r1 = r12.f210g
            android.view.View r1 = (android.view.View) r1
            if (r0 != 0) goto Lbd
            int r0 = Y0.AbstractC0197u.f3180a
            r.B r0 = r13.f6486t
            Y0.AbstractC0193p.b(r1, r0)
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto Lb7
            r1.requestApplyInsets()
        Lb7:
            r1.addOnAttachStateChangeListener(r0)
            Y0.AbstractC0197u.a(r1, r0)
        Lbd:
            int r0 = r13.f6485s
            int r0 = r0 + r9
            r13.f6485s = r0
            m.H r0 = new m.H
            r2 = 5
            r0.<init>(r13, r2, r1)
            return r0
        Lc9:
            java.lang.Number r13 = (java.lang.Number) r13
            r13.longValue()
            java.lang.Object r13 = r12.f209f
            p.Y0 r13 = (p.Y0) r13
            float r0 = r13.f5724e
            r13.f5724e = r6
            java.lang.Float r13 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r12.f210g
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r13)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        Le4:
            p.s r13 = (p.C0668s) r13
            long r0 = r13.f5857a
            java.lang.Object r13 = r12.f210g
            p.u0 r13 = (p.C0673u0) r13
            p.N r13 = r13.f5871d
            p.N r2 = p.EnumC0631N.f5647e
            if (r13 != r2) goto Lf7
            long r0 = Y.c.a(r0, r6, r9)
            goto Lfb
        Lf7:
            long r0 = Y.c.a(r0, r6, r5)
        Lfb:
            java.lang.Object r13 = r12.f209f
            p.r0 r13 = (p.C0667r0) r13
            p.u0 r13 = r13.f5856a
            r13.f5874g = r9
            n.c0 r2 = r13.f5869b
            if (r2 == 0) goto L11f
            p.m0 r3 = r13.f5868a
            boolean r3 = r3.a()
            if (r3 != 0) goto L117
            p.m0 r3 = r13.f5868a
            boolean r3 = r3.d()
            if (r3 == 0) goto L11f
        L117:
            int r3 = r13.f5874g
            A.h0 r13 = r13.f5877j
            r2.f(r0, r3, r13)
            goto L124
        L11f:
            p.U r2 = r13.f5875h
            p.C0673u0.a(r13, r2, r0, r9)
        L124:
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L127:
            k0.s r13 = (k0.s) r13
            java.lang.Object r0 = r12.f209f
            l0.c r0 = (l0.C0446c) r0
            Y.h.g(r0, r13)
            G.T0 r13 = r0.AbstractC0833m0.f6842q
            java.lang.Object r3 = r12.f210g
            p.l0 r3 = (p.C0656l0) r3
            java.lang.Object r13 = q0.AbstractC0754f.i(r3, r13)
            r0.W0 r13 = (r0.W0) r13
            float r13 = r13.d()
            long r4 = a.AbstractC0220a.f(r13, r13)
            float r13 = L0.o.b(r4)
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r13 <= 0) goto L1b0
            float r13 = L0.o.c(r4)
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r13 <= 0) goto L1b0
            float r13 = L0.o.b(r4)
            l0.b r7 = r0.f4632a
            float r13 = r7.b(r13)
            float r4 = L0.o.c(r4)
            l0.b r5 = r0.f4633b
            float r4 = r5.b(r4)
            long r9 = a.AbstractC0220a.f(r13, r4)
            l0.a[] r13 = r7.f4627d
            int r4 = r13.length
            s1.k.x0(r13, r8, r4)
            r7.f4628e = r8
            l0.a[] r13 = r5.f4627d
            int r4 = r13.length
            s1.k.x0(r13, r8, r4)
            r5.f4628e = r8
            r0.f4634c = r1
            O1.b r13 = r3.f5818w
            if (r13 == 0) goto L1ad
            p.u r0 = new p.u
            float r1 = L0.o.b(r9)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L190
            r1 = r6
            goto L194
        L190:
            float r1 = L0.o.b(r9)
        L194:
            float r2 = L0.o.c(r9)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L19f
            goto L1a3
        L19f:
            float r6 = L0.o.c(r9)
        L1a3:
            long r1 = a.AbstractC0220a.f(r1, r6)
            r0.<init>(r1)
            r13.m(r0)
        L1ad:
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L1b0:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "maximumVelocity should be a positive value. You specified="
            r13.<init>(r0)
            java.lang.String r0 = L0.o.f(r4)
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            Y.h.I(r13)
            throw r7
        L1c6:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f209f
            k0.h r13 = (k0.C0400h) r13
            I.d r13 = r13.f4442a
            java.lang.Object r0 = r12.f210g
            p.h r0 = (p.C0647h) r0
            r13.m(r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L1d8:
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r12.f210g
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r13 = r1.get(r13)
            java.lang.Object r1 = r12.f209f
            o1.H r1 = (o1.C0582H) r1
            java.lang.Object r13 = r1.invoke(r0, r13)
            return r13
        L1f3:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f210g
            q.h r13 = (q.InterfaceC0734h) r13
            java.lang.Object r0 = r12.f209f
            q.i r0 = (q.C0735i) r0
            r0.b(r13)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L203:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            m.h0 r13 = (m.h0) r13
            Q.s r0 = r13.f4834i
            java.lang.Object r1 = r12.f210g
            m.d0 r1 = (m.d0) r1
            r0.add(r1)
            m.H r0 = new m.H
            r0.<init>(r13, r4, r1)
            return r0
        L218:
            G.I r13 = (G.I) r13
            m.H r13 = new m.H
            java.lang.Object r0 = r12.f209f
            m.h0 r0 = (m.h0) r0
            java.lang.Object r1 = r12.f210g
            m.a0 r1 = (m.a0) r1
            r13.<init>(r0, r5, r1)
            return r13
        L228:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            m.h0 r13 = (m.h0) r13
            Q.s r0 = r13.f4835j
            java.lang.Object r1 = r12.f210g
            m.h0 r1 = (m.h0) r1
            r0.add(r1)
            m.H r0 = new m.H
            r0.<init>(r13, r9, r1)
            return r0
        L23d:
            G.I r13 = (G.I) r13
            m.f0 r13 = new m.f0
            java.lang.Object r1 = r12.f210g
            m.h0 r1 = (m.h0) r1
            r13.<init>(r1, r7)
            java.lang.Object r1 = r12.f209f
            R1.d r1 = (R1.d) r1
            M1.AbstractC0157x.p(r1, r7, r0, r13, r9)
            m.g0 r13 = new m.g0
            r13.<init>()
            return r13
        L255:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            m.G r13 = (m.G) r13
            I.d r0 = r13.f4665a
            java.lang.Object r1 = r12.f210g
            m.D r1 = (m.D) r1
            r0.b(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.j0 r2 = r13.f4666b
            r2.setValue(r0)
            m.H r0 = new m.H
            r0.<init>(r13, r8, r1)
            return r0
        L271:
            m.b0 r13 = (m.b0) r13
            java.lang.Object r0 = r12.f209f
            l.m r0 = (l.C0439m) r0
            java.lang.Object r4 = r13.b()
            j.z r0 = r0.f4587d
            java.lang.Object r4 = r0.e(r4)
            G.S0 r4 = (G.S0) r4
            if (r4 == 0) goto L28e
            java.lang.Object r4 = r4.getValue()
            L0.j r4 = (L0.j) r4
            long r4 = r4.f1916a
            goto L28f
        L28e:
            r4 = r1
        L28f:
            java.lang.Object r13 = r13.c()
            java.lang.Object r13 = r0.e(r13)
            G.S0 r13 = (G.S0) r13
            if (r13 == 0) goto L2a3
            java.lang.Object r13 = r13.getValue()
            L0.j r13 = (L0.j) r13
            long r1 = r13.f1916a
        L2a3:
            java.lang.Object r13 = r12.f210g
            l.l r13 = (l.C0438l) r13
            G.c0 r13 = r13.f4582b
            java.lang.Object r13 = r13.getValue()
            l.J r13 = (l.C0424J) r13
            if (r13 == 0) goto L2c5
            L0.j r0 = new L0.j
            r0.<init>(r4)
            L0.j r4 = new L0.j
            r4.<init>(r1)
            kotlin.jvm.functions.Function2 r13 = r13.f4547b
            java.lang.Object r13 = r13.invoke(r0, r4)
            m.y r13 = (m.InterfaceC0474y) r13
            if (r13 != 0) goto L2c9
        L2c5:
            m.Q r13 = m.AbstractC0455e.k(r6, r7, r3)
        L2c9:
            return r13
        L2ca:
            o0.L r13 = (o0.AbstractC0536L) r13
            java.lang.Object r0 = r12.f210g
            l.t r0 = (l.t) r0
            G.f0 r0 = r0.f4600c
            float r0 = r0.g()
            java.lang.Object r1 = r12.f209f
            o0.M r1 = (o0.AbstractC0537M) r1
            r13.getClass()
            long r2 = a.AbstractC0220a.d(r8, r8)
            o0.AbstractC0536L.a(r13, r1)
            long r4 = r1.f5243h
            long r2 = L0.h.c(r2, r4)
            r1.c0(r2, r0, r7)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L2f0:
            o0.L r13 = (o0.AbstractC0536L) r13
            java.lang.Object r0 = r12.f210g
            Z.P r0 = (Z.P) r0
            A.h0 r0 = r0.f3239G
            java.lang.Object r1 = r12.f209f
            o0.M r1 = (o0.AbstractC0537M) r1
            o0.AbstractC0536L.h(r13, r1, r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L302:
            o0.L r13 = (o0.AbstractC0536L) r13
            java.lang.Object r0 = r12.f210g
            Z.n r0 = (Z.C0213n) r0
            kotlin.jvm.functions.Function1 r0 = r0.f3279q
            java.lang.Object r1 = r12.f209f
            o0.M r1 = (o0.AbstractC0537M) r1
            o0.AbstractC0536L.h(r13, r1, r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L314:
            G.I r13 = (G.I) r13
            java.lang.Object r13 = r12.f209f
            O0.B r13 = (O0.B) r13
            java.lang.Object r0 = r12.f210g
            O0.E r0 = (O0.E) r0
            r13.setPositionProvider(r0)
            r13.l()
            O0.i r13 = new O0.i
            r13.<init>()
            return r13
        L32a:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f209f
            N1.d r13 = (N1.d) r13
            android.os.Handler r13 = r13.f2054f
            java.lang.Object r0 = r12.f210g
            N1.c r0 = (N1.c) r0
            r13.removeCallbacks(r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L33c:
            java.lang.Object r0 = r12.f209f
            G.u r0 = (G.C0122u) r0
            r0.x(r13)
            java.lang.Object r0 = r12.f210g
            j.C r0 = (j.C) r0
            if (r0 == 0) goto L34c
            r0.a(r13)
        L34c:
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L34f:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r0 = r12.f209f
            G.z0 r0 = (G.z0) r0
            java.lang.Object r1 = r0.f1631b
            java.lang.Object r2 = r12.f210g
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            monitor-enter(r1)
            if (r2 == 0) goto L36e
            if (r13 == 0) goto L36f
            boolean r3 = r13 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L36c
            if (r3 != 0) goto L365
            goto L366
        L365:
            r13 = r7
        L366:
            if (r13 == 0) goto L36f
            Y.f.h(r2, r13)     // Catch: java.lang.Throwable -> L36c
            goto L36f
        L36c:
            r13 = move-exception
            goto L37f
        L36e:
            r2 = r7
        L36f:
            r0.f1633d = r2     // Catch: java.lang.Throwable -> L36c
            P1.G r13 = r0.f1647r     // Catch: java.lang.Throwable -> L36c
            G.t0 r0 = G.EnumC0121t0.f1565d     // Catch: java.lang.Throwable -> L36c
            r13.getClass()     // Catch: java.lang.Throwable -> L36c
            r13.g(r7, r0)     // Catch: java.lang.Throwable -> L36c
            monitor-exit(r1)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L37f:
            monitor-exit(r1)
            throw r13
        L381:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f209f
            G.S r13 = (G.S) r13
            java.lang.Object r0 = r13.f1415a
            java.lang.Object r1 = r12.f210g
            M1.f r1 = (M1.C0140f) r1
            monitor-enter(r0)
            java.util.ArrayList r13 = r13.f1416b     // Catch: java.lang.Throwable -> L397
            r13.remove(r1)     // Catch: java.lang.Throwable -> L397
            monitor-exit(r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L397:
            r13 = move-exception
            monitor-exit(r0)
            throw r13
        L39a:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r13 = r12.f209f
            G.g r13 = (G.C0095g) r13
            java.lang.Object r0 = r13.f1454e
            java.lang.Object r1 = r12.f210g
            G.f r1 = (G.C0093f) r1
            monitor-enter(r0)
            java.util.ArrayList r2 = r13.f1456g     // Catch: java.lang.Throwable -> L3ba
            r2.remove(r1)     // Catch: java.lang.Throwable -> L3ba
            java.util.ArrayList r1 = r13.f1456g     // Catch: java.lang.Throwable -> L3ba
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3ba
            if (r1 == 0) goto L3bc
            G.e r13 = r13.f1458i     // Catch: java.lang.Throwable -> L3ba
            r13.set(r8)     // Catch: java.lang.Throwable -> L3ba
            goto L3bc
        L3ba:
            r13 = move-exception
            goto L3c0
        L3bc:
            monitor-exit(r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L3c0:
            monitor-exit(r0)
            throw r13
        L3c2:
            F0.i r13 = (F0.i) r13
            java.lang.Object r0 = r12.f209f
            F0.i r0 = (F0.i) r0
            if (r0 != r13) goto L3cd
            java.lang.String r0 = " > "
            goto L3cf
        L3cd:
            java.lang.String r0 = "   "
        L3cf:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.Object r0 = r12.f210g
            y.s r0 = (y.s) r0
            r0.getClass()
            boolean r0 = r13 instanceof F0.C0076a
            r2 = 41
            java.lang.String r3 = ", newCursorPosition="
            if (r0 == 0) goto L405
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "CommitTextCommand(text.length="
            r0.<init>(r4)
            F0.a r13 = (F0.C0076a) r13
            z0.f r4 = r13.f1224a
            java.lang.String r4 = r4.f8132a
            int r4 = r4.length()
            r0.append(r4)
            r0.append(r3)
            int r13 = r13.f1225b
            java.lang.String r13 = A.AbstractC0016m.g(r0, r13, r2)
            goto L479
        L405:
            boolean r0 = r13 instanceof F0.w
            if (r0 == 0) goto L427
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "SetComposingTextCommand(text.length="
            r0.<init>(r4)
            F0.w r13 = (F0.w) r13
            z0.f r4 = r13.f1285a
            java.lang.String r4 = r4.f8132a
            int r4 = r4.length()
            r0.append(r4)
            r0.append(r3)
            int r13 = r13.f1286b
            java.lang.String r13 = A.AbstractC0016m.g(r0, r13, r2)
            goto L479
        L427:
            boolean r0 = r13 instanceof F0.v
            if (r0 == 0) goto L430
            java.lang.String r13 = r13.toString()
            goto L479
        L430:
            boolean r0 = r13 instanceof F0.C0082g
            if (r0 == 0) goto L439
            java.lang.String r13 = r13.toString()
            goto L479
        L439:
            boolean r0 = r13 instanceof F0.h
            if (r0 == 0) goto L442
            java.lang.String r13 = r13.toString()
            goto L479
        L442:
            boolean r0 = r13 instanceof F0.x
            if (r0 == 0) goto L44b
            java.lang.String r13 = r13.toString()
            goto L479
        L44b:
            boolean r0 = r13 instanceof F0.k
            if (r0 == 0) goto L457
            F0.k r13 = (F0.k) r13
            r13.getClass()
            java.lang.String r13 = "FinishComposingTextCommand()"
            goto L479
        L457:
            boolean r0 = r13 instanceof F0.C0081f
            if (r0 == 0) goto L463
            F0.f r13 = (F0.C0081f) r13
            r13.getClass()
            java.lang.String r13 = "DeleteAllCommand()"
            goto L479
        L463:
            java.lang.Class r13 = r13.getClass()
            D1.e r13 = D1.u.a(r13)
            java.lang.String r13 = r13.b()
            if (r13 != 0) goto L473
            java.lang.String r13 = "{anonymous EditCommand}"
        L473:
            java.lang.String r0 = "Unknown EditCommand: "
            java.lang.String r13 = r0.concat(r13)
        L479:
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            return r13
        L481:
            r.T r13 = (r.T) r13
            r.x r0 = new r.x
            java.lang.Object r1 = r12.f210g
            r.T r1 = (r.T) r1
            r0.<init>(r1, r13)
            java.lang.Object r13 = r12.f209f
            E.h r13 = (E.h) r13
            G.j0 r13 = r13.f968a
            r13.setValue(r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L498:
            o.j r13 = (o.C0518j) r13
            java.lang.Object r1 = r12.f209f
            A.b0 r1 = (A.b0) r1
            F0.y r2 = r1.j()
            long r2 = r2.f1290b
            boolean r2 = z0.C1002F.b(r2)
            G.j0 r3 = r1.f100j
            if (r2 != 0) goto L4ba
            java.lang.Object r6 = r3.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4ba
            r6 = r9
            goto L4bb
        L4ba:
            r6 = r8
        L4bb:
            w.j r7 = new w.j
            r7.<init>(r9)
            A.f0 r10 = new A.f0
            java.lang.Object r11 = r12.f210g
            o.o r11 = (o.C0523o) r11
            r10.<init>(r11, r1, r8)
            o.C0518j.b(r13, r7, r6, r10)
            r2 = r2 ^ r9
            w.j r6 = new w.j
            r6.<init>(r5)
            A.f0 r7 = new A.f0
            r7.<init>(r11, r1, r9)
            o.C0518j.b(r13, r6, r2, r7)
            java.lang.Object r2 = r3.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L500
            r0.j0 r2 = r1.f96f
            if (r2 == 0) goto L500
            r0.h r2 = (r0.C0822h) r2
            android.content.ClipboardManager r2 = r2.f6795a
            android.content.ClipDescription r2 = r2.getPrimaryClipDescription()
            if (r2 == 0) goto L4fb
            java.lang.String r3 = "text/*"
            boolean r2 = r2.hasMimeType(r3)
            goto L4fc
        L4fb:
            r2 = r8
        L4fc:
            if (r2 != r9) goto L500
            r2 = r9
            goto L501
        L500:
            r2 = r8
        L501:
            w.j r3 = new w.j
            r3.<init>(r4)
            A.f0 r6 = new A.f0
            r6.<init>(r11, r1, r5)
            o.C0518j.b(r13, r3, r2, r6)
            F0.y r2 = r1.j()
            long r2 = r2.f1290b
            int r2 = z0.C1002F.c(r2)
            F0.y r3 = r1.j()
            z0.f r3 = r3.f1289a
            java.lang.String r3 = r3.f8132a
            int r3 = r3.length()
            if (r2 == r3) goto L527
            r8 = r9
        L527:
            w.j r2 = new w.j
            r2.<init>(r0)
            A.f0 r0 = new A.f0
            r0.<init>(r11, r1, r4)
            o.C0518j.b(r13, r2, r8, r0)
            r1.m r13 = r1.C0871m.f7018a
            return r13
        L537:
            k0.s r13 = (k0.s) r13
            long r2 = r13.f4461c
            java.lang.Object r0 = r12.f210g
            r5 = r0
            A.s r5 = (A.C0021s) r5
            java.lang.Object r0 = r12.f209f
            A.Z r0 = (A.Z) r0
            java.lang.Object r1 = r0.f81e
            A.b0 r1 = (A.b0) r1
            boolean r4 = r1.h()
            if (r4 == 0) goto L571
            F0.y r4 = r1.j()
            z0.f r4 = r4.f1289a
            java.lang.String r4 = r4.f8132a
            int r4 = r4.length()
            if (r4 != 0) goto L55d
            goto L571
        L55d:
            w.Q r4 = r1.f94d
            if (r4 == 0) goto L571
            w.p0 r4 = r4.d()
            if (r4 != 0) goto L568
            goto L571
        L568:
            F0.y r1 = r1.j()
            r4 = 0
            r0.D(r1, r2, r4, r5)
            r8 = r9
        L571:
            if (r8 == 0) goto L576
            r13.a()
        L576:
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }
}
