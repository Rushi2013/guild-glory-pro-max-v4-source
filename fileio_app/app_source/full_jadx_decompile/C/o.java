package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f386h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C.p f387i;

    public o(C.p r1, v1.d r2) {
            r0 = this;
            r0.f387i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            C.o r0 = new C.o
            C.p r1 = r2.f387i
            r0.<init>(r1, r4)
            r0.f386h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            Y.d.o0(r5)
            java.lang.Object r5 = r4.f386h
            M1.w r5 = (M1.InterfaceC0156w) r5
            C.n r0 = new C.n
            C.p r1 = r4.f387i
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 3
            r3 = 0
            M1.k0 r5 = M1.AbstractC0157x.p(r5, r2, r3, r0, r1)
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.o r1 = (C.o) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
