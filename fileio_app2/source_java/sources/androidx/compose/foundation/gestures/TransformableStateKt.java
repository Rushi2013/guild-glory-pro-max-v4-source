package androidx.compose.foundation.gestures;
/* compiled from: TransformableState.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003\u001aZ\u0010\f\u001a\u00020\u00012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003H\u0007¢\u0006\u0002\u0010\r\u001a/\u0010\u000e\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a*\u0010\u0014\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0086@¢\u0006\u0002\u0010\u0016\u001a*\u0010\u0017\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00042\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0086@¢\u0006\u0002\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001a\u0010\u001c\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u001d\u001a\u001c\u0010\u001e\u001a\u00020\u000b*\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!\u001a\u001a\u0010\"\u001a\u00020\u000b*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"TransformableState", "Landroidx/compose/foundation/gestures/TransformableState;", "onTransformation", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "zoomChange", "Landroidx/compose/ui/geometry/Offset;", "panChange", "rotationChange", "", "rememberTransformableState", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TransformableState;", "animatePanBy", "offset", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "animatePanBy-ubNVwUQ", "(Landroidx/compose/foundation/gestures/TransformableState;JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateRotateBy", "degrees", "(Landroidx/compose/foundation/gestures/TransformableState;FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateZoomBy", "zoomFactor", "panBy", "panBy-d-4ec7I", "(Landroidx/compose/foundation/gestures/TransformableState;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rotateBy", "(Landroidx/compose/foundation/gestures/TransformableState;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopTransformation", "terminationPriority", "Landroidx/compose/foundation/MutatePriority;", "(Landroidx/compose/foundation/gestures/TransformableState;Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zoomBy", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransformableStateKt {
    public static final androidx.compose.foundation.gestures.TransformableState TransformableState(kotlin.jvm.functions.Function3<? super java.lang.Float, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Float, kotlin.Unit> r1) {
            androidx.compose.foundation.gestures.DefaultTransformableState r0 = new androidx.compose.foundation.gestures.DefaultTransformableState
            r0.<init>(r1)
            androidx.compose.foundation.gestures.TransformableState r0 = (androidx.compose.foundation.gestures.TransformableState) r0
            return r0
    }

    /* renamed from: animatePanBy-ubNVwUQ  reason: not valid java name */
    public static final java.lang.Object m513animatePanByubNVwUQ(androidx.compose.foundation.gestures.TransformableState r13, long r14, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.geometry.Offset> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
            kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
            r1.<init>()
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r0.m3615getZeroF1C5BW0()
            r1.element = r2
            androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2 r6 = new androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2
            r5 = 0
            r0 = r6
            r2 = r14
            r4 = r16
            r0.<init>(r1, r2, r4, r5)
            r9 = r6
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r11 = 1
            r12 = 0
            r8 = 0
            r7 = r13
            r10 = r17
            java.lang.Object r0 = androidx.compose.foundation.gestures.TransformableState.transform$default(r7, r8, r9, r10, r11, r12)
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L2b
            return r0
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    /* renamed from: animatePanBy-ubNVwUQ$default  reason: not valid java name */
    public static /* synthetic */ java.lang.Object m514animatePanByubNVwUQ$default(androidx.compose.foundation.gestures.TransformableState r6, long r7, androidx.compose.animation.core.AnimationSpec r9, kotlin.coroutines.Continuation r10, int r11, java.lang.Object r12) {
            r11 = r11 & 2
            if (r11 == 0) goto L12
            androidx.compose.animation.core.SpringSpec r9 = new androidx.compose.animation.core.SpringSpec
            r4 = 5
            r5 = 0
            r1 = 0
            r2 = 1128792064(0x43480000, float:200.0)
            r3 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r9 = (androidx.compose.animation.core.AnimationSpec) r9
        L12:
            java.lang.Object r6 = m513animatePanByubNVwUQ(r6, r7, r9, r10)
            return r6
    }

    public static final java.lang.Object animateRotateBy(androidx.compose.foundation.gestures.TransformableState r9, float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            kotlin.jvm.internal.Ref$FloatRef r0 = new kotlin.jvm.internal.Ref$FloatRef
            r0.<init>()
            androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2 r1 = new androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2
            r2 = 0
            r1.<init>(r0, r10, r11, r2)
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r7 = 1
            r8 = 0
            r4 = 0
            r3 = r9
            r6 = r12
            java.lang.Object r9 = androidx.compose.foundation.gestures.TransformableState.transform$default(r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1e
            return r9
        L1e:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public static /* synthetic */ java.lang.Object animateRotateBy$default(androidx.compose.foundation.gestures.TransformableState r6, float r7, androidx.compose.animation.core.AnimationSpec r8, kotlin.coroutines.Continuation r9, int r10, java.lang.Object r11) {
            r10 = r10 & 2
            if (r10 == 0) goto L12
            androidx.compose.animation.core.SpringSpec r8 = new androidx.compose.animation.core.SpringSpec
            r4 = 5
            r5 = 0
            r1 = 0
            r2 = 1128792064(0x43480000, float:200.0)
            r3 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r8 = (androidx.compose.animation.core.AnimationSpec) r8
        L12:
            java.lang.Object r6 = animateRotateBy(r6, r7, r8, r9)
            return r6
    }

    public static final java.lang.Object animateZoomBy(androidx.compose.foundation.gestures.TransformableState r9, float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            r0 = 0
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2a
            kotlin.jvm.internal.Ref$FloatRef r0 = new kotlin.jvm.internal.Ref$FloatRef
            r0.<init>()
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.element = r1
            androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3 r1 = new androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3
            r2 = 0
            r1.<init>(r0, r10, r11, r2)
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r7 = 1
            r8 = 0
            r4 = 0
            r3 = r9
            r6 = r12
            java.lang.Object r9 = androidx.compose.foundation.gestures.TransformableState.transform$default(r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L27
            return r9
        L27:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L2a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "zoom value should be greater than 0"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    public static /* synthetic */ java.lang.Object animateZoomBy$default(androidx.compose.foundation.gestures.TransformableState r6, float r7, androidx.compose.animation.core.AnimationSpec r8, kotlin.coroutines.Continuation r9, int r10, java.lang.Object r11) {
            r10 = r10 & 2
            if (r10 == 0) goto L12
            androidx.compose.animation.core.SpringSpec r8 = new androidx.compose.animation.core.SpringSpec
            r4 = 5
            r5 = 0
            r1 = 0
            r2 = 1128792064(0x43480000, float:200.0)
            r3 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r8 = (androidx.compose.animation.core.AnimationSpec) r8
        L12:
            java.lang.Object r6 = animateZoomBy(r6, r7, r8, r9)
            return r6
    }

    /* renamed from: panBy-d-4ec7I  reason: not valid java name */
    public static final java.lang.Object m515panByd4ec7I(androidx.compose.foundation.gestures.TransformableState r8, long r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            androidx.compose.foundation.gestures.TransformableStateKt$panBy$2 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$panBy$2
            r1 = 0
            r0.<init>(r9, r1)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r6 = 1
            r7 = 0
            r3 = 0
            r2 = r8
            r5 = r11
            java.lang.Object r8 = androidx.compose.foundation.gestures.TransformableState.transform$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final androidx.compose.foundation.gestures.TransformableState rememberTransformableState(kotlin.jvm.functions.Function3<? super java.lang.Float, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Float, kotlin.Unit> r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(rememberTransformableState)117@5191L38,118@5241L80:TransformableState.kt#8bwon0"
            r1 = 1681419281(0x64386c11, float:1.3607952E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:116)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = r5 & 14
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r3, r4, r5)
            r5 = -586916430(0xffffffffdd045db2, float:-5.9612346E17)
            java.lang.String r0 = "CC(remember):TransformableState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L3c
            androidx.compose.foundation.gestures.TransformableStateKt$rememberTransformableState$1$1 r5 = new androidx.compose.foundation.gestures.TransformableStateKt$rememberTransformableState$1$1
            r5.<init>(r3)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            androidx.compose.foundation.gestures.TransformableState r5 = TransformableState(r5)
            r4.updateRememberedValue(r5)
        L3c:
            androidx.compose.foundation.gestures.TransformableState r5 = (androidx.compose.foundation.gestures.TransformableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public static final java.lang.Object rotateBy(androidx.compose.foundation.gestures.TransformableState r8, float r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2
            r1 = 0
            r0.<init>(r9, r1)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r6 = 1
            r7 = 0
            r3 = 0
            r2 = r8
            r5 = r10
            java.lang.Object r8 = androidx.compose.foundation.gestures.TransformableState.transform$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final java.lang.Object stopTransformation(androidx.compose.foundation.gestures.TransformableState r2, androidx.compose.foundation.MutatePriority r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2
            r1 = 0
            r0.<init>(r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r2 = r2.transform(r3, r0, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L13
            return r2
        L13:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public static /* synthetic */ java.lang.Object stopTransformation$default(androidx.compose.foundation.gestures.TransformableState r0, androidx.compose.foundation.MutatePriority r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = stopTransformation(r0, r1, r2)
            return r0
    }

    public static final java.lang.Object zoomBy(androidx.compose.foundation.gestures.TransformableState r8, float r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2 r0 = new androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2
            r1 = 0
            r0.<init>(r9, r1)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r6 = 1
            r7 = 0
            r3 = 0
            r2 = r8
            r5 = r10
            java.lang.Object r8 = androidx.compose.foundation.gestures.TransformableState.transform$default(r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
