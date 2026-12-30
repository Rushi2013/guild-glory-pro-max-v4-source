package G;
/* renamed from: G.u0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0123u0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1590h;

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            G.u0 r0 = new G.u0
            r1 = 2
            r0.<init>(r1, r4)
            r0.f1590h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r2) {
            r1 = this;
            Y.d.o0(r2)
            java.lang.Object r2 = r1.f1590h
            G.t0 r2 = (G.EnumC0121t0) r2
            G.t0 r0 = G.EnumC0121t0.f1565d
            if (r2 != r0) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = 0
        Le:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            G.t0 r1 = (G.EnumC0121t0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.u0 r1 = (G.C0123u0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
