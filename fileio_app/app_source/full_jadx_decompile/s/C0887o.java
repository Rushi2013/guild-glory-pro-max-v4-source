package s;
/* renamed from: s.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0887o implements w.J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7114a;

    public /* synthetic */ C0887o(java.lang.Object r1) {
            r0 = this;
            r0.f7114a = r1
            r0.<init>()
            return
    }

    @Override // w.J
    public int a(android.view.KeyEvent r7) {
            r6 = this;
            boolean r0 = r7.isShiftPressed()
            r1 = 0
            if (r0 == 0) goto L45
            boolean r0 = r7.isCtrlPressed()
            if (r0 == 0) goto L45
            int r0 = r7.getKeyCode()
            long r2 = Y.d.u(r0)
            long r4 = w.X.f7452i
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L21
            r1 = 35
            goto Lf3
        L21:
            long r4 = w.X.f7453j
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L2d
            r1 = 36
            goto Lf3
        L2d:
            long r4 = w.X.f7454k
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L39
            r1 = 38
            goto Lf3
        L39:
            long r4 = w.X.f7455l
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Lf3
            r1 = 37
            goto Lf3
        L45:
            boolean r0 = r7.isCtrlPressed()
            if (r0 == 0) goto Lac
            int r0 = r7.getKeyCode()
            long r2 = Y.d.u(r0)
            long r4 = w.X.f7452i
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L5e
            r1 = 4
            goto Lf3
        L5e:
            long r4 = w.X.f7453j
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L69
            r1 = 3
            goto Lf3
        L69:
            long r4 = w.X.f7454k
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L74
            r1 = 6
            goto Lf3
        L74:
            long r4 = w.X.f7455l
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L7f
            r1 = 5
            goto Lf3
        L7f:
            long r4 = w.X.f7446c
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L8b
            r1 = 20
            goto Lf3
        L8b:
            long r4 = w.X.f7463t
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto L96
            r1 = 23
            goto Lf3
        L96:
            long r4 = w.X.f7462s
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto La1
            r1 = 22
            goto Lf3
        La1:
            long r4 = w.X.f7451h
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Lf3
            r1 = 43
            goto Lf3
        Lac:
            boolean r0 = r7.isShiftPressed()
            if (r0 == 0) goto Ld0
            int r0 = r7.getKeyCode()
            long r2 = Y.d.u(r0)
            long r4 = w.X.f7458o
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Lc5
            r1 = 41
            goto Lf3
        Lc5:
            long r4 = w.X.f7459p
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Lf3
            r1 = 42
            goto Lf3
        Ld0:
            boolean r0 = r7.isAltPressed()
            if (r0 == 0) goto Lf3
            int r0 = r7.getKeyCode()
            long r2 = Y.d.u(r0)
            long r4 = w.X.f7462s
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Le9
            r1 = 24
            goto Lf3
        Le9:
            long r4 = w.X.f7463t
            boolean r0 = i0.C0367a.a(r2, r4)
            if (r0 == 0) goto Lf3
            r1 = 25
        Lf3:
            if (r1 != 0) goto Lfd
            java.lang.Object r0 = r6.f7114a
            w.K r0 = (w.K) r0
            int r1 = r0.a(r7)
        Lfd:
            return r1
    }
}
