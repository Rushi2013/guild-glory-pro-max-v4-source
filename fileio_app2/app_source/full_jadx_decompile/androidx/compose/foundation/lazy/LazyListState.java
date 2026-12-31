package androidx.compose.foundation.lazy;
/* compiled from: LazyListState.kt */
@kotlin.Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u009b\u00012\u00020\u0001:\u0002\u009b\u0001B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010t\u001a\u00020u2\b\b\u0001\u0010v\u001a\u00020\u00032\b\b\u0002\u0010w\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010xJ'\u0010y\u001a\u00020u2\u0006\u0010z\u001a\u00020E2\u0006\u0010{\u001a\u00020\u00182\b\b\u0002\u0010|\u001a\u00020\u0018H\u0000¢\u0006\u0002\b}J\u0010\u0010~\u001a\u00020\u000b2\u0006\u0010\u007f\u001a\u00020\u000bH\u0016J\u0019\u0010\u0080\u0001\u001a\u00020u2\u0006\u0010\u007f\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020@H\u0002J\u0018\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0082\u0001\u001a\u00020\u000bH\u0000¢\u0006\u0003\b\u0083\u0001J\u001b\u0010\u0084\u0001\u001a\u00020u2\b\b\u0001\u0010v\u001a\u00020\u00032\b\b\u0002\u0010w\u001a\u00020\u0003JI\u0010\u0085\u0001\u001a\u00020u2\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012-\u0010\u0088\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020u0\u008b\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010\u0089\u0001¢\u0006\u0003\b\u008d\u0001H\u0096@¢\u0006\u0003\u0010\u008e\u0001J#\u0010\u008f\u0001\u001a\u00020u2\b\b\u0001\u0010v\u001a\u00020\u00032\b\b\u0002\u0010w\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010xJ(\u0010\u0090\u0001\u001a\u00020u2\u0006\u0010v\u001a\u00020\u00032\u0006\u0010w\u001a\u00020\u00032\u0007\u0010\u0091\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0003\b\u0092\u0001J#\u0010\u0093\u0001\u001a\u00020u2\u0006\u0010\u007f\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\"\u0010\u0096\u0001\u001a\u00020\u00032\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u009a\u0001R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR+\u0010 \u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\u0014\u0010$\u001a\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010)R\u001e\u0010+\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010-\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u000202X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u001bR\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020807X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u001bR\u0014\u0010=\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001bR\u0011\u0010?\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010F\u001a\u00020GX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\bH\u0010IR\u001b\u0010J\u001a\u00020K8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bN\u0010O*\u0004\bL\u0010MR\u001e\u0010P\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010)R\u0014\u0010R\u001a\u00020SX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u001c\u0010V\u001a\u00020GX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\bW\u0010IR\"\u0010X\u001a\u0004\u0018\u00010E2\b\u0010\u0017\u001a\u0004\u0018\u00010E@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u000e\u0010[\u001a\u00020\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010]\u001a\u00020^X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010a\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u001b\"\u0004\bc\u0010\u001dR\"\u0010e\u001a\u0004\u0018\u00010d2\b\u0010\u0017\u001a\u0004\u0018\u00010d@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0014\u0010h\u001a\u00020iX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0014\u0010l\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u000e\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010q\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\br\u0010nR\u000e\u0010s\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009c\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "firstVisibleItemIndex", "", "firstVisibleItemScrollOffset", "(II)V", "prefetchStrategy", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "(IILandroidx/compose/foundation/lazy/LazyListPrefetchStrategy;)V", "_scrollDeltaBetweenPasses", "Landroidx/compose/animation/core/AnimationState;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "animateScrollScope", "Landroidx/compose/foundation/lazy/LazyListAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "getFirstVisibleItemIndex", "()I", "getFirstVisibleItemScrollOffset", "hasLookaheadPassOccurred", "getHasLookaheadPassOccurred$foundation_release", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isScrollInProgress", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "layoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "measurementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/LazyListState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numMeasurePasses", "getNumMeasurePasses$foundation_release", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "postLookaheadLayoutInfo", "getPostLookaheadLayoutInfo$foundation_release", "()Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "prefetchScope", "Landroidx/compose/foundation/lazy/LazyListPrefetchScope;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollDeltaBetweenPasses", "getScrollDeltaBetweenPasses$foundation_release", "()F", "scrollPosition", "Landroidx/compose/foundation/lazy/LazyListScrollPosition;", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "scrollableState", "animateScrollToItem", "", "index", "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "isLookingAhead", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "dispatchRawDelta", "delta", "notifyPrefetchOnScroll", "onScroll", "distance", "onScroll$foundation_release", "requestScrollToItem", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "snapToItemIndexInternal", "forceRemeasure", "snapToItemIndexInternal$foundation_release", "updateScrollDeltaForPostLookahead", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.LazyListState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.LazyListState, ?> Saver = null;
    private androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> _scrollDeltaBetweenPasses;
    private final androidx.compose.foundation.lazy.LazyListAnimateScrollScope animateScrollScope;
    private final androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier awaitLayoutModifier;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final androidx.compose.runtime.MutableState canScrollBackward$delegate;
    private final androidx.compose.runtime.MutableState canScrollForward$delegate;
    private boolean hasLookaheadPassOccurred;
    private final androidx.compose.foundation.interaction.MutableInteractionSource internalInteractionSource;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> itemAnimator;
    private final androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> layoutInfoState;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> measurementScopeInvalidator;
    private int numMeasurePasses;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList pinnedItems;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> placementScopeInvalidator;
    private androidx.compose.foundation.lazy.LazyListMeasureResult postLookaheadLayoutInfo;
    private final androidx.compose.foundation.lazy.LazyListPrefetchScope prefetchScope;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;
    private final androidx.compose.foundation.lazy.LazyListPrefetchStrategy prefetchStrategy;
    private boolean prefetchingEnabled;
    private androidx.compose.ui.layout.Remeasurement remeasurement;
    private final androidx.compose.ui.layout.RemeasurementModifier remeasurementModifier;
    private final androidx.compose.foundation.lazy.LazyListScrollPosition scrollPosition;
    private float scrollToBeConsumed;
    private final androidx.compose.foundation.gestures.ScrollableState scrollableState;

    /* compiled from: LazyListState.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bR\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/LazyListState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "saver", "prefetchStrategy", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "saver$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.LazyListState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.lazy.LazyListState.access$getSaver$cp()
                return r0
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.LazyListState, ?> saver$foundation_release(androidx.compose.foundation.lazy.LazyListPrefetchStrategy r3) {
                r2 = this;
                androidx.compose.foundation.lazy.LazyListState$Companion$saver$3 r0 = androidx.compose.foundation.lazy.LazyListState$Companion$saver$3.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.foundation.lazy.LazyListState$Companion$saver$4 r1 = new androidx.compose.foundation.lazy.LazyListState$Companion$saver$4
                r1.<init>(r3)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.foundation.lazy.LazyListState$Companion r0 = new androidx.compose.foundation.lazy.LazyListState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.LazyListState.Companion = r0
            androidx.compose.foundation.lazy.LazyListState$Companion$Saver$1 r0 = androidx.compose.foundation.lazy.LazyListState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.lazy.LazyListState$Companion$Saver$2 r1 = androidx.compose.foundation.lazy.LazyListState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.foundation.lazy.LazyListState.Saver = r0
            return
    }

    public LazyListState() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public LazyListState(int r4, int r5) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r0 = androidx.compose.foundation.lazy.LazyListPrefetchStrategyKt.LazyListPrefetchStrategy$default(r2, r0, r1)
            r3.<init>(r4, r5, r0)
            return
    }

    public /* synthetic */ LazyListState(int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    public LazyListState(int r11, int r12, androidx.compose.foundation.lazy.LazyListPrefetchStrategy r13) {
            r10 = this;
            r10.<init>()
            r10.prefetchStrategy = r13
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = new androidx.compose.foundation.lazy.LazyListScrollPosition
            r0.<init>(r11, r12)
            r10.scrollPosition = r0
            androidx.compose.foundation.lazy.LazyListAnimateScrollScope r12 = new androidx.compose.foundation.lazy.LazyListAnimateScrollScope
            r12.<init>(r10)
            r10.animateScrollScope = r12
            androidx.compose.foundation.lazy.LazyListMeasureResult r12 = androidx.compose.foundation.lazy.LazyListStateKt.access$getEmptyLazyListMeasureResult$p()
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r12 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r12, r1)
            r10.layoutInfoState = r12
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r10.internalInteractionSource = r12
            androidx.compose.foundation.lazy.LazyListState$scrollableState$1 r12 = new androidx.compose.foundation.lazy.LazyListState$scrollableState$1
            r12.<init>(r10)
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.foundation.gestures.ScrollableState r12 = androidx.compose.foundation.gestures.ScrollableStateKt.ScrollableState(r12)
            r10.scrollableState = r12
            r12 = 1
            r10.prefetchingEnabled = r12
            androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1 r1 = new androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1
            r1.<init>(r10)
            androidx.compose.ui.layout.RemeasurementModifier r1 = (androidx.compose.ui.layout.RemeasurementModifier) r1
            r10.remeasurementModifier = r1
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r1 = new androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier
            r1.<init>()
            r10.awaitLayoutModifier = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator
            r1.<init>()
            r10.itemAnimator = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo
            r1.<init>()
            r10.beyondBoundsInfo = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r13 = r13.getPrefetchScheduler()
            androidx.compose.foundation.lazy.LazyListState$prefetchState$1 r2 = new androidx.compose.foundation.lazy.LazyListState$prefetchState$1
            r2.<init>(r10, r11)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.<init>(r13, r2)
            r10.prefetchState = r1
            androidx.compose.foundation.lazy.LazyListState$prefetchScope$1 r11 = new androidx.compose.foundation.lazy.LazyListState$prefetchScope$1
            r11.<init>(r10)
            androidx.compose.foundation.lazy.LazyListPrefetchScope r11 = (androidx.compose.foundation.lazy.LazyListPrefetchScope) r11
            r10.prefetchScope = r11
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r11 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList
            r11.<init>()
            r10.pinnedItems = r11
            r0.getNearestRangeState()
            r11 = 0
            androidx.compose.runtime.MutableState r13 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r11, r12, r11)
            r10.measurementScopeInvalidator = r13
            r13 = 0
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            r0 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r11, r0, r11)
            r10.canScrollForward$delegate = r1
            androidx.compose.runtime.MutableState r13 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r11, r0, r11)
            r10.canScrollBackward$delegate = r13
            androidx.compose.runtime.MutableState r11 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r11, r12, r11)
            r10.placementScopeInvalidator = r11
            kotlin.jvm.internal.FloatCompanionObject r11 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r0 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r11)
            r11 = 0
            java.lang.Float r2 = java.lang.Float.valueOf(r11)
            r8 = 56
            r9 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r1 = r2
            androidx.compose.animation.core.AnimationState r11 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r0, r1, r2, r3, r5, r7, r8, r9)
            r10._scrollDeltaBetweenPasses = r11
            return
    }

    public /* synthetic */ LazyListState(int r2, int r3, androidx.compose.foundation.lazy.LazyListPrefetchStrategy r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L15
            r4 = 0
            r5 = 1
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r4 = androidx.compose.foundation.lazy.LazyListPrefetchStrategyKt.LazyListPrefetchStrategy$default(r0, r5, r4)
        L15:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$getLayoutInfoState$p(androidx.compose.foundation.lazy.LazyListState r0) {
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r0 = r0.layoutInfoState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.LazyListPrefetchStrategy access$getPrefetchStrategy$p(androidx.compose.foundation.lazy.LazyListState r0) {
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r0 = r0.prefetchStrategy
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.LazyListState, ?> r0 = androidx.compose.foundation.lazy.LazyListState.Saver
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationState access$get_scrollDeltaBetweenPasses$p(androidx.compose.foundation.lazy.LazyListState r0) {
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0._scrollDeltaBetweenPasses
            return r0
    }

    public static final /* synthetic */ void access$setRemeasurement$p(androidx.compose.foundation.lazy.LazyListState r0, androidx.compose.ui.layout.Remeasurement r1) {
            r0.remeasurement = r1
            return
    }

    public static /* synthetic */ java.lang.Object animateScrollToItem$default(androidx.compose.foundation.lazy.LazyListState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.animateScrollToItem(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(androidx.compose.foundation.lazy.LazyListState r0, androidx.compose.foundation.lazy.LazyListMeasureResult r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.applyMeasureResult$foundation_release(r1, r2, r3)
            return
    }

    private static java.lang.Object getNearestRange$foundation_release$delegate(androidx.compose.foundation.lazy.LazyListState r0) {
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r0.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            return r0
    }

    private final void notifyPrefetchOnScroll(float r3, androidx.compose.foundation.lazy.LazyListLayoutInfo r4) {
            r2 = this;
            boolean r0 = r2.prefetchingEnabled
            if (r0 == 0) goto Lb
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r0 = r2.prefetchStrategy
            androidx.compose.foundation.lazy.LazyListPrefetchScope r1 = r2.prefetchScope
            r0.onScroll(r1, r3, r4)
        Lb:
            return
    }

    public static /* synthetic */ void requestScrollToItem$default(androidx.compose.foundation.lazy.LazyListState r0, int r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.requestScrollToItem(r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object scrollToItem$default(androidx.compose.foundation.lazy.LazyListState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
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

    private final void updateScrollDeltaForPostLookahead(float r25, androidx.compose.ui.unit.Density r26, kotlinx.coroutines.CoroutineScope r27) {
            r24 = this;
            r1 = r24
            r0 = r25
            float r2 = androidx.compose.foundation.lazy.LazyListStateKt.access$getDeltaThresholdForScrollAnimation$p()
            r3 = r26
            float r2 = r3.mo373toPx0680j_4(r2)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L13
            return
        L13:
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r3 = r2.getCurrentThreadSnapshot()
            r4 = 0
            if (r3 == 0) goto L21
            kotlin.jvm.functions.Function1 r5 = r3.getReadObserver()
            goto L22
        L21:
            r5 = r4
        L22:
            androidx.compose.runtime.snapshots.Snapshot r6 = r2.makeCurrentNonObservable(r3)
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r7 = r1._scrollDeltaBetweenPasses     // Catch: java.lang.Throwable -> L95
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L95
            java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L95
            float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> L95
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r8 = r1._scrollDeltaBetweenPasses     // Catch: java.lang.Throwable -> L95
            boolean r8 = r8.isRunning()     // Catch: java.lang.Throwable -> L95
            if (r8 == 0) goto L61
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r9 = r1._scrollDeltaBetweenPasses     // Catch: java.lang.Throwable -> L95
            float r10 = r7 - r0
            r17 = 30
            r18 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            androidx.compose.animation.core.AnimationState r0 = androidx.compose.animation.core.AnimationStateKt.copy$default(r9, r10, r11, r12, r14, r16, r17, r18)     // Catch: java.lang.Throwable -> L95
            r1._scrollDeltaBetweenPasses = r0     // Catch: java.lang.Throwable -> L95
            androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$1 r0 = new androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$1     // Catch: java.lang.Throwable -> L95
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L95
            r10 = r0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10     // Catch: java.lang.Throwable -> L95
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            r7 = r27
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L95
            goto L91
        L61:
            androidx.compose.animation.core.AnimationState r7 = new androidx.compose.animation.core.AnimationState     // Catch: java.lang.Throwable -> L95
            kotlin.jvm.internal.FloatCompanionObject r8 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE     // Catch: java.lang.Throwable -> L95
            androidx.compose.animation.core.TwoWayConverter r14 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r8)     // Catch: java.lang.Throwable -> L95
            float r0 = -r0
            java.lang.Float r15 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L95
            r22 = 60
            r23 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r13 = r7
            r13.<init>(r14, r15, r16, r17, r19, r21, r22, r23)     // Catch: java.lang.Throwable -> L95
            r1._scrollDeltaBetweenPasses = r7     // Catch: java.lang.Throwable -> L95
            androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2 r0 = new androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2     // Catch: java.lang.Throwable -> L95
            r0.<init>(r1, r4)     // Catch: java.lang.Throwable -> L95
            r10 = r0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10     // Catch: java.lang.Throwable -> L95
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            r7 = r27
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L95
        L91:
            r2.restoreNonObservable(r3, r6, r5)
            return
        L95:
            r0 = move-exception
            r2.restoreNonObservable(r3, r6, r5)
            throw r0
    }

    public final java.lang.Object animateScrollToItem(int r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            androidx.compose.foundation.lazy.LazyListAnimateScrollScope r0 = r7.animateScrollScope
            r1 = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope) r1
            r4 = 100
            androidx.compose.ui.unit.Density r5 = r7.getDensity$foundation_release()
            r2 = r8
            r3 = r9
            r6 = r10
            java.lang.Object r8 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem(r1, r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final void applyMeasureResult$foundation_release(androidx.compose.foundation.lazy.LazyListMeasureResult r4, boolean r5, boolean r6) {
            r3 = this;
            if (r5 != 0) goto L9
            boolean r0 = r3.hasLookaheadPassOccurred
            if (r0 == 0) goto L9
            r3.postLookaheadLayoutInfo = r4
            goto L5f
        L9:
            r0 = 1
            if (r5 == 0) goto Le
            r3.hasLookaheadPassOccurred = r0
        Le:
            boolean r1 = r4.getCanScrollBackward()
            r3.setCanScrollBackward(r1)
            boolean r1 = r4.getCanScrollForward()
            r3.setCanScrollForward(r1)
            float r1 = r3.scrollToBeConsumed
            float r2 = r4.getConsumedScroll()
            float r1 = r1 - r2
            r3.scrollToBeConsumed = r1
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r1 = r3.layoutInfoState
            r1.setValue(r4)
            if (r6 == 0) goto L36
            androidx.compose.foundation.lazy.LazyListScrollPosition r6 = r3.scrollPosition
            int r1 = r4.getFirstVisibleItemScrollOffset()
            r6.updateScrollOffset(r1)
            goto L49
        L36:
            androidx.compose.foundation.lazy.LazyListScrollPosition r6 = r3.scrollPosition
            r6.updateFromMeasureResult(r4)
            boolean r6 = r3.prefetchingEnabled
            if (r6 == 0) goto L49
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r6 = r3.prefetchStrategy
            androidx.compose.foundation.lazy.LazyListPrefetchScope r1 = r3.prefetchScope
            r2 = r4
            androidx.compose.foundation.lazy.LazyListLayoutInfo r2 = (androidx.compose.foundation.lazy.LazyListLayoutInfo) r2
            r6.onVisibleItemsUpdated(r1, r2)
        L49:
            if (r5 == 0) goto L5a
            float r5 = r4.getScrollBackAmount()
            androidx.compose.ui.unit.Density r6 = r4.getDensity()
            kotlinx.coroutines.CoroutineScope r4 = r4.getCoroutineScope()
            r3.updateScrollDeltaForPostLookahead(r5, r6, r4)
        L5a:
            int r4 = r3.numMeasurePasses
            int r4 = r4 + r0
            r3.numMeasurePasses = r4
        L5f:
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

    public final androidx.compose.ui.unit.Density getDensity$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.LazyListMeasureResult r0 = (androidx.compose.foundation.lazy.LazyListMeasureResult) r0
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            return r0
    }

    public final int getFirstVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getIndex()
            return r0
    }

    public final int getFirstVisibleItemScrollOffset() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getScrollOffset()
            return r0
    }

    public final boolean getHasLookaheadPassOccurred$foundation_release() {
            r1 = this;
            boolean r0 = r1.hasLookaheadPassOccurred
            return r0
    }

    public final androidx.compose.foundation.interaction.InteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.internalInteractionSource
            androidx.compose.foundation.interaction.InteractionSource r0 = (androidx.compose.foundation.interaction.InteractionSource) r0
            return r0
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getInternalInteractionSource$foundation_release() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.internalInteractionSource
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> getItemAnimator$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r0 = r1.itemAnimator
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

    public final androidx.compose.foundation.lazy.LazyListLayoutInfo getLayoutInfo() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.LazyListLayoutInfo r0 = (androidx.compose.foundation.lazy.LazyListLayoutInfo) r0
            return r0
    }

    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m798getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.measurementScopeInvalidator
            return r0
    }

    public final kotlin.ranges.IntRange getNearestRange$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.ranges.IntRange r0 = (kotlin.ranges.IntRange) r0
            return r0
    }

    public final int getNumMeasurePasses$foundation_release() {
            r1 = this;
            int r0 = r1.numMeasurePasses
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList getPinnedItems$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r0 = r1.pinnedItems
            return r0
    }

    /* renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m799getPlacementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.placementScopeInvalidator
            return r0
    }

    public final androidx.compose.foundation.lazy.LazyListMeasureResult getPostLookaheadLayoutInfo$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListMeasureResult r0 = r1.postLookaheadLayoutInfo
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

    public final float getScrollDeltaBetweenPasses$foundation_release() {
            r1 = this;
            androidx.compose.animation.core.AnimationState<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1._scrollDeltaBetweenPasses
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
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

    public final float onScroll$foundation_release(float r9) {
            r8 = this;
            r0 = 0
            int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lb
            boolean r1 = r8.getCanScrollForward()
            if (r1 == 0) goto L15
        Lb:
            int r1 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r1 <= 0) goto L16
            boolean r1 = r8.getCanScrollBackward()
            if (r1 != 0) goto L16
        L15:
            return r0
        L16:
            float r1 = r8.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L86
            float r1 = r8.scrollToBeConsumed
            float r1 = r1 + r9
            r8.scrollToBeConsumed = r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L75
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r1 = r8.layoutInfoState
            java.lang.Object r1 = r1.getValue()
            androidx.compose.foundation.lazy.LazyListMeasureResult r1 = (androidx.compose.foundation.lazy.LazyListMeasureResult) r1
            float r3 = r8.scrollToBeConsumed
            int r4 = java.lang.Math.round(r3)
            androidx.compose.foundation.lazy.LazyListMeasureResult r5 = r8.postLookaheadLayoutInfo
            boolean r6 = r8.hasLookaheadPassOccurred
            r7 = 1
            r6 = r6 ^ r7
            boolean r6 = r1.tryToApplyScrollWithoutRemeasure(r4, r6)
            if (r6 == 0) goto L4f
            if (r5 == 0) goto L4f
            boolean r6 = r5.tryToApplyScrollWithoutRemeasure(r4, r7)
        L4f:
            if (r6 == 0) goto L64
            boolean r4 = r8.hasLookaheadPassOccurred
            r8.applyMeasureResult$foundation_release(r1, r4, r7)
            androidx.compose.runtime.MutableState<kotlin.Unit> r4 = r8.placementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r4)
            float r4 = r8.scrollToBeConsumed
            float r3 = r3 - r4
            androidx.compose.foundation.lazy.LazyListLayoutInfo r1 = (androidx.compose.foundation.lazy.LazyListLayoutInfo) r1
            r8.notifyPrefetchOnScroll(r3, r1)
            goto L75
        L64:
            androidx.compose.ui.layout.Remeasurement r1 = r8.remeasurement
            if (r1 == 0) goto L6b
            r1.forceRemeasure()
        L6b:
            float r1 = r8.scrollToBeConsumed
            float r3 = r3 - r1
            androidx.compose.foundation.lazy.LazyListLayoutInfo r1 = r8.getLayoutInfo()
            r8.notifyPrefetchOnScroll(r3, r1)
        L75:
            float r1 = r8.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L80
            return r9
        L80:
            float r1 = r8.scrollToBeConsumed
            float r9 = r9 - r1
            r8.scrollToBeConsumed = r0
            return r9
        L86:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "entered drag with non-zero pending scroll: "
            r9.<init>(r0)
            float r0 = r8.scrollToBeConsumed
            java.lang.StringBuilder r9 = r9.append(r0)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
    }

    public final void requestScrollToItem(int r8, int r9) {
            r7 = this;
            boolean r0 = r7.isScrollInProgress()
            if (r0 == 0) goto L21
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.LazyListMeasureResult> r0 = r7.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.LazyListMeasureResult r0 = (androidx.compose.foundation.lazy.LazyListMeasureResult) r0
            kotlinx.coroutines.CoroutineScope r1 = r0.getCoroutineScope()
            androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1 r0 = new androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1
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
            r7.snapToItemIndexInternal$foundation_release(r8, r9, r0)
            return
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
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
            androidx.compose.foundation.lazy.LazyListState r2 = (androidx.compose.foundation.lazy.LazyListState) r2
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
            androidx.compose.foundation.lazy.LazyListState$scrollToItem$2 r1 = new androidx.compose.foundation.lazy.LazyListState$scrollToItem$2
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

    public final void setPrefetchingEnabled$foundation_release(boolean r1) {
            r0 = this;
            r0.prefetchingEnabled = r1
            return
    }

    public final void snapToItemIndexInternal$foundation_release(int r2, int r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getIndex()
            if (r0 != r2) goto L10
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getScrollOffset()
            if (r0 == r3) goto L15
        L10:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.LazyListMeasuredItem> r0 = r1.itemAnimator
            r0.reset()
        L15:
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            r0.requestPositionAndForgetLastKnownKey(r2, r3)
            if (r4 == 0) goto L24
            androidx.compose.ui.layout.Remeasurement r2 = r1.remeasurement
            if (r2 == 0) goto L29
            r2.forceRemeasure()
            goto L29
        L24:
            androidx.compose.runtime.MutableState<kotlin.Unit> r2 = r1.measurementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r2)
        L29:
            return
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.LazyListItemProvider r2, int r3) {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListScrollPosition r0 = r1.scrollPosition
            int r2 = r0.updateScrollPositionIfTheFirstItemWasMoved(r2, r3)
            return r2
    }
}
