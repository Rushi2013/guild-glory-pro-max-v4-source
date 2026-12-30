package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class K extends M1.L implements M1.A {

    /* renamed from: j  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f1965j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f1966k = null;

    /* renamed from: l  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f1967l = null;
    private volatile java.lang.Object _delayed;
    private volatile int _isCompleted;
    private volatile java.lang.Object _queue;

    static {
            java.lang.String r0 = "_queue"
            java.lang.Class<M1.K> r1 = M1.K.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.K.f1965j = r0
            java.lang.String r0 = "_delayed"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.K.f1966k = r0
            java.lang.String r0 = "_isCompleted"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r1, r0)
            M1.K.f1967l = r0
            return
    }

    public K() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1._isCompleted = r0
            return
    }

    @Override // M1.L
    public void A() {
            r6 = this;
            java.lang.ThreadLocal r0 = M1.n0.f2022a
            r1 = 0
            r0.set(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.K.f1967l
            r2 = 1
            r0.set(r6, r2)
        Lc:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j
            java.lang.Object r3 = r0.get(r6)
            R1.u r4 = M1.AbstractC0157x.f2038c
            if (r3 != 0) goto L24
        L16:
            boolean r3 = r0.compareAndSet(r6, r1, r4)
            if (r3 == 0) goto L1d
            goto L44
        L1d:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == 0) goto L16
            goto Lc
        L24:
            boolean r5 = r3 instanceof R1.m
            if (r5 == 0) goto L2e
            R1.m r3 = (R1.m) r3
            r3.b()
            goto L44
        L2e:
            if (r3 != r4) goto L31
            goto L44
        L31:
            R1.m r4 = new R1.m
            r5 = 8
            r4.<init>(r5, r2)
            r5 = r3
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            r4.a(r5)
        L3e:
            boolean r5 = r0.compareAndSet(r6, r3, r4)
            if (r5 == 0) goto L79
        L44:
            long r2 = r6.w()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L44
            long r2 = java.lang.System.nanoTime()
        L52:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1966k
            java.lang.Object r0 = r0.get(r6)
            M1.J r0 = (M1.J) r0
            if (r0 == 0) goto L78
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = R1.x.f2824b     // Catch: java.lang.Throwable -> L6b
            int r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L6b
            if (r4 <= 0) goto L6d
            r4 = 0
            M1.I r4 = r0.b(r4)     // Catch: java.lang.Throwable -> L6b
            goto L6e
        L6b:
            r1 = move-exception
            goto L76
        L6d:
            r4 = r1
        L6e:
            monitor-exit(r0)
            if (r4 != 0) goto L72
            goto L78
        L72:
            r6.z(r2, r4)
            goto L52
        L76:
            monitor-exit(r0)
            throw r1
        L78:
            return
        L79:
            java.lang.Object r5 = r0.get(r6)
            if (r5 == r3) goto L3e
            goto Lc
    }

    public void B(java.lang.Runnable r2) {
            r1 = this;
            boolean r0 = r1.C(r2)
            if (r0 == 0) goto L14
            java.lang.Thread r2 = r1.n()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r0 == r2) goto L19
            java.util.concurrent.locks.LockSupport.unpark(r2)
            goto L19
        L14:
            M1.y r0 = M1.RunnableC0158y.f2046m
            r0.B(r2)
        L19:
            return
    }

    public final boolean C(java.lang.Runnable r7) {
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = M1.K.f1967l
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L12
            r2 = r4
            goto L13
        L12:
            r2 = r3
        L13:
            if (r2 == 0) goto L16
            return r3
        L16:
            if (r1 != 0) goto L27
        L18:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L20
            return r4
        L20:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L18
            goto L0
        L27:
            boolean r2 = r1 instanceof R1.m
            if (r2 == 0) goto L4e
            r2 = r1
            R1.m r2 = (R1.m) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L4d
            if (r5 == r4) goto L3b
            r0 = 2
            if (r5 == r0) goto L3a
            goto L0
        L3a:
            return r3
        L3b:
            R1.m r2 = r2.c()
        L3f:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L46
            goto L0
        L46:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L3f
            goto L0
        L4d:
            return r4
        L4e:
            R1.u r2 = M1.AbstractC0157x.f2038c
            if (r1 != r2) goto L53
            return r3
        L53:
            R1.m r2 = new R1.m
            r3 = 8
            r2.<init>(r3, r4)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L63:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L6a
            return r4
        L6a:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L63
            goto L0
    }

    public final boolean D() {
            r7 = this;
            s1.j r0 = r7.f1971h
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            return r2
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1966k
            java.lang.Object r0 = r0.get(r7)
            M1.J r0 = (M1.J) r0
            if (r0 == 0) goto L23
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = R1.x.f2824b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L22
            goto L23
        L22:
            return r2
        L23:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L2c
            goto L50
        L2c:
            boolean r3 = r0 instanceof R1.m
            if (r3 == 0) goto L4a
            R1.m r0 = (R1.m) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = R1.m.f2805f
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4f
            goto L50
        L4a:
            R1.u r3 = M1.AbstractC0157x.f2038c
            if (r0 != r3) goto L4f
            goto L50
        L4f:
            r1 = r2
        L50:
            return r1
    }

    public final void E(long r7, M1.I r9) {
            r6 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = M1.K.f1967l
            int r0 = r0.get(r6)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = M1.K.f1966k
            r4 = 0
            if (r0 == 0) goto L14
            r0 = r2
            goto L3d
        L14:
            java.lang.Object r0 = r3.get(r6)
            M1.J r0 = (M1.J) r0
            if (r0 != 0) goto L39
            M1.J r5 = new M1.J
            r5.<init>()
            r5.f1964c = r7
        L23:
            boolean r0 = r3.compareAndSet(r6, r4, r5)
            if (r0 == 0) goto L2a
            goto L30
        L2a:
            java.lang.Object r0 = r3.get(r6)
            if (r0 == 0) goto L23
        L30:
            java.lang.Object r0 = r3.get(r6)
            D1.i.b(r0)
            M1.J r0 = (M1.J) r0
        L39:
            int r0 = r9.b(r7, r0, r6)
        L3d:
            if (r0 == 0) goto L51
            if (r0 == r2) goto L4d
            r7 = 2
            if (r0 != r7) goto L45
            goto L74
        L45:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "unexpected result"
            r7.<init>(r8)
            throw r7
        L4d:
            r6.z(r7, r9)
            goto L74
        L51:
            java.lang.Object r7 = r3.get(r6)
            M1.J r7 = (M1.J) r7
            if (r7 == 0) goto L65
            monitor-enter(r7)
            M1.I[] r8 = r7.f2825a     // Catch: java.lang.Throwable -> L62
            if (r8 == 0) goto L60
            r4 = r8[r1]     // Catch: java.lang.Throwable -> L62
        L60:
            monitor-exit(r7)
            goto L65
        L62:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        L65:
            if (r4 != r9) goto L74
            java.lang.Thread r7 = r6.n()
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            if (r8 == r7) goto L74
            java.util.concurrent.locks.LockSupport.unpark(r7)
        L74:
            return
    }

    @Override // M1.A
    public final void h(long r4, M1.C0140f r6) {
            r3 = this;
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L7
            goto L1a
        L7:
            r0 = 9223372036854(0x8637bd05af6, double:4.5569512622224E-311)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L16
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L1a
        L16:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r4
        L1a:
            r4 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L39
            long r4 = java.lang.System.nanoTime()
            M1.H r2 = new M1.H
            long r0 = r0 + r4
            r2.<init>(r3, r0, r6)
            r3.E(r4, r2)
            M1.F r4 = new M1.F
            r5 = 0
            r4.<init>(r5, r2)
            r6.t(r4)
        L39:
            return
    }

    @Override // M1.AbstractC0152s
    public final void i(v1.i r1, java.lang.Runnable r2) {
            r0 = this;
            r0.B(r2)
            return
    }

    @Override // M1.L
    public final long w() {
            r11 = this;
            boolean r0 = r11.x()
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1966k
            java.lang.Object r0 = r0.get(r11)
            M1.J r0 = (M1.J) r0
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L4e
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = R1.x.f2824b
            int r5 = r5.get(r0)
            if (r5 != 0) goto L1e
            goto L4e
        L1e:
            long r5 = java.lang.System.nanoTime()
        L22:
            monitor-enter(r0)
            M1.I[] r7 = r0.f2825a     // Catch: java.lang.Throwable -> L3d
            if (r7 == 0) goto L2a
            r7 = r7[r4]     // Catch: java.lang.Throwable -> L3d
            goto L2b
        L2a:
            r7 = r3
        L2b:
            if (r7 != 0) goto L30
            monitor-exit(r0)
            r7 = r3
            goto L49
        L30:
            long r8 = r7.f1962d     // Catch: java.lang.Throwable -> L3d
            long r8 = r5 - r8
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 < 0) goto L3f
            boolean r7 = r11.C(r7)     // Catch: java.lang.Throwable -> L3d
            goto L40
        L3d:
            r1 = move-exception
            goto L4c
        L3f:
            r7 = r4
        L40:
            if (r7 == 0) goto L47
            M1.I r7 = r0.b(r4)     // Catch: java.lang.Throwable -> L3d
            goto L48
        L47:
            r7 = r3
        L48:
            monitor-exit(r0)
        L49:
            if (r7 != 0) goto L22
            goto L4e
        L4c:
            monitor-exit(r0)
            throw r1
        L4e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j
            java.lang.Object r5 = r0.get(r11)
            if (r5 != 0) goto L58
        L56:
            r7 = r3
            goto L8a
        L58:
            boolean r6 = r5 instanceof R1.m
            if (r6 == 0) goto L7c
            r6 = r5
            R1.m r6 = (R1.m) r6
            java.lang.Object r7 = r6.d()
            R1.u r8 = R1.m.f2806g
            if (r7 == r8) goto L6a
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L8a
        L6a:
            R1.m r6 = r6.c()
        L6e:
            boolean r7 = r0.compareAndSet(r11, r5, r6)
            if (r7 == 0) goto L75
            goto L4e
        L75:
            java.lang.Object r7 = r0.get(r11)
            if (r7 == r5) goto L6e
            goto L4e
        L7c:
            R1.u r6 = M1.AbstractC0157x.f2038c
            if (r5 != r6) goto L81
            goto L56
        L81:
            boolean r6 = r0.compareAndSet(r11, r5, r3)
            if (r6 == 0) goto L100
            r7 = r5
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L8a:
            if (r7 == 0) goto L90
            r7.run()
            return r1
        L90:
            s1.j r0 = r11.f1971h
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 != 0) goto L9b
        L99:
            r7 = r5
            goto La3
        L9b:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La2
            goto L99
        La2:
            r7 = r1
        La3:
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 != 0) goto La8
            goto Lff
        La8:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1965j
            java.lang.Object r0 = r0.get(r11)
            if (r0 == 0) goto Ld9
            boolean r7 = r0 instanceof R1.m
            if (r7 == 0) goto Ld3
            R1.m r0 = (R1.m) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = R1.m.f2805f
            long r7 = r7.get(r0)
            r9 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r9 = r9 & r7
            int r0 = (int) r9
            r9 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r7 = r7 & r9
            r9 = 30
            long r7 = r7 >> r9
            int r7 = (int) r7
            if (r0 != r7) goto Lcf
            r0 = 1
            goto Ld0
        Lcf:
            r0 = r4
        Ld0:
            if (r0 != 0) goto Ld9
            goto Lff
        Ld3:
            R1.u r3 = M1.AbstractC0157x.f2038c
            if (r0 != r3) goto Lff
        Ld7:
            r1 = r5
            goto Lff
        Ld9:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.K.f1966k
            java.lang.Object r0 = r0.get(r11)
            M1.J r0 = (M1.J) r0
            if (r0 == 0) goto Ld7
            monitor-enter(r0)
            M1.I[] r7 = r0.f2825a     // Catch: java.lang.Throwable -> Lfc
            if (r7 == 0) goto Lea
            r3 = r7[r4]     // Catch: java.lang.Throwable -> Lfc
        Lea:
            monitor-exit(r0)
            if (r3 != 0) goto Lee
            goto Ld7
        Lee:
            long r3 = r3.f1962d
            long r5 = java.lang.System.nanoTime()
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lfa
            goto Lff
        Lfa:
            r1 = r3
            goto Lff
        Lfc:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        Lff:
            return r1
        L100:
            java.lang.Object r6 = r0.get(r11)
            if (r6 == r5) goto L81
            goto L4e
    }
}
