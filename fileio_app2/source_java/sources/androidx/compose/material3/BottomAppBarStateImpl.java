package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR+\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010R$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0010R+\u0010\u0017\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u0010¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/BottomAppBarStateImpl;", "Landroidx/compose/material3/BottomAppBarState;", "initialHeightOffsetLimit", "", "initialHeightOffset", "initialContentOffset", "(FFF)V", "_heightOffset", "Landroidx/compose/runtime/MutableFloatState;", "collapsedFraction", "getCollapsedFraction", "()F", "<set-?>", "contentOffset", "getContentOffset", "setContentOffset", "(F)V", "contentOffset$delegate", "Landroidx/compose/runtime/MutableFloatState;", "newOffset", "heightOffset", "getHeightOffset", "setHeightOffset", "heightOffsetLimit", "getHeightOffsetLimit", "setHeightOffsetLimit", "heightOffsetLimit$delegate", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BottomAppBarStateImpl implements androidx.compose.material3.BottomAppBarState {
    private androidx.compose.runtime.MutableFloatState _heightOffset;
    private final androidx.compose.runtime.MutableFloatState contentOffset$delegate;
    private final androidx.compose.runtime.MutableFloatState heightOffsetLimit$delegate;

    public BottomAppBarStateImpl(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.heightOffsetLimit$delegate = r1
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r3)
            r0.contentOffset$delegate = r1
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r2)
            r0._heightOffset = r1
            return
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getCollapsedFraction() {
            r2 = this;
            float r0 = r2.getHeightOffsetLimit()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La
            goto L14
        La:
            float r0 = r2.getHeightOffset()
            float r1 = r2.getHeightOffsetLimit()
            float r1 = r0 / r1
        L14:
            return r1
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getContentOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.contentOffset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getHeightOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1._heightOffset
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public float getHeightOffsetLimit() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.heightOffsetLimit$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setContentOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.contentOffset$delegate
            r0.setFloatValue(r2)
            return
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setHeightOffset(float r4) {
            r3 = this;
            androidx.compose.runtime.MutableFloatState r0 = r3._heightOffset
            float r1 = r3.getHeightOffsetLimit()
            r2 = 0
            float r4 = kotlin.ranges.RangesKt.coerceIn(r4, r1, r2)
            r0.setFloatValue(r4)
            return
    }

    @Override // androidx.compose.material3.BottomAppBarState
    public void setHeightOffsetLimit(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.heightOffsetLimit$delegate
            r0.setFloatValue(r2)
            return
    }
}
