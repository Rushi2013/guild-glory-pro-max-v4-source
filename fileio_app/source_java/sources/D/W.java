package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class W extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f611e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f612f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f613g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f614h;

    public /* synthetic */ W(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f611e = r4
            r0.f613g = r1
            r0.f614h = r2
            r0.f612f = r3
            r1 = 2
            r0.<init>(r1)
            return
    }

    public W(o.C0511c r2, S.q r3, A.C0027y r4) {
            r1 = this;
            r0 = 2
            r1.f611e = r0
            r1.f614h = r2
            r1.f613g = r3
            r1.f612f = r4
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f611e
            switch(r0) {
                case 0: goto L141;
                case 1: goto La4;
                case 2: goto L6b;
                case 3: goto L30;
                default: goto L5;
            }
        L5:
            G.p r8 = (G.C0113p) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L1d
            boolean r9 = r8.B()
            if (r9 != 0) goto L19
            goto L1d
        L19:
            r8.P()
            goto L2d
        L1d:
            java.lang.Object r9 = r7.f613g
            r0.w r9 = (r0.C0851w) r9
            java.lang.Object r0 = r7.f612f
            O.o r0 = (O.o) r0
            r1 = 0
            java.lang.Object r2 = r7.f614h
            r0.d0 r2 = (r0.C0815d0) r2
            r0.AbstractC0833m0.a(r9, r2, r0, r8, r1)
        L2d:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L30:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Number r9 = (java.lang.Number) r9
            r9.floatValue()
            java.lang.Object r9 = r7.f613g
            D1.q r9 = (D1.q) r9
            float r0 = r9.f940d
            float r8 = r8 - r0
            java.lang.Object r0 = r7.f614h
            p.u0 r0 = (p.C0673u0) r0
            float r8 = r0.c(r8)
            long r1 = r0.g(r8)
            java.lang.Object r8 = r7.f612f
            p.r0 r8 = (p.C0667r0) r8
            p.u0 r8 = r8.f5856a
            p.U r3 = r8.f5875h
            r4 = 1
            long r1 = p.C0673u0.a(r8, r3, r1, r4)
            float r8 = r0.f(r1)
            float r8 = r0.c(r8)
            float r0 = r9.f940d
            float r0 = r0 + r8
            r9.f940d = r0
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L6b:
            G.p r8 = (G.C0113p) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L83
            boolean r9 = r8.B()
            if (r9 != 0) goto L7f
            goto L83
        L7f:
            r8.P()
            goto La1
        L83:
            A.J r9 = new A.J
            java.lang.Object r0 = r7.f612f
            A.y r0 = (A.C0027y) r0
            java.lang.Object r1 = r7.f614h
            o.c r1 = (o.C0511c) r1
            r2 = 3
            r9.<init>(r0, r2, r1)
            r0 = 1156688164(0x44f1a924, float:1933.2856)
            O.o r9 = O.t.b(r0, r9, r8)
            java.lang.Object r0 = r7.f613g
            S.q r0 = (S.q) r0
            r2 = 384(0x180, float:5.38E-43)
            o.AbstractC0524p.a(r1, r0, r9, r8, r2)
        La1:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        La4:
            G.p r8 = (G.C0113p) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto Lbd
            boolean r9 = r8.B()
            if (r9 != 0) goto Lb8
            goto Lbd
        Lb8:
            r8.P()
            goto L13e
        Lbd:
            r9 = 1065353216(0x3f800000, float:1.0)
            S.q r0 = r.N.a(r9)
            java.lang.Object r9 = r7.f613g
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r6 = 0
            if (r9 == 0) goto Lce
            float r9 = D.Z.f632c
        Lcc:
            r1 = r9
            goto Ld0
        Lce:
            float r9 = (float) r6
            goto Lcc
        Ld0:
            java.lang.Object r9 = r7.f614h
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            if (r9 == 0) goto Lda
            float r9 = D.Z.f632c
        Ld8:
            r3 = r9
            goto Ldc
        Lda:
            float r9 = (float) r6
            goto Ld8
        Ldc:
            r4 = 0
            r5 = 10
            r2 = 0
            S.q r9 = androidx.compose.foundation.layout.b.m(r0, r1, r2, r3, r4, r5)
            S.i r0 = S.b.f2833d
            o0.E r0 = r.AbstractC0798n.e(r0, r6)
            int r1 = r8.f1510P
            G.n0 r2 = r8.m()
            S.q r9 = S.a.d(r8, r9)
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            r8.Y()
            boolean r4 = r8.f1509O
            if (r4 == 0) goto L106
            r8.l(r3)
            goto L109
        L106:
            r8.h0()
        L109:
            q0.h r3 = q0.C0757i.f6320e
            G.C0089d.Q(r8, r0, r3)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r8, r2, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r2 = r8.f1509O
            if (r2 != 0) goto L127
            java.lang.Object r2 = r8.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L12a
        L127:
            A.AbstractC0016m.k(r1, r8, r1, r0)
        L12a:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r8, r9, r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            java.lang.Object r0 = r7.f612f
            O.o r0 = (O.o) r0
            r0.invoke(r8, r9)
            r9 = 1
            r8.p(r9)
        L13e:
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L141:
            G.p r8 = (G.C0113p) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L159
            boolean r9 = r8.B()
            if (r9 != 0) goto L155
            goto L159
        L155:
            r8.P()
            goto L1d0
        L159:
            float r9 = D.Z.f633d
            java.lang.Object r0 = r7.f613g
            S.q r0 = (S.q) r0
            r1 = 0
            r2 = 1
            S.q r9 = androidx.compose.foundation.layout.b.k(r0, r1, r9, r2)
            S.q r9 = androidx.compose.foundation.layout.b.s(r9)
            java.lang.Object r0 = r7.f614h
            n.o0 r0 = (n.o0) r0
            S.q r9 = Y.d.p0(r9, r0)
            r.d r0 = r.AbstractC0794j.f6504c
            S.g r1 = S.b.f2845p
            r3 = 0
            r.t r0 = r.r.a(r0, r1, r8, r3)
            int r1 = r8.f1510P
            G.n0 r3 = r8.m()
            S.q r9 = S.a.d(r8, r9)
            q0.i r4 = q0.InterfaceC0758j.f6322c
            r4.getClass()
            q0.n r4 = q0.C0757i.f6317b
            r8.Y()
            boolean r5 = r8.f1509O
            if (r5 == 0) goto L196
            r8.l(r4)
            goto L199
        L196:
            r8.h0()
        L199:
            q0.h r4 = q0.C0757i.f6320e
            G.C0089d.Q(r8, r0, r4)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r8, r3, r0)
            q0.h r0 = q0.C0757i.f6321f
            boolean r3 = r8.f1509O
            if (r3 != 0) goto L1b7
            java.lang.Object r3 = r8.K()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L1ba
        L1b7:
            A.AbstractC0016m.k(r1, r8, r1, r0)
        L1ba:
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r8, r9, r0)
            r.u r9 = r.C0804u.f6540a
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r7.f612f
            O.o r1 = (O.o) r1
            r1.invoke(r9, r8, r0)
            r8.p(r2)
        L1d0:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
