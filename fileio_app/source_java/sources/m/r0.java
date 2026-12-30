package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r0 implements m.o0 {

    /* renamed from: d  reason: collision with root package name */
    public final m.p0 f4892d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4893e;

    /* renamed from: f  reason: collision with root package name */
    public final long f4894f;

    /* renamed from: g  reason: collision with root package name */
    public final long f4895g;

    public r0(m.p0 r3, int r4, long r5) {
            r2 = this;
            r2.<init>()
            r2.f4892d = r3
            r2.f4893e = r4
            int r4 = r3.l()
            int r3 = r3.j()
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            r2.f4894f = r3
            long r5 = r5 * r0
            r2.f4895g = r5
            return
    }

    @Override // m.o0
    public final boolean a() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // m.o0
    public final long b(m.AbstractC0465o r1, m.AbstractC0465o r2, m.AbstractC0465o r3) {
            r0 = this;
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            return r1
    }

    public final long c(long r9) {
            r8 = this;
            long r0 = r8.f4895g
            long r9 = r9 + r0
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 > 0) goto La
            return r0
        La:
            long r2 = r8.f4894f
            long r4 = r9 / r2
            r6 = 1
            int r7 = r8.f4893e
            if (r7 == r6) goto L22
            r6 = 2
            long r6 = (long) r6
            long r6 = r4 % r6
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L1c
            goto L22
        L1c:
            r0 = 1
            long r4 = r4 + r0
            long r4 = r4 * r2
            long r4 = r4 - r9
            return r4
        L22:
            long r4 = r4 * r2
            long r9 = r9 - r4
            return r9
    }

    @Override // m.o0
    public final m.AbstractC0465o d(long r10, m.AbstractC0465o r12, m.AbstractC0465o r13, m.AbstractC0465o r14) {
            r9 = this;
            long r1 = r9.c(r10)
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r14
            r8 = r13
            m.o r5 = r3.e(r4, r6, r7, r8)
            m.p0 r0 = r9.f4892d
            r3 = r12
            r4 = r13
            m.o r10 = r0.d(r1, r3, r4, r5)
            return r10
    }

    public final m.AbstractC0465o e(long r11, m.AbstractC0465o r13, m.AbstractC0465o r14, m.AbstractC0465o r15) {
            r10 = this;
            long r0 = r10.f4895g
            long r11 = r11 + r0
            long r2 = r10.f4894f
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 <= 0) goto L14
            m.p0 r4 = r10.f4892d
            long r5 = r2 - r0
            r7 = r13
            r8 = r15
            r9 = r14
            m.o r14 = r4.d(r5, r7, r8, r9)
        L14:
            return r14
    }

    @Override // m.o0
    public final m.AbstractC0465o f(long r10, m.AbstractC0465o r12, m.AbstractC0465o r13, m.AbstractC0465o r14) {
            r9 = this;
            long r1 = r9.c(r10)
            r3 = r9
            r4 = r10
            r6 = r12
            r7 = r14
            r8 = r13
            m.o r5 = r3.e(r4, r6, r7, r8)
            m.p0 r0 = r9.f4892d
            r3 = r12
            r4 = r13
            m.o r10 = r0.f(r1, r3, r4, r5)
            return r10
    }
}
