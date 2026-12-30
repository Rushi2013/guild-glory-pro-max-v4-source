package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l0 implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f5477d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f5478e;

    public l0(java.lang.String r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f5477d = r2
            r0.f5478e = r1
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r29, java.lang.Object r30) {
            r28 = this;
            r0 = r28
            r8 = r29
            G.p r8 = (G.C0113p) r8
            r1 = r30
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r8.B()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r8.P()
            goto Ldc
        L1f:
            S.n r1 = S.n.f2860a
            r2 = 12
            float r2 = (float) r2
            r3 = 8
            float r3 = (float) r3
            S.q r2 = androidx.compose.foundation.layout.b.j(r1, r2, r3)
            S.h r3 = S.b.f2843n
            r.b r4 = r.AbstractC0794j.f6502a
            r5 = 48
            r.M r3 = r.L.a(r4, r3, r8, r5)
            int r4 = r8.f1510P
            G.n0 r5 = r8.m()
            S.q r2 = S.a.d(r8, r2)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r8.Y()
            boolean r7 = r8.f1509O
            if (r7 == 0) goto L51
            r8.l(r6)
            goto L54
        L51:
            r8.h0()
        L54:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r8, r3, r6)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r8, r5, r3)
            q0.h r3 = q0.C0757i.f6321f
            boolean r5 = r8.f1509O
            if (r5 != 0) goto L72
            java.lang.Object r5 = r8.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = D1.i.a(r5, r6)
            if (r5 != 0) goto L75
        L72:
            A.AbstractC0016m.k(r4, r8, r4, r3)
        L75:
            q0.h r3 = q0.C0757i.f6318c
            G.C0089d.Q(r8, r2, r3)
            f0.e r2 = a.AbstractC0220a.B()
            r3 = 16
            float r3 = (float) r3
            S.q r3 = androidx.compose.foundation.layout.b.o(r1, r3)
            r7 = 432(0x1b0, float:6.05E-43)
            r4 = 0
            long r14 = r0.f5477d
            r1 = r2
            r2 = r4
            r4 = r14
            r6 = r8
            D.P.a(r1, r2, r3, r4, r6, r7)
            r1 = 5
            float r1 = (float) r1
            S.q r1 = androidx.compose.foundation.layout.b.t(r1)
            r.AbstractC0787c.a(r8, r1)
            r1 = 4622100592565682176(0x4025000000000000, double:10.5)
            long r5 = F1.a.N(r1)
            E0.l r22 = E0.l.f993i
            r1 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            long r10 = F1.a.N(r1)
            java.lang.String r1 = r0.f5478e
            r24 = 0
            r25 = 130898(0x1ff52, float:1.83427E-40)
            r2 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r13 = 0
            r3 = 0
            r26 = r14
            r14 = r3
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12782592(0xc30c00, float:1.7912227E-38)
            r3 = r26
            r29 = r8
            r8 = r22
            r22 = r29
            D.C0.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = 1
            r2 = r29
            r2.p(r1)
        Ldc:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
