package androidx.compose.animation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static final void a(m.h0 r26, kotlin.jvm.functions.Function1 r27, S.q r28, l.C0418D r29, l.C0419E r30, kotlin.jvm.functions.Function2 r31, O.o r32, G.C0113p r33, int r34) {
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r0 = r33
            r14 = r34
            java.lang.String r8 = "map"
            java.lang.String r9 = "<this>"
            r12 = -891967166(0xffffffffcad5a942, float:-7001249.0)
            r0.W(r12)
            r12 = r14 & 6
            r13 = 4
            if (r12 != 0) goto L2c
            boolean r12 = r0.f(r1)
            if (r12 == 0) goto L29
            r12 = r13
            goto L2a
        L29:
            r12 = 2
        L2a:
            r12 = r12 | r14
            goto L2d
        L2c:
            r12 = r14
        L2d:
            r15 = r14 & 48
            if (r15 != 0) goto L3d
            boolean r15 = r0.h(r2)
            if (r15 == 0) goto L3a
            r15 = 32
            goto L3c
        L3a:
            r15 = 16
        L3c:
            r12 = r12 | r15
        L3d:
            r15 = r14 & 384(0x180, float:5.38E-43)
            if (r15 != 0) goto L4d
            boolean r15 = r0.f(r3)
            if (r15 == 0) goto L4a
            r15 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r15 = 128(0x80, float:1.8E-43)
        L4c:
            r12 = r12 | r15
        L4d:
            r15 = r14 & 3072(0xc00, float:4.305E-42)
            if (r15 != 0) goto L5d
            boolean r15 = r0.f(r4)
            if (r15 == 0) goto L5a
            r15 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r15 = 1024(0x400, float:1.435E-42)
        L5c:
            r12 = r12 | r15
        L5d:
            r15 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L6d
            boolean r15 = r0.f(r5)
            if (r15 == 0) goto L6a
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r15 = 8192(0x2000, float:1.148E-41)
        L6c:
            r12 = r12 | r15
        L6d:
            r15 = 196608(0x30000, float:2.75506E-40)
            r15 = r15 & r14
            if (r15 != 0) goto L7e
            boolean r15 = r0.h(r6)
            if (r15 == 0) goto L7b
            r15 = 131072(0x20000, float:1.83671E-40)
            goto L7d
        L7b:
            r15 = 65536(0x10000, float:9.1835E-41)
        L7d:
            r12 = r12 | r15
        L7e:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 | r15
            r15 = 12582912(0xc00000, float:1.7632415E-38)
            r15 = r15 & r14
            if (r15 != 0) goto L92
            boolean r15 = r0.h(r7)
            if (r15 == 0) goto L8f
            r15 = 8388608(0x800000, float:1.1754944E-38)
            goto L91
        L8f:
            r15 = 4194304(0x400000, float:5.877472E-39)
        L91:
            r12 = r12 | r15
        L92:
            r15 = r12
            r12 = 4793491(0x492493, float:6.717112E-39)
            r12 = r12 & r15
            r11 = 4793490(0x492492, float:6.71711E-39)
            if (r12 != r11) goto La9
            boolean r11 = r33.B()
            if (r11 != 0) goto La3
            goto La9
        La3:
            r33.P()
        La6:
            r6 = r5
            goto L4e2
        La9:
            G.j0 r11 = r1.f4829d
            java.lang.Object r12 = r11.getValue()
            java.lang.Object r12 = r2.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r10 = 0
            if (r12 != 0) goto Le3
            java.lang.Object r12 = r26.c()
            java.lang.Object r12 = r2.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto Le3
            boolean r12 = r26.g()
            if (r12 != 0) goto Le3
            boolean r12 = r26.d()
            if (r12 == 0) goto Ld9
            goto Le3
        Ld9:
            r8 = 1790262234(0x6ab53bda, float:1.0954911E26)
            r0.U(r8)
            r0.p(r10)
            goto La6
        Le3:
            r12 = 1787977937(0x6a9260d1, float:8.848019E25)
            r0.U(r12)
            r12 = r15 & 14
            r16 = r12 | 48
            r10 = r16 & 14
            r14 = r10 ^ 6
            if (r14 <= r13) goto Lf9
            boolean r14 = r0.f(r1)
            if (r14 != 0) goto Lfd
        Lf9:
            r14 = r16 & 6
            if (r14 != r13) goto Lff
        Lfd:
            r14 = 1
            goto L100
        Lff:
            r14 = 0
        L100:
            java.lang.Object r7 = r33.K()
            G.W r13 = G.C0105l.f1474a
            if (r14 != 0) goto L10a
            if (r7 != r13) goto L111
        L10a:
            java.lang.Object r7 = r26.c()
            r0.e0(r7)
        L111:
            boolean r14 = r26.g()
            if (r14 == 0) goto L11b
            java.lang.Object r7 = r26.c()
        L11b:
            r14 = -466616829(0xffffffffe42ffe03, float:-1.2985935E22)
            r0.U(r14)
            l.u r7 = b(r1, r2, r7, r0)
            r14 = 0
            r0.p(r14)
            java.lang.Object r11 = r11.getValue()
            r14 = -466616829(0xffffffffe42ffe03, float:-1.2985935E22)
            r0.U(r14)
            l.u r11 = b(r1, r2, r11, r0)
            r14 = 0
            r0.p(r14)
            r10 = r10 | 3072(0xc00, float:4.305E-42)
            int r14 = m.l0.f4851a
            r14 = r10 & 14
            r14 = r14 ^ 6
            r2 = 4
            if (r14 <= r2) goto L14c
            boolean r17 = r0.f(r1)
            if (r17 != 0) goto L14f
        L14c:
            r18 = r15
            goto L152
        L14f:
            r18 = r15
            goto L156
        L152:
            r15 = r10 & 6
            if (r15 != r2) goto L158
        L156:
            r2 = 1
            goto L159
        L158:
            r2 = 0
        L159:
            java.lang.Object r15 = r33.K()
            if (r2 != 0) goto L161
            if (r15 != r13) goto L181
        L161:
            m.h0 r15 = new m.h0
            m.L r2 = new m.L
            r2.<init>(r7)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = r1.f4828c
            r3.append(r5)
            java.lang.String r5 = " > EnterExitTransition"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r15.<init>(r2, r1, r3)
            r0.e0(r15)
        L181:
            r2 = r15
            m.h0 r2 = (m.h0) r2
            r3 = 4
            if (r14 <= r3) goto L18d
            boolean r5 = r0.f(r1)
            if (r5 != 0) goto L191
        L18d:
            r5 = r10 & 6
            if (r5 != r3) goto L193
        L191:
            r3 = 1
            goto L194
        L193:
            r3 = 0
        L194:
            boolean r5 = r0.f(r2)
            r3 = r3 | r5
            java.lang.Object r5 = r33.K()
            if (r3 != 0) goto L1a1
            if (r5 != r13) goto L1ab
        L1a1:
            A.y r5 = new A.y
            r3 = 16
            r5.<init>(r1, r3, r2)
            r0.e0(r5)
        L1ab:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            G.C0089d.d(r2, r5, r0)
            boolean r3 = r26.g()
            if (r3 == 0) goto L1ba
            r2.k(r7, r11)
            goto L1c4
        L1ba:
            r2.l(r11)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            G.j0 r5 = r2.f4836k
            r5.setValue(r3)
        L1c4:
            G.c0 r3 = G.C0089d.M(r6, r0)
            java.lang.Object r5 = r2.c()
            G.j0 r7 = r2.f4829d
            java.lang.Object r10 = r7.getValue()
            java.lang.Object r5 = r6.invoke(r5, r10)
            boolean r10 = r0.f(r2)
            boolean r11 = r0.f(r3)
            r10 = r10 | r11
            java.lang.Object r11 = r33.K()
            r14 = 0
            if (r10 != 0) goto L1e8
            if (r11 != r13) goto L1f0
        L1e8:
            l.p r11 = new l.p
            r11.<init>(r2, r3, r14)
            r0.e0(r11)
        L1f0:
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r3 = r33.K()
            G.W r10 = G.W.f1429i
            if (r3 != r13) goto L201
            G.j0 r3 = G.C0089d.J(r5, r10)
            r0.e0(r3)
        L201:
            G.c0 r3 = (G.InterfaceC0088c0) r3
            r1.m r5 = r1.C0871m.f7018a
            boolean r15 = r0.h(r11)
            java.lang.Object r14 = r33.K()
            if (r15 != 0) goto L211
            if (r14 != r13) goto L21a
        L211:
            G.O0 r14 = new G.O0
            r15 = 0
            r14.<init>(r11, r3, r15)
            r0.e0(r14)
        L21a:
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            G.C0089d.e(r0, r5, r14)
            java.lang.Object r5 = r2.c()
            l.u r11 = l.u.f4604f
            if (r5 != r11) goto L24d
            java.lang.Object r5 = r7.getValue()
            if (r5 != r11) goto L24d
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L23a
            goto L24d
        L23a:
            r2 = 1790256282(0x6ab5249a, float:1.0949421E26)
            r0.U(r2)
            r2 = 0
            r0.p(r2)
            r3 = r28
            r6 = r30
            r7 = r32
            r15 = 0
            goto L4df
        L24d:
            r3 = 1788869559(0x6a9ffbb7, float:9.670395E25)
            r0.U(r3)
            r3 = 4
            if (r12 != r3) goto L258
            r3 = 1
            goto L259
        L258:
            r3 = 0
        L259:
            java.lang.Object r5 = r33.K()
            if (r3 != 0) goto L261
            if (r5 != r13) goto L269
        L261:
            l.r r5 = new l.r
            r5.<init>()
            r0.e0(r5)
        L269:
            l.r r5 = (l.r) r5
            y.s r3 = l.z.f4618a
            l.x r3 = l.x.f4615e
            boolean r11 = r0.f(r2)
            java.lang.Object r12 = r33.K()
            if (r11 != 0) goto L27b
            if (r12 != r13) goto L282
        L27b:
            G.j0 r12 = G.C0089d.J(r4, r10)
            r0.e0(r12)
        L282:
            G.c0 r12 = (G.InterfaceC0088c0) r12
            java.lang.Object r11 = r2.c()
            java.lang.Object r14 = r7.getValue()
            l.u r15 = l.u.f4603e
            if (r11 != r14) goto L2a6
            java.lang.Object r11 = r2.c()
            if (r11 != r15) goto L2a6
            boolean r11 = r2.g()
            if (r11 == 0) goto L2a0
            r12.setValue(r4)
            goto L2ea
        L2a0:
            l.D r11 = l.C0418D.f4533b
            r12.setValue(r11)
            goto L2ea
        L2a6:
            java.lang.Object r11 = r7.getValue()
            if (r11 != r15) goto L2ea
            java.lang.Object r11 = r12.getValue()
            l.D r11 = (l.C0418D) r11
            r11.getClass()
            r21 = 0
            l.D r14 = new l.D
            l.L r1 = new l.L
            l.L r6 = r4.f4534a
            l.L r11 = r11.f4534a
            l.F r4 = r6.f4549a
            if (r4 != 0) goto L2c5
            l.F r4 = r11.f4549a
        L2c5:
            r20 = r4
            java.util.Map r4 = r11.f4551c
            D1.i.e(r4, r9)
            java.util.Map r6 = r6.f4551c
            D1.i.e(r6, r8)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>(r4)
            r11.putAll(r6)
            r24 = 16
            r22 = 0
            r19 = r1
            r23 = r11
            r19.<init>(r20, r21, r22, r23, r24)
            r14.<init>(r1)
            r12.setValue(r14)
        L2ea:
            java.lang.Object r1 = r12.getValue()
            l.D r1 = (l.C0418D) r1
            boolean r4 = r0.f(r2)
            java.lang.Object r6 = r33.K()
            if (r4 != 0) goto L2fc
            if (r6 != r13) goto L2ff
        L2fc:
            r6 = r30
            goto L303
        L2ff:
            r4 = r6
            r6 = r30
            goto L30a
        L303:
            G.j0 r4 = G.C0089d.J(r6, r10)
            r0.e0(r4)
        L30a:
            G.c0 r4 = (G.InterfaceC0088c0) r4
            java.lang.Object r10 = r2.c()
            java.lang.Object r11 = r7.getValue()
            if (r10 != r11) goto L32c
            java.lang.Object r10 = r2.c()
            if (r10 != r15) goto L32c
            boolean r7 = r2.g()
            if (r7 == 0) goto L326
            r4.setValue(r6)
            goto L371
        L326:
            l.E r7 = l.C0419E.f4535b
            r4.setValue(r7)
            goto L371
        L32c:
            java.lang.Object r7 = r7.getValue()
            if (r7 == r15) goto L371
            java.lang.Object r7 = r4.getValue()
            l.E r7 = (l.C0419E) r7
            r7.getClass()
            l.E r10 = new l.E
            l.L r11 = new l.L
            l.L r12 = r6.f4537a
            l.L r7 = r7.f4537a
            l.F r14 = r12.f4549a
            if (r14 != 0) goto L349
            l.F r14 = r7.f4549a
        L349:
            boolean r15 = r12.f4550b
            if (r15 != 0) goto L354
            boolean r15 = r7.f4550b
            if (r15 == 0) goto L352
            goto L354
        L352:
            r15 = 0
            goto L355
        L354:
            r15 = 1
        L355:
            java.util.Map r7 = r7.f4551c
            D1.i.e(r7, r9)
            java.util.Map r9 = r12.f4551c
            D1.i.e(r9, r8)
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>(r7)
            r8.putAll(r9)
            r7 = 0
            r11.<init>(r14, r7, r15, r8)
            r10.<init>(r11)
            r4.setValue(r10)
        L371:
            java.lang.Object r4 = r4.getValue()
            l.E r4 = (l.C0419E) r4
            l.L r7 = r1.f4534a
            l.L r8 = r4.f4537a
            r9 = -821278096(0xffffffffcf0c4a70, float:-2.3536886E9)
            r0.U(r9)
            r10 = 0
            r0.p(r10)
            r9 = -821099041(0xffffffffcf0f05df, float:-2.3995267E9)
            r0.U(r9)
            r0.p(r10)
            r9 = -820883777(0xffffffffcf124ebf, float:-2.4546342E9)
            r0.U(r9)
            r0.p(r10)
            l.F r7 = r7.f4549a
            if (r7 != 0) goto L3a2
            l.F r7 = r8.f4549a
            if (r7 == 0) goto L3a0
            goto L3a2
        L3a0:
            r7 = r10
            goto L3a3
        L3a2:
            r7 = 1
        L3a3:
            if (r7 == 0) goto L3cc
            r7 = -675389204(0xffffffffd7be60ec, float:-4.1864697E14)
            r0.U(r7)
            y.s r9 = m.n0.f4862a
            java.lang.Object r7 = r33.K()
            if (r7 != r13) goto L3b8
            java.lang.String r7 = "Built-in alpha"
            r0.e0(r7)
        L3b8:
            java.lang.String r7 = (java.lang.String) r7
            r12 = 384(0x180, float:5.38E-43)
            r14 = 0
            r8 = r2
            r15 = r10
            r10 = r7
            r11 = r33
            r7 = r13
            r13 = r14
            m.a0 r8 = m.l0.a(r8, r9, r10, r11, r12, r13)
            r0.p(r15)
            goto L3d8
        L3cc:
            r15 = r10
            r7 = r13
            r8 = -675252433(0xffffffffd7c0772f, float:-4.2323624E14)
            r0.U(r8)
            r0.p(r15)
            r8 = 0
        L3d8:
            r9 = -675057009(0xffffffffd7c3728f, float:-4.297936E14)
            r0.U(r9)
            r0.p(r15)
            r9 = -674835793(0xffffffffd7c6d2af, float:-4.3721636E14)
            r0.U(r9)
            r0.p(r15)
            boolean r9 = r0.h(r8)
            boolean r10 = r0.f(r1)
            r9 = r9 | r10
            boolean r10 = r0.f(r4)
            r9 = r9 | r10
            r10 = 0
            boolean r11 = r0.h(r10)
            r9 = r9 | r11
            boolean r11 = r0.f(r2)
            r9 = r9 | r11
            boolean r11 = r0.h(r10)
            r9 = r9 | r11
            java.lang.Object r11 = r33.K()
            if (r9 != 0) goto L410
            if (r11 != r7) goto L426
        L410:
            l.v r11 = new l.v
            r19 = r11
            r20 = r8
            r21 = r10
            r22 = r2
            r23 = r1
            r24 = r4
            r25 = r10
            r19.<init>(r20, r21, r22, r23, r24, r25)
            r0.e0(r11)
        L426:
            r24 = r11
            l.v r24 = (l.v) r24
            S.n r8 = S.n.f2860a
            r9 = 1
            boolean r10 = r0.g(r9)
            boolean r9 = r0.f(r3)
            r9 = r9 | r10
            java.lang.Object r10 = r33.K()
            if (r9 != 0) goto L441
            if (r10 != r7) goto L43f
            goto L441
        L43f:
            r9 = 1
            goto L44a
        L441:
            l.y r10 = new l.y
            r9 = 1
            r10.<init>(r3, r9)
            r0.e0(r10)
        L44a:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            S.q r10 = androidx.compose.ui.graphics.a.a(r10)
            androidx.compose.animation.EnterExitTransitionElement r11 = new androidx.compose.animation.EnterExitTransitionElement
            r19 = r11
            r20 = r2
            r21 = r1
            r22 = r4
            r23 = r3
            r19.<init>(r20, r21, r22, r23, r24)
            S.q r1 = r10.i(r11)
            r2 = 1581766416(0x5e47d710, float:3.599999E18)
            r0.U(r2)
            r0.p(r15)
            S.q r1 = r1.i(r8)
            r3 = r28
            S.q r1 = r3.i(r1)
            java.lang.Object r2 = r33.K()
            if (r2 != r7) goto L484
            l.n r2 = new l.n
            r2.<init>(r5)
            r0.e0(r2)
        L484:
            l.n r2 = (l.C0440n) r2
            int r4 = r0.f1510P
            G.n0 r7 = r33.m()
            S.q r1 = S.a.d(r0, r1)
            q0.i r8 = q0.InterfaceC0758j.f6322c
            r8.getClass()
            q0.n r8 = q0.C0757i.f6317b
            r33.Y()
            boolean r10 = r0.f1509O
            if (r10 == 0) goto L4a2
            r0.l(r8)
            goto L4a5
        L4a2:
            r33.h0()
        L4a5:
            q0.h r8 = q0.C0757i.f6320e
            G.C0089d.Q(r0, r2, r8)
            q0.h r2 = q0.C0757i.f6319d
            G.C0089d.Q(r0, r7, r2)
            q0.h r2 = q0.C0757i.f6321f
            boolean r7 = r0.f1509O
            if (r7 != 0) goto L4c3
            java.lang.Object r7 = r33.K()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r7 = D1.i.a(r7, r8)
            if (r7 != 0) goto L4c6
        L4c3:
            A.AbstractC0016m.k(r4, r0, r4, r2)
        L4c6:
            q0.h r2 = q0.C0757i.f6318c
            G.C0089d.Q(r0, r1, r2)
            int r1 = r18 >> 18
            r1 = r1 & 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7 = r32
            r2 = r9
            r7.invoke(r5, r0, r1)
            r0.p(r2)
            r0.p(r15)
        L4df:
            r0.p(r15)
        L4e2:
            G.s0 r10 = r33.t()
            if (r10 == 0) goto L501
            O.k r11 = new O.k
            r9 = 2
            r0 = r11
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f1552d = r11
        L501:
            return
    }

    public static final l.u b(m.h0 r6, kotlin.jvm.functions.Function1 r7, java.lang.Object r8, G.C0113p r9) {
            r0 = 0
            r1 = -902048200(0xffffffffca3bd638, float:-3077518.0)
            r2 = 0
            r9.Q(r1, r2, r6, r0)
            boolean r0 = r6.g()
            l.u r1 = l.u.f4602d
            l.u r3 = l.u.f4604f
            l.u r4 = l.u.f4603e
            if (r0 == 0) goto L3d
            r0 = 2101296683(0x7d3f3e2b, float:1.5887834E37)
            r9.U(r0)
            r9.p(r2)
            java.lang.Object r8 = r7.invoke(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L2b
            r1 = r4
            goto L8b
        L2b:
            java.lang.Object r6 = r6.c()
            java.lang.Object r6 = r7.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L8b
            r1 = r3
            goto L8b
        L3d:
            r0 = 2101530516(0x7d42cf94, float:1.6184252E37)
            r9.U(r0)
            java.lang.Object r0 = r9.K()
            G.W r5 = G.C0105l.f1474a
            if (r0 != r5) goto L56
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.W r5 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r5)
            r9.e0(r0)
        L56:
            G.c0 r0 = (G.InterfaceC0088c0) r0
            java.lang.Object r6 = r6.c()
            java.lang.Object r6 = r7.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L6d
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r0.setValue(r6)
        L6d:
            java.lang.Object r6 = r7.invoke(r8)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L7b
            r1 = r4
            goto L88
        L7b:
            java.lang.Object r6 = r0.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L88
            r1 = r3
        L88:
            r9.p(r2)
        L8b:
            r9.p(r2)
            return r1
    }
}
