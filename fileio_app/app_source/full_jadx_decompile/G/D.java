package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D implements G.X {

    /* renamed from: d  reason: collision with root package name */
    public static final G.D f1307d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final android.view.Choreographer f1308e = null;

    static {
            G.D r0 = new G.D
            r0.<init>()
            G.D.f1307d = r0
            T1.d r0 = M1.D.f1955a
            N1.d r0 = R1.n.f2811a
            N1.d r0 = r0.f2057i
            G.B r1 = new G.B
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = M1.AbstractC0157x.s(r0, r1)
            android.view.Choreographer r0 = (android.view.Choreographer) r0
            G.D.f1308e = r0
            return
    }

    @Override // v1.i
    public final v1.i d(v1.h r1) {
            r0 = this;
            v1.i r1 = Y.d.f0(r0, r1)
            return r1
    }

    @Override // v1.i
    public final java.lang.Object g(java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            java.lang.Object r1 = r2.invoke(r1, r0)
            return r1
    }

    @Override // v1.i
    public final v1.g j(v1.h r1) {
            r0 = this;
            v1.g r1 = Y.d.R(r0, r1)
            return r1
    }

    @Override // v1.i
    public final v1.i o(v1.i r1) {
            r0 = this;
            v1.i r1 = Y.d.g0(r0, r1)
            return r1
    }

    @Override // G.X
    public final java.lang.Object v(kotlin.jvm.functions.Function1 r3, x1.c r4) {
            r2 = this;
            M1.f r0 = new M1.f
            v1.d r4 = Y.h.w(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.q()
            G.C r4 = new G.C
            r4.<init>(r0, r3)
            android.view.Choreographer r3 = G.D.f1308e
            r3.postFrameCallback(r4)
            A.h0 r3 = new A.h0
            r1 = 2
            r3.<init>(r1, r4)
            r0.t(r3)
            java.lang.Object r3 = r0.p()
            return r3
    }
}
