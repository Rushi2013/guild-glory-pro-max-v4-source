package p;
/* renamed from: p.K  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0628K extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public D1.t f5630h;

    /* renamed from: i  reason: collision with root package name */
    public D1.t f5631i;

    /* renamed from: j  reason: collision with root package name */
    public int f5632j;

    /* renamed from: k  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5633k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5634l;

    public C0628K(p.C0656l0 r1, v1.d r2) {
            r0 = this;
            r0.f5634l = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            p.K r0 = new p.K
            p.l0 r1 = r2.f5634l
            r0.<init>(r1, r4)
            r0.f5633k = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f5632j
            r1.m r2 = r1.C0871m.f7018a
            p.l0 r3 = r9.f5634l
            r4 = 0
            switch(r1) {
                case 0: goto L50;
                case 1: goto L44;
                case 2: goto L3a;
                case 3: goto L2b;
                case 4: goto L24;
                case 5: goto L1c;
                case 6: goto L14;
                default: goto Lc;
            }
        Lc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L14:
            java.lang.Object r1 = r9.f5633k
            M1.w r1 = (M1.InterfaceC0156w) r1
            Y.d.o0(r10)
            goto L29
        L1c:
            java.lang.Object r1 = r9.f5633k
            M1.w r1 = (M1.InterfaceC0156w) r1
        L20:
            Y.d.o0(r10)     // Catch: java.util.concurrent.CancellationException -> Le8
            goto L29
        L24:
            java.lang.Object r1 = r9.f5633k
            M1.w r1 = (M1.InterfaceC0156w) r1
            goto L20
        L29:
            r6 = r1
            goto L58
        L2b:
            D1.t r1 = r9.f5630h
            java.lang.Object r5 = r9.f5633k
            M1.w r5 = (M1.InterfaceC0156w) r5
            Y.d.o0(r10)     // Catch: java.util.concurrent.CancellationException -> L37
        L34:
            r6 = r5
            goto Lb9
        L37:
            r1 = r5
            goto Le8
        L3a:
            D1.t r1 = r9.f5630h
            java.lang.Object r5 = r9.f5633k
            M1.w r5 = (M1.InterfaceC0156w) r5
            Y.d.o0(r10)
            goto L99
        L44:
            D1.t r1 = r9.f5631i
            D1.t r5 = r9.f5630h
            java.lang.Object r6 = r9.f5633k
            M1.w r6 = (M1.InterfaceC0156w) r6
            Y.d.o0(r10)
            goto L78
        L50:
            Y.d.o0(r10)
            java.lang.Object r10 = r9.f5633k
            M1.w r10 = (M1.InterfaceC0156w) r10
            r6 = r10
        L58:
            boolean r10 = M1.AbstractC0157x.m(r6)
            if (r10 == 0) goto Lf6
            D1.t r1 = new D1.t
            r1.<init>()
            O1.b r10 = r3.f5818w
            if (r10 == 0) goto L7b
            r9.f5633k = r6
            r9.f5630h = r1
            r9.f5631i = r1
            r5 = 1
            r9.f5632j = r5
            java.lang.Object r10 = r10.k(r9)
            if (r10 != r0) goto L77
            return r0
        L77:
            r5 = r1
        L78:
            p.v r10 = (p.AbstractC0674v) r10
            goto L7d
        L7b:
            r5 = r1
            r10 = r4
        L7d:
            r1.f943d = r10
            java.lang.Object r10 = r5.f943d
            boolean r1 = r10 instanceof p.C0670t
            if (r1 == 0) goto L58
            p.t r10 = (p.C0670t) r10
            r9.f5633k = r6
            r9.f5630h = r5
            r9.f5631i = r4
            r1 = 2
            r9.f5632j = r1
            java.lang.Object r10 = p.C0656l0.A0(r3, r10, r9)
            if (r10 != r0) goto L97
            return r0
        L97:
            r1 = r5
            r5 = r6
        L99:
            p.J r10 = new p.J     // Catch: java.util.concurrent.CancellationException -> L37
            r10.<init>(r1, r3, r4)     // Catch: java.util.concurrent.CancellationException -> L37
            r9.f5633k = r5     // Catch: java.util.concurrent.CancellationException -> L37
            r9.f5630h = r1     // Catch: java.util.concurrent.CancellationException -> L37
            r6 = 3
            r9.f5632j = r6     // Catch: java.util.concurrent.CancellationException -> L37
            n.V r6 = n.V.f4987e     // Catch: java.util.concurrent.CancellationException -> L37
            p.d0 r7 = new p.d0     // Catch: java.util.concurrent.CancellationException -> L37
            p.u0 r8 = r3.f5808F     // Catch: java.util.concurrent.CancellationException -> L37
            r7.<init>(r10, r8, r4)     // Catch: java.util.concurrent.CancellationException -> L37
            java.lang.Object r10 = r8.e(r6, r7, r9)     // Catch: java.util.concurrent.CancellationException -> L37
            if (r10 != r0) goto Lb5
            goto Lb6
        Lb5:
            r10 = r2
        Lb6:
            if (r10 != r0) goto L34
            return r0
        Lb9:
            java.lang.Object r10 = r1.f943d     // Catch: java.util.concurrent.CancellationException -> Ld4
            boolean r1 = r10 instanceof p.C0672u     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r1 == 0) goto Ld6
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"
            D1.i.c(r10, r1)     // Catch: java.util.concurrent.CancellationException -> Ld4
            p.u r10 = (p.C0672u) r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f5633k = r6     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f5630h = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r1 = 4
            r9.f5632j = r1     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = p.C0656l0.B0(r3, r10, r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 != r0) goto L58
            return r0
        Ld4:
            r1 = r6
            goto Le8
        Ld6:
            boolean r10 = r10 instanceof p.r     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 == 0) goto L58
            r9.f5633k = r6     // Catch: java.util.concurrent.CancellationException -> Ld4
            r9.f5630h = r4     // Catch: java.util.concurrent.CancellationException -> Ld4
            r10 = 5
            r9.f5632j = r10     // Catch: java.util.concurrent.CancellationException -> Ld4
            java.lang.Object r10 = p.C0656l0.z0(r3, r9)     // Catch: java.util.concurrent.CancellationException -> Ld4
            if (r10 != r0) goto L58
            return r0
        Le8:
            r9.f5633k = r1
            r9.f5630h = r4
            r10 = 6
            r9.f5632j = r10
            java.lang.Object r10 = p.C0656l0.z0(r3, r9)
            if (r10 != r0) goto L29
            return r0
        Lf6:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.K r1 = (p.C0628K) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
