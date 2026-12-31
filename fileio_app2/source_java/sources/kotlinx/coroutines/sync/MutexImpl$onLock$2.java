package kotlinx.coroutines.sync;
/* compiled from: Mutex.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
/* synthetic */ class MutexImpl$onLock$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<kotlinx.coroutines.sync.MutexImpl, java.lang.Object, java.lang.Object, java.lang.Object> {
    public static final kotlinx.coroutines.sync.MutexImpl$onLock$2 INSTANCE = null;

    static {
            kotlinx.coroutines.sync.MutexImpl$onLock$2 r0 = new kotlinx.coroutines.sync.MutexImpl$onLock$2
            r0.<init>()
            kotlinx.coroutines.sync.MutexImpl$onLock$2.INSTANCE = r0
            return
    }

    MutexImpl$onLock$2() {
            r6 = this;
            java.lang.Class<kotlinx.coroutines.sync.MutexImpl> r2 = kotlinx.coroutines.sync.MutexImpl.class
            java.lang.String r4 = "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            r5 = 0
            r1 = 3
            java.lang.String r3 = "onLockProcessResult"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.sync.MutexImpl r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            kotlinx.coroutines.sync.MutexImpl r1 = (kotlinx.coroutines.sync.MutexImpl) r1
            java.lang.Object r1 = r0.invoke2(r1, r2, r3)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.sync.MutexImpl r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            java.lang.Object r1 = r1.onLockProcessResult(r2, r3)
            return r1
    }
}
