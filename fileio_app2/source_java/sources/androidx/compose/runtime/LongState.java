package androidx.compose.runtime;
/* compiled from: SnapshotLongState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0012\u0010\u0003\u001a\u00020\u0002X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/LongState;", "Landroidx/compose/runtime/State;", "", "longValue", "getLongValue", "()J", "value", "getValue", "()Ljava/lang/Long;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LongState extends androidx.compose.runtime.State<java.lang.Long> {

    /* compiled from: SnapshotLongState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Long getValue(androidx.compose.runtime.LongState r2) {
                long r0 = androidx.compose.runtime.LongState.access$getValue$jd(r2)
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                return r2
        }
    }

    static /* synthetic */ long access$getValue$jd(androidx.compose.runtime.LongState r2) {
            java.lang.Long r2 = super.getValue()
            long r0 = r2.longValue()
            return r0
    }

    long getLongValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    default java.lang.Long getValue() {
            r2 = this;
            long r0 = r2.getLongValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Long getValue() {
            r1 = this;
            java.lang.Long r0 = r1.getValue()
            return r0
    }
}
