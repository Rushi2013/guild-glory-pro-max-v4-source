package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class r extends M1.AbstractC0135a implements x1.d {

    /* renamed from: g  reason: collision with root package name */
    public final v1.d f2813g;

    public r(v1.d r2, v1.i r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r3, r0)
            r1.f2813g = r2
            return
    }

    @Override // M1.d0
    public void B(java.lang.Object r2) {
            r1 = this;
            v1.d r0 = r1.f2813g
            v1.d r0 = Y.h.w(r0)
            java.lang.Object r2 = M1.AbstractC0157x.q(r2)
            R1.a.i(r2, r0)
            return
    }

    @Override // M1.d0
    public void D(java.lang.Object r2) {
            r1 = this;
            v1.d r0 = r1.f2813g
            java.lang.Object r2 = M1.AbstractC0157x.q(r2)
            r0.r(r2)
            return
    }

    @Override // M1.d0
    public final boolean U() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // x1.d
    public final x1.d h() {
            r2 = this;
            v1.d r0 = r2.f2813g
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }
}
