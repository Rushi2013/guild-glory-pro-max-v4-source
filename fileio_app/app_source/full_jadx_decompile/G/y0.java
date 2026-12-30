package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y0 extends x1.i implements kotlin.jvm.functions.Function3 {

    /* renamed from: h  reason: collision with root package name */
    public java.util.List f1615h;

    /* renamed from: i  reason: collision with root package name */
    public java.util.List f1616i;

    /* renamed from: j  reason: collision with root package name */
    public java.util.List f1617j;

    /* renamed from: k  reason: collision with root package name */
    public j.C f1618k;

    /* renamed from: l  reason: collision with root package name */
    public j.C f1619l;

    /* renamed from: m  reason: collision with root package name */
    public j.C f1620m;

    /* renamed from: n  reason: collision with root package name */
    public java.util.Set f1621n;

    /* renamed from: o  reason: collision with root package name */
    public j.C f1622o;

    /* renamed from: p  reason: collision with root package name */
    public int f1623p;

    /* renamed from: q  reason: collision with root package name */
    public /* synthetic */ G.X f1624q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ G.z0 f1625r;

    public y0(G.z0 r1, v1.d r2) {
            r0 = this;
            r0.f1625r = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    public static final void f(G.z0 r23, java.util.List r24, java.util.List r25, java.util.List r26, j.C r27, j.C r28, j.C r29, j.C r30) {
            r0 = r23
            r1 = r27
            r2 = r28
            r3 = r30
            java.lang.Object r4 = r0.f1631b
            monitor-enter(r4)
            r24.clear()     // Catch: java.lang.Throwable -> L29
            r25.clear()     // Catch: java.lang.Throwable -> L29
            int r5 = r26.size()     // Catch: java.lang.Throwable -> L29
            r7 = 0
        L16:
            if (r7 >= r5) goto L2c
            r8 = r26
            java.lang.Object r9 = r8.get(r7)     // Catch: java.lang.Throwable -> L29
            G.u r9 = (G.C0122u) r9     // Catch: java.lang.Throwable -> L29
            r9.a()     // Catch: java.lang.Throwable -> L29
            r0.B(r9)     // Catch: java.lang.Throwable -> L29
            int r7 = r7 + 1
            goto L16
        L29:
            r0 = move-exception
            goto L140
        L2c:
            r8 = r26
            r26.clear()     // Catch: java.lang.Throwable -> L29
            java.lang.Object[] r5 = r1.f4237b     // Catch: java.lang.Throwable -> L29
            long[] r7 = r1.f4236a     // Catch: java.lang.Throwable -> L29
            int r8 = r7.length     // Catch: java.lang.Throwable -> L29
            int r8 = r8 + (-2)
            r13 = 7
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            if (r8 < 0) goto L8c
            r9 = 0
        L41:
            r11 = r7[r9]     // Catch: java.lang.Throwable -> L29
            r10 = r7
            long r6 = ~r11     // Catch: java.lang.Throwable -> L29
            long r6 = r6 << r13
            long r6 = r6 & r11
            long r6 = r6 & r14
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L81
            int r6 = r9 - r8
            int r6 = ~r6     // Catch: java.lang.Throwable -> L29
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r7 = 0
        L56:
            if (r7 >= r6) goto L7d
            r16 = 255(0xff, double:1.26E-321)
            long r18 = r11 & r16
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L72
            int r18 = r9 << 3
            int r18 = r18 + r7
            r18 = r5[r18]     // Catch: java.lang.Throwable -> L29
            r14 = r18
            G.u r14 = (G.C0122u) r14     // Catch: java.lang.Throwable -> L29
            r14.a()     // Catch: java.lang.Throwable -> L29
            r0.B(r14)     // Catch: java.lang.Throwable -> L29
        L72:
            r14 = 8
            long r11 = r11 >> r14
            int r7 = r7 + 1
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L56
        L7d:
            r14 = 8
            if (r6 != r14) goto L8c
        L81:
            if (r9 == r8) goto L8c
            int r9 = r9 + 1
            r7 = r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L41
        L8c:
            r27.b()     // Catch: java.lang.Throwable -> L29
            java.lang.Object[] r1 = r2.f4237b     // Catch: java.lang.Throwable -> L29
            long[] r5 = r2.f4236a     // Catch: java.lang.Throwable -> L29
            int r6 = r5.length     // Catch: java.lang.Throwable -> L29
            int r6 = r6 + (-2)
            if (r6 < 0) goto Ld7
            r7 = 0
        L99:
            r8 = r5[r7]     // Catch: java.lang.Throwable -> L29
            long r10 = ~r8     // Catch: java.lang.Throwable -> L29
            long r10 = r10 << r13
            long r10 = r10 & r8
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r14
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 == 0) goto Ld2
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L29
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r11 = 0
        Lb2:
            if (r11 >= r10) goto Lce
            r14 = 255(0xff, double:1.26E-321)
            long r21 = r8 & r14
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r21 > r14 ? 1 : (r21 == r14 ? 0 : -1))
            if (r12 >= 0) goto Lc8
            int r12 = r7 << 3
            int r12 = r12 + r11
            r12 = r1[r12]     // Catch: java.lang.Throwable -> L29
            G.u r12 = (G.C0122u) r12     // Catch: java.lang.Throwable -> L29
            r12.g()     // Catch: java.lang.Throwable -> L29
        Lc8:
            r12 = 8
            long r8 = r8 >> r12
            int r11 = r11 + 1
            goto Lb2
        Lce:
            r12 = 8
            if (r10 != r12) goto Ld7
        Ld2:
            if (r7 == r6) goto Ld7
            int r7 = r7 + 1
            goto L99
        Ld7:
            r28.b()     // Catch: java.lang.Throwable -> L29
            r29.b()     // Catch: java.lang.Throwable -> L29
            java.lang.Object[] r1 = r3.f4237b     // Catch: java.lang.Throwable -> L29
            long[] r2 = r3.f4236a     // Catch: java.lang.Throwable -> L29
            int r5 = r2.length     // Catch: java.lang.Throwable -> L29
            int r5 = r5 + (-2)
            if (r5 < 0) goto L13b
            r6 = 0
        Le7:
            r7 = r2[r6]     // Catch: java.lang.Throwable -> L29
            long r9 = ~r7     // Catch: java.lang.Throwable -> L29
            long r9 = r9 << r13
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L130
            int r9 = r6 - r5
            int r9 = ~r9     // Catch: java.lang.Throwable -> L29
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = 0
        L100:
            if (r10 >= r9) goto L127
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r7 & r14
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L11c
            int r16 = r6 << 3
            int r16 = r16 + r10
            r16 = r1[r16]     // Catch: java.lang.Throwable -> L29
            r11 = r16
            G.u r11 = (G.C0122u) r11     // Catch: java.lang.Throwable -> L29
            r11.a()     // Catch: java.lang.Throwable -> L29
            r0.B(r11)     // Catch: java.lang.Throwable -> L29
        L11c:
            r11 = 8
            long r7 = r7 >> r11
            int r10 = r10 + 1
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L100
        L127:
            r11 = 8
            r14 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
            if (r9 != r11) goto L13b
            goto L136
        L130:
            r11 = 8
            r14 = 255(0xff, double:1.26E-321)
            r18 = 128(0x80, double:6.3E-322)
        L136:
            if (r6 == r5) goto L13b
            int r6 = r6 + 1
            goto Le7
        L13b:
            r30.b()     // Catch: java.lang.Throwable -> L29
            monitor-exit(r4)
            return
        L140:
            monitor-exit(r4)
            throw r0
    }

    public static final void g(java.util.List r5, G.z0 r6) {
            r5.clear()
            java.lang.Object r0 = r6.f1631b
            monitor-enter(r0)
            java.util.ArrayList r1 = r6.f1639j     // Catch: java.lang.Throwable -> L1b
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L1b
            r3 = 0
        Ld:
            if (r3 >= r2) goto L1d
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L1b
            G.a0 r4 = (G.AbstractC0084a0) r4     // Catch: java.lang.Throwable -> L1b
            r5.add(r4)     // Catch: java.lang.Throwable -> L1b
            int r3 = r3 + 1
            goto Ld
        L1b:
            r5 = move-exception
            goto L24
        L1d:
            java.util.ArrayList r5 = r6.f1639j     // Catch: java.lang.Throwable -> L1b
            r5.clear()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return
        L24:
            monitor-exit(r0)
            throw r5
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r26) {
            r25 = this;
            r1 = r25
            r2 = 1
            w1.a r3 = w1.a.f7763d
            int r4 = r1.f1623p
            r5 = 2
            if (r4 == 0) goto L65
            if (r4 == r2) goto L42
            if (r4 != r5) goto L3a
            j.C r4 = r1.f1622o
            java.util.Set r6 = r1.f1621n
            java.util.Set r6 = (java.util.Set) r6
            j.C r7 = r1.f1620m
            j.C r8 = r1.f1619l
            j.C r9 = r1.f1618k
            java.util.List r10 = r1.f1617j
            java.util.List r11 = r1.f1616i
            java.util.List r12 = r1.f1615h
            G.X r13 = r1.f1624q
            Y.d.o0(r26)
            r2 = r12
            r12 = r6
            r6 = r5
            r22 = r10
            r10 = r3
            r3 = r8
            r8 = r22
            r23 = r13
            r13 = r4
            r4 = r23
            r24 = r11
            r11 = r7
            r7 = r24
            goto L153
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L42:
            j.C r4 = r1.f1622o
            java.util.Set r6 = r1.f1621n
            java.util.Set r6 = (java.util.Set) r6
            j.C r7 = r1.f1620m
            j.C r8 = r1.f1619l
            j.C r9 = r1.f1618k
            java.util.List r10 = r1.f1617j
            java.util.List r11 = r1.f1616i
            java.util.List r12 = r1.f1615h
            G.X r13 = r1.f1624q
            Y.d.o0(r26)
            r16 = r6
            r14 = r10
            r15 = r11
            r2 = r12
            r10 = r4
            r11 = r7
            r12 = r8
            r4 = r13
        L62:
            r13 = r9
            goto Lf8
        L65:
            Y.d.o0(r26)
            G.X r4 = r1.f1624q
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = j.G.f4244a
            j.C r9 = new j.C
            r9.<init>()
            j.C r10 = new j.C
            r10.<init>()
            j.C r11 = new j.C
            r11.<init>()
            I.f r12 = new I.f
            r12.<init>(r11)
            j.C r13 = new j.C
            r13.<init>()
        L94:
            G.z0 r14 = r1.f1625r
            java.lang.Object r14 = r14.f1631b
            monitor-enter(r14)
            monitor-exit(r14)
            G.z0 r14 = r1.f1625r
            r1.f1624q = r4
            r1.f1615h = r6
            r1.f1616i = r7
            r1.f1617j = r8
            r1.f1618k = r9
            r1.f1619l = r10
            r1.f1620m = r11
            r15 = r12
            java.util.Set r15 = (java.util.Set) r15
            r1.f1621n = r15
            r1.f1622o = r13
            r1.f1623p = r2
            boolean r15 = r14.v()
            if (r15 != 0) goto Lea
            M1.f r15 = new M1.f
            v1.d r0 = Y.h.w(r25)
            r15.<init>(r2, r0)
            r15.q()
            java.lang.Object r2 = r14.f1631b
            monitor-enter(r2)
            boolean r16 = r14.v()     // Catch: java.lang.Throwable -> Le7
            if (r16 == 0) goto Ld0
            r14 = r15
            goto Ld3
        Ld0:
            r14.f1644o = r15     // Catch: java.lang.Throwable -> Le7
            r14 = 0
        Ld3:
            monitor-exit(r2)
            if (r14 == 0) goto Ldb
            r1.m r2 = r1.C0871m.f7018a
            r14.r(r2)
        Ldb:
            java.lang.Object r2 = r15.p()
            w1.a r14 = w1.a.f7763d
            if (r2 != r14) goto Le4
            goto Lec
        Le4:
            r1.m r2 = r1.C0871m.f7018a
            goto Lec
        Le7:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lea:
            r1.m r2 = r1.C0871m.f7018a
        Lec:
            if (r2 != r3) goto Lef
            return r3
        Lef:
            r2 = r6
            r15 = r7
            r14 = r8
            r16 = r12
            r12 = r10
            r10 = r13
            goto L62
        Lf8:
            G.z0 r6 = r1.f1625r
            boolean r6 = G.z0.q(r6)
            if (r6 == 0) goto L1fa
            G.x0 r9 = new G.x0
            G.z0 r7 = r1.f1625r
            r6 = r9
            r8 = r11
            r0 = r9
            r9 = r10
            r5 = r10
            r10 = r2
            r17 = r3
            r3 = r11
            r11 = r15
            r18 = r12
            r12 = r13
            r19 = r0
            r0 = r13
            r13 = r14
            r20 = r5
            r5 = r14
            r14 = r18
            r21 = r3
            r3 = r15
            r15 = r16
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.f1624q = r4
            r1.f1615h = r2
            r1.f1616i = r3
            r1.f1617j = r5
            r1.f1618k = r0
            r8 = r18
            r1.f1619l = r8
            r7 = r21
            r1.f1620m = r7
            r6 = r16
            java.util.Set r6 = (java.util.Set) r6
            r1.f1621n = r6
            r13 = r20
            r1.f1622o = r13
            r6 = 2
            r1.f1623p = r6
            r9 = r19
            java.lang.Object r9 = r4.v(r9, r1)
            r10 = r17
            if (r9 != r10) goto L14c
            return r10
        L14c:
            r9 = r0
            r11 = r7
            r12 = r16
            r7 = r3
            r3 = r8
            r8 = r5
        L153:
            G.z0 r5 = r1.f1625r
            java.lang.Object r14 = r5.f1631b
            monitor-enter(r14)
            java.util.LinkedHashMap r0 = r5.f1640k     // Catch: java.lang.Throwable -> L1c2
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L1c2
            if (r0 != 0) goto L1ce
            java.util.LinkedHashMap r0 = r5.f1640k     // Catch: java.lang.Throwable -> L1c2
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L1c2
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L1c2
            java.lang.String r6 = "<this>"
            D1.i.e(r0, r6)     // Catch: java.lang.Throwable -> L1c2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c2
            r6.<init>()     // Catch: java.lang.Throwable -> L1c2
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L1c2
        L176:
            boolean r16 = r0.hasNext()     // Catch: java.lang.Throwable -> L1c2
            if (r16 == 0) goto L188
            java.lang.Object r16 = r0.next()     // Catch: java.lang.Throwable -> L1c2
            r15 = r16
            java.lang.Iterable r15 = (java.lang.Iterable) r15     // Catch: java.lang.Throwable -> L1c2
            s1.r.M(r15, r6)     // Catch: java.lang.Throwable -> L1c2
            goto L176
        L188:
            java.util.LinkedHashMap r0 = r5.f1640k     // Catch: java.lang.Throwable -> L1c2
            r0.clear()     // Catch: java.lang.Throwable -> L1c2
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c2
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L1c2
            r15.<init>(r0)     // Catch: java.lang.Throwable -> L1c2
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L1c2
            r1 = 0
        L19b:
            if (r1 >= r0) goto L1c4
            java.lang.Object r16 = r6.get(r1)     // Catch: java.lang.Throwable -> L1c2
            r18 = r0
            r0 = r16
            G.a0 r0 = (G.AbstractC0084a0) r0     // Catch: java.lang.Throwable -> L1c2
            r16 = r2
            java.util.LinkedHashMap r2 = r5.f1641l     // Catch: java.lang.Throwable -> L1c2
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L1c2
            r19 = r3
            r1.g r3 = new r1.g     // Catch: java.lang.Throwable -> L1c2
            r3.<init>(r0, r2)     // Catch: java.lang.Throwable -> L1c2
            r15.add(r3)     // Catch: java.lang.Throwable -> L1c2
            r0 = 1
            int r1 = r1 + r0
            r2 = r16
            r0 = r18
            r3 = r19
            goto L19b
        L1c2:
            r0 = move-exception
            goto L1f8
        L1c4:
            r16 = r2
            r19 = r3
            java.util.LinkedHashMap r1 = r5.f1641l     // Catch: java.lang.Throwable -> L1c2
            r1.clear()     // Catch: java.lang.Throwable -> L1c2
            goto L1d4
        L1ce:
            r16 = r2
            r19 = r3
            s1.t r15 = s1.t.f7169d     // Catch: java.lang.Throwable -> L1c2
        L1d4:
            monitor-exit(r14)
            int r1 = r15.size()
            r2 = 0
        L1da:
            if (r2 >= r1) goto L1ed
            java.lang.Object r3 = r15.get(r2)
            r1.g r3 = (r1.C0865g) r3
            java.lang.Object r5 = r3.f7011d
            G.a0 r5 = (G.AbstractC0084a0) r5
            java.lang.Object r3 = r3.f7012e
            G.Z r3 = (G.Z) r3
            r6 = 1
            int r2 = r2 + r6
            goto L1da
        L1ed:
            r1 = r25
            r3 = r10
            r6 = r16
            r10 = r19
            r2 = 1
            r5 = 2
            goto L94
        L1f8:
            monitor-exit(r14)
            throw r0
        L1fa:
            r7 = r11
            r8 = r12
            r0 = r13
            r5 = r14
            r6 = 1
            r13 = r10
            r10 = r3
            r3 = r15
            r1 = r25
            r9 = r0
            r12 = r16
            r7 = r3
            r3 = r10
            r10 = r8
            r8 = r5
            r5 = 2
            r22 = r6
            r6 = r2
            r2 = r22
            goto L94
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            M1.w r2 = (M1.InterfaceC0156w) r2
            G.X r3 = (G.X) r3
            v1.d r4 = (v1.d) r4
            G.y0 r2 = new G.y0
            G.z0 r0 = r1.f1625r
            r2.<init>(r0, r4)
            r2.f1624q = r3
            r1.m r3 = r1.C0871m.f7018a
            r2.d(r3)
            w1.a r2 = w1.a.f7763d
            return r2
    }
}
