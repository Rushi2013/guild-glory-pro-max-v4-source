package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridItemScope.kt */
@androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScopeMarker
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0017\u0082\u0001\u0001\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScope;", "", "animateItem", "Landroidx/compose/ui/Modifier;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "animateItemPlacement", "animationSpec", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemScopeImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LazyStaggeredGridItemScope {
    static /* synthetic */ androidx.compose.ui.Modifier animateItem$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r6, androidx.compose.ui.Modifier r7, androidx.compose.animation.core.FiniteAnimationSpec r8, androidx.compose.animation.core.FiniteAnimationSpec r9, androidx.compose.animation.core.FiniteAnimationSpec r10, int r11, java.lang.Object r12) {
            if (r12 != 0) goto L35
            r12 = r11 & 1
            r0 = 5
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 0
            r3 = 0
            if (r12 == 0) goto L11
            androidx.compose.animation.core.SpringSpec r8 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r1, r3, r0, r3)
            androidx.compose.animation.core.FiniteAnimationSpec r8 = (androidx.compose.animation.core.FiniteAnimationSpec) r8
        L11:
            r12 = r11 & 2
            if (r12 == 0) goto L26
            androidx.compose.ui.unit.IntOffset$Companion r9 = androidx.compose.ui.unit.IntOffset.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r9)
            androidx.compose.ui.unit.IntOffset r9 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r4)
            r12 = 1
            androidx.compose.animation.core.SpringSpec r9 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r1, r9, r12, r3)
            androidx.compose.animation.core.FiniteAnimationSpec r9 = (androidx.compose.animation.core.FiniteAnimationSpec) r9
        L26:
            r11 = r11 & 4
            if (r11 == 0) goto L30
            androidx.compose.animation.core.SpringSpec r10 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r1, r3, r0, r3)
            androidx.compose.animation.core.FiniteAnimationSpec r10 = (androidx.compose.animation.core.FiniteAnimationSpec) r10
        L30:
            androidx.compose.ui.Modifier r6 = r6.animateItem(r7, r8, r9, r10)
            return r6
        L35:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: animateItem"
            r6.<init>(r7)
            throw r6
    }

    static /* synthetic */ androidx.compose.ui.Modifier animateItemPlacement$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope r2, androidx.compose.ui.Modifier r3, androidx.compose.animation.core.FiniteAnimationSpec r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L1f
            r6 = 1
            r5 = r5 & r6
            if (r5 == 0) goto L1a
            androidx.compose.ui.unit.IntOffset$Companion r4 = androidx.compose.ui.unit.IntOffset.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r4)
            androidx.compose.ui.unit.IntOffset r4 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r4)
            r5 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r1, r4, r6, r5)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L1a:
            androidx.compose.ui.Modifier r2 = r2.animateItemPlacement(r3, r4)
            return r2
        L1f:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Super calls with default arguments not supported in this target, function: animateItemPlacement"
            r2.<init>(r3)
            throw r2
    }

    androidx.compose.ui.Modifier animateItem(androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4);

    @kotlin.Deprecated(message = "Use Modifier.animateItem() instead", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
    default androidx.compose.ui.Modifier animateItemPlacement(androidx.compose.ui.Modifier r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3) {
            r1 = this;
            r0 = 0
            androidx.compose.ui.Modifier r2 = r1.animateItem(r2, r0, r3, r0)
            return r2
    }
}
