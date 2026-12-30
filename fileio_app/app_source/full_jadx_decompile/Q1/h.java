package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h implements Q1.p {

    /* renamed from: d  reason: collision with root package name */
    public final v1.i f2732d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2733e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2734f;

    /* renamed from: g  reason: collision with root package name */
    public final P1.InterfaceC0170e f2735g;

    public h(P1.InterfaceC0170e r1, v1.i r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f2732d = r2
            r0.f2733e = r3
            r0.f2734f = r4
            r0.f2735g = r1
            return
    }

    public abstract Q1.h a(v1.i r1, int r2, int r3);

    public P1.InterfaceC0170e b() {
            r1 = this;
            r0 = 0
            return r0
    }

    public abstract java.lang.Object c(P1.InterfaceC0171f r1, x1.c r2);

    public final java.lang.String d() {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 4
            r0.<init>(r1)
            v1.j r1 = v1.j.f7354d
            v1.i r2 = r7.f2732d
            if (r2 == r1) goto L1d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "context="
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.add(r1)
        L1d:
            r1 = -3
            int r2 = r7.f2733e
            if (r2 == r1) goto L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "capacity="
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.add(r1)
        L33:
            r1 = 1
            int r2 = r7.f2734f
            if (r2 == r1) goto L45
            java.lang.String r1 = A.AbstractC0016m.p(r2)
            java.lang.String r2 = "onBufferOverflow="
            java.lang.String r1 = r2.concat(r1)
            r0.add(r1)
        L45:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.Class r1 = r7.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r6.append(r1)
            r1 = 91
            r6.append(r1)
            r3 = 0
            r4 = 0
            java.lang.String r1 = ", "
            r2 = 0
            r5 = 62
            java.lang.String r0 = s1.l.U(r0, r1, r2, r3, r4, r5)
            r6.append(r0)
            r0 = 93
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            return r0
    }

    @Override // Q1.p
    public final P1.InterfaceC0170e h(v1.i r5, int r6, int r7) {
            r4 = this;
            v1.i r0 = r4.f2732d
            v1.i r5 = r5.o(r0)
            r1 = 1
            int r2 = r4.f2734f
            int r3 = r4.f2733e
            if (r7 == r1) goto Le
            goto L25
        Le:
            r7 = -3
            if (r3 != r7) goto L12
            goto L24
        L12:
            if (r6 != r7) goto L16
        L14:
            r6 = r3
            goto L24
        L16:
            r7 = -2
            if (r3 != r7) goto L1a
            goto L24
        L1a:
            if (r6 != r7) goto L1d
            goto L14
        L1d:
            int r6 = r6 + r3
            if (r6 < 0) goto L21
            goto L24
        L21:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L24:
            r7 = r2
        L25:
            boolean r0 = D1.i.a(r5, r0)
            if (r0 == 0) goto L30
            if (r6 != r3) goto L30
            if (r7 != r2) goto L30
            return r4
        L30:
            Q1.h r5 = r4.a(r5, r6, r7)
            return r5
    }

    @Override // P1.InterfaceC0170e
    public final java.lang.Object i(P1.InterfaceC0171f r8, v1.d r9) {
            r7 = this;
            r1.m r0 = r1.C0871m.f7018a
            w1.a r1 = w1.a.f7763d
            int r2 = r7.f2733e
            r3 = -3
            r4 = 0
            if (r2 != r3) goto L73
            v1.i r2 = r9.l()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            M1.p r5 = M1.C0150p.f2024g
            v1.i r6 = r7.f2732d
            java.lang.Object r3 = r6.g(r3, r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L25
            v1.i r3 = r2.o(r6)
            goto L2a
        L25:
            r3 = 0
            v1.i r3 = M1.AbstractC0157x.g(r2, r6, r3)
        L2a:
            boolean r5 = D1.i.a(r3, r2)
            if (r5 == 0) goto L3a
            x1.c r9 = (x1.c) r9
            java.lang.Object r8 = r7.c(r8, r9)
            if (r8 != r1) goto L83
        L38:
            r0 = r8
            goto L83
        L3a:
            v1.e r5 = v1.e.f7353d
            v1.g r6 = r3.j(r5)
            v1.g r2 = r2.j(r5)
            boolean r2 = D1.i.a(r6, r2)
            if (r2 == 0) goto L73
            v1.i r2 = r9.l()
            boolean r5 = r8 instanceof Q1.w
            if (r5 == 0) goto L54
            r5 = 1
            goto L56
        L54:
            boolean r5 = r8 instanceof Q1.r
        L56:
            if (r5 == 0) goto L59
            goto L5f
        L59:
            P1.c r5 = new P1.c
            r5.<init>(r8, r2)
            r8 = r5
        L5f:
            Q1.g r2 = new Q1.g
            r2.<init>(r7, r4)
            java.lang.Object r4 = R1.a.l(r3)
            java.lang.Object r8 = Q1.c.a(r3, r8, r4, r2, r9)
            if (r8 != r1) goto L6f
            goto L70
        L6f:
            r8 = r0
        L70:
            if (r8 != r1) goto L83
            goto L38
        L73:
            Q1.e r2 = new Q1.e
            r2.<init>(r8, r7, r4)
            java.lang.Object r8 = M1.AbstractC0157x.d(r2, r9)
            if (r8 != r1) goto L7f
            goto L80
        L7f:
            r8 = r0
        L80:
            if (r8 != r1) goto L83
            goto L38
        L83:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            P1.e r1 = r2.f2735g
            r0.append(r1)
            java.lang.String r1 = " -> "
            r0.append(r1)
            java.lang.String r1 = r2.d()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
