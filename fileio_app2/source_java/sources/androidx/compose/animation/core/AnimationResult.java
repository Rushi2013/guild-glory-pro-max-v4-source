package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: Animatable.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B!\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/core/AnimationResult;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "endState", "Landroidx/compose/animation/core/AnimationState;", "endReason", "Landroidx/compose/animation/core/AnimationEndReason;", "(Landroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/AnimationEndReason;)V", "getEndReason", "()Landroidx/compose/animation/core/AnimationEndReason;", "getEndState", "()Landroidx/compose/animation/core/AnimationState;", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationResult<T, V extends androidx.compose.animation.core.AnimationVector> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.AnimationEndReason endReason;
    private final androidx.compose.animation.core.AnimationState<T, V> endState;

    static {
            return
    }

    public AnimationResult(androidx.compose.animation.core.AnimationState<T, V> r1, androidx.compose.animation.core.AnimationEndReason r2) {
            r0 = this;
            r0.<init>()
            r0.endState = r1
            r0.endReason = r2
            return
    }

    public final androidx.compose.animation.core.AnimationEndReason getEndReason() {
            r1 = this;
            androidx.compose.animation.core.AnimationEndReason r0 = r1.endReason
            return r0
    }

    public final androidx.compose.animation.core.AnimationState<T, V> getEndState() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.endState
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationResult(endReason="
            r0.<init>(r1)
            androidx.compose.animation.core.AnimationEndReason r1 = r2.endReason
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r2.endState
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
