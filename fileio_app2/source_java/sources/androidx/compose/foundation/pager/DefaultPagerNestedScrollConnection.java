package androidx.compose.foundation.pager;
/* compiled from: Pager.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J#\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u00020\f*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Landroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "state", "Landroidx/compose/foundation/pager/PagerState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;)V", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "consumeOnOrientation", "consumeOnOrientation-QWom1Mo", "(JLandroidx/compose/foundation/gestures/Orientation;)J", "mainAxis", "", "mainAxis-k-4lQ0M", "(J)F", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultPagerNestedScrollConnection implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final androidx.compose.foundation.pager.PagerState state;

    public DefaultPagerNestedScrollConnection(androidx.compose.foundation.pager.PagerState r1, androidx.compose.foundation.gestures.Orientation r2) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.orientation = r2
            return
    }

    /* renamed from: mainAxis-k-4lQ0M  reason: not valid java name */
    private final float m912mainAxisk4lQ0M(long r3) {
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

    /* renamed from: consumeOnOrientation-QWom1Mo  reason: not valid java name */
    public final long m913consumeOnOrientationQWom1Mo(long r8, androidx.compose.foundation.gestures.Orientation r10) {
            r7 = this;
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r10 != r0) goto Le
            r5 = 2
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            long r8 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r1, r3, r4, r5, r6)
            goto L17
        Le:
            r4 = 1
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r8
            long r8 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r0, r2, r3, r4, r5)
        L17:
            return r8
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final androidx.compose.foundation.pager.PagerState getState() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo482onPostFlingRZ2iAVY(long r1, long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r5) {
            r0 = this;
            androidx.compose.foundation.gestures.Orientation r1 = r0.orientation
            long r1 = r0.m913consumeOnOrientationQWom1Mo(r3, r1)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r1, long r3, int r5) {
            r0 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r1 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r1 = r1.m4940getSideEffectWNlRxjI()
            boolean r1 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r5, r1)
            if (r1 == 0) goto L1e
            float r1 = r0.m912mainAxisk4lQ0M(r3)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L16
            goto L1e
        L16:
            java.util.concurrent.CancellationException r1 = new java.util.concurrent.CancellationException
            java.lang.String r2 = "Scroll cancelled"
            r1.<init>(r2)
            throw r1
        L1e:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            return r1
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo757onPreScrollOzD1aCk(long r6, int r8) {
            r5 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r0 = r0.m4941getUserInputWNlRxjI()
            boolean r8 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r8, r0)
            if (r8 == 0) goto L96
            androidx.compose.foundation.pager.PagerState r8 = r5.state
            float r8 = r8.getCurrentPageOffsetFraction()
            float r8 = java.lang.Math.abs(r8)
            double r0 = (double) r8
            r2 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 <= 0) goto L96
            androidx.compose.foundation.pager.PagerState r8 = r5.state
            float r8 = r8.getCurrentPageOffsetFraction()
            androidx.compose.foundation.pager.PagerState r0 = r5.state
            int r0 = r0.getPageSize$foundation_release()
            float r0 = (float) r0
            float r8 = r8 * r0
            androidx.compose.foundation.pager.PagerState r0 = r5.state
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r0.getLayoutInfo()
            int r0 = r0.getPageSize()
            androidx.compose.foundation.pager.PagerState r1 = r5.state
            androidx.compose.foundation.pager.PagerLayoutInfo r1 = r1.getLayoutInfo()
            int r1 = r1.getPageSpacing()
            int r0 = r0 + r1
            float r0 = (float) r0
            androidx.compose.foundation.pager.PagerState r1 = r5.state
            float r1 = r1.getCurrentPageOffsetFraction()
            float r1 = java.lang.Math.signum(r1)
            float r1 = -r1
            float r0 = r0 * r1
            float r0 = r0 + r8
            androidx.compose.foundation.pager.PagerState r1 = r5.state
            float r1 = r1.getCurrentPageOffsetFraction()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L5f
            r4 = r0
            r0 = r8
            r8 = r4
        L5f:
            androidx.compose.foundation.gestures.Orientation r1 = r5.orientation
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r1 != r2) goto L6a
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            goto L6e
        L6a:
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
        L6e:
            float r8 = kotlin.ranges.RangesKt.coerceIn(r1, r8, r0)
            androidx.compose.foundation.pager.PagerState r0 = r5.state
            float r8 = -r8
            float r8 = r0.dispatchRawDelta(r8)
            float r8 = -r8
            androidx.compose.foundation.gestures.Orientation r0 = r5.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L82
            r0 = r8
            goto L86
        L82:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
        L86:
            androidx.compose.foundation.gestures.Orientation r1 = r5.orientation
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r1 != r2) goto L8d
            goto L91
        L8d:
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
        L91:
            long r6 = androidx.compose.ui.geometry.Offset.m3592copydBAh8RU(r6, r0, r8)
            goto L9c
        L96:
            androidx.compose.ui.geometry.Offset$Companion r6 = androidx.compose.ui.geometry.Offset.Companion
            long r6 = r6.m3615getZeroF1C5BW0()
        L9c:
            return r6
    }
}
