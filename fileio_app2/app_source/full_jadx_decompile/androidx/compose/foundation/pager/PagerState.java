package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ7\u0010\u009f\u0001\u001a\u00030 \u00012\u0007\u0010¡\u0001\u001a\u00020\u00032\t\b\u0003\u0010¢\u0001\u001a\u00020\u00052\u0010\b\u0002\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050¤\u0001H\u0086@¢\u0006\u0003\u0010¥\u0001J$\u0010¦\u0001\u001a\u00030 \u00012\u0007\u0010§\u0001\u001a\u00020b2\t\b\u0002\u0010¨\u0001\u001a\u00020\u0016H\u0000¢\u0006\u0003\b©\u0001J\u0011\u0010ª\u0001\u001a\u00030 \u0001H\u0082@¢\u0006\u0003\u0010«\u0001J\u0013\u0010¬\u0001\u001a\u00030 \u00012\u0007\u0010\u00ad\u0001\u001a\u00020DH\u0002J\u0012\u0010®\u0001\u001a\u00020\u00052\u0007\u0010¯\u0001\u001a\u00020\u0005H\u0016J\u0010\u0010°\u0001\u001a\u00020\u00052\u0007\u0010¡\u0001\u001a\u00020\u0003J\u0012\u0010±\u0001\u001a\u00020\u00162\u0007\u0010²\u0001\u001a\u00020\u0005H\u0002J\t\u0010³\u0001\u001a\u00020\u0016H\u0002J#\u0010´\u0001\u001a\u00020\u00032\b\u0010µ\u0001\u001a\u00030¶\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0003\b·\u0001J\u001c\u0010¸\u0001\u001a\u00030 \u00012\u0007\u0010¯\u0001\u001a\u00020\u00052\u0007\u0010\u00ad\u0001\u001a\u00020DH\u0002J\u0012\u0010¹\u0001\u001a\u00020\u00052\u0007\u0010¯\u0001\u001a\u00020\u0005H\u0002J\u001e\u0010º\u0001\u001a\u00030 \u00012\t\b\u0001\u0010¡\u0001\u001a\u00020\u00032\t\b\u0003\u0010¢\u0001\u001a\u00020\u0005JK\u0010»\u0001\u001a\u00030 \u00012\b\u0010¼\u0001\u001a\u00030½\u00012.\u0010¾\u0001\u001a)\b\u0001\u0012\u0005\u0012\u00030À\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030 \u00010Á\u0001\u0012\u0007\u0012\u0005\u0018\u00010Â\u00010¿\u0001¢\u0006\u0003\bÃ\u0001H\u0096@¢\u0006\u0003\u0010Ä\u0001J%\u0010Å\u0001\u001a\u00030 \u00012\u0007\u0010¡\u0001\u001a\u00020\u00032\t\b\u0003\u0010¢\u0001\u001a\u00020\u0005H\u0086@¢\u0006\u0003\u0010Æ\u0001J+\u0010Ç\u0001\u001a\u00030 \u00012\u0007\u0010¡\u0001\u001a\u00020\u00032\u0007\u0010È\u0001\u001a\u00020\u00052\u0007\u0010É\u0001\u001a\u00020\u0016H\u0000¢\u0006\u0003\bÊ\u0001J\u0013\u0010Ë\u0001\u001a\u00030 \u00012\u0007\u0010§\u0001\u001a\u00020bH\u0002J\r\u0010Ì\u0001\u001a\u00020\u0003*\u00020\u0003H\u0002J#\u0010Í\u0001\u001a\u00030 \u0001*\u00030À\u00012\u0007\u0010¡\u0001\u001a\u00020\u00032\t\b\u0003\u0010¢\u0001\u001a\u00020\u0005H\u0007J\u0018\u0010Î\u0001\u001a\u00030 \u0001*\u00030À\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u0003H\u0007R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR+\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u001e\u00100\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u000e\u00102\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u000208X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0019R\u0014\u0010?\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0019R\u0014\u0010A\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0019R\u0011\u0010C\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001e\u0010G\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010#R\u000e\u0010I\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010L\u001a\u00020MX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\bN\u0010OR\u000e\u0010P\u001a\u00020KX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010Q\u001a\u00020R8@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bU\u0010V*\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010#R\u0012\u0010Y\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010#R\u0014\u0010[\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010#R\u0014\u0010]\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010#R\u0014\u0010_\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010#R\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020b0<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\u00020dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u001c\u0010g\u001a\u00020MX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\bh\u0010OR\u0014\u0010i\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bj\u0010%R\u0014\u0010k\u001a\u00020lX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u0019\"\u0004\bq\u0010\u001bR\"\u0010r\u001a\u00020sX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010x\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u000e\u0010y\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010z\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b~\u0010\u007f\u001a\u0004\b{\u0010#\"\u0004\b|\u0010}R7\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00012\t\u0010\u0015\u001a\u0005\u0018\u00010\u0080\u00018@@BX\u0080\u008e\u0002¢\u0006\u0017\n\u0005\b\u0086\u0001\u0010\u001d\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0088\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0010\u0010\u008b\u0001\u001a\u00030\u008c\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u008e\u0001\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\b\u008f\u0001\u0010#R/\u0010\u0092\u0001\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010\u007f\u001a\u0005\b\u0093\u0001\u0010#\"\u0005\b\u0094\u0001\u0010}R\u001f\u0010\u0096\u0001\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010\u0091\u0001\u001a\u0005\b\u0097\u0001\u0010#R7\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u0015\u001a\u00030\u0099\u00018@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010\u001d\u001a\u0005\b\u009b\u0001\u0010u\"\u0005\b\u009c\u0001\u0010wR\u000f\u0010\u009e\u0001\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Ï\u0001"}, d2 = {"Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "currentPage", "", "currentPageOffsetFraction", "", "(IF)V", "prefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "(IFLandroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "accumulator", "animatedScrollScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "getAwaitLayoutModifier$foundation_release", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "getBeyondBoundsInfo$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "<set-?>", "", "canScrollBackward", "getCanScrollBackward", "()Z", "setCanScrollBackward", "(Z)V", "canScrollBackward$delegate", "Landroidx/compose/runtime/MutableState;", "canScrollForward", "getCanScrollForward", "setCanScrollForward", "canScrollForward$delegate", "getCurrentPage", "()I", "getCurrentPageOffsetFraction", "()F", "currentPrefetchHandle", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "firstVisiblePage", "getFirstVisiblePage$foundation_release", "firstVisiblePageOffset", "getFirstVisiblePageOffset$foundation_release", "indexToPrefetch", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isLastScrollBackwardState", "Landroidx/compose/runtime/MutableState;", "isLastScrollForwardState", "isScrollInProgress", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "layoutInfo", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "getLayoutInfo", "()Landroidx/compose/foundation/pager/PagerLayoutInfo;", "layoutWithMeasurement", "getLayoutWithMeasurement$foundation_release", "layoutWithoutMeasurement", "maxScrollOffset", "", "measurementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "getMeasurementScopeInvalidator-zYiylxw$foundation_release", "()Landroidx/compose/runtime/MutableState;", "minScrollOffset", "nearestRange", "Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/pager/PagerState;)Ljava/lang/Object;", "getNearestRange$foundation_release", "()Lkotlin/ranges/IntRange;", "numMeasurePasses", "getNumMeasurePasses$foundation_release", "pageCount", "getPageCount", "pageSize", "getPageSize$foundation_release", "pageSizeWithSpacing", "getPageSizeWithSpacing$foundation_release", "pageSpacing", "getPageSpacing$foundation_release", "pagerLayoutInfoState", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "pinnedPages", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "getPinnedPages$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "placementScopeInvalidator", "getPlacementScopeInvalidator-zYiylxw$foundation_release", "positionThresholdFraction", "getPositionThresholdFraction$foundation_release", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "getPrefetchState$foundation_release", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "prefetchingEnabled", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "premeasureConstraints", "Landroidx/compose/ui/unit/Constraints;", "getPremeasureConstraints-msEJaDk$foundation_release", "()J", "setPremeasureConstraints-BRTryo0$foundation_release", "(J)V", "J", "previousPassDelta", "programmaticScrollTargetPage", "getProgrammaticScrollTargetPage", "setProgrammaticScrollTargetPage", "(I)V", "programmaticScrollTargetPage$delegate", "Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/ui/layout/Remeasurement;", "remeasurement", "getRemeasurement$foundation_release", "()Landroidx/compose/ui/layout/Remeasurement;", "setRemeasurement", "(Landroidx/compose/ui/layout/Remeasurement;)V", "remeasurement$delegate", "remeasurementModifier", "Landroidx/compose/ui/layout/RemeasurementModifier;", "getRemeasurementModifier$foundation_release", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "scrollPosition", "Landroidx/compose/foundation/pager/PagerScrollPosition;", "scrollableState", "settledPage", "getSettledPage", "settledPage$delegate", "Landroidx/compose/runtime/State;", "settledPageState", "getSettledPageState", "setSettledPageState", "settledPageState$delegate", "targetPage", "getTargetPage", "targetPage$delegate", "Landroidx/compose/ui/geometry/Offset;", "upDownDifference", "getUpDownDifference-F1C5BW0$foundation_release", "setUpDownDifference-k-4lQ0M$foundation_release", "upDownDifference$delegate", "wasPrefetchingForward", "animateScrollToPage", "", "page", "pageOffsetFraction", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(IFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyMeasureResult", "result", "visibleItemsStayedTheSame", "applyMeasureResult$foundation_release", "awaitScrollDependencies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPrefetchIfVisibleItemsChanged", "info", "dispatchRawDelta", "delta", "getOffsetDistanceInPages", "isGestureActionMatchesScroll", "scrollDelta", "isNotGestureAction", "matchScrollPositionWithKey", "itemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "matchScrollPositionWithKey$foundation_release", "notifyPrefetch", "performScroll", "requestScrollToPage", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollToPage", "(IFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapToItem", "offsetFraction", "forceRemeasure", "snapToItem$foundation_release", "tryRunPrefetch", "coerceInPageRange", "updateCurrentPage", "updateTargetPage", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class PagerState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    private float accumulator;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope animatedScrollScope;
    private final androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier awaitLayoutModifier;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    private final androidx.compose.runtime.MutableState canScrollBackward$delegate;
    private final androidx.compose.runtime.MutableState canScrollForward$delegate;
    private androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle currentPrefetchHandle;
    private androidx.compose.ui.unit.Density density;
    private int firstVisiblePage;
    private int firstVisiblePageOffset;
    private int indexToPrefetch;
    private final androidx.compose.foundation.interaction.MutableInteractionSource internalInteractionSource;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isLastScrollBackwardState;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isLastScrollForwardState;
    private int layoutWithMeasurement;
    private int layoutWithoutMeasurement;
    private long maxScrollOffset;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> measurementScopeInvalidator;
    private long minScrollOffset;
    private androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> pagerLayoutInfoState;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList pinnedPages;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> placementScopeInvalidator;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState prefetchState;
    private boolean prefetchingEnabled;
    private long premeasureConstraints;
    private float previousPassDelta;
    private final androidx.compose.runtime.MutableIntState programmaticScrollTargetPage$delegate;
    private final androidx.compose.runtime.MutableState remeasurement$delegate;
    private final androidx.compose.ui.layout.RemeasurementModifier remeasurementModifier;
    private final androidx.compose.foundation.pager.PagerScrollPosition scrollPosition;
    private final androidx.compose.foundation.gestures.ScrollableState scrollableState;
    private final androidx.compose.runtime.State settledPage$delegate;
    private final androidx.compose.runtime.MutableIntState settledPageState$delegate;
    private final androidx.compose.runtime.State targetPage$delegate;
    private final androidx.compose.runtime.MutableState upDownDifference$delegate;
    private boolean wasPrefetchingForward;

    static {
            return
    }

    public PagerState() {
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

    public PagerState(int r2, float r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public /* synthetic */ PagerState(int r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r1 = 0
        L5:
            r3 = r3 & 2
            if (r3 == 0) goto La
            r2 = 0
        La:
            r0.<init>(r1, r2)
            return
    }

    public PagerState(int r10, float r11, androidx.compose.foundation.lazy.layout.PrefetchScheduler r12) {
            r9 = this;
            r9.<init>()
            double r0 = (double) r11
            r2 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L106
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L106
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r9.upDownDifference$delegate = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r0 = androidx.compose.foundation.pager.PagerLazyAnimateScrollScopeKt.PagerLazyAnimateScrollScope(r9)
            r9.animatedScrollScope = r0
            androidx.compose.foundation.pager.PagerScrollPosition r0 = new androidx.compose.foundation.pager.PagerScrollPosition
            r0.<init>(r10, r11, r9)
            r9.scrollPosition = r0
            r9.firstVisiblePage = r10
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9.maxScrollOffset = r3
            androidx.compose.foundation.pager.PagerState$scrollableState$1 r11 = new androidx.compose.foundation.pager.PagerState$scrollableState$1
            r11.<init>(r9)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.foundation.gestures.ScrollableState r11 = androidx.compose.foundation.gestures.ScrollableStateKt.ScrollableState(r11)
            r9.scrollableState = r11
            r11 = 1
            r9.prefetchingEnabled = r11
            r3 = -1
            r9.indexToPrefetch = r3
            androidx.compose.foundation.pager.PagerMeasureResult r4 = androidx.compose.foundation.pager.PagerStateKt.getEmptyLayoutInfo()
            androidx.compose.runtime.SnapshotMutationPolicy r5 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r4, r5)
            r9.pagerLayoutInfoState = r4
            androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1 r4 = androidx.compose.foundation.pager.PagerStateKt.access$getUnitDensity$p()
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            r9.density = r4
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r9.internalInteractionSource = r4
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r3)
            r9.programmaticScrollTargetPage$delegate = r3
            androidx.compose.runtime.MutableIntState r10 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r10)
            r9.settledPageState$delegate = r10
            androidx.compose.runtime.SnapshotMutationPolicy r10 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.foundation.pager.PagerState$settledPage$2 r3 = new androidx.compose.foundation.pager.PagerState$settledPage$2
            r3.<init>(r9)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.State r10 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10, r3)
            r9.settledPage$delegate = r10
            androidx.compose.runtime.SnapshotMutationPolicy r10 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.foundation.pager.PagerState$targetPage$2 r3 = new androidx.compose.foundation.pager.PagerState$targetPage$2
            r3.<init>(r9)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.State r10 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10, r3)
            r9.targetPage$delegate = r10
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState
            r10.<init>(r12, r1, r2, r1)
            r9.prefetchState = r10
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo
            r10.<init>()
            r9.beyondBoundsInfo = r10
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r10 = new androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier
            r10.<init>()
            r9.awaitLayoutModifier = r10
            androidx.compose.runtime.MutableState r10 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r1, r2, r1)
            r9.remeasurement$delegate = r10
            androidx.compose.foundation.pager.PagerState$remeasurementModifier$1 r10 = new androidx.compose.foundation.pager.PagerState$remeasurementModifier$1
            r10.<init>(r9)
            androidx.compose.ui.layout.RemeasurementModifier r10 = (androidx.compose.ui.layout.RemeasurementModifier) r10
            r9.remeasurementModifier = r10
            r7 = 15
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            long r3 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r3, r4, r5, r6, r7, r8)
            r9.premeasureConstraints = r3
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList
            r10.<init>()
            r9.pinnedPages = r10
            r0.getNearestRangeState()
            androidx.compose.runtime.MutableState r10 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r1, r11, r1)
            r9.placementScopeInvalidator = r10
            androidx.compose.runtime.MutableState r10 = androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m858constructorimpl$default(r1, r11, r1)
            r9.measurementScopeInvalidator = r10
            r10 = 0
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r10)
            androidx.compose.runtime.MutableState r11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r11, r1, r2, r1)
            r9.canScrollForward$delegate = r11
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r10)
            androidx.compose.runtime.MutableState r11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r11, r1, r2, r1)
            r9.canScrollBackward$delegate = r11
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r10)
            androidx.compose.runtime.MutableState r11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r11, r1, r2, r1)
            r9.isLastScrollForwardState = r11
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            androidx.compose.runtime.MutableState r10 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10, r1, r2, r1)
            r9.isLastScrollBackwardState = r10
            return
        L106:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "currentPageOffsetFraction "
            r10.<init>(r12)
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = " is not within the range -0.5 to 0.5"
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    public /* synthetic */ PagerState(int r1, float r2, androidx.compose.foundation.lazy.layout.PrefetchScheduler r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto La
            r2 = 0
        La:
            r4 = r4 & 4
            if (r4 == 0) goto Lf
            r3 = 0
        Lf:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.Object access$awaitScrollDependencies(androidx.compose.foundation.pager.PagerState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitScrollDependencies(r1)
            return r0
    }

    public static final /* synthetic */ int access$coerceInPageRange(androidx.compose.foundation.pager.PagerState r0, int r1) {
            int r0 = r0.coerceInPageRange(r1)
            return r0
    }

    public static final /* synthetic */ int access$getProgrammaticScrollTargetPage(androidx.compose.foundation.pager.PagerState r0) {
            int r0 = r0.getProgrammaticScrollTargetPage()
            return r0
    }

    public static final /* synthetic */ int access$getSettledPageState(androidx.compose.foundation.pager.PagerState r0) {
            int r0 = r0.getSettledPageState()
            return r0
    }

    public static final /* synthetic */ float access$performScroll(androidx.compose.foundation.pager.PagerState r0, float r1) {
            float r0 = r0.performScroll(r1)
            return r0
    }

    public static final /* synthetic */ void access$setRemeasurement(androidx.compose.foundation.pager.PagerState r0, androidx.compose.ui.layout.Remeasurement r1) {
            r0.setRemeasurement(r1)
            return
    }

    public static /* synthetic */ java.lang.Object animateScrollToPage$default(androidx.compose.foundation.pager.PagerState r1, int r2, float r3, androidx.compose.animation.core.AnimationSpec r4, kotlin.coroutines.Continuation r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L19
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L8
            r3 = r0
        L8:
            r6 = r6 & 4
            if (r6 == 0) goto L14
            r4 = 7
            r6 = 0
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r0, r0, r6, r4, r6)
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
        L14:
            java.lang.Object r1 = r1.animateScrollToPage(r2, r3, r4, r5)
            return r1
        L19:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: animateScrollToPage"
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void applyMeasureResult$foundation_release$default(androidx.compose.foundation.pager.PagerState r0, androidx.compose.foundation.pager.PagerMeasureResult r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.applyMeasureResult$foundation_release(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: applyMeasureResult"
            r0.<init>(r1)
            throw r0
    }

    private final java.lang.Object awaitScrollDependencies(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r0 = r1.awaitLayoutModifier
            java.lang.Object r2 = r0.waitForFirstLayout(r2)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private final void cancelPrefetchIfVisibleItemsChanged(androidx.compose.foundation.pager.PagerLayoutInfo r3) {
            r2 = this;
            int r0 = r2.indexToPrefetch
            r1 = -1
            if (r0 == r1) goto L50
            java.util.List r0 = r3.getVisiblePagesInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L50
            boolean r0 = r2.wasPrefetchingForward
            if (r0 == 0) goto L2b
            java.util.List r0 = r3.getVisiblePagesInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.foundation.pager.PageInfo r0 = (androidx.compose.foundation.pager.PageInfo) r0
            int r0 = r0.getIndex()
            int r3 = r3.getBeyondViewportPageCount()
            int r0 = r0 + r3
            int r0 = r0 + 1
            goto L40
        L2b:
            java.util.List r0 = r3.getVisiblePagesInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.foundation.pager.PageInfo r0 = (androidx.compose.foundation.pager.PageInfo) r0
            int r0 = r0.getIndex()
            int r3 = r3.getBeyondViewportPageCount()
            int r0 = r0 - r3
            int r0 = r0 + (-1)
        L40:
            int r3 = r2.indexToPrefetch
            if (r3 == r0) goto L50
            r2.indexToPrefetch = r1
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r3 = r2.currentPrefetchHandle
            if (r3 == 0) goto L4d
            r3.cancel()
        L4d:
            r3 = 0
            r2.currentPrefetchHandle = r3
        L50:
            return
    }

    private final int coerceInPageRange(int r3) {
            r2 = this;
            int r0 = r2.getPageCount()
            r1 = 0
            if (r0 <= 0) goto L11
            int r0 = r2.getPageCount()
            int r0 = r0 + (-1)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r3, r1, r0)
        L11:
            return r1
    }

    private static java.lang.Object getNearestRange$foundation_release$delegate(androidx.compose.foundation.pager.PagerState r0) {
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r0.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            return r0
    }

    private final int getProgrammaticScrollTargetPage() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.programmaticScrollTargetPage$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final int getSettledPageState() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.settledPageState$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final boolean isGestureActionMatchesScroll(float r3) {
            r2 = this;
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = r2.getLayoutInfo()
            androidx.compose.foundation.gestures.Orientation r0 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L22
            float r3 = java.lang.Math.signum(r3)
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r0 = -r0
            float r0 = java.lang.Math.signum(r0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L38
            goto L3e
        L22:
            float r3 = java.lang.Math.signum(r3)
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r0 = -r0
            float r0 = java.lang.Math.signum(r0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L38
            goto L3e
        L38:
            boolean r3 = r2.isNotGestureAction()
            if (r3 == 0) goto L40
        L3e:
            r3 = 1
            goto L41
        L40:
            r3 = 0
        L41:
            return r3
    }

    private final boolean isNotGestureAction() {
            r2 = this;
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            int r0 = (int) r0
            if (r0 != 0) goto L18
            long r0 = r2.m929getUpDownDifferenceF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            int r0 = (int) r0
            if (r0 != 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            return r0
    }

    public static /* synthetic */ int matchScrollPositionWithKey$foundation_release$default(androidx.compose.foundation.pager.PagerState r2, androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r3, int r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L2d
            r5 = r5 & 2
            if (r5 == 0) goto L28
            androidx.compose.runtime.snapshots.Snapshot$Companion r4 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r5 = r4.getCurrentThreadSnapshot()
            if (r5 == 0) goto L13
            kotlin.jvm.functions.Function1 r6 = r5.getReadObserver()
            goto L14
        L13:
            r6 = 0
        L14:
            androidx.compose.runtime.snapshots.Snapshot r0 = r4.makeCurrentNonObservable(r5)
            androidx.compose.foundation.pager.PagerScrollPosition r1 = r2.scrollPosition     // Catch: java.lang.Throwable -> L23
            int r1 = r1.getCurrentPage()     // Catch: java.lang.Throwable -> L23
            r4.restoreNonObservable(r5, r0, r6)
            r4 = r1
            goto L28
        L23:
            r2 = move-exception
            r4.restoreNonObservable(r5, r0, r6)
            throw r2
        L28:
            int r2 = r2.matchScrollPositionWithKey$foundation_release(r3, r4)
            return r2
        L2d:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Super calls with default arguments not supported in this target, function: matchScrollPositionWithKey"
            r2.<init>(r3)
            throw r2
    }

    private final void notifyPrefetch(float r6, androidx.compose.foundation.pager.PagerLayoutInfo r7) {
            r5 = this;
            boolean r0 = r5.prefetchingEnabled
            if (r0 != 0) goto L5
            return
        L5:
            java.util.List r0 = r7.getVisiblePagesInfo()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb6
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 1
            if (r0 <= 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 == 0) goto L31
            java.util.List r2 = r7.getVisiblePagesInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.last(r2)
            androidx.compose.foundation.pager.PageInfo r2 = (androidx.compose.foundation.pager.PageInfo) r2
            int r2 = r2.getIndex()
            int r3 = r7.getBeyondViewportPageCount()
            int r2 = r2 + r3
            int r2 = r2 + r1
            goto L45
        L31:
            java.util.List r2 = r7.getVisiblePagesInfo()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)
            androidx.compose.foundation.pager.PageInfo r2 = (androidx.compose.foundation.pager.PageInfo) r2
            int r2 = r2.getIndex()
            int r3 = r7.getBeyondViewportPageCount()
            int r2 = r2 - r3
            int r2 = r2 - r1
        L45:
            if (r2 < 0) goto Lb6
            int r1 = r5.getPageCount()
            if (r2 >= r1) goto Lb6
            int r1 = r5.indexToPrefetch
            if (r2 == r1) goto L6a
            boolean r1 = r5.wasPrefetchingForward
            if (r1 == r0) goto L5c
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r1 = r5.currentPrefetchHandle
            if (r1 == 0) goto L5c
            r1.cancel()
        L5c:
            r5.wasPrefetchingForward = r0
            r5.indexToPrefetch = r2
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1 = r5.prefetchState
            long r3 = r5.premeasureConstraints
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r1 = r1.m853schedulePrefetch0kLqBqw(r2, r3)
            r5.currentPrefetchHandle = r1
        L6a:
            if (r0 == 0) goto L96
            java.util.List r0 = r7.getVisiblePagesInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.foundation.pager.PageInfo r0 = (androidx.compose.foundation.pager.PageInfo) r0
            int r1 = r7.getPageSize()
            int r2 = r7.getPageSpacing()
            int r1 = r1 + r2
            int r0 = r0.getOffset()
            int r0 = r0 + r1
            int r7 = r7.getViewportEndOffset()
            int r0 = r0 - r7
            float r7 = (float) r0
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 >= 0) goto Lb6
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r6 = r5.currentPrefetchHandle
            if (r6 == 0) goto Lb6
            r6.markAsUrgent()
            goto Lb6
        L96:
            java.util.List r0 = r7.getVisiblePagesInfo()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.foundation.pager.PageInfo r0 = (androidx.compose.foundation.pager.PageInfo) r0
            int r7 = r7.getViewportStartOffset()
            int r0 = r0.getOffset()
            int r7 = r7 - r0
            float r7 = (float) r7
            float r6 = -r6
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 >= 0) goto Lb6
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r6 = r5.currentPrefetchHandle
            if (r6 == 0) goto Lb6
            r6.markAsUrgent()
        Lb6:
            return
    }

    private final float performScroll(float r12) {
            r11 = this;
            long r0 = androidx.compose.foundation.pager.PagerScrollPositionKt.currentAbsoluteScrollOffset(r11)
            float r2 = r11.accumulator
            float r2 = r2 + r12
            long r3 = kotlin.math.MathKt.roundToLong(r2)
            float r5 = (float) r3
            float r2 = r2 - r5
            r11.accumulator = r2
            float r2 = java.lang.Math.abs(r12)
            r5 = 953267991(0x38d1b717, float:1.0E-4)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L1b
            return r12
        L1b:
            long r3 = r3 + r0
            long r7 = r11.minScrollOffset
            long r9 = r11.maxScrollOffset
            r5 = r3
            long r5 = kotlin.ranges.RangesKt.coerceIn(r5, r7, r9)
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2d
            r2 = r4
            goto L2e
        L2d:
            r2 = r3
        L2e:
            long r5 = r5 - r0
            float r0 = (float) r5
            r11.previousPassDelta = r0
            long r7 = java.lang.Math.abs(r5)
            r9 = 0
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L5b
            androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r11.isLastScrollForwardState
            r7 = 0
            int r8 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r8 <= 0) goto L45
            r8 = r4
            goto L46
        L45:
            r8 = r3
        L46:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r1.setValue(r8)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r11.isLastScrollBackwardState
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 >= 0) goto L54
            r3 = r4
        L54:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r1.setValue(r0)
        L5b:
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r0 = r11.pagerLayoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.pager.PagerMeasureResult r0 = (androidx.compose.foundation.pager.PagerMeasureResult) r0
            int r1 = (int) r5
            int r3 = -r1
            boolean r3 = r0.tryToApplyScrollWithoutRemeasure(r3)
            if (r3 == 0) goto L79
            r11.applyMeasureResult$foundation_release(r0, r4)
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r11.placementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r0)
            int r0 = r11.layoutWithoutMeasurement
            int r0 = r0 + r4
            r11.layoutWithoutMeasurement = r0
            goto L8c
        L79:
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r11.scrollPosition
            r0.applyScrollDelta(r1)
            androidx.compose.ui.layout.Remeasurement r0 = r11.getRemeasurement$foundation_release()
            if (r0 == 0) goto L87
            r0.forceRemeasure()
        L87:
            int r0 = r11.layoutWithMeasurement
            int r0 = r0 + r4
            r11.layoutWithMeasurement = r0
        L8c:
            if (r2 == 0) goto L93
            java.lang.Long r12 = java.lang.Long.valueOf(r5)
            goto L97
        L93:
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
        L97:
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            return r12
    }

    public static /* synthetic */ void requestScrollToPage$default(androidx.compose.foundation.pager.PagerState r0, int r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.requestScrollToPage(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: requestScrollToPage"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ java.lang.Object scroll$suspendImpl(androidx.compose.foundation.pager.PagerState r5, androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            boolean r0 = r8 instanceof androidx.compose.foundation.pager.PagerState$scroll$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = (androidx.compose.foundation.pager.PagerState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = new androidx.compose.foundation.pager.PagerState$scroll$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.pager.PagerState r5 = (androidx.compose.foundation.pager.PagerState) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$2
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.L$1
            r6 = r5
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r5 = r0.L$0
            androidx.compose.foundation.pager.PagerState r5 = (androidx.compose.foundation.pager.PagerState) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L4b:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.awaitScrollDependencies(r0)
            if (r8 != r1) goto L5d
            return r1
        L5d:
            boolean r8 = r5.isScrollInProgress()
            if (r8 != 0) goto L6a
            int r8 = r5.getCurrentPage()
            r5.setSettledPageState(r8)
        L6a:
            androidx.compose.foundation.gestures.ScrollableState r8 = r5.scrollableState
            r0.L$0 = r5
            r2 = 0
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.scroll(r6, r7, r0)
            if (r6 != r1) goto L7c
            return r1
        L7c:
            r6 = -1
            r5.setProgrammaticScrollTargetPage(r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    public static /* synthetic */ java.lang.Object scrollToPage$default(androidx.compose.foundation.pager.PagerState r0, int r1, float r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r2 = 0
        L7:
            java.lang.Object r0 = r0.scrollToPage(r1, r2, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: scrollToPage"
            r0.<init>(r1)
            throw r0
    }

    private final void setCanScrollBackward(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollBackward$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setCanScrollForward(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollForward$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setProgrammaticScrollTargetPage(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.programmaticScrollTargetPage$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setRemeasurement(androidx.compose.ui.layout.Remeasurement r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.remeasurement$delegate
            r0.setValue(r2)
            return
    }

    private final void setSettledPageState(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.settledPageState$delegate
            r0.setIntValue(r2)
            return
    }

    private final void tryRunPrefetch(androidx.compose.foundation.pager.PagerMeasureResult r7) {
            r6 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            float r4 = r6.previousPassDelta     // Catch: java.lang.Throwable -> L37
            float r4 = java.lang.Math.abs(r4)     // Catch: java.lang.Throwable -> L37
            r5 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L31
            boolean r4 = r6.prefetchingEnabled     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L31
            float r4 = r6.previousPassDelta     // Catch: java.lang.Throwable -> L37
            boolean r4 = r6.isGestureActionMatchesScroll(r4)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L31
            float r4 = r6.previousPassDelta     // Catch: java.lang.Throwable -> L37
            androidx.compose.foundation.pager.PagerLayoutInfo r7 = (androidx.compose.foundation.pager.PagerLayoutInfo) r7     // Catch: java.lang.Throwable -> L37
            r6.notifyPrefetch(r4, r7)     // Catch: java.lang.Throwable -> L37
        L31:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L37
            r0.restoreNonObservable(r1, r3, r2)
            return
        L37:
            r7 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r7
    }

    public static /* synthetic */ void updateCurrentPage$default(androidx.compose.foundation.pager.PagerState r0, androidx.compose.foundation.gestures.ScrollScope r1, int r2, float r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lb
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            r0.updateCurrentPage(r1, r2, r3)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: updateCurrentPage"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object animateScrollToPage(int r10, float r11, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r9 = this;
            boolean r0 = r13 instanceof androidx.compose.foundation.pager.PagerState$animateScrollToPage$1
            if (r0 == 0) goto L14
            r0 = r13
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = (androidx.compose.foundation.pager.PagerState$animateScrollToPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$1 r0 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$1
            r0.<init>(r9, r13)
        L19:
            r6 = r0
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L48
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r13)
            goto La8
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            float r11 = r6.F$0
            int r10 = r6.I$0
            java.lang.Object r12 = r6.L$1
            androidx.compose.animation.core.AnimationSpec r12 = (androidx.compose.animation.core.AnimationSpec) r12
            java.lang.Object r1 = r6.L$0
            androidx.compose.foundation.pager.PagerState r1 = (androidx.compose.foundation.pager.PagerState) r1
            kotlin.ResultKt.throwOnFailure(r13)
        L46:
            r4 = r12
            goto L76
        L48:
            kotlin.ResultKt.throwOnFailure(r13)
            int r13 = r9.getCurrentPage()
            if (r10 != r13) goto L5a
            float r13 = r9.getCurrentPageOffsetFraction()
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 != 0) goto L5a
            goto L60
        L5a:
            int r13 = r9.getPageCount()
            if (r13 != 0) goto L63
        L60:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L63:
            r6.L$0 = r9
            r6.L$1 = r12
            r6.I$0 = r10
            r6.F$0 = r11
            r6.label = r3
            java.lang.Object r13 = r9.awaitScrollDependencies(r6)
            if (r13 != r0) goto L74
            return r0
        L74:
            r1 = r9
            goto L46
        L76:
            double r12 = (double) r11
            r7 = -4620693217682128896(0xbfe0000000000000, double:-0.5)
            int r3 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r3 > 0) goto Lab
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r12 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r12 > 0) goto Lab
            int r10 = r1.coerceInPageRange(r10)
            int r12 = r1.getPageSizeWithSpacing$foundation_release()
            float r12 = (float) r12
            float r3 = r11 * r12
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r11 = r1.animatedScrollScope
            androidx.compose.foundation.pager.PagerState$animateScrollToPage$3 r12 = new androidx.compose.foundation.pager.PagerState$animateScrollToPage$3
            r12.<init>(r1)
            r5 = r12
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r12 = 0
            r6.L$0 = r12
            r6.L$1 = r12
            r6.label = r2
            r1 = r11
            r2 = r10
            java.lang.Object r10 = androidx.compose.foundation.pager.PagerStateKt.access$animateScrollToPage(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto La8
            return r0
        La8:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lab:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "pageOffsetFraction "
            r10.<init>(r12)
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = " is not within the range -0.5 to 0.5"
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    public final void applyMeasureResult$foundation_release(androidx.compose.foundation.pager.PagerMeasureResult r3, boolean r4) {
            r2 = this;
            if (r4 == 0) goto Lc
            androidx.compose.foundation.pager.PagerScrollPosition r4 = r2.scrollPosition
            float r0 = r3.getCurrentPageOffsetFraction()
            r4.updateCurrentPageOffsetFraction(r0)
            goto L17
        Lc:
            androidx.compose.foundation.pager.PagerScrollPosition r4 = r2.scrollPosition
            r4.updateFromMeasureResult(r3)
            r4 = r3
            androidx.compose.foundation.pager.PagerLayoutInfo r4 = (androidx.compose.foundation.pager.PagerLayoutInfo) r4
            r2.cancelPrefetchIfVisibleItemsChanged(r4)
        L17:
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r4 = r2.pagerLayoutInfoState
            r4.setValue(r3)
            boolean r4 = r3.getCanScrollForward()
            r2.setCanScrollForward(r4)
            boolean r4 = r3.getCanScrollBackward()
            r2.setCanScrollBackward(r4)
            androidx.compose.foundation.pager.MeasuredPage r4 = r3.getFirstVisiblePage()
            if (r4 == 0) goto L36
            int r4 = r4.getIndex()
            r2.firstVisiblePage = r4
        L36:
            int r4 = r3.getFirstVisiblePageScrollOffset()
            r2.firstVisiblePageOffset = r4
            r2.tryRunPrefetch(r3)
            r4 = r3
            androidx.compose.foundation.pager.PagerLayoutInfo r4 = (androidx.compose.foundation.pager.PagerLayoutInfo) r4
            int r0 = r2.getPageCount()
            long r0 = androidx.compose.foundation.pager.PagerStateKt.calculateNewMaxScrollOffset(r4, r0)
            r2.maxScrollOffset = r0
            int r4 = r2.getPageCount()
            long r3 = androidx.compose.foundation.pager.PagerStateKt.access$calculateNewMinScrollOffset(r3, r4)
            r2.minScrollOffset = r3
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
    public final boolean getCanScrollBackward() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollBackward$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.canScrollForward$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final int getCurrentPage() {
            r1 = this;
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r1.scrollPosition
            int r0 = r0.getCurrentPage()
            return r0
    }

    public final float getCurrentPageOffsetFraction() {
            r1 = this;
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r1.scrollPosition
            float r0 = r0.getCurrentPageOffsetFraction()
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity$foundation_release() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final int getFirstVisiblePage$foundation_release() {
            r1 = this;
            int r0 = r1.firstVisiblePage
            return r0
    }

    public final int getFirstVisiblePageOffset$foundation_release() {
            r1 = this;
            int r0 = r1.firstVisiblePageOffset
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

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledBackward() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.isLastScrollBackwardState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getLastScrolledForward() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.isLastScrollForwardState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.foundation.pager.PagerLayoutInfo getLayoutInfo() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r0 = r1.pagerLayoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.pager.PagerLayoutInfo r0 = (androidx.compose.foundation.pager.PagerLayoutInfo) r0
            return r0
    }

    public final int getLayoutWithMeasurement$foundation_release() {
            r1 = this;
            int r0 = r1.layoutWithMeasurement
            return r0
    }

    /* renamed from: getMeasurementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m926getMeasurementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.measurementScopeInvalidator
            return r0
    }

    public final kotlin.ranges.IntRange getNearestRange$foundation_release() {
            r1 = this;
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r1.scrollPosition
            androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState r0 = r0.getNearestRangeState()
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.ranges.IntRange r0 = (kotlin.ranges.IntRange) r0
            return r0
    }

    public final int getNumMeasurePasses$foundation_release() {
            r2 = this;
            int r0 = r2.layoutWithMeasurement
            int r1 = r2.layoutWithoutMeasurement
            int r0 = r0 + r1
            return r0
    }

    public final float getOffsetDistanceInPages(int r3) {
            r2 = this;
            if (r3 < 0) goto L14
            int r0 = r2.getPageCount()
            if (r3 > r0) goto L14
            int r0 = r2.getCurrentPage()
            int r3 = r3 - r0
            float r3 = (float) r3
            float r0 = r2.getCurrentPageOffsetFraction()
            float r3 = r3 - r0
            return r3
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "page "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " is not within the range 0 to "
            java.lang.StringBuilder r3 = r3.append(r0)
            int r0 = r2.getPageCount()
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public abstract int getPageCount();

    public final int getPageSize$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r0 = r1.pagerLayoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.pager.PagerMeasureResult r0 = (androidx.compose.foundation.pager.PagerMeasureResult) r0
            int r0 = r0.getPageSize()
            return r0
    }

    public final int getPageSizeWithSpacing$foundation_release() {
            r2 = this;
            int r0 = r2.getPageSize$foundation_release()
            int r1 = r2.getPageSpacing$foundation_release()
            int r0 = r0 + r1
            return r0
    }

    public final int getPageSpacing$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r0 = r1.pagerLayoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.pager.PagerMeasureResult r0 = (androidx.compose.foundation.pager.PagerMeasureResult) r0
            int r0 = r0.getPageSpacing()
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList getPinnedPages$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r0 = r1.pinnedPages
            return r0
    }

    /* renamed from: getPlacementScopeInvalidator-zYiylxw$foundation_release  reason: not valid java name */
    public final androidx.compose.runtime.MutableState<kotlin.Unit> m927getPlacementScopeInvalidatorzYiylxw$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.placementScopeInvalidator
            return r0
    }

    public final float getPositionThresholdFraction$foundation_release() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            float r1 = androidx.compose.foundation.pager.PagerStateKt.getDefaultPositionThreshold()
            float r0 = r0.mo373toPx0680j_4(r1)
            int r1 = r3.getPageSize$foundation_release()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = java.lang.Math.min(r0, r1)
            int r1 = r3.getPageSize$foundation_release()
            float r1 = (float) r1
            float r0 = r0 / r1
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

    /* renamed from: getPremeasureConstraints-msEJaDk$foundation_release  reason: not valid java name */
    public final long m928getPremeasureConstraintsmsEJaDk$foundation_release() {
            r2 = this;
            long r0 = r2.premeasureConstraints
            return r0
    }

    public final androidx.compose.ui.layout.Remeasurement getRemeasurement$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.remeasurement$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.Remeasurement r0 = (androidx.compose.ui.layout.Remeasurement) r0
            return r0
    }

    public final androidx.compose.ui.layout.RemeasurementModifier getRemeasurementModifier$foundation_release() {
            r1 = this;
            androidx.compose.ui.layout.RemeasurementModifier r0 = r1.remeasurementModifier
            return r0
    }

    public final int getSettledPage() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.settledPage$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final int getTargetPage() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.targetPage$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    /* renamed from: getUpDownDifference-F1C5BW0$foundation_release  reason: not valid java name */
    public final long m929getUpDownDifferenceF1C5BW0$foundation_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.upDownDifference$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.isScrollInProgress()
            return r0
    }

    public final int matchScrollPositionWithKey$foundation_release(androidx.compose.foundation.pager.PagerLazyLayoutItemProvider r2, int r3) {
            r1 = this;
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r1.scrollPosition
            int r2 = r0.matchPageWithKey(r2, r3)
            return r2
    }

    public final void requestScrollToPage(int r8, float r9) {
            r7 = this;
            boolean r0 = r7.isScrollInProgress()
            if (r0 == 0) goto L21
            androidx.compose.runtime.MutableState<androidx.compose.foundation.pager.PagerMeasureResult> r0 = r7.pagerLayoutInfoState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.pager.PagerMeasureResult r0 = (androidx.compose.foundation.pager.PagerMeasureResult) r0
            kotlinx.coroutines.CoroutineScope r1 = r0.getCoroutineScope()
            androidx.compose.foundation.pager.PagerState$requestScrollToPage$1 r0 = new androidx.compose.foundation.pager.PagerState$requestScrollToPage$1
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
            r7.snapToItem$foundation_release(r8, r9, r0)
            return
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            java.lang.Object r1 = scroll$suspendImpl(r0, r1, r2, r3)
            return r1
    }

    public final java.lang.Object scrollToPage(int r7, float r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r6 = this;
            r0 = r6
            androidx.compose.foundation.gestures.ScrollableState r0 = (androidx.compose.foundation.gestures.ScrollableState) r0
            androidx.compose.foundation.pager.PagerState$scrollToPage$2 r1 = new androidx.compose.foundation.pager.PagerState$scrollToPage$2
            r2 = 0
            r1.<init>(r6, r8, r7, r2)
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

    public final void setDensity$foundation_release(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            r0.density = r1
            return
    }

    public final void setPrefetchingEnabled$foundation_release(boolean r1) {
            r0 = this;
            r0.prefetchingEnabled = r1
            return
    }

    /* renamed from: setPremeasureConstraints-BRTryo0$foundation_release  reason: not valid java name */
    public final void m930setPremeasureConstraintsBRTryo0$foundation_release(long r1) {
            r0 = this;
            r0.premeasureConstraints = r1
            return
    }

    /* renamed from: setUpDownDifference-k-4lQ0M$foundation_release  reason: not valid java name */
    public final void m931setUpDownDifferencek4lQ0M$foundation_release(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.upDownDifference$delegate
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void snapToItem$foundation_release(int r2, float r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.pager.PagerScrollPosition r0 = r1.scrollPosition
            r0.requestPositionAndForgetLastKnownKey(r2, r3)
            if (r4 == 0) goto L11
            androidx.compose.ui.layout.Remeasurement r2 = r1.getRemeasurement$foundation_release()
            if (r2 == 0) goto L16
            r2.forceRemeasure()
            goto L16
        L11:
            androidx.compose.runtime.MutableState<kotlin.Unit> r2 = r1.measurementScopeInvalidator
            androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m862invalidateScopeimpl(r2)
        L16:
            return
    }

    public final void updateCurrentPage(androidx.compose.foundation.gestures.ScrollScope r1, int r2, float r3) {
            r0 = this;
            r1 = 1
            r0.snapToItem$foundation_release(r2, r3, r1)
            return
    }

    public final void updateTargetPage(androidx.compose.foundation.gestures.ScrollScope r1, int r2) {
            r0 = this;
            int r1 = r0.coerceInPageRange(r2)
            r0.setProgrammaticScrollTargetPage(r1)
            return
    }
}
