package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T implements m.o0 {

    /* renamed from: d  reason: collision with root package name */
    public final m.o0 f4705d;

    /* renamed from: e  reason: collision with root package name */
    public final long f4706e;

    public T(m.o0 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f4705d = r1
            r0.f4706e = r2
            return
    }

    @Override // m.o0
    public final boolean a() {
            r1 = this;
            m.o0 r0 = r1.f4705d
            boolean r0 = r0.a()
            return r0
    }

    @Override // m.o0
    public final long b(m.AbstractC0465o r3, m.AbstractC0465o r4, m.AbstractC0465o r5) {
            r2 = this;
            m.o0 r0 = r2.f4705d
            long r3 = r0.b(r3, r4, r5)
            long r0 = r2.f4706e
            long r3 = r3 + r0
            return r3
    }

    @Override // m.o0
    public final m.AbstractC0465o d(long r10, m.AbstractC0465o r12, m.AbstractC0465o r13, m.AbstractC0465o r14) {
            r9 = this;
            long r0 = r9.f4706e
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            goto L12
        L7:
            m.o0 r3 = r9.f4705d
            long r4 = r10 - r0
            r6 = r12
            r7 = r13
            r8 = r14
            m.o r14 = r3.d(r4, r6, r7, r8)
        L12:
            return r14
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof m.T
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            m.T r7 = (m.T) r7
            long r2 = r7.f4706e
            long r4 = r6.f4706e
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L1b
            m.o0 r7 = r7.f4705d
            m.o0 r0 = r6.f4705d
            boolean r7 = D1.i.a(r7, r0)
            if (r7 == 0) goto L1b
            r1 = 1
        L1b:
            return r1
    }

    @Override // m.o0
    public final m.AbstractC0465o f(long r10, m.AbstractC0465o r12, m.AbstractC0465o r13, m.AbstractC0465o r14) {
            r9 = this;
            long r0 = r9.f4706e
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            goto L12
        L7:
            m.o0 r3 = r9.f4705d
            long r4 = r10 - r0
            r6 = r12
            r7 = r13
            r8 = r14
            m.o r12 = r3.f(r4, r6, r7, r8)
        L12:
            return r12
    }

    public final int hashCode() {
            r3 = this;
            m.o0 r0 = r3.f4705d
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.f4706e
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
