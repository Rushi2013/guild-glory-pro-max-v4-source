package p;
/* renamed from: p.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0661o extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5830h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ p.C0665q f5831i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ n.V f5832j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f5833k;

    public C0661o(p.C0665q r1, n.V r2, kotlin.jvm.functions.Function2 r3, v1.d r4) {
            r0 = this;
            r0.f5831i = r1
            r0.f5832j = r2
            r0.f5833k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.o r4 = new p.o
            n.V r0 = r3.f5832j
            kotlin.jvm.functions.Function2 r1 = r3.f5833k
            p.q r2 = r3.f5831i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r10) {
            r9 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r9.f5830h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r10)
            goto L3b
        Ld:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L15:
            Y.d.o0(r10)
            p.q r10 = r9.f5831i
            n.Y r5 = r10.f5843c
            p.p r7 = r10.f5842b
            p.n r6 = new p.n
            kotlin.jvm.functions.Function2 r1 = r9.f5833k
            r3 = 0
            r6.<init>(r10, r1, r3)
            r9.f5830h = r2
            r5.getClass()
            n.X r10 = new n.X
            r8 = 0
            n.V r4 = r9.f5832j
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r10 = M1.AbstractC0157x.d(r10, r9)
            if (r10 != r0) goto L3b
            return r0
        L3b:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.o r1 = (p.C0661o) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
