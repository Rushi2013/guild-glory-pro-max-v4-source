package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ-\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J-\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Landroidx/compose/animation/core/VectorizedTweenSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "durationMillis", "", "delayMillis", "easing", "Landroidx/compose/animation/core/Easing;", "(IILandroidx/compose/animation/core/Easing;)V", "anim", "Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "getDelayMillis", "()I", "getDurationMillis", "getEasing", "()Landroidx/compose/animation/core/Easing;", "getValueFromNanos", "playTimeNanos", "", "initialValue", "targetValue", "initialVelocity", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "getVelocityFromNanos", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedTweenSpec<V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.VectorizedFloatAnimationSpec<V> anim;
    private final int delayMillis;
    private final int durationMillis;
    private final androidx.compose.animation.core.Easing easing;

    static {
            return
    }

    public VectorizedTweenSpec() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public VectorizedTweenSpec(int r3, int r4, androidx.compose.animation.core.Easing r5) {
            r2 = this;
            r2.<init>()
            r2.durationMillis = r3
            r2.delayMillis = r4
            r2.easing = r5
            androidx.compose.animation.core.VectorizedFloatAnimationSpec r3 = new androidx.compose.animation.core.VectorizedFloatAnimationSpec
            androidx.compose.animation.core.FloatTweenSpec r4 = new androidx.compose.animation.core.FloatTweenSpec
            int r0 = r2.getDurationMillis()
            int r1 = r2.getDelayMillis()
            r4.<init>(r0, r1, r5)
            androidx.compose.animation.core.FloatAnimationSpec r4 = (androidx.compose.animation.core.FloatAnimationSpec) r4
            r3.<init>(r4)
            r2.anim = r3
            return
    }

    public /* synthetic */ VectorizedTweenSpec(int r1, int r2, androidx.compose.animation.core.Easing r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            r1 = 300(0x12c, float:4.2E-43)
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = 0
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L13
            androidx.compose.animation.core.Easing r3 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
        L13:
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDelayMillis() {
            r1 = this;
            int r0 = r1.delayMillis
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDurationMillis() {
            r1 = this;
            int r0 = r1.durationMillis
            return r0
    }

    public final androidx.compose.animation.core.Easing getEasing() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getValueFromNanos(long r7, V r9, V r10, V r11) {
            r6 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r6.anim
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.animation.core.AnimationVector r7 = r0.getValueFromNanos(r1, r3, r4, r5)
            return r7
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public V getVelocityFromNanos(long r7, V r9, V r10, V r11) {
            r6 = this;
            androidx.compose.animation.core.VectorizedFloatAnimationSpec<V extends androidx.compose.animation.core.AnimationVector> r0 = r6.anim
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.animation.core.AnimationVector r7 = r0.getVelocityFromNanos(r1, r3, r4, r5)
            return r7
    }
}
