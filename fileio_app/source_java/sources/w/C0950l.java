package w;
/* renamed from: w.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0950l extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7591e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7592f;

    public /* synthetic */ C0950l(A.b0 r1, int r2) {
            r0 = this;
            r0.f7591e = r2
            r0.f7592f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f7591e
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            Y.c r3 = (Y.c) r3
            long r0 = r3.f3093a
            A.b0 r3 = r2.f7592f
            r3.o()
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L11:
            G.I r3 = (G.I) r3
            O0.a r3 = new O0.a
            A.b0 r0 = r2.f7592f
            r1 = 8
            r3.<init>(r1, r0)
            return r3
    }
}
