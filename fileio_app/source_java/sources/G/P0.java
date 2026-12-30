package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public j.C f1399h;

    /* renamed from: i  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f1400i;

    /* renamed from: j  reason: collision with root package name */
    public O1.f f1401j;

    /* renamed from: k  reason: collision with root package name */
    public Q.h f1402k;

    /* renamed from: l  reason: collision with root package name */
    public java.lang.Object f1403l;

    /* renamed from: m  reason: collision with root package name */
    public int f1404m;

    /* renamed from: n  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1405n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ D1.j f1406o;

    public P0(kotlin.jvm.functions.Function0 r1, v1.d r2) {
            r0 = this;
            D1.j r1 = (D1.j) r1
            r0.f1406o = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            G.P0 r0 = new G.P0
            D1.j r1 = r2.f1406o
            r0.<init>(r1, r4)
            r0.f1405n = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r24) {
            r23 = this;
            r1 = r23
            r0 = 1
            r2 = 3
            w1.a r3 = w1.a.f7763d
            int r4 = r1.f1404m
            r5 = 0
            r6 = 2
            if (r4 == 0) goto L5f
            if (r4 == r0) goto L4d
            if (r4 == r6) goto L38
            if (r4 != r2) goto L30
            java.lang.Object r4 = r1.f1403l
            Q.h r7 = r1.f1402k
            O1.f r8 = r1.f1401j
            kotlin.jvm.functions.Function1 r9 = r1.f1400i
            j.C r10 = r1.f1399h
            java.lang.Object r11 = r1.f1405n
            P1.f r11 = (P1.InterfaceC0171f) r11
            Y.d.o0(r24)     // Catch: java.lang.Throwable -> L2c
            r16 = r0
            r22 = r2
            r2 = r1
            r1 = r22
            goto L1a1
        L2c:
            r0 = move-exception
            r2 = r1
            goto L1e7
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L38:
            java.lang.Object r4 = r1.f1403l
            Q.h r7 = r1.f1402k
            O1.f r8 = r1.f1401j
            kotlin.jvm.functions.Function1 r9 = r1.f1400i
            j.C r10 = r1.f1399h
            java.lang.Object r11 = r1.f1405n
            P1.f r11 = (P1.InterfaceC0171f) r11
            Y.d.o0(r24)     // Catch: java.lang.Throwable -> L2c
            r12 = r24
            goto Ldc
        L4d:
            java.lang.Object r4 = r1.f1403l
            Q.h r7 = r1.f1402k
            O1.f r8 = r1.f1401j
            kotlin.jvm.functions.Function1 r9 = r1.f1400i
            j.C r10 = r1.f1399h
            java.lang.Object r11 = r1.f1405n
            P1.f r11 = (P1.InterfaceC0171f) r11
            Y.d.o0(r24)     // Catch: java.lang.Throwable -> L2c
            goto Lc7
        L5f:
            Y.d.o0(r24)
            java.lang.Object r4 = r1.f1405n
            r11 = r4
            P1.f r11 = (P1.InterfaceC0171f) r11
            j.C r10 = new j.C
            r10.<init>()
            A.h0 r9 = new A.h0
            r4 = 5
            r9.<init>(r4, r10)
            r4 = 2147483647(0x7fffffff, float:NaN)
            r7 = 6
            O1.b r8 = O1.i.a(r4, r5, r7)
            D.z r4 = new D.z
            r4.<init>(r2, r8)
            F0.n r7 = Q.p.f2648a
            Q.o r7 = Q.o.f2646g
            Q.p.f(r7)
            java.lang.Object r7 = Q.p.f2649b
            monitor-enter(r7)
            java.lang.Object r12 = Q.p.f2654g     // Catch: java.lang.Throwable -> L1eb
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L1eb
            java.util.ArrayList r12 = s1.l.Z(r12, r4)     // Catch: java.lang.Throwable -> L1eb
            Q.p.f2654g = r12     // Catch: java.lang.Throwable -> L1eb
            monitor-exit(r7)
            Q.h r7 = new Q.h
            r7.<init>(r4)
            Q.i r4 = Q.p.k()     // Catch: java.lang.Throwable -> L2c
            Q.i r4 = r4.t(r9)     // Catch: java.lang.Throwable -> L2c
            D1.j r12 = r1.f1406o     // Catch: java.lang.Throwable -> L2c
            Q.i r13 = r4.j()     // Catch: java.lang.Throwable -> L1e1
            java.lang.Object r12 = r12.invoke()     // Catch: java.lang.Throwable -> L1d8
            Q.i.p(r13)     // Catch: java.lang.Throwable -> L1e1
            r4.c()     // Catch: java.lang.Throwable -> L2c
            r1.f1405n = r11     // Catch: java.lang.Throwable -> L2c
            r1.f1399h = r10     // Catch: java.lang.Throwable -> L2c
            r1.f1400i = r9     // Catch: java.lang.Throwable -> L2c
            r1.f1401j = r8     // Catch: java.lang.Throwable -> L2c
            r1.f1402k = r7     // Catch: java.lang.Throwable -> L2c
            r1.f1403l = r12     // Catch: java.lang.Throwable -> L2c
            r1.f1404m = r0     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r4 = r11.a(r12, r1)     // Catch: java.lang.Throwable -> L2c
            if (r4 != r3) goto Lc6
            return r3
        Lc6:
            r4 = r12
        Lc7:
            r1.f1405n = r11     // Catch: java.lang.Throwable -> L2c
            r1.f1399h = r10     // Catch: java.lang.Throwable -> L2c
            r1.f1400i = r9     // Catch: java.lang.Throwable -> L2c
            r1.f1401j = r8     // Catch: java.lang.Throwable -> L2c
            r1.f1402k = r7     // Catch: java.lang.Throwable -> L2c
            r1.f1403l = r4     // Catch: java.lang.Throwable -> L2c
            r1.f1404m = r6     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r12 = r8.k(r1)     // Catch: java.lang.Throwable -> L2c
            if (r12 != r3) goto Ldc
            return r3
        Ldc:
            java.util.Set r12 = (java.util.Set) r12     // Catch: java.lang.Throwable -> L2c
            r13 = r5
        Ldf:
            if (r13 != 0) goto L14e
            java.lang.Object[] r13 = r10.f4237b     // Catch: java.lang.Throwable -> L145
            long[] r14 = r10.f4236a     // Catch: java.lang.Throwable -> L145
            int r15 = r14.length     // Catch: java.lang.Throwable -> L145
            int r15 = r15 - r6
            if (r15 < 0) goto L13f
            r24 = r7
        Leb:
            r6 = r14[r5]     // Catch: java.lang.Throwable -> L1c5
            long r0 = ~r6     // Catch: java.lang.Throwable -> L1c5
            r17 = 7
            long r0 = r0 << r17
            long r0 = r0 & r6
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r17
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 == 0) goto L133
            int r0 = r5 - r15
            int r0 = ~r0     // Catch: java.lang.Throwable -> L1c5
            int r0 = r0 >>> 31
            r1 = 8
            int r0 = 8 - r0
            r1 = 0
        L108:
            if (r1 >= r0) goto L12c
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r6 & r18
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L123
            int r18 = r5 << 3
            int r18 = r18 + r1
            r2 = r13[r18]     // Catch: java.lang.Throwable -> L1c5
            boolean r2 = r12.contains(r2)     // Catch: java.lang.Throwable -> L1c5
            if (r2 == 0) goto L123
            r16 = 1
            goto L152
        L123:
            r2 = 8
            long r6 = r6 >> r2
            r16 = 1
            int r1 = r1 + 1
            r2 = 3
            goto L108
        L12c:
            r2 = 8
            r16 = 1
            if (r0 != r2) goto L143
            goto L135
        L133:
            r16 = 1
        L135:
            if (r5 == r15) goto L143
            int r5 = r5 + 1
            r2 = 3
            r1 = r23
            r0 = r16
            goto Leb
        L13f:
            r16 = r0
            r24 = r7
        L143:
            r13 = 0
            goto L154
        L145:
            r0 = move-exception
            r24 = r7
        L148:
            r2 = r23
        L14a:
            r7 = r24
            goto L1e7
        L14e:
            r16 = r0
            r24 = r7
        L152:
            r13 = r16
        L154:
            java.lang.Object r0 = r8.i()     // Catch: java.lang.Throwable -> L1c5
            boolean r1 = r0 instanceof O1.h     // Catch: java.lang.Throwable -> L1c5
            if (r1 != 0) goto L15d
            goto L15e
        L15d:
            r0 = 0
        L15e:
            r12 = r0
            java.util.Set r12 = (java.util.Set) r12     // Catch: java.lang.Throwable -> L1c5
            if (r12 != 0) goto L1cd
            if (r13 == 0) goto L1c7
            r10.b()     // Catch: java.lang.Throwable -> L1c5
            Q.i r0 = Q.p.k()     // Catch: java.lang.Throwable -> L1c5
            Q.i r1 = r0.t(r9)     // Catch: java.lang.Throwable -> L1c5
            r2 = r23
            D1.j r0 = r2.f1406o     // Catch: java.lang.Throwable -> L1ae
            Q.i r5 = r1.j()     // Catch: java.lang.Throwable -> L1be
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L1b4
            Q.i.p(r5)     // Catch: java.lang.Throwable -> L1be
            r1.c()     // Catch: java.lang.Throwable -> L1ae
            boolean r1 = D1.i.a(r0, r4)     // Catch: java.lang.Throwable -> L1ae
            if (r1 != 0) goto L1b0
            r2.f1405n = r11     // Catch: java.lang.Throwable -> L1ae
            r2.f1399h = r10     // Catch: java.lang.Throwable -> L1ae
            r2.f1400i = r9     // Catch: java.lang.Throwable -> L1ae
            r2.f1401j = r8     // Catch: java.lang.Throwable -> L1ae
            r7 = r24
            r2.f1402k = r7     // Catch: java.lang.Throwable -> L1ac
            r2.f1403l = r0     // Catch: java.lang.Throwable -> L1ac
            r1 = 3
            r2.f1404m = r1     // Catch: java.lang.Throwable -> L1ac
            java.lang.Object r4 = r11.a(r0, r2)     // Catch: java.lang.Throwable -> L1ac
            if (r4 != r3) goto L1a0
            return r3
        L1a0:
            r4 = r0
        L1a1:
            r0 = r16
            r5 = 0
            r6 = 2
            r22 = r2
            r2 = r1
            r1 = r22
            goto Lc7
        L1ac:
            r0 = move-exception
            goto L1e7
        L1ae:
            r0 = move-exception
            goto L14a
        L1b0:
            r7 = r24
            r1 = 3
            goto L1a1
        L1b4:
            r0 = move-exception
            r7 = r24
            r3 = r0
            Q.i.p(r5)     // Catch: java.lang.Throwable -> L1bc
            throw r3     // Catch: java.lang.Throwable -> L1bc
        L1bc:
            r0 = move-exception
            goto L1c1
        L1be:
            r0 = move-exception
            r7 = r24
        L1c1:
            r1.c()     // Catch: java.lang.Throwable -> L1ac
            throw r0     // Catch: java.lang.Throwable -> L1ac
        L1c5:
            r0 = move-exception
            goto L148
        L1c7:
            r1 = 3
            r2 = r23
            r7 = r24
            goto L1a1
        L1cd:
            r1 = r23
            r7 = r24
            r0 = r16
            r2 = 3
            r5 = 0
            r6 = 2
            goto Ldf
        L1d8:
            r0 = move-exception
            r2 = r1
            r1 = r0
            Q.i.p(r13)     // Catch: java.lang.Throwable -> L1df
            throw r1     // Catch: java.lang.Throwable -> L1df
        L1df:
            r0 = move-exception
            goto L1e3
        L1e1:
            r0 = move-exception
            r2 = r1
        L1e3:
            r4.c()     // Catch: java.lang.Throwable -> L1ac
            throw r0     // Catch: java.lang.Throwable -> L1ac
        L1e7:
            r7.a()
            throw r0
        L1eb:
            r0 = move-exception
            r2 = r1
            monitor-exit(r7)
            throw r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            P1.f r1 = (P1.InterfaceC0171f) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.P0 r1 = (G.P0) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
