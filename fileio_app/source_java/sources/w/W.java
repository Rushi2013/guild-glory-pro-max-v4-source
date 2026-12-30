package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class W extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public k0.s f7440f;

    /* renamed from: g  reason: collision with root package name */
    public int f7441g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7442h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w.Z f7443i;

    public W(w.Z r1, v1.d r2) {
            r0 = this;
            r0.f7443i = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w.W r0 = new w.W
            w.Z r1 = r2.f7443i
            r0.<init>(r1, r4)
            r0.f7442h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r13) {
            r12 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r12.f7441g
            r2 = 1
            r3 = 2
            w.Z r4 = r12.f7443i
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            k0.s r1 = r12.f7440f
            java.lang.Object r2 = r12.f7442h
            k0.A r2 = (k0.C0390A) r2
            Y.d.o0(r13)
            goto L53
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f7442h
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r13)
            goto L3b
        L28:
            Y.d.o0(r13)
            java.lang.Object r13 = r12.f7442h
            r1 = r13
            k0.A r1 = (k0.C0390A) r1
            r12.f7442h = r1
            r12.f7441g = r2
            java.lang.Object r13 = p.U0.c(r1, r12, r3)
            if (r13 != r0) goto L3b
            return r0
        L3b:
            k0.s r13 = (k0.s) r13
            long r5 = r13.f4461c
            r4.e()
            r2 = r1
            r1 = r13
        L44:
            r12.f7442h = r2
            r12.f7440f = r1
            r12.f7441g = r3
            k0.j r13 = k0.EnumC0402j.f4447e
            java.lang.Object r13 = r2.a(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            k0.i r13 = (k0.C0401i) r13
            java.lang.Object r13 = r13.f4443a
            int r5 = r13.size()
            r6 = 0
        L5c:
            if (r6 >= r5) goto L76
            java.lang.Object r7 = r13.get(r6)
            k0.s r7 = (k0.s) r7
            long r8 = r7.f4459a
            long r10 = r1.f4459a
            boolean r8 = k0.r.a(r8, r10)
            if (r8 == 0) goto L73
            boolean r7 = r7.f4462d
            if (r7 == 0) goto L73
            goto L44
        L73:
            int r6 = r6 + 1
            goto L5c
        L76:
            r4.b()
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.W r1 = (w.W) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
