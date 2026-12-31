package androidx.compose.runtime;
/* compiled from: MonotonicFrameClock.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a7\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002H\b0\nH\u0086@¢\u0006\u0002\u0010\u000f\u001a7\u0010\u0010\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u0002H\b0\nH\u0086@¢\u0006\u0002\u0010\u000f\u001a=\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\b*\u00020\u00012#\b\u0004\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u0002H\b0\nH\u0086H¢\u0006\u0002\u0010\u0012\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"monotonicFrameClock", "Landroidx/compose/runtime/MonotonicFrameClock;", "Lkotlin/coroutines/CoroutineContext;", "getMonotonicFrameClock$annotations", "(Lkotlin/coroutines/CoroutineContext;)V", "getMonotonicFrameClock", "(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/MonotonicFrameClock;", "withFrameMillis", "R", "onFrame", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeMillis", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withFrameNanos", "frameTimeNanos", "(Landroidx/compose/runtime/MonotonicFrameClock;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MonotonicFrameClockKt {
    public static final androidx.compose.runtime.MonotonicFrameClock getMonotonicFrameClock(kotlin.coroutines.CoroutineContext r1) {
            androidx.compose.runtime.MonotonicFrameClock$Key r0 = androidx.compose.runtime.MonotonicFrameClock.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r1 = r1.get(r0)
            androidx.compose.runtime.MonotonicFrameClock r1 = (androidx.compose.runtime.MonotonicFrameClock) r1
            if (r1 == 0) goto Ld
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static /* synthetic */ void getMonotonicFrameClock$annotations(kotlin.coroutines.CoroutineContext r0) {
            return
    }

    public static final <R> java.lang.Object withFrameMillis(androidx.compose.runtime.MonotonicFrameClock r1, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2 r0 = new androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r1 = r1.withFrameNanos(r0, r3)
            return r1
    }

    public static final <R> java.lang.Object withFrameMillis(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            kotlin.coroutines.CoroutineContext r0 = r3.getContext()
            androidx.compose.runtime.MonotonicFrameClock r0 = getMonotonicFrameClock(r0)
            androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2 r1 = new androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = r0.withFrameNanos(r1, r3)
            return r2
    }

    private static final <R> java.lang.Object withFrameMillis$$forInline(androidx.compose.runtime.MonotonicFrameClock r1, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r2, kotlin.coroutines.Continuation<? super R> r3) {
            androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2 r0 = new androidx.compose.runtime.MonotonicFrameClockKt$withFrameMillis$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2 = 0
            kotlin.jvm.internal.InlineMarker.mark(r2)
            java.lang.Object r1 = r1.withFrameNanos(r0, r3)
            r2 = 1
            kotlin.jvm.internal.InlineMarker.mark(r2)
            return r1
    }

    public static final <R> java.lang.Object withFrameNanos(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            kotlin.coroutines.CoroutineContext r0 = r2.getContext()
            androidx.compose.runtime.MonotonicFrameClock r0 = getMonotonicFrameClock(r0)
            java.lang.Object r1 = r0.withFrameNanos(r1, r2)
            return r1
    }
}
