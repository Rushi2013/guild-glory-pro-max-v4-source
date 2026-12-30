package G;
/* renamed from: G.o0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0112o0 implements G.InterfaceC0088c0, M1.InterfaceC0156w {

    /* renamed from: d  reason: collision with root package name */
    public final v1.i f1494d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f1495e;

    public C0112o0(G.InterfaceC0088c0 r1, v1.i r2) {
            r0 = this;
            r0.<init>()
            r0.f1494d = r2
            r0.f1495e = r1
            return
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            G.c0 r0 = r1.f1495e
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // M1.InterfaceC0156w
    public final v1.i n() {
            r1 = this;
            v1.i r0 = r1.f1494d
            return r0
    }

    @Override // G.InterfaceC0088c0
    public final void setValue(java.lang.Object r2) {
            r1 = this;
            G.c0 r0 = r1.f1495e
            r0.setValue(r2)
            return
    }
}
