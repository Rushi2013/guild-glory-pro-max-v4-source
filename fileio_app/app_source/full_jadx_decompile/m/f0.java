package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public float f4812h;

    /* renamed from: i  reason: collision with root package name */
    public int f4813i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4814j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4815k;

    public f0(m.h0 r1, v1.d r2) {
            r0 = this;
            r0.f4815k = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            m.f0 r0 = new m.f0
            m.h0 r1 = r2.f4815k
            r0.<init>(r1, r4)
            r0.f4814j = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f4813i
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            float r1 = r5.f4812h
            java.lang.Object r3 = r5.f4814j
            M1.w r3 = (M1.InterfaceC0156w) r3
            Y.d.o0(r6)
            goto L2b
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f4814j
            M1.w r6 = (M1.InterfaceC0156w) r6
            v1.i r1 = r6.n()
            float r1 = m.AbstractC0455e.h(r1)
            r3 = r6
        L2b:
            boolean r6 = M1.AbstractC0157x.m(r3)
            if (r6 == 0) goto L4e
            m.e0 r6 = new m.e0
            m.h0 r4 = r5.f4815k
            r6.<init>(r4, r1)
            r5.f4814j = r3
            r5.f4812h = r1
            r5.f4813i = r2
            v1.i r4 = r5.f7892e
            D1.i.b(r4)
            G.X r4 = G.C0089d.E(r4)
            java.lang.Object r6 = r4.v(r6, r5)
            if (r6 != r0) goto L2b
            return r0
        L4e:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            m.f0 r1 = (m.f0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
