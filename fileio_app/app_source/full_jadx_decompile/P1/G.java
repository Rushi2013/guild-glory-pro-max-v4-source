package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends Q1.b implements P1.r, P1.InterfaceC0170e, Q1.p {

    /* renamed from: i  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2502i = null;
    private volatile java.lang.Object _state;

    /* renamed from: h  reason: collision with root package name */
    public int f2503h;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "_state"
            java.lang.Class<P1.G> r2 = P1.G.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            P1.G.f2502i = r0
            return
    }

    public G(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0._state = r1
            return
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r1, v1.d r2) {
            r0 = this;
            if (r1 != 0) goto L4
            R1.u r1 = Q1.c.f2721b
        L4:
            r2 = 0
            r0.g(r2, r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // Q1.b
    public final Q1.d c() {
            r1 = this;
            P1.H r0 = new P1.H
            r0.<init>()
            return r0
    }

    @Override // Q1.b
    public final Q1.d[] d() {
            r1 = this;
            r0 = 2
            P1.H[] r0 = new P1.H[r0]
            return r0
    }

    public final boolean g(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            monitor-enter(r10)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = P1.G.f2502i     // Catch: java.lang.Throwable -> L12
            java.lang.Object r1 = r0.get(r10)     // Catch: java.lang.Throwable -> L12
            r2 = 0
            if (r11 == 0) goto L15
            boolean r11 = D1.i.a(r1, r11)     // Catch: java.lang.Throwable -> L12
            if (r11 != 0) goto L15
            monitor-exit(r10)
            return r2
        L12:
            r11 = move-exception
            goto L8c
        L15:
            boolean r11 = D1.i.a(r1, r12)     // Catch: java.lang.Throwable -> L12
            r1 = 1
            if (r11 == 0) goto L1e
            monitor-exit(r10)
            return r1
        L1e:
            r0.set(r10, r12)     // Catch: java.lang.Throwable -> L12
            int r11 = r10.f2503h     // Catch: java.lang.Throwable -> L12
            r12 = r11 & 1
            if (r12 != 0) goto L86
            int r11 = r11 + r1
            r10.f2503h = r11     // Catch: java.lang.Throwable -> L12
            Q1.d[] r12 = r10.f2716d     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
        L2d:
            P1.H[] r12 = (P1.H[]) r12
            if (r12 == 0) goto L71
            int r0 = r12.length
            r3 = r2
        L33:
            if (r3 >= r0) goto L71
            r4 = r12[r3]
            if (r4 == 0) goto L6e
        L39:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = P1.H.f2504a
            java.lang.Object r6 = r5.get(r4)
            if (r6 != 0) goto L42
            goto L6e
        L42:
            R1.u r7 = P1.w.f2577c
            if (r6 != r7) goto L47
            goto L6e
        L47:
            R1.u r8 = P1.w.f2576b
            if (r6 != r8) goto L59
        L4b:
            boolean r8 = r5.compareAndSet(r4, r6, r7)
            if (r8 == 0) goto L52
            goto L6e
        L52:
            java.lang.Object r8 = r5.get(r4)
            if (r8 == r6) goto L4b
            goto L39
        L59:
            boolean r7 = r5.compareAndSet(r4, r6, r8)
            if (r7 == 0) goto L67
            M1.f r6 = (M1.C0140f) r6
            r1.m r4 = r1.C0871m.f7018a
            r6.r(r4)
            goto L6e
        L67:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r6) goto L59
            goto L39
        L6e:
            int r3 = r3 + 1
            goto L33
        L71:
            monitor-enter(r10)
            int r12 = r10.f2503h     // Catch: java.lang.Throwable -> L7b
            if (r12 != r11) goto L7d
            int r11 = r11 + r1
            r10.f2503h = r11     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r10)
            return r1
        L7b:
            r11 = move-exception
            goto L84
        L7d:
            Q1.d[] r11 = r10.f2716d     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r10)
            r9 = r12
            r12 = r11
            r11 = r9
            goto L2d
        L84:
            monitor-exit(r10)
            throw r11
        L86:
            int r11 = r11 + 2
            r10.f2503h = r11     // Catch: java.lang.Throwable -> L12
            monitor-exit(r10)
            return r1
        L8c:
            monitor-exit(r10)
            throw r11
    }

    @Override // P1.E
    public final java.lang.Object getValue() {
            r2 = this;
            R1.u r0 = Q1.c.f2721b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = P1.G.f2502i
            java.lang.Object r1 = r1.get(r2)
            if (r1 != r0) goto Lb
            r1 = 0
        Lb:
            return r1
    }

    @Override // Q1.p
    public final P1.InterfaceC0170e h(v1.i r3, int r4, int r5) {
            r2 = this;
            r0 = 2
            if (r4 < 0) goto L6
            if (r4 >= r0) goto L6
            goto L9
        L6:
            r1 = -2
            if (r4 != r1) goto Ld
        L9:
            if (r5 != r0) goto Ld
        Lb:
            r0 = r2
            goto L1b
        Ld:
            if (r4 == 0) goto L12
            r0 = -3
            if (r4 != r0) goto L16
        L12:
            r0 = 1
            if (r5 != r0) goto L16
            goto Lb
        L16:
            Q1.i r0 = new Q1.i
            r0.<init>(r2, r3, r4, r5)
        L1b:
            return r0
    }

    @Override // P1.InterfaceC0170e
    public final java.lang.Object i(P1.InterfaceC0171f r17, v1.d r18) {
            r16 = this;
            r0 = r18
            boolean r1 = r0 instanceof P1.F
            if (r1 == 0) goto L17
            r1 = r0
            P1.F r1 = (P1.F) r1
            int r2 = r1.f2501n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f2501n = r2
            r2 = r16
            goto L1e
        L17:
            P1.F r1 = new P1.F
            r2 = r16
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.f2499l
            w1.a r3 = w1.a.f7763d
            int r4 = r1.f2501n
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L61
            if (r4 == r8) goto L57
            if (r4 == r7) goto L49
            if (r4 != r6) goto L41
            java.lang.Object r4 = r1.f2498k
            M1.U r9 = r1.f2497j
            P1.H r10 = r1.f2496i
            P1.f r11 = r1.f2495h
            P1.G r12 = r1.f2494g
            Y.d.o0(r0)     // Catch: java.lang.Throwable -> L3e
            r0 = r4
            goto L7e
        L3e:
            r0 = move-exception
            goto Lfe
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            java.lang.Object r4 = r1.f2498k
            M1.U r9 = r1.f2497j
            P1.H r10 = r1.f2496i
            P1.f r11 = r1.f2495h
            P1.G r12 = r1.f2494g
            Y.d.o0(r0)     // Catch: java.lang.Throwable -> L3e
            goto Lb4
        L57:
            P1.H r10 = r1.f2496i
            P1.f r4 = r1.f2495h
            P1.G r12 = r1.f2494g
            Y.d.o0(r0)     // Catch: java.lang.Throwable -> L3e
            goto L6e
        L61:
            Y.d.o0(r0)
            Q1.d r0 = r16.b()
            P1.H r0 = (P1.H) r0
            r4 = r17
            r10 = r0
            r12 = r2
        L6e:
            v1.i r0 = r1.f7892e     // Catch: java.lang.Throwable -> L3e
            D1.i.b(r0)     // Catch: java.lang.Throwable -> L3e
            M1.t r9 = M1.C0153t.f2034e     // Catch: java.lang.Throwable -> L3e
            v1.g r0 = r0.j(r9)     // Catch: java.lang.Throwable -> L3e
            M1.U r0 = (M1.U) r0     // Catch: java.lang.Throwable -> L3e
            r9 = r0
            r11 = r4
            r0 = 0
        L7e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = P1.G.f2502i     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r4.get(r12)     // Catch: java.lang.Throwable -> L3e
            if (r9 == 0) goto L92
            boolean r13 = r9.b()     // Catch: java.lang.Throwable -> L3e
            if (r13 == 0) goto L8d
            goto L92
        L8d:
            java.util.concurrent.CancellationException r0 = r9.e()     // Catch: java.lang.Throwable -> L3e
            throw r0     // Catch: java.lang.Throwable -> L3e
        L92:
            if (r0 == 0) goto L9a
            boolean r13 = r0.equals(r4)     // Catch: java.lang.Throwable -> L3e
            if (r13 != 0) goto Lb5
        L9a:
            R1.u r0 = Q1.c.f2721b     // Catch: java.lang.Throwable -> L3e
            if (r4 != r0) goto La0
            r0 = 0
            goto La1
        La0:
            r0 = r4
        La1:
            r1.f2494g = r12     // Catch: java.lang.Throwable -> L3e
            r1.f2495h = r11     // Catch: java.lang.Throwable -> L3e
            r1.f2496i = r10     // Catch: java.lang.Throwable -> L3e
            r1.f2497j = r9     // Catch: java.lang.Throwable -> L3e
            r1.f2498k = r4     // Catch: java.lang.Throwable -> L3e
            r1.f2501n = r7     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r0 = r11.a(r0, r1)     // Catch: java.lang.Throwable -> L3e
            if (r0 != r3) goto Lb4
            return r3
        Lb4:
            r0 = r4
        Lb5:
            r10.getClass()     // Catch: java.lang.Throwable -> L3e
            R1.u r4 = P1.w.f2576b     // Catch: java.lang.Throwable -> L3e
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = P1.H.f2504a     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r13 = r13.getAndSet(r10, r4)     // Catch: java.lang.Throwable -> L3e
            D1.i.b(r13)     // Catch: java.lang.Throwable -> L3e
            R1.u r14 = P1.w.f2577c     // Catch: java.lang.Throwable -> L3e
            if (r13 != r14) goto Lc8
            goto L7e
        Lc8:
            r1.f2494g = r12     // Catch: java.lang.Throwable -> L3e
            r1.f2495h = r11     // Catch: java.lang.Throwable -> L3e
            r1.f2496i = r10     // Catch: java.lang.Throwable -> L3e
            r1.f2497j = r9     // Catch: java.lang.Throwable -> L3e
            r1.f2498k = r0     // Catch: java.lang.Throwable -> L3e
            r1.f2501n = r6     // Catch: java.lang.Throwable -> L3e
            M1.f r13 = new M1.f     // Catch: java.lang.Throwable -> L3e
            v1.d r14 = Y.h.w(r1)     // Catch: java.lang.Throwable -> L3e
            r13.<init>(r8, r14)     // Catch: java.lang.Throwable -> L3e
            r13.q()     // Catch: java.lang.Throwable -> L3e
        Le0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = P1.H.f2504a     // Catch: java.lang.Throwable -> L3e
            boolean r15 = r14.compareAndSet(r10, r4, r13)     // Catch: java.lang.Throwable -> L3e
            r1.m r5 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> L3e
            if (r15 == 0) goto Leb
            goto Lf4
        Leb:
            java.lang.Object r14 = r14.get(r10)     // Catch: java.lang.Throwable -> L3e
            if (r14 == r4) goto Le0
            r13.r(r5)     // Catch: java.lang.Throwable -> L3e
        Lf4:
            java.lang.Object r4 = r13.p()     // Catch: java.lang.Throwable -> L3e
            if (r4 != r3) goto Lfb
            r5 = r4
        Lfb:
            if (r5 != r3) goto L7e
            return r3
        Lfe:
            r12.e(r10)
            throw r0
    }
}
