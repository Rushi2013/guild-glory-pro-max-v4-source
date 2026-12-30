package u;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7322h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ u.i f7323i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ n.C0495o f7324j;

    public g(u.i r1, n.C0495o r2, v1.d r3) {
            r0 = this;
            r0.f7323i = r1
            r0.f7324j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            u.g r3 = new u.g
            n.o r0 = r2.f7324j
            u.i r1 = r2.f7323i
            r3.<init>(r1, r0, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f7322h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L46
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            u.i r4 = r3.f7323i
            boolean r1 = r4.f2873p
            if (r1 == 0) goto L46
            S.p r1 = r4.f2861d
            boolean r1 = r1.f2873p
            if (r1 != 0) goto L26
            r1 = 0
            goto L35
        L26:
            E0.a r1 = u.i.f7330s
            q0.p0 r1 = q0.AbstractC0754f.j(r4, r1)
            u.a r1 = (u.InterfaceC0917a) r1
            if (r1 != 0) goto L35
            u.j r1 = new u.j
            r1.<init>(r4)
        L35:
            if (r1 == 0) goto L46
            q0.Z r4 = q0.AbstractC0754f.s(r4)
            r3.f7322h = r2
            n.o r2 = r3.f7324j
            java.lang.Object r4 = r1.M(r4, r2, r3)
            if (r4 != r0) goto L46
            return r0
        L46:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            u.g r1 = (u.g) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
