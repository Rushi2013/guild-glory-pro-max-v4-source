package G;
/* renamed from: G.l0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0106l0 implements G.X {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1475d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1476e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f1477f;

    public C0106l0(G.X r2) {
            r1 = this;
            r0 = 0
            r1.f1475d = r0
            r1.<init>()
            r1.f1476e = r2
            G.S r2 = new G.S
            r2.<init>()
            r1.f1477f = r2
            return
    }

    public C0106l0(android.view.Choreographer r2, r0.C0811b0 r3) {
            r1 = this;
            r0 = 1
            r1.f1475d = r0
            r1.<init>()
            r1.f1476e = r2
            r1.f1477f = r3
            return
    }

    @Override // v1.i
    public final v1.i d(v1.h r2) {
            r1 = this;
            int r0 = r1.f1475d
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            v1.i r2 = Y.d.f0(r1, r2)
            return r2
        La:
            v1.i r2 = Y.d.f0(r1, r2)
            return r2
    }

    @Override // v1.i
    public final java.lang.Object g(java.lang.Object r2, kotlin.jvm.functions.Function2 r3) {
            r1 = this;
            int r0 = r1.f1475d
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r3.invoke(r2, r1)
            return r2
        La:
            java.lang.Object r2 = r3.invoke(r2, r1)
            return r2
    }

    @Override // v1.i
    public final v1.g j(v1.h r2) {
            r1 = this;
            int r0 = r1.f1475d
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            v1.g r2 = Y.d.R(r1, r2)
            return r2
        La:
            v1.g r2 = Y.d.R(r1, r2)
            return r2
    }

    @Override // v1.i
    public final v1.i o(v1.i r2) {
            r1 = this;
            int r0 = r1.f1475d
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            v1.i r2 = Y.d.g0(r1, r2)
            return r2
        La:
            v1.i r2 = Y.d.g0(r1, r2)
            return r2
    }

    @Override // G.X
    public final java.lang.Object v(kotlin.jvm.functions.Function1 r7, x1.c r8) {
            r6 = this;
            int r0 = r6.f1475d
            switch(r0) {
                case 0: goto L77;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f1477f
            r0.b0 r0 = (r0.C0811b0) r0
            if (r0 != 0) goto L1d
            v1.i r0 = r8.l()
            v1.e r1 = v1.e.f7353d
            v1.g r0 = r0.j(r1)
            boolean r1 = r0 instanceof r0.C0811b0
            if (r1 == 0) goto L1c
            r0.b0 r0 = (r0.C0811b0) r0
            goto L1d
        L1c:
            r0 = 0
        L1d:
            M1.f r1 = new M1.f
            v1.d r8 = Y.h.w(r8)
            r2 = 1
            r1.<init>(r2, r8)
            r1.q()
            G.C r8 = new G.C
            r8.<init>(r1, r6, r7)
            if (r0 == 0) goto L62
            android.view.Choreographer r7 = r0.f6762f
            java.lang.Object r3 = r6.f1476e
            android.view.Choreographer r3 = (android.view.Choreographer) r3
            boolean r7 = D1.i.a(r7, r3)
            if (r7 == 0) goto L62
            java.lang.Object r7 = r0.f6764h
            monitor-enter(r7)
            java.util.ArrayList r3 = r0.f6766j     // Catch: java.lang.Throwable -> L53
            r3.add(r8)     // Catch: java.lang.Throwable -> L53
            boolean r3 = r0.f6769m     // Catch: java.lang.Throwable -> L53
            if (r3 != 0) goto L55
            r0.f6769m = r2     // Catch: java.lang.Throwable -> L53
            android.view.Choreographer r2 = r0.f6762f     // Catch: java.lang.Throwable -> L53
            r0.a0 r3 = r0.f6770n     // Catch: java.lang.Throwable -> L53
            r2.postFrameCallback(r3)     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r8 = move-exception
            goto L60
        L55:
            monitor-exit(r7)
            r0.c0 r7 = new r0.c0
            r2 = 0
            r7.<init>(r0, r2, r8)
            r1.t(r7)
            goto L72
        L60:
            monitor-exit(r7)
            throw r8
        L62:
            java.lang.Object r7 = r6.f1476e
            android.view.Choreographer r7 = (android.view.Choreographer) r7
            r7.postFrameCallback(r8)
            r0.c0 r7 = new r0.c0
            r0 = 1
            r7.<init>(r6, r0, r8)
            r1.t(r7)
        L72:
            java.lang.Object r7 = r1.p()
            return r7
        L77:
            boolean r0 = r8 instanceof G.C0104k0
            if (r0 == 0) goto L8a
            r0 = r8
            G.k0 r0 = (G.C0104k0) r0
            int r1 = r0.f1473k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L8a
            int r1 = r1 - r2
            r0.f1473k = r1
            goto L8f
        L8a:
            G.k0 r0 = new G.k0
            r0.<init>(r6, r8)
        L8f:
            java.lang.Object r8 = r0.f1471i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f1473k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto Lb1
            if (r2 == r4) goto La9
            if (r2 != r3) goto La1
            Y.d.o0(r8)
            goto L106
        La1:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        La9:
            kotlin.jvm.functions.Function1 r7 = r0.f1470h
            G.l0 r2 = r0.f1469g
            Y.d.o0(r8)
            goto Lf4
        Lb1:
            Y.d.o0(r8)
            java.lang.Object r8 = r6.f1477f
            G.S r8 = (G.S) r8
            r0.f1469g = r6
            r0.f1470h = r7
            r0.f1473k = r4
            java.lang.Object r2 = r8.f1415a
            monitor-enter(r2)
            boolean r5 = r8.f1418d     // Catch: java.lang.Throwable -> L10b
            monitor-exit(r2)
            if (r5 == 0) goto Lc9
            r1.m r8 = r1.C0871m.f7018a
            goto Lf0
        Lc9:
            M1.f r2 = new M1.f
            v1.d r5 = Y.h.w(r0)
            r2.<init>(r4, r5)
            r2.q()
            java.lang.Object r4 = r8.f1415a
            monitor-enter(r4)
            java.util.ArrayList r5 = r8.f1416b     // Catch: java.lang.Throwable -> L108
            r5.add(r2)     // Catch: java.lang.Throwable -> L108
            monitor-exit(r4)
            A.y r4 = new A.y
            r5 = 5
            r4.<init>(r8, r5, r2)
            r2.t(r4)
            java.lang.Object r8 = r2.p()
            if (r8 != r1) goto Lee
            goto Lf0
        Lee:
            r1.m r8 = r1.C0871m.f7018a
        Lf0:
            if (r8 != r1) goto Lf3
            goto L107
        Lf3:
            r2 = r6
        Lf4:
            java.lang.Object r8 = r2.f1476e
            G.X r8 = (G.X) r8
            r2 = 0
            r0.f1469g = r2
            r0.f1470h = r2
            r0.f1473k = r3
            java.lang.Object r8 = r8.v(r7, r0)
            if (r8 != r1) goto L106
            goto L107
        L106:
            r1 = r8
        L107:
            return r1
        L108:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L10b:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
    }
}
