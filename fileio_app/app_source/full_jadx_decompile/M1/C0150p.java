package M1;
/* renamed from: M1.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0150p extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final M1.C0150p f2023f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final M1.C0150p f2024g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2025e;

    static {
            M1.p r0 = new M1.p
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            M1.C0150p.f2023f = r0
            M1.p r0 = new M1.p
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            M1.C0150p.f2024g = r0
            return
    }

    public /* synthetic */ C0150p(int r1, int r2) {
            r0 = this;
            r0.f2025e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f2025e
            switch(r0) {
                case 0: goto L16;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            v1.i r2 = (v1.i) r2
            v1.g r3 = (v1.g) r3
            v1.i r2 = r2.o(r3)
            return r2
        Le:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            v1.g r3 = (v1.g) r3
            return r2
        L16:
            v1.i r2 = (v1.i) r2
            v1.g r3 = (v1.g) r3
            v1.i r2 = r2.o(r3)
            return r2
    }
}
