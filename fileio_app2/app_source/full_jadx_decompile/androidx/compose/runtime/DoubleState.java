package androidx.compose.runtime;
/* compiled from: SnapshotDoubleState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0012\u0010\u0003\u001a\u00020\u0002X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/DoubleState;", "Landroidx/compose/runtime/State;", "", "doubleValue", "getDoubleValue", "()D", "value", "getValue", "()Ljava/lang/Double;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface DoubleState extends androidx.compose.runtime.State<java.lang.Double> {

    /* compiled from: SnapshotDoubleState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Double getValue(androidx.compose.runtime.DoubleState r2) {
                double r0 = androidx.compose.runtime.DoubleState.access$getValue$jd(r2)
                java.lang.Double r2 = java.lang.Double.valueOf(r0)
                return r2
        }
    }

    static /* synthetic */ double access$getValue$jd(androidx.compose.runtime.DoubleState r2) {
            java.lang.Double r2 = super.getValue()
            double r0 = r2.doubleValue()
            return r0
    }

    double getDoubleValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    default java.lang.Double getValue() {
            r2 = this;
            double r0 = r2.getDoubleValue()
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Double getValue() {
            r1 = this;
            java.lang.Double r0 = r1.getValue()
            return r0
    }
}
