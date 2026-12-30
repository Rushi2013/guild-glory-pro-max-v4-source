package P1;
/* renamed from: P1.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0168c implements P1.InterfaceC0171f {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2512d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f2513e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f2514f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Object f2515g;

    public C0168c(D1.p r2, P1.InterfaceC0171f r3, P1.C r4) {
            r1 = this;
            r0 = 1
            r1.f2512d = r0
            r1.<init>()
            r1.f2514f = r2
            r1.f2513e = r3
            r1.f2515g = r4
            return
    }

    public C0168c(P1.InterfaceC0171f r2, v1.i r3) {
            r1 = this;
            r0 = 2
            r1.f2512d = r0
            r1.<init>()
            r1.f2514f = r3
            java.lang.Object r3 = R1.a.l(r3)
            r1.f2515g = r3
            Q1.z r3 = new Q1.z
            r0 = 0
            r3.<init>(r2, r0)
            r1.f2513e = r3
            return
    }

    public /* synthetic */ C0168c(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f2512d = r4
            r0.f2514f = r1
            r0.f2515g = r2
            r0.f2513e = r3
            r0.<init>()
            return
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r8, v1.d r9) {
            r7 = this;
            int r0 = r7.f2512d
            switch(r0) {
                case 0: goto Le1;
                case 1: goto L55;
                case 2: goto L3f;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L30
            java.lang.Object r8 = r7.f2513e
            G.c0 r8 = (G.InterfaceC0088c0) r8
            java.lang.Object r8 = r8.getValue()
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r7.f2515g
            m.h0 r9 = (m.h0) r9
            java.lang.Object r0 = r9.c()
            G.j0 r9 = r9.f4829d
            java.lang.Object r9 = r9.getValue()
            java.lang.Object r8 = r8.invoke(r0, r9)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            goto L31
        L30:
            r8 = 0
        L31:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.Object r9 = r7.f2514f
            G.o0 r9 = (G.C0112o0) r9
            r9.setValue(r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L3f:
            java.lang.Object r0 = r7.f2514f
            v1.i r0 = (v1.i) r0
            java.lang.Object r1 = r7.f2515g
            java.lang.Object r2 = r7.f2513e
            Q1.z r2 = (Q1.z) r2
            java.lang.Object r8 = Q1.c.a(r0, r8, r1, r2, r9)
            w1.a r9 = w1.a.f7763d
            if (r8 != r9) goto L52
            goto L54
        L52:
            r1.m r8 = r1.C0871m.f7018a
        L54:
            return r8
        L55:
            boolean r0 = r9 instanceof P1.i
            if (r0 == 0) goto L68
            r0 = r9
            P1.i r0 = (P1.i) r0
            int r1 = r0.f2528k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L68
            int r1 = r1 - r2
            r0.f2528k = r1
            goto L6d
        L68:
            P1.i r0 = new P1.i
            r0.<init>(r7, r9)
        L6d:
            java.lang.Object r9 = r0.f2526i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2528k
            r1.m r3 = r1.C0871m.f7018a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L95
            if (r2 == r6) goto L91
            if (r2 == r5) goto L89
            if (r2 != r4) goto L81
            goto L91
        L81:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L89:
            java.lang.Object r8 = r0.f2525h
            P1.c r2 = r0.f2524g
            Y.d.o0(r9)
            goto Lc1
        L91:
            Y.d.o0(r9)
            goto Lad
        L95:
            Y.d.o0(r9)
            java.lang.Object r9 = r7.f2514f
            D1.p r9 = (D1.p) r9
            boolean r9 = r9.f939d
            if (r9 == 0) goto Laf
            r0.f2528k = r6
            java.lang.Object r9 = r7.f2513e
            P1.f r9 = (P1.InterfaceC0171f) r9
            java.lang.Object r8 = r9.a(r8, r0)
            if (r8 != r1) goto Lad
            goto Le0
        Lad:
            r1 = r3
            goto Le0
        Laf:
            r0.f2524g = r7
            r0.f2525h = r8
            r0.f2528k = r5
            java.lang.Object r9 = r7.f2515g
            P1.C r9 = (P1.C) r9
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto Lc0
            goto Le0
        Lc0:
            r2 = r7
        Lc1:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto Lad
            java.lang.Object r9 = r2.f2514f
            D1.p r9 = (D1.p) r9
            r9.f939d = r6
            r9 = 0
            r0.f2524g = r9
            r0.f2525h = r9
            r0.f2528k = r4
            java.lang.Object r9 = r2.f2513e
            P1.f r9 = (P1.InterfaceC0171f) r9
            java.lang.Object r8 = r9.a(r8, r0)
            if (r8 != r1) goto Lad
        Le0:
            return r1
        Le1:
            boolean r0 = r9 instanceof P1.C0167b
            if (r0 == 0) goto Lf4
            r0 = r9
            P1.b r0 = (P1.C0167b) r0
            int r1 = r0.f2511i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto Lf4
            int r1 = r1 - r2
            r0.f2511i = r1
            goto Lf9
        Lf4:
            P1.b r0 = new P1.b
            r0.<init>(r7, r9)
        Lf9:
            java.lang.Object r9 = r0.f2509g
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2511i
            r1.m r3 = r1.C0871m.f7018a
            r4 = 1
            if (r2 == 0) goto L112
            if (r2 != r4) goto L10a
            Y.d.o0(r9)
            goto L135
        L10a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L112:
            Y.d.o0(r9)
            java.lang.Object r9 = r7.f2514f
            P1.d r9 = (P1.C0169d) r9
            r9.getClass()
            java.lang.Object r9 = r7.f2515g
            D1.t r9 = (D1.t) r9
            java.lang.Object r2 = r9.f943d
            R1.u r5 = Q1.c.f2721b
            if (r2 == r5) goto L137
            P1.h r5 = P1.C0173h.f2523e
            java.lang.Object r2 = r5.invoke(r2, r8)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L135
            goto L137
        L135:
            r1 = r3
            goto L145
        L137:
            r9.f943d = r8
            r0.f2511i = r4
            java.lang.Object r9 = r7.f2513e
            P1.f r9 = (P1.InterfaceC0171f) r9
            java.lang.Object r8 = r9.a(r8, r0)
            if (r8 != r1) goto L135
        L145:
            return r1
    }
}
