package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o0 implements p.InterfaceC0658m0 {

    /* renamed from: i  reason: collision with root package name */
    public static final y.s f5074i = null;

    /* renamed from: a  reason: collision with root package name */
    public final G.C0096g0 f5075a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0096g0 f5076b;

    /* renamed from: c  reason: collision with root package name */
    public final q.C0735i f5077c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0096g0 f5078d;

    /* renamed from: e  reason: collision with root package name */
    public float f5079e;

    /* renamed from: f  reason: collision with root package name */
    public final p.C0665q f5080f;

    /* renamed from: g  reason: collision with root package name */
    public final G.F f5081g;

    /* renamed from: h  reason: collision with root package name */
    public final G.F f5082h;

    static {
            n.m0 r0 = n.m0.f5066e
            n.Q r1 = n.Q.f4964h
            y.s r2 = P.o.f2465a
            y.s r2 = new y.s
            r3 = 5
            r2.<init>(r0, r3, r1)
            n.o0.f5074i = r2
            return
    }

    public o0(int r2) {
            r1 = this;
            r1.<init>()
            G.g0 r2 = G.C0089d.I(r2)
            r1.f5075a = r2
            r2 = 0
            G.g0 r2 = G.C0089d.I(r2)
            r1.f5076b = r2
            q.i r2 = new q.i
            r2.<init>()
            r1.f5077c = r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            G.g0 r2 = G.C0089d.I(r2)
            r1.f5078d = r2
            A.h0 r2 = new A.h0
            r0 = 19
            r2.<init>(r0, r1)
            p.q r0 = new p.q
            r0.<init>(r2)
            r1.f5080f = r0
            n.n0 r2 = new n.n0
            r0 = 1
            r2.<init>(r1, r0)
            G.F r2 = G.C0089d.B(r2)
            r1.f5081g = r2
            n.n0 r2 = new n.n0
            r0 = 0
            r2.<init>(r1, r0)
            G.F r2 = G.C0089d.B(r2)
            r1.f5082h = r2
            return
    }

    @Override // p.InterfaceC0658m0
    public final boolean a() {
            r1 = this;
            G.F r0 = r1.f5081g
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p.InterfaceC0658m0
    public final java.lang.Object b(n.V r2, kotlin.jvm.functions.Function2 r3, x1.c r4) {
            r1 = this;
            p.q r0 = r1.f5080f
            java.lang.Object r2 = r0.b(r2, r3, r4)
            w1.a r3 = w1.a.f7763d
            if (r2 != r3) goto Lb
            return r2
        Lb:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    @Override // p.InterfaceC0658m0
    public final float c(float r2) {
            r1 = this;
            p.q r0 = r1.f5080f
            float r2 = r0.c(r2)
            return r2
    }

    @Override // p.InterfaceC0658m0
    public final boolean d() {
            r1 = this;
            G.F r0 = r1.f5082h
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p.InterfaceC0658m0
    public final boolean e() {
            r1 = this;
            p.q r0 = r1.f5080f
            boolean r0 = r0.e()
            return r0
    }
}
