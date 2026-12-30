package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q0 extends R1.r {

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.ThreadLocal f2028h;
    private volatile boolean threadLocalIsSet;

    public q0(v1.d r3, v1.i r4) {
            r2 = this;
            M1.r0 r0 = M1.r0.f2031d
            v1.g r1 = r4.j(r0)
            if (r1 != 0) goto Ld
            v1.i r0 = r4.o(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f2028h = r0
            v1.i r3 = r3.l()
            v1.e r0 = v1.e.f7353d
            v1.g r3 = r3.j(r0)
            boolean r3 = r3 instanceof M1.AbstractC0152s
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = R1.a.m(r4, r3)
            R1.a.g(r4, r3)
            r2.i0(r4, r3)
        L31:
            return
    }

    @Override // R1.r, M1.d0
    public final void D(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r5.threadLocalIsSet
            if (r0 == 0) goto L1c
            java.lang.ThreadLocal r0 = r5.f2028h
            java.lang.Object r0 = r0.get()
            r1.g r0 = (r1.C0865g) r0
            if (r0 == 0) goto L17
            java.lang.Object r1 = r0.f7011d
            v1.i r1 = (v1.i) r1
            java.lang.Object r0 = r0.f7012e
            R1.a.g(r1, r0)
        L17:
            java.lang.ThreadLocal r0 = r5.f2028h
            r0.remove()
        L1c:
            java.lang.Object r6 = M1.AbstractC0157x.q(r6)
            v1.d r0 = r5.f2813g
            v1.i r1 = r0.l()
            r2 = 0
            java.lang.Object r3 = R1.a.m(r1, r2)
            R1.u r4 = R1.a.f2780f
            if (r3 == r4) goto L33
            M1.q0 r2 = M1.AbstractC0157x.v(r0, r1, r3)
        L33:
            v1.d r0 = r5.f2813g     // Catch: java.lang.Throwable -> L44
            r0.r(r6)     // Catch: java.lang.Throwable -> L44
            if (r2 == 0) goto L40
            boolean r6 = r2.h0()
            if (r6 == 0) goto L43
        L40:
            R1.a.g(r1, r3)
        L43:
            return
        L44:
            r6 = move-exception
            if (r2 == 0) goto L4d
            boolean r0 = r2.h0()
            if (r0 == 0) goto L50
        L4d:
            R1.a.g(r1, r3)
        L50:
            throw r6
    }

    public final boolean h0() {
            r3 = this;
            boolean r0 = r3.threadLocalIsSet
            r1 = 1
            if (r0 == 0) goto Lf
            java.lang.ThreadLocal r0 = r3.f2028h
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Lf
            r0 = r1
            goto L10
        Lf:
            r0 = 0
        L10:
            java.lang.ThreadLocal r2 = r3.f2028h
            r2.remove()
            r0 = r0 ^ r1
            return r0
    }

    public final void i0(v1.i r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            r2.threadLocalIsSet = r0
            java.lang.ThreadLocal r0 = r2.f2028h
            r1.g r1 = new r1.g
            r1.<init>(r3, r4)
            r0.set(r1)
            return
    }
}
