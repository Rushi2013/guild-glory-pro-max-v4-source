package x;
/* renamed from: x.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0969b extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7778h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7779i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ x.C0970c f7780j;

    public C0969b(x.C0970c r1, v1.d r2) {
            r0 = this;
            r0.f7780j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            x.b r0 = new x.b
            x.c r1 = r2.f7780j
            r0.<init>(r1, r4)
            r0.f7779i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f7778h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L2d
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f7779i
            k0.C r6 = (k0.C0392C) r6
            x.a r1 = new x.a
            x.c r3 = r5.f7780j
            r4 = 0
            r1.<init>(r3, r4)
            r5.f7778h = r2
            java.lang.Object r6 = Y.f.k(r6, r1, r5)
            if (r6 != r0) goto L2d
            return r0
        L2d:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            x.b r1 = (x.C0969b) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
