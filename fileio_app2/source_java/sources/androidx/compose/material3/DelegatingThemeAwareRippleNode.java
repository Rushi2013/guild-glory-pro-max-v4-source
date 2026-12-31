package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/DelegatingThemeAwareRippleNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "rippleNode", "Landroidx/compose/ui/node/DelegatableNode;", "attachNewRipple", "", "onAttach", "onObservedReadsChanged", "removeRipple", "updateConfiguration", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DelegatingThemeAwareRippleNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.ObserverModifierNode {
    private final boolean bounded;
    private final androidx.compose.ui.graphics.ColorProducer color;
    private final androidx.compose.foundation.interaction.InteractionSource interactionSource;
    private final float radius;
    private androidx.compose.ui.node.DelegatableNode rippleNode;

    private DelegatingThemeAwareRippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.bounded = r2
            r0.radius = r3
            r0.color = r4
            return
    }

    public /* synthetic */ DelegatingThemeAwareRippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$attachNewRipple(androidx.compose.material3.DelegatingThemeAwareRippleNode r0) {
            r0.attachNewRipple()
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.ColorProducer access$getColor$p(androidx.compose.material3.DelegatingThemeAwareRippleNode r0) {
            androidx.compose.ui.graphics.ColorProducer r0 = r0.color
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.DelegatableNode access$getRippleNode$p(androidx.compose.material3.DelegatingThemeAwareRippleNode r0) {
            androidx.compose.ui.node.DelegatableNode r0 = r0.rippleNode
            return r0
    }

    public static final /* synthetic */ void access$removeRipple(androidx.compose.material3.DelegatingThemeAwareRippleNode r0) {
            r0.removeRipple()
            return
    }

    private final void attachNewRipple() {
            r5 = this;
            androidx.compose.material3.DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 r0 = new androidx.compose.material3.DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1
            r0.<init>(r5)
            androidx.compose.ui.graphics.ColorProducer r0 = (androidx.compose.ui.graphics.ColorProducer) r0
            androidx.compose.material3.DelegatingThemeAwareRippleNode$attachNewRipple$calculateRippleAlpha$1 r1 = new androidx.compose.material3.DelegatingThemeAwareRippleNode$attachNewRipple$calculateRippleAlpha$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.foundation.interaction.InteractionSource r2 = r5.interactionSource
            boolean r3 = r5.bounded
            float r4 = r5.radius
            androidx.compose.ui.node.DelegatableNode r0 = androidx.compose.material.ripple.RippleKt.m1424createRippleModifierNodeTDGSqEk(r2, r3, r4, r0, r1)
            androidx.compose.ui.node.DelegatableNode r0 = r5.delegate(r0)
            r5.rippleNode = r0
            return
    }

    private final void removeRipple() {
            r1 = this;
            androidx.compose.ui.node.DelegatableNode r0 = r1.rippleNode
            if (r0 == 0) goto L7
            r1.undelegate(r0)
        L7:
            return
    }

    private final void updateConfiguration() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            androidx.compose.material3.DelegatingThemeAwareRippleNode$updateConfiguration$1 r1 = new androidx.compose.material3.DelegatingThemeAwareRippleNode$updateConfiguration$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r0, r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r0 = this;
            r0.updateConfiguration()
            return
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r0 = this;
            r0.updateConfiguration()
            return
    }
}
