package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f1305h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f1306i;

    public C0(kotlin.jvm.functions.Function1 r1, v1.d r2) {
            r0 = this;
            r0.f1306i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            G.C0 r2 = new G.C0
            kotlin.jvm.functions.Function1 r0 = r1.f1306i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f1305h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L23
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            r3.f1305h = r2
            r1 = 16
            java.lang.Object r4 = M1.AbstractC0157x.e(r1, r3)
            if (r4 != r0) goto L23
            return r0
        L23:
            long r0 = java.lang.System.nanoTime()
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r0)
            kotlin.jvm.functions.Function1 r0 = r3.f1306i
            java.lang.Object r4 = r0.invoke(r4)
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.C0 r1 = (G.C0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
