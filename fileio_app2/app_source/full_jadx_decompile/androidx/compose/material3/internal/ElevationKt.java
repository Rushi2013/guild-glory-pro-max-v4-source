package androidx.compose.material3.internal;
/* compiled from: Elevation.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u0007\u001a\u00020\b*\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, d2 = {"DefaultIncomingSpec", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/ui/unit/Dp;", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "OutgoingSpecEasing", "Landroidx/compose/animation/core/Easing;", "animateElevation", "", "Landroidx/compose/animation/core/Animatable;", "target", "from", "Landroidx/compose/foundation/interaction/Interaction;", "to", "animateElevation-rAjV9yQ", "(Landroidx/compose/animation/core/Animatable;FLandroidx/compose/foundation/interaction/Interaction;Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ElevationKt {
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> DefaultIncomingSpec = null;
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> DefaultOutgoingSpec = null;
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> HoveredOutgoingSpec = null;
    private static final androidx.compose.animation.core.Easing OutgoingSpecEasing = null;

    static {
            androidx.compose.animation.core.CubicBezierEasing r0 = new androidx.compose.animation.core.CubicBezierEasing
            r1 = 1058642330(0x3f19999a, float:0.6)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1053609165(0x3ecccccd, float:0.4)
            r4 = 0
            r0.<init>(r3, r4, r1, r2)
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.material3.internal.ElevationKt.OutgoingSpecEasing = r0
            androidx.compose.animation.core.TweenSpec r7 = new androidx.compose.animation.core.TweenSpec
            androidx.compose.animation.core.Easing r4 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
            r5 = 2
            r6 = 0
            r2 = 120(0x78, float:1.68E-43)
            r3 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.material3.internal.ElevationKt.DefaultIncomingSpec = r7
            androidx.compose.animation.core.TweenSpec r1 = new androidx.compose.animation.core.TweenSpec
            r9 = 2
            r10 = 0
            r6 = 150(0x96, float:2.1E-43)
            r7 = 0
            r5 = r1
            r8 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            androidx.compose.material3.internal.ElevationKt.DefaultOutgoingSpec = r1
            androidx.compose.animation.core.TweenSpec r1 = new androidx.compose.animation.core.TweenSpec
            r6 = 120(0x78, float:1.68E-43)
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            androidx.compose.material3.internal.ElevationKt.HoveredOutgoingSpec = r1
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.TweenSpec access$getDefaultIncomingSpec$p() {
            androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> r0 = androidx.compose.material3.internal.ElevationKt.DefaultIncomingSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.TweenSpec access$getDefaultOutgoingSpec$p() {
            androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> r0 = androidx.compose.material3.internal.ElevationKt.DefaultOutgoingSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.TweenSpec access$getHoveredOutgoingSpec$p() {
            androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> r0 = androidx.compose.material3.internal.ElevationKt.HoveredOutgoingSpec
            return r0
    }

    /* renamed from: animateElevation-rAjV9yQ  reason: not valid java name */
    public static final java.lang.Object m2581animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, ?> r8, float r9, androidx.compose.foundation.interaction.Interaction r10, androidx.compose.foundation.interaction.Interaction r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            if (r11 == 0) goto La
            androidx.compose.material3.internal.ElevationDefaults r10 = androidx.compose.material3.internal.ElevationDefaults.INSTANCE
            androidx.compose.animation.core.AnimationSpec r10 = r10.incomingAnimationSpecForInteraction(r11)
        L8:
            r2 = r10
            goto L15
        La:
            if (r10 == 0) goto L13
            androidx.compose.material3.internal.ElevationDefaults r11 = androidx.compose.material3.internal.ElevationDefaults.INSTANCE
            androidx.compose.animation.core.AnimationSpec r10 = r11.outgoingAnimationSpecForInteraction(r10)
            goto L8
        L13:
            r10 = 0
            goto L8
        L15:
            if (r2 == 0) goto L30
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r9)
            r6 = 12
            r7 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r5 = r12
            java.lang.Object r8 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L2d
            return r8
        L2d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L30:
            androidx.compose.ui.unit.Dp r9 = androidx.compose.ui.unit.Dp.m6297boximpl(r9)
            java.lang.Object r8 = r8.snapTo(r9, r12)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L3f
            return r8
        L3f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    /* renamed from: animateElevation-rAjV9yQ$default  reason: not valid java name */
    public static /* synthetic */ java.lang.Object m2582animateElevationrAjV9yQ$default(androidx.compose.animation.core.Animatable r1, float r2, androidx.compose.foundation.interaction.Interaction r3, androidx.compose.foundation.interaction.Interaction r4, kotlin.coroutines.Continuation r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Lb
            r4 = r0
        Lb:
            java.lang.Object r1 = m2581animateElevationrAjV9yQ(r1, r2, r3, r4, r5)
            return r1
    }
}
