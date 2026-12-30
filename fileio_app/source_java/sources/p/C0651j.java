package p;
/* renamed from: p.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0651j extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5776h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5777i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0653k f5778j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.Y0 f5779k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.InterfaceC0639d f5780l;

    public C0651j(p.C0653k r1, p.Y0 r2, p.InterfaceC0639d r3, v1.d r4) {
            r0 = this;
            r0.f5778j = r1
            r0.f5779k = r2
            r0.f5780l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            p.j r0 = new p.j
            p.Y0 r1 = r4.f5779k
            p.d r2 = r4.f5780l
            p.k r3 = r4.f5778j
            r0.<init>(r3, r1, r2, r6)
            r0.f5777i = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r14) {
            r13 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r13.f5776h
            p.k r8 = r13.f5778j
            r9 = 1
            r10 = 0
            r11 = 0
            if (r1 == 0) goto L1e
            if (r1 != r9) goto L16
            Y.d.o0(r14)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            goto L48
        L11:
            r14 = move-exception
            goto L5a
        L13:
            r14 = move-exception
            r11 = r14
            goto L59
        L16:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1e:
            Y.d.o0(r14)
            java.lang.Object r14 = r13.f5777i
            M1.w r14 = (M1.InterfaceC0156w) r14
            v1.i r14 = r14.n()
            M1.U r6 = M1.AbstractC0157x.i(r14)
            r8.f5794z = r9     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            p.u0 r14 = r8.f5786r     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            n.V r1 = n.V.f4986d     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            p.i r12 = new p.i     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            p.Y0 r3 = r13.f5779k     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            p.d r5 = r13.f5780l     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            r7 = 0
            r2 = r12
            r4 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            r13.f5776h = r9     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            java.lang.Object r14 = r14.e(r1, r12, r13)     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            if (r14 != r0) goto L48
            return r0
        L48:
            k0.h r14 = r8.f5789u     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            r14.e()     // Catch: java.lang.Throwable -> L11 java.util.concurrent.CancellationException -> L13
            r8.f5794z = r10
            k0.h r14 = r8.f5789u
            r14.b(r11)
            r8.f5792x = r10
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L59:
            throw r11     // Catch: java.lang.Throwable -> L11
        L5a:
            r8.f5794z = r10
            k0.h r0 = r8.f5789u
            r0.b(r11)
            r8.f5792x = r10
            throw r14
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.j r1 = (p.C0651j) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
