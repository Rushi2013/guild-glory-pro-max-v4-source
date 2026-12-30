package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f152e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f153f;

    public /* synthetic */ h0(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f152e = r1
            r0.f153f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    public h0(D.W r2) {
            r1 = this;
            r0 = 17
            r1.f152e = r0
            y.s r0 = m.n0.f4862a
            r1.f153f = r2
            r2 = 1
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            r0 = 4
            r1 = 0
            r2 = 0
            r3 = 1
            int r4 = r7.f152e
            switch(r4) {
                case 0: goto L434;
                case 1: goto L418;
                case 2: goto L40a;
                case 3: goto L3c4;
                case 4: goto L3ba;
                case 5: goto L3a6;
                case 6: goto L388;
                case 7: goto L377;
                case 8: goto L35f;
                case 9: goto L32f;
                case 10: goto L323;
                case 11: goto L2fc;
                case 12: goto L23f;
                case 13: goto L1eb;
                case 14: goto L1d8;
                case 15: goto L1c6;
                case 16: goto L1a7;
                case 17: goto L18b;
                case 18: goto L177;
                case 19: goto L130;
                case 20: goto L11b;
                case 21: goto L10d;
                case 22: goto L101;
                case 23: goto Lf4;
                case 24: goto Lde;
                case 25: goto L53;
                case 26: goto L47;
                case 27: goto L3b;
                case 28: goto L29;
                default: goto L9;
            }
        L9:
            b0.d r8 = (b0.InterfaceC0275d) r8
            F0.n r0 = r8.S()
            Z.p r0 = r0.h()
            java.lang.Object r1 = r7.f153f
            r0.v0 r1 = (r0.C0850v0) r1
            D.z r1 = r1.f6906g
            if (r1 == 0) goto L26
            F0.n r8 = r8.S()
            java.lang.Object r8 = r8.f1268a
            c0.b r8 = (c0.C0289b) r8
            r1.invoke(r0, r8)
        L26:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L29:
            java.util.concurrent.atomic.AtomicBoolean r8 = r0.AbstractC0848u0.f6898b
            boolean r8 = r8.compareAndSet(r1, r3)
            r1.m r0 = r1.C0871m.f7018a
            if (r8 == 0) goto L3a
            java.lang.Object r8 = r7.f153f
            O1.b r8 = (O1.b) r8
            r8.m(r0)
        L3a:
            return r0
        L3b:
            G.I r8 = (G.I) r8
            O0.a r8 = new O0.a
            java.lang.Object r1 = r7.f153f
            r0.p0 r1 = (r0.C0839p0) r1
            r8.<init>(r0, r1)
            return r8
        L47:
            S.o r8 = (S.o) r8
            java.lang.Object r0 = r7.f153f
            I.d r0 = (I.d) r0
            r0.b(r8)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L53:
            q0.a r8 = (q0.InterfaceC0749a) r8
            boolean r0 = r8.l()
            if (r0 != 0) goto L5d
            goto Ldb
        L5d:
            q0.E r0 = r8.i()
            boolean r0 = r0.f6123b
            if (r0 == 0) goto L68
            r8.h()
        L68:
            q0.E r0 = r8.i()
            java.util.HashMap r0 = r0.f6128g
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L76:
            boolean r1 = r0.hasNext()
            java.lang.Object r2 = r7.f153f
            q0.E r2 = (q0.C0744E) r2
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            o0.l r3 = (o0.C0560l) r3
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            q0.t r4 = r8.O()
            q0.C0744E.a(r2, r3, r1, r4)
            goto L76
        L9e:
            q0.t r8 = r8.O()
            q0.Z r8 = r8.f6266q
            D1.i.b(r8)
        La7:
            o0.M r0 = r2.f6122a
            q0.t r0 = r0.O()
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto Ldb
            java.util.Map r0 = r2.b(r8)
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lc1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r0.next()
            o0.l r1 = (o0.C0560l) r1
            int r3 = r2.c(r8, r1)
            q0.C0744E.a(r2, r1, r3, r8)
            goto Lc1
        Ld5:
            q0.Z r8 = r8.f6266q
            D1.i.b(r8)
            goto La7
        Ldb:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        Lde:
            Y.c r8 = (Y.c) r8
            long r0 = r8.f3093a
            java.lang.Object r8 = r7.f153f
            p.u0 r8 = (p.C0673u0) r8
            p.U r2 = r8.f5875h
            int r3 = r8.f5874g
            long r0 = p.C0673u0.a(r8, r2, r0, r3)
            Y.c r8 = new Y.c
            r8.<init>(r0)
            return r8
        Lf4:
            o0.p r8 = (o0.InterfaceC0564p) r8
            java.lang.Object r0 = r7.f153f
            p.l0 r0 = (p.C0656l0) r0
            p.k r0 = r0.f5810H
            r0.f5790v = r8
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L101:
            k0.s r8 = (k0.s) r8
            java.lang.Object r8 = r7.f153f
            w.V r8 = (w.V) r8
            r8.invoke()
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L10d:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r0 = r7.f153f
            java.util.List r0 = (java.util.List) r0
            r0.get(r8)
            return r2
        L11b:
            Y.c r8 = (Y.c) r8
            long r0 = r8.f3093a
            o.m r8 = new o.m
            r8.<init>(r0)
            java.lang.Object r0 = r7.f153f
            o.o r0 = (o.C0523o) r0
            G.j0 r0 = r0.f5210a
            r0.setValue(r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L130:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Object r0 = r7.f153f
            n.o0 r0 = (n.o0) r0
            G.g0 r2 = r0.f5075a
            int r2 = r2.g()
            float r2 = (float) r2
            float r2 = r2 + r8
            float r4 = r0.f5079e
            float r2 = r2 + r4
            G.g0 r4 = r0.f5078d
            int r4 = r4.g()
            float r4 = (float) r4
            r5 = 0
            float r4 = a.AbstractC0220a.t(r2, r5, r4)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L156
            r1 = r3
        L156:
            G.g0 r2 = r0.f5075a
            int r3 = r2.g()
            float r3 = (float) r3
            float r4 = r4 - r3
            int r3 = java.lang.Math.round(r4)
            int r5 = r2.g()
            int r5 = r5 + r3
            r2.h(r5)
            float r2 = (float) r3
            float r2 = r4 - r2
            r0.f5079e = r2
            if (r1 != 0) goto L172
            r8 = r4
        L172:
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L177:
            Y.c r8 = (Y.c) r8
            long r0 = r8.f3093a
            java.lang.Object r8 = r7.f153f
            n.s r8 = (n.C0498s) r8
            boolean r0 = r8.f5115w
            if (r0 == 0) goto L188
            kotlin.jvm.functions.Function0 r8 = r8.f5116x
            r8.invoke()
        L188:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L18b:
            m.h r8 = (m.C0458h) r8
            G.j0 r0 = r8.f4821e
            java.lang.Object r0 = r0.getValue()
            y.s r1 = m.n0.f4862a
            m.X r1 = m.X.f4732m
            m.o r8 = r8.f4822f
            java.lang.Object r8 = r1.invoke(r8)
            java.lang.Object r1 = r7.f153f
            D.W r1 = (D.W) r1
            r1.invoke(r0, r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L1a7:
            java.lang.Object r0 = r7.f153f
            l.m r0 = (l.C0439m) r0
            j.z r0 = r0.f4587d
            java.lang.Object r8 = r0.e(r8)
            G.S0 r8 = (G.S0) r8
            if (r8 == 0) goto L1be
            java.lang.Object r8 = r8.getValue()
            L0.j r8 = (L0.j) r8
            long r0 = r8.f1916a
            goto L1c0
        L1be:
            r0 = 0
        L1c0:
            L0.j r8 = new L0.j
            r8.<init>(r0)
            return r8
        L1c6:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.Object r0 = r7.f153f
            k0.A r0 = (k0.C0390A) r0
            M1.f r1 = r0.f4405f
            if (r1 == 0) goto L1d3
            r1.C(r8)
        L1d3:
            r0.f4405f = r2
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L1d8:
            f0.u r8 = (f0.AbstractC0342u) r8
            java.lang.Object r0 = r7.f153f
            f0.b r0 = (f0.C0323b) r0
            r0.g(r8)
            D1.j r0 = r0.f4041i
            if (r0 == 0) goto L1e8
            r0.invoke(r8)
        L1e8:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L1eb:
            b0.d r8 = (b0.InterfaceC0275d) r8
            java.lang.Object r0 = r7.f153f
            c0.b r0 = (c0.C0289b) r0
            Z.i r1 = r0.f3795l
            boolean r2 = r0.f3797n
            if (r2 == 0) goto L237
            boolean r2 = r0.f3805v
            if (r2 == 0) goto L237
            if (r1 == 0) goto L237
            D1.j r0 = r0.f3787d
            F0.n r2 = r8.S()
            long r4 = r2.p()
            Z.p r6 = r2.h()
            r6.h()
            java.lang.Object r6 = r2.f1269b     // Catch: java.lang.Throwable -> L22b
            A.Z r6 = (A.Z) r6     // Catch: java.lang.Throwable -> L22b
            java.lang.Object r6 = r6.f81e     // Catch: java.lang.Throwable -> L22b
            F0.n r6 = (F0.n) r6     // Catch: java.lang.Throwable -> L22b
            Z.p r6 = r6.h()     // Catch: java.lang.Throwable -> L22b
            r6.k(r1, r3)     // Catch: java.lang.Throwable -> L22b
            r0.invoke(r8)     // Catch: java.lang.Throwable -> L22b
            Z.p r8 = r2.h()
            r8.b()
            r2.A(r4)
            goto L23c
        L22b:
            r8 = move-exception
            Z.p r0 = r2.h()
            r0.b()
            r2.A(r4)
            throw r8
        L237:
            D1.j r0 = r0.f3787d
            r0.invoke(r8)
        L23c:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L23f:
            Z.L r8 = (Z.L) r8
            java.lang.Object r0 = r7.f153f
            Z.P r0 = (Z.P) r0
            float r1 = r0.f3240q
            r8.e(r1)
            float r1 = r0.f3241r
            r8.f(r1)
            float r1 = r0.f3242s
            r8.a(r1)
            float r1 = r0.f3243t
            float r3 = r8.f3211h
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L25d
            goto L265
        L25d:
            int r3 = r8.f3207d
            r3 = r3 | 8
            r8.f3207d = r3
            r8.f3211h = r1
        L265:
            float r1 = r0.f3244u
            float r3 = r8.f3212i
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L26e
            goto L276
        L26e:
            int r3 = r8.f3207d
            r3 = r3 | 16
            r8.f3207d = r3
            r8.f3212i = r1
        L276:
            float r1 = r0.f3245v
            r8.h(r1)
            float r1 = r0.f3246w
            float r3 = r8.f3216m
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L284
            goto L28c
        L284:
            int r3 = r8.f3207d
            r3 = r3 | 256(0x100, float:3.59E-43)
            r8.f3207d = r3
            r8.f3216m = r1
        L28c:
            float r1 = r0.f3247x
            float r3 = r8.f3217n
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L295
            goto L29d
        L295:
            int r3 = r8.f3207d
            r3 = r3 | 512(0x200, float:7.17E-43)
            r8.f3207d = r3
            r8.f3217n = r1
        L29d:
            float r1 = r0.f3248y
            float r3 = r8.f3218o
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L2a6
            goto L2ae
        L2a6:
            int r3 = r8.f3207d
            r3 = r3 | 1024(0x400, float:1.435E-42)
            r8.f3207d = r3
            r8.f3218o = r1
        L2ae:
            float r1 = r0.f3249z
            float r3 = r8.f3219p
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L2b7
            goto L2bf
        L2b7:
            int r3 = r8.f3207d
            r3 = r3 | 2048(0x800, float:2.87E-42)
            r8.f3207d = r3
            r8.f3219p = r1
        L2bf:
            long r3 = r0.f3234A
            r8.m(r3)
            Z.O r1 = r0.B
            r8.i(r1)
            boolean r1 = r0.f3235C
            r8.d(r1)
            boolean r1 = D1.i.a(r2, r2)
            if (r1 != 0) goto L2db
            int r1 = r8.f3207d
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 | r2
            r8.f3207d = r1
        L2db:
            long r1 = r0.f3236D
            r8.c(r1)
            long r1 = r0.f3237E
            r8.l(r1)
            int r0 = r0.f3238F
            int r1 = r8.f3223t
            boolean r1 = Z.J.n(r1, r0)
            if (r1 != 0) goto L2f9
            int r1 = r8.f3207d
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 | r2
            r8.f3207d = r1
            r8.f3223t = r0
        L2f9:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L2fc:
            Z.L r8 = (Z.L) r8
            java.lang.Object r0 = r7.f153f
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r0 = (androidx.compose.ui.draw.ShadowGraphicsLayerElement) r0
            float r1 = r0.f3532a
            float r2 = r8.b()
            float r2 = r2 * r1
            r8.h(r2)
            Z.O r1 = r0.f3533b
            r8.i(r1)
            boolean r1 = r0.f3534c
            r8.d(r1)
            long r1 = r0.f3535d
            r8.c(r1)
            long r0 = r0.f3536e
            r8.l(r0)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L323:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.Object r8 = r7.f153f
            U1.h r8 = (U1.h) r8
            r8.b()
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L32f:
            java.lang.Object r0 = r7.f153f
            Q.v r0 = (Q.v) r0
            r0.getClass()
            I.d r1 = r0.f2681f
            monitor-enter(r1)
            Q.u r0 = r0.f2683h     // Catch: java.lang.Throwable -> L35c
            D1.i.b(r0)     // Catch: java.lang.Throwable -> L35c
            java.lang.Object r2 = r0.f2665b     // Catch: java.lang.Throwable -> L35c
            D1.i.b(r2)     // Catch: java.lang.Throwable -> L35c
            int r3 = r0.f2667d     // Catch: java.lang.Throwable -> L35c
            j.w r4 = r0.f2666c     // Catch: java.lang.Throwable -> L35c
            if (r4 != 0) goto L355
            j.w r4 = new j.w     // Catch: java.lang.Throwable -> L35c
            r4.<init>()     // Catch: java.lang.Throwable -> L35c
            r0.f2666c = r4     // Catch: java.lang.Throwable -> L35c
            j.z r5 = r0.f2669f     // Catch: java.lang.Throwable -> L35c
            r5.i(r2, r4)     // Catch: java.lang.Throwable -> L35c
        L355:
            r0.c(r8, r3, r2, r4)     // Catch: java.lang.Throwable -> L35c
            monitor-exit(r1)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L35c:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        L35f:
            Q.n r8 = (Q.n) r8
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = Q.p.f2651d     // Catch: java.lang.Throwable -> L374
            int r3 = r3 + r1
            Q.p.f2651d = r3     // Catch: java.lang.Throwable -> L374
            monitor-exit(r0)
            java.lang.Object r0 = r7.f153f
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            Q.g r2 = new Q.g
            r2.<init>(r1, r8, r0)
            return r2
        L374:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        L377:
            java.lang.Object r0 = r7.f153f
            P.i r0 = (P.i) r0
            P.k r0 = r0.f2457c
            if (r0 == 0) goto L383
            boolean r3 = r0.b(r8)
        L383:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        L388:
            I1.d r8 = (I1.d) r8
            java.lang.String r0 = "it"
            D1.i.e(r8, r0)
            java.lang.String r0 = "<this>"
            java.lang.Object r1 = r7.f153f
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            D1.i.e(r1, r0)
            int r0 = r8.f1771e
            int r0 = r0 + r3
            int r8 = r8.f1770d
            java.lang.CharSequence r8 = r1.subSequence(r8, r0)
            java.lang.String r8 = r8.toString()
            return r8
        L3a6:
            boolean r1 = r8 instanceof Q.y
            if (r1 == 0) goto L3b0
            r1 = r8
            Q.y r1 = (Q.y) r1
            r1.f(r0)
        L3b0:
            java.lang.Object r0 = r7.f153f
            j.C r0 = (j.C) r0
            r0.a(r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L3ba:
            java.lang.Object r0 = r7.f153f
            G.u r0 = (G.C0122u) r0
            r0.w(r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L3c4:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            java.lang.String r0 = "Recomposer effect job completed"
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            r1.<init>(r0)
            r1.initCause(r8)
            java.lang.Object r0 = r7.f153f
            G.z0 r0 = (G.z0) r0
            java.lang.Object r3 = r0.f1631b
            monitor-enter(r3)
            M1.U r4 = r0.f1632c     // Catch: java.lang.Throwable -> L3f6
            if (r4 == 0) goto L3f8
            P1.G r5 = r0.f1647r     // Catch: java.lang.Throwable -> L3f6
            G.t0 r6 = G.EnumC0121t0.f1566e     // Catch: java.lang.Throwable -> L3f6
            r5.getClass()     // Catch: java.lang.Throwable -> L3f6
            r5.g(r2, r6)     // Catch: java.lang.Throwable -> L3f6
            P1.G r5 = G.z0.f1628v     // Catch: java.lang.Throwable -> L3f6
            r4.a(r1)     // Catch: java.lang.Throwable -> L3f6
            r0.f1644o = r2     // Catch: java.lang.Throwable -> L3f6
            A.y r1 = new A.y     // Catch: java.lang.Throwable -> L3f6
            r2 = 6
            r1.<init>(r0, r2, r8)     // Catch: java.lang.Throwable -> L3f6
            r4.p(r1)     // Catch: java.lang.Throwable -> L3f6
            goto L404
        L3f6:
            r8 = move-exception
            goto L408
        L3f8:
            r0.f1633d = r1     // Catch: java.lang.Throwable -> L3f6
            P1.G r8 = r0.f1647r     // Catch: java.lang.Throwable -> L3f6
            G.t0 r0 = G.EnumC0121t0.f1565d     // Catch: java.lang.Throwable -> L3f6
            r8.getClass()     // Catch: java.lang.Throwable -> L3f6
            r8.g(r2, r0)     // Catch: java.lang.Throwable -> L3f6
        L404:
            monitor-exit(r3)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L408:
            monitor-exit(r3)
            throw r8
        L40a:
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            android.view.Choreographer r8 = G.D.f1308e
            java.lang.Object r0 = r7.f153f
            G.C r0 = (G.C) r0
            r8.removeFrameCallback(r0)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L418:
            E0.s r8 = (E0.s) r8
            E0.l r2 = r8.f1005b
            E0.s r6 = new E0.s
            int r4 = r8.f1007d
            java.lang.Object r5 = r8.f1008e
            r1 = 0
            int r3 = r8.f1006c
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r8 = r7.f153f
            E0.f r8 = (E0.f) r8
            E0.t r8 = r8.a(r6)
            java.lang.Object r8 = r8.f1009d
            return r8
        L434:
            L0.b r8 = (L0.b) r8
            java.lang.Object r8 = r7.f153f
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            java.lang.Object r8 = r8.invoke()
            Y.c r8 = (Y.c) r8
            long r0 = r8.f3093a
            Y.c r8 = new Y.c
            r8.<init>(r0)
            return r8
    }
}
