package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t implements M1.E {

    /* renamed from: d  reason: collision with root package name */
    public final P1.v f2556d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2557e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f2558f;

    /* renamed from: g  reason: collision with root package name */
    public final M1.C0140f f2559g;

    public t(P1.v r1, long r2, java.lang.Object r4, M1.C0140f r5) {
            r0 = this;
            r0.<init>()
            r0.f2556d = r1
            r0.f2557e = r2
            r0.f2558f = r4
            r0.f2559g = r5
            return
    }

    @Override // M1.E
    public final void a() {
            r6 = this;
            P1.v r0 = r6.f2556d
            monitor-enter(r0)
            long r1 = r6.f2557e     // Catch: java.lang.Throwable -> L2b
            long r3 = r0.o()     // Catch: java.lang.Throwable -> L2b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto Lf
            monitor-exit(r0)
            goto L2a
        Lf:
            java.lang.Object[] r1 = r0.f2570k     // Catch: java.lang.Throwable -> L2b
            D1.i.b(r1)     // Catch: java.lang.Throwable -> L2b
            long r2 = r6.f2557e     // Catch: java.lang.Throwable -> L2b
            int r4 = (int) r2     // Catch: java.lang.Throwable -> L2b
            int r5 = r1.length     // Catch: java.lang.Throwable -> L2b
            int r5 = r5 + (-1)
            r4 = r4 & r5
            r4 = r1[r4]     // Catch: java.lang.Throwable -> L2b
            if (r4 == r6) goto L21
            monitor-exit(r0)
            goto L2a
        L21:
            R1.u r4 = P1.w.f2575a     // Catch: java.lang.Throwable -> L2b
            P1.w.b(r1, r2, r4)     // Catch: java.lang.Throwable -> L2b
            r0.j()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)
        L2a:
            return
        L2b:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
