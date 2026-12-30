package o1;
/* renamed from: o1.M  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0587M extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5350h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f5351i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.util.List f5352j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ n.o0 f5353k;

    public C0587M(boolean r1, java.util.List r2, n.o0 r3, v1.d r4) {
            r0 = this;
            r0.f5351i = r1
            r0.f5352j = r2
            r0.f5353k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            o1.M r4 = new o1.M
            java.util.List r0 = r3.f5352j
            n.o0 r1 = r3.f5353k
            boolean r2 = r3.f5351i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5350h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            Y.d.o0(r6)
            goto L4f
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            Y.d.o0(r6)
            goto L36
        L1c:
            Y.d.o0(r6)
            boolean r6 = r5.f5351i
            if (r6 == 0) goto L4f
            java.util.List r6 = r5.f5352j
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L4f
            r5.f5350h = r3
            r3 = 40
            java.lang.Object r6 = M1.AbstractC0157x.e(r3, r5)
            if (r6 != r0) goto L36
            return r0
        L36:
            n.o0 r6 = r5.f5353k
            G.g0 r1 = r6.f5078d
            int r1 = r1.g()
            r5.f5350h = r2
            G.g0 r2 = r6.f5075a
            int r2 = r2.g()
            int r1 = r1 - r2
            float r1 = (float) r1
            java.lang.Object r6 = Y.h.F(r6, r1, r5)
            if (r6 != r0) goto L4f
            return r0
        L4f:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.M r1 = (o1.C0587M) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
