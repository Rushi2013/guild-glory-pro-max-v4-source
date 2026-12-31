package androidx.compose.runtime;
/* compiled from: Trace.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005H\u0080\b¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"trace", "T", "sectionName", "", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TraceKt {
    public static final <T> T trace(java.lang.String r2, kotlin.jvm.functions.Function0<? extends T> r3) {
            androidx.compose.runtime.Trace r0 = androidx.compose.runtime.Trace.INSTANCE
            java.lang.Object r2 = r0.beginSection(r2)
            r0 = 1
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L17
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
            r1.endSection(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return r3
        L17:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
            r1.endSection(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r3
    }
}
