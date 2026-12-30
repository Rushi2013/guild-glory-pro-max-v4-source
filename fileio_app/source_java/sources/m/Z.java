package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Z implements G.S0 {

    /* renamed from: d  reason: collision with root package name */
    public final m.d0 f4755d;

    /* renamed from: e  reason: collision with root package name */
    public D1.j f4756e;

    /* renamed from: f  reason: collision with root package name */
    public D1.j f4757f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ m.a0 f4758g;

    public Z(m.a0 r1, m.d0 r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.<init>()
            r0.f4758g = r1
            r0.f4755d = r2
            D1.j r3 = (D1.j) r3
            r0.f4756e = r3
            D1.j r4 = (D1.j) r4
            r0.f4757f = r4
            return
    }

    public final void a(m.b0 r5) {
            r4 = this;
            D1.j r0 = r4.f4757f
            java.lang.Object r1 = r5.c()
            java.lang.Object r0 = r0.invoke(r1)
            m.a0 r1 = r4.f4758g
            m.h0 r1 = r1.f4766c
            boolean r1 = r1.g()
            m.d0 r2 = r4.f4755d
            if (r1 == 0) goto L2c
            D1.j r1 = r4.f4757f
            java.lang.Object r3 = r5.b()
            java.lang.Object r1 = r1.invoke(r3)
            D1.j r3 = r4.f4756e
            java.lang.Object r5 = r3.invoke(r5)
            m.y r5 = (m.InterfaceC0474y) r5
            r2.f(r1, r0, r5)
            goto L37
        L2c:
            D1.j r1 = r4.f4756e
            java.lang.Object r5 = r1.invoke(r5)
            m.y r5 = (m.InterfaceC0474y) r5
            r2.g(r0, r5)
        L37:
            return
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            m.a0 r0 = r1.f4758g
            m.h0 r0 = r0.f4766c
            m.b0 r0 = r0.f()
            r1.a(r0)
            m.d0 r0 = r1.f4755d
            G.j0 r0 = r0.f4796k
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
