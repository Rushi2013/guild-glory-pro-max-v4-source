package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k0 implements p.InterfaceC0658m0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p.InterfaceC0658m0 f7588a;

    /* renamed from: b  reason: collision with root package name */
    public final G.F f7589b;

    /* renamed from: c  reason: collision with root package name */
    public final G.F f7590c;

    public k0(p.InterfaceC0658m0 r2, w.n0 r3) {
            r1 = this;
            r1.<init>()
            r1.f7588a = r2
            w.j0 r2 = new w.j0
            r0 = 1
            r2.<init>(r3, r0)
            G.F r2 = G.C0089d.B(r2)
            r1.f7589b = r2
            w.j0 r2 = new w.j0
            r0 = 0
            r2.<init>(r3, r0)
            G.F r2 = G.C0089d.B(r2)
            r1.f7590c = r2
            return
    }

    @Override // p.InterfaceC0658m0
    public final boolean a() {
            r1 = this;
            G.F r0 = r1.f7589b
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p.InterfaceC0658m0
    public final java.lang.Object b(n.V r2, kotlin.jvm.functions.Function2 r3, x1.c r4) {
            r1 = this;
            p.m0 r0 = r1.f7588a
            java.lang.Object r2 = r0.b(r2, r3, r4)
            return r2
    }

    @Override // p.InterfaceC0658m0
    public final float c(float r2) {
            r1 = this;
            p.m0 r0 = r1.f7588a
            float r2 = r0.c(r2)
            return r2
    }

    @Override // p.InterfaceC0658m0
    public final boolean d() {
            r1 = this;
            G.F r0 = r1.f7590c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p.InterfaceC0658m0
    public final boolean e() {
            r1 = this;
            p.m0 r0 = r1.f7588a
            boolean r0 = r0.e()
            return r0
    }
}
