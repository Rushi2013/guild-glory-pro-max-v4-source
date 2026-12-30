package o;
/* renamed from: o.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0514f extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5182f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5183g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A.h0 f5184h;

    public C0514f(A.h0 r1, v1.d r2) {
            r0 = this;
            r0.f5184h = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            o.f r0 = new o.f
            A.h0 r1 = r2.f5184h
            r0.<init>(r1, r4)
            r0.f5183g = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f5182f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            Y.d.o0(r8)
            goto L58
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            java.lang.Object r1 = r7.f5183g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r8)
            goto L33
        L20:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f5183g
            r1 = r8
            k0.A r1 = (k0.C0390A) r1
            r7.f5183g = r1
            r7.f5182f = r3
            java.lang.Object r8 = Y.f.f(r1, r7)
            if (r8 != r0) goto L33
            return r0
        L33:
            k0.s r8 = (k0.s) r8
            r8.a()
            A.h0 r3 = r7.f5184h
            o.m r4 = new o.m
            long r5 = r8.f4461c
            r4.<init>(r5)
            java.lang.Object r8 = r3.f153f
            o.o r8 = (o.C0523o) r8
            G.j0 r8 = r8.f5210a
            r8.setValue(r4)
            r8 = 0
            r7.f5183g = r8
            r7.f5182f = r2
            k0.j r8 = k0.EnumC0402j.f4447e
            java.lang.Object r8 = p.U0.e(r1, r8, r7)
            if (r8 != r0) goto L58
            return r0
        L58:
            k0.s r8 = (k0.s) r8
            if (r8 == 0) goto L5f
            r8.a()
        L5f:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o.f r1 = (o.C0514f) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
