package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final int f2297a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2298b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2299c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2300d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2301e;

    public F(int r8, boolean r9) {
            r7 = this;
            r8 = r8 & 1
            if (r8 == 0) goto L5
            r9 = 0
        L5:
            r1 = r9
            r4 = 1
            r5 = 1
            r2 = 1
            r3 = 1
            r6 = 1
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public F(boolean r2, boolean r3, boolean r4, int r5, boolean r6, boolean r7) {
            r1 = this;
            G.z r0 = O0.o.f2351a
            if (r2 != 0) goto L8
            r2 = 262152(0x40008, float:3.67353E-40)
            goto La
        L8:
            r2 = 262144(0x40000, float:3.67342E-40)
        La:
            r0 = 2
            if (r5 != r0) goto Lf
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        Lf:
            if (r7 != 0) goto L13
            r2 = r2 | 512(0x200, float:7.17E-43)
        L13:
            r7 = 1
            if (r5 != r7) goto L17
            goto L18
        L17:
            r7 = 0
        L18:
            r1.<init>()
            r1.f2297a = r2
            r1.f2298b = r7
            r1.f2299c = r3
            r1.f2300d = r4
            r1.f2301e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof O0.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            O0.F r5 = (O0.F) r5
            int r1 = r5.f2297a
            int r3 = r4.f2297a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f2298b
            boolean r3 = r5.f2298b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f2299c
            boolean r3 = r5.f2299c
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.f2300d
            boolean r3 = r5.f2300d
            if (r1 == r3) goto L28
            return r2
        L28:
            boolean r1 = r4.f2301e
            boolean r5 = r5.f2301e
            if (r1 == r5) goto L2f
            return r2
        L2f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f2297a
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f2298b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r2 = r3.f2299c
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r2 = r3.f2300d
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r2 = r3.f2301e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r1 = 0
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
