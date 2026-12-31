package androidx.core.util;
/* compiled from: Runnable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"asRunnable", "Ljava/lang/Runnable;", "Lkotlin/coroutines/Continuation;", "", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class RunnableKt {
    public static final java.lang.Runnable asRunnable(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            androidx.core.util.ContinuationRunnable r0 = new androidx.core.util.ContinuationRunnable
            r0.<init>(r1)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            return r0
    }
}
