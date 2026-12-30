package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M implements P1.InterfaceC0171f {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f41d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43f;

    public /* synthetic */ M(java.lang.Object r1, M1.InterfaceC0156w r2, int r3) {
            r0 = this;
            r0.f41d = r3
            r0.f43f = r1
            r0.f42e = r2
            r0.<init>()
            return
    }

    public M(kotlin.jvm.functions.Function2 r2, D1.t r3) {
            r1 = this;
            r0 = 3
            r1.f41d = r0
            r1.<init>()
            x1.i r2 = (x1.i) r2
            r1.f43f = r2
            r1.f42e = r3
            return
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r12, v1.d r13) {
            r11 = this;
            int r0 = r11.f41d
            switch(r0) {
                case 0: goto L119;
                case 1: goto L9a;
                case 2: goto L64;
                default: goto L5;
            }
        L5:
            boolean r0 = r13 instanceof P1.l
            if (r0 == 0) goto L18
            r0 = r13
            P1.l r0 = (P1.l) r0
            int r1 = r0.f2536i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f2536i = r1
            goto L1d
        L18:
            P1.l r0 = new P1.l
            r0.<init>(r11, r13)
        L1d:
            java.lang.Object r13 = r0.f2535h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2536i
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r12 = r0.f2538k
            A.M r0 = r0.f2534g
            Y.d.o0(r13)
            goto L4d
        L30:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L38:
            Y.d.o0(r13)
            r0.f2534g = r11
            r0.f2538k = r12
            r0.f2536i = r3
            java.lang.Object r13 = r11.f43f
            x1.i r13 = (x1.i) r13
            java.lang.Object r13 = r13.invoke(r12, r0)
            if (r13 != r1) goto L4c
            goto L57
        L4c:
            r0 = r11
        L4d:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L58
            r1.m r1 = r1.C0871m.f7018a
        L57:
            return r1
        L58:
            java.lang.Object r13 = r0.f42e
            D1.t r13 = (D1.t) r13
            r13.f943d = r12
            Q1.a r12 = new Q1.a
            r12.<init>(r0)
            throw r12
        L64:
            q.h r12 = (q.InterfaceC0734h) r12
            boolean r13 = r12 instanceof q.InterfaceC0739m
            java.lang.Object r0 = r11.f43f
            C.y r0 = (C.y) r0
            if (r13 == 0) goto L7e
            boolean r13 = r0.f428y
            if (r13 == 0) goto L78
            q.m r12 = (q.InterfaceC0739m) r12
            r0.y0(r12)
            goto L97
        L78:
            j.x r13 = r0.f429z
            r13.a(r12)
            goto L97
        L7e:
            C.F r13 = r0.f425v
            if (r13 != 0) goto L90
            C.F r13 = new C.F
            D.J r1 = r0.f424u
            boolean r2 = r0.f421r
            r13.<init>(r1, r2)
            q0.AbstractC0754f.m(r0)
            r0.f425v = r13
        L90:
            java.lang.Object r0 = r11.f42e
            M1.w r0 = (M1.InterfaceC0156w) r0
            r13.b(r12, r0)
        L97:
            r1.m r12 = r1.C0871m.f7018a
            return r12
        L9a:
            q.h r12 = (q.InterfaceC0734h) r12
            boolean r13 = r12 instanceof q.C0737k
            java.lang.Object r0 = r11.f43f
            C.a r0 = (C.C0038a) r0
            if (r13 == 0) goto Le1
            r2 = r12
            q.k r2 = (q.C0737k) r2
            C.r r12 = r0.f348k
            if (r12 == 0) goto Lac
            goto Lb7
        Lac:
            android.view.ViewGroup r12 = r0.f347j
            C.r r12 = C.C.a(r12)
            r0.f348k = r12
            D1.i.b(r12)
        Lb7:
            C.u r12 = r12.a(r0)
            long r4 = r0.f351n
            int r6 = r0.f352o
            G.c0 r13 = r0.f345h
            java.lang.Object r13 = r13.getValue()
            Z.t r13 = (Z.C0218t) r13
            long r7 = r13.f3290a
            G.c0 r13 = r0.f346i
            java.lang.Object r13 = r13.getValue()
            C.h r13 = (C.C0045h) r13
            float r9 = r13.f371d
            A.K r10 = r0.f353p
            boolean r3 = r0.f343f
            r1 = r12
            r1.b(r2, r3, r4, r6, r7, r9, r10)
            G.j0 r13 = r0.f349l
            r13.setValue(r12)
            goto L116
        Le1:
            boolean r13 = r12 instanceof q.C0738l
            if (r13 == 0) goto Lf7
            q.l r12 = (q.C0738l) r12
            q.k r12 = r12.f6085a
            G.j0 r12 = r0.f349l
            java.lang.Object r12 = r12.getValue()
            C.u r12 = (C.u) r12
            if (r12 == 0) goto L116
            r12.d()
            goto L116
        Lf7:
            boolean r13 = r12 instanceof q.C0736j
            if (r13 == 0) goto L10d
            q.j r12 = (q.C0736j) r12
            q.k r12 = r12.f6083a
            G.j0 r12 = r0.f349l
            java.lang.Object r12 = r12.getValue()
            C.u r12 = (C.u) r12
            if (r12 == 0) goto L116
            r12.d()
            goto L116
        L10d:
            C.F r13 = r0.f342e
            java.lang.Object r0 = r11.f42e
            M1.w r0 = (M1.InterfaceC0156w) r0
            r13.b(r12, r0)
        L116:
            r1.m r12 = r1.C0871m.f7018a
            return r12
        L119:
            Y.c r12 = (Y.c) r12
            long r0 = r12.f3093a
            java.lang.Object r12 = r11.f43f
            m.d r12 = (m.C0454d) r12
            java.lang.Object r2 = r12.d()
            Y.c r2 = (Y.c) r2
            long r2 = r2.f3093a
            boolean r2 = Y.d.b0(r2)
            r1.m r3 = r1.C0871m.f7018a
            if (r2 == 0) goto L15c
            boolean r2 = Y.d.b0(r0)
            if (r2 == 0) goto L15c
            java.lang.Object r2 = r12.d()
            Y.c r2 = (Y.c) r2
            long r4 = r2.f3093a
            float r2 = Y.c.e(r4)
            float r4 = Y.c.e(r0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L14c
            goto L15c
        L14c:
            A.L r13 = new A.L
            r2 = 0
            r13.<init>(r12, r0, r2)
            r12 = 3
            r0 = 0
            java.lang.Object r1 = r11.f42e
            M1.w r1 = (M1.InterfaceC0156w) r1
            M1.AbstractC0157x.p(r1, r2, r0, r13, r12)
            goto L16a
        L15c:
            Y.c r2 = new Y.c
            r2.<init>(r0)
            java.lang.Object r12 = r12.e(r2, r13)
            w1.a r13 = w1.a.f7763d
            if (r12 != r13) goto L16a
            r3 = r12
        L16a:
            return r3
    }
}
