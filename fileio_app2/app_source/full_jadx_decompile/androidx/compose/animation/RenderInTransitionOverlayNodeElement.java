package androidx.compose.animation;
/* compiled from: RenderInTransitionOverlayNodeElement.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u001d\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bHÆ\u0003JK\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bHÆ\u0001J\b\u0010!\u001a\u00020\u0002H\u0016J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$H\u0096\u0002J\b\u0010%\u001a\u00020&H\u0016J\t\u0010'\u001a\u00020(HÖ\u0001J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0002H\u0016J\f\u0010,\u001a\u00020**\u00020-H\u0016R%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/RenderInTransitionOverlayNode;", "sharedTransitionScope", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "renderInOverlay", "Lkotlin/Function0;", "", "zIndexInOverlay", "", "clipInOverlay", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/animation/SharedTransitionScopeImpl;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)V", "getClipInOverlay", "()Lkotlin/jvm/functions/Function2;", "getRenderInOverlay", "()Lkotlin/jvm/functions/Function0;", "setRenderInOverlay", "(Lkotlin/jvm/functions/Function0;)V", "getSharedTransitionScope", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "setSharedTransitionScope", "(Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "getZIndexInOverlay", "()F", "component1", "component2", "component3", "component4", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderInTransitionOverlayNodeElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.animation.RenderInTransitionOverlayNode> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> clipInOverlay;
    private kotlin.jvm.functions.Function0<java.lang.Boolean> renderInOverlay;
    private androidx.compose.animation.SharedTransitionScopeImpl sharedTransitionScope;
    private final float zIndexInOverlay;

    static {
            return
    }

    public RenderInTransitionOverlayNodeElement(androidx.compose.animation.SharedTransitionScopeImpl r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2, float r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r4) {
            r0 = this;
            r0.<init>()
            r0.sharedTransitionScope = r1
            r0.renderInOverlay = r2
            r0.zIndexInOverlay = r3
            r0.clipInOverlay = r4
            return
    }

    public static /* synthetic */ androidx.compose.animation.RenderInTransitionOverlayNodeElement copy$default(androidx.compose.animation.RenderInTransitionOverlayNodeElement r0, androidx.compose.animation.SharedTransitionScopeImpl r1, kotlin.jvm.functions.Function0 r2, float r3, kotlin.jvm.functions.Function2 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r0.sharedTransitionScope
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r0.renderInOverlay
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            float r3 = r0.zIndexInOverlay
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r4 = r0.clipInOverlay
        L18:
            androidx.compose.animation.RenderInTransitionOverlayNodeElement r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScopeImpl component1() {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r1.sharedTransitionScope
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> component2() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.renderInOverlay
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.zIndexInOverlay
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> component4() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r0 = r1.clipInOverlay
            return r0
    }

    public final androidx.compose.animation.RenderInTransitionOverlayNodeElement copy(androidx.compose.animation.SharedTransitionScopeImpl r2, kotlin.jvm.functions.Function0<java.lang.Boolean> r3, float r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r5) {
            r1 = this;
            androidx.compose.animation.RenderInTransitionOverlayNodeElement r0 = new androidx.compose.animation.RenderInTransitionOverlayNodeElement
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.animation.RenderInTransitionOverlayNode create() {
            r5 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode r0 = new androidx.compose.animation.RenderInTransitionOverlayNode
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r5.sharedTransitionScope
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r5.renderInOverlay
            float r3 = r5.zIndexInOverlay
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r4 = r5.clipInOverlay
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.animation.RenderInTransitionOverlayNode create() {
            r1 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.animation.RenderInTransitionOverlayNodeElement
            r1 = 0
            if (r0 == 0) goto L26
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r3.sharedTransitionScope
            androidx.compose.animation.RenderInTransitionOverlayNodeElement r4 = (androidx.compose.animation.RenderInTransitionOverlayNodeElement) r4
            androidx.compose.animation.SharedTransitionScopeImpl r2 = r4.sharedTransitionScope
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L26
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r3.renderInOverlay
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r4.renderInOverlay
            if (r0 != r2) goto L26
            float r0 = r3.zIndexInOverlay
            float r2 = r4.zIndexInOverlay
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L26
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r0 = r3.clipInOverlay
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r4 = r4.clipInOverlay
            if (r0 != r4) goto L26
            r1 = 1
        L26:
            return r1
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> getClipInOverlay() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r0 = r1.clipInOverlay
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getRenderInOverlay() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.renderInOverlay
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScopeImpl getSharedTransitionScope() {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r1.sharedTransitionScope
            return r0
    }

    public final float getZIndexInOverlay() {
            r1 = this;
            float r0 = r1.zIndexInOverlay
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r2.sharedTransitionScope
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.renderInOverlay
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.zIndexInOverlay
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r1 = r2.clipInOverlay
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "renderInSharedTransitionOverlay"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "sharedTransitionScope"
            androidx.compose.animation.SharedTransitionScopeImpl r2 = r3.sharedTransitionScope
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "renderInOverlay"
            kotlin.jvm.functions.Function0<java.lang.Boolean> r2 = r3.renderInOverlay
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.zIndexInOverlay
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "zIndexInOverlay"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "clipInOverlayDuringTransition"
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r1 = r3.clipInOverlay
            r4.set(r0, r1)
            return
    }

    public final void setRenderInOverlay(kotlin.jvm.functions.Function0<java.lang.Boolean> r1) {
            r0 = this;
            r0.renderInOverlay = r1
            return
    }

    public final void setSharedTransitionScope(androidx.compose.animation.SharedTransitionScopeImpl r1) {
            r0 = this;
            r0.sharedTransitionScope = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RenderInTransitionOverlayNodeElement(sharedTransitionScope="
            r0.<init>(r1)
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r2.sharedTransitionScope
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", renderInOverlay="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r2.renderInOverlay
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", zIndexInOverlay="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.zIndexInOverlay
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", clipInOverlay="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r1 = r2.clipInOverlay
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.animation.RenderInTransitionOverlayNode r2) {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r1.sharedTransitionScope
            r2.setSharedScope(r0)
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.renderInOverlay
            r2.setRenderInOverlay(r0)
            float r0 = r1.zIndexInOverlay
            r2.setZIndexInOverlay(r0)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r0 = r1.clipInOverlay
            r2.setClipInOverlay(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.animation.RenderInTransitionOverlayNode r1) {
            r0 = this;
            androidx.compose.animation.RenderInTransitionOverlayNode r1 = (androidx.compose.animation.RenderInTransitionOverlayNode) r1
            r0.update2(r1)
            return
    }
}
