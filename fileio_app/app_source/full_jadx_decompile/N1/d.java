package N1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends M1.AbstractC0152s implements M1.A {
    private volatile N1.d _immediate;

    /* renamed from: f  reason: collision with root package name */
    public final android.os.Handler f2054f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.String f2055g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2056h;

    /* renamed from: i  reason: collision with root package name */
    public final N1.d f2057i;

    public d(android.os.Handler r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r1, r0)
            return
    }

    public d(android.os.Handler r2, java.lang.String r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r1.f2054f = r2
            r1.f2055g = r3
            r1.f2056h = r4
            if (r4 == 0) goto Ld
            r4 = r1
            goto Le
        Ld:
            r4 = 0
        Le:
            r1._immediate = r4
            N1.d r4 = r1._immediate
            if (r4 != 0) goto L1c
            N1.d r4 = new N1.d
            r0 = 1
            r4.<init>(r2, r3, r0)
            r1._immediate = r4
        L1c:
            r1.f2057i = r4
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof N1.d
            if (r0 == 0) goto Le
            N1.d r2 = (N1.d) r2
            android.os.Handler r2 = r2.f2054f
            android.os.Handler r0 = r1.f2054f
            if (r2 != r0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    @Override // M1.A
    public final void h(long r5, M1.C0140f r7) {
            r4 = this;
            N1.c r0 = new N1.c
            r0.<init>(r7, r4)
            r1 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 <= 0) goto Lf
            r5 = r1
        Lf:
            android.os.Handler r1 = r4.f2054f
            boolean r5 = r1.postDelayed(r0, r5)
            if (r5 == 0) goto L22
            A.y r5 = new A.y
            r6 = 8
            r5.<init>(r4, r6, r0)
            r7.t(r5)
            goto L27
        L22:
            v1.i r5 = r7.f2007h
            r4.l(r5, r0)
        L27:
            return
    }

    public final int hashCode() {
            r1 = this;
            android.os.Handler r0 = r1.f2054f
            int r0 = java.lang.System.identityHashCode(r0)
            return r0
    }

    @Override // M1.AbstractC0152s
    public final void i(v1.i r2, java.lang.Runnable r3) {
            r1 = this;
            android.os.Handler r0 = r1.f2054f
            boolean r0 = r0.post(r3)
            if (r0 != 0) goto Lb
            r1.l(r2, r3)
        Lb:
            return
    }

    @Override // M1.AbstractC0152s
    public final boolean k() {
            r2 = this;
            boolean r0 = r2.f2056h
            if (r0 == 0) goto L17
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r2.f2054f
            android.os.Looper r1 = r1.getLooper()
            boolean r0 = D1.i.a(r0, r1)
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            return r0
    }

    public final void l(v1.i r4, java.lang.Runnable r5) {
            r3 = this;
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The task was rejected, the handler underlying the dispatcher '"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = "' was closed"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            M1.t r1 = M1.C0153t.f2034e
            v1.g r1 = r4.j(r1)
            M1.U r1 = (M1.U) r1
            if (r1 == 0) goto L25
            r1.a(r0)
        L25:
            T1.c r0 = M1.D.f1956b
            r0.i(r4, r5)
            return
    }

    @Override // M1.AbstractC0152s
    public final java.lang.String toString() {
            r2 = this;
            T1.d r0 = M1.D.f1955a
            N1.d r0 = R1.n.f2811a
            if (r2 != r0) goto L9
            java.lang.String r0 = "Dispatchers.Main"
            goto L14
        L9:
            r1 = 0
            N1.d r0 = r0.f2057i     // Catch: java.lang.UnsupportedOperationException -> Ld
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r2 != r0) goto L13
            java.lang.String r0 = "Dispatchers.Main.immediate"
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 != 0) goto L35
            java.lang.String r0 = r2.f2055g
            if (r0 != 0) goto L20
            android.os.Handler r0 = r2.f2054f
            java.lang.String r0 = r0.toString()
        L20:
            boolean r1 = r2.f2056h
            if (r1 == 0) goto L35
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = ".immediate"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L35:
            return r0
    }
}
