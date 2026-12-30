package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7573h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7574i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ R1.d f7575j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7576k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f7577l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7578m;

    public i0(R1.d r1, G.InterfaceC0088c0 r2, q.C0735i r3, G.InterfaceC0088c0 r4, v1.d r5) {
            r0 = this;
            r0.f7575j = r1
            r0.f7576k = r2
            r0.f7577l = r3
            r0.f7578m = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            w.i0 r6 = new w.i0
            G.c0 r4 = r7.f7578m
            R1.d r1 = r7.f7575j
            G.c0 r2 = r7.f7576k
            q.i r3 = r7.f7577l
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f7574i = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f7573h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r11)
            goto L4e
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f7574i
            r5 = r11
            k0.C r5 = (k0.C0392C) r5
            w.h0 r6 = new w.h0
            R1.d r11 = r10.f7575j
            G.c0 r1 = r10.f7576k
            q.i r4 = r10.f7577l
            r7 = 0
            r6.<init>(r11, r1, r4, r7)
            p.n0 r7 = new p.n0
            G.c0 r11 = r10.f7578m
            r1 = 2
            r7.<init>(r11, r1)
            r10.f7573h = r3
            p.v0 r11 = p.U0.f5703a
            p.Q r8 = new p.Q
            r8.<init>(r5)
            p.E0 r11 = new p.E0
            r9 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r11 = M1.AbstractC0157x.d(r11, r10)
            if (r11 != r0) goto L4a
            goto L4b
        L4a:
            r11 = r2
        L4b:
            if (r11 != r0) goto L4e
            return r0
        L4e:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.i0 r1 = (w.i0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
