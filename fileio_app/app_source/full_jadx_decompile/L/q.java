package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q extends L.o {

    /* renamed from: g  reason: collision with root package name */
    public final L.g f1900g;

    public q(L.g r1) {
            r0 = this;
            r0.<init>()
            r0.f1900g = r1
            return
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f1898f
            int r1 = r0 + 2
            r4.f1898f = r1
            L.b r1 = new L.b
            java.lang.Object[] r2 = r4.f1896d
            r3 = r2[r0]
            int r0 = r0 + 1
            r0 = r2[r0]
            L.g r2 = r4.f1900g
            r1.<init>(r2, r3, r0)
            return r1
    }
}
