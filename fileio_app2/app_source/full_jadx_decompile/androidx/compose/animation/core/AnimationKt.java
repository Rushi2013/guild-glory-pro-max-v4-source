package androidx.compose.animation.core;
/* compiled from: Animation.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\t\u001aa\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u0002H\u00120\u0010\"\u0004\b\u0000\u0010\u0011\"\b\b\u0001\u0010\u0012*\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u0002H\u00120\u00162\u0006\u0010\r\u001a\u0002H\u00112\u0006\u0010\u0017\u001a\u0002H\u00112\u0006\u0010\u000e\u001a\u0002H\u0011¢\u0006\u0002\u0010\u0018\u001aE\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00120\u0010\"\b\b\u0000\u0010\u0012*\u00020\u0013*\b\u0012\u0004\u0012\u0002H\u00120\u001a2\u0006\u0010\r\u001a\u0002H\u00122\u0006\u0010\u0017\u001a\u0002H\u00122\u0006\u0010\u000e\u001a\u0002H\u0012H\u0007¢\u0006\u0002\u0010\u001b\u001a3\u0010\u001c\u001a\u0002H\u0011\"\u0004\b\u0000\u0010\u0011\"\b\b\u0001\u0010\u0012*\u00020\u0013*\u000e\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u0002H\u00120\u00042\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0002\u0010\u001e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\" \u0010\u0003\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001f"}, d2 = {"MillisToNanos", "", "SecondsToMillis", "durationMillis", "Landroidx/compose/animation/core/Animation;", "getDurationMillis", "(Landroidx/compose/animation/core/Animation;)J", "DecayAnimation", "Landroidx/compose/animation/core/DecayAnimation;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "animationSpec", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "initialValue", "initialVelocity", "TargetBasedAnimation", "Landroidx/compose/animation/core/TargetBasedAnimation;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/AnimationSpec;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "targetValue", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/animation/core/TargetBasedAnimation;", "createAnimation", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/TargetBasedAnimation;", "getVelocityFromNanos", "playTimeNanos", "(Landroidx/compose/animation/core/Animation;J)Ljava/lang/Object;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationKt {
    public static final long MillisToNanos = 1000000;
    public static final long SecondsToMillis = 1000;

    public static final androidx.compose.animation.core.DecayAnimation<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> DecayAnimation(androidx.compose.animation.core.FloatDecayAnimationSpec r2, float r3, float r4) {
            androidx.compose.animation.core.DecayAnimation r0 = new androidx.compose.animation.core.DecayAnimation
            androidx.compose.animation.core.DecayAnimationSpec r2 = androidx.compose.animation.core.DecayAnimationSpecKt.generateDecayAnimationSpec(r2)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r1 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            androidx.compose.animation.core.AnimationVector1D r4 = androidx.compose.animation.core.AnimationVectorsKt.AnimationVector(r4)
            androidx.compose.animation.core.AnimationVector r4 = (androidx.compose.animation.core.AnimationVector) r4
            r0.<init>(r2, r1, r3, r4)
            return r0
    }

    public static /* synthetic */ androidx.compose.animation.core.DecayAnimation DecayAnimation$default(androidx.compose.animation.core.FloatDecayAnimationSpec r0, float r1, float r2, int r3, java.lang.Object r4) {
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.animation.core.DecayAnimation r0 = DecayAnimation(r0, r1, r2)
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.TargetBasedAnimation<T, V> TargetBasedAnimation(androidx.compose.animation.core.AnimationSpec<T> r7, androidx.compose.animation.core.TwoWayConverter<T, V> r8, T r9, T r10, T r11) {
            androidx.compose.animation.core.TargetBasedAnimation r6 = new androidx.compose.animation.core.TargetBasedAnimation
            kotlin.jvm.functions.Function1 r0 = r8.getConvertToVector()
            java.lang.Object r11 = r0.invoke(r11)
            r5 = r11
            androidx.compose.animation.core.AnimationVector r5 = (androidx.compose.animation.core.AnimationVector) r5
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public static final <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.TargetBasedAnimation<V, V> createAnimation(androidx.compose.animation.core.VectorizedAnimationSpec<V> r8, V r9, V r10, V r11) {
            androidx.compose.animation.core.AnimationKt$createAnimation$1 r0 = androidx.compose.animation.core.AnimationKt$createAnimation$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.animation.core.AnimationKt$createAnimation$2 r1 = androidx.compose.animation.core.AnimationKt$createAnimation$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.animation.core.VectorConvertersKt.TwoWayConverter(r0, r1)
            androidx.compose.animation.core.TargetBasedAnimation r0 = new androidx.compose.animation.core.TargetBasedAnimation
            r2 = r0
            r3 = r8
            r5 = r9
            r6 = r10
            r7 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
    }

    public static final long getDurationMillis(androidx.compose.animation.core.Animation<?, ?> r4) {
            long r0 = r4.getDurationNanos()
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 / r2
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> T getVelocityFromNanos(androidx.compose.animation.core.Animation<T, V> r1, long r2) {
            androidx.compose.animation.core.TwoWayConverter r0 = r1.getTypeConverter()
            kotlin.jvm.functions.Function1 r0 = r0.getConvertFromVector()
            androidx.compose.animation.core.AnimationVector r1 = r1.getVelocityVectorFromNanos(r2)
            java.lang.Object r1 = r0.invoke(r1)
            return r1
    }
}
