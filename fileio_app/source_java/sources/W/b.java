package W;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends S.p implements q0.b0, W.a, q0.InterfaceC0763o {

    /* renamed from: q  reason: collision with root package name */
    public final W.c f3007q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3008r;

    /* renamed from: s  reason: collision with root package name */
    public W.i f3009s;

    /* renamed from: t  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f3010t;

    public b(W.c r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.<init>()
            r0.f3007q = r1
            r0.f3010t = r2
            r1.f3011d = r0
            A.K r1 = new A.K
            r2 = 12
            r1.<init>(r2, r0)
            return
    }

    @Override // q0.InterfaceC0763o
    public final void a0() {
            r0 = this;
            r0.w0()
            return
    }

    @Override // W.a
    public final L0.b b() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.b r0 = r0.f6115t
            return r0
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r5) {
            r4 = this;
            boolean r0 = r4.f3008r
            W.c r1 = r4.f3007q
            if (r0 != 0) goto L20
            r0 = 0
            r1.f3012e = r0
            A.g0 r2 = new A.g0
            r3 = 2
            r2.<init>(r4, r3, r1)
            q0.AbstractC0754f.q(r4, r2)
            A.Z r2 = r1.f3012e
            if (r2 == 0) goto L1a
            r0 = 1
            r4.f3008r = r0
            goto L20
        L1a:
            java.lang.String r5 = "DrawResult not defined, did you forget to call onDraw?"
            Y.h.J(r5)
            throw r0
        L20:
            A.Z r0 = r1.f3012e
            D1.i.b(r0)
            java.lang.Object r0 = r0.f81e
            D1.j r0 = (D1.j) r0
            r0.invoke(r5)
            return
    }

    @Override // W.a
    public final long g() {
            r2 = this;
            r0 = 128(0x80, float:1.8E-43)
            q0.Z r0 = q0.AbstractC0754f.r(r2, r0)
            long r0 = r0.f5241f
            long r0 = i0.c.I(r0)
            return r0
    }

    @Override // q0.b0
    public final void g0() {
            r0 = this;
            r0.w0()
            return
    }

    @Override // W.a
    public final L0.k getLayoutDirection() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.k r0 = r0.f6116u
            return r0
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            W.i r0 = r1.f3009s
            if (r0 == 0) goto L7
            r0.c()
        L7:
            return
    }

    public final void w0() {
            r2 = this;
            W.i r0 = r2.f3009s
            if (r0 == 0) goto L7
            r0.c()
        L7:
            r0 = 0
            r2.f3008r = r0
            W.c r0 = r2.f3007q
            r1 = 0
            r0.f3012e = r1
            q0.AbstractC0754f.m(r2)
            return
    }
}
