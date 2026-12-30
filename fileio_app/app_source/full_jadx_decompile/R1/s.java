package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class s extends R1.c implements M1.i0 {

    /* renamed from: g  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2814g = null;
    private volatile int cleanedAndPointers;

    /* renamed from: f  reason: collision with root package name */
    public final long f2815f;

    static {
            java.lang.Class<R1.s> r0 = R1.s.class
            java.lang.String r1 = "cleanedAndPointers"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            R1.s.f2814g = r0
            return
    }

    public s(long r1, R1.s r3, int r4) {
            r0 = this;
            r0.<init>(r3)
            r0.f2815f = r1
            int r1 = r4 << 16
            r0.cleanedAndPointers = r1
            return
    }

    @Override // R1.c
    public final boolean c() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = R1.s.f2814g
            int r0 = r0.get(r2)
            int r1 = r2.f()
            if (r0 != r1) goto L15
            R1.c r0 = r2.b()
            if (r0 != 0) goto L13
            goto L15
        L13:
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    public final boolean e() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = R1.s.f2814g
            r1 = -65536(0xffffffffffff0000, float:NaN)
            int r0 = r0.addAndGet(r2, r1)
            int r1 = r2.f()
            if (r0 != r1) goto L17
            R1.c r0 = r2.b()
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            return r0
    }

    public abstract int f();

    public abstract void g(int r1, v1.i r2);

    public final void h() {
            r2 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = R1.s.f2814g
            int r0 = r0.incrementAndGet(r2)
            int r1 = r2.f()
            if (r0 != r1) goto Lf
            r2.d()
        Lf:
            return
    }

    public final boolean i() {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = R1.s.f2814g
            int r1 = r0.get(r3)
            int r2 = r3.f()
            if (r1 != r2) goto L15
            R1.c r2 = r3.b()
            if (r2 != 0) goto L13
            goto L15
        L13:
            r0 = 0
            goto L1f
        L15:
            r2 = 65536(0x10000, float:9.1835E-41)
            int r2 = r2 + r1
            boolean r0 = r0.compareAndSet(r3, r1, r2)
            if (r0 == 0) goto L0
            r0 = 1
        L1f:
            return r0
    }
}
