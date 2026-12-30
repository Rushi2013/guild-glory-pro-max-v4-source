package Q;
/* renamed from: Q.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0176c extends Q.C0177d {
    public C0176c(int r6, Q.n r7) {
            r5 = this;
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            java.lang.Object r1 = Q.p.f2655h     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)     // Catch: java.lang.Throwable -> L24
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L24
            r3 = 1
            r4 = 0
            if (r2 != r3) goto L18
            r2 = 0
            java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L24
            goto L19
        L18:
            r2 = r4
        L19:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            Q.a r2 = new Q.a     // Catch: java.lang.Throwable -> L24
            r3 = 0
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r6 = move-exception
            goto L2b
        L26:
            monitor-exit(r0)
            r5.<init>(r6, r7, r4, r2)
            return
        L2b:
            monitor-exit(r0)
            throw r6
    }

    @Override // Q.C0177d
    public final Q.C0177d B(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4) {
            r2 = this;
            Q.b r0 = new Q.b
            r1 = 0
            r0.<init>(r3, r4, r1)
            G.Y r3 = new G.Y
            r4 = 1
            r3.<init>(r4, r0)
            java.lang.Object r3 = Q.p.f(r3)
            Q.i r3 = (Q.i) r3
            Q.d r3 = (Q.C0177d) r3
            return r3
    }

    @Override // Q.C0177d, Q.i
    public final void c() {
            r2 = this;
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = r2.f2627d     // Catch: java.lang.Throwable -> Lf
            if (r1 < 0) goto Ld
            Q.p.u(r1)     // Catch: java.lang.Throwable -> Lf
            r1 = -1
            r2.f2627d = r1     // Catch: java.lang.Throwable -> Lf
        Ld:
            monitor-exit(r0)
            return
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // Q.C0177d, Q.i
    public final void k() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.C0177d, Q.i
    public final void l() {
            r1 = this;
            Q.t.g()
            r0 = 0
            throw r0
    }

    @Override // Q.C0177d, Q.i
    public final void m() {
            r0 = this;
            Q.p.a()
            return
    }

    @Override // Q.C0177d, Q.i
    public final Q.i t(kotlin.jvm.functions.Function1 r3) {
            r2 = this;
            A.h0 r0 = new A.h0
            r1 = 8
            r0.<init>(r1, r3)
            G.Y r3 = new G.Y
            r1 = 1
            r3.<init>(r1, r0)
            java.lang.Object r3 = Q.p.f(r3)
            Q.i r3 = (Q.i) r3
            return r3
    }

    @Override // Q.C0177d
    public final Q.t v() {
            r2 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot"
            r0.<init>(r1)
            throw r0
    }
}
