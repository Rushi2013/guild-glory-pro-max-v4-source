package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0003H\u0016J?\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020V2'\u0010W\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0Y\u0012\u0006\u0012\u0004\u0018\u00010Z0X¢\u0006\u0002\b[H\u0096@¢\u0006\u0002\u0010\\J\u001a\u0010]\u001a\u00020\b2\u0006\u0010^\u001a\u00020_H\u0000ø\u0001\u0000¢\u0006\u0004\b`\u0010aJ \u0010b\u001a\u00020\u00032\u0006\u0010c\u001a\u00020\u00032\u0006\u0010d\u001a\u00020\u00032\u0006\u0010e\u001a\u00020\u0003H\u0002J \u0010f\u001a\u00020\u00032\u0006\u0010c\u001a\u00020\u00032\u0006\u0010d\u001a\u00020\u00032\u0006\u0010g\u001a\u00020\u0003H\u0002J\u001d\u0010h\u001a\u00020\b2\u0006\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0005H\u0000¢\u0006\u0002\bkR\u0014\u0010\f\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\u0015X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010(R+\u0010)\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010,R+\u0010/\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010,R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R+\u00107\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010.\u001a\u0004\b8\u0010\u000e\"\u0004\b9\u0010,R\u0014\u0010;\u001a\u00020<X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R+\u0010?\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\b@\u00106\"\u0004\bA\u0010BR+\u0010E\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010.\u001a\u0004\bF\u0010\u000e\"\u0004\bG\u0010,R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u000e\"\u0004\bK\u0010,R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR+\u0010N\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010.\u001a\u0004\bO\u0010\u000e\"\u0004\bP\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006l"}, d2 = {"Landroidx/compose/material3/SliderState;", "Landroidx/compose/foundation/gestures/DraggableState;", "value", "", "steps", "", "onValueChangeFinished", "Lkotlin/Function0;", "", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "coercedValueAsFraction", "getCoercedValueAsFraction$material3_release", "()F", "dragScope", "Landroidx/compose/foundation/gestures/DragScope;", "gestureEndAction", "getGestureEndAction$material3_release", "()Lkotlin/jvm/functions/Function0;", "<set-?>", "", "isDragging", "isDragging$material3_release", "()Z", "setDragging", "(Z)V", "isDragging$delegate", "Landroidx/compose/runtime/MutableState;", "isRtl", "isRtl$material3_release", "setRtl$material3_release", "onValueChange", "Lkotlin/Function1;", "getOnValueChange$material3_release", "()Lkotlin/jvm/functions/Function1;", "setOnValueChange$material3_release", "(Lkotlin/jvm/functions/Function1;)V", "getOnValueChangeFinished", "setOnValueChangeFinished", "(Lkotlin/jvm/functions/Function0;)V", "pressOffset", "getPressOffset", "setPressOffset", "(F)V", "pressOffset$delegate", "Landroidx/compose/runtime/MutableFloatState;", "rawOffset", "getRawOffset", "setRawOffset", "rawOffset$delegate", "scrollMutex", "Landroidx/compose/foundation/MutatorMutex;", "getSteps", "()I", "thumbWidth", "getThumbWidth$material3_release", "setThumbWidth$material3_release", "thumbWidth$delegate", "tickFractions", "", "getTickFractions$material3_release", "()[F", "totalWidth", "getTotalWidth", "setTotalWidth", "(I)V", "totalWidth$delegate", "Landroidx/compose/runtime/MutableIntState;", "trackHeight", "getTrackHeight$material3_release", "setTrackHeight$material3_release", "trackHeight$delegate", "newVal", "getValue", "setValue", "getValueRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "valueState", "getValueState", "setValueState", "valueState$delegate", "dispatchRawDelta", "delta", "drag", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPress", "pos", "Landroidx/compose/ui/geometry/Offset;", "onPress-k-4lQ0M$material3_release", "(J)V", "scaleToOffset", "minPx", "maxPx", "userValue", "scaleToUserValue", "offset", "updateDimensions", "newTrackHeight", "newTotalWidth", "updateDimensions$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderState implements androidx.compose.foundation.gestures.DraggableState {
    public static final int $stable = 8;
    private final androidx.compose.foundation.gestures.DragScope dragScope;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> gestureEndAction;
    private final androidx.compose.runtime.MutableState isDragging$delegate;
    private boolean isRtl;
    private kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onValueChange;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onValueChangeFinished;
    private final androidx.compose.runtime.MutableFloatState pressOffset$delegate;
    private final androidx.compose.runtime.MutableFloatState rawOffset$delegate;
    private final androidx.compose.foundation.MutatorMutex scrollMutex;
    private final int steps;
    private final androidx.compose.runtime.MutableFloatState thumbWidth$delegate;
    private final float[] tickFractions;
    private final androidx.compose.runtime.MutableIntState totalWidth$delegate;
    private final androidx.compose.runtime.MutableFloatState trackHeight$delegate;
    private final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> valueRange;
    private final androidx.compose.runtime.MutableFloatState valueState$delegate;

    static {
            return
    }

    public SliderState() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public SliderState(float r2, int r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r5) {
            r1 = this;
            r1.<init>()
            r1.steps = r3
            r1.onValueChangeFinished = r4
            r1.valueRange = r5
            androidx.compose.runtime.MutableFloatState r4 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r2)
            r1.valueState$delegate = r4
            float[] r3 = androidx.compose.material3.SliderKt.access$stepsToTickFractions(r3)
            r1.tickFractions = r3
            r3 = 0
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r3)
            r1.totalWidth$delegate = r4
            r4 = 0
            androidx.compose.runtime.MutableFloatState r5 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r4)
            r1.trackHeight$delegate = r5
            androidx.compose.runtime.MutableFloatState r5 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r4)
            r1.thumbWidth$delegate = r5
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r5 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r5, r0, r5)
            r1.isDragging$delegate = r3
            androidx.compose.material3.SliderState$gestureEndAction$1 r3 = new androidx.compose.material3.SliderState$gestureEndAction$1
            r3.<init>(r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r1.gestureEndAction = r3
            float r2 = r1.scaleToOffset(r4, r4, r2)
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r2)
            r1.rawOffset$delegate = r2
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r4)
            r1.pressOffset$delegate = r2
            androidx.compose.material3.SliderState$dragScope$1 r2 = new androidx.compose.material3.SliderState$dragScope$1
            r2.<init>(r1)
            androidx.compose.foundation.gestures.DragScope r2 = (androidx.compose.foundation.gestures.DragScope) r2
            r1.dragScope = r2
            androidx.compose.foundation.MutatorMutex r2 = new androidx.compose.foundation.MutatorMutex
            r2.<init>()
            r1.scrollMutex = r2
            return
    }

    public /* synthetic */ SliderState(float r2, int r3, kotlin.jvm.functions.Function0 r4, kotlin.ranges.ClosedFloatingPointRange r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = 0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = 0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L1a
            r5 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r5 = kotlin.ranges.RangesKt.rangeTo(r0, r5)
        L1a:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.DragScope access$getDragScope$p(androidx.compose.material3.SliderState r0) {
            androidx.compose.foundation.gestures.DragScope r0 = r0.dragScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.MutatorMutex access$getScrollMutex$p(androidx.compose.material3.SliderState r0) {
            androidx.compose.foundation.MutatorMutex r0 = r0.scrollMutex
            return r0
    }

    public static final /* synthetic */ void access$setDragging(androidx.compose.material3.SliderState r0, boolean r1) {
            r0.setDragging(r1)
            return
    }

    private final float getPressOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.pressOffset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float getRawOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final int getTotalWidth() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.totalWidth$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final float getValueState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.valueState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float scaleToOffset(float r3, float r4, float r5) {
            r2 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r2.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r2.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r3 = androidx.compose.material3.SliderKt.access$scale(r0, r1, r5, r3, r4)
            return r3
    }

    private final float scaleToUserValue(float r3, float r4, float r5) {
            r2 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r2.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r2.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r3 = androidx.compose.material3.SliderKt.access$scale(r3, r4, r5, r0, r1)
            return r3
    }

    private final void setDragging(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDragging$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setPressOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.pressOffset$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setRawOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffset$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setTotalWidth(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.totalWidth$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setValueState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.valueState$delegate
            r0.setFloatValue(r2)
            return
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public void dispatchRawDelta(float r5) {
            r4 = this;
            int r0 = r4.getTotalWidth()
            float r0 = (float) r0
            float r1 = r4.getThumbWidth$material3_release()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = r0 - r1
            r1 = 0
            float r0 = java.lang.Math.max(r0, r1)
            float r3 = r4.getThumbWidth$material3_release()
            float r3 = r3 / r2
            float r2 = java.lang.Math.min(r3, r0)
            float r3 = r4.getRawOffset()
            float r3 = r3 + r5
            float r5 = r4.getPressOffset()
            float r3 = r3 + r5
            r4.setRawOffset(r3)
            r4.setPressOffset(r1)
            float r5 = r4.getRawOffset()
            float[] r1 = r4.tickFractions
            float r5 = androidx.compose.material3.SliderKt.access$snapValueToTick(r5, r1, r2, r0)
            float r5 = r4.scaleToUserValue(r2, r0, r5)
            float r0 = r4.getValue()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L42
            goto L53
        L42:
            kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r0 = r4.onValueChange
            if (r0 == 0) goto L50
            if (r0 == 0) goto L53
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r0.invoke(r5)
            goto L53
        L50:
            r4.setValue(r5)
        L53:
            return
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public java.lang.Object drag(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.DragScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.material3.SliderState$drag$2 r0 = new androidx.compose.material3.SliderState$drag$2
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final float getCoercedValueAsFraction$material3_release() {
            r5 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r5.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r5.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r2 = r5.getValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r3 = r5.valueRange
            java.lang.Comparable r3 = r3.getStart()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r4 = r5.valueRange
            java.lang.Comparable r4 = r4.getEndInclusive()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r2 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r4)
            float r0 = androidx.compose.material3.SliderKt.access$calcFraction(r0, r1, r2)
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getGestureEndAction$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.gestureEndAction
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> getOnValueChange$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r0 = r1.onValueChange
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnValueChangeFinished() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onValueChangeFinished
            return r0
    }

    public final int getSteps() {
            r1 = this;
            int r0 = r1.steps
            return r0
    }

    public final float getThumbWidth$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.thumbWidth$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float[] getTickFractions$material3_release() {
            r1 = this;
            float[] r0 = r1.tickFractions
            return r0
    }

    public final float getTrackHeight$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.trackHeight$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float getValue() {
            r1 = this;
            float r0 = r1.getValueState()
            return r0
    }

    public final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> getValueRange() {
            r1 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r1.valueRange
            return r0
    }

    public final boolean isDragging$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDragging$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isRtl$material3_release() {
            r1 = this;
            boolean r0 = r1.isRtl
            return r0
    }

    /* renamed from: onPress-k-4lQ0M$material3_release  reason: not valid java name */
    public final void m2205onPressk4lQ0M$material3_release(long r2) {
            r1 = this;
            boolean r0 = r1.isRtl
            if (r0 == 0) goto Lf
            int r0 = r1.getTotalWidth()
            float r0 = (float) r0
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r0 = r0 - r2
            goto L13
        Lf:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
        L13:
            float r2 = r1.getRawOffset()
            float r0 = r0 - r2
            r1.setPressOffset(r0)
            return
    }

    public final void setOnValueChange$material3_release(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1) {
            r0 = this;
            r0.onValueChange = r1
            return
    }

    public final void setOnValueChangeFinished(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onValueChangeFinished = r1
            return
    }

    public final void setRtl$material3_release(boolean r1) {
            r0 = this;
            r0.isRtl = r1
            return
    }

    public final void setThumbWidth$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.thumbWidth$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setTrackHeight$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.trackHeight$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setValue(float r4) {
            r3 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r3.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r3.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r4 = kotlin.ranges.RangesKt.coerceIn(r4, r0, r1)
            float[] r0 = r3.tickFractions
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r3.valueRange
            java.lang.Comparable r1 = r1.getStart()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2 = r3.valueRange
            java.lang.Comparable r2 = r2.getEndInclusive()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r4 = androidx.compose.material3.SliderKt.access$snapValueToTick(r4, r0, r1, r2)
            r3.setValueState(r4)
            return
    }

    public final void updateDimensions$material3_release(float r1, int r2) {
            r0 = this;
            r0.setTrackHeight$material3_release(r1)
            r0.setTotalWidth(r2)
            return
    }
}
