package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ p.Q f5600h;

    public F0(p.Q r1, v1.d r2) {
            r0 = this;
            r0.f5600h = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            p.F0 r2 = new p.F0
            p.Q r0 = r1.f5600h
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r2) {
            r1 = this;
            Y.d.o0(r2)
            p.Q r2 = r1.f5600h
            r0 = 1
            r2.f5664e = r0
            r0 = 0
            U1.d r2 = r2.f5666g
            r2.d(r0)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.F0 r1 = (p.F0) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
