package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends java.lang.Thread {

    /* renamed from: l  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2906l = null;

    /* renamed from: d  reason: collision with root package name */
    public final T1.m f2907d;

    /* renamed from: e  reason: collision with root package name */
    public final D1.t f2908e;

    /* renamed from: f  reason: collision with root package name */
    public int f2909f;

    /* renamed from: g  reason: collision with root package name */
    public long f2910g;

    /* renamed from: h  reason: collision with root package name */
    public long f2911h;

    /* renamed from: i  reason: collision with root package name */
    public int f2912i;
    private volatile int indexInArray;

    /* renamed from: j  reason: collision with root package name */
    public boolean f2913j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ T1.b f2914k;
    private volatile java.lang.Object nextParkedWorker;
    private volatile int workerCtl;

    static {
            java.lang.Class<T1.a> r0 = T1.a.class
            java.lang.String r1 = "workerCtl"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            T1.a.f2906l = r0
            return
    }

    public a(T1.b r1, int r2) {
            r0 = this;
            r0.f2914k = r1
            r0.<init>()
            r1 = 1
            r0.setDaemon(r1)
            T1.m r1 = new T1.m
            r1.<init>()
            r0.f2907d = r1
            D1.t r1 = new D1.t
            r1.<init>()
            r0.f2908e = r1
            r1 = 4
            r0.f2909f = r1
            R1.u r1 = T1.b.f2918n
            r0.nextParkedWorker = r1
            G1.d r1 = G1.e.f1658d
            r1.getClass()
            G1.a r1 = G1.e.f1659e
            java.util.Random r1 = r1.a()
            int r1 = r1.nextInt()
            r0.f2912i = r1
            r0.f(r2)
            return
    }

    public final T1.h a(boolean r12) {
            r11 = this;
            int r0 = r11.f2909f
            r1 = 1
            r2 = 0
            T1.m r3 = r11.f2907d
            T1.b r4 = r11.f2914k
            if (r0 != r1) goto Lc
            goto L86
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2916l
        Le:
            T1.b r6 = r11.f2914k
            long r7 = r0.get(r6)
            r9 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r9 = r9 & r7
            r5 = 42
            long r9 = r9 >> r5
            int r5 = (int) r9
            if (r5 != 0) goto L75
            r3.getClass()
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = T1.m.f2944b
            java.lang.Object r0 = r12.get(r3)
            T1.h r0 = (T1.h) r0
            if (r0 != 0) goto L2e
            goto L43
        L2e:
            T1.i r5 = r0.f2932e
            int r5 = r5.f2933a
            if (r5 != r1) goto L43
        L34:
            boolean r5 = r12.compareAndSet(r3, r0, r2)
            if (r5 == 0) goto L3c
            r2 = r0
            goto L63
        L3c:
            java.lang.Object r5 = r12.get(r3)
            if (r5 == r0) goto L34
            goto L23
        L43:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = T1.m.f2946d
            int r12 = r12.get(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = T1.m.f2945c
            int r0 = r0.get(r3)
        L4f:
            if (r12 == r0) goto L63
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = T1.m.f2947e
            int r5 = r5.get(r3)
            if (r5 != 0) goto L5a
            goto L63
        L5a:
            int r0 = r0 + (-1)
            T1.h r5 = r3.c(r0, r1)
            if (r5 == 0) goto L4f
            r2 = r5
        L63:
            if (r2 != 0) goto L74
            T1.e r12 = r4.f2924i
            java.lang.Object r12 = r12.d()
            r2 = r12
            T1.h r2 = (T1.h) r2
            if (r2 != 0) goto L74
            T1.h r2 = r11.i(r1)
        L74:
            return r2
        L75:
            r9 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r9 = r7 - r9
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = T1.b.f2916l
            boolean r5 = r5.compareAndSet(r6, r7, r9)
            if (r5 == 0) goto Le
            r11.f2909f = r1
        L86:
            if (r12 == 0) goto Lba
            int r12 = r4.f2919d
            int r12 = r12 * 2
            int r12 = r11.d(r12)
            if (r12 != 0) goto L93
            goto L94
        L93:
            r1 = 0
        L94:
            if (r1 == 0) goto L9d
            T1.h r12 = r11.e()
            if (r12 == 0) goto L9d
            goto Lc6
        L9d:
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = T1.m.f2944b
            java.lang.Object r12 = r12.getAndSet(r3, r2)
            T1.h r12 = (T1.h) r12
            if (r12 != 0) goto Lae
            T1.h r12 = r3.b()
        Lae:
            if (r12 == 0) goto Lb1
            goto Lc6
        Lb1:
            if (r1 != 0) goto Lc1
            T1.h r12 = r11.e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lba:
            T1.h r12 = r11.e()
            if (r12 == 0) goto Lc1
            goto Lc6
        Lc1:
            r12 = 3
            T1.h r12 = r11.i(r12)
        Lc6:
            return r12
    }

    public final int b() {
            r1 = this;
            int r0 = r1.indexInArray
            return r0
    }

    public final java.lang.Object c() {
            r1 = this;
            java.lang.Object r0 = r1.nextParkedWorker
            return r0
    }

    public final int d(int r4) {
            r3 = this;
            int r0 = r3.f2912i
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >> 17
            r0 = r0 ^ r1
            int r1 = r0 << 5
            r0 = r0 ^ r1
            r3.f2912i = r0
            int r1 = r4 + (-1)
            r2 = r1 & r4
            if (r2 != 0) goto L16
            r4 = r0 & r1
            return r4
        L16:
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r1
            int r0 = r0 % r4
            return r0
    }

    public final T1.h e() {
            r2 = this;
            r0 = 2
            int r0 = r2.d(r0)
            T1.b r1 = r2.f2914k
            if (r0 != 0) goto L1d
            T1.e r0 = r1.f2923h
            java.lang.Object r0 = r0.d()
            T1.h r0 = (T1.h) r0
            if (r0 == 0) goto L14
            return r0
        L14:
            T1.e r0 = r1.f2924i
            java.lang.Object r0 = r0.d()
            T1.h r0 = (T1.h) r0
            return r0
        L1d:
            T1.e r0 = r1.f2924i
            java.lang.Object r0 = r0.d()
            T1.h r0 = (T1.h) r0
            if (r0 == 0) goto L28
            return r0
        L28:
            T1.e r0 = r1.f2923h
            java.lang.Object r0 = r0.d()
            T1.h r0 = (T1.h) r0
            return r0
    }

    public final void f(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            T1.b r1 = r2.f2914k
            java.lang.String r1 = r1.f2922g
            r0.append(r1)
            java.lang.String r1 = "-worker-"
            r0.append(r1)
            if (r3 != 0) goto L16
            java.lang.String r1 = "TERMINATED"
            goto L1a
        L16:
            java.lang.String r1 = java.lang.String.valueOf(r3)
        L1a:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.setName(r0)
            r2.indexInArray = r3
            return
    }

    public final void g(java.lang.Object r1) {
            r0 = this;
            r0.nextParkedWorker = r1
            return
    }

    public final boolean h(int r7) {
            r6 = this;
            int r0 = r6.f2909f
            r1 = 1
            if (r0 != r1) goto L6
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto L15
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = T1.b.f2916l
            r3 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            T1.b r5 = r6.f2914k
            r2.addAndGet(r5, r3)
        L15:
            if (r0 == r7) goto L19
            r6.f2909f = r7
        L19:
            return r1
    }

    public final T1.h i(int r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = T1.b.f2916l
            T1.b r3 = r0.f2914k
            long r4 = r2.get(r3)
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r2 = (int) r4
            r4 = 2
            r5 = 0
            if (r2 >= r4) goto L16
            return r5
        L16:
            int r6 = r0.d(r2)
            r10 = 0
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L20:
            if (r10 >= r2) goto Le7
            r15 = 1
            int r6 = r6 + r15
            if (r6 <= r2) goto L27
            r6 = r15
        L27:
            R1.q r4 = r3.f2925j
            java.lang.Object r4 = r4.b(r6)
            T1.a r4 = (T1.a) r4
            if (r4 == 0) goto Ldd
            if (r4 == r0) goto Ldd
            r7 = 3
            T1.m r4 = r4.f2907d
            if (r1 != r7) goto L3d
            T1.h r7 = r4.b()
            goto L69
        L3d:
            r4.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = T1.m.f2946d
            int r7 = r7.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = T1.m.f2945c
            int r8 = r8.get(r4)
            if (r1 != r15) goto L50
            r9 = r15
            goto L51
        L50:
            r9 = 0
        L51:
            if (r7 == r8) goto L5d
            if (r9 == 0) goto L5f
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = T1.m.f2947e
            int r13 = r13.get(r4)
            if (r13 != 0) goto L5f
        L5d:
            r7 = r5
            goto L69
        L5f:
            int r13 = r7 + 1
            T1.h r7 = r4.c(r7, r9)
            if (r7 != 0) goto L69
            r7 = r13
            goto L51
        L69:
            D1.t r13 = r0.f2908e
            if (r7 == 0) goto L76
            r13.f943d = r7
            r19 = r6
        L71:
            r6 = -1
        L73:
            r8 = -1
            goto Lb9
        L76:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = T1.m.f2944b
            java.lang.Object r14 = r7.get(r4)
            T1.h r14 = (T1.h) r14
            r18 = -2
            if (r14 != 0) goto L89
        L82:
            r21 = r18
            r19 = r6
            r6 = r21
            goto L73
        L89:
            T1.i r8 = r14.f2932e
            int r8 = r8.f2933a
            if (r8 != r15) goto L91
            r8 = r15
            goto L92
        L91:
            r8 = 2
        L92:
            r8 = r8 & r1
            if (r8 != 0) goto L96
            goto L82
        L96:
            T1.f r8 = T1.k.f2940f
            r8.getClass()
            long r8 = java.lang.System.nanoTime()
            r19 = r6
            long r5 = r14.f2931d
            long r8 = r8 - r5
            long r5 = T1.k.f2936b
            int r20 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r20 >= 0) goto Laf
            long r4 = r5 - r8
            r6 = r4
            r5 = 0
            goto L73
        Laf:
            r5 = 0
            boolean r6 = r7.compareAndSet(r4, r14, r5)
            if (r6 == 0) goto Lcf
            r13.f943d = r14
            goto L71
        Lb9:
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 != 0) goto Lc4
            java.lang.Object r1 = r13.f943d
            T1.h r1 = (T1.h) r1
            r13.f943d = r5
            return r1
        Lc4:
            r16 = 0
            int r4 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r4 <= 0) goto Ldf
            long r11 = java.lang.Math.min(r11, r6)
            goto Ldf
        Lcf:
            r8 = -1
            r16 = 0
            java.lang.Object r5 = r7.get(r4)
            if (r5 == r14) goto Laf
            r6 = r19
            r5 = 0
            goto L76
        Ldd:
            r19 = r6
        Ldf:
            int r10 = r10 + 1
            r6 = r19
            r4 = 2
            r5 = 0
            goto L20
        Le7:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r16 = 0
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 == 0) goto Lf3
            goto Lf5
        Lf3:
            r11 = r16
        Lf5:
            r0.f2911h = r11
            r1 = 0
            return r1
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
            r20 = this;
            r1 = r20
            r2 = 0
        L3:
            r0 = r2
        L4:
            T1.b r3 = r1.f2914k
            r3.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = T1.b.f2917m
            int r3 = r4.get(r3)
            r4 = 5
            if (r3 == 0) goto L15
        L12:
            r2 = r4
            goto L18d
        L15:
            int r3 = r1.f2909f
            if (r3 == r4) goto L12
            boolean r3 = r1.f2913j
            T1.h r3 = r1.a(r3)
            r5 = 3
            r6 = -2097152(0xffffffffffe00000, double:NaN)
            r8 = 0
            if (r3 == 0) goto L7c
            r1.f2911h = r8
            T1.i r0 = r3.f2932e
            int r10 = r0.f2933a
            r1.f2910g = r8
            int r0 = r1.f2909f
            r8 = 2
            if (r0 != r5) goto L36
            r1.f2909f = r8
        L36:
            T1.b r5 = r1.f2914k
            if (r10 != 0) goto L3b
            goto L58
        L3b:
            boolean r0 = r1.h(r8)
            if (r0 == 0) goto L58
            boolean r0 = r5.f()
            if (r0 == 0) goto L48
            goto L58
        L48:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2916l
            long r8 = r0.get(r5)
            boolean r0 = r5.e(r8)
            if (r0 == 0) goto L55
            goto L58
        L55:
            r5.f()
        L58:
            r5.getClass()
            r3.run()     // Catch: java.lang.Throwable -> L5f
            goto L6c
        L5f:
            r0 = move-exception
            r3 = r0
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r8 = r0.getUncaughtExceptionHandler()
            r8.uncaughtException(r0, r3)
        L6c:
            if (r10 != 0) goto L6f
            goto L3
        L6f:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = T1.b.f2916l
            r0.addAndGet(r5, r6)
            int r0 = r1.f2909f
            if (r0 == r4) goto L3
            r0 = 4
            r1.f2909f = r0
            goto L3
        L7c:
            r1.f2913j = r2
            long r10 = r1.f2911h
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            r10 = 1
            if (r3 == 0) goto L99
            if (r0 != 0) goto L8a
            r0 = r10
            goto L4
        L8a:
            r1.h(r5)
            java.lang.Thread.interrupted()
            long r3 = r1.f2911h
            java.util.concurrent.locks.LockSupport.parkNanos(r3)
            r1.f2911h = r8
            goto L3
        L99:
            java.lang.Object r3 = r1.nextParkedWorker
            R1.u r11 = T1.b.f2918n
            if (r3 == r11) goto La1
            r3 = r10
            goto La2
        La1:
            r3 = r2
        La2:
            r12 = 2097151(0x1fffff, double:1.0361303E-317)
            if (r3 != 0) goto Ld7
            T1.b r3 = r1.f2914k
            r3.getClass()
            java.lang.Object r4 = r1.nextParkedWorker
            if (r4 == r11) goto Lb2
            goto L4
        Lb2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r14 = T1.b.f2915k
            long r16 = r14.get(r3)
            long r4 = r16 & r12
            int r4 = (int) r4
            r8 = 2097152(0x200000, double:1.036131E-317)
            long r8 = r16 + r8
            long r8 = r8 & r6
            int r5 = r1.indexInArray
            R1.q r10 = r3.f2925j
            java.lang.Object r4 = r10.b(r4)
            r1.nextParkedWorker = r4
            long r4 = (long) r5
            long r18 = r8 | r4
            r15 = r3
            boolean r4 = r14.compareAndSet(r15, r16, r18)
            if (r4 == 0) goto Lb2
            goto L4
        Ld7:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = T1.a.f2906l
            r6 = -1
            r3.set(r1, r6)
        Ldd:
            java.lang.Object r3 = r1.nextParkedWorker
            R1.u r7 = T1.b.f2918n
            if (r3 == r7) goto L4
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = T1.a.f2906l
            int r7 = r3.get(r1)
            if (r7 != r6) goto L4
            T1.b r7 = r1.f2914k
            r7.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r11 = T1.b.f2917m
            int r7 = r11.get(r7)
            if (r7 == 0) goto Lfa
            goto L4
        Lfa:
            int r7 = r1.f2909f
            if (r7 != r4) goto L100
            goto L4
        L100:
            r1.h(r5)
            java.lang.Thread.interrupted()
            long r14 = r1.f2910g
            int r7 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r7 != 0) goto L117
            long r14 = java.lang.System.nanoTime()
            T1.b r7 = r1.f2914k
            long r4 = r7.f2921f
            long r14 = r14 + r4
            r1.f2910g = r14
        L117:
            T1.b r4 = r1.f2914k
            long r4 = r4.f2921f
            java.util.concurrent.locks.LockSupport.parkNanos(r4)
            long r4 = java.lang.System.nanoTime()
            long r14 = r1.f2910g
            long r4 = r4 - r14
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 < 0) goto L189
            r1.f2910g = r8
            T1.b r4 = r1.f2914k
            R1.q r5 = r4.f2925j
            monitor-enter(r5)
            int r7 = r11.get(r4)     // Catch: java.lang.Throwable -> L17a
            if (r7 == 0) goto L138
            r7 = r10
            goto L139
        L138:
            r7 = r2
        L139:
            if (r7 == 0) goto L13d
            monitor-exit(r5)
            goto L189
        L13d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = T1.b.f2916l     // Catch: java.lang.Throwable -> L17a
            long r14 = r7.get(r4)     // Catch: java.lang.Throwable -> L17a
            long r14 = r14 & r12
            int r11 = (int) r14     // Catch: java.lang.Throwable -> L17a
            int r14 = r4.f2919d     // Catch: java.lang.Throwable -> L17a
            if (r11 > r14) goto L14b
            monitor-exit(r5)
            goto L189
        L14b:
            boolean r3 = r3.compareAndSet(r1, r6, r10)     // Catch: java.lang.Throwable -> L17a
            if (r3 != 0) goto L153
            monitor-exit(r5)
            goto L189
        L153:
            int r3 = r1.indexInArray     // Catch: java.lang.Throwable -> L17a
            r1.f(r2)     // Catch: java.lang.Throwable -> L17a
            r4.d(r1, r3, r2)     // Catch: java.lang.Throwable -> L17a
            long r14 = r7.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L17a
            long r14 = r14 & r12
            int r7 = (int) r14     // Catch: java.lang.Throwable -> L17a
            if (r7 == r3) goto L17c
            R1.q r11 = r4.f2925j     // Catch: java.lang.Throwable -> L17a
            java.lang.Object r11 = r11.b(r7)     // Catch: java.lang.Throwable -> L17a
            D1.i.b(r11)     // Catch: java.lang.Throwable -> L17a
            T1.a r11 = (T1.a) r11     // Catch: java.lang.Throwable -> L17a
            R1.q r14 = r4.f2925j     // Catch: java.lang.Throwable -> L17a
            r14.c(r3, r11)     // Catch: java.lang.Throwable -> L17a
            r11.f(r3)     // Catch: java.lang.Throwable -> L17a
            r4.d(r11, r7, r3)     // Catch: java.lang.Throwable -> L17a
            goto L17c
        L17a:
            r0 = move-exception
            goto L187
        L17c:
            R1.q r3 = r4.f2925j     // Catch: java.lang.Throwable -> L17a
            r4 = 0
            r3.c(r7, r4)     // Catch: java.lang.Throwable -> L17a
            monitor-exit(r5)
            r3 = 5
            r1.f2909f = r3
            goto L189
        L187:
            monitor-exit(r5)
            throw r0
        L189:
            r4 = 5
            r5 = 3
            goto Ldd
        L18d:
            r1.h(r2)
            return
    }
}
