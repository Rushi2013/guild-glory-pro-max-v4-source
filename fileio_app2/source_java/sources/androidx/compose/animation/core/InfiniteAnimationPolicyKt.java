package androidx.compose.animation.core;
/* compiled from: InfiniteAnimationPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012#\b\u0004\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u0002H\u00010\u0003H\u0086H¢\u0006\u0002\u0010\b\u001a7\u0010\t\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u0002H\u00010\u0003H\u0086@¢\u0006\u0002\u0010\b¨\u0006\u000b"}, d2 = {"withInfiniteAnimationFrameMillis", "R", "onFrame", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeMillis", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withInfiniteAnimationFrameNanos", "frameTimeNanos", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InfiniteAnimationPolicyKt {
    public static final <R> java.lang.Object withInfiniteAnimationFrameMillis(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2 r0 = new androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r1 = withInfiniteAnimationFrameNanos(r0, r2)
            return r1
    }

    private static final <R> java.lang.Object withInfiniteAnimationFrameMillis$$forInline(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r1, kotlin.coroutines.Continuation<? super R> r2) {
            androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2 r0 = new androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 0
            kotlin.jvm.internal.InlineMarker.mark(r1)
            java.lang.Object r1 = withInfiniteAnimationFrameNanos(r0, r2)
            r2 = 1
            kotlin.jvm.internal.InlineMarker.mark(r2)
            return r1
    }

    public static final <R> java.lang.Object withInfiniteAnimationFrameNanos(kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r3, kotlin.coroutines.Continuation<? super R> r4) {
            kotlin.coroutines.CoroutineContext r0 = r4.getContext()
            androidx.compose.ui.platform.InfiniteAnimationPolicy$Key r1 = androidx.compose.ui.platform.InfiniteAnimationPolicy.Key
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
            androidx.compose.ui.platform.InfiniteAnimationPolicy r0 = (androidx.compose.ui.platform.InfiniteAnimationPolicy) r0
            if (r0 != 0) goto L15
            java.lang.Object r3 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r3, r4)
            return r3
        L15:
            androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2 r1 = new androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2
            r2 = 0
            r1.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r3 = r0.onInfiniteOperation(r1, r4)
            return r3
    }
}
