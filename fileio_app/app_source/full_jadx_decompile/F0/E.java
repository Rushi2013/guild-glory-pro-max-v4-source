package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public final F0.z f1219a;

    /* renamed from: b  reason: collision with root package name */
    public final F0.t f1220b;

    public E(F0.z r1, F0.t r2) {
            r0 = this;
            r0.<init>()
            r0.f1219a = r1
            r0.f1220b = r2
            return
    }

    public final void a(F0.y r2, F0.y r3) {
            r1 = this;
            F0.z r0 = r1.f1219a
            java.util.concurrent.atomic.AtomicReference r0 = r0.f1293b
            java.lang.Object r0 = r0.get()
            F0.E r0 = (F0.E) r0
            boolean r0 = D1.i.a(r0, r1)
            if (r0 == 0) goto L15
            F0.t r0 = r1.f1220b
            r0.g(r2, r3)
        L15:
            return
    }
}
