package androidx.compose.runtime;
/* compiled from: SnapshotState.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u001c\n\u0000\u001a\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u0007\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0004\"\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0005\u001a \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u0007\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\tH\u0007\u001aQ\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u0007\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t2*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u000b0\u0004\"\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0007¢\u0006\u0002\u0010\f\u001a1\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000f\u001a\u0002H\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a!\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0014\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0015\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0016\u001a4\u0010\u0017\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0086\n¢\u0006\u0002\u0010\u001c\u001a<\u0010\u001d\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\u000f\u001a\u0002H\u0002H\u0086\n¢\u0006\u0002\u0010\u001f\u001a\u001c\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020!\u001a4\u0010\"\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u0007\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\t*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\u000b0#¨\u0006$"}, d2 = {"mutableStateListOf", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "elements", "", "([Ljava/lang/Object;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "mutableStateMapOf", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "K", "V", "pairs", "Lkotlin/Pair;", "([Lkotlin/Pair;)Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "mutableStateOf", "Landroidx/compose/runtime/MutableState;", "value", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "(Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;)Landroidx/compose/runtime/MutableState;", "rememberUpdatedState", "Landroidx/compose/runtime/State;", "newValue", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "getValue", "thisObj", "", "property", "Lkotlin/reflect/KProperty;", "(Landroidx/compose/runtime/State;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "(Landroidx/compose/runtime/MutableState;Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "toMutableStateList", "", "toMutableStateMap", "", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotStateKt__SnapshotStateKt {
    public static final <T> T getValue(androidx.compose.runtime.State<? extends T> r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2) {
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> mutableStateListOf() {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r0.<init>()
            return r0
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> mutableStateListOf(T... r1) {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r0.<init>()
            java.util.List r1 = kotlin.collections.ArraysKt.toList(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> mutableStateMapOf() {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = new androidx.compose.runtime.snapshots.SnapshotStateMap
            r0.<init>()
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> mutableStateMapOf(kotlin.Pair<? extends K, ? extends V>... r1) {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = new androidx.compose.runtime.snapshots.SnapshotStateMap
            r0.<init>()
            java.util.Map r1 = kotlin.collections.MapsKt.toMap(r1)
            r0.putAll(r1)
            return r0
    }

    public static final <T> androidx.compose.runtime.MutableState<T> mutableStateOf(T r0, androidx.compose.runtime.SnapshotMutationPolicy<T> r1) {
            androidx.compose.runtime.snapshots.SnapshotMutableState r0 = androidx.compose.runtime.ActualAndroid_androidKt.createSnapshotMutableState(r0, r1)
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.runtime.MutableState mutableStateOf$default(java.lang.Object r0, androidx.compose.runtime.SnapshotMutationPolicy r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L8
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
        L8:
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r0, r1)
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> rememberUpdatedState(T r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberUpdatedState)*309@10408L41:SnapshotState.kt#9igjgp"
            r1 = -1058319986(0xffffffffc0eb518e, float:-7.3537054)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:309)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = 141205635(0x86aa083, float:7.0605494E-34)
            java.lang.String r0 = "CC(remember):SnapshotState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L31
            r5 = 2
            r0 = 0
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r5, r0)
            r4.updateRememberedValue(r5)
        L31:
            androidx.compose.runtime.MutableState r5 = (androidx.compose.runtime.MutableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r5.setValue(r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L42
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L42:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.State r5 = (androidx.compose.runtime.State) r5
            return r5
    }

    public static final <T> void setValue(androidx.compose.runtime.MutableState<T> r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2, T r3) {
            r0.setValue(r3)
            return
    }

    public static final <T> androidx.compose.runtime.snapshots.SnapshotStateList<T> toMutableStateList(java.util.Collection<? extends T> r1) {
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = new androidx.compose.runtime.snapshots.SnapshotStateList
            r0.<init>()
            r0.addAll(r1)
            return r0
    }

    public static final <K, V> androidx.compose.runtime.snapshots.SnapshotStateMap<K, V> toMutableStateMap(java.lang.Iterable<? extends kotlin.Pair<? extends K, ? extends V>> r1) {
            androidx.compose.runtime.snapshots.SnapshotStateMap r0 = new androidx.compose.runtime.snapshots.SnapshotStateMap
            r0.<init>()
            java.util.Map r1 = kotlin.collections.MapsKt.toMap(r1)
            r0.putAll(r1)
            return r0
    }
}
