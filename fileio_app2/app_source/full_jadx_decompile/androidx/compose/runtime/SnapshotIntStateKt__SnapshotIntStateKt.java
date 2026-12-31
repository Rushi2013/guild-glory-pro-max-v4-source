package androidx.compose.runtime;
/* compiled from: SnapshotIntState.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a#\u0010\u0004\u001a\u00020\u0003*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0086\n\u001a+\u0010\n\u001a\u00020\u000b*\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\n¨\u0006\f"}, d2 = {"mutableIntStateOf", "Landroidx/compose/runtime/MutableIntState;", "value", "", "getValue", "Landroidx/compose/runtime/IntState;", "thisObj", "", "property", "Lkotlin/reflect/KProperty;", "setValue", "", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotIntStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotIntStateKt__SnapshotIntStateKt {
    public static final int getValue(androidx.compose.runtime.IntState r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2) {
            int r0 = r0.getIntValue()
            return r0
    }

    public static final androidx.compose.runtime.MutableIntState mutableIntStateOf(int r0) {
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.ActualAndroid_androidKt.createSnapshotMutableIntState(r0)
            return r0
    }

    public static final void setValue(androidx.compose.runtime.MutableIntState r0, java.lang.Object r1, kotlin.reflect.KProperty<?> r2, int r3) {
            r0.setIntValue(r3)
            return
    }
}
