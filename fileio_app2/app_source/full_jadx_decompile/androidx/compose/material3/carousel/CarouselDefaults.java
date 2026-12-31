package androidx.compose.material3.carousel;
/* compiled from: Carousel.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0007¢\u0006\u0002\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0018J%\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H\u0007¢\u0006\u0002\u0010\u001aR\u001c\u0010\u0003\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u00020\u0004X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/carousel/CarouselDefaults;", "", "()V", "AnchorSize", "Landroidx/compose/ui/unit/Dp;", "getAnchorSize-D9Ej5fM$material3_release", "()F", "F", "MaxSmallItemSize", "getMaxSmallItemSize-D9Ej5fM$material3_release", "MediumLargeItemDiffThreshold", "", "MinSmallItemSize", "getMinSmallItemSize-D9Ej5fM$material3_release", "multiBrowseFlingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "state", "Landroidx/compose/material3/carousel/CarouselState;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "noSnapFlingBehavior", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "singleAdvanceFlingBehavior", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselDefaults {
    public static final int $stable = 0;
    private static final float AnchorSize = 0.0f;
    public static final androidx.compose.material3.carousel.CarouselDefaults INSTANCE = null;
    private static final float MaxSmallItemSize = 0.0f;
    public static final float MediumLargeItemDiffThreshold = 0.85f;
    private static final float MinSmallItemSize = 0.0f;

    static {
            androidx.compose.material3.carousel.CarouselDefaults r0 = new androidx.compose.material3.carousel.CarouselDefaults
            r0.<init>()
            androidx.compose.material3.carousel.CarouselDefaults.INSTANCE = r0
            r0 = 40
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.carousel.CarouselDefaults.MinSmallItemSize = r0
            r0 = 56
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.carousel.CarouselDefaults.MaxSmallItemSize = r0
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.carousel.CarouselDefaults.AnchorSize = r0
            return
    }

    private CarouselDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getAnchorSize-D9Ej5fM$material3_release  reason: not valid java name */
    public final float m2559getAnchorSizeD9Ej5fM$material3_release() {
            r1 = this;
            float r0 = androidx.compose.material3.carousel.CarouselDefaults.AnchorSize
            return r0
    }

    /* renamed from: getMaxSmallItemSize-D9Ej5fM$material3_release  reason: not valid java name */
    public final float m2560getMaxSmallItemSizeD9Ej5fM$material3_release() {
            r1 = this;
            float r0 = androidx.compose.material3.carousel.CarouselDefaults.MaxSmallItemSize
            return r0
    }

    /* renamed from: getMinSmallItemSize-D9Ej5fM$material3_release  reason: not valid java name */
    public final float m2561getMinSmallItemSizeD9Ej5fM$material3_release() {
            r1 = this;
            float r0 = androidx.compose.material3.carousel.CarouselDefaults.MinSmallItemSize
            return r0
    }

    public final androidx.compose.foundation.gestures.TargetedFlingBehavior multiBrowseFlingBehavior(androidx.compose.material3.carousel.CarouselState r12, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r13, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r11 = this;
            r9 = r15
            r0 = r16
            java.lang.String r1 = "C(multiBrowseFlingBehavior)P(2)642@29119L26,657@29722L217:Carousel.kt#dcf9yb"
            r2 = -1105043293(0xffffffffbe2260a3, float:-0.15857176)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r17 & 2
            if (r1 == 0) goto L16
            r1 = 0
            androidx.compose.animation.core.DecayAnimationSpec r1 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r15, r1)
            r3 = r1
            goto L17
        L16:
            r3 = r13
        L17:
            r1 = r17 & 4
            if (r1 == 0) goto L28
            r1 = 1137180672(0x43c80000, float:400.0)
            r4 = 5
            r5 = 0
            r6 = 0
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r5, r1, r6, r4, r6)
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r4 = r1
            goto L29
        L28:
            r4 = r14
        L29:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.carousel.CarouselDefaults.multiBrowseFlingBehavior (Carousel.kt:644)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r5)
        L35:
            androidx.compose.material3.carousel.CarouselDefaults$multiBrowseFlingBehavior$pagerSnapDistance$1 r1 = new androidx.compose.material3.carousel.CarouselDefaults$multiBrowseFlingBehavior$pagerSnapDistance$1
            r1.<init>()
            androidx.compose.foundation.pager.PagerDefaults r2 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            androidx.compose.foundation.pager.PagerState r5 = r12.getPagerState$material3_release()
            r6 = r1
            androidx.compose.foundation.pager.PagerSnapDistance r6 = (androidx.compose.foundation.pager.PagerSnapDistance) r6
            int r0 = r0 << 3
            r0 = r0 & 8064(0x1f80, float:1.13E-41)
            int r1 = androidx.compose.foundation.pager.PagerDefaults.$stable
            int r1 = r1 << 15
            r7 = r0 | r1
            r8 = 16
            r10 = 0
            r0 = r2
            r1 = r5
            r2 = r6
            r5 = r10
            r6 = r15
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r0.flingBehavior(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L62
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L62:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            return r0
    }

    public final androidx.compose.foundation.gestures.TargetedFlingBehavior noSnapFlingBehavior(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(noSnapFlingBehavior)674@30353L158,680@30528L75:Carousel.kt#dcf9yb"
            r1 = -418415756(0xffffffffe70f7b74, float:-6.775757E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.CarouselDefaults.noSnapFlingBehavior (Carousel.kt:673)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = 1269150096(0x4ba5b190, float:2.1717792E7)
            java.lang.String r0 = "CC(remember):Carousel.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L30
            androidx.compose.material3.carousel.CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1 r5 = new androidx.compose.material3.carousel.CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1
            r5.<init>()
            r4.updateRememberedValue(r5)
        L30:
            androidx.compose.material3.carousel.CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1 r5 = (androidx.compose.material3.carousel.CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r5 = (androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider) r5
            r0 = 6
            androidx.compose.foundation.gestures.TargetedFlingBehavior r5 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.rememberSnapFlingBehavior(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L45
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L45:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.foundation.gestures.TargetedFlingBehavior singleAdvanceFlingBehavior(androidx.compose.material3.carousel.CarouselState r14, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r13 = this;
            r0 = r17
            java.lang.String r1 = "C(singleAdvanceFlingBehavior)P(1)612@27409L174:Carousel.kt#dcf9yb"
            r2 = 1701587199(0x656c28ff, float:6.970217E22)
            r12 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L1d
            r1 = 1137180672(0x43c80000, float:400.0)
            r3 = 5
            r4 = 0
            r5 = 0
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r4, r1, r5, r3, r5)
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r7 = r1
            goto L1e
        L1d:
            r7 = r15
        L1e:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2a
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.carousel.CarouselDefaults.singleAdvanceFlingBehavior (Carousel.kt:611)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2a:
            androidx.compose.foundation.pager.PagerDefaults r3 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            androidx.compose.foundation.pager.PagerState r4 = r14.getPagerState$material3_release()
            androidx.compose.foundation.pager.PagerSnapDistance$Companion r1 = androidx.compose.foundation.pager.PagerSnapDistance.Companion
            r2 = 1
            androidx.compose.foundation.pager.PagerSnapDistance r5 = r1.atMost(r2)
            int r0 = r0 << 6
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            int r1 = androidx.compose.foundation.pager.PagerDefaults.$stable
            int r1 = r1 << 15
            r10 = r0 | r1
            r11 = 20
            r6 = 0
            r8 = 0
            r9 = r16
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r3.flingBehavior(r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L54
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L54:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }
}
