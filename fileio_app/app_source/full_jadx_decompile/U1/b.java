package U1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2975e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ U1.d f2976f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ U1.c f2977g;

    public /* synthetic */ b(U1.d r1, U1.c r2, int r3) {
            r0 = this;
            r0.f2975e = r3
            r0.f2976f = r1
            r0.f2977g = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f2975e
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = U1.d.f2981g
            U1.c r0 = r3.f2977g
            java.lang.Object r1 = r0.f2979e
            U1.d r2 = r3.f2976f
            r4.set(r2, r1)
            java.lang.Object r4 = r0.f2979e
            r2.d(r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L1a:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            U1.c r4 = r3.f2977g
            java.lang.Object r4 = r4.f2979e
            U1.d r0 = r3.f2976f
            r0.d(r4)
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
