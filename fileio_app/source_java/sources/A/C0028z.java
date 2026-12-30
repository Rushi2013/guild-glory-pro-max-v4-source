package A;
/* renamed from: A.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0028z extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f211f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f212g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A.Z f213h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ A.C0015l f214i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f215j;

    public C0028z(A.Z r1, A.C0015l r2, w.Z r3, v1.d r4) {
            r0 = this;
            r0.f213h = r1
            r0.f214i = r2
            r0.f215j = r3
            r0.<init>(r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            A.z r0 = new A.z
            A.l r1 = r4.f214i
            w.Z r2 = r4.f215j
            A.Z r3 = r4.f213h
            r0.<init>(r3, r1, r2, r6)
            r0.f212g = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f211f
            r2 = 1
            r3 = 3
            r4 = 2
            if (r1 == 0) goto L24
            if (r1 == r2) goto L1c
            if (r1 == r4) goto L18
            if (r1 != r3) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L18:
            Y.d.o0(r10)
            goto L81
        L1c:
            java.lang.Object r1 = r9.f212g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r10)
            goto L37
        L24:
            Y.d.o0(r10)
            java.lang.Object r10 = r9.f212g
            r1 = r10
            k0.A r1 = (k0.C0390A) r1
            r9.f212g = r1
            r9.f211f = r2
            java.lang.Object r10 = F1.a.h(r1, r9)
            if (r10 != r0) goto L37
            return r0
        L37:
            k0.i r10 = (k0.C0401i) r10
            boolean r2 = F1.a.P(r10)
            r5 = 0
            if (r2 == 0) goto L6e
            int r2 = r10.f4444b
            r2 = r2 & 33
            if (r2 == 0) goto L6e
            java.lang.Object r2 = r10.f4443a
            int r6 = r2.size()
            r7 = 0
        L4d:
            if (r7 >= r6) goto L5f
            java.lang.Object r8 = r2.get(r7)
            k0.s r8 = (k0.s) r8
            boolean r8 = r8.b()
            if (r8 == 0) goto L5c
            goto L6e
        L5c:
            int r7 = r7 + 1
            goto L4d
        L5f:
            r9.f212g = r5
            r9.f211f = r4
            A.l r2 = r9.f214i
            A.Z r3 = r9.f213h
            java.lang.Object r10 = F1.a.m(r1, r3, r2, r10, r9)
            if (r10 != r0) goto L81
            return r0
        L6e:
            boolean r2 = F1.a.P(r10)
            if (r2 != 0) goto L81
            r9.f212g = r5
            r9.f211f = r3
            w.Z r2 = r9.f215j
            java.lang.Object r10 = F1.a.n(r1, r2, r10, r9)
            if (r10 != r0) goto L81
            return r0
        L81:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.z r1 = (A.C0028z) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
