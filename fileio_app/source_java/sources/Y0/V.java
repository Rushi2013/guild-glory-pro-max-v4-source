package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class V extends Y.f {

    /* renamed from: c  reason: collision with root package name */
    public final android.view.WindowInsetsController f3151c;

    /* renamed from: d  reason: collision with root package name */
    public final android.view.Window f3152d;

    public V(android.view.Window r2) {
            r1 = this;
            android.view.WindowInsetsController r0 = Y0.P.b(r2)
            r1.<init>()
            r1.f3151c = r0
            r1.f3152d = r2
            return
    }

    @Override // Y.f
    public final void y(boolean r2) {
            r1 = this;
            android.view.Window r0 = r1.f3152d
            if (r2 == 0) goto L19
            if (r0 == 0) goto L13
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 | 16
            r2.setSystemUiVisibility(r0)
        L13:
            android.view.WindowInsetsController r2 = r1.f3151c
            Y0.P.j(r2)
            goto L2d
        L19:
            if (r0 == 0) goto L28
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 & (-17)
            r2.setSystemUiVisibility(r0)
        L28:
            android.view.WindowInsetsController r2 = r1.f3151c
            Y0.P.k(r2)
        L2d:
            return
    }

    @Override // Y.f
    public final void z(boolean r2) {
            r1 = this;
            android.view.Window r0 = r1.f3152d
            if (r2 == 0) goto L19
            if (r0 == 0) goto L13
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r2.setSystemUiVisibility(r0)
        L13:
            android.view.WindowInsetsController r2 = r1.f3151c
            Y0.P.e(r2)
            goto L2d
        L19:
            if (r0 == 0) goto L28
            android.view.View r2 = r0.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
            r2.setSystemUiVisibility(r0)
        L28:
            android.view.WindowInsetsController r2 = r1.f3151c
            Y0.P.i(r2)
        L2d:
            return
    }
}
