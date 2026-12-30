package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p extends L.o {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f1899g;

    public /* synthetic */ p(int r1) {
            r0 = this;
            r0.f1899g = r1
            r0.<init>()
            return
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f1899g
            switch(r0) {
                case 0: goto L1d;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            int r0 = r4.f1898f
            int r1 = r0 + 2
            r4.f1898f = r1
            java.lang.Object[] r1 = r4.f1896d
            int r0 = r0 + 1
            r0 = r1[r0]
            return r0
        L12:
            int r0 = r4.f1898f
            int r1 = r0 + 2
            r4.f1898f = r1
            java.lang.Object[] r1 = r4.f1896d
            r0 = r1[r0]
            return r0
        L1d:
            int r0 = r4.f1898f
            int r1 = r0 + 2
            r4.f1898f = r1
            L.a r1 = new L.a
            java.lang.Object[] r2 = r4.f1896d
            r3 = r2[r0]
            int r0 = r0 + 1
            r0 = r2[r0]
            r1.<init>(r3, r0)
            return r1
    }
}
