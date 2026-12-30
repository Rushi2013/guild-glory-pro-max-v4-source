package Q1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x implements v1.d, x1.d {

    /* renamed from: d  reason: collision with root package name */
    public final v1.d f2768d;

    /* renamed from: e  reason: collision with root package name */
    public final v1.i f2769e;

    public x(v1.d r1, v1.i r2) {
            r0 = this;
            r0.<init>()
            r0.f2768d = r1
            r0.f2769e = r2
            return
    }

    @Override // x1.d
    public final x1.d h() {
            r2 = this;
            v1.d r0 = r2.f2768d
            boolean r1 = r0 instanceof x1.d
            if (r1 == 0) goto L9
            x1.d r0 = (x1.d) r0
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.i r0 = r1.f2769e
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r2) {
            r1 = this;
            v1.d r0 = r1.f2768d
            r0.r(r2)
            return
    }
}
