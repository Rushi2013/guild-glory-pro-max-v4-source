package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class G extends Y0.I {

    /* renamed from: c  reason: collision with root package name */
    public final android.view.WindowInsets.Builder f3128c;

    public G() {
            r1 = this;
            r1.<init>()
            android.view.WindowInsets$Builder r0 = A0.j.e()
            r1.f3128c = r0
            return
    }

    public G(Y0.S r1) {
            r0 = this;
            r0.<init>(r1)
            android.view.WindowInsets r1 = r1.a()
            if (r1 == 0) goto Le
            android.view.WindowInsets$Builder r1 = A0.j.f(r1)
            goto L12
        Le:
            android.view.WindowInsets$Builder r1 = A0.j.e()
        L12:
            r0.f3128c = r1
            return
    }

    @Override // Y0.I
    public Y0.S b() {
            r3 = this;
            r3.a()
            android.view.WindowInsets$Builder r0 = r3.f3128c
            android.view.WindowInsets r0 = A0.j.g(r0)
            r1 = 0
            Y0.S r0 = Y0.S.b(r1, r0)
            T0.a[] r1 = r3.f3130b
            Y0.O r2 = r0.f3149a
            r2.p(r1)
            return r0
    }

    @Override // Y0.I
    public void d(T0.a r2) {
            r1 = this;
            android.view.WindowInsets$Builder r0 = r1.f3128c
            android.graphics.Insets r2 = r2.d()
            A0.j.y(r0, r2)
            return
    }

    @Override // Y0.I
    public void e(T0.a r2) {
            r1 = this;
            android.view.WindowInsets$Builder r0 = r1.f3128c
            android.graphics.Insets r2 = r2.d()
            A0.j.u(r0, r2)
            return
    }

    @Override // Y0.I
    public void f(T0.a r2) {
            r1 = this;
            android.view.WindowInsets$Builder r0 = r1.f3128c
            android.graphics.Insets r2 = r2.d()
            A0.j.p(r0, r2)
            return
    }

    @Override // Y0.I
    public void g(T0.a r2) {
            r1 = this;
            android.view.WindowInsets$Builder r0 = r1.f3128c
            android.graphics.Insets r2 = r2.d()
            A0.j.B(r0, r2)
            return
    }
}
