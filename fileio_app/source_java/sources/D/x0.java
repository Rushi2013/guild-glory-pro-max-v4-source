package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x0 extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ S.q f885e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Z.O f886f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f887g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ float f888h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ float f889i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O.o f890j;

    public x0(S.q r1, Z.O r2, long r3, float r5, float r6, O.o r7) {
            r0 = this;
            r0.f885e = r1
            r0.f886f = r2
            r0.f887g = r3
            r0.f888h = r5
            r0.f889i = r6
            r0.f890j = r7
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r10 = r10 & 3
            r1.m r0 = r1.C0871m.f7018a
            r1 = 2
            if (r10 != r1) goto L1b
            boolean r10 = r9.B()
            if (r10 != 0) goto L16
            goto L1b
        L16:
            r9.P()
            goto La9
        L1b:
            long r2 = r8.f887g
            float r10 = r8.f888h
            long r2 = D.z0.c(r2, r10, r9)
            G.T0 r10 = r0.AbstractC0833m0.f6831f
            java.lang.Object r10 = r9.k(r10)
            float r4 = r8.f889i
            L0.b r10 = (L0.b) r10
            float r10 = r10.H(r4)
            Z.O r4 = r8.f886f
            S.q r5 = r8.f885e
            S.q r10 = D.z0.b(r5, r4, r2, r10)
            D.y r2 = D.C0074y.f893h
            java.util.concurrent.atomic.AtomicInteger r3 = x0.j.f7828a
            androidx.compose.ui.semantics.AppendedSemanticsElement r3 = new androidx.compose.ui.semantics.AppendedSemanticsElement
            r4 = 0
            r3.<init>(r2, r4)
            S.q r10 = r10.i(r3)
            D.w0 r2 = new D.w0
            r3 = 0
            r2.<init>(r1, r3)
            S.q r10 = k0.w.a(r10, r0, r2)
            S.i r1 = S.b.f2833d
            r2 = 1
            o0.E r1 = r.AbstractC0798n.e(r1, r2)
            int r3 = r9.f1510P
            G.n0 r5 = r9.m()
            S.q r10 = S.a.d(r9, r10)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r9.Y()
            boolean r7 = r9.f1509O
            if (r7 == 0) goto L74
            r9.l(r6)
            goto L77
        L74:
            r9.h0()
        L77:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r1, r6)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r5, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r5 = r9.f1509O
            if (r5 != 0) goto L95
            java.lang.Object r5 = r9.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r5 = D1.i.a(r5, r6)
            if (r5 != 0) goto L98
        L95:
            A.AbstractC0016m.k(r3, r9, r3, r1)
        L98:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r10, r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            O.o r1 = r8.f890j
            r1.invoke(r9, r10)
            r9.p(r2)
        La9:
            return r0
    }
}
