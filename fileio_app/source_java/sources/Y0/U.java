package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U extends Y0.T {
    @Override // Y.f
    public final void y(boolean r2) {
            r1 = this;
            android.view.Window r0 = r1.f3150c
            if (r2 == 0) goto L1c
            r2 = 134217728(0x8000000, float:3.85186E-34)
            r0.clearFlags(r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r2)
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 | 16
            r2.setSystemUiVisibility(r0)
            goto L29
        L1c:
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 & (-17)
            r2.setSystemUiVisibility(r0)
        L29:
            return
    }
}
