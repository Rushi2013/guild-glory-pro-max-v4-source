package P0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g implements java.util.concurrent.Future {

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f2479d = false;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.logging.Logger f2480e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final F1.a f2481f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final java.lang.Object f2482g = null;

    /* renamed from: a  reason: collision with root package name */
    public volatile java.lang.Object f2483a;

    /* renamed from: b  reason: collision with root package name */
    public volatile P0.c f2484b;

    /* renamed from: c  reason: collision with root package name */
    public volatile P0.f f2485c;

    static {
            java.lang.String r0 = "b"
            java.lang.String r1 = "a"
            java.lang.Class<P0.f> r2 = P0.f.class
            java.lang.String r3 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            P0.g.f2479d = r3
            java.lang.Class<P0.g> r3 = P0.g.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            P0.g.f2480e = r4
            P0.d r4 = new P0.d     // Catch: java.lang.Throwable -> L44
            java.lang.Class<java.lang.Thread> r5 = java.lang.Thread.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r5, r1)     // Catch: java.lang.Throwable -> L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r2, r0)     // Catch: java.lang.Throwable -> L44
            java.lang.String r5 = "c"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r5)     // Catch: java.lang.Throwable -> L44
            java.lang.Class<P0.c> r2 = P0.c.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r2, r0)     // Catch: java.lang.Throwable -> L44
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r3, r0, r1)     // Catch: java.lang.Throwable -> L44
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L44
            r0 = 0
            goto L4a
        L44:
            r0 = move-exception
            P0.e r4 = new P0.e
            r4.<init>()
        L4a:
            P0.g.f2481f = r4
            if (r0 == 0) goto L57
            java.util.logging.Logger r1 = P0.g.f2480e
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L57:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            P0.g.f2482g = r0
            return
    }

    public static void b(P0.g r5) {
        L0:
            P0.f r0 = r5.f2485c
            F1.a r1 = P0.g.f2481f
            P0.f r2 = P0.f.f2476c
            boolean r1 = r1.r(r5, r0, r2)
            if (r1 == 0) goto L0
        Lc:
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Thread r2 = r0.f2477a
            if (r2 == 0) goto L18
            r0.f2477a = r1
            java.util.concurrent.locks.LockSupport.unpark(r2)
        L18:
            P0.f r0 = r0.f2478b
            goto Lc
        L1b:
            P0.c r0 = r5.f2484b
            F1.a r2 = P0.g.f2481f
            boolean r2 = r2.p(r5, r0)
            if (r2 == 0) goto L1b
            r5 = r1
        L26:
            if (r0 == 0) goto L2f
            P0.c r2 = r0.f2470a
            r0.f2470a = r5
            r5 = r0
            r0 = r2
            goto L26
        L2f:
            if (r5 != 0) goto L32
            return
        L32:
            P0.c r5 = r5.f2470a
            throw r1     // Catch: java.lang.RuntimeException -> L35
        L35:
            r0 = move-exception
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "RuntimeException while executing runnable null with executor null"
            java.util.logging.Logger r4 = P0.g.f2480e
            r4.log(r2, r3, r0)
            goto L2f
    }

    public static java.lang.Object c(java.lang.Object r2) {
            boolean r0 = r2 instanceof P0.a
            if (r0 != 0) goto L1a
            boolean r0 = r2 instanceof P0.b
            if (r0 != 0) goto Le
            java.lang.Object r0 = P0.g.f2482g
            if (r2 != r0) goto Ld
            r2 = 0
        Ld:
            return r2
        Le:
            java.util.concurrent.ExecutionException r0 = new java.util.concurrent.ExecutionException
            P0.b r2 = (P0.b) r2
            r1 = 0
            r2.getClass()
            r0.<init>(r1)
            throw r0
        L1a:
            P0.a r2 = (P0.a) r2
            java.util.concurrent.CancellationException r2 = r2.f2468a
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Task was cancelled."
            r0.<init>(r1)
            r0.initCause(r2)
            throw r0
    }

    public static java.lang.Object d(P0.g r1) {
            r0 = 0
        L1:
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L1a
            if (r0 == 0) goto Le
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        Le:
            return r1
        Lf:
            r1 = move-exception
            if (r0 == 0) goto L19
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L19:
            throw r1
        L1a:
            r0 = 1
            goto L1
    }

    public final void a(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.String r0 = "]"
            java.lang.Object r1 = d(r3)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            java.lang.String r2 = "SUCCESS, result=["
            r4.append(r2)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            if (r1 != r3) goto L10
            java.lang.String r1 = "this future"
            goto L14
        L10:
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
        L14:
            r4.append(r1)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L1b java.util.concurrent.ExecutionException -> L1d java.util.concurrent.CancellationException -> L31
            goto L46
        L1b:
            r0 = move-exception
            goto L1f
        L1d:
            r1 = move-exception
            goto L37
        L1f:
            java.lang.String r1 = "UNKNOWN, cause=["
            r4.append(r1)
            java.lang.Class r0 = r0.getClass()
            r4.append(r0)
            java.lang.String r0 = " thrown from get()]"
            r4.append(r0)
            goto L46
        L31:
            java.lang.String r0 = "CANCELLED"
            r4.append(r0)
            goto L46
        L37:
            java.lang.String r2 = "FAILURE, cause=["
            r4.append(r2)
            java.lang.Throwable r1 = r1.getCause()
            r4.append(r1)
            r4.append(r0)
        L46:
            return
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r6) {
            r5 = this;
            java.lang.Object r0 = r5.f2483a
            r1 = 0
            if (r0 != 0) goto L29
            boolean r2 = P0.g.f2479d
            if (r2 == 0) goto L16
            P0.a r2 = new P0.a
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r4 = "Future.cancel() was called."
            r3.<init>(r4)
            r2.<init>(r6, r3)
            goto L1d
        L16:
            if (r6 == 0) goto L1b
            P0.a r2 = P0.a.f2466b
            goto L1d
        L1b:
            P0.a r2 = P0.a.f2467c
        L1d:
            F1.a r6 = P0.g.f2481f
            boolean r6 = r6.q(r5, r0, r2)
            if (r6 == 0) goto L29
            b(r5)
            r1 = 1
        L29:
            return r1
    }

    public final void e(P0.f r5) {
            r4 = this;
            r0 = 0
            r5.f2477a = r0
        L3:
            P0.f r5 = r4.f2485c
            P0.f r1 = P0.f.f2476c
            if (r5 != r1) goto La
            return
        La:
            r1 = r0
        Lb:
            if (r5 == 0) goto L29
            P0.f r2 = r5.f2478b
            java.lang.Thread r3 = r5.f2477a
            if (r3 == 0) goto L15
            r1 = r5
            goto L27
        L15:
            if (r1 == 0) goto L1e
            r1.f2478b = r2
            java.lang.Thread r5 = r1.f2477a
            if (r5 != 0) goto L27
            goto L3
        L1e:
            F1.a r3 = P0.g.f2481f
            boolean r5 = r3.r(r4, r5, r2)
            if (r5 != 0) goto L27
            goto L3
        L27:
            r5 = r2
            goto Lb
        L29:
            return
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get() {
            r4 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r4.f2483a
            if (r0 == 0) goto Lf
            java.lang.Object r0 = c(r0)
            return r0
        Lf:
            P0.f r0 = r4.f2485c
            P0.f r1 = P0.f.f2476c
            if (r0 == r1) goto L44
            P0.f r2 = new P0.f
            r2.<init>()
        L1a:
            F1.a r3 = P0.g.f2481f
            r3.X(r2, r0)
            boolean r0 = r3.r(r4, r0, r2)
            if (r0 == 0) goto L40
        L25:
            java.util.concurrent.locks.LockSupport.park(r4)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L37
            java.lang.Object r0 = r4.f2483a
            if (r0 == 0) goto L25
            java.lang.Object r0 = c(r0)
            return r0
        L37:
            r4.e(r2)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L40:
            P0.f r0 = r4.f2485c
            if (r0 != r1) goto L1a
        L44:
            java.lang.Object r0 = r4.f2483a
            java.lang.Object r0 = c(r0)
            return r0
        L4b:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
    }

    @Override // java.util.concurrent.Future
    public final java.lang.Object get(long r13, java.util.concurrent.TimeUnit r15) {
            r12 = this;
            long r0 = r15.toNanos(r13)
            boolean r2 = java.lang.Thread.interrupted()
            if (r2 != 0) goto L182
            java.lang.Object r2 = r12.f2483a
            if (r2 == 0) goto L13
            java.lang.Object r13 = c(r2)
            return r13
        L13:
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1f
            long r4 = java.lang.System.nanoTime()
            long r4 = r4 + r0
            goto L20
        L1f:
            r4 = r2
        L20:
            r6 = 1000(0x3e8, double:4.94E-321)
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 < 0) goto L70
            P0.f r8 = r12.f2485c
            P0.f r9 = P0.f.f2476c
            if (r8 == r9) goto L69
            P0.f r10 = new P0.f
            r10.<init>()
        L31:
            F1.a r11 = P0.g.f2481f
            r11.X(r10, r8)
            boolean r8 = r11.r(r12, r8, r10)
            if (r8 == 0) goto L65
        L3c:
            java.util.concurrent.locks.LockSupport.parkNanos(r12, r0)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L5c
            java.lang.Object r0 = r12.f2483a
            if (r0 == 0) goto L4e
            java.lang.Object r13 = c(r0)
            return r13
        L4e:
            long r0 = java.lang.System.nanoTime()
            long r0 = r4 - r0
            int r8 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r8 >= 0) goto L3c
            r12.e(r10)
            goto L70
        L5c:
            r12.e(r10)
            java.lang.InterruptedException r13 = new java.lang.InterruptedException
            r13.<init>()
            throw r13
        L65:
            P0.f r8 = r12.f2485c
            if (r8 != r9) goto L31
        L69:
            java.lang.Object r13 = r12.f2483a
            java.lang.Object r13 = c(r13)
            return r13
        L70:
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 <= 0) goto L90
            java.lang.Object r0 = r12.f2483a
            if (r0 == 0) goto L7d
            java.lang.Object r13 = c(r0)
            return r13
        L7d:
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L8a
            long r0 = java.lang.System.nanoTime()
            long r0 = r4 - r0
            goto L70
        L8a:
            java.lang.InterruptedException r13 = new java.lang.InterruptedException
            r13.<init>()
            throw r13
        L90:
            java.lang.String r4 = r12.toString()
            java.lang.String r5 = r15.toString()
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r5 = r5.toLowerCase(r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Waited "
            r9.<init>(r10)
            r9.append(r13)
            java.lang.String r13 = " "
            r9.append(r13)
            java.lang.String r14 = r15.toString()
            java.lang.String r14 = r14.toLowerCase(r8)
            r9.append(r14)
            java.lang.String r14 = r9.toString()
            long r8 = r0 + r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 >= 0) goto L14b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r14)
            java.lang.String r14 = " (plus "
            r8.append(r14)
            java.lang.String r14 = r8.toString()
            long r0 = -r0
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = r15.convert(r0, r8)
            long r10 = r15.toNanos(r8)
            long r0 = r0 - r10
            int r15 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r15 == 0) goto Lea
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 <= 0) goto Le8
            goto Lea
        Le8:
            r2 = 0
            goto Leb
        Lea:
            r2 = 1
        Leb:
            if (r15 <= 0) goto L124
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            r15.append(r8)
            r15.append(r13)
            r15.append(r5)
            java.lang.String r14 = r15.toString()
            if (r2 == 0) goto L115
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            java.lang.String r14 = ","
            r15.append(r14)
            java.lang.String r14 = r15.toString()
        L115:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            r15.append(r13)
            java.lang.String r14 = r15.toString()
        L124:
            if (r2 == 0) goto L13a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r14)
            r13.append(r0)
            java.lang.String r14 = " nanoseconds "
            r13.append(r14)
            java.lang.String r14 = r13.toString()
        L13a:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r14)
            java.lang.String r14 = "delay)"
            r13.append(r14)
            java.lang.String r14 = r13.toString()
        L14b:
            boolean r13 = r12.isDone()
            if (r13 == 0) goto L168
            java.util.concurrent.TimeoutException r13 = new java.util.concurrent.TimeoutException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            java.lang.String r14 = " but future completed as timeout expired"
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            r13.<init>(r14)
            throw r13
        L168:
            java.util.concurrent.TimeoutException r13 = new java.util.concurrent.TimeoutException
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            java.lang.String r14 = " for "
            r15.append(r14)
            r15.append(r4)
            java.lang.String r14 = r15.toString()
            r13.<init>(r14)
            throw r13
        L182:
            java.lang.InterruptedException r13 = new java.lang.InterruptedException
            r13.<init>()
            throw r13
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
            r1 = this;
            java.lang.Object r0 = r1.f2483a
            boolean r0 = r0 instanceof P0.a
            return r0
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
            r1 = this;
            java.lang.Object r0 = r1.f2483a
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            java.lang.Object r1 = r5.f2483a
            boolean r1 = r1 instanceof P0.a
            java.lang.String r2 = "]"
            if (r1 == 0) goto L1f
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto L82
        L1f:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L29
            r5.a(r0)
            goto L82
        L29:
            boolean r1 = r5 instanceof java.util.concurrent.ScheduledFuture     // Catch: java.lang.RuntimeException -> L4c
            if (r1 == 0) goto L4a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L4c
            java.lang.String r3 = "remaining delay=["
            r1.<init>(r3)     // Catch: java.lang.RuntimeException -> L4c
            r3 = r5
            java.util.concurrent.ScheduledFuture r3 = (java.util.concurrent.ScheduledFuture) r3     // Catch: java.lang.RuntimeException -> L4c
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.RuntimeException -> L4c
            long r3 = r3.getDelay(r4)     // Catch: java.lang.RuntimeException -> L4c
            r1.append(r3)     // Catch: java.lang.RuntimeException -> L4c
            java.lang.String r3 = " ms]"
            r1.append(r3)     // Catch: java.lang.RuntimeException -> L4c
            java.lang.String r1 = r1.toString()     // Catch: java.lang.RuntimeException -> L4c
            goto L5f
        L4a:
            r1 = 0
            goto L5f
        L4c:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception thrown from implementation: "
            r3.<init>(r4)
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
        L5f:
            if (r1 == 0) goto L73
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L73
            java.lang.String r3 = "PENDING, info=["
            r0.append(r3)
            r0.append(r1)
            r0.append(r2)
            goto L82
        L73:
            boolean r1 = r5.isDone()
            if (r1 == 0) goto L7d
            r5.a(r0)
            goto L82
        L7d:
            java.lang.String r1 = "PENDING"
            r0.append(r1)
        L82:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
