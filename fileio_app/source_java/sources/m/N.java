package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public U1.a f4683h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.Object f4684i;

    /* renamed from: j  reason: collision with root package name */
    public m.O f4685j;

    /* renamed from: k  reason: collision with root package name */
    public int f4686k;

    /* renamed from: l  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4687l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ int f4688m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ m.O f4689n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ x1.i f4690o;

    public N(int r1, m.O r2, kotlin.jvm.functions.Function1 r3, v1.d r4) {
            r0 = this;
            r0.f4688m = r1
            r0.f4689n = r2
            x1.i r3 = (x1.i) r3
            r0.f4690o = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            m.N r0 = new m.N
            x1.i r1 = r4.f4690o
            int r2 = r4.f4688m
            m.O r3 = r4.f4689n
            r0.<init>(r2, r3, r1, r6)
            r0.f4687l = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f4686k
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r10.f4684i
            m.O r0 = (m.O) r0
            U1.a r1 = r10.f4683h
            java.lang.Object r2 = r10.f4687l
            m.M r2 = (m.M) r2
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> L1c
            goto Lb9
        L1c:
            r11 = move-exception
            goto Ld3
        L1f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L27:
            m.O r1 = r10.f4685j
            java.lang.Object r3 = r10.f4684i
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            U1.a r5 = r10.f4683h
            java.lang.Object r6 = r10.f4687l
            m.M r6 = (m.M) r6
            Y.d.o0(r11)
            r11 = r1
        L37:
            r1 = r5
            goto La5
        L39:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f4687l
            M1.w r11 = (M1.InterfaceC0156w) r11
            m.M r1 = new m.M
            v1.i r11 = r11.n()
            M1.t r5 = M1.C0153t.f2034e
            v1.g r11 = r11.j(r5)
            D1.i.b(r11)
            M1.U r11 = (M1.U) r11
            int r5 = r10.f4688m
            r1.<init>(r5, r11)
        L56:
            m.O r11 = r10.f4689n
            java.util.concurrent.atomic.AtomicReference r5 = r11.f4691a
            java.lang.Object r6 = r5.get()
            m.M r6 = (m.M) r6
            if (r6 == 0) goto L78
            int r7 = r1.f4681a
            int r8 = r6.f4681a
            if (r7 == 0) goto L76
            if (r8 == 0) goto L76
            int r7 = r7 - r8
            if (r7 < 0) goto L6e
            goto L78
        L6e:
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Current mutation had a higher priority"
            r11.<init>(r0)
            throw r11
        L76:
            r11 = 0
            throw r11
        L78:
            boolean r7 = r5.compareAndSet(r6, r1)
            if (r7 == 0) goto Lea
            if (r6 == 0) goto L8d
            G.V r5 = new G.V
            java.lang.String r7 = "Mutation interrupted"
            r8 = 4
            r5.<init>(r7, r8)
            M1.U r6 = r6.f4682b
            r6.a(r5)
        L8d:
            r10.f4687l = r1
            U1.d r5 = r11.f4692b
            r10.f4683h = r5
            x1.i r6 = r10.f4690o
            r10.f4684i = r6
            r10.f4685j = r11
            r10.f4686k = r3
            java.lang.Object r3 = r5.c(r4, r10)
            if (r3 != r0) goto La2
            return r0
        La2:
            r3 = r6
            r6 = r1
            goto L37
        La5:
            r10.f4687l = r6     // Catch: java.lang.Throwable -> Lce
            r10.f4683h = r1     // Catch: java.lang.Throwable -> Lce
            r10.f4684i = r11     // Catch: java.lang.Throwable -> Lce
            r10.f4685j = r4     // Catch: java.lang.Throwable -> Lce
            r10.f4686k = r2     // Catch: java.lang.Throwable -> Lce
            java.lang.Object r2 = r3.invoke(r10)     // Catch: java.lang.Throwable -> Lce
            if (r2 != r0) goto Lb6
            return r0
        Lb6:
            r0 = r11
            r11 = r2
            r2 = r6
        Lb9:
            java.util.concurrent.atomic.AtomicReference r0 = r0.f4691a     // Catch: java.lang.Throwable -> Le3
        Lbb:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> Le3
            if (r3 == 0) goto Lc2
            goto Lc8
        Lc2:
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Le3
            if (r3 == r2) goto Lbb
        Lc8:
            U1.d r1 = (U1.d) r1
            r1.d(r4)
            return r11
        Lce:
            r0 = move-exception
            r2 = r6
            r9 = r0
            r0 = r11
            r11 = r9
        Ld3:
            java.util.concurrent.atomic.AtomicReference r0 = r0.f4691a     // Catch: java.lang.Throwable -> Le3
        Ld5:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> Le3
            if (r3 != 0) goto Le2
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Le3
            if (r3 != r2) goto Le2
            goto Ld5
        Le2:
            throw r11     // Catch: java.lang.Throwable -> Le3
        Le3:
            r11 = move-exception
            U1.d r1 = (U1.d) r1
            r1.d(r4)
            throw r11
        Lea:
            java.lang.Object r7 = r5.get()
            if (r7 == r6) goto L78
            goto L56
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            m.N r1 = (m.N) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
