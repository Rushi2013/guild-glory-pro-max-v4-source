package androidx.compose.runtime;
/* compiled from: SnapshotIntState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0012\u0010\u0003\u001a\u00020\u0002X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/IntState;", "Landroidx/compose/runtime/State;", "", "intValue", "getIntValue", "()I", "value", "getValue", "()Ljava/lang/Integer;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface IntState extends androidx.compose.runtime.State<java.lang.Integer> {

    /* compiled from: SnapshotIntState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Integer getValue(androidx.compose.runtime.IntState r0) {
                int r0 = androidx.compose.runtime.IntState.access$getValue$jd(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    static /* synthetic */ int access$getValue$jd(androidx.compose.runtime.IntState r0) {
            java.lang.Integer r0 = super.getValue()
            int r0 = r0.intValue()
            return r0
    }

    int getIntValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    default java.lang.Integer getValue() {
            r1 = this;
            int r0 = r1.getIntValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Integer getValue() {
            r1 = this;
            java.lang.Integer r0 = r1.getValue()
            return r0
    }
}
