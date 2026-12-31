package androidx.compose.runtime;
/* compiled from: SnapshotStateExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/UnboxedFloatState;", "Landroidx/compose/runtime/FloatState;", "baseState", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/runtime/State;)V", "floatValue", "getFloatValue", "()F", "value", "getValue", "()Ljava/lang/Float;", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class UnboxedFloatState implements androidx.compose.runtime.FloatState {
    public static final int $stable = 0;
    private final androidx.compose.runtime.State<java.lang.Float> baseState;

    static {
            return
    }

    public UnboxedFloatState(androidx.compose.runtime.State<java.lang.Float> r1) {
            r0 = this;
            r0.<init>()
            r0.baseState = r1
            return
    }

    @Override // androidx.compose.runtime.FloatState
    public float getFloatValue() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Float> r0 = r1.baseState
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public java.lang.Float getValue() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Float> r0 = r1.baseState
            java.lang.Object r0 = r0.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            return r0
    }

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ java.lang.Float getValue() {
            r1 = this;
            java.lang.Float r0 = r1.getValue()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UnboxedFloatState(baseState="
            r0.<init>(r1)
            androidx.compose.runtime.State<java.lang.Float> r1 = r2.baseState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")@"
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.hashCode()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
