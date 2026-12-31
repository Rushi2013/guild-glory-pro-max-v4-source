package kotlinx.coroutines.sync;
/* compiled from: Mutex.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
/* synthetic */ class MutexImpl$onLock$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<kotlinx.coroutines.sync.MutexImpl, kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, kotlin.Unit> {
    public static final kotlinx.coroutines.sync.MutexImpl$onLock$1 INSTANCE = null;

    static {
            kotlinx.coroutines.sync.MutexImpl$onLock$1 r0 = new kotlinx.coroutines.sync.MutexImpl$onLock$1
            r0.<init>()
            kotlinx.coroutines.sync.MutexImpl$onLock$1.INSTANCE = r0
            return
    }

    MutexImpl$onLock$1() {
            r6 = this;
            java.lang.Class<kotlinx.coroutines.sync.MutexImpl> r2 = kotlinx.coroutines.sync.MutexImpl.class
            java.lang.String r4 = "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"
            r5 = 0
            r1 = 3
            java.lang.String r3 = "onLockRegFunction"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlinx.coroutines.sync.MutexImpl r1, kotlinx.coroutines.selects.SelectInstance<?> r2, java.lang.Object r3) {
            r0 = this;
            kotlinx.coroutines.sync.MutexImpl r1 = (kotlinx.coroutines.sync.MutexImpl) r1
            kotlinx.coroutines.selects.SelectInstance r2 = (kotlinx.coroutines.selects.SelectInstance) r2
            r0.invoke2(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(kotlinx.coroutines.sync.MutexImpl r1, kotlinx.coroutines.selects.SelectInstance<?> r2, java.lang.Object r3) {
            r0 = this;
            r1.onLockRegFunction(r2, r3)
            return
    }
}
