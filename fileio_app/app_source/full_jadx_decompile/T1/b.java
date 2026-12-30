package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements java.util.concurrent.Executor, java.io.Closeable {

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2915k = null;

    /* renamed from: l  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicLongFieldUpdater f2916l = null;

    /* renamed from: m  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2917m = null;

    /* renamed from: n  reason: collision with root package name */
    public static final R1.u f2918n = null;
    private volatile int _isTerminated;
    private volatile long controlState;

    /* renamed from: d  reason: collision with root package name */
    public final int f2919d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2920e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2921f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.String f2922g;

    /* renamed from: h  reason: collision with root package name */
    public final T1.e f2923h;

    /* renamed from: i  reason: collision with root package name */
    public final T1.e f2924i;

    /* renamed from: j  reason: collision with root package name */
    public final R1.q f2925j;
    private volatile long parkedWorkersStack;

    static {
            java.lang.Class<T1.b> r0 = T1.b.class
            java.lang.String r1 = "parkedWorkersStack"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            T1.b.f2915k = r1
            java.lang.String r1 = "controlState"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            T1.b.f2916l = r1
            java.lang.String r1 = "_isTerminated"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            T1.b.f2917m = r0
            R1.u r0 = new R1.u
            java.lang.String r1 = "NOT_IN_STACK"
            r2 = 0
            r0.<init>(r1, r2)
            T1.b.f2918n = r0
            return
    }

    public b(int r3, int r4, long r5, java.lang.String r7) {
            r2 = this;
            r2.<init>()
            r2.f2919d = r3
            r2.f2920e = r4
            r2.f2921f = r5
            r2.f2922g = r7
            r7 = 1
            if (r3 < r7) goto L88
            java.lang.String r7 = "Max pool size "
            if (r4 < r3) goto L78
            r0 = 2097150(0x1ffffe, float:2.938733E-39)
            if (r4 > r0) goto L5d
            r0 = 0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 <= 0) goto L40
            T1.e r4 = new T1.e
            r4.<init>()
            r2.f2923h = r4
            T1.e r4 = new T1.e
            r4.<init>()
            r2.f2924i = r4
            R1.q r4 = new R1.q
            int r5 = r3 + 1
            int r5 = r5 * 2
            r4.<init>(r5)
            r2.f2925j = r4
            long r3 = (long) r3
            r5 = 42
            long r3 = r3 << r5
            r2.controlState = r3
            r3 = 0
            r2._isTerminated = r3
            return
        L40:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Idle worker keep alive time "
            r3.<init>(r4)
            r3.append(r5)
            java.lang.String r4 = " must be positive"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L5d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            r3.append(r4)
            java.lang.String r4 = " should not exceed maximal supported number of threads 2097150"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L78:
            java.lang.String r5 = " should be greater than or equals to core pool size "
            java.lang.String r3 = A.AbstractC0016m.e(r7, r4, r5, r3)
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L88:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Core pool size "
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = " should be at least 1"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static /* synthetic */ void c(T1.b r1, java.lang.Runnable r2, boolean r3, int r4) {
            T1.i r0 = T1.k.f2941g
            r4 = r4 & 4
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            r1.b(r2, r0, r3)
            return
    }

    public final int a() {
            r11 = this;
            R1.q r0 = r11.f2925j
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = T1.b.f2917m     // Catch: java.lang.Throwable -> L6d
            int r1 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto Lf
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            if (r1 == 0) goto L15
            monitor-exit(r0)
            r0 = -1
            return r0
        L15:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = T1.b.f2916l     // Catch: java.lang.Throwable -> L6d
            long r4 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r8 = r4 & r6
            int r8 = (int) r8     // Catch: java.lang.Throwable -> L6d
            r9 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r4 = r4 & r9
            r9 = 21
            long r4 = r4 >> r9
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L6d
            int r4 = r8 - r4
            if (r4 >= 0) goto L30
            r4 = r2
        L30:
            int r5 = r11.f2919d     // Catch: java.lang.Throwable -> L6d
            if (r4 < r5) goto L36
            monitor-exit(r0)
            return r2
        L36:
            int r5 = r11.f2920e     // Catch: java.lang.Throwable -> L6d
            if (r8 < r5) goto L3c
            monitor-exit(r0)
            return r2
        L3c:
            long r8 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            long r8 = r8 & r6
            int r2 = (int) r8     // Catch: java.lang.Throwable -> L6d
            int r2 = r2 + r3
            if (r2 <= 0) goto L6f
            R1.q r5 = r11.f2925j     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r5.b(r2)     // Catch: java.lang.Throwable -> L6d
            if (r5 != 0) goto L6f
            T1.a r5 = new T1.a     // Catch: java.lang.Throwable -> L6d
            r5.<init>(r11, r2)     // Catch: java.lang.Throwable -> L6d
            R1.q r8 = r11.f2925j     // Catch: java.lang.Throwable -> L6d
            r8.c(r2, r5)     // Catch: java.lang.Throwable -> L6d
            long r8 = r1.incrementAndGet(r11)     // Catch: java.lang.Throwable -> L6d
            long r6 = r6 & r8
            int r1 = (int) r6
            if (r2 != r1) goto L65
            int r4 = r4 + r3
            monitor-exit(r0)
            r5.start()
            return r4
        L65:
            java.lang.String r1 = "Failed requirement."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6d
            throw r2     // Catch: java.lang.Throwable -> L6d
        L6d:
            r1 = move-exception
            goto L77
        L6f:
            java.lang.String r1 = "Failed requirement."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L6d
            throw r2     // Catch: java.lang.Throwable -> L6d
        L77:
            monitor-exit(r0)
            throw r1
    }

    public final void b(java.lang.Runnable r10, T1.i r11, boolean r12) {
            r9 = this;
            T1.f r0 = T1.k.f2940f
            r0.getClass()
            long r0 = java.lang.System.nanoTime()
            boolean r2 = r10 instanceof T1.h
            if (r2 == 0) goto L14
            T1.h r10 = (T1.h) r10
            r10.f2931d = r0
            r10.f2932e = r11
            goto L1a
        L14:
            T1.j r2 = new T1.j
            r2.<init>(r10, r0, r11)
            r10 = r2
        L1a:
            T1.i r11 = r10.f2932e
            int r11 = r11.f2933a
            r0 = 0
            r1 = 1
            if (r11 != r1) goto L24
            r11 = r1
            goto L25
        L24:
            r11 = r0
        L25:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = T1.b.f2916l
            if (r11 == 0) goto L31
            r3 = 2097152(0x200000, double:1.036131E-317)
            long r3 = r2.addAndGet(r9, r3)
            goto L33
        L31:
            r3 = 0
        L33:
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            boolean r6 = r5 instanceof T1.a
            r7 = 0
            if (r6 == 0) goto L3f
            T1.a r5 = (T1.a) r5
            goto L40
        L3f:
            r5 = r7
        L40:
            if (r5 == 0) goto L4b
            T1.b r6 = r5.f2914k
            boolean r6 = D1.i.a(r6, r9)
            if (r6 == 0) goto L4b
            goto L4c
        L4b:
            r5 = r7
        L4c:
            if (r5 != 0) goto L4f
            goto L7d
        L4f:
            int r6 = r5.f2909f
            r8 = 5
            if (r6 != r8) goto L55
            goto L7d
        L55:
            T1.i r8 = r10.f2932e
            int r8 = r8.f2933a
            if (r8 != 0) goto L5f
            r8 = 2
            if (r6 != r8) goto L5f
            goto L7d
        L5f:
            r5.f2913j = r1
            T1.m r6 = r5.f2907d
            if (r12 == 0) goto L6a
            T1.h r10 = r6.a(r10)
            goto L7d
        L6a:
            r6.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = T1.m.f2944b
            java.lang.Object r10 = r8.getAndSet(r6, r10)
            T1.h r10 = (T1.h) r10
            if (r10 != 0) goto L79
            r10 = r7
            goto L7d
        L79:
            T1.h r10 = r6.a(r10)
        L7d:
            if (r10 == 0) goto Lae
            T1.i r6 = r10.f2932e
            int r6 = r6.f2933a
            if (r6 != r1) goto L8c
            T1.e r6 = r9.f2924i
            boolean r10 = r6.a(r10)
            goto L92
        L8c:
            T1.e r6 = r9.f2923h
            boolean r10 = r6.a(r10)
        L92:
            if (r10 == 0) goto L95
            goto Lae
        L95:
            java.util.concurrent.RejectedExecutionException r10 = new java.util.concurrent.RejectedExecutionException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r9.f2922g
            r11.append(r12)
            java.lang.String r12 = " was terminated"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        Lae:
            if (r12 == 0) goto Lb3
            if (r5 == 0) goto Lb3
            r0 = r1
        Lb3:
            if (r11 == 0) goto Lca
            if (r0 == 0) goto Lb8
            goto Le2
        Lb8:
            boolean r10 = r9.f()
            if (r10 == 0) goto Lbf
            goto Le2
        Lbf:
            boolean r10 = r9.e(r3)
            if (r10 == 0) goto Lc6
            goto Le2
        Lc6:
            r9.f()
            goto Le2
        Lca:
            if (r0 == 0) goto Lcd
            return
        Lcd:
            boolean r10 = r9.f()
            if (r10 == 0) goto Ld4
            goto Le2
        Ld4:
            long r10 = r2.get(r9)
            boolean r10 = r9.e(r10)
            if (r10 == 0) goto Ldf
            goto Le2
        Ldf:
            r9.f()
        Le2:
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = T1.b.f2917m
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Laf
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof T1.a
            r3 = 0
            if (r1 == 0) goto L18
            T1.a r0 = (T1.a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            T1.b r1 = r0.f2914k
            boolean r1 = D1.i.a(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            R1.q r1 = r8.f2925j
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = T1.b.f2916l     // Catch: java.lang.Throwable -> Lc1
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L77
            r1 = r2
        L37:
            R1.q r5 = r8.f2925j
            java.lang.Object r5 = r5.b(r1)
            D1.i.b(r5)
            T1.a r5 = (T1.a) r5
            if (r5 == r0) goto L72
        L44:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L53
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L53:
            T1.m r5 = r5.f2907d
            T1.e r6 = r8.f2924i
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = T1.m.f2944b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            T1.h r7 = (T1.h) r7
            if (r7 == 0) goto L67
            r6.a(r7)
        L67:
            T1.h r7 = r5.b()
            if (r7 != 0) goto L6e
            goto L72
        L6e:
            r6.a(r7)
            goto L67
        L72:
            if (r1 == r4) goto L77
            int r1 = r1 + 1
            goto L37
        L77:
            T1.e r1 = r8.f2924i
            r1.b()
            T1.e r1 = r8.f2923h
            r1.b()
        L81:
            if (r0 == 0) goto L89
            T1.h r1 = r0.a(r2)
            if (r1 != 0) goto Lb0
        L89:
            T1.e r1 = r8.f2923h
            java.lang.Object r1 = r1.d()
            T1.h r1 = (T1.h) r1
            if (r1 != 0) goto Lb0
            T1.e r1 = r8.f2924i
            java.lang.Object r1 = r1.d()
            T1.h r1 = (T1.h) r1
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto La3
            r1 = 5
            r0.h(r1)
        La3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2915k
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2916l
            r0.set(r8, r1)
        Laf:
            return
        Lb0:
            r1.run()     // Catch: java.lang.Throwable -> Lb4
            goto L81
        Lb4:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L81
        Lc1:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public final void d(T1.a r8, int r9, int r10) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2915k
            long r3 = r0.get(r7)
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = 2097152(0x200000, double:1.036131E-317)
            long r1 = r1 + r3
            r5 = -2097152(0xffffffffffe00000, double:NaN)
            long r1 = r1 & r5
            if (r0 != r9) goto L35
            if (r10 != 0) goto L34
            java.lang.Object r0 = r8.c()
        L1b:
            R1.u r5 = T1.b.f2918n
            if (r0 != r5) goto L21
            r0 = -1
            goto L35
        L21:
            if (r0 != 0) goto L25
            r0 = 0
            goto L35
        L25:
            T1.a r0 = (T1.a) r0
            int r5 = r0.b()
            if (r5 == 0) goto L2f
            r0 = r5
            goto L35
        L2f:
            java.lang.Object r0 = r0.c()
            goto L1b
        L34:
            r0 = r10
        L35:
            if (r0 < 0) goto L0
            long r5 = (long) r0
            long r5 = r5 | r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = T1.b.f2915k
            r2 = r7
            boolean r0 = r1.compareAndSet(r2, r3, r5)
            if (r0 == 0) goto L0
            return
    }

    public final boolean e(long r4) {
            r3 = this;
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r4 = r4 & r1
            r1 = 21
            long r4 = r4 >> r1
            int r4 = (int) r4
            int r0 = r0 - r4
            r4 = 0
            if (r0 >= 0) goto L14
            r0 = r4
        L14:
            int r5 = r3.f2919d
            if (r0 >= r5) goto L27
            int r0 = r3.a()
            r1 = 1
            if (r0 != r1) goto L24
            if (r5 <= r1) goto L24
            r3.a()
        L24:
            if (r0 <= 0) goto L27
            return r1
        L27:
            return r4
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r3) {
            r2 = this;
            r0 = 6
            r1 = 0
            c(r2, r3, r1, r0)
            return
    }

    public final boolean f() {
            r12 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2915k
            long r2 = r0.get(r12)
            r4 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r2
            int r1 = (int) r4
            R1.q r4 = r12.f2925j
            java.lang.Object r1 = r4.b(r1)
            r6 = r1
            T1.a r6 = (T1.a) r6
            r7 = 0
            r8 = -1
            if (r6 != 0) goto L1a
            r6 = 0
            goto L46
        L1a:
            r4 = 2097152(0x200000, double:1.036131E-317)
            long r4 = r4 + r2
            r9 = -2097152(0xffffffffffe00000, double:NaN)
            long r4 = r4 & r9
            java.lang.Object r1 = r6.c()
        L26:
            R1.u r9 = T1.b.f2918n
            if (r1 != r9) goto L2c
            r10 = r8
            goto L38
        L2c:
            if (r1 != 0) goto L30
            r10 = r7
            goto L38
        L30:
            T1.a r1 = (T1.a) r1
            int r10 = r1.b()
            if (r10 == 0) goto L56
        L38:
            if (r10 < 0) goto L0
            long r10 = (long) r10
            long r4 = r4 | r10
            r1 = r12
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            r6.g(r9)
        L46:
            if (r6 != 0) goto L49
            return r7
        L49:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = T1.a.f2906l
            boolean r0 = r0.compareAndSet(r6, r8, r7)
            if (r0 == 0) goto L0
            java.util.concurrent.locks.LockSupport.unpark(r6)
            r0 = 1
            return r0
        L56:
            java.lang.Object r1 = r1.c()
            goto L26
    }

    public final java.lang.String toString() {
            r14 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            R1.q r1 = r14.f2925j
            int r2 = r1.a()
            r3 = 0
            r4 = 1
            r5 = r3
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r4
        L12:
            if (r9 >= r2) goto Lab
            java.lang.Object r10 = r1.b(r9)
            T1.a r10 = (T1.a) r10
            if (r10 != 0) goto L1e
            goto La7
        L1e:
            T1.m r11 = r10.f2907d
            r11.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = T1.m.f2944b
            java.lang.Object r12 = r12.get(r11)
            if (r12 == 0) goto L3a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = T1.m.f2945c
            int r12 = r12.get(r11)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = T1.m.f2946d
            int r11 = r13.get(r11)
            int r12 = r12 - r11
            int r12 = r12 + r4
            goto L47
        L3a:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = T1.m.f2945c
            int r12 = r12.get(r11)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = T1.m.f2946d
            int r11 = r13.get(r11)
            int r12 = r12 - r11
        L47:
            int r10 = r10.f2909f
            int r10 = m.AbstractC0457g.c(r10)
            if (r10 == 0) goto L91
            if (r10 == r4) goto L7a
            r11 = 2
            if (r10 == r11) goto L77
            r11 = 3
            if (r10 == r11) goto L5e
            r11 = 4
            if (r10 == r11) goto L5b
            goto La7
        L5b:
            int r8 = r8 + 1
            goto La7
        L5e:
            int r7 = r7 + 1
            if (r12 <= 0) goto La7
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 100
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
            goto La7
        L77:
            int r6 = r6 + 1
            goto La7
        L7a:
            int r5 = r5 + 1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 98
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
            goto La7
        L91:
            int r3 = r3 + 1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 99
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
        La7:
            int r9 = r9 + 1
            goto L12
        Lab:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = T1.b.f2916l
            long r1 = r1.get(r14)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r9 = r14.f2922g
            r4.append(r9)
            r9 = 64
            r4.append(r9)
            java.lang.String r9 = M1.AbstractC0157x.h(r14)
            r4.append(r9)
            java.lang.String r9 = "[Pool Size {core = "
            r4.append(r9)
            int r9 = r14.f2919d
            r4.append(r9)
            java.lang.String r10 = ", max = "
            r4.append(r10)
            int r10 = r14.f2920e
            r4.append(r10)
            java.lang.String r10 = "}, Worker States {CPU = "
            r4.append(r10)
            r4.append(r3)
            java.lang.String r3 = ", blocking = "
            r4.append(r3)
            r4.append(r5)
            java.lang.String r3 = ", parked = "
            r4.append(r3)
            r4.append(r6)
            java.lang.String r3 = ", dormant = "
            r4.append(r3)
            r4.append(r7)
            java.lang.String r3 = ", terminated = "
            r4.append(r3)
            r4.append(r8)
            java.lang.String r3 = "}, running workers queues = "
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = ", global CPU queue size = "
            r4.append(r0)
            T1.e r0 = r14.f2923h
            int r0 = r0.c()
            r4.append(r0)
            java.lang.String r0 = ", global blocking queue size = "
            r4.append(r0)
            T1.e r0 = r14.f2924i
            int r0 = r0.c()
            r4.append(r0)
            java.lang.String r0 = ", Control State {created workers= "
            r4.append(r0)
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r5 = r5 & r1
            int r0 = (int) r5
            r4.append(r0)
            java.lang.String r0 = ", blocking tasks = "
            r4.append(r0)
            r5 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r5 = r5 & r1
            r0 = 21
            long r5 = r5 >> r0
            int r0 = (int) r5
            r4.append(r0)
            java.lang.String r0 = ", CPUs acquired = "
            r4.append(r0)
            r5 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r0 = r1 & r5
            r2 = 42
            long r0 = r0 >> r2
            int r0 = (int) r0
            int r9 = r9 - r0
            r4.append(r9)
            java.lang.String r0 = "}]"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            return r0
    }
}
