package Q;
/* renamed from: Q.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0175b extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2604e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f2605f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f2606g;

    public /* synthetic */ C0175b(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, int r3) {
            r0 = this;
            r0.f2604e = r3
            r0.f2605f = r1
            r0.f2606g = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f2604e
            switch(r0) {
                case 0: goto L1f;
                case 1: goto L12;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function1 r0 = r4.f2605f
            r0.invoke(r5)
            kotlin.jvm.functions.Function1 r0 = r4.f2606g
            r0.invoke(r5)
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L12:
            kotlin.jvm.functions.Function1 r0 = r4.f2605f
            r0.invoke(r5)
            kotlin.jvm.functions.Function1 r0 = r4.f2606g
            r0.invoke(r5)
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L1f:
            Q.n r5 = (Q.n) r5
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = Q.p.f2651d     // Catch: java.lang.Throwable -> L35
            int r2 = r1 + 1
            Q.p.f2651d = r2     // Catch: java.lang.Throwable -> L35
            monitor-exit(r0)
            kotlin.jvm.functions.Function1 r0 = r4.f2605f
            kotlin.jvm.functions.Function1 r2 = r4.f2606g
            Q.d r3 = new Q.d
            r3.<init>(r1, r5, r0, r2)
            return r3
        L35:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }
}
