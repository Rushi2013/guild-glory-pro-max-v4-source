package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class T extends Y.f {

    /* renamed from: c  reason: collision with root package name */
    public final android.view.Window f3150c;

    public T(android.view.Window r1) {
            r0 = this;
            r0.<init>()
            r0.f3150c = r1
            return
    }

    @Override // Y.f
    public final void z(boolean r2) {
            r1 = this;
            android.view.Window r0 = r1.f3150c
            if (r2 == 0) goto L1c
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r0.clearFlags(r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r2)
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r2.setSystemUiVisibility(r0)
            goto L29
        L1c:
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            r2.setSystemUiVisibility(r0)
        L29:
            return
    }
}
