package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p0 extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public n.o0 f5091q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5092r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5093s;

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            boolean r1 = r0.f5093s
            if (r1 == 0) goto L9
            int r1 = r2.R(r3)
            goto L10
        L9:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.R(r1)
        L10:
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            boolean r1 = r0.f5093s
            if (r1 == 0) goto Lc
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.Q(r1)
            goto L10
        Lc:
            int r1 = r2.Q(r3)
        L10:
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            boolean r1 = r0.f5093s
            if (r1 == 0) goto L9
            int r1 = r2.c(r3)
            goto L10
        L9:
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.c(r1)
        L10:
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            boolean r1 = r0.f5093s
            if (r1 == 0) goto Lc
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.N(r1)
            goto L10
        Lc:
            int r1 = r2.N(r3)
        L10:
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r10, o0.InterfaceC0528D r11, long r12) {
            r9 = this;
            boolean r0 = r9.f5093s
            if (r0 == 0) goto L7
            p.N r0 = p.EnumC0631N.f5646d
            goto L9
        L7:
            p.N r0 = p.EnumC0631N.f5647e
        L9:
            Y.h.j(r12, r0)
            boolean r0 = r9.f5093s
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == 0) goto L15
            r7 = r1
            goto L1a
        L15:
            int r0 = L0.a.g(r12)
            r7 = r0
        L1a:
            boolean r0 = r9.f5093s
            if (r0 == 0) goto L22
            int r1 = L0.a.h(r12)
        L22:
            r5 = r1
            r4 = 0
            r6 = 0
            r8 = 5
            r2 = r12
            long r0 = L0.a.a(r2, r4, r5, r6, r7, r8)
            o0.M r11 = r11.a(r0)
            int r0 = r11.f5239d
            int r1 = L0.a.h(r12)
            if (r0 <= r1) goto L38
            r0 = r1
        L38:
            int r1 = r11.f5240e
            int r12 = L0.a.g(r12)
            if (r1 <= r12) goto L41
            r1 = r12
        L41:
            int r12 = r11.f5240e
            int r12 = r12 - r1
            int r13 = r11.f5239d
            int r13 = r13 - r0
            boolean r2 = r9.f5093s
            if (r2 == 0) goto L4c
            goto L4d
        L4c:
            r12 = r13
        L4d:
            n.o0 r13 = r9.f5091q
            G.g0 r2 = r13.f5078d
            G.g0 r13 = r13.f5075a
            r2.h(r12)
            Q.i r2 = Q.t.c()
            if (r2 == 0) goto L61
            kotlin.jvm.functions.Function1 r3 = r2.f()
            goto L62
        L61:
            r3 = 0
        L62:
            Q.i r4 = Q.t.d(r2)
            int r5 = r13.g()     // Catch: java.lang.Throwable -> L70
            if (r5 <= r12) goto L72
            r13.h(r12)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r10 = move-exception
            goto L90
        L72:
            Q.t.f(r2, r4, r3)
            n.o0 r13 = r9.f5091q
            boolean r2 = r9.f5093s
            if (r2 == 0) goto L7d
            r2 = r1
            goto L7e
        L7d:
            r2 = r0
        L7e:
            G.g0 r13 = r13.f5076b
            r13.h(r2)
            G.r0 r13 = new G.r0
            r2 = 1
            r13.<init>(r12, r2, r9, r11)
            s1.u r11 = s1.u.f7170d
            o0.F r10 = r10.s(r0, r1, r11, r13)
            return r10
        L90:
            Q.t.f(r2, r4, r3)
            throw r10
    }
}
