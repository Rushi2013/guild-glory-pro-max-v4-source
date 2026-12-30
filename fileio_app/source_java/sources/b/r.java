package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends Y.f {
    @Override // Y.f
    public void B(b.I r1, b.I r2, android.view.Window r3, android.view.View r4, boolean r5, boolean r6) {
            r0 = this;
            java.lang.String r6 = "statusBarStyle"
            D1.i.e(r1, r6)
            java.lang.String r1 = "navigationBarStyle"
            D1.i.e(r2, r1)
            java.lang.String r1 = "window"
            D1.i.e(r3, r1)
            java.lang.String r1 = "view"
            D1.i.e(r4, r1)
            r1 = 0
            Y.h.G(r3, r1)
            r3.setStatusBarColor(r1)
            r3.setNavigationBarColor(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L2d
            Y0.m r1 = new Y0.m
            r6 = 13
            r1.<init>(r6, r4)
            r1.f3172f = r4
        L2d:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 35
            if (r1 < r4) goto L39
            Y0.W r1 = new Y0.W
            r1.<init>(r3)
            goto L50
        L39:
            if (r1 < r2) goto L41
            Y0.V r1 = new Y0.V
            r1.<init>(r3)
            goto L50
        L41:
            r2 = 26
            if (r1 < r2) goto L4b
            Y0.U r1 = new Y0.U
            r1.<init>(r3)
            goto L50
        L4b:
            Y0.T r1 = new Y0.T
            r1.<init>(r3)
        L50:
            r2 = r5 ^ 1
            r1.z(r2)
            return
    }
}
