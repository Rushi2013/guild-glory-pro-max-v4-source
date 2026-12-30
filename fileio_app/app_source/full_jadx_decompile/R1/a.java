package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final R1.u f2775a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final R1.u f2776b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final R1.u f2777c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final R1.u f2778d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final R1.u f2779e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final R1.u f2780f = null;

    static {
            R1.u r0 = new R1.u
            java.lang.String r1 = "NO_DECISION"
            r2 = 0
            r0.<init>(r1, r2)
            R1.a.f2775a = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "CLOSED"
            r2 = 0
            r0.<init>(r1, r2)
            R1.a.f2776b = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "UNDEFINED"
            r2 = 0
            r0.<init>(r1, r2)
            R1.a.f2777c = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "REUSABLE_CLAIMED"
            r0.<init>(r1, r2)
            R1.a.f2778d = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "CONDITION_FALSE"
            r2 = 0
            r0.<init>(r1, r2)
            R1.a.f2779e = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "NO_THREAD_ELEMENTS"
            r2 = 0
            r0.<init>(r1, r2)
            R1.a.f2780f = r0
            return
    }

    public static final M1.C0149o a(kotlin.jvm.functions.Function1 r2, java.lang.Object r3, M1.C0149o r4) {
            r2.invoke(r3)     // Catch: java.lang.Throwable -> L4
            goto L10
        L4:
            r2 = move-exception
            if (r4 == 0) goto L11
            java.lang.Throwable r0 = r4.getCause()
            if (r0 == r2) goto L11
            Y.f.h(r4, r2)
        L10:
            return r4
        L11:
            M1.o r4 = new M1.o
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Exception in undelivered element handler for "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3, r2)
            return r4
    }

    public static final java.lang.Object b(R1.s r4, long r5, kotlin.jvm.functions.Function2 r7) {
        L0:
            long r0 = r4.f2815f
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto Le
            boolean r0 = r4.c()
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return r4
        Le:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = R1.c.f2782d
            java.lang.Object r0 = r0.get(r4)
            R1.u r1 = R1.a.f2776b
            if (r0 != r1) goto L19
            return r1
        L19:
            R1.c r0 = (R1.c) r0
            R1.s r0 = (R1.s) r0
            if (r0 == 0) goto L21
        L1f:
            r4 = r0
            goto L0
        L21:
            long r0 = r4.f2815f
            r2 = 1
            long r0 = r0 + r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r7.invoke(r0, r4)
            R1.s r0 = (R1.s) r0
        L30:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.c.f2782d
            r2 = 0
            boolean r2 = r1.compareAndSet(r4, r2, r0)
            if (r2 == 0) goto L43
            boolean r1 = r4.c()
            if (r1 == 0) goto L1f
            r4.d()
            goto L1f
        L43:
            java.lang.Object r1 = r1.get(r4)
            if (r1 == 0) goto L30
            goto L0
    }

    public static final R1.s c(java.lang.Object r1) {
            R1.u r0 = R1.a.f2776b
            if (r1 == r0) goto L7
            R1.s r1 = (R1.s) r1
            return r1
        L7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Does not contain segment"
            r1.<init>(r0)
            throw r1
    }

    public static final void d(java.lang.Throwable r4, v1.i r5) {
            java.util.List r0 = R1.e.f2785a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            M1.u r1 = (M1.InterfaceC0154u) r1
            r1.y(r4, r5)     // Catch: java.lang.Throwable -> L16
            goto L6
        L16:
            r1 = move-exception
            if (r4 != r1) goto L1b
            r2 = r4
            goto L25
        L1b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Exception while trying to handle coroutine exception"
            r2.<init>(r3, r1)
            Y.f.h(r2, r4)
        L25:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r3 = r1.getUncaughtExceptionHandler()
            r3.uncaughtException(r1, r2)
            goto L6
        L31:
            R1.f r0 = new R1.f     // Catch: java.lang.Throwable -> L39
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L39
            Y.f.h(r4, r0)     // Catch: java.lang.Throwable -> L39
        L39:
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r0 = r5.getUncaughtExceptionHandler()
            r0.uncaughtException(r5, r4)
            return
    }

    public static final boolean e(java.lang.Object r1) {
            R1.u r0 = R1.a.f2776b
            if (r1 != r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            return r1
    }

    public static final java.lang.Object f(java.lang.Object r2, java.lang.Object r3) {
            if (r2 != 0) goto L4
            r2 = r3
            goto L1c
        L4:
            boolean r0 = r2 instanceof java.util.ArrayList
            if (r0 == 0) goto Lf
            r0 = r2
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r3)
            goto L1c
        Lf:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            r0.add(r2)
            r0.add(r3)
            r2 = r0
        L1c:
            return r2
    }

    public static final void g(v1.i r2, java.lang.Object r3) {
            R1.u r0 = R1.a.f2780f
            if (r3 != r0) goto L5
            return
        L5:
            boolean r0 = r3 instanceof R1.y
            r1 = 0
            if (r0 == 0) goto L1e
            R1.y r3 = (R1.y) r3
            M1.m0[] r2 = r3.f2827b
            int r0 = r2.length
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L14
            return
        L14:
            r2 = r2[r0]
            D1.i.b(r1)
            java.lang.Object[] r2 = r3.f2826a
            r2 = r2[r0]
            throw r1
        L1e:
            R1.w r3 = R1.w.f2821g
            java.lang.Object r2 = r2.g(r1, r3)
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"
            D1.i.c(r2, r3)
            A.AbstractC0016m.m(r2)
            throw r1
    }

    public static final void h(v1.d r6, java.lang.Object r7, kotlin.jvm.functions.Function1 r8) {
            boolean r0 = r6 instanceof R1.g
            if (r0 == 0) goto Lb6
            R1.g r6 = (R1.g) r6
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r7)
            if (r0 != 0) goto L16
            if (r8 == 0) goto L14
            M1.n r0 = new M1.n
            r0.<init>(r7, r8)
            goto L1d
        L14:
            r0 = r7
            goto L1d
        L16:
            M1.m r8 = new M1.m
            r1 = 0
            r8.<init>(r0, r1)
            r0 = r8
        L1d:
            x1.c r8 = r6.f2789h
            r8.l()
            M1.s r1 = r6.f2788g
            boolean r2 = r1.k()
            r3 = 1
            if (r2 == 0) goto L38
            r6.f2790i = r0
            r6.f1954f = r3
            v1.i r7 = r8.l()
            r1.i(r7, r6)
            goto Lb9
        L38:
            M1.L r1 = M1.n0.a()
            boolean r2 = r1.t()
            if (r2 == 0) goto L4b
            r6.f2790i = r0
            r6.f1954f = r3
            r1.m(r6)
            goto Lb9
        L4b:
            r1.r(r3)
            r2 = 0
            v1.i r4 = r8.l()     // Catch: java.lang.Throwable -> L72
            M1.t r5 = M1.C0153t.f2034e     // Catch: java.lang.Throwable -> L72
            v1.g r4 = r4.j(r5)     // Catch: java.lang.Throwable -> L72
            M1.U r4 = (M1.U) r4     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L74
            boolean r5 = r4.b()     // Catch: java.lang.Throwable -> L72
            if (r5 != 0) goto L74
            java.util.concurrent.CancellationException r7 = r4.e()     // Catch: java.lang.Throwable -> L72
            r6.b(r0, r7)     // Catch: java.lang.Throwable -> L72
            r1.i r7 = Y.d.O(r7)     // Catch: java.lang.Throwable -> L72
            r6.r(r7)     // Catch: java.lang.Throwable -> L72
            goto L96
        L72:
            r7 = move-exception
            goto Lad
        L74:
            java.lang.Object r0 = r6.f2791j     // Catch: java.lang.Throwable -> L72
            v1.i r4 = r8.l()     // Catch: java.lang.Throwable -> L72
            java.lang.Object r0 = m(r4, r0)     // Catch: java.lang.Throwable -> L72
            R1.u r5 = R1.a.f2780f     // Catch: java.lang.Throwable -> L72
            if (r0 == r5) goto L87
            M1.q0 r5 = M1.AbstractC0157x.v(r8, r4, r0)     // Catch: java.lang.Throwable -> L72
            goto L88
        L87:
            r5 = r2
        L88:
            r8.r(r7)     // Catch: java.lang.Throwable -> La0
            if (r5 == 0) goto L93
            boolean r7 = r5.h0()     // Catch: java.lang.Throwable -> L72
            if (r7 == 0) goto L96
        L93:
            g(r4, r0)     // Catch: java.lang.Throwable -> L72
        L96:
            boolean r7 = r1.x()     // Catch: java.lang.Throwable -> L72
            if (r7 != 0) goto L96
        L9c:
            r1.l(r3)
            goto Lb9
        La0:
            r7 = move-exception
            if (r5 == 0) goto La9
            boolean r8 = r5.h0()     // Catch: java.lang.Throwable -> L72
            if (r8 == 0) goto Lac
        La9:
            g(r4, r0)     // Catch: java.lang.Throwable -> L72
        Lac:
            throw r7     // Catch: java.lang.Throwable -> L72
        Lad:
            r6.f(r7, r2)     // Catch: java.lang.Throwable -> Lb1
            goto L9c
        Lb1:
            r6 = move-exception
            r1.l(r3)
            throw r6
        Lb6:
            r6.r(r7)
        Lb9:
            return
    }

    public static /* synthetic */ void i(java.lang.Object r1, v1.d r2) {
            r0 = 0
            h(r2, r1, r0)
            return
    }

    public static final long j(java.lang.String r4, long r5, long r7, long r9) {
            int r0 = R1.v.f2819a
            java.lang.String r0 = java.lang.System.getProperty(r4)     // Catch: java.lang.SecurityException -> L7
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lb
            goto L22
        Lb:
            java.lang.Long r5 = L1.n.p0(r0)
            r6 = 39
            java.lang.String r1 = "System property '"
            if (r5 == 0) goto L54
            long r2 = r5.longValue()
            int r5 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r5 > 0) goto L23
            int r5 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r5 > 0) goto L23
            r5 = r2
        L22:
            return r5
        L23:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "' should be in range "
            r0.append(r4)
            r0.append(r7)
            java.lang.String r4 = ".."
            r0.append(r4)
            r0.append(r9)
            java.lang.String r4 = ", but is '"
            r0.append(r4)
            r0.append(r2)
            r0.append(r6)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L54:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r1)
            r7.append(r4)
            java.lang.String r4 = "' has unrecognized value '"
            r7.append(r4)
            r7.append(r0)
            r7.append(r6)
            java.lang.String r4 = r7.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public static int k(java.lang.String r7, int r8, int r9, int r10, int r11) {
            r0 = r11 & 4
            if (r0 == 0) goto L5
            r9 = 1
        L5:
            r11 = r11 & 8
            if (r11 == 0) goto Lc
            r10 = 2147483647(0x7fffffff, float:NaN)
        Lc:
            long r1 = (long) r8
            long r3 = (long) r9
            long r5 = (long) r10
            r0 = r7
            long r7 = j(r0, r1, r3, r5)
            int r7 = (int) r7
            return r7
    }

    public static final java.lang.Object l(v1.i r2) {
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            R1.w r1 = R1.w.f2820f
            java.lang.Object r2 = r2.g(r0, r1)
            D1.i.b(r2)
            return r2
    }

    public static final java.lang.Object m(v1.i r1, java.lang.Object r2) {
            if (r2 != 0) goto L6
            java.lang.Object r2 = l(r1)
        L6:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r2 != r0) goto L10
            R1.u r1 = R1.a.f2780f
            goto L25
        L10:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L26
            R1.y r0 = new R1.y
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.<init>(r2, r1)
            R1.w r2 = R1.w.f2822h
            java.lang.Object r1 = r1.g(r0, r2)
        L25:
            return r1
        L26:
            A.AbstractC0016m.m(r2)
            r1 = 0
            throw r1
    }
}
