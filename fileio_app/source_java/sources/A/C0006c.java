package A;
/* renamed from: A.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0006c extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f112e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f113f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.q f114g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A.InterfaceC0018o f115h;

    public C0006c(long r1, boolean r3, S.q r4, A.InterfaceC0018o r5) {
            r0 = this;
            r0.f112e = r1
            r0.f113f = r3
            r0.f114g = r4
            r0.f115h = r5
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
            r13 = this;
            G.p r14 = (G.C0113p) r14
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            r15 = r15 & 3
            r0 = 2
            if (r15 != r0) goto L19
            boolean r15 = r14.B()
            if (r15 != 0) goto L14
            goto L19
        L14:
            r14.P()
            goto Leb
        L19:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r2 = r13.f112e
            int r15 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            G.W r0 = G.C0105l.f1474a
            A.o r1 = r13.f115h
            boolean r4 = r13.f113f
            r5 = 0
            if (r15 == 0) goto Lc6
            r15 = -837727128(0xffffffffce114c68, float:-6.094259E8)
            r14.U(r15)
            if (r4 == 0) goto L36
            r.b r15 = r.AbstractC0787c.f6495b
            goto L38
        L36:
            r.b r15 = r.AbstractC0787c.f6494a
        L38:
            r6 = 32
            long r6 = r2 >> r6
            int r6 = (int) r6
            float r8 = java.lang.Float.intBitsToFloat(r6)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r2 = (int) r2
            float r9 = java.lang.Float.intBitsToFloat(r2)
            S.q r7 = r13.f114g
            r12 = 12
            r10 = 0
            r11 = 0
            S.q r2 = androidx.compose.foundation.layout.b.n(r7, r8, r9, r10, r11, r12)
            S.h r3 = S.b.f2842m
            r.M r15 = r.L.a(r15, r3, r14, r5)
            int r3 = r14.f1510P
            G.n0 r6 = r14.m()
            S.q r2 = S.a.d(r14, r2)
            q0.i r7 = q0.InterfaceC0758j.f6322c
            r7.getClass()
            q0.n r7 = q0.C0757i.f6317b
            r14.Y()
            boolean r8 = r14.f1509O
            if (r8 == 0) goto L78
            r14.l(r7)
            goto L7b
        L78:
            r14.h0()
        L7b:
            q0.h r7 = q0.C0757i.f6320e
            G.C0089d.Q(r14, r15, r7)
            q0.h r15 = q0.C0757i.f6319d
            G.C0089d.Q(r14, r6, r15)
            q0.h r15 = q0.C0757i.f6321f
            boolean r6 = r14.f1509O
            if (r6 != 0) goto L99
            java.lang.Object r6 = r14.K()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            boolean r6 = D1.i.a(r6, r7)
            if (r6 != 0) goto L9c
        L99:
            A.AbstractC0016m.k(r3, r14, r3, r15)
        L9c:
            q0.h r15 = q0.C0757i.f6318c
            G.C0089d.Q(r14, r2, r15)
            S.n r15 = S.n.f2860a
            boolean r2 = r14.h(r1)
            java.lang.Object r3 = r14.K()
            if (r2 != 0) goto Laf
            if (r3 != r0) goto Lb8
        Laf:
            A.b r3 = new A.b
            r0 = 0
            r3.<init>(r1, r0)
            r14.e0(r3)
        Lb8:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r0 = 6
            F1.a.e(r15, r3, r4, r14, r0)
            r15 = 1
            r14.p(r15)
            r14.p(r5)
            goto Leb
        Lc6:
            r15 = -836867312(0xffffffffce1e6b10, float:-6.6445414E8)
            r14.U(r15)
            boolean r15 = r14.h(r1)
            java.lang.Object r2 = r14.K()
            if (r15 != 0) goto Ld8
            if (r2 != r0) goto Le1
        Ld8:
            A.b r2 = new A.b
            r15 = 1
            r2.<init>(r1, r15)
            r14.e0(r2)
        Le1:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            S.q r15 = r13.f114g
            F1.a.e(r15, r2, r4, r14, r5)
            r14.p(r5)
        Leb:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
