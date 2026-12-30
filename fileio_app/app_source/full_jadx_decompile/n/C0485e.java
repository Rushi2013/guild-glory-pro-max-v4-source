package n;
/* renamed from: n.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0485e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5027h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5028i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q.C0737k f5029j;

    public C0485e(n.C0498s r1, q.C0737k r2, v1.d r3) {
            r0 = this;
            r0.f5028i = r1
            r0.f5029j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            n.e r3 = new n.e
            n.s r0 = r2.f5028i
            q.k r1 = r2.f5029j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f5027h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L29
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            n.s r4 = r3.f5028i
            q.i r4 = r4.f5111s
            if (r4 == 0) goto L29
            r3.f5027h = r2
            q.k r1 = r3.f5029j
            java.lang.Object r4 = r4.a(r1, r3)
            if (r4 != r0) goto L29
            return r0
        L29:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.e r1 = (n.C0485e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
