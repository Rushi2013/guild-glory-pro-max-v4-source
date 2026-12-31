package androidx.compose.runtime.internal;
/* compiled from: ThreadMap.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"emptyThreadMap", "Landroidx/compose/runtime/internal/ThreadMap;", "getEmptyThreadMap", "()Landroidx/compose/runtime/internal/ThreadMap;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ThreadMap_jvmKt {
    private static final androidx.compose.runtime.internal.ThreadMap emptyThreadMap = null;

    static {
            androidx.compose.runtime.internal.ThreadMap r0 = new androidx.compose.runtime.internal.ThreadMap
            r1 = 0
            long[] r2 = new long[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3)
            androidx.compose.runtime.internal.ThreadMap_jvmKt.emptyThreadMap = r0
            return
    }

    public static final androidx.compose.runtime.internal.ThreadMap getEmptyThreadMap() {
            androidx.compose.runtime.internal.ThreadMap r0 = androidx.compose.runtime.internal.ThreadMap_jvmKt.emptyThreadMap
            return r0
    }
}
