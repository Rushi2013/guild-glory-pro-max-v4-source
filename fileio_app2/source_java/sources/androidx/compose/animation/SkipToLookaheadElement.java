package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0010\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\f\u0010\u001a\u001a\u00020\u0018*\u00020\u001bH\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\tR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/SkipToLookaheadElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/SkipToLookaheadNode;", "scaleToBounds", "Landroidx/compose/animation/ScaleToBoundsImpl;", "isEnabled", "Lkotlin/Function0;", "", "(Landroidx/compose/animation/ScaleToBoundsImpl;Lkotlin/jvm/functions/Function0;)V", "()Lkotlin/jvm/functions/Function0;", "getScaleToBounds", "()Landroidx/compose/animation/ScaleToBoundsImpl;", "component1", "component2", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SkipToLookaheadElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.animation.SkipToLookaheadNode> {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled;
    private final androidx.compose.animation.ScaleToBoundsImpl scaleToBounds;

    public SkipToLookaheadElement() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public SkipToLookaheadElement(androidx.compose.animation.ScaleToBoundsImpl r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.scaleToBounds = r1
            r0.isEnabled = r2
            return
    }

    public /* synthetic */ SkipToLookaheadElement(androidx.compose.animation.ScaleToBoundsImpl r1, kotlin.jvm.functions.Function0 r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            kotlin.jvm.functions.Function0 r2 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultEnabled$p()
        Ld:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ androidx.compose.animation.SkipToLookaheadElement copy$default(androidx.compose.animation.SkipToLookaheadElement r0, androidx.compose.animation.ScaleToBoundsImpl r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.animation.ScaleToBoundsImpl r1 = r0.scaleToBounds
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r0.isEnabled
        Lc:
            androidx.compose.animation.SkipToLookaheadElement r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.animation.ScaleToBoundsImpl component1() {
            r1 = this;
            androidx.compose.animation.ScaleToBoundsImpl r0 = r1.scaleToBounds
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> component2() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            return r0
    }

    public final androidx.compose.animation.SkipToLookaheadElement copy(androidx.compose.animation.ScaleToBoundsImpl r2, kotlin.jvm.functions.Function0<java.lang.Boolean> r3) {
            r1 = this;
            androidx.compose.animation.SkipToLookaheadElement r0 = new androidx.compose.animation.SkipToLookaheadElement
            r0.<init>(r2, r3)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.animation.SkipToLookaheadNode create() {
            r3 = this;
            androidx.compose.animation.SkipToLookaheadNode r0 = new androidx.compose.animation.SkipToLookaheadNode
            androidx.compose.animation.ScaleToBoundsImpl r1 = r3.scaleToBounds
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r3.isEnabled
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.animation.SkipToLookaheadNode create() {
            r1 = this;
            androidx.compose.animation.SkipToLookaheadNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.animation.SkipToLookaheadElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.SkipToLookaheadElement r5 = (androidx.compose.animation.SkipToLookaheadElement) r5
            androidx.compose.animation.ScaleToBoundsImpl r1 = r4.scaleToBounds
            androidx.compose.animation.ScaleToBoundsImpl r3 = r5.scaleToBounds
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r4.isEnabled
            kotlin.jvm.functions.Function0<java.lang.Boolean> r5 = r5.isEnabled
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.animation.ScaleToBoundsImpl getScaleToBounds() {
            r1 = this;
            androidx.compose.animation.ScaleToBoundsImpl r0 = r1.scaleToBounds
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.animation.ScaleToBoundsImpl r0 = r2.scaleToBounds
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.isEnabled
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "skipToLookahead"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "scaleToBounds"
            androidx.compose.animation.ScaleToBoundsImpl r2 = r3.scaleToBounds
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "isEnabled"
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r3.isEnabled
            r4.set(r0, r1)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SkipToLookaheadElement(scaleToBounds="
            r0.<init>(r1)
            androidx.compose.animation.ScaleToBoundsImpl r1 = r2.scaleToBounds
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isEnabled="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.isEnabled
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.animation.SkipToLookaheadNode r2) {
            r1 = this;
            androidx.compose.animation.ScaleToBoundsImpl r0 = r1.scaleToBounds
            r2.setScaleToBounds(r0)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.isEnabled
            r2.setEnabled(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.animation.SkipToLookaheadNode r1) {
            r0 = this;
            androidx.compose.animation.SkipToLookaheadNode r1 = (androidx.compose.animation.SkipToLookaheadNode) r1
            r0.update2(r1)
            return
    }
}
