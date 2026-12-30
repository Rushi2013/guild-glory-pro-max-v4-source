package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l extends Y.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y.h f3925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.ThreadPoolExecutor f3926b;

    public l(Y.h r1, java.util.concurrent.ThreadPoolExecutor r2) {
            r0 = this;
            r0.<init>()
            r0.f3925a = r1
            r0.f3926b = r2
            return
    }

    @Override // Y.h
    public final void A(java.lang.Throwable r3) {
            r2 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r2.f3926b
            Y.h r1 = r2.f3925a     // Catch: java.lang.Throwable -> Lb
            r1.A(r3)     // Catch: java.lang.Throwable -> Lb
            r0.shutdown()
            return
        Lb:
            r3 = move-exception
            r0.shutdown()
            throw r3
    }

    @Override // Y.h
    public final void B(c1.t r3) {
            r2 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r2.f3926b
            Y.h r1 = r2.f3925a     // Catch: java.lang.Throwable -> Lb
            r1.B(r3)     // Catch: java.lang.Throwable -> Lb
            r0.shutdown()
            return
        Lb:
            r3 = move-exception
            r0.shutdown()
            throw r3
    }
}
