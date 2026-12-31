package androidx.compose.animation.core;
/* compiled from: InfiniteTransition.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001'B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J!\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007R\u00020\u0000H\u0000¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001bH\u0002J!\u0010\"\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007R\u00020\u0000H\u0000¢\u0006\u0002\b#J\u000f\u0010$\u001a\u00020\u001dH\u0001¢\u0006\u0004\b%\u0010&R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007R\u00020\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007R\u00020\u00000\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition;", "", "label", "", "(Ljava/lang/String;)V", "_animations", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState;", "animations", "", "getAnimations", "()Ljava/util/List;", "<set-?>", "", "isRunning", "()Z", "setRunning", "(Z)V", "isRunning$delegate", "Landroidx/compose/runtime/MutableState;", "getLabel", "()Ljava/lang/String;", "refreshChildNeeded", "getRefreshChildNeeded", "setRefreshChildNeeded", "refreshChildNeeded$delegate", "startTimeNanos", "", "addAnimation", "", "animation", "addAnimation$animation_core_release", "onFrame", "playTimeNanos", "removeAnimation", "removeAnimation$animation_core_release", "run", "run$animation_core_release", "(Landroidx/compose/runtime/Composer;I)V", "TransitionAnimationState", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InfiniteTransition {
    public static final int $stable = 8;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState<?, ?>> _animations;
    private final androidx.compose.runtime.MutableState isRunning$delegate;
    private final java.lang.String label;
    private final androidx.compose.runtime.MutableState refreshChildNeeded$delegate;
    private long startTimeNanos;

    /* compiled from: InfiniteTransition.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004BA\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0015\u00100\u001a\u0002012\u0006\u00102\u001a\u00020%H\u0000¢\u0006\u0002\b3J\r\u00104\u001a\u000201H\u0000¢\u0006\u0002\b5J\r\u00106\u001a\u000201H\u0000¢\u0006\u0002\b7J-\u00108\u001a\u0002012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b9\u0010:R<\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u00028\u0000X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001dX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u00028\u0000X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R+\u0010+\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001a¨\u0006;"}, d2 = {"Landroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/runtime/State;", "initialValue", "targetValue", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "label", "", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;)V", "<set-?>", "Landroidx/compose/animation/core/TargetBasedAnimation;", "animation", "getAnimation", "()Landroidx/compose/animation/core/TargetBasedAnimation;", "setAnimation$animation_core_release", "(Landroidx/compose/animation/core/TargetBasedAnimation;)V", "getAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "getInitialValue$animation_core_release", "()Ljava/lang/Object;", "setInitialValue$animation_core_release", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "isFinished", "", "isFinished$animation_core_release", "()Z", "setFinished$animation_core_release", "(Z)V", "getLabel", "()Ljava/lang/String;", "playTimeNanosOffset", "", "startOnTheNextFrame", "getTargetValue$animation_core_release", "setTargetValue$animation_core_release", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "value", "getValue", "setValue$animation_core_release", "value$delegate", "Landroidx/compose/runtime/MutableState;", "onPlayTimeChanged", "", "playTimeNanos", "onPlayTimeChanged$animation_core_release", "reset", "reset$animation_core_release", "skipToEnd", "skipToEnd$animation_core_release", "updateValues", "updateValues$animation_core_release", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class TransitionAnimationState<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.runtime.State<T> {
        private androidx.compose.animation.core.TargetBasedAnimation<T, V> animation;
        private androidx.compose.animation.core.AnimationSpec<T> animationSpec;
        private T initialValue;
        private boolean isFinished;
        private final java.lang.String label;
        private long playTimeNanosOffset;
        private boolean startOnTheNextFrame;
        private T targetValue;
        final /* synthetic */ androidx.compose.animation.core.InfiniteTransition this$0;
        private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;
        private final androidx.compose.runtime.MutableState value$delegate;

        public TransitionAnimationState(androidx.compose.animation.core.InfiniteTransition r9, T r10, T r11, androidx.compose.animation.core.TwoWayConverter<T, V> r12, androidx.compose.animation.core.AnimationSpec<T> r13, java.lang.String r14) {
                r8 = this;
                r8.this$0 = r9
                r8.<init>()
                r8.initialValue = r10
                r8.targetValue = r11
                r8.typeConverter = r12
                r8.label = r14
                r9 = 0
                r11 = 2
                androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10, r9, r11, r9)
                r8.value$delegate = r9
                r8.animationSpec = r13
                androidx.compose.animation.core.TargetBasedAnimation r9 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.AnimationSpec<T> r1 = r8.animationSpec
                T r3 = r8.initialValue
                T r4 = r8.targetValue
                r6 = 16
                r7 = 0
                r5 = 0
                r0 = r9
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r8.animation = r9
                return
        }

        public final androidx.compose.animation.core.TargetBasedAnimation<T, V> getAnimation() {
                r1 = this;
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animation
                return r0
        }

        public final androidx.compose.animation.core.AnimationSpec<T> getAnimationSpec() {
                r1 = this;
                androidx.compose.animation.core.AnimationSpec<T> r0 = r1.animationSpec
                return r0
        }

        public final T getInitialValue$animation_core_release() {
                r1 = this;
                T r0 = r1.initialValue
                return r0
        }

        public final java.lang.String getLabel() {
                r1 = this;
                java.lang.String r0 = r1.label
                return r0
        }

        public final T getTargetValue$animation_core_release() {
                r1 = this;
                T r0 = r1.targetValue
                return r0
        }

        public final androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
                r1 = this;
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
                return r0
        }

        @Override // androidx.compose.runtime.State
        public T getValue() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.value$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                return r0
        }

        public final boolean isFinished$animation_core_release() {
                r1 = this;
                boolean r0 = r1.isFinished
                return r0
        }

        public final void onPlayTimeChanged$animation_core_release(long r3) {
                r2 = this;
                androidx.compose.animation.core.InfiniteTransition r0 = r2.this$0
                r1 = 0
                androidx.compose.animation.core.InfiniteTransition.access$setRefreshChildNeeded(r0, r1)
                boolean r0 = r2.startOnTheNextFrame
                if (r0 == 0) goto Le
                r2.startOnTheNextFrame = r1
                r2.playTimeNanosOffset = r3
            Le:
                long r0 = r2.playTimeNanosOffset
                long r3 = r3 - r0
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r2.animation
                java.lang.Object r0 = r0.getValueFromNanos(r3)
                r2.setValue$animation_core_release(r0)
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r2.animation
                boolean r3 = r0.isFinishedFromNanos(r3)
                r2.isFinished = r3
                return
        }

        public final void reset$animation_core_release() {
                r1 = this;
                r0 = 1
                r1.startOnTheNextFrame = r0
                return
        }

        public final void setAnimation$animation_core_release(androidx.compose.animation.core.TargetBasedAnimation<T, V> r1) {
                r0 = this;
                r0.animation = r1
                return
        }

        public final void setFinished$animation_core_release(boolean r1) {
                r0 = this;
                r0.isFinished = r1
                return
        }

        public final void setInitialValue$animation_core_release(T r1) {
                r0 = this;
                r0.initialValue = r1
                return
        }

        public final void setTargetValue$animation_core_release(T r1) {
                r0 = this;
                r0.targetValue = r1
                return
        }

        public void setValue$animation_core_release(T r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.value$delegate
                r0.setValue(r2)
                return
        }

        public final void skipToEnd$animation_core_release() {
                r1 = this;
                androidx.compose.animation.core.TargetBasedAnimation<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.animation
                java.lang.Object r0 = r0.getTargetValue()
                r1.setValue$animation_core_release(r0)
                r0 = 1
                r1.startOnTheNextFrame = r0
                return
        }

        public final void updateValues$animation_core_release(T r10, T r11, androidx.compose.animation.core.AnimationSpec<T> r12) {
                r9 = this;
                r9.initialValue = r10
                r9.targetValue = r11
                r9.animationSpec = r12
                androidx.compose.animation.core.TargetBasedAnimation r8 = new androidx.compose.animation.core.TargetBasedAnimation
                androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r2 = r9.typeConverter
                r6 = 16
                r7 = 0
                r5 = 0
                r0 = r8
                r1 = r12
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                r9.animation = r8
                androidx.compose.animation.core.InfiniteTransition r10 = r9.this$0
                r11 = 1
                androidx.compose.animation.core.InfiniteTransition.access$setRefreshChildNeeded(r10, r11)
                r10 = 0
                r9.isFinished = r10
                r9.startOnTheNextFrame = r11
                return
        }
    }

    static {
            return
    }

    public InfiniteTransition(java.lang.String r5) {
            r4 = this;
            r4.<init>()
            r4.label = r5
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState[] r0 = new androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState[r0]
            r1 = 0
            r5.<init>(r0, r1)
            r4._animations = r5
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r4.refreshChildNeeded$delegate = r5
            r2 = -9223372036854775808
            r4.startTimeNanos = r2
            r5 = 1
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r4.isRunning$delegate = r5
            return
    }

    public static final /* synthetic */ long access$getStartTimeNanos$p(androidx.compose.animation.core.InfiniteTransition r2) {
            long r0 = r2.startTimeNanos
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$get_animations$p(androidx.compose.animation.core.InfiniteTransition r0) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState<?, ?>> r0 = r0._animations
            return r0
    }

    public static final /* synthetic */ void access$onFrame(androidx.compose.animation.core.InfiniteTransition r0, long r1) {
            r0.onFrame(r1)
            return
    }

    public static final /* synthetic */ void access$setRefreshChildNeeded(androidx.compose.animation.core.InfiniteTransition r0, boolean r1) {
            r0.setRefreshChildNeeded(r1)
            return
    }

    public static final /* synthetic */ void access$setStartTimeNanos$p(androidx.compose.animation.core.InfiniteTransition r0, long r1) {
            r0.startTimeNanos = r1
            return
    }

    private final boolean getRefreshChildNeeded() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.refreshChildNeeded$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final boolean isRunning() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final void onFrame(long r9) {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState<?, ?>> r0 = r8._animations
            int r1 = r0.getSize()
            r2 = 1
            if (r1 <= 0) goto L29
            java.lang.Object[] r0 = r0.getContent()
            r3 = 0
            r5 = r2
            r4 = r3
        L10:
            r6 = r0[r4]
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r6 = (androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState) r6
            boolean r7 = r6.isFinished$animation_core_release()
            if (r7 != 0) goto L1d
            r6.onPlayTimeChanged$animation_core_release(r9)
        L1d:
            boolean r6 = r6.isFinished$animation_core_release()
            if (r6 != 0) goto L24
            r5 = r3
        L24:
            int r4 = r4 + 1
            if (r4 < r1) goto L10
            goto L2a
        L29:
            r5 = r2
        L2a:
            r9 = r5 ^ 1
            r8.setRunning(r9)
            return
    }

    private final void setRefreshChildNeeded(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.refreshChildNeeded$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setRunning(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void addAnimation$animation_core_release(androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState<?, ?> r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState<?, ?>> r0 = r1._animations
            r0.add(r2)
            r2 = 1
            r1.setRefreshChildNeeded(r2)
            return
    }

    public final java.util.List<androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState<?, ?>> getAnimations() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState<?, ?>> r0 = r1._animations
            java.util.List r0 = r0.asMutableList()
            return r0
    }

    public final java.lang.String getLabel() {
            r1 = this;
            java.lang.String r0 = r1.label
            return r0
    }

    public final void removeAnimation$animation_core_release(androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState<?, ?> r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState<?, ?>> r0 = r1._animations
            r0.remove(r2)
            return
    }

    public final void run$animation_core_release(androidx.compose.runtime.Composer r7, int r8) {
            r6 = this;
            r0 = -318043801(0xffffffffed0b0967, float:-2.6893614E27)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(run)172@7001L67:InfiniteTransition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r8 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r7.changedInstance(r6)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r8
            goto L1d
        L1c:
            r1 = r8
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r3 = r7.getSkipping()
            if (r3 != 0) goto L28
            goto L2d
        L28:
            r7.skipToGroupEnd()
            goto Lb5
        L2d:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L39
            r3 = -1
            java.lang.String r4 = "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:171)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L39:
            r0 = 748212685(0x2c98d1cd, float:4.3433924E-12)
            java.lang.String r3 = "CC(remember):InfiniteTransition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r3)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            r5 = 0
            if (r0 != r4) goto L55
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r5, r2, r5)
            r7.updateRememberedValue(r0)
        L55:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r2 = r6.isRunning()
            if (r2 != 0) goto L71
            boolean r2 = r6.getRefreshChildNeeded()
            if (r2 == 0) goto L67
            goto L71
        L67:
            r0 = 1721436120(0x669b07d8, float:3.6605575E23)
            r7.startReplaceGroup(r0)
            r7.endReplaceGroup()
            goto Lac
        L71:
            r2 = 1719915818(0x6683d52a, float:3.112811E23)
            r7.startReplaceGroup(r2)
            java.lang.String r2 = "176@7149L1537,176@7128L1558"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r2)
            r2 = 748218891(0x2c98ea0b, float:4.346084E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r3)
            boolean r2 = r7.changedInstance(r6)
            java.lang.Object r3 = r7.rememberedValue()
            if (r2 != 0) goto L94
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L9f
        L94:
            androidx.compose.animation.core.InfiniteTransition$run$1$1 r2 = new androidx.compose.animation.core.InfiniteTransition$run$1$1
            r2.<init>(r0, r6, r5)
            r3 = r2
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r7.updateRememberedValue(r3)
        L9f:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r0 = r1 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r6, r3, r7, r0)
            r7.endReplaceGroup()
        Lac:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb5:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto Lc5
            androidx.compose.animation.core.InfiniteTransition$run$2 r0 = new androidx.compose.animation.core.InfiniteTransition$run$2
            r0.<init>(r6, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        Lc5:
            return
    }
}
