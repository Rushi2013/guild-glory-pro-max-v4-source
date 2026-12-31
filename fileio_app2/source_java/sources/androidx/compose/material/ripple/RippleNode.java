package androidx.compose.material.ripple;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B3\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010J*\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H&ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0016H\u0002J\b\u00102\u001a\u00020*H\u0016J\u001a\u00103\u001a\u00020*2\u0006\u0010-\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020*2\u0006\u0010+\u001a\u00020,H&J\u0018\u00108\u001a\u00020*2\u0006\u0010+\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0002J\f\u0010<\u001a\u00020**\u00020=H\u0016J\f\u0010>\u001a\u00020**\u00020?H&R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0017R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u001b8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR&\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f@BX\u0084\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b!\u0010\u001dR\u0014\u0010#\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006@"}, d2 = {"Landroidx/compose/material/ripple/RippleNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBounded", "()Z", "hasValidSize", "pendingInteractions", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/foundation/interaction/PressInteraction;", "F", "getRippleAlpha", "()Lkotlin/jvm/functions/Function0;", "rippleColor", "Landroidx/compose/ui/graphics/Color;", "getRippleColor-0d7_KjU", "()J", "<set-?>", "Landroidx/compose/ui/geometry/Size;", "rippleSize", "getRippleSize-NH-jbRc", "J", "shouldAutoInvalidate", "getShouldAutoInvalidate", "stateLayer", "Landroidx/compose/material/ripple/StateLayer;", "targetRadius", "", "addRipple", "", "interaction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "size", "addRipple-12SF9DM", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;JF)V", "handlePressInteraction", "pressInteraction", "onAttach", "onRemeasured", "Landroidx/compose/ui/unit/IntSize;", "onRemeasured-ozmzZPI", "(J)V", "removeRipple", "updateStateLayer", "Landroidx/compose/foundation/interaction/Interaction;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawRipples", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class RippleNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.LayoutAwareModifierNode {
    public static final int $stable = 8;
    private final boolean bounded;
    private final androidx.compose.ui.graphics.ColorProducer color;
    private boolean hasValidSize;
    private final androidx.compose.foundation.interaction.InteractionSource interactionSource;
    private final androidx.collection.MutableObjectList<androidx.compose.foundation.interaction.PressInteraction> pendingInteractions;
    private final float radius;
    private final kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> rippleAlpha;
    private long rippleSize;
    private final boolean shouldAutoInvalidate;
    private androidx.compose.material.ripple.StateLayer stateLayer;
    private float targetRadius;

    static {
            return
    }

    private RippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r5) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.bounded = r2
            r0.radius = r3
            r0.color = r4
            r0.rippleAlpha = r5
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3677getZeroNHjbRc()
            r0.rippleSize = r1
            androidx.collection.MutableObjectList r1 = new androidx.collection.MutableObjectList
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            r0.pendingInteractions = r1
            return
    }

    public /* synthetic */ RippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4, kotlin.jvm.functions.Function0 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ boolean access$getHasValidSize$p(androidx.compose.material.ripple.RippleNode r0) {
            boolean r0 = r0.hasValidSize
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.InteractionSource access$getInteractionSource$p(androidx.compose.material.ripple.RippleNode r0) {
            androidx.compose.foundation.interaction.InteractionSource r0 = r0.interactionSource
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableObjectList access$getPendingInteractions$p(androidx.compose.material.ripple.RippleNode r0) {
            androidx.collection.MutableObjectList<androidx.compose.foundation.interaction.PressInteraction> r0 = r0.pendingInteractions
            return r0
    }

    public static final /* synthetic */ void access$handlePressInteraction(androidx.compose.material.ripple.RippleNode r0, androidx.compose.foundation.interaction.PressInteraction r1) {
            r0.handlePressInteraction(r1)
            return
    }

    public static final /* synthetic */ void access$updateStateLayer(androidx.compose.material.ripple.RippleNode r0, androidx.compose.foundation.interaction.Interaction r1, kotlinx.coroutines.CoroutineScope r2) {
            r0.updateStateLayer(r1, r2)
            return
    }

    private final void handlePressInteraction(androidx.compose.foundation.interaction.PressInteraction r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
            if (r0 == 0) goto Le
            androidx.compose.foundation.interaction.PressInteraction$Press r4 = (androidx.compose.foundation.interaction.PressInteraction.Press) r4
            long r0 = r3.rippleSize
            float r2 = r3.targetRadius
            r3.mo1413addRipple12SF9DM(r4, r0, r2)
            goto L29
        Le:
            boolean r0 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction.Release
            if (r0 == 0) goto L1c
            androidx.compose.foundation.interaction.PressInteraction$Release r4 = (androidx.compose.foundation.interaction.PressInteraction.Release) r4
            androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.getPress()
            r3.removeRipple(r4)
            goto L29
        L1c:
            boolean r0 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction.Cancel
            if (r0 == 0) goto L29
            androidx.compose.foundation.interaction.PressInteraction$Cancel r4 = (androidx.compose.foundation.interaction.PressInteraction.Cancel) r4
            androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.getPress()
            r3.removeRipple(r4)
        L29:
            return
    }

    private final void updateStateLayer(androidx.compose.foundation.interaction.Interaction r4, kotlinx.coroutines.CoroutineScope r5) {
            r3 = this;
            androidx.compose.material.ripple.StateLayer r0 = r3.stateLayer
            if (r0 != 0) goto L15
            androidx.compose.material.ripple.StateLayer r0 = new androidx.compose.material.ripple.StateLayer
            boolean r1 = r3.bounded
            kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r2 = r3.rippleAlpha
            r0.<init>(r1, r2)
            r1 = r3
            androidx.compose.ui.node.DrawModifierNode r1 = (androidx.compose.ui.node.DrawModifierNode) r1
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
            r3.stateLayer = r0
        L15:
            r0.handleInteraction$material_ripple_release(r4, r5)
            return
    }

    /* renamed from: addRipple-12SF9DM */
    public abstract void mo1413addRipple12SF9DM(androidx.compose.foundation.interaction.PressInteraction.Press r1, long r2, float r4);

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r6) {
            r5 = this;
            r6.drawContent()
            androidx.compose.material.ripple.StateLayer r0 = r5.stateLayer
            if (r0 == 0) goto L13
            r1 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r1 = (androidx.compose.ui.graphics.drawscope.DrawScope) r1
            float r2 = r5.targetRadius
            long r3 = r5.m1426getRippleColor0d7_KjU()
            r0.m1431drawStateLayermxwnekA(r1, r2, r3)
        L13:
            androidx.compose.ui.graphics.drawscope.DrawScope r6 = (androidx.compose.ui.graphics.drawscope.DrawScope) r6
            r5.drawRipples(r6)
            return
    }

    public abstract void drawRipples(androidx.compose.ui.graphics.drawscope.DrawScope r1);

    protected final boolean getBounded() {
            r1 = this;
            boolean r0 = r1.bounded
            return r0
    }

    protected final kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> getRippleAlpha() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r0 = r1.rippleAlpha
            return r0
    }

    /* renamed from: getRippleColor-0d7_KjU  reason: not valid java name */
    public final long m1426getRippleColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r2.color
            long r0 = r0.mo1740invoke0d7_KjU()
            return r0
    }

    /* renamed from: getRippleSize-NH-jbRc  reason: not valid java name */
    protected final long m1427getRippleSizeNHjbRc() {
            r2 = this;
            long r0 = r2.rippleSize
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r6 = this;
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.material.ripple.RippleNode$onAttach$1 r1 = new androidx.compose.material.ripple.RippleNode$onAttach$1
            r2 = 0
            r1.<init>(r6, r2)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo363onRemeasuredozmzZPI(long r4) {
            r3 = this;
            r0 = 1
            r3.hasValidSize = r0
            r0 = r3
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r0)
            long r4 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r4)
            r3.rippleSize = r4
            float r4 = r3.radius
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L21
            boolean r4 = r3.bounded
            long r1 = r3.rippleSize
            float r4 = androidx.compose.material.ripple.RippleAnimationKt.m1418getRippleEndRadiuscSwnlzA(r0, r4, r1)
            goto L27
        L21:
            float r4 = r3.radius
            float r4 = r0.mo373toPx0680j_4(r4)
        L27:
            r3.targetRadius = r4
            androidx.collection.MutableObjectList<androidx.compose.foundation.interaction.PressInteraction> r4 = r3.pendingInteractions
            androidx.collection.ObjectList r4 = (androidx.collection.ObjectList) r4
            java.lang.Object[] r5 = r4.content
            int r4 = r4._size
            r0 = 0
        L32:
            if (r0 >= r4) goto L3e
            r1 = r5[r0]
            androidx.compose.foundation.interaction.PressInteraction r1 = (androidx.compose.foundation.interaction.PressInteraction) r1
            r3.handlePressInteraction(r1)
            int r0 = r0 + 1
            goto L32
        L3e:
            androidx.collection.MutableObjectList<androidx.compose.foundation.interaction.PressInteraction> r4 = r3.pendingInteractions
            r4.clear()
            return
    }

    public abstract void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r1);
}
