package androidx.compose.runtime;
/* compiled from: SnapshotFloatState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0018\u0010\u0004\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableFloatState;", "Landroidx/compose/runtime/FloatState;", "Landroidx/compose/runtime/MutableState;", "", "floatValue", "getFloatValue", "()F", "setFloatValue", "(F)V", "value", "getValue", "()Ljava/lang/Float;", "setValue", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MutableFloatState extends androidx.compose.runtime.FloatState, androidx.compose.runtime.MutableState<java.lang.Float> {

    /* compiled from: SnapshotFloatState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Float getValue(androidx.compose.runtime.MutableFloatState r0) {
                float r0 = androidx.compose.runtime.MutableFloatState.access$getValue$jd(r0)
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @java.lang.Deprecated
        public static void setValue(androidx.compose.runtime.MutableFloatState r0, float r1) {
                androidx.compose.runtime.MutableFloatState.access$setValue$jd(r0, r1)
                return
        }
    }

    static /* synthetic */ float access$getValue$jd(androidx.compose.runtime.MutableFloatState r0) {
            java.lang.Float r0 = super.getValue()
            float r0 = r0.floatValue()
            return r0
    }

    static /* synthetic */ void access$setValue$jd(androidx.compose.runtime.MutableFloatState r0, float r1) {
            super.setValue(r1)
            return
    }

    @Override // androidx.compose.runtime.FloatState
    float getFloatValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    default java.lang.Float getValue() {
            r1 = this;
            float r0 = r1.getFloatValue()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.FloatState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Float getValue() {
            r1 = this;
            java.lang.Float r0 = r1.getValue()
            return r0
    }

    void setFloatValue(float r1);

    default void setValue(float r1) {
            r0 = this;
            r0.setFloatValue(r1)
            return
    }

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(java.lang.Float r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.setValue(r1)
            return
    }
}
