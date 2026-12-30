package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l0 extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w.n0 f7593e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f7594f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f7595g;

    public l0(w.n0 r1, boolean r2, q.C0735i r3) {
            r0 = this;
            r0.f7593e = r1
            r0.f7594f = r2
            r0.f7595g = r3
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
            r2 = 805428266(0x3001dc2a, float:4.72428E-10)
            r1.U(r2)
            G.T0 r2 = r0.AbstractC0833m0.f6837l
            java.lang.Object r2 = r1.k(r2)
            L0.k r3 = L0.k.f1918e
            r4 = 1
            r5 = 0
            if (r2 != r3) goto L25
            r2 = r4
            goto L26
        L25:
            r2 = r5
        L26:
            w.n0 r3 = r0.f7593e
            G.j0 r6 = r3.f7608e
            java.lang.Object r6 = r6.getValue()
            p.N r6 = (p.EnumC0631N) r6
            p.N r7 = p.EnumC0631N.f5646d
            if (r6 == r7) goto L39
            if (r2 != 0) goto L37
            goto L39
        L37:
            r13 = r5
            goto L3a
        L39:
            r13 = r4
        L3a:
            boolean r2 = r1.f(r3)
            java.lang.Object r6 = r1.K()
            G.W r7 = G.C0105l.f1474a
            if (r2 != 0) goto L48
            if (r6 != r7) goto L52
        L48:
            r0.x0 r6 = new r0.x0
            r2 = 9
            r6.<init>(r2, r3)
            r1.e0(r6)
        L52:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            G.c0 r2 = G.C0089d.M(r6, r1)
            java.lang.Object r6 = r1.K()
            if (r6 != r7) goto L6d
            p.n0 r6 = new p.n0
            r8 = 0
            r6.<init>(r2, r8)
            p.q r2 = new p.q
            r2.<init>(r6)
            r1.e0(r2)
            r6 = r2
        L6d:
            p.m0 r6 = (p.InterfaceC0658m0) r6
            boolean r2 = r1.f(r6)
            boolean r8 = r1.f(r3)
            r2 = r2 | r8
            java.lang.Object r8 = r1.K()
            if (r2 != 0) goto L80
            if (r8 != r7) goto L88
        L80:
            w.k0 r8 = new w.k0
            r8.<init>(r6, r3)
            r1.e0(r8)
        L88:
            r9 = r8
            w.k0 r9 = (w.k0) r9
            S.n r8 = S.n.f2860a
            G.j0 r2 = r3.f7608e
            java.lang.Object r2 = r2.getValue()
            r10 = r2
            p.N r10 = (p.EnumC0631N) r10
            boolean r2 = r0.f7594f
            if (r2 == 0) goto La8
            G.f0 r2 = r3.f7605b
            float r2 = r2.g()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto La6
            goto La8
        La6:
            r12 = r4
            goto La9
        La8:
            r12 = r5
        La9:
            r11 = 0
            r16 = 0
            r14 = 0
            q.i r15 = r0.f7595g
            S.q r2 = androidx.compose.foundation.gestures.a.b(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1.p(r5)
            return r2
    }
}
