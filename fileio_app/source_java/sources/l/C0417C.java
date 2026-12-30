package l;
/* renamed from: l.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0417C extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public m.h0 f4526q;

    /* renamed from: r  reason: collision with root package name */
    public l.C0418D f4527r;

    /* renamed from: s  reason: collision with root package name */
    public l.C0419E f4528s;

    /* renamed from: t  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f4529t;

    /* renamed from: u  reason: collision with root package name */
    public l.v f4530u;

    /* renamed from: v  reason: collision with root package name */
    public long f4531v;

    /* renamed from: w  reason: collision with root package name */
    public S.i f4532w;

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.R(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.Q(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.c(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r1, o0.InterfaceC0528D r2, int r3) {
            r0 = this;
            int r1 = r2.N(r3)
            return r1
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r21, o0.InterfaceC0528D r22, long r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            m.h0 r2 = r0.f4526q
            java.lang.Object r2 = r2.c()
            m.h0 r3 = r0.f4526q
            G.j0 r3 = r3.f4829d
            java.lang.Object r3 = r3.getValue()
            r4 = 0
            if (r2 != r3) goto L18
            r0.f4532w = r4
            goto L4d
        L18:
            S.i r2 = r0.f4532w
            if (r2 != 0) goto L4d
            m.h0 r2 = r0.f4526q
            m.b0 r2 = r2.f()
            l.u r3 = l.u.f4602d
            l.u r5 = l.u.f4603e
            boolean r2 = r2.a(r3, r5)
            if (r2 == 0) goto L3b
            l.D r2 = r0.f4527r
            l.L r2 = r2.f4534a
            r2.getClass()
            l.E r2 = r0.f4528s
            l.L r2 = r2.f4537a
            r2.getClass()
            goto L49
        L3b:
            l.E r2 = r0.f4528s
            l.L r2 = r2.f4537a
            r2.getClass()
            l.D r2 = r0.f4527r
            l.L r2 = r2.f4534a
            r2.getClass()
        L49:
            S.i r2 = S.b.f2833d
            r0.f4532w = r2
        L4d:
            boolean r2 = r21.A()
            s1.u r3 = s1.u.f7170d
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 32
            if (r2 == 0) goto L7a
            o0.M r2 = r22.a(r23)
            int r4 = r2.f5239d
            int r8 = r2.f5240e
            long r8 = i0.c.c(r4, r8)
            r0.f4531v = r8
            long r10 = r8 >> r7
            int r4 = (int) r10
            long r5 = r5 & r8
            int r5 = (int) r5
            O0.n r6 = new O0.n
            r7 = 2
            r6.<init>(r2, r7)
            o0.F r1 = r1.s(r4, r5, r3, r6)
            return r1
        L7a:
            kotlin.jvm.functions.Function0 r2 = r0.f4529t
            java.lang.Object r2 = r2.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L12c
            l.v r2 = r0.f4530u
            m.a0 r8 = r2.f4606a
            l.D r9 = r2.f4609d
            l.E r10 = r2.f4610e
            if (r8 == 0) goto La3
            l.w r11 = new l.w
            r12 = 0
            r11.<init>(r9, r10, r12)
            l.w r12 = new l.w
            r13 = 1
            r12.<init>(r9, r10, r13)
            m.Z r8 = r8.a(r11, r12)
            goto La4
        La3:
            r8 = r4
        La4:
            m.a0 r11 = r2.f4607b
            if (r11 == 0) goto Lb9
            l.w r12 = new l.w
            r13 = 2
            r12.<init>(r9, r10, r13)
            l.w r13 = new l.w
            r14 = 3
            r13.<init>(r9, r10, r14)
            m.Z r11 = r11.a(r12, r13)
            goto Lba
        Lb9:
            r11 = r4
        Lba:
            m.h0 r12 = r2.f4608c
            java.lang.Object r12 = r12.c()
            l.u r13 = l.u.f4602d
            if (r12 != r13) goto Lc7
            l.L r12 = r10.f4537a
            goto Lc9
        Lc7:
            l.L r12 = r10.f4537a
        Lc9:
            m.a0 r2 = r2.f4611f
            if (r2 == 0) goto Ld9
            l.c r12 = l.C0429c.f4558i
            P.h r13 = new P.h
            r14 = 7
            r13.<init>(r4, r9, r10, r14)
            m.Z r4 = r2.a(r12, r13)
        Ld9:
            P.h r2 = new P.h
            r9 = 6
            r2.<init>(r8, r11, r4, r9)
            o0.M r13 = r22.a(r23)
            int r4 = r13.f5239d
            int r8 = r13.f5240e
            long r8 = i0.c.c(r4, r8)
            long r10 = r0.f4531v
            long r14 = l.s.f4597a
            boolean r4 = L0.j.a(r10, r14)
            if (r4 != 0) goto Lfb
            long r10 = r0.f4531v
            r15 = r10
            r10 = r23
            goto Lfe
        Lfb:
            r10 = r23
            r15 = r8
        Lfe:
            long r8 = F1.a.v(r10, r8)
            S.i r14 = r0.f4532w
            r10 = 0
            if (r14 == 0) goto L111
            L0.k r19 = L0.k.f1917d
            r17 = r8
            long r14 = r14.a(r15, r17, r19)
            goto L112
        L111:
            r14 = r10
        L112:
            long r14 = L0.h.c(r14, r10)
            long r10 = r8 >> r7
            int r4 = (int) r10
            long r5 = r5 & r8
            int r5 = (int) r5
            l.A r6 = new l.A
            r12 = r6
            r7 = 0
            r16 = r7
            r18 = r2
            r12.<init>(r13, r14, r16, r18)
            o0.F r1 = r1.s(r4, r5, r3, r6)
            return r1
        L12c:
            r10 = r23
            o0.M r2 = r22.a(r23)
            int r4 = r2.f5239d
            int r5 = r2.f5240e
            O0.n r6 = new O0.n
            r7 = 3
            r6.<init>(r2, r7)
            o0.F r1 = r1.s(r4, r5, r3, r6)
            return r1
    }

    @Override // S.p
    public final void o0() {
            r2 = this;
            long r0 = l.s.f4597a
            r2.f4531v = r0
            return
    }
}
