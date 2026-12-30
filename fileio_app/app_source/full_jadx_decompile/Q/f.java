package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends Q.i {

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2619e;

    /* renamed from: f  reason: collision with root package name */
    public final Q.i f2620f;

    public f(int r1, Q.n r2, kotlin.jvm.functions.Function1 r3, Q.i r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f2619e = r3
            r0.f2620f = r4
            r4.k()
            return
    }

    @Override // Q.i
    public final void c() {
            r3 = this;
            boolean r0 = r3.f2626c
            if (r0 != 0) goto L29
            int r0 = r3.f2625b
            Q.i r1 = r3.f2620f
            int r2 = r1.d()
            if (r0 == r2) goto L11
            r3.a()
        L11:
            r1.l()
            r0 = 1
            r3.f2626c = r0
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = r3.f2627d     // Catch: java.lang.Throwable -> L26
            if (r1 < 0) goto L24
            Q.p.u(r1)     // Catch: java.lang.Throwable -> L26
            r1 = -1
            r3.f2627d = r1     // Catch: java.lang.Throwable -> L26
        L24:
            monitor-exit(r0)
            goto L29
        L26:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L29:
            return
    }

    @Override // Q.i
    public final kotlin.jvm.functions.Function1 f() {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.f2619e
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
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.i
    public final void l() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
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
            Q.f r0 = new Q.f
            int r1 = r5.f2625b
            Q.n r2 = r5.f2624a
            r3 = 1
            kotlin.jvm.functions.Function1 r4 = r5.f2619e
            kotlin.jvm.functions.Function1 r6 = Q.p.l(r6, r4, r3)
            Q.i r3 = r5.f2620f
            r0.<init>(r1, r2, r6, r3)
            return r0
    }
}
