package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class X implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5399d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5400e;

    public /* synthetic */ X(java.lang.String r1, int r2) {
            r0 = this;
            r0.f5399d = r2
            r0.f5400e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r58, java.lang.Object r59) {
            r57 = this;
            r0 = r57
            r1.m r1 = r1.C0871m.f7018a
            r2 = 1
            r3 = 2
            int r4 = r0.f5399d
            switch(r4) {
                case 0: goto L1b1;
                default: goto Lb;
            }
        Lb:
            r4 = r58
            G.p r4 = (G.C0113p) r4
            r5 = r59
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            if (r5 != r3) goto L27
            boolean r3 = r4.B()
            if (r3 != 0) goto L22
            goto L27
        L22:
            r4.P()
            goto L1b0
        L27:
            S.n r3 = S.n.f2860a
            r5 = 14
            float r5 = (float) r5
            androidx.compose.foundation.layout.FillElement r6 = androidx.compose.foundation.layout.b.f3476a
            S.q r5 = androidx.compose.foundation.layout.b.i(r6, r5)
            S.h r6 = S.b.f2843n
            r.b r7 = r.AbstractC0794j.f6502a
            r8 = 48
            r.M r6 = r.L.a(r7, r6, r4, r8)
            int r7 = r4.f1510P
            G.n0 r8 = r4.m()
            S.q r5 = S.a.d(r4, r5)
            q0.i r9 = q0.InterfaceC0758j.f6322c
            r9.getClass()
            q0.n r9 = q0.C0757i.f6317b
            r4.Y()
            boolean r10 = r4.f1509O
            if (r10 == 0) goto L58
            r4.l(r9)
            goto L5b
        L58:
            r4.h0()
        L5b:
            q0.h r9 = q0.C0757i.f6320e
            G.C0089d.Q(r4, r6, r9)
            q0.h r6 = q0.C0757i.f6319d
            G.C0089d.Q(r4, r8, r6)
            q0.h r6 = q0.C0757i.f6321f
            boolean r8 = r4.f1509O
            if (r8 != 0) goto L79
            java.lang.Object r8 = r4.K()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            boolean r8 = D1.i.a(r8, r9)
            if (r8 != 0) goto L7c
        L79:
            A.AbstractC0016m.k(r7, r4, r7, r6)
        L7c:
            q0.h r6 = q0.C0757i.f6318c
            G.C0089d.Q(r4, r5, r6)
            f0.e r5 = i0.c.f4212f
            r12 = 1065353216(0x3f800000, float:1.0)
            if (r5 == 0) goto L89
            goto L15c
        L89:
            f0.d r5 = new f0.d
            java.lang.String r6 = "Rounded.Warning"
            r5.<init>(r6)
            int r6 = f0.AbstractC0346y.f4164a
            Z.Q r6 = new Z.Q
            long r7 = Z.C0218t.f3283b
            r6.<init>(r7)
            G.R0 r7 = new G.R0
            r7.<init>(r2)
            r8 = 1083116093(0x408f0a3d, float:4.47)
            r9 = 1101529088(0x41a80000, float:21.0)
            r7.h(r8, r9)
            r8 = 1097921987(0x4170f5c3, float:15.06)
            r7.e(r8)
            r16 = 1075838976(0x40200000, float:2.5)
            r17 = -1076510065(0xffffffffbfd5c28f, float:-1.67)
            r14 = 1069883064(0x3fc51eb8, float:1.54)
            r15 = 0
            r18 = 1071476900(0x3fdd70a4, float:1.73)
            r19 = -1069547520(0xffffffffc0400000, float:-3.0)
            r13 = r7
            r13.c(r14, r15, r16, r17, r18, r19)
            r8 = 1096527380(0x415bae14, float:13.73)
            r9 = 1084206612(0x409fae14, float:4.99)
            r7.f(r8, r9)
            r16 = -1070847754(0xffffffffc02c28f6, float:-2.69)
            r17 = -1079362191(0xffffffffbfaa3d71, float:-1.33)
            r14 = -1085989192(0xffffffffbf451eb8, float:-0.77)
            r15 = -1079362191(0xffffffffbfaa3d71, float:-1.33)
            r18 = -1067618140(0xffffffffc05d70a4, float:-3.46)
            r19 = 0
            r13.c(r14, r15, r16, r17, r18, r19)
            r8 = 1076845609(0x402f5c29, float:2.74)
            r9 = 1099956224(0x41900000, float:18.0)
            r7.f(r8, r9)
            r16 = 1044549468(0x3e428f5c, float:0.19)
            r17 = 1077936128(0x40400000, float:3.0)
            r15 = 1068121457(0x3faa3d71, float:1.33)
            r18 = 1071476900(0x3fdd70a4, float:1.73)
            r19 = 1077936128(0x40400000, float:3.0)
            r13.c(r14, r15, r16, r17, r18, r19)
            r7.a()
            r8 = 1094713344(0x41400000, float:12.0)
            r10 = 1096810496(0x41600000, float:14.0)
            r7.h(r8, r10)
            r16 = -1082130432(0xffffffffbf800000, float:-1.0)
            r17 = -1092196762(0xffffffffbee66666, float:-0.45)
            r14 = -1089680179(0xffffffffbf0ccccd, float:-0.55)
            r15 = 0
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r13.c(r14, r15, r16, r17, r18, r19)
            r8 = -1073741824(0xffffffffc0000000, float:-2.0)
            r7.k(r8)
            r16 = 1055286886(0x3ee66666, float:0.45)
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r14 = 0
            r15 = -1089680179(0xffffffffbf0ccccd, float:-0.55)
            r18 = 1065353216(0x3f800000, float:1.0)
            r13.c(r14, r15, r16, r17, r18, r19)
            r10 = 1055286886(0x3ee66666, float:0.45)
            r7.i(r12, r10, r12, r12)
            r10 = 1073741824(0x40000000, float:2.0)
            r7.k(r10)
            r16 = -1092196762(0xffffffffbee66666, float:-0.45)
            r17 = 1065353216(0x3f800000, float:1.0)
            r15 = 1057803469(0x3f0ccccd, float:0.55)
            r18 = -1082130432(0xffffffffbf800000, float:-1.0)
            r19 = 1065353216(0x3f800000, float:1.0)
            r13.c(r14, r15, r16, r17, r18, r19)
            r7.a()
            r11 = 1095761920(0x41500000, float:13.0)
            r7.h(r11, r9)
            r7.e(r8)
            r7.k(r8)
            r7.e(r10)
            r7.k(r10)
            r7.a()
            java.util.ArrayList r7 = r7.f1414d
            f0.C0325d.a(r5, r7, r6)
            f0.e r5 = r5.b()
            i0.c.f4212f = r5
        L15c:
            long r30 = q1.AbstractC0781h.f6391m
            r6 = 20
            float r6 = (float) r6
            S.q r7 = androidx.compose.foundation.layout.b.o(r3, r6)
            r6 = 0
            r11 = 3504(0xdb0, float:4.91E-42)
            r8 = r30
            r10 = r4
            D.P.a(r5, r6, r7, r8, r10, r11)
            r3 = 10
            float r3 = (float) r3
            S.q r3 = androidx.compose.foundation.layout.b.t(r3)
            r.AbstractC0787c.a(r4, r3)
            r5 = 4623226492472524800(0x4029000000000000, double:12.5)
            long r9 = F1.a.N(r5)
            r3 = 17
            long r18 = F1.a.O(r3)
            S.q r6 = r.N.a(r12)
            r28 = 6
            r29 = 130032(0x1fbf0, float:1.82214E-40)
            java.lang.String r5 = r0.f5400e
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 3456(0xd80, float:4.843E-42)
            r7 = r30
            r26 = r4
            D.C0.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r4.p(r2)
        L1b0:
            return r1
        L1b1:
            r53 = r58
            G.p r53 = (G.C0113p) r53
            r2 = r59
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            if (r2 != r3) goto L1cc
            boolean r2 = r53.B()
            if (r2 != 0) goto L1c8
            goto L1cc
        L1c8:
            r53.P()
            goto L202
        L1cc:
            long r34 = q1.AbstractC0781h.f6383e
            r2 = 4623789442425946112(0x402b000000000000, double:13.5)
            long r36 = F1.a.N(r2)
            r2 = 19
            long r45 = F1.a.O(r2)
            r52 = 0
            r54 = 3456(0xd80, float:4.843E-42)
            java.lang.String r2 = r0.f5400e
            r32 = r2
            r33 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r43 = 0
            r44 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r55 = 6
            r56 = 130034(0x1fbf2, float:1.82216E-40)
            D.C0.b(r32, r33, r34, r36, r38, r39, r40, r41, r43, r44, r45, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56)
        L202:
            return r1
    }
}
