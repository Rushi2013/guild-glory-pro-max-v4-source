package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y0 extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ S.q f895e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Z.O f896f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f897g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ float f898h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f899i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ boolean f900j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f901k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ float f902l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ O.o f903m;

    public y0(S.q r1, Z.O r2, long r3, float r5, q.C0735i r6, boolean r7, kotlin.jvm.functions.Function0 r8, float r9, O.o r10) {
            r0 = this;
            r0.f895e = r1
            r0.f896f = r2
            r0.f897g = r3
            r0.f898h = r5
            r0.f899i = r6
            r0.f900j = r7
            r0.f901k = r8
            r0.f902l = r9
            r0.f903m = r10
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
            r11 = this;
            G.p r12 = (G.C0113p) r12
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            r13 = r13 & 3
            r0 = 2
            if (r13 != r0) goto L19
            boolean r13 = r12.B()
            if (r13 != 0) goto L14
            goto L19
        L14:
            r12.P()
            goto La9
        L19:
            G.T0 r13 = D.Q.f596a
            androidx.compose.material3.MinimumInteractiveModifier r13 = androidx.compose.material3.MinimumInteractiveModifier.f3522a
            S.q r0 = r11.f895e
            S.q r13 = r0.i(r13)
            long r0 = r11.f897g
            float r2 = r11.f898h
            long r0 = D.z0.c(r0, r2, r12)
            G.T0 r2 = r0.AbstractC0833m0.f6831f
            java.lang.Object r2 = r12.k(r2)
            float r3 = r11.f902l
            L0.b r2 = (L0.b) r2
            float r2 = r2.H(r3)
            Z.O r3 = r11.f896f
            S.q r4 = D.z0.b(r13, r3, r0, r2)
            r13 = 7
            r0 = 0
            n.J r6 = D.l0.a(r0, r13, r12, r0)
            r8 = 0
            r9 = 0
            q.i r5 = r11.f899i
            boolean r7 = r11.f900j
            kotlin.jvm.functions.Function0 r10 = r11.f901k
            S.q r13 = androidx.compose.foundation.a.d(r4, r5, r6, r7, r8, r9, r10)
            S.i r1 = S.b.f2833d
            r2 = 1
            o0.E r1 = r.AbstractC0798n.e(r1, r2)
            int r3 = r12.f1510P
            G.n0 r4 = r12.m()
            S.q r13 = S.a.d(r12, r13)
            q0.i r5 = q0.InterfaceC0758j.f6322c
            r5.getClass()
            q0.n r5 = q0.C0757i.f6317b
            r12.Y()
            boolean r6 = r12.f1509O
            if (r6 == 0) goto L74
            r12.l(r5)
            goto L77
        L74:
            r12.h0()
        L77:
            q0.h r5 = q0.C0757i.f6320e
            G.C0089d.Q(r12, r1, r5)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r12, r4, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r4 = r12.f1509O
            if (r4 != 0) goto L95
            java.lang.Object r4 = r12.K()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = D1.i.a(r4, r5)
            if (r4 != 0) goto L98
        L95:
            A.AbstractC0016m.k(r3, r12, r3, r1)
        L98:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r12, r13, r1)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            O.o r0 = r11.f903m
            r0.invoke(r12, r13)
            r12.p(r2)
        La9:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
