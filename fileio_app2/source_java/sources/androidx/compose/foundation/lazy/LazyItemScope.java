package androidx.compose.foundation.lazy;
/* compiled from: LazyItemScope.kt */
@androidx.compose.foundation.lazy.LazyScopeMarker
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001JB\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016J\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0017J\u0016\u0010\f\u001a\u00020\u0003*\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u0006H&J\u0016\u0010\u000e\u001a\u00020\u0003*\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u0006H&J\u0016\u0010\u000f\u001a\u00020\u0003*\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyItemScope;", "", "animateItem", "Landroidx/compose/ui/Modifier;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "animateItemPlacement", "animationSpec", "fillParentMaxHeight", "fraction", "fillParentMaxSize", "fillParentMaxWidth", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LazyItemScope {

    /* compiled from: LazyItemScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier animateItem(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.access$animateItem$jd(r0, r1, r2, r3, r4)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier animateItem$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec r2, androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.animation.core.FiniteAnimationSpec r4, int r5, java.lang.Object r6) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.animateItem$default(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }

        @kotlin.Deprecated(message = "Use Modifier.animateItem() instead", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier animateItemPlacement(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.access$animateItemPlacement$jd(r0, r1, r2)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier animateItemPlacement$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.animateItemPlacement$default(r0, r1, r2, r3, r4)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxHeight$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxHeight$default(r0, r1, r2, r3, r4)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxSize$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxSize$default(r0, r1, r2, r3, r4)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxWidth$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.lazy.LazyItemScope.fillParentMaxWidth$default(r0, r1, r2, r3, r4)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$animateItem$jd(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec r2, androidx.compose.animation.core.FiniteAnimationSpec r3, androidx.compose.animation.core.FiniteAnimationSpec r4) {
            androidx.compose.ui.Modifier r0 = super.animateItem(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$animateItemPlacement$jd(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec r2) {
            androidx.compose.ui.Modifier r0 = super.animateItemPlacement(r1, r2)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier animateItem$default(androidx.compose.foundation.lazy.LazyItemScope r6, androidx.compose.ui.Modifier r7, androidx.compose.animation.core.FiniteAnimationSpec r8, androidx.compose.animation.core.FiniteAnimationSpec r9, androidx.compose.animation.core.FiniteAnimationSpec r10, int r11, java.lang.Object r12) {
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

    static /* synthetic */ androidx.compose.ui.Modifier animateItemPlacement$default(androidx.compose.foundation.lazy.LazyItemScope r2, androidx.compose.ui.Modifier r3, androidx.compose.animation.core.FiniteAnimationSpec r4, int r5, java.lang.Object r6) {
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

    static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxHeight$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            r2 = 1065353216(0x3f800000, float:1.0)
        L8:
            androidx.compose.ui.Modifier r0 = r0.fillParentMaxHeight(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: fillParentMaxHeight"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxSize$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            r2 = 1065353216(0x3f800000, float:1.0)
        L8:
            androidx.compose.ui.Modifier r0 = r0.fillParentMaxSize(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: fillParentMaxSize"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier fillParentMaxWidth$default(androidx.compose.foundation.lazy.LazyItemScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            r2 = 1065353216(0x3f800000, float:1.0)
        L8:
            androidx.compose.ui.Modifier r0 = r0.fillParentMaxWidth(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: fillParentMaxWidth"
            r0.<init>(r1)
            throw r0
    }

    default androidx.compose.ui.Modifier animateItem(androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4) {
            r0 = this;
            return r1
    }

    @kotlin.Deprecated(message = "Use Modifier.animateItem() instead", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
    default androidx.compose.ui.Modifier animateItemPlacement(androidx.compose.ui.Modifier r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3) {
            r1 = this;
            r0 = 0
            androidx.compose.ui.Modifier r2 = r1.animateItem(r2, r0, r3, r0)
            return r2
    }

    androidx.compose.ui.Modifier fillParentMaxHeight(androidx.compose.ui.Modifier r1, float r2);

    androidx.compose.ui.Modifier fillParentMaxSize(androidx.compose.ui.Modifier r1, float r2);

    androidx.compose.ui.Modifier fillParentMaxWidth(androidx.compose.ui.Modifier r1, float r2);
}
