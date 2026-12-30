package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g0 extends v1.a implements M1.U {

    /* renamed from: e  reason: collision with root package name */
    public static final M1.g0 f2009e = null;

    static {
            M1.g0 r0 = new M1.g0
            M1.t r1 = M1.C0153t.f2034e
            r0.<init>(r1)
            M1.g0.f2009e = r0
            return
    }

    @Override // M1.U
    public final void a(java.util.concurrent.CancellationException r1) {
            r0 = this;
            return
    }

    @Override // M1.U
    public final boolean b() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // M1.U
    public final M1.E c(boolean r1, boolean r2, kotlin.jvm.functions.Function1 r3) {
            r0 = this;
            M1.h0 r1 = M1.h0.f2011d
            return r1
    }

    @Override // M1.U
    public final java.util.concurrent.CancellationException e() {
            r2 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This job is always active"
            r0.<init>(r1)
            throw r0
    }

    @Override // M1.U
    public final boolean f() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // M1.U
    public final M1.U getParent() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // M1.U
    public final M1.E p(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            M1.h0 r1 = M1.h0.f2011d
            return r1
    }

    @Override // M1.U
    public final M1.InterfaceC0143i s(M1.d0 r1) {
            r0 = this;
            M1.h0 r1 = M1.h0.f2011d
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "NonCancellable"
            return r0
    }

    @Override // M1.U
    public final java.lang.Object u(x1.c r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "This job is always active"
            r2.<init>(r0)
            throw r2
    }
}
