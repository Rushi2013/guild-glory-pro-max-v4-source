package o;
/* renamed from: o.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0513e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5179h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5180i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ o.C0523o f5181j;

    public C0513e(o.C0523o r1, v1.d r2) {
            r0 = this;
            r0.f5181j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            o.e r0 = new o.e
            o.o r1 = r2.f5181j
            r0.<init>(r1, r4)
            r0.f5180i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f5179h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r7)
            goto L3a
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f5180i
            k0.C r7 = (k0.C0392C) r7
            A.h0 r1 = new A.h0
            o.o r4 = r6.f5181j
            r5 = 20
            r1.<init>(r5, r4)
            r6.f5179h = r3
            o.f r3 = new o.f
            r4 = 0
            r3.<init>(r1, r4)
            java.lang.Object r7 = Y.f.k(r7, r3, r6)
            if (r7 != r0) goto L36
            goto L37
        L36:
            r7 = r2
        L37:
            if (r7 != r0) goto L3a
            return r0
        L3a:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o.e r1 = (o.C0513e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
