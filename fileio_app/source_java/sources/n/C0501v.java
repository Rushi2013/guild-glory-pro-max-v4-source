package n;
/* renamed from: n.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0501v extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5124h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ n.C0502w f5125i;

    public C0501v(n.C0502w r1, v1.d r2) {
            r0 = this;
            r0.f5125i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            n.v r2 = new n.v
            n.w r0 = r1.f5125i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f5124h
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Y.d.o0(r10)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            Y.d.o0(r10)
            D1.r r4 = new D1.r
            r4.<init>()
            D1.r r5 = new D1.r
            r5.<init>()
            D1.r r6 = new D1.r
            r6.<init>()
            n.w r7 = r9.f5125i
            q.i r10 = r7.f5126q
            P1.v r10 = r10.f6082a
            Q1.l r1 = new Q1.l
            r8 = 1
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r9.f5124h = r2
            r10.getClass()
            P1.v.k(r10, r1, r9)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.v r1 = (n.C0501v) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
