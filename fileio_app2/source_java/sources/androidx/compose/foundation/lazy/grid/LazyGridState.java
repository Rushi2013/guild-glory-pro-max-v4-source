package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridState.kt */
@kotlin.Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0091\u00012\u00020\u0001:\u0002\u0091\u0001B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B%\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010n\u001a\u00020o2\b\b\u0001\u0010p\u001a\u00020\u00032\b\b\u0002\u0010q\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010rJ\u001f\u0010s\u001a\u00020o2\u0006\u0010t\u001a\u00020?2\b\b\u0002\u0010u\u001a\u00020\u0014H\u0000¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020g2\u0006\u0010x\u001a\u00020gH\u0016J\u0018\u0010y\u001a\u00020o2\u0006\u0010x\u001a\u00020g2\u0006\u00109\u001a\u00020:H\u0002J\u0015\u0010z\u001a\u00020g2\u0006\u0010{\u001a\u00020gH\u0000¢\u0006\u0002\b|J\u001a\u0010}\u001a\u00020o2\b\b\u0001\u0010p\u001a\u00020\u00032\b\b\u0002\u0010q\u001a\u00020\u0003JG\u0010~\u001a\u00020o2\u0007\u0010\u007f\u001a\u00030\u0080\u00012-\u0010\u0081\u0001\u001a(\b\u0001\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020o0\u0084\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0082\u0001¢\u0006\u0003\b\u0086\u0001H\u0096@¢\u0006\u0003\u0010\u0087\u0001J#\u0010\u0088\u0001\u001a\u00020o2\b\b\u0001\u0010p\u001a\u00020\u00032\b\b\u0002\u0010q\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010rJ(\u0010\u0089\u0001\u001a\u00020o2\u0006\u0010p\u001a\u00020\u00032\u0006\u0010q\u001a\u00020\u00032\u0007\u0010\u008a\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0003\b\u008b\u0001J\"\u0010\u008c\u0001\u001a\u00020\u00032\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u0003H\u0000¢\u0006\u0003\b\u0090\u0001R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u0014\u0010 \u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010%R\u0011\u0010'\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0017R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0017R\u0014\u00107\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0017R\u0011\u00109\u001a\u00020:8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010@\u001a\u00020AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\bB\u0010CR\u001b\u0010D\u001a\u00020E8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bH\u0010I*\u0004\bF\u0010GR\u001e\u0010J\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bK\u0010%R\u0014\u0010L\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010%R\u0014\u0010N\u001a\u00020OX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u001c\u0010R\u001a\u00020AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\bS\u0010CR\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\u00020WX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010Z\u001a\u00020\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0017\"\u0004\b\\\u0010\u0019R\"\u0010^\u001a\u0004\u0018\u00010]2\b\u0010\u0013\u001a\u0004\u0018\u00010]@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u0014\u0010a\u001a\u00020bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u000e\u0010e\u001a\u00020fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010h\u001a\u00020g2\u0006\u0010\u0013\u001a\u00020g@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bi\u0010jR\u000e\u0010k\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010l\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0092\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "firstVisibleItemIndex", "", "firstVisibleItemScrollOffset", "(II)V", "prefetchStrategy", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "(IILandroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;)V", "animateScrollScope", "Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "getFirstVisibleItemIndex", "()I", "getFirstVisibleItemScrollOffset", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isScrollInProgress", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "getItemAnimator$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "layoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfoState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "measurementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numMeasurePasses", "getNumMeasurePasses$foundation_release", "numOfItemsToTeleport", "getNumOfItemsToTeleport", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedItems$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "prefetchScope", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchScope;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollPosition", "Landroidx/compose/foundation/lazy/grid/LazyGridScrollPosition;", "", "scrollToBeConsumed", "getScrollToBeConsumed$foundation_release", "()F", "scrollableState", "slotsPerLine", "getSlotsPerLine$foundation_release", "animateScrollToItem", "", "index", "scrollOffset", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "dispatchRawDelta", "delta", "notifyPrefetchOnScroll", "onScroll", "distance", "onScroll$foundation_release", "requestScrollToItem", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToItem", "snapToItemIndexInternal", "forceRemeasure", "snapToItemIndexInternal$foundation_release", "updateScrollPositionIfTheFirstItemWasMoved", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "firstItemIndex", "updateScrollPositionIfTheFirstItemWasMoved$foundation_release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.grid.LazyGridState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.grid.LazyGridState, ?> Saver = null;
    private final androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope animateScrollScope;
    private final androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier awaitLayoutModifier;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final androidx.compose.runtime.MutableState canScrollBackward$delegate;
    private final androidx.compose.runtime.MutableState canScrollForward$delegate;
    private final androidx.compose.foundation.interaction.MutableInteractionSource internalInteractionSource;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> itemAnimator;
    private final androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> layoutInfoState;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> measurementScopeInvalidator;
    private int numMeasurePasses;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList pinnedItems;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> placementScopeInvalidator;
    private final androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope prefetchScope;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;
    private final androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy prefetchStrategy;
    private boolean prefetchingEnabled;
    private androidx.compose.ui.layout.Remeasurement remeasurement;
    private final androidx.compose.ui.layout.RemeasurementModifier remeasurementModifier;
    private final androidx.compose.foundation.lazy.grid.LazyGridScrollPosition scrollPosition;
    private float scrollToBeConsumed;
    private final androidx.compose.foundation.gestures.ScrollableState scrollableState;

    /* compiled from: LazyGridState.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bR\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "saver", "prefetchStrategy", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "saver$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.grid.LazyGridState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.lazy.grid.LazyGridState.access$getSaver$cp()
                return r0
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.grid.LazyGridState, ?> saver$foundation_release(androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r3) {
                r2 = this;
                androidx.compose.foundation.lazy.grid.LazyGridState$Companion$saver$3 r0 = androidx.compose.foundation.lazy.grid.LazyGridState$Companion$saver$3.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.foundation.lazy.grid.LazyGridState$Companion$saver$4 r1 = new androidx.compose.foundation.lazy.grid.LazyGridState$Companion$saver$4
                r1.<init>(r3)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.foundation.lazy.grid.LazyGridState$Companion r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.grid.LazyGridState.Companion = r0
            androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1 r0 = androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$2 r1 = androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.foundation.lazy.grid.LazyGridState.Saver = r0
            return
    }

    public LazyGridState() {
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

    public LazyGridState(int r4, int r5) {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r0 = androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategyKt.LazyGridPrefetchStrategy$default(r2, r0, r1)
            r3.<init>(r4, r5, r0)
            return
    }

    public /* synthetic */ LazyGridState(int r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    public LazyGridState(int r4, int r5, androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r6) {
            r3 = this;
            r3.<init>()
            r3.prefetchStrategy = r6
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = new androidx.compose.foundation.lazy.grid.LazyGridScrollPosition
            r0.<init>(r4, r5)
            r3.scrollPosition = r0
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r5 = androidx.compose.foundation.lazy.grid.LazyGridStateKt.access$getEmptyLazyGridLayoutInfo$p()
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r5, r1)
            r3.layoutInfoState = r5
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r3.internalInteractionSource = r5
            androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1 r5 = new androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1
            r5.<init>(r3)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.gestures.ScrollableState r5 = androidx.compose.foundation.gestures.ScrollableStateKt.ScrollableState(r5)
            r3.scrollableState = r5
            r5 = 1
            r3.prefetchingEnabled = r5
            androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1 r1 = new androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1
            r1.<init>(r3)
            androidx.compose.ui.layout.RemeasurementModifier r1 = (androidx.compose.ui.layout.RemeasurementModifier) r1
            r3.remeasurementModifier = r1
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r1 = new androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier
            r1.<init>()
            r3.awaitLayoutModifier = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator
            r1.<init>()
            r3.itemAnimator = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo
            r1.<init>()
            r3.beyondBoundsInfo = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r6 = r6.getPrefetchScheduler()
            androidx.compose.foundation.lazy.grid.LazyGridState$prefetchState$1 r2 = new androidx.compose.foundation.lazy.grid.LazyGridState$prefetchState$1
            r2.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.<init>(r6, r2)
            r3.prefetchState = r1
            androidx.compose.foundation.lazy.grid.LazyGridState$prefetchScope$1 r4 = new androidx.compose.foundation.lazy.grid.LazyGridState$prefetchScope$1
            r4.<init>(r3)
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope r4 = (androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope) r4
            r3.prefetchScope = r4
            androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope r4 = new androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope
            r4.<init>(r3)
            r3.animateScrollScope = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r4 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList
            r4.<init>()
            r3.pinnedItems = r4
            r0.getNearestRangeState()
            r4 = 0
            androidx.compose.runtime.MutableState r6 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r4, r5, r4)
            r3.placementScopeInvalidator = r6
            androidx.compose.runtime.MutableState r5 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r4, r5, r4)
            r3.measurementScopeInvalidator = r5
            r5 = 0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r4, r6, r4)
            r3.canScrollForward$delegate = r0
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r4, r6, r4)
            r3.canScrollBackward$delegate = r4
            return
    }

    public /* synthetic */ LazyGridState(int r2, int r3, androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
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
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r4 = androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategyKt.LazyGridPrefetchStrategy$default(r0, r5, r4)
        L15:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$getLayoutInfoState$p(androidx.compose.foundation.lazy.grid.LazyGridState r0) {
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r0.layoutInfoState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy access$getPrefetchStrategy$p(androidx.compose.foundation.lazy.grid.LazyGridState r0) {
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r0 = r0.prefetchStrategy
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.lazy.grid.LazyGridState, ?> r0 = androidx.compose.foundation.lazy.grid.LazyGridState.Saver
            return r0
    }

    public static final /* synthetic */ void access$setRemeasurement$p(androidx.compose.foundation.lazy.grid.LazyGridState r0, androidx.compose.ui.layout.Remeasurement r1) {
            r0.remeasurement = r1
            return
    }

    public static /* synthetic */ java.lang.Object animateScrollToItem$default(androidx.compose.foundation.lazy.grid.LazyGridState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 0
        L5:
            java.lang.Object r0 = r0.animateScrollToItem(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(androidx.compose.foundation.lazy.grid.LazyGridState r0, androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.applyMeasureResult$foundation_release(r1, r2)
            return
    }

    private static java.lang.Object getNearestRange$foundation_release$delegate(androidx.compose.foundation.lazy.grid.LazyGridState r0) {
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r0.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            return r0
    }

    private final int getNumOfItemsToTeleport() {
            r1 = this;
            int r0 = r1.getSlotsPerLine$foundation_release()
            int r0 = r0 * 100
            return r0
    }

    private final void notifyPrefetchOnScroll(float r3, androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r4) {
            r2 = this;
            boolean r0 = r2.prefetchingEnabled
            if (r0 == 0) goto Lb
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r0 = r2.prefetchStrategy
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope r1 = r2.prefetchScope
            r0.onScroll(r1, r3, r4)
        Lb:
            return
    }

    public static /* synthetic */ void requestScrollToItem$default(androidx.compose.foundation.lazy.grid.LazyGridState r0, int r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.requestScrollToItem(r1, r2)
            return
    }

    public static /* synthetic */ java.lang.Object scrollToItem$default(androidx.compose.foundation.lazy.grid.LazyGridState r0, int r1, int r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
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

    public final java.lang.Object animateScrollToItem(int r8, int r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope r0 = r7.animateScrollScope
            r1 = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope) r1
            int r4 = r7.getNumOfItemsToTeleport()
            androidx.compose.ui.unit.Density r5 = r7.getDensity$foundation_release()
            r2 = r8
            r3 = r9
            r6 = r10
            java.lang.Object r8 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem(r1, r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L1b
            return r8
        L1b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final void applyMeasureResult$foundation_release(androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r3, boolean r4) {
            r2 = this;
            float r0 = r2.scrollToBeConsumed
            float r1 = r3.getConsumedScroll()
            float r0 = r0 - r1
            r2.scrollToBeConsumed = r0
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r2.layoutInfoState
            r0.setValue(r3)
            boolean r0 = r3.getCanScrollBackward()
            r2.setCanScrollBackward(r0)
            boolean r0 = r3.getCanScrollForward()
            r2.setCanScrollForward(r0)
            if (r4 == 0) goto L28
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r4 = r2.scrollPosition
            int r3 = r3.getFirstVisibleLineScrollOffset()
            r4.updateScrollOffset(r3)
            goto L3a
        L28:
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r4 = r2.scrollPosition
            r4.updateFromMeasureResult(r3)
            boolean r4 = r2.prefetchingEnabled
            if (r4 == 0) goto L3a
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r4 = r2.prefetchStrategy
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchScope r0 = r2.prefetchScope
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r3 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r3
            r4.onVisibleItemsUpdated(r0, r3)
        L3a:
            int r3 = r2.numMeasurePasses
            int r3 = r3 + 1
            r2.numMeasurePasses = r3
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
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasureResult) r0
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            return r0
    }

    public final int getFirstVisibleItemIndex() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getIndex()
            return r0
    }

    public final int getFirstVisibleItemScrollOffset() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getScrollOffset()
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

    public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> getItemAnimator$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r0 = r1.itemAnimator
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

    public final androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo getLayoutInfo() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r0 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r0
            return r0
    }

    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m827getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.measurementScopeInvalidator
            return r0
    }

    public final kotlin.ranges.IntRange getNearestRange$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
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
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m828getPlacementScopeInvalidatorzYiylxw$foundation_release() {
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

    public final float getScrollToBeConsumed$foundation_release() {
            r1 = this;
            float r0 = r1.scrollToBeConsumed
            return r0
    }

    public final int getSlotsPerLine$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r1.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasureResult) r0
            int r0 = r0.getSlotsPerLine()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.isScrollInProgress()
            return r0
    }

    public final float onScroll$foundation_release(float r6) {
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
            if (r1 > 0) goto L77
            float r1 = r5.scrollToBeConsumed
            float r1 = r1 + r6
            r5.scrollToBeConsumed = r1
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L66
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r1 = r5.layoutInfoState
            java.lang.Object r1 = r1.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r1 = (androidx.compose.foundation.lazy.grid.LazyGridMeasureResult) r1
            float r3 = r5.scrollToBeConsumed
            int r4 = kotlin.math.MathKt.roundToInt(r3)
            boolean r4 = r1.tryToApplyScrollWithoutRemeasure(r4)
            if (r4 == 0) goto L55
            r4 = 1
            r5.applyMeasureResult$foundation_release(r1, r4)
            androidx.compose.runtime.MutableState<kotlin.Unit> r4 = r5.placementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r4)
            float r4 = r5.scrollToBeConsumed
            float r3 = r3 - r4
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r1 = (androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo) r1
            r5.notifyPrefetchOnScroll(r3, r1)
            goto L66
        L55:
            androidx.compose.ui.layout.Remeasurement r1 = r5.remeasurement
            if (r1 == 0) goto L5c
            r1.forceRemeasure()
        L5c:
            float r1 = r5.scrollToBeConsumed
            float r3 = r3 - r1
            androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r1 = r5.getLayoutInfo()
            r5.notifyPrefetchOnScroll(r3, r1)
        L66:
            float r1 = r5.scrollToBeConsumed
            float r1 = java.lang.Math.abs(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L71
            return r6
        L71:
            float r1 = r5.scrollToBeConsumed
            float r6 = r6 - r1
            r5.scrollToBeConsumed = r0
            return r6
        L77:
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

    public final void requestScrollToItem(int r8, int r9) {
            r7 = this;
            boolean r0 = r7.isScrollInProgress()
            if (r0 == 0) goto L21
            androidx.compose.runtime.MutableState<androidx.compose.foundation.lazy.grid.LazyGridMeasureResult> r0 = r7.layoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r0 = (androidx.compose.foundation.lazy.grid.LazyGridMeasureResult) r0
            kotlinx.coroutines.CoroutineScope r1 = r0.getCoroutineScope()
            androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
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
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = (androidx.compose.foundation.lazy.grid.LazyGridState) r2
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
            androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2 r1 = new androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2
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
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getIndex()
            if (r0 != r2) goto L10
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getScrollOffset()
            if (r0 == r3) goto L15
        L10:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> r0 = r1.itemAnimator
            r0.reset()
        L15:
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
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

    public final int updateScrollPositionIfTheFirstItemWasMoved$foundation_release(androidx.compose.foundation.lazy.grid.LazyGridItemProvider r2, int r3) {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridScrollPosition r0 = r1.scrollPosition
            int r2 = r0.updateScrollPositionIfTheFirstItemWasMoved(r2, r3)
            return r2
    }
}
