package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public D1.q f4660h;

    /* renamed from: i  reason: collision with root package name */
    public int f4661i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4662j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f4663k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ m.G f4664l;

    public F(G.InterfaceC0088c0 r1, m.G r2, v1.d r3) {
            r0 = this;
            r0.f4663k = r1
            r0.f4664l = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            m.F r0 = new m.F
            G.c0 r1 = r3.f4663k
            m.G r2 = r3.f4664l
            r0.<init>(r1, r2, r5)
            r0.f4662j = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r12) {
            r11 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r11.f4661i
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            D1.q r1 = r11.f4660h
            java.lang.Object r4 = r11.f4662j
            M1.w r4 = (M1.InterfaceC0156w) r4
            Y.d.o0(r12)
            r12 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            D1.q r1 = r11.f4660h
            java.lang.Object r4 = r11.f4662j
            M1.w r4 = (M1.InterfaceC0156w) r4
            Y.d.o0(r12)
            r12 = r4
            goto L68
        L2a:
            Y.d.o0(r12)
            java.lang.Object r12 = r11.f4662j
            M1.w r12 = (M1.InterfaceC0156w) r12
            D1.q r1 = new D1.q
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f940d = r4
        L3a:
            m.a r4 = new m.a
            G.c0 r6 = r11.f4663k
            m.G r7 = r11.f4664l
            r10 = 1
            r5 = r4
            r8 = r1
            r9 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f4662j = r12
            r11.f4660h = r1
            r11.f4661i = r2
            v1.i r5 = r11.l()
            r0.w0 r6 = r0.C0852w0.f6994d
            v1.g r5 = r5.j(r6)
            if (r5 != 0) goto L93
            v1.i r5 = r11.l()
            G.X r5 = G.C0089d.E(r5)
            java.lang.Object r4 = r5.v(r4, r11)
            if (r4 != r0) goto L68
            return r0
        L68:
            float r4 = r1.f940d
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            A.K r4 = new A.K
            r5 = 17
            r4.<init>(r5, r12)
            G.P0 r5 = new G.P0
            r6 = 0
            r5.<init>(r4, r6)
            A.Z r4 = new A.Z
            r4.<init>(r5)
            m.E r5 = new m.E
            r5.<init>(r3, r6)
            r11.f4662j = r12
            r11.f4660h = r1
            r11.f4661i = r3
            java.lang.Object r4 = P1.w.e(r4, r5, r11)
            if (r4 != r0) goto L3a
            return r0
        L93:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            m.F r1 = (m.F) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
