package androidx.compose.material.ripple;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J$\u0010\u0016\u001a\u00020\u0011*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material/ripple/StateLayer;", "", "bounded", "", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "(ZLkotlin/jvm/functions/Function0;)V", "animatedAlpha", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "currentInteraction", "Landroidx/compose/foundation/interaction/Interaction;", "interactions", "", "handleInteraction", "", "interaction", "scope", "Lkotlinx/coroutines/CoroutineScope;", "handleInteraction$material_ripple_release", "drawStateLayer", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "radius", "color", "Landroidx/compose/ui/graphics/Color;", "drawStateLayer-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StateLayer {
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatedAlpha;
    private final boolean bounded;
    private androidx.compose.foundation.interaction.Interaction currentInteraction;
    private final java.util.List<androidx.compose.foundation.interaction.Interaction> interactions;
    private final kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> rippleAlpha;

    public StateLayer(boolean r2, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r3) {
            r1 = this;
            r1.<init>()
            r1.bounded = r2
            r1.rippleAlpha = r3
            r2 = 2
            r3 = 0
            r0 = 0
            androidx.compose.animation.core.Animatable r2 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r0, r0, r2, r3)
            r1.animatedAlpha = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r1.interactions = r2
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnimatedAlpha$p(androidx.compose.material.ripple.StateLayer r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.animatedAlpha
            return r0
    }

    /* renamed from: drawStateLayer-mxwnekA  reason: not valid java name */
    public final void m1431drawStateLayermxwnekA(androidx.compose.ui.graphics.drawscope.DrawScope r23, float r24, long r25) {
            r22 = this;
            r1 = r22
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.animatedAlpha
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r4 = r0.floatValue()
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L97
            r8 = 14
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r25
            long r11 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r2, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.bounded
            if (r0 == 0) goto L82
            long r2 = r23.mo4396getSizeNHjbRc()
            float r7 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            long r2 = r23.mo4396getSizeNHjbRc()
            float r8 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            androidx.compose.ui.graphics.ClipOp$Companion r0 = androidx.compose.ui.graphics.ClipOp.Companion
            int r9 = r0.m3829getIntersectrtfAjoo()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r23.getDrawContext()
            long r14 = r2.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r0 = r2.getCanvas()
            r0.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r2.getTransform()     // Catch: java.lang.Throwable -> L75
            r5 = 0
            r6 = 0
            r4.mo4320clipRectN_I0leg(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L75
            r20 = 124(0x7c, float:1.74E-43)
            r21 = 0
            r3 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r10 = r23
            r13 = r24
            r5 = r14
            r14 = r3
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r10, r11, r13, r14, r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L73
            androidx.compose.ui.graphics.Canvas r0 = r2.getCanvas()
            r0.restore()
            r2.mo4318setSizeuvyYCjk(r5)
            goto L97
        L73:
            r0 = move-exception
            goto L77
        L75:
            r0 = move-exception
            r5 = r14
        L77:
            androidx.compose.ui.graphics.Canvas r3 = r2.getCanvas()
            r3.restore()
            r2.mo4318setSizeuvyYCjk(r5)
            throw r0
        L82:
            r20 = 124(0x7c, float:1.74E-43)
            r21 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r10 = r23
            r13 = r24
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r10, r11, r13, r14, r16, r17, r18, r19, r20, r21)
        L97:
            return
    }

    public final void handleInteraction$material_ripple_release(androidx.compose.foundation.interaction.Interaction r11, kotlinx.coroutines.CoroutineScope r12) {
            r10 = this;
            boolean r0 = r11 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto La
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r1.add(r11)
            goto L61
        La:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.HoverInteraction.Exit
            if (r1 == 0) goto L1b
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r2 = r11
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = (androidx.compose.foundation.interaction.HoverInteraction.Exit) r2
            androidx.compose.foundation.interaction.HoverInteraction$Enter r2 = r2.getEnter()
            r1.remove(r2)
            goto L61
        L1b:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r1 == 0) goto L25
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r1.add(r11)
            goto L61
        L25:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.FocusInteraction.Unfocus
            if (r1 == 0) goto L36
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r2 = r11
            androidx.compose.foundation.interaction.FocusInteraction$Unfocus r2 = (androidx.compose.foundation.interaction.FocusInteraction.Unfocus) r2
            androidx.compose.foundation.interaction.FocusInteraction$Focus r2 = r2.getFocus()
            r1.remove(r2)
            goto L61
        L36:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r1 == 0) goto L40
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r1.add(r11)
            goto L61
        L40:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.DragInteraction.Stop
            if (r1 == 0) goto L51
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r2 = r11
            androidx.compose.foundation.interaction.DragInteraction$Stop r2 = (androidx.compose.foundation.interaction.DragInteraction.Stop) r2
            androidx.compose.foundation.interaction.DragInteraction$Start r2 = r2.getStart()
            r1.remove(r2)
            goto L61
        L51:
            boolean r1 = r11 instanceof androidx.compose.foundation.interaction.DragInteraction.Cancel
            if (r1 == 0) goto Lc3
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            r2 = r11
            androidx.compose.foundation.interaction.DragInteraction$Cancel r2 = (androidx.compose.foundation.interaction.DragInteraction.Cancel) r2
            androidx.compose.foundation.interaction.DragInteraction$Start r2 = r2.getStart()
            r1.remove(r2)
        L61:
            java.util.List<androidx.compose.foundation.interaction.Interaction> r1 = r10.interactions
            java.lang.Object r1 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
            androidx.compose.foundation.interaction.Interaction r2 = r10.currentInteraction
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r2 != 0) goto Lc3
            r2 = 0
            if (r1 == 0) goto Lab
            kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r3 = r10.rippleAlpha
            java.lang.Object r3 = r3.invoke()
            androidx.compose.material.ripple.RippleAlpha r3 = (androidx.compose.material.ripple.RippleAlpha) r3
            if (r0 == 0) goto L83
            float r11 = r3.getHoveredAlpha()
            goto L96
        L83:
            boolean r0 = r11 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r0 == 0) goto L8c
            float r11 = r3.getFocusedAlpha()
            goto L96
        L8c:
            boolean r11 = r11 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r11 == 0) goto L95
            float r11 = r3.getDraggedAlpha()
            goto L96
        L95:
            r11 = 0
        L96:
            androidx.compose.animation.core.AnimationSpec r0 = androidx.compose.material.ripple.RippleKt.access$incomingStateLayerAnimationSpecFor(r1)
            androidx.compose.material.ripple.StateLayer$handleInteraction$1 r3 = new androidx.compose.material.ripple.StateLayer$handleInteraction$1
            r3.<init>(r10, r11, r0, r2)
            r7 = r3
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            goto Lc1
        Lab:
            androidx.compose.foundation.interaction.Interaction r11 = r10.currentInteraction
            androidx.compose.animation.core.AnimationSpec r11 = androidx.compose.material.ripple.RippleKt.access$outgoingStateLayerAnimationSpecFor(r11)
            androidx.compose.material.ripple.StateLayer$handleInteraction$2 r0 = new androidx.compose.material.ripple.StateLayer$handleInteraction$2
            r0.<init>(r10, r11, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            r3 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        Lc1:
            r10.currentInteraction = r1
        Lc3:
            return
    }
}
