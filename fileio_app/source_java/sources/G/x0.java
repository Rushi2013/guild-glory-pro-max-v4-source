package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.z0 f1605e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ j.C f1606f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j.C f1607g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.util.List f1608h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.util.List f1609i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ j.C f1610j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ java.util.List f1611k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ j.C f1612l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ java.util.Set f1613m;

    public x0(G.z0 r1, j.C r2, j.C r3, java.util.List r4, java.util.List r5, j.C r6, java.util.List r7, j.C r8, java.util.Set r9) {
            r0 = this;
            r0.f1605e = r1
            r0.f1606f = r2
            r0.f1607g = r3
            r0.f1608h = r4
            r0.f1609i = r5
            r0.f1610j = r6
            r0.f1611k = r7
            r0.f1612l = r8
            r0.f1613m = r9
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r29) {
            r28 = this;
            r1 = r28
            r0 = r29
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            G.z0 r0 = r1.f1605e
            java.lang.Object r4 = r0.f1631b
            monitor-enter(r4)
            boolean r0 = r0.u()     // Catch: java.lang.Throwable -> L33c
            monitor-exit(r4)
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L50
            java.lang.String r0 = "Recomposer:animation"
            G.z0 r6 = r1.f1605e
            android.os.Trace.beginSection(r0)
            G.g r0 = r6.f1630a     // Catch: java.lang.Throwable -> L4b
            r0.h(r2)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r2 = Q.p.f2649b     // Catch: java.lang.Throwable -> L4b
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4b
            java.util.concurrent.atomic.AtomicReference r0 = Q.p.f2656i     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3d
            Q.c r0 = (Q.C0176c) r0     // Catch: java.lang.Throwable -> L3d
            j.C r0 = r0.f2611h     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L3b
            boolean r0 = r0.h()     // Catch: java.lang.Throwable -> L3d
            if (r0 != r5) goto L3b
            r0 = r5
            goto L3f
        L3b:
            r0 = r4
            goto L3f
        L3d:
            r0 = move-exception
            goto L49
        L3f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L45
            Q.p.a()     // Catch: java.lang.Throwable -> L4b
        L45:
            android.os.Trace.endSection()
            goto L50
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4b
            throw r0     // Catch: java.lang.Throwable -> L4b
        L4b:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L50:
            java.lang.String r0 = "Recomposer:recompose"
            G.z0 r6 = r1.f1605e
            j.C r12 = r1.f1606f
            j.C r13 = r1.f1607g
            java.util.List r2 = r1.f1608h
            java.util.List r8 = r1.f1609i
            j.C r3 = r1.f1610j
            java.util.List r14 = r1.f1611k
            j.C r15 = r1.f1612l
            java.util.Set r7 = r1.f1613m
            android.os.Trace.beginSection(r0)
            G.z0.q(r6)     // Catch: java.lang.Throwable -> Lde
            java.lang.Object r9 = r6.f1631b     // Catch: java.lang.Throwable -> Lde
            monitor-enter(r9)     // Catch: java.lang.Throwable -> Lde
            I.d r0 = r6.f1637h     // Catch: java.lang.Throwable -> L86
            int r10 = r0.f1755f     // Catch: java.lang.Throwable -> L86
            if (r10 <= 0) goto L89
            java.lang.Object[] r0 = r0.f1753d     // Catch: java.lang.Throwable -> L86
            r11 = r4
        L76:
            r16 = r0[r11]     // Catch: java.lang.Throwable -> L86
            r5 = r16
            G.u r5 = (G.C0122u) r5     // Catch: java.lang.Throwable -> L86
            r2.add(r5)     // Catch: java.lang.Throwable -> L86
            int r11 = r11 + 1
            if (r11 < r10) goto L84
            goto L89
        L84:
            r5 = 1
            goto L76
        L86:
            r0 = move-exception
            goto L336
        L89:
            I.d r0 = r6.f1637h     // Catch: java.lang.Throwable -> L86
            r0.g()     // Catch: java.lang.Throwable -> L86
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lde
            r12.b()     // Catch: java.lang.Throwable -> Lde
            r13.b()     // Catch: java.lang.Throwable -> Lde
        L95:
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lde
            r5 = 2
            if (r0 == 0) goto La2
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> Lde
            if (r0 != 0) goto La9
        La2:
            r5 = r6
            r24 = r12
            r25 = r13
            goto L22b
        La9:
            boolean r0 = r14.isEmpty()     // Catch: java.lang.Throwable -> Lde
            r7 = 6
            if (r0 != 0) goto Lf7
            int r0 = r14.size()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r9 = r4
        Lb5:
            if (r9 >= r0) goto Lc7
            java.lang.Object r10 = r14.get(r9)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            G.u r10 = (G.C0122u) r10     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r15.a(r10)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            int r9 = r9 + 1
            goto Lb5
        Lc3:
            r0 = move-exception
            goto Lf3
        Lc5:
            r0 = move-exception
            goto Le1
        Lc7:
            int r0 = r14.size()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r9 = r4
        Lcc:
            if (r9 >= r0) goto Lda
            java.lang.Object r10 = r14.get(r9)     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            G.u r10 = (G.C0122u) r10     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            r10.d()     // Catch: java.lang.Throwable -> Lc3 java.lang.Exception -> Lc5
            int r9 = r9 + 1
            goto Lcc
        Lda:
            r14.clear()     // Catch: java.lang.Throwable -> Lde
            goto Lf7
        Lde:
            r0 = move-exception
            goto L338
        Le1:
            G.z0.A(r6, r0, r4, r7)     // Catch: java.lang.Throwable -> Lc3
            r7 = r2
            r9 = r14
            r10 = r3
            r11 = r15
            G.y0.f(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lc3
            r14.clear()     // Catch: java.lang.Throwable -> Lde
        Lee:
            android.os.Trace.endSection()
            goto L32f
        Lf3:
            r14.clear()     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        Lf7:
            boolean r0 = r3.h()     // Catch: java.lang.Throwable -> Lde
            r16 = 255(0xff, double:1.26E-321)
            r11 = 7
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r4 = 8
            if (r0 == 0) goto L186
            r15.i(r3)     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L16a
            java.lang.Object[] r0 = r3.f4237b     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L16a
            long[] r7 = r3.f4236a     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L16a
            int r9 = r7.length     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L16a
            int r9 = r9 - r5
            r23 = r6
            if (r9 < 0) goto L160
            r10 = 0
        L115:
            r5 = r7[r10]     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L15a
            r24 = r12
            r25 = r13
            long r12 = ~r5
            long r12 = r12 << r11
            long r12 = r12 & r5
            long r12 = r12 & r18
            int r12 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            if (r12 == 0) goto L151
            int r12 = r10 - r9
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = 0
        L12c:
            if (r13 >= r12) goto L14f
            long r26 = r5 & r16
            r20 = 128(0x80, double:6.3E-322)
            int r26 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r26 >= 0) goto L14b
            int r26 = r10 << 3
            int r26 = r26 + r13
            r26 = r0[r26]     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L149
            G.u r26 = (G.C0122u) r26     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L149
            r26.f()     // Catch: java.lang.Throwable -> L147 java.lang.Exception -> L149
            goto L14b
        L142:
            r5 = r23
            r4 = 0
            r6 = 6
            goto L16e
        L147:
            r0 = move-exception
            goto L182
        L149:
            r0 = move-exception
            goto L142
        L14b:
            long r5 = r5 >> r4
            int r13 = r13 + 1
            goto L12c
        L14f:
            if (r12 != r4) goto L164
        L151:
            if (r10 == r9) goto L164
            int r10 = r10 + 1
            r12 = r24
            r13 = r25
            goto L115
        L15a:
            r0 = move-exception
        L15b:
            r24 = r12
            r25 = r13
            goto L142
        L160:
            r24 = r12
            r25 = r13
        L164:
            r3.b()     // Catch: java.lang.Throwable -> Lde
            r5 = r23
            goto L18b
        L16a:
            r0 = move-exception
            r23 = r6
            goto L15b
        L16e:
            G.z0.A(r5, r0, r4, r6)     // Catch: java.lang.Throwable -> L147
            r6 = r5
            r7 = r2
            r9 = r14
            r10 = r3
            r11 = r15
            r12 = r24
            r13 = r25
            G.y0.f(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L147
            r3.b()     // Catch: java.lang.Throwable -> Lde
            goto Lee
        L182:
            r3.b()     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        L186:
            r5 = r6
            r24 = r12
            r25 = r13
        L18b:
            boolean r0 = r15.h()     // Catch: java.lang.Throwable -> Lde
            if (r0 == 0) goto L20e
            java.lang.Object[] r0 = r15.f4237b     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1ea
            long[] r6 = r15.f4236a     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1ea
            int r7 = r6.length     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1ea
            r9 = 2
            int r7 = r7 - r9
            if (r7 < 0) goto L1ee
            r9 = 0
        L19b:
            r12 = r6[r9]     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1ea
            r23 = r5
            long r4 = ~r12
            long r4 = r4 << r11
            long r4 = r4 & r12
            long r4 = r4 & r18
            int r4 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r4 == 0) goto L1de
            int r4 = r9 - r7
            int r4 = ~r4
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r5 = 0
        L1b2:
            if (r5 >= r4) goto L1d7
            long r26 = r12 & r16
            r20 = 128(0x80, double:6.3E-322)
            int r22 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r22 >= 0) goto L1c7
            int r22 = r9 << 3
            int r22 = r22 + r5
            r22 = r0[r22]     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1d1
            G.u r22 = (G.C0122u) r22     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1d1
            r22.g()     // Catch: java.lang.Throwable -> L1cf java.lang.Exception -> L1d1
        L1c7:
            r10 = 8
            goto L1d3
        L1ca:
            r5 = r23
        L1cc:
            r4 = 0
            r6 = 6
            goto L1f6
        L1cf:
            r0 = move-exception
            goto L20a
        L1d1:
            r0 = move-exception
            goto L1ca
        L1d3:
            long r12 = r12 >> r10
            int r5 = r5 + 1
            goto L1b2
        L1d7:
            r10 = 8
            r20 = 128(0x80, double:6.3E-322)
            if (r4 != r10) goto L1f0
            goto L1e2
        L1de:
            r10 = 8
            r20 = 128(0x80, double:6.3E-322)
        L1e2:
            if (r9 == r7) goto L1f0
            int r9 = r9 + 1
            r4 = r10
            r5 = r23
            goto L19b
        L1ea:
            r0 = move-exception
            r23 = r5
            goto L1cc
        L1ee:
            r23 = r5
        L1f0:
            r15.b()     // Catch: java.lang.Throwable -> Lde
            r5 = r23
            goto L20e
        L1f6:
            G.z0.A(r5, r0, r4, r6)     // Catch: java.lang.Throwable -> L1cf
            r6 = r5
            r7 = r2
            r9 = r14
            r10 = r3
            r11 = r15
            r12 = r24
            r13 = r25
            G.y0.f(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L1cf
            r15.b()     // Catch: java.lang.Throwable -> Lde
            goto Lee
        L20a:
            r15.b()     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        L20e:
            java.lang.Object r2 = r5.f1631b     // Catch: java.lang.Throwable -> Lde
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lde
            r5.t()     // Catch: java.lang.Throwable -> L227
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lde
            Q.i r0 = Q.p.k()     // Catch: java.lang.Throwable -> Lde
            r0.m()     // Catch: java.lang.Throwable -> Lde
            r25.b()     // Catch: java.lang.Throwable -> Lde
            r24.b()     // Catch: java.lang.Throwable -> Lde
            r0 = 0
            r5.f1643n = r0     // Catch: java.lang.Throwable -> Lde
            goto Lee
        L227:
            r0 = move-exception
            r3 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lde
            throw r3     // Catch: java.lang.Throwable -> Lde
        L22b:
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L25c
            r6 = r4
        L230:
            if (r6 >= r0) goto L260
            java.lang.Object r9 = r2.get(r6)     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L25c
            G.u r9 = (G.C0122u) r9     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L25c
            r12 = r24
            G.u r10 = G.z0.p(r5, r9, r12)     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L249
            if (r10 == 0) goto L243
            r14.add(r10)     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L249
        L243:
            r13 = r25
            goto L250
        L246:
            r0 = move-exception
            goto L332
        L249:
            r0 = move-exception
        L24a:
            r13 = r25
        L24c:
            r4 = 1
            r6 = 2
            goto L31f
        L250:
            r13.a(r9)     // Catch: java.lang.Throwable -> L246 java.lang.Exception -> L25a
            int r6 = r6 + 1
            r24 = r12
            r25 = r13
            goto L230
        L25a:
            r0 = move-exception
            goto L24c
        L25c:
            r0 = move-exception
            r12 = r24
            goto L24a
        L260:
            r12 = r24
            r13 = r25
            r2.clear()     // Catch: java.lang.Throwable -> Lde
            boolean r0 = r12.h()     // Catch: java.lang.Throwable -> Lde
            if (r0 != 0) goto L275
            I.d r0 = r5.f1637h     // Catch: java.lang.Throwable -> Lde
            boolean r0 = r0.l()     // Catch: java.lang.Throwable -> Lde
            if (r0 == 0) goto L2d7
        L275:
            java.lang.Object r6 = r5.f1631b     // Catch: java.lang.Throwable -> Lde
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Lde
            java.util.List r0 = r5.w()     // Catch: java.lang.Throwable -> L299
            int r9 = r0.size()     // Catch: java.lang.Throwable -> L299
            r10 = r4
        L281:
            if (r10 >= r9) goto L29f
            java.lang.Object r11 = r0.get(r10)     // Catch: java.lang.Throwable -> L299
            G.u r11 = (G.C0122u) r11     // Catch: java.lang.Throwable -> L299
            boolean r16 = r13.c(r11)     // Catch: java.lang.Throwable -> L299
            if (r16 != 0) goto L29c
            boolean r16 = r11.t(r7)     // Catch: java.lang.Throwable -> L299
            if (r16 == 0) goto L29c
            r2.add(r11)     // Catch: java.lang.Throwable -> L299
            goto L29c
        L299:
            r0 = move-exception
            goto L31d
        L29c:
            int r10 = r10 + 1
            goto L281
        L29f:
            I.d r0 = r5.f1637h     // Catch: java.lang.Throwable -> L299
            int r9 = r0.f1755f     // Catch: java.lang.Throwable -> L299
            r10 = r4
            r11 = r10
        L2a5:
            if (r10 >= r9) goto L2cd
            java.lang.Object[] r4 = r0.f1753d     // Catch: java.lang.Throwable -> L299
            r4 = r4[r10]     // Catch: java.lang.Throwable -> L299
            G.u r4 = (G.C0122u) r4     // Catch: java.lang.Throwable -> L299
            boolean r16 = r13.c(r4)     // Catch: java.lang.Throwable -> L299
            if (r16 != 0) goto L2bf
            boolean r16 = r2.contains(r4)     // Catch: java.lang.Throwable -> L299
            if (r16 != 0) goto L2bf
            r2.add(r4)     // Catch: java.lang.Throwable -> L299
            int r11 = r11 + 1
            goto L2c9
        L2bf:
            if (r11 <= 0) goto L2c9
            java.lang.Object[] r4 = r0.f1753d     // Catch: java.lang.Throwable -> L299
            int r16 = r10 - r11
            r17 = r4[r10]     // Catch: java.lang.Throwable -> L299
            r4[r16] = r17     // Catch: java.lang.Throwable -> L299
        L2c9:
            int r10 = r10 + 1
            r4 = 0
            goto L2a5
        L2cd:
            java.lang.Object[] r4 = r0.f1753d     // Catch: java.lang.Throwable -> L299
            int r10 = r9 - r11
            s1.k.x0(r4, r10, r9)     // Catch: java.lang.Throwable -> L299
            r0.f1755f = r10     // Catch: java.lang.Throwable -> L299
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lde
        L2d7:
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lde
            if (r0 == 0) goto L30c
            G.y0.g(r8, r5)     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
        L2e0:
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            if (r0 != 0) goto L30c
            java.util.List r0 = r5.y(r8, r12)     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            r3.getClass()     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
        L2f1:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            if (r4 == 0) goto L304
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            int r6 = r3.d(r4)     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            java.lang.Object[] r9 = r3.f4237b     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            r9[r6] = r4     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            goto L2f1
        L304:
            G.y0.g(r8, r5)     // Catch: java.lang.Throwable -> Lde java.lang.Exception -> L308
            goto L2e0
        L308:
            r0 = move-exception
            r4 = 1
            r6 = 2
            goto L310
        L30c:
            r6 = r5
            r4 = 0
            goto L95
        L310:
            G.z0.A(r5, r0, r4, r6)     // Catch: java.lang.Throwable -> Lde
            r6 = r5
            r7 = r2
            r9 = r14
            r10 = r3
            r11 = r15
            G.y0.f(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Lde
            goto Lee
        L31d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        L31f:
            G.z0.A(r5, r0, r4, r6)     // Catch: java.lang.Throwable -> L246
            r6 = r5
            r7 = r2
            r9 = r14
            r10 = r3
            r11 = r15
            G.y0.f(r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L246
            r2.clear()     // Catch: java.lang.Throwable -> Lde
            goto Lee
        L32f:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L332:
            r2.clear()     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        L336:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Lde
            throw r0     // Catch: java.lang.Throwable -> Lde
        L338:
            android.os.Trace.endSection()
            throw r0
        L33c:
            r0 = move-exception
            r2 = r0
            monitor-exit(r4)
            throw r2
    }
}
