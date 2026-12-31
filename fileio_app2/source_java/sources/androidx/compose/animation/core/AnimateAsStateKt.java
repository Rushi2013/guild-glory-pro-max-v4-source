package androidx.compose.animation.core;
/* compiled from: AnimateAsState.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aM\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\u00022\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010!\u001aW\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010\"\u001aC\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010$\u001aM\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010%\u001aH\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u0013\u001a\u00020\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aR\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u0013\u001a\u00020\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001aH\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0013\u001a\u00020\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010(\u001aR\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0013\u001a\u00020\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010*\u001aH\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u0013\u001a\u00020\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u0010(\u001aR\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u0013\u001a\u00020\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010*\u001aC\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u00102\u001aM\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u00103\u001aH\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010(\u001aR\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0006\u0010\u0013\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u0010*\u001as\u00107\u001a\b\u0012\u0004\u0012\u0002H80\u0012\"\u0004\b\u0000\u00108\"\b\b\u0001\u00109*\u00020:2\u0006\u0010\u0013\u001a\u0002H82\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H90<2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H80\u00152\n\b\u0002\u0010 \u001a\u0004\u0018\u0001H82\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010=\u001a}\u00107\u001a\b\u0012\u0004\u0012\u0002H80\u0012\"\u0004\b\u0000\u00108\"\b\b\u0001\u00109*\u00020:2\u0006\u0010\u0013\u001a\u0002H82\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H90<2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H80\u00152\n\b\u0002\u0010 \u001a\u0004\u0018\u0001H82\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0007¢\u0006\u0002\u0010>\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?²\u0006(\u0010@\u001a\u0010\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\"\u0004\b\u0000\u00108\"\b\b\u0001\u00109*\u00020:X\u008a\u0084\u0002²\u0006 \u0010A\u001a\b\u0012\u0004\u0012\u0002H80\u0015\"\u0004\b\u0000\u00108\"\b\b\u0001\u00109*\u00020:X\u008a\u0084\u0002"}, d2 = {"defaultAnimation", "Landroidx/compose/animation/core/SpringSpec;", "", "dpDefaultSpring", "Landroidx/compose/ui/unit/Dp;", "intDefaultSpring", "", "intOffsetDefaultSpring", "Landroidx/compose/ui/unit/IntOffset;", "intSizeDefaultSpring", "Landroidx/compose/ui/unit/IntSize;", "offsetDefaultSpring", "Landroidx/compose/ui/geometry/Offset;", "rectDefaultSpring", "Landroidx/compose/ui/geometry/Rect;", "sizeDefaultSpring", "Landroidx/compose/ui/geometry/Size;", "animateDpAsState", "Landroidx/compose/runtime/State;", "targetValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "finishedListener", "Lkotlin/Function1;", "", "animateDpAsState-Kz89ssw", "(FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "label", "", "animateDpAsState-AjpBEmI", "(FLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateFloatAsState", "visibilityThreshold", "(FLandroidx/compose/animation/core/AnimationSpec;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(FLandroidx/compose/animation/core/AnimationSpec;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateIntAsState", "(ILandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(ILandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateIntOffsetAsState", "animateIntOffsetAsState-8f6pmRE", "(JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateIntOffsetAsState-HyPO7BM", "(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateIntSizeAsState", "animateIntSizeAsState-zTRF_AQ", "animateIntSizeAsState-4goxYXU", "animateOffsetAsState", "animateOffsetAsState-N6fFfp4", "animateOffsetAsState-7362WCg", "animateRectAsState", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateSizeAsState", "animateSizeAsState-LjSzlW0", "animateSizeAsState-YLp_XPw", "animateValueAsState", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation-core_release", "listener", "animSpec"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimateAsStateKt {
    private static final androidx.compose.animation.core.SpringSpec<java.lang.Float> defaultAnimation = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.Dp> dpDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<java.lang.Integer> intDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> intOffsetDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntSize> intSizeDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> offsetDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Rect> rectDefaultSpring = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Size> sizeDefaultSpring = null;

    static {
            r0 = 7
            r1 = 0
            r2 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r2, r0, r2)
            androidx.compose.animation.core.AnimateAsStateKt.defaultAnimation = r0
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            r3 = 3
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.dpDefaultSpring = r0
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.geometry.Size r0 = androidx.compose.ui.geometry.Size.m3656boximpl(r4)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.sizeDefaultSpring = r0
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.offsetDefaultSpring = r0
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.rectDefaultSpring = r0
            kotlin.jvm.internal.IntCompanionObject r0 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            int r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.intDefaultSpring = r0
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.IntOffset r0 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r4)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.intOffsetDefaultSpring = r0
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r4 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m6461boximpl(r4)
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r0, r3, r2)
            androidx.compose.animation.core.AnimateAsStateKt.intSizeDefaultSpring = r0
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$animateValueAsState$lambda$4(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function1 r0 = animateValueAsState$lambda$4(r0)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$animateValueAsState$lambda$6(androidx.compose.runtime.State r0) {
            androidx.compose.animation.core.AnimationSpec r0 = animateValueAsState$lambda$6(r0)
            return r0
    }

    /* renamed from: animateDpAsState-AjpBEmI  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> m128animateDpAsStateAjpBEmI(float r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> r14, java.lang.String r15, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Dp, kotlin.Unit> r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateDpAsState)P(3:c#ui.unit.Dp!1,2)114@5081L165:AnimateAsState.kt#pdpnli"
            r2 = -1407150062(0xffffffffac209812, float:-2.2821784E-12)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.Dp> r1 = androidx.compose.animation.core.AnimateAsStateKt.dpDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "DpAnimation"
            r7 = r1
            goto L20
        L1f:
            r7 = r15
        L20:
            r1 = r19 & 8
            if (r1 == 0) goto L27
            r1 = 0
            r8 = r1
            goto L29
        L27:
            r8 = r16
        L29:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:113)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L35:
            androidx.compose.ui.unit.Dp r3 = androidx.compose.ui.unit.Dp.m6297boximpl(r13)
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L64:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateDpAsState-Kz89ssw  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m129animateDpAsStateKz89ssw(float r13, androidx.compose.animation.core.AnimationSpec r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r0 = r17
            java.lang.String r1 = "C(animateDpAsState)P(2:c#ui.unit.Dp)463@20491L142:AnimateAsState.kt#pdpnli"
            r2 = 704104481(0x29f7c821, float:1.100372E-13)
            r12 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.Dp> r1 = androidx.compose.animation.core.AnimateAsStateKt.dpDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r18 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L1f
        L1e:
            r8 = r15
        L1f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2b
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:462)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2b:
            androidx.compose.ui.unit.Dp r3 = androidx.compose.ui.unit.Dp.m6297boximpl(r13)
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r16
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    public static final androidx.compose.runtime.State<java.lang.Float> animateFloatAsState(float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, float r12, java.lang.String r13, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r9 = r15
            r0 = r16
            java.lang.String r1 = "C(animateFloatAsState)P(3!1,4,2)75@3368L173:AnimateAsState.kt#pdpnli"
            r2 = 668842840(0x27ddbb58, float:6.154294E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r17 & 2
            if (r1 == 0) goto L14
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r1 = androidx.compose.animation.core.AnimateAsStateKt.defaultAnimation
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            goto L15
        L14:
            r1 = r11
        L15:
            r3 = r17 & 4
            if (r3 == 0) goto L1d
            r3 = 1008981770(0x3c23d70a, float:0.01)
            goto L1e
        L1d:
            r3 = r12
        L1e:
            r4 = r17 & 8
            if (r4 == 0) goto L25
            java.lang.String r4 = "FloatAnimation"
            goto L26
        L25:
            r4 = r13
        L26:
            r5 = r17 & 16
            r6 = 0
            if (r5 == 0) goto L2d
            r5 = r6
            goto L2e
        L2d:
            r5 = r14
        L2e:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L3a
            r7 = -1
            java.lang.String r8 = "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:68)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r7, r8)
        L3a:
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r2 = androidx.compose.animation.core.AnimateAsStateKt.defaultAnimation
            r7 = 3
            if (r1 != r2) goto L8c
            r1 = 1125598679(0x431745d7, float:151.27281)
            r15.startReplaceGroup(r1)
            java.lang.String r1 = "71@3220L83"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = 313404723(0x12ae2d33, float:1.0992086E-27)
            java.lang.String r2 = "CC(remember):AnimateAsState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            r1 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 <= r2) goto L60
            boolean r1 = r15.changed(r3)
            if (r1 != 0) goto L64
        L60:
            r1 = r0 & 384(0x180, float:5.38E-43)
            if (r1 != r2) goto L66
        L64:
            r1 = 1
            goto L67
        L66:
            r1 = 0
        L67:
            java.lang.Object r2 = r15.rememberedValue()
            if (r1 != 0) goto L75
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L81
        L75:
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            r2 = 0
            androidx.compose.animation.core.SpringSpec r2 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r2, r1, r7, r6)
            r15.updateRememberedValue(r2)
        L81:
            androidx.compose.animation.core.SpringSpec r2 = (androidx.compose.animation.core.SpringSpec) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endReplaceGroup()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            goto L96
        L8c:
            r2 = 1125708605(0x4318f33d, float:152.95015)
            r15.startReplaceGroup(r2)
            r15.endReplaceGroup()
            r2 = r1
        L96:
            java.lang.Float r1 = java.lang.Float.valueOf(r10)
            kotlin.jvm.internal.FloatCompanionObject r6 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r6 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r6)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r8 = r0 & 14
            int r0 = r0 << r7
            r7 = r0 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r8
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r0
            r7 = r7 | r8
            r8 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r8
            r7 = r7 | r0
            r8 = 0
            r0 = r1
            r1 = r6
            r6 = r15
            androidx.compose.runtime.State r0 = animateValueAsState(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lc4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateFloatAsState(float r12, androidx.compose.animation.core.AnimationSpec r13, float r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r0 = r17
            java.lang.String r1 = "C(animateFloatAsState)P(2!1,3)446@20047L143:AnimateAsState.kt#pdpnli"
            r2 = 1091643291(0x4111279b, float:9.072169)
            r11 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<java.lang.Float> r1 = androidx.compose.animation.core.AnimateAsStateKt.defaultAnimation
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r4 = r1
            goto L17
        L16:
            r4 = r13
        L17:
            r1 = r18 & 4
            if (r1 == 0) goto L20
            r1 = 1008981770(0x3c23d70a, float:0.01)
            r5 = r1
            goto L21
        L20:
            r5 = r14
        L21:
            r1 = r18 & 8
            if (r1 == 0) goto L28
            r1 = 0
            r7 = r1
            goto L29
        L28:
            r7 = r15
        L29:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:446)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L35:
            r1 = r0 & 1022(0x3fe, float:1.432E-42)
            int r0 = r0 << 3
            r2 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r2
            r9 = r1 | r0
            r10 = 8
            r6 = 0
            r3 = r12
            r8 = r16
            androidx.compose.runtime.State r0 = animateFloatAsState(r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    public static final androidx.compose.runtime.State<java.lang.Integer> animateIntAsState(int r13, androidx.compose.animation.core.AnimationSpec<java.lang.Integer> r14, java.lang.String r15, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateIntAsState)P(3!1,2)274@12363L166:AnimateAsState.kt#pdpnli"
            r2 = 428074472(0x1983e5e8, float:1.3637941E-23)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<java.lang.Integer> r1 = androidx.compose.animation.core.AnimateAsStateKt.intDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "IntAnimation"
            r7 = r1
            goto L20
        L1f:
            r7 = r15
        L20:
            r1 = r19 & 8
            if (r1 == 0) goto L27
            r1 = 0
            r8 = r1
            goto L29
        L27:
            r8 = r16
        L29:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:273)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L35:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            kotlin.jvm.internal.IntCompanionObject r1 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L64:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateIntAsState(int r13, androidx.compose.animation.core.AnimationSpec r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r0 = r17
            java.lang.String r1 = "C(animateIntAsState)P(2)529@22285L119:AnimateAsState.kt#pdpnli"
            r2 = -842612981(0xffffffffcdc6bf0b, float:-4.1680112E8)
            r12 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<java.lang.Integer> r1 = androidx.compose.animation.core.AnimateAsStateKt.intDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r18 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L1f
        L1e:
            r8 = r15
        L1f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2b
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:528)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2b:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            kotlin.jvm.internal.IntCompanionObject r1 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r16
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateIntOffsetAsState-8f6pmRE  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m130animateIntOffsetAsState8f6pmRE(long r13, androidx.compose.animation.core.AnimationSpec r15, kotlin.jvm.functions.Function1 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateIntOffsetAsState)P(2:c#ui.unit.IntOffset)544@22749L125:AnimateAsState.kt#pdpnli"
            r2 = 1010307371(0x3c38112b, float:0.011234562)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> r1 = androidx.compose.animation.core.AnimateAsStateKt.intOffsetDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L20
        L1e:
            r8 = r16
        L20:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:543)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2c:
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r13)
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L57
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L57:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    /* renamed from: animateIntOffsetAsState-HyPO7BM  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.unit.IntOffset> m131animateIntOffsetAsStateHyPO7BM(long r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntOffset> r15, java.lang.String r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntOffset, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r0 = r19
            java.lang.String r1 = "C(animateIntOffsetAsState)P(3:c#ui.unit.IntOffset!1,2)314@14224L172:AnimateAsState.kt#pdpnli"
            r2 = -696782904(0xffffffffd677efc8, float:-6.8152306E13)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r20 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntOffset> r1 = androidx.compose.animation.core.AnimateAsStateKt.intOffsetDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r20 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "IntOffsetAnimation"
            r7 = r1
            goto L21
        L1f:
            r7 = r16
        L21:
            r1 = r20 & 8
            if (r1 == 0) goto L28
            r1 = 0
            r8 = r1
            goto L2a
        L28:
            r8 = r17
        L2a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L36
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:313)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L36:
            androidx.compose.ui.unit.IntOffset r3 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r13)
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r18
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    /* renamed from: animateIntSizeAsState-4goxYXU  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> m132animateIntSizeAsState4goxYXU(long r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.IntSize> r15, java.lang.String r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r0 = r19
            java.lang.String r1 = "C(animateIntSizeAsState)P(3:c#ui.unit.IntSize!1,2)352@16009L170:AnimateAsState.kt#pdpnli"
            r2 = 582576328(0x22b968c8, float:5.025529E-18)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r20 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntSize> r1 = androidx.compose.animation.core.AnimateAsStateKt.intSizeDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r20 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "IntSizeAnimation"
            r7 = r1
            goto L21
        L1f:
            r7 = r16
        L21:
            r1 = r20 & 8
            if (r1 == 0) goto L28
            r1 = 0
            r8 = r1
            goto L2a
        L28:
            r8 = r17
        L2a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L36
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:351)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L36:
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r13)
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r18
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateIntSizeAsState-zTRF_AQ  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m133animateIntSizeAsStatezTRF_AQ(long r13, androidx.compose.animation.core.AnimationSpec r15, kotlin.jvm.functions.Function1 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateIntSizeAsState)P(2:c#ui.unit.IntSize)559@23207L123:AnimateAsState.kt#pdpnli"
            r2 = -1749239765(0xffffffff97bcb82b, float:-1.2195706E-24)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.unit.IntSize> r1 = androidx.compose.animation.core.AnimateAsStateKt.intSizeDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L20
        L1e:
            r8 = r16
        L20:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:558)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2c:
            androidx.compose.ui.unit.IntSize r3 = androidx.compose.ui.unit.IntSize.m6461boximpl(r13)
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L57
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L57:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    /* renamed from: animateOffsetAsState-7362WCg  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> m134animateOffsetAsState7362WCg(long r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> r15, java.lang.String r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r0 = r19
            java.lang.String r1 = "C(animateOffsetAsState)P(3:c#ui.geometry.Offset!1,2)195@8761L169:AnimateAsState.kt#pdpnli"
            r2 = 357896800(0x15551260, float:4.3029503E-26)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r20 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> r1 = androidx.compose.animation.core.AnimateAsStateKt.offsetDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r20 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "OffsetAnimation"
            r7 = r1
            goto L21
        L1f:
            r7 = r16
        L21:
            r1 = r20 & 8
            if (r1 == 0) goto L28
            r1 = 0
            r8 = r1
            goto L2a
        L28:
            r8 = r17
        L2a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L36
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:194)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L36:
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r13)
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r18
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateOffsetAsState-N6fFfp4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m135animateOffsetAsStateN6fFfp4(long r13, androidx.compose.animation.core.AnimationSpec r15, kotlin.jvm.functions.Function1 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateOffsetAsState)P(2:c#ui.geometry.Offset)499@21419L122:AnimateAsState.kt#pdpnli"
            r2 = -456513133(0xffffffffe4ca2993, float:-2.9833904E22)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> r1 = androidx.compose.animation.core.AnimateAsStateKt.offsetDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L20
        L1e:
            r8 = r16
        L20:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:498)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2c:
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r13)
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L57
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L57:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    public static final androidx.compose.runtime.State<androidx.compose.ui.geometry.Rect> animateRectAsState(androidx.compose.ui.geometry.Rect r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Rect> r14, java.lang.String r15, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Rect, kotlin.Unit> r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateRectAsState)P(3!1,2)236@10633L167:AnimateAsState.kt#pdpnli"
            r2 = 536062978(0x1ff3ac02, float:1.03199066E-19)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Rect> r1 = androidx.compose.animation.core.AnimateAsStateKt.rectDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "RectAnimation"
            r7 = r1
            goto L20
        L1f:
            r7 = r15
        L20:
            r1 = r19 & 8
            if (r1 == 0) goto L27
            r1 = 0
            r8 = r1
            goto L29
        L27:
            r8 = r16
        L29:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:235)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L35:
            androidx.compose.ui.geometry.Rect$Companion r1 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r3 = r13
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L61:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateRectAsState(androidx.compose.ui.geometry.Rect r13, androidx.compose.animation.core.AnimationSpec r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r0 = r17
            java.lang.String r1 = "C(animateRectAsState)P(2)514@21856L120:AnimateAsState.kt#pdpnli"
            r2 = -782613967(0xffffffffd15a4231, float:-5.8588336E10)
            r12 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Rect> r1 = androidx.compose.animation.core.AnimateAsStateKt.rectDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r18 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L1f
        L1e:
            r8 = r15
        L1f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2b
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:513)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2b:
            androidx.compose.ui.geometry.Rect$Companion r1 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r3 = r13
            r9 = r16
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L53
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L53:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateSizeAsState-LjSzlW0  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m136animateSizeAsStateLjSzlW0(long r13, androidx.compose.animation.core.AnimationSpec r15, kotlin.jvm.functions.Function1 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r0 = r18
            java.lang.String r1 = "C(animateSizeAsState)P(2:c#ui.geometry.Size)481@20948L144:AnimateAsState.kt#pdpnli"
            r2 = 875212471(0x342aaeb7, float:1.5896045E-7)
            r12 = r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r19 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Size> r1 = androidx.compose.animation.core.AnimateAsStateKt.sizeDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r19 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r8 = r1
            goto L20
        L1e:
            r8 = r16
        L20:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:480)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2c:
            androidx.compose.ui.geometry.Size r3 = androidx.compose.ui.geometry.Size.m3656boximpl(r13)
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 24
            r6 = 0
            r7 = 0
            r9 = r17
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L57
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L57:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    /* renamed from: animateSizeAsState-YLp_XPw  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.geometry.Size> m137animateSizeAsStateYLp_XPw(long r13, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Size> r15, java.lang.String r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Size, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r0 = r19
            java.lang.String r1 = "C(animateSizeAsState)P(3:c#ui.geometry.Size!1,2)155@6928L167:AnimateAsState.kt#pdpnli"
            r2 = 1374633148(0x51ef3cbc, float:1.2843952E11)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r20 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Size> r1 = androidx.compose.animation.core.AnimateAsStateKt.sizeDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r15
        L17:
            r1 = r20 & 4
            if (r1 == 0) goto L1f
            java.lang.String r1 = "SizeAnimation"
            r7 = r1
            goto L21
        L1f:
            r7 = r16
        L21:
            r1 = r20 & 8
            if (r1 == 0) goto L28
            r1 = 0
            r8 = r1
            goto L2a
        L28:
            r8 = r17
        L2a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L36
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:154)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L36:
            androidx.compose.ui.geometry.Size r3 = androidx.compose.ui.geometry.Size.m3656boximpl(r13)
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 14
            int r2 = r0 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 8
            r6 = 0
            r9 = r18
            androidx.compose.runtime.State r0 = animateValueAsState(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L65
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L65:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State<T> animateValueAsState(T r14, androidx.compose.animation.core.TwoWayConverter<T, V> r15, androidx.compose.animation.core.AnimationSpec<T> r16, T r17, java.lang.String r18, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r0 = r14
            r1 = r20
            r2 = r21
            java.lang.String r3 = "C(animateValueAsState)P(3,4!1,5,2)393@18031L21,399@18213L44,400@18279L79,401@18379L38,402@18456L339,413@18814L42,414@18872L44,414@18861L55,417@18945L697,417@18921L721:AnimateAsState.kt#pdpnli"
            r4 = -1994373980(0xffffffff892044a4, float:-1.9291574E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r3)
            r3 = r22 & 4
            java.lang.String r5 = "CC(remember):AnimateAsState.kt#9igjgp"
            r6 = 0
            if (r3 == 0) goto L37
            r3 = 728506592(0x2b6c20e0, float:8.3889666E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r5)
            java.lang.Object r3 = r20.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r3 != r7) goto L2f
            r3 = 7
            r7 = 0
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r7, r7, r6, r3, r6)
            r1.updateRememberedValue(r3)
        L2f:
            androidx.compose.animation.core.SpringSpec r3 = (androidx.compose.animation.core.SpringSpec) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
            goto L39
        L37:
            r3 = r16
        L39:
            r7 = r22 & 8
            if (r7 == 0) goto L3f
            r7 = r6
            goto L41
        L3f:
            r7 = r17
        L41:
            r8 = r22 & 16
            if (r8 == 0) goto L48
            java.lang.String r8 = "ValueAnimation"
            goto L4a
        L48:
            r8 = r18
        L4a:
            r9 = r22 & 32
            if (r9 == 0) goto L50
            r9 = r6
            goto L52
        L50:
            r9 = r19
        L52:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r11 = -1
            if (r10 == 0) goto L5e
            java.lang.String r10 = "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:397)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r2, r11, r10)
        L5e:
            r4 = 728512439(0x2b6c37b7, float:8.392136E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r5)
            java.lang.Object r4 = r20.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r4 != r10) goto L78
            r4 = 2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r6, r6, r4, r6)
            r1.updateRememberedValue(r4)
        L78:
            androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            r10 = 728514586(0x2b6c401a, float:8.3933E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r5)
            java.lang.Object r10 = r20.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r10 != r12) goto L98
            androidx.compose.animation.core.Animatable r10 = new androidx.compose.animation.core.Animatable
            r12 = r15
            r10.<init>(r14, r15, r7, r8)
            r1.updateRememberedValue(r10)
        L98:
            androidx.compose.animation.core.Animatable r10 = (androidx.compose.animation.core.Animatable) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            int r8 = r2 >> 15
            r8 = r8 & 14
            androidx.compose.runtime.State r8 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r9, r1, r8)
            if (r7 == 0) goto Lc6
            boolean r9 = r3 instanceof androidx.compose.animation.core.SpringSpec
            if (r9 == 0) goto Lc6
            r9 = r3
            androidx.compose.animation.core.SpringSpec r9 = (androidx.compose.animation.core.SpringSpec) r9
            java.lang.Object r12 = r9.getVisibilityThreshold()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r7)
            if (r12 != 0) goto Lc6
            float r3 = r9.getDampingRatio()
            float r9 = r9.getStiffness()
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring(r3, r9, r7)
            androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
        Lc6:
            r7 = 0
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r3, r1, r7)
            r9 = 728531669(0x2b6c82d5, float:8.402561E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r5)
            java.lang.Object r9 = r20.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            r13 = 6
            if (r9 != r12) goto Le5
            kotlinx.coroutines.channels.Channel r9 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r11, r6, r6, r13, r6)
            r1.updateRememberedValue(r9)
        Le5:
            kotlinx.coroutines.channels.Channel r9 = (kotlinx.coroutines.channels.Channel) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            r6 = 728533527(0x2b6c8a17, float:8.403568E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r5)
            boolean r6 = r1.changedInstance(r9)
            r11 = r2 & 14
            r11 = r11 ^ r13
            r12 = 4
            if (r11 <= r12) goto L100
            boolean r11 = r1.changedInstance(r14)
            if (r11 != 0) goto L103
        L100:
            r2 = r2 & r13
            if (r2 != r12) goto L105
        L103:
            r2 = 1
            goto L106
        L105:
            r2 = r7
        L106:
            r2 = r2 | r6
            java.lang.Object r6 = r20.rememberedValue()
            if (r2 != 0) goto L115
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L120
        L115:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$2$1 r2 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$2$1
            r2.<init>(r9, r14)
            r6 = r2
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r1.updateRememberedValue(r6)
        L120:
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            androidx.compose.runtime.EffectsKt.SideEffect(r6, r1, r7)
            r0 = 728536516(0x2b6c95c4, float:8.4051884E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r5)
            boolean r0 = r1.changedInstance(r9)
            boolean r2 = r1.changedInstance(r10)
            r0 = r0 | r2
            boolean r2 = r1.changed(r3)
            r0 = r0 | r2
            boolean r2 = r1.changed(r8)
            r0 = r0 | r2
            java.lang.Object r2 = r20.rememberedValue()
            if (r0 != 0) goto L14f
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L165
        L14f:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r0 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
            r2 = 0
            r14 = r0
            r15 = r9
            r16 = r10
            r17 = r3
            r18 = r8
            r19 = r2
            r14.<init>(r15, r16, r17, r18, r19)
            r2 = r0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r1.updateRememberedValue(r2)
        L165:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r9, r2, r1, r7)
            java.lang.Object r0 = r4.getValue()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            if (r0 != 0) goto L179
            androidx.compose.runtime.State r0 = r10.asState()
        L179:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L182
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L182:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateValueAsState(java.lang.Object r11, androidx.compose.animation.core.TwoWayConverter r12, androidx.compose.animation.core.AnimationSpec r13, java.lang.Object r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r9 = r16
            r0 = r17
            java.lang.String r1 = "C(animateValueAsState)P(2,3!1,4)572@23613L21,575@23730L240:AnimateAsState.kt#pdpnli"
            r2 = -846382129(0xffffffffcd8d3bcf, float:-2.9618838E8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r1)
            r1 = r18 & 4
            r3 = 0
            if (r1 == 0) goto L37
            r1 = 728685216(0x2b6edaa0, float:8.485799E-13)
            java.lang.String r4 = "CC(remember):AnimateAsState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r4)
            java.lang.Object r1 = r16.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r1 != r4) goto L2e
            r1 = 7
            r4 = 0
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r4, r4, r3, r1, r3)
            r9.updateRememberedValue(r1)
        L2e:
            androidx.compose.animation.core.SpringSpec r1 = (androidx.compose.animation.core.SpringSpec) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r4 = r1
            goto L38
        L37:
            r4 = r13
        L38:
            r1 = r18 & 8
            if (r1 == 0) goto L3e
            r5 = r3
            goto L3f
        L3e:
            r5 = r14
        L3f:
            r1 = r18 & 16
            if (r1 == 0) goto L45
            r6 = r3
            goto L46
        L45:
            r6 = r15
        L46:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L52
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:575)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L52:
            r1 = r0 & 8
            r2 = r1 | 24576(0x6000, float:3.4438E-41)
            r3 = r0 & 14
            r2 = r2 | r3
            r3 = r0 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            r3 = r0 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            int r1 = r1 << 9
            r1 = r1 | r2
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r0 = r0 << 3
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r7 = r1 | r0
            r8 = 0
            java.lang.String r10 = "ValueAnimation"
            r0 = r11
            r1 = r12
            r2 = r4
            r3 = r5
            r4 = r10
            r5 = r6
            r6 = r16
            androidx.compose.runtime.State r0 = animateValueAsState(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L84:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    private static final <T> kotlin.jvm.functions.Function1<T, kotlin.Unit> animateValueAsState$lambda$4(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super T, kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    private static final <T> androidx.compose.animation.core.AnimationSpec<T> animateValueAsState$lambda$6(androidx.compose.runtime.State<? extends androidx.compose.animation.core.AnimationSpec<T>> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            return r0
    }
}
