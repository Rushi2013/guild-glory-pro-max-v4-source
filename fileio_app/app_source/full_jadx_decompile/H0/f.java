package H0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends android.text.TextPaint {

    /* renamed from: a  reason: collision with root package name */
    public Z.C0206g f1732a;

    /* renamed from: b  reason: collision with root package name */
    public K0.h f1733b;

    /* renamed from: c  reason: collision with root package name */
    public int f1734c;

    /* renamed from: d  reason: collision with root package name */
    public Z.N f1735d;

    /* renamed from: e  reason: collision with root package name */
    public Z.J f1736e;

    /* renamed from: f  reason: collision with root package name */
    public G.F f1737f;

    /* renamed from: g  reason: collision with root package name */
    public Y.i f1738g;

    /* renamed from: h  reason: collision with root package name */
    public b0.AbstractC0274c f1739h;

    public final Z.C0206g a() {
            r1 = this;
            Z.g r0 = r1.f1732a
            if (r0 == 0) goto L5
            return r0
        L5:
            Z.g r0 = new Z.g
            r0.<init>(r1)
            r1.f1732a = r0
            return r0
    }

    public final void b(int r2) {
            r1 = this;
            int r0 = r1.f1734c
            boolean r0 = Z.J.m(r2, r0)
            if (r0 == 0) goto L9
            return
        L9:
            Z.g r0 = r1.a()
            r0.d(r2)
            r1.f1734c = r2
            return
    }

    public final void c(Z.J r6, long r7, float r9) {
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f1737f = r0
            r5.f1736e = r0
            r5.f1738g = r0
            r5.setShader(r0)
            goto L6e
        Ld:
            boolean r1 = r6 instanceof Z.Q
            if (r1 == 0) goto L1d
            Z.Q r6 = (Z.Q) r6
            long r6 = r6.f3250e
            long r6 = a.AbstractC0220a.J(r9, r6)
            r5.d(r6)
            goto L6e
        L1d:
            boolean r1 = r6 instanceof Z.M
            if (r1 == 0) goto L6e
            Z.J r1 = r5.f1736e
            boolean r1 = D1.i.a(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            Y.i r1 = r5.f1738g
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f3111a
            boolean r1 = Y.i.a(r3, r7)
        L36:
            if (r1 != 0) goto L59
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L59
            r5.f1736e = r6
            Y.i r1 = new Y.i
            r1.<init>(r7)
            r5.f1738g = r1
            H0.e r1 = new H0.e
            r2 = 0
            r1.<init>(r6, r7, r2)
            G.F r6 = G.C0089d.B(r1)
            r5.f1737f = r6
        L59:
            Z.g r6 = r5.a()
            G.F r7 = r5.f1737f
            if (r7 == 0) goto L68
            java.lang.Object r7 = r7.getValue()
            r0 = r7
            android.graphics.Shader r0 = (android.graphics.Shader) r0
        L68:
            r6.h(r0)
            H0.k.b(r5, r9)
        L6e:
            return
    }

    public final void d(long r3) {
            r2 = this;
            r0 = 16
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L17
            int r3 = Z.J.B(r3)
            r2.setColor(r3)
            r3 = 0
            r2.f1737f = r3
            r2.f1736e = r3
            r2.f1738g = r3
            r2.setShader(r3)
        L17:
            return
    }

    public final void e(b0.AbstractC0274c r3) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            b0.c r0 = r2.f1739h
            boolean r0 = D1.i.a(r0, r3)
            if (r0 != 0) goto L59
            r2.f1739h = r3
            b0.f r0 = b0.C0277f.f3758b
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1b
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            goto L59
        L1b:
            boolean r0 = r3 instanceof b0.g
            if (r0 == 0) goto L59
            Z.g r0 = r2.a()
            r1 = 1
            r0.l(r1)
            Z.g r0 = r2.a()
            b0.g r3 = (b0.g) r3
            float r1 = r3.f3759b
            r0.k(r1)
            Z.g r0 = r2.a()
            android.graphics.Paint r0 = r0.f3265a
            float r1 = r3.f3760c
            r0.setStrokeMiter(r1)
            Z.g r0 = r2.a()
            int r1 = r3.f3762e
            r0.j(r1)
            Z.g r0 = r2.a()
            int r3 = r3.f3761d
            r0.i(r3)
            Z.g r3 = r2.a()
            android.graphics.Paint r3 = r3.f3265a
            r0 = 0
            r3.setPathEffect(r0)
        L59:
            return
    }

    public final void f(Z.N r5) {
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            Z.N r0 = r4.f1735d
            boolean r0 = D1.i.a(r0, r5)
            if (r0 != 0) goto L3c
            r4.f1735d = r5
            Z.N r0 = Z.N.f3230d
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L19
            r4.clearShadowLayer()
            goto L3c
        L19:
            Z.N r5 = r4.f1735d
            float r0 = r5.f3233c
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L23
            r0 = 1
        L23:
            long r1 = r5.f3232b
            float r5 = Y.c.d(r1)
            Z.N r1 = r4.f1735d
            long r1 = r1.f3232b
            float r1 = Y.c.e(r1)
            Z.N r2 = r4.f1735d
            long r2 = r2.f3231a
            int r2 = Z.J.B(r2)
            r4.setShadowLayer(r0, r5, r1, r2)
        L3c:
            return
    }

    public final void g(K0.h r4) {
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            K0.h r0 = r3.f1733b
            boolean r0 = D1.i.a(r0, r4)
            if (r0 != 0) goto L2a
            r3.f1733b = r4
            int r4 = r4.f1833a
            r0 = r4 | 1
            r1 = 0
            r2 = 1
            if (r0 != r4) goto L17
            r4 = r2
            goto L18
        L17:
            r4 = r1
        L18:
            r3.setUnderlineText(r4)
            K0.h r4 = r3.f1733b
            r4.getClass()
            int r4 = r4.f1833a
            r0 = r4 | 2
            if (r0 != r4) goto L27
            r1 = r2
        L27:
            r3.setStrikeThruText(r1)
        L2a:
            return
    }
}
