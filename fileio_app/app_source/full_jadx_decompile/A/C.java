package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f12e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w.Z f13f;

    public /* synthetic */ C(w.Z r1, int r2) {
            r0 = this;
            r0.f12e = r2
            r0.f13f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f12e
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            Y.c r4 = (Y.c) r4
            long r0 = r4.f3093a
            w.Z r4 = r3.f13f
            r4.c(r0)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L11:
            k0.s r4 = (k0.s) r4
            r0 = 0
            long r0 = k0.q.h(r4, r0)
            w.Z r2 = r3.f13f
            r2.d(r0)
            r4.a()
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
