package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2550h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ P1.D f2551i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ P1.InterfaceC0170e f2552j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ P1.G f2553k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ java.lang.Float f2554l;

    public p(P1.D r1, P1.InterfaceC0170e r2, P1.G r3, java.lang.Float r4, v1.d r5) {
            r0 = this;
            r0.f2551i = r1
            r0.f2552j = r2
            r0.f2553k = r3
            r0.f2554l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r7, v1.d r8) {
            r6 = this;
            P1.p r7 = new P1.p
            P1.G r3 = r6.f2553k
            java.lang.Float r4 = r6.f2554l
            P1.D r1 = r6.f2551i
            P1.e r2 = r6.f2552j
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2550h
            r1.m r3 = r1.C0871m.f7018a
            P1.e r4 = r0.f2552j
            P1.G r5 = r0.f2553k
            r6 = 2
            r7 = 1
            r8 = 4
            r9 = 3
            if (r2 == 0) goto L2c
            if (r2 == r7) goto L27
            if (r2 == r6) goto L23
            if (r2 == r9) goto L27
            if (r2 != r8) goto L1b
            goto L27
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L23:
            Y.d.o0(r22)
            goto L55
        L27:
            Y.d.o0(r22)
            goto Lbb
        L2c:
            Y.d.o0(r22)
            P1.A r2 = P1.z.f2584a
            P1.D r10 = r0.f2551i
            if (r10 != r2) goto L3e
            r0.f2550h = r7
            java.lang.Object r2 = r4.i(r5, r0)
            if (r2 != r1) goto Lbb
            return r1
        L3e:
            P1.A r2 = P1.z.f2585b
            r11 = 0
            if (r10 != r2) goto L5e
            Q1.y r2 = r5.f()
            P1.n r7 = new P1.n
            r7.<init>(r6, r11)
            r0.f2550h = r6
            java.lang.Object r2 = P1.w.e(r2, r7, r0)
            if (r2 != r1) goto L55
            return r1
        L55:
            r0.f2550h = r9
            java.lang.Object r2 = r4.i(r5, r0)
            if (r2 != r1) goto Lbb
            return r1
        L5e:
            Q1.y r14 = r5.f()
            P1.B r13 = new P1.B
            r13.<init>(r10, r11)
            int r2 = P1.k.f2533a
            Q1.n r2 = new Q1.n
            v1.j r9 = v1.j.f7354d
            r16 = -2
            r17 = 1
            r12 = r2
            r15 = r9
            r12.<init>(r13, r14, r15, r16, r17)
            P1.C r10 = new P1.C
            r10.<init>(r6, r11)
            y.s r6 = new y.s
            r12 = 6
            r6.<init>(r2, r12, r10)
            P1.e r2 = P1.w.c(r6)
            P1.e r17 = P1.w.c(r2)
            P1.o r2 = new P1.o
            java.lang.Float r6 = r0.f2554l
            r2.<init>(r4, r5, r6, r11)
            r0.f2550h = r8
            P1.j r4 = new P1.j
            r4.<init>(r2, r11)
            Q1.n r2 = new Q1.n
            r19 = -2
            r20 = 1
            r15 = r2
            r16 = r4
            r18 = r9
            r15.<init>(r16, r17, r18, r19, r20)
            r4 = 0
            P1.e r2 = r2.h(r9, r4, r7)
            Q1.r r4 = Q1.r.f2758d
            java.lang.Object r2 = r2.i(r4, r0)
            if (r2 != r1) goto Lb3
            goto Lb4
        Lb3:
            r2 = r3
        Lb4:
            if (r2 != r1) goto Lb7
            goto Lb8
        Lb7:
            r2 = r3
        Lb8:
            if (r2 != r1) goto Lbb
            return r1
        Lbb:
            return r3
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            P1.p r1 = (P1.p) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
