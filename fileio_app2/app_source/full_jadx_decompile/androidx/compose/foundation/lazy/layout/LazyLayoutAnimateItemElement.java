package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÂ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÂ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÂ\u0003J?\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimationSpecsNode;", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "placementSpec", "Landroidx/compose/ui/unit/IntOffset;", "fadeOutSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "component1", "component2", "component3", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutAnimateItemElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeInSpec;
    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeOutSpec;
    private final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> placementSpec;

    static {
            return
    }

    public LazyLayoutAnimateItemElement(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3) {
            r0 = this;
            r0.<init>()
            r0.fadeInSpec = r1
            r0.placementSpec = r2
            r0.fadeOutSpec = r3
            return
    }

    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> component1() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeInSpec
            return r0
    }

    private final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> component2() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r0 = r1.placementSpec
            return r0
    }

    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> component3() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeOutSpec
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement copy$default(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement r0, androidx.compose.animation.core.FiniteAnimationSpec r1, androidx.compose.animation.core.FiniteAnimationSpec r2, androidx.compose.animation.core.FiniteAnimationSpec r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r0.fadeInSpec
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2 = r0.placementSpec
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3 = r0.fadeOutSpec
        L12:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement copy(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement
            r0.<init>(r2, r3, r4)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode create() {
            r4 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r4.fadeInSpec
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2 = r4.placementSpec
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3 = r4.fadeOutSpec
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode create() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement) r5
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r4.fadeInSpec
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3 = r5.fadeInSpec
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1 = r4.placementSpec
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3 = r5.placementSpec
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r4.fadeOutSpec
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r5 = r5.fadeOutSpec
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r3.fadeInSpec
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2 = r3.placementSpec
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2 = r3.fadeOutSpec
            if (r2 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r2.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "animateItem"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "fadeInSpec"
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2 = r3.fadeInSpec
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "placementSpec"
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2 = r3.placementSpec
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "fadeOutSpec"
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r3.fadeOutSpec
            r4.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LazyLayoutAnimateItemElement(fadeInSpec="
            r0.<init>(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r2.fadeInSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", placementSpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1 = r2.placementSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fadeOutSpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r2.fadeOutSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r2) {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeInSpec
            r2.setFadeInSpec(r0)
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r0 = r1.placementSpec
            r2.setPlacementSpec(r0)
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeOutSpec
            r2.setFadeOutSpec(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r1) {
            r0 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode) r1
            r0.update2(r1)
            return
    }
}
