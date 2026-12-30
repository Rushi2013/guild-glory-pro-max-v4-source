package r0;
/* renamed from: r0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0832m extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6824e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0.C0851w f6825f;

    public /* synthetic */ C0832m(r0.C0851w r1, int r2) {
            r0 = this;
            r0.f6824e = r2
            r0.f6825f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f6824e
            switch(r0) {
                case 0: goto L1d2;
                case 1: goto L3f;
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            M1.w r11 = (M1.InterfaceC0156w) r11
            r0.X r0 = new r0.X
            r0.w r1 = r10.f6825f
            F0.z r2 = r1.getTextInputService()
            r0.<init>(r1, r2, r11)
            return r0
        L13:
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r0.w r0 = r10.f6825f
            android.os.Handler r1 = r0.getHandler()
            if (r1 == 0) goto L22
            android.os.Looper r1 = r1.getLooper()
            goto L23
        L22:
            r1 = 0
        L23:
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r1 != r2) goto L2d
            r11.invoke()
            goto L3c
        L2d:
            android.os.Handler r0 = r0.getHandler()
            if (r0 == 0) goto L3c
            O0.z r1 = new O0.z
            r2 = 1
            r1.<init>(r11, r2)
            r0.post(r1)
        L3c:
            r1.m r11 = r1.C0871m.f7018a
            return r11
        L3f:
            i0.b r11 = (i0.b) r11
            android.view.KeyEvent r11 = r11.f4206a
            r0.w r0 = r10.f6825f
            r0.getClass()
            long r1 = i0.c.u(r11)
            long r3 = i0.C0367a.f4198h
            boolean r3 = i0.C0367a.a(r1, r3)
            r4 = 1
            r5 = 2
            r6 = 0
            if (r3 == 0) goto L67
            boolean r1 = r11.isShiftPressed()
            if (r1 == 0) goto L5f
            r1 = r5
            goto L60
        L5f:
            r1 = r4
        L60:
            X.b r2 = new X.b
            r2.<init>(r1)
            goto Lf7
        L67:
            long r7 = i0.C0367a.f4196f
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto L77
            X.b r2 = new X.b
            r1 = 4
            r2.<init>(r1)
            goto Lf7
        L77:
            long r7 = i0.C0367a.f4195e
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto L87
            X.b r2 = new X.b
            r1 = 3
            r2.<init>(r1)
            goto Lf7
        L87:
            long r7 = i0.C0367a.f4193c
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto L91
            r3 = r4
            goto L97
        L91:
            long r7 = i0.C0367a.f4201k
            boolean r3 = i0.C0367a.a(r1, r7)
        L97:
            if (r3 == 0) goto La0
            X.b r2 = new X.b
            r1 = 5
            r2.<init>(r1)
            goto Lf7
        La0:
            long r7 = i0.C0367a.f4194d
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto Laa
            r3 = r4
            goto Lb0
        Laa:
            long r7 = i0.C0367a.f4202l
            boolean r3 = i0.C0367a.a(r1, r7)
        Lb0:
            if (r3 == 0) goto Lb9
            X.b r2 = new X.b
            r1 = 6
            r2.<init>(r1)
            goto Lf7
        Lb9:
            long r7 = i0.C0367a.f4197g
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto Lc3
            r3 = r4
            goto Lc9
        Lc3:
            long r7 = i0.C0367a.f4199i
            boolean r3 = i0.C0367a.a(r1, r7)
        Lc9:
            if (r3 == 0) goto Lcd
            r3 = r4
            goto Ld3
        Lcd:
            long r7 = i0.C0367a.f4203m
            boolean r3 = i0.C0367a.a(r1, r7)
        Ld3:
            if (r3 == 0) goto Ldc
            X.b r2 = new X.b
            r1 = 7
            r2.<init>(r1)
            goto Lf7
        Ldc:
            long r7 = i0.C0367a.f4192b
            boolean r3 = i0.C0367a.a(r1, r7)
            if (r3 == 0) goto Le6
            r1 = r4
            goto Lec
        Le6:
            long r7 = i0.C0367a.f4200j
            boolean r1 = i0.C0367a.a(r1, r7)
        Lec:
            if (r1 == 0) goto Lf6
            X.b r2 = new X.b
            r1 = 8
            r2.<init>(r1)
            goto Lf7
        Lf6:
            r2 = r6
        Lf7:
            if (r2 == 0) goto L1cf
            int r11 = i0.c.A(r11)
            boolean r11 = Y.h.o(r11, r5)
            if (r11 != 0) goto L105
            goto L1cf
        L105:
            Y.e r11 = r0.x()
            X.h r1 = r0.getFocusOwner()
            r0.s r3 = new r0.s
            r7 = 1
            r3.<init>(r2, r7)
            androidx.compose.ui.focus.b r1 = (androidx.compose.ui.focus.b) r1
            int r7 = r2.f3041a
            java.lang.Boolean r1 = r1.c(r7, r11, r3)
            if (r1 == 0) goto L122
            boolean r1 = r1.booleanValue()
            goto L123
        L122:
            r1 = r4
        L123:
            if (r1 == 0) goto L129
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            goto L1d1
        L129:
            boolean r1 = X.b.a(r7, r4)
            if (r1 == 0) goto L131
            r1 = r4
            goto L135
        L131:
            boolean r1 = X.b.a(r7, r5)
        L135:
            if (r1 != 0) goto L13b
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            goto L1d1
        L13b:
            java.lang.Integer r1 = X.d.J(r7)
            if (r1 == 0) goto L1c7
            int r1 = r1.intValue()
            if (r11 == 0) goto L14c
            android.graphics.Rect r11 = Z.J.z(r11)
            goto L14d
        L14c:
            r11 = r6
        L14d:
            if (r11 == 0) goto L1bf
            r3 = r0
        L150:
            if (r3 == 0) goto L17c
            android.view.FocusFinder r5 = android.view.FocusFinder.getInstance()
            android.view.View r8 = r0.getRootView()
            java.lang.String r9 = "null cannot be cast to non-null type android.view.ViewGroup"
            D1.i.c(r8, r9)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            android.view.View r3 = r5.findNextFocus(r8, r3, r1)
            if (r3 == 0) goto L150
            boolean r5 = r3.equals(r0)
            if (r5 == 0) goto L16e
            goto L17d
        L16e:
            android.view.ViewParent r5 = r3.getParent()
        L172:
            if (r5 == 0) goto L17d
            if (r5 != r0) goto L177
            goto L150
        L177:
            android.view.ViewParent r5 = r5.getParent()
            goto L172
        L17c:
            r3 = r6
        L17d:
            boolean r5 = D1.i.a(r3, r0)
            if (r5 != 0) goto L184
            goto L185
        L184:
            r3 = r6
        L185:
            if (r3 == 0) goto L194
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r11 = X.d.E(r3, r1, r11)
            if (r11 == 0) goto L194
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            goto L1d1
        L194:
            X.h r11 = r0.getFocusOwner()
            androidx.compose.ui.focus.b r11 = (androidx.compose.ui.focus.b) r11
            r1 = 0
            boolean r11 = r11.a(r7, r1, r1)
            if (r11 != 0) goto L1a4
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            goto L1d1
        L1a4:
            X.h r11 = r0.getFocusOwner()
            r0.s r0 = new r0.s
            r1 = 0
            r0.<init>(r2, r1)
            androidx.compose.ui.focus.b r11 = (androidx.compose.ui.focus.b) r11
            java.lang.Boolean r11 = r11.c(r7, r6, r0)
            if (r11 == 0) goto L1ba
            boolean r4 = r11.booleanValue()
        L1ba:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r4)
            goto L1d1
        L1bf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid rect"
            r11.<init>(r0)
            throw r11
        L1c7:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid focus direction"
            r11.<init>(r0)
            throw r11
        L1cf:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
        L1d1:
            return r11
        L1d2:
            h0.a r11 = (h0.C0357a) r11
            int r11 = r11.f4173a
            r0 = 0
            r1 = 1
            if (r11 != r1) goto L1dc
            r2 = r1
            goto L1dd
        L1dc:
            r2 = r0
        L1dd:
            r0.w r3 = r10.f6825f
            if (r2 == 0) goto L1e6
            boolean r0 = r3.isInTouchMode()
            goto L1f5
        L1e6:
            r2 = 2
            if (r11 != r2) goto L1f5
            boolean r11 = r3.isInTouchMode()
            if (r11 == 0) goto L1f4
            boolean r0 = r3.requestFocusFromTouch()
            goto L1f5
        L1f4:
            r0 = r1
        L1f5:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
    }
}
