package z0;
/* renamed from: z0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1018m {

    /* renamed from: a  reason: collision with root package name */
    public final A0.t f8153a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8154b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f8155c;

    /* renamed from: d  reason: collision with root package name */
    public final float f8156d;

    /* renamed from: e  reason: collision with root package name */
    public final float f8157e;

    /* renamed from: f  reason: collision with root package name */
    public final int f8158f;

    /* renamed from: g  reason: collision with root package name */
    public final java.util.ArrayList f8159g;

    /* renamed from: h  reason: collision with root package name */
    public final java.util.ArrayList f8160h;

    public C1018m(A0.t r21, long r22, int r24, boolean r25) {
            r20 = this;
            r0 = r20
            r1 = r21
            r20.<init>()
            r0.f8153a = r1
            r2 = r24
            r0.f8154b = r2
            int r2 = L0.a.j(r22)
            if (r2 != 0) goto L129
            int r2 = L0.a.i(r22)
            if (r2 != 0) goto L129
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r1 = r1.f277a
            int r3 = r1.size()
            r6 = 0
            r11 = 0
            r13 = 0
        L27:
            if (r6 >= r3) goto L9b
            java.lang.Object r7 = r1.get(r6)
            z0.p r7 = (z0.p) r7
            H0.d r15 = r7.f8170a
            int r8 = L0.a.h(r22)
            boolean r9 = L0.a.c(r22)
            if (r9 == 0) goto L4b
            int r9 = L0.a.g(r22)
            double r4 = (double) r13
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            int r9 = r9 - r4
            if (r9 >= 0) goto L4f
            r9 = 0
            goto L4f
        L4b:
            int r9 = L0.a.g(r22)
        L4f:
            r4 = 5
            long r18 = F1.a.b(r8, r9, r4)
            int r4 = r0.f8154b
            int r16 = r4 - r11
            z0.a r8 = new z0.a
            r14 = r8
            r17 = r25
            r14.<init>(r15, r16, r17, r18)
            float r4 = r8.b()
            float r4 = r4 + r13
            A0.H r5 = r8.f8117d
            int r9 = r5.f247g
            int r15 = r11 + r9
            z0.o r14 = new z0.o
            int r9 = r7.f8171b
            int r10 = r7.f8172c
            r7 = r14
            r12 = r15
            r16 = r1
            r1 = r14
            r14 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r2.add(r1)
            boolean r1 = r5.f244d
            if (r1 != 0) goto L97
            int r1 = r0.f8154b
            if (r15 != r1) goto L90
            A0.t r1 = r0.f8153a
            java.util.ArrayList r1 = r1.f277a
            int r1 = s1.m.G(r1)
            if (r6 == r1) goto L90
            goto L97
        L90:
            int r6 = r6 + 1
            r13 = r4
            r11 = r15
            r1 = r16
            goto L27
        L97:
            r1 = 1
            r13 = r4
            r11 = r15
            goto L9c
        L9b:
            r1 = 0
        L9c:
            r0.f8157e = r13
            r0.f8158f = r11
            r0.f8155c = r1
            r0.f8160h = r2
            int r1 = L0.a.h(r22)
            float r1 = (float) r1
            r0.f8156d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r4 = 0
        Lb9:
            r5 = 0
            if (r4 >= r3) goto Lf9
            java.lang.Object r6 = r2.get(r4)
            z0.o r6 = (z0.o) r6
            z0.a r7 = r6.f8163a
            java.lang.Object r7 = r7.f8119f
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r7.size()
            r8.<init>(r9)
            int r9 = r7.size()
            r10 = 0
        Ld4:
            if (r10 >= r9) goto Lf2
            java.lang.Object r11 = r7.get(r10)
            Y.e r11 = (Y.e) r11
            if (r11 == 0) goto Lea
            float r12 = r6.f8168f
            r13 = 0
            long r14 = Y.d.z(r13, r12)
            Y.e r11 = r11.h(r14)
            goto Lec
        Lea:
            r13 = 0
            r11 = r5
        Lec:
            r8.add(r11)
            int r10 = r10 + 1
            goto Ld4
        Lf2:
            r13 = 0
            s1.r.M(r8, r1)
            int r4 = r4 + 1
            goto Lb9
        Lf9:
            int r2 = r1.size()
            A0.t r3 = r0.f8153a
            java.util.List r3 = r3.f279c
            int r3 = r3.size()
            if (r2 >= r3) goto L126
            A0.t r2 = r0.f8153a
            java.util.List r2 = r2.f279c
            int r2 = r2.size()
            int r3 = r1.size()
            int r2 = r2 - r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r4 = 0
        L11a:
            if (r4 >= r2) goto L122
            r3.add(r5)
            int r4 = r4 + 1
            goto L11a
        L122:
            java.util.ArrayList r1 = s1.l.Y(r1, r3)
        L126:
            r0.f8159g = r1
            return
        L129:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            r1.<init>(r2)
            throw r1
    }

    public static void g(z0.C1018m r12, Z.InterfaceC0215p r13, long r14, Z.N r16, K0.h r17, b0.AbstractC0274c r18) {
            r13.h()
            r0 = r12
            java.util.ArrayList r0 = r0.f8160h
            int r1 = r0.size()
            r2 = 0
        Lb:
            if (r2 >= r1) goto L2f
            java.lang.Object r3 = r0.get(r2)
            z0.o r3 = (z0.o) r3
            z0.a r4 = r3.f8163a
            r11 = 3
            r5 = r13
            r6 = r14
            r8 = r16
            r9 = r17
            r10 = r18
            r4.f(r5, r6, r8, r9, r10, r11)
            z0.a r3 = r3.f8163a
            float r3 = r3.b()
            r4 = 0
            r5 = r13
            r13.q(r4, r3)
            int r2 = r2 + 1
            goto Lb
        L2f:
            r5 = r13
            r13.b()
            return
    }

    public static void h(z0.C1018m r16, Z.InterfaceC0215p r17, Z.J r18, float r19, Z.N r20, K0.h r21, b0.AbstractC0274c r22) {
            r2 = r18
            r17.h()
            r0 = r16
            java.util.ArrayList r1 = r0.f8160h
            int r3 = r1.size()
            r4 = 1
            r13 = 3
            if (r3 > r4) goto L27
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r13
            H0.k.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L23:
            r7 = r17
            goto Lb5
        L27:
            boolean r3 = r2 instanceof Z.Q
            if (r3 == 0) goto L3e
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r13
            H0.k.a(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L23
        L3e:
            boolean r0 = r2 instanceof Z.M
            if (r0 == 0) goto L23
            int r0 = r1.size()
            r3 = 0
            r4 = 0
            r5 = r3
            r6 = r4
            r7 = r6
        L4b:
            if (r5 >= r0) goto L67
            java.lang.Object r8 = r1.get(r5)
            z0.o r8 = (z0.o) r8
            z0.a r9 = r8.f8163a
            float r9 = r9.b()
            float r7 = r7 + r9
            z0.a r8 = r8.f8163a
            float r8 = r8.d()
            float r6 = java.lang.Math.max(r6, r8)
            int r5 = r5 + 1
            goto L4b
        L67:
            r0 = r2
            Z.M r0 = (Z.M) r0
            long r5 = Y.d.E(r6, r7)
            android.graphics.Shader r0 = r0.G(r5)
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r0.getLocalMatrix(r2)
            int r14 = r1.size()
        L7e:
            if (r3 >= r14) goto L23
            java.lang.Object r5 = r1.get(r3)
            r15 = r5
            z0.o r15 = (z0.o) r15
            z0.a r5 = r15.f8163a
            Z.o r7 = new Z.o
            r7.<init>(r0)
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r12 = r13
            r5.g(r6, r7, r8, r9, r10, r11, r12)
            z0.a r5 = r15.f8163a
            float r6 = r5.b()
            r7 = r17
            r7.q(r4, r6)
            float r5 = r5.b()
            float r5 = -r5
            r2.setTranslate(r4, r5)
            r0.setLocalMatrix(r2)
            int r3 = r3 + 1
            goto L7e
        Lb5:
            r17.b()
            return
    }

    public final void a(long r9, float[] r11) {
            r8 = this;
            int r0 = z0.C1002F.e(r9)
            r8.i(r0)
            int r0 = z0.C1002F.d(r9)
            r8.j(r0)
            D1.r r5 = new D1.r
            r5.<init>()
            r0 = 0
            r5.f941d = r0
            D1.q r6 = new D1.q
            r6.<init>()
            java.util.ArrayList r0 = r8.f8160h
            z0.l r7 = new z0.l
            r1 = r7
            r2 = r9
            r4 = r11
            r1.<init>(r2, r4, r5, r6)
            Y.h.s(r0, r9, r7)
            return
    }

    public final float b(int r4) {
            r3 = this;
            r3.k(r4)
            java.util.ArrayList r0 = r3.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r2 = r0.f8166d
            int r4 = r4 - r2
            A0.H r1 = r1.f8117d
            float r4 = r1.e(r4)
            float r0 = r0.f8168f
            float r4 = r4 + r0
            return r4
    }

    public final int c(float r4) {
            r3 = this;
            java.util.ArrayList r0 = r3.f8160h
            int r1 = Y.h.r(r0, r4)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            int r1 = r0.f8165c
            int r2 = r0.f8164b
            int r1 = r1 - r2
            int r2 = r0.f8166d
            if (r1 != 0) goto L16
            goto L28
        L16:
            float r1 = r0.f8168f
            float r4 = r4 - r1
            z0.a r0 = r0.f8163a
            int r4 = (int) r4
            A0.H r0 = r0.f8117d
            int r1 = r0.f248h
            int r4 = r4 - r1
            android.text.Layout r0 = r0.f246f
            int r4 = r0.getLineForVertical(r4)
            int r2 = r2 + r4
        L28:
            return r2
    }

    public final float d(int r4) {
            r3 = this;
            r3.k(r4)
            java.util.ArrayList r0 = r3.f8160h
            int r1 = Y.h.q(r4, r0)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            int r2 = r0.f8166d
            int r4 = r4 - r2
            A0.H r1 = r1.f8117d
            float r4 = r1.g(r4)
            float r0 = r0.f8168f
            float r4 = r4 + r0
            return r4
    }

    public final int e(long r5) {
            r4 = this;
            java.util.ArrayList r0 = r4.f8160h
            float r1 = Y.c.e(r5)
            int r1 = Y.h.r(r0, r1)
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            int r1 = r0.f8165c
            int r2 = r0.f8164b
            int r1 = r1 - r2
            if (r1 != 0) goto L18
            goto L4a
        L18:
            float r1 = Y.c.d(r5)
            float r5 = Y.c.e(r5)
            float r6 = r0.f8168f
            float r5 = r5 - r6
            long r5 = Y.d.z(r1, r5)
            z0.a r0 = r0.f8163a
            float r1 = Y.c.e(r5)
            int r1 = (int) r1
            A0.H r0 = r0.f8117d
            int r3 = r0.f248h
            int r1 = r1 - r3
            android.text.Layout r3 = r0.f246f
            int r1 = r3.getLineForVertical(r1)
            float r5 = Y.c.d(r5)
            r6 = -1
            float r6 = (float) r6
            float r0 = r0.b(r1)
            float r0 = r0 * r6
            float r0 = r0 + r5
            int r5 = r3.getOffsetForHorizontal(r1, r0)
            int r2 = r2 + r5
        L4a:
            return r2
    }

    public final long f(Y.e r13, int r14, A.C0021s r15) {
            r12 = this;
            java.util.ArrayList r0 = r12.f8160h
            float r1 = r13.f3098b
            int r1 = Y.h.r(r0, r1)
            java.lang.Object r2 = r0.get(r1)
            z0.o r2 = (z0.o) r2
            float r2 = r2.f8169g
            float r3 = r13.f3100d
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r4 = 0
            r5 = 1
            if (r2 >= 0) goto L95
            int r2 = s1.m.G(r0)
            if (r1 != r2) goto L20
            goto L95
        L20:
            int r2 = Y.h.r(r0, r3)
            long r6 = z0.C1002F.f8105b
        L26:
            long r8 = z0.C1002F.f8105b
            boolean r3 = z0.C1002F.a(r6, r8)
            if (r3 == 0) goto L4e
            if (r1 > r2) goto L4e
            java.lang.Object r3 = r0.get(r1)
            z0.o r3 = (z0.o) r3
            z0.a r6 = r3.f8163a
            float r7 = r3.f8168f
            float r7 = -r7
            long r7 = Y.d.z(r4, r7)
            Y.e r7 = r13.h(r7)
            long r6 = r6.c(r7, r14, r15)
            long r6 = r3.a(r6, r5)
            int r1 = r1 + 1
            goto L26
        L4e:
            boolean r3 = z0.C1002F.a(r6, r8)
            if (r3 == 0) goto L55
            return r8
        L55:
            long r10 = z0.C1002F.f8105b
            boolean r3 = z0.C1002F.a(r8, r10)
            if (r3 == 0) goto L7d
            if (r1 > r2) goto L7d
            java.lang.Object r3 = r0.get(r2)
            z0.o r3 = (z0.o) r3
            z0.a r8 = r3.f8163a
            float r9 = r3.f8168f
            float r9 = -r9
            long r9 = Y.d.z(r4, r9)
            Y.e r9 = r13.h(r9)
            long r8 = r8.c(r9, r14, r15)
            long r8 = r3.a(r8, r5)
            int r2 = r2 + (-1)
            goto L55
        L7d:
            boolean r13 = z0.C1002F.a(r8, r10)
            if (r13 == 0) goto L84
            return r6
        L84:
            r13 = 32
            long r13 = r6 >> r13
            int r13 = (int) r13
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r14 & r8
            int r14 = (int) r14
            long r13 = Y.f.e(r13, r14)
            return r13
        L95:
            java.lang.Object r0 = r0.get(r1)
            z0.o r0 = (z0.o) r0
            z0.a r1 = r0.f8163a
            float r2 = r0.f8168f
            float r2 = -r2
            long r2 = Y.d.z(r4, r2)
            Y.e r13 = r13.h(r2)
            long r13 = r1.c(r13, r14, r15)
            long r13 = r0.a(r13, r5)
            return r13
    }

    public final void i(int r4) {
            r3 = this;
            A0.t r0 = r3.f8153a
            if (r4 < 0) goto L11
            java.lang.Object r1 = r0.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            if (r4 >= r1) goto L11
            return
        L11:
            java.lang.String r1 = "offset("
            java.lang.String r2 = ") is out of bounds [0, "
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r1, r4, r2)
            java.lang.Object r0 = r0.f278b
            z0.f r0 = (z0.C1011f) r0
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            r4.append(r0)
            r0 = 41
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final void j(int r4) {
            r3 = this;
            A0.t r0 = r3.f8153a
            if (r4 < 0) goto L11
            java.lang.Object r1 = r0.f278b
            z0.f r1 = (z0.C1011f) r1
            java.lang.String r1 = r1.f8132a
            int r1 = r1.length()
            if (r4 > r1) goto L11
            return
        L11:
            java.lang.String r1 = "offset("
            java.lang.String r2 = ") is out of bounds [0, "
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r1, r4, r2)
            java.lang.Object r0 = r0.f278b
            z0.f r0 = (z0.C1011f) r0
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            r4.append(r0)
            r0 = 93
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final void k(int r4) {
            r3 = this;
            int r0 = r3.f8158f
            if (r4 < 0) goto L7
            if (r4 >= r0) goto L7
            return
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "lineIndex("
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ") is out of bounds [0, "
            r1.append(r4)
            r1.append(r0)
            r4 = 41
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }
}
