package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S implements m.InterfaceC0459i {

    /* renamed from: a  reason: collision with root package name */
    public final m.InterfaceC0474y f4703a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4704b;

    public S(m.InterfaceC0474y r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f4703a = r1
            r0.f4704b = r2
            return
    }

    @Override // m.InterfaceC0459i
    public final m.o0 a(y.s r4) {
            r3 = this;
            m.y r0 = r3.f4703a
            m.o0 r4 = r0.a(r4)
            m.T r0 = new m.T
            long r1 = r3.f4704b
            r0.<init>(r4, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof m.S
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            m.S r7 = (m.S) r7
            long r2 = r7.f4704b
            long r4 = r6.f4704b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L1b
            m.y r7 = r7.f4703a
            m.y r0 = r6.f4703a
            boolean r7 = D1.i.a(r7, r0)
            if (r7 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            m.y r0 = r3.f4703a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.f4704b
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
