package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f382h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C.p f383i;

    public m(C.p r1, v1.d r2) {
            r0 = this;
            r0.f383i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            C.m r0 = new C.m
            C.p r1 = r2.f383i
            r0.<init>(r1, r4)
            r0.f382h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f382h
            M1.w r6 = (M1.InterfaceC0156w) r6
            C.j r0 = new C.j
            C.p r1 = r5.f383i
            r2 = 0
            r0.<init>(r1, r2)
            r3 = 0
            r4 = 3
            M1.AbstractC0157x.p(r6, r2, r3, r0, r4)
            C.k r0 = new C.k
            r0.<init>(r1, r2)
            M1.AbstractC0157x.p(r6, r2, r3, r0, r4)
            C.l r0 = new C.l
            r0.<init>(r1, r2)
            M1.k0 r6 = M1.AbstractC0157x.p(r6, r2, r3, r0, r4)
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.m r1 = (C.m) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
