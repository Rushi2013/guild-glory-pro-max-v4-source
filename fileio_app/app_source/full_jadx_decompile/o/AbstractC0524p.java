package o;
/* renamed from: o.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0524p {

    /* renamed from: a  reason: collision with root package name */
    public static final O0.F f5211a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final o.C0511c f5212b = null;

    static {
            O0.F r0 = new O0.F
            r1 = 14
            r2 = 1
            r0.<init>(r1, r2)
            o.AbstractC0524p.f5211a = r0
            o.c r0 = new o.c
            long r4 = Z.C0218t.f3284c
            long r8 = Z.C0218t.f3283b
            r1 = 1052938076(0x3ec28f5c, float:0.38)
            long r10 = Z.C0218t.b(r1, r8)
            long r12 = Z.C0218t.b(r1, r8)
            r3 = r0
            r6 = r8
            r3.<init>(r4, r6, r8, r10, r12)
            o.AbstractC0524p.f5212b = r0
            return
    }

    public static final void a(o.C0511c r10, S.q r11, O.o r12, G.C0113p r13, int r14) {
            r0 = -921259293(0xffffffffc916b2e3, float:-617262.2)
            r13.W(r0)
            r0 = r14 & 6
            if (r0 != 0) goto L15
            boolean r0 = r13.f(r10)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r14
            goto L16
        L15:
            r0 = r14
        L16:
            r1 = r14 & 48
            if (r1 != 0) goto L26
            boolean r1 = r13.f(r11)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r13.h(r12)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L48
            boolean r1 = r13.B()
            if (r1 != 0) goto L43
            goto L48
        L43:
            r13.P()
            goto Ldb
        L48:
            float r3 = o.AbstractC0519k.f5197d
            float r1 = o.AbstractC0519k.f5198e
            v.d r4 = v.AbstractC0927e.b(r1)
            r5 = 0
            r7 = 0
            r9 = 28
            r2 = r11
            S.q r1 = i0.c.H(r2, r3, r4, r5, r7, r9)
            long r2 = r10.f5171a
            E0.a r4 = Z.J.f3203a
            S.q r1 = androidx.compose.foundation.a.b(r1, r2, r4)
            S.q r1 = androidx.compose.foundation.layout.b.s(r1)
            float r2 = o.AbstractC0519k.f5202i
            r3 = 0
            r4 = 1
            S.q r1 = androidx.compose.foundation.layout.b.k(r1, r3, r2, r4)
            n.o0 r2 = Y.d.i0(r13)
            S.q r1 = Y.d.p0(r1, r2)
            int r0 = r0 << 3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r.d r2 = r.AbstractC0794j.f6504c
            S.g r3 = S.b.f2845p
            r5 = 0
            r.t r2 = r.r.a(r2, r3, r13, r5)
            int r3 = r13.f1510P
            G.n0 r5 = r13.m()
            S.q r1 = S.a.d(r13, r1)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r13.Y()
            boolean r7 = r13.f1509O
            if (r7 == 0) goto La0
            r13.l(r6)
            goto La3
        La0:
            r13.h0()
        La3:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r13, r2, r6)
            q0.h r2 = q0.C0757i.f6319d
            G.C0089d.Q(r13, r5, r2)
            q0.h r2 = q0.C0757i.f6321f
            boolean r5 = r13.f1509O
            if (r5 != 0) goto Lc1
            java.lang.Object r5 = r13.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r5 = D1.i.a(r5, r6)
            if (r5 != 0) goto Lc4
        Lc1:
            A.AbstractC0016m.k(r3, r13, r3, r2)
        Lc4:
            q0.h r2 = q0.C0757i.f6318c
            G.C0089d.Q(r13, r1, r2)
            r.u r1 = r.C0804u.f6540a
            int r0 = r0 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.invoke(r1, r13, r0)
            r13.p(r4)
        Ldb:
            G.s0 r13 = r13.t()
            if (r13 == 0) goto Lee
            A.a r6 = new A.a
            r5 = 5
            r0 = r6
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r13.f1552d = r6
        Lee:
            return
    }

    public static final void b(java.lang.String r31, boolean r32, o.C0511c r33, S.q r34, kotlin.jvm.functions.Function3 r35, kotlin.jvm.functions.Function0 r36, G.C0113p r37, int r38) {
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r11 = r35
            r10 = r36
            r9 = r37
            r8 = r38
            r0 = 791018367(0x2f25fb7f, float:1.5096012E-10)
            r9.W(r0)
            r0 = r8 & 6
            if (r0 != 0) goto L25
            boolean r0 = r9.f(r12)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r0 | r8
            goto L26
        L25:
            r0 = r8
        L26:
            r3 = r8 & 48
            r4 = 32
            if (r3 != 0) goto L37
            boolean r3 = r9.g(r13)
            if (r3 == 0) goto L34
            r3 = r4
            goto L36
        L34:
            r3 = 16
        L36:
            r0 = r0 | r3
        L37:
            r3 = r8 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L47
            boolean r3 = r9.f(r14)
            if (r3 == 0) goto L44
            r3 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r3 = 128(0x80, float:1.8E-43)
        L46:
            r0 = r0 | r3
        L47:
            r3 = r8 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L57
            boolean r3 = r9.f(r15)
            if (r3 == 0) goto L54
            r3 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r3 = 1024(0x400, float:1.435E-42)
        L56:
            r0 = r0 | r3
        L57:
            r3 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L67
            boolean r3 = r9.h(r11)
            if (r3 == 0) goto L64
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r3 = 8192(0x2000, float:1.148E-41)
        L66:
            r0 = r0 | r3
        L67:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r8
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r3 != 0) goto L79
            boolean r3 = r9.h(r10)
            if (r3 == 0) goto L76
            r3 = r5
            goto L78
        L76:
            r3 = 65536(0x10000, float:9.1835E-41)
        L78:
            r0 = r0 | r3
        L79:
            r3 = 74899(0x12493, float:1.04956E-40)
            r3 = r3 & r0
            r6 = 74898(0x12492, float:1.04954E-40)
            if (r3 != r6) goto L8f
            boolean r3 = r37.B()
            if (r3 != 0) goto L89
            goto L8f
        L89:
            r37.P()
            r12 = r9
            goto L1f7
        L8f:
            S.h r3 = o.AbstractC0519k.f5199f
            r.b r6 = r.AbstractC0794j.f6502a
            float r6 = o.AbstractC0519k.f5201h
            r.g r7 = new r.g
            r7.<init>(r6)
            r2 = r0 & 112(0x70, float:1.57E-43)
            if (r2 != r4) goto La0
            r2 = 1
            goto La1
        La0:
            r2 = 0
        La1:
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r0
            if (r4 != r5) goto La8
            r4 = 1
            goto La9
        La8:
            r4 = 0
        La9:
            r2 = r2 | r4
            java.lang.Object r4 = r37.K()
            if (r2 != 0) goto Lb4
            G.W r2 = G.C0105l.f1474a
            if (r4 != r2) goto Lbc
        Lb4:
            c.c r4 = new c.c
            r4.<init>(r10, r13)
            r9.e0(r4)
        Lbc:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r2 = 4
            S.q r2 = androidx.compose.foundation.a.e(r15, r13, r12, r4, r2)
            androidx.compose.foundation.layout.FillElement r4 = androidx.compose.foundation.layout.b.f3476a
            S.q r2 = r2.i(r4)
            float r4 = o.AbstractC0519k.f5194a
            float r5 = o.AbstractC0519k.f5195b
            float r8 = o.AbstractC0519k.f5196c
            S.q r2 = androidx.compose.foundation.layout.b.q(r2, r4, r8, r5, r8)
            r4 = 0
            r5 = 2
            S.q r2 = androidx.compose.foundation.layout.b.k(r2, r6, r4, r5)
            r4 = 54
            r.M r3 = r.L.a(r7, r3, r9, r4)
            int r4 = r9.f1510P
            G.n0 r5 = r37.m()
            S.q r2 = S.a.d(r9, r2)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r37.Y()
            boolean r7 = r9.f1509O
            if (r7 == 0) goto Lfb
            r9.l(r6)
            goto Lfe
        Lfb:
            r37.h0()
        Lfe:
            q0.h r7 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r3, r7)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r5, r3)
            q0.h r5 = q0.C0757i.f6321f
            boolean r8 = r9.f1509O
            if (r8 != 0) goto L11c
            java.lang.Object r8 = r37.K()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            boolean r1 = D1.i.a(r8, r1)
            if (r1 != 0) goto L11f
        L11c:
            A.AbstractC0016m.k(r4, r9, r4, r5)
        L11f:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r2, r1)
            if (r11 != 0) goto L131
            r1 = 554568909(0x210e0ccd, float:4.8128413E-19)
            r9.U(r1)
            r1 = 0
        L12d:
            r9.p(r1)
            goto L19d
        L131:
            r2 = 554568910(0x210e0cce, float:4.812842E-19)
            r9.U(r2)
            S.n r18 = S.n.f2860a
            float r22 = o.AbstractC0519k.f5203j
            r23 = 2
            r20 = 0
            r19 = r22
            r21 = r22
            S.q r2 = androidx.compose.foundation.layout.b.n(r18, r19, r20, r21, r22, r23)
            S.i r4 = S.b.f2833d
            r8 = 0
            o0.E r4 = r.AbstractC0798n.e(r4, r8)
            int r8 = r9.f1510P
            G.n0 r10 = r37.m()
            S.q r2 = S.a.d(r9, r2)
            r37.Y()
            boolean r12 = r9.f1509O
            if (r12 == 0) goto L163
            r9.l(r6)
            goto L166
        L163:
            r37.h0()
        L166:
            G.C0089d.Q(r9, r4, r7)
            G.C0089d.Q(r9, r10, r3)
            boolean r3 = r9.f1509O
            if (r3 != 0) goto L17e
            java.lang.Object r3 = r37.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L181
        L17e:
            A.AbstractC0016m.k(r8, r9, r8, r5)
        L181:
            G.C0089d.Q(r9, r2, r1)
            if (r13 == 0) goto L189
            long r1 = r14.f5173c
            goto L18b
        L189:
            long r1 = r14.f5175e
        L18b:
            Z.t r3 = new Z.t
            r3.<init>(r1)
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r11.invoke(r3, r9, r2)
            r2 = 1
            r9.p(r2)
            goto L12d
        L19d:
            if (r13 == 0) goto L1a4
            long r1 = r14.f5172b
        L1a1:
            r19 = r1
            goto L1a7
        L1a4:
            long r1 = r14.f5174d
            goto L1a1
        L1a7:
            z0.G r2 = new z0.G
            long r21 = o.AbstractC0519k.f5204k
            E0.l r23 = o.AbstractC0519k.f5205l
            long r25 = o.AbstractC0519k.f5207n
            int r27 = o.AbstractC0519k.f5200g
            long r28 = o.AbstractC0519k.f5206m
            r24 = 0
            r30 = 16613240(0xfd7f78, float:2.3280108E-38)
            r18 = r2
            r18.<init>(r19, r21, r23, r24, r25, r27, r28, r30)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r3 = (double) r1
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L214
            androidx.compose.foundation.layout.LayoutWeightElement r3 = new androidx.compose.foundation.layout.LayoutWeightElement
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r1 = a.AbstractC0220a.r(r1, r4)
            r8 = 1
            r3.<init>(r1, r8)
            r0 = r0 & 14
            r1 = 1572864(0x180000, float:2.204052E-39)
            r10 = r0 | r1
            r7 = 0
            r12 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r16 = 1
            r17 = 440(0x1b8, float:6.17E-43)
            r0 = r31
            r1 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r16
            r8 = r12
            r12 = r9
            r9 = r37
            r11 = r17
            w.N.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = 1
            r12.p(r0)
        L1f7:
            G.s0 r8 = r37.t()
            if (r8 == 0) goto L213
            o.b r9 = new o.b
            r0 = r9
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f1552d = r9
        L213:
            return
        L214:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid weight 1.0; must be greater than zero"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final void c(o.C0516h r25, kotlin.jvm.functions.Function0 r26, S.q r27, A.C0027y r28, G.C0113p r29, int r30) {
            r7 = r29
            r8 = r30
            r0 = 712057293(0x2a7121cd, float:2.1416827E-13)
            r7.W(r0)
            r0 = r8 & 6
            r9 = r25
            if (r0 != 0) goto L1b
            boolean r0 = r7.f(r9)
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = 2
        L19:
            r0 = r0 | r8
            goto L1c
        L1b:
            r0 = r8
        L1c:
            r1 = r8 & 48
            r10 = r26
            if (r1 != 0) goto L2e
            boolean r1 = r7.h(r10)
            if (r1 == 0) goto L2b
            r1 = 32
            goto L2d
        L2b:
            r1 = 16
        L2d:
            r0 = r0 | r1
        L2e:
            r1 = r8 & 384(0x180, float:5.38E-43)
            r11 = r27
            if (r1 != 0) goto L40
            boolean r1 = r7.f(r11)
            if (r1 == 0) goto L3d
            r1 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r1 = 128(0x80, float:1.8E-43)
        L3f:
            r0 = r0 | r1
        L40:
            r1 = r8 & 3072(0xc00, float:4.305E-42)
            r12 = r28
            if (r1 != 0) goto L52
            boolean r1 = r7.h(r12)
            if (r1 == 0) goto L4f
            r1 = 2048(0x800, float:2.87E-42)
            goto L51
        L4f:
            r1 = 1024(0x400, float:1.435E-42)
        L51:
            r0 = r0 | r1
        L52:
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L64
            boolean r1 = r29.B()
            if (r1 != 0) goto L5f
            goto L64
        L5f:
            r29.P()
            goto L140
        L64:
            G.T0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            java.lang.Object r1 = r7.k(r1)
            android.content.Context r1 = (android.content.Context) r1
            G.z r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a
            java.lang.Object r2 = r7.k(r2)
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            boolean r3 = r7.f(r1)
            boolean r2 = r7.f(r2)
            r2 = r2 | r3
            java.lang.Object r3 = r29.K()
            if (r2 != 0) goto L87
            G.W r2 = G.C0105l.f1474a
            if (r3 != r2) goto L127
        L87:
            o.c r2 = o.AbstractC0524p.f5212b
            long r3 = r2.f5171a
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            int[] r5 = new int[]{r5}
            r6 = 16973958(0x1030086, float:2.4061276E-38)
            android.content.res.TypedArray r5 = r1.obtainStyledAttributes(r6, r5)
            int r6 = Z.J.B(r3)
            r13 = 0
            int r14 = r5.getColor(r13, r6)
            r5.recycle()
            if (r14 != r6) goto La9
        La7:
            r15 = r3
            goto Lae
        La9:
            long r3 = Z.J.c(r14)
            goto La7
        Lae:
            r3 = 16842806(0x1010036, float:2.369371E-38)
            int[] r3 = new int[]{r3}
            r4 = 16973952(0x1030080, float:2.406126E-38)
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r4, r3)
            android.content.res.ColorStateList r3 = r1.getColorStateList(r13)
            r1.recycle()
            long r4 = r2.f5172b
            int r1 = Z.J.B(r4)
            r6 = 0
            if (r3 == 0) goto Ldc
            r13 = 16842910(0x101009e, float:2.3694E-38)
            int[] r13 = new int[]{r13}
            int r13 = r3.getColorForState(r13, r1)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto Ldd
        Ldc:
            r13 = r6
        Ldd:
            if (r13 == 0) goto Lee
            int r14 = r13.intValue()
            if (r14 != r1) goto Le6
            goto Lee
        Le6:
            int r1 = r13.intValue()
            long r4 = Z.J.c(r1)
        Lee:
            r19 = r4
            long r1 = r2.f5174d
            int r4 = Z.J.B(r1)
            if (r3 == 0) goto L107
            r5 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r5 = new int[]{r5}
            int r3 = r3.getColorForState(r5, r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
        L107:
            if (r6 == 0) goto L118
            int r3 = r6.intValue()
            if (r3 != r4) goto L110
            goto L118
        L110:
            int r1 = r6.intValue()
            long r1 = Z.J.c(r1)
        L118:
            r23 = r1
            o.c r3 = new o.c
            r14 = r3
            r17 = r19
            r21 = r23
            r14.<init>(r15, r17, r19, r21, r23)
            r7.e0(r3)
        L127:
            o.c r3 = (o.C0511c) r3
            r1 = r0 & 1022(0x3fe, float:1.432E-42)
            int r0 = r0 << 3
            r2 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r2
            r6 = r1 | r0
            r0 = r25
            r1 = r26
            r2 = r27
            r4 = r28
            r5 = r29
            d(r0, r1, r2, r3, r4, r5, r6)
        L140:
            G.s0 r6 = r29.t()
            if (r6 == 0) goto L158
            D.m r7 = new D.m
            r0 = r7
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r30
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f1552d = r7
        L158:
            return
    }

    public static final void d(o.C0516h r9, kotlin.jvm.functions.Function0 r10, S.q r11, o.C0511c r12, A.C0027y r13, G.C0113p r14, int r15) {
            r0 = 1447189339(0x56425b5b, float:5.3424406E13)
            r14.W(r0)
            r0 = r15 & 6
            if (r0 != 0) goto L15
            boolean r0 = r14.f(r9)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r15
            goto L16
        L15:
            r0 = r15
        L16:
            r1 = r15 & 48
            if (r1 != 0) goto L26
            boolean r1 = r14.h(r10)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r15 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r14.f(r11)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r15 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L46
            boolean r1 = r14.f(r12)
            if (r1 == 0) goto L43
            r1 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r1 = 1024(0x400, float:1.435E-42)
        L45:
            r0 = r0 | r1
        L46:
            r1 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L56
            boolean r1 = r14.h(r13)
            if (r1 == 0) goto L53
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L55
        L53:
            r1 = 8192(0x2000, float:1.148E-41)
        L55:
            r0 = r0 | r1
        L56:
            r1 = r0 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r1 != r2) goto L67
            boolean r1 = r14.B()
            if (r1 != 0) goto L63
            goto L67
        L63:
            r14.P()
            goto L84
        L67:
            O0.F r4 = o.AbstractC0524p.f5211a
            D.W r1 = new D.W
            r1.<init>(r12, r11, r13)
            r2 = 795909757(0x2f709e7d, float:2.1884179E-10)
            O.o r5 = O.t.b(r2, r1, r14)
            r1 = r0 & 14
            r1 = r1 | 3456(0xd80, float:4.843E-42)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r7 = r1 | r0
            r8 = 0
            r2 = r9
            r3 = r10
            r6 = r14
            O0.o.a(r2, r3, r4, r5, r6, r7, r8)
        L84:
            G.s0 r14 = r14.t()
            if (r14 == 0) goto L99
            O.j r8 = new O.j
            r7 = 1
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r14.f1552d = r8
        L99:
            return
    }
}
