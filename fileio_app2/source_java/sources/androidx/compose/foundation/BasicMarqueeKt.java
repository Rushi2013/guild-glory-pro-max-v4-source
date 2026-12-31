package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aH\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00142\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002\u001aR\u0010\u0015\u001a\u00020\u0016*\u00020\u00162\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"MarqueeSpacing", "Landroidx/compose/foundation/MarqueeSpacing;", "spacing", "Landroidx/compose/ui/unit/Dp;", "MarqueeSpacing-0680j_4", "(F)Landroidx/compose/foundation/MarqueeSpacing;", "createMarqueeAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "iterations", "", "targetValue", "initialDelayMillis", "delayMillis", "velocity", "density", "Landroidx/compose/ui/unit/Density;", "createMarqueeAnimationSpec-Z4HSEVQ", "(IFIIFLandroidx/compose/ui/unit/Density;)Landroidx/compose/animation/core/AnimationSpec;", "velocityBasedTween", "Landroidx/compose/animation/core/TweenSpec;", "basicMarquee", "Landroidx/compose/ui/Modifier;", "animationMode", "Landroidx/compose/foundation/MarqueeAnimationMode;", "repeatDelayMillis", "basicMarquee-1Mj1MLw", "(Landroidx/compose/ui/Modifier;IIIILandroidx/compose/foundation/MarqueeSpacing;F)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicMarqueeKt {
    public static /* synthetic */ int $r8$lambda$KcvXG22a4rRt6CKr32crVmFegXs(float r0, androidx.compose.ui.unit.Density r1, int r2, int r3) {
            int r0 = MarqueeSpacing_0680j_4$lambda$1(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: MarqueeSpacing-0680j_4  reason: not valid java name */
    public static final androidx.compose.foundation.MarqueeSpacing m239MarqueeSpacing0680j_4(float r1) {
            androidx.compose.foundation.BasicMarqueeKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.foundation.BasicMarqueeKt$$ExternalSyntheticLambda0
            r0.<init>(r1)
            return r0
    }

    private static final int MarqueeSpacing_0680j_4$lambda$1(float r0, androidx.compose.ui.unit.Density r1, int r2, int r3) {
            int r0 = r1.mo367roundToPx0680j_4(r0)
            return r0
    }

    /* renamed from: access$createMarqueeAnimationSpec-Z4HSEVQ  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec m240access$createMarqueeAnimationSpecZ4HSEVQ(int r0, float r1, int r2, int r3, float r4, androidx.compose.ui.unit.Density r5) {
            androidx.compose.animation.core.AnimationSpec r0 = m243createMarqueeAnimationSpecZ4HSEVQ(r0, r1, r2, r3, r4, r5)
            return r0
    }

    /* renamed from: basicMarquee-1Mj1MLw  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m241basicMarquee1Mj1MLw(androidx.compose.ui.Modifier r9, int r10, int r11, int r12, int r13, androidx.compose.foundation.MarqueeSpacing r14, float r15) {
            androidx.compose.foundation.MarqueeModifierElement r8 = new androidx.compose.foundation.MarqueeModifierElement
            r7 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: basicMarquee-1Mj1MLw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m242basicMarquee1Mj1MLw$default(androidx.compose.ui.Modifier r4, int r5, int r6, int r7, int r8, androidx.compose.foundation.MarqueeSpacing r9, float r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto La
            androidx.compose.foundation.MarqueeDefaults r5 = androidx.compose.foundation.MarqueeDefaults.INSTANCE
            int r5 = r5.getIterations()
        La:
            r12 = r11 & 2
            if (r12 == 0) goto L14
            androidx.compose.foundation.MarqueeAnimationMode$Companion r6 = androidx.compose.foundation.MarqueeAnimationMode.Companion
            int r6 = r6.m314getImmediatelyZbEOnfQ()
        L14:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L1f
            androidx.compose.foundation.MarqueeDefaults r6 = androidx.compose.foundation.MarqueeDefaults.INSTANCE
            int r7 = r6.getRepeatDelayMillis()
        L1f:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L34
            androidx.compose.foundation.MarqueeAnimationMode$Companion r6 = androidx.compose.foundation.MarqueeAnimationMode.Companion
            int r6 = r6.m314getImmediatelyZbEOnfQ()
            boolean r6 = androidx.compose.foundation.MarqueeAnimationMode.m310equalsimpl0(r12, r6)
            if (r6 == 0) goto L32
            r8 = r0
            goto L34
        L32:
            r6 = 0
            r8 = r6
        L34:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L3f
            androidx.compose.foundation.MarqueeDefaults r6 = androidx.compose.foundation.MarqueeDefaults.INSTANCE
            androidx.compose.foundation.MarqueeSpacing r9 = r6.getSpacing()
        L3f:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L4a
            androidx.compose.foundation.MarqueeDefaults r6 = androidx.compose.foundation.MarqueeDefaults.INSTANCE
            float r10 = r6.m316getVelocityD9Ej5fM()
        L4a:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.ui.Modifier r4 = m241basicMarquee1Mj1MLw(r6, r7, r8, r9, r10, r11, r12)
            return r4
    }

    /* renamed from: createMarqueeAnimationSpec-Z4HSEVQ  reason: not valid java name */
    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> m243createMarqueeAnimationSpecZ4HSEVQ(int r7, float r8, int r9, int r10, float r11, androidx.compose.ui.unit.Density r12) {
            float r11 = r12.mo373toPx0680j_4(r11)
            float r11 = java.lang.Math.abs(r11)
            androidx.compose.animation.core.TweenSpec r8 = velocityBasedTween(r11, r8, r10)
            int r10 = -r10
            int r10 = r10 + r9
            r9 = 2
            r11 = 0
            r12 = 0
            long r3 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r10, r12, r9, r11)
            r9 = 2147483647(0x7fffffff, float:NaN)
            if (r7 != r9) goto L29
            r0 = r8
            androidx.compose.animation.core.DurationBasedAnimationSpec r0 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r0
            r7 = 2
            r5 = 0
            r1 = 0
            r2 = r3
            r4 = r7
            androidx.compose.animation.core.InfiniteRepeatableSpec r7 = androidx.compose.animation.core.AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(r0, r1, r2, r4, r5)
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
            goto L36
        L29:
            r1 = r8
            androidx.compose.animation.core.DurationBasedAnimationSpec r1 = (androidx.compose.animation.core.DurationBasedAnimationSpec) r1
            r5 = 4
            r6 = 0
            r2 = 0
            r0 = r7
            androidx.compose.animation.core.RepeatableSpec r7 = androidx.compose.animation.core.AnimationSpecKt.m141repeatable91I0pcU$default(r0, r1, r2, r3, r5, r6)
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
        L36:
            return r7
    }

    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> velocityBasedTween(float r1, float r2, int r3) {
            r0 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r0
            float r2 = r2 / r1
            double r1 = (double) r2
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween(r1, r3, r2)
            return r1
    }
}
