package androidx.compose.runtime;
/* compiled from: Expect.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"ThreadLocal", "Landroidx/compose/runtime/ThreadLocal;", "T", "postIncrement", "", "Landroidx/compose/runtime/AtomicInt;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExpectKt {
    public static final <T> androidx.compose.runtime.ThreadLocal<T> ThreadLocal() {
            androidx.compose.runtime.ThreadLocal r0 = new androidx.compose.runtime.ThreadLocal
            androidx.compose.runtime.ExpectKt$ThreadLocal$1 r1 = androidx.compose.runtime.ExpectKt$ThreadLocal$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.<init>(r1)
            return r0
    }

    public static final int postIncrement(androidx.compose.runtime.AtomicInt r1) {
            r0 = 1
            int r1 = r1.add(r0)
            int r1 = r1 - r0
            return r1
    }
}
