package P0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends F1.a {
    @Override // F1.a
    public final void X(P0.f r1, P0.f r2) {
            r0 = this;
            r1.f2478b = r2
            return
    }

    @Override // F1.a
    public final void Y(P0.f r1, java.lang.Thread r2) {
            r0 = this;
            r1.f2477a = r2
            return
    }

    @Override // F1.a
    public final boolean p(P0.g r3, P0.c r4) {
            r2 = this;
            P0.c r0 = P0.c.f2469b
            monitor-enter(r3)
            P0.c r1 = r3.f2484b     // Catch: java.lang.Throwable -> Lc
            if (r1 != r4) goto Le
            r3.f2484b = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            r3 = 1
            return r3
        Lc:
            r4 = move-exception
            goto L11
        Le:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            r3 = 0
            return r3
        L11:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            throw r4
    }

    @Override // F1.a
    public final boolean q(P0.g r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r2.f2483a     // Catch: java.lang.Throwable -> La
            if (r0 != r3) goto Lc
            r2.f2483a = r4     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2 = 1
            return r2
        La:
            r3 = move-exception
            goto Lf
        Lc:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2 = 0
            return r2
        Lf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r3
    }

    @Override // F1.a
    public final boolean r(P0.g r2, P0.f r3, P0.f r4) {
            r1 = this;
            monitor-enter(r2)
            P0.f r0 = r2.f2485c     // Catch: java.lang.Throwable -> La
            if (r0 != r3) goto Lc
            r2.f2485c = r4     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2 = 1
            return r2
        La:
            r3 = move-exception
            goto Lf
        Lc:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2 = 0
            return r2
        Lf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r3
    }
}
