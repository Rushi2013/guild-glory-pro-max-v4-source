package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D0 extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5583f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5584g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M1.InterfaceC0156w f5585h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ x1.i f5586i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D1.j f5587j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.Q f5588k;

    public D0(M1.InterfaceC0156w r1, kotlin.jvm.functions.Function3 r2, kotlin.jvm.functions.Function1 r3, p.Q r4, v1.d r5) {
            r0 = this;
            r0.f5585h = r1
            x1.i r2 = (x1.i) r2
            r0.f5586i = r2
            D1.j r3 = (D1.j) r3
            r0.f5587j = r3
            r0.f5588k = r4
            r0.<init>(r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            p.D0 r6 = new p.D0
            D1.j r3 = r7.f5587j
            p.Q r4 = r7.f5588k
            x1.i r2 = r7.f5586i
            M1.w r1 = r7.f5585h
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f5584g = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f5583f
            p.Q r2 = r10.f5588k
            r3 = 0
            M1.w r4 = r10.f5585h
            r5 = 3
            r6 = 0
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L27
            if (r1 == r8) goto L1f
            if (r1 != r7) goto L17
            Y.d.o0(r11)
            goto L62
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            java.lang.Object r1 = r10.f5584g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r11)
            goto L42
        L27:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f5584g
            r1 = r11
            k0.A r1 = (k0.C0390A) r1
            p.z0 r11 = new p.z0
            r11.<init>(r2, r6)
            M1.AbstractC0157x.p(r4, r6, r3, r11, r5)
            r10.f5584g = r1
            r10.f5583f = r8
            java.lang.Object r11 = p.U0.c(r1, r10, r5)
            if (r11 != r0) goto L42
            return r0
        L42:
            k0.s r11 = (k0.s) r11
            r11.a()
            p.v0 r8 = p.U0.f5703a
            x1.i r9 = r10.f5586i
            if (r9 == r8) goto L55
            p.A0 r8 = new p.A0
            r8.<init>(r9, r2, r11, r6)
            M1.AbstractC0157x.p(r4, r6, r3, r8, r5)
        L55:
            r10.f5584g = r6
            r10.f5583f = r7
            k0.j r11 = k0.EnumC0402j.f4447e
            java.lang.Object r11 = p.U0.e(r1, r11, r10)
            if (r11 != r0) goto L62
            return r0
        L62:
            k0.s r11 = (k0.s) r11
            if (r11 != 0) goto L6f
            p.B0 r11 = new p.B0
            r11.<init>(r2, r6)
            M1.AbstractC0157x.p(r4, r6, r3, r11, r5)
            goto L86
        L6f:
            r11.a()
            p.C0 r0 = new p.C0
            r0.<init>(r2, r6)
            M1.AbstractC0157x.p(r4, r6, r3, r0, r5)
            D1.j r0 = r10.f5587j
            Y.c r1 = new Y.c
            long r2 = r11.f4461c
            r1.<init>(r2)
            r0.invoke(r1)
        L86:
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.D0 r1 = (p.D0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
