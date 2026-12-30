package y;
/* renamed from: y.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0977b extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7917h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y.C0981f f7918i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ y.s f7919j;

    public C0977b(y.C0981f r1, y.s r2, v1.d r3) {
            r0 = this;
            r0.f7918i = r1
            r0.f7919j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            y.b r3 = new y.b
            y.s r0 = r2.f7919j
            y.f r1 = r2.f7918i
            r3.<init>(r1, r0, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f7917h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 == r2) goto L14
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L14:
            Y.d.o0(r6)
            M1.o r6 = new M1.o
            r6.<init>()
            throw r6
        L1d:
            Y.d.o0(r6)
            goto L3e
        L21:
            Y.d.o0(r6)
            y.a r6 = y.C0976a.f7913f
            r5.f7917h = r3
            v1.i r1 = r5.f7892e
            D1.i.b(r1)
            G.X r1 = G.C0089d.E(r1)
            G.Y r3 = new G.Y
            r4 = 0
            r3.<init>(r4, r6)
            java.lang.Object r6 = r1.v(r3, r5)
            if (r6 != r0) goto L3e
            return r0
        L3e:
            y.f r6 = r5.f7918i
            P1.q r6 = r6.i()
            if (r6 == 0) goto L56
            D.v r1 = new D.v
            y.s r3 = r5.f7919j
            r4 = 2
            r1.<init>(r4, r3)
            r5.f7917h = r2
            P1.v r6 = (P1.v) r6
            P1.v.k(r6, r1, r5)
            return r0
        L56:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            y.b r1 = (y.C0977b) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
