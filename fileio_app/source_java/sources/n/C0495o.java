package n;
/* renamed from: n.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0495o extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5070e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5071f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5072g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5073h;

    public /* synthetic */ C0495o(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f5070e = r4
            r0.f5071f = r1
            r0.f5072g = r2
            r0.f5073h = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    public C0495o(u.i r2, q0.Z r3, kotlin.jvm.functions.Function0 r4) {
            r1 = this;
            r0 = 6
            r1.f5070e = r0
            r1.f5071f = r2
            r1.f5072g = r3
            D1.j r4 = (D1.j) r4
            r1.f5073h = r4
            r2 = 0
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r18 = this;
            r0 = r18
            r1 = 0
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r3 = r0.f5071f
            java.lang.Object r4 = r0.f5073h
            java.lang.Object r5 = r0.f5072g
            r6 = 1
            int r7 = r0.f5070e
            switch(r7) {
                case 0: goto L2d3;
                case 1: goto L265;
                case 2: goto L159;
                case 3: goto L14d;
                case 4: goto L135;
                case 5: goto L44;
                default: goto L11;
            }
        L11:
            q0.Z r5 = (q0.Z) r5
            D1.j r4 = (D1.j) r4
            u.i r3 = (u.i) r3
            Y.e r1 = u.i.w0(r3, r5, r4)
            if (r1 == 0) goto L42
            p.k r2 = r3.f7331q
            long r3 = r2.f5793y
            r5 = 0
            boolean r3 = L0.j.a(r3, r5)
            if (r3 != 0) goto L3a
            long r3 = r2.f5793y
            long r2 = r2.A0(r1, r3)
            r4 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r2 = r2 ^ r4
            Y.e r1 = r1.h(r2)
            goto L43
        L3a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Expected BringIntoViewRequester to not be used before parents are placed."
            r1.<init>(r2)
            throw r1
        L42:
            r1 = 0
        L43:
            return r1
        L44:
            G.F r3 = (G.F) r3
            java.lang.Object r2 = r3.getValue()
            s.f r2 = (s.C0878f) r2
            A.l r3 = new A.l
            s.u r5 = (s.u) r5
            C.F r7 = r5.f7133d
            java.lang.Object r7 = r7.f335e
            t.v r7 = (t.v) r7
            java.lang.Object r7 = r7.getValue()
            I1.d r7 = (I1.d) r7
            r3.<init>()
            A.l r8 = r2.f7041a
            int r9 = r7.f1770d
            if (r9 < 0) goto L12d
            int r10 = r8.f165d
            int r10 = r10 - r6
            int r7 = r7.f1771e
            int r7 = java.lang.Math.min(r7, r10)
            if (r7 >= r9) goto L81
            j.w r6 = j.D.f4241a
            java.lang.String r7 = "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"
            D1.i.c(r6, r7)
            r3.f166e = r6
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r3.f167f = r6
            r3.f165d = r1
            goto L100
        L81:
            int r1 = r7 - r9
            int r1 = r1 + r6
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r3.f167f = r10
            r3.f165d = r9
            j.w r10 = new j.w
            r10.<init>(r1)
            r8.a(r9)
            r8.a(r7)
            if (r7 < r9) goto L108
            java.lang.Object r1 = r8.f166e
            I.d r1 = (I.d) r1
            int r8 = Y.f.g(r9, r1)
            java.lang.Object[] r11 = r1.f1753d
            r11 = r11[r8]
            t.h r11 = (t.C0906h) r11
            int r11 = r11.f7242a
        La7:
            if (r11 > r7) goto Lfe
            java.lang.Object[] r12 = r1.f1753d
            r12 = r12[r8]
            t.h r12 = (t.C0906h) r12
            F0.n r13 = r12.f7244c
            java.lang.Object r13 = r13.f1269b
            A.y r13 = (A.C0027y) r13
            int r14 = r12.f7242a
            int r15 = java.lang.Math.max(r9, r14)
            int r0 = r12.f7243b
            int r0 = r0 + r14
            int r0 = r0 - r6
            int r0 = java.lang.Math.min(r7, r0)
            if (r15 > r0) goto Lf1
        Lc5:
            int r16 = r15 - r14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r16)
            java.lang.Object r6 = r13.invoke(r6)
            if (r6 != 0) goto Ld6
            t.f r6 = new t.f
            r6.<init>(r15)
        Ld6:
            r10.f(r15, r6)
            r16 = r1
            java.lang.Object r1 = r3.f167f
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r17 = r13
            int r13 = r3.f165d
            int r13 = r15 - r13
            r1[r13] = r6
            r1 = 1
            if (r15 == r0) goto Lf4
            int r15 = r15 + r1
            r6 = r1
            r1 = r16
            r13 = r17
            goto Lc5
        Lf1:
            r16 = r1
            r1 = r6
        Lf4:
            int r0 = r12.f7243b
            int r11 = r11 + r0
            int r8 = r8 + r1
            r0 = r18
            r6 = r1
            r1 = r16
            goto La7
        Lfe:
            r3.f166e = r10
        L100:
            s.h r0 = new s.h
            s.c r4 = (s.C0875c) r4
            r0.<init>(r5, r2, r4, r3)
            return r0
        L108:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r1 = ") should be not smaller than fromIndex ("
            r0.append(r1)
            r0.append(r9)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L12d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "negative nearestRange.first"
            r0.<init>(r1)
            throw r0
        L135:
            r0.a r3 = (r0.AbstractC0808a) r3
            r0.z r5 = (r0.View$OnAttachStateChangeListenerC0857z) r5
            r3.removeOnAttachStateChangeListener(r5)
            A.s r4 = (A.C0021s) r4
            java.lang.String r0 = "listener"
            D1.i.e(r4, r0)
            b1.a r0 = Y.h.v(r3)
            java.util.ArrayList r0 = r0.f3763a
            r0.remove(r4)
            return r2
        L14d:
            Z.L r0 = q0.Z.f6253H
            Z.p r5 = (Z.InterfaceC0215p) r5
            c0.b r4 = (c0.C0289b) r4
            q0.Z r3 = (q0.Z) r3
            r3.C0(r5, r4)
            return r2
        L159:
            q0.I r3 = (q0.C0748I) r3
            q0.K r0 = r3.f6153z
            r0.f6188j = r1
            q0.D r0 = r0.f6179a
            I.d r0 = r0.v()
            int r6 = r0.f1755f
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 <= 0) goto L18c
            java.lang.Object[] r0 = r0.f1753d
            r8 = r1
        L16f:
            r9 = r0[r8]
            q0.D r9 = (q0.C0743D) r9
            q0.K r9 = r9.f6121z
            q0.I r9 = r9.f6197s
            D1.i.b(r9)
            int r10 = r9.f6138k
            r9.f6137j = r10
            r9.f6138k = r7
            int r10 = r9.f6139l
            r11 = 2
            if (r10 != r11) goto L188
            r10 = 3
            r9.f6139l = r10
        L188:
            r9 = 1
            int r8 = r8 + r9
            if (r8 < r6) goto L16f
        L18c:
            q0.K r0 = r3.f6153z
            q0.D r6 = r0.f6179a
            I.d r6 = r6.v()
            int r8 = r6.f1755f
            if (r8 <= 0) goto L1af
            java.lang.Object[] r6 = r6.f1753d
            r9 = r1
        L19b:
            r10 = r6[r9]
            q0.D r10 = (q0.C0743D) r10
            q0.K r10 = r10.f6121z
            q0.I r10 = r10.f6197s
            D1.i.b(r10)
            q0.E r10 = r10.f6146s
            r10.getClass()
            r10 = 1
            int r9 = r9 + r10
            if (r9 < r8) goto L19b
        L1af:
            q0.t r6 = r3.O()
            q0.s r6 = r6.f6345N
            q0.K r4 = (q0.K) r4
            if (r6 == 0) goto L1e3
            boolean r6 = r6.f6208k
            q0.D r8 = r4.f6179a
            java.util.List r8 = r8.n()
            I.a r8 = (I.a) r8
            I.d r9 = r8.f1747d
            int r9 = r9.f1755f
            r10 = r1
        L1c8:
            if (r10 >= r9) goto L1e3
            java.lang.Object r11 = r8.get(r10)
            q0.D r11 = (q0.C0743D) r11
            G.t r11 = r11.f6120y
            java.lang.Object r11 = r11.f1559d
            q0.Z r11 = (q0.Z) r11
            q0.O r11 = r11.G0()
            if (r11 != 0) goto L1de
        L1dc:
            r11 = 1
            goto L1e1
        L1de:
            r11.f6208k = r6
            goto L1dc
        L1e1:
            int r10 = r10 + r11
            goto L1c8
        L1e3:
            q0.s r5 = (q0.C0766s) r5
            o0.F r5 = r5.r0()
            r5.j()
            q0.t r3 = r3.O()
            q0.s r3 = r3.f6345N
            if (r3 == 0) goto L21c
            q0.D r3 = r4.f6179a
            java.util.List r3 = r3.n()
            I.a r3 = (I.a) r3
            I.d r4 = r3.f1747d
            int r4 = r4.f1755f
            r5 = r1
        L201:
            if (r5 >= r4) goto L21c
            java.lang.Object r6 = r3.get(r5)
            q0.D r6 = (q0.C0743D) r6
            G.t r6 = r6.f6120y
            java.lang.Object r6 = r6.f1559d
            q0.Z r6 = (q0.Z) r6
            q0.O r6 = r6.G0()
            if (r6 != 0) goto L217
        L215:
            r6 = 1
            goto L21a
        L217:
            r6.f6208k = r1
            goto L215
        L21a:
            int r5 = r5 + r6
            goto L201
        L21c:
            q0.D r0 = r0.f6179a
            I.d r3 = r0.v()
            int r4 = r3.f1755f
            if (r4 <= 0) goto L243
            java.lang.Object[] r3 = r3.f1753d
            r5 = r1
        L229:
            r6 = r3[r5]
            q0.D r6 = (q0.C0743D) r6
            q0.K r6 = r6.f6121z
            q0.I r6 = r6.f6197s
            D1.i.b(r6)
            int r8 = r6.f6137j
            int r9 = r6.f6138k
            if (r8 == r9) goto L23f
            if (r9 != r7) goto L23f
            r6.l0()
        L23f:
            r6 = 1
            int r5 = r5 + r6
            if (r5 < r4) goto L229
        L243:
            I.d r0 = r0.v()
            int r3 = r0.f1755f
            if (r3 <= 0) goto L264
            java.lang.Object[] r0 = r0.f1753d
            r4 = r1
        L24e:
            r5 = r0[r4]
            q0.D r5 = (q0.C0743D) r5
            q0.K r5 = r5.f6121z
            q0.I r5 = r5.f6197s
            D1.i.b(r5)
            q0.E r5 = r5.f6146s
            r5.getClass()
            r5.f6124c = r1
            r5 = 1
            int r4 = r4 + r5
            if (r4 < r3) goto L24e
        L264:
            return r2
        L265:
            p.k r3 = (p.C0653k) r3
            k0.h r0 = r3.f5789u
        L269:
            I.d r6 = r0.f4442a
            boolean r6 = r6.l()
            if (r6 == 0) goto L2af
            I.d r6 = r0.f4442a
            boolean r7 = r6.k()
            if (r7 != 0) goto L2a7
            int r7 = r6.f1755f
            r8 = 1
            int r7 = r7 - r8
            java.lang.Object[] r8 = r6.f1753d
            r7 = r8[r7]
            p.h r7 = (p.C0647h) r7
            u.e r7 = r7.f5763a
            java.lang.Object r7 = r7.invoke()
            Y.e r7 = (Y.e) r7
            if (r7 != 0) goto L28f
            r7 = 1
            goto L295
        L28f:
            long r8 = r3.f5793y
            boolean r7 = r3.y0(r7, r8)
        L295:
            if (r7 == 0) goto L2af
            int r7 = r6.f1755f
            r8 = 1
            int r7 = r7 - r8
            java.lang.Object r6 = r6.n(r7)
            p.h r6 = (p.C0647h) r6
            M1.f r6 = r6.f5764b
            r6.r(r2)
            goto L269
        L2a7:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "MutableVector is empty."
            r0.<init>(r1)
            throw r0
        L2af:
            boolean r0 = r3.f5792x
            if (r0 == 0) goto L2c8
            Y.e r0 = r3.x0()
            if (r0 == 0) goto L2c3
            long r6 = r3.f5793y
            boolean r0 = r3.y0(r0, r6)
            r6 = 1
            if (r0 != r6) goto L2c3
            goto L2c4
        L2c3:
            r6 = r1
        L2c4:
            if (r6 == 0) goto L2c8
            r3.f5792x = r1
        L2c8:
            p.d r4 = (p.InterfaceC0639d) r4
            float r0 = p.C0653k.w0(r3, r4)
            p.Y0 r5 = (p.Y0) r5
            r5.f5724e = r0
            return r2
        L2d3:
            n.p r5 = (n.C0496p) r5
            Z.O r0 = r5.f5086t
            q0.F r4 = (q0.C0745F) r4
            b0.b r1 = r4.f6130d
            long r5 = r1.g()
            L0.k r1 = r4.getLayoutDirection()
            Z.H r0 = r0.b(r5, r1, r4)
            D1.t r3 = (D1.t) r3
            r3.f943d = r0
            return r2
    }
}
