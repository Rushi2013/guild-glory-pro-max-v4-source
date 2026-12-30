package y;
/* renamed from: y.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0981f implements F0.t {

    /* renamed from: a  reason: collision with root package name */
    public y.u f7932a;

    /* renamed from: b  reason: collision with root package name */
    public M1.k0 f7933b;

    /* renamed from: c  reason: collision with root package name */
    public y.y f7934c;

    /* renamed from: d  reason: collision with root package name */
    public P1.v f7935d;

    @Override // F0.t
    public final void a(Y.e r6) {
            r5 = this;
            y.y r0 = r5.f7934c
            if (r0 == 0) goto L39
            android.graphics.Rect r1 = new android.graphics.Rect
            float r2 = r6.f3097a
            int r2 = F1.a.a0(r2)
            float r3 = r6.f3098b
            int r3 = F1.a.a0(r3)
            float r4 = r6.f3099c
            int r4 = F1.a.a0(r4)
            float r6 = r6.f3100d
            int r6 = F1.a.a0(r6)
            r1.<init>(r2, r3, r4, r6)
            r0.f7988l = r1
            java.util.ArrayList r6 = r0.f7986j
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L39
            android.graphics.Rect r6 = r0.f7988l
            if (r6 == 0) goto L39
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r6)
            android.view.View r6 = r0.f7977a
            r6.requestRectangleOnScreen(r1)
        L39:
            return
    }

    @Override // F0.t
    public final void b(F0.y r2, D.N r3, z0.C1000D r4, r0.C0854x0 r5, Y.e r6, Y.e r7) {
            r1 = this;
            y.y r5 = r1.f7934c
            if (r5 == 0) goto L25
            y.v r5 = r5.f7989m
            java.lang.Object r0 = r5.f7960c
            monitor-enter(r0)
            r5.f7967j = r2     // Catch: java.lang.Throwable -> L1c
            r5.f7969l = r3     // Catch: java.lang.Throwable -> L1c
            r5.f7968k = r4     // Catch: java.lang.Throwable -> L1c
            r5.f7970m = r6     // Catch: java.lang.Throwable -> L1c
            r5.f7971n = r7     // Catch: java.lang.Throwable -> L1c
            boolean r2 = r5.f7962e     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L1e
            boolean r2 = r5.f7961d     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L21
            goto L1e
        L1c:
            r2 = move-exception
            goto L23
        L1e:
            r5.a()     // Catch: java.lang.Throwable -> L1c
        L21:
            monitor-exit(r0)
            goto L25
        L23:
            monitor-exit(r0)
            throw r2
        L25:
            return
    }

    @Override // F0.t
    public final void c() {
            r2 = this;
            y.u r0 = r2.f7932a
            if (r0 == 0) goto L13
            G.T0 r1 = r0.AbstractC0833m0.f6839n
            java.lang.Object r0 = q0.AbstractC0754f.i(r0, r1)
            r0.S0 r0 = (r0.S0) r0
            if (r0 == 0) goto L13
            r0.n0 r0 = (r0.C0835n0) r0
            r0.b()
        L13:
            return
    }

    @Override // F0.t
    public final void d(F0.y r9, F0.m r10, P.h r11, w.r r12) {
            r8 = this;
            O0.g r7 = new O0.g
            r6 = 3
            r0 = r7
            r1 = r9
            r2 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.j(r7)
            return
    }

    @Override // F0.t
    public final void e() {
            r2 = this;
            y.u r0 = r2.f7932a
            if (r0 == 0) goto L13
            G.T0 r1 = r0.AbstractC0833m0.f6839n
            java.lang.Object r0 = q0.AbstractC0754f.i(r0, r1)
            r0.S0 r0 = (r0.S0) r0
            if (r0 == 0) goto L13
            r0.n0 r0 = (r0.C0835n0) r0
            r0.a()
        L13:
            return
    }

    @Override // F0.t
    public final void f() {
            r12 = this;
            M1.k0 r0 = r12.f7933b
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r12.f7933b = r1
            P1.q r0 = r12.i()
            if (r0 == 0) goto L3b
            P1.v r0 = (P1.v) r0
            monitor-enter(r0)
            long r1 = r0.o()     // Catch: java.lang.Throwable -> L38
            int r3 = r0.f2573n     // Catch: java.lang.Throwable -> L38
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L38
            long r2 = r1 + r3
            long r4 = r0.f2572m     // Catch: java.lang.Throwable -> L38
            long r6 = r0.o()     // Catch: java.lang.Throwable -> L38
            int r1 = r0.f2573n     // Catch: java.lang.Throwable -> L38
            long r8 = (long) r1     // Catch: java.lang.Throwable -> L38
            long r6 = r6 + r8
            long r8 = r0.o()     // Catch: java.lang.Throwable -> L38
            int r1 = r0.f2573n     // Catch: java.lang.Throwable -> L38
            long r10 = (long) r1     // Catch: java.lang.Throwable -> L38
            long r8 = r8 + r10
            int r1 = r0.f2574o     // Catch: java.lang.Throwable -> L38
            long r10 = (long) r1     // Catch: java.lang.Throwable -> L38
            long r8 = r8 + r10
            r1 = r0
            r1.u(r2, r4, r6, r8)     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            goto L3b
        L38:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L3b:
            return
    }

    @Override // F0.t
    public final void g(F0.y r12, F0.y r13) {
            r11 = this;
            y.y r0 = r11.f7934c
            if (r0 == 0) goto L135
            F0.y r1 = r0.f7984h
            long r1 = r1.f1290b
            long r3 = r13.f1290b
            boolean r1 = z0.C1002F.a(r1, r3)
            r2 = 0
            if (r1 == 0) goto L20
            F0.y r1 = r0.f7984h
            z0.F r1 = r1.f1291c
            z0.F r3 = r13.f1291c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L1e
            goto L20
        L1e:
            r1 = r2
            goto L21
        L20:
            r1 = 1
        L21:
            r0.f7984h = r13
            java.util.ArrayList r3 = r0.f7986j
            int r3 = r3.size()
            r4 = r2
        L2a:
            if (r4 >= r3) goto L42
            java.util.ArrayList r5 = r0.f7986j
            java.lang.Object r5 = r5.get(r4)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r5 = r5.get()
            y.A r5 = (y.inputmethod.InputConnectionC0973A) r5
            if (r5 != 0) goto L3d
            goto L3f
        L3d:
            r5.f7908g = r13
        L3f:
            int r4 = r4 + 1
            goto L2a
        L42:
            y.v r3 = r0.f7989m
            java.lang.Object r4 = r3.f7960c
            monitor-enter(r4)
            r5 = 0
            r3.f7967j = r5     // Catch: java.lang.Throwable -> L132
            r3.f7969l = r5     // Catch: java.lang.Throwable -> L132
            r3.f7968k = r5     // Catch: java.lang.Throwable -> L132
            r3.f7970m = r5     // Catch: java.lang.Throwable -> L132
            r3.f7971n = r5     // Catch: java.lang.Throwable -> L132
            monitor-exit(r4)
            boolean r3 = D1.i.a(r12, r13)
            r4 = -1
            if (r3 == 0) goto L94
            if (r1 == 0) goto L135
            y.s r12 = r0.f7978b
            long r1 = r13.f1290b
            int r7 = z0.C1002F.e(r1)
            long r1 = r13.f1290b
            int r8 = z0.C1002F.d(r1)
            F0.y r13 = r0.f7984h
            z0.F r13 = r13.f1291c
            if (r13 == 0) goto L78
            long r1 = r13.f8107a
            int r13 = z0.C1002F.e(r1)
            r9 = r13
            goto L79
        L78:
            r9 = r4
        L79:
            F0.y r13 = r0.f7984h
            z0.F r13 = r13.f1291c
            if (r13 == 0) goto L85
            long r0 = r13.f8107a
            int r4 = z0.C1002F.d(r0)
        L85:
            r10 = r4
            android.view.inputmethod.InputMethodManager r5 = r12.t()
            java.lang.Object r12 = r12.f7949e
            r6 = r12
            android.view.View r6 = (android.view.View) r6
            r5.updateSelection(r6, r7, r8, r9, r10)
            goto L135
        L94:
            if (r12 == 0) goto Lc7
            z0.f r1 = r12.f1289a
            java.lang.String r1 = r1.f8132a
            z0.f r3 = r13.f1289a
            java.lang.String r3 = r3.f8132a
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto Lb8
            long r5 = r12.f1290b
            long r7 = r13.f1290b
            boolean r1 = z0.C1002F.a(r5, r7)
            if (r1 == 0) goto Lc7
            z0.F r12 = r12.f1291c
            z0.F r13 = r13.f1291c
            boolean r12 = D1.i.a(r12, r13)
            if (r12 != 0) goto Lc7
        Lb8:
            y.s r12 = r0.f7978b
            android.view.inputmethod.InputMethodManager r13 = r12.t()
            java.lang.Object r12 = r12.f7949e
            android.view.View r12 = (android.view.View) r12
            r13.restartInput(r12)
            goto L135
        Lc7:
            java.util.ArrayList r12 = r0.f7986j
            int r12 = r12.size()
        Lcd:
            if (r2 >= r12) goto L135
            java.util.ArrayList r13 = r0.f7986j
            java.lang.Object r13 = r13.get(r2)
            java.lang.ref.WeakReference r13 = (java.lang.ref.WeakReference) r13
            java.lang.Object r13 = r13.get()
            y.A r13 = (y.inputmethod.InputConnectionC0973A) r13
            if (r13 == 0) goto L12f
            F0.y r1 = r0.f7984h
            y.s r3 = r0.f7978b
            boolean r5 = r13.f7912k
            if (r5 != 0) goto Le8
            goto L12f
        Le8:
            r13.f7908g = r1
            boolean r5 = r13.f7910i
            if (r5 == 0) goto Lff
            int r13 = r13.f7909h
            android.view.inputmethod.ExtractedText r5 = Y.h.f(r1)
            android.view.inputmethod.InputMethodManager r6 = r3.t()
            java.lang.Object r7 = r3.f7949e
            android.view.View r7 = (android.view.View) r7
            r6.updateExtractedText(r7, r13, r5)
        Lff:
            z0.F r13 = r1.f1291c
            if (r13 == 0) goto L10b
            long r5 = r13.f8107a
            int r13 = z0.C1002F.e(r5)
            r9 = r13
            goto L10c
        L10b:
            r9 = r4
        L10c:
            z0.F r13 = r1.f1291c
            if (r13 == 0) goto L118
            long r5 = r13.f8107a
            int r13 = z0.C1002F.d(r5)
            r10 = r13
            goto L119
        L118:
            r10 = r4
        L119:
            long r5 = r1.f1290b
            int r7 = z0.C1002F.e(r5)
            int r8 = z0.C1002F.d(r5)
            android.view.inputmethod.InputMethodManager r5 = r3.t()
            java.lang.Object r13 = r3.f7949e
            r6 = r13
            android.view.View r6 = (android.view.View) r6
            r5.updateSelection(r6, r7, r8, r9, r10)
        L12f:
            int r2 = r2 + 1
            goto Lcd
        L132:
            r12 = move-exception
            monitor-exit(r4)
            throw r12
        L135:
            return
    }

    @Override // F0.t
    public final void h() {
            r1 = this;
            r0 = 0
            r1.j(r0)
            return
    }

    public final P1.q i() {
            r4 = this;
            P1.v r0 = r4.f7935d
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = x.AbstractC0971d.f7784a
            if (r0 != 0) goto Lb
            r0 = 0
            return r0
        Lb:
            r0 = 1
            r1 = 0
            r2 = 3
            r3 = 2
            P1.v r0 = P1.w.a(r0, r1, r2, r3)
            r4.f7935d = r0
            return r0
    }

    public final void j(O0.g r5) {
            r4 = this;
            y.u r0 = r4.f7932a
            if (r0 != 0) goto L5
            return
        L5:
            y.e r1 = new y.e
            r2 = 0
            r1.<init>(r5, r4, r0, r2)
            boolean r5 = r0.f2873p
            if (r5 != 0) goto L10
            goto L1f
        L10:
            M1.w r5 = r0.k0()
            y.t r3 = new y.t
            r3.<init>(r0, r1, r2)
            r0 = 1
            r1 = 4
            M1.k0 r2 = M1.AbstractC0157x.p(r5, r2, r1, r3, r0)
        L1f:
            r4.f7933b = r2
            return
    }

    public final void k(y.u r3) {
            r2 = this;
            y.u r0 = r2.f7932a
            if (r0 != r3) goto L8
            r3 = 0
            r2.f7932a = r3
            return
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected textInputModifierNode to be "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " but was "
            r0.append(r3)
            y.u r3 = r2.f7932a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
