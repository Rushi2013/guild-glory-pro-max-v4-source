package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\b\b\u0000\u0010\u0007*\u00020\b2\u001d\u0010\t\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0002\b\fH\u0007\u001a\u0017\u0010\r\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b\u001a\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0012\"\u0004\b\u0000\u0010\u0007H\u0002\u001aF\u0010\u0013\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u000f2\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017H\u0082@¢\u0006\u0002\u0010\u0019\u001aT\u0010\u001a\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0007*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\u0003H\u0007\u001a\\\u0010\u001a\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0007*\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\u0003H\u0007\u001a&\u0010'\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010(\u001a\u0002H\u0007H\u0087@¢\u0006\u0002\u0010)\u001aD\u0010'\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00070\u00062\u0006\u0010/\u001a\u0002H\u0007H\u0082@¢\u0006\u0002\u00100\u001a.\u00101\u001a\u00020+\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010(\u001a\u0002H\u00072\u0006\u0010*\u001a\u00020+H\u0087@¢\u0006\u0002\u00102\u001a\u0014\u00103\u001a\u00020+*\u00020+2\u0006\u00104\u001a\u00020+H\u0002\u001a\u0018\u00105\u001a\u00020+\"\u0004\b\u0000\u00106*\b\u0012\u0004\u0012\u0002H607H\u0002\u001a\u0018\u00108\u001a\u00020+\"\u0004\b\u0000\u00106*\b\u0012\u0004\u0012\u0002H607H\u0002\u001a&\u00109\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u001d2\u0006\u0010(\u001a\u0002H\u0007H\u0087@¢\u0006\u0002\u0010)\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"AlwaysDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "DEBUG", "DraggableAnchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "T", "", "builder", "Landroidx/compose/foundation/gestures/DraggableAnchorsConfig;", "", "Lkotlin/ExtensionFunctionType;", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "emptyDraggableAnchors", "Landroidx/compose/foundation/gestures/MapDraggableAnchors;", "restartable", "I", "inputs", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anchoredDraggable", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "startDragImmediately", "reverseDirection", "animateTo", "targetValue", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "", "anchoredDragScope", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "latestTarget", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;FLandroidx/compose/foundation/gestures/AnchoredDragScope;Landroidx/compose/foundation/gestures/DraggableAnchors;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToWithDecay", "(Landroidx/compose/foundation/gestures/AnchoredDraggableState;Ljava/lang/Object;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coerceToTarget", "target", "maxValueOrNaN", "K", "Landroidx/collection/ObjectFloatMap;", "minValueOrNaN", "snapTo", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnchoredDraggableKt {
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> AlwaysDrag = null;
    private static final boolean DEBUG = false;

    static {
            androidx.compose.foundation.gestures.AnchoredDraggableKt$AlwaysDrag$1 r0 = androidx.compose.foundation.gestures.AnchoredDraggableKt$AlwaysDrag$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.gestures.AnchoredDraggableKt.AlwaysDrag = r0
            return
    }

    public static final <T> androidx.compose.foundation.gestures.DraggableAnchors<T> DraggableAnchors(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DraggableAnchorsConfig<T>, kotlin.Unit> r2) {
            androidx.compose.foundation.gestures.MapDraggableAnchors r0 = new androidx.compose.foundation.gestures.MapDraggableAnchors
            androidx.compose.foundation.gestures.DraggableAnchorsConfig r1 = new androidx.compose.foundation.gestures.DraggableAnchorsConfig
            r1.<init>()
            r2.invoke(r1)
            androidx.collection.MutableObjectFloatMap r2 = r1.getAnchors$foundation_release()
            androidx.collection.ObjectFloatMap r2 = (androidx.collection.ObjectFloatMap) r2
            r0.<init>(r2)
            androidx.compose.foundation.gestures.DraggableAnchors r0 = (androidx.compose.foundation.gestures.DraggableAnchors) r0
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$animateTo(androidx.compose.foundation.gestures.AnchoredDraggableState r0, float r1, androidx.compose.foundation.gestures.AnchoredDragScope r2, androidx.compose.foundation.gestures.DraggableAnchors r3, java.lang.Object r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = animateTo(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ float access$coerceToTarget(float r0, float r1) {
            float r0 = coerceToTarget(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.MapDraggableAnchors access$emptyDraggableAnchors() {
            androidx.compose.foundation.gestures.MapDraggableAnchors r0 = emptyDraggableAnchors()
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getAlwaysDrag$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r0 = androidx.compose.foundation.gestures.AnchoredDraggableKt.AlwaysDrag
            return r0
    }

    public static final /* synthetic */ float access$maxValueOrNaN(androidx.collection.ObjectFloatMap r0) {
            float r0 = maxValueOrNaN(r0)
            return r0
    }

    public static final /* synthetic */ float access$minValueOrNaN(androidx.collection.ObjectFloatMap r0) {
            float r0 = minValueOrNaN(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$restartable(kotlin.jvm.functions.Function0 r0, kotlin.jvm.functions.Function2 r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = restartable(r0, r1, r2)
            return r0
    }

    public static final <T> androidx.compose.ui.Modifier anchoredDraggable(androidx.compose.ui.Modifier r9, androidx.compose.foundation.gestures.AnchoredDraggableState<T> r10, androidx.compose.foundation.gestures.Orientation r11, boolean r12, androidx.compose.foundation.interaction.MutableInteractionSource r13, androidx.compose.foundation.OverscrollEffect r14, boolean r15) {
            androidx.compose.foundation.gestures.AnchoredDraggableElement r8 = new androidx.compose.foundation.gestures.AnchoredDraggableElement
            r4 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r13
            r6 = r15
            r7 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    public static final <T> androidx.compose.ui.Modifier anchoredDraggable(androidx.compose.ui.Modifier r9, androidx.compose.foundation.gestures.AnchoredDraggableState<T> r10, boolean r11, androidx.compose.foundation.gestures.Orientation r12, boolean r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.OverscrollEffect r15, boolean r16) {
            androidx.compose.foundation.gestures.AnchoredDraggableElement r8 = new androidx.compose.foundation.gestures.AnchoredDraggableElement
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r11)
            r0 = r8
            r1 = r10
            r2 = r12
            r3 = r13
            r5 = r14
            r6 = r16
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            r0 = r9
            androidx.compose.ui.Modifier r0 = r9.then(r8)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier anchoredDraggable$default(androidx.compose.ui.Modifier r7, androidx.compose.foundation.gestures.AnchoredDraggableState r8, androidx.compose.foundation.gestures.Orientation r9, boolean r10, androidx.compose.foundation.interaction.MutableInteractionSource r11, androidx.compose.foundation.OverscrollEffect r12, boolean r13, int r14, java.lang.Object r15) {
            r15 = r14 & 4
            if (r15 == 0) goto L5
            r10 = 1
        L5:
            r3 = r10
            r10 = r14 & 8
            r15 = 0
            if (r10 == 0) goto Ld
            r4 = r15
            goto Le
        Ld:
            r4 = r11
        Le:
            r10 = r14 & 16
            if (r10 == 0) goto L14
            r5 = r15
            goto L15
        L14:
            r5 = r12
        L15:
            r10 = r14 & 32
            if (r10 == 0) goto L1d
            boolean r13 = r8.isAnimationRunning()
        L1d:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            androidx.compose.ui.Modifier r7 = anchoredDraggable(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* synthetic */ androidx.compose.ui.Modifier anchoredDraggable$default(androidx.compose.ui.Modifier r9, androidx.compose.foundation.gestures.AnchoredDraggableState r10, boolean r11, androidx.compose.foundation.gestures.Orientation r12, boolean r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.OverscrollEffect r15, boolean r16, int r17, java.lang.Object r18) {
            r0 = r17 & 8
            if (r0 == 0) goto L7
            r0 = 1
            r5 = r0
            goto L8
        L7:
            r5 = r13
        L8:
            r0 = r17 & 16
            r1 = 0
            if (r0 == 0) goto Lf
            r6 = r1
            goto L10
        Lf:
            r6 = r14
        L10:
            r0 = r17 & 32
            if (r0 == 0) goto L16
            r7 = r1
            goto L17
        L16:
            r7 = r15
        L17:
            r0 = r17 & 64
            if (r0 == 0) goto L21
            boolean r0 = r10.isAnimationRunning()
            r8 = r0
            goto L23
        L21:
            r8 = r16
        L23:
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            androidx.compose.ui.Modifier r0 = anchoredDraggable(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    private static final <T> java.lang.Object animateTo(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r6, float r7, androidx.compose.foundation.gestures.AnchoredDragScope r8, androidx.compose.foundation.gestures.DraggableAnchors<T> r9, T r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            float r1 = r9.positionOf(r10)
            kotlin.jvm.internal.Ref$FloatRef r9 = new kotlin.jvm.internal.Ref$FloatRef
            r9.<init>()
            float r10 = r6.getOffset()
            boolean r10 = java.lang.Float.isNaN(r10)
            if (r10 == 0) goto L15
            r10 = 0
            goto L19
        L15:
            float r10 = r6.getOffset()
        L19:
            r9.element = r10
            boolean r10 = java.lang.Float.isNaN(r1)
            if (r10 != 0) goto L43
            float r10 = r9.element
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 != 0) goto L28
            goto L43
        L28:
            float r0 = r9.element
            androidx.compose.animation.core.AnimationSpec r3 = r6.getSnapAnimationSpec()
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2$2 r6 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$2$2
            r6.<init>(r8, r9)
            r4 = r6
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = r7
            r5 = r11
            java.lang.Object r6 = androidx.compose.animation.core.SuspendAnimationKt.animate(r0, r1, r2, r3, r4, r5)
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L43
            return r6
        L43:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public static final <T> java.lang.Object animateTo(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r9, T r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4
            r1 = 0
            r0.<init>(r9, r1)
            r5 = r0
            kotlin.jvm.functions.Function4 r5 = (kotlin.jvm.functions.Function4) r5
            r7 = 2
            r8 = 0
            r4 = 0
            r2 = r9
            r3 = r10
            r6 = r11
            java.lang.Object r9 = androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag$default(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1a
            return r9
        L1a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public static final <T> java.lang.Object animateToWithDecay(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r8, T r9, float r10, kotlin.coroutines.Continuation<? super java.lang.Float> r11) {
            boolean r0 = r11 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$1
            r0.<init>(r11)
        L19:
            r5 = r0
            java.lang.Object r11 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            float r10 = r5.F$0
            java.lang.Object r8 = r5.L$0
            kotlin.jvm.internal.Ref$FloatRef r8 = (kotlin.jvm.internal.Ref.FloatRef) r8
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5e
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.internal.Ref$FloatRef r11 = new kotlin.jvm.internal.Ref$FloatRef
            r11.<init>()
            r11.element = r10
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2
            r3 = 0
            r1.<init>(r8, r10, r11, r3)
            r4 = r1
            kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
            r5.L$0 = r11
            r5.F$0 = r10
            r5.label = r2
            r6 = 2
            r7 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r8 = androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L5d
            return r0
        L5d:
            r8 = r11
        L5e:
            float r8 = r8.element
            float r10 = r10 - r8
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            return r8
    }

    private static final float coerceToTarget(float r2, float r3) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            return r0
        L6:
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lf
            float r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r3)
            goto L13
        Lf:
            float r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r3)
        L13:
            return r2
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    private static final <T> androidx.compose.foundation.gestures.MapDraggableAnchors<T> emptyDraggableAnchors() {
            androidx.compose.foundation.gestures.MapDraggableAnchors r0 = new androidx.compose.foundation.gestures.MapDraggableAnchors
            androidx.collection.MutableObjectFloatMap r1 = new androidx.collection.MutableObjectFloatMap
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            androidx.collection.ObjectFloatMap r1 = (androidx.collection.ObjectFloatMap) r1
            r0.<init>(r1)
            return r0
    }

    private static final <K> float maxValueOrNaN(androidx.collection.ObjectFloatMap<K> r14) {
            int r0 = r14.getSize()
            r1 = 1
            if (r0 != r1) goto La
            r14 = 2143289344(0x7fc00000, float:NaN)
            return r14
        La:
            float[] r0 = r14.values
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            r2 = -8388608(0xffffffffff800000, float:-Infinity)
            if (r1 < 0) goto L51
            r3 = 0
            r4 = r3
        L17:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r1
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L31:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            int r11 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r11 < 0) goto L46
            r2 = r10
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L31
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r1) goto L51
            int r4 = r4 + 1
            goto L17
        L51:
            return r2
    }

    private static final <K> float minValueOrNaN(androidx.collection.ObjectFloatMap<K> r14) {
            int r0 = r14.getSize()
            r1 = 1
            if (r0 != r1) goto La
            r14 = 2143289344(0x7fc00000, float:NaN)
            return r14
        La:
            float[] r0 = r14.values
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            r2 = 2139095040(0x7f800000, float:Infinity)
            if (r1 < 0) goto L51
            r3 = 0
            r4 = r3
        L17:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r1
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L31:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            int r11 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r11 > 0) goto L46
            r2 = r10
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L31
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r1) goto L51
            int r4 = r4 + 1
            goto L17
        L51:
            return r2
    }

    private static final <I> java.lang.Object restartable(kotlin.jvm.functions.Function0<? extends I> r4, kotlin.jvm.functions.Function2<? super I, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            goto L46
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2 r6 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            r0.label = r3     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)     // Catch: androidx.compose.foundation.gestures.AnchoredDragFinishedSignal -> L46
            if (r4 != r1) goto L46
            return r1
        L46:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public static final <T> java.lang.Object snapTo(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r9, T r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2
            r1 = 0
            r0.<init>(r1)
            r5 = r0
            kotlin.jvm.functions.Function4 r5 = (kotlin.jvm.functions.Function4) r5
            r7 = 2
            r8 = 0
            r4 = 0
            r2 = r9
            r3 = r10
            r6 = r11
            java.lang.Object r9 = androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag$default(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L1a
            return r9
        L1a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }
}
