package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements K1.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f314a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f315b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f316c;

    public i(K1.f r2, kotlin.jvm.functions.Function1 r3) {
            r1 = this;
            r0 = 2
            r1.f314a = r0
            r1.<init>()
            r1.f315b = r2
            D1.j r3 = (D1.j) r3
            r1.f316c = r3
            return
    }

    public i(java.io.File r2) {
            r1 = this;
            r0 = 0
            r1.f314a = r0
            B1.j r0 = B1.j.f317d
            r1.<init>()
            r1.f315b = r2
            r1.f316c = r0
            return
    }

    public i(kotlin.jvm.functions.Function0 r2, kotlin.jvm.functions.Function1 r3) {
            r1 = this;
            r0 = 1
            r1.f314a = r0
            r1.<init>()
            D1.j r2 = (D1.j) r2
            r1.f315b = r2
            r1.f316c = r3
            return
    }

    @Override // K1.f
    public final java.util.Iterator iterator() {
            r1 = this;
            int r0 = r1.f314a
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            K1.l r0 = new K1.l
            r0.<init>(r1)
            return r0
        Lb:
            K1.e r0 = new K1.e
            r0.<init>(r1)
            return r0
        L11:
            B1.g r0 = new B1.g
            r0.<init>(r1)
            return r0
    }
}
