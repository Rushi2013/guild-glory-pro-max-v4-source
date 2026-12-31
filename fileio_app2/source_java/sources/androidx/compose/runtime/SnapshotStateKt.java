package androidx.compose.runtime;
@kotlin.Metadata(d1 = {"androidx/compose/runtime/SnapshotStateKt__DerivedStateKt", "androidx/compose/runtime/SnapshotStateKt__ProduceStateKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotMutationPolicyKt", "androidx/compose/runtime/SnapshotStateKt__SnapshotStateKt"}, k = 4, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateKt {
    public static final <T extends R, R> androidx.compose.runtime.State<R> collectAsState(kotlinx.coroutines.flow.Flow<? extends T> r0, R r1, kotlin.coroutines.CoroutineContext r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> collectAsState(kotlinx.coroutines.flow.StateFlow<? extends T> r0, kotlin.coroutines.CoroutineContext r1, androidx.compose.runtime.Composer r2, int r3, int r4) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.collectAsState(r0, r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver> derivedStateObservers() {
            androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.derivedStateObservers()
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> derivedStateOf(androidx.compose.runtime.SnapshotMutationPolicy<T> r0, kotlin.jvm.functions.Function0<? extends T> r1) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.derivedStateOf(r0, r1)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> derivedStateOf(kotlin.jvm.functions.Function0<? extends T> r0) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.derivedStateOf(r0)
            return r0
    }

    public static final <T> T getValue(androidx.compose.runtime.State<? extends T> r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2) {
            java.lang.Object r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.getValue(r0, r1, r2)
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> mutableStateListOf() {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateListOf()
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> mutableStateListOf(T... r0) {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateListOf(r0)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> mutableStateMapOf() {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateMapOf()
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> mutableStateMapOf(kotlin.Pair<? extends K, ? extends V>... r0) {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateMapOf(r0)
            return r0
    }

    public static final <T> androidx.compose.runtime.MutableState<T> mutableStateOf(T r0, androidx.compose.runtime.SnapshotMutationPolicy<T> r1) {
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf(r0, r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.runtime.MutableState mutableStateOf$default(java.lang.Object r0, androidx.compose.runtime.SnapshotMutationPolicy r1, int r2, java.lang.Object r3) {
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r3)
            return r0
    }

    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> neverEqualPolicy() {
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy()
            return r0
    }

    public static final <R> void observeDerivedStateRecalculations(androidx.compose.runtime.DerivedStateObserver r0, kotlin.jvm.functions.Function0<? extends R> r1) {
            androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.observeDerivedStateRecalculations(r0, r1)
            return
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r0, java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, androidx.compose.runtime.Composer r5, int r6) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r0, java.lang.Object r1, java.lang.Object r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, androidx.compose.runtime.Composer r4, int r5) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r0, java.lang.Object r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, androidx.compose.runtime.Composer r3, int r4) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState(r0, r1, r2, r3, r4)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r0, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.runtime.Composer r2, int r3) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState(r0, r1, r2, r3)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r0, java.lang.Object[] r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, androidx.compose.runtime.Composer r3, int r4) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__ProduceStateKt.produceState(r0, r1, r2, r3, r4)
            return r0
    }

    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> referentialEqualityPolicy() {
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy()
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> rememberUpdatedState(T r0, androidx.compose.runtime.Composer r1, int r2) {
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.rememberUpdatedState(r0, r1, r2)
            return r0
    }

    public static final <T> void setValue(androidx.compose.runtime.MutableState<T> r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2, T r3) {
            androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.setValue(r0, r1, r2, r3)
            return
    }

    public static final <T> kotlinx.coroutines.flow.Flow<T> snapshotFlow(kotlin.jvm.functions.Function0<? extends T> r0) {
            kotlinx.coroutines.flow.Flow r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.snapshotFlow(r0)
            return r0
    }

    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> structuralEqualityPolicy() {
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy()
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> toMutableStateList(java.util.Collection<? extends T> r0) {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.toMutableStateList(r0)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> toMutableStateMap(java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r0) {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.toMutableStateMap(r0)
            return r0
    }
}
