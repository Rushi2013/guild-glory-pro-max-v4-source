package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S extends M1.W {

    /* renamed from: i  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f1975i = null;
    private volatile int _invoked;

    /* renamed from: h  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f1976h;

    static {
            java.lang.Class<M1.S> r0 = M1.S.class
            java.lang.String r1 = "_invoked"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            M1.S.f1975i = r0
            return
    }

    public S(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f1976h = r1
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.k(r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // M1.Y
    public final void k(java.lang.Throwable r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = M1.S.f1975i
            boolean r0 = r2.compareAndSet(r3, r0, r1)
            if (r0 == 0) goto Lf
            kotlin.jvm.functions.Function1 r0 = r3.f1976h
            r0.invoke(r4)
        Lf:
            return
    }
}
