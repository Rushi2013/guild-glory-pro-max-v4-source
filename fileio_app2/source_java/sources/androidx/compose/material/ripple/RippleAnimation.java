package androidx.compose.material.ripple;
/* compiled from: RippleAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010 \u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010!J\u000e\u0010#\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010!J\u0006\u0010$\u001a\u00020\u0018J\u001c\u0010%\u001a\u00020\u0018*\u00020&2\u0006\u0010'\u001a\u00020(ø\u0001\u0000¢\u0006\u0004\b)\u0010*R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/material/ripple/RippleAnimation;", "", "origin", "Landroidx/compose/ui/geometry/Offset;", "radius", "", "bounded", "", "(Landroidx/compose/ui/geometry/Offset;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "animatedAlpha", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "animatedCenterPercent", "animatedRadiusPercent", "<set-?>", "finishRequested", "getFinishRequested", "()Z", "setFinishRequested", "(Z)V", "finishRequested$delegate", "Landroidx/compose/runtime/MutableState;", "finishSignalDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "", "finishedFadingIn", "getFinishedFadingIn", "setFinishedFadingIn", "finishedFadingIn$delegate", "startRadius", "Ljava/lang/Float;", "targetCenter", "animate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fadeIn", "fadeOut", "finish", "draw", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "color", "Landroidx/compose/ui/graphics/Color;", "draw-4WTKRHQ", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;J)V", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleAnimation {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatedAlpha;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatedCenterPercent;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatedRadiusPercent;
    private final boolean bounded;
    private final androidx.compose.runtime.MutableState finishRequested$delegate;
    private final kotlinx.coroutines.CompletableDeferred<kotlin.Unit> finishSignalDeferred;
    private final androidx.compose.runtime.MutableState finishedFadingIn$delegate;
    private androidx.compose.ui.geometry.Offset origin;
    private final float radius;
    private java.lang.Float startRadius;
    private androidx.compose.ui.geometry.Offset targetCenter;

    static {
            return
    }

    private RippleAnimation(androidx.compose.ui.geometry.Offset r2, float r3, boolean r4) {
            r1 = this;
            r1.<init>()
            r1.origin = r2
            r1.radius = r3
            r1.bounded = r4
            r2 = 0
            r3 = 2
            r4 = 0
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r2, r2, r3, r4)
            r1.animatedAlpha = r0
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r2, r2, r3, r4)
            r1.animatedRadiusPercent = r0
            androidx.compose.animation.core.Animatable r2 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r2, r2, r3, r4)
            r1.animatedCenterPercent = r2
            kotlinx.coroutines.CompletableDeferred r2 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r4)
            r1.finishSignalDeferred = r2
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r4, r3, r4)
            r1.finishedFadingIn$delegate = r0
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r4, r3, r4)
            r1.finishRequested$delegate = r2
            return
    }

    public /* synthetic */ RippleAnimation(androidx.compose.ui.geometry.Offset r1, float r2, boolean r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.Object access$fadeIn(androidx.compose.material.ripple.RippleAnimation r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.fadeIn(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$fadeOut(androidx.compose.material.ripple.RippleAnimation r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.fadeOut(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnimatedAlpha$p(androidx.compose.material.ripple.RippleAnimation r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.animatedAlpha
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnimatedCenterPercent$p(androidx.compose.material.ripple.RippleAnimation r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.animatedCenterPercent
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnimatedRadiusPercent$p(androidx.compose.material.ripple.RippleAnimation r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.animatedRadiusPercent
            return r0
    }

    private final java.lang.Object fadeIn(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r0 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private final java.lang.Object fadeOut(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r0 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private final boolean getFinishRequested() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.finishRequested$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final boolean getFinishedFadingIn() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.finishedFadingIn$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final void setFinishRequested(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.finishRequested$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setFinishedFadingIn(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.finishedFadingIn$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final java.lang.Object animate(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.material.ripple.RippleAnimation$animate$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = (androidx.compose.material.ripple.RippleAnimation$animate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L48
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L67
        L40:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L48:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r6.fadeIn(r0)
            if (r7 != r1) goto L56
            return r1
        L56:
            r2 = r6
        L57:
            r2.setFinishedFadingIn(r5)
            kotlinx.coroutines.CompletableDeferred<kotlin.Unit> r7 = r2.finishSignalDeferred
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.await(r0)
            if (r7 != r1) goto L67
            return r1
        L67:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = r2.fadeOut(r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    /* renamed from: draw-4WTKRHQ  reason: not valid java name */
    public final void m1417draw4WTKRHQ(androidx.compose.ui.graphics.drawscope.DrawScope r20, long r21) {
            r19 = this;
            r1 = r19
            java.lang.Float r0 = r1.startRadius
            if (r0 != 0) goto L14
            long r2 = r20.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.material.ripple.RippleAnimationKt.m1419getRippleStartRadiusuvyYCjk(r2)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.startRadius = r0
        L14:
            androidx.compose.ui.geometry.Offset r0 = r1.origin
            if (r0 != 0) goto L22
            long r2 = r20.mo4395getCenterF1C5BW0()
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r1.origin = r0
        L22:
            androidx.compose.ui.geometry.Offset r0 = r1.targetCenter
            if (r0 != 0) goto L44
            long r2 = r20.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            long r3 = r20.mo4396getSizeNHjbRc()
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r3 = r3 / r2
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r1.targetCenter = r0
        L44:
            boolean r0 = r19.getFinishRequested()
            if (r0 == 0) goto L53
            boolean r0 = r19.getFinishedFadingIn()
            if (r0 != 0) goto L53
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L5f
        L53:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.animatedAlpha
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L5f:
            java.lang.Float r2 = r1.startRadius
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r2 = r2.floatValue()
            float r3 = r1.radius
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r4 = r1.animatedRadiusPercent
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r8 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r4)
            androidx.compose.ui.geometry.Offset r2 = r1.origin
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r2 = r2.m3609unboximpl()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            androidx.compose.ui.geometry.Offset r3 = r1.targetCenter
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r3 = r3.m3609unboximpl()
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r4 = r1.animatedCenterPercent
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r4)
            androidx.compose.ui.geometry.Offset r3 = r1.origin
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r3 = r3.m3609unboximpl()
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            androidx.compose.ui.geometry.Offset r4 = r1.targetCenter
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            long r4 = r4.m3609unboximpl()
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r1.animatedCenterPercent
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r5)
            long r9 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            float r2 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r21)
            float r13 = r2 * r0
            r17 = 14
            r18 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r11 = r21
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r11, r13, r14, r15, r16, r17, r18)
            boolean r0 = r1.bounded
            if (r0 == 0) goto L13c
            long r2 = r20.mo4396getSizeNHjbRc()
            float r14 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            long r2 = r20.mo4396getSizeNHjbRc()
            float r15 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            androidx.compose.ui.graphics.ClipOp$Companion r0 = androidx.compose.ui.graphics.ClipOp.Companion
            int r16 = r0.m3829getIntersectrtfAjoo()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r20.getDrawContext()
            long r3 = r2.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r0 = r2.getCanvas()
            r0.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r11 = r2.getTransform()     // Catch: java.lang.Throwable -> L130
            r12 = 0
            r13 = 0
            r11.mo4320clipRectN_I0leg(r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L130
            r15 = 120(0x78, float:1.68E-43)
            r16 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r5 = r20
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r5, r6, r8, r9, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L130
            androidx.compose.ui.graphics.Canvas r0 = r2.getCanvas()
            r0.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            goto L149
        L130:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r5 = r2.getCanvas()
            r5.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            throw r0
        L13c:
            r15 = 120(0x78, float:1.68E-43)
            r16 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r5 = r20
            androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r5, r6, r8, r9, r11, r12, r13, r14, r15, r16)
        L149:
            return
    }

    public final void finish() {
            r2 = this;
            r0 = 1
            r2.setFinishRequested(r0)
            kotlinx.coroutines.CompletableDeferred<kotlin.Unit> r0 = r2.finishSignalDeferred
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.complete(r1)
            return
    }
}
