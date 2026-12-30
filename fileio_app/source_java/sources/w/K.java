package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K implements w.J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7385a;

    public /* synthetic */ K(int r1) {
            r0 = this;
            r0.f7385a = r1
            r0.<init>()
            return
    }

    @Override // w.J
    public final int a(android.view.KeyEvent r12) {
            r11 = this;
            r0 = 0
            int r1 = r11.f7385a
            switch(r1) {
                case 0: goto L88;
                default: goto L6;
            }
        L6:
            boolean r1 = r12.isShiftPressed()
            if (r1 == 0) goto L46
            boolean r1 = r12.isAltPressed()
            if (r1 == 0) goto L46
            int r1 = r12.getKeyCode()
            long r1 = Y.d.u(r1)
            long r3 = w.X.f7452i
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L25
            r0 = 41
            goto L7f
        L25:
            long r3 = w.X.f7453j
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L30
            r0 = 42
            goto L7f
        L30:
            long r3 = w.X.f7454k
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L3b
            r0 = 33
            goto L7f
        L3b:
            long r3 = w.X.f7455l
            boolean r1 = i0.C0367a.a(r1, r3)
            if (r1 == 0) goto L7f
            r0 = 34
            goto L7f
        L46:
            boolean r1 = r12.isAltPressed()
            if (r1 == 0) goto L7f
            int r1 = r12.getKeyCode()
            long r1 = Y.d.u(r1)
            long r3 = w.X.f7452i
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L5f
            r0 = 9
            goto L7f
        L5f:
            long r3 = w.X.f7453j
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L6a
            r0 = 10
            goto L7f
        L6a:
            long r3 = w.X.f7454k
            boolean r3 = i0.C0367a.a(r1, r3)
            if (r3 == 0) goto L75
            r0 = 15
            goto L7f
        L75:
            long r3 = w.X.f7455l
            boolean r1 = i0.C0367a.a(r1, r3)
            if (r1 == 0) goto L7f
            r0 = 16
        L7f:
            if (r0 != 0) goto L87
            s.o r0 = w.M.f7387a
            int r0 = r0.a(r12)
        L87:
            return r0
        L88:
            int r1 = w.L.f7386k
            boolean r1 = r12.isCtrlPressed()
            r2 = 47
            if (r1 == 0) goto Lab
            boolean r1 = r12.isShiftPressed()
            if (r1 == 0) goto Lab
            int r12 = r12.getKeyCode()
            long r3 = Y.d.u(r12)
            long r5 = w.X.f7450g
            boolean r12 = i0.C0367a.a(r3, r5)
            if (r12 == 0) goto L232
        La8:
            r0 = r2
            goto L232
        Lab:
            boolean r1 = r12.isCtrlPressed()
            r3 = 1
            r4 = 19
            r5 = 17
            r6 = 18
            if (r1 == 0) goto L107
            long r7 = i0.c.u(r12)
            long r9 = w.X.f7445b
            boolean r12 = i0.C0367a.a(r7, r9)
            if (r12 == 0) goto Lc5
            goto Lcb
        Lc5:
            long r9 = w.X.f7460q
            boolean r3 = i0.C0367a.a(r7, r9)
        Lcb:
            if (r3 == 0) goto Ld0
        Lcd:
            r0 = r5
            goto L232
        Ld0:
            long r9 = w.X.f7447d
            boolean r12 = i0.C0367a.a(r7, r9)
            if (r12 == 0) goto Ldb
        Ld8:
            r0 = r6
            goto L232
        Ldb:
            long r5 = w.X.f7449f
            boolean r12 = i0.C0367a.a(r7, r5)
            if (r12 == 0) goto Le6
        Le3:
            r0 = r4
            goto L232
        Le6:
            long r3 = w.X.f7444a
            boolean r12 = i0.C0367a.a(r7, r3)
            if (r12 == 0) goto Lf2
            r0 = 26
            goto L232
        Lf2:
            long r3 = w.X.f7448e
            boolean r12 = i0.C0367a.a(r7, r3)
            if (r12 == 0) goto Lfb
            goto La8
        Lfb:
            long r1 = w.X.f7450g
            boolean r12 = i0.C0367a.a(r7, r1)
            if (r12 == 0) goto L232
            r0 = 46
            goto L232
        L107:
            boolean r1 = r12.isCtrlPressed()
            if (r1 == 0) goto L10f
            goto L232
        L10f:
            boolean r1 = r12.isShiftPressed()
            if (r1 == 0) goto L187
            int r12 = r12.getKeyCode()
            long r1 = Y.d.u(r12)
            long r3 = w.X.f7452i
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L129
            r0 = 27
            goto L232
        L129:
            long r3 = w.X.f7453j
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L135
            r0 = 28
            goto L232
        L135:
            long r3 = w.X.f7454k
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L141
            r0 = 29
            goto L232
        L141:
            long r3 = w.X.f7455l
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L14d
            r0 = 30
            goto L232
        L14d:
            long r3 = w.X.f7456m
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L159
            r0 = 31
            goto L232
        L159:
            long r3 = w.X.f7457n
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L165
            r0 = 32
            goto L232
        L165:
            long r3 = w.X.f7458o
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L171
            r0 = 39
            goto L232
        L171:
            long r3 = w.X.f7459p
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L17d
            r0 = 40
            goto L232
        L17d:
            long r3 = w.X.f7460q
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L232
            goto Ld8
        L187:
            int r12 = r12.getKeyCode()
            long r1 = Y.d.u(r12)
            long r7 = w.X.f7452i
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L19a
            r0 = r3
            goto L232
        L19a:
            long r7 = w.X.f7453j
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1a5
            r0 = 2
            goto L232
        L1a5:
            long r7 = w.X.f7454k
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1b1
            r0 = 11
            goto L232
        L1b1:
            long r7 = w.X.f7455l
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1bd
            r0 = 12
            goto L232
        L1bd:
            long r7 = w.X.f7456m
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1c9
            r0 = 13
            goto L232
        L1c9:
            long r7 = w.X.f7457n
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1d4
            r0 = 14
            goto L232
        L1d4:
            long r7 = w.X.f7458o
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1de
            r0 = 7
            goto L232
        L1de:
            long r7 = w.X.f7459p
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1e9
            r0 = 8
            goto L232
        L1e9:
            long r7 = w.X.f7461r
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1f4
            r0 = 44
            goto L232
        L1f4:
            long r7 = w.X.f7462s
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L1ff
            r0 = 20
            goto L232
        L1ff:
            long r7 = w.X.f7463t
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L20a
            r0 = 21
            goto L232
        L20a:
            long r7 = w.X.f7464u
            boolean r12 = i0.C0367a.a(r1, r7)
            if (r12 == 0) goto L214
            goto Ld8
        L214:
            long r6 = w.X.f7465v
            boolean r12 = i0.C0367a.a(r1, r6)
            if (r12 == 0) goto L21e
            goto Le3
        L21e:
            long r3 = w.X.f7466w
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L228
            goto Lcd
        L228:
            long r3 = w.X.f7467x
            boolean r12 = i0.C0367a.a(r1, r3)
            if (r12 == 0) goto L232
            r0 = 45
        L232:
            return r0
    }
}
