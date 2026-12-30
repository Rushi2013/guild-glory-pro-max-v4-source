package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2876h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2877i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D1.j f2878j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f2879k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ x1.i f2880l;

    public t(kotlin.jvm.functions.Function1 r1, java.util.concurrent.atomic.AtomicReference r2, kotlin.jvm.functions.Function2 r3, v1.d r4) {
            r0 = this;
            D1.j r1 = (D1.j) r1
            r0.f2878j = r1
            r0.f2879k = r2
            x1.i r3 = (x1.i) r3
            r0.f2880l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            S.t r0 = new S.t
            java.util.concurrent.atomic.AtomicReference r1 = r4.f2879k
            x1.i r2 = r4.f2880l
            D1.j r3 = r4.f2878j
            r0.<init>(r3, r1, r2, r6)
            r0.f2877i = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f2876h
            java.util.concurrent.atomic.AtomicReference r2 = r8.f2879k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r0 = r8.f2877i
            S.s r0 = (S.s) r0
            Y.d.o0(r9)     // Catch: java.lang.Throwable -> L17
            goto L68
        L17:
            r9 = move-exception
            goto L78
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f2877i
            S.s r1 = (S.s) r1
            Y.d.o0(r9)
            goto L58
        L29:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f2877i
            M1.w r9 = (M1.InterfaceC0156w) r9
            S.s r1 = new S.s
            v1.i r6 = r9.n()
            M1.U r6 = M1.AbstractC0157x.i(r6)
            D1.j r7 = r8.f2878j
            java.lang.Object r9 = r7.invoke(r9)
            r1.<init>(r6, r9)
            java.lang.Object r9 = r2.getAndSet(r1)
            S.s r9 = (S.s) r9
            if (r9 == 0) goto L58
            M1.U r9 = r9.f2874a
            r8.f2877i = r1
            r8.f2876h = r5
            java.lang.Object r9 = M1.AbstractC0157x.c(r9, r8)
            if (r9 != r0) goto L58
            return r0
        L58:
            x1.i r9 = r8.f2880l     // Catch: java.lang.Throwable -> L76
            java.lang.Object r5 = r1.f2875b     // Catch: java.lang.Throwable -> L76
            r8.f2877i = r1     // Catch: java.lang.Throwable -> L76
            r8.f2876h = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r9.invoke(r5, r8)     // Catch: java.lang.Throwable -> L76
            if (r9 != r0) goto L67
            return r0
        L67:
            r0 = r1
        L68:
            boolean r1 = r2.compareAndSet(r0, r3)
            if (r1 == 0) goto L6f
            goto L75
        L6f:
            java.lang.Object r1 = r2.get()
            if (r1 == r0) goto L68
        L75:
            return r9
        L76:
            r9 = move-exception
            r0 = r1
        L78:
            boolean r1 = r2.compareAndSet(r0, r3)
            if (r1 != 0) goto L85
            java.lang.Object r1 = r2.get()
            if (r1 != r0) goto L85
            goto L78
        L85:
            throw r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            S.t r1 = (S.t) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
