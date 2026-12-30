package b0;
/* renamed from: b0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0273b implements b0.InterfaceC0275d {

    /* renamed from: d  reason: collision with root package name */
    public final b0.C0272a f3753d;

    /* renamed from: e  reason: collision with root package name */
    public final F0.n f3754e;

    /* renamed from: f  reason: collision with root package name */
    public Z.C0206g f3755f;

    /* renamed from: g  reason: collision with root package name */
    public Z.C0206g f3756g;

    public C0273b() {
            r4 = this;
            r4.<init>()
            b0.a r0 = new b0.a
            L0.c r1 = b0.AbstractC0274c.f3757a
            L0.k r2 = L0.k.f1917d
            b0.e r3 = new b0.e
            r3.<init>()
            r0.<init>()
            r0.f3749a = r1
            r0.f3750b = r2
            r0.f3751c = r3
            r1 = 0
            r0.f3752d = r1
            r4.f3753d = r0
            F0.n r0 = new F0.n
            r0.<init>()
            r0.f1270c = r4
            A.Z r1 = new A.Z
            r2 = 19
            r1.<init>(r2, r0)
            r0.f1269b = r1
            r4.f3754e = r0
            return
    }

    public static Z.C0206g a(b0.C0273b r0, long r1, b0.AbstractC0274c r3, float r4, Z.C0211l r5, int r6) {
            Z.g r0 = r0.d(r3)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto Lb
            goto L14
        Lb:
            float r3 = Z.C0218t.d(r1)
            float r3 = r3 * r4
            long r1 = Z.C0218t.b(r3, r1)
        L14:
            android.graphics.Paint r3 = r0.f3265a
            int r3 = r3.getColor()
            long r3 = Z.J.c(r3)
            boolean r3 = Z.C0218t.c(r3, r1)
            if (r3 != 0) goto L27
            r0.e(r1)
        L27:
            android.graphics.Shader r1 = r0.f3267c
            if (r1 == 0) goto L2f
            r1 = 0
            r0.h(r1)
        L2f:
            Z.l r1 = r0.f3268d
            boolean r1 = D1.i.a(r1, r5)
            if (r1 != 0) goto L3a
            r0.f(r5)
        L3a:
            int r1 = r0.f3266b
            boolean r1 = Z.J.m(r1, r6)
            if (r1 != 0) goto L45
            r0.d(r6)
        L45:
            android.graphics.Paint r1 = r0.f3265a
            boolean r1 = r1.isFilterBitmap()
            r2 = 1
            if (r1 != r2) goto L4f
            goto L52
        L4f:
            r0.g(r2)
        L52:
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void F(long r10, float r12, long r13, float r15, b0.AbstractC0274c r16, Z.C0211l r17, int r18) {
            r9 = this;
            r7 = r9
            b0.a r0 = r7.f3753d
            Z.p r8 = r0.f3751c
            r0 = r9
            r1 = r10
            r3 = r16
            r4 = r15
            r5 = r17
            r6 = r18
            Z.g r0 = a(r0, r1, r3, r4, r5, r6)
            r1 = r12
            r2 = r13
            r8.f(r12, r13, r0)
            return
    }

    @Override // b0.InterfaceC0275d
    public final F0.n S() {
            r1 = this;
            F0.n r0 = r1.f3754e
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void T(long r14, float r16, float r17, long r18, long r20, float r22, b0.AbstractC0274c r23, Z.C0211l r24, int r25) {
            r13 = this;
            r7 = r13
            b0.a r0 = r7.f3753d
            Z.p r8 = r0.f3751c
            float r9 = Y.c.d(r18)
            float r10 = Y.c.e(r18)
            float r0 = Y.c.d(r18)
            float r1 = Y.i.d(r20)
            float r11 = r1 + r0
            float r0 = Y.c.e(r18)
            float r1 = Y.i.b(r20)
            float r12 = r1 + r0
            r0 = r13
            r1 = r14
            r3 = r23
            r4 = r22
            r5 = r24
            r6 = r25
            Z.g r0 = a(r0, r1, r3, r4, r5, r6)
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r11
            r22 = r12
            r23 = r16
            r24 = r17
            r25 = r0
            r18.s(r19, r20, r21, r22, r23, r24, r25)
            return
    }

    @Override // b0.InterfaceC0275d
    public final void X(long r14, long r16, long r18, float r20, b0.AbstractC0274c r21, Z.C0211l r22, int r23) {
            r13 = this;
            r7 = r13
            b0.a r0 = r7.f3753d
            Z.p r8 = r0.f3751c
            float r9 = Y.c.d(r16)
            float r10 = Y.c.e(r16)
            float r0 = Y.c.d(r16)
            float r1 = Y.i.d(r18)
            float r11 = r1 + r0
            float r0 = Y.c.e(r16)
            float r1 = Y.i.b(r18)
            float r12 = r1 + r0
            r0 = r13
            r1 = r14
            r3 = r21
            r4 = r20
            r5 = r22
            r6 = r23
            Z.g r0 = a(r0, r1, r3, r4, r5, r6)
            r14 = r8
            r15 = r9
            r16 = r10
            r17 = r11
            r18 = r12
            r19 = r0
            r14.m(r15, r16, r17, r18, r19)
            return
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            b0.a r0 = r1.f3753d
            L0.b r0 = r0.f3749a
            float r0 = r0.b()
            return r0
    }

    public final Z.C0206g c(Z.J r5, b0.AbstractC0274c r6, float r7, Z.C0211l r8, int r9, int r10) {
            r4 = this;
            Z.g r6 = r4.d(r6)
            if (r5 == 0) goto Le
            long r0 = r4.g()
            r5.k(r7, r0, r6)
            goto L3d
        Le:
            android.graphics.Shader r5 = r6.f3267c
            if (r5 == 0) goto L16
            r5 = 0
            r6.h(r5)
        L16:
            android.graphics.Paint r5 = r6.f3265a
            int r5 = r5.getColor()
            long r0 = Z.J.c(r5)
            long r2 = Z.C0218t.f3283b
            boolean r5 = Z.C0218t.c(r0, r2)
            if (r5 != 0) goto L2b
            r6.e(r2)
        L2b:
            android.graphics.Paint r5 = r6.f3265a
            int r5 = r5.getAlpha()
            float r5 = (float) r5
            r0 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L3a
            goto L3d
        L3a:
            r6.c(r7)
        L3d:
            Z.l r5 = r6.f3268d
            boolean r5 = D1.i.a(r5, r8)
            if (r5 != 0) goto L48
            r6.f(r8)
        L48:
            int r5 = r6.f3266b
            boolean r5 = Z.J.m(r5, r9)
            if (r5 != 0) goto L53
            r6.d(r9)
        L53:
            android.graphics.Paint r5 = r6.f3265a
            boolean r5 = r5.isFilterBitmap()
            if (r5 != r10) goto L5c
            goto L5f
        L5c:
            r6.g(r10)
        L5f:
            return r6
    }

    public final Z.C0206g d(b0.AbstractC0274c r5) {
            r4 = this;
            b0.f r0 = b0.C0277f.f3758b
            boolean r0 = D1.i.a(r5, r0)
            if (r0 == 0) goto L17
            Z.g r5 = r4.f3755f
            if (r5 != 0) goto L76
            Z.g r5 = Z.J.g()
            r0 = 0
            r5.l(r0)
            r4.f3755f = r5
            goto L76
        L17:
            boolean r0 = r5 instanceof b0.g
            if (r0 == 0) goto L77
            Z.g r0 = r4.f3756g
            if (r0 != 0) goto L29
            Z.g r0 = Z.J.g()
            r1 = 1
            r0.l(r1)
            r4.f3756g = r0
        L29:
            android.graphics.Paint r1 = r0.f3265a
            float r2 = r1.getStrokeWidth()
            b0.g r5 = (b0.g) r5
            float r3 = r5.f3759b
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L38
            goto L3b
        L38:
            r0.k(r3)
        L3b:
            int r2 = r0.a()
            int r3 = r5.f3761d
            boolean r2 = Z.J.p(r2, r3)
            if (r2 != 0) goto L4a
            r0.i(r3)
        L4a:
            float r1 = r1.getStrokeMiter()
            float r2 = r5.f3760c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L55
            goto L5a
        L55:
            android.graphics.Paint r1 = r0.f3265a
            r1.setStrokeMiter(r2)
        L5a:
            int r1 = r0.b()
            int r5 = r5.f3762e
            boolean r1 = Z.J.q(r1, r5)
            if (r1 != 0) goto L69
            r0.j(r5)
        L69:
            r5 = 0
            boolean r1 = D1.i.a(r5, r5)
            if (r1 != 0) goto L75
            android.graphics.Paint r1 = r0.f3265a
            r1.setPathEffect(r5)
        L75:
            r5 = r0
        L76:
            return r5
        L77:
            M1.o r5 = new M1.o
            r5.<init>()
            throw r5
    }

    @Override // b0.InterfaceC0275d
    public final L0.k getLayoutDirection() {
            r1 = this;
            b0.a r0 = r1.f3753d
            L0.k r0 = r0.f3750b
            return r0
    }

    @Override // b0.InterfaceC0275d
    public final void j(Z.I r9, Z.J r10, float r11, b0.AbstractC0274c r12, Z.C0211l r13, int r14) {
            r8 = this;
            b0.a r0 = r8.f3753d
            Z.p r0 = r0.f3751c
            r7 = 1
            r1 = r8
            r2 = r10
            r3 = r12
            r4 = r11
            r5 = r13
            r6 = r14
            Z.g r10 = r1.c(r2, r3, r4, r5, r6, r7)
            r0.d(r9, r10)
            return
    }

    @Override // b0.InterfaceC0275d
    public final void j0(A.Z r20, long r21, long r23, long r25, long r27, float r29, b0.AbstractC0274c r30, Z.C0211l r31, int r32, int r33) {
            r19 = this;
            r7 = r19
            b0.a r0 = r7.f3753d
            Z.p r8 = r0.f3751c
            r1 = 0
            r0 = r19
            r2 = r30
            r3 = r29
            r4 = r31
            r5 = r32
            r6 = r33
            Z.g r18 = r0.c(r1, r2, r3, r4, r5, r6)
            r9 = r20
            r10 = r21
            r12 = r23
            r14 = r25
            r16 = r27
            r8.t(r9, r10, r12, r14, r16, r18)
            return
    }

    @Override // b0.InterfaceC0275d
    public final void p(long r15, long r17, long r19, float r21, int r22, float r23, Z.C0211l r24, int r25) {
            r14 = this;
            r0 = r14
            r1 = r21
            r2 = r22
            r3 = r24
            r4 = r25
            b0.a r5 = r0.f3753d
            Z.p r6 = r5.f3751c
            Z.g r5 = r0.f3756g
            r7 = 1
            if (r5 != 0) goto L1b
            Z.g r5 = Z.J.g()
            r5.l(r7)
            r0.f3756g = r5
        L1b:
            r11 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r23 > r5 ? 1 : (r23 == r5 ? 0 : -1))
            if (r5 != 0) goto L24
            r8 = r15
            goto L2f
        L24:
            float r5 = Z.C0218t.d(r15)
            float r5 = r5 * r23
            r8 = r15
            long r8 = Z.C0218t.b(r5, r8)
        L2f:
            android.graphics.Paint r5 = r11.f3265a
            int r5 = r5.getColor()
            long r12 = Z.J.c(r5)
            boolean r5 = Z.C0218t.c(r12, r8)
            if (r5 != 0) goto L42
            r11.e(r8)
        L42:
            android.graphics.Shader r5 = r11.f3267c
            r8 = 0
            if (r5 == 0) goto L4a
            r11.h(r8)
        L4a:
            Z.l r5 = r11.f3268d
            boolean r5 = D1.i.a(r5, r3)
            if (r5 != 0) goto L55
            r11.f(r3)
        L55:
            int r3 = r11.f3266b
            boolean r3 = Z.J.m(r3, r4)
            if (r3 != 0) goto L60
            r11.d(r4)
        L60:
            android.graphics.Paint r3 = r11.f3265a
            float r4 = r3.getStrokeWidth()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L6b
            goto L6e
        L6b:
            r11.k(r1)
        L6e:
            float r1 = r3.getStrokeMiter()
            r4 = 1082130432(0x40800000, float:4.0)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L79
            goto L7e
        L79:
            android.graphics.Paint r1 = r11.f3265a
            r1.setStrokeMiter(r4)
        L7e:
            int r1 = r11.a()
            boolean r1 = Z.J.p(r1, r2)
            if (r1 != 0) goto L8b
            r11.i(r2)
        L8b:
            int r1 = r11.b()
            r2 = 0
            boolean r1 = Z.J.q(r1, r2)
            if (r1 != 0) goto L99
            r11.j(r2)
        L99:
            boolean r1 = D1.i.a(r8, r8)
            if (r1 != 0) goto La4
            android.graphics.Paint r1 = r11.f3265a
            r1.setPathEffect(r8)
        La4:
            boolean r1 = r3.isFilterBitmap()
            if (r1 != r7) goto Lab
            goto Lae
        Lab:
            r11.g(r7)
        Lae:
            r7 = r17
            r9 = r19
            r6.i(r7, r9, r11)
            return
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            b0.a r0 = r1.f3753d
            L0.b r0 = r0.f3749a
            float r0 = r0.q()
            return r0
    }
}
