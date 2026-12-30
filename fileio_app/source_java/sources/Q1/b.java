package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {

    /* renamed from: d  reason: collision with root package name */
    public Q1.d[] f2716d;

    /* renamed from: e  reason: collision with root package name */
    public int f2717e;

    /* renamed from: f  reason: collision with root package name */
    public int f2718f;

    /* renamed from: g  reason: collision with root package name */
    public Q1.y f2719g;

    public final Q1.d b() {
            r4 = this;
            monitor-enter(r4)
            Q1.d[] r0 = r4.f2716d     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto Le
            Q1.d[] r0 = r4.d()     // Catch: java.lang.Throwable -> Lc
            r4.f2716d = r0     // Catch: java.lang.Throwable -> Lc
            goto L26
        Lc:
            r0 = move-exception
            goto L4f
        Le:
            int r1 = r4.f2717e     // Catch: java.lang.Throwable -> Lc
            int r2 = r0.length     // Catch: java.lang.Throwable -> Lc
            if (r1 < r2) goto L26
            int r1 = r0.length     // Catch: java.lang.Throwable -> Lc
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch: java.lang.Throwable -> Lc
            java.lang.String r1 = "copyOf(this, newSize)"
            D1.i.d(r0, r1)     // Catch: java.lang.Throwable -> Lc
            r1 = r0
            Q1.d[] r1 = (Q1.d[]) r1     // Catch: java.lang.Throwable -> Lc
            r4.f2716d = r1     // Catch: java.lang.Throwable -> Lc
            Q1.d[] r0 = (Q1.d[]) r0     // Catch: java.lang.Throwable -> Lc
        L26:
            int r1 = r4.f2718f     // Catch: java.lang.Throwable -> Lc
        L28:
            r2 = r0[r1]     // Catch: java.lang.Throwable -> Lc
            if (r2 != 0) goto L32
            Q1.d r2 = r4.c()     // Catch: java.lang.Throwable -> Lc
            r0[r1] = r2     // Catch: java.lang.Throwable -> Lc
        L32:
            int r1 = r1 + 1
            int r3 = r0.length     // Catch: java.lang.Throwable -> Lc
            if (r1 < r3) goto L38
            r1 = 0
        L38:
            boolean r3 = r2.a(r4)     // Catch: java.lang.Throwable -> Lc
            if (r3 == 0) goto L28
            r4.f2718f = r1     // Catch: java.lang.Throwable -> Lc
            int r0 = r4.f2717e     // Catch: java.lang.Throwable -> Lc
            r1 = 1
            int r0 = r0 + r1
            r4.f2717e = r0     // Catch: java.lang.Throwable -> Lc
            Q1.y r0 = r4.f2719g     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r4)
            if (r0 == 0) goto L4e
            r0.w(r1)
        L4e:
            return r2
        L4f:
            monitor-exit(r4)
            throw r0
    }

    public abstract Q1.d c();

    public abstract Q1.d[] d();

    public final void e(Q1.d r7) {
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.f2717e     // Catch: java.lang.Throwable -> Lf
            r1 = -1
            int r0 = r0 + r1
            r6.f2717e = r0     // Catch: java.lang.Throwable -> Lf
            Q1.y r2 = r6.f2719g     // Catch: java.lang.Throwable -> Lf
            r3 = 0
            if (r0 != 0) goto L11
            r6.f2718f = r3     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r7 = move-exception
            goto L30
        L11:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>"
            D1.i.c(r7, r0)     // Catch: java.lang.Throwable -> Lf
            v1.d[] r7 = r7.b(r6)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            int r0 = r7.length
        L1c:
            if (r3 >= r0) goto L2a
            r4 = r7[r3]
            if (r4 == 0) goto L27
            r1.m r5 = r1.C0871m.f7018a
            r4.r(r5)
        L27:
            int r3 = r3 + 1
            goto L1c
        L2a:
            if (r2 == 0) goto L2f
            r2.w(r1)
        L2f:
            return
        L30:
            monitor-exit(r6)
            throw r7
    }

    public final Q1.y f() {
            r5 = this;
            monitor-enter(r5)
            Q1.y r0 = r5.f2719g     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L1d
            Q1.y r0 = new Q1.y     // Catch: java.lang.Throwable -> L1b
            int r1 = r5.f2717e     // Catch: java.lang.Throwable -> L1b
            r2 = 1
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 2
            r0.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L1b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            r0.q(r1)     // Catch: java.lang.Throwable -> L1b
            r5.f2719g = r0     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r0 = move-exception
            goto L1f
        L1d:
            monitor-exit(r5)
            return r0
        L1f:
            monitor-exit(r5)
            throw r0
    }
}
