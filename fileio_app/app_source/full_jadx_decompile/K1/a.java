package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a implements K1.f {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f1846a;

    public a(K1.f r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r2)
            r1.f1846a = r0
            return
    }

    @Override // K1.f
    public final java.util.Iterator iterator() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f1846a
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            K1.f r0 = (K1.f) r0
            if (r0 == 0) goto L10
            java.util.Iterator r0 = r0.iterator()
            return r0
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This sequence can be consumed only once."
            r0.<init>(r1)
            throw r0
    }
}
