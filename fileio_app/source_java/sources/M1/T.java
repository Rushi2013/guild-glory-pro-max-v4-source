package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T extends M1.Y {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f1977h;

    /* renamed from: i  reason: collision with root package name */
    public final java.lang.Object f1978i;

    public /* synthetic */ T(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f1977h = r1
            r0.<init>()
            r0.f1978i = r2
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1977h
            switch(r0) {
                case 0: goto L15;
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.k(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        Ld:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.k(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L15:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.k(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    @Override // M1.Y
    public final void k(java.lang.Throwable r3) {
            r2 = this;
            int r0 = r2.f1977h
            switch(r0) {
                case 0: goto L33;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r1.m r3 = r1.C0871m.f7018a
            java.lang.Object r0 = r2.f1978i
            M1.f r0 = (M1.C0140f) r0
            r0.r(r3)
            return
        Lf:
            M1.d0 r3 = r2.j()
            java.lang.Object r3 = r3.Q()
            boolean r0 = r3 instanceof M1.C0147m
            java.lang.Object r1 = r2.f1978i
            M1.Z r1 = (M1.Z) r1
            if (r0 == 0) goto L2b
            M1.m r3 = (M1.C0147m) r3
            java.lang.Throwable r3 = r3.f2019a
            r1.i r3 = Y.d.O(r3)
            r1.r(r3)
            goto L32
        L2b:
            java.lang.Object r3 = M1.AbstractC0157x.u(r3)
            r1.r(r3)
        L32:
            return
        L33:
            java.lang.Object r0 = r2.f1978i
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r3)
            return
    }
}
