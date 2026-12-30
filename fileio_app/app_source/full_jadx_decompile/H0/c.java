package H0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends D1.j implements kotlin.jvm.functions.Function4 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1715e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1716f;

    public /* synthetic */ c(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f1715e = r1
            r0.f1716f = r2
            r1 = 4
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function4
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r2 = this;
            int r0 = r2.f1715e
            switch(r0) {
                case 0: goto L66;
                default: goto L5;
            }
        L5:
            s.c r3 = (s.C0875c) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            G.p r5 = (G.C0113p) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0 = r6 & 6
            if (r0 != 0) goto L24
            boolean r3 = r5.f(r3)
            if (r3 == 0) goto L21
            r3 = 4
            goto L22
        L21:
            r3 = 2
        L22:
            r3 = r3 | r6
            goto L25
        L24:
            r3 = r6
        L25:
            r6 = r6 & 48
            if (r6 != 0) goto L35
            boolean r6 = r5.d(r4)
            if (r6 == 0) goto L32
            r6 = 32
            goto L34
        L32:
            r6 = 16
        L34:
            r3 = r3 | r6
        L35:
            r6 = r3 & 147(0x93, float:2.06E-43)
            r0 = 146(0x92, float:2.05E-43)
            if (r6 != r0) goto L46
            boolean r6 = r5.B()
            if (r6 != 0) goto L42
            goto L46
        L42:
            r5.P()
            goto L63
        L46:
            java.lang.Object r6 = r2.f1716f
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = r6.get(r4)
            r3 = r3 & 126(0x7e, float:1.77E-43)
            p1.a r6 = (p1.C0701a) r6
            r0 = 436858528(0x1a09eea0, float:2.8523696E-23)
            r5.U(r0)
            int r3 = r3 >> 3
            r3 = r3 & 14
            Y.d.d(r4, r6, r5, r3)
            r3 = 0
            r5.p(r3)
        L63:
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L66:
            E0.r r3 = (E0.r) r3
            E0.l r4 = (E0.l) r4
            E0.j r5 = (E0.j) r5
            int r5 = r5.f987a
            E0.k r6 = (E0.k) r6
            int r6 = r6.f988a
            java.lang.Object r0 = r2.f1716f
            H0.d r0 = (H0.d) r0
            E0.e r1 = r0.f1721e
            E0.f r1 = (E0.f) r1
            E0.t r3 = r1.b(r3, r4, r5, r6)
            boolean r4 = r3 instanceof E0.t
            java.lang.String r5 = "null cannot be cast to non-null type android.graphics.Typeface"
            if (r4 != 0) goto L95
            F0.n r4 = new F0.n
            F0.n r6 = r0.f1726j
            r4.<init>(r3, r6)
            r0.f1726j = r4
            java.lang.Object r3 = r4.f1268a
            D1.i.c(r3, r5)
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
            goto L9c
        L95:
            java.lang.Object r3 = r3.f1009d
            D1.i.c(r3, r5)
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
        L9c:
            return r3
    }
}
