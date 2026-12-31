package androidx.compose.foundation.gestures;
/* compiled from: DragGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J#\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u000e*\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u000e*\u00020\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/gestures/TouchSlopDetector;", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/foundation/gestures/Orientation;)V", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "totalPositionChange", "Landroidx/compose/ui/geometry/Offset;", "J", "addPointerInputChange", "dragEvent", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "touchSlop", "", "addPointerInputChange-GcwITfU", "calculatePostSlopOffset", "calculatePostSlopOffset-tuRUvjQ", "(F)J", "reset", "", "crossAxis", "crossAxis-k-4lQ0M", "(J)F", "mainAxis", "mainAxis-k-4lQ0M", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TouchSlopDetector {
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private long totalPositionChange;

    public TouchSlopDetector() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public TouchSlopDetector(androidx.compose.foundation.gestures.Orientation r3) {
            r2 = this;
            r2.<init>()
            r2.orientation = r3
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r3.m3615getZeroF1C5BW0()
            r2.totalPositionChange = r0
            return
    }

    public /* synthetic */ TouchSlopDetector(androidx.compose.foundation.gestures.Orientation r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    /* renamed from: calculatePostSlopOffset-tuRUvjQ  reason: not valid java name */
    private final long m503calculatePostSlopOffsettuRUvjQ(float r5) {
            r4 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r4.orientation
            if (r0 != 0) goto L19
            long r0 = r4.totalPositionChange
            float r2 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r0)
            long r0 = androidx.compose.ui.geometry.Offset.m3594divtuRUvjQ(r0, r2)
            long r0 = androidx.compose.ui.geometry.Offset.m3606timestuRUvjQ(r0, r5)
            long r2 = r4.totalPositionChange
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r2, r0)
            goto L40
        L19:
            long r0 = r4.totalPositionChange
            float r0 = r4.m506mainAxisk4lQ0M(r0)
            long r1 = r4.totalPositionChange
            float r1 = r4.m506mainAxisk4lQ0M(r1)
            float r1 = java.lang.Math.signum(r1)
            float r1 = r1 * r5
            float r0 = r0 - r1
            long r1 = r4.totalPositionChange
            float r5 = r4.m505crossAxisk4lQ0M(r1)
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r1 != r2) goto L3c
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r5)
            goto L40
        L3c:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r5, r0)
        L40:
            return r0
    }

    /* renamed from: addPointerInputChange-GcwITfU  reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m504addPointerInputChangeGcwITfU(androidx.compose.ui.input.pointer.PointerInputChange r5, float r6) {
            r4 = this;
            long r0 = r5.m5046getPositionF1C5BW0()
            long r2 = r5.m5047getPreviousPositionF1C5BW0()
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r0, r2)
            long r2 = r4.totalPositionChange
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r2, r0)
            r4.totalPositionChange = r0
            androidx.compose.foundation.gestures.Orientation r5 = r4.orientation
            if (r5 != 0) goto L1d
            float r5 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r0)
            goto L25
        L1d:
            float r5 = r4.m506mainAxisk4lQ0M(r0)
            float r5 = java.lang.Math.abs(r5)
        L25:
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 < 0) goto L32
            long r5 = r4.m503calculatePostSlopOffsettuRUvjQ(r6)
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r5)
            goto L33
        L32:
            r5 = 0
        L33:
            return r5
    }

    /* renamed from: crossAxis-k-4lQ0M  reason: not valid java name */
    public final float m505crossAxisk4lQ0M(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
        Lf:
            return r3
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    /* renamed from: mainAxis-k-4lQ0M  reason: not valid java name */
    public final float m506mainAxisk4lQ0M(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
        Lf:
            return r3
    }

    public final void reset() {
            r2 = this;
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r2.totalPositionChange = r0
            return
    }
}
