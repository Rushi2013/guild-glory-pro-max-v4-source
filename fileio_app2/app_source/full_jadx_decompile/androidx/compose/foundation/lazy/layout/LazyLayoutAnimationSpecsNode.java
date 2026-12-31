package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\r¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimationSpecsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "getFadeInSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "setFadeInSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "getFadeOutSpec", "setFadeOutSpec", "getPlacementSpec", "setPlacementSpec", "modifyParentData", "", "Landroidx/compose/ui/unit/Density;", "parentData", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutAnimationSpecsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.ParentDataModifierNode {
    public static final int $stable = 8;
    private androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeInSpec;
    private androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeOutSpec;
    private androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> placementSpec;

    static {
            return
    }

    public LazyLayoutAnimationSpecsNode(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3) {
            r0 = this;
            r0.<init>()
            r0.fadeInSpec = r1
            r0.placementSpec = r2
            r0.fadeOutSpec = r3
            return
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getFadeInSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeInSpec
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getFadeOutSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeOutSpec
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> getPlacementSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r0 = r1.placementSpec
            return r0
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            return r0
    }

    public final void setFadeInSpec(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.fadeInSpec = r1
            return
    }

    public final void setFadeOutSpec(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.fadeOutSpec = r1
            return
    }

    public final void setPlacementSpec(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1) {
            r0 = this;
            r0.placementSpec = r1
            return
    }
}
