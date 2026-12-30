package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class M extends Y0.L {

    /* renamed from: n  reason: collision with root package name */
    public T0.a f3142n;

    /* renamed from: o  reason: collision with root package name */
    public T0.a f3143o;

    /* renamed from: p  reason: collision with root package name */
    public T0.a f3144p;

    public M(Y0.S r1, android.view.WindowInsets r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f3142n = r1
            r0.f3143o = r1
            r0.f3144p = r1
            return
    }

    @Override // Y0.O
    public T0.a h() {
            r1 = this;
            T0.a r0 = r1.f3143o
            if (r0 != 0) goto L10
            android.view.WindowInsets r0 = r1.f3136c
            android.graphics.Insets r0 = A0.j.t(r0)
            T0.a r0 = T0.a.c(r0)
            r1.f3143o = r0
        L10:
            T0.a r0 = r1.f3143o
            return r0
    }

    @Override // Y0.O
    public T0.a j() {
            r1 = this;
            T0.a r0 = r1.f3142n
            if (r0 != 0) goto L10
            android.view.WindowInsets r0 = r1.f3136c
            android.graphics.Insets r0 = A0.j.x(r0)
            T0.a r0 = T0.a.c(r0)
            r1.f3142n = r0
        L10:
            T0.a r0 = r1.f3142n
            return r0
    }

    @Override // Y0.O
    public T0.a l() {
            r1 = this;
            T0.a r0 = r1.f3144p
            if (r0 != 0) goto L10
            android.view.WindowInsets r0 = r1.f3136c
            android.graphics.Insets r0 = A0.j.d(r0)
            T0.a r0 = T0.a.c(r0)
            r1.f3144p = r0
        L10:
            T0.a r0 = r1.f3144p
            return r0
    }

    @Override // Y0.K, Y0.O
    public void r(T0.a r1) {
            r0 = this;
            return
    }
}
