package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f1431e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ D1.j f1432f;

    public Y(int r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.f1431e = r1
            switch(r1) {
                case 1: goto L17;
                case 2: goto Le;
                default: goto L5;
            }
        L5:
            D1.j r2 = (D1.j) r2
            r0.f1432f = r2
            r1 = 1
            r0.<init>(r1)
            return
        Le:
            D1.j r2 = (D1.j) r2
            r0.f1432f = r2
            r1 = 1
            r0.<init>(r1)
            return
        L17:
            D1.j r2 = (D1.j) r2
            r0.f1432f = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1431e
            switch(r0) {
                case 0: goto L34;
                case 1: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Number r5 = (java.lang.Number) r5
            long r0 = r5.longValue()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            D1.j r0 = r4.f1432f
            java.lang.Object r5 = r0.invoke(r5)
            return r5
        L16:
            Q.n r5 = (Q.n) r5
            D1.j r0 = r4.f1432f
            java.lang.Object r5 = r0.invoke(r5)
            Q.i r5 = (Q.i) r5
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            Q.n r1 = Q.p.f2650c     // Catch: java.lang.Throwable -> L31
            int r2 = r5.d()     // Catch: java.lang.Throwable -> L31
            Q.n r1 = r1.e(r2)     // Catch: java.lang.Throwable -> L31
            Q.p.f2650c = r1     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)
            return r5
        L31:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        L34:
            java.lang.Number r5 = (java.lang.Number) r5
            long r0 = r5.longValue()
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r2
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            D1.j r0 = r4.f1432f
            java.lang.Object r5 = r0.invoke(r5)
            return r5
    }
}
