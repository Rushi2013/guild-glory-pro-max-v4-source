package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class Q implements r0.V0 {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.Class[] f6675a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final Y.e f6676b = null;

    static {
            java.lang.Class<android.util.Size> r5 = android.util.Size.class
            java.lang.Class<android.util.SizeF> r6 = android.util.SizeF.class
            java.lang.Class<java.io.Serializable> r0 = java.io.Serializable.class
            java.lang.Class<android.os.Parcelable> r1 = android.os.Parcelable.class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Class<android.util.SparseArray> r3 = android.util.SparseArray.class
            java.lang.Class<android.os.Binder> r4 = android.os.Binder.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6}
            r0.Q.f6675a = r0
            Y.e r0 = new Y.e
            r1 = 0
            r2 = 1092616192(0x41200000, float:10.0)
            r0.<init>(r1, r1, r2, r2)
            r0.Q.f6676b = r0
            return
    }

    public static final boolean a(x0.m r1) {
            x0.i r1 = r1.i()
            x0.s r0 = x0.p.f7867i
            java.util.LinkedHashMap r1 = r1.f7825d
            boolean r1 = r1.containsKey(r0)
            r1 = r1 ^ 1
            return r1
    }

    public static final boolean b(x0.m r1) {
            q0.D r1 = r1.f7833c
            L0.k r1 = r1.f6116u
            L0.k r0 = L0.k.f1918e
            if (r1 != r0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    public static final boolean c(java.lang.Object r5) {
            boolean r0 = r5 instanceof Q.q
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2e
            Q.q r5 = (Q.q) r5
            G.M0 r0 = r5.d()
            G.W r3 = G.W.f1426f
            if (r0 == r3) goto L22
            G.M0 r0 = r5.d()
            G.W r3 = G.W.f1429i
            if (r0 == r3) goto L22
            G.M0 r0 = r5.d()
            G.W r3 = G.W.f1427g
            if (r0 != r3) goto L21
            goto L22
        L21:
            return r2
        L22:
            java.lang.Object r5 = r5.getValue()
            if (r5 != 0) goto L29
            goto L2d
        L29:
            boolean r1 = c(r5)
        L2d:
            return r1
        L2e:
            boolean r0 = r5 instanceof r1.InterfaceC0861c
            if (r0 == 0) goto L37
            boolean r0 = r5 instanceof java.io.Serializable
            if (r0 == 0) goto L37
            return r2
        L37:
            java.lang.Class[] r0 = r0.Q.f6675a
            r3 = r2
        L3a:
            r4 = 7
            if (r3 >= r4) goto L49
            r4 = r0[r3]
            boolean r4 = r4.isInstance(r5)
            if (r4 == 0) goto L46
            return r1
        L46:
            int r3 = r3 + 1
            goto L3a
        L49:
            return r2
    }

    public static final float d(float[] r3, int r4, float[] r5, int r6) {
            r0 = 4
            int r4 = r4 * r0
            r1 = r3[r4]
            r2 = r5[r6]
            float r1 = r1 * r2
            int r2 = r4 + 1
            r2 = r3[r2]
            int r0 = r0 + r6
            r0 = r5[r0]
            float r2 = r2 * r0
            float r2 = r2 + r1
            int r0 = r4 + 2
            r0 = r3[r0]
            r1 = 8
            int r1 = r1 + r6
            r1 = r5[r1]
            float r0 = r0 * r1
            float r0 = r0 + r2
            int r4 = r4 + 3
            r3 = r3[r4]
            r4 = 12
            int r4 = r4 + r6
            r4 = r5[r4]
            float r3 = r3 * r4
            float r3 = r3 + r0
            return r3
    }

    public static final j.r e(x0.n r6) {
            x0.m r6 = r6.a()
            j.r r0 = j.j.f4271a
            j.r r0 = new j.r
            r0.<init>()
            q0.D r1 = r6.f7833c
            boolean r2 = r1.E()
            if (r2 == 0) goto L43
            boolean r1 = r1.D()
            if (r1 != 0) goto L1a
            goto L43
        L1a:
            Y.e r1 = r6.e()
            android.graphics.Region r2 = new android.graphics.Region
            float r3 = r1.f3097a
            int r3 = java.lang.Math.round(r3)
            float r4 = r1.f3098b
            int r4 = java.lang.Math.round(r4)
            float r5 = r1.f3099c
            int r5 = java.lang.Math.round(r5)
            float r1 = r1.f3100d
            int r1 = java.lang.Math.round(r1)
            r2.<init>(r3, r4, r5, r1)
            android.graphics.Region r1 = new android.graphics.Region
            r1.<init>()
            f(r2, r6, r0, r6, r1)
        L43:
            return r0
    }

    public static final void f(android.graphics.Region r19, x0.m r20, j.r r21, x0.m r22, android.graphics.Region r23) {
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            q0.D r5 = r3.f7833c
            boolean r5 = r5.E()
            r6 = 1
            q0.D r8 = r3.f7833c
            if (r5 == 0) goto L1e
            boolean r5 = r8.D()
            if (r5 != 0) goto L1c
            goto L1e
        L1c:
            r5 = 0
            goto L1f
        L1e:
            r5 = r6
        L1f:
            boolean r9 = r19.isEmpty()
            int r10 = r1.f7837g
            int r11 = r3.f7837g
            if (r9 == 0) goto L2b
            if (r11 != r10) goto L31
        L2b:
            if (r5 == 0) goto L32
            boolean r5 = r3.f7835e
            if (r5 != 0) goto L32
        L31:
            return
        L32:
            x0.i r5 = r3.f7834d
            boolean r9 = r5.f7826e
            S.p r12 = r3.f7831a
            if (r9 == 0) goto L41
            q0.m0 r8 = Y.h.u(r8)
            if (r8 == 0) goto L41
            r12 = r8
        L41:
            S.p r12 = (S.p) r12
            S.p r8 = r12.f2861d
            x0.s r9 = x0.h.f7800b
            java.util.LinkedHashMap r5 = r5.f7825d
            java.lang.Object r5 = r5.get(r9)
            if (r5 != 0) goto L50
            r5 = 0
        L50:
            if (r5 == 0) goto L54
            r5 = r6
            goto L55
        L54:
            r5 = 0
        L55:
            S.p r9 = r8.f2861d
            boolean r9 = r9.f2873p
            Y.e r12 = Y.e.f3096e
            if (r9 != 0) goto L5f
            goto Lec
        L5f:
            r9 = 8
            if (r5 != 0) goto L71
            q0.Z r5 = q0.AbstractC0754f.r(r8, r9)
            o0.p r7 = o0.AbstractC0542S.g(r5)
            Y.e r12 = r7.W(r5, r6)
            goto Lec
        L71:
            q0.Z r5 = q0.AbstractC0754f.r(r8, r9)
            S.p r8 = r5.I0()
            boolean r8 = r8.f2873p
            if (r8 != 0) goto L7e
            goto Lec
        L7e:
            o0.p r8 = o0.AbstractC0542S.g(r5)
            Y.b r9 = r5.B
            if (r9 != 0) goto L96
            Y.b r9 = new Y.b
            r9.<init>()
            r13 = 0
            r9.f3089a = r13
            r9.f3090b = r13
            r9.f3091c = r13
            r9.f3092d = r13
            r5.B = r9
        L96:
            long r13 = r5.H0()
            long r13 = r5.y0(r13)
            float r15 = Y.i.d(r13)
            float r15 = -r15
            r9.f3089a = r15
            float r15 = Y.i.b(r13)
            float r15 = -r15
            r9.f3090b = r15
            int r15 = r5.Z()
            float r15 = (float) r15
            float r16 = Y.i.d(r13)
            float r15 = r16 + r15
            r9.f3091c = r15
            long r6 = r5.f5241f
            r17 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r17
            int r6 = (int) r6
            float r6 = (float) r6
            float r7 = Y.i.b(r13)
            float r7 = r7 + r6
            r9.f3092d = r7
        Lcb:
            if (r5 == r8) goto Ldf
            r6 = 1
            r7 = 0
            r5.W0(r9, r7, r6)
            boolean r6 = r9.b()
            if (r6 == 0) goto Ld9
            goto Lec
        Ld9:
            q0.Z r5 = r5.f6266q
            D1.i.b(r5)
            goto Lcb
        Ldf:
            Y.e r12 = new Y.e
            float r5 = r9.f3089a
            float r6 = r9.f3090b
            float r7 = r9.f3091c
            float r8 = r9.f3092d
            r12.<init>(r5, r6, r7, r8)
        Lec:
            float r5 = r12.f3097a
            int r5 = java.lang.Math.round(r5)
            float r6 = r12.f3098b
            int r6 = java.lang.Math.round(r6)
            float r7 = r12.f3099c
            int r7 = java.lang.Math.round(r7)
            float r8 = r12.f3100d
            int r8 = java.lang.Math.round(r8)
            r4.set(r5, r6, r7, r8)
            r9 = -1
            if (r11 != r10) goto L10b
            r11 = r9
        L10b:
            android.graphics.Region$Op r10 = android.graphics.Region.Op.INTERSECT
            boolean r10 = r4.op(r0, r10)
            if (r10 == 0) goto L14b
            r0.R0 r10 = new r0.R0
            android.graphics.Rect r12 = r23.getBounds()
            r10.<init>(r3, r12)
            r2.h(r11, r10)
            r10 = 4
            r11 = 1
            java.util.List r10 = x0.m.h(r3, r11, r10)
            int r12 = r10.size()
            int r12 = r12 - r11
        L12a:
            if (r9 >= r12) goto L138
            java.lang.Object r11 = r10.get(r12)
            x0.m r11 = (x0.m) r11
            f(r0, r1, r2, r11, r4)
            int r12 = r12 + (-1)
            goto L12a
        L138:
            boolean r1 = i(r22)
            if (r1 == 0) goto L19b
            android.graphics.Region$Op r9 = android.graphics.Region.Op.DIFFERENCE
            r0 = r19
            r1 = r5
            r2 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            r0.op(r1, r2, r3, r4, r5)
            goto L19b
        L14b:
            boolean r0 = r3.f7835e
            if (r0 == 0) goto L18d
            x0.m r0 = r22.j()
            if (r0 == 0) goto L165
            q0.D r1 = r0.f7833c
            if (r1 == 0) goto L165
            boolean r1 = r1.E()
            r4 = 1
            if (r1 != r4) goto L165
            Y.e r0 = r0.e()
            goto L167
        L165:
            Y.e r0 = r0.Q.f6676b
        L167:
            r0.R0 r1 = new r0.R0
            android.graphics.Rect r4 = new android.graphics.Rect
            float r5 = r0.f3097a
            int r5 = java.lang.Math.round(r5)
            float r6 = r0.f3098b
            int r6 = java.lang.Math.round(r6)
            float r7 = r0.f3099c
            int r7 = java.lang.Math.round(r7)
            float r0 = r0.f3100d
            int r0 = java.lang.Math.round(r0)
            r4.<init>(r5, r6, r7, r0)
            r1.<init>(r3, r4)
            r2.h(r11, r1)
            goto L19b
        L18d:
            if (r11 != r9) goto L19b
            r0.R0 r0 = new r0.R0
            android.graphics.Rect r1 = r23.getBounds()
            r0.<init>(r3, r1)
            r2.h(r11, r0)
        L19b:
            return
    }

    public static final z0.C1000D g(x0.i r2) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            x0.s r1 = x0.h.f7799a
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r2 = r2.get(r1)
            r1 = 0
            if (r2 != 0) goto L11
            r2 = r1
        L11:
            x0.a r2 = (x0.C0972a) r2
            if (r2 == 0) goto L2f
            r1.c r2 = r2.f7786b
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r2.invoke(r0)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L2f
            r2 = 0
            java.lang.Object r2 = r0.get(r2)
            r1 = r2
            z0.D r1 = (z0.C1000D) r1
        L2f:
            return r1
    }

    public static final boolean h(float[] r44, float[] r45) {
            r0 = 0
            r1 = r44[r0]
            r2 = 1
            r3 = r44[r2]
            r4 = 2
            r5 = r44[r4]
            r6 = 3
            r7 = r44[r6]
            r8 = 4
            r9 = r44[r8]
            r10 = 5
            r11 = r44[r10]
            r12 = 6
            r13 = r44[r12]
            r14 = 7
            r15 = r44[r14]
            r16 = 8
            r14 = r44[r16]
            r17 = 9
            r12 = r44[r17]
            r18 = 10
            r19 = r44[r18]
            r20 = 11
            r21 = r44[r20]
            r22 = 12
            r10 = r44[r22]
            r23 = 13
            r24 = r44[r23]
            r25 = 14
            r26 = r44[r25]
            r27 = 15
            r28 = r44[r27]
            float r29 = r1 * r11
            float r30 = r3 * r9
            float r29 = r29 - r30
            float r30 = r1 * r13
            float r31 = r5 * r9
            float r30 = r30 - r31
            float r31 = r1 * r15
            float r32 = r7 * r9
            float r31 = r31 - r32
            float r32 = r3 * r13
            float r33 = r5 * r11
            float r32 = r32 - r33
            float r33 = r3 * r15
            float r34 = r7 * r11
            float r33 = r33 - r34
            float r34 = r5 * r15
            float r35 = r7 * r13
            float r34 = r34 - r35
            float r35 = r14 * r24
            float r36 = r12 * r10
            float r35 = r35 - r36
            float r36 = r14 * r26
            float r37 = r19 * r10
            float r36 = r36 - r37
            float r37 = r14 * r28
            float r38 = r21 * r10
            float r37 = r37 - r38
            float r38 = r12 * r26
            float r39 = r19 * r24
            float r38 = r38 - r39
            float r39 = r12 * r28
            float r40 = r21 * r24
            float r39 = r39 - r40
            float r40 = r19 * r28
            float r41 = r21 * r26
            float r40 = r40 - r41
            float r41 = r29 * r40
            float r42 = r30 * r39
            float r41 = r41 - r42
            float r42 = r31 * r38
            float r42 = r42 + r41
            float r41 = r32 * r37
            float r41 = r41 + r42
            float r42 = r33 * r36
            float r41 = r41 - r42
            float r42 = r34 * r35
            float r42 = r42 + r41
            r41 = 0
            int r41 = (r42 > r41 ? 1 : (r42 == r41 ? 0 : -1))
            if (r41 != 0) goto L9d
            return r0
        L9d:
            r41 = 1065353216(0x3f800000, float:1.0)
            float r41 = r41 / r42
            float r42 = r11 * r40
            float r43 = r13 * r39
            float r42 = r42 - r43
            float r43 = r15 * r38
            float r43 = r43 + r42
            float r43 = r43 * r41
            r45[r0] = r43
            float r0 = -r3
            float r0 = r0 * r40
            float r42 = r5 * r39
            float r42 = r42 + r0
            float r0 = r7 * r38
            float r42 = r42 - r0
            float r42 = r42 * r41
            r45[r2] = r42
            float r0 = r24 * r34
            float r42 = r26 * r33
            float r0 = r0 - r42
            float r42 = r28 * r32
            float r42 = r42 + r0
            float r42 = r42 * r41
            r45[r4] = r42
            float r0 = -r12
            float r0 = r0 * r34
            float r4 = r19 * r33
            float r4 = r4 + r0
            float r0 = r21 * r32
            float r4 = r4 - r0
            float r4 = r4 * r41
            r45[r6] = r4
            float r0 = -r9
            float r4 = r0 * r40
            float r6 = r13 * r37
            float r6 = r6 + r4
            float r4 = r15 * r36
            float r6 = r6 - r4
            float r6 = r6 * r41
            r45[r8] = r6
            float r40 = r40 * r1
            float r4 = r5 * r37
            float r40 = r40 - r4
            float r4 = r7 * r36
            float r4 = r4 + r40
            float r4 = r4 * r41
            r6 = 5
            r45[r6] = r4
            float r4 = -r10
            float r6 = r4 * r34
            float r8 = r26 * r31
            float r8 = r8 + r6
            float r6 = r28 * r30
            float r8 = r8 - r6
            float r8 = r8 * r41
            r6 = 6
            r45[r6] = r8
            float r34 = r34 * r14
            float r6 = r19 * r31
            float r34 = r34 - r6
            float r6 = r21 * r30
            float r6 = r6 + r34
            float r6 = r6 * r41
            r8 = 7
            r45[r8] = r6
            float r9 = r9 * r39
            float r6 = r11 * r37
            float r9 = r9 - r6
            float r15 = r15 * r35
            float r15 = r15 + r9
            float r15 = r15 * r41
            r45[r16] = r15
            float r6 = -r1
            float r6 = r6 * r39
            float r37 = r37 * r3
            float r37 = r37 + r6
            float r7 = r7 * r35
            float r37 = r37 - r7
            float r37 = r37 * r41
            r45[r17] = r37
            float r10 = r10 * r33
            float r6 = r24 * r31
            float r10 = r10 - r6
            float r28 = r28 * r29
            float r28 = r28 + r10
            float r28 = r28 * r41
            r45[r18] = r28
            float r6 = -r14
            float r6 = r6 * r33
            float r31 = r31 * r12
            float r31 = r31 + r6
            float r21 = r21 * r29
            float r31 = r31 - r21
            float r31 = r31 * r41
            r45[r20] = r31
            float r0 = r0 * r38
            float r11 = r11 * r36
            float r11 = r11 + r0
            float r13 = r13 * r35
            float r11 = r11 - r13
            float r11 = r11 * r41
            r45[r22] = r11
            float r1 = r1 * r38
            float r3 = r3 * r36
            float r1 = r1 - r3
            float r5 = r5 * r35
            float r5 = r5 + r1
            float r5 = r5 * r41
            r45[r23] = r5
            float r4 = r4 * r32
            float r24 = r24 * r30
            float r24 = r24 + r4
            float r26 = r26 * r29
            float r24 = r24 - r26
            float r24 = r24 * r41
            r45[r25] = r24
            float r14 = r14 * r32
            float r12 = r12 * r30
            float r14 = r14 - r12
            float r19 = r19 * r29
            float r19 = r19 + r14
            float r19 = r19 * r41
            r45[r27] = r19
            return r2
    }

    public static final boolean i(x0.m r1) {
            boolean r0 = l(r1)
            if (r0 == 0) goto L38
            x0.i r1 = r1.f7834d
            boolean r0 = r1.f7826e
            if (r0 != 0) goto L36
            java.util.LinkedHashMap r1 = r1.f7825d
            java.util.Set r1 = r1.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L22
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            goto L38
        L22:
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r1.next()
            x0.s r0 = (x0.s) r0
            boolean r0 = r0.f7889c
            if (r0 == 0) goto L26
        L36:
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            return r1
    }

    public static final boolean j(Z.H r17, float r18, float r19, Z.I r20, Z.I r21) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            boolean r5 = r0 instanceof Z.F
            r6 = 0
            if (r5 == 0) goto L2e
            Z.F r0 = (Z.F) r0
            Y.e r0 = r0.f3200a
            float r3 = r0.f3097a
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 > 0) goto L148
            float r3 = r0.f3099c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L148
            float r1 = r0.f3098b
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L148
            float r0 = r0.f3100d
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L148
        L2b:
            r6 = 1
            goto L148
        L2e:
            boolean r5 = r0 instanceof Z.G
            if (r5 == 0) goto L13a
            Z.G r0 = (Z.G) r0
            Y.g r0 = r0.f3201a
            float r5 = r0.f3103a
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 < 0) goto L148
            float r8 = r0.f3105c
            int r9 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r9 >= 0) goto L148
            float r9 = r0.f3104b
            int r10 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r10 < 0) goto L148
            float r10 = r0.f3106d
            int r11 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r11 < 0) goto L50
            goto L148
        L50:
            long r11 = r0.f3107e
            float r6 = Y.a.b(r11)
            long r13 = r0.f3108f
            float r15 = Y.a.b(r13)
            float r15 = r15 + r6
            float r6 = r0.b()
            int r6 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r6 > 0) goto L126
            r17 = r8
            long r7 = r0.f3110h
            float r6 = Y.a.b(r7)
            long r3 = r0.f3109g
            float r16 = Y.a.b(r3)
            float r16 = r16 + r6
            float r6 = r0.b()
            int r6 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r6 > 0) goto L126
            float r6 = Y.a.c(r11)
            float r16 = Y.a.c(r7)
            float r16 = r16 + r6
            float r6 = r0.a()
            int r6 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r6 > 0) goto L126
            float r6 = Y.a.c(r13)
            float r16 = Y.a.c(r3)
            float r16 = r16 + r6
            float r6 = r0.a()
            int r6 = (r16 > r6 ? 1 : (r16 == r6 ? 0 : -1))
            if (r6 > 0) goto L126
            float r6 = Y.a.b(r11)
            float r6 = r6 + r5
            float r11 = Y.a.c(r11)
            float r11 = r11 + r9
            float r12 = Y.a.b(r13)
            float r12 = r17 - r12
            float r13 = Y.a.c(r13)
            float r9 = r9 + r13
            float r13 = Y.a.b(r3)
            float r13 = r17 - r13
            float r3 = Y.a.c(r3)
            float r14 = r10 - r3
            float r3 = Y.a.c(r7)
            float r10 = r10 - r3
            float r3 = Y.a.b(r7)
            float r4 = r3 + r5
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 >= 0) goto Le5
            int r3 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r3 >= 0) goto Le5
            long r3 = r0.f3107e
            r0 = r18
            r1 = r19
            r2 = r3
            r4 = r6
            r5 = r11
            boolean r0 = m(r0, r1, r2, r4, r5)
        Le2:
            r6 = r0
            goto L148
        Le5:
            int r3 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r3 >= 0) goto Lfa
            int r3 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r3 <= 0) goto Lfa
            long r5 = r0.f3110h
            r0 = r18
            r1 = r19
            r2 = r5
            r5 = r10
            boolean r0 = m(r0, r1, r2, r4, r5)
            goto Le2
        Lfa:
            int r3 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r3 <= 0) goto L110
            int r3 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r3 >= 0) goto L110
            long r3 = r0.f3108f
            r0 = r18
            r1 = r19
            r2 = r3
            r4 = r12
            r5 = r9
            boolean r0 = m(r0, r1, r2, r4, r5)
            goto Le2
        L110:
            int r3 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r3 <= 0) goto L2b
            int r3 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r3 <= 0) goto L2b
            long r3 = r0.f3109g
            r0 = r18
            r1 = r19
            r2 = r3
            r4 = r13
            r5 = r14
            boolean r0 = m(r0, r1, r2, r4, r5)
            goto Le2
        L126:
            r3 = r21
            if (r3 != 0) goto L12f
            Z.i r4 = Z.J.h()
            goto L130
        L12f:
            r4 = r3
        L130:
            Z.I.a(r4, r0)
            r5 = r20
            boolean r6 = k(r4, r1, r2, r5, r3)
            goto L148
        L13a:
            r5 = r3
            r3 = r4
            boolean r4 = r0 instanceof Z.E
            if (r4 == 0) goto L149
            Z.E r0 = (Z.E) r0
            Z.i r0 = r0.f3199a
            boolean r6 = k(r0, r1, r2, r5, r3)
        L148:
            return r6
        L149:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
    }

    public static final boolean k(Z.I r4, float r5, float r6, Z.I r7, Z.I r8) {
            Y.e r0 = new Y.e
            r1 = 1000593162(0x3ba3d70a, float:0.005)
            float r2 = r5 - r1
            float r3 = r6 - r1
            float r5 = r5 + r1
            float r6 = r6 + r1
            r0.<init>(r2, r3, r5, r6)
            if (r7 != 0) goto L14
            Z.i r7 = Z.J.h()
        L14:
            r5 = r7
            Z.i r5 = (Z.C0208i) r5
            float r6 = r0.f3097a
            boolean r1 = java.lang.Float.isNaN(r6)
            if (r1 != 0) goto Laa
            float r1 = r0.f3098b
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 != 0) goto Laa
            float r2 = r0.f3099c
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto Laa
            float r0 = r0.f3100d
            boolean r3 = java.lang.Float.isNaN(r0)
            if (r3 != 0) goto Laa
            android.graphics.RectF r3 = r5.f3272b
            if (r3 != 0) goto L42
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r5.f3272b = r3
        L42:
            android.graphics.RectF r3 = r5.f3272b
            D1.i.b(r3)
            r3.set(r6, r1, r2, r0)
            android.graphics.RectF r6 = r5.f3272b
            D1.i.b(r6)
            r0 = 1
            int r1 = m.AbstractC0457g.c(r0)
            if (r1 == 0) goto L61
            if (r1 != r0) goto L5b
            android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CW
            goto L63
        L5b:
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L61:
            android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CCW
        L63:
            android.graphics.Path r5 = r5.f3271a
            r5.addRect(r6, r0)
            if (r8 != 0) goto L6e
            Z.i r8 = Z.J.h()
        L6e:
            Z.i r8 = (Z.C0208i) r8
            r8.getClass()
            android.graphics.Path$Op r5 = android.graphics.Path.Op.INTERSECT
            boolean r6 = r4 instanceof Z.C0208i
            java.lang.String r0 = "Unable to obtain android.graphics.Path"
            if (r6 == 0) goto La4
            Z.i r4 = (Z.C0208i) r4
            android.graphics.Path r4 = r4.f3271a
            boolean r6 = r7 instanceof Z.C0208i
            if (r6 == 0) goto L9e
            r6 = r7
            Z.i r6 = (Z.C0208i) r6
            android.graphics.Path r6 = r6.f3271a
            android.graphics.Path r0 = r8.f3271a
            r0.op(r4, r6, r5)
            android.graphics.Path r4 = r8.f3271a
            boolean r4 = r4.isEmpty()
            r8.b()
            Z.i r7 = (Z.C0208i) r7
            r7.b()
            r4 = r4 ^ 1
            return r4
        L9e:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            r4.<init>(r0)
            throw r4
        La4:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            r4.<init>(r0)
            throw r4
        Laa:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Invalid rectangle, make sure no value is NaN"
            r4.<init>(r5)
            throw r4
    }

    public static final boolean l(x0.m r2) {
            q0.Z r0 = r2.c()
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r0 = r0.P0()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 != 0) goto L1c
            x0.s r0 = x0.p.f7871m
            x0.i r2 = r2.f7834d
            java.util.LinkedHashMap r2 = r2.f7825d
            boolean r2 = r2.containsKey(r0)
            if (r2 != 0) goto L1c
            r1 = 1
        L1c:
            return r1
    }

    public static final boolean m(float r0, float r1, long r2, float r4, float r5) {
            float r0 = r0 - r4
            float r1 = r1 - r5
            float r4 = Y.a.b(r2)
            float r2 = Y.a.c(r2)
            float r0 = r0 * r0
            float r4 = r4 * r4
            float r0 = r0 / r4
            float r1 = r1 * r1
            float r2 = r2 * r2
            float r1 = r1 / r2
            float r1 = r1 + r0
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
    }

    public static final void n(float[] r21, float[] r22) {
            r0 = r21
            r1 = r22
            r2 = 0
            float r3 = d(r1, r2, r0, r2)
            r4 = 1
            float r5 = d(r1, r2, r0, r4)
            r6 = 2
            float r7 = d(r1, r2, r0, r6)
            r8 = 3
            float r9 = d(r1, r2, r0, r8)
            float r10 = d(r1, r4, r0, r2)
            float r11 = d(r1, r4, r0, r4)
            float r12 = d(r1, r4, r0, r6)
            float r13 = d(r1, r4, r0, r8)
            float r14 = d(r1, r6, r0, r2)
            float r15 = d(r1, r6, r0, r4)
            float r16 = d(r1, r6, r0, r6)
            float r17 = d(r1, r6, r0, r8)
            float r18 = d(r1, r8, r0, r2)
            float r19 = d(r1, r8, r0, r4)
            float r20 = d(r1, r8, r0, r6)
            float r1 = d(r1, r8, r0, r8)
            r0[r2] = r3
            r0[r4] = r5
            r0[r6] = r7
            r0[r8] = r9
            r2 = 4
            r0[r2] = r10
            r2 = 5
            r0[r2] = r11
            r2 = 6
            r0[r2] = r12
            r2 = 7
            r0[r2] = r13
            r2 = 8
            r0[r2] = r14
            r2 = 9
            r0[r2] = r15
            r2 = 10
            r0[r2] = r16
            r2 = 11
            r0[r2] = r17
            r2 = 12
            r0[r2] = r18
            r2 = 13
            r0[r2] = r19
            r2 = 14
            r0[r2] = r20
            r2 = 15
            r0[r2] = r1
            return
    }

    public static final void o(r0.C0821g0 r2, int r3) {
            java.util.HashMap r2 = r2.getLayoutNodeToHolder()
            java.util.Set r2 = r2.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r2.next()
            r1 = r0
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            q0.D r1 = (q0.C0743D) r1
            int r1 = r1.f6100e
            if (r1 != r3) goto Le
            goto L27
        L26:
            r0 = 0
        L27:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L38
            java.lang.Object r2 = r0.getValue()
            if (r2 != 0) goto L32
            goto L38
        L32:
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
        L38:
            return
    }

    public static final java.lang.String p(java.lang.Object r2) {
            java.lang.Class r0 = r2.getClass()
            boolean r0 = r0.isAnonymousClass()
            if (r0 == 0) goto L13
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getName()
            goto L1b
        L13:
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L1b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r0 = 64
            r1.append(r0)
            int r2 = java.lang.System.identityHashCode(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r0 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String r0 = "%07x"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }

    public static final java.lang.String q(int r1) {
            r0 = 0
            boolean r0 = x0.f.a(r1, r0)
            if (r0 == 0) goto La
            java.lang.String r1 = "android.widget.Button"
            goto L33
        La:
            r0 = 1
            boolean r0 = x0.f.a(r1, r0)
            if (r0 == 0) goto L14
            java.lang.String r1 = "android.widget.CheckBox"
            goto L33
        L14:
            r0 = 3
            boolean r0 = x0.f.a(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "android.widget.RadioButton"
            goto L33
        L1e:
            r0 = 5
            boolean r0 = x0.f.a(r1, r0)
            if (r0 == 0) goto L28
            java.lang.String r1 = "android.widget.ImageView"
            goto L33
        L28:
            r0 = 6
            boolean r1 = x0.f.a(r1, r0)
            if (r1 == 0) goto L32
            java.lang.String r1 = "android.widget.Spinner"
            goto L33
        L32:
            r1 = 0
        L33:
            return r1
    }

    public static void r(android.view.View r10) {
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            r2 = 1
            boolean r3 = r0.Y0.f6731v     // Catch: java.lang.Throwable -> L79
            r4 = 0
            if (r3 != 0) goto L6a
            r0.Y0.f6731v = r2     // Catch: java.lang.Throwable -> L79
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L79
            r5 = 28
            java.lang.String r6 = "mRecreateDisplayList"
            java.lang.String r7 = "updateDisplayListIfDirty"
            java.lang.Class<android.view.View> r8 = android.view.View.class
            if (r3 >= r5) goto L25
            java.lang.reflect.Method r0 = r8.getDeclaredMethod(r7, r4)     // Catch: java.lang.Throwable -> L79
            r0.Y0.f6729t = r0     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Field r0 = r8.getDeclaredField(r6)     // Catch: java.lang.Throwable -> L79
            r0.Y0.f6730u = r0     // Catch: java.lang.Throwable -> L79
            goto L5a
        L25:
            java.lang.String r3 = "getDeclaredMethod"
            r5 = 0
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L79
            java.lang.Class r9 = r9.getClass()     // Catch: java.lang.Throwable -> L79
            java.lang.Class[] r9 = new java.lang.Class[]{r0, r9}     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r3 = r1.getDeclaredMethod(r3, r9)     // Catch: java.lang.Throwable -> L79
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r5 = new java.lang.Object[]{r7, r5}     // Catch: java.lang.Throwable -> L79
            java.lang.Object r3 = r3.invoke(r8, r5)     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> L79
            r0.Y0.f6729t = r3     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "getDeclaredField"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r3, r0)     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r1 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.invoke(r8, r1)     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Throwable -> L79
            r0.Y0.f6730u = r0     // Catch: java.lang.Throwable -> L79
        L5a:
            java.lang.reflect.Method r0 = r0.Y0.f6729t     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L5f
            goto L62
        L5f:
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L79
        L62:
            java.lang.reflect.Field r0 = r0.Y0.f6730u     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L67
            goto L6a
        L67:
            r0.setAccessible(r2)     // Catch: java.lang.Throwable -> L79
        L6a:
            java.lang.reflect.Field r0 = r0.Y0.f6730u     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L71
            r0.setBoolean(r10, r2)     // Catch: java.lang.Throwable -> L79
        L71:
            java.lang.reflect.Method r0 = r0.Y0.f6729t     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L7b
            r0.invoke(r10, r4)     // Catch: java.lang.Throwable -> L79
            goto L7b
        L79:
            r0.Y0.f6732w = r2
        L7b:
            return
    }
}
