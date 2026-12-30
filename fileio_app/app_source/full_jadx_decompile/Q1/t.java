package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t extends x1.c implements P1.InterfaceC0171f {

    /* renamed from: g  reason: collision with root package name */
    public final P1.InterfaceC0171f f2760g;

    /* renamed from: h  reason: collision with root package name */
    public final v1.i f2761h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2762i;

    /* renamed from: j  reason: collision with root package name */
    public v1.i f2763j;

    /* renamed from: k  reason: collision with root package name */
    public v1.d f2764k;

    public t(P1.InterfaceC0171f r3, v1.i r4) {
            r2 = this;
            Q1.q r0 = Q1.q.f2757d
            v1.j r1 = v1.j.f7354d
            r2.<init>(r0, r1)
            r2.f2760g = r3
            r2.f2761h = r4
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            Q1.s r0 = Q1.s.f2759e
            java.lang.Object r3 = r4.g(r3, r0)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r2.f2762i = r3
            return
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r2, v1.d r3) {
            r1 = this;
            java.lang.Object r2 = r1.f(r3, r2)     // Catch: java.lang.Throwable -> Lc
            w1.a r3 = w1.a.f7763d
            if (r2 != r3) goto L9
            return r2
        L9:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        Lc:
            r2 = move-exception
            Q1.o r0 = new Q1.o
            v1.i r3 = r3.l()
            r0.<init>(r2, r3)
            r1.f2763j = r0
            throw r2
    }

    @Override // x1.a
    public final java.lang.StackTraceElement c() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r4)
            if (r0 == 0) goto L11
            Q1.o r1 = new Q1.o
            v1.i r2 = r3.l()
            r1.<init>(r0, r2)
            r3.f2763j = r1
        L11:
            v1.d r0 = r3.f2764k
            if (r0 == 0) goto L18
            r0.r(r4)
        L18:
            w1.a r4 = w1.a.f7763d
            return r4
    }

    public final java.lang.Object f(v1.d r5, java.lang.Object r6) {
            r4 = this;
            v1.i r0 = r5.l()
            M1.AbstractC0157x.f(r0)
            v1.i r1 = r4.f2763j
            if (r1 == r0) goto L7f
            boolean r2 = r1 instanceof Q1.o
            if (r2 != 0) goto L52
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            D.z r2 = new D.z
            r3 = 6
            r2.<init>(r3, r4)
            java.lang.Object r1 = r0.g(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r2 = r4.f2762i
            if (r1 != r2) goto L2b
            r4.f2763j = r0
            goto L7f
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Flow invariant is violated:\n\t\tFlow was collected in "
            r6.<init>(r1)
            v1.i r1 = r4.f2761h
            r6.append(r1)
            java.lang.String r1 = ",\n\t\tbut emission happened in "
            r6.append(r1)
            r6.append(r0)
            java.lang.String r0 = ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L52:
            Q1.o r1 = (Q1.o) r1
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception "
            r0.<init>(r2)
            java.lang.Throwable r1 = r1.f2755d
            r0.append(r1)
            java.lang.String r1 = ", but then emission attempt of value '"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = L1.h.k0(r6)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L7f:
            r4.f2764k = r5
            Q1.u r5 = Q1.v.f2766a
            P1.f r0 = r4.f2760g
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"
            D1.i.c(r0, r1)
            r5.getClass()
            java.lang.Object r5 = r0.a(r6, r4)
            w1.a r6 = w1.a.f7763d
            boolean r6 = D1.i.a(r5, r6)
            if (r6 != 0) goto L9c
            r6 = 0
            r4.f2764k = r6
        L9c:
            return r5
    }

    @Override // x1.a, x1.d
    public final x1.d h() {
            r2 = this;
            v1.d r0 = r2.f2764k
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // x1.c, v1.d
    public final v1.i l() {
            r1 = this;
            v1.i r0 = r1.f2763j
            if (r0 != 0) goto L6
            v1.j r0 = v1.j.f7354d
        L6:
            return r0
    }
}
