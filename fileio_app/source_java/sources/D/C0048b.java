package D;
/* renamed from: D.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0048b extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f641e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f642f;

    public /* synthetic */ C0048b(kotlin.jvm.functions.Function2 r1, int r2) {
            r0 = this;
            r0.f641e = r2
            r0.f642f = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r6.f641e
            switch(r0) {
                case 0: goto L1c1;
                case 1: goto L11e;
                case 2: goto La4;
                case 3: goto L2a;
                default: goto L5;
            }
        L5:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L1d
            boolean r8 = r7.B()
            if (r8 != 0) goto L19
            goto L1d
        L19:
            r7.P()
            goto L27
        L1d:
            r8 = 0
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            kotlin.jvm.functions.Function2 r0 = r6.f642f
            r0.invoke(r7, r8)
        L27:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        L2a:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L42
            boolean r8 = r7.B()
            if (r8 != 0) goto L3e
            goto L42
        L3e:
            r7.P()
            goto La1
        L42:
            float r8 = F.f.f1060e
            S.q r8 = androidx.compose.foundation.layout.b.d(r8)
            S.i r0 = S.b.f2833d
            r1 = 0
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r7.f1510P
            G.n0 r3 = r7.m()
            S.q r8 = S.a.d(r7, r8)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r7.Y()
            boolean r5 = r7.f1509O
            if (r5 == 0) goto L6b
            r7.l(r4)
            goto L6e
        L6b:
            r7.h0()
        L6e:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r7, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r7, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r7.f1509O
            if (r3 != 0) goto L8c
            java.lang.Object r3 = r7.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L8f
        L8c:
            A.AbstractC0016m.k(r2, r7, r2, r0)
        L8f:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r7, r8, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = r6.f642f
            r0.invoke(r7, r8)
            r8 = 1
            r7.p(r8)
        La1:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        La4:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto Lbc
            boolean r8 = r7.B()
            if (r8 != 0) goto Lb8
            goto Lbc
        Lb8:
            r7.P()
            goto L11b
        Lbc:
            float r8 = F.f.f1059d
            S.q r8 = androidx.compose.foundation.layout.b.d(r8)
            S.i r0 = S.b.f2833d
            r1 = 0
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r7.f1510P
            G.n0 r3 = r7.m()
            S.q r8 = S.a.d(r7, r8)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r7.Y()
            boolean r5 = r7.f1509O
            if (r5 == 0) goto Le5
            r7.l(r4)
            goto Le8
        Le5:
            r7.h0()
        Le8:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r7, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r7, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r7.f1509O
            if (r3 != 0) goto L106
            java.lang.Object r3 = r7.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L109
        L106:
            A.AbstractC0016m.k(r2, r7, r2, r0)
        L109:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r7, r8, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = r6.f642f
            r0.invoke(r7, r8)
            r8 = 1
            r7.p(r8)
        L11b:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        L11e:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L137
            boolean r8 = r7.B()
            if (r8 != 0) goto L132
            goto L137
        L132:
            r7.P()
            goto L1b6
        L137:
            r8 = 1065353216(0x3f800000, float:1.0)
            double r0 = (double) r8
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b9
            androidx.compose.foundation.layout.LayoutWeightElement r0 = new androidx.compose.foundation.layout.LayoutWeightElement
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r8 = a.AbstractC0220a.r(r8, r1)
            r1 = 0
            r0.<init>(r8, r1)
            r.H r8 = D.AbstractC0064n.f772h
            S.q r8 = androidx.compose.foundation.layout.b.h(r0, r8)
            S.g r0 = S.b.f2845p
            androidx.compose.foundation.layout.HorizontalAlignElement r2 = new androidx.compose.foundation.layout.HorizontalAlignElement
            r2.<init>(r0)
            S.q r8 = r8.i(r2)
            S.i r0 = S.b.f2833d
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r7.f1510P
            G.n0 r3 = r7.m()
            S.q r8 = S.a.d(r7, r8)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r7.Y()
            boolean r5 = r7.f1509O
            if (r5 == 0) goto L180
            r7.l(r4)
            goto L183
        L180:
            r7.h0()
        L183:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r7, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r7, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r7.f1509O
            if (r3 != 0) goto L1a1
            java.lang.Object r3 = r7.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L1a4
        L1a1:
            A.AbstractC0016m.k(r2, r7, r2, r0)
        L1a4:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r7, r8, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = r6.f642f
            r0.invoke(r7, r8)
            r8 = 1
            r7.p(r8)
        L1b6:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        L1b9:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "invalid weight 1.0; must be greater than zero"
            r7.<init>(r8)
            throw r7
        L1c1:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L1d9
            boolean r8 = r7.B()
            if (r8 != 0) goto L1d5
            goto L1d9
        L1d5:
            r7.P()
            goto L245
        L1d9:
            S.n r8 = S.n.f2860a
            r.H r0 = D.AbstractC0064n.f770f
            S.q r8 = androidx.compose.foundation.layout.b.h(r8, r0)
            S.g r0 = S.b.f2846q
            androidx.compose.foundation.layout.HorizontalAlignElement r1 = new androidx.compose.foundation.layout.HorizontalAlignElement
            r1.<init>(r0)
            S.q r8 = r8.i(r1)
            S.i r0 = S.b.f2833d
            r1 = 0
            o0.E r0 = r.AbstractC0798n.e(r0, r1)
            int r2 = r7.f1510P
            G.n0 r3 = r7.m()
            S.q r8 = S.a.d(r7, r8)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r7.Y()
            boolean r5 = r7.f1509O
            if (r5 == 0) goto L20f
            r7.l(r4)
            goto L212
        L20f:
            r7.h0()
        L212:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r7, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r7, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r7.f1509O
            if (r3 != 0) goto L230
            java.lang.Object r3 = r7.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L233
        L230:
            A.AbstractC0016m.k(r2, r7, r2, r0)
        L233:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r7, r8, r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            kotlin.jvm.functions.Function2 r0 = r6.f642f
            r0.invoke(r7, r8)
            r8 = 1
            r7.p(r8)
        L245:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }
}
