package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ½\u00012\u00020\u0001:\n½\u0001¾\u0001¿\u0001À\u0001Á\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0002J\u0010\u0010b\u001a\u00020_2\u0006\u0010c\u001a\u00020dH\u0002J\u0006\u0010e\u001a\u00020fJ\u000e\u0010g\u001a\u00020_H\u0086@¢\u0006\u0002\u0010hJ\u000e\u0010i\u001a\u00020_H\u0082@¢\u0006\u0002\u0010hJ\u0006\u0010j\u001a\u00020_J\b\u0010k\u001a\u00020_H\u0002J\u0006\u0010l\u001a\u00020_J*\u0010m\u001a\u00020_2\u0006\u0010a\u001a\u00020\u00072\u0011\u0010n\u001a\r\u0012\u0004\u0012\u00020_0o¢\u0006\u0002\bpH\u0010¢\u0006\u0004\bq\u0010rJ:\u0010s\u001a\u0002Ht\"\u0004\b\u0000\u0010t2\u0006\u0010a\u001a\u00020\u00072\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010U2\f\u0010v\u001a\b\u0012\u0004\u0012\u0002Ht0oH\u0082\b¢\u0006\u0002\u0010wJ\u0015\u0010x\u001a\u00020_2\u0006\u0010y\u001a\u00020\"H\u0010¢\u0006\u0002\bzJ\u0010\u0010{\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010^H\u0002J\b\u0010|\u001a\u00020_H\u0002J\u0015\u0010}\u001a\u00020_2\u0006\u0010y\u001a\u00020\"H\u0010¢\u0006\u0002\b~J\u0016\u0010\u007f\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0010¢\u0006\u0003\b\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020_2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0010¢\u0006\u0003\b\u0084\u0001J\u000f\u0010\u0085\u0001\u001a\u00020_H\u0086@¢\u0006\u0002\u0010hJ \u0010\u0086\u0001\u001a\u00020_2\u0006\u0010y\u001a\u00020\"2\u0007\u0010\u0087\u0001\u001a\u00020#H\u0010¢\u0006\u0003\b\u0088\u0001J\u0019\u0010\u0089\u0001\u001a\u0004\u0018\u00010#2\u0006\u0010y\u001a\u00020\"H\u0010¢\u0006\u0003\b\u008a\u0001J\u0007\u0010\u008b\u0001\u001a\u00020_J\u0011\u0010\u008c\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0002J.\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010UH\u0002J#\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00072\u0006\u0010a\u001a\u00020\u00072\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010UH\u0002J0\u0010\u0090\u0001\u001a\u00020_2\r\u0010\u0091\u0001\u001a\b0\u0092\u0001j\u0003`\u0093\u00012\u000b\b\u0002\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00072\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u0017H\u0002J\u001e\u0010\u0096\u0001\u001a\u000f\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020_0\u0097\u00012\u0006\u0010a\u001a\u00020\u0007H\u0002JV\u0010\u0098\u0001\u001a\u00020_2D\u0010v\u001a@\b\u0001\u0012\u0005\u0012\u00030\u009a\u0001\u0012\u0017\u0012\u00150\u009b\u0001¢\u0006\u000f\b\u009c\u0001\u0012\n\b\u009d\u0001\u0012\u0005\b\b(\u009e\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020_0\u009f\u0001\u0012\u0006\u0012\u0004\u0018\u00010'0\u0099\u0001¢\u0006\u0003\b \u0001H\u0082@¢\u0006\u0003\u0010¡\u0001J\t\u0010¢\u0001\u001a\u00020\u0017H\u0002J \u0010¢\u0001\u001a\u00020_2\u0014\u0010£\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020_0\u0097\u0001H\u0082\bJ\u0011\u0010¤\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0002J\u001f\u0010¥\u0001\u001a\u00020_2\u000e\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030§\u00010*H\u0010¢\u0006\u0003\b¨\u0001J\u0017\u0010©\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0010¢\u0006\u0003\bª\u0001J\u0012\u0010«\u0001\u001a\u00020_2\u0007\u0010¬\u0001\u001a\u00020QH\u0002J\u0011\u0010\u00ad\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0002J\u0017\u0010®\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0010¢\u0006\u0003\b¯\u0001J\u000b\u0010°\u0001\u001a\u0004\u0018\u000109H\u0002J\u0007\u0010±\u0001\u001a\u00020_J\t\u0010²\u0001\u001a\u00020_H\u0002J$\u0010³\u0001\u001a\u00020_2\b\u0010\u009e\u0001\u001a\u00030\u009b\u00012\b\u0010´\u0001\u001a\u00030µ\u0001H\u0082@¢\u0006\u0003\u0010¶\u0001J\u000f\u0010·\u0001\u001a\u00020_H\u0086@¢\u0006\u0002\u0010hJ\u0018\u0010¸\u0001\u001a\u00020_2\u0006\u0010L\u001a\u00020\u0003H\u0087@¢\u0006\u0003\u0010¹\u0001J\u0017\u0010º\u0001\u001a\u00020_2\u0006\u0010a\u001a\u00020\u0007H\u0010¢\u0006\u0003\b»\u0001J.\u0010¼\u0001\u001a\u000f\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020_0\u0097\u00012\u0006\u0010a\u001a\u00020\u00072\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010UH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010%\u001a\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010'0&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00060!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u00020,8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\f018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0019R\u0014\u0010>\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0014\u0010@\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0019R\u0014\u0010B\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0019R\u0011\u0010D\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bE\u0010\u0019R\u0014\u0010F\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0019R\u000e\u0010H\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bM\u00105R\u0012\u0010N\u001a\u00060OR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0019R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020'0UX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010V\u001a\b\u0012\u0004\u0012\u00020\f0W8FX\u0087\u0004¢\u0006\f\u0012\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u000e\u0010\\\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010]\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Â\u0001"}, d2 = {"Landroidx/compose/runtime/Recomposer;", "Landroidx/compose/runtime/CompositionContext;", "effectCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "_knownCompositions", "", "Landroidx/compose/runtime/ControlledComposition;", "_knownCompositionsCache", "", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/Recomposer$State;", "broadcastFrameClock", "Landroidx/compose/runtime/BroadcastFrameClock;", "<set-?>", "", "changeCount", "getChangeCount", "()J", "closeCause", "", "collectingCallByInformation", "", "getCollectingCallByInformation$runtime_release", "()Z", "collectingParameterInformation", "getCollectingParameterInformation$runtime_release", "collectingSourceInformation", "getCollectingSourceInformation$runtime_release", "compositionInvalidations", "Landroidx/compose/runtime/collection/MutableVector;", "compositionValueStatesAvailable", "", "Landroidx/compose/runtime/MovableContentStateReference;", "Landroidx/compose/runtime/MovableContentState;", "compositionValuesAwaitingInsert", "compositionValuesRemoved", "Landroidx/compose/runtime/MovableContent;", "", "compositionsAwaitingApply", "compositionsRemoved", "", "compoundHashKey", "", "getCompoundHashKey$runtime_release", "()I", "concurrentCompositionsOutstanding", "currentState", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "getEffectCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "effectJob", "Lkotlinx/coroutines/CompletableJob;", "errorState", "Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "failedCompositions", "frameClockPaused", "hasBroadcastFrameClockAwaiters", "getHasBroadcastFrameClockAwaiters", "hasBroadcastFrameClockAwaitersLocked", "getHasBroadcastFrameClockAwaitersLocked", "hasConcurrentFrameWorkLocked", "getHasConcurrentFrameWorkLocked", "hasFrameWorkLocked", "getHasFrameWorkLocked", "hasPendingWork", "getHasPendingWork", "hasSchedulingWork", "getHasSchedulingWork", "isClosed", "knownCompositions", "getKnownCompositions", "()Ljava/util/List;", "recomposeCoroutineContext", "getRecomposeCoroutineContext$runtime_release", "recomposerInfo", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "runnerJob", "Lkotlinx/coroutines/Job;", "shouldKeepRecomposing", "getShouldKeepRecomposing", "snapshotInvalidations", "Landroidx/collection/MutableScatterSet;", "state", "Lkotlinx/coroutines/flow/Flow;", "getState$annotations", "()V", "getState", "()Lkotlinx/coroutines/flow/Flow;", "stateLock", "workContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "addKnownCompositionLocked", "composition", "applyAndCheck", "snapshot", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "asRecomposerInfo", "Landroidx/compose/runtime/RecomposerInfo;", "awaitIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitWorkAvailable", "cancel", "clearKnownCompositionsLocked", "close", "composeInitial", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "composeInitial$runtime_release", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "composing", "T", "modifiedValues", "block", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/collection/MutableScatterSet;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "deletedMovableContent", "reference", "deletedMovableContent$runtime_release", "deriveStateLocked", "discardUnusedValues", "insertMovableContent", "insertMovableContent$runtime_release", "invalidate", "invalidate$runtime_release", "invalidateScope", "scope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "invalidateScope$runtime_release", "join", "movableContentStateReleased", "data", "movableContentStateReleased$runtime_release", "movableContentStateResolve", "movableContentStateResolve$runtime_release", "pauseCompositionFrameClock", "performInitialMovableContentInserts", "performInsertValues", "references", "performRecompose", "processCompositionError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failedInitialComposition", "recoverable", "readObserverOf", "Lkotlin/Function1;", "recompositionRunner", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/runtime/MonotonicFrameClock;", "Lkotlin/ParameterName;", "name", "parentFrameClock", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordComposerModifications", "onEachInvalidComposition", "recordFailedCompositionLocked", "recordInspectionTable", "table", "Landroidx/compose/runtime/tooling/CompositionData;", "recordInspectionTable$runtime_release", "registerComposition", "registerComposition$runtime_release", "registerRunnerJob", "callingJob", "removeKnownCompositionLocked", "reportRemovedComposition", "reportRemovedComposition$runtime_release", "resetErrorState", "resumeCompositionFrameClock", "retryFailedCompositions", "runFrameLoop", "frameSignal", "Landroidx/compose/runtime/ProduceFrameSignal;", "(Landroidx/compose/runtime/MonotonicFrameClock;Landroidx/compose/runtime/ProduceFrameSignal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runRecomposeAndApplyChanges", "runRecomposeConcurrentlyAndApplyChanges", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregisterComposition", "unregisterComposition$runtime_release", "writeObserverOf", "Companion", "HotReloadable", "RecomposerErrorState", "RecomposerInfoImpl", "State", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Recomposer extends androidx.compose.runtime.CompositionContext {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.Recomposer.Companion Companion = null;
    private static final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> _hotReloadEnabled = null;
    private static final kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<androidx.compose.runtime.Recomposer.RecomposerInfoImpl>> _runningRecomposers = null;
    private final java.util.List<androidx.compose.runtime.ControlledComposition> _knownCompositions;
    private java.util.List<? extends androidx.compose.runtime.ControlledComposition> _knownCompositionsCache;
    private final kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer.State> _state;
    private final androidx.compose.runtime.BroadcastFrameClock broadcastFrameClock;
    private long changeCount;
    private java.lang.Throwable closeCause;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> compositionInvalidations;
    private final java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> compositionValueStatesAvailable;
    private final java.util.List<androidx.compose.runtime.MovableContentStateReference> compositionValuesAwaitingInsert;
    private final java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> compositionValuesRemoved;
    private final java.util.List<androidx.compose.runtime.ControlledComposition> compositionsAwaitingApply;
    private java.util.Set<androidx.compose.runtime.ControlledComposition> compositionsRemoved;
    private int concurrentCompositionsOutstanding;
    private final kotlin.coroutines.CoroutineContext effectCoroutineContext;
    private final kotlinx.coroutines.CompletableJob effectJob;
    private androidx.compose.runtime.Recomposer.RecomposerErrorState errorState;
    private java.util.List<androidx.compose.runtime.ControlledComposition> failedCompositions;
    private boolean frameClockPaused;
    private boolean isClosed;
    private final androidx.compose.runtime.Recomposer.RecomposerInfoImpl recomposerInfo;
    private kotlinx.coroutines.Job runnerJob;
    private androidx.collection.MutableScatterSet<java.lang.Object> snapshotInvalidations;
    private final java.lang.Object stateLock;
    private kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> workContinuation;

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u000bR\u00020\fH\u0002J\r\u0010\u0016\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\"J\u0014\u0010#\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u000bR\u00020\fH\u0002J\r\u0010$\u001a\u00020\u0001H\u0000¢\u0006\u0002\b%J\u0015\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0005H\u0000¢\u0006\u0002\b(R.\u0010\u0003\u001a\"\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004j\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u000bR\u00020\f0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006)"}, d2 = {"Landroidx/compose/runtime/Recomposer$Companion;", "", "()V", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "_runningRecomposers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/Recomposer;", "runningRecomposers", "Lkotlinx/coroutines/flow/StateFlow;", "", "Landroidx/compose/runtime/RecomposerInfo;", "getRunningRecomposers", "()Lkotlinx/coroutines/flow/StateFlow;", "addRunning", "", "info", "clearErrors", "clearErrors$runtime_release", "getCurrentErrors", "", "Landroidx/compose/runtime/RecomposerErrorInfo;", "getCurrentErrors$runtime_release", "invalidateGroupsWithKey", "key", "", "invalidateGroupsWithKey$runtime_release", "loadStateAndComposeForHotReload", "token", "loadStateAndComposeForHotReload$runtime_release", "removeRunning", "saveStateAndDisposeForHotReload", "saveStateAndDisposeForHotReload$runtime_release", "setHotReloadEnabled", "value", "setHotReloadEnabled$runtime_release", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ void access$addRunning(androidx.compose.runtime.Recomposer.Companion r0, androidx.compose.runtime.Recomposer.RecomposerInfoImpl r1) {
                r0.addRunning(r1)
                return
        }

        public static final /* synthetic */ void access$removeRunning(androidx.compose.runtime.Recomposer.Companion r0, androidx.compose.runtime.Recomposer.RecomposerInfoImpl r1) {
                r0.removeRunning(r1)
                return
        }

        private final void addRunning(androidx.compose.runtime.Recomposer.RecomposerInfoImpl r4) {
                r3 = this;
            L0:
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.add(r4)
                if (r0 == r1) goto L1a
                kotlinx.coroutines.flow.MutableStateFlow r2 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L0
            L1a:
                return
        }

        private final void removeRunning(androidx.compose.runtime.Recomposer.RecomposerInfoImpl r4) {
                r3 = this;
            L0:
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet) r0
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r1 = r0.remove(r4)
                if (r0 == r1) goto L1a
                kotlinx.coroutines.flow.MutableStateFlow r2 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                boolean r0 = r2.compareAndSet(r0, r1)
                if (r0 == 0) goto L0
            L1a:
                return
        }

        public final void clearErrors$runtime_release() {
                r3 = this;
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.Iterator r0 = r0.iterator()
            L15:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r0.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r2 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r2
                androidx.compose.runtime.Recomposer$RecomposerErrorState r2 = r2.resetErrorState()
                if (r2 == 0) goto L15
                r1.add(r2)
                goto L15
            L2b:
                java.util.List r1 = (java.util.List) r1
                return
        }

        public final java.util.List<androidx.compose.runtime.RecomposerErrorInfo> getCurrentErrors$runtime_release() {
                r3 = this;
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.Iterator r0 = r0.iterator()
            L15:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r0.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r2 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r2
                androidx.compose.runtime.RecomposerErrorInfo r2 = r2.getCurrentError()
                if (r2 == 0) goto L15
                r1.add(r2)
                goto L15
            L2b:
                java.util.List r1 = (java.util.List) r1
                return r1
        }

        public final kotlinx.coroutines.flow.StateFlow<java.util.Set<androidx.compose.runtime.RecomposerInfo>> getRunningRecomposers() {
                r1 = this;
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
                return r0
        }

        public final void invalidateGroupsWithKey$runtime_release(int r4) {
                r3 = this;
                java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.Recomposer.access$get_hotReloadEnabled$cp()
                r1 = 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.set(r1)
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r0 = r0.iterator()
            L1a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L3d
                java.lang.Object r1 = r0.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r1 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r1
                androidx.compose.runtime.RecomposerErrorInfo r2 = r1.getCurrentError()
                if (r2 == 0) goto L33
                boolean r2 = r2.getRecoverable()
                if (r2 != 0) goto L33
                goto L1a
            L33:
                r1.resetErrorState()
                r1.invalidateGroupsWithKey(r4)
                r1.retryFailedCompositions()
                goto L1a
            L3d:
                return
        }

        public final void loadStateAndComposeForHotReload$runtime_release(java.lang.Object r5) {
                r4 = this;
                java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.Recomposer.access$get_hotReloadEnabled$cp()
                r1 = 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.set(r1)
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r0 = r0.iterator()
            L1a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L2a
                java.lang.Object r1 = r0.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r1 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r1
                r1.resetErrorState()
                goto L1a
            L2a:
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.runtime.Recomposer.HotReloadable>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                java.util.List r5 = (java.util.List) r5
                int r0 = r5.size()
                r1 = 0
                r2 = r1
            L37:
                if (r2 >= r0) goto L45
                java.lang.Object r3 = r5.get(r2)
                androidx.compose.runtime.Recomposer$HotReloadable r3 = (androidx.compose.runtime.Recomposer.HotReloadable) r3
                r3.resetContent()
                int r2 = r2 + 1
                goto L37
            L45:
                int r0 = r5.size()
            L49:
                if (r1 >= r0) goto L57
                java.lang.Object r2 = r5.get(r1)
                androidx.compose.runtime.Recomposer$HotReloadable r2 = (androidx.compose.runtime.Recomposer.HotReloadable) r2
                r2.recompose()
                int r1 = r1 + 1
                goto L49
            L57:
                kotlinx.coroutines.flow.MutableStateFlow r5 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r5 = r5.getValue()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            L65:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L75
                java.lang.Object r0 = r5.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r0 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r0
                r0.retryFailedCompositions()
                goto L65
            L75:
                return
        }

        public final java.lang.Object saveStateAndDisposeForHotReload$runtime_release() {
                r3 = this;
                java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.Recomposer.access$get_hotReloadEnabled$cp()
                r1 = 1
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.set(r1)
                kotlinx.coroutines.flow.MutableStateFlow r0 = androidx.compose.runtime.Recomposer.access$get_runningRecomposers$cp()
                java.lang.Object r0 = r0.getValue()
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.Iterator r0 = r0.iterator()
            L21:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L37
                java.lang.Object r2 = r0.next()
                androidx.compose.runtime.Recomposer$RecomposerInfoImpl r2 = (androidx.compose.runtime.Recomposer.RecomposerInfoImpl) r2
                java.util.List r2 = r2.saveStateAndDisposeForHotReload()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                kotlin.collections.CollectionsKt.addAll(r1, r2)
                goto L21
            L37:
                java.util.List r1 = (java.util.List) r1
                return r1
        }

        public final void setHotReloadEnabled$runtime_release(boolean r2) {
                r1 = this;
                java.util.concurrent.atomic.AtomicReference r0 = androidx.compose.runtime.Recomposer.access$get_hotReloadEnabled$cp()
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                r0.set(r2)
                return
        }
    }

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007R\u001b\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/Recomposer$HotReloadable;", "", "composition", "Landroidx/compose/runtime/CompositionImpl;", "(Landroidx/compose/runtime/CompositionImpl;)V", "composable", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/jvm/functions/Function2;", "clearContent", "recompose", "resetContent", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class HotReloadable {
        private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> composable;
        private final androidx.compose.runtime.CompositionImpl composition;

        public HotReloadable(androidx.compose.runtime.CompositionImpl r1) {
                r0 = this;
                r0.<init>()
                r0.composition = r1
                kotlin.jvm.functions.Function2 r1 = r1.getComposable()
                r0.composable = r1
                return
        }

        public final void clearContent() {
                r2 = this;
                androidx.compose.runtime.CompositionImpl r0 = r2.composition
                boolean r0 = r0.isRoot()
                if (r0 == 0) goto L13
                androidx.compose.runtime.CompositionImpl r0 = r2.composition
                androidx.compose.runtime.ComposableSingletons$RecomposerKt r1 = androidx.compose.runtime.ComposableSingletons$RecomposerKt.INSTANCE
                kotlin.jvm.functions.Function2 r1 = r1.m3299getLambda1$runtime_release()
                r0.setContent(r1)
            L13:
                return
        }

        public final void recompose() {
                r2 = this;
                androidx.compose.runtime.CompositionImpl r0 = r2.composition
                boolean r0 = r0.isRoot()
                if (r0 == 0) goto Lf
                androidx.compose.runtime.CompositionImpl r0 = r2.composition
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1 = r2.composable
                r0.setContent(r1)
            Lf:
                return
        }

        public final void resetContent() {
                r2 = this;
                androidx.compose.runtime.CompositionImpl r0 = r2.composition
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1 = r2.composable
                r0.setComposable(r1)
                return
        }
    }

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "Landroidx/compose/runtime/RecomposerErrorInfo;", "recoverable", "", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(ZLjava/lang/Exception;)V", "getCause", "()Ljava/lang/Exception;", "getRecoverable", "()Z", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class RecomposerErrorState implements androidx.compose.runtime.RecomposerErrorInfo {
        private final java.lang.Exception cause;
        private final boolean recoverable;

        public RecomposerErrorState(boolean r1, java.lang.Exception r2) {
                r0 = this;
                r0.<init>()
                r0.recoverable = r1
                r0.cause = r2
                return
        }

        @Override // androidx.compose.runtime.RecomposerErrorInfo
        public java.lang.Exception getCause() {
                r1 = this;
                java.lang.Exception r0 = r1.cause
                return r0
        }

        @Override // androidx.compose.runtime.RecomposerErrorInfo
        public boolean getRecoverable() {
                r1 = this;
                boolean r0 = r1.recoverable
                return r0
        }
    }

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0006\u0010\u001a\u001a\u00020\u0015J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cR\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/RecomposerInfo;", "(Landroidx/compose/runtime/Recomposer;)V", "changeCount", "", "getChangeCount", "()J", "currentError", "Landroidx/compose/runtime/RecomposerErrorInfo;", "getCurrentError", "()Landroidx/compose/runtime/RecomposerErrorInfo;", "hasPendingWork", "", "getHasPendingWork", "()Z", "state", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/compose/runtime/Recomposer$State;", "getState", "()Lkotlinx/coroutines/flow/Flow;", "invalidateGroupsWithKey", "", "key", "", "resetErrorState", "Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "retryFailedCompositions", "saveStateAndDisposeForHotReload", "", "Landroidx/compose/runtime/Recomposer$HotReloadable;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class RecomposerInfoImpl implements androidx.compose.runtime.RecomposerInfo {
        final /* synthetic */ androidx.compose.runtime.Recomposer this$0;

        public RecomposerInfoImpl(androidx.compose.runtime.Recomposer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // androidx.compose.runtime.RecomposerInfo
        public long getChangeCount() {
                r2 = this;
                androidx.compose.runtime.Recomposer r0 = r2.this$0
                long r0 = r0.getChangeCount()
                return r0
        }

        public final androidx.compose.runtime.RecomposerErrorInfo getCurrentError() {
                r2 = this;
                androidx.compose.runtime.Recomposer r0 = r2.this$0
                java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
                androidx.compose.runtime.Recomposer r1 = r2.this$0
                monitor-enter(r0)
                androidx.compose.runtime.Recomposer$RecomposerErrorState r1 = androidx.compose.runtime.Recomposer.access$getErrorState$p(r1)     // Catch: java.lang.Throwable -> L11
                monitor-exit(r0)
                androidx.compose.runtime.RecomposerErrorInfo r1 = (androidx.compose.runtime.RecomposerErrorInfo) r1
                return r1
            L11:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }

        @Override // androidx.compose.runtime.RecomposerInfo
        public boolean getHasPendingWork() {
                r1 = this;
                androidx.compose.runtime.Recomposer r0 = r1.this$0
                boolean r0 = r0.getHasPendingWork()
                return r0
        }

        @Override // androidx.compose.runtime.RecomposerInfo
        public kotlinx.coroutines.flow.Flow<androidx.compose.runtime.Recomposer.State> getState() {
                r1 = this;
                androidx.compose.runtime.Recomposer r0 = r1.this$0
                kotlinx.coroutines.flow.StateFlow r0 = r0.getCurrentState()
                kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
                return r0
        }

        public final void invalidateGroupsWithKey(int r8) {
                r7 = this;
                androidx.compose.runtime.Recomposer r0 = r7.this$0
                java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
                androidx.compose.runtime.Recomposer r1 = r7.this$0
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.Recomposer.access$getKnownCompositions(r1)     // Catch: java.lang.Throwable -> L4d
                monitor-exit(r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                int r2 = r1.size()
                r0.<init>(r2)
                int r2 = r1.size()
                r3 = 0
                r4 = r3
            L1d:
                if (r4 >= r2) goto L38
                java.lang.Object r5 = r1.get(r4)
                androidx.compose.runtime.ControlledComposition r5 = (androidx.compose.runtime.ControlledComposition) r5
                boolean r6 = r5 instanceof androidx.compose.runtime.CompositionImpl
                if (r6 == 0) goto L2c
                androidx.compose.runtime.CompositionImpl r5 = (androidx.compose.runtime.CompositionImpl) r5
                goto L2d
            L2c:
                r5 = 0
            L2d:
                if (r5 == 0) goto L35
                r6 = r0
                java.util.Collection r6 = (java.util.Collection) r6
                r6.add(r5)
            L35:
                int r4 = r4 + 1
                goto L1d
            L38:
                java.util.List r0 = (java.util.List) r0
                int r1 = r0.size()
            L3e:
                if (r3 >= r1) goto L4c
                java.lang.Object r2 = r0.get(r3)
                androidx.compose.runtime.CompositionImpl r2 = (androidx.compose.runtime.CompositionImpl) r2
                r2.invalidateGroupsWithKey(r8)
                int r3 = r3 + 1
                goto L3e
            L4c:
                return
            L4d:
                r8 = move-exception
                monitor-exit(r0)
                throw r8
        }

        public final androidx.compose.runtime.Recomposer.RecomposerErrorState resetErrorState() {
                r1 = this;
                androidx.compose.runtime.Recomposer r0 = r1.this$0
                androidx.compose.runtime.Recomposer$RecomposerErrorState r0 = androidx.compose.runtime.Recomposer.access$resetErrorState(r0)
                return r0
        }

        public final void retryFailedCompositions() {
                r1 = this;
                androidx.compose.runtime.Recomposer r0 = r1.this$0
                androidx.compose.runtime.Recomposer.access$retryFailedCompositions(r0)
                return
        }

        public final java.util.List<androidx.compose.runtime.Recomposer.HotReloadable> saveStateAndDisposeForHotReload() {
                r7 = this;
                androidx.compose.runtime.Recomposer r0 = r7.this$0
                java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r0)
                androidx.compose.runtime.Recomposer r1 = r7.this$0
                monitor-enter(r0)
                java.util.List r1 = androidx.compose.runtime.Recomposer.access$getKnownCompositions(r1)     // Catch: java.lang.Throwable -> L63
                monitor-exit(r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                int r2 = r1.size()
                r0.<init>(r2)
                int r2 = r1.size()
                r3 = 0
                r4 = r3
            L1d:
                if (r4 >= r2) goto L38
                java.lang.Object r5 = r1.get(r4)
                androidx.compose.runtime.ControlledComposition r5 = (androidx.compose.runtime.ControlledComposition) r5
                boolean r6 = r5 instanceof androidx.compose.runtime.CompositionImpl
                if (r6 == 0) goto L2c
                androidx.compose.runtime.CompositionImpl r5 = (androidx.compose.runtime.CompositionImpl) r5
                goto L2d
            L2c:
                r5 = 0
            L2d:
                if (r5 == 0) goto L35
                r6 = r0
                java.util.Collection r6 = (java.util.Collection) r6
                r6.add(r5)
            L35:
                int r4 = r4 + 1
                goto L1d
            L38:
                java.util.List r0 = (java.util.List) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                int r2 = r0.size()
                r1.<init>(r2)
                int r2 = r0.size()
            L47:
                if (r3 >= r2) goto L60
                java.lang.Object r4 = r0.get(r3)
                r5 = r1
                java.util.Collection r5 = (java.util.Collection) r5
                androidx.compose.runtime.CompositionImpl r4 = (androidx.compose.runtime.CompositionImpl) r4
                androidx.compose.runtime.Recomposer$HotReloadable r6 = new androidx.compose.runtime.Recomposer$HotReloadable
                r6.<init>(r4)
                r6.clearContent()
                r5.add(r6)
                int r3 = r3 + 1
                goto L47
            L60:
                java.util.List r1 = (java.util.List) r1
                return r1
            L63:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
        }
    }

    /* compiled from: Recomposer.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/Recomposer$State;", "", "(Ljava/lang/String;I)V", "ShutDown", "ShuttingDown", "Inactive", "InactivePendingWork", "Idle", "PendingWork", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum State extends java.lang.Enum<androidx.compose.runtime.Recomposer.State> {
        private static final /* synthetic */ androidx.compose.runtime.Recomposer.State[] $VALUES = null;
        public static final androidx.compose.runtime.Recomposer.State Idle = null;
        public static final androidx.compose.runtime.Recomposer.State Inactive = null;
        public static final androidx.compose.runtime.Recomposer.State InactivePendingWork = null;
        public static final androidx.compose.runtime.Recomposer.State PendingWork = null;
        public static final androidx.compose.runtime.Recomposer.State ShutDown = null;
        public static final androidx.compose.runtime.Recomposer.State ShuttingDown = null;

        private static final /* synthetic */ androidx.compose.runtime.Recomposer.State[] $values() {
                androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.ShutDown
                androidx.compose.runtime.Recomposer$State r1 = androidx.compose.runtime.Recomposer.State.ShuttingDown
                androidx.compose.runtime.Recomposer$State r2 = androidx.compose.runtime.Recomposer.State.Inactive
                androidx.compose.runtime.Recomposer$State r3 = androidx.compose.runtime.Recomposer.State.InactivePendingWork
                androidx.compose.runtime.Recomposer$State r4 = androidx.compose.runtime.Recomposer.State.Idle
                androidx.compose.runtime.Recomposer$State r5 = androidx.compose.runtime.Recomposer.State.PendingWork
                androidx.compose.runtime.Recomposer$State[] r0 = new androidx.compose.runtime.Recomposer.State[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "ShutDown"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.ShutDown = r0
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "ShuttingDown"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.ShuttingDown = r0
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "Inactive"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.Inactive = r0
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "InactivePendingWork"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.InactivePendingWork = r0
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "Idle"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.Idle = r0
                androidx.compose.runtime.Recomposer$State r0 = new androidx.compose.runtime.Recomposer$State
                java.lang.String r1 = "PendingWork"
                r2 = 5
                r0.<init>(r1, r2)
                androidx.compose.runtime.Recomposer.State.PendingWork = r0
                androidx.compose.runtime.Recomposer$State[] r0 = $values()
                androidx.compose.runtime.Recomposer.State.$VALUES = r0
                return
        }

        State(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.runtime.Recomposer.State valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.runtime.Recomposer$State> r0 = androidx.compose.runtime.Recomposer.State.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.runtime.Recomposer$State r1 = (androidx.compose.runtime.Recomposer.State) r1
                return r1
        }

        public static androidx.compose.runtime.Recomposer.State[] values() {
                androidx.compose.runtime.Recomposer$State[] r0 = androidx.compose.runtime.Recomposer.State.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.runtime.Recomposer$State[] r0 = (androidx.compose.runtime.Recomposer.State[]) r0
                return r0
        }
    }

    static {
            androidx.compose.runtime.Recomposer$Companion r0 = new androidx.compose.runtime.Recomposer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.Recomposer.Companion = r0
            r0 = 8
            androidx.compose.runtime.Recomposer.$stable = r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.persistentSetOf()
            kotlinx.coroutines.flow.MutableStateFlow r0 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(r0)
            androidx.compose.runtime.Recomposer._runningRecomposers = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.<init>(r1)
            androidx.compose.runtime.Recomposer._hotReloadEnabled = r0
            return
    }

    public Recomposer(kotlin.coroutines.CoroutineContext r6) {
            r5 = this;
            r5.<init>()
            androidx.compose.runtime.BroadcastFrameClock r0 = new androidx.compose.runtime.BroadcastFrameClock
            androidx.compose.runtime.Recomposer$broadcastFrameClock$1 r1 = new androidx.compose.runtime.Recomposer$broadcastFrameClock$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.<init>(r1)
            r5.broadcastFrameClock = r0
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r5.stateLock = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r5._knownCompositions = r1
            androidx.collection.MutableScatterSet r1 = new androidx.collection.MutableScatterSet
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            r5.snapshotInvalidations = r1
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.runtime.ControlledComposition[] r2 = new androidx.compose.runtime.ControlledComposition[r2]
            r1.<init>(r2, r4)
            r5.compositionInvalidations = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r5.compositionsAwaitingApply = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r5.compositionValuesAwaitingInsert = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r5.compositionValuesRemoved = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r5.compositionValueStatesAvailable = r1
            androidx.compose.runtime.Recomposer$State r1 = androidx.compose.runtime.Recomposer.State.Inactive
            kotlinx.coroutines.flow.MutableStateFlow r1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(r1)
            r5._state = r1
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r1 = r6.get(r1)
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            kotlinx.coroutines.CompletableJob r1 = kotlinx.coroutines.JobKt.Job(r1)
            androidx.compose.runtime.Recomposer$effectJob$1$1 r2 = new androidx.compose.runtime.Recomposer$effectJob$1$1
            r2.<init>(r5)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.invokeOnCompletion(r2)
            r5.effectJob = r1
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r0)
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlin.coroutines.CoroutineContext r6 = r6.plus(r1)
            r5.effectCoroutineContext = r6
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r6 = new androidx.compose.runtime.Recomposer$RecomposerInfoImpl
            r6.<init>(r5)
            r5.recomposerInfo = r6
            return
    }

    public static final /* synthetic */ java.lang.Object access$awaitWorkAvailable(androidx.compose.runtime.Recomposer r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.awaitWorkAvailable(r1)
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.CancellableContinuation access$deriveStateLocked(androidx.compose.runtime.Recomposer r0) {
            kotlinx.coroutines.CancellableContinuation r0 = r0.deriveStateLocked()
            return r0
    }

    public static final /* synthetic */ void access$discardUnusedValues(androidx.compose.runtime.Recomposer r0) {
            r0.discardUnusedValues()
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.BroadcastFrameClock access$getBroadcastFrameClock$p(androidx.compose.runtime.Recomposer r0) {
            androidx.compose.runtime.BroadcastFrameClock r0 = r0.broadcastFrameClock
            return r0
    }

    public static final /* synthetic */ java.lang.Throwable access$getCloseCause$p(androidx.compose.runtime.Recomposer r0) {
            java.lang.Throwable r0 = r0.closeCause
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getCompositionInvalidations$p(androidx.compose.runtime.Recomposer r0) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r0 = r0.compositionInvalidations
            return r0
    }

    public static final /* synthetic */ java.util.List access$getCompositionValuesAwaitingInsert$p(androidx.compose.runtime.Recomposer r0) {
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r0 = r0.compositionValuesAwaitingInsert
            return r0
    }

    public static final /* synthetic */ java.util.List access$getCompositionsAwaitingApply$p(androidx.compose.runtime.Recomposer r0) {
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r0.compositionsAwaitingApply
            return r0
    }

    public static final /* synthetic */ int access$getConcurrentCompositionsOutstanding$p(androidx.compose.runtime.Recomposer r0) {
            int r0 = r0.concurrentCompositionsOutstanding
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.Recomposer.RecomposerErrorState access$getErrorState$p(androidx.compose.runtime.Recomposer r0) {
            androidx.compose.runtime.Recomposer$RecomposerErrorState r0 = r0.errorState
            return r0
    }

    public static final /* synthetic */ boolean access$getHasBroadcastFrameClockAwaiters(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.getHasBroadcastFrameClockAwaiters()
            return r0
    }

    public static final /* synthetic */ boolean access$getHasConcurrentFrameWorkLocked(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.getHasConcurrentFrameWorkLocked()
            return r0
    }

    public static final /* synthetic */ boolean access$getHasSchedulingWork(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.getHasSchedulingWork()
            return r0
    }

    public static final /* synthetic */ java.util.List access$getKnownCompositions(androidx.compose.runtime.Recomposer r0) {
            java.util.List r0 = r0.getKnownCompositions()
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.Recomposer.RecomposerInfoImpl access$getRecomposerInfo$p(androidx.compose.runtime.Recomposer r0) {
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r0 = r0.recomposerInfo
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.Job access$getRunnerJob$p(androidx.compose.runtime.Recomposer r0) {
            kotlinx.coroutines.Job r0 = r0.runnerJob
            return r0
    }

    public static final /* synthetic */ boolean access$getShouldKeepRecomposing(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.getShouldKeepRecomposing()
            return r0
    }

    public static final /* synthetic */ androidx.collection.MutableScatterSet access$getSnapshotInvalidations$p(androidx.compose.runtime.Recomposer r0) {
            androidx.collection.MutableScatterSet<java.lang.Object> r0 = r0.snapshotInvalidations
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getStateLock$p(androidx.compose.runtime.Recomposer r0) {
            java.lang.Object r0 = r0.stateLock
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.CancellableContinuation access$getWorkContinuation$p(androidx.compose.runtime.Recomposer r0) {
            kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r0 = r0.workContinuation
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReference access$get_hotReloadEnabled$cp() {
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = androidx.compose.runtime.Recomposer._hotReloadEnabled
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.MutableStateFlow access$get_runningRecomposers$cp() {
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet<androidx.compose.runtime.Recomposer$RecomposerInfoImpl>> r0 = androidx.compose.runtime.Recomposer._runningRecomposers
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.MutableStateFlow access$get_state$p(androidx.compose.runtime.Recomposer r0) {
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ boolean access$isClosed$p(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.isClosed
            return r0
    }

    public static final /* synthetic */ java.util.List access$performInsertValues(androidx.compose.runtime.Recomposer r0, java.util.List r1, androidx.collection.MutableScatterSet r2) {
            java.util.List r0 = r0.performInsertValues(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.ControlledComposition access$performRecompose(androidx.compose.runtime.Recomposer r0, androidx.compose.runtime.ControlledComposition r1, androidx.collection.MutableScatterSet r2) {
            androidx.compose.runtime.ControlledComposition r0 = r0.performRecompose(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$recompositionRunner(androidx.compose.runtime.Recomposer r0, kotlin.jvm.functions.Function3 r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.recompositionRunner(r1, r2)
            return r0
    }

    public static final /* synthetic */ boolean access$recordComposerModifications(androidx.compose.runtime.Recomposer r0) {
            boolean r0 = r0.recordComposerModifications()
            return r0
    }

    public static final /* synthetic */ void access$recordFailedCompositionLocked(androidx.compose.runtime.Recomposer r0, androidx.compose.runtime.ControlledComposition r1) {
            r0.recordFailedCompositionLocked(r1)
            return
    }

    public static final /* synthetic */ void access$registerRunnerJob(androidx.compose.runtime.Recomposer r0, kotlinx.coroutines.Job r1) {
            r0.registerRunnerJob(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.Recomposer.RecomposerErrorState access$resetErrorState(androidx.compose.runtime.Recomposer r0) {
            androidx.compose.runtime.Recomposer$RecomposerErrorState r0 = r0.resetErrorState()
            return r0
    }

    public static final /* synthetic */ void access$retryFailedCompositions(androidx.compose.runtime.Recomposer r0) {
            r0.retryFailedCompositions()
            return
    }

    public static final /* synthetic */ java.lang.Object access$runFrameLoop(androidx.compose.runtime.Recomposer r0, androidx.compose.runtime.MonotonicFrameClock r1, androidx.compose.runtime.ProduceFrameSignal r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.runFrameLoop(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$setChangeCount$p(androidx.compose.runtime.Recomposer r0, long r1) {
            r0.changeCount = r1
            return
    }

    public static final /* synthetic */ void access$setCloseCause$p(androidx.compose.runtime.Recomposer r0, java.lang.Throwable r1) {
            r0.closeCause = r1
            return
    }

    public static final /* synthetic */ void access$setCompositionsRemoved$p(androidx.compose.runtime.Recomposer r0, java.util.Set r1) {
            r0.compositionsRemoved = r1
            return
    }

    public static final /* synthetic */ void access$setConcurrentCompositionsOutstanding$p(androidx.compose.runtime.Recomposer r0, int r1) {
            r0.concurrentCompositionsOutstanding = r1
            return
    }

    public static final /* synthetic */ void access$setRunnerJob$p(androidx.compose.runtime.Recomposer r0, kotlinx.coroutines.Job r1) {
            r0.runnerJob = r1
            return
    }

    public static final /* synthetic */ void access$setSnapshotInvalidations$p(androidx.compose.runtime.Recomposer r0, androidx.collection.MutableScatterSet r1) {
            r0.snapshotInvalidations = r1
            return
    }

    public static final /* synthetic */ void access$setWorkContinuation$p(androidx.compose.runtime.Recomposer r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.workContinuation = r1
            return
    }

    private final void addKnownCompositionLocked(androidx.compose.runtime.ControlledComposition r2) {
            r1 = this;
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r1._knownCompositions
            java.util.Collection r0 = (java.util.Collection) r0
            r0.add(r2)
            r2 = 0
            r1._knownCompositionsCache = r2
            return
    }

    private final void applyAndCheck(androidx.compose.runtime.snapshots.MutableSnapshot r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotApplyResult r0 = r3.apply()     // Catch: java.lang.Throwable -> L18
            boolean r0 = r0 instanceof androidx.compose.runtime.snapshots.SnapshotApplyResult.Failure     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto Lc
            r3.dispose()
            return
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition."
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L18
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L18
            throw r0     // Catch: java.lang.Throwable -> L18
        L18:
            r0 = move-exception
            r3.dispose()
            throw r0
    }

    private final java.lang.Object awaitWorkAvailable(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r4.getHasSchedulingWork()
            if (r0 != 0) goto L50
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            java.lang.Object r2 = access$getStateLock$p(r4)
            monitor-enter(r2)
            boolean r3 = access$getHasSchedulingWork(r4)     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L22
            goto L26
        L22:
            access$setWorkContinuation$p(r4, r1)     // Catch: java.lang.Throwable -> L4d
            r1 = 0
        L26:
            monitor-exit(r2)
            if (r1 == 0) goto L36
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
            r1.resumeWith(r2)
        L36:
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L43
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L43:
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r5) goto L4a
            return r0
        L4a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L4d:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L50:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final void clearKnownCompositionsLocked() {
            r1 = this;
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r1._knownCompositions
            r0.clear()
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r1._knownCompositionsCache = r0
            return
    }

    private final <T> T composing(androidx.compose.runtime.ControlledComposition r3, androidx.collection.MutableScatterSet<java.lang.Object> r4, kotlin.jvm.functions.Function0<? extends T> r5) {
            r2 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            kotlin.jvm.functions.Function1 r1 = r2.readObserverOf(r3)
            kotlin.jvm.functions.Function1 r3 = r2.writeObserverOf(r3, r4)
            androidx.compose.runtime.snapshots.MutableSnapshot r3 = r0.takeMutableSnapshot(r1, r3)
            r4 = 1
            r0 = r3
            androidx.compose.runtime.snapshots.Snapshot r0 = (androidx.compose.runtime.snapshots.Snapshot) r0     // Catch: java.lang.Throwable -> L38
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.makeCurrent()     // Catch: java.lang.Throwable -> L38
            java.lang.Object r5 = r5.invoke()     // Catch: java.lang.Throwable -> L2d
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)     // Catch: java.lang.Throwable -> L38
            r0.restoreCurrent(r1)     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            r2.applyAndCheck(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            return r5
        L2d:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)     // Catch: java.lang.Throwable -> L38
            r0.restoreCurrent(r1)     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)     // Catch: java.lang.Throwable -> L38
            throw r5     // Catch: java.lang.Throwable -> L38
        L38:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            r2.applyAndCheck(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r5
    }

    private final kotlinx.coroutines.CancellableContinuation<kotlin.Unit> deriveStateLocked() {
            r4 = this;
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r0 = r4._state
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.Recomposer$State r0 = (androidx.compose.runtime.Recomposer.State) r0
            androidx.compose.runtime.Recomposer$State r1 = androidx.compose.runtime.Recomposer.State.ShuttingDown
            java.lang.Enum r1 = (java.lang.Enum) r1
            int r0 = r0.compareTo(r1)
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 > 0) goto L3c
            r4.clearKnownCompositionsLocked()
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r0.<init>(r1, r2, r3)
            r4.snapshotInvalidations = r0
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r0 = r4.compositionInvalidations
            r0.clear()
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r4.compositionsAwaitingApply
            r0.clear()
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r0 = r4.compositionValuesAwaitingInsert
            r0.clear()
            r4.failedCompositions = r3
            kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r0 = r4.workContinuation
            if (r0 == 0) goto L37
            kotlinx.coroutines.CancellableContinuation.DefaultImpls.cancel$default(r0, r3, r2, r3)
        L37:
            r4.workContinuation = r3
            r4.errorState = r3
            return r3
        L3c:
            androidx.compose.runtime.Recomposer$RecomposerErrorState r0 = r4.errorState
            if (r0 == 0) goto L43
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.Inactive
            goto L93
        L43:
            kotlinx.coroutines.Job r0 = r4.runnerJob
            if (r0 != 0) goto L5f
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r0.<init>(r1, r2, r3)
            r4.snapshotInvalidations = r0
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r0 = r4.compositionInvalidations
            r0.clear()
            boolean r0 = r4.getHasBroadcastFrameClockAwaitersLocked()
            if (r0 == 0) goto L5c
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.InactivePendingWork
            goto L93
        L5c:
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.Inactive
            goto L93
        L5f:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r0 = r4.compositionInvalidations
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto L91
            androidx.collection.MutableScatterSet<java.lang.Object> r0 = r4.snapshotInvalidations
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto L91
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r4.compositionsAwaitingApply
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L91
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r0 = r4.compositionValuesAwaitingInsert
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L91
            int r0 = r4.concurrentCompositionsOutstanding
            if (r0 > 0) goto L91
            boolean r0 = r4.getHasBroadcastFrameClockAwaitersLocked()
            if (r0 == 0) goto L8e
            goto L91
        L8e:
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.Idle
            goto L93
        L91:
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.PendingWork
        L93:
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r1 = r4._state
            r1.setValue(r0)
            androidx.compose.runtime.Recomposer$State r1 = androidx.compose.runtime.Recomposer.State.PendingWork
            if (r0 != r1) goto La1
            kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r0 = r4.workContinuation
            r4.workContinuation = r3
            r3 = r0
        La1:
            return r3
    }

    private final void discardUnusedValues() {
            r9 = this;
            java.lang.Object r0 = r9.stateLock
            monitor-enter(r0)
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r1 = r9.compositionValuesRemoved     // Catch: java.lang.Throwable -> L78
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L78
            r2 = 0
            if (r1 != 0) goto L4e
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r1 = r9.compositionValuesRemoved     // Catch: java.lang.Throwable -> L78
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L78
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L78
            java.util.List r1 = kotlin.collections.CollectionsKt.flatten(r1)     // Catch: java.lang.Throwable -> L78
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r3 = r9.compositionValuesRemoved     // Catch: java.lang.Throwable -> L78
            r3.clear()     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L78
            int r4 = r1.size()     // Catch: java.lang.Throwable -> L78
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L78
            int r4 = r1.size()     // Catch: java.lang.Throwable -> L78
            r5 = r2
        L2b:
            if (r5 >= r4) goto L46
            java.lang.Object r6 = r1.get(r5)     // Catch: java.lang.Throwable -> L78
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7     // Catch: java.lang.Throwable -> L78
            androidx.compose.runtime.MovableContentStateReference r6 = (androidx.compose.runtime.MovableContentStateReference) r6     // Catch: java.lang.Throwable -> L78
            java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> r8 = r9.compositionValueStatesAvailable     // Catch: java.lang.Throwable -> L78
            java.lang.Object r8 = r8.get(r6)     // Catch: java.lang.Throwable -> L78
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r8)     // Catch: java.lang.Throwable -> L78
            r7.add(r6)     // Catch: java.lang.Throwable -> L78
            int r5 = r5 + 1
            goto L2b
        L46:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L78
            java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> r1 = r9.compositionValueStatesAvailable     // Catch: java.lang.Throwable -> L78
            r1.clear()     // Catch: java.lang.Throwable -> L78
            goto L52
        L4e:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L78
        L52:
            monitor-exit(r0)
            int r0 = r3.size()
        L57:
            if (r2 >= r0) goto L77
            java.lang.Object r1 = r3.get(r2)
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r4 = r1.component1()
            androidx.compose.runtime.MovableContentStateReference r4 = (androidx.compose.runtime.MovableContentStateReference) r4
            java.lang.Object r1 = r1.component2()
            androidx.compose.runtime.MovableContentState r1 = (androidx.compose.runtime.MovableContentState) r1
            if (r1 == 0) goto L74
            androidx.compose.runtime.ControlledComposition r4 = r4.getComposition$runtime_release()
            r4.disposeUnusedMovableContent(r1)
        L74:
            int r2 = r2 + 1
            goto L57
        L77:
            return
        L78:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final boolean getHasBroadcastFrameClockAwaiters() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            boolean r1 = r2.getHasBroadcastFrameClockAwaitersLocked()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final boolean getHasBroadcastFrameClockAwaitersLocked() {
            r1 = this;
            boolean r0 = r1.frameClockPaused
            if (r0 != 0) goto Le
            androidx.compose.runtime.BroadcastFrameClock r0 = r1.broadcastFrameClock
            boolean r0 = r0.getHasAwaiters()
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    private final boolean getHasConcurrentFrameWorkLocked() {
            r1 = this;
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r1.compositionsAwaitingApply
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L13
            boolean r0 = r1.getHasBroadcastFrameClockAwaitersLocked()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    private final boolean getHasFrameWorkLocked() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r0 = r1.compositionInvalidations
            boolean r0 = r0.isNotEmpty()
            if (r0 != 0) goto L11
            boolean r0 = r1.getHasBroadcastFrameClockAwaitersLocked()
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            return r0
    }

    private final boolean getHasSchedulingWork() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.collection.MutableScatterSet<java.lang.Object> r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L1f
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L1c
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L1f
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L1f
            if (r1 != 0) goto L1c
            boolean r1 = r2.getHasBroadcastFrameClockAwaitersLocked()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            goto L1d
        L1c:
            r1 = 1
        L1d:
            monitor-exit(r0)
            return r1
        L1f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final java.util.List<androidx.compose.runtime.ControlledComposition> getKnownCompositions() {
            r2 = this;
            java.util.List<? extends androidx.compose.runtime.ControlledComposition> r0 = r2._knownCompositionsCache
            if (r0 != 0) goto L20
            r0 = r2
            androidx.compose.runtime.Recomposer r0 = (androidx.compose.runtime.Recomposer) r0
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r2._knownCompositions
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L14
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            goto L1e
        L14:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Collection r0 = (java.util.Collection) r0
            r1.<init>(r0)
            java.util.List r1 = (java.util.List) r1
            r0 = r1
        L1e:
            r2._knownCompositionsCache = r0
        L20:
            return r0
    }

    private final boolean getShouldKeepRecomposing() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            boolean r1 = r2.isClosed     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            if (r1 == 0) goto L27
            kotlinx.coroutines.CompletableJob r0 = r2.effectJob
            kotlin.sequences.Sequence r0 = r0.getChildren()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            boolean r1 = r1.isActive()
            if (r1 == 0) goto L12
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            return r0
        L29:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @kotlin.Deprecated(message = "Replaced by currentState as a StateFlow", replaceWith = @kotlin.ReplaceWith(expression = "currentState", imports = {}))
    public static /* synthetic */ void getState$annotations() {
            return
    }

    private final void performInitialMovableContentInserts(androidx.compose.runtime.ControlledComposition r6) {
            r5 = this;
            java.lang.Object r0 = r5.stateLock
            monitor-enter(r0)
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r1 = r5.compositionValuesAwaitingInsert     // Catch: java.lang.Throwable -> L40
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L40
            r3 = 0
        La:
            if (r3 >= r2) goto L3e
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L40
            androidx.compose.runtime.MovableContentStateReference r4 = (androidx.compose.runtime.MovableContentStateReference) r4     // Catch: java.lang.Throwable -> L40
            androidx.compose.runtime.ControlledComposition r4 = r4.getComposition$runtime_release()     // Catch: java.lang.Throwable -> L40
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)     // Catch: java.lang.Throwable -> L40
            if (r4 == 0) goto L3b
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L40
            monitor-exit(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            performInitialMovableContentInserts$fillToInsert(r0, r5, r6)
        L29:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L3a
            r1 = 0
            r5.performInsertValues(r0, r1)
            performInitialMovableContentInserts$fillToInsert(r0, r5, r6)
            goto L29
        L3a:
            return
        L3b:
            int r3 = r3 + 1
            goto La
        L3e:
            monitor-exit(r0)
            return
        L40:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    private static final void performInitialMovableContentInserts$fillToInsert(java.util.List<androidx.compose.runtime.MovableContentStateReference> r3, androidx.compose.runtime.Recomposer r4, androidx.compose.runtime.ControlledComposition r5) {
            r3.clear()
            java.lang.Object r0 = r4.stateLock
            monitor-enter(r0)
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r4 = r4.compositionValuesAwaitingInsert     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L2d
        Lc:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L29
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Throwable -> L2d
            androidx.compose.runtime.MovableContentStateReference r1 = (androidx.compose.runtime.MovableContentStateReference) r1     // Catch: java.lang.Throwable -> L2d
            androidx.compose.runtime.ControlledComposition r2 = r1.getComposition$runtime_release()     // Catch: java.lang.Throwable -> L2d
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto Lc
            r3.add(r1)     // Catch: java.lang.Throwable -> L2d
            r4.remove()     // Catch: java.lang.Throwable -> L2d
            goto Lc
        L29:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            return
        L2d:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    private final java.util.List<androidx.compose.runtime.ControlledComposition> performInsertValues(java.util.List<androidx.compose.runtime.MovableContentStateReference> r17, androidx.collection.MutableScatterSet<java.lang.Object> r18) {
            r16 = this;
            r1 = r16
            java.util.HashMap r0 = new java.util.HashMap
            int r2 = r17.size()
            r0.<init>(r2)
            int r2 = r17.size()
            r4 = 0
        L10:
            if (r4 >= r2) goto L38
            r5 = r17
            java.lang.Object r6 = r5.get(r4)
            r7 = r6
            androidx.compose.runtime.MovableContentStateReference r7 = (androidx.compose.runtime.MovableContentStateReference) r7
            androidx.compose.runtime.ControlledComposition r7 = r7.getComposition$runtime_release()
            r8 = r0
            java.util.Map r8 = (java.util.Map) r8
            java.lang.Object r9 = r8.get(r7)
            if (r9 != 0) goto L30
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r8.put(r7, r9)
        L30:
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            r9.add(r6)
            int r4 = r4 + 1
            goto L10
        L38:
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r2 = r0.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L42:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L168
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            androidx.compose.runtime.ControlledComposition r5 = (androidx.compose.runtime.ControlledComposition) r5
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            boolean r6 = r5.isComposing()
            r6 = r6 ^ 1
            androidx.compose.runtime.ComposerKt.runtimeCheck(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r6 = androidx.compose.runtime.snapshots.Snapshot.Companion
            kotlin.jvm.functions.Function1 r7 = r1.readObserverOf(r5)
            r8 = r18
            kotlin.jvm.functions.Function1 r9 = r1.writeObserverOf(r5, r8)
            androidx.compose.runtime.snapshots.MutableSnapshot r6 = r6.takeMutableSnapshot(r7, r9)
            r7 = r6
            androidx.compose.runtime.snapshots.Snapshot r7 = (androidx.compose.runtime.snapshots.Snapshot) r7     // Catch: java.lang.Throwable -> L163
            androidx.compose.runtime.snapshots.Snapshot r9 = r7.makeCurrent()     // Catch: java.lang.Throwable -> L163
            java.lang.Object r10 = r1.stateLock     // Catch: java.lang.Throwable -> L15e
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L15e
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15b
            int r12 = r4.size()     // Catch: java.lang.Throwable -> L15b
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L15b
            int r12 = r4.size()     // Catch: java.lang.Throwable -> L15b
            r13 = 0
        L8b:
            if (r13 >= r12) goto Lae
            java.lang.Object r14 = r4.get(r13)     // Catch: java.lang.Throwable -> L15b
            r15 = r11
            java.util.Collection r15 = (java.util.Collection) r15     // Catch: java.lang.Throwable -> L15b
            androidx.compose.runtime.MovableContentStateReference r14 = (androidx.compose.runtime.MovableContentStateReference) r14     // Catch: java.lang.Throwable -> L15b
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r3 = r1.compositionValuesRemoved     // Catch: java.lang.Throwable -> L15b
            r17 = r2
            androidx.compose.runtime.MovableContent r2 = r14.getContent$runtime_release()     // Catch: java.lang.Throwable -> L15b
            java.lang.Object r2 = androidx.compose.runtime.RecomposerKt.removeLastMultiValue(r3, r2)     // Catch: java.lang.Throwable -> L15b
            kotlin.Pair r2 = kotlin.TuplesKt.to(r14, r2)     // Catch: java.lang.Throwable -> L15b
            r15.add(r2)     // Catch: java.lang.Throwable -> L15b
            int r13 = r13 + 1
            r2 = r17
            goto L8b
        Lae:
            r17 = r2
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L15b
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L15e
            int r2 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r3 = 0
        Lb8:
            if (r3 >= r2) goto L14c
            java.lang.Object r4 = r11.get(r3)     // Catch: java.lang.Throwable -> L15e
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r4 = r4.getSecond()     // Catch: java.lang.Throwable -> L15e
            if (r4 != 0) goto Lc9
            int r3 = r3 + 1
            goto Lb8
        Lc9:
            int r2 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r3 = 0
        Lce:
            if (r3 >= r2) goto L14c
            java.lang.Object r4 = r11.get(r3)     // Catch: java.lang.Throwable -> L15e
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r4 = r4.getSecond()     // Catch: java.lang.Throwable -> L15e
            if (r4 == 0) goto Ldf
            int r3 = r3 + 1
            goto Lce
        Ldf:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15e
            int r3 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L15e
            int r3 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r4 = 0
        Led:
            if (r4 >= r3) goto L10e
            java.lang.Object r10 = r11.get(r4)     // Catch: java.lang.Throwable -> L15e
            kotlin.Pair r10 = (kotlin.Pair) r10     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r12 = r10.getSecond()     // Catch: java.lang.Throwable -> L15e
            if (r12 != 0) goto L102
            java.lang.Object r10 = r10.getFirst()     // Catch: java.lang.Throwable -> L15e
            androidx.compose.runtime.MovableContentStateReference r10 = (androidx.compose.runtime.MovableContentStateReference) r10     // Catch: java.lang.Throwable -> L15e
            goto L103
        L102:
            r10 = 0
        L103:
            if (r10 == 0) goto L10b
            r12 = r2
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L15e
            r12.add(r10)     // Catch: java.lang.Throwable -> L15e
        L10b:
            int r4 = r4 + 1
            goto Led
        L10e:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r3 = r1.stateLock     // Catch: java.lang.Throwable -> L15e
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L15e
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r4 = r1.compositionValuesAwaitingInsert     // Catch: java.lang.Throwable -> L149
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L149
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L149
            kotlin.collections.CollectionsKt.addAll(r4, r2)     // Catch: java.lang.Throwable -> L149
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L149
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15e
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L15e
            int r3 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L15e
            int r3 = r11.size()     // Catch: java.lang.Throwable -> L15e
            r4 = 0
        L12d:
            if (r4 >= r3) goto L145
            java.lang.Object r10 = r11.get(r4)     // Catch: java.lang.Throwable -> L15e
            r12 = r10
            kotlin.Pair r12 = (kotlin.Pair) r12     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r12 = r12.getSecond()     // Catch: java.lang.Throwable -> L15e
            if (r12 == 0) goto L142
            r12 = r2
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L15e
            r12.add(r10)     // Catch: java.lang.Throwable -> L15e
        L142:
            int r4 = r4 + 1
            goto L12d
        L145:
            r11 = r2
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Throwable -> L15e
            goto L14c
        L149:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L15e
            throw r0     // Catch: java.lang.Throwable -> L15e
        L14c:
            r5.insertMovableContent(r11)     // Catch: java.lang.Throwable -> L15e
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L15e
            r7.restoreCurrent(r9)     // Catch: java.lang.Throwable -> L163
            r1.applyAndCheck(r6)
            r2 = r17
            goto L42
        L15b:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L15e
            throw r0     // Catch: java.lang.Throwable -> L15e
        L15e:
            r0 = move-exception
            r7.restoreCurrent(r9)     // Catch: java.lang.Throwable -> L163
            throw r0     // Catch: java.lang.Throwable -> L163
        L163:
            r0 = move-exception
            r1.applyAndCheck(r6)
            throw r0
        L168:
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            return r0
    }

    private final androidx.compose.runtime.ControlledComposition performRecompose(androidx.compose.runtime.ControlledComposition r7, androidx.collection.MutableScatterSet<java.lang.Object> r8) {
            r6 = this;
            boolean r0 = r7.isComposing()
            r1 = 0
            if (r0 != 0) goto L5b
            boolean r0 = r7.isDisposed()
            if (r0 != 0) goto L5b
            java.util.Set<androidx.compose.runtime.ControlledComposition> r0 = r6.compositionsRemoved
            r2 = 1
            if (r0 == 0) goto L19
            boolean r0 = r0.contains(r7)
            if (r0 != r2) goto L19
            goto L5b
        L19:
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            kotlin.jvm.functions.Function1 r3 = r6.readObserverOf(r7)
            kotlin.jvm.functions.Function1 r4 = r6.writeObserverOf(r7, r8)
            androidx.compose.runtime.snapshots.MutableSnapshot r0 = r0.takeMutableSnapshot(r3, r4)
            r3 = r0
            androidx.compose.runtime.snapshots.Snapshot r3 = (androidx.compose.runtime.snapshots.Snapshot) r3     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.snapshots.Snapshot r4 = r3.makeCurrent()     // Catch: java.lang.Throwable -> L56
            if (r8 == 0) goto L43
            boolean r5 = r8.isNotEmpty()     // Catch: java.lang.Throwable -> L41
            if (r5 != r2) goto L43
            androidx.compose.runtime.Recomposer$performRecompose$1$1 r2 = new androidx.compose.runtime.Recomposer$performRecompose$1$1     // Catch: java.lang.Throwable -> L41
            r2.<init>(r8, r7)     // Catch: java.lang.Throwable -> L41
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2     // Catch: java.lang.Throwable -> L41
            r7.prepareCompose(r2)     // Catch: java.lang.Throwable -> L41
            goto L43
        L41:
            r7 = move-exception
            goto L52
        L43:
            boolean r8 = r7.recompose()     // Catch: java.lang.Throwable -> L41
            r3.restoreCurrent(r4)     // Catch: java.lang.Throwable -> L56
            r6.applyAndCheck(r0)
            if (r8 == 0) goto L50
            goto L51
        L50:
            r7 = r1
        L51:
            return r7
        L52:
            r3.restoreCurrent(r4)     // Catch: java.lang.Throwable -> L56
            throw r7     // Catch: java.lang.Throwable -> L56
        L56:
            r7 = move-exception
            r6.applyAndCheck(r0)
            throw r7
        L5b:
            return r1
    }

    private final void processCompositionError(java.lang.Exception r6, androidx.compose.runtime.ControlledComposition r7, boolean r8) {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = androidx.compose.runtime.Recomposer._hotReloadEnabled
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L54
            boolean r0 = r6 instanceof androidx.compose.runtime.ComposeRuntimeError
            if (r0 != 0) goto L54
            java.lang.Object r0 = r5.stateLock
            monitor-enter(r0)
            java.lang.String r2 = "Error was captured in composition while live edit was enabled."
            r3 = r6
            java.lang.Throwable r3 = (java.lang.Throwable) r3     // Catch: java.lang.Throwable -> L51
            androidx.compose.runtime.ActualAndroid_androidKt.logError(r2, r3)     // Catch: java.lang.Throwable -> L51
            java.util.List<androidx.compose.runtime.ControlledComposition> r2 = r5.compositionsAwaitingApply     // Catch: java.lang.Throwable -> L51
            r2.clear()     // Catch: java.lang.Throwable -> L51
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r2 = r5.compositionInvalidations     // Catch: java.lang.Throwable -> L51
            r2.clear()     // Catch: java.lang.Throwable -> L51
            androidx.collection.MutableScatterSet r2 = new androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L51
            r3 = 1
            r4 = 0
            r2.<init>(r1, r3, r4)     // Catch: java.lang.Throwable -> L51
            r5.snapshotInvalidations = r2     // Catch: java.lang.Throwable -> L51
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r1 = r5.compositionValuesAwaitingInsert     // Catch: java.lang.Throwable -> L51
            r1.clear()     // Catch: java.lang.Throwable -> L51
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r1 = r5.compositionValuesRemoved     // Catch: java.lang.Throwable -> L51
            r1.clear()     // Catch: java.lang.Throwable -> L51
            java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> r1 = r5.compositionValueStatesAvailable     // Catch: java.lang.Throwable -> L51
            r1.clear()     // Catch: java.lang.Throwable -> L51
            androidx.compose.runtime.Recomposer$RecomposerErrorState r1 = new androidx.compose.runtime.Recomposer$RecomposerErrorState     // Catch: java.lang.Throwable -> L51
            r1.<init>(r8, r6)     // Catch: java.lang.Throwable -> L51
            r5.errorState = r1     // Catch: java.lang.Throwable -> L51
            if (r7 == 0) goto L4c
            r5.recordFailedCompositionLocked(r7)     // Catch: java.lang.Throwable -> L51
        L4c:
            r5.deriveStateLocked()     // Catch: java.lang.Throwable -> L51
            monitor-exit(r0)
            return
        L51:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L54:
            java.lang.Object r7 = r5.stateLock
            monitor-enter(r7)
            androidx.compose.runtime.Recomposer$RecomposerErrorState r8 = r5.errorState     // Catch: java.lang.Throwable -> L6b
            if (r8 != 0) goto L66
            androidx.compose.runtime.Recomposer$RecomposerErrorState r8 = new androidx.compose.runtime.Recomposer$RecomposerErrorState     // Catch: java.lang.Throwable -> L6b
            r8.<init>(r1, r6)     // Catch: java.lang.Throwable -> L6b
            r5.errorState = r8     // Catch: java.lang.Throwable -> L6b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r7)
            throw r6
        L66:
            java.lang.Exception r6 = r8.getCause()     // Catch: java.lang.Throwable -> L6b
            throw r6     // Catch: java.lang.Throwable -> L6b
        L6b:
            r6 = move-exception
            monitor-exit(r7)
            throw r6
    }

    static /* synthetic */ void processCompositionError$default(androidx.compose.runtime.Recomposer r0, java.lang.Exception r1, androidx.compose.runtime.ControlledComposition r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 0
        La:
            r0.processCompositionError(r1, r2, r3)
            return
    }

    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserverOf(androidx.compose.runtime.ControlledComposition r2) {
            r1 = this;
            androidx.compose.runtime.Recomposer$readObserverOf$1 r0 = new androidx.compose.runtime.Recomposer$readObserverOf$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    private final java.lang.Object recompositionRunner(kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.runtime.MonotonicFrameClock, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            kotlin.coroutines.CoroutineContext r0 = r6.getContext()
            androidx.compose.runtime.MonotonicFrameClock r0 = androidx.compose.runtime.MonotonicFrameClockKt.getMonotonicFrameClock(r0)
            androidx.compose.runtime.BroadcastFrameClock r1 = r4.broadcastFrameClock
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            androidx.compose.runtime.Recomposer$recompositionRunner$2 r2 = new androidx.compose.runtime.Recomposer$recompositionRunner$2
            r3 = 0
            r2.<init>(r4, r5, r0, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r1, r2, r6)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L1f
            return r5
        L1f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final void recordComposerModifications(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.ControlledComposition, kotlin.Unit> r8) {
            r7 = this;
            java.lang.Object r0 = access$getStateLock$p(r7)
            monitor-enter(r0)
            r1 = 1
            androidx.collection.MutableScatterSet r2 = access$getSnapshotInvalidations$p(r7)     // Catch: java.lang.Throwable -> L8e
            boolean r3 = r2.isNotEmpty()     // Catch: java.lang.Throwable -> L8e
            r4 = 0
            if (r3 == 0) goto L1a
            androidx.collection.MutableScatterSet r3 = new androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L8e
            r5 = 0
            r3.<init>(r4, r1, r5)     // Catch: java.lang.Throwable -> L8e
            access$setSnapshotInvalidations$p(r7, r3)     // Catch: java.lang.Throwable -> L8e
        L1a:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.util.Set r0 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r2)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L47
            java.util.List r2 = access$getKnownCompositions(r7)
            int r3 = r2.size()
            r5 = r4
        L39:
            if (r5 >= r3) goto L47
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.runtime.ControlledComposition r6 = (androidx.compose.runtime.ControlledComposition) r6
            r6.recordModificationsOf(r0)
            int r5 = r5 + 1
            goto L39
        L47:
            androidx.compose.runtime.collection.MutableVector r0 = access$getCompositionInvalidations$p(r7)
            int r2 = r0.getSize()
            if (r2 <= 0) goto L5d
            java.lang.Object[] r0 = r0.getContent()
        L55:
            r3 = r0[r4]
            r8.invoke(r3)
            int r4 = r4 + r1
            if (r4 < r2) goto L55
        L5d:
            androidx.compose.runtime.collection.MutableVector r8 = access$getCompositionInvalidations$p(r7)
            r8.clear()
            java.lang.Object r8 = access$getStateLock$p(r7)
            monitor-enter(r8)
            kotlinx.coroutines.CancellableContinuation r0 = access$deriveStateLocked(r7)     // Catch: java.lang.Throwable -> L85
            if (r0 != 0) goto L79
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r8)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L79:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = "called outside of runRecomposeAndApplyChanges"
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L85
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L85
            throw r0     // Catch: java.lang.Throwable -> L85
        L85:
            r0 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r8)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r0
        L8e:
            r8 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r8
    }

    private final boolean recordComposerModifications() {
            r9 = this;
            java.lang.Object r0 = r9.stateLock
            monitor-enter(r0)
            androidx.collection.MutableScatterSet<java.lang.Object> r1 = r9.snapshotInvalidations     // Catch: java.lang.Throwable -> L95
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L95
            if (r1 == 0) goto L11
            boolean r1 = r9.getHasFrameWorkLocked()     // Catch: java.lang.Throwable -> L95
            monitor-exit(r0)
            return r1
        L11:
            androidx.collection.MutableScatterSet<java.lang.Object> r1 = r9.snapshotInvalidations     // Catch: java.lang.Throwable -> L95
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1     // Catch: java.lang.Throwable -> L95
            java.util.Set r1 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r1)     // Catch: java.lang.Throwable -> L95
            androidx.collection.MutableScatterSet r2 = new androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L95
            r3 = 0
            r4 = 1
            r5 = 0
            r2.<init>(r5, r4, r3)     // Catch: java.lang.Throwable -> L95
            r9.snapshotInvalidations = r2     // Catch: java.lang.Throwable -> L95
            monitor-exit(r0)
            java.lang.Object r0 = r9.stateLock
            monitor-enter(r0)
            java.util.List r2 = r9.getKnownCompositions()     // Catch: java.lang.Throwable -> L92
            monitor-exit(r0)
            r0 = r9
            androidx.compose.runtime.Recomposer r0 = (androidx.compose.runtime.Recomposer) r0     // Catch: java.lang.Throwable -> L82
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L82
            r6 = r5
        L34:
            if (r6 >= r0) goto L54
            java.lang.Object r7 = r2.get(r6)     // Catch: java.lang.Throwable -> L82
            androidx.compose.runtime.ControlledComposition r7 = (androidx.compose.runtime.ControlledComposition) r7     // Catch: java.lang.Throwable -> L82
            r7.recordModificationsOf(r1)     // Catch: java.lang.Throwable -> L82
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r7 = r9._state     // Catch: java.lang.Throwable -> L82
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L82
            androidx.compose.runtime.Recomposer$State r7 = (androidx.compose.runtime.Recomposer.State) r7     // Catch: java.lang.Throwable -> L82
            androidx.compose.runtime.Recomposer$State r8 = androidx.compose.runtime.Recomposer.State.ShuttingDown     // Catch: java.lang.Throwable -> L82
            java.lang.Enum r8 = (java.lang.Enum) r8     // Catch: java.lang.Throwable -> L82
            int r7 = r7.compareTo(r8)     // Catch: java.lang.Throwable -> L82
            if (r7 <= 0) goto L54
            int r6 = r6 + 1
            goto L34
        L54:
            java.lang.Object r0 = r9.stateLock     // Catch: java.lang.Throwable -> L82
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L82
            androidx.collection.MutableScatterSet r2 = new androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L7f
            r2.<init>(r5, r4, r3)     // Catch: java.lang.Throwable -> L7f
            r9.snapshotInvalidations = r2     // Catch: java.lang.Throwable -> L7f
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r9.stateLock
            monitor-enter(r0)
            kotlinx.coroutines.CancellableContinuation r1 = r9.deriveStateLocked()     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L70
            boolean r1 = r9.getHasFrameWorkLocked()     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r0)
            return r1
        L70:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7c
            java.lang.String r2 = "called outside of runRecomposeAndApplyChanges"
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7c
            throw r1     // Catch: java.lang.Throwable -> L7c
        L7c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L7f:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L82
            throw r2     // Catch: java.lang.Throwable -> L82
        L82:
            r0 = move-exception
            java.lang.Object r2 = r9.stateLock
            monitor-enter(r2)
            androidx.collection.MutableScatterSet<java.lang.Object> r3 = r9.snapshotInvalidations     // Catch: java.lang.Throwable -> L8f
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L8f
            r3.addAll(r1)     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r2)
            throw r0
        L8f:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L92:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L95:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final void recordFailedCompositionLocked(androidx.compose.runtime.ControlledComposition r3) {
            r2 = this;
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r2.failedCompositions
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r2.failedCompositions = r0
        Ld:
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L18
            java.util.Collection r0 = (java.util.Collection) r0
            r0.add(r3)
        L18:
            r2.removeKnownCompositionLocked(r3)
            return
    }

    private final void registerRunnerJob(kotlinx.coroutines.Job r4) {
            r3 = this;
            java.lang.Object r0 = r3.stateLock
            monitor-enter(r0)
            java.lang.Throwable r1 = r3.closeCause     // Catch: java.lang.Throwable -> L3d
            if (r1 != 0) goto L3c
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r1 = r3._state     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.Recomposer$State r1 = (androidx.compose.runtime.Recomposer.State) r1     // Catch: java.lang.Throwable -> L3d
            androidx.compose.runtime.Recomposer$State r2 = androidx.compose.runtime.Recomposer.State.ShuttingDown     // Catch: java.lang.Throwable -> L3d
            java.lang.Enum r2 = (java.lang.Enum) r2     // Catch: java.lang.Throwable -> L3d
            int r1 = r1.compareTo(r2)     // Catch: java.lang.Throwable -> L3d
            if (r1 <= 0) goto L30
            kotlinx.coroutines.Job r1 = r3.runnerJob     // Catch: java.lang.Throwable -> L3d
            if (r1 != 0) goto L24
            r3.runnerJob = r4     // Catch: java.lang.Throwable -> L3d
            r3.deriveStateLocked()     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)
            return
        L24:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = "Recomposer already running"
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3d
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            throw r4     // Catch: java.lang.Throwable -> L3d
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = "Recomposer shut down"
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3d
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            throw r4     // Catch: java.lang.Throwable -> L3d
        L3c:
            throw r1     // Catch: java.lang.Throwable -> L3d
        L3d:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    private final void removeKnownCompositionLocked(androidx.compose.runtime.ControlledComposition r2) {
            r1 = this;
            java.util.List<androidx.compose.runtime.ControlledComposition> r0 = r1._knownCompositions
            java.util.Collection r0 = (java.util.Collection) r0
            r0.remove(r2)
            r2 = 0
            r1._knownCompositionsCache = r2
            return
    }

    private final androidx.compose.runtime.Recomposer.RecomposerErrorState resetErrorState() {
            r3 = this;
            java.lang.Object r0 = r3.stateLock
            monitor-enter(r0)
            androidx.compose.runtime.Recomposer$RecomposerErrorState r1 = r3.errorState     // Catch: java.lang.Throwable -> Lf
            if (r1 == 0) goto Ld
            r2 = 0
            r3.errorState = r2     // Catch: java.lang.Throwable -> Lf
            r3.deriveStateLocked()     // Catch: java.lang.Throwable -> Lf
        Ld:
            monitor-exit(r0)
            return r1
        Lf:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final void retryFailedCompositions() {
            r6 = this;
            java.lang.Object r0 = r6.stateLock
            monitor-enter(r0)
            java.util.List<androidx.compose.runtime.ControlledComposition> r1 = r6.failedCompositions     // Catch: java.lang.Throwable -> L7e
            r2 = 0
            r6.failedCompositions = r2     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r0)
            if (r1 != 0) goto Lc
            return
        Lc:
            r0 = 0
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L57
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r2 != 0) goto L31
            java.lang.Object r2 = kotlin.collections.CollectionsKt.removeLast(r1)     // Catch: java.lang.Throwable -> L57
            androidx.compose.runtime.ControlledComposition r2 = (androidx.compose.runtime.ControlledComposition) r2     // Catch: java.lang.Throwable -> L57
            boolean r3 = r2 instanceof androidx.compose.runtime.CompositionImpl     // Catch: java.lang.Throwable -> L57
            if (r3 == 0) goto Lc
            r2.invalidateAll()     // Catch: java.lang.Throwable -> L57
            r3 = r2
            androidx.compose.runtime.CompositionImpl r3 = (androidx.compose.runtime.CompositionImpl) r3     // Catch: java.lang.Throwable -> L57
            kotlin.jvm.functions.Function2 r3 = r3.getComposable()     // Catch: java.lang.Throwable -> L57
            r2.setContent(r3)     // Catch: java.lang.Throwable -> L57
            androidx.compose.runtime.Recomposer$RecomposerErrorState r2 = r6.errorState     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto Lc
        L31:
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L56
            java.lang.Object r2 = r6.stateLock
            monitor-enter(r2)
            int r3 = r1.size()     // Catch: java.lang.Throwable -> L53
        L41:
            if (r0 >= r3) goto L4f
            java.lang.Object r4 = r1.get(r0)     // Catch: java.lang.Throwable -> L53
            androidx.compose.runtime.ControlledComposition r4 = (androidx.compose.runtime.ControlledComposition) r4     // Catch: java.lang.Throwable -> L53
            r6.recordFailedCompositionLocked(r4)     // Catch: java.lang.Throwable -> L53
            int r0 = r0 + 1
            goto L41
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L53
            monitor-exit(r2)
            goto L56
        L53:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L56:
            return
        L57:
            r2 = move-exception
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L7d
            java.lang.Object r3 = r6.stateLock
            monitor-enter(r3)
            int r4 = r1.size()     // Catch: java.lang.Throwable -> L7a
        L68:
            if (r0 >= r4) goto L76
            java.lang.Object r5 = r1.get(r0)     // Catch: java.lang.Throwable -> L7a
            androidx.compose.runtime.ControlledComposition r5 = (androidx.compose.runtime.ControlledComposition) r5     // Catch: java.lang.Throwable -> L7a
            r6.recordFailedCompositionLocked(r5)     // Catch: java.lang.Throwable -> L7a
            int r0 = r0 + 1
            goto L68
        L76:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r3)
            goto L7d
        L7a:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L7d:
            throw r2
        L7e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final java.lang.Object runFrameLoop(androidx.compose.runtime.MonotonicFrameClock r8, androidx.compose.runtime.ProduceFrameSignal r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            boolean r0 = r10 instanceof androidx.compose.runtime.Recomposer$runFrameLoop$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = (androidx.compose.runtime.Recomposer$runFrameLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = new androidx.compose.runtime.Recomposer$runFrameLoop$1
            r0.<init>(r7, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L66
            if (r2 == r4) goto L4e
            if (r2 != r3) goto L46
            java.lang.Object r8 = r0.L$4
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.L$2
            androidx.compose.runtime.ProduceFrameSignal r2 = (androidx.compose.runtime.ProduceFrameSignal) r2
            java.lang.Object r5 = r0.L$1
            androidx.compose.runtime.MonotonicFrameClock r5 = (androidx.compose.runtime.MonotonicFrameClock) r5
            java.lang.Object r6 = r0.L$0
            androidx.compose.runtime.Recomposer r6 = (androidx.compose.runtime.Recomposer) r6
            kotlin.ResultKt.throwOnFailure(r10)
        L40:
            r10 = r9
            r9 = r2
            r2 = r8
            r8 = r5
            r5 = r6
            goto L78
        L46:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4e:
            java.lang.Object r8 = r0.L$4
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r2 = r0.L$2
            androidx.compose.runtime.ProduceFrameSignal r2 = (androidx.compose.runtime.ProduceFrameSignal) r2
            java.lang.Object r5 = r0.L$1
            androidx.compose.runtime.MonotonicFrameClock r5 = (androidx.compose.runtime.MonotonicFrameClock) r5
            java.lang.Object r6 = r0.L$0
            androidx.compose.runtime.Recomposer r6 = (androidx.compose.runtime.Recomposer) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L92
        L66:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r10 = (java.util.List) r10
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r5 = r7
        L78:
            java.lang.Object r6 = r5.stateLock
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.L$4 = r2
            r0.label = r4
            java.lang.Object r6 = r9.awaitFrameRequest(r6, r0)
            if (r6 != r1) goto L8d
            return r1
        L8d:
            r6 = r5
            r5 = r8
            r8 = r2
            r2 = r9
            r9 = r10
        L92:
            androidx.compose.runtime.Recomposer$runFrameLoop$2 r10 = new androidx.compose.runtime.Recomposer$runFrameLoop$2
            r10.<init>(r6, r9, r8, r2)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r0.L$0 = r6
            r0.L$1 = r5
            r0.L$2 = r2
            r0.L$3 = r9
            r0.L$4 = r8
            r0.label = r3
            java.lang.Object r10 = r5.withFrameNanos(r10, r0)
            if (r10 != r1) goto L40
            return r1
    }

    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> writeObserverOf(androidx.compose.runtime.ControlledComposition r2, androidx.collection.MutableScatterSet<java.lang.Object> r3) {
            r1 = this;
            androidx.compose.runtime.Recomposer$writeObserverOf$1 r0 = new androidx.compose.runtime.Recomposer$writeObserverOf$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    public final androidx.compose.runtime.RecomposerInfo asRecomposerInfo() {
            r1 = this;
            androidx.compose.runtime.Recomposer$RecomposerInfoImpl r0 = r1.recomposerInfo
            androidx.compose.runtime.RecomposerInfo r0 = (androidx.compose.runtime.RecomposerInfo) r0
            return r0
    }

    public final java.lang.Object awaitIdle(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            kotlinx.coroutines.flow.StateFlow r0 = r3.getCurrentState()
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            androidx.compose.runtime.Recomposer$awaitIdle$2 r1 = new androidx.compose.runtime.Recomposer$awaitIdle$2
            r2 = 0
            r1.<init>(r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.takeWhile(r0, r1)
            java.lang.Object r4 = kotlinx.coroutines.flow.FlowKt.collect(r0, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L1d
            return r4
        L1d:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public final void cancel() {
            r3 = this;
            java.lang.Object r0 = r3.stateLock
            monitor-enter(r0)
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r1 = r3._state     // Catch: java.lang.Throwable -> L29
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L29
            androidx.compose.runtime.Recomposer$State r1 = (androidx.compose.runtime.Recomposer.State) r1     // Catch: java.lang.Throwable -> L29
            androidx.compose.runtime.Recomposer$State r2 = androidx.compose.runtime.Recomposer.State.Idle     // Catch: java.lang.Throwable -> L29
            java.lang.Enum r2 = (java.lang.Enum) r2     // Catch: java.lang.Throwable -> L29
            int r1 = r1.compareTo(r2)     // Catch: java.lang.Throwable -> L29
            if (r1 < 0) goto L1c
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r1 = r3._state     // Catch: java.lang.Throwable -> L29
            androidx.compose.runtime.Recomposer$State r2 = androidx.compose.runtime.Recomposer.State.ShuttingDown     // Catch: java.lang.Throwable -> L29
            r1.setValue(r2)     // Catch: java.lang.Throwable -> L29
        L1c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            kotlinx.coroutines.CompletableJob r0 = r3.effectJob
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r1 = 1
            r2 = 0
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r1, r2)
            return
        L29:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void close() {
            r2 = this;
            kotlinx.coroutines.CompletableJob r0 = r2.effectJob
            boolean r0 = r0.complete()
            if (r0 == 0) goto L15
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            r1 = 1
            r2.isClosed = r1     // Catch: java.lang.Throwable -> L12
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            goto L15
        L12:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L15:
            return
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void composeInitial$runtime_release(androidx.compose.runtime.ControlledComposition r7, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r7.isComposing()
            r1 = 1
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Exception -> L80
            kotlin.jvm.functions.Function1 r3 = r6.readObserverOf(r7)     // Catch: java.lang.Exception -> L80
            r4 = 0
            kotlin.jvm.functions.Function1 r4 = r6.writeObserverOf(r7, r4)     // Catch: java.lang.Exception -> L80
            androidx.compose.runtime.snapshots.MutableSnapshot r2 = r2.takeMutableSnapshot(r3, r4)     // Catch: java.lang.Exception -> L80
            r3 = r2
            androidx.compose.runtime.snapshots.Snapshot r3 = (androidx.compose.runtime.snapshots.Snapshot) r3     // Catch: java.lang.Throwable -> L7b
            androidx.compose.runtime.snapshots.Snapshot r4 = r3.makeCurrent()     // Catch: java.lang.Throwable -> L7b
            r7.composeContent(r8)     // Catch: java.lang.Throwable -> L76
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
            r3.restoreCurrent(r4)     // Catch: java.lang.Throwable -> L7b
            r6.applyAndCheck(r2)     // Catch: java.lang.Exception -> L80
            if (r0 != 0) goto L2d
            androidx.compose.runtime.snapshots.Snapshot$Companion r8 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r8.notifyObjectsInitialized()
        L2d:
            java.lang.Object r8 = r6.stateLock
            monitor-enter(r8)
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r2 = r6._state     // Catch: java.lang.Throwable -> L73
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L73
            androidx.compose.runtime.Recomposer$State r2 = (androidx.compose.runtime.Recomposer.State) r2     // Catch: java.lang.Throwable -> L73
            androidx.compose.runtime.Recomposer$State r3 = androidx.compose.runtime.Recomposer.State.ShuttingDown     // Catch: java.lang.Throwable -> L73
            java.lang.Enum r3 = (java.lang.Enum) r3     // Catch: java.lang.Throwable -> L73
            int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L73
            if (r2 <= 0) goto L4f
            java.util.List r2 = r6.getKnownCompositions()     // Catch: java.lang.Throwable -> L73
            boolean r2 = r2.contains(r7)     // Catch: java.lang.Throwable -> L73
            if (r2 != 0) goto L4f
            r6.addKnownCompositionLocked(r7)     // Catch: java.lang.Throwable -> L73
        L4f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
            monitor-exit(r8)
            r6.performInitialMovableContentInserts(r7)     // Catch: java.lang.Exception -> L6e
            r7.applyChanges()     // Catch: java.lang.Exception -> L63
            r7.applyLateChanges()     // Catch: java.lang.Exception -> L63
            if (r0 != 0) goto L62
            androidx.compose.runtime.snapshots.Snapshot$Companion r7 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r7.notifyObjectsInitialized()
        L62:
            return
        L63:
            r7 = move-exception
            r1 = r7
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            processCompositionError$default(r0, r1, r2, r3, r4, r5)
            return
        L6e:
            r8 = move-exception
            r6.processCompositionError(r8, r7, r1)
            return
        L73:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
        L76:
            r8 = move-exception
            r3.restoreCurrent(r4)     // Catch: java.lang.Throwable -> L7b
            throw r8     // Catch: java.lang.Throwable -> L7b
        L7b:
            r8 = move-exception
            r6.applyAndCheck(r2)     // Catch: java.lang.Exception -> L80
            throw r8     // Catch: java.lang.Exception -> L80
        L80:
            r8 = move-exception
            r6.processCompositionError(r8, r7, r1)
            return
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void deletedMovableContent$runtime_release(androidx.compose.runtime.MovableContentStateReference r4) {
            r3 = this;
            java.lang.Object r0 = r3.stateLock
            monitor-enter(r0)
            java.util.Map<androidx.compose.runtime.MovableContent<java.lang.Object>, java.util.List<androidx.compose.runtime.MovableContentStateReference>> r1 = r3.compositionValuesRemoved     // Catch: java.lang.Throwable -> Le
            androidx.compose.runtime.MovableContent r2 = r4.getContent$runtime_release()     // Catch: java.lang.Throwable -> Le
            androidx.compose.runtime.RecomposerKt.addMultiValue(r1, r2, r4)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            return
        Le:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public final long getChangeCount() {
            r2 = this;
            long r0 = r2.changeCount
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public boolean getCollectingCallByInformation$runtime_release() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = androidx.compose.runtime.Recomposer._hotReloadEnabled
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public boolean getCollectingParameterInformation$runtime_release() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public boolean getCollectingSourceInformation$runtime_release() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public int getCompoundHashKey$runtime_release() {
            r1 = this;
            r0 = 1000(0x3e8, float:1.401E-42)
            return r0
    }

    public final kotlinx.coroutines.flow.StateFlow<androidx.compose.runtime.Recomposer.State> getCurrentState() {
            r1 = this;
            kotlinx.coroutines.flow.MutableStateFlow<androidx.compose.runtime.Recomposer$State> r0 = r1._state
            kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public kotlin.coroutines.CoroutineContext getEffectCoroutineContext() {
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.effectCoroutineContext
            return r0
    }

    public final boolean getHasPendingWork() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.collection.MutableScatterSet<java.lang.Object> r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2a
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2a
            int r1 = r2.concurrentCompositionsOutstanding     // Catch: java.lang.Throwable -> L2d
            if (r1 > 0) goto L2a
            java.util.List<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionsAwaitingApply     // Catch: java.lang.Throwable -> L2d
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L2a
            boolean r1 = r2.getHasBroadcastFrameClockAwaitersLocked()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L28
            goto L2a
        L28:
            r1 = 0
            goto L2b
        L2a:
            r1 = 1
        L2b:
            monitor-exit(r0)
            return r1
        L2d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.CompositionContext
    public kotlin.coroutines.CoroutineContext getRecomposeCoroutineContext$runtime_release() {
            r1 = this;
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            return r0
    }

    public final kotlinx.coroutines.flow.Flow<androidx.compose.runtime.Recomposer.State> getState() {
            r1 = this;
            kotlinx.coroutines.flow.StateFlow r0 = r1.getCurrentState()
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            return r0
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void insertMovableContent$runtime_release(androidx.compose.runtime.MovableContentStateReference r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            java.util.List<androidx.compose.runtime.MovableContentStateReference> r1 = r2.compositionValuesAwaitingInsert     // Catch: java.lang.Throwable -> L1f
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L1f
            r1.add(r3)     // Catch: java.lang.Throwable -> L1f
            kotlinx.coroutines.CancellableContinuation r3 = r2.deriveStateLocked()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            if (r3 == 0) goto L1e
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r3.resumeWith(r0)
        L1e:
            return
        L1f:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void invalidate$runtime_release(androidx.compose.runtime.ControlledComposition r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L27
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L27
            if (r1 != 0) goto L15
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L27
            r1.add(r3)     // Catch: java.lang.Throwable -> L27
            kotlinx.coroutines.CancellableContinuation r3 = r2.deriveStateLocked()     // Catch: java.lang.Throwable -> L27
            goto L16
        L15:
            r3 = 0
        L16:
            monitor-exit(r0)
            if (r3 == 0) goto L26
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r3.resumeWith(r0)
        L26:
            return
        L27:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void invalidateScope$runtime_release(androidx.compose.runtime.RecomposeScopeImpl r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.collection.MutableScatterSet<java.lang.Object> r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L1d
            r1.add(r3)     // Catch: java.lang.Throwable -> L1d
            kotlinx.coroutines.CancellableContinuation r3 = r2.deriveStateLocked()     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            if (r3 == 0) goto L1c
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r3.resumeWith(r0)
        L1c:
            return
        L1d:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final java.lang.Object join(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            kotlinx.coroutines.flow.StateFlow r0 = r3.getCurrentState()
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            androidx.compose.runtime.Recomposer$join$2 r1 = new androidx.compose.runtime.Recomposer$join$2
            r2 = 0
            r1.<init>(r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = kotlinx.coroutines.flow.FlowKt.first(r0, r1, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L19
            return r4
        L19:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void movableContentStateReleased$runtime_release(androidx.compose.runtime.MovableContentStateReference r3, androidx.compose.runtime.MovableContentState r4) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> r1 = r2.compositionValueStatesAvailable     // Catch: java.lang.Throwable -> Lc
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> Lc
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)
            return
        Lc:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // androidx.compose.runtime.CompositionContext
    public androidx.compose.runtime.MovableContentState movableContentStateResolve$runtime_release(androidx.compose.runtime.MovableContentStateReference r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            java.util.Map<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentState> r1 = r2.compositionValueStatesAvailable     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r3 = r1.remove(r3)     // Catch: java.lang.Throwable -> Ld
            androidx.compose.runtime.MovableContentState r3 = (androidx.compose.runtime.MovableContentState) r3     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r3
        Ld:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void pauseCompositionFrameClock() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            r1 = 1
            r2.frameClockPaused = r1     // Catch: java.lang.Throwable -> La
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void recordInspectionTable$runtime_release(java.util.Set<androidx.compose.runtime.tooling.CompositionData> r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void registerComposition$runtime_release(androidx.compose.runtime.ControlledComposition r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void reportRemovedComposition$runtime_release(androidx.compose.runtime.ControlledComposition r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            java.util.Set<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionsRemoved     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L10
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = (java.util.Set) r1     // Catch: java.lang.Throwable -> L15
            r2.compositionsRemoved = r1     // Catch: java.lang.Throwable -> L15
        L10:
            r1.add(r3)     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            return
        L15:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void resumeCompositionFrameClock() {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            boolean r1 = r2.frameClockPaused     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto Lf
            r1 = 0
            r2.frameClockPaused = r1     // Catch: java.lang.Throwable -> L21
            kotlinx.coroutines.CancellableContinuation r1 = r2.deriveStateLocked()     // Catch: java.lang.Throwable -> L21
            goto L10
        Lf:
            r1 = 0
        L10:
            monitor-exit(r0)
            if (r1 == 0) goto L20
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r1.resumeWith(r0)
        L20:
            return
        L21:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final java.lang.Object runRecomposeAndApplyChanges(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2 r0 = new androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            java.lang.Object r3 = r2.recompositionRunner(r0, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final java.lang.Object runRecomposeConcurrentlyAndApplyChanges(kotlin.coroutines.CoroutineContext r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2 r0 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2
            r1 = 0
            r0.<init>(r3, r2, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            java.lang.Object r3 = r2.recompositionRunner(r0, r4)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    @Override // androidx.compose.runtime.CompositionContext
    public void unregisterComposition$runtime_release(androidx.compose.runtime.ControlledComposition r3) {
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            r2.removeKnownCompositionLocked(r3)     // Catch: java.lang.Throwable -> L16
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L16
            r1.remove(r3)     // Catch: java.lang.Throwable -> L16
            java.util.List<androidx.compose.runtime.ControlledComposition> r1 = r2.compositionsAwaitingApply     // Catch: java.lang.Throwable -> L16
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L16
            r1.remove(r3)     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return
        L16:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }
}
