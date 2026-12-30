package m;
/* renamed from: m.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0450B implements m.InterfaceC0475z {

    /* renamed from: a  reason: collision with root package name */
    public final int f4642a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4643b;

    /* renamed from: c  reason: collision with root package name */
    public final m.InterfaceC0472w f4644c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4645d;

    /* renamed from: e  reason: collision with root package name */
    public final long f4646e;

    public C0450B(int r5, int r6, m.InterfaceC0472w r7) {
            r4 = this;
            r4.<init>()
            r4.f4642a = r5
            r4.f4643b = r6
            r4.f4644c = r7
            long r0 = (long) r5
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            r4.f4645d = r0
            long r5 = (long) r6
            long r5 = r5 * r2
            r4.f4646e = r5
            return
    }

    @Override // m.InterfaceC0475z
    public final float b(long r9, float r11, float r12, float r13) {
            r8 = this;
            long r0 = r8.f4646e
            long r2 = r9 - r0
            r4 = 0
            long r6 = r8.f4645d
            long r9 = a.AbstractC0220a.v(r2, r4, r6)
            int r13 = r8.f4642a
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r13 != 0) goto L14
            r9 = r0
            goto L19
        L14:
            float r9 = (float) r9
            long r1 = r8.f4645d
            float r10 = (float) r1
            float r9 = r9 / r10
        L19:
            r10 = 0
            int r13 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r13 >= 0) goto L1f
            r9 = r10
        L1f:
            int r10 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r10 <= 0) goto L24
            goto L25
        L24:
            r0 = r9
        L25:
            m.w r9 = r8.f4644c
            float r9 = r9.a(r0)
            y.s r10 = m.n0.f4862a
            r10 = 1
            float r10 = (float) r10
            float r10 = r10 - r9
            float r10 = r10 * r11
            float r12 = r12 * r9
            float r12 = r12 + r10
            return r12
    }

    @Override // m.InterfaceC0475z
    public final float c(long r14, float r16, float r17, float r18) {
            r13 = this;
            r6 = r13
            long r0 = r6.f4646e
            long r7 = r14 - r0
            r9 = 0
            long r11 = r6.f4645d
            long r7 = a.AbstractC0220a.v(r7, r9, r11)
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r0 = 0
            return r0
        L15:
            if (r0 != 0) goto L18
            return r18
        L18:
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r7 - r0
            r0 = r13
            r3 = r16
            r4 = r17
            r5 = r18
            float r9 = r0.b(r1, r3, r4, r5)
            r1 = r7
            float r0 = r0.b(r1, r3, r4, r5)
            float r0 = r0 - r9
            r1 = 1148846080(0x447a0000, float:1000.0)
            float r0 = r0 * r1
            return r0
    }

    @Override // m.InterfaceC0475z
    public final long d(float r3, float r4, float r5) {
            r2 = this;
            int r3 = r2.f4643b
            int r4 = r2.f4642a
            int r3 = r3 + r4
            long r3 = (long) r3
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            return r3
    }
}
