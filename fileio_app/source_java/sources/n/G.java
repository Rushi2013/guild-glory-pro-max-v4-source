package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends S.p implements q0.p0, q0.InterfaceC0764p {

    /* renamed from: s  reason: collision with root package name */
    public static final n.Z f4948s = null;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4949q;

    /* renamed from: r  reason: collision with root package name */
    public q0.Z f4950r;

    static {
            n.Z r0 = new n.Z
            r1 = 5
            r0.<init>(r1)
            n.G.f4948s = r0
            return
    }

    @Override // q0.InterfaceC0764p
    public final void P(q0.Z r2) {
            r1 = this;
            r1.f4950r = r2
            boolean r0 = r1.f4949q
            if (r0 != 0) goto L7
            return
        L7:
            S.p r2 = r2.I0()
            boolean r2 = r2.f2873p
            if (r2 == 0) goto L27
            q0.Z r2 = r1.f4950r
            if (r2 == 0) goto L31
            S.p r2 = r2.I0()
            boolean r2 = r2.f2873p
            if (r2 == 0) goto L31
            n.H r2 = r1.w0()
            if (r2 == 0) goto L31
            q0.Z r0 = r1.f4950r
            r2.w0(r0)
            goto L31
        L27:
            n.H r2 = r1.w0()
            if (r2 == 0) goto L31
            r0 = 0
            r2.w0(r0)
        L31:
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // q0.p0
    public final java.lang.Object t() {
            r1 = this;
            n.Z r0 = n.G.f4948s
            return r0
    }

    public final n.H w0() {
            r3 = this;
            boolean r0 = r3.f2873p
            r1 = 0
            if (r0 == 0) goto L12
            n.Z r0 = n.H.f4951r
            q0.p0 r0 = q0.AbstractC0754f.j(r3, r0)
            boolean r2 = r0 instanceof n.H
            if (r2 == 0) goto L12
            r1 = r0
            n.H r1 = (n.H) r1
        L12:
            return r1
    }
}
