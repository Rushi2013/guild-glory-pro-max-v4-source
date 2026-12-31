package androidx.compose.runtime;
/* compiled from: SnapshotIntState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0018\u0010\u0004\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/IntState;", "Landroidx/compose/runtime/MutableState;", "", "intValue", "getIntValue", "()I", "setIntValue", "(I)V", "value", "getValue", "()Ljava/lang/Integer;", "setValue", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MutableIntState extends androidx.compose.runtime.IntState, androidx.compose.runtime.MutableState<java.lang.Integer> {

    /* compiled from: SnapshotIntState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static java.lang.Integer getValue(androidx.compose.runtime.MutableIntState r0) {
                int r0 = androidx.compose.runtime.MutableIntState.access$getValue$jd(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }

        @java.lang.Deprecated
        public static void setValue(androidx.compose.runtime.MutableIntState r0, int r1) {
                androidx.compose.runtime.MutableIntState.access$setValue$jd(r0, r1)
                return
        }
    }

    static /* synthetic */ int access$getValue$jd(androidx.compose.runtime.MutableIntState r0) {
            java.lang.Integer r0 = super.getValue()
            int r0 = r0.intValue()
            return r0
    }

    static /* synthetic */ void access$setValue$jd(androidx.compose.runtime.MutableIntState r0, int r1) {
            super.setValue(r1)
            return
    }

    @Override // androidx.compose.runtime.IntState
    int getIntValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    default java.lang.Integer getValue() {
            r1 = this;
            int r0 = r1.getIntValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // androidx.compose.runtime.IntState, androidx.compose.runtime.State
    /* bridge */ /* synthetic */ default java.lang.Integer getValue() {
            r1 = this;
            java.lang.Integer r0 = r1.getValue()
            return r0
    }

    void setIntValue(int r1);

    default void setValue(int r1) {
            r0 = this;
            r0.setIntValue(r1)
            return
    }

    @Override // androidx.compose.runtime.MutableState
    /* bridge */ /* synthetic */ default void setValue(java.lang.Integer r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.setValue(r1)
            return
    }
}
