package androidx.compose.ui.input.pointer.util;
/* compiled from: VelocityTracker.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0006J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010 \u001a\u00020\u0015R\"\u0010\u0003\u001a\u00020\u0004X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/input/pointer/util/VelocityTracker;", "", "()V", "currentPointerPositionAccumulator", "Landroidx/compose/ui/geometry/Offset;", "getCurrentPointerPositionAccumulator-F1C5BW0$ui_release", "()J", "setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release", "(J)V", "J", "lastMoveEventTimeStamp", "", "getLastMoveEventTimeStamp$ui_release", "setLastMoveEventTimeStamp$ui_release", "strategy", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "getStrategy$annotations", "xVelocityTracker", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D;", "yVelocityTracker", "addPosition", "", "timeMillis", "position", "addPosition-Uv8p0NA", "(JJ)V", "calculateVelocity", "Landroidx/compose/ui/unit/Velocity;", "calculateVelocity-9UxMQ8M", "maximumVelocity", "calculateVelocity-AH228Gc", "(J)J", "resetTracking", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VelocityTracker {
    public static final int $stable = 8;
    private long currentPointerPositionAccumulator;
    private long lastMoveEventTimeStamp;
    private final androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy strategy;
    private final androidx.compose.ui.input.pointer.util.VelocityTracker1D xVelocityTracker;
    private final androidx.compose.ui.input.pointer.util.VelocityTracker1D yVelocityTracker;

    static {
            return
    }

    public VelocityTracker() {
            r5 = this;
            r5.<init>()
            boolean r0 = androidx.compose.ui.input.pointer.util.VelocityTrackerKt.getVelocityTrackerStrategyUseImpulse()
            if (r0 == 0) goto Lc
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Impulse
            goto Le
        Lc:
            androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy r0 = androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy.Lsq2
        Le:
            r5.strategy = r0
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r1 = new androidx.compose.ui.input.pointer.util.VelocityTracker1D
            r2 = 0
            r3 = 1
            r4 = 0
            r1.<init>(r2, r0, r3, r4)
            r5.xVelocityTracker = r1
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r1 = new androidx.compose.ui.input.pointer.util.VelocityTracker1D
            r1.<init>(r2, r0, r3, r4)
            r5.yVelocityTracker = r1
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r5.currentPointerPositionAccumulator = r0
            return
    }

    private static /* synthetic */ void getStrategy$annotations() {
            return
    }

    /* renamed from: addPosition-Uv8p0NA  reason: not valid java name */
    public final void m5144addPositionUv8p0NA(long r3, long r5) {
            r2 = this;
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r0 = r2.xVelocityTracker
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            r0.addDataPoint(r3, r1)
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r0 = r2.yVelocityTracker
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            r0.addDataPoint(r3, r5)
            return
    }

    /* renamed from: calculateVelocity-9UxMQ8M  reason: not valid java name */
    public final long m5145calculateVelocity9UxMQ8M() {
            r2 = this;
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            long r0 = androidx.compose.ui.unit.VelocityKt.Velocity(r0, r0)
            long r0 = r2.m5146calculateVelocityAH228Gc(r0)
            return r0
    }

    /* renamed from: calculateVelocity-AH228Gc  reason: not valid java name */
    public final long m5146calculateVelocityAH228Gc(long r3) {
            r2 = this;
            float r0 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L13
            float r0 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 != 0) goto L2c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "maximumVelocity should be a positive value. You specified="
            r0.<init>(r1)
            java.lang.String r1 = androidx.compose.ui.unit.Velocity.m6543toStringimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L2c:
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r0 = r2.xVelocityTracker
            float r1 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
            float r0 = r0.calculateVelocity(r1)
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r1 = r2.yVelocityTracker
            float r3 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
            float r3 = r1.calculateVelocity(r3)
            long r3 = androidx.compose.ui.unit.VelocityKt.Velocity(r0, r3)
            return r3
    }

    /* renamed from: getCurrentPointerPositionAccumulator-F1C5BW0$ui_release  reason: not valid java name */
    public final long m5147getCurrentPointerPositionAccumulatorF1C5BW0$ui_release() {
            r2 = this;
            long r0 = r2.currentPointerPositionAccumulator
            return r0
    }

    public final long getLastMoveEventTimeStamp$ui_release() {
            r2 = this;
            long r0 = r2.lastMoveEventTimeStamp
            return r0
    }

    public final void resetTracking() {
            r2 = this;
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r0 = r2.xVelocityTracker
            r0.resetTracking()
            androidx.compose.ui.input.pointer.util.VelocityTracker1D r0 = r2.yVelocityTracker
            r0.resetTracking()
            r0 = 0
            r2.lastMoveEventTimeStamp = r0
            return
    }

    /* renamed from: setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release  reason: not valid java name */
    public final void m5148setCurrentPointerPositionAccumulatork4lQ0M$ui_release(long r1) {
            r0 = this;
            r0.currentPointerPositionAccumulator = r1
            return
    }

    public final void setLastMoveEventTimeStamp$ui_release(long r1) {
            r0 = this;
            r0.lastMoveEventTimeStamp = r1
            return
    }
}
