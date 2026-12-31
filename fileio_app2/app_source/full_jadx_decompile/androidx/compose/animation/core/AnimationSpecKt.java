package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a,\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0004\b\u0000\u0010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007\u001a@\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0007\"\u0004\b\u0000\u0010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0011\"\u0004\b\u0000\u0010\u00022\u001d\u0010\u0012\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007\u001a3\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0018\"\u0004\b\u0000\u0010\u00022\u001d\u0010\u0012\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007\u001a=\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0018\"\u0004\b\u0000\u0010\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u001b2\u001d\u0010\u0012\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\b\u0016H\u0007\u001a4\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001d\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007\u001aH\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u001d\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u00020#\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010$\u001a\u00020\u001fH\u0007\u001a9\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00020&\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u001b2\n\b\u0002\u0010)\u001a\u0004\u0018\u0001H\u0002H\u0007¢\u0006\u0002\u0010*\u001a2\u0010+\u001a\b\u0012\u0004\u0012\u0002H\u00020,\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010-\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020\u001f2\b\b\u0002\u0010.\u001a\u00020/H\u0007\u001a9\u00100\u001a\u0004\u0018\u0001H1\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u00101*\u000202*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H1032\b\u00104\u001a\u0004\u0018\u0001H\u0002H\u0002¢\u0006\u0002\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"delayed", "Landroidx/compose/animation/core/AnimationSpec;", "T", "animationSpec", "startDelayNanos", "", "infiniteRepeatable", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "animation", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "repeatMode", "Landroidx/compose/animation/core/RepeatMode;", "initialStartOffset", "Landroidx/compose/animation/core/StartOffset;", "infiniteRepeatable-9IiC70o", "(Landroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;J)Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "keyframes", "Landroidx/compose/animation/core/KeyframesSpec;", "init", "Lkotlin/Function1;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "", "Lkotlin/ExtensionFunctionType;", "keyframesWithSpline", "Landroidx/compose/animation/core/KeyframesWithSplineSpec;", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "periodicBias", "", "repeatable", "Landroidx/compose/animation/core/RepeatableSpec;", "iterations", "", "repeatable-91I0pcU", "(ILandroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;J)Landroidx/compose/animation/core/RepeatableSpec;", "snap", "Landroidx/compose/animation/core/SnapSpec;", "delayMillis", "spring", "Landroidx/compose/animation/core/SpringSpec;", "dampingRatio", "stiffness", "visibilityThreshold", "(FFLjava/lang/Object;)Landroidx/compose/animation/core/SpringSpec;", "tween", "Landroidx/compose/animation/core/TweenSpec;", "durationMillis", "easing", "Landroidx/compose/animation/core/Easing;", "convert", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/TwoWayConverter;", "data", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)Landroidx/compose/animation/core/AnimationVector;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationSpecKt {
    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector access$convert(androidx.compose.animation.core.TwoWayConverter r0, java.lang.Object r1) {
            androidx.compose.animation.core.AnimationVector r0 = convert(r0, r1)
            return r0
    }

    private static final <T, V extends androidx.compose.animation.core.AnimationVector> V convert(androidx.compose.animation.core.TwoWayConverter<T, V> r0, T r1) {
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r0 = r0.invoke(r1)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            return r0
    }

    public static final <T> androidx.compose.animation.core.AnimationSpec<T> delayed(androidx.compose.animation.core.AnimationSpec<T> r1, long r2) {
            androidx.compose.animation.core.StartDelayAnimationSpec r0 = new androidx.compose.animation.core.StartDelayAnimationSpec
            r0.<init>(r1, r2)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the infinite repeatable function that accepts start offset.")
    public static final /* synthetic */ androidx.compose.animation.core.InfiniteRepeatableSpec infiniteRepeatable(androidx.compose.animation.core.DurationBasedAnimationSpec r7, androidx.compose.animation.core.RepeatMode r8) {
            androidx.compose.animation.core.InfiniteRepeatableSpec r6 = new androidx.compose.animation.core.InfiniteRepeatableSpec
            r0 = 2
            r1 = 0
            r2 = 0
            long r3 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r2, r2, r0, r1)
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.animation.core.InfiniteRepeatableSpec infiniteRepeatable$default(androidx.compose.animation.core.DurationBasedAnimationSpec r0, androidx.compose.animation.core.RepeatMode r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r1 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            androidx.compose.animation.core.InfiniteRepeatableSpec r0 = infiniteRepeatable(r0, r1)
            return r0
    }

    /* renamed from: infiniteRepeatable-9IiC70o  reason: not valid java name */
    public static final <T> androidx.compose.animation.core.InfiniteRepeatableSpec<T> m138infiniteRepeatable9IiC70o(androidx.compose.animation.core.DurationBasedAnimationSpec<T> r7, androidx.compose.animation.core.RepeatMode r8, long r9) {
            androidx.compose.animation.core.InfiniteRepeatableSpec r6 = new androidx.compose.animation.core.InfiniteRepeatableSpec
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r5)
            return r6
    }

    /* renamed from: infiniteRepeatable-9IiC70o$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.core.InfiniteRepeatableSpec m139infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.DurationBasedAnimationSpec r0, androidx.compose.animation.core.RepeatMode r1, long r2, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r1 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto L11
            r2 = 0
            r3 = 0
            r4 = 2
            long r2 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r3, r3, r4, r2)
        L11:
            androidx.compose.animation.core.InfiniteRepeatableSpec r0 = m138infiniteRepeatable9IiC70o(r0, r1, r2)
            return r0
    }

    public static final <T> androidx.compose.animation.core.KeyframesSpec<T> keyframes(kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<T>, kotlin.Unit> r2) {
            androidx.compose.animation.core.KeyframesSpec r0 = new androidx.compose.animation.core.KeyframesSpec
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig r1 = new androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig
            r1.<init>()
            r2.invoke(r1)
            r0.<init>(r1)
            return r0
    }

    public static final <T> androidx.compose.animation.core.KeyframesWithSplineSpec<T> keyframesWithSpline(float r2, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T>, kotlin.Unit> r3) {
            androidx.compose.animation.core.KeyframesWithSplineSpec r0 = new androidx.compose.animation.core.KeyframesWithSplineSpec
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig r1 = new androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig
            r1.<init>()
            r3.invoke(r1)
            r0.<init>(r1, r2)
            return r0
    }

    public static final <T> androidx.compose.animation.core.KeyframesWithSplineSpec<T> keyframesWithSpline(kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T>, kotlin.Unit> r2) {
            androidx.compose.animation.core.KeyframesWithSplineSpec r0 = new androidx.compose.animation.core.KeyframesWithSplineSpec
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig r1 = new androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig
            r1.<init>()
            r2.invoke(r1)
            r0.<init>(r1)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the repeatable function that accepts start offset.")
    public static final /* synthetic */ androidx.compose.animation.core.RepeatableSpec repeatable(int r8, androidx.compose.animation.core.DurationBasedAnimationSpec r9, androidx.compose.animation.core.RepeatMode r10) {
            androidx.compose.animation.core.RepeatableSpec r7 = new androidx.compose.animation.core.RepeatableSpec
            r0 = 2
            r1 = 0
            r2 = 0
            long r4 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r2, r2, r0, r1)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r6)
            return r7
    }

    public static /* synthetic */ androidx.compose.animation.core.RepeatableSpec repeatable$default(int r0, androidx.compose.animation.core.DurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r2 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            androidx.compose.animation.core.RepeatableSpec r0 = repeatable(r0, r1, r2)
            return r0
    }

    /* renamed from: repeatable-91I0pcU  reason: not valid java name */
    public static final <T> androidx.compose.animation.core.RepeatableSpec<T> m140repeatable91I0pcU(int r8, androidx.compose.animation.core.DurationBasedAnimationSpec<T> r9, androidx.compose.animation.core.RepeatMode r10, long r11) {
            androidx.compose.animation.core.RepeatableSpec r7 = new androidx.compose.animation.core.RepeatableSpec
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r6)
            return r7
    }

    /* renamed from: repeatable-91I0pcU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.core.RepeatableSpec m141repeatable91I0pcU$default(int r0, androidx.compose.animation.core.DurationBasedAnimationSpec r1, androidx.compose.animation.core.RepeatMode r2, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 4
            if (r6 == 0) goto L6
            androidx.compose.animation.core.RepeatMode r2 = androidx.compose.animation.core.RepeatMode.Restart
        L6:
            r5 = r5 & 8
            if (r5 == 0) goto L11
            r3 = 2
            r4 = 0
            r5 = 0
            long r3 = androidx.compose.animation.core.StartOffset.m174constructorimpl$default(r5, r5, r3, r4)
        L11:
            androidx.compose.animation.core.RepeatableSpec r0 = m140repeatable91I0pcU(r0, r1, r2, r3)
            return r0
    }

    public static final <T> androidx.compose.animation.core.SnapSpec<T> snap(int r1) {
            androidx.compose.animation.core.SnapSpec r0 = new androidx.compose.animation.core.SnapSpec
            r0.<init>(r1)
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.SnapSpec snap$default(int r0, int r1, java.lang.Object r2) {
            r1 = r1 & 1
            if (r1 == 0) goto L5
            r0 = 0
        L5:
            androidx.compose.animation.core.SnapSpec r0 = snap(r0)
            return r0
    }

    public static final <T> androidx.compose.animation.core.SpringSpec<T> spring(float r1, float r2, T r3) {
            androidx.compose.animation.core.SpringSpec r0 = new androidx.compose.animation.core.SpringSpec
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.SpringSpec spring$default(float r0, float r1, java.lang.Object r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            r0 = 1065353216(0x3f800000, float:1.0)
        L6:
            r4 = r3 & 2
            if (r4 == 0) goto Ld
            r1 = 1153138688(0x44bb8000, float:1500.0)
        Ld:
            r3 = r3 & 4
            if (r3 == 0) goto L12
            r2 = 0
        L12:
            androidx.compose.animation.core.SpringSpec r0 = spring(r0, r1, r2)
            return r0
    }

    public static final <T> androidx.compose.animation.core.TweenSpec<T> tween(int r1, int r2, androidx.compose.animation.core.Easing r3) {
            androidx.compose.animation.core.TweenSpec r0 = new androidx.compose.animation.core.TweenSpec
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.TweenSpec tween$default(int r0, int r1, androidx.compose.animation.core.Easing r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            r0 = 300(0x12c, float:4.2E-43)
        L6:
            r4 = r3 & 2
            if (r4 == 0) goto Lb
            r1 = 0
        Lb:
            r3 = r3 & 4
            if (r3 == 0) goto L13
            androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
        L13:
            androidx.compose.animation.core.TweenSpec r0 = tween(r0, r1, r2)
            return r0
    }
}
