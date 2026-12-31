package androidx.compose.foundation.pager;
/* compiled from: PagerMeasureResult.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B¿\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fJ\t\u0010Y\u001a\u00020JH\u0096\u0001J\u000e\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020\u0007R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00070#X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010!R\u0014\u0010\u0010\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0011\u0010*\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u001a\u0010\u0016\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010,\"\u0004\b.\u0010/R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010>R\u0012\u0010?\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010!R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010!R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010!R\u0011\u0010\u001a\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bE\u0010,R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010,R'\u0010G\u001a\u0015\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020J\u0018\u00010H¢\u0006\u0002\bK8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010!R\u001a\u0010Q\u001a\u00020R8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010\f\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010!R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u00109R\u0012\u0010W\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\bX\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, d2 = {"Landroidx/compose/foundation/pager/PagerMeasureResult;", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "Landroidx/compose/ui/layout/MeasureResult;", "visiblePagesInfo", "", "Landroidx/compose/foundation/pager/MeasuredPage;", "pageSize", "", "pageSpacing", "afterContentPadding", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "viewportStartOffset", "viewportEndOffset", "reverseLayout", "", "beyondViewportPageCount", "firstVisiblePage", "currentPage", "currentPageOffsetFraction", "", "firstVisiblePageScrollOffset", "canScrollForward", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "measureResult", "remeasureNeeded", "extraPagesBefore", "extraPagesAfter", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Ljava/util/List;IIILandroidx/compose/foundation/gestures/Orientation;IIZILandroidx/compose/foundation/pager/MeasuredPage;Landroidx/compose/foundation/pager/MeasuredPage;FIZLandroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/ui/layout/MeasureResult;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;)V", "getAfterContentPadding", "()I", "alignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getAlignmentLines", "()Ljava/util/Map;", "beforeContentPadding", "getBeforeContentPadding", "getBeyondViewportPageCount", "canScrollBackward", "getCanScrollBackward", "()Z", "getCanScrollForward", "setCanScrollForward", "(Z)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "getCurrentPage", "()Landroidx/compose/foundation/pager/MeasuredPage;", "getCurrentPageOffsetFraction", "()F", "setCurrentPageOffsetFraction", "(F)V", "getExtraPagesAfter", "()Ljava/util/List;", "getExtraPagesBefore", "getFirstVisiblePage", "getFirstVisiblePageScrollOffset", "setFirstVisiblePageScrollOffset", "(I)V", "height", "getHeight", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getPageSize", "getPageSpacing", "getRemeasureNeeded", "getReverseLayout", "rulers", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/RulerScope;", "", "Lkotlin/ExtensionFunctionType;", "getRulers", "()Lkotlin/jvm/functions/Function1;", "getSnapPosition", "()Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "getViewportEndOffset", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", "getViewportSize-YbymL2g", "()J", "getViewportStartOffset", "getVisiblePagesInfo", "width", "getWidth", "placeChildren", "tryToApplyScrollWithoutRemeasure", "delta", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerMeasureResult implements androidx.compose.foundation.pager.PagerLayoutInfo, androidx.compose.ui.layout.MeasureResult {
    public static final int $stable = 8;
    private final /* synthetic */ androidx.compose.ui.layout.MeasureResult $$delegate_0;
    private final int afterContentPadding;
    private final int beyondViewportPageCount;
    private boolean canScrollForward;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.foundation.pager.MeasuredPage currentPage;
    private float currentPageOffsetFraction;
    private final java.util.List<androidx.compose.foundation.pager.MeasuredPage> extraPagesAfter;
    private final java.util.List<androidx.compose.foundation.pager.MeasuredPage> extraPagesBefore;
    private final androidx.compose.foundation.pager.MeasuredPage firstVisiblePage;
    private int firstVisiblePageScrollOffset;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final int pageSize;
    private final int pageSpacing;
    private final boolean remeasureNeeded;
    private final boolean reverseLayout;
    private final androidx.compose.foundation.gestures.snapping.SnapPosition snapPosition;
    private final int viewportEndOffset;
    private final int viewportStartOffset;
    private final java.util.List<androidx.compose.foundation.pager.MeasuredPage> visiblePagesInfo;

    static {
            return
    }

    public PagerMeasureResult(java.util.List<androidx.compose.foundation.pager.MeasuredPage> r3, int r4, int r5, int r6, androidx.compose.foundation.gestures.Orientation r7, int r8, int r9, boolean r10, int r11, androidx.compose.foundation.pager.MeasuredPage r12, androidx.compose.foundation.pager.MeasuredPage r13, float r14, int r15, boolean r16, androidx.compose.foundation.gestures.snapping.SnapPosition r17, androidx.compose.ui.layout.MeasureResult r18, boolean r19, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r20, java.util.List<androidx.compose.foundation.pager.MeasuredPage> r21, kotlinx.coroutines.CoroutineScope r22) {
            r2 = this;
            r0 = r2
            r2.<init>()
            r1 = r3
            r0.visiblePagesInfo = r1
            r1 = r4
            r0.pageSize = r1
            r1 = r5
            r0.pageSpacing = r1
            r1 = r6
            r0.afterContentPadding = r1
            r1 = r7
            r0.orientation = r1
            r1 = r8
            r0.viewportStartOffset = r1
            r1 = r9
            r0.viewportEndOffset = r1
            r1 = r10
            r0.reverseLayout = r1
            r1 = r11
            r0.beyondViewportPageCount = r1
            r1 = r12
            r0.firstVisiblePage = r1
            r1 = r13
            r0.currentPage = r1
            r1 = r14
            r0.currentPageOffsetFraction = r1
            r1 = r15
            r0.firstVisiblePageScrollOffset = r1
            r1 = r16
            r0.canScrollForward = r1
            r1 = r17
            r0.snapPosition = r1
            r1 = r19
            r0.remeasureNeeded = r1
            r1 = r20
            r0.extraPagesBefore = r1
            r1 = r21
            r0.extraPagesAfter = r1
            r1 = r22
            r0.coroutineScope = r1
            r1 = r18
            r0.$$delegate_0 = r1
            return
    }

    public /* synthetic */ PagerMeasureResult(java.util.List r23, int r24, int r25, int r26, androidx.compose.foundation.gestures.Orientation r27, int r28, int r29, boolean r30, int r31, androidx.compose.foundation.pager.MeasuredPage r32, androidx.compose.foundation.pager.MeasuredPage r33, float r34, int r35, boolean r36, androidx.compose.foundation.gestures.snapping.SnapPosition r37, androidx.compose.ui.layout.MeasureResult r38, boolean r39, java.util.List r40, java.util.List r41, kotlinx.coroutines.CoroutineScope r42, int r43, kotlin.jvm.internal.DefaultConstructorMarker r44) {
            r22 = this;
            r0 = 131072(0x20000, float:1.83671E-40)
            r0 = r43 & r0
            if (r0 == 0) goto Ld
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r19 = r0
            goto Lf
        Ld:
            r19 = r40
        Lf:
            r0 = 262144(0x40000, float:3.67342E-40)
            r0 = r43 & r0
            if (r0 == 0) goto L1c
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r20 = r0
            goto L1e
        L1c:
            r20 = r41
        L1e:
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r14 = r35
            r15 = r36
            r16 = r37
            r17 = r38
            r18 = r39
            r21 = r42
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getAfterContentPadding() {
            r1 = this;
            int r0 = r1.afterContentPadding
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> getAlignmentLines() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            java.util.Map r0 = r0.getAlignmentLines()
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getBeforeContentPadding() {
            r1 = this;
            int r0 = r1.getViewportStartOffset()
            int r0 = -r0
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getBeyondViewportPageCount() {
            r1 = this;
            int r0 = r1.beyondViewportPageCount
            return r0
    }

    public final boolean getCanScrollBackward() {
            r2 = this;
            androidx.compose.foundation.pager.MeasuredPage r0 = r2.firstVisiblePage
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.getIndex()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L11
            int r0 = r2.firstVisiblePageScrollOffset
            if (r0 == 0) goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final boolean getCanScrollForward() {
            r1 = this;
            boolean r0 = r1.canScrollForward
            return r0
    }

    public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.coroutineScope
            return r0
    }

    public final androidx.compose.foundation.pager.MeasuredPage getCurrentPage() {
            r1 = this;
            androidx.compose.foundation.pager.MeasuredPage r0 = r1.currentPage
            return r0
    }

    public final float getCurrentPageOffsetFraction() {
            r1 = this;
            float r0 = r1.currentPageOffsetFraction
            return r0
    }

    public final java.util.List<androidx.compose.foundation.pager.MeasuredPage> getExtraPagesAfter() {
            r1 = this;
            java.util.List<androidx.compose.foundation.pager.MeasuredPage> r0 = r1.extraPagesAfter
            return r0
    }

    public final java.util.List<androidx.compose.foundation.pager.MeasuredPage> getExtraPagesBefore() {
            r1 = this;
            java.util.List<androidx.compose.foundation.pager.MeasuredPage> r0 = r1.extraPagesBefore
            return r0
    }

    public final androidx.compose.foundation.pager.MeasuredPage getFirstVisiblePage() {
            r1 = this;
            androidx.compose.foundation.pager.MeasuredPage r0 = r1.firstVisiblePage
            return r0
    }

    public final int getFirstVisiblePageScrollOffset() {
            r1 = this;
            int r0 = r1.firstVisiblePageScrollOffset
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getHeight() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getPageSize() {
            r1 = this;
            int r0 = r1.pageSize
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getPageSpacing() {
            r1 = this;
            int r0 = r1.pageSpacing
            return r0
    }

    public final boolean getRemeasureNeeded() {
            r1 = this;
            boolean r0 = r1.remeasureNeeded
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public boolean getReverseLayout() {
            r1 = this;
            boolean r0 = r1.reverseLayout
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public kotlin.jvm.functions.Function1<androidx.compose.ui.layout.RulerScope, kotlin.Unit> getRulers() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            kotlin.jvm.functions.Function1 r0 = r0.getRulers()
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public androidx.compose.foundation.gestures.snapping.SnapPosition getSnapPosition() {
            r1 = this;
            androidx.compose.foundation.gestures.snapping.SnapPosition r0 = r1.snapPosition
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getViewportEndOffset() {
            r1 = this;
            int r0 = r1.viewportEndOffset
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    /* renamed from: getViewportSize-YbymL2g */
    public long mo920getViewportSizeYbymL2g() {
            r2 = this;
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public int getViewportStartOffset() {
            r1 = this;
            int r0 = r1.viewportStartOffset
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerLayoutInfo
    public java.util.List<androidx.compose.foundation.pager.MeasuredPage> getVisiblePagesInfo() {
            r1 = this;
            java.util.List<androidx.compose.foundation.pager.MeasuredPage> r0 = r1.visiblePagesInfo
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public int getWidth() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            int r0 = r0.getWidth()
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public void placeChildren() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.$$delegate_0
            r0.placeChildren()
            return
    }

    public final void setCanScrollForward(boolean r1) {
            r0 = this;
            r0.canScrollForward = r1
            return
    }

    public final void setCurrentPageOffsetFraction(float r1) {
            r0 = this;
            r0.currentPageOffsetFraction = r1
            return
    }

    public final void setFirstVisiblePageScrollOffset(int r1) {
            r0 = this;
            r0.firstVisiblePageScrollOffset = r1
            return
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int r7) {
            r6 = this;
            int r0 = r6.getPageSize()
            int r1 = r6.getPageSpacing()
            int r0 = r0 + r1
            boolean r1 = r6.remeasureNeeded
            r2 = 0
            if (r1 != 0) goto Ldc
            java.util.List r1 = r6.getVisiblePagesInfo()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Ldc
            androidx.compose.foundation.pager.MeasuredPage r1 = r6.firstVisiblePage
            if (r1 == 0) goto Ldc
            int r1 = r6.firstVisiblePageScrollOffset
            int r1 = r1 - r7
            if (r1 < 0) goto Ldc
            if (r1 >= r0) goto Ldc
            if (r0 == 0) goto L29
            float r1 = (float) r7
            float r3 = (float) r0
            float r1 = r1 / r3
            goto L2a
        L29:
            r1 = 0
        L2a:
            float r3 = r6.currentPageOffsetFraction
            float r3 = r3 - r1
            androidx.compose.foundation.pager.MeasuredPage r4 = r6.currentPage
            if (r4 == 0) goto Ldc
            r4 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 >= 0) goto Ldc
            r4 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 > 0) goto L3f
            goto Ldc
        L3f:
            java.util.List r3 = r6.getVisiblePagesInfo()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r3)
            androidx.compose.foundation.pager.MeasuredPage r3 = (androidx.compose.foundation.pager.MeasuredPage) r3
            java.util.List r4 = r6.getVisiblePagesInfo()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r4)
            androidx.compose.foundation.pager.MeasuredPage r4 = (androidx.compose.foundation.pager.MeasuredPage) r4
            if (r7 >= 0) goto L71
            int r3 = r3.getOffset()
            int r3 = r3 + r0
            int r5 = r6.getViewportStartOffset()
            int r3 = r3 - r5
            int r4 = r4.getOffset()
            int r4 = r4 + r0
            int r0 = r6.getViewportEndOffset()
            int r4 = r4 - r0
            int r0 = java.lang.Math.min(r3, r4)
            int r3 = -r7
            if (r0 <= r3) goto Ldc
            goto L89
        L71:
            int r0 = r6.getViewportStartOffset()
            int r3 = r3.getOffset()
            int r0 = r0 - r3
            int r3 = r6.getViewportEndOffset()
            int r4 = r4.getOffset()
            int r3 = r3 - r4
            int r0 = java.lang.Math.min(r0, r3)
            if (r0 <= r7) goto Ldc
        L89:
            float r0 = r6.currentPageOffsetFraction
            float r0 = r0 - r1
            r6.currentPageOffsetFraction = r0
            int r0 = r6.firstVisiblePageScrollOffset
            int r0 = r0 - r7
            r6.firstVisiblePageScrollOffset = r0
            java.util.List r0 = r6.getVisiblePagesInfo()
            int r1 = r0.size()
            r3 = r2
        L9c:
            if (r3 >= r1) goto Laa
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.foundation.pager.MeasuredPage r4 = (androidx.compose.foundation.pager.MeasuredPage) r4
            r4.applyScrollDelta(r7)
            int r3 = r3 + 1
            goto L9c
        Laa:
            java.util.List<androidx.compose.foundation.pager.MeasuredPage> r0 = r6.extraPagesBefore
            int r1 = r0.size()
            r3 = r2
        Lb1:
            if (r3 >= r1) goto Lbf
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.foundation.pager.MeasuredPage r4 = (androidx.compose.foundation.pager.MeasuredPage) r4
            r4.applyScrollDelta(r7)
            int r3 = r3 + 1
            goto Lb1
        Lbf:
            java.util.List<androidx.compose.foundation.pager.MeasuredPage> r0 = r6.extraPagesAfter
            int r1 = r0.size()
        Lc5:
            if (r2 >= r1) goto Ld3
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.foundation.pager.MeasuredPage r3 = (androidx.compose.foundation.pager.MeasuredPage) r3
            r3.applyScrollDelta(r7)
            int r2 = r2 + 1
            goto Lc5
        Ld3:
            boolean r0 = r6.canScrollForward
            r2 = 1
            if (r0 != 0) goto Ldc
            if (r7 <= 0) goto Ldc
            r6.canScrollForward = r2
        Ldc:
            return r2
    }
}
