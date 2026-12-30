package p;
/* renamed from: p.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0665q implements p.InterfaceC0658m0 {

    /* renamed from: a  reason: collision with root package name */
    public final D1.j f5841a;

    /* renamed from: b  reason: collision with root package name */
    public final p.C0663p f5842b;

    /* renamed from: c  reason: collision with root package name */
    public final n.Y f5843c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f5844d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f5845e;

    /* renamed from: f  reason: collision with root package name */
    public final G.C0102j0 f5846f;

    public C0665q(kotlin.jvm.functions.Function1 r3) {
            r2 = this;
            r2.<init>()
            D1.j r3 = (D1.j) r3
            r2.f5841a = r3
            p.p r3 = new p.p
            r3.<init>(r2)
            r2.f5842b = r3
            n.Y r3 = new n.Y
            r3.<init>()
            r2.f5843c = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            G.W r0 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r3, r0)
            r2.f5844d = r1
            G.j0 r1 = G.C0089d.J(r3, r0)
            r2.f5845e = r1
            G.j0 r3 = G.C0089d.J(r3, r0)
            r2.f5846f = r3
            return
    }

    @Override // p.InterfaceC0658m0
    public final java.lang.Object b(n.V r3, kotlin.jvm.functions.Function2 r4, x1.c r5) {
            r2 = this;
            p.o r0 = new p.o
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            java.lang.Object r3 = M1.AbstractC0157x.d(r0, r5)
            w1.a r4 = w1.a.f7763d
            if (r3 != r4) goto Lf
            return r3
        Lf:
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }

    @Override // p.InterfaceC0658m0
    public final float c(float r2) {
            r1 = this;
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            D1.j r0 = r1.f5841a
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            return r2
    }

    @Override // p.InterfaceC0658m0
    public final boolean e() {
            r1 = this;
            G.j0 r0 = r1.f5844d
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }
}
