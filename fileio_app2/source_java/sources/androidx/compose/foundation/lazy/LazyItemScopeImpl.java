package androidx.compose.foundation.lazy;
/* compiled from: LazyItemScopeImpl.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ<\u0010\u000b\u001a\u00020\f*\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016J\u0014\u0010\u0013\u001a\u00020\f*\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0014\u0010\u0015\u001a\u00020\f*\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0014\u0010\u0016\u001a\u00020\f*\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "()V", "maxHeightState", "Landroidx/compose/runtime/MutableIntState;", "maxWidthState", "setMaxSize", "", "width", "", "height", "animateItem", "Landroidx/compose/ui/Modifier;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "fillParentMaxHeight", "fraction", "fillParentMaxSize", "fillParentMaxWidth", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyItemScopeImpl implements androidx.compose.foundation.lazy.LazyItemScope {
    public static final int $stable = 0;
    private androidx.compose.runtime.MutableIntState maxHeightState;
    private androidx.compose.runtime.MutableIntState maxWidthState;

    static {
            return
    }

    public LazyItemScopeImpl() {
            r2 = this;
            r2.<init>()
            r0 = 2147483647(0x7fffffff, float:NaN)
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r0)
            r2.maxWidthState = r1
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r0)
            r2.maxHeightState = r0
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    public androidx.compose.ui.Modifier animateItem(androidx.compose.ui.Modifier r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r4, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r5) {
            r1 = this;
            if (r3 != 0) goto L7
            if (r4 != 0) goto L7
            if (r5 != 0) goto L7
            goto L12
        L7:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement
            r0.<init>(r3, r4, r5)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
        L12:
            return r2
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    public androidx.compose.ui.Modifier fillParentMaxHeight(androidx.compose.ui.Modifier r10, float r11) {
            r9 = this;
            androidx.compose.runtime.MutableIntState r0 = r9.maxHeightState
            androidx.compose.foundation.lazy.ParentSizeElement r8 = new androidx.compose.foundation.lazy.ParentSizeElement
            r4 = r0
            androidx.compose.runtime.State r4 = (androidx.compose.runtime.State) r4
            r6 = 2
            r7 = 0
            r3 = 0
            java.lang.String r5 = "fillParentMaxHeight"
            r1 = r8
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r10 = r10.then(r8)
            return r10
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    public androidx.compose.ui.Modifier fillParentMaxSize(androidx.compose.ui.Modifier r5, float r6) {
            r4 = this;
            androidx.compose.runtime.MutableIntState r0 = r4.maxWidthState
            androidx.compose.runtime.MutableIntState r1 = r4.maxHeightState
            androidx.compose.foundation.lazy.ParentSizeElement r2 = new androidx.compose.foundation.lazy.ParentSizeElement
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1
            java.lang.String r3 = "fillParentMaxSize"
            r2.<init>(r6, r0, r1, r3)
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r5 = r5.then(r2)
            return r5
    }

    @Override // androidx.compose.foundation.lazy.LazyItemScope
    public androidx.compose.ui.Modifier fillParentMaxWidth(androidx.compose.ui.Modifier r10, float r11) {
            r9 = this;
            androidx.compose.runtime.MutableIntState r0 = r9.maxWidthState
            androidx.compose.foundation.lazy.ParentSizeElement r8 = new androidx.compose.foundation.lazy.ParentSizeElement
            r3 = r0
            androidx.compose.runtime.State r3 = (androidx.compose.runtime.State) r3
            r6 = 4
            r7 = 0
            r4 = 0
            java.lang.String r5 = "fillParentMaxWidth"
            r1 = r8
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r10 = r10.then(r8)
            return r10
    }

    public final void setMaxSize(int r2, int r3) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.maxWidthState
            r0.setIntValue(r2)
            androidx.compose.runtime.MutableIntState r2 = r1.maxHeightState
            r2.setIntValue(r3)
            return
    }
}
