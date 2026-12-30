package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2325e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2326f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2327g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2328h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2329i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2330j;

    public g(c.C0279a r2, e.AbstractC0316k r3, java.lang.String r4, f.AbstractC0318a r5, G.InterfaceC0088c0 r6) {
            r1 = this;
            r0 = 1
            r1.f2325e = r0
            r1.f2327g = r2
            r1.f2328h = r3
            r1.f2326f = r4
            r1.f2329i = r5
            r1.f2330j = r6
            r2 = 1
            r1.<init>(r2)
            return
    }

    public /* synthetic */ g(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, int r6) {
            r0 = this;
            r0.f2325e = r6
            r0.f2327g = r1
            r0.f2328h = r2
            r0.f2329i = r3
            r0.f2326f = r4
            r0.f2330j = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = 1
            r2 = 2
            r1.m r3 = r1.C0871m.f7018a
            r4 = 0
            java.lang.Object r5 = r0.f2330j
            java.lang.Object r6 = r0.f2326f
            java.lang.Object r7 = r0.f2329i
            java.lang.Object r8 = r0.f2327g
            java.lang.Object r9 = r0.f2328h
            int r10 = r0.f2325e
            switch(r10) {
                case 0: goto L1ac;
                case 1: goto L14d;
                case 2: goto L4c;
                default: goto L16;
            }
        L16:
            r1 = r18
            y.y r1 = (y.y) r1
            y.f r9 = (y.C0981f) r9
            y.u r2 = r9.f7932a
            F0.y r8 = (F0.y) r8
            r1.f7984h = r8
            F0.m r7 = (F0.m) r7
            r1.f7985i = r7
            P.h r6 = (P.h) r6
            r1.f7979c = r6
            w.r r5 = (w.r) r5
            r1.f7980d = r5
            if (r2 == 0) goto L33
            w.Q r5 = r2.f7955r
            goto L34
        L33:
            r5 = r4
        L34:
            r1.f7981e = r5
            if (r2 == 0) goto L3b
            A.b0 r5 = r2.f7956s
            goto L3c
        L3b:
            r5 = r4
        L3c:
            r1.f7982f = r5
            if (r2 == 0) goto L49
            G.T0 r4 = r0.AbstractC0833m0.f6842q
            java.lang.Object r2 = q0.AbstractC0754f.i(r2, r4)
            r4 = r2
            r0.W0 r4 = (r0.W0) r4
        L49:
            r1.f7983g = r4
            return r3
        L4c:
            r10 = r18
            q0.F r10 = (q0.C0745F) r10
            r10.a()
            y.m r8 = (y.m) r8
            G.f0 r8 = r8.f7944b
            float r8 = r8.g()
            r11 = 0
            int r12 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r12 != 0) goto L62
            goto L14c
        L62:
            F0.y r7 = (F0.y) r7
            int r12 = z0.C1002F.f8106c
            r12 = 32
            long r13 = r7.f1290b
            long r12 = r13 >> r12
            int r7 = (int) r12
            D.N r9 = (D.N) r9
            r9.a(r7)
            w.Q r6 = (w.Q) r6
            w.p0 r6 = r6.d()
            if (r6 == 0) goto L81
            z0.D r6 = r6.f7642a
            Y.e r6 = r6.c(r7)
            goto L86
        L81:
            Y.e r6 = new Y.e
            r6.<init>(r11, r11, r11, r11)
        L86:
            float r7 = w.b0.f7486a
            float r7 = r10.H(r7)
            float r2 = (float) r2
            float r2 = r7 / r2
            float r9 = r6.f3097a
            float r9 = r9 + r2
            b0.b r10 = r10.f6130d
            long r11 = r10.g()
            float r11 = Y.i.d(r11)
            float r11 = r11 - r2
            float r9 = a.AbstractC0220a.r(r9, r11)
            int r11 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r11 >= 0) goto La6
            goto La7
        La6:
            r2 = r9
        La7:
            float r9 = r6.f3098b
            long r12 = Y.d.z(r2, r9)
            float r6 = r6.f3100d
            long r14 = Y.d.z(r2, r6)
            b0.a r2 = r10.f3753d
            Z.p r11 = r2.f3751c
            Z.g r2 = r10.f3756g
            if (r2 != 0) goto Lc4
            Z.g r2 = Z.J.g()
            r2.l(r1)
            r10.f3756g = r2
        Lc4:
            Z.J r5 = (Z.J) r5
            if (r5 == 0) goto Ld0
            long r9 = r10.g()
            r5.k(r8, r9, r2)
            goto Le2
        Ld0:
            android.graphics.Paint r5 = r2.f3265a
            int r5 = r5.getAlpha()
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 != 0) goto Ldf
            goto Le2
        Ldf:
            r2.c(r8)
        Le2:
            Z.l r5 = r2.f3268d
            boolean r5 = D1.i.a(r5, r4)
            if (r5 != 0) goto Led
            r2.f(r4)
        Led:
            int r5 = r2.f3266b
            r6 = 3
            boolean r5 = Z.J.m(r5, r6)
            if (r5 != 0) goto Lf9
            r2.d(r6)
        Lf9:
            android.graphics.Paint r5 = r2.f3265a
            float r6 = r5.getStrokeWidth()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L104
            goto L107
        L104:
            r2.k(r7)
        L107:
            float r6 = r5.getStrokeMiter()
            r7 = 1082130432(0x40800000, float:4.0)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L112
            goto L117
        L112:
            android.graphics.Paint r6 = r2.f3265a
            r6.setStrokeMiter(r7)
        L117:
            int r6 = r2.a()
            r7 = 0
            boolean r6 = Z.J.p(r6, r7)
            if (r6 != 0) goto L125
            r2.i(r7)
        L125:
            int r6 = r2.b()
            boolean r6 = Z.J.q(r6, r7)
            if (r6 != 0) goto L132
            r2.j(r7)
        L132:
            boolean r6 = D1.i.a(r4, r4)
            if (r6 != 0) goto L13d
            android.graphics.Paint r6 = r2.f3265a
            r6.setPathEffect(r4)
        L13d:
            boolean r4 = r5.isFilterBitmap()
            if (r4 != r1) goto L144
            goto L147
        L144:
            r2.g(r1)
        L147:
            r16 = r2
            r11.i(r12, r14, r16)
        L14c:
            return r3
        L14d:
            r1 = r18
            G.I r1 = (G.I) r1
            Q.h r1 = new Q.h
            G.c0 r5 = (G.InterfaceC0088c0) r5
            r1.<init>(r5)
            e.k r9 = (e.AbstractC0316k) r9
            r9.getClass()
            java.lang.String r3 = "key"
            java.lang.String r6 = (java.lang.String) r6
            D1.i.e(r6, r3)
            f.a r7 = (f.AbstractC0318a) r7
            r9.c(r6)
            java.util.LinkedHashMap r3 = r9.f3994e
            e.f r4 = new e.f
            r4.<init>(r7, r1)
            r3.put(r6, r4)
            java.util.LinkedHashMap r3 = r9.f3995f
            boolean r4 = r3.containsKey(r6)
            if (r4 == 0) goto L185
            java.lang.Object r4 = r3.get(r6)
            r3.remove(r6)
            r1.b(r4)
        L185:
            android.os.Bundle r3 = r9.f3996g
            java.lang.Object r4 = i0.c.v(r6, r3)
            e.b r4 = (e.C0307b) r4
            if (r4 == 0) goto L19d
            r3.remove(r6)
            int r3 = r4.f3976d
            android.content.Intent r4 = r4.f3977e
            java.lang.Object r3 = r7.c(r4, r3)
            r1.b(r3)
        L19d:
            e.j r1 = new e.j
            r1.<init>(r9, r6, r7)
            c.a r8 = (c.C0279a) r8
            r8.f3764a = r1
            O0.a r1 = new O0.a
            r1.<init>(r2, r8)
            return r1
        L1ac:
            r2 = r18
            G.I r2 = (G.I) r2
            O0.B r8 = (O0.B) r8
            android.view.WindowManager$LayoutParams r2 = r8.f2288r
            android.view.WindowManager r3 = r8.f2287q
            r3.addView(r8, r2)
            java.lang.String r6 = (java.lang.String) r6
            L0.k r5 = (L0.k) r5
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            O0.F r7 = (O0.F) r7
            r8.i(r9, r7, r6, r5)
            O0.a r2 = new O0.a
            r2.<init>(r1, r8)
            return r2
    }
}
