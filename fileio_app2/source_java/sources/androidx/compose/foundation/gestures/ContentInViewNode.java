package androidx.compose.foundation.gestures;
/* compiled from: ContentInViewNode.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001EB'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u001e\u0010\u001f\u001a\u00020 2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\"H\u0096@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\"\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\n\u0010,\u001a\u0004\u0018\u00010\u0013H\u0002J\n\u0010-\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010.\u001a\u00020 H\u0002J\u0010\u0010/\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010\u0011J\u001a\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b3\u00104J\"\u00105\u001a\u0002062\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108J\b\u00109\u001a\u00020\fH\u0002J \u0010:\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001f\u0010;\u001a\u00020<*\u00020=2\u0006\u0010>\u001a\u00020=H\u0082\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u001f\u0010;\u001a\u00020<*\u00020\u001a2\u0006\u0010>\u001a\u00020\u001aH\u0082\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010@J \u0010B\u001a\u00020\n*\u00020\u00132\b\b\u0002\u00102\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010DR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "reverseDirection", "", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "(Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/ScrollingLogic;ZLandroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "bringIntoViewRequests", "Landroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue;", "focusedChild", "Landroidx/compose/ui/layout/LayoutCoordinates;", "focusedChildBoundsFromPreviousRemeasure", "Landroidx/compose/ui/geometry/Rect;", "isAnimationRunning", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "trackingFocusedChild", "<set-?>", "Landroidx/compose/ui/unit/IntSize;", "viewportSize", "getViewportSize-YbymL2g$foundation_release", "()J", "J", "bringChildIntoView", "", "localRect", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateRectForParent", "calculateScrollDelta", "", "computeDestination", "childBounds", "containerSize", "computeDestination-O0kMr_c", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/Rect;", "findBringIntoViewRequest", "getFocusedChildBounds", "launchAnimation", "onFocusBoundsChanged", "newBounds", "onRemeasured", "size", "onRemeasured-ozmzZPI", "(J)V", "relocationOffset", "Landroidx/compose/ui/geometry/Offset;", "relocationOffset-BMxPBkI", "(Landroidx/compose/ui/geometry/Rect;J)J", "requireBringIntoViewSpec", "update", "compareTo", "", "Landroidx/compose/ui/geometry/Size;", "other", "compareTo-iLBOSCw", "(JJ)I", "compareTo-TemP2vQ", "isMaxVisible", "isMaxVisible-O0kMr_c", "(Landroidx/compose/ui/geometry/Rect;J)Z", "Request", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentInViewNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.foundation.relocation.BringIntoViewResponder, androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private final androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue bringIntoViewRequests;
    private androidx.compose.foundation.gestures.BringIntoViewSpec bringIntoViewSpec;
    private androidx.compose.ui.layout.LayoutCoordinates focusedChild;
    private androidx.compose.ui.geometry.Rect focusedChildBoundsFromPreviousRemeasure;
    private boolean isAnimationRunning;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private boolean reverseDirection;
    private final androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic;
    private final boolean shouldAutoInvalidate;
    private boolean trackingFocusedChild;
    private long viewportSize;

    /* compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/ContentInViewNode$Request;", "", "currentBounds", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Rect;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CancellableContinuation;)V", "getContinuation", "()Lkotlinx/coroutines/CancellableContinuation;", "getCurrentBounds", "()Lkotlin/jvm/functions/Function0;", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Request {
        public static final int $stable = 8;
        private final kotlinx.coroutines.CancellableContinuation<kotlin.Unit> continuation;
        private final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> currentBounds;

        static {
                return
        }

        public Request(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r1, kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.currentBounds = r1
                r0.continuation = r2
                return
        }

        public final kotlinx.coroutines.CancellableContinuation<kotlin.Unit> getContinuation() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r0 = r1.continuation
                return r0
        }

        public final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> getCurrentBounds() {
                r1 = this;
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r0 = r1.currentBounds
                return r0
        }

        public java.lang.String toString() {
                r4 = this;
                kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r0 = r4.continuation
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                kotlinx.coroutines.CoroutineName$Key r1 = kotlinx.coroutines.CoroutineName.Key
                kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
                kotlin.coroutines.CoroutineContext$Element r0 = r0.get(r1)
                kotlinx.coroutines.CoroutineName r0 = (kotlinx.coroutines.CoroutineName) r0
                if (r0 == 0) goto L17
                java.lang.String r0 = r0.getName()
                goto L18
            L17:
                r0 = 0
            L18:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Request@"
                r1.<init>(r2)
                int r2 = r4.hashCode()
                r3 = 16
                int r3 = kotlin.text.CharsKt.checkRadix(r3)
                java.lang.String r2 = java.lang.Integer.toString(r2, r3)
                java.lang.String r3 = "toString(this, checkRadix(radix))"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                java.lang.StringBuilder r1 = r1.append(r2)
                if (r0 == 0) goto L50
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "["
                r2.<init>(r3)
                java.lang.StringBuilder r0 = r2.append(r0)
                java.lang.String r2 = "]("
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r0 = r0.toString()
                if (r0 != 0) goto L52
            L50:
                java.lang.String r0 = "("
            L52:
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r1 = "currentBounds()="
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r1 = r4.currentBounds
                java.lang.Object r1 = r1.invoke()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", continuation="
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlinx.coroutines.CancellableContinuation<kotlin.Unit> r1 = r4.continuation
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: ContentInViewNode.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.gestures.Orientation[] r0 = androidx.compose.foundation.gestures.Orientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public ContentInViewNode(androidx.compose.foundation.gestures.Orientation r1, androidx.compose.foundation.gestures.ScrollingLogic r2, boolean r3, androidx.compose.foundation.gestures.BringIntoViewSpec r4) {
            r0 = this;
            r0.<init>()
            r0.orientation = r1
            r0.scrollingLogic = r2
            r0.reverseDirection = r3
            r0.bringIntoViewSpec = r4
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r1 = new androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue
            r1.<init>()
            r0.bringIntoViewRequests = r1
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            r0.viewportSize = r1
            return
    }

    public static final /* synthetic */ float access$calculateScrollDelta(androidx.compose.foundation.gestures.ContentInViewNode r0, androidx.compose.foundation.gestures.BringIntoViewSpec r1) {
            float r0 = r0.calculateScrollDelta(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue access$getBringIntoViewRequests$p(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r0 = r0.bringIntoViewRequests
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getFocusedChildBounds(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            androidx.compose.ui.geometry.Rect r0 = r0.getFocusedChildBounds()
            return r0
    }

    public static final /* synthetic */ boolean access$getReverseDirection$p(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            boolean r0 = r0.reverseDirection
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic access$getScrollingLogic$p(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r0.scrollingLogic
            return r0
    }

    public static final /* synthetic */ boolean access$getTrackingFocusedChild$p(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            boolean r0 = r0.trackingFocusedChild
            return r0
    }

    public static final /* synthetic */ boolean access$isAnimationRunning$p(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            boolean r0 = r0.isAnimationRunning
            return r0
    }

    public static final /* synthetic */ void access$launchAnimation(androidx.compose.foundation.gestures.ContentInViewNode r0) {
            r0.launchAnimation()
            return
    }

    public static final /* synthetic */ void access$setAnimationRunning$p(androidx.compose.foundation.gestures.ContentInViewNode r0, boolean r1) {
            r0.isAnimationRunning = r1
            return
    }

    public static final /* synthetic */ void access$setTrackingFocusedChild$p(androidx.compose.foundation.gestures.ContentInViewNode r0, boolean r1) {
            r0.trackingFocusedChild = r1
            return
    }

    private final float calculateScrollDelta(androidx.compose.foundation.gestures.BringIntoViewSpec r6) {
            r5 = this;
            long r0 = r5.viewportSize
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            r1 = 0
            if (r0 == 0) goto L10
            return r1
        L10:
            androidx.compose.ui.geometry.Rect r0 = r5.findBringIntoViewRequest()
            if (r0 != 0) goto L23
            boolean r0 = r5.trackingFocusedChild
            if (r0 == 0) goto L1f
            androidx.compose.ui.geometry.Rect r0 = r5.getFocusedChildBounds()
            goto L20
        L1f:
            r0 = 0
        L20:
            if (r0 != 0) goto L23
            return r1
        L23:
            long r1 = r5.viewportSize
            long r1 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r1)
            androidx.compose.foundation.gestures.Orientation r3 = r5.orientation
            int[] r4 = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L55
            r4 = 2
            if (r3 != r4) goto L4f
            float r3 = r0.getLeft()
            float r4 = r0.getRight()
            float r0 = r0.getLeft()
            float r4 = r4 - r0
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r6 = r6.calculateScrollDistance(r3, r4, r0)
            goto L6a
        L4f:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L55:
            float r3 = r0.getTop()
            float r4 = r0.getBottom()
            float r0 = r0.getTop()
            float r4 = r4 - r0
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r6 = r6.calculateScrollDistance(r3, r4, r0)
        L6a:
            return r6
    }

    /* renamed from: compareTo-TemP2vQ  reason: not valid java name */
    private final int m395compareToTemP2vQ(long r3, long r5) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            int[] r1 = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L23
            r1 = 2
            if (r0 != r1) goto L1d
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r4)
            goto L2f
        L1d:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L23:
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r4)
        L2f:
            return r3
    }

    /* renamed from: compareTo-iLBOSCw  reason: not valid java name */
    private final int m396compareToiLBOSCw(long r3, long r5) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            int[] r1 = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L23
            r1 = 2
            if (r0 != r1) goto L1d
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            int r3 = java.lang.Float.compare(r3, r4)
            goto L2f
        L1d:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L23:
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            int r3 = java.lang.Float.compare(r3, r4)
        L2f:
            return r3
    }

    /* renamed from: computeDestination-O0kMr_c  reason: not valid java name */
    private final androidx.compose.ui.geometry.Rect m397computeDestinationO0kMr_c(androidx.compose.ui.geometry.Rect r1, long r2) {
            r0 = this;
            long r2 = r0.m400relocationOffsetBMxPBkI(r1, r2)
            long r2 = androidx.compose.ui.geometry.Offset.m3608unaryMinusF1C5BW0(r2)
            androidx.compose.ui.geometry.Rect r1 = r1.m3636translatek4lQ0M(r2)
            return r1
    }

    private final androidx.compose.ui.geometry.Rect findBringIntoViewRequest() {
            r8 = this;
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r0 = r8.bringIntoViewRequests
            androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue.access$getRequests$p(r0)
            int r1 = r0.getSize()
            r2 = 0
            if (r1 <= 0) goto L3d
            int r1 = r1 + (-1)
            java.lang.Object[] r0 = r0.getContent()
        L13:
            r3 = r0[r1]
            androidx.compose.foundation.gestures.ContentInViewNode$Request r3 = (androidx.compose.foundation.gestures.ContentInViewNode.Request) r3
            kotlin.jvm.functions.Function0 r3 = r3.getCurrentBounds()
            java.lang.Object r3 = r3.invoke()
            androidx.compose.ui.geometry.Rect r3 = (androidx.compose.ui.geometry.Rect) r3
            if (r3 == 0) goto L39
            long r4 = r3.m3632getSizeNHjbRc()
            long r6 = r8.viewportSize
            long r6 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r6)
            int r4 = r8.m396compareToiLBOSCw(r4, r6)
            if (r4 > 0) goto L35
            r2 = r3
            goto L39
        L35:
            if (r2 != 0) goto L38
            r2 = r3
        L38:
            return r2
        L39:
            int r1 = r1 + (-1)
            if (r1 >= 0) goto L13
        L3d:
            return r2
    }

    private final androidx.compose.ui.geometry.Rect getFocusedChildBounds() {
            r4 = this;
            boolean r0 = r4.isAttached()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            r0 = r4
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.layout.LayoutCoordinates r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r0)
            androidx.compose.ui.layout.LayoutCoordinates r2 = r4.focusedChild
            if (r2 == 0) goto L24
            boolean r3 = r2.isAttached()
            if (r3 == 0) goto L1a
            goto L1b
        L1a:
            r2 = r1
        L1b:
            if (r2 != 0) goto L1e
            goto L24
        L1e:
            r1 = 0
            androidx.compose.ui.geometry.Rect r0 = r0.localBoundingBoxOf(r2, r1)
            return r0
        L24:
            return r1
    }

    /* renamed from: isMaxVisible-O0kMr_c  reason: not valid java name */
    private final boolean m398isMaxVisibleO0kMr_c(androidx.compose.ui.geometry.Rect r2, long r3) {
            r1 = this;
            long r2 = r1.m400relocationOffsetBMxPBkI(r2, r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r4 = java.lang.Math.abs(r4)
            r0 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L20
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = 0
        L21:
            return r2
    }

    /* renamed from: isMaxVisible-O0kMr_c$default  reason: not valid java name */
    static /* synthetic */ boolean m399isMaxVisibleO0kMr_c$default(androidx.compose.foundation.gestures.ContentInViewNode r0, androidx.compose.ui.geometry.Rect r1, long r2, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            long r2 = r0.viewportSize
        L6:
            boolean r0 = r0.m398isMaxVisibleO0kMr_c(r1, r2)
            return r0
    }

    private final void launchAnimation() {
            r9 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r9.requireBringIntoViewSpec()
            boolean r1 = r9.isAnimationRunning
            if (r1 != 0) goto L26
            androidx.compose.foundation.gestures.UpdatableAnimationState r1 = new androidx.compose.foundation.gestures.UpdatableAnimationState
            androidx.compose.animation.core.AnimationSpec r2 = r0.getScrollAnimationSpec()
            r1.<init>(r2)
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            kotlinx.coroutines.CoroutineStart r5 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2 r2 = new androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2
            r4 = 0
            r2.<init>(r9, r1, r0, r4)
            r6 = r2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 1
            r8 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            return
        L26:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "launchAnimation called when previous animation was running"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: relocationOffset-BMxPBkI  reason: not valid java name */
    private final long m400relocationOffsetBMxPBkI(androidx.compose.ui.geometry.Rect r5, long r6) {
            r4 = this;
            long r6 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r6)
            androidx.compose.foundation.gestures.Orientation r0 = r4.orientation
            int[] r1 = androidx.compose.foundation.gestures.ContentInViewNode.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L39
            r1 = 2
            if (r0 != r1) goto L33
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r4.requireBringIntoViewSpec()
            float r1 = r5.getLeft()
            float r3 = r5.getRight()
            float r5 = r5.getLeft()
            float r3 = r3 - r5
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r6)
            float r5 = r0.calculateScrollDistance(r1, r3, r5)
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r5, r2)
            goto L56
        L33:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L39:
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r4.requireBringIntoViewSpec()
            float r1 = r5.getTop()
            float r3 = r5.getBottom()
            float r5 = r5.getTop()
            float r3 = r3 - r5
            float r5 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)
            float r5 = r0.calculateScrollDistance(r1, r3, r5)
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r5)
        L56:
            return r5
    }

    private final androidx.compose.foundation.gestures.BringIntoViewSpec requireBringIntoViewSpec() {
            r2 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r2.bringIntoViewSpec
            if (r0 != 0) goto L13
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = (androidx.compose.foundation.gestures.BringIntoViewSpec) r0
        L13:
            return r0
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public java.lang.Object bringChildIntoView(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r7 = this;
            java.lang.Object r0 = r8.invoke()
            r2 = r0
            androidx.compose.ui.geometry.Rect r2 = (androidx.compose.ui.geometry.Rect) r2
            if (r2 == 0) goto L53
            r5 = 1
            r6 = 0
            r3 = 0
            r1 = r7
            boolean r0 = m399isMaxVisibleO0kMr_c$default(r1, r2, r3, r5, r6)
            if (r0 != 0) goto L53
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r9)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.compose.foundation.gestures.ContentInViewNode$Request r2 = new androidx.compose.foundation.gestures.ContentInViewNode$Request
            r2.<init>(r8, r1)
            androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue r8 = access$getBringIntoViewRequests$p(r7)
            boolean r8 = r8.enqueue(r2)
            if (r8 == 0) goto L3c
            boolean r8 = access$isAnimationRunning$p(r7)
            if (r8 != 0) goto L3c
            access$launchAnimation(r7)
        L3c:
            java.lang.Object r8 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L49
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r9)
        L49:
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L50
            return r8
        L50:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L53:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public androidx.compose.ui.geometry.Rect calculateRectForParent(androidx.compose.ui.geometry.Rect r5) {
            r4 = this;
            long r0 = r4.viewportSize
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            if (r0 != 0) goto L15
            long r0 = r4.viewportSize
            androidx.compose.ui.geometry.Rect r5 = r4.m397computeDestinationO0kMr_c(r5, r0)
            return r5
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Expected BringIntoViewRequester to not be used before parents are placed."
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    /* renamed from: getViewportSize-YbymL2g$foundation_release  reason: not valid java name */
    public final long m401getViewportSizeYbymL2g$foundation_release() {
            r2 = this;
            long r0 = r2.viewportSize
            return r0
    }

    public final void onFocusBoundsChanged(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.focusedChild = r1
            return
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo363onRemeasuredozmzZPI(long r6) {
            r5 = this;
            long r0 = r5.viewportSize
            r5.viewportSize = r6
            int r2 = r5.m395compareToTemP2vQ(r6, r0)
            if (r2 < 0) goto Lb
            return
        Lb:
            androidx.compose.ui.geometry.Rect r2 = r5.getFocusedChildBounds()
            if (r2 == 0) goto L32
            androidx.compose.ui.geometry.Rect r3 = r5.focusedChildBoundsFromPreviousRemeasure
            if (r3 != 0) goto L16
            r3 = r2
        L16:
            boolean r4 = r5.isAnimationRunning
            if (r4 != 0) goto L30
            boolean r4 = r5.trackingFocusedChild
            if (r4 != 0) goto L30
            boolean r0 = r5.m398isMaxVisibleO0kMr_c(r3, r0)
            if (r0 == 0) goto L30
            boolean r6 = r5.m398isMaxVisibleO0kMr_c(r2, r6)
            if (r6 != 0) goto L30
            r6 = 1
            r5.trackingFocusedChild = r6
            r5.launchAnimation()
        L30:
            r5.focusedChildBoundsFromPreviousRemeasure = r2
        L32:
            return
    }

    public final void update(androidx.compose.foundation.gestures.Orientation r1, boolean r2, androidx.compose.foundation.gestures.BringIntoViewSpec r3) {
            r0 = this;
            r0.orientation = r1
            r0.reverseDirection = r2
            r0.bringIntoViewSpec = r3
            return
    }
}
