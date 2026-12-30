package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    public static final F0.n f2648a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.lang.Object f2649b = null;

    /* renamed from: c  reason: collision with root package name */
    public static Q.n f2650c;

    /* renamed from: d  reason: collision with root package name */
    public static int f2651d;

    /* renamed from: e  reason: collision with root package name */
    public static final Q.l f2652e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final A.C0015l f2653f = null;

    /* renamed from: g  reason: collision with root package name */
    public static java.lang.Object f2654g;

    /* renamed from: h  reason: collision with root package name */
    public static java.lang.Object f2655h;

    /* renamed from: i  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference f2656i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final Q.i f2657j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final G.C0091e f2658k = null;

    static {
            F0.n r0 = new F0.n
            r1 = 1
            r0.<init>(r1)
            Q.p.f2648a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Q.p.f2649b = r0
            Q.n r0 = Q.n.f2640h
            Q.p.f2650c = r0
            r1 = 2
            Q.p.f2651d = r1
            Q.l r1 = new Q.l
            r1.<init>()
            r2 = 16
            int[] r3 = new int[r2]
            r1.f2631c = r3
            int[] r3 = new int[r2]
            r1.f2632d = r3
            int[] r3 = new int[r2]
            r4 = 0
            r5 = r4
        L29:
            if (r5 >= r2) goto L31
            int r6 = r5 + 1
            r3[r5] = r6
            r5 = r6
            goto L29
        L31:
            r1.f2633e = r3
            Q.p.f2652e = r1
            A.l r1 = new A.l
            r1.<init>()
            int[] r3 = new int[r2]
            r1.f166e = r3
            G.W0[] r2 = new G.W0[r2]
            r1.f167f = r2
            Q.p.f2653f = r1
            s1.t r1 = s1.t.f7169d
            Q.p.f2654g = r1
            Q.p.f2655h = r1
            Q.c r1 = new Q.c
            int r2 = Q.p.f2651d
            int r3 = r2 + 1
            Q.p.f2651d = r3
            r1.<init>(r2, r0)
            Q.n r0 = Q.p.f2650c
            int r2 = r1.f2625b
            Q.n r0 = r0.e(r2)
            Q.p.f2650c = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r1)
            Q.p.f2656i = r0
            java.lang.Object r0 = r0.get()
            Q.i r0 = (Q.i) r0
            Q.p.f2657j = r0
            G.e r0 = new G.e
            r0.<init>(r4)
            Q.p.f2658k = r0
            return
    }

    public static final void a() {
            Q.o r0 = Q.o.f2645f
            f(r0)
            return
    }

    public static final kotlin.jvm.functions.Function1 b(kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3) {
            if (r2 == 0) goto Le
            if (r3 == 0) goto Le
            if (r2 == r3) goto Le
            Q.b r0 = new Q.b
            r1 = 2
            r0.<init>(r2, r3, r1)
            r2 = r0
            goto L11
        Le:
            if (r2 != 0) goto L11
            r2 = r3
        L11:
            return r2
    }

    public static final java.util.HashMap c(Q.C0177d r21, Q.C0177d r22, Q.n r23) {
            j.C r0 = r22.w()
            int r1 = r21.d()
            if (r0 != 0) goto Ld
        La:
            r2 = 0
            goto Le2
        Ld:
            Q.n r3 = r22.e()
            int r4 = r22.d()
            Q.n r3 = r3.e(r4)
            r4 = r22
            Q.n r5 = r4.f2613j
            Q.n r3 = r3.d(r5)
            java.lang.Object[] r5 = r0.f4237b
            long[] r0 = r0.f4236a
            int r6 = r0.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto Le0
            r8 = 0
            r9 = 0
        L2c:
            r10 = r0[r8]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto Lc9
            int r12 = r8 - r6
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L46:
            if (r14 >= r12) goto Lbc
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto La7
            int r15 = r8 << 3
            int r15 = r15 + r14
            r15 = r5[r15]
            Q.x r15 = (Q.x) r15
            Q.z r7 = r15.b()
            r13 = r23
            Q.z r2 = s(r7, r1, r13)
            if (r2 != 0) goto L67
            r18 = r0
            goto L6f
        L67:
            r18 = r0
            Q.z r0 = s(r7, r1, r3)
            if (r0 != 0) goto L74
        L6f:
            r19 = r1
            r20 = r3
            goto Laf
        L74:
            boolean r19 = r2.equals(r0)
            if (r19 != 0) goto L6f
            r19 = r1
            int r1 = r22.d()
            r20 = r3
            Q.n r3 = r22.e()
            Q.z r1 = s(r7, r1, r3)
            if (r1 == 0) goto L9f
            Q.z r0 = r15.c(r0, r2, r1)
            if (r0 == 0) goto La
            if (r9 != 0) goto L99
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
        L99:
            r1 = r9
            r9.put(r2, r0)
            r9 = r1
            goto Laf
        L9f:
            r()
            r0 = 0
            throw r0
        La4:
            r1 = 8
            goto Lb1
        La7:
            r13 = r23
            r18 = r0
            r19 = r1
            r20 = r3
        Laf:
            r0 = 0
            goto La4
        Lb1:
            long r10 = r10 >> r1
            int r14 = r14 + 1
            r13 = r1
            r0 = r18
            r1 = r19
            r3 = r20
            goto L46
        Lbc:
            r18 = r0
            r19 = r1
            r20 = r3
            r1 = r13
            r0 = 0
            r13 = r23
            if (r12 != r1) goto Lde
            goto Ld2
        Lc9:
            r13 = r23
            r18 = r0
            r19 = r1
            r20 = r3
            r0 = 0
        Ld2:
            if (r8 == r6) goto Lde
            int r8 = r8 + 1
            r0 = r18
            r1 = r19
            r3 = r20
            goto L2c
        Lde:
            r2 = r9
            goto Le2
        Le0:
            r0 = 0
            r2 = r0
        Le2:
            return r2
    }

    public static final void d(Q.i r3) {
            Q.n r0 = Q.p.f2650c
            int r1 = r3.d()
            boolean r0 = r0.c(r1)
            if (r0 != 0) goto L6b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Snapshot is not open: id="
            r0.<init>(r1)
            int r1 = r3.d()
            r0.append(r1)
            java.lang.String r1 = ", disposed="
            r0.append(r1)
            boolean r1 = r3.f2626c
            r0.append(r1)
            java.lang.String r1 = ", applied="
            r0.append(r1)
            boolean r1 = r3 instanceof Q.C0177d
            if (r1 == 0) goto L30
            Q.d r3 = (Q.C0177d) r3
            goto L31
        L30:
            r3 = 0
        L31:
            if (r3 == 0) goto L3a
            boolean r3 = r3.f2616m
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L3c
        L3a:
            java.lang.String r3 = "read-only"
        L3c:
            r0.append(r3)
            java.lang.String r3 = ", lowestPin="
            r0.append(r3)
            java.lang.Object r3 = Q.p.f2649b
            monitor-enter(r3)
            Q.l r1 = Q.p.f2652e     // Catch: java.lang.Throwable -> L68
            int r2 = r1.f2629a     // Catch: java.lang.Throwable -> L68
            if (r2 <= 0) goto L55
            java.lang.Object r1 = r1.f2631c     // Catch: java.lang.Throwable -> L68
            int[] r1 = (int[]) r1     // Catch: java.lang.Throwable -> L68
            r2 = 0
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L68
            goto L56
        L55:
            r1 = -1
        L56:
            monitor-exit(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L68:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L6b:
            return
    }

    public static final Q.n e(Q.n r0, int r1, int r2) {
        L0:
            if (r1 >= r2) goto L9
            Q.n r0 = r0.e(r1)
            int r1 = r1 + 1
            goto L0
        L9:
            return r0
    }

    public static final java.lang.Object f(kotlin.jvm.functions.Function1 r15) {
            Q.i r0 = Q.p.f2657j
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot"
            D1.i.c(r0, r1)
            Q.c r0 = (Q.C0176c) r0
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = Q.p.f2656i     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L20
            r2 = r1
            Q.c r2 = (Q.C0176c) r2     // Catch: java.lang.Throwable -> L20
            j.C r2 = r2.f2611h     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L23
            G.e r3 = Q.p.f2658k     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r3.addAndGet(r4)     // Catch: java.lang.Throwable -> L20
            goto L23
        L20:
            r15 = move-exception
            goto Laa
        L23:
            r3 = r1
            Q.i r3 = (Q.i) r3     // Catch: java.lang.Throwable -> L20
            java.lang.Object r15 = v(r3, r15)     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)
            r0 = 0
            if (r2 == 0) goto L57
            r3 = -1
            java.lang.Object r4 = Q.p.f2654g     // Catch: java.lang.Throwable -> L49
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L49
            r6 = r0
        L36:
            if (r6 >= r5) goto L4b
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L49
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> L49
            I.f r8 = new I.f     // Catch: java.lang.Throwable -> L49
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L49
            r7.invoke(r8, r1)     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            goto L36
        L49:
            r15 = move-exception
            goto L51
        L4b:
            G.e r1 = Q.p.f2658k
            r1.addAndGet(r3)
            goto L57
        L51:
            G.e r0 = Q.p.f2658k
            r0.addAndGet(r3)
            throw r15
        L57:
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            g()     // Catch: java.lang.Throwable -> L99
            if (r2 == 0) goto La6
            java.lang.Object[] r3 = r2.f4237b     // Catch: java.lang.Throwable -> L99
            long[] r2 = r2.f4236a     // Catch: java.lang.Throwable -> L99
            int r4 = r2.length     // Catch: java.lang.Throwable -> L99
            int r4 = r4 + (-2)
            if (r4 < 0) goto La6
            r5 = r0
        L69:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L99
            long r8 = ~r6     // Catch: java.lang.Throwable -> L99
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto La1
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L99
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r0
        L83:
            if (r10 >= r8) goto L9f
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L9b
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L99
            Q.x r11 = (Q.x) r11     // Catch: java.lang.Throwable -> L99
            q(r11)     // Catch: java.lang.Throwable -> L99
            goto L9b
        L99:
            r15 = move-exception
            goto La8
        L9b:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L83
        L9f:
            if (r8 != r9) goto La6
        La1:
            if (r5 == r4) goto La6
            int r5 = r5 + 1
            goto L69
        La6:
            monitor-exit(r1)
            return r15
        La8:
            monitor-exit(r1)
            throw r15
        Laa:
            monitor-exit(r0)
            throw r15
    }

    public static final void g() {
            A.l r0 = Q.p.f2653f
            int r1 = r0.f165d
            r2 = 0
            r3 = r2
            r4 = r3
        L7:
            r5 = 0
            if (r3 >= r1) goto L35
            java.lang.Object r6 = r0.f167f
            G.W0[] r6 = (G.W0[]) r6
            r6 = r6[r3]
            if (r6 == 0) goto L16
            java.lang.Object r5 = r6.get()
        L16:
            if (r5 == 0) goto L32
            Q.x r5 = (Q.x) r5
            boolean r5 = p(r5)
            if (r5 == 0) goto L32
            if (r4 == r3) goto L30
            java.lang.Object r5 = r0.f167f
            G.W0[] r5 = (G.W0[]) r5
            r5[r4] = r6
            java.lang.Object r5 = r0.f166e
            int[] r5 = (int[]) r5
            r6 = r5[r3]
            r5[r4] = r6
        L30:
            int r4 = r4 + 1
        L32:
            int r3 = r3 + 1
            goto L7
        L35:
            r3 = r4
        L36:
            if (r3 >= r1) goto L47
            java.lang.Object r6 = r0.f167f
            G.W0[] r6 = (G.W0[]) r6
            r6[r3] = r5
            java.lang.Object r6 = r0.f166e
            int[] r6 = (int[]) r6
            r6[r3] = r2
            int r3 = r3 + 1
            goto L36
        L47:
            if (r4 == r1) goto L4b
            r0.f165d = r4
        L4b:
            return
    }

    public static final Q.i h(Q.i r8, kotlin.jvm.functions.Function1 r9, boolean r10) {
            boolean r0 = r8 instanceof Q.C0177d
            if (r0 != 0) goto Ld
            if (r8 != 0) goto L7
            goto Ld
        L7:
            Q.D r0 = new Q.D
            r0.<init>(r8, r9, r10)
            goto L20
        Ld:
            Q.C r7 = new Q.C
            if (r0 == 0) goto L15
            Q.d r8 = (Q.C0177d) r8
        L13:
            r2 = r8
            goto L17
        L15:
            r8 = 0
            goto L13
        L17:
            r4 = 0
            r5 = 0
            r1 = r7
            r3 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r0 = r7
        L20:
            return r0
    }

    public static final Q.z i(Q.z r3) {
            Q.i r0 = k()
            int r1 = r0.d()
            Q.n r0 = r0.e()
            Q.z r0 = s(r3, r1, r0)
            if (r0 != 0) goto L32
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            Q.i r1 = k()     // Catch: java.lang.Throwable -> L2f
            int r2 = r1.d()     // Catch: java.lang.Throwable -> L2f
            Q.n r1 = r1.e()     // Catch: java.lang.Throwable -> L2f
            Q.z r3 = s(r3, r2, r1)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r0)
            if (r3 == 0) goto L2a
            r0 = r3
            goto L32
        L2a:
            r()
            r3 = 0
            throw r3
        L2f:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L32:
            return r0
    }

    public static final Q.z j(Q.z r1, Q.i r2) {
            int r0 = r2.d()
            Q.n r2 = r2.e()
            Q.z r1 = s(r1, r0, r2)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            r()
            r1 = 0
            throw r1
    }

    public static final Q.i k() {
            F0.n r0 = Q.p.f2648a
            java.lang.Object r0 = r0.g()
            Q.i r0 = (Q.i) r0
            if (r0 != 0) goto L12
            java.util.concurrent.atomic.AtomicReference r0 = Q.p.f2656i
            java.lang.Object r0 = r0.get()
            Q.i r0 = (Q.i) r0
        L12:
            return r0
    }

    public static final kotlin.jvm.functions.Function1 l(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, boolean r3) {
            if (r3 == 0) goto L3
            goto L4
        L3:
            r2 = 0
        L4:
            if (r1 == 0) goto L12
            if (r2 == 0) goto L12
            if (r1 == r2) goto L12
            Q.b r3 = new Q.b
            r0 = 1
            r3.<init>(r1, r2, r0)
            r1 = r3
            goto L15
        L12:
            if (r1 != 0) goto L15
            r1 = r2
        L15:
            return r1
    }

    public static final Q.z m(Q.z r6, Q.x r7) {
            Q.z r0 = r7.b()
            int r1 = Q.p.f2651d
            Q.l r2 = Q.p.f2652e
            int r3 = r2.f2629a
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f2631c
            int[] r1 = (int[]) r1
            r2 = 0
            r1 = r1[r2]
        L13:
            int r1 = r1 + (-1)
            Q.n r2 = Q.n.f2640h
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L3b
            int r5 = r0.f2691a
            if (r5 != 0) goto L21
        L1f:
            r3 = r0
            goto L3b
        L21:
            if (r5 == 0) goto L38
            if (r5 > r1) goto L38
            boolean r5 = r2.c(r5)
            if (r5 != 0) goto L38
            if (r4 != 0) goto L2f
            r4 = r0
            goto L38
        L2f:
            int r1 = r0.f2691a
            int r2 = r4.f2691a
            if (r1 >= r2) goto L36
            goto L1f
        L36:
            r3 = r4
            goto L3b
        L38:
            Q.z r0 = r0.f2692b
            goto L19
        L3b:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L43
            r3.f2691a = r0
            goto L52
        L43:
            Q.z r3 = r6.b()
            r3.f2691a = r0
            Q.z r6 = r7.b()
            r3.f2692b = r6
            r7.a(r3)
        L52:
            return r3
    }

    public static final void n(Q.i r1, Q.x r2) {
            int r0 = r1.h()
            int r0 = r0 + 1
            r1.s(r0)
            kotlin.jvm.functions.Function1 r1 = r1.i()
            if (r1 == 0) goto L12
            r1.invoke(r2)
        L12:
            return
    }

    public static final Q.z o(Q.z r2, Q.y r3, Q.i r4, Q.z r5) {
            boolean r0 = r4.g()
            if (r0 == 0) goto L9
            r4.n(r3)
        L9:
            int r0 = r4.d()
            int r1 = r5.f2691a
            if (r1 != r0) goto L12
            return r5
        L12:
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            Q.z r2 = m(r2, r3)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r1)
            r2.f2691a = r0
            int r5 = r5.f2691a
            r0 = 1
            if (r5 == r0) goto L24
            r4.n(r3)
        L24:
            return r2
        L25:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }

    public static final boolean p(Q.x r10) {
            Q.z r0 = r10.b()
            int r1 = Q.p.f2651d
            Q.l r2 = Q.p.f2652e
            int r3 = r2.f2629a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f2631c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 0
            r3 = r2
            r5 = r4
        L16:
            if (r0 == 0) goto L4f
            int r6 = r0.f2691a
            if (r6 == 0) goto L4c
            if (r6 >= r1) goto L4a
            if (r2 != 0) goto L24
            int r5 = r5 + 1
            r2 = r0
            goto L4c
        L24:
            int r7 = r2.f2691a
            if (r6 >= r7) goto L2b
            r6 = r2
            r2 = r0
            goto L2c
        L2b:
            r6 = r0
        L2c:
            if (r3 != 0) goto L43
            Q.z r3 = r10.b()
            r7 = r3
        L33:
            if (r3 == 0) goto L42
            int r8 = r3.f2691a
            if (r8 < r1) goto L3a
            goto L43
        L3a:
            int r9 = r7.f2691a
            if (r9 >= r8) goto L3f
            r7 = r3
        L3f:
            Q.z r3 = r3.f2692b
            goto L33
        L42:
            r3 = r7
        L43:
            r2.f2691a = r4
            r2.a(r3)
            r2 = r6
            goto L4c
        L4a:
            int r5 = r5 + 1
        L4c:
            Q.z r0 = r0.f2692b
            goto L16
        L4f:
            r10 = 1
            if (r5 <= r10) goto L53
            r4 = r10
        L53:
            return r4
    }

    public static final void q(Q.x r10) {
            boolean r0 = p(r10)
            if (r0 == 0) goto Le8
            A.l r0 = Q.p.f2653f
            int r1 = r0.f165d
            int r2 = java.lang.System.identityHashCode(r10)
            r3 = -1
            r4 = 0
            if (r1 <= 0) goto L95
            int r5 = r0.f165d
            int r5 = r5 + (-1)
            r6 = r4
        L17:
            if (r6 > r5) goto L8f
            int r7 = r6 + r5
            int r7 = r7 >>> 1
            java.lang.Object r8 = r0.f166e
            int[] r8 = (int[]) r8
            r8 = r8[r7]
            if (r8 >= r2) goto L28
            int r6 = r7 + 1
            goto L17
        L28:
            if (r8 <= r2) goto L2d
            int r5 = r7 + (-1)
            goto L17
        L2d:
            java.lang.Object r5 = r0.f167f
            G.W0[] r5 = (G.W0[]) r5
            r5 = r5[r7]
            r6 = 0
            if (r5 == 0) goto L3b
            java.lang.Object r5 = r5.get()
            goto L3c
        L3b:
            r5 = r6
        L3c:
            if (r10 != r5) goto L40
            r3 = r7
            goto L92
        L40:
            int r5 = r7 + (-1)
        L42:
            if (r3 >= r5) goto L61
            java.lang.Object r8 = r0.f166e
            int[] r8 = (int[]) r8
            r8 = r8[r5]
            if (r8 == r2) goto L4d
            goto L61
        L4d:
            java.lang.Object r8 = r0.f167f
            G.W0[] r8 = (G.W0[]) r8
            r8 = r8[r5]
            if (r8 == 0) goto L5a
            java.lang.Object r8 = r8.get()
            goto L5b
        L5a:
            r8 = r6
        L5b:
            if (r8 != r10) goto L5e
            goto L8d
        L5e:
            int r5 = r5 + (-1)
            goto L42
        L61:
            int r7 = r7 + 1
            int r3 = r0.f165d
            r5 = r7
        L66:
            if (r5 >= r3) goto L88
            java.lang.Object r7 = r0.f166e
            int[] r7 = (int[]) r7
            r7 = r7[r5]
            if (r7 == r2) goto L74
            int r5 = r5 + 1
            int r5 = -r5
            goto L8d
        L74:
            java.lang.Object r7 = r0.f167f
            G.W0[] r7 = (G.W0[]) r7
            r7 = r7[r5]
            if (r7 == 0) goto L81
            java.lang.Object r7 = r7.get()
            goto L82
        L81:
            r7 = r6
        L82:
            if (r7 != r10) goto L85
            goto L8d
        L85:
            int r5 = r5 + 1
            goto L66
        L88:
            int r3 = r0.f165d
            int r3 = r3 + 1
            int r5 = -r3
        L8d:
            r3 = r5
            goto L92
        L8f:
            int r6 = r6 + 1
            int r3 = -r6
        L92:
            if (r3 < 0) goto L95
            goto Le8
        L95:
            int r3 = r3 + 1
            int r3 = -r3
            java.lang.Object r5 = r0.f167f
            G.W0[] r5 = (G.W0[]) r5
            int r6 = r5.length
            if (r1 != r6) goto Lc5
            int r6 = r6 * 2
            G.W0[] r7 = new G.W0[r6]
            int[] r6 = new int[r6]
            int r8 = r3 + 1
            s1.k.t0(r5, r7, r8, r3, r1)
            java.lang.Object r5 = r0.f167f
            G.W0[] r5 = (G.W0[]) r5
            r9 = 6
            s1.k.v0(r5, r7, r4, r3, r9)
            java.lang.Object r5 = r0.f166e
            int[] r5 = (int[]) r5
            s1.k.s0(r5, r6, r8, r3, r1)
            java.lang.Object r1 = r0.f166e
            int[] r1 = (int[]) r1
            s1.k.u0(r1, r6, r4, r3, r9)
            r0.f167f = r7
            r0.f166e = r6
            goto Ld1
        Lc5:
            int r4 = r3 + 1
            s1.k.t0(r5, r5, r4, r3, r1)
            java.lang.Object r5 = r0.f166e
            int[] r5 = (int[]) r5
            s1.k.s0(r5, r5, r4, r3, r1)
        Ld1:
            java.lang.Object r1 = r0.f167f
            G.W0[] r1 = (G.W0[]) r1
            G.W0 r4 = new G.W0
            r4.<init>(r10)
            r1[r3] = r4
            java.lang.Object r10 = r0.f166e
            int[] r10 = (int[]) r10
            r10[r3] = r2
            int r10 = r0.f165d
            int r10 = r10 + 1
            r0.f165d = r10
        Le8:
            return
    }

    public static final void r() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied"
            r0.<init>(r1)
            throw r0
    }

    public static final Q.z s(Q.z r4, int r5, Q.n r6) {
            r0 = 0
            r1 = r0
        L2:
            if (r4 == 0) goto L1d
            int r2 = r4.f2691a
            if (r2 == 0) goto L1a
            if (r2 > r5) goto L1a
            boolean r2 = r6.c(r2)
            if (r2 != 0) goto L1a
            if (r1 != 0) goto L13
            goto L19
        L13:
            int r2 = r1.f2691a
            int r3 = r4.f2691a
            if (r2 >= r3) goto L1a
        L19:
            r1 = r4
        L1a:
            Q.z r4 = r4.f2692b
            goto L2
        L1d:
            if (r1 == 0) goto L20
            return r1
        L20:
            return r0
    }

    public static final Q.z t(Q.z r2, Q.x r3) {
            Q.i r0 = k()
            kotlin.jvm.functions.Function1 r1 = r0.f()
            if (r1 == 0) goto Ld
            r1.invoke(r3)
        Ld:
            int r1 = r0.d()
            Q.n r0 = r0.e()
            Q.z r2 = s(r2, r1, r0)
            if (r2 != 0) goto L44
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.i r0 = k()     // Catch: java.lang.Throwable -> L41
            Q.z r3 = r3.b()     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9"
            D1.i.c(r3, r1)     // Catch: java.lang.Throwable -> L41
            int r1 = r0.d()     // Catch: java.lang.Throwable -> L41
            Q.n r0 = r0.e()     // Catch: java.lang.Throwable -> L41
            Q.z r3 = s(r3, r1, r0)     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L3c
            monitor-exit(r2)
            r2 = r3
            goto L44
        L3c:
            r()     // Catch: java.lang.Throwable -> L41
            r3 = 0
            throw r3     // Catch: java.lang.Throwable -> L41
        L41:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L44:
            return r2
    }

    public static final void u(int r8) {
            Q.l r0 = Q.p.f2652e
            java.lang.Object r1 = r0.f2633e
            int[] r1 = (int[]) r1
            r1 = r1[r8]
            int r2 = r0.f2629a
            int r2 = r2 + (-1)
            r0.b(r1, r2)
            int r2 = r0.f2629a
            int r2 = r2 + (-1)
            r0.f2629a = r2
            java.lang.Object r2 = r0.f2631c
            int[] r2 = (int[]) r2
            r3 = r2[r1]
            r4 = r1
        L1c:
            if (r4 <= 0) goto L2d
            int r5 = r4 + 1
            int r5 = r5 >> 1
            int r5 = r5 + (-1)
            r6 = r2[r5]
            if (r6 <= r3) goto L2d
            r0.b(r5, r4)
            r4 = r5
            goto L1c
        L2d:
            java.lang.Object r2 = r0.f2631c
            int[] r2 = (int[]) r2
            int r3 = r0.f2629a
            int r3 = r3 >> 1
        L35:
            if (r1 >= r3) goto L5b
            int r4 = r1 + 1
            int r4 = r4 << 1
            int r5 = r4 + (-1)
            int r6 = r0.f2629a
            if (r4 >= r6) goto L50
            r6 = r2[r4]
            r7 = r2[r5]
            if (r6 >= r7) goto L50
            r5 = r2[r1]
            if (r6 >= r5) goto L5b
            r0.b(r4, r1)
            r1 = r4
            goto L35
        L50:
            r4 = r2[r5]
            r6 = r2[r1]
            if (r4 >= r6) goto L5b
            r0.b(r5, r1)
            r1 = r5
            goto L35
        L5b:
            java.lang.Object r1 = r0.f2633e
            int[] r1 = (int[]) r1
            int r2 = r0.f2630b
            r1[r8] = r2
            r0.f2630b = r8
            return
    }

    public static final java.lang.Object v(Q.i r5, kotlin.jvm.functions.Function1 r6) {
            Q.n r0 = Q.p.f2650c
            int r1 = r5.d()
            Q.n r0 = r0.b(r1)
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = Q.p.f2651d     // Catch: java.lang.Throwable -> L3a
            int r2 = r1 + 1
            Q.p.f2651d = r2     // Catch: java.lang.Throwable -> L3a
            Q.n r2 = Q.p.f2650c     // Catch: java.lang.Throwable -> L3a
            int r3 = r5.d()     // Catch: java.lang.Throwable -> L3a
            Q.n r2 = r2.b(r3)     // Catch: java.lang.Throwable -> L3a
            Q.p.f2650c = r2     // Catch: java.lang.Throwable -> L3a
            java.util.concurrent.atomic.AtomicReference r3 = Q.p.f2656i     // Catch: java.lang.Throwable -> L3a
            Q.c r4 = new Q.c     // Catch: java.lang.Throwable -> L3a
            r4.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3a
            r3.set(r4)     // Catch: java.lang.Throwable -> L3a
            r5.c()     // Catch: java.lang.Throwable -> L3a
            Q.n r5 = Q.p.f2650c     // Catch: java.lang.Throwable -> L3a
            Q.n r5 = r5.e(r1)     // Catch: java.lang.Throwable -> L3a
            Q.p.f2650c = r5     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r0)
            return r6
        L3a:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    public static final Q.z w(Q.z r5, Q.x r6, Q.i r7) {
            boolean r0 = r7.g()
            if (r0 == 0) goto L9
            r7.n(r6)
        L9:
            int r0 = r7.d()
            Q.n r1 = r7.e()
            Q.z r5 = s(r5, r0, r1)
            r1 = 0
            if (r5 == 0) goto L56
            int r2 = r5.f2691a
            int r3 = r7.d()
            if (r2 != r3) goto L21
            return r5
        L21:
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.z r3 = r6.b()     // Catch: java.lang.Throwable -> L53
            Q.n r4 = r7.e()     // Catch: java.lang.Throwable -> L53
            Q.z r3 = s(r3, r0, r4)     // Catch: java.lang.Throwable -> L53
            if (r3 == 0) goto L4f
            int r1 = r3.f2691a     // Catch: java.lang.Throwable -> L53
            if (r1 != r0) goto L37
            goto L45
        L37:
            Q.z r0 = m(r3, r6)     // Catch: java.lang.Throwable -> L53
            r0.a(r3)     // Catch: java.lang.Throwable -> L53
            int r1 = r7.d()     // Catch: java.lang.Throwable -> L53
            r0.f2691a = r1     // Catch: java.lang.Throwable -> L53
            r3 = r0
        L45:
            monitor-exit(r2)
            int r5 = r5.f2691a
            r0 = 1
            if (r5 == r0) goto L4e
            r7.n(r6)
        L4e:
            return r3
        L4f:
            r()     // Catch: java.lang.Throwable -> L53
            throw r1     // Catch: java.lang.Throwable -> L53
        L53:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L56:
            r()
            throw r1
    }
}
