package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final G.C0130z f2351a = null;

    static {
            O0.e r0 = O0.C0164e.f2319g
            G.W r1 = G.W.f1429i
            G.z r2 = new G.z
            r2.<init>(r1, r0)
            O0.o.f2351a = r2
            return
    }

    public static final void a(O0.E r27, kotlin.jvm.functions.Function0 r28, O0.F r29, O.o r30, G.C0113p r31, int r32, int r33) {
            r8 = r27
            r9 = r31
            r10 = r32
            r0 = -830247068(0xffffffffce836f64, float:-1.1025577E9)
            r9.W(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L1b
            boolean r0 = r9.f(r8)
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = 2
        L19:
            r0 = r0 | r10
            goto L1c
        L1b:
            r0 = r10
        L1c:
            r1 = r33 & 2
            if (r1 == 0) goto L25
            r0 = r0 | 48
        L22:
            r2 = r28
            goto L37
        L25:
            r2 = r10 & 48
            if (r2 != 0) goto L22
            r2 = r28
            boolean r3 = r9.h(r2)
            if (r3 == 0) goto L34
            r3 = 32
            goto L36
        L34:
            r3 = 16
        L36:
            r0 = r0 | r3
        L37:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r15 = r29
            if (r3 != 0) goto L49
            boolean r3 = r9.f(r15)
            if (r3 == 0) goto L46
            r3 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r3 = 128(0x80, float:1.8E-43)
        L48:
            r0 = r0 | r3
        L49:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r14 = r30
            if (r3 != 0) goto L5b
            boolean r3 = r9.h(r14)
            if (r3 == 0) goto L58
            r3 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r3 = 1024(0x400, float:1.435E-42)
        L5a:
            r0 = r0 | r3
        L5b:
            r7 = r0
            r0 = r7 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r0 != r3) goto L6e
            boolean r0 = r31.B()
            if (r0 != 0) goto L69
            goto L6e
        L69:
            r31.P()
            goto L258
        L6e:
            r6 = 0
            if (r1 == 0) goto L74
            r21 = r6
            goto L76
        L74:
            r21 = r2
        L76:
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r0 = r9.k(r0)
            r16 = r0
            android.view.View r16 = (android.view.View) r16
            G.T0 r0 = r0.AbstractC0833m0.f6831f
            java.lang.Object r0 = r9.k(r0)
            r17 = r0
            L0.b r17 = (L0.b) r17
            G.z r0 = O0.o.f2351a
            java.lang.Object r0 = r9.k(r0)
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            G.T0 r0 = r0.AbstractC0833m0.f6837l
            java.lang.Object r0 = r9.k(r0)
            r4 = r0
            L0.k r4 = (L0.k) r4
            G.n r3 = G.C0089d.L(r31)
            G.c0 r2 = G.C0089d.M(r30, r31)
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            O0.e r18 = O0.C0164e.f2320h
            r19 = 6
            r20 = 0
            r22 = 3072(0xc00, float:4.305E-42)
            r23 = r1
            r1 = r20
            r11 = r2
            r2 = r18
            r13 = r3
            r3 = r31
            r24 = r4
            r4 = r22
            r28 = r5
            r5 = r19
            java.lang.Object r0 = i0.c.G(r0, r1, r2, r3, r4, r5)
            r18 = r0
            java.util.UUID r18 = (java.util.UUID) r18
            java.lang.Object r0 = r31.K()
            G.W r5 = G.C0105l.f1474a
            r4 = 1
            if (r0 != r5) goto L102
            O0.B r3 = new O0.B
            r0 = r3
            r1 = r21
            r2 = r29
            r12 = r3
            r3 = r28
            r10 = r4
            r4 = r16
            r25 = r5
            r5 = r17
            r6 = r27
            r26 = r7
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            D.c r0 = new D.c
            r1 = 2
            r0.<init>(r12, r1, r11)
            O.o r1 = new O.o
            r2 = 1302892335(0x4da88f2f, float:3.534945E8)
            r1.<init>(r2, r0, r10)
            r12.h(r13, r1)
            r9.e0(r12)
            r0 = r12
            goto L107
        L102:
            r10 = r4
            r25 = r5
            r26 = r7
        L107:
            O0.B r0 = (O0.B) r0
            boolean r1 = r9.h(r0)
            r2 = r26
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r3 != r4) goto L117
            r4 = r10
            goto L119
        L117:
            r4 = r23
        L119:
            r1 = r1 | r4
            r4 = r2 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r4 != r5) goto L122
            r5 = r10
            goto L124
        L122:
            r5 = r23
        L124:
            r1 = r1 | r5
            r5 = r28
            boolean r6 = r9.f(r5)
            r1 = r1 | r6
            r6 = r24
            boolean r7 = r9.f(r6)
            r1 = r1 | r7
            java.lang.Object r7 = r31.K()
            if (r1 != 0) goto L13e
            r1 = r25
            if (r7 != r1) goto L154
            goto L140
        L13e:
            r1 = r25
        L140:
            O0.g r7 = new O0.g
            r20 = 0
            r14 = r7
            r15 = r0
            r16 = r21
            r17 = r29
            r18 = r5
            r19 = r6
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r9.e0(r7)
        L154:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            G.C0089d.d(r0, r7, r9)
            boolean r7 = r9.h(r0)
            r11 = 32
            if (r3 != r11) goto L163
            r3 = r10
            goto L165
        L163:
            r3 = r23
        L165:
            r3 = r3 | r7
            r7 = 256(0x100, float:3.59E-43)
            if (r4 != r7) goto L16c
            r4 = r10
            goto L16e
        L16c:
            r4 = r23
        L16e:
            r3 = r3 | r4
            boolean r4 = r9.f(r5)
            r3 = r3 | r4
            boolean r4 = r9.f(r6)
            r3 = r3 | r4
            java.lang.Object r4 = r31.K()
            if (r3 != 0) goto L181
            if (r4 != r1) goto L193
        L181:
            O0.h r4 = new O0.h
            r14 = r4
            r15 = r0
            r16 = r21
            r17 = r29
            r18 = r5
            r19 = r6
            r14.<init>(r15, r16, r17, r18, r19)
            r9.e0(r4)
        L193:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            G.C0089d.g(r4, r9)
            boolean r3 = r9.h(r0)
            r2 = r2 & 14
            r4 = 4
            if (r2 != r4) goto L1a3
            r23 = r10
        L1a3:
            r2 = r3 | r23
            java.lang.Object r3 = r31.K()
            if (r2 != 0) goto L1ad
            if (r3 != r1) goto L1b7
        L1ad:
            A.y r3 = new A.y
            r2 = 9
            r3.<init>(r0, r2, r8)
            r9.e0(r3)
        L1b7:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            G.C0089d.d(r8, r3, r9)
            boolean r2 = r9.h(r0)
            java.lang.Object r3 = r31.K()
            if (r2 != 0) goto L1c8
            if (r3 != r1) goto L1d1
        L1c8:
            O0.j r3 = new O0.j
            r2 = 0
            r3.<init>(r0, r2)
            r9.e0(r3)
        L1d1:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            G.C0089d.e(r9, r0, r3)
            S.n r2 = S.n.f2860a
            boolean r3 = r9.h(r0)
            java.lang.Object r4 = r31.K()
            if (r3 != 0) goto L1e4
            if (r4 != r1) goto L1ed
        L1e4:
            O0.k r4 = new O0.k
            r3 = 0
            r4.<init>(r0, r3)
            r9.e0(r4)
        L1ed:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            S.q r2 = androidx.compose.ui.layout.a.b(r2, r4)
            boolean r3 = r9.h(r0)
            boolean r4 = r9.f(r6)
            r3 = r3 | r4
            java.lang.Object r4 = r31.K()
            if (r3 != 0) goto L204
            if (r4 != r1) goto L20c
        L204:
            O0.l r4 = new O0.l
            r4.<init>(r0, r6)
            r9.e0(r4)
        L20c:
            o0.E r4 = (o0.InterfaceC0529E) r4
            int r0 = r9.f1510P
            G.n0 r1 = r31.m()
            S.q r2 = S.a.d(r9, r2)
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            r31.Y()
            boolean r5 = r9.f1509O
            if (r5 == 0) goto L22a
            r9.l(r3)
            goto L22d
        L22a:
            r31.h0()
        L22d:
            q0.h r3 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r4, r3)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r1, r3)
            q0.h r1 = q0.C0757i.f6321f
            boolean r3 = r9.f1509O
            if (r3 != 0) goto L24b
            java.lang.Object r3 = r31.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L24e
        L24b:
            A.AbstractC0016m.k(r0, r9, r0, r1)
        L24e:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r2, r0)
            r9.p(r10)
            r2 = r21
        L258:
            G.s0 r7 = r31.t()
            if (r7 == 0) goto L270
            O0.m r9 = new O0.m
            r0 = r9
            r1 = r27
            r3 = r29
            r4 = r30
            r5 = r32
            r6 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f1552d = r9
        L270:
            return
    }

    public static final boolean b(android.view.View r1) {
            android.view.View r1 = r1.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r0 == 0) goto Lf
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.flags
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1a
            r0 = 1
        L1a:
            return r0
    }
}
