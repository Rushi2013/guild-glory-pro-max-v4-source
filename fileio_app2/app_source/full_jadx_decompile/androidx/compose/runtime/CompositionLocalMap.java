package androidx.compose.runtime;
/* compiled from: CompositionLocalMap.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\"\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H¦\u0002¢\u0006\u0002\u0010\u0006\u0082\u0001\u0001\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/CompositionLocalMap;", "", "get", "T", "key", "Landroidx/compose/runtime/CompositionLocal;", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "Companion", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface CompositionLocalMap {
    public static final androidx.compose.runtime.CompositionLocalMap.Companion Companion = null;

    /* compiled from: CompositionLocalMap.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/CompositionLocalMap$Companion;", "", "()V", "Empty", "Landroidx/compose/runtime/CompositionLocalMap;", "getEmpty", "()Landroidx/compose/runtime/CompositionLocalMap;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.runtime.CompositionLocalMap.Companion $$INSTANCE = null;
        private static final androidx.compose.runtime.CompositionLocalMap Empty = null;

        static {
                androidx.compose.runtime.CompositionLocalMap$Companion r0 = new androidx.compose.runtime.CompositionLocalMap$Companion
                r0.<init>()
                androidx.compose.runtime.CompositionLocalMap.Companion.$$INSTANCE = r0
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf()
                androidx.compose.runtime.CompositionLocalMap r0 = (androidx.compose.runtime.CompositionLocalMap) r0
                androidx.compose.runtime.CompositionLocalMap.Companion.Empty = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.CompositionLocalMap getEmpty() {
                r1 = this;
                androidx.compose.runtime.CompositionLocalMap r0 = androidx.compose.runtime.CompositionLocalMap.Companion.Empty
                return r0
        }
    }

    static {
            androidx.compose.runtime.CompositionLocalMap$Companion r0 = androidx.compose.runtime.CompositionLocalMap.Companion.$$INSTANCE
            androidx.compose.runtime.CompositionLocalMap.Companion = r0
            return
    }

    <T> T get(androidx.compose.runtime.CompositionLocal<T> r1);
}
