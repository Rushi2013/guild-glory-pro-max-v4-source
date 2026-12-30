package U1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements M1.InterfaceC0139e, M1.s0 {

    /* renamed from: d  reason: collision with root package name */
    public final M1.C0140f f2978d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f2979e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ U1.d f2980f;

    public c(U1.d r1, M1.C0140f r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.f2980f = r1
            r0.f2978d = r2
            r0.f2979e = r3
            return
    }

    @Override // M1.InterfaceC0139e
    public final boolean C(java.lang.Throwable r2) {
            r1 = this;
            M1.f r0 = r1.f2978d
            boolean r2 = r0.C(r2)
            return r2
    }

    @Override // M1.s0
    public final void a(R1.s r2, int r3) {
            r1 = this;
            M1.f r0 = r1.f2978d
            r0.a(r2, r3)
            return
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            M1.f r0 = r1.f2978d
            v1.i r0 = r0.f2007h
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r2) {
            r1 = this;
            M1.f r0 = r1.f2978d
            r0.r(r2)
            return
    }

    @Override // M1.InterfaceC0139e
    public final void w(java.lang.Object r3, kotlin.jvm.functions.Function1 r4) {
            r2 = this;
            r1.m r3 = r1.C0871m.f7018a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = U1.d.f2981g
            U1.d r0 = r2.f2980f
            java.lang.Object r1 = r2.f2979e
            r4.set(r0, r1)
            U1.b r4 = new U1.b
            r1 = 0
            r4.<init>(r0, r2, r1)
            M1.f r0 = r2.f2978d
            r0.w(r3, r4)
            return
    }

    @Override // M1.InterfaceC0139e
    public final R1.u x(java.lang.Object r3, kotlin.jvm.functions.Function1 r4) {
            r2 = this;
            r1.m r3 = (r1.C0871m) r3
            U1.b r4 = new U1.b
            U1.d r0 = r2.f2980f
            r1 = 1
            r4.<init>(r0, r2, r1)
            M1.f r1 = r2.f2978d
            R1.u r3 = r1.x(r3, r4)
            if (r3 == 0) goto L19
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = U1.d.f2981g
            java.lang.Object r1 = r2.f2979e
            r4.set(r0, r1)
        L19:
            return r3
    }

    @Override // M1.InterfaceC0139e
    public final void z(java.lang.Object r2) {
            r1 = this;
            M1.f r0 = r1.f2978d
            r0.z(r2)
            return
    }
}
