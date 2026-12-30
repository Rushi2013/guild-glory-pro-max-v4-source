package z;
/* renamed from: z.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0987b {

    /* renamed from: h  reason: collision with root package name */
    public static z.C0987b f7997h;

    /* renamed from: a  reason: collision with root package name */
    public final L0.k f7998a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f7999b;

    /* renamed from: c  reason: collision with root package name */
    public final L0.c f8000c;

    /* renamed from: d  reason: collision with root package name */
    public final E0.e f8001d;

    /* renamed from: e  reason: collision with root package name */
    public final z0.C1003G f8002e;

    /* renamed from: f  reason: collision with root package name */
    public float f8003f;

    /* renamed from: g  reason: collision with root package name */
    public float f8004g;

    public C0987b(L0.k r1, z0.C1003G r2, L0.c r3, E0.e r4) {
            r0 = this;
            r0.<init>()
            r0.f7998a = r1
            r0.f7999b = r2
            r0.f8000c = r3
            r0.f8001d = r4
            z0.G r1 = Y.h.E(r2, r1)
            r0.f8002e = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f8003f = r1
            r0.f8004g = r1
            return
    }

    public final long a(long r20, int r22) {
            r19 = this;
            r0 = r19
            r1 = r22
            float r2 = r0.f8004g
            float r3 = r0.f8003f
            boolean r4 = java.lang.Float.isNaN(r2)
            r5 = 0
            if (r4 != 0) goto L15
            boolean r4 = java.lang.Float.isNaN(r3)
            if (r4 == 0) goto L50
        L15:
            java.lang.String r6 = z.AbstractC0988c.f8005a
            r2 = 15
            long r8 = F1.a.b(r5, r5, r2)
            L0.c r3 = r0.f8000c
            r12 = 0
            r13 = 1
            z0.G r7 = r0.f8002e
            E0.e r11 = r0.f8001d
            r14 = 96
            r10 = r3
            z0.a r4 = Y.d.A(r6, r7, r8, r10, r11, r12, r13, r14)
            float r4 = r4.b()
            java.lang.String r10 = z.AbstractC0988c.f8006b
            long r12 = F1.a.b(r5, r5, r2)
            r16 = 0
            r17 = 2
            z0.G r11 = r0.f8002e
            E0.e r15 = r0.f8001d
            r18 = 96
            r14 = r3
            z0.a r2 = Y.d.A(r10, r11, r12, r14, r15, r16, r17, r18)
            float r2 = r2.b()
            float r3 = r2 - r4
            r0.f8004g = r4
            r0.f8003f = r3
            r2 = r4
        L50:
            r4 = 1
            if (r1 == r4) goto L67
            int r1 = r1 - r4
            float r1 = (float) r1
            float r3 = r3 * r1
            float r3 = r3 + r2
            int r1 = java.lang.Math.round(r3)
            if (r1 >= 0) goto L5e
            goto L5f
        L5e:
            r5 = r1
        L5f:
            int r1 = L0.a.g(r20)
            if (r5 <= r1) goto L6b
            r5 = r1
            goto L6b
        L67:
            int r5 = L0.a.i(r20)
        L6b:
            int r1 = L0.a.g(r20)
            int r2 = L0.a.j(r20)
            int r3 = L0.a.h(r20)
            long r1 = F1.a.a(r2, r3, r5, r1)
            return r1
    }
}
