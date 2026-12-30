package w;
/* renamed from: w.H  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0937H extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7378e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f7379f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ z0.C1003G f7380g;

    public C0937H(int r1, int r2, z0.C1003G r3) {
            r0 = this;
            r0.f7378e = r1
            r0.f7379f = r2
            r0.f7380g = r3
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19, java.lang.Object r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            S.q r1 = (S.q) r1
            r1 = r19
            G.p r1 = (G.C0113p) r1
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            r2 = 408240218(0x1855405a, float:2.7562094E-24)
            r1.U(r2)
            int r2 = r0.f7378e
            int r3 = r0.f7379f
            w.N.s(r2, r3)
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 0
            r6 = 1
            if (r2 != r6) goto L2e
            if (r3 != r4) goto L2e
            S.n r2 = S.n.f2860a
            r1.p(r5)
            goto L162
        L2e:
            G.T0 r7 = r0.AbstractC0833m0.f6831f
            java.lang.Object r7 = r1.k(r7)
            L0.b r7 = (L0.b) r7
            G.T0 r8 = r0.AbstractC0833m0.f6834i
            java.lang.Object r8 = r1.k(r8)
            E0.e r8 = (E0.e) r8
            G.T0 r9 = r0.AbstractC0833m0.f6837l
            java.lang.Object r9 = r1.k(r9)
            L0.k r9 = (L0.k) r9
            z0.G r10 = r0.f7380g
            boolean r11 = r1.f(r10)
            boolean r12 = r1.f(r9)
            r11 = r11 | r12
            java.lang.Object r12 = r1.K()
            G.W r13 = G.C0105l.f1474a
            if (r11 != 0) goto L5b
            if (r12 != r13) goto L62
        L5b:
            z0.G r12 = Y.h.E(r10, r9)
            r1.e0(r12)
        L62:
            z0.G r12 = (z0.C1003G) r12
            boolean r11 = r1.f(r8)
            boolean r14 = r1.f(r12)
            r11 = r11 | r14
            java.lang.Object r14 = r1.K()
            if (r11 != 0) goto L75
            if (r14 != r13) goto L99
        L75:
            z0.z r11 = r12.f8109a
            E0.r r14 = r11.f8258f
            E0.l r15 = r11.f8255c
            if (r15 != 0) goto L7f
            E0.l r15 = E0.l.f990f
        L7f:
            E0.j r5 = r11.f8256d
            if (r5 == 0) goto L86
            int r5 = r5.f987a
            goto L87
        L86:
            r5 = 0
        L87:
            E0.k r11 = r11.f8257e
            if (r11 == 0) goto L8e
            int r11 = r11.f988a
            goto L8f
        L8e:
            r11 = r6
        L8f:
            r4 = r8
            E0.f r4 = (E0.f) r4
            E0.t r14 = r4.b(r14, r15, r5, r11)
            r1.e0(r14)
        L99:
            G.S0 r14 = (G.S0) r14
            java.lang.Object r4 = r14.getValue()
            boolean r5 = r1.f(r7)
            boolean r11 = r1.f(r8)
            r5 = r5 | r11
            boolean r11 = r1.f(r10)
            r5 = r5 | r11
            boolean r11 = r1.f(r9)
            r5 = r5 | r11
            boolean r4 = r1.f(r4)
            r4 = r4 | r5
            java.lang.Object r5 = r1.K()
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r4 != 0) goto Lc4
            if (r5 != r13) goto Ld3
        Lc4:
            java.lang.String r4 = w.c0.f7488a
            long r4 = w.c0.a(r12, r7, r8, r4, r6)
            long r4 = r4 & r15
            int r4 = (int) r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.e0(r5)
        Ld3:
            java.lang.Number r5 = (java.lang.Number) r5
            int r4 = r5.intValue()
            java.lang.Object r5 = r14.getValue()
            boolean r11 = r1.f(r7)
            boolean r14 = r1.f(r8)
            r11 = r11 | r14
            boolean r10 = r1.f(r10)
            r10 = r10 | r11
            boolean r9 = r1.f(r9)
            r9 = r9 | r10
            boolean r5 = r1.f(r5)
            r5 = r5 | r9
            java.lang.Object r9 = r1.K()
            if (r5 != 0) goto Lfd
            if (r9 != r13) goto L121
        Lfd:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r9 = w.c0.f7488a
            r5.append(r9)
            r10 = 10
            r5.append(r10)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r9 = 2
            long r8 = w.c0.a(r12, r7, r8, r5, r9)
            long r8 = r8 & r15
            int r5 = (int) r8
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r1.e0(r9)
        L121:
            java.lang.Number r9 = (java.lang.Number) r9
            int r5 = r9.intValue()
            int r5 = r5 - r4
            r8 = 0
            if (r2 != r6) goto L130
            r2 = r8
        L12c:
            r9 = 2147483647(0x7fffffff, float:NaN)
            goto L138
        L130:
            int r2 = r2 - r6
            int r2 = r2 * r5
            int r2 = r2 + r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L12c
        L138:
            if (r3 != r9) goto L13b
            goto L142
        L13b:
            int r3 = r3 - r6
            int r3 = r3 * r5
            int r3 = r3 + r4
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
        L142:
            r3 = 2143289344(0x7fc00000, float:NaN)
            if (r2 == 0) goto L14f
            int r2 = r2.intValue()
            float r2 = r7.d0(r2)
            goto L150
        L14f:
            r2 = r3
        L150:
            if (r8 == 0) goto L15a
            int r3 = r8.intValue()
            float r3 = r7.d0(r3)
        L15a:
            S.q r2 = androidx.compose.foundation.layout.b.g(r2, r3)
            r3 = 0
            r1.p(r3)
        L162:
            return r2
    }
}
