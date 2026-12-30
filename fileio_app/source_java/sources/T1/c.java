package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends M1.M implements java.util.concurrent.Executor {

    /* renamed from: f  reason: collision with root package name */
    public static final T1.c f2926f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final M1.AbstractC0152s f2927g = null;

    static {
            T1.c r0 = new T1.c
            r0.<init>()
            T1.c.f2926f = r0
            T1.l r0 = T1.l.f2943f
            int r1 = R1.v.f2819a
            r2 = 64
            if (r2 >= r1) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            r2 = 12
            java.lang.String r3 = "kotlinx.coroutines.io.parallelism"
            r4 = 0
            int r1 = R1.a.k(r3, r1, r4, r4, r2)
            r0.getClass()
            java.lang.String r2 = "Expected positive parallelism level, but got "
            r3 = 1
            if (r1 < r3) goto L40
            int r4 = T1.k.f2938d
            if (r1 < r4) goto L27
            goto L2f
        L27:
            if (r1 < r3) goto L32
            R1.h r2 = new R1.h
            r2.<init>(r0, r1)
            r0 = r2
        L2f:
            T1.c.f2927g = r0
            return
        L32:
            java.lang.String r0 = A.AbstractC0016m.d(r2, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L40:
            java.lang.String r0 = A.AbstractC0016m.d(r2, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot be invoked on Dispatchers.IO"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            v1.j r0 = v1.j.f7354d
            r1.i(r0, r2)
            return
    }

    @Override // M1.AbstractC0152s
    public final void i(v1.i r2, java.lang.Runnable r3) {
            r1 = this;
            M1.s r0 = T1.c.f2927g
            r0.i(r2, r3)
            return
    }

    @Override // M1.AbstractC0152s
    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "Dispatchers.IO"
            return r0
    }
}
