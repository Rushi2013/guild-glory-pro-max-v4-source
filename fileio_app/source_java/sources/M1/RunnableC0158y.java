package M1;
/* renamed from: M1.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class RunnableC0158y extends M1.K implements java.lang.Runnable {
    private static volatile java.lang.Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: m  reason: collision with root package name */
    public static final M1.RunnableC0158y f2046m = null;

    /* renamed from: n  reason: collision with root package name */
    public static final long f2047n = 0;

    static {
            M1.y r0 = new M1.y
            r0.<init>()
            M1.RunnableC0158y.f2046m = r0
            r1 = 0
            r0.r(r1)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r1 = 1000(0x3e8, double:4.94E-321)
            java.lang.String r3 = "kotlinx.coroutines.DefaultExecutor.keepAlive"
            java.lang.Long r1 = java.lang.Long.getLong(r3, r1)     // Catch: java.lang.SecurityException -> L16
            goto L1a
        L16:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
        L1a:
            long r1 = r1.longValue()
            long r0 = r0.toNanos(r1)
            M1.RunnableC0158y.f2047n = r0
            return
    }

    @Override // M1.K, M1.L
    public final void A() {
            r1 = this;
            r0 = 4
            M1.RunnableC0158y.debugStatus = r0
            super.A()
            return
    }

    @Override // M1.K
    public final void B(java.lang.Runnable r3) {
            r2 = this;
            int r0 = M1.RunnableC0158y.debugStatus
            r1 = 4
            if (r0 == r1) goto L9
            super.B(r3)
            return
        L9:
            java.util.concurrent.RejectedExecutionException r3 = new java.util.concurrent.RejectedExecutionException
            java.lang.String r0 = "DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details"
            r3.<init>(r0)
            throw r3
    }

    public final synchronized void F() {
            r3 = this;
            monitor-enter(r3)
            int r0 = M1.RunnableC0158y.debugStatus     // Catch: java.lang.Throwable -> L23
            r1 = 2
            r2 = 3
            if (r0 == r1) goto Lc
            if (r0 != r2) goto La
            goto Lc
        La:
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            if (r0 != 0) goto L11
            monitor-exit(r3)
            return
        L11:
            M1.RunnableC0158y.debugStatus = r2     // Catch: java.lang.Throwable -> L23
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j     // Catch: java.lang.Throwable -> L23
            r1 = 0
            r0.set(r3, r1)     // Catch: java.lang.Throwable -> L23
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1966k     // Catch: java.lang.Throwable -> L23
            r0.set(r3, r1)     // Catch: java.lang.Throwable -> L23
            r3.notifyAll()     // Catch: java.lang.Throwable -> L23
            monitor-exit(r3)
            return
        L23:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            throw r0
    }

    @Override // M1.L
    public final java.lang.Thread n() {
            r2 = this;
            java.lang.Thread r0 = M1.RunnableC0158y._thread
            if (r0 != 0) goto L20
            monitor-enter(r2)
            java.lang.Thread r0 = M1.RunnableC0158y._thread     // Catch: java.lang.Throwable -> L1a
            if (r0 != 0) goto L1c
            java.lang.Thread r0 = new java.lang.Thread     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "kotlinx.coroutines.DefaultExecutor"
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L1a
            M1.RunnableC0158y._thread = r0     // Catch: java.lang.Throwable -> L1a
            r1 = 1
            r0.setDaemon(r1)     // Catch: java.lang.Throwable -> L1a
            r0.start()     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r0 = move-exception
            goto L1e
        L1c:
            monitor-exit(r2)
            goto L20
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
        L20:
            return r0
    }

    @Override // java.lang.Runnable
    public final void run() {
            r17 = this;
            r1 = r17
            java.lang.ThreadLocal r0 = M1.n0.f2022a
            r0.set(r1)
            r2 = 0
            monitor-enter(r17)     // Catch: java.lang.Throwable -> L4e
            int r0 = M1.RunnableC0158y.debugStatus     // Catch: java.lang.Throwable -> L8f
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r0 == r5) goto L16
            if (r0 != r4) goto L14
            goto L16
        L14:
            r0 = r3
            goto L17
        L16:
            r0 = r6
        L17:
            if (r0 == 0) goto L29
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L4e
            M1.RunnableC0158y._thread = r2
            r17.F()
            boolean r0 = r17.D()
            if (r0 != 0) goto L28
            r17.n()
        L28:
            return
        L29:
            M1.RunnableC0158y.debugStatus = r6     // Catch: java.lang.Throwable -> L8f
            r17.notifyAll()     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L4e
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = r7
        L35:
            java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4e
            long r11 = r17.w()     // Catch: java.lang.Throwable -> L4e
            int r0 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            r13 = 0
            if (r0 != 0) goto L6b
            long r15 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L4e
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 != 0) goto L50
            long r9 = M1.RunnableC0158y.f2047n     // Catch: java.lang.Throwable -> L4e
            long r9 = r9 + r15
            goto L50
        L4e:
            r0 = move-exception
            goto L92
        L50:
            long r15 = r9 - r15
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 > 0) goto L65
            M1.RunnableC0158y._thread = r2
            r17.F()
            boolean r0 = r17.D()
            if (r0 != 0) goto L64
            r17.n()
        L64:
            return
        L65:
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r0 <= 0) goto L6c
            r11 = r15
            goto L6c
        L6b:
            r9 = r7
        L6c:
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r0 <= 0) goto L35
            int r0 = M1.RunnableC0158y.debugStatus     // Catch: java.lang.Throwable -> L4e
            if (r0 == r5) goto L79
            if (r0 != r4) goto L77
            goto L79
        L77:
            r0 = r3
            goto L7a
        L79:
            r0 = r6
        L7a:
            if (r0 == 0) goto L8b
            M1.RunnableC0158y._thread = r2
            r17.F()
            boolean r0 = r17.D()
            if (r0 != 0) goto L8a
            r17.n()
        L8a:
            return
        L8b:
            java.util.concurrent.locks.LockSupport.parkNanos(r1, r11)     // Catch: java.lang.Throwable -> L4e
            goto L35
        L8f:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L8f
            throw r0     // Catch: java.lang.Throwable -> L4e
        L92:
            M1.RunnableC0158y._thread = r2
            r17.F()
            boolean r2 = r17.D()
            if (r2 != 0) goto La0
            r17.n()
        La0:
            throw r0
    }

    @Override // M1.L
    public final void z(long r1, M1.I r3) {
            r0 = this;
            java.util.concurrent.RejectedExecutionException r1 = new java.util.concurrent.RejectedExecutionException
            java.lang.String r2 = "DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details"
            r1.<init>(r2)
            throw r1
    }
}
