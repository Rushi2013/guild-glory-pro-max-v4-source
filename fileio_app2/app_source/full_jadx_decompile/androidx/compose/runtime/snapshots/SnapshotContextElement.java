package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotContextElement.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "Key", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SnapshotContextElement extends kotlin.coroutines.CoroutineContext.Element {
    public static final androidx.compose.runtime.snapshots.SnapshotContextElement.Key Key = null;

    /* compiled from: SnapshotContextElement.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static <R> R fold(androidx.compose.runtime.snapshots.SnapshotContextElement r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super kotlin.coroutines.CoroutineContext.Element, ? extends R> r2) {
                kotlin.coroutines.CoroutineContext$Element r0 = (kotlin.coroutines.CoroutineContext.Element) r0
                java.lang.Object r0 = kotlin.coroutines.CoroutineContext.Element.DefaultImpls.fold(r0, r1, r2)
                return r0
        }

        public static <E extends kotlin.coroutines.CoroutineContext.Element> E get(androidx.compose.runtime.snapshots.SnapshotContextElement r0, kotlin.coroutines.CoroutineContext.Key<E> r1) {
                kotlin.coroutines.CoroutineContext$Element r0 = (kotlin.coroutines.CoroutineContext.Element) r0
                kotlin.coroutines.CoroutineContext$Element r0 = kotlin.coroutines.CoroutineContext.Element.DefaultImpls.get(r0, r1)
                return r0
        }

        public static kotlin.coroutines.CoroutineContext minusKey(androidx.compose.runtime.snapshots.SnapshotContextElement r0, kotlin.coroutines.CoroutineContext.Key<?> r1) {
                kotlin.coroutines.CoroutineContext$Element r0 = (kotlin.coroutines.CoroutineContext.Element) r0
                kotlin.coroutines.CoroutineContext r0 = kotlin.coroutines.CoroutineContext.Element.DefaultImpls.minusKey(r0, r1)
                return r0
        }

        public static kotlin.coroutines.CoroutineContext plus(androidx.compose.runtime.snapshots.SnapshotContextElement r0, kotlin.coroutines.CoroutineContext r1) {
                kotlin.coroutines.CoroutineContext$Element r0 = (kotlin.coroutines.CoroutineContext.Element) r0
                kotlin.coroutines.CoroutineContext r0 = kotlin.coroutines.CoroutineContext.Element.DefaultImpls.plus(r0, r1)
                return r0
        }
    }

    /* compiled from: SnapshotContextElement.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotContextElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/runtime/snapshots/SnapshotContextElement;", "()V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Key implements kotlin.coroutines.CoroutineContext.Key<androidx.compose.runtime.snapshots.SnapshotContextElement> {
        static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotContextElement.Key $$INSTANCE = null;

        static {
                androidx.compose.runtime.snapshots.SnapshotContextElement$Key r0 = new androidx.compose.runtime.snapshots.SnapshotContextElement$Key
                r0.<init>()
                androidx.compose.runtime.snapshots.SnapshotContextElement.Key.$$INSTANCE = r0
                return
        }

        private Key() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.runtime.snapshots.SnapshotContextElement$Key r0 = androidx.compose.runtime.snapshots.SnapshotContextElement.Key.$$INSTANCE
            androidx.compose.runtime.snapshots.SnapshotContextElement.Key = r0
            return
    }
}
