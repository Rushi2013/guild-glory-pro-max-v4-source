package p;
/* renamed from: p.D  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0621D extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5574h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5575i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5576j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f5577k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ A.J f5578l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ A.C0027y f5579m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ p.C0622E f5580n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ p.C0622E f5581o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ D.C0050c f5582p;

    public C0621D(p.C0656l0 r1, k0.C0392C r2, A.J r3, A.C0027y r4, p.C0622E r5, p.C0622E r6, D.C0050c r7, v1.d r8) {
            r0 = this;
            r0.f5576j = r1
            r0.f5577k = r2
            r0.f5578l = r3
            r0.f5579m = r4
            r0.f5580n = r5
            r0.f5581o = r6
            r0.f5582p = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r11, v1.d r12) {
            r10 = this;
            p.D r9 = new p.D
            p.E r6 = r10.f5581o
            D.c r7 = r10.f5582p
            A.J r3 = r10.f5578l
            A.y r4 = r10.f5579m
            p.E r5 = r10.f5580n
            p.l0 r1 = r10.f5576j
            k0.C r2 = r10.f5577k
            r0 = r9
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f5575i = r11
            return r9
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r17) {
            r16 = this;
            r1 = r16
            w1.a r0 = w1.a.f7763d
            int r2 = r1.f5574h
            r1.m r3 = r1.C0871m.f7018a
            p.l0 r4 = r1.f5576j
            r5 = 1
            if (r2 == 0) goto L22
            if (r2 != r5) goto L1a
            java.lang.Object r0 = r1.f5575i
            r2 = r0
            M1.w r2 = (M1.InterfaceC0156w) r2
            Y.d.o0(r17)     // Catch: java.util.concurrent.CancellationException -> L18
            goto L63
        L18:
            r0 = move-exception
            goto L54
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L22:
            Y.d.o0(r17)
            java.lang.Object r2 = r1.f5575i
            M1.w r2 = (M1.InterfaceC0156w) r2
            p.N r9 = r4.f5814s     // Catch: java.util.concurrent.CancellationException -> L18
            k0.C r15 = r1.f5577k     // Catch: java.util.concurrent.CancellationException -> L18
            A.J r10 = r1.f5578l     // Catch: java.util.concurrent.CancellationException -> L18
            A.y r13 = r1.f5579m     // Catch: java.util.concurrent.CancellationException -> L18
            p.E r12 = r1.f5580n     // Catch: java.util.concurrent.CancellationException -> L18
            p.E r7 = r1.f5581o     // Catch: java.util.concurrent.CancellationException -> L18
            D.c r11 = r1.f5582p     // Catch: java.util.concurrent.CancellationException -> L18
            r1.f5575i = r2     // Catch: java.util.concurrent.CancellationException -> L18
            r1.f5574h = r5     // Catch: java.util.concurrent.CancellationException -> L18
            float r5 = p.AbstractC0620C.f5572a     // Catch: java.util.concurrent.CancellationException -> L18
            D1.s r8 = new D1.s     // Catch: java.util.concurrent.CancellationException -> L18
            r8.<init>()     // Catch: java.util.concurrent.CancellationException -> L18
            p.A r5 = new p.A     // Catch: java.util.concurrent.CancellationException -> L18
            r14 = 0
            r6 = r5
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.util.concurrent.CancellationException -> L18
            java.lang.Object r2 = Y.f.k(r15, r5, r1)     // Catch: java.util.concurrent.CancellationException -> L18
            if (r2 != r0) goto L50
            goto L51
        L50:
            r2 = r3
        L51:
            if (r2 != r0) goto L63
            return r0
        L54:
            O1.b r4 = r4.f5818w
            if (r4 == 0) goto L5d
            p.r r5 = p.r.f5855a
            r4.m(r5)
        L5d:
            boolean r2 = M1.AbstractC0157x.m(r2)
            if (r2 == 0) goto L64
        L63:
            return r3
        L64:
            throw r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.D r1 = (p.C0621D) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
