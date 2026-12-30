package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f4966h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ n.T f4967i;

    public S(n.T r1, v1.d r2) {
            r0 = this;
            r0.f4967i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            n.S r2 = new n.S
            n.T r0 = r1.f4967i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f4966h
            r2 = 2
            r3 = 1
            n.T r4 = r7.f4967i
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            Y.d.o0(r8)
            goto L4c
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            Y.d.o0(r8)
            goto L2e
        L1e:
            Y.d.o0(r8)
        L21:
            O1.b r8 = r4.f4974H
            if (r8 == 0) goto L2e
            r7.f4966h = r3
            java.lang.Object r8 = r8.k(r7)
            if (r8 != r0) goto L2e
            return r0
        L2e:
            n.d0 r8 = r4.f4969C
            if (r8 == 0) goto L21
            n.Q r8 = n.Q.f4962f
            r7.f4966h = r2
            v1.i r1 = r7.f7892e
            D1.i.b(r1)
            G.X r1 = G.C0089d.E(r1)
            G.Y r5 = new G.Y
            r6 = 0
            r5.<init>(r6, r8)
            java.lang.Object r8 = r1.v(r5, r7)
            if (r8 != r0) goto L4c
            return r0
        L4c:
            n.d0 r8 = r4.f4969C
            if (r8 == 0) goto L21
            n.f0 r8 = (n.f0) r8
            r8.d()
            goto L21
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.S r1 = (n.S) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
