package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5689h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5690i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f5691j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function3 f5692k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5693l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5694m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5695n;

    public S0(k0.C0392C r1, kotlin.jvm.functions.Function3 r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, v1.d r6) {
            r0 = this;
            r0.f5691j = r1
            r0.f5692k = r2
            r0.f5693l = r3
            r0.f5694m = r4
            r0.f5695n = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r9, v1.d r10) {
            r8 = this;
            p.S0 r7 = new p.S0
            kotlin.jvm.functions.Function1 r4 = r8.f5694m
            kotlin.jvm.functions.Function1 r5 = r8.f5695n
            k0.C r1 = r8.f5691j
            kotlin.jvm.functions.Function3 r2 = r8.f5692k
            kotlin.jvm.functions.Function1 r3 = r8.f5693l
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f5690i = r9
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r12) {
            r11 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r11.f5689h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r12)
            goto L3c
        Ld:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L15:
            Y.d.o0(r12)
            java.lang.Object r12 = r11.f5690i
            r4 = r12
            M1.w r4 = (M1.InterfaceC0156w) r4
            p.Q r9 = new p.Q
            k0.C r12 = r11.f5691j
            r9.<init>(r12)
            p.R0 r1 = new p.R0
            kotlin.jvm.functions.Function1 r6 = r11.f5693l
            kotlin.jvm.functions.Function1 r7 = r11.f5694m
            kotlin.jvm.functions.Function3 r5 = r11.f5692k
            kotlin.jvm.functions.Function1 r8 = r11.f5695n
            r10 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11.f5689h = r2
            java.lang.Object r12 = Y.f.k(r12, r1, r11)
            if (r12 != r0) goto L3c
            return r0
        L3c:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.S0 r1 = (p.S0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
