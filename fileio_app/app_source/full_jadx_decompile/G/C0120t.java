package G;
/* renamed from: G.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0120t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1556a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f1557b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f1558c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f1559d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1560e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f1561f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f1562g;

    /* renamed from: h  reason: collision with root package name */
    public java.lang.Object f1563h;

    /* renamed from: i  reason: collision with root package name */
    public java.lang.Object f1564i;

    public C0120t(j.C0373B r2) {
            r1 = this;
            r0 = 0
            r1.f1556a = r0
            r1.<init>()
            r1.f1557b = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1558c = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1559d = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1560e = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1561f = r2
            j.q r2 = new j.q
            r2.<init>()
            r1.f1563h = r2
            j.q r2 = new j.q
            r2.<init>()
            r1.f1564i = r2
            return
    }

    public C0120t(q0.C0743D r2) {
            r1 = this;
            r0 = 1
            r1.f1556a = r0
            r1.<init>()
            r1.f1557b = r2
            q0.t r0 = new q0.t
            r0.<init>(r2)
            r1.f1558c = r0
            r1.f1559d = r0
            q0.n0 r2 = r0.f6344M
            r1.f1560e = r2
            r1.f1561f = r2
            return
    }

    public static final void a(G.C0120t r1, S.p r2, q0.Z r3) {
            r1.getClass()
            S.p r2 = r2.f2865h
        L5:
            if (r2 == 0) goto L2f
            q0.V r0 = q0.W.f6236a
            if (r2 != r0) goto L22
            java.lang.Object r2 = r1.f1557b
            q0.D r2 = (q0.C0743D) r2
            q0.D r2 = r2.s()
            if (r2 == 0) goto L1c
            G.t r2 = r2.f6120y
            java.lang.Object r2 = r2.f1558c
            q0.t r2 = (q0.C0767t) r2
            goto L1d
        L1c:
            r2 = 0
        L1d:
            r3.f6266q = r2
            r1.f1559d = r3
            goto L2f
        L22:
            int r0 = r2.f2863f
            r0 = r0 & 2
            if (r0 == 0) goto L29
            goto L2f
        L29:
            r2.v0(r3)
            S.p r2 = r2.f2865h
            goto L5
        L2f:
            return
    }

    public static S.p b(S.o r2, S.p r3) {
            boolean r0 = r2 instanceof q0.S
            if (r0 == 0) goto L11
            q0.S r2 = (q0.S) r2
            S.p r2 = r2.k()
            int r0 = q0.a0.g(r2)
            r2.f2863f = r0
            goto L26
        L11:
            q0.c r0 = new q0.c
            r0.<init>()
            int r1 = q0.a0.e(r2)
            r0.f2863f = r1
            r0.f6279q = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r0.f6281s = r2
            r2 = r0
        L26:
            boolean r0 = r2.f2873p
            if (r0 != 0) goto L3a
            r0 = 1
            r2.f2869l = r0
            S.p r0 = r3.f2866i
            if (r0 == 0) goto L35
            r0.f2865h = r2
            r2.f2866i = r0
        L35:
            r3.f2866i = r2
            r2.f2865h = r3
            return r2
        L3a:
            java.lang.String r2 = "A ModifierNodeElement cannot return an already attached node from create() "
            Y.h.I(r2)
            r2 = 0
            throw r2
    }

    public static S.p c(S.p r3) {
            boolean r0 = r3.f2873p
            r1 = 0
            if (r0 == 0) goto L1b
            j.w r2 = q0.a0.f6276a
            if (r0 == 0) goto L15
            r0 = -1
            r2 = 2
            q0.a0.b(r3, r0, r2)
            r3.t0()
            r3.n0()
            goto L1b
        L15:
            java.lang.String r3 = "autoInvalidateRemovedNode called on unattached node"
            Y.h.I(r3)
            throw r1
        L1b:
            S.p r0 = r3.f2866i
            S.p r2 = r3.f2865h
            if (r0 == 0) goto L25
            r0.f2865h = r2
            r3.f2866i = r1
        L25:
            if (r2 == 0) goto L2b
            r2.f2866i = r0
            r3.f2865h = r1
        L2b:
            D1.i.b(r2)
            return r2
    }

    public static void l(S.o r2, S.o r3, S.p r4) {
            boolean r2 = r2 instanceof q0.S
            r0 = 1
            if (r2 == 0) goto L20
            boolean r2 = r3 instanceof q0.S
            if (r2 == 0) goto L20
            q0.S r3 = (q0.S) r3
            q0.V r2 = q0.W.f6236a
            java.lang.String r2 = "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe"
            D1.i.c(r4, r2)
            r3.l(r4)
            boolean r2 = r4.f2873p
            if (r2 == 0) goto L1d
            q0.a0.d(r4)
            goto L48
        L1d:
            r4.f2870m = r0
            goto L48
        L20:
            boolean r2 = r4 instanceof q0.C0751c
            if (r2 == 0) goto L49
            r2 = r4
            q0.c r2 = (q0.C0751c) r2
            boolean r1 = r2.f2873p
            if (r1 == 0) goto L2e
            r2.x0()
        L2e:
            r2.f6279q = r3
            int r3 = q0.a0.e(r3)
            r2.f2863f = r3
            boolean r3 = r2.f2873p
            if (r3 == 0) goto L3e
            r3 = 0
            r2.w0(r3)
        L3e:
            boolean r2 = r4.f2873p
            if (r2 == 0) goto L46
            q0.a0.d(r4)
            goto L48
        L46:
            r4.f2870m = r0
        L48:
            return
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unknown Modifier.Node type"
            r2.<init>(r3)
            throw r2
    }

    public void d() {
            r3 = this;
            java.lang.Object r0 = r3.f1557b
            j.B r0 = (j.C0373B) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L41
            java.lang.String r1 = "Compose:abandons"
            android.os.Trace.beginSection(r1)
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L37
        L13:
            r1 = r0
            K1.e r1 = (K1.e) r1     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = r1.f1855e     // Catch: java.lang.Throwable -> L37
            K1.g r1 = (K1.g) r1     // Catch: java.lang.Throwable -> L37
            boolean r1 = r1.hasNext()     // Catch: java.lang.Throwable -> L37
            if (r1 == 0) goto L39
            r1 = r0
            K1.e r1 = (K1.e) r1     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = r1.f1855e     // Catch: java.lang.Throwable -> L37
            K1.g r1 = (K1.g) r1     // Catch: java.lang.Throwable -> L37
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L37
            G.A0 r1 = (G.A0) r1     // Catch: java.lang.Throwable -> L37
            r2 = r0
            K1.e r2 = (K1.e) r2     // Catch: java.lang.Throwable -> L37
            r2.remove()     // Catch: java.lang.Throwable -> L37
            r1.c()     // Catch: java.lang.Throwable -> L37
            goto L13
        L37:
            r0 = move-exception
            goto L3d
        L39:
            android.os.Trace.endSection()
            goto L41
        L3d:
            android.os.Trace.endSection()
            throw r0
        L41:
            return
    }

    public void e() {
            r6 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r6.g(r0)
            java.lang.Object r0 = r6.f1559d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r1 = r0.isEmpty()
            java.lang.Object r2 = r6.f1557b
            j.B r2 = (j.C0373B) r2
            if (r1 != 0) goto L5b
            java.lang.String r1 = "Compose:onForgotten"
            android.os.Trace.beginSection(r1)
            java.lang.Object r1 = r6.f1562g     // Catch: java.lang.Throwable -> L37
            j.C r1 = (j.C) r1     // Catch: java.lang.Throwable -> L37
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L37
            int r3 = r3 + (-1)
        L22:
            r4 = -1
            if (r4 >= r3) goto L53
            java.lang.Object r4 = r0.get(r3)     // Catch: java.lang.Throwable -> L37
            boolean r5 = r4 instanceof G.A0     // Catch: java.lang.Throwable -> L37
            if (r5 == 0) goto L39
            r2.remove(r4)     // Catch: java.lang.Throwable -> L37
            r5 = r4
            G.A0 r5 = (G.A0) r5     // Catch: java.lang.Throwable -> L37
            r5.a()     // Catch: java.lang.Throwable -> L37
            goto L39
        L37:
            r0 = move-exception
            goto L57
        L39:
            boolean r5 = r4 instanceof G.InterfaceC0101j     // Catch: java.lang.Throwable -> L37
            if (r5 == 0) goto L50
            if (r1 == 0) goto L4b
            boolean r5 = r1.c(r4)     // Catch: java.lang.Throwable -> L37
            if (r5 == 0) goto L4b
            G.j r4 = (G.InterfaceC0101j) r4     // Catch: java.lang.Throwable -> L37
            r4.c()     // Catch: java.lang.Throwable -> L37
            goto L50
        L4b:
            G.j r4 = (G.InterfaceC0101j) r4     // Catch: java.lang.Throwable -> L37
            r4.a()     // Catch: java.lang.Throwable -> L37
        L50:
            int r3 = r3 + (-1)
            goto L22
        L53:
            android.os.Trace.endSection()
            goto L5b
        L57:
            android.os.Trace.endSection()
            throw r0
        L5b:
            java.lang.Object r0 = r6.f1558c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L8a
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L80
            r3 = 0
        L6f:
            if (r3 >= r1) goto L82
            java.lang.Object r4 = r0.get(r3)     // Catch: java.lang.Throwable -> L80
            G.A0 r4 = (G.A0) r4     // Catch: java.lang.Throwable -> L80
            r2.remove(r4)     // Catch: java.lang.Throwable -> L80
            r4.b()     // Catch: java.lang.Throwable -> L80
            int r3 = r3 + 1
            goto L6f
        L80:
            r0 = move-exception
            goto L86
        L82:
            android.os.Trace.endSection()
            goto L8a
        L86:
            android.os.Trace.endSection()
            throw r0
        L8a:
            return
    }

    public boolean f(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.f1561f
            S.p r0 = (S.p) r0
            int r0 = r0.f2864g
            r2 = r2 & r0
            if (r2 == 0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    public void g(int r11) {
            r10 = this;
            java.lang.Object r0 = r10.f1561f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Lc2
            r1 = 0
            r2 = 0
            r5 = r1
            r3 = r2
            r4 = r3
        Lf:
            java.lang.Object r6 = r10.f1564i
            j.q r6 = (j.q) r6
            int r7 = r6.f4294b
            java.lang.String r8 = "null cannot be cast to non-null type androidx.collection.MutableIntList"
            if (r5 >= r7) goto L5d
            int r7 = r6.c(r5)
            if (r11 > r7) goto L5a
            java.lang.Object r7 = r0.remove(r5)
            int r6 = r6.d(r5)
            java.lang.Object r9 = r10.f1563h
            j.q r9 = (j.q) r9
            int r9 = r9.d(r5)
            if (r2 != 0) goto L4a
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            java.util.ArrayList r2 = s1.m.I(r2)
            j.q r4 = new j.q
            r4.<init>()
            r4.a(r6)
            j.q r3 = new j.q
            r3.<init>()
            r3.a(r9)
            goto Lf
        L4a:
            D1.i.c(r3, r8)
            D1.i.c(r4, r8)
            r2.add(r7)
            r4.a(r6)
            r3.a(r9)
            goto Lf
        L5a:
            int r5 = r5 + 1
            goto Lf
        L5d:
            if (r2 == 0) goto Lc2
            D1.i.c(r3, r8)
            D1.i.c(r4, r8)
            int r11 = r2.size()
            int r11 = r11 + (-1)
        L6b:
            if (r1 >= r11) goto Lbb
            int r0 = r1 + 1
            int r5 = r2.size()
            r6 = r0
        L74:
            if (r6 >= r5) goto Lb9
            int r7 = r4.c(r1)
            int r8 = r4.c(r6)
            if (r7 < r8) goto L8c
            if (r8 != r7) goto Lb6
            int r7 = r3.c(r1)
            int r8 = r3.c(r6)
            if (r7 >= r8) goto Lb6
        L8c:
            java.lang.Object r7 = r2.get(r1)
            java.lang.Object r8 = r2.get(r6)
            r2.set(r1, r8)
            r2.set(r6, r7)
            int r7 = r3.c(r1)
            int r8 = r3.c(r6)
            r3.e(r1, r8)
            r3.e(r6, r7)
            int r7 = r4.c(r1)
            int r8 = r4.c(r6)
            r4.e(r1, r8)
            r4.e(r6, r7)
        Lb6:
            int r6 = r6 + 1
            goto L74
        Lb9:
            r1 = r0
            goto L6b
        Lbb:
            java.lang.Object r11 = r10.f1559d
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            r11.addAll(r2)
        Lc2:
            return
    }

    public void h(java.lang.Object r1, int r2, int r3, int r4) {
            r0 = this;
            r0.g(r2)
            if (r4 < 0) goto L1d
            if (r4 >= r2) goto L1d
            java.lang.Object r2 = r0.f1561f
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
            java.lang.Object r1 = r0.f1563h
            j.q r1 = (j.q) r1
            r1.a(r3)
            java.lang.Object r1 = r0.f1564i
            j.q r1 = (j.q) r1
            r1.a(r4)
            goto L24
        L1d:
            java.lang.Object r2 = r0.f1559d
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r1)
        L24:
            return
    }

    public void i() {
            r2 = this;
            java.lang.Object r0 = r2.f1561f
            S.p r0 = (S.p) r0
        L4:
            if (r0 == 0) goto L1f
            r0.s0()
            boolean r1 = r0.f2869l
            if (r1 == 0) goto L10
            q0.a0.a(r0)
        L10:
            boolean r1 = r0.f2870m
            if (r1 == 0) goto L17
            q0.a0.d(r0)
        L17:
            r1 = 0
            r0.f2869l = r1
            r0.f2870m = r1
            S.p r0 = r0.f2866i
            goto L4
        L1f:
            return
    }

    public void j(int r30, I.d r31, I.d r32, S.p r33, boolean r34) {
            r29 = this;
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            java.lang.Object r0 = r7.f1564i
            q0.U r0 = (q0.U) r0
            if (r0 != 0) goto L23
            q0.U r11 = new q0.U
            r0 = r11
            r1 = r29
            r2 = r33
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f1564i = r11
            goto L31
        L23:
            r1 = r33
            r0.f6230a = r1
            r0.f6231b = r8
            r0.f6232c = r9
            r0.f6233d = r10
            r1 = r34
            r0.f6234e = r1
        L31:
            int r1 = r9.f1755f
            int r1 = r1 - r8
            int r2 = r10.f1755f
            int r2 = r2 - r8
            int r3 = r1 + r2
            r4 = 1
            int r3 = r3 + r4
            r5 = 2
            int r3 = r3 / r5
            G.N r6 = new G.N
            int r8 = r3 * 3
            r6.<init>(r8)
            G.N r8 = new G.N
            int r9 = r3 * 4
            r8.<init>(r9)
            r9 = 0
            r8.d(r9, r1, r9, r2)
            int r3 = r3 * r5
            int r3 = r3 + r4
            int[] r10 = new int[r3]
            int[] r11 = new int[r3]
            r12 = 5
            int[] r12 = new int[r12]
        L58:
            int r13 = r8.f1387b
            if (r13 == 0) goto L264
            int[] r15 = r8.f1386a
            int r14 = r13 + (-1)
            r8.f1387b = r14
            r14 = r15[r14]
            int r9 = r13 + (-2)
            r8.f1387b = r9
            r9 = r15[r9]
            int r5 = r13 + (-3)
            r8.f1387b = r5
            r5 = r15[r5]
            int r13 = r13 + (-4)
            r8.f1387b = r13
            r13 = r15[r13]
            int r15 = r5 - r13
            int r7 = r14 - r9
            if (r15 < r4) goto L7e
            if (r7 >= r4) goto L86
        L7e:
            r23 = r1
            r24 = r2
            r34 = r3
            goto L262
        L86:
            int r16 = r15 + r7
            int r16 = r16 + 1
            r17 = 2
            int r4 = r16 / 2
            int r16 = r3 / 2
            int r17 = r16 + 1
            r10[r17] = r13
            r11[r17] = r5
            r34 = r3
            r3 = 0
        L99:
            if (r3 >= r4) goto L25e
            int r17 = r15 - r7
            int r18 = java.lang.Math.abs(r17)
            r20 = r4
            r19 = 2
            int r4 = r18 % 2
            r18 = r7
            r7 = 1
            if (r4 != r7) goto Lae
            r4 = 1
            goto Laf
        Lae:
            r4 = 0
        Laf:
            int r7 = -r3
            r19 = r15
            r15 = r7
        Lb3:
            r21 = 4
            if (r15 > r3) goto L14b
            if (r15 == r7) goto Ldb
            if (r15 == r3) goto Lce
            int r22 = r15 + 1
            int r22 = r22 + r16
            r23 = r1
            r1 = r10[r22]
            int r22 = r15 + (-1)
            int r22 = r22 + r16
            r24 = r2
            r2 = r10[r22]
            if (r1 <= r2) goto Ld2
            goto Ldf
        Lce:
            r23 = r1
            r24 = r2
        Ld2:
            int r1 = r15 + (-1)
            int r1 = r1 + r16
            r1 = r10[r1]
            int r2 = r1 + 1
            goto Le6
        Ldb:
            r23 = r1
            r24 = r2
        Ldf:
            int r1 = r15 + 1
            int r1 = r1 + r16
            r1 = r10[r1]
            r2 = r1
        Le6:
            int r22 = r2 - r13
            int r22 = r22 + r9
            int r22 = r22 - r15
            if (r3 == 0) goto Lf4
            if (r2 == r1) goto Lf1
            goto Lf4
        Lf1:
            int r25 = r22 + (-1)
            goto Lf6
        Lf4:
            r25 = r22
        Lf6:
            r28 = r22
            r22 = r8
            r8 = r28
        Lfc:
            if (r2 >= r5) goto L10b
            if (r8 >= r14) goto L10b
            boolean r26 = r0.a(r2, r8)
            if (r26 == 0) goto L10b
            int r2 = r2 + 1
            int r8 = r8 + 1
            goto Lfc
        L10b:
            int r26 = r16 + r15
            r10[r26] = r2
            r26 = r4
            if (r4 == 0) goto L13b
            int r4 = r17 - r15
            r27 = r6
            int r6 = r7 + 1
            if (r4 < r6) goto L13d
            int r6 = r3 + (-1)
            if (r4 > r6) goto L13d
            int r4 = r16 + r4
            r4 = r11[r4]
            if (r4 > r2) goto L13d
            r4 = 0
            r12[r4] = r1
            r1 = 1
            r12[r1] = r25
            r1 = 2
            r12[r1] = r2
            r1 = 3
            r12[r1] = r8
            r12[r21] = r4
            r25 = r5
            r26 = r14
            r1 = 1
            r2 = 3
            goto L1cd
        L13b:
            r27 = r6
        L13d:
            int r15 = r15 + 2
            r8 = r22
            r1 = r23
            r2 = r24
            r4 = r26
            r6 = r27
            goto Lb3
        L14b:
            r23 = r1
            r24 = r2
            r27 = r6
            r22 = r8
            int r1 = r17 % 2
            if (r1 != 0) goto L159
            r1 = 1
            goto L15a
        L159:
            r1 = 0
        L15a:
            r2 = r7
        L15b:
            if (r2 > r3) goto L248
            if (r2 == r7) goto L179
            if (r2 == r3) goto L170
            int r4 = r2 + 1
            int r4 = r4 + r16
            r4 = r11[r4]
            int r6 = r2 + (-1)
            int r6 = r6 + r16
            r6 = r11[r6]
            if (r4 >= r6) goto L170
            goto L179
        L170:
            int r4 = r2 + (-1)
            int r4 = r4 + r16
            r4 = r11[r4]
            int r6 = r4 + (-1)
            goto L180
        L179:
            int r4 = r2 + 1
            int r4 = r4 + r16
            r4 = r11[r4]
            r6 = r4
        L180:
            int r8 = r5 - r6
            int r8 = r8 - r2
            int r8 = r14 - r8
            if (r3 == 0) goto L18d
            if (r6 == r4) goto L18a
            goto L18d
        L18a:
            int r15 = r8 + 1
            goto L18e
        L18d:
            r15 = r8
        L18e:
            if (r6 <= r13) goto L1a9
            if (r8 <= r9) goto L1a9
            r25 = r5
            int r5 = r6 + (-1)
            r26 = r14
            int r14 = r8 + (-1)
            boolean r5 = r0.a(r5, r14)
            if (r5 == 0) goto L1ad
            int r6 = r6 + (-1)
            int r8 = r8 + (-1)
            r5 = r25
            r14 = r26
            goto L18e
        L1a9:
            r25 = r5
            r26 = r14
        L1ad:
            int r5 = r16 + r2
            r11[r5] = r6
            if (r1 == 0) goto L236
            int r5 = r17 - r2
            if (r5 < r7) goto L236
            if (r5 > r3) goto L236
            int r5 = r16 + r5
            r5 = r10[r5]
            if (r5 < r6) goto L236
            r5 = 0
            r12[r5] = r6
            r1 = 1
            r12[r1] = r8
            r2 = 2
            r12[r2] = r4
            r2 = 3
            r12[r2] = r15
            r12[r21] = r1
        L1cd:
            int r3 = q0.AbstractC0754f.l(r12)
            if (r3 <= 0) goto L20e
            r3 = r12[r2]
            r2 = r12[r1]
            int r3 = r3 - r2
            r1 = 2
            r4 = r12[r1]
            r1 = 0
            r5 = r12[r1]
            int r4 = r4 - r5
            if (r3 == r4) goto L207
            r1 = r12[r21]
            if (r1 == 0) goto L1ef
            int r1 = q0.AbstractC0754f.l(r12)
            r6 = r27
            r6.c(r5, r2, r1)
            goto L20c
        L1ef:
            r6 = r27
            if (r3 <= r4) goto L1fd
            int r2 = r2 + 1
            int r1 = q0.AbstractC0754f.l(r12)
            r6.c(r5, r2, r1)
            goto L20c
        L1fd:
            int r5 = r5 + 1
            int r1 = q0.AbstractC0754f.l(r12)
            r6.c(r5, r2, r1)
            goto L20c
        L207:
            r6 = r27
            r6.c(r5, r2, r4)
        L20c:
            r1 = 0
            goto L211
        L20e:
            r6 = r27
            goto L20c
        L211:
            r2 = r12[r1]
            r1 = 1
            r3 = r12[r1]
            r4 = r22
            r4.d(r13, r2, r9, r3)
            r1 = 2
            r2 = r12[r1]
            r1 = 3
            r1 = r12[r1]
            r8 = r25
            r5 = r26
            r4.d(r2, r8, r1, r5)
        L228:
            r5 = 2
            r7 = r29
            r3 = r34
            r8 = r4
            r1 = r23
            r2 = r24
            r9 = 0
            r4 = 1
            goto L58
        L236:
            r4 = r22
            r8 = r25
            r5 = r26
            r6 = r27
            int r2 = r2 + 2
            r22 = r4
            r14 = r5
            r27 = r6
            r5 = r8
            goto L15b
        L248:
            r8 = r5
            r5 = r14
            r4 = r22
            r6 = r27
            int r3 = r3 + 1
            r5 = r8
            r7 = r18
            r15 = r19
            r1 = r23
            r2 = r24
            r8 = r4
            r4 = r20
            goto L99
        L25e:
            r23 = r1
            r24 = r2
        L262:
            r4 = r8
            goto L228
        L264:
            r23 = r1
            r24 = r2
            int r1 = r6.f1387b
            int r2 = r1 % 3
            if (r2 != 0) goto L386
            r2 = 3
            if (r1 <= r2) goto L27b
            int r1 = r1 - r2
            r4 = 0
            r6.e(r4, r1)
        L276:
            r1 = r23
            r2 = r24
            goto L27d
        L27b:
            r4 = 0
            goto L276
        L27d:
            r6.c(r1, r2, r4)
            r1 = r4
            r2 = r1
            r3 = r2
        L283:
            int r5 = r6.f1387b
            if (r1 >= r5) goto L36e
            int[] r5 = r6.f1386a
            r7 = r5[r1]
            int r8 = r1 + 2
            r8 = r5[r8]
            int r7 = r7 - r8
            int r9 = r1 + 1
            r5 = r5[r9]
            int r5 = r5 - r8
            int r1 = r1 + 3
        L297:
            G.t r9 = r0.f6235f
            if (r2 >= r7) goto L2cc
            S.p r10 = r0.f6230a
            S.p r10 = r10.f2866i
            D1.i.b(r10)
            r9.getClass()
            int r11 = r10.f2863f
            r12 = 2
            r11 = r11 & r12
            if (r11 == 0) goto L2c3
            q0.Z r11 = r10.f2868k
            D1.i.b(r11)
            q0.Z r13 = r11.f6266q
            q0.Z r11 = r11.f6265p
            D1.i.b(r11)
            if (r13 != 0) goto L2ba
            goto L2bc
        L2ba:
            r13.f6265p = r11
        L2bc:
            r11.f6266q = r13
            S.p r13 = r0.f6230a
            a(r9, r13, r11)
        L2c3:
            S.p r9 = c(r10)
            r0.f6230a = r9
            int r2 = r2 + 1
            goto L297
        L2cc:
            r12 = 2
        L2cd:
            if (r3 >= r5) goto L333
            int r7 = r0.f6231b
            int r7 = r7 + r3
            S.p r10 = r0.f6230a
            I.d r11 = r0.f6233d
            java.lang.Object[] r11 = r11.f1753d
            r7 = r11[r7]
            S.o r7 = (S.o) r7
            r9.getClass()
            S.p r7 = b(r7, r10)
            r0.f6230a = r7
            boolean r10 = r0.f6234e
            if (r10 == 0) goto L32d
            S.p r7 = r7.f2866i
            D1.i.b(r7)
            q0.Z r7 = r7.f2868k
            D1.i.b(r7)
            S.p r10 = r0.f6230a
            q0.w r10 = q0.AbstractC0754f.g(r10)
            if (r10 == 0) goto L317
            q0.y r11 = new q0.y
            java.lang.Object r13 = r9.f1557b
            q0.D r13 = (q0.C0743D) r13
            r11.<init>(r13, r10)
            S.p r10 = r0.f6230a
            r10.v0(r11)
            S.p r10 = r0.f6230a
            a(r9, r10, r11)
            q0.Z r10 = r7.f6266q
            r11.f6266q = r10
            r11.f6265p = r7
            r7.f6266q = r11
            goto L31c
        L317:
            S.p r10 = r0.f6230a
            r10.v0(r7)
        L31c:
            S.p r7 = r0.f6230a
            r7.m0()
            S.p r7 = r0.f6230a
            r7.s0()
            S.p r7 = r0.f6230a
            q0.a0.a(r7)
            r10 = 1
            goto L330
        L32d:
            r10 = 1
            r7.f2869l = r10
        L330:
            int r3 = r3 + 1
            goto L2cd
        L333:
            r10 = 1
        L334:
            int r5 = r8 + (-1)
            if (r8 <= 0) goto L283
            S.p r7 = r0.f6230a
            S.p r7 = r7.f2866i
            D1.i.b(r7)
            r0.f6230a = r7
            I.d r7 = r0.f6232c
            int r8 = r0.f6231b
            int r11 = r8 + r2
            java.lang.Object[] r7 = r7.f1753d
            r7 = r7[r11]
            S.o r7 = (S.o) r7
            I.d r11 = r0.f6233d
            int r8 = r8 + r3
            java.lang.Object[] r11 = r11.f1753d
            r8 = r11[r8]
            S.o r8 = (S.o) r8
            boolean r11 = D1.i.a(r7, r8)
            if (r11 != 0) goto L365
            S.p r11 = r0.f6230a
            r9.getClass()
            l(r7, r8, r11)
            goto L368
        L365:
            r9.getClass()
        L368:
            int r2 = r2 + 1
            int r3 = r3 + 1
            r8 = r5
            goto L334
        L36e:
            r1 = r29
            java.lang.Object r0 = r1.f1560e
            q0.n0 r0 = (q0.n0) r0
            S.p r0 = r0.f2865h
            r9 = r4
        L377:
            if (r0 == 0) goto L385
            q0.V r2 = q0.W.f6236a
            if (r0 == r2) goto L385
            int r2 = r0.f2863f
            r9 = r9 | r2
            r0.f2864g = r9
            S.p r0 = r0.f2865h
            goto L377
        L385:
            return
        L386:
            r1 = r29
            java.lang.String r0 = "Array size not a multiple of 3"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public void k() {
            r5 = this;
            java.lang.Object r0 = r5.f1560e
            q0.n0 r0 = (q0.n0) r0
            S.p r0 = r0.f2865h
            java.lang.Object r1 = r5.f1558c
            q0.t r1 = (q0.C0767t) r1
        La:
            java.lang.Object r2 = r5.f1557b
            q0.D r2 = (q0.C0743D) r2
            if (r0 == 0) goto L3f
            q0.w r3 = q0.AbstractC0754f.g(r0)
            if (r3 == 0) goto L39
            q0.Z r4 = r0.f2868k
            if (r4 == 0) goto L2b
            q0.y r4 = (q0.C0772y) r4
            q0.w r2 = r4.f6357M
            r4.f1(r3)
            if (r2 == r0) goto L33
            q0.e0 r2 = r4.f6263G
            if (r2 == 0) goto L33
            r2.invalidate()
            goto L33
        L2b:
            q0.y r4 = new q0.y
            r4.<init>(r2, r3)
            r0.v0(r4)
        L33:
            r1.f6266q = r4
            r4.f6265p = r1
            r1 = r4
            goto L3c
        L39:
            r0.v0(r1)
        L3c:
            S.p r0 = r0.f2865h
            goto La
        L3f:
            q0.D r0 = r2.s()
            if (r0 == 0) goto L4c
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1558c
            q0.t r0 = (q0.C0767t) r0
            goto L4d
        L4c:
            r0 = 0
        L4d:
            r1.f6266q = r0
            r5.f1559d = r1
            return
    }

    public java.lang.String toString() {
            r5 = this;
            int r0 = r5.f1556a
            switch(r0) {
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.lang.Object r1 = r5.f1561f
            S.p r1 = (S.p) r1
            java.lang.Object r2 = r5.f1560e
            q0.n0 r2 = (q0.n0) r2
            java.lang.String r3 = "]"
            if (r1 != r2) goto L21
            r0.append(r3)
            goto L3c
        L21:
            if (r1 == 0) goto L3c
            if (r1 == r2) goto L3c
            java.lang.String r4 = java.lang.String.valueOf(r1)
            r0.append(r4)
            S.p r4 = r1.f2866i
            if (r4 != r2) goto L34
            r0.append(r3)
            goto L3c
        L34:
            java.lang.String r4 = ","
            r0.append(r4)
            S.p r1 = r1.f2866i
            goto L21
        L3c:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            D1.i.d(r0, r1)
            return r0
    }
}
