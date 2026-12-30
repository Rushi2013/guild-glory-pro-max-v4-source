package x1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c extends x1.a {

    /* renamed from: e  reason: collision with root package name */
    public final v1.i f7892e;

    /* renamed from: f  reason: collision with root package name */
    public transient v1.d f7893f;

    public c(v1.d r2) {
            r1 = this;
            if (r2 == 0) goto L7
            v1.i r0 = r2.l()
            goto L8
        L7:
            r0 = 0
        L8:
            r1.<init>(r2, r0)
            return
    }

    public c(v1.d r1, v1.i r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f7892e = r2
            return
    }

    @Override // x1.a
    public void e() {
            r4 = this;
            v1.d r0 = r4.f7893f
            if (r0 == 0) goto L32
            if (r0 == r4) goto L32
            v1.i r1 = r4.l()
            v1.e r2 = v1.e.f7353d
            v1.g r1 = r1.j(r2)
            D1.i.b(r1)
            v1.f r1 = (v1.f) r1
            R1.g r0 = (R1.g) r0
        L17:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.g.f2787k
            java.lang.Object r2 = r1.get(r0)
            R1.u r3 = R1.a.f2778d
            if (r2 == r3) goto L17
            java.lang.Object r0 = r1.get(r0)
            boolean r1 = r0 instanceof M1.C0140f
            if (r1 == 0) goto L2c
            M1.f r0 = (M1.C0140f) r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            if (r0 == 0) goto L32
            r0.m()
        L32:
            x1.b r0 = x1.b.f7891d
            r4.f7893f = r0
            return
    }

    @Override // v1.d
    public v1.i l() {
            r1 = this;
            v1.i r0 = r1.f7892e
            D1.i.b(r0)
            return r0
    }
}
