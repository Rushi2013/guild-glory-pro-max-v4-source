package androidx.compose.material.ripple;
/* compiled from: Ripple.android.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJ*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010 \u001a\u00020\u0010H\u0002J\b\u0010!\u001a\u00020\u0017H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0016J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\f\u0010$\u001a\u00020\u0017*\u00020%H\u0016R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Landroidx/compose/material/ripple/AndroidRippleNode;", "Landroidx/compose/material/ripple/RippleNode;", "Landroidx/compose/material/ripple/RippleHostKey;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "rippleContainer", "Landroidx/compose/material/ripple/RippleContainer;", "value", "Landroidx/compose/material/ripple/RippleHostView;", "rippleHostView", "setRippleHostView", "(Landroidx/compose/material/ripple/RippleHostView;)V", "addRipple", "", "interaction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "size", "Landroidx/compose/ui/geometry/Size;", "targetRadius", "", "addRipple-12SF9DM", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;JF)V", "getOrCreateRippleContainer", "onDetach", "onResetRippleHostView", "removeRipple", "drawRipples", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidRippleNode extends androidx.compose.material.ripple.RippleNode implements androidx.compose.material.ripple.RippleHostKey {
    public static final int $stable = 8;
    private androidx.compose.material.ripple.RippleContainer rippleContainer;
    private androidx.compose.material.ripple.RippleHostView rippleHostView;

    static {
            return
    }

    private AndroidRippleNode(androidx.compose.foundation.interaction.InteractionSource r8, boolean r9, float r10, androidx.compose.ui.graphics.ColorProducer r11, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ AndroidRippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4, kotlin.jvm.functions.Function0 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private final androidx.compose.material.ripple.RippleContainer getOrCreateRippleContainer() {
            r2 = this;
            androidx.compose.material.ripple.RippleContainer r0 = r2.rippleContainer
            if (r0 == 0) goto L8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L8:
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup r0 = androidx.compose.material.ripple.Ripple_androidKt.access$findNearestViewGroup(r0)
            androidx.compose.material.ripple.RippleContainer r0 = androidx.compose.material.ripple.Ripple_androidKt.access$createAndAttachRippleContainerIfNeeded(r0)
            r2.rippleContainer = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    private final void setRippleHostView(androidx.compose.material.ripple.RippleHostView r1) {
            r0 = this;
            r0.rippleHostView = r1
            r1 = r0
            androidx.compose.ui.node.DrawModifierNode r1 = (androidx.compose.ui.node.DrawModifierNode) r1
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
            return
    }

    @Override // androidx.compose.material.ripple.RippleNode
    /* renamed from: addRipple-12SF9DM  reason: not valid java name */
    public void mo1413addRipple12SF9DM(androidx.compose.foundation.interaction.PressInteraction.Press r14, long r15, float r17) {
            r13 = this;
            r0 = r13
            androidx.compose.material.ripple.RippleContainer r1 = r13.getOrCreateRippleContainer()
            r2 = r0
            androidx.compose.material.ripple.RippleHostKey r2 = (androidx.compose.material.ripple.RippleHostKey) r2
            androidx.compose.material.ripple.RippleHostView r1 = r1.getRippleHostView(r2)
            boolean r5 = r13.getBounded()
            int r8 = kotlin.math.MathKt.roundToInt(r17)
            long r9 = r13.m1426getRippleColor0d7_KjU()
            kotlin.jvm.functions.Function0 r2 = r13.getRippleAlpha()
            java.lang.Object r2 = r2.invoke()
            androidx.compose.material.ripple.RippleAlpha r2 = (androidx.compose.material.ripple.RippleAlpha) r2
            float r11 = r2.getPressedAlpha()
            androidx.compose.material.ripple.AndroidRippleNode$addRipple$1$1$1 r2 = new androidx.compose.material.ripple.AndroidRippleNode$addRipple$1$1$1
            r2.<init>(r13)
            r12 = r2
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r3 = r1
            r4 = r14
            r6 = r15
            r3.m1421addRippleKOepWvA(r4, r5, r6, r8, r9, r11, r12)
            r13.setRippleHostView(r1)
            return
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void drawRipples(androidx.compose.ui.graphics.drawscope.DrawScope r8) {
            r7 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r8.getDrawContext()
            androidx.compose.ui.graphics.Canvas r8 = r8.getCanvas()
            androidx.compose.material.ripple.RippleHostView r6 = r7.rippleHostView
            if (r6 == 0) goto L2d
            long r1 = r7.m1427getRippleSizeNHjbRc()
            long r3 = r7.m1426getRippleColor0d7_KjU()
            kotlin.jvm.functions.Function0 r0 = r7.getRippleAlpha()
            java.lang.Object r0 = r0.invoke()
            androidx.compose.material.ripple.RippleAlpha r0 = (androidx.compose.material.ripple.RippleAlpha) r0
            float r5 = r0.getPressedAlpha()
            r0 = r6
            r0.m1422setRippleProperties07v42R4(r1, r3, r5)
            android.graphics.Canvas r8 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r8)
            r6.draw(r8)
        L2d:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r2 = this;
            androidx.compose.material.ripple.RippleContainer r0 = r2.rippleContainer
            if (r0 == 0) goto La
            r1 = r2
            androidx.compose.material.ripple.RippleHostKey r1 = (androidx.compose.material.ripple.RippleHostKey) r1
            r0.disposeRippleIfNeeded(r1)
        La:
            return
    }

    @Override // androidx.compose.material.ripple.RippleHostKey
    public void onResetRippleHostView() {
            r1 = this;
            r0 = 0
            r1.setRippleHostView(r0)
            return
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r1) {
            r0 = this;
            androidx.compose.material.ripple.RippleHostView r1 = r0.rippleHostView
            if (r1 == 0) goto L7
            r1.removeRipple()
        L7:
            return
    }
}
