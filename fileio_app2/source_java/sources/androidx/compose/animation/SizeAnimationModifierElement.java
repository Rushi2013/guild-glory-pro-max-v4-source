package androidx.compose.animation;
/* compiled from: AnimationModifier.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00128\u0010\b\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J;\u0010\u0018\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J_\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072:\b\u0002\u0010\b\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0001J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0002H\u0016J\f\u0010%\u001a\u00020\u000e*\u00020&H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013RC\u0010\b\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/SizeAnimationModifierNode;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "alignment", "Landroidx/compose/ui/Alignment;", "finishedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "(Landroidx/compose/animation/core/FiniteAnimationSpec;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function2;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "getFinishedListener", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SizeAnimationModifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.animation.SizeAnimationModifierNode> {
    private final androidx.compose.ui.Alignment alignment;
    private final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> animationSpec;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> finishedListener;

    public SizeAnimationModifierElement(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1, androidx.compose.ui.Alignment r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.animationSpec = r1
            r0.alignment = r2
            r0.finishedListener = r3
            return
    }

    public static /* synthetic */ androidx.compose.animation.SizeAnimationModifierElement copy$default(androidx.compose.animation.SizeAnimationModifierElement r0, androidx.compose.animation.core.FiniteAnimationSpec r1, androidx.compose.ui.Alignment r2, kotlin.jvm.functions.Function2 r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r0.animationSpec
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.ui.Alignment r2 = r0.alignment
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r3 = r0.finishedListener
        L12:
            androidx.compose.animation.SizeAnimationModifierElement r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> component1() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            return r0
    }

    public final androidx.compose.ui.Alignment component2() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> component3() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r0 = r1.finishedListener
            return r0
    }

    public final androidx.compose.animation.SizeAnimationModifierElement copy(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r2, androidx.compose.ui.Alignment r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.animation.SizeAnimationModifierElement r0 = new androidx.compose.animation.SizeAnimationModifierElement
            r0.<init>(r2, r3, r4)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.animation.SizeAnimationModifierNode create() {
            r4 = this;
            androidx.compose.animation.SizeAnimationModifierNode r0 = new androidx.compose.animation.SizeAnimationModifierNode
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r4.animationSpec
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            androidx.compose.ui.Alignment r2 = r4.alignment
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r3 = r4.finishedListener
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.animation.SizeAnimationModifierNode create() {
            r1 = this;
            androidx.compose.animation.SizeAnimationModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.animation.SizeAnimationModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.SizeAnimationModifierElement r5 = (androidx.compose.animation.SizeAnimationModifierElement) r5
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r4.animationSpec
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r3 = r5.animationSpec
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.Alignment r1 = r4.alignment
            androidx.compose.ui.Alignment r3 = r5.alignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r1 = r4.finishedListener
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r5 = r5.finishedListener
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> getFinishedListener() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r0 = r1.finishedListener
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r2.animationSpec
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.Alignment r1 = r2.alignment
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r1 = r2.finishedListener
            if (r1 != 0) goto L17
            r1 = 0
            goto L1b
        L17:
            int r1 = r1.hashCode()
        L1b:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "animateContentSize"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "animationSpec"
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r2 = r3.animationSpec
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "alignment"
            androidx.compose.ui.Alignment r2 = r3.alignment
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "finishedListener"
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r1 = r3.finishedListener
            r4.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SizeAnimationModifierElement(animationSpec="
            r0.<init>(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r2.animationSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", finishedListener="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r1 = r2.finishedListener
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.animation.SizeAnimationModifierNode r2) {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            r2.setAnimationSpec(r0)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize, kotlin.Unit> r0 = r1.finishedListener
            r2.setListener(r0)
            androidx.compose.ui.Alignment r0 = r1.alignment
            r2.setAlignment(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.animation.SizeAnimationModifierNode r1) {
            r0 = this;
            androidx.compose.animation.SizeAnimationModifierNode r1 = (androidx.compose.animation.SizeAnimationModifierNode) r1
            r0.update2(r1)
            return
    }
}
