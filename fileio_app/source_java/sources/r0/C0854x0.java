package r0;
/* renamed from: r0.x0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0854x0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6997e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6998f;

    public /* synthetic */ C0854x0(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f6997e = r1
            r0.f6998f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f6997e
            switch(r0) {
                case 0: goto L1d6;
                case 1: goto L1c9;
                case 2: goto L118;
                case 3: goto L10a;
                case 4: goto Lce;
                case 5: goto Lc1;
                case 6: goto Lb4;
                case 7: goto L98;
                case 8: goto L80;
                case 9: goto L42;
                case 10: goto L34;
                case 11: goto L26;
                case 12: goto L11;
                default: goto L5;
            }
        L5:
            F0.i r10 = (F0.i) r10
            java.lang.Object r0 = r9.f6998f
            y.A r0 = (y.inputmethod.InputConnectionC0973A) r0
            r0.a(r10)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L11:
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r0 = r9.f6998f
            t.C r0 = (t.C0895C) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Float r0 = (java.lang.Float) r0
            r10.add(r0)
            r10 = 1
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        L26:
            x0.i r10 = (x0.i) r10
            java.lang.Object r0 = r9.f6998f
            x0.f r0 = (x0.f) r0
            int r0 = r0.f7794a
            x0.r.d(r10, r0)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L34:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            if (r10 == 0) goto L3f
            java.lang.Object r10 = r9.f6998f
            android.os.CancellationSignal r10 = (android.os.CancellationSignal) r10
            r10.cancel()
        L3f:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L42:
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            java.lang.Object r0 = r9.f6998f
            w.n0 r0 = (w.n0) r0
            G.f0 r1 = r0.f7604a
            float r1 = r1.g()
            float r1 = r1 + r10
            G.f0 r2 = r0.f7605b
            float r3 = r2.g()
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            G.f0 r0 = r0.f7604a
            if (r3 <= 0) goto L69
            float r10 = r2.g()
            float r1 = r0.g()
            float r10 = r10 - r1
            goto L73
        L69:
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L73
            float r10 = r0.g()
            float r10 = -r10
        L73:
            float r1 = r0.g()
            float r1 = r1 + r10
            r0.h(r1)
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        L80:
            Z.D r10 = (Z.D) r10
            float[] r10 = r10.f3198a
            java.lang.Object r0 = r9.f6998f
            o0.p r0 = (o0.InterfaceC0564p) r0
            boolean r1 = r0.r()
            if (r1 == 0) goto L95
            o0.p r1 = o0.AbstractC0542S.g(r0)
            r1.e(r0, r10)
        L95:
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L98:
            x0.i r10 = (x0.i) r10
            x0.s r0 = A.G.f26c
            A.F r7 = new A.F
            w.F r2 = w.EnumC0935F.f7370d
            java.lang.Object r1 = r9.f6998f
            A.o r1 = (A.InterfaceC0018o) r1
            long r3 = r1.a()
            r5 = 2
            r6 = 1
            r1 = r7
            r1.<init>(r2, r3, r5, r6)
            r10.c(r0, r7)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        Lb4:
            G.I r10 = (G.I) r10
            O0.a r10 = new O0.a
            java.lang.Object r0 = r9.f6998f
            t.w r0 = (t.w) r0
            r1 = 7
            r10.<init>(r1, r0)
            return r10
        Lc1:
            G.I r10 = (G.I) r10
            O0.a r10 = new O0.a
            java.lang.Object r0 = r9.f6998f
            t.q r0 = (t.q) r0
            r1 = 5
            r10.<init>(r1, r0)
            return r10
        Lce:
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.String r0 = "it"
            D1.i.e(r10, r0)
            java.lang.Object r0 = r9.f6998f
            s1.f r0 = (s1.f) r0
            r0.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Object r2 = r10.getKey()
            java.lang.String r3 = "(this Map)"
            if (r2 != r0) goto Leb
            r2 = r3
            goto Lef
        Leb:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        Lef:
            r1.append(r2)
            r2 = 61
            r1.append(r2)
            java.lang.Object r10 = r10.getValue()
            if (r10 != r0) goto Lfe
            goto L102
        Lfe:
            java.lang.String r3 = java.lang.String.valueOf(r10)
        L102:
            r1.append(r3)
            java.lang.String r10 = r1.toString()
            return r10
        L10a:
            java.lang.Object r0 = r9.f6998f
            s1.a r0 = (s1.a) r0
            if (r10 != r0) goto L113
            java.lang.String r10 = "(this Collection)"
            goto L117
        L113:
            java.lang.String r10 = java.lang.String.valueOf(r10)
        L117:
            return r10
        L118:
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r10 = -r10
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            java.lang.Object r2 = r9.f6998f
            s.u r2 = (s.u) r2
            if (r1 >= 0) goto L12e
            boolean r1 = r2.a()
            if (r1 == 0) goto L138
        L12e:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L13a
            boolean r1 = r2.d()
            if (r1 != 0) goto L13a
        L138:
            r10 = r0
            goto L1a9
        L13a:
            float r1 = r2.f7136g
            float r1 = java.lang.Math.abs(r1)
            r3 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L1af
            float r1 = r2.f7136g
            float r1 = r1 + r10
            r2.f7136g = r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L199
            G.j0 r1 = r2.f7134e
            java.lang.Object r1 = r1.getValue()
            s.l r1 = (s.C0884l) r1
            float r4 = r2.f7136g
            int r5 = java.lang.Math.round(r4)
            s.l r6 = r2.f7132c
            boolean r7 = r2.f7131b
            r8 = 1
            r7 = r7 ^ r8
            boolean r7 = r1.a(r5, r7)
            if (r7 == 0) goto L173
            if (r6 == 0) goto L173
            boolean r7 = r6.a(r5, r8)
        L173:
            if (r7 == 0) goto L188
            boolean r5 = r2.f7131b
            r2.f(r1, r5, r8)
            r1.m r5 = r1.C0871m.f7018a
            G.c0 r6 = r2.f7150u
            r6.setValue(r5)
            float r5 = r2.f7136g
            float r4 = r4 - r5
            r2.h(r4, r1)
            goto L199
        L188:
            q0.D r1 = r2.f7139j
            if (r1 == 0) goto L18f
            r1.k()
        L18f:
            float r1 = r2.f7136g
            float r4 = r4 - r1
            s.l r1 = r2.g()
            r2.h(r4, r1)
        L199:
            float r1 = r2.f7136g
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L1a4
            goto L1a9
        L1a4:
            float r1 = r2.f7136g
            float r10 = r10 - r1
            r2.f7136g = r0
        L1a9:
            float r10 = -r10
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        L1af:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "entered drag with non-zero pending scroll: "
            r10.<init>(r0)
            float r0 = r2.f7136g
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r10 = r10.toString()
            r0.<init>(r10)
            throw r0
        L1c9:
            Z.p r10 = (Z.InterfaceC0215p) r10
            java.lang.Object r0 = r9.f6998f
            D.z r0 = (D.C0075z) r0
            r1 = 0
            r0.invoke(r10, r1)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L1d6:
            F0.q r10 = (F0.q) r10
            y.A r0 = r10.f1274b
            if (r0 == 0) goto L1e2
            r10.a(r0)
            r0 = 0
            r10.f1274b = r0
        L1e2:
            java.lang.Object r0 = r9.f6998f
            r0.y0 r0 = (r0.C0856y0) r0
            I.d r1 = r0.f7003d
            int r2 = r1.f1755f
            if (r2 <= 0) goto L1fe
            java.lang.Object[] r1 = r1.f1753d
            r3 = 0
        L1ef:
            r4 = r1[r3]
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            boolean r4 = D1.i.a(r4, r10)
            if (r4 == 0) goto L1fa
            goto L1ff
        L1fa:
            int r3 = r3 + 1
            if (r3 < r2) goto L1ef
        L1fe:
            r3 = -1
        L1ff:
            I.d r10 = r0.f7003d
            if (r3 < 0) goto L206
            r10.n(r3)
        L206:
            boolean r10 = r10.k()
            if (r10 == 0) goto L211
            A.K r10 = r0.f7001b
            r10.invoke()
        L211:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
