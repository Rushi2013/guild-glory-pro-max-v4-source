package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m0 implements m.InterfaceC0471v {

    /* renamed from: a  reason: collision with root package name */
    public final int f4855a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4856b;

    /* renamed from: c  reason: collision with root package name */
    public final m.InterfaceC0472w f4857c;

    public m0(int r1, int r2, m.InterfaceC0472w r3) {
            r0 = this;
            r0.<init>()
            r0.f4855a = r1
            r0.f4856b = r2
            r0.f4857c = r3
            return
    }

    @Override // m.InterfaceC0459i
    public final m.o0 a(y.s r4) {
            r3 = this;
            m.u0 r4 = new m.u0
            int r0 = r3.f4855a
            int r1 = r3.f4856b
            m.w r2 = r3.f4857c
            r4.<init>(r0, r1, r2)
            return r4
    }

    @Override // m.InterfaceC0471v, m.InterfaceC0459i
    public final m.p0 a(y.s r4) {
            r3 = this;
            m.u0 r4 = new m.u0
            int r0 = r3.f4855a
            int r1 = r3.f4856b
            m.w r2 = r3.f4857c
            r4.<init>(r0, r1, r2)
            return r4
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof m.m0
            r1 = 0
            if (r0 == 0) goto L1e
            m.m0 r4 = (m.m0) r4
            int r0 = r4.f4855a
            int r2 = r3.f4855a
            if (r0 != r2) goto L1e
            int r0 = r4.f4856b
            int r2 = r3.f4856b
            if (r0 != r2) goto L1e
            m.w r4 = r4.f4857c
            m.w r0 = r3.f4857c
            boolean r4 = D1.i.a(r4, r0)
            if (r4 == 0) goto L1e
            r1 = 1
        L1e:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f4855a
            int r0 = r0 * 31
            m.w r1 = r2.f4857c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f4856b
            int r1 = r1 + r0
            return r1
    }
}
