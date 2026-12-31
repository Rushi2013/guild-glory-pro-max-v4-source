package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridState.kt */
@kotlin.Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0002 \u0001B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B!\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ \u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020\u00032\b\b\u0002\u0010z\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010{J\u001f\u0010|\u001a\u00020x2\u0006\u0010}\u001a\u00020E2\b\b\u0002\u0010~\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020x2\u0007\u0010\u0081\u0001\u001a\u00020@H\u0002J\u0019\u0010\u0082\u0001\u001a\u00020x2\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00030\u0084\u0001H\u0002J\u0012\u0010\u0085\u0001\u001a\u00020r2\u0007\u0010\u0086\u0001\u001a\u00020rH\u0016J\u001a\u0010\u0087\u0001\u001a\u00020\u00072\u0007\u0010\u0088\u0001\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0003H\u0002J\u001d\u0010\u0089\u0001\u001a\u00020x2\u0007\u0010\u0086\u0001\u001a\u00020r2\t\b\u0002\u0010\u0081\u0001\u001a\u00020EH\u0002J\u0012\u0010\u008a\u0001\u001a\u00020r2\u0007\u0010\u008b\u0001\u001a\u00020rH\u0002J\u001b\u0010\u008c\u0001\u001a\u00020x2\b\b\u0001\u0010y\u001a\u00020\u00032\b\b\u0002\u0010z\u001a\u00020\u0003JI\u0010\u008d\u0001\u001a\u00020x2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012-\u0010\u0090\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030\u0092\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020x0\u0093\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u00010\u0091\u0001¢\u0006\u0003\b\u0095\u0001H\u0096@¢\u0006\u0003\u0010\u0096\u0001J!\u0010\u0097\u0001\u001a\u00020x2\u0006\u0010y\u001a\u00020\u00032\b\b\u0002\u0010z\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010{J(\u0010\u0098\u0001\u001a\u00020x2\u0006\u0010y\u001a\u00020\u00032\u0006\u0010z\u001a\u00020\u00032\u0007\u0010\u0099\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0003\b\u009a\u0001J\"\u0010\u009b\u0001\u001a\u00020\u00072\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b\u009f\u0001R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00178V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0011\u0010+\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001aR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010(R\u0014\u00107\u001a\u000208X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u001aR\u0014\u0010=\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001aR\u0011\u0010?\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010(\"\u0004\bH\u0010IR\u001c\u0010J\u001a\u00020KX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\bL\u0010MR\u0014\u0010N\u001a\u00020OX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u001b\u0010R\u001a\u00020S8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bV\u0010W*\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020YX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u001c\u0010\\\u001a\u00020KX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b]\u0010MR\u000e\u0010^\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010_\u001a\u00020`X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u001a\u0010c\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u001a\"\u0004\be\u0010\u001cR\"\u0010g\u001a\u0004\u0018\u00010f2\b\u0010\u0016\u001a\u0004\u0018\u00010f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020kX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0014\u0010n\u001a\u00020oX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u001e\u0010s\u001a\u00020r2\u0006\u0010\u0016\u001a\u00020r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u000e\u0010v\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¡\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemOffset", "(II)V", "initialFirstVisibleItems", "", "initialFirstVisibleOffsets", "prefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "([I[ILandroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "animateScrollScope", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "currentItemPrefetchHandles", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "firstVisibleItemIndex", "getFirstVisibleItemIndex", "()I", "firstVisibleItemScrollOffset", "getFirstVisibleItemScrollOffset", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "isScrollInProgress", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "laneCount", "getLaneCount$foundation_release", "laneInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "getLaneInfo$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "layoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "measurePassCount", "getMeasurePassCount$foundation_release", "setMeasurePassCount$foundation_release", "(I)V", "measurementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "mutableInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getMutableInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "prefetchBaseIndex", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollPosition", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "getScrollPosition$foundation_release", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition;", "", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "animateScrollToItem", "", "index", "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "cancelPrefetchIfVisibleItemsChanged", "info", "clearLeftoverPrefetchHandles", "prefetchHandlesUsed", "", "dispatchRawDelta", "delta", "fillNearestIndices", "itemIndex", "notifyPrefetch", "onScroll", "distance", "requestScrollToItem", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "snapToItemInternal", "forceRemeasure", "snapToItemInternal$foundation_release", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, java.lang.Object> Saver = null;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridAnimateScrollScope animateScrollScope;
    private final androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier awaitLayoutModifier;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final androidx.compose.runtime.MutableState canScrollBackward$delegate;
    private final androidx.compose.runtime.MutableState canScrollForward$delegate;
    private final java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle> currentItemPrefetchHandles;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> itemAnimator;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo laneInfo;
    private final androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> layoutInfoState;
    private int measurePassCount;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> measurementScopeInvalidator;
    private final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList pinnedItems;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> placementScopeInvalidator;
    private int prefetchBaseIndex;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;
    private boolean prefetchingEnabled;
    private androidx.compose.ui.layout.Remeasurement remeasurement;
    private final androidx.compose.ui.layout.RemeasurementModifier remeasurementModifier;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition scrollPosition;
    private float scrollToBeConsumed;
    private final androidx.compose.foundation.gestures.ScrollableState scrollableState;

    /* compiled from: LazyStaggeredGridState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, java.lang.Object> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.Companion = r0
            r0 = 8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.$stable = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$1 r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$2 r1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.Saver = r0
            return
    }

    public LazyStaggeredGridState(int r2, int r3) {
            r1 = this;
            int[] r2 = new int[]{r2}
            int[] r3 = new int[]{r3}
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public /* synthetic */ LazyStaggeredGridState(int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public LazyStaggeredGridState(int[] r4, int[] r5, androidx.compose.foundation.lazy.layout.PrefetchScheduler r6) {
            r3 = this;
            r3.<init>()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollPosition$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollPosition$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.<init>(r4, r5, r1)
            r3.scrollPosition = r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r4 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt.getEmptyLazyStaggeredGridLayoutInfo()
            androidx.compose.runtime.SnapshotMutationPolicy r5 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r4, r5)
            r3.layoutInfoState = r4
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r4 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo
            r4.<init>()
            r3.laneInfo = r4
            r4 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r5, r1, r5)
            r3.canScrollForward$delegate = r2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r5, r1, r5)
            r3.canScrollBackward$delegate = r4
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridAnimateScrollScope r4 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridAnimateScrollScope
            r4.<init>(r3)
            r3.animateScrollScope = r4
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1 r4 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1
            r4.<init>(r3)
            androidx.compose.ui.layout.RemeasurementModifier r4 = (androidx.compose.ui.layout.RemeasurementModifier) r4
            r3.remeasurementModifier = r4
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r4 = new androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier
            r4.<init>()
            r3.awaitLayoutModifier = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r4 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo
            r4.<init>()
            r3.beyondBoundsInfo = r4
            r4 = 1
            r3.prefetchingEnabled = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r2 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState
            r2.<init>(r6, r5, r1, r5)
            r3.prefetchState = r2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1 r6 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1
            r6.<init>(r3)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.foundation.gestures.ScrollableState r6 = androidx.compose.foundation.gestures.ScrollableStateKt.ScrollableState(r6)
            r3.scrollableState = r6
            r6 = -1
            r3.prefetchBaseIndex = r6
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Map r6 = (java.util.Map) r6
            r3.currentItemPrefetchHandles = r6
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r3.mutableInteractionSource = r6
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r6 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList
            r6.<init>()
            r3.pinnedItems = r6
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r6 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator
            r6.<init>()
            r3.itemAnimator = r6
            r0.getNearestRangeState()
            androidx.compose.runtime.MutableState r6 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r5, r4, r5)
            r3.placementScopeInvalidator = r6
            androidx.compose.runtime.MutableState r4 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r5, r4, r5)
            r3.measurementScopeInvalidator = r4
            return
    }

    public static final /* synthetic */ int[] access$fillNearestIndices(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, int r1, int r2) {
            int[] r0 = r0.fillNearestIndices(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState, java.lang.Object> r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.Saver
            return r0
    }

    public static final /* synthetic */ float access$onScroll(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, float r1) {
            float r0 = r0.onScroll(r1)
            return r0
    }

    public static final /* synthetic */ void access$setRemeasurement$p(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, androidx.compose.ui.layout.Remeasurement r1) {
            r0.remeasurement = r1
            return
    }

    public static /* synthetic */ java.lang.Object animateScrollToItem$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.animateScrollToItem(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.applyMeasureResult$foundation_release(r1, r2)
            return
    }

    private final void cancelPrefetchIfVisibleItemsChanged(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r4) {
            r3 = this;
            java.util.List r4 = r4.getVisibleItemsInfo()
            int r0 = r3.prefetchBaseIndex
            r1 = -1
            if (r0 == r1) goto L50
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L50
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r0
            int r0 = r0.getIndex()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r4 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo) r4
            int r4 = r4.getIndex()
            int r2 = r3.prefetchBaseIndex
            if (r0 > r2) goto L2d
            if (r2 > r4) goto L2d
            goto L50
        L2d:
            r3.prefetchBaseIndex = r1
            java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r4 = r3.currentItemPrefetchHandles
            java.util.Collection r4 = r4.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r4.next()
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r0
            r0.cancel()
            goto L3b
        L4b:
            java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r4 = r3.currentItemPrefetchHandles
            r4.clear()
        L50:
            return
    }

    private final void clearLeftoverPrefetchHandles(java.util.Set<java.lang.Integer> r4) {
            r3 = this;
            java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r0 = r3.currentItemPrefetchHandles
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto La
            java.lang.Object r1 = r1.getValue()
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r1
            r1.cancel()
            r0.remove()
            goto La
        L2d:
            return
    }

    private final int[] fillNearestIndices(int r9, int r10) {
            r8 = this;
            int[] r6 = new int[r10]
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r8.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r0 = r0.getSpanProvider()
            boolean r0 = r0.isFullSpan(r9)
            if (r0 == 0) goto L1e
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r9
            kotlin.collections.ArraysKt.fill$default(r0, r1, r2, r3, r4, r5)
            return r6
        L1e:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r8.laneInfo
            int r1 = r9 + r10
            r0.ensureValidIndex(r1)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r8.laneInfo
            int r0 = r0.getLane(r9)
            r1 = -2
            r2 = -1
            if (r0 == r1) goto L57
            if (r0 == r2) goto L57
            if (r0 < 0) goto L38
            int r0 = java.lang.Math.min(r0, r10)
            goto L58
        L38:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Expected positive lane number, got "
            r9.<init>(r10)
            java.lang.StringBuilder r9 = r9.append(r0)
            java.lang.String r10 = " instead."
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L57:
            r0 = 0
        L58:
            r7 = r0
            int r0 = r7 + (-1)
            r3 = r0
            r0 = r9
        L5d:
            if (r2 >= r3) goto L75
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r1 = r8.laneInfo
            int r0 = r1.findPreviousItemIndex(r0, r3)
            r6[r3] = r0
            if (r0 != r2) goto L72
            r4 = 2
            r5 = 0
            r1 = -1
            r2 = 0
            r0 = r6
            kotlin.collections.ArraysKt.fill$default(r0, r1, r2, r3, r4, r5)
            goto L75
        L72:
            int r3 = r3 + (-1)
            goto L5d
        L75:
            r6[r7] = r9
        L77:
            int r7 = r7 + 1
            if (r7 >= r10) goto L84
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r8.laneInfo
            int r9 = r0.findNextItemIndex(r9, r7)
            r6[r7] = r9
            goto L77
        L84:
            return r6
    }

    private static java.lang.Object getNearestRange$foundation_release$delegate(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0) {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r0.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            return r0
    }

    private final void notifyPrefetch(float r13, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r14) {
            r12 = this;
            boolean r0 = r12.prefetchingEnabled
            if (r0 == 0) goto Le9
            java.util.List r0 = r14.getVisibleItemsInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Le9
            r0 = 0
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            r0 = 0
            r1 = 1
            if (r13 >= 0) goto L19
            r13 = r1
            goto L1a
        L19:
            r13 = r0
        L1a:
            if (r13 == 0) goto L2b
            java.util.List r2 = r14.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r2
            int r2 = r2.getIndex()
            goto L39
        L2b:
            java.util.List r2 = r14.getVisibleItemsInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) r2
            int r2 = r2.getIndex()
        L39:
            int r3 = r12.prefetchBaseIndex
            if (r2 != r3) goto L3e
            return
        L3e:
            r12.prefetchBaseIndex = r2
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            java.util.Set r3 = (java.util.Set) r3
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r4 = r14.getSlots()
            int[] r5 = r4.getSizes()
            int r5 = r5.length
            r6 = r0
        L51:
            if (r6 >= r5) goto Le6
            if (r13 == 0) goto L5c
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r7 = r12.laneInfo
            int r2 = r7.findNextItemIndex(r2, r6)
            goto L62
        L5c:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r7 = r12.laneInfo
            int r2 = r7.findPreviousItemIndex(r2, r6)
        L62:
            if (r2 < 0) goto Le6
            int r7 = r14.getTotalItemsCount()
            if (r2 >= r7) goto Le6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            boolean r7 = r3.contains(r7)
            if (r7 == 0) goto L76
            goto Le6
        L76:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            r8 = r3
            java.util.Collection r8 = (java.util.Collection) r8
            r8.add(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r8 = r12.currentItemPrefetchHandles
            boolean r7 = r8.containsKey(r7)
            if (r7 == 0) goto L8d
            goto Le2
        L8d:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r7 = r14.getSpanProvider()
            boolean r7 = r7.isFullSpan(r2)
            if (r7 == 0) goto L99
            r8 = r0
            goto L9a
        L99:
            r8 = r6
        L9a:
            if (r7 == 0) goto L9e
            r7 = r5
            goto L9f
        L9e:
            r7 = r1
        L9f:
            if (r7 != r1) goto La8
            int[] r7 = r4.getSizes()
            r7 = r7[r8]
            goto Lbe
        La8:
            int[] r9 = r4.getPositions()
            r9 = r9[r8]
            int r8 = r8 + r7
            int r8 = r8 - r1
            int[] r7 = r4.getPositions()
            r7 = r7[r8]
            int[] r10 = r4.getSizes()
            r8 = r10[r8]
            int r7 = r7 + r8
            int r7 = r7 - r9
        Lbe:
            androidx.compose.foundation.gestures.Orientation r8 = r14.getOrientation()
            androidx.compose.foundation.gestures.Orientation r9 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r8 != r9) goto Lcd
            androidx.compose.ui.unit.Constraints$Companion r8 = androidx.compose.ui.unit.Constraints.Companion
            long r7 = r8.m6264fixedWidthOenEA2s(r7)
            goto Ld3
        Lcd:
            androidx.compose.ui.unit.Constraints$Companion r8 = androidx.compose.ui.unit.Constraints.Companion
            long r7 = r8.m6263fixedHeightOenEA2s(r7)
        Ld3:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            java.util.Map<java.lang.Integer, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle> r10 = r12.currentItemPrefetchHandles
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r11 = r12.prefetchState
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r7 = r11.m853schedulePrefetch0kLqBqw(r2, r7)
            r10.put(r9, r7)
        Le2:
            int r6 = r6 + 1
            goto L51
        Le6:
            r12.clearLeftoverPrefetchHandles(r3)
        Le9:
            return
    }

    static /* synthetic */ void notifyPrefetch$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, float r1, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r2 = r0.layoutInfoState
            java.lang.Object r2 = r2.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r2
        Lc:
            r0.notifyPrefetch(r1, r2)
            return
    }

    private final float onScroll(float r6) {
            r5 = this;
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lb
            boolean r1 = r5.getCanScrollForward()
            if (r1 == 0) goto L15
        Lb:
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 <= 0) goto L16
            boolean r1 = r5.getCanScrollBackward()
            if (r1 != 0) goto L16
        L15:
            return r0
        L16:
            float r1 = r5.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L73
            float r1 = r5.scrollToBeConsumed
            float r1 = r1 + r6
            r5.scrollToBeConsumed = r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L62
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r1 = r5.layoutInfoState
            java.lang.Object r1 = r1.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r1 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r1
            float r3 = r5.scrollToBeConsumed
            int r4 = kotlin.math.MathKt.roundToInt(r3)
            boolean r4 = r1.tryToApplyScrollWithoutRemeasure(r4)
            if (r4 == 0) goto L53
            r4 = 1
            r5.applyMeasureResult$foundation_release(r1, r4)
            androidx.compose.runtime.MutableState<kotlin.Unit> r4 = r5.placementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r4)
            float r4 = r5.scrollToBeConsumed
            float r3 = r3 - r4
            r5.notifyPrefetch(r3, r1)
            goto L62
        L53:
            androidx.compose.ui.layout.Remeasurement r1 = r5.remeasurement
            if (r1 == 0) goto L5a
            r1.forceRemeasure()
        L5a:
            float r1 = r5.scrollToBeConsumed
            float r3 = r3 - r1
            r1 = 2
            r4 = 0
            notifyPrefetch$default(r5, r3, r4, r1, r4)
        L62:
            float r1 = r5.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L6d
            return r6
        L6d:
            float r1 = r5.scrollToBeConsumed
            float r6 = r6 - r1
            r5.scrollToBeConsumed = r0
            return r6
        L73:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "entered drag with non-zero pending scroll: "
            r6.<init>(r0)
            float r0 = r5.scrollToBeConsumed
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
    }

    public static /* synthetic */ void requestScrollToItem$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, int r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.requestScrollToItem(r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object scrollToItem$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.scrollToItem(r1, r2, r3)
            return r0
    }

    private void setCanScrollBackward(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollBackward$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private void setCanScrollForward(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollForward$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final java.lang.Object animateScrollToItem(int r9, int r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r8 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r8.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r1 = r0.getSlots()
            int[] r1 = r1.getSizes()
            int r1 = r1.length
            int r5 = r1 * 100
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridAnimateScrollScope r1 = r8.animateScrollScope
            r2 = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope) r2
            androidx.compose.ui.unit.Density r6 = r0.getDensity()
            r3 = r9
            r4 = r10
            r7 = r11
            java.lang.Object r9 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem(r2, r3, r4, r5, r6, r7)
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r10) goto L2a
            return r9
        L2a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    public final void applyMeasureResult$foundation_release(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r3, boolean r4) {
            r2 = this;
            float r0 = r2.scrollToBeConsumed
            float r1 = r3.getConsumedScroll()
            float r0 = r0 - r1
            r2.scrollToBeConsumed = r0
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r2.layoutInfoState
            r0.setValue(r3)
            if (r4 == 0) goto L1a
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r4 = r2.scrollPosition
            int[] r0 = r3.getFirstVisibleItemScrollOffsets()
            r4.updateScrollOffset(r0)
            goto L25
        L1a:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r4 = r2.scrollPosition
            r4.updateFromMeasureResult(r3)
            r4 = r3
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r4 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo) r4
            r2.cancelPrefetchIfVisibleItemsChanged(r4)
        L25:
            boolean r4 = r3.getCanScrollBackward()
            r2.setCanScrollBackward(r4)
            boolean r3 = r3.getCanScrollForward()
            r2.setCanScrollForward(r3)
            int r3 = r2.measurePassCount
            int r3 = r3 + 1
            r2.measurePassCount = r3
            return
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public float dispatchRawDelta(float r2) {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            float r2 = r0.dispatchRawDelta(r2)
            return r2
    }

    public final androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier getAwaitLayoutModifier$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r0 = r1.awaitLayoutModifier
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo getBeyondBoundsInfo$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r0 = r1.beyondBoundsInfo
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollBackward() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollBackward$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollForward() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollForward$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final int getFirstVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getIndex()
            return r0
    }

    public final int getFirstVisibleItemScrollOffset() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getScrollOffset()
            return r0
    }

    public final androidx.compose.foundation.interaction.InteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.mutableInteractionSource
            androidx.compose.foundation.interaction.InteractionSource r0 = (androidx.compose.foundation.interaction.InteractionSource) r0
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> getItemAnimator$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r0 = r1.itemAnimator
            return r0
    }

    public final int getLaneCount$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r0.getSlots()
            int[] r0 = r0.getSizes()
            int r0 = r0.length
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo getLaneInfo$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo r0 = r1.laneInfo
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledBackward() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.getLastScrolledBackward()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledForward() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.getLastScrolledForward()
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo getLayoutInfo() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo) r0
            return r0
    }

    public final int getMeasurePassCount$foundation_release() {
            r1 = this;
            int r0 = r1.measurePassCount
            return r0
    }

    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m899getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.measurementScopeInvalidator
            return r0
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getMutableInteractionSource$foundation_release() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.mutableInteractionSource
            return r0
    }

    public final kotlin.ranges.IntRange getNearestRange$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r1.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.ranges.IntRange r0 = (kotlin.ranges.IntRange) r0
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList getPinnedItems$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r0 = r1.pinnedItems
            return r0
    }

    /* renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m900getPlacementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.placementScopeInvalidator
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState getPrefetchState$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r1.prefetchState
            return r0
    }

    public final boolean getPrefetchingEnabled$foundation_release() {
            r1 = this;
            boolean r0 = r1.prefetchingEnabled
            return r0
    }

    public final androidx.compose.ui.layout.Remeasurement getRemeasurement$foundation_release() {
            r1 = this;
            androidx.compose.ui.layout.Remeasurement r0 = r1.remeasurement
            return r0
    }

    public final androidx.compose.ui.layout.RemeasurementModifier getRemeasurementModifier$foundation_release() {
            r1 = this;
            androidx.compose.ui.layout.RemeasurementModifier r0 = r1.remeasurementModifier
            return r0
    }

    public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition getScrollPosition$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r1.scrollPosition
            return r0
    }

    public final float getScrollToBeConsumed$foundation_release() {
            r1 = this;
            float r0 = r1.scrollToBeConsumed
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.isScrollInProgress()
            return r0
    }

    public final void requestScrollToItem(int r8, int r9) {
            r7 = this;
            boolean r0 = r7.isScrollInProgress()
            if (r0 == 0) goto L21
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r0 = r7.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r0
            kotlinx.coroutines.CoroutineScope r1 = r0.getCoroutineScope()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$requestScrollToItem$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$requestScrollToItem$1
            r2 = 0
            r0.<init>(r7, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L21:
            r0 = 0
            r7.snapToItemInternal$foundation_release(r8, r9, r0)
            return
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L5a
            return r1
        L5a:
            r2 = r5
        L5b:
            androidx.compose.foundation.gestures.ScrollableState r8 = r2.scrollableState
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.scroll(r6, r7, r0)
            if (r6 != r1) goto L6d
            return r1
        L6d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    public final java.lang.Object scrollToItem(int r7, int r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r6 = this;
            r0 = r6
            androidx.compose.foundation.gestures.ScrollableState r0 = (androidx.compose.foundation.gestures.ScrollableState) r0
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2
            r2 = 0
            r1.<init>(r6, r7, r8, r2)
            r2 = r1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r4 = 1
            r5 = 0
            r1 = 0
            r3 = r9
            java.lang.Object r7 = androidx.compose.foundation.gestures.ScrollableState.scroll$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L1b
            return r7
        L1b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final void setMeasurePassCount$foundation_release(int r1) {
            r0 = this;
            r0.measurePassCount = r1
            return
    }

    public final void setPrefetchingEnabled$foundation_release(boolean r1) {
            r0 = this;
            r0.prefetchingEnabled = r1
            return
    }

    public final void snapToItemInternal$foundation_release(int r6, int r7, boolean r8) {
            r5 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r5.scrollPosition
            int r0 = r0.getIndex()
            r1 = 0
            if (r0 != r6) goto L14
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r5.scrollPosition
            int r0 = r0.getScrollOffset()
            if (r0 == r7) goto L12
            goto L14
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = 1
        L15:
            if (r0 == 0) goto L1c
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> r2 = r5.itemAnimator
            r2.reset()
        L1c:
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> r2 = r5.layoutInfoState
            java.lang.Object r2 = r2.getValue()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult) r2
            r3 = r2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo r3 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo) r3
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemInfo r3 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt.findVisibleItem(r3, r6)
            if (r3 == 0) goto L64
            if (r0 == 0) goto L64
            androidx.compose.foundation.gestures.Orientation r6 = r2.getOrientation()
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r6 != r0) goto L40
            long r3 = r3.mo880getOffsetnOccac()
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            goto L48
        L40:
            long r3 = r3.mo880getOffsetnOccac()
            int r6 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
        L48:
            int r6 = r6 + r7
            int[] r7 = r2.getFirstVisibleItemScrollOffsets()
            int r7 = r7.length
            int[] r0 = new int[r7]
        L50:
            if (r1 >= r7) goto L5e
            int[] r3 = r2.getFirstVisibleItemScrollOffsets()
            r3 = r3[r1]
            int r3 = r3 + r6
            r0[r1] = r3
            int r1 = r1 + 1
            goto L50
        L5e:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r6 = r5.scrollPosition
            r6.updateScrollOffset(r0)
            goto L69
        L64:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r5.scrollPosition
            r0.requestPositionAndForgetLastKnownKey(r6, r7)
        L69:
            if (r8 == 0) goto L73
            androidx.compose.ui.layout.Remeasurement r6 = r5.remeasurement
            if (r6 == 0) goto L78
            r6.forceRemeasure()
            goto L78
        L73:
            androidx.compose.runtime.MutableState<kotlin.Unit> r6 = r5.measurementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r6)
        L78:
            return
    }

    public final int[] updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r2, int[] r3) {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScrollPosition r0 = r1.scrollPosition
            int[] r2 = r0.updateScrollPositionIfTheFirstItemWasMoved(r2, r3)
            return r2
    }
}
