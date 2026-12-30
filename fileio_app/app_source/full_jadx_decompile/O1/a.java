package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a implements M1.s0 {

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f2380d;

    /* renamed from: e  reason: collision with root package name */
    public M1.C0140f f2381e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ O1.b f2382f;

    public a(O1.b r1) {
            r0 = this;
            r0.<init>()
            r0.f2382f = r1
            R1.u r1 = O1.d.f2410p
            r0.f2380d = r1
            return
    }

    @Override // M1.s0
    public final void a(R1.s r2, int r3) {
            r1 = this;
            M1.f r0 = r1.f2381e
            if (r0 == 0) goto L7
            r0.a(r2, r3)
        L7:
            return
    }

    public final java.lang.Object b(x1.c r18) {
            r17 = this;
            r7 = r17
            r0 = 1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = O1.b.f2388k
            O1.b r14 = r7.f2382f
            java.lang.Object r1 = r1.get(r14)
            O1.j r1 = (O1.j) r1
        Ld:
            r14.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2383f
            long r2 = r2.get(r14)
            boolean r2 = r14.u(r2, r0)
            if (r2 == 0) goto L2d
            R1.u r0 = O1.d.f2406l
            r7.f2380d = r0
            java.lang.Throwable r0 = r14.o()
            if (r0 != 0) goto L2a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L160
        L2a:
            int r1 = R1.t.f2816a
            throw r0
        L2d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2384g
            long r15 = r2.getAndIncrement(r14)
            int r2 = O1.d.f2396b
            long r2 = (long) r2
            long r4 = r15 / r2
            long r2 = r15 % r2
            int r6 = (int) r2
            long r2 = r1.f2815f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L4a
            O1.j r2 = r14.n(r4, r1)
            if (r2 != 0) goto L48
            goto Ld
        L48:
            r4 = r2
            goto L4b
        L4a:
            r4 = r1
        L4b:
            r13 = 0
            r8 = r14
            r9 = r4
            r10 = r6
            r11 = r15
            java.lang.Object r1 = r8.C(r9, r10, r11, r13)
            R1.u r8 = O1.d.f2407m
            if (r1 == r8) goto L161
            R1.u r9 = O1.d.f2409o
            if (r1 != r9) goto L69
            long r1 = r14.r()
            int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r1 >= 0) goto L67
            r4.a()
        L67:
            r1 = r4
            goto Ld
        L69:
            R1.u r2 = O1.d.f2408n
            if (r1 != r2) goto L158
            O1.b r10 = r7.f2382f
            v1.d r1 = Y.h.w(r18)
            M1.f r11 = M1.AbstractC0157x.j(r1)
            r7.f2381e = r11     // Catch: java.lang.Throwable -> L9f
            r1 = r10
            r2 = r4
            r3 = r6
            r12 = r4
            r4 = r15
            r13 = r6
            r6 = r17
            java.lang.Object r1 = r1.C(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L9f
            if (r1 != r8) goto L8c
            r7.a(r12, r13)     // Catch: java.lang.Throwable -> L9f
            goto L14f
        L8c:
            r8 = 0
            v1.i r13 = r11.f2007h
            kotlin.jvm.functions.Function1 r6 = r10.f2393e
            if (r1 != r9) goto L13c
            long r1 = r10.r()     // Catch: java.lang.Throwable -> L9f
            int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r1 >= 0) goto La2
            r12.a()     // Catch: java.lang.Throwable -> L9f
            goto La2
        L9f:
            r0 = move-exception
            goto L154
        La2:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = O1.b.f2388k     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r1 = r1.get(r10)     // Catch: java.lang.Throwable -> L9f
            O1.j r1 = (O1.j) r1     // Catch: java.lang.Throwable -> L9f
        Laa:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2383f     // Catch: java.lang.Throwable -> L9f
            long r2 = r2.get(r10)     // Catch: java.lang.Throwable -> L9f
            boolean r2 = r10.u(r2, r0)     // Catch: java.lang.Throwable -> L9f
            if (r2 == 0) goto Ld7
            M1.f r0 = r7.f2381e     // Catch: java.lang.Throwable -> L9f
            D1.i.b(r0)     // Catch: java.lang.Throwable -> L9f
            r7.f2381e = r8     // Catch: java.lang.Throwable -> L9f
            R1.u r1 = O1.d.f2406l     // Catch: java.lang.Throwable -> L9f
            r7.f2380d = r1     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r1 = r14.o()     // Catch: java.lang.Throwable -> L9f
            if (r1 != 0) goto Lce
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L9f
            r0.r(r1)     // Catch: java.lang.Throwable -> L9f
            goto L14f
        Lce:
            r1.i r1 = Y.d.O(r1)     // Catch: java.lang.Throwable -> L9f
            r0.r(r1)     // Catch: java.lang.Throwable -> L9f
            goto L14f
        Ld7:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = O1.b.f2384g     // Catch: java.lang.Throwable -> L9f
            long r15 = r2.getAndIncrement(r10)     // Catch: java.lang.Throwable -> L9f
            int r2 = O1.d.f2396b     // Catch: java.lang.Throwable -> L9f
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L9f
            long r4 = r15 / r2
            long r2 = r15 % r2
            int r9 = (int) r2     // Catch: java.lang.Throwable -> L9f
            long r2 = r1.f2815f     // Catch: java.lang.Throwable -> L9f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lf4
            O1.j r2 = r10.n(r4, r1)     // Catch: java.lang.Throwable -> L9f
            if (r2 != 0) goto Lf2
            goto Laa
        Lf2:
            r12 = r2
            goto Lf5
        Lf4:
            r12 = r1
        Lf5:
            r1 = r10
            r2 = r12
            r3 = r9
            r4 = r15
            r0 = r6
            r6 = r17
            java.lang.Object r1 = r1.C(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L9f
            R1.u r2 = O1.d.f2407m     // Catch: java.lang.Throwable -> L9f
            if (r1 != r2) goto L108
            r7.a(r12, r9)     // Catch: java.lang.Throwable -> L9f
            goto L14f
        L108:
            R1.u r2 = O1.d.f2409o     // Catch: java.lang.Throwable -> L9f
            if (r1 != r2) goto L11b
            long r1 = r10.r()     // Catch: java.lang.Throwable -> L9f
            int r1 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r1 >= 0) goto L117
            r12.a()     // Catch: java.lang.Throwable -> L9f
        L117:
            r6 = r0
            r1 = r12
            r0 = 1
            goto Laa
        L11b:
            R1.u r2 = O1.d.f2408n     // Catch: java.lang.Throwable -> L9f
            if (r1 == r2) goto L134
            r12.a()     // Catch: java.lang.Throwable -> L9f
            r7.f2380d = r1     // Catch: java.lang.Throwable -> L9f
            r7.f2381e = r8     // Catch: java.lang.Throwable -> L9f
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L130
            P.h r8 = new P.h     // Catch: java.lang.Throwable -> L9f
            r3 = 1
            r8.<init>(r0, r1, r13, r3)     // Catch: java.lang.Throwable -> L9f
        L130:
            r11.w(r2, r8)     // Catch: java.lang.Throwable -> L9f
            goto L14f
        L134:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L9f
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L9f
            throw r0     // Catch: java.lang.Throwable -> L9f
        L13c:
            r0 = r6
            r12.a()     // Catch: java.lang.Throwable -> L9f
            r7.f2380d = r1     // Catch: java.lang.Throwable -> L9f
            r7.f2381e = r8     // Catch: java.lang.Throwable -> L9f
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L130
            P.h r8 = new P.h     // Catch: java.lang.Throwable -> L9f
            r3 = 1
            r8.<init>(r0, r1, r13, r3)     // Catch: java.lang.Throwable -> L9f
            goto L130
        L14f:
            java.lang.Object r0 = r11.p()
            return r0
        L154:
            r11.B()
            throw r0
        L158:
            r12 = r4
            r12.a()
            r7.f2380d = r1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L160:
            return r0
        L161:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unreachable"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object c() {
            r2 = this;
            java.lang.Object r0 = r2.f2380d
            R1.u r1 = O1.d.f2410p
            if (r0 == r1) goto L16
            r2.f2380d = r1
            R1.u r1 = O1.d.f2406l
            if (r0 == r1) goto Ld
            return r0
        Ld:
            O1.b r0 = r2.f2382f
            java.lang.Throwable r0 = r0.p()
            int r1 = R1.t.f2816a
            throw r0
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "`hasNext()` has not been invoked"
            r0.<init>(r1)
            throw r0
    }
}
