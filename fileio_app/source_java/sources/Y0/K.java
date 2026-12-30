package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class K extends Y0.J {

    /* renamed from: m  reason: collision with root package name */
    public T0.a f3141m;

    public K(Y0.S r1, android.view.WindowInsets r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f3141m = r1
            return
    }

    @Override // Y0.O
    public Y0.S b() {
            r2 = this;
            android.view.WindowInsets r0 = r2.f3136c
            android.view.WindowInsets r0 = r0.consumeStableInsets()
            r1 = 0
            Y0.S r0 = Y0.S.b(r1, r0)
            return r0
    }

    @Override // Y0.O
    public Y0.S c() {
            r2 = this;
            android.view.WindowInsets r0 = r2.f3136c
            android.view.WindowInsets r0 = r0.consumeSystemWindowInsets()
            r1 = 0
            Y0.S r0 = Y0.S.b(r1, r0)
            return r0
    }

    @Override // Y0.O
    public final T0.a i() {
            r4 = this;
            T0.a r0 = r4.f3141m
            if (r0 != 0) goto L1c
            android.view.WindowInsets r0 = r4.f3136c
            int r1 = r0.getStableInsetLeft()
            int r2 = r0.getStableInsetTop()
            int r3 = r0.getStableInsetRight()
            int r0 = r0.getStableInsetBottom()
            T0.a r0 = T0.a.b(r1, r2, r3, r0)
            r4.f3141m = r0
        L1c:
            T0.a r0 = r4.f3141m
            return r0
    }

    @Override // Y0.O
    public boolean m() {
            r1 = this;
            android.view.WindowInsets r0 = r1.f3136c
            boolean r0 = r0.isConsumed()
            return r0
    }

    @Override // Y0.O
    public void r(T0.a r1) {
            r0 = this;
            r0.f3141m = r1
            return
    }
}
