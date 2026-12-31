package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: Animatable.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0004B/\b\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\tB7\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJY\u0010=\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0006\u0010?\u001a\u00028\u00002\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000A2'\b\u0002\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0086@¢\u0006\u0002\u0010FJe\u0010G\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0006\u0010,\u001a\u00028\u00002\u000e\b\u0002\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000H2\b\b\u0002\u0010?\u001a\u00028\u00002'\b\u0002\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0086@¢\u0006\u0002\u0010IJ\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000KJ\u0015\u0010L\u001a\u00028\u00002\u0006\u00106\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010MJ\b\u0010N\u001a\u00020DH\u0002J]\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010>2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010Q2\u0006\u0010?\u001a\u00028\u00002%\u0010B\u001a!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020D\u0018\u00010C¢\u0006\u0002\bEH\u0082@¢\u0006\u0002\u0010RJ\u0016\u0010S\u001a\u00020D2\u0006\u0010,\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010TJ\u000e\u0010U\u001a\u00020DH\u0086@¢\u0006\u0002\u0010VJ#\u0010W\u001a\u00020D2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u00103\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010XR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0010\u0010#\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\u00028\u0001X\u0082\u0004¢\u0006\n\n\u0002\u0010$\u0012\u0004\b(\u0010)R\u0016\u0010*\u001a\u00028\u0001X\u0082\u0004¢\u0006\n\n\u0002\u0010$\u0012\u0004\b+\u0010)R+\u0010,\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b-\u0010!\"\u0004\b.\u0010/R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00018\u00002\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b4\u0010!R\u0010\u00105\u001a\u00028\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010$R\u0011\u00106\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b7\u0010!R\u0011\u00108\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010!R\u0011\u0010:\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"¨\u0006Y"}, d2 = {"Landroidx/compose/animation/core/Animatable;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "initialValue", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "visibilityThreshold", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)V", "label", "", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/String;)V", "defaultSpringSpec", "Landroidx/compose/animation/core/SpringSpec;", "getDefaultSpringSpec$animation_core_release", "()Landroidx/compose/animation/core/SpringSpec;", "internalState", "Landroidx/compose/animation/core/AnimationState;", "getInternalState$animation_core_release", "()Landroidx/compose/animation/core/AnimationState;", "<set-?>", "", "isRunning", "()Z", "setRunning", "(Z)V", "isRunning$delegate", "Landroidx/compose/runtime/MutableState;", "getLabel", "()Ljava/lang/String;", "lowerBound", "getLowerBound", "()Ljava/lang/Object;", "Ljava/lang/Object;", "lowerBoundVector", "Landroidx/compose/animation/core/AnimationVector;", "mutatorMutex", "Landroidx/compose/animation/core/MutatorMutex;", "negativeInfinityBounds", "getNegativeInfinityBounds$annotations", "()V", "positiveInfinityBounds", "getPositiveInfinityBounds$annotations", "targetValue", "getTargetValue", "setTargetValue", "(Ljava/lang/Object;)V", "targetValue$delegate", "getTypeConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "upperBound", "getUpperBound", "upperBoundVector", "value", "getValue", "velocity", "getVelocity", "velocityVector", "getVelocityVector", "()Landroidx/compose/animation/core/AnimationVector;", "animateDecay", "Landroidx/compose/animation/core/AnimationResult;", "initialVelocity", "animationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "block", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateTo", "Landroidx/compose/animation/core/AnimationSpec;", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asState", "Landroidx/compose/runtime/State;", "clampToBounds", "(Ljava/lang/Object;)Ljava/lang/Object;", "endAnimation", "runAnimation", "animation", "Landroidx/compose/animation/core/Animation;", "(Landroidx/compose/animation/core/Animation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBounds", "(Ljava/lang/Object;Ljava/lang/Object;)V", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Animatable<T, V extends androidx.compose.animation.core.AnimationVector> {
    public static final int $stable = 8;
    private final androidx.compose.animation.core.SpringSpec<T> defaultSpringSpec;
    private final androidx.compose.animation.core.AnimationState<T, V> internalState;
    private final androidx.compose.runtime.MutableState isRunning$delegate;
    private final java.lang.String label;
    private T lowerBound;
    private V lowerBoundVector;
    private final androidx.compose.animation.core.MutatorMutex mutatorMutex;
    private final V negativeInfinityBounds;
    private final V positiveInfinityBounds;
    private final androidx.compose.runtime.MutableState targetValue$delegate;
    private final androidx.compose.animation.core.TwoWayConverter<T, V> typeConverter;
    private T upperBound;
    private V upperBoundVector;
    private final T visibilityThreshold;

    static {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility", replaceWith = @kotlin.ReplaceWith(expression = "Animatable(initialValue, typeConverter, visibilityThreshold, \"Animatable\")", imports = {}))
    public /* synthetic */ Animatable(java.lang.Object r2, androidx.compose.animation.core.TwoWayConverter r3, java.lang.Object r4) {
            r1 = this;
            java.lang.String r0 = "Animatable"
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public /* synthetic */ Animatable(java.lang.Object r1, androidx.compose.animation.core.TwoWayConverter r2, java.lang.Object r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public Animatable(T r12, androidx.compose.animation.core.TwoWayConverter<T, V> r13, T r14, java.lang.String r15) {
            r11 = this;
            r11.<init>()
            r11.typeConverter = r13
            r11.visibilityThreshold = r14
            r11.label = r15
            androidx.compose.animation.core.AnimationState r15 = new androidx.compose.animation.core.AnimationState
            r9 = 60
            r10 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r0 = r15
            r1 = r13
            r2 = r12
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10)
            r11.internalState = r15
            r13 = 0
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r15 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r13 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r15, r0, r15)
            r11.isRunning$delegate = r13
            androidx.compose.runtime.MutableState r12 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r12, r15, r0, r15)
            r11.targetValue$delegate = r12
            androidx.compose.animation.core.MutatorMutex r12 = new androidx.compose.animation.core.MutatorMutex
            r12.<init>()
            r11.mutatorMutex = r12
            androidx.compose.animation.core.SpringSpec r12 = new androidx.compose.animation.core.SpringSpec
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            r0 = r12
            r3 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            r11.defaultSpringSpec = r12
            androidx.compose.animation.core.AnimationVector r12 = r11.getVelocityVector()
            boolean r13 = r12 instanceof androidx.compose.animation.core.AnimationVector1D
            if (r13 == 0) goto L52
            androidx.compose.animation.core.AnimationVector1D r12 = androidx.compose.animation.core.AnimatableKt.access$getNegativeInfinityBounds1D$p()
            androidx.compose.animation.core.AnimationVector r12 = (androidx.compose.animation.core.AnimationVector) r12
            goto L6e
        L52:
            boolean r13 = r12 instanceof androidx.compose.animation.core.AnimationVector2D
            if (r13 == 0) goto L5d
            androidx.compose.animation.core.AnimationVector2D r12 = androidx.compose.animation.core.AnimatableKt.access$getNegativeInfinityBounds2D$p()
            androidx.compose.animation.core.AnimationVector r12 = (androidx.compose.animation.core.AnimationVector) r12
            goto L6e
        L5d:
            boolean r12 = r12 instanceof androidx.compose.animation.core.AnimationVector3D
            if (r12 == 0) goto L68
            androidx.compose.animation.core.AnimationVector3D r12 = androidx.compose.animation.core.AnimatableKt.access$getNegativeInfinityBounds3D$p()
            androidx.compose.animation.core.AnimationVector r12 = (androidx.compose.animation.core.AnimationVector) r12
            goto L6e
        L68:
            androidx.compose.animation.core.AnimationVector4D r12 = androidx.compose.animation.core.AnimatableKt.access$getNegativeInfinityBounds4D$p()
            androidx.compose.animation.core.AnimationVector r12 = (androidx.compose.animation.core.AnimationVector) r12
        L6e:
            java.lang.String r13 = "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r13)
            r11.negativeInfinityBounds = r12
            androidx.compose.animation.core.AnimationVector r14 = r11.getVelocityVector()
            boolean r15 = r14 instanceof androidx.compose.animation.core.AnimationVector1D
            if (r15 == 0) goto L84
            androidx.compose.animation.core.AnimationVector1D r14 = androidx.compose.animation.core.AnimatableKt.access$getPositiveInfinityBounds1D$p()
            androidx.compose.animation.core.AnimationVector r14 = (androidx.compose.animation.core.AnimationVector) r14
            goto La0
        L84:
            boolean r15 = r14 instanceof androidx.compose.animation.core.AnimationVector2D
            if (r15 == 0) goto L8f
            androidx.compose.animation.core.AnimationVector2D r14 = androidx.compose.animation.core.AnimatableKt.access$getPositiveInfinityBounds2D$p()
            androidx.compose.animation.core.AnimationVector r14 = (androidx.compose.animation.core.AnimationVector) r14
            goto La0
        L8f:
            boolean r14 = r14 instanceof androidx.compose.animation.core.AnimationVector3D
            if (r14 == 0) goto L9a
            androidx.compose.animation.core.AnimationVector3D r14 = androidx.compose.animation.core.AnimatableKt.access$getPositiveInfinityBounds3D$p()
            androidx.compose.animation.core.AnimationVector r14 = (androidx.compose.animation.core.AnimationVector) r14
            goto La0
        L9a:
            androidx.compose.animation.core.AnimationVector4D r14 = androidx.compose.animation.core.AnimatableKt.access$getPositiveInfinityBounds4D$p()
            androidx.compose.animation.core.AnimationVector r14 = (androidx.compose.animation.core.AnimationVector) r14
        La0:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r13)
            r11.positiveInfinityBounds = r14
            r11.lowerBoundVector = r12
            r11.upperBoundVector = r14
            return
    }

    public /* synthetic */ Animatable(java.lang.Object r1, androidx.compose.animation.core.TwoWayConverter r2, java.lang.Object r3, java.lang.String r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L5
            r3 = 0
        L5:
            r5 = r5 & 8
            if (r5 == 0) goto Lb
            java.lang.String r4 = "Animatable"
        Lb:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ java.lang.Object access$clampToBounds(androidx.compose.animation.core.Animatable r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.clampToBounds(r1)
            return r0
    }

    public static final /* synthetic */ void access$endAnimation(androidx.compose.animation.core.Animatable r0) {
            r0.endAnimation()
            return
    }

    public static final /* synthetic */ java.lang.Object access$runAnimation(androidx.compose.animation.core.Animatable r0, androidx.compose.animation.core.Animation r1, java.lang.Object r2, kotlin.jvm.functions.Function1 r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.runAnimation(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ void access$setRunning(androidx.compose.animation.core.Animatable r0, boolean r1) {
            r0.setRunning(r1)
            return
    }

    public static final /* synthetic */ void access$setTargetValue(androidx.compose.animation.core.Animatable r0, java.lang.Object r1) {
            r0.setTargetValue(r1)
            return
    }

    public static /* synthetic */ java.lang.Object animateDecay$default(androidx.compose.animation.core.Animatable r0, java.lang.Object r1, androidx.compose.animation.core.DecayAnimationSpec r2, kotlin.jvm.functions.Function1 r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r3 = 0
        L5:
            java.lang.Object r0 = r0.animateDecay(r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ java.lang.Object animateTo$default(androidx.compose.animation.core.Animatable r6, java.lang.Object r7, androidx.compose.animation.core.AnimationSpec r8, java.lang.Object r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto L8
            androidx.compose.animation.core.SpringSpec<T> r8 = r6.defaultSpringSpec
            androidx.compose.animation.core.AnimationSpec r8 = (androidx.compose.animation.core.AnimationSpec) r8
        L8:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L11
            java.lang.Object r9 = r6.getVelocity()
        L11:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L17
            r10 = 0
        L17:
            r4 = r10
            r0 = r6
            r1 = r7
            r5 = r11
            java.lang.Object r6 = r0.animateTo(r1, r2, r3, r4, r5)
            return r6
    }

    private final T clampToBounds(T r7) {
            r6 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r6.lowerBoundVector
            V extends androidx.compose.animation.core.AnimationVector r1 = r6.negativeInfinityBounds
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L15
            V extends androidx.compose.animation.core.AnimationVector r0 = r6.upperBoundVector
            V extends androidx.compose.animation.core.AnimationVector r1 = r6.positiveInfinityBounds
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L15
            return r7
        L15:
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r6.typeConverter
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r0 = r0.invoke(r7)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            int r1 = r0.getSize$animation_core_release()
            r2 = 0
            r3 = r2
        L27:
            if (r2 >= r1) goto L60
            float r4 = r0.get$animation_core_release(r2)
            V extends androidx.compose.animation.core.AnimationVector r5 = r6.lowerBoundVector
            float r5 = r5.get$animation_core_release(r2)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L45
            float r4 = r0.get$animation_core_release(r2)
            V extends androidx.compose.animation.core.AnimationVector r5 = r6.upperBoundVector
            float r5 = r5.get$animation_core_release(r2)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L5d
        L45:
            float r3 = r0.get$animation_core_release(r2)
            V extends androidx.compose.animation.core.AnimationVector r4 = r6.lowerBoundVector
            float r4 = r4.get$animation_core_release(r2)
            V extends androidx.compose.animation.core.AnimationVector r5 = r6.upperBoundVector
            float r5 = r5.get$animation_core_release(r2)
            float r3 = kotlin.ranges.RangesKt.coerceIn(r3, r4, r5)
            r0.set$animation_core_release(r2, r3)
            r3 = 1
        L5d:
            int r2 = r2 + 1
            goto L27
        L60:
            if (r3 == 0) goto L6c
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r7 = r6.typeConverter
            kotlin.jvm.functions.Function1 r7 = r7.getConvertFromVector()
            java.lang.Object r7 = r7.invoke(r0)
        L6c:
            return r7
    }

    private final void endAnimation() {
            r3 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r3.internalState
            androidx.compose.animation.core.AnimationVector r1 = r0.getVelocityVector()
            r1.reset$animation_core_release()
            r1 = -9223372036854775808
            r0.setLastFrameTimeNanos$animation_core_release(r1)
            r0 = 0
            r3.setRunning(r0)
            return
    }

    private static /* synthetic */ void getNegativeInfinityBounds$annotations() {
            return
    }

    private static /* synthetic */ void getPositiveInfinityBounds$annotations() {
            return
    }

    private final java.lang.Object runAnimation(androidx.compose.animation.core.Animation<T, V> r16, T r17, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r18, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationResult<T, V>> r19) {
            r15 = this;
            r8 = r15
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r8.internalState
            long r4 = r0.getLastFrameTimeNanos()
            androidx.compose.animation.core.MutatorMutex r9 = r8.mutatorMutex
            androidx.compose.animation.core.Animatable$runAnimation$2 r10 = new androidx.compose.animation.core.Animatable$runAnimation$2
            r7 = 0
            r0 = r10
            r1 = r15
            r2 = r17
            r3 = r16
            r6 = r18
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r11 = r10
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r13 = 1
            r14 = 0
            r10 = 0
            r12 = r19
            java.lang.Object r0 = androidx.compose.animation.core.MutatorMutex.mutate$default(r9, r10, r11, r12, r13, r14)
            return r0
    }

    private final void setRunning(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setTargetValue(T r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetValue$delegate
            r0.setValue(r2)
            return
    }

    public static /* synthetic */ void updateBounds$default(androidx.compose.animation.core.Animatable r0, java.lang.Object r1, java.lang.Object r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            T r1 = r0.lowerBound
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            T r2 = r0.upperBound
        Lc:
            r0.updateBounds(r1, r2)
            return
    }

    public final java.lang.Object animateDecay(T r5, androidx.compose.animation.core.DecayAnimationSpec<T> r6, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationResult<T, V>> r8) {
            r4 = this;
            java.lang.Object r0 = r4.getValue()
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r4.typeConverter
            kotlin.jvm.functions.Function1 r1 = r1.getConvertToVector()
            java.lang.Object r1 = r1.invoke(r5)
            androidx.compose.animation.core.AnimationVector r1 = (androidx.compose.animation.core.AnimationVector) r1
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r2 = r4.typeConverter
            androidx.compose.animation.core.DecayAnimation r3 = new androidx.compose.animation.core.DecayAnimation
            r3.<init>(r6, r2, r0, r1)
            androidx.compose.animation.core.Animation r3 = (androidx.compose.animation.core.Animation) r3
            java.lang.Object r5 = r4.runAnimation(r3, r5, r7, r8)
            return r5
    }

    public final java.lang.Object animateTo(T r3, androidx.compose.animation.core.AnimationSpec<T> r4, T r5, kotlin.jvm.functions.Function1<? super androidx.compose.animation.core.Animatable<T, V>, kotlin.Unit> r6, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimationResult<T, V>> r7) {
            r2 = this;
            java.lang.Object r0 = r2.getValue()
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r2.typeConverter
            androidx.compose.animation.core.TargetBasedAnimation r3 = androidx.compose.animation.core.AnimationKt.TargetBasedAnimation(r4, r1, r0, r3, r5)
            androidx.compose.animation.core.Animation r3 = (androidx.compose.animation.core.Animation) r3
            java.lang.Object r3 = r2.runAnimation(r3, r5, r6, r7)
            return r3
    }

    public final androidx.compose.runtime.State<T> asState() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.internalState
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public final androidx.compose.animation.core.SpringSpec<T> getDefaultSpringSpec$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.SpringSpec<T> r0 = r1.defaultSpringSpec
            return r0
    }

    public final androidx.compose.animation.core.AnimationState<T, V> getInternalState$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.internalState
            return r0
    }

    public final java.lang.String getLabel() {
            r1 = this;
            java.lang.String r0 = r1.label
            return r0
    }

    public final T getLowerBound() {
            r1 = this;
            T r0 = r1.lowerBound
            return r0
    }

    public final T getTargetValue() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.targetValue$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final androidx.compose.animation.core.TwoWayConverter<T, V> getTypeConverter() {
            r1 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.typeConverter
            return r0
    }

    public final T getUpperBound() {
            r1 = this;
            T r0 = r1.upperBound
            return r0
    }

    public final T getValue() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.internalState
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final T getVelocity() {
            r2 = this;
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r2.typeConverter
            kotlin.jvm.functions.Function1 r0 = r0.getConvertFromVector()
            androidx.compose.animation.core.AnimationVector r1 = r2.getVelocityVector()
            java.lang.Object r0 = r0.invoke(r1)
            return r0
    }

    public final V getVelocityVector() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.internalState
            androidx.compose.animation.core.AnimationVector r0 = r0.getVelocityVector()
            return r0
    }

    public final boolean isRunning() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRunning$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.Object snapTo(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            androidx.compose.animation.core.MutatorMutex r0 = r6.mutatorMutex
            androidx.compose.animation.core.Animatable$snapTo$2 r1 = new androidx.compose.animation.core.Animatable$snapTo$2
            r2 = 0
            r1.<init>(r6, r7, r2)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4 = 1
            r5 = 0
            r1 = 0
            r3 = r8
            java.lang.Object r7 = androidx.compose.animation.core.MutatorMutex.mutate$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L1a
            return r7
        L1a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final java.lang.Object stop(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            androidx.compose.animation.core.MutatorMutex r0 = r6.mutatorMutex
            androidx.compose.animation.core.Animatable$stop$2 r1 = new androidx.compose.animation.core.Animatable$stop$2
            r2 = 0
            r1.<init>(r6, r2)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4 = 1
            r5 = 0
            r1 = 0
            r3 = r7
            java.lang.Object r7 = androidx.compose.animation.core.MutatorMutex.mutate$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r0) goto L1a
            return r7
        L1a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final void updateBounds(T r8, T r9) {
            r7 = this;
            if (r8 == 0) goto L10
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r7.typeConverter
            kotlin.jvm.functions.Function1 r0 = r0.getConvertToVector()
            java.lang.Object r0 = r0.invoke(r8)
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            if (r0 != 0) goto L12
        L10:
            V extends androidx.compose.animation.core.AnimationVector r0 = r7.negativeInfinityBounds
        L12:
            if (r9 == 0) goto L22
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r7.typeConverter
            kotlin.jvm.functions.Function1 r1 = r1.getConvertToVector()
            java.lang.Object r1 = r1.invoke(r9)
            androidx.compose.animation.core.AnimationVector r1 = (androidx.compose.animation.core.AnimationVector) r1
            if (r1 != 0) goto L24
        L22:
            V extends androidx.compose.animation.core.AnimationVector r1 = r7.positiveInfinityBounds
        L24:
            int r2 = r0.getSize$animation_core_release()
            r3 = 0
            r4 = r3
        L2a:
            if (r4 >= r2) goto L66
            float r5 = r0.get$animation_core_release(r4)
            float r6 = r1.get$animation_core_release(r4)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L3a
            r5 = 1
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 != 0) goto L63
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r6 = " is greater than upper bound "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r6 = " on index "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.String r5 = r5.toString()
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateException(r5)
        L63:
            int r4 = r4 + 1
            goto L2a
        L66:
            r7.lowerBoundVector = r0
            r7.upperBoundVector = r1
            r7.upperBound = r9
            r7.lowerBound = r8
            boolean r8 = r7.isRunning()
            if (r8 != 0) goto L8b
            java.lang.Object r8 = r7.getValue()
            java.lang.Object r8 = r7.clampToBounds(r8)
            java.lang.Object r9 = r7.getValue()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r9 != 0) goto L8b
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r9 = r7.internalState
            r9.setValue$animation_core_release(r8)
        L8b:
            return
    }
}
