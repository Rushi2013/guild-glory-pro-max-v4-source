package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C implements m.InterfaceC0459i {

    /* renamed from: a  reason: collision with root package name */
    public final m.InterfaceC0471v f4647a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4648b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4649c;

    public C(m.InterfaceC0471v r1, int r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f4647a = r1
            r0.f4648b = r2
            r0.f4649c = r3
            return
    }

    @Override // m.InterfaceC0459i
    public final m.o0 a(y.s r5) {
            r4 = this;
            m.r0 r0 = new m.r0
            m.v r1 = r4.f4647a
            m.p0 r5 = r1.a(r5)
            long r1 = r4.f4649c
            int r3 = r4.f4648b
            r0.<init>(r5, r3, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof m.C
            r1 = 0
            if (r0 == 0) goto L20
            m.C r7 = (m.C) r7
            m.v r0 = r7.f4647a
            m.v r2 = r6.f4647a
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L20
            int r0 = r7.f4648b
            int r2 = r6.f4648b
            if (r0 != r2) goto L20
            long r2 = r6.f4649c
            long r4 = r7.f4649c
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 != 0) goto L20
            r1 = 1
        L20:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            m.v r0 = r4.f4647a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r4.f4648b
            int r1 = m.AbstractC0457g.c(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f4649c
            int r0 = java.lang.Long.hashCode(r2)
            int r0 = r0 + r1
            return r0
    }
}
