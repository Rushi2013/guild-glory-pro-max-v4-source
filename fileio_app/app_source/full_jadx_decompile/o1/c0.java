package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c0 implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5423d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5424e;

    public c0(int r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.<init>()
            r0.f5423d = r1
            r0.f5424e = r2
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            G.p r13 = (G.C0113p) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r0 = 3
            r14 = r14 & r0
            r1 = 2
            if (r14 != r1) goto L19
            boolean r14 = r13.B()
            if (r14 != 0) goto L14
            goto L19
        L14:
            r13.P()
            goto Lf4
        L19:
            r0.n r14 = r0.C0834n.f6859k
            r.X r1 = new r.X
            r1.<init>(r0)
            androidx.compose.foundation.layout.FillElement r0 = androidx.compose.foundation.layout.b.f3476a
            S.q r14 = S.a.b(r0, r14, r1)
            r0 = 9
            float r0 = (float) r0
            r1 = 0
            r7 = 1
            S.q r14 = androidx.compose.foundation.layout.b.k(r14, r1, r0, r7)
            S.h r0 = S.b.f2843n
            r.b r1 = r.AbstractC0794j.f6502a
            r2 = 48
            r.M r0 = r.L.a(r1, r0, r13, r2)
            int r1 = r13.f1510P
            G.n0 r2 = r13.m()
            S.q r14 = S.a.d(r13, r14)
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            r13.Y()
            boolean r4 = r13.f1509O
            if (r4 == 0) goto L55
            r13.l(r3)
            goto L58
        L55:
            r13.h0()
        L58:
            q0.h r3 = q0.C0757i.f6320e
            G.C0089d.Q(r13, r0, r3)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r13, r2, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r2 = r13.f1509O
            if (r2 != 0) goto L76
            java.lang.Object r2 = r13.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L79
        L76:
            A.AbstractC0016m.k(r1, r13, r1, r0)
        L79:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r13, r14, r0)
            f0.e r3 = F1.a.J()
            r14 = 0
            int r8 = r12.f5423d
            if (r8 != 0) goto L89
            r6 = r7
            goto L8a
        L89:
            r6 = r14
        L8a:
            r9 = 1065353216(0x3f800000, float:1.0)
            S.q r2 = r.N.a(r9)
            r0 = -1122346981(0xffffffffbd1a581b, float:-0.03768168)
            r13.U(r0)
            kotlin.jvm.functions.Function1 r10 = r12.f5424e
            boolean r0 = r13.f(r10)
            java.lang.Object r1 = r13.K()
            G.W r11 = G.C0105l.f1474a
            if (r0 != 0) goto La6
            if (r1 != r11) goto Laf
        La6:
            o1.b0 r1 = new o1.b0
            r0 = 0
            r1.<init>(r0, r10)
            r13.e0(r1)
        Laf:
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r13.p(r14)
            r0 = 6
            java.lang.String r4 = "Dashboard"
            r1 = r13
            Y.d.k(r0, r1, r2, r3, r4, r5, r6)
            f0.e r3 = F1.a.M()
            if (r8 != r7) goto Lc4
            r6 = r7
            goto Lc5
        Lc4:
            r6 = r14
        Lc5:
            S.q r2 = r.N.a(r9)
            r0 = -1122338821(0xffffffffbd1a77fb, float:-0.03771208)
            r13.U(r0)
            boolean r0 = r13.f(r10)
            java.lang.Object r1 = r13.K()
            if (r0 != 0) goto Ldb
            if (r1 != r11) goto Le4
        Ldb:
            o1.b0 r1 = new o1.b0
            r0 = 1
            r1.<init>(r0, r10)
            r13.e0(r1)
        Le4:
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r13.p(r14)
            r0 = 6
            java.lang.String r4 = "Accounts"
            r1 = r13
            Y.d.k(r0, r1, r2, r3, r4, r5, r6)
            r13.p(r7)
        Lf4:
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }
}
