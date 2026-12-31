package androidx.compose.foundation.gestures.snapping;
/* compiled from: PagerSnapLayoutInfoProvider.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000\u001a8\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0000\u001a\u0017\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082\b\u001a\f\u0010\u0014\u001a\u00020\b*\u00020\u0003H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0003H\u0002\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0003H\u0002¨\u0006\u0018"}, d2 = {"SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "calculateFinalSnappingBound", "Lkotlin/Function3;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "dragGestureDelta", "isLtrDragging", "", "isScrollingForward", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerSnapLayoutInfoProviderKt {
    public static final androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider(androidx.compose.foundation.pager.PagerState r1, androidx.compose.foundation.pager.PagerSnapDistance r2, kotlin.jvm.functions.Function3<? super java.lang.Float, ? super java.lang.Float, ? super java.lang.Float, java.lang.Float> r3) {
            androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 r0 = new androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1
            r0.<init>(r1, r3, r2)
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r0 = (androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider) r0
            return r0
    }

    public static final /* synthetic */ float access$dragGestureDelta(androidx.compose.foundation.pager.PagerState r0) {
            float r0 = dragGestureDelta(r0)
            return r0
    }

    public static final /* synthetic */ boolean access$isScrollingForward(androidx.compose.foundation.pager.PagerState r0) {
            boolean r0 = isScrollingForward(r0)
            return r0
    }

    public static final float calculateFinalSnappingBound(androidx.compose.foundation.pager.PagerState r4, androidx.compose.ui.unit.LayoutDirection r5, float r6, float r7, float r8, float r9) {
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r4.getLayoutInfo()
            androidx.compose.foundation.gestures.Orientation r0 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L11
            boolean r5 = isScrollingForward(r4)
            goto L23
        L11:
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r5 != r0) goto L1a
            boolean r5 = isScrollingForward(r4)
            goto L23
        L1a:
            boolean r5 = isScrollingForward(r4)
            if (r5 != 0) goto L22
            r5 = 1
            goto L23
        L22:
            r5 = 0
        L23:
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r4.getLayoutInfo()
            int r0 = r0.getPageSize()
            r1 = 0
            if (r0 != 0) goto L30
            r2 = r1
            goto L36
        L30:
            float r2 = dragGestureDelta(r4)
            float r0 = (float) r0
            float r2 = r2 / r0
        L36:
            int r0 = (int) r2
            float r0 = (float) r0
            float r0 = r2 - r0
            androidx.compose.ui.unit.Density r3 = r4.getDensity$foundation_release()
            int r7 = androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(r3, r7)
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r3 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion
            int r3 = r3.m524getClosestItembbeMdSM()
            boolean r3 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m520equalsimpl0(r7, r3)
            if (r3 == 0) goto L79
            float r7 = java.lang.Math.abs(r0)
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 <= 0) goto L59
            if (r5 == 0) goto L95
            goto L85
        L59:
            float r6 = java.lang.Math.abs(r2)
            float r4 = r4.getPositionThresholdFraction$foundation_release()
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 < 0) goto L6c
            if (r5 == 0) goto L85
            goto L95
        L6c:
            float r4 = java.lang.Math.abs(r8)
            float r5 = java.lang.Math.abs(r9)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L85
            goto L95
        L79:
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion
            int r4 = r4.m525getNextItembbeMdSM()
            boolean r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m520equalsimpl0(r7, r4)
            if (r4 == 0) goto L87
        L85:
            r8 = r9
            goto L95
        L87:
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion
            int r4 = r4.m526getPreviousItembbeMdSM()
            boolean r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.m520equalsimpl0(r7, r4)
            if (r4 == 0) goto L94
            goto L95
        L94:
            r8 = r1
        L95:
            return r8
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    private static final float dragGestureDelta(androidx.compose.foundation.pager.PagerState r2) {
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r2.getLayoutInfo()
            androidx.compose.foundation.gestures.Orientation r0 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L15
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            goto L1d
        L15:
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
        L1d:
            return r2
    }

    private static final boolean isLtrDragging(androidx.compose.foundation.pager.PagerState r1) {
            float r1 = dragGestureDelta(r1)
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    private static final boolean isScrollingForward(androidx.compose.foundation.pager.PagerState r2) {
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r2.getLayoutInfo()
            boolean r0 = r0.getReverseLayout()
            boolean r1 = isLtrDragging(r2)
            if (r1 == 0) goto L10
            if (r0 != 0) goto L18
        L10:
            boolean r2 = isLtrDragging(r2)
            if (r2 != 0) goto L1a
            if (r0 != 0) goto L1a
        L18:
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
    }
}
