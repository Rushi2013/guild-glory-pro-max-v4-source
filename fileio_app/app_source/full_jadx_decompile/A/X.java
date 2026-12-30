package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class X implements w.Z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f76a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ A.b0 f77b;

    public /* synthetic */ X(A.b0 r1, int r2) {
            r0 = this;
            r0.f76a = r2
            r0.f77b = r1
            r0.<init>()
            return
    }

    private final void f() {
            r0 = this;
            return
    }

    private final void g() {
            r0 = this;
            return
    }

    private final void h() {
            r0 = this;
            return
    }

    private final void j() {
            r0 = this;
            return
    }

    @Override // w.Z
    public final void a() {
            r3 = this;
            int r0 = r3.f76a
            switch(r0) {
                case 0: goto L9;
                default: goto L5;
            }
        L5:
            r3.i()
            return
        L9:
            A.b0 r0 = r3.f77b
            G.j0 r1 = r0.f105o
            r2 = 0
            r1.setValue(r2)
            G.j0 r0 = r0.f106p
            r0.setValue(r2)
            return
    }

    @Override // w.Z
    public final void b() {
            r3 = this;
            int r0 = r3.f76a
            switch(r0) {
                case 0: goto L6;
                default: goto L5;
            }
        L5:
            return
        L6:
            A.b0 r0 = r3.f77b
            G.j0 r1 = r0.f105o
            r2 = 0
            r1.setValue(r2)
            G.j0 r0 = r0.f106p
            r0.setValue(r2)
            return
    }

    @Override // w.Z
    public final void c(long r14) {
            r13 = this;
            r0 = 0
            r2 = 0
            r3 = 1
            int r4 = r13.f76a
            switch(r4) {
                case 0: goto Lb2;
                default: goto L9;
            }
        L9:
            A.b0 r4 = r13.f77b
            boolean r5 = r4.h()
            if (r5 == 0) goto Lb1
            G.j0 r5 = r4.f105o
            java.lang.Object r6 = r5.getValue()
            w.F r6 = (w.EnumC0935F) r6
            if (r6 == 0) goto L1d
            goto Lb1
        L1d:
            w.F r6 = w.EnumC0935F.f7372f
            r5.setValue(r6)
            r5 = -1
            r4.f107q = r5
            r4.k()
            w.Q r5 = r4.f94d
            if (r5 == 0) goto L6c
            w.p0 r5 = r5.d()
            if (r5 == 0) goto L6c
            boolean r5 = r5.c(r14)
            if (r5 != r3) goto L6c
            F0.y r3 = r4.j()
            z0.f r3 = r3.f1289a
            java.lang.String r3 = r3.f8132a
            int r3 = r3.length()
            if (r3 != 0) goto L47
            goto Lb1
        L47:
            r4.f(r2)
            F0.y r2 = r4.j()
            long r5 = z0.C1002F.f8105b
            r3 = 5
            r7 = 0
            F0.y r6 = F0.y.a(r2, r7, r5, r3)
            A.s r11 = A.C0022t.f190e
            r9 = 1
            r10 = 0
            r12 = 1
            r5 = r4
            r7 = r14
            long r2 = A.b0.a(r5, r6, r7, r9, r10, r11, r12)
            r5 = 32
            long r2 = r2 >> r5
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.f103m = r2
            goto L9e
        L6c:
            w.Q r5 = r4.f94d
            if (r5 == 0) goto L9e
            w.p0 r5 = r5.d()
            if (r5 == 0) goto L9e
            int r3 = r5.b(r14, r3)
            D.N r5 = r4.f92b
            r5.b(r3)
            F0.y r5 = r4.j()
            z0.f r5 = r5.f1289a
            long r6 = Y.f.e(r3, r3)
            F0.y r3 = A.b0.c(r5, r6)
            r4.f(r2)
            g0.a r2 = r4.f98h
            if (r2 == 0) goto L99
            g0.b r2 = (g0.C0351b) r2
            r2.a()
        L99:
            D1.j r2 = r4.f93c
            r2.invoke(r3)
        L9e:
            w.G r2 = w.EnumC0936G.f7374d
            r4.n(r2)
            r4.f102l = r14
            Y.c r2 = new Y.c
            r2.<init>(r14)
            G.j0 r14 = r4.f106p
            r14.setValue(r2)
            r4.f104n = r0
        Lb1:
            return
        Lb2:
            A.b0 r14 = r13.f77b
            long r3 = r14.i(r3)
            float r15 = A.G.f24a
            float r15 = Y.c.d(r3)
            float r3 = Y.c.e(r3)
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = r3 - r4
            long r3 = Y.d.z(r15, r3)
            w.Q r15 = r14.f94d
            if (r15 == 0) goto Lf0
            w.p0 r15 = r15.d()
            if (r15 != 0) goto Ld4
            goto Lf0
        Ld4:
            long r3 = r15.e(r3)
            r14.f102l = r3
            Y.c r15 = new Y.c
            r15.<init>(r3)
            G.j0 r3 = r14.f106p
            r3.setValue(r15)
            r14.f104n = r0
            w.F r15 = w.EnumC0935F.f7370d
            G.j0 r0 = r14.f105o
            r0.setValue(r15)
            r14.p(r2)
        Lf0:
            return
    }

    @Override // w.Z
    public final void d(long r11) {
            r10 = this;
            r0 = 1
            int r1 = r10.f76a
            switch(r1) {
                case 0: goto Lcc;
                default: goto L6;
            }
        L6:
            A.b0 r1 = r10.f77b
            boolean r2 = r1.h()
            if (r2 == 0) goto Lcb
            F0.y r2 = r1.j()
            z0.f r2 = r2.f1289a
            java.lang.String r2 = r2.f8132a
            int r2 = r2.length()
            if (r2 != 0) goto L1e
            goto Lcb
        L1e:
            long r2 = r1.f104n
            long r11 = Y.c.h(r2, r11)
            r1.f104n = r11
            w.Q r11 = r1.f94d
            r12 = 0
            if (r11 == 0) goto Lc8
            w.p0 r11 = r11.d()
            if (r11 == 0) goto Lc8
            long r2 = r1.f102l
            long r4 = r1.f104n
            long r2 = Y.c.h(r2, r4)
            Y.c r4 = new Y.c
            r4.<init>(r2)
            G.j0 r2 = r1.f106p
            r2.setValue(r4)
            java.lang.Integer r2 = r1.f103m
            A.s r8 = A.C0022t.f190e
            if (r2 != 0) goto L8f
            Y.c r2 = r1.g()
            D1.i.b(r2)
            long r2 = r2.f3093a
            boolean r2 = r11.c(r2)
            if (r2 != 0) goto L8f
            D.N r2 = r1.f92b
            long r3 = r1.f102l
            int r3 = r11.b(r3, r0)
            r2.b(r3)
            D.N r2 = r1.f92b
            Y.c r4 = r1.g()
            D1.i.b(r4)
            long r4 = r4.f3093a
            int r11 = r11.b(r4, r0)
            r2.b(r11)
            if (r3 != r11) goto L7a
            A.s r11 = A.C0022t.f189d
            r8 = r11
        L7a:
            F0.y r3 = r1.j()
            Y.c r11 = r1.g()
            D1.i.b(r11)
            long r4 = r11.f3093a
            r6 = 0
            r7 = 0
            r9 = 1
            r2 = r1
            A.b0.a(r2, r3, r4, r6, r7, r8, r9)
            goto Lc6
        L8f:
            java.lang.Integer r0 = r1.f103m
            if (r0 == 0) goto L98
            int r0 = r0.intValue()
            goto L9e
        L98:
            long r2 = r1.f102l
            int r0 = r11.b(r2, r12)
        L9e:
            Y.c r2 = r1.g()
            D1.i.b(r2)
            long r2 = r2.f3093a
            int r11 = r11.b(r2, r12)
            java.lang.Integer r2 = r1.f103m
            if (r2 != 0) goto Lb2
            if (r0 != r11) goto Lb2
            goto Lcb
        Lb2:
            F0.y r3 = r1.j()
            Y.c r11 = r1.g()
            D1.i.b(r11)
            r6 = 0
            r7 = 0
            long r4 = r11.f3093a
            r9 = 1
            r2 = r1
            A.b0.a(r2, r3, r4, r6, r7, r8, r9)
        Lc6:
            int r11 = z0.C1002F.f8106c
        Lc8:
            r1.p(r12)
        Lcb:
            return
        Lcc:
            A.b0 r1 = r10.f77b
            long r2 = r1.f104n
            long r11 = Y.c.h(r2, r11)
            r1.f104n = r11
            w.Q r11 = r1.f94d
            if (r11 == 0) goto L140
            w.p0 r11 = r11.d()
            if (r11 == 0) goto L140
            long r2 = r1.f102l
            long r4 = r1.f104n
            long r2 = Y.c.h(r2, r4)
            Y.c r12 = new Y.c
            r12.<init>(r2)
            G.j0 r2 = r1.f106p
            r2.setValue(r12)
            D.N r12 = r1.f92b
            Y.c r2 = r1.g()
            D1.i.b(r2)
            long r2 = r2.f3093a
            int r11 = r11.b(r2, r0)
            r12.b(r11)
            long r11 = Y.f.e(r11, r11)
            F0.y r0 = r1.j()
            long r2 = r0.f1290b
            boolean r0 = z0.C1002F.a(r11, r2)
            if (r0 == 0) goto L115
            goto L140
        L115:
            w.Q r0 = r1.f94d
            if (r0 == 0) goto L128
            G.j0 r0 = r0.f7420q
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L128
            goto L131
        L128:
            g0.a r0 = r1.f98h
            if (r0 == 0) goto L131
            g0.b r0 = (g0.C0351b) r0
            r0.a()
        L131:
            D1.j r0 = r1.f93c
            F0.y r1 = r1.j()
            z0.f r1 = r1.f1289a
            F0.y r11 = A.b0.c(r1, r11)
            r0.invoke(r11)
        L140:
            return
    }

    @Override // w.Z
    public final void e() {
            r1 = this;
            int r0 = r1.f76a
            return
    }

    public void i() {
            r6 = this;
            A.b0 r0 = r6.f77b
            r1 = 0
            G.j0 r2 = r0.f105o
            r2.setValue(r1)
            G.j0 r2 = r0.f106p
            r2.setValue(r1)
            r2 = 1
            r0.p(r2)
            r0.f103m = r1
            F0.y r1 = r0.j()
            long r3 = r1.f1290b
            boolean r1 = z0.C1002F.b(r3)
            if (r1 == 0) goto L22
            w.G r3 = w.EnumC0936G.f7376f
            goto L24
        L22:
            w.G r3 = w.EnumC0936G.f7375e
        L24:
            r0.n(r3)
            w.Q r3 = r0.f94d
            r4 = 0
            if (r3 != 0) goto L2d
            goto L41
        L2d:
            if (r1 != 0) goto L37
            boolean r5 = a.AbstractC0220a.I(r0, r2)
            if (r5 == 0) goto L37
            r5 = r2
            goto L38
        L37:
            r5 = r4
        L38:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            G.j0 r3 = r3.f7416m
            r3.setValue(r5)
        L41:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L46
            goto L5a
        L46:
            if (r1 != 0) goto L50
            boolean r5 = a.AbstractC0220a.I(r0, r4)
            if (r5 == 0) goto L50
            r5 = r2
            goto L51
        L50:
            r5 = r4
        L51:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            G.j0 r3 = r3.f7417n
            r3.setValue(r5)
        L5a:
            w.Q r3 = r0.f94d
            if (r3 != 0) goto L5f
            goto L72
        L5f:
            if (r1 == 0) goto L68
            boolean r0 = a.AbstractC0220a.I(r0, r2)
            if (r0 == 0) goto L68
            goto L69
        L68:
            r2 = r4
        L69:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            G.j0 r1 = r3.f7418o
            r1.setValue(r0)
        L72:
            return
    }

    @Override // w.Z
    public final void onCancel() {
            r1 = this;
            int r0 = r1.f76a
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            r1.i()
        L8:
            return
    }
}
