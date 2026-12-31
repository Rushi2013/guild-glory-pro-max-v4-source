package kotlinx.coroutines.internal;
/* compiled from: CoroutineExceptionHandlerImpl.common.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"handleUncaughtCoroutineException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class CoroutineExceptionHandlerImpl_commonKt {
    public static final void handleUncaughtCoroutineException(kotlin.coroutines.CoroutineContext r2, java.lang.Throwable r3) {
            java.util.Collection r0 = kotlinx.coroutines.internal.CoroutineExceptionHandlerImplKt.getPlatformExceptionHandlers()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.CoroutineExceptionHandler r1 = (kotlinx.coroutines.CoroutineExceptionHandler) r1
            r1.handleException(r2, r3)     // Catch: java.lang.Throwable -> L18 kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed -> L21
            goto L8
        L18:
            r1 = move-exception
            java.lang.Throwable r1 = kotlinx.coroutines.CoroutineExceptionHandlerKt.handlerException(r3, r1)
            kotlinx.coroutines.internal.CoroutineExceptionHandlerImplKt.propagateExceptionFinalResort(r1)
            goto L8
        L21:
            return
        L22:
            kotlinx.coroutines.internal.DiagnosticCoroutineContextException r0 = new kotlinx.coroutines.internal.DiagnosticCoroutineContextException     // Catch: java.lang.Throwable -> L2c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2c
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L2c
            kotlin.ExceptionsKt.addSuppressed(r3, r0)     // Catch: java.lang.Throwable -> L2c
        L2c:
            kotlinx.coroutines.internal.CoroutineExceptionHandlerImplKt.propagateExceptionFinalResort(r3)
            return
    }
}
