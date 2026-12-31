package androidx.compose.runtime;
/* compiled from: SnapshotDoubleState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0018\u0010\u0004\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableDoubleState;", "Landroidx/compose/runtime/DoubleState;", "Landroidx/compose/runtime/MutableState;", "", "doubleValue", "getDoubleValue", "()D", "setDoubleValue", "(D)V", "value", "getValue", "()Ljava/lang/Double;", "setValue", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MutableDoubleState extends androidx.compose.runtime.DoubleState, androidx.compose.runtime.MutableState<java.lang.Double> {

    /* compiled from: SnapshotDoubleState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Double getValue(androidx.compose.runtime.MutableDoubleState r2) {
                double r0 = androidx.compose.runtime.MutableDoubleState.access$getValue$jd(r2)
                java.lang.Double r2 = java.lang.Double.valueOf(r0)
                return r2
        }

        @java.lang.Deprecated
        public static void setValue(androidx.compose.runtime.MutableDoubleState r0, double r1) {
                androidx.compose.runtime.MutableDoubleState.access$setValue$jd(r0, r1)
                return
        }
    }

    static /* synthetic */ double access$getValue$jd(androidx.compose.runtime.MutableDoubleState r2) {
            java.lang.Double r2 = super.getValue()
            double r0 = r2.doubleValue()
            return r0
    }

    static /* synthetic */ void access$setValue$jd(androidx.compose.runtime.MutableDoubleState r0, double r1) {
            super.setValue(r1)
            return
    }

    @Override // androidx.compose.runtime.DoubleState
    double getDoubleValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.DoubleState, androidx.compose.runtime.State
    default java.lang.Double getValue() {
            r2 = this;
            double r0 = r2.getDoubleValue()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.DoubleState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Double getValue() {
            r1 = this;
            java.lang.Double r0 = r1.getValue()
            return r0
    }

    void setDoubleValue(double r1);

    default void setValue(double r1) {
            r0 = this;
            r0.setDoubleValue(r1)
            return
    }

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(java.lang.Double r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            double r0 = r3.doubleValue()
            r2.setValue(r0)
            return
    }
}
