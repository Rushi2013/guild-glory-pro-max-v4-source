package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u000e\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0006H\u0002J\b\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H\u0002J\u000e\u00102\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,J \u00103\u001a\u00020+2\u0006\u00101\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u00105J\b\u00106\u001a\u00020+H\u0002J\f\u00107\u001a\u00020\u0006*\u00020\u0006H\u0002J\f\u00108\u001a\u00020\u0010*\u00020\u0006H\u0002J\f\u00109\u001a\u00020\u0010*\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0017\u001a\u00020\u0018X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u00020\u0018X\u0096\u000f¢\u0006\f\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\u000e\u0010!\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010$\u001a\u00020%X\u0096\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, d2 = {"Landroidx/compose/material3/AnalogTimePickerState;", "Landroidx/compose/material3/TimePickerState;", "state", "(Landroidx/compose/material3/TimePickerState;)V", "anim", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "clockFaceValues", "Landroidx/collection/IntList;", "getClockFaceValues", "()Landroidx/collection/IntList;", "currentAngle", "getCurrentAngle", "()F", "value", "", "hour", "getHour", "()I", "setHour", "(I)V", "hourAngle", "is24hour", "", "()Z", "set24hour", "(Z)V", "isAfternoon", "setAfternoon", "minute", "getMinute", "setMinute", "minuteAngle", "mutex", "Landroidx/compose/foundation/MutatorMutex;", "selection", "Landroidx/compose/material3/TimePickerSelectionMode;", "getSelection-yecRtBI", "setSelection-6_8s6DQ", "getState", "()Landroidx/compose/material3/TimePickerState;", "animateToCurrent", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endValueForAnimation", "new", "isUpdated", "offsetAngle", "angle", "onGestureEnd", "rotateTo", "animate", "(FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBaseStateMinute", "normalize", "toHour", "toMinute", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnalogTimePickerState implements androidx.compose.material3.TimePickerState {
    public static final int $stable = 8;
    private androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> anim;
    private float hourAngle;
    private float minuteAngle;
    private final androidx.compose.foundation.MutatorMutex mutex;
    private final androidx.compose.material3.TimePickerState state;

    static {
            return
    }

    public AnalogTimePickerState(androidx.compose.material3.TimePickerState r4) {
            r3 = this;
            r3.<init>()
            r3.state = r4
            int r0 = r4.getHour()
            int r0 = r0 % 12
            float r0 = (float) r0
            r1 = 1057360530(0x3f060a92, float:0.5235988)
            float r0 = r0 * r1
            r1 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r0 = r0 - r1
            r3.hourAngle = r0
            int r4 = r4.getMinute()
            float r4 = (float) r4
            r0 = 1037465424(0x3dd67750, float:0.10471976)
            float r4 = r4 * r0
            float r4 = r4 - r1
            r3.minuteAngle = r4
            float r4 = r3.hourAngle
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.compose.animation.core.Animatable r4 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r4, r2, r0, r1)
            r3.anim = r4
            androidx.compose.foundation.MutatorMutex r4 = new androidx.compose.foundation.MutatorMutex
            r4.<init>()
            r3.mutex = r4
            return
    }

    public static final /* synthetic */ float access$endValueForAnimation(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            float r0 = r0.endValueForAnimation(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnim$p(androidx.compose.material3.AnalogTimePickerState r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.anim
            return r0
    }

    public static final /* synthetic */ float access$getHourAngle$p(androidx.compose.material3.AnalogTimePickerState r0) {
            float r0 = r0.hourAngle
            return r0
    }

    public static final /* synthetic */ float access$getMinuteAngle$p(androidx.compose.material3.AnalogTimePickerState r0) {
            float r0 = r0.minuteAngle
            return r0
    }

    public static final /* synthetic */ float access$offsetAngle(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            float r0 = r0.offsetAngle(r1)
            return r0
    }

    public static final /* synthetic */ void access$setHourAngle$p(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            r0.hourAngle = r1
            return
    }

    public static final /* synthetic */ void access$setMinuteAngle$p(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            r0.minuteAngle = r1
            return
    }

    public static final /* synthetic */ int access$toHour(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            int r0 = r0.toHour(r1)
            return r0
    }

    public static final /* synthetic */ int access$toMinute(androidx.compose.material3.AnalogTimePickerState r0, float r1) {
            int r0 = r0.toMinute(r1)
            return r0
    }

    private final float endValueForAnimation(float r3) {
            r2 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r2.anim
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 - r3
        Ld:
            r3 = 1078530011(0x40490fdb, float:3.1415927)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r1 = 1086918619(0x40c90fdb, float:6.2831855)
            if (r3 <= 0) goto L19
            float r0 = r0 - r1
            goto Ld
        L19:
            r3 = -1068953637(0xffffffffc0490fdb, float:-3.1415927)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L22
            float r0 = r0 + r1
            goto L19
        L22:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3 = r2.anim
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = r3 - r0
            return r3
    }

    private final boolean isUpdated() {
            r3 = this;
            int r0 = r3.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2431getHouryecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            r1 = 0
            if (r0 == 0) goto L2c
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r3.anim
            java.lang.Object r0 = r0.getTargetValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r3.normalize(r0)
            float r2 = r3.hourAngle
            float r2 = r3.normalize(r2)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2c
            return r1
        L2c:
            int r0 = r3.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r2 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r2 = r2.m2432getMinuteyecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r2)
            if (r0 == 0) goto L57
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r3.anim
            java.lang.Object r0 = r0.getTargetValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r3.normalize(r0)
            float r2 = r3.minuteAngle
            float r2 = r3.normalize(r2)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L57
            return r1
        L57:
            r0 = 1
            return r0
    }

    private final float normalize(float r7) {
            r6 = this;
            double r0 = (double) r7
            r2 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            double r0 = r0 % r2
            r4 = 0
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 >= 0) goto Le
            double r0 = r0 + r2
        Le:
            float r7 = (float) r0
            return r7
    }

    private final float offsetAngle(float r2) {
            r1 = this;
            r0 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r2 = r2 + r0
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto Ld
            r0 = 1086918619(0x40c90fdb, float:6.2831855)
            float r2 = r2 + r0
        Ld:
            return r2
    }

    public static /* synthetic */ java.lang.Object rotateTo$default(androidx.compose.material3.AnalogTimePickerState r0, float r1, boolean r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.rotateTo(r1, r2, r3)
            return r0
    }

    private final int toHour(float r5) {
            r4 = this;
            r0 = 1048971922(0x3e860a92, float:0.2617994)
            double r0 = (double) r0
            r2 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r0 = r0 + r2
            double r2 = (double) r5
            double r2 = r2 + r0
            r5 = 1057360530(0x3f060a92, float:0.5235988)
            double r0 = (double) r5
            double r2 = r2 / r0
            int r5 = (int) r2
            int r5 = r5 % 12
            return r5
    }

    private final int toMinute(float r5) {
            r4 = this;
            r0 = 1029076816(0x3d567750, float:0.05235988)
            double r0 = (double) r0
            r2 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r0 = r0 + r2
            double r2 = (double) r5
            double r2 = r2 + r0
            r5 = 1037465424(0x3dd67750, float:0.10471976)
            double r0 = (double) r5
            double r2 = r2 / r0
            int r5 = (int) r2
            int r5 = r5 % 60
            return r5
    }

    private final void updateBaseStateMinute() {
            r6 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            androidx.compose.material3.TimePickerState r4 = r6.state     // Catch: java.lang.Throwable -> L21
            int r5 = r6.getMinute()     // Catch: java.lang.Throwable -> L21
            r4.setMinute(r5)     // Catch: java.lang.Throwable -> L21
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L21
            r0.restoreNonObservable(r1, r3, r2)
            return
        L21:
            r4 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r4
    }

    public final java.lang.Object animateToCurrent(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r5.isUpdated()
            if (r0 != 0) goto L9
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L9:
            int r0 = r5.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2431getHouryecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            if (r0 == 0) goto L20
            float r0 = r5.hourAngle
            float r0 = r5.endValueForAnimation(r0)
            goto L26
        L20:
            float r0 = r5.minuteAngle
            float r0 = r5.endValueForAnimation(r0)
        L26:
            androidx.compose.foundation.MutatorMutex r1 = r5.mutex
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.PreventUserInput
            androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2 r3 = new androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2
            r4 = 0
            r3.<init>(r5, r0, r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r6 = r1.mutate(r2, r3, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L3d
            return r6
        L3d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public final androidx.collection.IntList getClockFaceValues() {
            r2 = this;
            int r0 = r2.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2432getMinuteyecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            if (r0 == 0) goto L15
            androidx.collection.IntList r0 = androidx.compose.material3.TimePickerKt.access$getMinutes$p()
            goto L19
        L15:
            androidx.collection.IntList r0 = androidx.compose.material3.TimePickerKt.access$getHours$p()
        L19:
            return r0
    }

    public final float getCurrentAngle() {
            r1 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.anim
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public int getHour() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            int r0 = r0.getHour()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public int getMinute() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            int r0 = r0.getMinute()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    /* renamed from: getSelection-yecRtBI  reason: not valid java name */
    public int mo1438getSelectionyecRtBI() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            int r0 = r0.mo1438getSelectionyecRtBI()
            return r0
    }

    public final androidx.compose.material3.TimePickerState getState() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public boolean is24hour() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            boolean r0 = r0.is24hour()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public boolean isAfternoon() {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            boolean r0 = r0.isAfternoon()
            return r0
    }

    public final java.lang.Object onGestureEnd(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            int r0 = r5.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2431getHouryecRtBI()
            boolean r0 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r0, r1)
            if (r0 == 0) goto L13
            float r0 = r5.hourAngle
            goto L15
        L13:
            float r0 = r5.minuteAngle
        L15:
            float r0 = r5.endValueForAnimation(r0)
            androidx.compose.foundation.MutatorMutex r1 = r5.mutex
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.PreventUserInput
            androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2 r3 = new androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2
            r4 = 0
            r3.<init>(r5, r0, r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r6 = r1.mutate(r2, r3, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L30
            return r6
        L30:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public final java.lang.Object rotateTo(float r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r4 = this;
            androidx.compose.foundation.MutatorMutex r0 = r4.mutex
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput
            androidx.compose.material3.AnalogTimePickerState$rotateTo$2 r2 = new androidx.compose.material3.AnalogTimePickerState$rotateTo$2
            r3 = 0
            r2.<init>(r4, r5, r6, r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r5 = r0.mutate(r1, r2, r7)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L17
            return r5
        L17:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    @Override // androidx.compose.material3.TimePickerState
    public void set24hour(boolean r2) {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            r0.set24hour(r2)
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setAfternoon(boolean r2) {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            r0.setAfternoon(r2)
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setHour(int r4) {
            r3 = this;
            int r0 = r4 % 12
            float r0 = (float) r0
            r1 = 1057360530(0x3f060a92, float:0.5235988)
            float r0 = r0 * r1
            r1 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r0 = r0 - r1
            r3.hourAngle = r0
            androidx.compose.material3.TimePickerState r0 = r3.state
            r0.setHour(r4)
            int r4 = r3.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r0 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r0 = r0.m2431getHouryecRtBI()
            boolean r4 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r4, r0)
            if (r4 == 0) goto L2d
            float r4 = r3.hourAngle
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.compose.animation.core.Animatable r4 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r4, r2, r0, r1)
            r3.anim = r4
        L2d:
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setMinute(int r4) {
            r3 = this;
            r0 = 1037465424(0x3dd67750, float:0.10471976)
            float r1 = (float) r4
            float r1 = r1 * r0
            r0 = 1070141403(0x3fc90fdb, float:1.5707964)
            float r1 = r1 - r0
            r3.minuteAngle = r1
            androidx.compose.material3.TimePickerState r0 = r3.state
            r0.setMinute(r4)
            int r4 = r3.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r0 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r0 = r0.m2432getMinuteyecRtBI()
            boolean r4 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r4, r0)
            if (r4 == 0) goto L2b
            float r4 = r3.minuteAngle
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.compose.animation.core.Animatable r4 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r4, r2, r0, r1)
            r3.anim = r4
        L2b:
            r3.updateBaseStateMinute()
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    /* renamed from: setSelection-6_8s6DQ  reason: not valid java name */
    public void mo1439setSelection6_8s6DQ(int r2) {
            r1 = this;
            androidx.compose.material3.TimePickerState r0 = r1.state
            r0.mo1439setSelection6_8s6DQ(r2)
            return
    }
}
