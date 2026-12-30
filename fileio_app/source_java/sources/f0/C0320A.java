package f0;
/* renamed from: f0.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0320A {

    /* renamed from: a  reason: collision with root package name */
    public Z.C0211l f4005a;

    /* renamed from: b  reason: collision with root package name */
    public float f4006b;

    /* renamed from: c  reason: collision with root package name */
    public L0.k f4007c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f4008d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f4009e;

    /* renamed from: f  reason: collision with root package name */
    public final f0.C0344w f4010f;

    /* renamed from: g  reason: collision with root package name */
    public final G.C0096g0 f4011g;

    /* renamed from: h  reason: collision with root package name */
    public float f4012h;

    /* renamed from: i  reason: collision with root package name */
    public Z.C0211l f4013i;

    /* renamed from: j  reason: collision with root package name */
    public int f4014j;

    public C0320A(f0.C0323b r5) {
            r4 = this;
            r4.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.f4006b = r0
            L0.k r1 = L0.k.f1917d
            r4.f4007c = r1
            Y.i r1 = new Y.i
            r2 = 0
            r1.<init>(r2)
            G.W r2 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r1, r2)
            r4.f4008d = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            G.j0 r1 = G.C0089d.J(r1, r2)
            r4.f4009e = r1
            f0.w r1 = new f0.w
            r1.<init>(r5)
            A.K r5 = new A.K
            r2 = 14
            r5.<init>(r2, r4)
            r1.f4146f = r5
            r4.f4010f = r1
            r5 = 0
            G.g0 r5 = G.C0089d.I(r5)
            r4.f4011g = r5
            r4.f4012h = r0
            r5 = -1
            r4.f4014j = r5
            return
    }

    public final void a(q0.C0745F r5, long r6, float r8, Z.C0211l r9) {
            r4 = this;
            float r0 = r4.f4006b
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lb
        L7:
            r4.f4012h = r8
            r4.f4006b = r8
        Lb:
            Z.l r0 = r4.f4005a
            boolean r0 = D1.i.a(r0, r9)
            if (r0 != 0) goto L17
            r4.f4013i = r9
            r4.f4005a = r9
        L17:
            L0.k r9 = r5.getLayoutDirection()
            L0.k r0 = r4.f4007c
            if (r0 == r9) goto L21
            r4.f4007c = r9
        L21:
            b0.b r9 = r5.f6130d
            long r0 = r9.g()
            float r0 = Y.i.d(r0)
            float r1 = Y.i.d(r6)
            float r0 = r0 - r1
            long r1 = r9.g()
            float r1 = Y.i.b(r1)
            float r2 = Y.i.b(r6)
            float r1 = r1 - r2
            F0.n r2 = r9.f3754e
            java.lang.Object r2 = r2.f1269b
            A.Z r2 = (A.Z) r2
            r3 = 0
            r2.t(r3, r3, r0, r1)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 <= 0) goto L6e
            float r8 = Y.i.d(r6)     // Catch: java.lang.Throwable -> L61
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 <= 0) goto L6e
            float r6 = Y.i.b(r6)     // Catch: java.lang.Throwable -> L61
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L6e
            r4.c(r5)     // Catch: java.lang.Throwable -> L61
            goto L6e
        L61:
            r5 = move-exception
            F0.n r6 = r9.f3754e
            java.lang.Object r6 = r6.f1269b
            A.Z r6 = (A.Z) r6
            float r7 = -r0
            float r8 = -r1
            r6.t(r2, r2, r7, r8)
            throw r5
        L6e:
            F0.n r5 = r9.f3754e
            java.lang.Object r5 = r5.f1269b
            A.Z r5 = (A.Z) r5
            float r6 = -r0
            float r7 = -r1
            r5.t(r2, r2, r6, r7)
            return
    }

    public final long b() {
            r2 = this;
            G.j0 r0 = r2.f4008d
            java.lang.Object r0 = r0.getValue()
            Y.i r0 = (Y.i) r0
            long r0 = r0.f3111a
            return r0
    }

    public final void c(q0.C0745F r11) {
            r10 = this;
            Z.l r0 = r10.f4013i
            f0.w r1 = r10.f4010f
            if (r0 != 0) goto Le
            G.j0 r0 = r1.f4147g
            java.lang.Object r0 = r0.getValue()
            Z.l r0 = (Z.C0211l) r0
        Le:
            G.j0 r2 = r10.f4009e
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L5e
            L0.k r2 = r11.getLayoutDirection()
            L0.k r3 = L0.k.f1918e
            if (r2 != r3) goto L5e
            b0.b r2 = r11.f6130d
            long r3 = r2.v()
            F0.n r2 = r2.f3754e
            long r5 = r2.p()
            Z.p r7 = r2.h()
            r7.h()
            java.lang.Object r7 = r2.f1269b     // Catch: java.lang.Throwable -> L52
            A.Z r7 = (A.Z) r7     // Catch: java.lang.Throwable -> L52
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9 = 1065353216(0x3f800000, float:1.0)
            r7.z(r8, r9, r3)     // Catch: java.lang.Throwable -> L52
            float r3 = r10.f4012h     // Catch: java.lang.Throwable -> L52
            r1.e(r11, r3, r0)     // Catch: java.lang.Throwable -> L52
            Z.p r11 = r2.h()
            r11.b()
            r2.A(r5)
            goto L63
        L52:
            r11 = move-exception
            Z.p r0 = r2.h()
            r0.b()
            r2.A(r5)
            throw r11
        L5e:
            float r2 = r10.f4012h
            r1.e(r11, r2, r0)
        L63:
            G.g0 r11 = r10.f4011g
            int r11 = r11.g()
            r10.f4014j = r11
            return
    }
}
