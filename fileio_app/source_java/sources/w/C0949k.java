package w;
/* renamed from: w.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0949k extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7582h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w.Q f7583i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7584j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ F0.z f7585k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7586l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ F0.m f7587m;

    public C0949k(w.Q r1, G.InterfaceC0088c0 r2, F0.z r3, A.b0 r4, F0.m r5, v1.d r6) {
            r0 = this;
            r0.f7583i = r1
            r0.f7584j = r2
            r0.f7585k = r3
            r0.f7586l = r4
            r0.f7587m = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            w.k r8 = new w.k
            A.b0 r4 = r7.f7586l
            w.Q r1 = r7.f7583i
            G.c0 r2 = r7.f7584j
            F0.z r3 = r7.f7585k
            F0.m r5 = r7.f7587m
            r0 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f7582h
            w.Q r8 = r10.f7583i
            r9 = 1
            if (r1 == 0) goto L19
            if (r1 != r9) goto L11
            Y.d.o0(r11)     // Catch: java.lang.Throwable -> Lf
            goto L46
        Lf:
            r11 = move-exception
            goto L4c
        L11:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L19:
            Y.d.o0(r11)
            C.v r11 = new C.v     // Catch: java.lang.Throwable -> Lf
            G.c0 r1 = r10.f7584j     // Catch: java.lang.Throwable -> Lf
            r2 = 3
            r11.<init>(r1, r2)     // Catch: java.lang.Throwable -> Lf
            G.P0 r1 = new G.P0     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            r1.<init>(r11, r2)     // Catch: java.lang.Throwable -> Lf
            A.Z r11 = new A.Z     // Catch: java.lang.Throwable -> Lf
            r11.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            Q1.l r1 = new Q1.l     // Catch: java.lang.Throwable -> Lf
            F0.z r4 = r10.f7585k     // Catch: java.lang.Throwable -> Lf
            A.b0 r5 = r10.f7586l     // Catch: java.lang.Throwable -> Lf
            F0.m r6 = r10.f7587m     // Catch: java.lang.Throwable -> Lf
            r7 = 2
            r2 = r1
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Lf
            r10.f7582h = r9     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r11 = r11.i(r1, r10)     // Catch: java.lang.Throwable -> Lf
            if (r11 != r0) goto L46
            return r0
        L46:
            w.N.g(r8)
            r1.m r11 = r1.C0871m.f7018a
            return r11
        L4c:
            w.N.g(r8)
            throw r11
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.k r1 = (w.C0949k) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
