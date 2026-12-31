package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: DeferredTargetAnimation.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J+\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\u0002\u0010\u001eR/\u0010\t\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u0016\u0010\u0017\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/animation/core/DeferredTargetAnimation;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "vectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/TwoWayConverter;)V", "<set-?>", "_pendingTarget", "get_pendingTarget", "()Ljava/lang/Object;", "set_pendingTarget", "(Ljava/lang/Object;)V", "_pendingTarget$delegate", "Landroidx/compose/runtime/MutableState;", "animatable", "Landroidx/compose/animation/core/Animatable;", "isIdle", "", "()Z", "pendingTarget", "getPendingTarget", "target", "getTarget", "updateTarget", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "(Ljava/lang/Object;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/animation/core/FiniteAnimationSpec;)Ljava/lang/Object;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeferredTargetAnimation<T, V extends androidx.compose.animation.core.AnimationVector> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState _pendingTarget$delegate;
    private androidx.compose.animation.core.Animatable<T, V> animatable;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> vectorConverter;

    static {
            return
    }

    public DeferredTargetAnimation(androidx.compose.animation.core.TwoWayConverter<T, V> r2) {
            r1 = this;
            r1.<init>()
            r1.vectorConverter = r2
            r2 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r0, r2)
            r1._pendingTarget$delegate = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$get_pendingTarget(androidx.compose.animation.core.DeferredTargetAnimation r0) {
            java.lang.Object r0 = r0.get_pendingTarget()
            return r0
    }

    private final T getTarget() {
            r1 = this;
            androidx.compose.animation.core.Animatable<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animatable
            if (r0 == 0) goto L9
            java.lang.Object r0 = r0.getTargetValue()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    private final T get_pendingTarget() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._pendingTarget$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    private final void set_pendingTarget(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._pendingTarget$delegate
            r0.setValue(r2)
            return
    }

    public static /* synthetic */ java.lang.Object updateTarget$default(androidx.compose.animation.core.DeferredTargetAnimation r0, java.lang.Object r1, kotlinx.coroutines.CoroutineScope r2, androidx.compose.animation.core.FiniteAnimationSpec r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            r3 = 7
            r4 = 0
            r5 = 0
            androidx.compose.animation.core.SpringSpec r3 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r4, r4, r5, r3, r5)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
        Ld:
            java.lang.Object r0 = r0.updateTarget(r1, r2, r3)
            return r0
    }

    public final T getPendingTarget() {
            r1 = this;
            java.lang.Object r0 = r1.get_pendingTarget()
            return r0
    }

    public final boolean isIdle() {
            r2 = this;
            java.lang.Object r0 = r2.get_pendingTarget()
            java.lang.Object r1 = r2.getTarget()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L19
            androidx.compose.animation.core.Animatable<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r2.animatable
            r1 = 1
            if (r0 == 0) goto L1a
            boolean r0 = r0.isRunning()
            if (r0 != r1) goto L1a
        L19:
            r1 = 0
        L1a:
            return r1
    }

    public final T updateTarget(T r16, kotlinx.coroutines.CoroutineScope r17, androidx.compose.animation.core.FiniteAnimationSpec<T> r18) {
            r15 = this;
            r6 = r15
            r15.set_pendingTarget(r16)
            androidx.compose.animation.core.Animatable<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r6.animatable
            if (r0 != 0) goto L1a
            androidx.compose.animation.core.Animatable r0 = new androidx.compose.animation.core.Animatable
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r9 = r6.vectorConverter
            r12 = 12
            r13 = 0
            r10 = 0
            r11 = 0
            r7 = r0
            r8 = r16
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r6.animatable = r0
            goto L1b
        L1a:
            r7 = r0
        L1b:
            androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1 r8 = new androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1
            r5 = 0
            r0 = r8
            r1 = r7
            r2 = r15
            r3 = r16
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r12 = r8
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r13 = 3
            r14 = 0
            r10 = 0
            r11 = 0
            r9 = r17
            kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            java.lang.Object r0 = r7.getValue()
            return r0
    }
}
