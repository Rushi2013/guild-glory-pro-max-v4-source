package androidx.lifecycle;
/* renamed from: androidx.lifecycle.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0241a extends androidx.lifecycle.O {

    /* renamed from: b  reason: collision with root package name */
    public final android.app.Application f3654b;

    public AbstractC0241a(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f3654b = r2
            return
    }

    public final android.app.Application d() {
            r2 = this;
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication"
            android.app.Application r1 = r2.f3654b
            D1.i.c(r1, r0)
            return r1
    }
}
