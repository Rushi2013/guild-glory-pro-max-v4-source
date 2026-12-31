package androidx.compose.runtime;
/* compiled from: SnapshotLongState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0018\u0010\u0004\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableLongState;", "Landroidx/compose/runtime/LongState;", "Landroidx/compose/runtime/MutableState;", "", "longValue", "getLongValue", "()J", "setLongValue", "(J)V", "value", "getValue", "()Ljava/lang/Long;", "setValue", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MutableLongState extends androidx.compose.runtime.LongState, androidx.compose.runtime.MutableState<java.lang.Long> {

    /* compiled from: SnapshotLongState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Long getValue(androidx.compose.runtime.MutableLongState r2) {
                long r0 = androidx.compose.runtime.MutableLongState.access$getValue$jd(r2)
                java.lang.Long r2 = java.lang.Long.valueOf(r0)
                return r2
        }

        @java.lang.Deprecated
        public static void setValue(androidx.compose.runtime.MutableLongState r0, long r1) {
                androidx.compose.runtime.MutableLongState.access$setValue$jd(r0, r1)
                return
        }
    }

    static /* synthetic */ long access$getValue$jd(androidx.compose.runtime.MutableLongState r2) {
            java.lang.Long r2 = super.getValue()
            long r0 = r2.longValue()
            return r0
    }

    static /* synthetic */ void access$setValue$jd(androidx.compose.runtime.MutableLongState r0, long r1) {
            super.setValue(r1)
            return
    }

    @Override // androidx.compose.runtime.LongState
    long getLongValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    default java.lang.Long getValue() {
            r2 = this;
            long r0 = r2.getLongValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.LongState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Long getValue() {
            r1 = this;
            java.lang.Long r0 = r1.getValue()
            return r0
    }

    void setLongValue(long r1);

    default void setValue(long r1) {
            r0 = this;
            r0.setLongValue(r1)
            return
    }

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(java.lang.Long r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            r2.setValue(r0)
            return
    }
}
