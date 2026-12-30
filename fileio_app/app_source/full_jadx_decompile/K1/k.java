package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final K1.k f1862f = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1863e;

    static {
            K1.k r0 = new K1.k
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            K1.k.f1862f = r0
            return
    }

    public /* synthetic */ k(int r1, int r2) {
            r0 = this;
            r0.f1863e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1863e
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "it"
            D1.i.e(r2, r0)
            e.h r2 = e.C0313h.f3986e
            java.lang.Object r2 = r2.invoke()
            return r2
        L11:
            if (r2 != 0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
