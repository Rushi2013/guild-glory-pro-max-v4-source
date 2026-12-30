package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7435h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f7436i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f7437j;

    public U(k0.C0392C r1, w.Z r2, v1.d r3) {
            r0 = this;
            r0.f7436i = r1
            r0.f7437j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            w.U r0 = new w.U
            k0.C r1 = r3.f7436i
            w.Z r2 = r3.f7437j
            r0.<init>(r1, r2, r5)
            r0.f7435h = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f7435h
            M1.w r7 = (M1.InterfaceC0156w) r7
            w.S r0 = new w.S
            k0.C r1 = r6.f7436i
            w.Z r2 = r6.f7437j
            r3 = 0
            r0.<init>(r1, r2, r3)
            r4 = 4
            r5 = 1
            M1.AbstractC0157x.p(r7, r3, r4, r0, r5)
            w.T r0 = new w.T
            r0.<init>(r1, r2, r3)
            M1.k0 r7 = M1.AbstractC0157x.p(r7, r3, r4, r0, r5)
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.U r1 = (w.U) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
