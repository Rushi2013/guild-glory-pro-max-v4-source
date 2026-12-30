package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C extends T1.h {

    /* renamed from: f  reason: collision with root package name */
    public int f1954f;

    public C(int r4) {
            r3 = this;
            r0 = 0
            T1.i r2 = T1.k.f2941g
            r3.<init>(r0, r2)
            r3.f1954f = r4
            return
    }

    public abstract void b(java.lang.Object r1, java.util.concurrent.CancellationException r2);

    public abstract v1.d c();

    public java.lang.Throwable d(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof M1.C0147m
            r1 = 0
            if (r0 == 0) goto L8
            M1.m r3 = (M1.C0147m) r3
            goto L9
        L8:
            r3 = r1
        L9:
            if (r3 == 0) goto Ld
            java.lang.Throwable r1 = r3.f2019a
        Ld:
            return r1
    }

    public java.lang.Object e(java.lang.Object r1) {
            r0 = this;
            return r1
    }

    public final void f(java.lang.Throwable r3, java.lang.Throwable r4) {
            r2 = this;
            if (r3 != 0) goto L5
            if (r4 != 0) goto L5
            return
        L5:
            if (r3 == 0) goto Lc
            if (r4 == 0) goto Lc
            Y.f.h(r3, r4)
        Lc:
            if (r3 != 0) goto Lf
            r3 = r4
        Lf:
            C1.a r4 = new C1.a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fatal exception in coroutines machinery for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            D1.i.b(r3)
            r4.<init>(r0, r3)
            v1.d r3 = r2.c()
            v1.i r3 = r3.l()
            M1.AbstractC0157x.k(r4, r3)
            return
    }

    public abstract java.lang.Object g();

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            r1.m r0 = r1.C0871m.f7018a
            T1.i r1 = r11.f2932e
            v1.d r2 = r11.c()     // Catch: java.lang.Throwable -> L25
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            D1.i.c(r2, r3)     // Catch: java.lang.Throwable -> L25
            R1.g r2 = (R1.g) r2     // Catch: java.lang.Throwable -> L25
            x1.c r3 = r2.f2789h     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = r2.f2791j     // Catch: java.lang.Throwable -> L25
            v1.i r4 = r3.l()     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = R1.a.m(r4, r2)     // Catch: java.lang.Throwable -> L25
            R1.u r5 = R1.a.f2780f     // Catch: java.lang.Throwable -> L25
            r6 = 0
            if (r2 == r5) goto L28
            M1.q0 r5 = M1.AbstractC0157x.v(r3, r4, r2)     // Catch: java.lang.Throwable -> L25
            goto L29
        L25:
            r2 = move-exception
            goto L9b
        L28:
            r5 = r6
        L29:
            v1.i r7 = r3.l()     // Catch: java.lang.Throwable -> L48
            java.lang.Object r8 = r11.g()     // Catch: java.lang.Throwable -> L48
            java.lang.Throwable r9 = r11.d(r8)     // Catch: java.lang.Throwable -> L48
            if (r9 != 0) goto L4a
            int r10 = r11.f1954f     // Catch: java.lang.Throwable -> L48
            boolean r10 = M1.AbstractC0157x.o(r10)     // Catch: java.lang.Throwable -> L48
            if (r10 == 0) goto L4a
            M1.t r10 = M1.C0153t.f2034e     // Catch: java.lang.Throwable -> L48
            v1.g r7 = r7.j(r10)     // Catch: java.lang.Throwable -> L48
            M1.U r7 = (M1.U) r7     // Catch: java.lang.Throwable -> L48
            goto L4b
        L48:
            r3 = move-exception
            goto L8f
        L4a:
            r7 = r6
        L4b:
            if (r7 == 0) goto L62
            boolean r10 = r7.b()     // Catch: java.lang.Throwable -> L48
            if (r10 != 0) goto L62
            java.util.concurrent.CancellationException r7 = r7.e()     // Catch: java.lang.Throwable -> L48
            r11.b(r8, r7)     // Catch: java.lang.Throwable -> L48
            r1.i r7 = Y.d.O(r7)     // Catch: java.lang.Throwable -> L48
            r3.r(r7)     // Catch: java.lang.Throwable -> L48
            goto L73
        L62:
            if (r9 == 0) goto L6c
            r1.i r7 = Y.d.O(r9)     // Catch: java.lang.Throwable -> L48
            r3.r(r7)     // Catch: java.lang.Throwable -> L48
            goto L73
        L6c:
            java.lang.Object r7 = r11.e(r8)     // Catch: java.lang.Throwable -> L48
            r3.r(r7)     // Catch: java.lang.Throwable -> L48
        L73:
            if (r5 == 0) goto L7b
            boolean r3 = r5.h0()     // Catch: java.lang.Throwable -> L25
            if (r3 == 0) goto L7e
        L7b:
            R1.a.g(r4, r2)     // Catch: java.lang.Throwable -> L25
        L7e:
            r1.getClass()     // Catch: java.lang.Throwable -> L82
            goto L87
        L82:
            r0 = move-exception
            r1.i r0 = Y.d.O(r0)
        L87:
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r0)
            r11.f(r6, r0)
            goto Lab
        L8f:
            if (r5 == 0) goto L97
            boolean r5 = r5.h0()     // Catch: java.lang.Throwable -> L25
            if (r5 == 0) goto L9a
        L97:
            R1.a.g(r4, r2)     // Catch: java.lang.Throwable -> L25
        L9a:
            throw r3     // Catch: java.lang.Throwable -> L25
        L9b:
            r1.getClass()     // Catch: java.lang.Throwable -> L9f
            goto La4
        L9f:
            r0 = move-exception
            r1.i r0 = Y.d.O(r0)
        La4:
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r0)
            r11.f(r2, r0)
        Lab:
            return
    }
}
