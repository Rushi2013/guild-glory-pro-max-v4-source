package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    public static final R1.u f2575a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final R1.u f2576b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final R1.u f2577c = null;

    static {
            R1.u r0 = new R1.u
            java.lang.String r1 = "NO_VALUE"
            r2 = 0
            r0.<init>(r1, r2)
            P1.w.f2575a = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "NONE"
            r2 = 0
            r0.<init>(r1, r2)
            P1.w.f2576b = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "PENDING"
            r0.<init>(r1, r2)
            P1.w.f2577c = r0
            return
    }

    public static P1.v a(int r2, int r3, int r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r3 = r1
        Lb:
            if (r2 < 0) goto L47
            if (r3 < 0) goto L37
            if (r2 > 0) goto L2b
            if (r3 > 0) goto L2b
            r5 = 1
            if (r4 != r5) goto L17
            goto L2b
        L17:
            java.lang.String r2 = A.AbstractC0016m.p(r4)
            java.lang.String r3 = "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy "
            java.lang.String r2 = r3.concat(r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L2b:
            int r3 = r3 + r2
            if (r3 >= 0) goto L31
            r3 = 2147483647(0x7fffffff, float:NaN)
        L31:
            P1.v r5 = new P1.v
            r5.<init>(r2, r3, r4)
            return r5
        L37:
            java.lang.String r2 = "extraBufferCapacity cannot be negative, but was "
            java.lang.String r2 = A.AbstractC0016m.d(r2, r3)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L47:
            java.lang.String r3 = "replay cannot be negative, but was "
            java.lang.String r2 = A.AbstractC0016m.d(r3, r2)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final void b(java.lang.Object[] r0, long r1, java.lang.Object r3) {
            int r1 = (int) r1
            int r2 = r0.length
            int r2 = r2 + (-1)
            r1 = r1 & r2
            r0[r1] = r3
            return
    }

    public static final P1.InterfaceC0170e c(P1.InterfaceC0170e r1) {
            boolean r0 = r1 instanceof P1.E
            if (r0 == 0) goto L5
            goto L16
        L5:
            boolean r0 = r1 instanceof P1.C0169d
            if (r0 == 0) goto L10
            r0 = r1
            P1.d r0 = (P1.C0169d) r0
            r0.getClass()
            goto L16
        L10:
            P1.d r0 = new P1.d
            r0.<init>(r1)
            r1 = r0
        L16:
            return r1
    }

    public static final java.lang.Object d(P1.InterfaceC0171f r7, O1.n r8, boolean r9, x1.c r10) {
            boolean r0 = r10 instanceof P1.C0172g
            if (r0 == 0) goto L13
            r0 = r10
            P1.g r0 = (P1.C0172g) r0
            int r1 = r0.f2522l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2522l = r1
            goto L18
        L13:
            P1.g r0 = new P1.g
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2521k
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2522l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L40
            if (r2 != r4) goto L38
            boolean r9 = r0.f2520j
            O1.a r7 = r0.f2519i
            O1.p r8 = r0.f2518h
            P1.f r2 = r0.f2517g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r6 = r2
            r2 = r7
            r7 = r6
            goto L59
        L36:
            r7 = move-exception
            goto L92
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            boolean r9 = r0.f2520j
            O1.a r7 = r0.f2519i
            O1.p r8 = r0.f2518h
            P1.f r2 = r0.f2517g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L36
            goto L6d
        L4c:
            Y.d.o0(r10)
            O1.b r10 = r8.f2422g     // Catch: java.lang.Throwable -> L36
            r10.getClass()     // Catch: java.lang.Throwable -> L36
            O1.a r2 = new O1.a     // Catch: java.lang.Throwable -> L36
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L36
        L59:
            r0.f2517g = r7     // Catch: java.lang.Throwable -> L36
            r0.f2518h = r8     // Catch: java.lang.Throwable -> L36
            r0.f2519i = r2     // Catch: java.lang.Throwable -> L36
            r0.f2520j = r9     // Catch: java.lang.Throwable -> L36
            r0.f2522l = r5     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.b(r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L6a
            return r1
        L6a:
            r6 = r2
            r2 = r7
            r7 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L36
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L36
            r0.f2517g = r2     // Catch: java.lang.Throwable -> L36
            r0.f2518h = r8     // Catch: java.lang.Throwable -> L36
            r0.f2519i = r7     // Catch: java.lang.Throwable -> L36
            r0.f2520j = r9     // Catch: java.lang.Throwable -> L36
            r0.f2522l = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r1) goto L32
            return r1
        L8a:
            if (r9 == 0) goto L8f
            r8.a(r3)
        L8f:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9d:
            if (r3 != 0) goto La9
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La9:
            r8.a(r3)
        Lac:
            throw r10
    }

    public static final java.lang.Object e(P1.InterfaceC0170e r5, kotlin.jvm.functions.Function2 r6, x1.c r7) {
            boolean r0 = r7 instanceof P1.m
            if (r0 == 0) goto L13
            r0 = r7
            P1.m r0 = (P1.m) r0
            int r1 = r0.f2543k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2543k = r1
            goto L18
        L13:
            P1.m r0 = new P1.m
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2542j
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2543k
            R1.u r3 = Q1.c.f2721b
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            A.M r5 = r0.f2541i
            D1.t r6 = r0.f2540h
            kotlin.jvm.functions.Function2 r0 = r0.f2539g
            Y.d.o0(r7)     // Catch: Q1.a -> L2f
            goto L63
        L2f:
            r7 = move-exception
            goto L5f
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            Y.d.o0(r7)
            D1.t r7 = new D1.t
            r7.<init>()
            r7.f943d = r3
            A.M r2 = new A.M
            r2.<init>(r6, r7)
            r0.f2539g = r6     // Catch: Q1.a -> L5a
            r0.f2540h = r7     // Catch: Q1.a -> L5a
            r0.f2541i = r2     // Catch: Q1.a -> L5a
            r0.f2543k = r4     // Catch: Q1.a -> L5a
            java.lang.Object r5 = r5.i(r2, r0)     // Catch: Q1.a -> L5a
            if (r5 != r1) goto L57
            goto L67
        L57:
            r0 = r6
            r6 = r7
            goto L63
        L5a:
            r5 = move-exception
            r0 = r6
            r6 = r7
            r7 = r5
            r5 = r2
        L5f:
            A.M r1 = r7.f2715d
            if (r1 != r5) goto L7c
        L63:
            java.lang.Object r1 = r6.f943d
            if (r1 == r3) goto L68
        L67:
            return r1
        L68:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7c:
            throw r7
    }

    public static final P1.s f(A.Z r10, R1.d r11, P1.D r12, java.lang.Float r13) {
            r0 = 7
            O1.e r1 = O1.f.f2416b
            r1.getClass()
            O1.e r1 = O1.e.f2414a
            y.s r1 = new y.s
            v1.j r2 = v1.j.f7354d
            r1.<init>(r10, r0, r2)
            P1.G r10 = new P1.G
            r10.<init>(r13)
            P1.A r0 = P1.z.f2584a
            boolean r0 = r12.equals(r0)
            r2 = 1
            if (r0 == 0) goto L1f
            r0 = r2
            goto L20
        L1f:
            r0 = 4
        L20:
            P1.p r9 = new P1.p
            java.lang.Object r3 = r1.f7949e
            r5 = r3
            P1.e r5 = (P1.InterfaceC0170e) r5
            r8 = 0
            r3 = r9
            r4 = r12
            r6 = r10
            r7 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            v1.i r11 = r11.n()
            java.lang.Object r12 = r1.f7950f
            v1.i r12 = (v1.i) r12
            v1.i r11 = M1.AbstractC0157x.g(r11, r12, r2)
            T1.d r12 = M1.D.f1955a
            if (r11 == r12) goto L4b
            v1.e r13 = v1.e.f7353d
            v1.g r13 = r11.j(r13)
            if (r13 != 0) goto L4b
            v1.i r11 = r11.o(r12)
        L4b:
            if (r0 == 0) goto L64
            r12 = 2
            if (r0 != r12) goto L56
            M1.e0 r12 = new M1.e0
            r12.<init>(r11, r9)
            goto L5b
        L56:
            M1.k0 r12 = new M1.k0
            r12.<init>(r11, r2)
        L5b:
            r12.g0(r0, r12, r9)
            P1.s r11 = new P1.s
            r11.<init>(r10)
            return r11
        L64:
            r10 = 0
            throw r10
    }
}
