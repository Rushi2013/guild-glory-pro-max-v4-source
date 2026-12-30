package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q0 extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5667f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5668g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M1.InterfaceC0156w f5669h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5670i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5671j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D1.t f5672k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.Q f5673l;

    public Q0(M1.InterfaceC0156w r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, D1.t r4, p.Q r5, v1.d r6) {
            r0 = this;
            r0.f5669h = r1
            r0.f5670i = r2
            r0.f5671j = r3
            r0.f5672k = r4
            r0.f5673l = r5
            r0.<init>(r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r9, v1.d r10) {
            r8 = this;
            p.Q0 r7 = new p.Q0
            D1.t r4 = r8.f5672k
            p.Q r5 = r8.f5673l
            M1.w r1 = r8.f5669h
            kotlin.jvm.functions.Function1 r2 = r8.f5670i
            kotlin.jvm.functions.Function1 r3 = r8.f5671j
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f5668g = r9
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f5667f
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L27
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f5668g
            k0.A r8 = (k0.C0390A) r8
            r7.f5667f = r2
            k0.j r1 = k0.EnumC0402j.f4447e
            java.lang.Object r8 = p.U0.e(r8, r1, r7)
            if (r8 != r0) goto L27
            return r0
        L27:
            k0.s r8 = (k0.s) r8
            r1.m r0 = r1.C0871m.f7018a
            p.Q r1 = r7.f5673l
            r2 = 0
            M1.w r3 = r7.f5669h
            r4 = 3
            r5 = 0
            if (r8 == 0) goto L4c
            r8.a()
            p.O0 r6 = new p.O0
            r6.<init>(r1, r5)
            M1.AbstractC0157x.p(r3, r5, r2, r6, r4)
            Y.c r1 = new Y.c
            long r2 = r8.f4461c
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r8 = r7.f5670i
            r8.invoke(r1)
            goto L6a
        L4c:
            p.P0 r8 = new p.P0
            r8.<init>(r1, r5)
            M1.AbstractC0157x.p(r3, r5, r2, r8, r4)
            kotlin.jvm.functions.Function1 r8 = r7.f5671j
            if (r8 == 0) goto L69
            D1.t r1 = r7.f5672k
            java.lang.Object r1 = r1.f943d
            k0.s r1 = (k0.s) r1
            long r1 = r1.f4461c
            Y.c r3 = new Y.c
            r3.<init>(r1)
            r8.invoke(r3)
            goto L6a
        L69:
            r0 = r5
        L6a:
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.Q0 r1 = (p.Q0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
