package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridItemScope.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J<\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScopeImpl;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "()V", "animateItem", "Landroidx/compose/ui/Modifier;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridItemScopeImpl implements androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScopeImpl INSTANCE = null;

    static {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScopeImpl r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScopeImpl
            r0.<init>()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScopeImpl.INSTANCE = r0
            return
    }

    private LazyStaggeredGridItemScopeImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope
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
}
