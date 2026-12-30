package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f458e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f459f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f460g;

    public A(long r2, S.q r4) {
            r1 = this;
            r0 = 1
            r1.f458e = r0
            r1.f459f = r2
            r1.f460g = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    public A(long r2, r.H r4) {
            r1 = this;
            r0 = 0
            r1.f458e = r0
            O.o r0 = o1.AbstractC0594c.f5417a
            r1.f459f = r2
            r1.f460g = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
            r13 = this;
            r1.m r0 = r1.C0871m.f7018a
            r1 = 2
            java.lang.Object r2 = r13.f460g
            int r3 = r13.f458e
            switch(r3) {
                case 0: goto Lb9;
                default: goto La;
            }
        La:
            G.p r14 = (G.C0113p) r14
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            r15 = r15 & 3
            if (r15 != r1) goto L22
            boolean r15 = r14.B()
            if (r15 != 0) goto L1d
            goto L22
        L1d:
            r14.P()
            goto Lb8
        L22:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r5 = r13.f459f
            int r15 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            r1 = 0
            if (r15 == 0) goto Laa
            r15 = 1828881000(0x6d028268, float:2.524419E27)
            r14.U(r15)
            r15 = 32
            long r3 = r5 >> r15
            int r15 = (int) r3
            float r8 = java.lang.Float.intBitsToFloat(r15)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r15 = (int) r3
            float r9 = java.lang.Float.intBitsToFloat(r15)
            r7 = r2
            S.q r7 = (S.q) r7
            r12 = 12
            r10 = 0
            r11 = 0
            S.q r15 = androidx.compose.foundation.layout.b.n(r7, r8, r9, r10, r11, r12)
            S.i r2 = S.b.f2834e
            o0.E r2 = r.AbstractC0798n.e(r2, r1)
            int r3 = r14.f1510P
            G.n0 r4 = r14.m()
            S.q r15 = S.a.d(r14, r15)
            q0.i r5 = q0.InterfaceC0758j.f6322c
            r5.getClass()
            q0.n r5 = q0.C0757i.f6317b
            r14.Y()
            boolean r6 = r14.f1509O
            if (r6 == 0) goto L75
            r14.l(r5)
            goto L78
        L75:
            r14.h0()
        L78:
            q0.h r5 = q0.C0757i.f6320e
            G.C0089d.Q(r14, r2, r5)
            q0.h r2 = q0.C0757i.f6319d
            G.C0089d.Q(r14, r4, r2)
            q0.h r2 = q0.C0757i.f6321f
            boolean r4 = r14.f1509O
            if (r4 != 0) goto L96
            java.lang.Object r4 = r14.K()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = D1.i.a(r4, r5)
            if (r4 != 0) goto L99
        L96:
            A.AbstractC0016m.k(r3, r14, r3, r2)
        L99:
            q0.h r2 = q0.C0757i.f6318c
            G.C0089d.Q(r14, r15, r2)
            r15 = 0
            r2 = 1
            w.AbstractC0942d.b(r15, r14, r1, r2)
            r14.p(r2)
            r14.p(r1)
            goto Lb8
        Laa:
            r15 = 1829217412(0x6d07a484, float:2.6237102E27)
            r14.U(r15)
            S.q r2 = (S.q) r2
            w.AbstractC0942d.b(r2, r14, r1, r1)
            r14.p(r1)
        Lb8:
            return r0
        Lb9:
            r7 = r14
            G.p r7 = (G.C0113p) r7
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 3
            if (r14 != r1) goto Ld1
            boolean r14 = r7.B()
            if (r14 != 0) goto Lcd
            goto Ld1
        Lcd:
            r7.P()
            goto Lf2
        Ld1:
            G.T0 r14 = D.E0.f562a
            java.lang.Object r14 = r7.k(r14)
            D.D0 r14 = (D.D0) r14
            z0.G r5 = r14.f557m
            D.z r14 = new D.z
            O.o r15 = o1.AbstractC0594c.f5417a
            r.H r2 = (r.H) r2
            r14.<init>(r2)
            r15 = 1327513942(0x4f204156, float:2.6886364E9)
            O.o r6 = O.t.b(r15, r14, r7)
            r8 = 384(0x180, float:5.38E-43)
            long r3 = r13.f459f
            E.c.a(r3, r5, r6, r7, r8)
        Lf2:
            return r0
    }
}
