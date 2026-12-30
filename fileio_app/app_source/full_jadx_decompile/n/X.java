package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class X extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public U1.a f4991h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.Object f4992i;

    /* renamed from: j  reason: collision with root package name */
    public p.C0663p f4993j;

    /* renamed from: k  reason: collision with root package name */
    public n.Y f4994k;

    /* renamed from: l  reason: collision with root package name */
    public int f4995l;

    /* renamed from: m  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4996m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ n.V f4997n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ n.Y f4998o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ p.C0659n f4999p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ p.C0663p f5000q;

    public X(n.V r1, n.Y r2, p.C0659n r3, p.C0663p r4, v1.d r5) {
            r0 = this;
            r0.f4997n = r1
            r0.f4998o = r2
            r0.f4999p = r3
            r0.f5000q = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            n.X r6 = new n.X
            p.n r3 = r7.f4999p
            p.p r4 = r7.f5000q
            n.V r1 = r7.f4997n
            n.Y r2 = r7.f4998o
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f4996m = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f4995l
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L3c
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r0 = r10.f4992i
            n.Y r0 = (n.Y) r0
            U1.a r1 = r10.f4991h
            java.lang.Object r2 = r10.f4996m
            n.W r2 = (n.W) r2
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> L1c
            goto Lc0
        L1c:
            r11 = move-exception
            goto Lda
        L1f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L27:
            n.Y r1 = r10.f4994k
            p.p r3 = r10.f4993j
            java.lang.Object r5 = r10.f4992i
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            U1.a r6 = r10.f4991h
            java.lang.Object r7 = r10.f4996m
            n.W r7 = (n.W) r7
            Y.d.o0(r11)
            r11 = r1
            r1 = r6
            goto Laa
        L3c:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f4996m
            M1.w r11 = (M1.InterfaceC0156w) r11
            n.W r1 = new n.W
            v1.i r11 = r11.n()
            M1.t r5 = M1.C0153t.f2034e
            v1.g r11 = r11.j(r5)
            D1.i.b(r11)
            M1.U r11 = (M1.U) r11
            n.V r5 = r10.f4997n
            r1.<init>(r5, r11)
        L59:
            n.Y r11 = r10.f4998o
            java.util.concurrent.atomic.AtomicReference r5 = r11.f5001a
            java.lang.Object r6 = r5.get()
            n.W r6 = (n.W) r6
            if (r6 == 0) goto L78
            n.V r7 = r1.f4989a
            n.V r8 = r6.f4989a
            int r7 = r7.compareTo(r8)
            if (r7 < 0) goto L70
            goto L78
        L70:
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Current mutation had a higher priority"
            r11.<init>(r0)
            throw r11
        L78:
            boolean r7 = r5.compareAndSet(r6, r1)
            if (r7 == 0) goto Lf1
            if (r6 == 0) goto L8d
            G.V r5 = new G.V
            java.lang.String r7 = "Mutation interrupted"
            r8 = 5
            r5.<init>(r7, r8)
            M1.U r6 = r6.f4990b
            r6.a(r5)
        L8d:
            r10.f4996m = r1
            U1.d r5 = r11.f5002b
            r10.f4991h = r5
            p.n r6 = r10.f4999p
            r10.f4992i = r6
            p.p r7 = r10.f5000q
            r10.f4993j = r7
            r10.f4994k = r11
            r10.f4995l = r3
            java.lang.Object r3 = r5.c(r4, r10)
            if (r3 != r0) goto La6
            return r0
        La6:
            r3 = r7
            r7 = r1
            r1 = r5
            r5 = r6
        Laa:
            r10.f4996m = r7     // Catch: java.lang.Throwable -> Ld5
            r10.f4991h = r1     // Catch: java.lang.Throwable -> Ld5
            r10.f4992i = r11     // Catch: java.lang.Throwable -> Ld5
            r10.f4993j = r4     // Catch: java.lang.Throwable -> Ld5
            r10.f4994k = r4     // Catch: java.lang.Throwable -> Ld5
            r10.f4995l = r2     // Catch: java.lang.Throwable -> Ld5
            java.lang.Object r2 = r5.invoke(r3, r10)     // Catch: java.lang.Throwable -> Ld5
            if (r2 != r0) goto Lbd
            return r0
        Lbd:
            r0 = r11
            r11 = r2
            r2 = r7
        Lc0:
            java.util.concurrent.atomic.AtomicReference r0 = r0.f5001a     // Catch: java.lang.Throwable -> Lea
        Lc2:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> Lea
            if (r3 == 0) goto Lc9
            goto Lcf
        Lc9:
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Lea
            if (r3 == r2) goto Lc2
        Lcf:
            U1.d r1 = (U1.d) r1
            r1.d(r4)
            return r11
        Ld5:
            r0 = move-exception
            r2 = r7
            r9 = r0
            r0 = r11
            r11 = r9
        Lda:
            java.util.concurrent.atomic.AtomicReference r0 = r0.f5001a     // Catch: java.lang.Throwable -> Lea
        Ldc:
            boolean r3 = r0.compareAndSet(r2, r4)     // Catch: java.lang.Throwable -> Lea
            if (r3 != 0) goto Le9
            java.lang.Object r3 = r0.get()     // Catch: java.lang.Throwable -> Lea
            if (r3 != r2) goto Le9
            goto Ldc
        Le9:
            throw r11     // Catch: java.lang.Throwable -> Lea
        Lea:
            r11 = move-exception
            U1.d r1 = (U1.d) r1
            r1.d(r4)
            throw r11
        Lf1:
            java.lang.Object r7 = r5.get()
            if (r7 == r6) goto L78
            goto L59
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.X r1 = (n.X) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
