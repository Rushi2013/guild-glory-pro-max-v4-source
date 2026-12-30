package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class u extends b.t {
    @Override // b.s, Y.f
    public void B(b.I r2, b.I r3, android.view.Window r4, android.view.View r5, boolean r6, boolean r7) {
            r1 = this;
            java.lang.String r0 = "statusBarStyle"
            D1.i.e(r2, r0)
            java.lang.String r2 = "navigationBarStyle"
            D1.i.e(r3, r2)
            java.lang.String r2 = "window"
            D1.i.e(r4, r2)
            java.lang.String r2 = "view"
            D1.i.e(r5, r2)
            r2 = 0
            Y.h.G(r4, r2)
            r4.setStatusBarColor(r2)
            r4.setNavigationBarColor(r2)
            Z.r.k(r4)
            Z.r.q(r4)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L33
            Y0.m r2 = new Y0.m
            r0 = 13
            r2.<init>(r0, r5)
            r2.f3172f = r5
        L33:
            int r2 = android.os.Build.VERSION.SDK_INT
            r5 = 35
            if (r2 < r5) goto L3f
            Y0.W r2 = new Y0.W
            r2.<init>(r4)
            goto L56
        L3f:
            if (r2 < r3) goto L47
            Y0.V r2 = new Y0.V
            r2.<init>(r4)
            goto L56
        L47:
            r3 = 26
            if (r2 < r3) goto L51
            Y0.U r2 = new Y0.U
            r2.<init>(r4)
            goto L56
        L51:
            Y0.T r2 = new Y0.T
            r2.<init>(r4)
        L56:
            r3 = r6 ^ 1
            r2.z(r3)
            r3 = r7 ^ 1
            r2.y(r3)
            return
    }
}
