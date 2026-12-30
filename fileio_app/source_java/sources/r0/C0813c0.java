package r0;
/* renamed from: r0.c0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0813c0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6778e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6779f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6780g;

    public /* synthetic */ C0813c0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6778e = r2
            r0.f6780g = r1
            r0.f6779f = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f6778e
            switch(r0) {
                case 0: goto L147;
                case 1: goto L133;
                case 2: goto Lf0;
                case 3: goto Ldb;
                case 4: goto Laa;
                case 5: goto L17;
                default: goto L5;
            }
        L5:
            G.I r5 = (G.I) r5
            m.H r5 = new m.H
            java.lang.Object r0 = r4.f6780g
            G.c0 r0 = (G.InterfaceC0088c0) r0
            java.lang.Object r1 = r4.f6779f
            q.i r1 = (q.C0735i) r1
            r2 = 9
            r5.<init>(r0, r2, r1)
            return r5
        L17:
            i0.b r5 = (i0.b) r5
            android.view.KeyEvent r5 = r5.f4206a
            android.view.InputDevice r0 = r5.getDevice()
            r1 = 0
            if (r0 != 0) goto L24
            goto La5
        L24:
            r2 = 513(0x201, float:7.19E-43)
            boolean r2 = r0.supportsSource(r2)
            if (r2 != 0) goto L2e
            goto La5
        L2e:
            boolean r0 = r0.isVirtual()
            if (r0 == 0) goto L36
            goto La5
        L36:
            int r0 = i0.c.A(r5)
            r2 = 2
            boolean r0 = Y.h.o(r0, r2)
            if (r0 != 0) goto L42
            goto La5
        L42:
            int r0 = r5.getSource()
            r2 = 257(0x101, float:3.6E-43)
            if (r0 != r2) goto L4b
            goto La5
        L4b:
            r0 = 19
            boolean r0 = w.N.i(r5, r0)
            java.lang.Object r2 = r4.f6780g
            X.h r2 = (X.h) r2
            if (r0 == 0) goto L5f
            r5 = 5
            androidx.compose.ui.focus.b r2 = (androidx.compose.ui.focus.b) r2
            boolean r1 = r2.d(r5)
            goto La5
        L5f:
            r0 = 20
            boolean r0 = w.N.i(r5, r0)
            if (r0 == 0) goto L6f
            r5 = 6
            androidx.compose.ui.focus.b r2 = (androidx.compose.ui.focus.b) r2
            boolean r1 = r2.d(r5)
            goto La5
        L6f:
            r0 = 21
            boolean r0 = w.N.i(r5, r0)
            if (r0 == 0) goto L7f
            r5 = 3
            androidx.compose.ui.focus.b r2 = (androidx.compose.ui.focus.b) r2
            boolean r1 = r2.d(r5)
            goto La5
        L7f:
            r0 = 22
            boolean r0 = w.N.i(r5, r0)
            if (r0 == 0) goto L8f
            r5 = 4
            androidx.compose.ui.focus.b r2 = (androidx.compose.ui.focus.b) r2
            boolean r1 = r2.d(r5)
            goto La5
        L8f:
            r0 = 23
            boolean r5 = w.N.i(r5, r0)
            if (r5 == 0) goto La5
            java.lang.Object r5 = r4.f6779f
            w.Q r5 = (w.Q) r5
            r0.S0 r5 = r5.f7406c
            if (r5 == 0) goto La4
            r0.n0 r5 = (r0.C0835n0) r5
            r5.b()
        La4:
            r1 = 1
        La5:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            return r5
        Laa:
            i0.b r5 = (i0.b) r5
            android.view.KeyEvent r5 = r5.f4206a
            java.lang.Object r0 = r4.f6780g
            w.Q r0 = (w.Q) r0
            w.G r0 = r0.a()
            w.G r1 = w.EnumC0936G.f7375e
            if (r0 != r1) goto Ld5
            int r0 = r5.getKeyCode()
            r1 = 4
            if (r0 != r1) goto Ld5
            int r5 = i0.c.A(r5)
            r0 = 1
            boolean r5 = Y.h.o(r5, r0)
            if (r5 == 0) goto Ld5
            java.lang.Object r5 = r4.f6779f
            A.b0 r5 = (A.b0) r5
            r1 = 0
            r5.e(r1)
            goto Ld6
        Ld5:
            r0 = 0
        Ld6:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        Ldb:
            G.I r5 = (G.I) r5
            java.lang.Object r5 = r4.f6780g
            t.I r5 = (t.I) r5
            java.util.LinkedHashSet r0 = r5.f7210c
            java.lang.Object r1 = r4.f6779f
            r0.remove(r1)
            m.H r0 = new m.H
            r2 = 8
            r0.<init>(r5, r2, r1)
            return r0
        Lf0:
            r0.l r5 = (r0.C0830l) r5
            java.lang.Object r0 = r4.f6780g
            r0.s1 r0 = (r0.s1) r0
            boolean r1 = r0.f6886f
            if (r1 != 0) goto L130
            androidx.lifecycle.u r5 = r5.f6815a
            androidx.lifecycle.p r5 = r5.getLifecycle()
            java.lang.Object r1 = r4.f6779f
            O.o r1 = (O.o) r1
            r0.f6888h = r1
            androidx.lifecycle.p r2 = r0.f6887g
            if (r2 != 0) goto L110
            r0.f6887g = r5
            r5.a(r0)
            goto L130
        L110:
            androidx.lifecycle.w r5 = (androidx.lifecycle.w) r5
            androidx.lifecycle.o r5 = r5.f3678c
            androidx.lifecycle.o r2 = androidx.lifecycle.EnumC0255o.f3669f
            int r5 = r5.compareTo(r2)
            if (r5 < 0) goto L130
            r0.r1 r5 = new r0.r1
            r2 = 1
            r5.<init>(r0, r1, r2)
            O.o r1 = new O.o
            r2 = -2000640158(0xffffffff88c0a762, float:-1.1594931E-33)
            r3 = 1
            r1.<init>(r2, r5, r3)
            G.u r5 = r0.f6885e
            r5.j(r1)
        L130:
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L133:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f6780g
            G.l0 r5 = (G.C0106l0) r5
            java.lang.Object r5 = r5.f1476e
            android.view.Choreographer r5 = (android.view.Choreographer) r5
            java.lang.Object r0 = r4.f6779f
            G.C r0 = (G.C) r0
            r5.removeFrameCallback(r0)
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L147:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.Object r5 = r4.f6780g
            r0.b0 r5 = (r0.C0811b0) r5
            java.lang.Object r0 = r4.f6779f
            G.C r0 = (G.C) r0
            java.lang.Object r1 = r5.f6764h
            monitor-enter(r1)
            java.util.ArrayList r5 = r5.f6766j     // Catch: java.lang.Throwable -> L15d
            r5.remove(r0)     // Catch: java.lang.Throwable -> L15d
            monitor-exit(r1)
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L15d:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
    }
}
