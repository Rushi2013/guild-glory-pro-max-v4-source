package r0;
/* renamed from: r0.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0838p extends D1.g implements kotlin.jvm.functions.Function1 {

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ int f6864l;

    public /* synthetic */ C0838p(int r8, java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13, int r14) {
            r7 = this;
            r7.f6864l = r14
            r0 = r7
            r1 = r8
            r2 = r13
            r3 = r10
            r4 = r9
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f6864l
            switch(r0) {
                case 0: goto L157;
                case 1: goto Lfa;
                default: goto L5;
            }
        L5:
            i0.b r10 = (i0.b) r10
            android.view.KeyEvent r10 = r10.f4206a
            java.lang.Object r0 = r9.f924e
            w.d0 r0 = (w.d0) r0
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L75
            int r1 = r10.getUnicodeChar()
            boolean r1 = java.lang.Character.isISOControl(r1)
            if (r1 != 0) goto L75
            w.D r1 = r0.f7499i
            r1.getClass()
            int r4 = r10.getUnicodeChar()
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r4
            if (r5 == 0) goto L3c
            r5 = 2147483647(0x7fffffff, float:NaN)
            r4 = r4 & r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.f7368a = r4
            r5 = r2
            goto L5c
        L3c:
            java.lang.Integer r5 = r1.f7368a
            if (r5 == 0) goto L58
            r1.f7368a = r2
            int r1 = r5.intValue()
            int r1 = android.view.KeyCharacterMap.getDeadChar(r1, r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            if (r1 != 0) goto L51
            r5 = r2
        L51:
            if (r5 != 0) goto L5c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            goto L5c
        L58:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
        L5c:
            if (r5 == 0) goto L75
            int r1 = r5.intValue()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r1 = r4.appendCodePoint(r1)
            java.lang.String r1 = r1.toString()
            F0.a r4 = new F0.a
            r4.<init>(r1, r3)
            goto L76
        L75:
            r4 = r2
        L76:
            A.k0 r1 = r0.f7496f
            boolean r5 = r0.f7494d
            r6 = 0
            if (r4 == 0) goto L8c
            if (r5 == 0) goto L89
            java.util.List r10 = Y.f.v(r4)
            r0.a(r10)
            r1.f164a = r2
            goto L8a
        L89:
            r3 = r6
        L8a:
            r6 = r3
            goto Lf5
        L8c:
            int r2 = i0.c.A(r10)
            r4 = 2
            boolean r2 = Y.h.o(r2, r4)
            if (r2 != 0) goto L98
            goto Lf5
        L98:
            w.J r2 = r0.f7500j
            int r10 = r2.a(r10)
            if (r10 == 0) goto Lf5
            r2 = 1
            r4 = 0
            switch(r10) {
                case 1: goto La7;
                case 2: goto La7;
                case 3: goto La7;
                case 4: goto La7;
                case 5: goto La7;
                case 6: goto La7;
                case 7: goto La7;
                case 8: goto La7;
                case 9: goto La7;
                case 10: goto La7;
                case 11: goto La7;
                case 12: goto La7;
                case 13: goto La7;
                case 14: goto La7;
                case 15: goto La7;
                case 16: goto La7;
                case 17: goto La7;
                case 18: goto La8;
                case 19: goto La8;
                case 20: goto La8;
                case 21: goto La8;
                case 22: goto La8;
                case 23: goto La8;
                case 24: goto La8;
                case 25: goto La8;
                case 26: goto La7;
                case 27: goto La7;
                case 28: goto La7;
                case 29: goto La7;
                case 30: goto La7;
                case 31: goto La7;
                case 32: goto La7;
                case 33: goto La7;
                case 34: goto La7;
                case 35: goto La7;
                case 36: goto La7;
                case 37: goto La7;
                case 38: goto La7;
                case 39: goto La7;
                case 40: goto La7;
                case 41: goto La7;
                case 42: goto La7;
                case 43: goto La7;
                case 44: goto La8;
                case 45: goto La8;
                case 46: goto La8;
                case 47: goto La8;
                case 48: goto La8;
                default: goto La5;
            }
        La5:
            r10 = 0
            throw r10
        La7:
            r2 = r4
        La8:
            if (r2 == 0) goto Lad
            if (r5 != 0) goto Lad
            goto Lf5
        Lad:
            D1.p r2 = new D1.p
            r2.<init>()
            r2.f939d = r3
            G.r0 r4 = new G.r0
            r4.<init>(r10, r0, r2)
            A.W r10 = new A.W
            w.Q r5 = r0.f7491a
            w.p0 r5 = r5.d()
            F0.y r6 = r0.f7493c
            D.N r7 = r0.f7497g
            r10.<init>(r6, r7, r5, r1)
            r4.invoke(r10)
            long r4 = r10.f72f
            long r7 = r6.f1290b
            boolean r1 = z0.C1002F.a(r4, r7)
            if (r1 == 0) goto Ldf
            z0.f r1 = r10.f73g
            z0.f r4 = r6.f1289a
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto Led
        Ldf:
            long r4 = r10.f72f
            z0.f r10 = r10.f73g
            r1 = 4
            F0.y r10 = F0.y.a(r6, r10, r4, r1)
            kotlin.jvm.functions.Function1 r1 = r0.f7501k
            r1.invoke(r10)
        Led:
            w.q0 r10 = r0.f7498h
            if (r10 == 0) goto Lf3
            r10.f7669f = r3
        Lf3:
            boolean r6 = r2.f939d
        Lf5:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r6)
            return r10
        Lfa:
            X.b r10 = (X.b) r10
            int r10 = r10.f3041a
            java.lang.Object r0 = r9.f924e
            r0.w r0 = (r0.C0851w) r0
            r0.getClass()
            r1 = 7
            boolean r1 = X.b.a(r10, r1)
            r2 = 0
            if (r1 != 0) goto L152
            r1 = 8
            boolean r1 = X.b.a(r10, r1)
            if (r1 == 0) goto L116
            goto L152
        L116:
            java.lang.Integer r10 = X.d.J(r10)
            if (r10 == 0) goto L14a
            int r10 = r10.intValue()
            Y.e r1 = r0.x()
            if (r1 == 0) goto L12b
            android.graphics.Rect r1 = Z.J.z(r1)
            goto L12c
        L12b:
            r1 = 0
        L12c:
            android.view.FocusFinder r3 = android.view.FocusFinder.getInstance()
            if (r1 != 0) goto L13b
            android.view.View r4 = r0.findFocus()
            android.view.View r0 = r3.findNextFocus(r0, r4, r10)
            goto L13f
        L13b:
            android.view.View r0 = r3.findNextFocusFromRect(r0, r1, r10)
        L13f:
            if (r0 == 0) goto L152
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            boolean r2 = X.d.E(r0, r10, r1)
            goto L152
        L14a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid focus direction"
            r10.<init>(r0)
            throw r10
        L152:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r2)
            return r10
        L157:
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            java.lang.Object r0 = r9.f924e
            r0.w r0 = (r0.C0851w) r0
            I.d r0 = r0.s0
            boolean r1 = r0.h(r10)
            if (r1 != 0) goto L168
            r0.b(r10)
        L168:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
