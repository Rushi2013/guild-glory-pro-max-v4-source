package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0014\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0002\u0010\fJ\u001d\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020+2\u0006\u0010g\u001a\u00020\u0003H\u0000¢\u0006\u0002\bhJ \u0010i\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0003H\u0002J*\u0010k\u001a\u00020>2\u0006\u00109\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u0010g\u001a\u00020>H\u0002ø\u0001\u0000¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\tH\u0000¢\u0006\u0002\boR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R+\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u0014\u0010 \u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0014\u0010\"\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R+\u0010%\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0017\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010\u0011R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\t0*X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R+\u0010.\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020+8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u00105\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010\u0017\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010\u0011R+\u00109\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u0017\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010\u0011R(\u0010=\u001a\u0010\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\t\u0018\u00010*X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010-\"\u0004\b@\u0010AR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER+\u0010F\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010\u0017\u001a\u0004\bG\u0010\u000f\"\u0004\bH\u0010\u0011R+\u0010J\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010\u0017\u001a\u0004\bK\u0010\u000f\"\u0004\bL\u0010\u0011R\u0014\u0010N\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010$R+\u0010P\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010\u0017\u001a\u0004\bQ\u0010\u000f\"\u0004\bR\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bT\u0010$R\u0014\u0010U\u001a\u00020VX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR+\u0010Y\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\bZ\u0010$\"\u0004\b[\u0010\\R+\u0010_\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010\u0017\u001a\u0004\b`\u0010\u000f\"\u0004\ba\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\bc\u0010d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006p"}, d2 = {"Landroidx/compose/material3/RangeSliderState;", "", "activeRangeStart", "", "activeRangeEnd", "steps", "", "onValueChangeFinished", "Lkotlin/Function0;", "", "valueRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "newVal", "getActiveRangeEnd", "()F", "setActiveRangeEnd", "(F)V", "<set-?>", "activeRangeEndState", "getActiveRangeEndState", "setActiveRangeEndState", "activeRangeEndState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "getActiveRangeStart", "setActiveRangeStart", "activeRangeStartState", "getActiveRangeStartState", "setActiveRangeStartState", "activeRangeStartState$delegate", "coercedActiveRangeEndAsFraction", "getCoercedActiveRangeEndAsFraction$material3_release", "coercedActiveRangeStartAsFraction", "getCoercedActiveRangeStartAsFraction$material3_release", "endSteps", "getEndSteps$material3_release", "()I", "endThumbWidth", "getEndThumbWidth$material3_release", "setEndThumbWidth$material3_release", "endThumbWidth$delegate", "gestureEndAction", "Lkotlin/Function1;", "", "getGestureEndAction$material3_release", "()Lkotlin/jvm/functions/Function1;", "isRtl", "isRtl$material3_release", "()Z", "setRtl$material3_release", "(Z)V", "isRtl$delegate", "Landroidx/compose/runtime/MutableState;", "maxPx", "getMaxPx", "setMaxPx", "maxPx$delegate", "minPx", "getMinPx", "setMinPx", "minPx$delegate", "onValueChange", "Landroidx/compose/material3/SliderRange;", "getOnValueChange$material3_release", "setOnValueChange$material3_release", "(Lkotlin/jvm/functions/Function1;)V", "getOnValueChangeFinished", "()Lkotlin/jvm/functions/Function0;", "setOnValueChangeFinished", "(Lkotlin/jvm/functions/Function0;)V", "rawOffsetEnd", "getRawOffsetEnd$material3_release", "setRawOffsetEnd$material3_release", "rawOffsetEnd$delegate", "rawOffsetStart", "getRawOffsetStart$material3_release", "setRawOffsetStart$material3_release", "rawOffsetStart$delegate", "startSteps", "getStartSteps$material3_release", "startThumbWidth", "getStartThumbWidth$material3_release", "setStartThumbWidth$material3_release", "startThumbWidth$delegate", "getSteps", "tickFractions", "", "getTickFractions$material3_release", "()[F", "totalWidth", "getTotalWidth$material3_release", "setTotalWidth$material3_release", "(I)V", "totalWidth$delegate", "Landroidx/compose/runtime/MutableIntState;", "trackHeight", "getTrackHeight$material3_release", "setTrackHeight$material3_release", "trackHeight$delegate", "getValueRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "onDrag", "isStart", "offset", "onDrag$material3_release", "scaleToOffset", "userValue", "scaleToUserValue", "scaleToUserValue-owVgs5E", "(FFJ)J", "updateMinMaxPx", "updateMinMaxPx$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RangeSliderState {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableFloatState activeRangeEndState$delegate;
    private final androidx.compose.runtime.MutableFloatState activeRangeStartState$delegate;
    private final androidx.compose.runtime.MutableFloatState endThumbWidth$delegate;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> gestureEndAction;
    private final androidx.compose.runtime.MutableState isRtl$delegate;
    private final androidx.compose.runtime.MutableFloatState maxPx$delegate;
    private final androidx.compose.runtime.MutableFloatState minPx$delegate;
    private kotlin.jvm.functions.Function1<? super androidx.compose.material3.SliderRange, kotlin.Unit> onValueChange;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onValueChangeFinished;
    private final androidx.compose.runtime.MutableFloatState rawOffsetEnd$delegate;
    private final androidx.compose.runtime.MutableFloatState rawOffsetStart$delegate;
    private final androidx.compose.runtime.MutableFloatState startThumbWidth$delegate;
    private final int steps;
    private final float[] tickFractions;
    private final androidx.compose.runtime.MutableIntState totalWidth$delegate;
    private final androidx.compose.runtime.MutableFloatState trackHeight$delegate;
    private final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> valueRange;

    static {
            return
    }

    public RangeSliderState() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public RangeSliderState(float r1, float r2, int r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r5) {
            r0 = this;
            r0.<init>()
            r0.steps = r3
            r0.onValueChangeFinished = r4
            r0.valueRange = r5
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.activeRangeStartState$delegate = r1
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r2)
            r0.activeRangeEndState$delegate = r1
            float[] r1 = androidx.compose.material3.SliderKt.access$stepsToTickFractions(r3)
            r0.tickFractions = r1
            r1 = 0
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.trackHeight$delegate = r2
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.startThumbWidth$delegate = r2
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.endThumbWidth$delegate = r2
            r2 = 0
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r2)
            r0.totalWidth$delegate = r3
            androidx.compose.runtime.MutableFloatState r3 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.rawOffsetStart$delegate = r3
            androidx.compose.runtime.MutableFloatState r3 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.rawOffsetEnd$delegate = r3
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 0
            r4 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r4, r3)
            r0.isRtl$delegate = r2
            androidx.compose.material3.RangeSliderState$gestureEndAction$1 r2 = new androidx.compose.material3.RangeSliderState$gestureEndAction$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.gestureEndAction = r2
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.maxPx$delegate = r2
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.minPx$delegate = r1
            return
    }

    public /* synthetic */ RangeSliderState(float r6, float r7, int r8, kotlin.jvm.functions.Function0 r9, kotlin.ranges.ClosedFloatingPointRange r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r5 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L7
            r12 = r0
            goto L8
        L7:
            r12 = r6
        L8:
            r6 = r11 & 2
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r7
        L11:
            r6 = r11 & 4
            if (r6 == 0) goto L16
            r8 = 0
        L16:
            r3 = r8
            r6 = r11 & 8
            if (r6 == 0) goto L1c
            r9 = 0
        L1c:
            r4 = r9
            r6 = r11 & 16
            if (r6 == 0) goto L25
            kotlin.ranges.ClosedFloatingPointRange r10 = kotlin.ranges.RangesKt.rangeTo(r0, r1)
        L25:
            r11 = r10
            r6 = r5
            r7 = r12
            r8 = r2
            r9 = r3
            r10 = r4
            r6.<init>(r7, r8, r9, r10, r11)
            return
    }

    private final float getActiveRangeEndState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.activeRangeEndState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float getActiveRangeStartState() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.activeRangeStartState$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float getMaxPx() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maxPx$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float getMinPx() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.minPx$delegate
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

    /* renamed from: scaleToUserValue-owVgs5E  reason: not valid java name */
    private final long m2075scaleToUserValueowVgs5E(float r8, float r9, long r10) {
            r7 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r7.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r5 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r7.valueRange
            java.lang.Comparable r0 = r0.getEndInclusive()
            java.lang.Number r0 = (java.lang.Number) r0
            float r6 = r0.floatValue()
            r1 = r8
            r2 = r9
            r3 = r10
            long r8 = androidx.compose.material3.SliderKt.m2183access$scaleziovWd0(r1, r2, r3, r5, r6)
            return r8
    }

    private final void setActiveRangeEndState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.activeRangeEndState$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setActiveRangeStartState(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.activeRangeStartState$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setMaxPx(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maxPx$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setMinPx(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.minPx$delegate
            r0.setFloatValue(r2)
            return
    }

    public final float getActiveRangeEnd() {
            r1 = this;
            float r0 = r1.getActiveRangeEndState()
            return r0
    }

    public final float getActiveRangeStart() {
            r1 = this;
            float r0 = r1.getActiveRangeStartState()
            return r0
    }

    public final float getCoercedActiveRangeEndAsFraction$material3_release() {
            r3 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r3.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r3.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r2 = r3.getActiveRangeEnd()
            float r0 = androidx.compose.material3.SliderKt.access$calcFraction(r0, r1, r2)
            return r0
    }

    public final float getCoercedActiveRangeStartAsFraction$material3_release() {
            r3 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r3.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r3.valueRange
            java.lang.Comparable r1 = r1.getEndInclusive()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r2 = r3.getActiveRangeStart()
            float r0 = androidx.compose.material3.SliderKt.access$calcFraction(r0, r1, r2)
            return r0
    }

    public final int getEndSteps$material3_release() {
            r3 = this;
            int r0 = r3.steps
            float r0 = (float) r0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r2 = r3.getCoercedActiveRangeStartAsFraction$material3_release()
            float r1 = r1 - r2
            float r0 = r0 * r1
            double r0 = (double) r0
            double r0 = java.lang.Math.floor(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            return r0
    }

    public final float getEndThumbWidth$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.endThumbWidth$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getGestureEndAction$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r1.gestureEndAction
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.material3.SliderRange, kotlin.Unit> getOnValueChange$material3_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.material3.SliderRange, kotlin.Unit> r0 = r1.onValueChange
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnValueChangeFinished() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onValueChangeFinished
            return r0
    }

    public final float getRawOffsetEnd$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffsetEnd$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float getRawOffsetStart$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffsetStart$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final int getStartSteps$material3_release() {
            r2 = this;
            int r0 = r2.steps
            float r0 = (float) r0
            float r1 = r2.getCoercedActiveRangeEndAsFraction$material3_release()
            float r0 = r0 * r1
            double r0 = (double) r0
            double r0 = java.lang.Math.floor(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            return r0
    }

    public final float getStartThumbWidth$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.startThumbWidth$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final int getSteps() {
            r1 = this;
            int r0 = r1.steps
            return r0
    }

    public final float[] getTickFractions$material3_release() {
            r1 = this;
            float[] r0 = r1.tickFractions
            return r0
    }

    public final int getTotalWidth$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.totalWidth$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final float getTrackHeight$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.trackHeight$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> getValueRange() {
            r1 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r1.valueRange
            return r0
    }

    public final boolean isRtl$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRtl$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void onDrag$material3_release(boolean r4, float r5) {
            r3 = this;
            if (r4 == 0) goto L40
            float r4 = r3.getRawOffsetStart$material3_release()
            float r4 = r4 + r5
            r3.setRawOffsetStart$material3_release(r4)
            float r4 = r3.getMinPx()
            float r5 = r3.getMaxPx()
            float r0 = r3.getActiveRangeEnd()
            float r4 = r3.scaleToOffset(r4, r5, r0)
            r3.setRawOffsetEnd$material3_release(r4)
            float r4 = r3.getRawOffsetEnd$material3_release()
            float r5 = r3.getRawOffsetStart$material3_release()
            float r0 = r3.getMinPx()
            float r5 = kotlin.ranges.RangesKt.coerceIn(r5, r0, r4)
            float[] r0 = r3.tickFractions
            float r1 = r3.getMinPx()
            float r2 = r3.getMaxPx()
            float r5 = androidx.compose.material3.SliderKt.access$snapValueToTick(r5, r0, r1, r2)
            long r4 = androidx.compose.material3.SliderKt.SliderRange(r5, r4)
            goto L7d
        L40:
            float r4 = r3.getRawOffsetEnd$material3_release()
            float r4 = r4 + r5
            r3.setRawOffsetEnd$material3_release(r4)
            float r4 = r3.getMinPx()
            float r5 = r3.getMaxPx()
            float r0 = r3.getActiveRangeStart()
            float r4 = r3.scaleToOffset(r4, r5, r0)
            r3.setRawOffsetStart$material3_release(r4)
            float r4 = r3.getRawOffsetStart$material3_release()
            float r5 = r3.getRawOffsetEnd$material3_release()
            float r0 = r3.getMaxPx()
            float r5 = kotlin.ranges.RangesKt.coerceIn(r5, r4, r0)
            float[] r0 = r3.tickFractions
            float r1 = r3.getMinPx()
            float r2 = r3.getMaxPx()
            float r5 = androidx.compose.material3.SliderKt.access$snapValueToTick(r5, r0, r1, r2)
            long r4 = androidx.compose.material3.SliderKt.SliderRange(r4, r5)
        L7d:
            float r0 = r3.getMinPx()
            float r1 = r3.getMaxPx()
            long r4 = r3.m2075scaleToUserValueowVgs5E(r0, r1, r4)
            float r0 = r3.getActiveRangeStart()
            float r1 = r3.getActiveRangeEnd()
            long r0 = androidx.compose.material3.SliderKt.SliderRange(r0, r1)
            boolean r0 = androidx.compose.material3.SliderRange.m2197equalsimpl0(r4, r0)
            if (r0 != 0) goto Lb7
            kotlin.jvm.functions.Function1<? super androidx.compose.material3.SliderRange, kotlin.Unit> r0 = r3.onValueChange
            if (r0 == 0) goto La9
            if (r0 == 0) goto Lb7
            androidx.compose.material3.SliderRange r4 = androidx.compose.material3.SliderRange.m2194boximpl(r4)
            r0.invoke(r4)
            goto Lb7
        La9:
            float r0 = androidx.compose.material3.SliderRange.m2199getStartimpl(r4)
            r3.setActiveRangeStart(r0)
            float r4 = androidx.compose.material3.SliderRange.m2198getEndInclusiveimpl(r4)
            r3.setActiveRangeEnd(r4)
        Lb7:
            return
    }

    public final void setActiveRangeEnd(float r4) {
            r3 = this;
            float r0 = r3.getActiveRangeStart()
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
            r3.setActiveRangeEndState(r4)
            return
    }

    public final void setActiveRangeStart(float r4) {
            r3 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r3.valueRange
            java.lang.Comparable r0 = r0.getStart()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r3.getActiveRangeEnd()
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
            r3.setActiveRangeStartState(r4)
            return
    }

    public final void setEndThumbWidth$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.endThumbWidth$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setOnValueChange$material3_release(kotlin.jvm.functions.Function1<? super androidx.compose.material3.SliderRange, kotlin.Unit> r1) {
            r0 = this;
            r0.onValueChange = r1
            return
    }

    public final void setOnValueChangeFinished(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onValueChangeFinished = r1
            return
    }

    public final void setRawOffsetEnd$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffsetEnd$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setRawOffsetStart$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.rawOffsetStart$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setRtl$material3_release(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isRtl$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setStartThumbWidth$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.startThumbWidth$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setTotalWidth$material3_release(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.totalWidth$delegate
            r0.setIntValue(r2)
            return
    }

    public final void setTrackHeight$material3_release(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.trackHeight$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void updateMinMaxPx$material3_release() {
            r3 = this;
            int r0 = r3.getTotalWidth$material3_release()
            float r0 = (float) r0
            float r1 = r3.getEndThumbWidth$material3_release()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = r0 - r1
            r1 = 0
            float r0 = java.lang.Math.max(r0, r1)
            float r1 = r3.getStartThumbWidth$material3_release()
            float r1 = r1 / r2
            float r1 = java.lang.Math.min(r1, r0)
            float r2 = r3.getMinPx()
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L2c
            float r2 = r3.getMaxPx()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L2c
            goto L58
        L2c:
            r3.setMinPx(r1)
            r3.setMaxPx(r0)
            float r0 = r3.getMinPx()
            float r1 = r3.getMaxPx()
            float r2 = r3.getActiveRangeStart()
            float r0 = r3.scaleToOffset(r0, r1, r2)
            r3.setRawOffsetStart$material3_release(r0)
            float r0 = r3.getMinPx()
            float r1 = r3.getMaxPx()
            float r2 = r3.getActiveRangeEnd()
            float r0 = r3.scaleToOffset(r0, r1, r2)
            r3.setRawOffsetEnd$material3_release(r0)
        L58:
            return
    }
}
