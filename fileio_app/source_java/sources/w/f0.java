package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public java.lang.Object f7544h;

    /* renamed from: i  reason: collision with root package name */
    public int f7545i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7546j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ long f7547k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f7548l;

    public f0(G.InterfaceC0088c0 r1, long r2, q.C0735i r4, v1.d r5) {
            r0 = this;
            r0.f7546j = r1
            r0.f7547k = r2
            r0.f7548l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r7, v1.d r8) {
            r6 = this;
            w.f0 r7 = new w.f0
            long r2 = r6.f7547k
            q.i r4 = r6.f7548l
            G.c0 r1 = r6.f7546j
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f7545i
            q.i r2 = r8.f7548l
            r3 = 2
            r4 = 1
            G.c0 r5 = r8.f7546j
            if (r1 == 0) goto L28
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r0 = r8.f7544h
            q.k r0 = (q.C0737k) r0
            Y.d.o0(r9)
            goto L5f
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            java.lang.Object r1 = r8.f7544h
            G.c0 r1 = (G.InterfaceC0088c0) r1
            Y.d.o0(r9)
            goto L46
        L28:
            Y.d.o0(r9)
            java.lang.Object r9 = r5.getValue()
            q.k r9 = (q.C0737k) r9
            if (r9 == 0) goto L4a
            q.j r1 = new q.j
            r1.<init>(r9)
            if (r2 == 0) goto L45
            r8.f7544h = r5
            r8.f7545i = r4
            java.lang.Object r9 = r2.a(r1, r8)
            if (r9 != r0) goto L45
            return r0
        L45:
            r1 = r5
        L46:
            r9 = 0
            r1.setValue(r9)
        L4a:
            q.k r9 = new q.k
            long r6 = r8.f7547k
            r9.<init>(r6)
            if (r2 == 0) goto L60
            r8.f7544h = r9
            r8.f7545i = r3
            java.lang.Object r1 = r2.a(r9, r8)
            if (r1 != r0) goto L5e
            return r0
        L5e:
            r0 = r9
        L5f:
            r9 = r0
        L60:
            r5.setValue(r9)
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.f0 r1 = (w.f0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
