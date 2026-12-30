package w;
/* renamed from: w.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0958u extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w.Q f7692e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f7693f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ r0.c1 f7694g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7695h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ F0.y f7696i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D.N f7697j;

    public C0958u(w.Q r1, boolean r2, r0.c1 r3, A.b0 r4, F0.y r5, D.N r6) {
            r0 = this;
            r0.f7692e = r1
            r0.f7693f = r2
            r0.f7694g = r3
            r0.f7695h = r4
            r0.f7696i = r5
            r0.f7697j = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            o0.p r10 = (o0.InterfaceC0564p) r10
            w.Q r0 = r9.f7692e
            r0.f7411h = r10
            w.p0 r1 = r0.d()
            if (r1 != 0) goto Ld
            goto Lf
        Ld:
            r1.f7643b = r10
        Lf:
            boolean r10 = r9.f7693f
            if (r10 == 0) goto Lc7
            w.G r10 = r0.a()
            w.G r1 = w.EnumC0936G.f7375e
            F0.y r3 = r9.f7696i
            A.b0 r2 = r9.f7695h
            G.j0 r4 = r0.f7418o
            r5 = 0
            r6 = 1
            if (r10 != r1) goto L6a
            G.j0 r10 = r0.f7415l
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L3f
            r0.c1 r10 = r9.f7694g
            r0.d1 r10 = (r0.d1) r10
            boolean r10 = r10.a()
            if (r10 == 0) goto L3f
            r2.o()
            goto L42
        L3f:
            r2.k()
        L42:
            boolean r10 = a.AbstractC0220a.I(r2, r6)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            G.j0 r1 = r0.f7416m
            r1.setValue(r10)
            boolean r10 = a.AbstractC0220a.I(r2, r5)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            G.j0 r1 = r0.f7417n
            r1.setValue(r10)
            long r1 = r3.f1290b
            boolean r10 = z0.C1002F.b(r1)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r4.setValue(r10)
            goto L7d
        L6a:
            w.G r10 = r0.a()
            w.G r1 = w.EnumC0936G.f7376f
            if (r10 != r1) goto L7d
            boolean r10 = a.AbstractC0220a.I(r2, r6)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r4.setValue(r10)
        L7d:
            D.N r4 = r9.f7697j
            w.N.q(r0, r3, r4)
            w.p0 r10 = r0.d()
            if (r10 == 0) goto Lc7
            F0.E r1 = r0.f7408e
            if (r1 == 0) goto Lc7
            boolean r0 = r0.b()
            if (r0 == 0) goto Lc7
            o0.p r0 = r10.f7643b
            if (r0 == 0) goto Lc7
            boolean r2 = r0.r()
            if (r2 != 0) goto L9d
            goto Lc7
        L9d:
            o0.p r2 = r10.f7644c
            if (r2 == 0) goto Lc7
            r0.x0 r6 = new r0.x0
            r7 = 8
            r6.<init>(r7, r0)
            Y.e r7 = i0.c.K(r0)
            Y.e r8 = r0.W(r2, r5)
            F0.z r0 = r1.f1219a
            java.util.concurrent.atomic.AtomicReference r0 = r0.f1293b
            java.lang.Object r0 = r0.get()
            F0.E r0 = (F0.E) r0
            boolean r0 = D1.i.a(r0, r1)
            if (r0 == 0) goto Lc7
            z0.D r5 = r10.f7642a
            F0.t r2 = r1.f1220b
            r2.b(r3, r4, r5, r6, r7, r8)
        Lc7:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
