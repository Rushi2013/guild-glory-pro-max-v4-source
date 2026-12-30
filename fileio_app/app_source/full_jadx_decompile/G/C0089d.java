package G;
/* renamed from: G.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0089d {

    /* renamed from: a  reason: collision with root package name */
    public static final G.C0090d0 f1440a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final G.C0090d0 f1441b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final G.C0090d0 f1442c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final G.C0090d0 f1443d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final G.C0090d0 f1444e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final A0.v f1445f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final java.lang.Object f1446g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final G.I f1447h = null;

    static {
            G.d0 r0 = new G.d0
            java.lang.String r1 = "provider"
            r0.<init>(r1)
            G.C0089d.f1440a = r0
            G.d0 r0 = new G.d0
            r0.<init>(r1)
            G.C0089d.f1441b = r0
            G.d0 r0 = new G.d0
            java.lang.String r1 = "compositionLocalMap"
            r0.<init>(r1)
            G.C0089d.f1442c = r0
            G.d0 r0 = new G.d0
            java.lang.String r1 = "providers"
            r0.<init>(r1)
            G.C0089d.f1443d = r0
            G.d0 r0 = new G.d0
            java.lang.String r1 = "reference"
            r0.<init>(r1)
            G.C0089d.f1444e = r0
            A0.v r0 = new A0.v
            r1 = 1
            r0.<init>(r1)
            G.C0089d.f1445f = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            G.C0089d.f1446g = r0
            G.I r0 = new G.I
            r0.<init>()
            G.C0089d.f1447h = r0
            return
    }

    public static final I.d A() {
            F0.n r0 = G.N0.f1389b
            java.lang.Object r1 = r0.g()
            I.d r1 = (I.d) r1
            if (r1 != 0) goto L15
            I.d r1 = new I.d
            r2 = 0
            G.o[] r2 = new G.C0111o[r2]
            r1.<init>(r2)
            r0.v(r1)
        L15:
            return r1
    }

    public static final G.F B(kotlin.jvm.functions.Function0 r2) {
            F0.n r0 = G.N0.f1388a
            G.F r0 = new G.F
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public static final int C(int r4, java.util.ArrayList r5) {
            int r0 = r5.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L24
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r5.get(r2)
            G.O r3 = (G.O) r3
            int r3 = r3.f1391b
            int r3 = D1.i.f(r3, r4)
            if (r3 >= 0) goto L1e
            int r1 = r2 + 1
            goto L7
        L1e:
            if (r3 <= 0) goto L23
            int r0 = r2 + (-1)
            goto L7
        L23:
            return r2
        L24:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static final int D(G.C0113p r0) {
            int r0 = r0.f1510P
            return r0
    }

    public static final G.X E(v1.i r1) {
            G.W r0 = G.W.f1425e
            v1.g r1 = r1.j(r0)
            G.X r1 = (G.X) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."
            r1.<init>(r0)
            throw r1
    }

    public static final void F(G.C0113p r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>"
            D1.i.c(r2, r0)
            r0 = 2
            D1.w.d(r0, r2)
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.invoke(r1, r0)
            return
    }

    public static java.util.List G(G.H0 r21, int r22, G.H0 r23, boolean r24, boolean r25, boolean r26) {
            r0 = r21
            r1 = r22
            r2 = r23
            int r3 = r21.q(r22)
            int r4 = r1 + r3
            int[] r5 = r0.f1349b
            int r6 = r21.p(r22)
            int r5 = r0.f(r5, r6)
            int[] r6 = r0.f1349b
            int r7 = r0.p(r4)
            int r6 = r0.f(r6, r7)
            int r7 = r6 - r5
            r8 = 1
            if (r1 < 0) goto L37
            int[] r10 = r0.f1349b
            int r11 = r21.p(r22)
            int r11 = r11 * 5
            int r11 = r11 + r8
            r10 = r10[r11]
            r11 = 201326592(0xc000000, float:9.8607613E-32)
            r10 = r10 & r11
            if (r10 == 0) goto L37
            r10 = r8
            goto L38
        L37:
            r10 = 0
        L38:
            r2.r(r3)
            int r11 = r2.f1367t
            r2.s(r7, r11)
            int r11 = r0.f1354g
            if (r11 >= r4) goto L47
            r0.u(r4)
        L47:
            int r11 = r0.f1358k
            if (r11 >= r6) goto L4e
            r0.v(r6, r4)
        L4e:
            int[] r11 = r2.f1349b
            int r12 = r2.f1367t
            int[] r13 = r0.f1349b
            int r14 = r12 * 5
            int r15 = r1 * 5
            int r9 = r4 * 5
            s1.k.s0(r13, r11, r14, r15, r9)
            java.lang.Object[] r9 = r2.f1350c
            int r13 = r2.f1356i
            java.lang.Object[] r15 = r0.f1350c
            s1.k.t0(r15, r9, r13, r5, r6)
            int r6 = r2.f1369v
            int r14 = r14 + 2
            r11[r14] = r6
            int r14 = r12 - r1
            int r15 = r12 + r3
            int r16 = r2.f(r11, r12)
            int r16 = r13 - r16
            int r8 = r2.f1360m
            r17 = r8
            int r8 = r2.f1359l
            int r9 = r9.length
            r18 = r10
            r10 = r17
            r17 = r13
            r13 = r12
        L84:
            if (r13 >= r15) goto Lb9
            if (r13 == r12) goto L92
            int r19 = r13 * 5
            int r19 = r19 + 2
            r20 = r11[r19]
            int r20 = r20 + r14
            r11[r19] = r20
        L92:
            int r19 = r2.f(r11, r13)
            r20 = r15
            int r15 = r19 + r16
            if (r10 >= r13) goto La0
            r19 = r12
            r12 = 0
            goto La4
        La0:
            r19 = r12
            int r12 = r2.f1358k
        La4:
            int r12 = G.H0.h(r15, r12, r8, r9)
            int r15 = r13 * 5
            int r15 = r15 + 4
            r11[r15] = r12
            if (r13 != r10) goto Lb2
            int r10 = r10 + 1
        Lb2:
            int r13 = r13 + 1
            r12 = r19
            r15 = r20
            goto L84
        Lb9:
            r19 = r12
            r20 = r15
            r2.f1360m = r10
            java.util.ArrayList r8 = r0.f1351d
            int r9 = r21.n()
            int r8 = n(r8, r1, r9)
            java.util.ArrayList r9 = r0.f1351d
            int r10 = r21.n()
            int r4 = n(r9, r4, r10)
            if (r8 >= r4) goto L10b
            java.util.ArrayList r9 = r0.f1351d
            java.util.ArrayList r10 = new java.util.ArrayList
            int r12 = r4 - r8
            r10.<init>(r12)
            r12 = r8
        Ldf:
            if (r12 >= r4) goto Lf2
            java.lang.Object r13 = r9.get(r12)
            G.c r13 = (G.C0087c) r13
            int r15 = r13.f1439a
            int r15 = r15 + r14
            r13.f1439a = r15
            r10.add(r13)
            int r12 = r12 + 1
            goto Ldf
        Lf2:
            java.util.ArrayList r12 = r2.f1351d
            int r13 = r2.f1367t
            int r14 = r23.n()
            int r12 = n(r12, r13, r14)
            java.util.ArrayList r13 = r2.f1351d
            r13.addAll(r12, r10)
            java.util.List r4 = r9.subList(r8, r4)
            r4.clear()
            goto L10d
        L10b:
            s1.t r10 = s1.t.f7169d
        L10d:
            boolean r4 = r10.isEmpty()
            if (r4 != 0) goto L131
            java.util.HashMap r4 = r0.f1352e
            java.util.HashMap r8 = r2.f1352e
            if (r4 == 0) goto L131
            if (r8 == 0) goto L131
            int r8 = r10.size()
            r9 = 0
        L120:
            if (r9 >= r8) goto L131
            java.lang.Object r12 = r10.get(r9)
            G.c r12 = (G.C0087c) r12
            java.lang.Object r12 = r4.get(r12)
            G.M r12 = (G.M) r12
            int r9 = r9 + 1
            goto L120
        L131:
            int r4 = r2.f1369v
            r2.G(r6)
            int[] r4 = r0.f1349b
            int r4 = r0.x(r4, r1)
            if (r26 != 0) goto L141
            r3 = 1
            r9 = 0
            goto L17a
        L141:
            if (r24 == 0) goto L171
            if (r4 < 0) goto L147
            r9 = 1
            goto L148
        L147:
            r9 = 0
        L148:
            if (r9 == 0) goto L156
            r21.H()
            int r3 = r0.f1367t
            int r4 = r4 - r3
            r0.a(r4)
            r21.H()
        L156:
            int r3 = r0.f1367t
            int r1 = r1 - r3
            r0.a(r1)
            boolean r1 = r21.A()
            if (r9 == 0) goto L16e
            r21.D()
            r21.i()
            r21.D()
            r21.i()
        L16e:
            r9 = r1
            r3 = 1
            goto L17a
        L171:
            boolean r9 = r0.B(r1, r3)
            r3 = 1
            int r1 = r1 - r3
            r0.C(r5, r7, r1)
        L17a:
            if (r9 != 0) goto L19f
            int r0 = r2.f1362o
            r1 = r19
            boolean r4 = m(r11, r1)
            if (r4 == 0) goto L188
            r8 = r3
            goto L18c
        L188:
            int r8 = o(r11, r1)
        L18c:
            int r0 = r0 + r8
            r2.f1362o = r0
            if (r25 == 0) goto L199
            r12 = r20
            r2.f1367t = r12
            int r13 = r17 + r7
            r2.f1356i = r13
        L199:
            if (r18 == 0) goto L19e
            r2.L(r6)
        L19e:
            return r10
        L19f:
            java.lang.String r0 = "Unexpectedly removed anchors"
            u(r0)
            r0 = 0
            throw r0
    }

    public static final G.C0094f0 H(float r1) {
            int r0 = G.AbstractC0085b.f1437b
            G.f0 r0 = new G.f0
            r0.<init>(r1)
            return r0
    }

    public static final G.C0096g0 I(int r1) {
            int r0 = G.AbstractC0085b.f1437b
            G.g0 r0 = new G.g0
            r0.<init>(r1)
            return r0
    }

    public static final G.C0102j0 J(java.lang.Object r1, G.M0 r2) {
            int r0 = G.AbstractC0085b.f1437b
            G.j0 r0 = new G.j0
            r0.<init>(r1, r2)
            return r0
    }

    public static final java.lang.Object K(G.InterfaceC0110n0 r1, G.AbstractC0114p0 r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            D1.i.c(r2, r0)
            O.r r1 = (O.r) r1
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto L11
            G.V0 r0 = r2.b()
        L11:
            G.V0 r0 = (G.V0) r0
            java.lang.Object r1 = r0.a(r1)
            return r1
    }

    public static final G.C0109n L(G.C0113p r8) {
            G.d0 r0 = G.C0089d.f1444e
            r1 = 206(0xce, float:2.89E-43)
            r8.S(r1, r0)
            boolean r0 = r8.f1509O
            if (r0 == 0) goto L34
            G.H0 r0 = r8.f1502H
            int r1 = r0.f1369v
            int r2 = r0.p(r1)
            int[] r3 = r0.f1349b
            int r4 = r2 * 5
            int r4 = r4 + 1
            r5 = r3[r4]
            r6 = 134217728(0x8000000, float:3.85186E-34)
            r7 = r5 & r6
            if (r7 == 0) goto L22
            goto L34
        L22:
            r5 = r5 | r6
            r3[r4] = r5
            boolean r2 = h(r3, r2)
            if (r2 != 0) goto L34
            int[] r2 = r0.f1349b
            int r1 = r0.x(r2, r1)
            r0.L(r1)
        L34:
            java.lang.Object r0 = r8.D()
            boolean r1 = r0 instanceof G.C0107m
            if (r1 == 0) goto L3f
            G.m r0 = (G.C0107m) r0
            goto L40
        L3f:
            r0 = 0
        L40:
            if (r0 != 0) goto L5b
            G.m r0 = new G.m
            G.n r7 = new G.n
            int r3 = r8.f1510P
            boolean r4 = r8.f1526p
            boolean r5 = r8.B
            G.u r1 = r8.f1517g
            G.x r6 = r1.f1587s
            r1 = r7
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r0.<init>(r7)
            r8.f0(r0)
        L5b:
            G.n0 r1 = r8.m()
            G.n r0 = r0.f1478d
            G.j0 r2 = r0.f1490f
            r2.setValue(r1)
            r1 = 0
            r8.p(r1)
            return r0
    }

    public static final G.InterfaceC0088c0 M(java.lang.Object r2, G.C0113p r3) {
            java.lang.Object r0 = r3.K()
            G.W r1 = G.C0105l.f1474a
            if (r0 != r1) goto L11
            G.W r0 = G.W.f1429i
            G.j0 r0 = J(r2, r0)
            r3.e0(r0)
        L11:
            G.c0 r0 = (G.InterfaceC0088c0) r0
            r0.setValue(r2)
            return r0
    }

    public static final void N(G.H0 r9, G.C0120t r10) {
            int r0 = r9.f1367t
            int r0 = r9.p(r0)
            int[] r1 = r9.f1349b
            int r0 = r9.f(r1, r0)
            int[] r1 = r9.f1349b
            int r2 = r9.f1367t
            int r3 = r9.q(r2)
            int r3 = r3 + r2
            int r2 = r9.p(r3)
            int r1 = r9.f(r1, r2)
        L1d:
            if (r0 >= r1) goto L8f
            java.lang.Object[] r2 = r9.f1350c
            int r3 = r9.g(r0)
            r2 = r2[r3]
            boolean r3 = r2 instanceof G.InterfaceC0101j
            r4 = -1
            if (r3 == 0) goto L4e
            int r3 = r9.o()
            int r3 = r3 - r0
            r5 = r2
            G.j r5 = (G.InterfaceC0101j) r5
            java.lang.Object r6 = r10.f1562g
            j.C r6 = (j.C) r6
            if (r6 != 0) goto L43
            int r6 = j.G.f4244a
            j.C r6 = new j.C
            r6.<init>()
            r10.f1562g = r6
        L43:
            int r7 = r6.d(r5)
            java.lang.Object[] r6 = r6.f4237b
            r6[r7] = r5
            r10.h(r5, r3, r4, r4)
        L4e:
            boolean r3 = r2 instanceof G.B0
            if (r3 == 0) goto L83
            int r3 = r9.o()
            int r3 = r3 - r0
            r5 = r2
            G.B0 r5 = (G.B0) r5
            G.c r6 = r5.f1301b
            if (r6 == 0) goto L7d
            boolean r7 = r6.a()
            if (r7 == 0) goto L7d
            int r4 = r9.c(r6)
            int r6 = r9.o()
            int[] r7 = r9.f1349b
            int r8 = r9.q(r4)
            int r8 = r8 + r4
            int r8 = r9.p(r8)
            int r7 = r9.f(r7, r8)
            int r6 = r6 - r7
            goto L7e
        L7d:
            r6 = r4
        L7e:
            G.A0 r5 = r5.f1300a
            r10.h(r5, r3, r4, r6)
        L83:
            boolean r3 = r2 instanceof G.C0119s0
            if (r3 == 0) goto L8c
            G.s0 r2 = (G.C0119s0) r2
            r2.d()
        L8c:
            int r0 = r0 + 1
            goto L1d
        L8f:
            r9.A()
            return
    }

    public static final void O(boolean r0) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.String r0 = "Check failed"
            u(r0)
            r0 = 0
            throw r0
    }

    public static final int P(java.util.ArrayList r4, int r5, int r6) {
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L27
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            G.c r3 = (G.C0087c) r3
            int r3 = r3.f1439a
            if (r3 >= 0) goto L18
            int r3 = r3 + r6
        L18:
            int r3 = D1.i.f(r3, r5)
            if (r3 >= 0) goto L21
            int r1 = r2 + 1
            goto L7
        L21:
            if (r3 <= 0) goto L26
            int r0 = r2 + (-1)
            goto L7
        L26:
            return r2
        L27:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static final void Q(G.C0113p r1, java.lang.Object r2, kotlin.jvm.functions.Function2 r3) {
            boolean r0 = r1.f1509O
            if (r0 != 0) goto Le
            java.lang.Object r0 = r1.K()
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L14
        Le:
            r1.e0(r2)
            r1.b(r2, r3)
        L14:
            return
    }

    public static final void R(java.lang.String r1) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
    }

    public static final void S(java.lang.String r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static final int T(int r3) {
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            r0 = r0 & r3
            r1 = 613566756(0x24924924, float:6.344131E-17)
            r1 = r1 & r3
            r2 = -920350135(0xffffffffc9249249, float:-674084.56)
            r3 = r3 & r2
            int r2 = r1 >> 1
            r2 = r2 | r0
            r3 = r3 | r2
            int r0 = r0 << 1
            r0 = r0 & r1
            r3 = r3 | r0
            return r3
    }

    public static final O.r U(G.C0116q0[] r6, G.InterfaceC0110n0 r7, G.InterfaceC0110n0 r8) {
            O.r r0 = O.r.f2269g
            O.q r1 = new O.q
            r1.<init>(r0)
            int r0 = r6.length
            r2 = 0
        L9:
            if (r2 >= r0) goto L2f
            r3 = r6[r2]
            G.p0 r4 = r3.f1538a
            boolean r5 = r3.f1543f
            if (r5 != 0) goto L1c
            r5 = r7
            O.r r5 = (O.r) r5
            boolean r5 = r5.containsKey(r4)
            if (r5 != 0) goto L2c
        L1c:
            r5 = r8
            O.r r5 = (O.r) r5
            java.lang.Object r5 = r5.get(r4)
            G.V0 r5 = (G.V0) r5
            G.V0 r3 = r4.c(r3, r5)
            r1.put(r4, r3)
        L2c:
            int r2 = r2 + 1
            goto L9
        L2f:
            O.r r6 = r1.a()
            return r6
    }

    public static final void a(G.C0116q0 r10, O.o r11, G.C0113p r12, int r13) {
            r0 = -1350970552(0xffffffffaf79d348, float:-2.272148E-10)
            r12.W(r0)
            G.n0 r0 = r12.m()
            G.d0 r1 = G.C0089d.f1441b
            r2 = 201(0xc9, float:2.82E-43)
            r12.S(r2, r1)
            java.lang.Object r1 = r12.K()
            G.W r2 = G.C0105l.f1474a
            boolean r2 = D1.i.a(r1, r2)
            r3 = 0
            if (r2 == 0) goto L20
            r1 = r3
            goto L27
        L20:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"
            D1.i.c(r1, r2)
            G.V0 r1 = (G.V0) r1
        L27:
            G.p0 r2 = r10.f1538a
            G.V0 r4 = r2.c(r10, r1)
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L36
            r12.e0(r4)
        L36:
            boolean r5 = r12.f1509O
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L6e
            boolean r1 = r10.f1543f
            if (r1 != 0) goto L49
            r1 = r0
            O.r r1 = (O.r) r1
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L6a
        L49:
            O.r r0 = (O.r) r0
            r0.getClass()
            int r1 = r2.hashCode()
            L.n r5 = r0.f1871d
            L.m r1 = r5.u(r1, r7, r2, r4)
            if (r1 != 0) goto L5b
            goto L6a
        L5b:
            O.r r2 = new O.r
            java.lang.Object r4 = r1.f1890c
            L.n r4 = (L.n) r4
            int r0 = r0.f1872e
            int r1 = r1.f1889b
            int r0 = r0 + r1
            r2.<init>(r4, r0)
            r0 = r2
        L6a:
            r12.f1503I = r6
        L6c:
            r1 = r7
            goto Lbf
        L6e:
            G.E0 r5 = r12.f1500F
            int r8 = r5.f1322g
            int[] r9 = r5.f1317b
            java.lang.Object r5 = r5.b(r9, r8)
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            D1.i.c(r5, r8)
            G.n0 r5 = (G.InterfaceC0110n0) r5
            boolean r8 = r12.B()
            if (r8 == 0) goto L87
            if (r1 != 0) goto L95
        L87:
            boolean r1 = r10.f1543f
            if (r1 != 0) goto L97
            r1 = r0
            O.r r1 = (O.r) r1
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L95
            goto L97
        L95:
            r0 = r5
            goto Lb8
        L97:
            O.r r0 = (O.r) r0
            r0.getClass()
            int r1 = r2.hashCode()
            L.n r8 = r0.f1871d
            L.m r1 = r8.u(r1, r7, r2, r4)
            if (r1 != 0) goto La9
            goto Lb8
        La9:
            O.r r2 = new O.r
            java.lang.Object r4 = r1.f1890c
            L.n r4 = (L.n) r4
            int r0 = r0.f1872e
            int r1 = r1.f1889b
            int r0 = r0 + r1
            r2.<init>(r4, r0)
            r0 = r2
        Lb8:
            boolean r1 = r12.f1534x
            if (r1 != 0) goto Lbe
            if (r5 == r0) goto L6c
        Lbe:
            r1 = r6
        Lbf:
            if (r1 == 0) goto Lc8
            boolean r2 = r12.f1509O
            if (r2 != 0) goto Lc8
            r12.I(r0)
        Lc8:
            boolean r2 = r12.f1532v
            G.N r4 = r12.f1533w
            r4.b(r2)
            r12.f1532v = r1
            r12.f1504J = r0
            G.d0 r1 = G.C0089d.f1442c
            r2 = 202(0xca, float:2.83E-43)
            r12.Q(r2, r7, r1, r0)
            int r0 = r13 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r12, r0)
            r12.p(r7)
            r12.p(r7)
            int r0 = r4.a()
            if (r0 == 0) goto Lf2
            goto Lf3
        Lf2:
            r6 = r7
        Lf3:
            r12.f1532v = r6
            r12.f1504J = r3
            G.s0 r12 = r12.t()
            if (r12 == 0) goto L105
            D.A0 r0 = new D.A0
            r1 = 2
            r0.<init>(r13, r1, r10, r11)
            r12.f1552d = r0
        L105:
            return
    }

    public static final void b(G.C0116q0[] r7, O.o r8, G.C0113p r9, int r10) {
            r0 = -1390796515(0xffffffffad1a211d, float:-8.761239E-12)
            r9.W(r0)
            G.n0 r0 = r9.m()
            G.d0 r1 = G.C0089d.f1441b
            r2 = 201(0xc9, float:2.82E-43)
            r9.S(r2, r1)
            boolean r1 = r9.f1509O
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L25
            O.r r1 = O.r.f2269g
            O.r r1 = U(r7, r0, r1)
            O.r r0 = r9.d0(r0, r1)
            r9.f1503I = r2
        L23:
            r1 = r3
            goto L72
        L25:
            G.E0 r1 = r9.f1500F
            int r4 = r1.f1322g
            java.lang.Object r1 = r1.g(r4, r3)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            D1.i.c(r1, r4)
            G.n0 r1 = (G.InterfaceC0110n0) r1
            G.E0 r5 = r9.f1500F
            int r6 = r5.f1322g
            java.lang.Object r5 = r5.g(r6, r2)
            D1.i.c(r5, r4)
            G.n0 r5 = (G.InterfaceC0110n0) r5
            O.r r4 = U(r7, r0, r5)
            boolean r6 = r9.B()
            if (r6 == 0) goto L63
            boolean r6 = r9.f1534x
            if (r6 != 0) goto L63
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L56
            goto L63
        L56:
            int r0 = r9.f1521k
            G.E0 r4 = r9.f1500F
            int r4 = r4.l()
            int r4 = r4 + r0
            r9.f1521k = r4
            r0 = r1
            goto L23
        L63:
            O.r r0 = r9.d0(r0, r4)
            boolean r4 = r9.f1534x
            if (r4 != 0) goto L71
            boolean r1 = D1.i.a(r0, r1)
            if (r1 != 0) goto L23
        L71:
            r1 = r2
        L72:
            if (r1 == 0) goto L7b
            boolean r4 = r9.f1509O
            if (r4 != 0) goto L7b
            r9.I(r0)
        L7b:
            boolean r4 = r9.f1532v
            G.N r5 = r9.f1533w
            r5.b(r4)
            r9.f1532v = r1
            r9.f1504J = r0
            G.d0 r1 = G.C0089d.f1442c
            r4 = 202(0xca, float:2.83E-43)
            r9.Q(r4, r3, r1, r0)
            int r0 = r10 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r9, r0)
            r9.p(r3)
            r9.p(r3)
            int r0 = r5.a()
            if (r0 == 0) goto La5
            goto La6
        La5:
            r2 = r3
        La6:
            r9.f1532v = r2
            r0 = 0
            r9.f1504J = r0
            G.s0 r9 = r9.t()
            if (r9 == 0) goto Lb9
            D.A0 r0 = new D.A0
            r1 = 1
            r0.<init>(r10, r1, r7, r8)
            r9.f1552d = r0
        Lb9:
            return
    }

    public static final void c(java.lang.Object r0, java.lang.Object r1, kotlin.jvm.functions.Function1 r2, G.C0113p r3) {
            boolean r0 = r3.f(r0)
            boolean r1 = r3.f(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r3.K()
            if (r0 != 0) goto L13
            G.W r0 = G.C0105l.f1474a
            if (r1 != r0) goto L1b
        L13:
            G.G r1 = new G.G
            r1.<init>(r2)
            r3.e0(r1)
        L1b:
            G.G r1 = (G.G) r1
            return
    }

    public static final void d(java.lang.Object r1, kotlin.jvm.functions.Function1 r2, G.C0113p r3) {
            boolean r1 = r3.f(r1)
            java.lang.Object r0 = r3.K()
            if (r1 != 0) goto Le
            G.W r1 = G.C0105l.f1474a
            if (r0 != r1) goto L16
        Le:
            G.G r0 = new G.G
            r0.<init>(r2)
            r3.e0(r0)
        L16:
            G.G r0 = (G.G) r0
            return
    }

    public static final void e(G.C0113p r2, java.lang.Object r3, kotlin.jvm.functions.Function2 r4) {
            G.r r0 = r2.f1512b
            v1.i r0 = r0.h()
            boolean r3 = r2.f(r3)
            java.lang.Object r1 = r2.K()
            if (r3 != 0) goto L14
            G.W r3 = G.C0105l.f1474a
            if (r1 != r3) goto L1c
        L14:
            G.T r1 = new G.T
            r1.<init>(r0, r4)
            r2.e0(r1)
        L1c:
            G.T r1 = (G.T) r1
            return
    }

    public static final void f(java.lang.Object r1, java.lang.Object r2, kotlin.jvm.functions.Function2 r3, G.C0113p r4) {
            G.r r0 = r4.f1512b
            v1.i r0 = r0.h()
            boolean r1 = r4.f(r1)
            boolean r2 = r4.f(r2)
            r1 = r1 | r2
            java.lang.Object r2 = r4.K()
            if (r1 != 0) goto L19
            G.W r1 = G.C0105l.f1474a
            if (r2 != r1) goto L21
        L19:
            G.T r2 = new G.T
            r2.<init>(r0, r3)
            r4.e0(r2)
        L21:
            G.T r2 = (G.T) r2
            return
    }

    public static final void g(kotlin.jvm.functions.Function0 r11, G.C0113p r12) {
            H.b r12 = r12.f1506L
            H.a r12 = r12.f1674b
            r12.getClass()
            H.v r0 = H.v.f1709c
            H.D r12 = r12.f1672i
            r12.W(r0)
            r1 = 0
            F1.a.e0(r12, r1, r11)
            int r11 = r12.f1670o
            int r2 = r0.f1662a
            int r3 = H.D.P(r12, r2)
            int r4 = r0.f1663b
            if (r11 != r3) goto L27
            int r11 = r12.f1671p
            int r3 = H.D.P(r12, r4)
            if (r11 != r3) goto L27
            return
        L27:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r3 = r1
            r5 = r3
        L2e:
            r6 = 1
            java.lang.String r7 = ", "
            if (r3 >= r2) goto L4a
            int r6 = r6 << r3
            int r8 = r12.f1670o
            r6 = r6 & r8
            if (r6 == 0) goto L47
            if (r5 <= 0) goto L3e
            r11.append(r7)
        L3e:
            java.lang.String r6 = r0.b(r3)
            r11.append(r6)
            int r5 = r5 + 1
        L47:
            int r3 = r3 + 1
            goto L2e
        L4a:
            java.lang.String r11 = r11.toString()
            java.lang.String r2 = "StringBuilder().apply(builderAction).toString()"
            java.lang.StringBuilder r3 = A.AbstractC0016m.i(r11, r2)
            r8 = r1
        L55:
            if (r1 >= r4) goto L6f
            int r9 = r6 << r1
            int r10 = r12.f1671p
            r9 = r9 & r10
            if (r9 == 0) goto L6c
            if (r5 <= 0) goto L63
            r3.append(r7)
        L63:
            java.lang.String r9 = r0.c(r1)
            r3.append(r9)
            int r8 = r8 + 1
        L6c:
            int r1 = r1 + 1
            goto L55
        L6f:
            java.lang.String r12 = r3.toString()
            D1.i.d(r12, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ". Not all arguments were provided. Missing "
            r1.append(r0)
            java.lang.String r0 = " int arguments ("
            java.lang.String r2 = ") and "
            A.AbstractC0016m.n(r1, r5, r0, r11, r2)
            java.lang.String r11 = " object arguments ("
            java.lang.String r0 = ")."
            A.AbstractC0016m.o(r1, r8, r11, r12, r0)
            r11 = 0
            throw r11
    }

    public static final boolean h(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public static final int i(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 4
            r0 = r0[r1]
            return r0
    }

    public static final int j(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 3
            r0 = r0[r1]
            return r0
    }

    public static final boolean k(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public static final boolean l(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public static final boolean m(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public static final int n(java.util.ArrayList r0, int r1, int r2) {
            int r0 = P(r0, r1, r2)
            if (r0 < 0) goto L7
            goto La
        L7:
            int r0 = r0 + 1
            int r0 = -r0
        La:
            return r0
    }

    public static final int o(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 1
            r0 = r0[r1]
            r1 = 67108863(0x3ffffff, float:1.5046327E-36)
            r0 = r0 & r1
            return r0
    }

    public static final int p(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 2
            r0 = r0[r1]
            return r0
    }

    public static final void q(java.util.ArrayList r1, int r2, int r3) {
            int r2 = C(r2, r1)
            if (r2 >= 0) goto L9
            int r2 = r2 + 1
            int r2 = -r2
        L9:
            int r0 = r1.size()
            if (r2 >= r0) goto L1d
            java.lang.Object r0 = r1.get(r2)
            G.O r0 = (G.O) r0
            int r0 = r0.f1391b
            if (r0 >= r3) goto L1d
            r1.remove(r2)
            goto L9
        L1d:
            return
    }

    public static final int r(int[] r1, int r2) {
            int r2 = r2 * 5
            int r0 = r2 + 4
            r0 = r1[r0]
            int r2 = r2 + 1
            r1 = r1[r2]
            int r1 = r1 >> 28
            int r1 = w(r1)
            int r1 = r1 + r0
            return r1
    }

    public static final void s(int[] r1, int r2, int r3) {
            if (r3 < 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            O(r0)
            int r2 = r2 * 5
            int r2 = r2 + 3
            r1[r2] = r3
            return
    }

    public static final void t(int[] r2, int r3, int r4) {
            r0 = 1
            if (r4 < 0) goto La
            r1 = 67108863(0x3ffffff, float:1.5046327E-36)
            if (r4 >= r1) goto La
            r1 = r0
            goto Lb
        La:
            r1 = 0
        Lb:
            O(r1)
            int r3 = r3 * 5
            int r3 = r3 + r0
            r0 = r2[r3]
            r1 = -67108864(0xfffffffffc000000, float:-2.658456E36)
            r0 = r0 & r1
            r4 = r4 | r0
            r2[r3] = r4
            return
    }

    public static final void u(java.lang.String r3) {
            G.k r0 = new G.k
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "). Please report to Google or use https://goo.gle/compose-feedback"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void v(java.lang.String r3) {
            G.k r0 = new G.k
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "). Please report to Google or use https://goo.gle/compose-feedback"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final int w(int r2) {
            r0 = 1
            r1 = 2
            switch(r2) {
                case 0: goto L9;
                case 1: goto La;
                case 2: goto La;
                case 3: goto L7;
                case 4: goto La;
                case 5: goto L7;
                case 6: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 3
            goto La
        L7:
            r0 = r1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public static final R1.d x(G.C0113p r3) {
            v1.j r0 = v1.j.f7354d
            M1.t r1 = M1.C0153t.f2034e
            G.r r3 = r3.f1512b
            v1.i r3 = r3.h()
            v1.g r1 = r3.j(r1)
            M1.U r1 = (M1.U) r1
            M1.X r2 = new M1.X
            r2.<init>(r1)
            v1.i r3 = r3.o(r2)
            v1.i r3 = r3.o(r0)
            R1.d r3 = M1.AbstractC0157x.a(r3)
            return r3
    }

    public static final long y() {
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r0 = r0.getId()
            return r0
    }

    public static final void z(G.H0 r17, G.C0120t r18) {
            r0 = r17
            r1 = r18
            int r2 = r0.f1367t
            int r3 = r0.f1368u
        L8:
            if (r2 >= r3) goto Lce
            java.lang.Object r4 = r0.w(r2)
            boolean r5 = r4 instanceof G.InterfaceC0101j
            r6 = -1
            if (r5 == 0) goto L27
            int r5 = r17.o()
            int[] r7 = r0.f1349b
            int r8 = r0.p(r2)
            int r7 = r0.E(r7, r8)
            int r5 = r5 - r7
            G.j r4 = (G.InterfaceC0101j) r4
            r1.h(r4, r5, r6, r6)
        L27:
            int r4 = r0.p(r2)
            int[] r5 = r0.f1349b
            int r4 = r0.E(r5, r4)
            int[] r5 = r0.f1349b
            int r7 = r2 + 1
            int r8 = r0.p(r7)
            int r5 = r0.f(r5, r8)
            r8 = r4
        L3e:
            if (r8 >= r5) goto Lcb
            int r9 = r8 - r4
            java.lang.Object[] r10 = r0.f1350c
            int r11 = r0.g(r8)
            r10 = r10[r11]
            boolean r11 = r10 instanceof G.B0
            java.lang.String r13 = "Slot table is out of sync"
            G.W r14 = G.C0105l.f1474a
            if (r11 == 0) goto La3
            r11 = r10
            G.B0 r11 = (G.B0) r11
            G.A0 r15 = r11.f1300a
            boolean r6 = r15 instanceof G.C0107m
            if (r6 != 0) goto La0
            int r6 = r0.F(r2, r9)
            int r6 = r0.g(r6)
            java.lang.Object[] r12 = r0.f1350c
            r16 = r3
            r3 = r12[r6]
            r12[r6] = r14
            if (r10 != r3) goto L9b
            int r3 = r17.o()
            int r3 = r3 - r9
            G.c r6 = r11.f1301b
            if (r6 == 0) goto L95
            boolean r9 = r6.a()
            if (r9 == 0) goto L95
            int r6 = r0.c(r6)
            int r9 = r17.o()
            int[] r10 = r0.f1349b
            int r11 = r0.q(r6)
            int r11 = r11 + r6
            int r11 = r0.p(r11)
            int r10 = r0.f(r10, r11)
            int r9 = r9 - r10
            goto L97
        L95:
            r6 = -1
            r9 = -1
        L97:
            r1.h(r15, r3, r6, r9)
            goto Lc4
        L9b:
            u(r13)
            r0 = 0
            throw r0
        La0:
            r16 = r3
            goto Lc4
        La3:
            r16 = r3
            boolean r3 = r10 instanceof G.C0119s0
            if (r3 == 0) goto Lc4
            int r3 = r0.F(r2, r9)
            int r3 = r0.g(r3)
            java.lang.Object[] r6 = r0.f1350c
            r9 = r6[r3]
            r6[r3] = r14
            if (r10 != r9) goto Lbf
            G.s0 r10 = (G.C0119s0) r10
            r10.d()
            goto Lc4
        Lbf:
            u(r13)
            r0 = 0
            throw r0
        Lc4:
            int r8 = r8 + 1
            r3 = r16
            r6 = -1
            goto L3e
        Lcb:
            r2 = r7
            goto L8
        Lce:
            return
    }
}
