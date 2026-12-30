package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4847e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4848f;

    public /* synthetic */ k0(m.h0 r1, int r2) {
            r0 = this;
            r0.f4847e = r2
            r0.f4848f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f4847e
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            G.I r3 = (G.I) r3
            m.j0 r3 = new m.j0
            m.h0 r0 = r2.f4848f
            r1 = 1
            r3.<init>(r0, r1)
            return r3
        L10:
            G.I r3 = (G.I) r3
            m.j0 r3 = new m.j0
            m.h0 r0 = r2.f4848f
            r1 = 0
            r3.<init>(r0, r1)
            return r3
    }
}
