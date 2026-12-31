package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(d1 = {"\u0000m\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\r\u001a(\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0003\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0015H\u0082\b\u001a/\u0010\u001a\u001a\u00020\u00102\b\b\u0002\u0010\u001b\u001a\u00020\n2\b\b\u0003\u0010\u001c\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0007¢\u0006\u0002\u0010\u001d\u001aO\u0010\u001e\u001a\u00020\u0017*\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130#2\u001d\u0010$\u001a\u0019\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170%¢\u0006\u0002\b'H\u0082@¢\u0006\u0002\u0010(\u001a\u0012\u0010)\u001a\u00020\u0017*\u00020\u0010H\u0080@¢\u0006\u0002\u0010*\u001a\u0012\u0010+\u001a\u00020\u0017*\u00020\u0010H\u0080@¢\u0006\u0002\u0010*\u001a\u0014\u0010,\u001a\u00020-*\u00020.2\u0006\u0010\u0014\u001a\u00020\nH\u0000\u001a\u0014\u0010/\u001a\u00020-*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\nH\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\nX\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u00060"}, d2 = {"DefaultPositionThreshold", "Landroidx/compose/ui/unit/Dp;", "getDefaultPositionThreshold", "()F", "F", "EmptyLayoutInfo", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "getEmptyLayoutInfo", "()Landroidx/compose/foundation/pager/PagerMeasureResult;", "MaxPagesForAnimateScroll", "", "PagesToPrefetch", "UnitDensity", "androidx/compose/foundation/pager/PagerStateKt$UnitDensity$1", "Landroidx/compose/foundation/pager/PagerStateKt$UnitDensity$1;", "PagerState", "Landroidx/compose/foundation/pager/PagerState;", "currentPage", "currentPageOffsetFraction", "", "pageCount", "Lkotlin/Function0;", "debugLog", "", "generateMsg", "", "rememberPagerState", "initialPage", "initialPageOffsetFraction", "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/pager/PagerState;", "animateScrollToPage", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "targetPage", "targetPageOffsetToSnappedPosition", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "updateTargetPage", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToNextPage", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToPreviousPage", "calculateNewMaxScrollOffset", "", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "calculateNewMinScrollOffset", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerStateKt {
    private static final float DefaultPositionThreshold = 0.0f;
    private static final androidx.compose.foundation.pager.PagerMeasureResult EmptyLayoutInfo = null;
    private static final int MaxPagesForAnimateScroll = 3;
    public static final int PagesToPrefetch = 1;
    private static final androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1 UnitDensity = null;

    static {
            r0 = 56
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.pager.PagerStateKt.DefaultPositionThreshold = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            androidx.compose.foundation.gestures.Orientation r6 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.foundation.gestures.snapping.SnapPosition$Start r0 = androidx.compose.foundation.gestures.snapping.SnapPosition.Start.INSTANCE
            androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1 r3 = new androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1
            r3.<init>()
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r21 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            androidx.compose.foundation.pager.PagerMeasureResult r24 = new androidx.compose.foundation.pager.PagerMeasureResult
            r1 = r24
            r16 = r0
            androidx.compose.foundation.gestures.snapping.SnapPosition r16 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r16
            r17 = r3
            androidx.compose.ui.layout.MeasureResult r17 = (androidx.compose.ui.layout.MeasureResult) r17
            r22 = 393216(0x60000, float:5.51013E-40)
            r23 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            androidx.compose.foundation.pager.PagerStateKt.EmptyLayoutInfo = r24
            androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1 r0 = new androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1
            r0.<init>()
            androidx.compose.foundation.pager.PagerStateKt.UnitDensity = r0
            return
    }

    public static final androidx.compose.foundation.pager.PagerState PagerState(int r1, float r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            androidx.compose.foundation.pager.DefaultPagerState r0 = new androidx.compose.foundation.pager.DefaultPagerState
            r0.<init>(r1, r2, r3)
            androidx.compose.foundation.pager.PagerState r0 = (androidx.compose.foundation.pager.PagerState) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.pager.PagerState PagerState$default(int r0, float r1, kotlin.jvm.functions.Function0 r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r0 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r1 = 0
        La:
            androidx.compose.foundation.pager.PagerState r0 = PagerState(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$animateScrollToPage(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r0, int r1, float r2, androidx.compose.animation.core.AnimationSpec r3, kotlin.jvm.functions.Function2 r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = animateScrollToPage(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ long access$calculateNewMinScrollOffset(androidx.compose.foundation.pager.PagerMeasureResult r0, int r1) {
            long r0 = calculateNewMinScrollOffset(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1 access$getUnitDensity$p() {
            androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1 r0 = androidx.compose.foundation.pager.PagerStateKt.UnitDensity
            return r0
    }

    private static final java.lang.Object animateScrollToPage(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r8, int r9, float r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super java.lang.Integer, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2 r7 = new androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2
            r6 = 0
            r0 = r7
            r1 = r12
            r2 = r9
            r3 = r8
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r8.scroll(r7, r13)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final java.lang.Object animateToNextPage(androidx.compose.foundation.pager.PagerState r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            int r0 = r8.getCurrentPage()
            int r0 = r0 + 1
            int r1 = r8.getPageCount()
            if (r0 >= r1) goto L26
            int r0 = r8.getCurrentPage()
            int r2 = r0 + 1
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r5 = r9
            java.lang.Object r8 = androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L23
            return r8
        L23:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L26:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final java.lang.Object animateToPreviousPage(androidx.compose.foundation.pager.PagerState r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            int r0 = r8.getCurrentPage()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L22
            int r0 = r8.getCurrentPage()
            int r2 = r0 + (-1)
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r5 = r9
            java.lang.Object r8 = androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L1f
            return r8
        L1f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L22:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public static final long calculateNewMaxScrollOffset(androidx.compose.foundation.pager.PagerLayoutInfo r10, int r11) {
            int r0 = r10.getPageSpacing()
            int r1 = r10.getPageSize()
            int r0 = r0 + r1
            long r1 = (long) r11
            long r3 = (long) r0
            long r1 = r1 * r3
            int r0 = r10.getBeforeContentPadding()
            long r3 = (long) r0
            long r1 = r1 + r3
            int r0 = r10.getAfterContentPadding()
            long r3 = (long) r0
            long r1 = r1 + r3
            androidx.compose.foundation.gestures.Orientation r0 = r10.getOrientation()
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r3) goto L29
            long r3 = r10.mo920getViewportSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            goto L31
        L29:
            long r3 = r10.mo920getViewportSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
        L31:
            androidx.compose.foundation.gestures.snapping.SnapPosition r3 = r10.getSnapPosition()
            int r5 = r10.getPageSize()
            int r8 = r11 + (-1)
            int r6 = r10.getBeforeContentPadding()
            int r7 = r10.getAfterContentPadding()
            r4 = r0
            r9 = r11
            int r10 = r3.position(r4, r5, r6, r7, r8, r9)
            r11 = 0
            int r10 = kotlin.ranges.RangesKt.coerceIn(r10, r11, r0)
            int r0 = r0 - r10
            long r10 = (long) r0
            long r1 = r1 - r10
            r10 = 0
            long r10 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r10)
            return r10
    }

    private static final long calculateNewMinScrollOffset(androidx.compose.foundation.pager.PagerMeasureResult r8, int r9) {
            androidx.compose.foundation.gestures.Orientation r0 = r8.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L11
            long r0 = r8.mo920getViewportSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            goto L19
        L11:
            long r0 = r8.mo920getViewportSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
        L19:
            androidx.compose.foundation.gestures.snapping.SnapPosition r1 = r8.getSnapPosition()
            int r3 = r8.getPageSize()
            int r4 = r8.getBeforeContentPadding()
            int r5 = r8.getAfterContentPadding()
            r6 = 0
            r2 = r0
            r7 = r9
            int r8 = r1.position(r2, r3, r4, r5, r6, r7)
            r9 = 0
            int r8 = kotlin.ranges.RangesKt.coerceIn(r8, r9, r0)
            long r8 = (long) r8
            return r8
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    public static final float getDefaultPositionThreshold() {
            float r0 = androidx.compose.foundation.pager.PagerStateKt.DefaultPositionThreshold
            return r0
    }

    public static final androidx.compose.foundation.pager.PagerMeasureResult getEmptyLayoutInfo() {
            androidx.compose.foundation.pager.PagerMeasureResult r0 = androidx.compose.foundation.pager.PagerStateKt.EmptyLayoutInfo
            return r0
    }

    public static final androidx.compose.foundation.pager.PagerState rememberPagerState(int r10, float r11, kotlin.jvm.functions.Function0<java.lang.Integer> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rememberPagerState)*87@3977L130,87@3927L180:PagerState.kt#g6yjnt"
            r1 = -1210768637(0xffffffffb7d52303, float:-2.5407882E-5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            r2 = 0
            if (r0 == 0) goto Le
            r10 = r2
        Le:
            r15 = r15 & 2
            if (r15 == 0) goto L13
            r11 = 0
        L13:
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L1f
            r15 = -1
            java.lang.String r0 = "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r0)
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            androidx.compose.foundation.pager.DefaultPagerState$Companion r15 = androidx.compose.foundation.pager.DefaultPagerState.Companion
            androidx.compose.runtime.saveable.Saver r4 = r15.getSaver()
            r15 = 17132194(0x1056aa2, float:2.4504747E-38)
            java.lang.String r0 = "CC(remember):PagerState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r15, r0)
            r15 = r14 & 14
            r15 = r15 ^ 6
            r0 = 4
            r1 = 1
            if (r15 <= r0) goto L3d
            boolean r15 = r13.changed(r10)
            if (r15 != 0) goto L41
        L3d:
            r15 = r14 & 6
            if (r15 != r0) goto L43
        L41:
            r15 = r1
            goto L44
        L43:
            r15 = r2
        L44:
            r0 = r14 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r5 = 32
            if (r0 <= r5) goto L52
            boolean r0 = r13.changed(r11)
            if (r0 != 0) goto L56
        L52:
            r0 = r14 & 48
            if (r0 != r5) goto L58
        L56:
            r0 = r1
            goto L59
        L58:
            r0 = r2
        L59:
            r15 = r15 | r0
            r0 = r14 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r0 <= r5) goto L68
            boolean r0 = r13.changed(r12)
            if (r0 != 0) goto L6c
        L68:
            r14 = r14 & 384(0x180, float:5.38E-43)
            if (r14 != r5) goto L6d
        L6c:
            r2 = r1
        L6d:
            r14 = r15 | r2
            java.lang.Object r15 = r13.rememberedValue()
            if (r14 != 0) goto L7d
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r15 != r14) goto L88
        L7d:
            androidx.compose.foundation.pager.PagerStateKt$rememberPagerState$1$1 r14 = new androidx.compose.foundation.pager.PagerStateKt$rememberPagerState$1$1
            r14.<init>(r10, r11, r12)
            r15 = r14
            kotlin.jvm.functions.Function0 r15 = (kotlin.jvm.functions.Function0) r15
            r13.updateRememberedValue(r15)
        L88:
            r6 = r15
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r8 = 0
            r9 = 4
            r5 = 0
            r7 = r13
            java.lang.Object r10 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.pager.DefaultPagerState r10 = (androidx.compose.foundation.pager.DefaultPagerState) r10
            androidx.compose.runtime.MutableState r11 = r10.getPageCountState()
            r11.setValue(r12)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.foundation.pager.PagerState r10 = (androidx.compose.foundation.pager.PagerState) r10
            return r10
    }
}
