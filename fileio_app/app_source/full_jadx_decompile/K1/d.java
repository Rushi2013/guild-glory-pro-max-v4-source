package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements K1.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1852a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f1853b;

    public /* synthetic */ d(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f1852a = r1
            r0.f1853b = r2
            r0.<init>()
            return
    }

    @Override // K1.f
    public final java.util.Iterator iterator() {
            r1 = this;
            int r0 = r1.f1852a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f1853b
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
        La:
            K1.c r0 = new K1.c
            r0.<init>(r1)
            return r0
    }
}
