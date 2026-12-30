package D;
/* renamed from: D.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0056f extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f686e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f687f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f688g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f689h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f690i;

    public C0056f(G.F r2, O.p r3, j.w r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f686e = r0
            r1.f688g = r2
            r1.f689h = r3
            r1.f690i = r4
            r1.f687f = r5
            r2 = 1
            r1.<init>(r2)
            return
    }

    public /* synthetic */ C0056f(java.lang.Object r1, java.lang.Object r2, int r3, java.io.Serializable r4, int r5) {
            r0 = this;
            r0.f686e = r5
            r0.f688g = r1
            r0.f689h = r2
            r0.f687f = r3
            r0.f690i = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    public C0056f(java.util.ArrayList r2, o0.InterfaceC0531G r3, int r4, java.util.ArrayList r5) {
            r1 = this;
            r0 = 0
            r1.f686e = r0
            float r0 = D.AbstractC0064n.f765a
            r1.f688g = r2
            r1.f690i = r3
            r1.f687f = r4
            r1.f689h = r5
            r2 = 1
            r1.<init>(r2)
            return
    }

    public /* synthetic */ C0056f(o0.InterfaceC0531G r1, o0.InterfaceC0565q r2, o0.AbstractC0537M r3, int r4, int r5) {
            r0 = this;
            r0.f686e = r5
            r0.f690i = r1
            r0.f688g = r2
            r0.f689h = r3
            r0.f687f = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            int r0 = r13.f686e
            switch(r0) {
                case 0: goto L16d;
                case 1: goto L136;
                case 2: goto L113;
                case 3: goto Lf0;
                case 4: goto L9e;
                case 5: goto L4c;
                default: goto L5;
            }
        L5:
            o0.L r14 = (o0.AbstractC0536L) r14
            java.lang.Object r0 = r13.f688g
            w.r0 r0 = (w.r0) r0
            int r2 = r0.f7673b
            kotlin.jvm.functions.Function0 r1 = r0.f7675d
            java.lang.Object r1 = r1.invoke()
            w.p0 r1 = (w.p0) r1
            if (r1 == 0) goto L1b
            z0.D r1 = r1.f7642a
        L19:
            r4 = r1
            goto L1d
        L1b:
            r1 = 0
            goto L19
        L1d:
            java.lang.Object r1 = r13.f689h
            r7 = r1
            o0.M r7 = (o0.AbstractC0537M) r7
            int r6 = r7.f5239d
            java.lang.Object r1 = r13.f690i
            o0.G r1 = (o0.InterfaceC0531G) r1
            F0.F r3 = r0.f7674c
            r5 = 0
            Y.e r1 = w.N.h(r1, r2, r3, r4, r5, r6)
            p.N r2 = p.EnumC0631N.f5646d
            int r3 = r7.f5240e
            w.n0 r0 = r0.f7672a
            int r4 = r13.f687f
            r0.a(r2, r1, r4, r3)
            G.f0 r0 = r0.f7604a
            float r0 = r0.g()
            float r0 = -r0
            int r0 = java.lang.Math.round(r0)
            r1 = 0
            o0.AbstractC0536L.f(r14, r7, r1, r0)
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L4c:
            o0.L r14 = (o0.AbstractC0536L) r14
            java.lang.Object r0 = r13.f688g
            w.I r0 = (w.C0938I) r0
            int r2 = r0.f7382b
            kotlin.jvm.functions.Function0 r1 = r0.f7384d
            java.lang.Object r1 = r1.invoke()
            w.p0 r1 = (w.p0) r1
            if (r1 == 0) goto L62
            z0.D r1 = r1.f7642a
        L60:
            r4 = r1
            goto L64
        L62:
            r1 = 0
            goto L60
        L64:
            java.lang.Object r1 = r13.f690i
            o0.G r1 = (o0.InterfaceC0531G) r1
            L0.k r3 = r1.getLayoutDirection()
            L0.k r5 = L0.k.f1918e
            r7 = 0
            if (r3 != r5) goto L74
            r3 = 1
            r5 = r3
            goto L75
        L74:
            r5 = r7
        L75:
            java.lang.Object r3 = r13.f689h
            r8 = r3
            o0.M r8 = (o0.AbstractC0537M) r8
            int r6 = r8.f5239d
            F0.F r3 = r0.f7383c
            Y.e r1 = w.N.h(r1, r2, r3, r4, r5, r6)
            p.N r2 = p.EnumC0631N.f5647e
            int r3 = r8.f5239d
            w.n0 r0 = r0.f7381a
            int r4 = r13.f687f
            r0.a(r2, r1, r4, r3)
            G.f0 r0 = r0.f7604a
            float r0 = r0.g()
            float r0 = -r0
            int r0 = java.lang.Math.round(r0)
            o0.AbstractC0536L.f(r14, r8, r0, r7)
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L9e:
            o0.L r14 = (o0.AbstractC0536L) r14
            java.lang.Object r0 = r13.f688g
            o0.M[] r0 = (o0.AbstractC0537M[]) r0
            int r1 = r0.length
            r2 = 0
            r3 = r2
            r4 = r3
        La8:
            if (r3 >= r1) goto Led
            r5 = r0[r3]
            int r6 = r4 + 1
            D1.i.b(r5)
            java.lang.Object r7 = r5.t()
            boolean r8 = r7 instanceof r.K
            r9 = 0
            if (r8 == 0) goto Lbd
            r.K r7 = (r.K) r7
            goto Lbe
        Lbd:
            r7 = r9
        Lbe:
            java.lang.Object r8 = r13.f689h
            r.M r8 = (r.M) r8
            r8.getClass()
            if (r7 == 0) goto Lc9
            r.w r9 = r7.f6450c
        Lc9:
            int r7 = r13.f687f
            if (r9 == 0) goto Ld7
            int r8 = r5.f5240e
            int r7 = r7 - r8
            L0.k r8 = L0.k.f1917d
            int r7 = r9.a(r7, r8)
            goto Le0
        Ld7:
            int r9 = r5.f5240e
            int r7 = r7 - r9
            S.h r8 = r8.f6453b
            int r7 = r8.a(r2, r7)
        Le0:
            java.lang.Object r8 = r13.f690i
            int[] r8 = (int[]) r8
            r4 = r8[r4]
            o0.AbstractC0536L.d(r14, r5, r4, r7)
            int r3 = r3 + 1
            r4 = r6
            goto La8
        Led:
            r1.m r14 = r1.C0871m.f7018a
            return r14
        Lf0:
            o0.d r14 = (o0.InterfaceC0552d) r14
            java.lang.Object r0 = r13.f690i
            P.h r0 = (P.h) r0
            java.lang.Object r1 = r13.f688g
            X.t r1 = (X.t) r1
            java.lang.Object r2 = r13.f689h
            Y.e r2 = (Y.e) r2
            int r3 = r13.f687f
            boolean r0 = X.d.H(r3, r0, r1, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            if (r0 != 0) goto L112
            boolean r14 = r14.a()
            if (r14 != 0) goto L111
            goto L112
        L111:
            r1 = 0
        L112:
            return r1
        L113:
            o0.d r14 = (o0.InterfaceC0552d) r14
            java.lang.Object r0 = r13.f690i
            P.h r0 = (P.h) r0
            java.lang.Object r1 = r13.f688g
            X.t r1 = (X.t) r1
            java.lang.Object r2 = r13.f689h
            X.t r2 = (X.t) r2
            int r3 = r13.f687f
            boolean r0 = X.d.I(r1, r2, r3, r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            if (r0 != 0) goto L135
            boolean r14 = r14.a()
            if (r14 != 0) goto L134
            goto L135
        L134:
            r1 = 0
        L135:
            return r1
        L136:
            java.lang.Object r0 = r13.f688g
            G.F r0 = (G.F) r0
            if (r14 == r0) goto L165
            boolean r0 = r14 instanceof Q.x
            if (r0 == 0) goto L162
            java.lang.Object r0 = r13.f689h
            O.p r0 = (O.p) r0
            int r0 = r0.f2262a
            int r1 = r13.f687f
            int r0 = r0 - r1
            java.lang.Object r1 = r13.f690i
            j.w r1 = (j.w) r1
            int r2 = r1.c(r14)
            if (r2 < 0) goto L158
            int[] r3 = r1.f4325c
            r2 = r3[r2]
            goto L15b
        L158:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L15b:
            int r0 = java.lang.Math.min(r0, r2)
            r1.f(r0, r14)
        L162:
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L165:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "A derived state calculation cannot read itself"
            r14.<init>(r0)
            throw r14
        L16d:
            o0.L r14 = (o0.AbstractC0536L) r14
            java.lang.Object r0 = r13.f688g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L179:
            if (r3 >= r1) goto L1e6
            java.lang.Object r4 = r0.get(r3)
            java.util.List r4 = (java.util.List) r4
            int r5 = r4.size()
            int[] r9 = new int[r5]
            r6 = r2
        L188:
            java.lang.Object r7 = r13.f690i
            o0.G r7 = (o0.InterfaceC0531G) r7
            if (r6 >= r5) goto L1aa
            java.lang.Object r8 = r4.get(r6)
            o0.M r8 = (o0.AbstractC0537M) r8
            int r8 = r8.f5239d
            int r10 = s1.m.G(r4)
            if (r6 >= r10) goto L1a3
            float r10 = D.AbstractC0064n.f767c
            int r7 = r7.k(r10)
            goto L1a4
        L1a3:
            r7 = r2
        L1a4:
            int r8 = r8 + r7
            r9[r6] = r8
            int r6 = r6 + 1
            goto L188
        L1aa:
            r.b r6 = r.AbstractC0794j.f6503b
            int[] r12 = new int[r5]
            r8 = r2
        L1af:
            if (r8 >= r5) goto L1b6
            r12[r8] = r2
            int r8 = r8 + 1
            goto L1af
        L1b6:
            L0.k r10 = r7.getLayoutDirection()
            int r8 = r13.f687f
            r11 = r12
            r6.b(r7, r8, r9, r10, r11)
            int r5 = r4.size()
            r6 = r2
        L1c5:
            if (r6 >= r5) goto L1e3
            java.lang.Object r7 = r4.get(r6)
            o0.M r7 = (o0.AbstractC0537M) r7
            r8 = r12[r6]
            java.lang.Object r9 = r13.f689h
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            java.lang.Object r9 = r9.get(r3)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            o0.AbstractC0536L.d(r14, r7, r8, r9)
            int r6 = r6 + 1
            goto L1c5
        L1e3:
            int r3 = r3 + 1
            goto L179
        L1e6:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
