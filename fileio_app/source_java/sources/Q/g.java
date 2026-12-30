package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends Q.i {

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2621e;

    /* renamed from: f  reason: collision with root package name */
    public int f2622f;

    public g(int r1, Q.n r2, kotlin.jvm.functions.Function1 r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f2621e = r3
            r1 = 1
            r0.f2622f = r1
            return
    }

    @Override // Q.i
    public final void c() {
            r2 = this;
            boolean r0 = r2.f2626c
            if (r0 != 0) goto L1c
            r2.l()
            r0 = 1
            r2.f2626c = r0
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = r2.f2627d     // Catch: java.lang.Throwable -> L19
            if (r1 < 0) goto L17
            Q.p.u(r1)     // Catch: java.lang.Throwable -> L19
            r1 = -1
            r2.f2627d = r1     // Catch: java.lang.Throwable -> L19
        L17:
            monitor-exit(r0)
            goto L1c
        L19:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L1c:
            return
    }

    @Override // Q.i
    public final kotlin.jvm.functions.Function1 f() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2621e
            return r0
    }

    @Override // Q.i
    public final boolean g() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // Q.i
    public final kotlin.jvm.functions.Function1 i() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // Q.i
    public final void k() {
            r1 = this;
            int r0 = r1.f2622f
            int r0 = r0 + 1
            r1.f2622f = r0
            return
    }

    @Override // Q.i
    public final void l() {
            r1 = this;
            int r0 = r1.f2622f
            int r0 = r0 + (-1)
            r1.f2622f = r0
            if (r0 != 0) goto Lb
            r1.a()
        Lb:
            return
    }

    @Override // Q.i
    public final void m() {
            r0 = this;
            return
    }

    @Override // Q.i
    public final void n(Q.x r2) {
            r1 = this;
            F0.n r2 = Q.p.f2648a
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot modify a state object in a read-only snapshot"
            r2.<init>(r0)
            throw r2
    }

    @Override // Q.i
    public final Q.i t(kotlin.jvm.functions.Function1 r6) {
            r5 = this;
            Q.p.d(r5)
            Q.f r0 = new Q.f
            int r1 = r5.f2625b
            Q.n r2 = r5.f2624a
            r3 = 1
            kotlin.jvm.functions.Function1 r4 = r5.f2621e
            kotlin.jvm.functions.Function1 r6 = Q.p.l(r6, r4, r3)
            r0.<init>(r1, r2, r6, r5)
            return r0
    }
}
