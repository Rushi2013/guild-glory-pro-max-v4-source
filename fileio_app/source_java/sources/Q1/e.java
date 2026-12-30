package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2722h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2723i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ P1.InterfaceC0171f f2724j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Q1.h f2725k;

    public e(P1.InterfaceC0171f r1, Q1.h r2, v1.d r3) {
            r0 = this;
            r0.f2724j = r1
            r0.f2725k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            Q1.e r0 = new Q1.e
            P1.f r1 = r3.f2724j
            Q1.h r2 = r3.f2725k
            r0.<init>(r1, r2, r5)
            r0.f2723i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f2722h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r9)
            goto L65
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f2723i
            M1.w r9 = (M1.InterfaceC0156w) r9
            Q1.h r1 = r8.f2725k
            int r4 = r1.f2733e
            r5 = -3
            if (r4 != r5) goto L26
            r4 = -2
        L26:
            Q1.f r5 = new Q1.f
            r6 = 0
            r5.<init>(r1, r6)
            r6 = 4
            int r7 = r1.f2734f
            O1.b r4 = O1.i.a(r4, r7, r6)
            v1.i r9 = r9.n()
            v1.i r1 = r1.f2732d
            v1.i r9 = M1.AbstractC0157x.g(r9, r1, r3)
            T1.d r1 = M1.D.f1955a
            if (r9 == r1) goto L4d
            v1.e r6 = v1.e.f7353d
            v1.g r6 = r9.j(r6)
            if (r6 != 0) goto L4d
            v1.i r9 = r9.o(r1)
        L4d:
            O1.n r1 = new O1.n
            r1.<init>(r9, r4)
            r9 = 3
            r1.g0(r9, r1, r5)
            r8.f2722h = r3
            P1.f r9 = r8.f2724j
            java.lang.Object r9 = P1.w.d(r9, r1, r3, r8)
            if (r9 != r0) goto L61
            goto L62
        L61:
            r9 = r2
        L62:
            if (r9 != r0) goto L65
            return r0
        L65:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q1.e r1 = (Q1.e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
