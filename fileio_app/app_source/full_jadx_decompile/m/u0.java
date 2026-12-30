package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u0 implements m.p0 {

    /* renamed from: d  reason: collision with root package name */
    public final int f4926d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4927e;

    /* renamed from: f  reason: collision with root package name */
    public final c1.t f4928f;

    public u0(int r3, int r4, m.InterfaceC0472w r5) {
            r2 = this;
            r2.<init>()
            r2.f4926d = r3
            r2.f4927e = r4
            c1.t r0 = new c1.t
            m.B r1 = new m.B
            r1.<init>(r3, r4, r5)
            r0.<init>(r1)
            r2.f4928f = r0
            return
    }

    @Override // m.o0
    public final m.AbstractC0465o d(long r7, m.AbstractC0465o r9, m.AbstractC0465o r10, m.AbstractC0465o r11) {
            r6 = this;
            c1.t r0 = r6.f4928f
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            m.o r7 = r0.d(r1, r3, r4, r5)
            return r7
    }

    @Override // m.o0
    public final m.AbstractC0465o f(long r7, m.AbstractC0465o r9, m.AbstractC0465o r10, m.AbstractC0465o r11) {
            r6 = this;
            c1.t r0 = r6.f4928f
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            m.o r7 = r0.f(r1, r3, r4, r5)
            return r7
    }

    @Override // m.p0
    public final int j() {
            r1 = this;
            int r0 = r1.f4926d
            return r0
    }

    @Override // m.p0
    public final int l() {
            r1 = this;
            int r0 = r1.f4927e
            return r0
    }
}
