package androidx.compose.runtime;
/* compiled from: Composition.kt */
@kotlin.Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¥\u0001B%\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010X\u001a\u00020\u001aH\u0016J\u0018\u0010Y\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020,2\u0006\u0010[\u001a\u00020\u0013H\u0002J\u001e\u0010Y\u001a\u00020\u001a2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010[\u001a\u00020\u0013H\u0002J\b\u0010]\u001a\u00020\u001aH\u0016J\u0010\u0010^\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010_\u001a\u00020\u001aH\u0016J\b\u0010`\u001a\u00020\u001aH\u0016J\b\u0010a\u001a\u00020\u001aH\u0002J \u0010b\u001a\u00020\u001a2\u0011\u0010c\u001a\r\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0002\u0010\u001fJ \u0010d\u001a\u00020\u001a2\u0011\u0010c\u001a\r\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0002\u0010\u001fJ\r\u0010e\u001a\u00020:H\u0000¢\u0006\u0002\bfJ\b\u0010g\u001a\u00020\u001aH\u0016J3\u0010h\u001a\u0002Hi\"\u0004\b\u0000\u0010i2\b\u0010j\u001a\u0004\u0018\u00010\u00012\u0006\u0010k\u001a\u00020:2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002Hi0\u0019H\u0016¢\u0006\u0002\u0010mJ\b\u0010n\u001a\u00020\u001aH\u0016J\u0010\u0010o\u001a\u00020\u001a2\u0006\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u00020\u001aH\u0002J\b\u0010s\u001a\u00020\u001aH\u0002J#\u0010t\u001a\u0004\u0018\u0001Hu\"\u0004\b\u0000\u0010u2\f\u0010v\u001a\b\u0012\u0004\u0012\u0002Hu0wH\u0016¢\u0006\u0002\u0010xJ\"\u0010y\u001a\u0002Hu\"\u0004\b\u0000\u0010u2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002Hu0\u0019H\u0082\b¢\u0006\u0002\u0010zJC\u0010{\u001a\u0002Hu\"\u0004\b\u0000\u0010u2-\u0010l\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020,00¢\u0006\f\b}\u0012\b\b~\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u0002Hu0|H\u0082\b¢\u0006\u0002\u0010\u007fJ)\u0010\u0080\u0001\u001a\u00020\u001a2\u001e\u0010\u0081\u0001\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0083\u00010\u0082\u00010$H\u0016J\u001e\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020%2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010,H\u0016J\t\u0010\u0088\u0001\u001a\u00020\u001aH\u0016J(\u0010\u0089\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020%2\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010,H\u0002J\u000f\u0010\u008c\u0001\u001a\u00020\u001a2\u0006\u0010v\u001a\u00020:J\u0011\u0010\u008d\u0001\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020,H\u0002J\u001a\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0000¢\u0006\u0003\b\u0092\u0001J\f\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002J\u0017\u0010\u0093\u0001\u001a\u00020\u00132\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0017\u0010\u0094\u0001\u001a\u00020\u001a2\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\t\u0010\u0095\u0001\u001a\u00020\u0013H\u0016J\u0012\u0010\u0096\u0001\u001a\u00020\u001a2\u0007\u0010\u0086\u0001\u001a\u00020%H\u0016J\u0017\u0010\u0097\u0001\u001a\u00020\u001a2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0011\u0010\u0098\u0001\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020,H\u0016J\u0011\u0010\u0099\u0001\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020,H\u0016J\u001b\u0010\u009a\u0001\u001a\u00020\u001a2\n\u0010p\u001a\u0006\u0012\u0002\b\u000301H\u0000¢\u0006\u0003\b\u009b\u0001J!\u0010\u009c\u0001\u001a\u00020\u001a2\u0007\u0010\u0087\u0001\u001a\u00020,2\u0007\u0010\u0086\u0001\u001a\u00020%H\u0000¢\u0006\u0003\b\u009d\u0001J!\u0010\u009e\u0001\u001a\u00020\u001a2\u0011\u0010c\u001a\r\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0002\u0010\u001fJ!\u0010\u009f\u0001\u001a\u00020\u001a2\u0011\u0010c\u001a\r\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u0001\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020,00H\u0002J#\u0010¡\u0001\u001a\u0002Hu\"\u0004\b\u0000\u0010u2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002Hu0\u0019H\u0082\b¢\u0006\u0002\u0010zJ\u001d\u0010¢\u0001\u001a\u00020\u00132\u0007\u0010\u0086\u0001\u001a\u00020%2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010,H\u0002J\u0011\u0010£\u0001\u001a\u00020\u001a2\u0006\u0010S\u001a\u00020TH\u0002J\t\u0010¤\u0001\u001a\u00020\u001aH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0002\b\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020%0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001e\u0010/\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\b\u0012\u0006\u0012\u0002\b\u00030100X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0015R\u0014\u00105\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0015R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020%0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020,00X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010<\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0015R\u0014\u0010=\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0015R\u0011\u0010>\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0015R\u000e\u0010?\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020%00X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010B\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020%00X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020,0+8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bD\u0010.R\u0014\u0010E\u001a\u00020FX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010I\u001a\u00020\u0013X\u0080\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bJ\u0010\u0011\u001a\u0004\bK\u0010\u0015\"\u0004\bL\u0010MR\"\u0010N\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010,0Oj\n\u0012\u0006\u0012\u0004\u0018\u00010,`PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u001a\u0010S\u001a\u00020TX\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bU\u0010\u0011\u001a\u0004\bV\u0010W¨\u0006¦\u0001"}, d2 = {"Landroidx/compose/runtime/CompositionImpl;", "Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "Landroidx/compose/runtime/CompositionServices;", "parent", "Landroidx/compose/runtime/CompositionContext;", "applier", "Landroidx/compose/runtime/Applier;", "recomposeContext", "Lkotlin/coroutines/CoroutineContext;", "(Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/Applier;Lkotlin/coroutines/CoroutineContext;)V", "_recomposeContext", "abandonSet", "", "Landroidx/compose/runtime/RememberObserver;", "getAbandonSet$annotations", "()V", "areChildrenComposing", "", "getAreChildrenComposing", "()Z", "changes", "Landroidx/compose/runtime/changelist/ChangeList;", "composable", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "getComposable", "()Lkotlin/jvm/functions/Function2;", "setComposable", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "composer", "Landroidx/compose/runtime/ComposerImpl;", "conditionalScopes", "", "Landroidx/compose/runtime/RecomposeScopeImpl;", "getConditionalScopes$runtime_release", "()Ljava/util/List;", "conditionallyInvalidatedScopes", "Landroidx/collection/MutableScatterSet;", "derivedStateDependencies", "", "", "getDerivedStateDependencies$runtime_release", "()Ljava/util/Set;", "derivedStates", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "disposed", "hasInvalidations", "getHasInvalidations", "hasPendingChanges", "getHasPendingChanges", "invalidatedScopes", "invalidationDelegate", "invalidationDelegateGroup", "", "invalidations", "isComposing", "isDisposed", "isRoot", "lateChanges", "lock", "observations", "observationsProcessed", "observedObjects", "getObservedObjects$runtime_release", "observerHolder", "Landroidx/compose/runtime/CompositionObserverHolder;", "getObserverHolder$runtime_release", "()Landroidx/compose/runtime/CompositionObserverHolder;", "pendingInvalidScopes", "getPendingInvalidScopes$runtime_release$annotations", "getPendingInvalidScopes$runtime_release", "setPendingInvalidScopes$runtime_release", "(Z)V", "pendingModifications", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "getRecomposeContext", "()Lkotlin/coroutines/CoroutineContext;", "slotTable", "Landroidx/compose/runtime/SlotTable;", "getSlotTable$runtime_release$annotations", "getSlotTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "abandonChanges", "addPendingInvalidationsLocked", "value", "forgetConditionalScopes", "values", "applyChanges", "applyChangesInLocked", "applyLateChanges", "changesApplied", "cleanUpDerivedStateObservations", "composeContent", "content", "composeInitial", "composerStacksSizes", "composerStacksSizes$runtime_release", "deactivate", "delegateInvalidations", "R", "to", "groupIndex", "block", "(Landroidx/compose/runtime/ControlledComposition;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "dispose", "disposeUnusedMovableContent", "state", "Landroidx/compose/runtime/MovableContentState;", "drainPendingModificationsForCompositionLocked", "drainPendingModificationsLocked", "getCompositionService", "T", "key", "Landroidx/compose/runtime/CompositionServiceKey;", "(Landroidx/compose/runtime/CompositionServiceKey;)Ljava/lang/Object;", "guardChanges", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "guardInvalidationsLocked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "insertMovableContent", "references", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "invalidate", "Landroidx/compose/runtime/InvalidationResult;", "scope", "instance", "invalidateAll", "invalidateChecked", "anchor", "Landroidx/compose/runtime/Anchor;", "invalidateGroupsWithKey", "invalidateScopeOfLocked", "observe", "Landroidx/compose/runtime/tooling/CompositionObserverHandle;", "observer", "Landroidx/compose/runtime/tooling/CompositionObserver;", "observe$runtime_release", "observesAnyOf", "prepareCompose", "recompose", "recomposeScopeReleased", "recordModificationsOf", "recordReadOf", "recordWriteOf", "removeDerivedStateObservation", "removeDerivedStateObservation$runtime_release", "removeObservation", "removeObservation$runtime_release", "setContent", "setContentWithReuse", "takeInvalidations", "trackAbandonedValues", "tryImminentInvalidation", "validateRecomposeScopeAnchors", "verifyConsistent", "RememberEventDispatcher", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionImpl implements androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.ReusableComposition, androidx.compose.runtime.RecomposeScopeOwner, androidx.compose.runtime.CompositionServices {
    public static final int $stable = 8;
    private final kotlin.coroutines.CoroutineContext _recomposeContext;
    private final java.util.Set<androidx.compose.runtime.RememberObserver> abandonSet;
    private final androidx.compose.runtime.Applier<?> applier;
    private final androidx.compose.runtime.changelist.ChangeList changes;
    private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> composable;
    private final androidx.compose.runtime.ComposerImpl composer;
    private final androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> conditionallyInvalidatedScopes;
    private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> derivedStates;
    private boolean disposed;
    private final androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> invalidatedScopes;
    private androidx.compose.runtime.CompositionImpl invalidationDelegate;
    private int invalidationDelegateGroup;
    private androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> invalidations;
    private final boolean isRoot;
    private final androidx.compose.runtime.changelist.ChangeList lateChanges;
    private final java.lang.Object lock;
    private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> observations;
    private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> observationsProcessed;
    private final androidx.compose.runtime.CompositionObserverHolder observerHolder;
    private final androidx.compose.runtime.CompositionContext parent;
    private boolean pendingInvalidScopes;
    private final java.util.concurrent.atomic.AtomicReference<java.lang.Object> pendingModifications;
    private final androidx.compose.runtime.SlotTable slotTable;

    /* compiled from: Composition.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0013J\u0006\u0010\u001c\u001a\u00020\u0013J(\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J(\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J(\u0010\r\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u0010\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0016J\u0016\u0010 \u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/runtime/CompositionImpl$RememberEventDispatcher;", "Landroidx/compose/runtime/RememberManager;", "abandoning", "", "Landroidx/compose/runtime/RememberObserver;", "(Ljava/util/Set;)V", "afters", "Landroidx/collection/MutableIntList;", "leaving", "", "", "pending", "priorities", "releasing", "Landroidx/collection/MutableScatterSet;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "remembering", "sideEffects", "Lkotlin/Function0;", "", "deactivating", "instance", "endRelativeOrder", "", "priority", "endRelativeAfter", "dispatchAbandons", "dispatchRememberObservers", "dispatchSideEffects", "forgetting", "processPendingLeaving", "recordLeaving", "sideEffect", "effect", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class RememberEventDispatcher implements androidx.compose.runtime.RememberManager {
        private final java.util.Set<androidx.compose.runtime.RememberObserver> abandoning;
        private final androidx.collection.MutableIntList afters;
        private final java.util.List<java.lang.Object> leaving;
        private final java.util.List<java.lang.Object> pending;
        private final androidx.collection.MutableIntList priorities;
        private androidx.collection.MutableScatterSet<androidx.compose.runtime.ComposeNodeLifecycleCallback> releasing;
        private final java.util.List<androidx.compose.runtime.RememberObserver> remembering;
        private final java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> sideEffects;

        public RememberEventDispatcher(java.util.Set<androidx.compose.runtime.RememberObserver> r4) {
                r3 = this;
                r3.<init>()
                r3.abandoning = r4
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.List r4 = (java.util.List) r4
                r3.remembering = r4
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.List r4 = (java.util.List) r4
                r3.leaving = r4
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.List r4 = (java.util.List) r4
                r3.sideEffects = r4
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.List r4 = (java.util.List) r4
                r3.pending = r4
                androidx.collection.MutableIntList r4 = new androidx.collection.MutableIntList
                r0 = 0
                r1 = 1
                r2 = 0
                r4.<init>(r0, r1, r2)
                r3.priorities = r4
                androidx.collection.MutableIntList r4 = new androidx.collection.MutableIntList
                r4.<init>(r0, r1, r2)
                r3.afters = r4
                return
        }

        private final void processPendingLeaving(int r12) {
                r11 = this;
                java.util.List<java.lang.Object> r0 = r11.pending
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto La6
                r0 = 0
                r1 = 0
                r2 = r0
                r3 = r1
                r4 = r3
                r5 = r4
            L10:
                androidx.collection.MutableIntList r6 = r11.afters
                int r6 = r6.getSize()
                java.lang.String r7 = "null cannot be cast to non-null type androidx.collection.MutableIntList"
                r8 = 1
                if (r2 >= r6) goto L63
                androidx.collection.MutableIntList r6 = r11.afters
                int r6 = r6.get(r2)
                if (r12 > r6) goto L60
                java.util.List<java.lang.Object> r6 = r11.pending
                java.lang.Object r6 = r6.remove(r2)
                androidx.collection.MutableIntList r9 = r11.afters
                int r9 = r9.removeAt(r2)
                androidx.collection.MutableIntList r10 = r11.priorities
                int r10 = r10.removeAt(r2)
                if (r3 != 0) goto L50
                java.lang.Object[] r3 = new java.lang.Object[]{r6}
                java.util.List r3 = kotlin.collections.CollectionsKt.mutableListOf(r3)
                androidx.collection.MutableIntList r5 = new androidx.collection.MutableIntList
                r5.<init>(r0, r8, r1)
                r5.add(r9)
                androidx.collection.MutableIntList r4 = new androidx.collection.MutableIntList
                r4.<init>(r0, r8, r1)
                r4.add(r10)
                goto L10
            L50:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r7)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r7)
                r3.add(r6)
                r5.add(r9)
                r4.add(r10)
                goto L10
            L60:
                int r2 = r2 + 1
                goto L10
            L63:
                if (r3 == 0) goto La6
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r7)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r7)
                int r12 = r3.size()
                int r12 = r12 - r8
            L70:
                if (r0 >= r12) goto L9f
                int r1 = r0 + 1
                int r2 = r3.size()
                r6 = r1
            L79:
                if (r6 >= r2) goto L9d
                int r7 = r5.get(r0)
                int r8 = r5.get(r6)
                if (r7 < r8) goto L91
                if (r8 != r7) goto L9a
                int r7 = r4.get(r0)
                int r8 = r4.get(r6)
                if (r7 >= r8) goto L9a
            L91:
                androidx.compose.runtime.CompositionKt.access$swap(r3, r0, r6)
                androidx.compose.runtime.CompositionKt.access$swap(r4, r0, r6)
                androidx.compose.runtime.CompositionKt.access$swap(r5, r0, r6)
            L9a:
                int r6 = r6 + 1
                goto L79
            L9d:
                r0 = r1
                goto L70
            L9f:
                java.util.List<java.lang.Object> r12 = r11.leaving
                java.util.Collection r3 = (java.util.Collection) r3
                r12.addAll(r3)
            La6:
                return
        }

        private final void recordLeaving(java.lang.Object r1, int r2, int r3, int r4) {
                r0 = this;
                r0.processPendingLeaving(r2)
                if (r4 < 0) goto L17
                if (r4 >= r2) goto L17
                java.util.List<java.lang.Object> r2 = r0.pending
                r2.add(r1)
                androidx.collection.MutableIntList r1 = r0.priorities
                r1.add(r3)
                androidx.collection.MutableIntList r1 = r0.afters
                r1.add(r4)
                goto L1c
            L17:
                java.util.List<java.lang.Object> r2 = r0.leaving
                r2.add(r1)
            L1c:
                return
        }

        @Override // androidx.compose.runtime.RememberManager
        public void deactivating(androidx.compose.runtime.ComposeNodeLifecycleCallback r1, int r2, int r3, int r4) {
                r0 = this;
                r0.recordLeaving(r1, r2, r3, r4)
                return
        }

        public final void dispatchAbandons() {
                r3 = this;
                java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r3.abandoning
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3a
                java.lang.String r0 = "Compose:abandons"
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                java.lang.Object r0 = r1.beginSection(r0)
                java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r3.abandoning     // Catch: java.lang.Throwable -> L33
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L33
            L18:
                boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L33
                if (r2 == 0) goto L2b
                java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L33
                androidx.compose.runtime.RememberObserver r2 = (androidx.compose.runtime.RememberObserver) r2     // Catch: java.lang.Throwable -> L33
                r1.remove()     // Catch: java.lang.Throwable -> L33
                r2.onAbandoned()     // Catch: java.lang.Throwable -> L33
                goto L18
            L2b:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L33
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                r1.endSection(r0)
                goto L3a
            L33:
                r1 = move-exception
                androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE
                r2.endSection(r0)
                throw r1
            L3a:
                return
        }

        public final void dispatchRememberObservers() {
                r6 = this;
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r6.processPendingLeaving(r0)
                java.util.List<java.lang.Object> r0 = r6.leaving
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L62
                java.lang.String r0 = "Compose:onForgotten"
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                java.lang.Object r0 = r1.beginSection(r0)
                androidx.collection.MutableScatterSet<androidx.compose.runtime.ComposeNodeLifecycleCallback> r1 = r6.releasing     // Catch: java.lang.Throwable -> L5b
                java.util.List<java.lang.Object> r2 = r6.leaving     // Catch: java.lang.Throwable -> L5b
                int r2 = r2.size()     // Catch: java.lang.Throwable -> L5b
                int r2 = r2 + (-1)
            L21:
                r3 = -1
                if (r3 >= r2) goto L53
                java.util.List<java.lang.Object> r3 = r6.leaving     // Catch: java.lang.Throwable -> L5b
                java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L5b
                boolean r4 = r3 instanceof androidx.compose.runtime.RememberObserver     // Catch: java.lang.Throwable -> L5b
                if (r4 == 0) goto L39
                java.util.Set<androidx.compose.runtime.RememberObserver> r4 = r6.abandoning     // Catch: java.lang.Throwable -> L5b
                r4.remove(r3)     // Catch: java.lang.Throwable -> L5b
                r4 = r3
                androidx.compose.runtime.RememberObserver r4 = (androidx.compose.runtime.RememberObserver) r4     // Catch: java.lang.Throwable -> L5b
                r4.onForgotten()     // Catch: java.lang.Throwable -> L5b
            L39:
                boolean r4 = r3 instanceof androidx.compose.runtime.ComposeNodeLifecycleCallback     // Catch: java.lang.Throwable -> L5b
                if (r4 == 0) goto L50
                if (r1 == 0) goto L4b
                boolean r4 = r1.contains(r3)     // Catch: java.lang.Throwable -> L5b
                if (r4 == 0) goto L4b
                androidx.compose.runtime.ComposeNodeLifecycleCallback r3 = (androidx.compose.runtime.ComposeNodeLifecycleCallback) r3     // Catch: java.lang.Throwable -> L5b
                r3.onRelease()     // Catch: java.lang.Throwable -> L5b
                goto L50
            L4b:
                androidx.compose.runtime.ComposeNodeLifecycleCallback r3 = (androidx.compose.runtime.ComposeNodeLifecycleCallback) r3     // Catch: java.lang.Throwable -> L5b
                r3.onDeactivate()     // Catch: java.lang.Throwable -> L5b
            L50:
                int r2 = r2 + (-1)
                goto L21
            L53:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5b
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                r1.endSection(r0)
                goto L62
            L5b:
                r1 = move-exception
                androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE
                r2.endSection(r0)
                throw r1
            L62:
                java.util.List<androidx.compose.runtime.RememberObserver> r0 = r6.remembering
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L9d
                java.lang.String r0 = "Compose:onRemembered"
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                java.lang.Object r0 = r1.beginSection(r0)
                java.util.List<androidx.compose.runtime.RememberObserver> r1 = r6.remembering     // Catch: java.lang.Throwable -> L96
                int r2 = r1.size()     // Catch: java.lang.Throwable -> L96
                r3 = 0
            L7b:
                if (r3 >= r2) goto L8e
                java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L96
                androidx.compose.runtime.RememberObserver r4 = (androidx.compose.runtime.RememberObserver) r4     // Catch: java.lang.Throwable -> L96
                java.util.Set<androidx.compose.runtime.RememberObserver> r5 = r6.abandoning     // Catch: java.lang.Throwable -> L96
                r5.remove(r4)     // Catch: java.lang.Throwable -> L96
                r4.onRemembered()     // Catch: java.lang.Throwable -> L96
                int r3 = r3 + 1
                goto L7b
            L8e:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L96
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                r1.endSection(r0)
                goto L9d
            L96:
                r1 = move-exception
                androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE
                r2.endSection(r0)
                throw r1
            L9d:
                return
        }

        public final void dispatchSideEffects() {
                r5 = this;
                java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r5.sideEffects
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3b
                java.lang.String r0 = "Compose:sideeffects"
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                java.lang.Object r0 = r1.beginSection(r0)
                java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r1 = r5.sideEffects     // Catch: java.lang.Throwable -> L34
                int r2 = r1.size()     // Catch: java.lang.Throwable -> L34
                r3 = 0
            L19:
                if (r3 >= r2) goto L27
                java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L34
                kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4     // Catch: java.lang.Throwable -> L34
                r4.invoke()     // Catch: java.lang.Throwable -> L34
                int r3 = r3 + 1
                goto L19
            L27:
                java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r1 = r5.sideEffects     // Catch: java.lang.Throwable -> L34
                r1.clear()     // Catch: java.lang.Throwable -> L34
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L34
                androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
                r1.endSection(r0)
                goto L3b
            L34:
                r1 = move-exception
                androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE
                r2.endSection(r0)
                throw r1
            L3b:
                return
        }

        @Override // androidx.compose.runtime.RememberManager
        public void forgetting(androidx.compose.runtime.RememberObserver r1, int r2, int r3, int r4) {
                r0 = this;
                r0.recordLeaving(r1, r2, r3, r4)
                return
        }

        @Override // androidx.compose.runtime.RememberManager
        public void releasing(androidx.compose.runtime.ComposeNodeLifecycleCallback r2, int r3, int r4, int r5) {
                r1 = this;
                androidx.collection.MutableScatterSet<androidx.compose.runtime.ComposeNodeLifecycleCallback> r0 = r1.releasing
                if (r0 != 0) goto La
                androidx.collection.MutableScatterSet r0 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
                r1.releasing = r0
            La:
                r0.plusAssign(r2)
                r1.recordLeaving(r2, r3, r4, r5)
                return
        }

        @Override // androidx.compose.runtime.RememberManager
        public void remembering(androidx.compose.runtime.RememberObserver r2) {
                r1 = this;
                java.util.List<androidx.compose.runtime.RememberObserver> r0 = r1.remembering
                r0.add(r2)
                return
        }

        @Override // androidx.compose.runtime.RememberManager
        public void sideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
                r1 = this;
                java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r1.sideEffects
                java.util.Collection r0 = (java.util.Collection) r0
                r0.add(r2)
                return
        }
    }

    static {
            return
    }

    public CompositionImpl(androidx.compose.runtime.CompositionContext r13, androidx.compose.runtime.Applier<?> r14, kotlin.coroutines.CoroutineContext r15) {
            r12 = this;
            r12.<init>()
            r12.parent = r13
            r12.applier = r14
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r12.pendingModifications = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r12.lock = r0
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r2 = 0
            r3 = 1
            r0.<init>(r2, r3, r1)
            java.util.Set r8 = r0.asMutableSet()
            r12.abandonSet = r8
            androidx.compose.runtime.SlotTable r7 = new androidx.compose.runtime.SlotTable
            r7.<init>()
            boolean r0 = r13.getCollectingCallByInformation$runtime_release()
            if (r0 == 0) goto L31
            r7.collectCalledByInformation()
        L31:
            boolean r0 = r13.getCollectingSourceInformation$runtime_release()
            if (r0 == 0) goto L3a
            r7.collectSourceInformation()
        L3a:
            r12.slotTable = r7
            androidx.compose.runtime.collection.ScopeMap r0 = new androidx.compose.runtime.collection.ScopeMap
            r0.<init>()
            r12.observations = r0
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r0.<init>(r2, r3, r1)
            r12.invalidatedScopes = r0
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r0.<init>(r2, r3, r1)
            r12.conditionallyInvalidatedScopes = r0
            androidx.compose.runtime.collection.ScopeMap r0 = new androidx.compose.runtime.collection.ScopeMap
            r0.<init>()
            r12.derivedStates = r0
            androidx.compose.runtime.changelist.ChangeList r9 = new androidx.compose.runtime.changelist.ChangeList
            r9.<init>()
            r12.changes = r9
            androidx.compose.runtime.changelist.ChangeList r10 = new androidx.compose.runtime.changelist.ChangeList
            r10.<init>()
            r12.lateChanges = r10
            androidx.compose.runtime.collection.ScopeMap r0 = new androidx.compose.runtime.collection.ScopeMap
            r0.<init>()
            r12.observationsProcessed = r0
            androidx.compose.runtime.collection.ScopeMap r0 = new androidx.compose.runtime.collection.ScopeMap
            r0.<init>()
            r12.invalidations = r0
            androidx.compose.runtime.CompositionObserverHolder r0 = new androidx.compose.runtime.CompositionObserverHolder
            r3 = 3
            r0.<init>(r1, r2, r3, r1)
            r12.observerHolder = r0
            androidx.compose.runtime.ComposerImpl r0 = new androidx.compose.runtime.ComposerImpl
            r11 = r12
            androidx.compose.runtime.ControlledComposition r11 = (androidx.compose.runtime.ControlledComposition) r11
            r4 = r0
            r5 = r14
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r14 = r0
            androidx.compose.runtime.Composer r14 = (androidx.compose.runtime.Composer) r14
            r13.registerComposer$runtime_release(r14)
            r12.composer = r0
            r12._recomposeContext = r15
            boolean r13 = r13 instanceof androidx.compose.runtime.Recomposer
            r12.isRoot = r13
            androidx.compose.runtime.ComposableSingletons$CompositionKt r13 = androidx.compose.runtime.ComposableSingletons$CompositionKt.INSTANCE
            kotlin.jvm.functions.Function2 r13 = r13.m3297getLambda1$runtime_release()
            r12.composable = r13
            return
    }

    public /* synthetic */ CompositionImpl(androidx.compose.runtime.CompositionContext r1, androidx.compose.runtime.Applier r2, kotlin.coroutines.CoroutineContext r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.Object access$getLock$p(androidx.compose.runtime.CompositionImpl r0) {
            java.lang.Object r0 = r0.lock
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.ScopeMap access$getObservations$p(androidx.compose.runtime.CompositionImpl r0) {
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r0 = r0.observations
            return r0
    }

    private final void addPendingInvalidationsLocked(java.lang.Object r17, boolean r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r2 = r0.observations
            androidx.collection.MutableScatterMap r2 = r2.getMap()
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto La2
            boolean r3 = r2 instanceof androidx.collection.MutableScatterSet
            if (r3 == 0) goto L7d
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.lang.Object[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto La2
            r5 = 0
            r6 = r5
        L23:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L78
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r5
        L3d:
            if (r11 >= r9) goto L76
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L72
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            androidx.compose.runtime.RecomposeScopeImpl r12 = (androidx.compose.runtime.RecomposeScopeImpl) r12
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r13 = r0.observationsProcessed
            boolean r13 = r13.remove(r1, r12)
            if (r13 != 0) goto L72
            androidx.compose.runtime.InvalidationResult r13 = r12.invalidateForResult(r1)
            androidx.compose.runtime.InvalidationResult r14 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r13 == r14) goto L72
            boolean r13 = r12.isConditional()
            if (r13 == 0) goto L6d
            if (r18 != 0) goto L6d
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r13 = r0.conditionallyInvalidatedScopes
            r13.add(r12)
            goto L72
        L6d:
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r13 = r0.invalidatedScopes
            r13.add(r12)
        L72:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L3d
        L76:
            if (r9 != r10) goto La2
        L78:
            if (r6 == r4) goto La2
            int r6 = r6 + 1
            goto L23
        L7d:
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r3 = r0.observationsProcessed
            boolean r3 = r3.remove(r1, r2)
            if (r3 != 0) goto La2
            androidx.compose.runtime.InvalidationResult r1 = r2.invalidateForResult(r1)
            androidx.compose.runtime.InvalidationResult r3 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r1 == r3) goto La2
            boolean r1 = r2.isConditional()
            if (r1 == 0) goto L9d
            if (r18 != 0) goto L9d
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.conditionallyInvalidatedScopes
            r1.add(r2)
            goto La2
        L9d:
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.invalidatedScopes
            r1.add(r2)
        La2:
            return
    }

    private final void addPendingInvalidationsLocked(java.util.Set<? extends java.lang.Object> r34, boolean r35) {
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            boolean r3 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            r9 = 7
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 8
            if (r3 == 0) goto L10e
            androidx.compose.runtime.collection.ScatterSetWrapper r1 = (androidx.compose.runtime.collection.ScatterSetWrapper) r1
            androidx.collection.ScatterSet r1 = r1.getSet$runtime_release()
            java.lang.Object[] r3 = r1.elements
            long[] r1 = r1.metadata
            int r15 = r1.length
            int r15 = r15 + (-2)
            if (r15 < 0) goto L190
            r12 = 0
        L22:
            r4 = r1[r12]
            long r7 = ~r4
            long r6 = r7 << r9
            long r6 = r6 & r4
            long r6 = r6 & r10
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 == 0) goto Lff
            int r6 = r12 - r15
            int r6 = ~r6
            int r6 = r6 >>> 31
            int r6 = 8 - r6
            r7 = 0
        L35:
            if (r7 >= r6) goto Lf3
            r19 = 255(0xff, double:1.26E-321)
            long r21 = r4 & r19
            r17 = 128(0x80, double:6.3E-322)
            int r8 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r8 >= 0) goto Ldc
            int r8 = r12 << 3
            int r8 = r8 + r7
            r8 = r3[r8]
            boolean r13 = r8 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r13 == 0) goto L58
            androidx.compose.runtime.RecomposeScopeImpl r8 = (androidx.compose.runtime.RecomposeScopeImpl) r8
            r13 = 0
            r8.invalidateForResult(r13)
        L50:
            r25 = r6
            r26 = r7
            r34 = r12
            goto Ld9
        L58:
            r0.addPendingInvalidationsLocked(r8, r2)
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r13 = r0.derivedStates
            androidx.collection.MutableScatterMap r13 = r13.getMap()
            java.lang.Object r8 = r13.get(r8)
            if (r8 == 0) goto L50
            boolean r13 = r8 instanceof androidx.collection.MutableScatterSet
            if (r13 == 0) goto Lce
            androidx.collection.MutableScatterSet r8 = (androidx.collection.MutableScatterSet) r8
            androidx.collection.ScatterSet r8 = (androidx.collection.ScatterSet) r8
            java.lang.Object[] r13 = r8.elements
            long[] r8 = r8.metadata
            int r14 = r8.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto L50
            r34 = r12
            r10 = 0
        L7b:
            r11 = r8[r10]
            r25 = r6
            r26 = r7
            long r6 = ~r11
            long r6 = r6 << r9
            long r6 = r6 & r11
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r23
            int r6 = (r6 > r23 ? 1 : (r6 == r23 ? 0 : -1))
            if (r6 == 0) goto Lc4
            int r6 = r10 - r14
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r7 = 0
        L99:
            if (r7 >= r6) goto Lc0
            r19 = 255(0xff, double:1.26E-321)
            long r27 = r11 & r19
            r17 = 128(0x80, double:6.3E-322)
            int r27 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r27 >= 0) goto La8
            r27 = 1
            goto Laa
        La8:
            r27 = 0
        Laa:
            if (r27 == 0) goto Lb9
            int r27 = r10 << 3
            int r27 = r27 + r7
            r27 = r13[r27]
            r9 = r27
            androidx.compose.runtime.DerivedState r9 = (androidx.compose.runtime.DerivedState) r9
            r0.addPendingInvalidationsLocked(r9, r2)
        Lb9:
            r9 = 8
            long r11 = r11 >> r9
            int r7 = r7 + 1
            r9 = 7
            goto L99
        Lc0:
            r9 = 8
            if (r6 != r9) goto Ld9
        Lc4:
            if (r10 == r14) goto Ld9
            int r10 = r10 + 1
            r6 = r25
            r7 = r26
            r9 = 7
            goto L7b
        Lce:
            r25 = r6
            r26 = r7
            r34 = r12
            androidx.compose.runtime.DerivedState r8 = (androidx.compose.runtime.DerivedState) r8
            r0.addPendingInvalidationsLocked(r8, r2)
        Ld9:
            r6 = 8
            goto Le3
        Ldc:
            r25 = r6
            r26 = r7
            r34 = r12
            r6 = r14
        Le3:
            long r4 = r4 >> r6
            int r7 = r26 + 1
            r12 = r34
            r14 = r6
            r6 = r25
            r9 = 7
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L35
        Lf3:
            r34 = r12
            r32 = r14
            r14 = r6
            r6 = r32
            if (r14 != r6) goto L190
            r13 = r34
            goto L100
        Lff:
            r13 = r12
        L100:
            if (r13 == r15) goto L190
            int r12 = r13 + 1
            r9 = 7
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = 8
            goto L22
        L10e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L114:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L190
            java.lang.Object r3 = r1.next()
            boolean r4 = r3 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r4 == 0) goto L129
            androidx.compose.runtime.RecomposeScopeImpl r3 = (androidx.compose.runtime.RecomposeScopeImpl) r3
            r4 = 0
            r3.invalidateForResult(r4)
            goto L114
        L129:
            r4 = 0
            r0.addPendingInvalidationsLocked(r3, r2)
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r5 = r0.derivedStates
            androidx.collection.MutableScatterMap r5 = r5.getMap()
            java.lang.Object r3 = r5.get(r3)
            if (r3 == 0) goto L114
            boolean r5 = r3 instanceof androidx.collection.MutableScatterSet
            if (r5 == 0) goto L18a
            androidx.collection.MutableScatterSet r3 = (androidx.collection.MutableScatterSet) r3
            androidx.collection.ScatterSet r3 = (androidx.collection.ScatterSet) r3
            java.lang.Object[] r5 = r3.elements
            long[] r3 = r3.metadata
            int r6 = r3.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L114
            r7 = 0
        L14b:
            r8 = r3[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L185
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r14 = 8 - r10
            r10 = 0
        L165:
            if (r10 >= r14) goto L181
            r11 = 255(0xff, double:1.26E-321)
            long r25 = r8 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r25 > r11 ? 1 : (r25 == r11 ? 0 : -1))
            if (r13 >= 0) goto L17b
            int r11 = r7 << 3
            int r11 = r11 + r10
            r11 = r5[r11]
            androidx.compose.runtime.DerivedState r11 = (androidx.compose.runtime.DerivedState) r11
            r0.addPendingInvalidationsLocked(r11, r2)
        L17b:
            r11 = 8
            long r8 = r8 >> r11
            int r10 = r10 + 1
            goto L165
        L181:
            r11 = 8
            if (r14 != r11) goto L114
        L185:
            if (r7 == r6) goto L114
            int r7 = r7 + 1
            goto L14b
        L18a:
            androidx.compose.runtime.DerivedState r3 = (androidx.compose.runtime.DerivedState) r3
            r0.addPendingInvalidationsLocked(r3, r2)
            goto L114
        L190:
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.conditionallyInvalidatedScopes
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r3 = r0.invalidatedScopes
            java.lang.String r4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"
            java.lang.String r5 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"
            if (r2 == 0) goto L2ee
            boolean r2 = r1.isNotEmpty()
            if (r2 == 0) goto L2ee
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r2 = r0.observations
            androidx.collection.MutableScatterMap r2 = r2.getMap()
            r6 = r2
            androidx.collection.ScatterMap r6 = (androidx.collection.ScatterMap) r6
            long[] r6 = r6.metadata
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L2e6
            r8 = 0
        L1b1:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L2d5
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r14 = 8 - r11
            r11 = 0
        L1cb:
            if (r11 >= r14) goto L2c4
            r12 = 255(0xff, double:1.26E-321)
            long r25 = r9 & r12
            r12 = 128(0x80, double:6.3E-322)
            int r15 = (r25 > r12 ? 1 : (r25 == r12 ? 0 : -1))
            if (r15 >= 0) goto L2a8
            int r12 = r8 << 3
            int r12 = r12 + r11
            java.lang.Object[] r13 = r2.keys
            r13 = r13[r12]
            java.lang.Object[] r13 = r2.values
            r13 = r13[r12]
            boolean r15 = r13 instanceof androidx.collection.MutableScatterSet
            if (r15 == 0) goto L283
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r4)
            androidx.collection.MutableScatterSet r13 = (androidx.collection.MutableScatterSet) r13
            java.lang.Object[] r15 = r13.elements
            r16 = r6
            r6 = r13
            androidx.collection.ScatterSet r6 = (androidx.collection.ScatterSet) r6
            long[] r6 = r6.metadata
            r34 = r4
            int r4 = r6.length
            int r4 = r4 + (-2)
            r35 = r7
            r25 = r8
            if (r4 < 0) goto L27c
            r0 = 0
        L200:
            r7 = r6[r0]
            r26 = r9
            long r9 = ~r7
            r28 = 7
            long r9 = r9 << r28
            long r9 = r9 & r7
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r23
            int r9 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r9 == 0) goto L26d
            int r9 = r0 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = 0
        L21f:
            if (r10 >= r9) goto L264
            r19 = 255(0xff, double:1.26E-321)
            long r29 = r7 & r19
            r17 = 128(0x80, double:6.3E-322)
            int r29 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r29 >= 0) goto L22e
            r29 = 1
            goto L230
        L22e:
            r29 = 0
        L230:
            if (r29 == 0) goto L256
            int r29 = r0 << 3
            r30 = r6
            int r6 = r29 + r10
            r29 = r15[r6]
            r31 = r15
            r15 = r29
            androidx.compose.runtime.RecomposeScopeImpl r15 = (androidx.compose.runtime.RecomposeScopeImpl) r15
            boolean r29 = r1.contains(r15)
            if (r29 != 0) goto L24f
            boolean r15 = r3.contains(r15)
            if (r15 == 0) goto L24d
            goto L24f
        L24d:
            r15 = 0
            goto L250
        L24f:
            r15 = 1
        L250:
            if (r15 == 0) goto L25a
            r13.removeElementAt(r6)
            goto L25a
        L256:
            r30 = r6
            r31 = r15
        L25a:
            r6 = 8
            long r7 = r7 >> r6
            int r10 = r10 + 1
            r6 = r30
            r15 = r31
            goto L21f
        L264:
            r30 = r6
            r31 = r15
            r6 = 8
            if (r9 != r6) goto L27e
            goto L271
        L26d:
            r30 = r6
            r31 = r15
        L271:
            if (r0 == r4) goto L27e
            int r0 = r0 + 1
            r9 = r26
            r6 = r30
            r15 = r31
            goto L200
        L27c:
            r26 = r9
        L27e:
            boolean r0 = r13.isEmpty()
            goto L2a2
        L283:
            r34 = r4
            r16 = r6
            r35 = r7
            r25 = r8
            r26 = r9
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r5)
            androidx.compose.runtime.RecomposeScopeImpl r13 = (androidx.compose.runtime.RecomposeScopeImpl) r13
            boolean r0 = r1.contains(r13)
            if (r0 != 0) goto L2a1
            boolean r0 = r3.contains(r13)
            if (r0 == 0) goto L29f
            goto L2a1
        L29f:
            r0 = 0
            goto L2a2
        L2a1:
            r0 = 1
        L2a2:
            if (r0 == 0) goto L2b2
            r2.removeValueAt(r12)
            goto L2b2
        L2a8:
            r34 = r4
            r16 = r6
            r35 = r7
            r25 = r8
            r26 = r9
        L2b2:
            r0 = 8
            long r9 = r26 >> r0
            int r11 = r11 + 1
            r0 = r33
            r4 = r34
            r7 = r35
            r6 = r16
            r8 = r25
            goto L1cb
        L2c4:
            r34 = r4
            r16 = r6
            r35 = r7
            r25 = r8
            r0 = 8
            if (r14 != r0) goto L2e6
            r7 = r35
            r0 = r25
            goto L2da
        L2d5:
            r34 = r4
            r16 = r6
            r0 = r8
        L2da:
            if (r0 == r7) goto L2e6
            int r8 = r0 + 1
            r0 = r33
            r4 = r34
            r6 = r16
            goto L1b1
        L2e6:
            r1.clear()
            r33.cleanUpDerivedStateObservations()
            goto L46c
        L2ee:
            r34 = r4
            boolean r0 = r3.isNotEmpty()
            if (r0 == 0) goto L46c
            r0 = r33
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.observations
            androidx.collection.MutableScatterMap r1 = r1.getMap()
            r2 = r1
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            long[] r2 = r2.metadata
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L466
            r6 = 0
        L309:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L448
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r14 = 8 - r9
            r9 = 0
        L323:
            if (r9 >= r14) goto L430
            r10 = 255(0xff, double:1.26E-321)
            long r12 = r7 & r10
            r10 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 >= 0) goto L409
            int r10 = r6 << 3
            int r10 = r10 + r9
            java.lang.Object[] r11 = r1.keys
            r11 = r11[r10]
            java.lang.Object[] r11 = r1.values
            r11 = r11[r10]
            boolean r12 = r11 instanceof androidx.collection.MutableScatterSet
            if (r12 == 0) goto L3e5
            r12 = r34
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r12)
            androidx.collection.MutableScatterSet r11 = (androidx.collection.MutableScatterSet) r11
            java.lang.Object[] r13 = r11.elements
            r15 = r11
            androidx.collection.ScatterSet r15 = (androidx.collection.ScatterSet) r15
            long[] r15 = r15.metadata
            int r0 = r15.length
            int r0 = r0 + (-2)
            r16 = r2
            r34 = r6
            r25 = r7
            if (r0 < 0) goto L3d1
            r2 = 0
        L358:
            r6 = r15[r2]
            r35 = r14
            r8 = r15
            long r14 = ~r6
            r27 = 7
            long r14 = r14 << r27
            long r14 = r14 & r6
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r23
            int r14 = (r14 > r23 ? 1 : (r14 == r23 ? 0 : -1))
            if (r14 == 0) goto L3be
            int r14 = r2 - r0
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r15 = 0
        L378:
            if (r15 >= r14) goto L3b1
            r19 = 255(0xff, double:1.26E-321)
            long r28 = r6 & r19
            r17 = 128(0x80, double:6.3E-322)
            int r28 = (r28 > r17 ? 1 : (r28 == r17 ? 0 : -1))
            if (r28 >= 0) goto L387
            r28 = 1
            goto L389
        L387:
            r28 = 0
        L389:
            if (r28 == 0) goto L3a3
            int r28 = r2 << 3
            r29 = r8
            int r8 = r28 + r15
            r28 = r13[r8]
            r30 = r12
            r12 = r28
            androidx.compose.runtime.RecomposeScopeImpl r12 = (androidx.compose.runtime.RecomposeScopeImpl) r12
            boolean r12 = r3.contains(r12)
            if (r12 == 0) goto L3a7
            r11.removeElementAt(r8)
            goto L3a7
        L3a3:
            r29 = r8
            r30 = r12
        L3a7:
            r8 = 8
            long r6 = r6 >> r8
            int r15 = r15 + 1
            r8 = r29
            r12 = r30
            goto L378
        L3b1:
            r29 = r8
            r30 = r12
            r8 = 8
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            if (r14 != r8) goto L3e0
            goto L3c6
        L3be:
            r29 = r8
            r30 = r12
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
        L3c6:
            if (r2 == r0) goto L3e0
            int r2 = r2 + 1
            r14 = r35
            r15 = r29
            r12 = r30
            goto L358
        L3d1:
            r30 = r12
            r35 = r14
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r27 = 7
        L3e0:
            boolean r0 = r11.isEmpty()
            goto L403
        L3e5:
            r30 = r34
            r16 = r2
            r34 = r6
            r25 = r7
            r35 = r14
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r27 = 7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r5)
            androidx.compose.runtime.RecomposeScopeImpl r11 = (androidx.compose.runtime.RecomposeScopeImpl) r11
            boolean r0 = r3.contains(r11)
        L403:
            if (r0 == 0) goto L41e
            r1.removeValueAt(r10)
            goto L41e
        L409:
            r30 = r34
            r16 = r2
            r34 = r6
            r25 = r7
            r35 = r14
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r27 = 7
        L41e:
            r0 = 8
            long r7 = r25 >> r0
            int r9 = r9 + 1
            r0 = r33
            r6 = r34
            r14 = r35
            r2 = r16
            r34 = r30
            goto L323
        L430:
            r30 = r34
            r16 = r2
            r34 = r6
            r0 = 8
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r27 = 7
            if (r14 != r0) goto L466
            r2 = r34
            goto L45a
        L448:
            r30 = r34
            r16 = r2
            r0 = 8
            r17 = 128(0x80, double:6.3E-322)
            r19 = 255(0xff, double:1.26E-321)
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r27 = 7
            r2 = r6
        L45a:
            if (r2 == r4) goto L466
            int r6 = r2 + 1
            r0 = r33
            r2 = r16
            r34 = r30
            goto L309
        L466:
            r33.cleanUpDerivedStateObservations()
            r3.clear()
        L46c:
            return
    }

    private final void applyChangesInLocked(androidx.compose.runtime.changelist.ChangeList r32) {
            r31 = this;
            r1 = r31
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r2 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher
            java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r1.abandonSet
            r2.<init>(r0)
            boolean r0 = r32.isEmpty()     // Catch: java.lang.Throwable -> L1e1
            if (r0 == 0) goto L1b
            androidx.compose.runtime.changelist.ChangeList r0 = r1.lateChanges
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a
            r2.dispatchAbandons()
        L1a:
            return
        L1b:
            java.lang.String r0 = "Compose:applyChanges"
            androidx.compose.runtime.Trace r3 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1e1
            java.lang.Object r3 = r3.beginSection(r0)     // Catch: java.lang.Throwable -> L1e1
            androidx.compose.runtime.Applier<?> r0 = r1.applier     // Catch: java.lang.Throwable -> L1d6
            r0.onBeginChanges()     // Catch: java.lang.Throwable -> L1d6
            androidx.compose.runtime.SlotTable r0 = r1.slotTable     // Catch: java.lang.Throwable -> L1d6
            androidx.compose.runtime.SlotWriter r4 = r0.openWriter()     // Catch: java.lang.Throwable -> L1d6
            r5 = 0
            androidx.compose.runtime.Applier<?> r0 = r1.applier     // Catch: java.lang.Throwable -> L1cc
            r6 = r2
            androidx.compose.runtime.RememberManager r6 = (androidx.compose.runtime.RememberManager) r6     // Catch: java.lang.Throwable -> L1cc
            r7 = r32
            r7.executeAndFlushAllPendingChanges(r0, r4, r6)     // Catch: java.lang.Throwable -> L1cc
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1cc
            r0 = 1
            r4.close(r0)     // Catch: java.lang.Throwable -> L1d6
            androidx.compose.runtime.Applier<?> r4 = r1.applier     // Catch: java.lang.Throwable -> L1d6
            r4.onEndChanges()     // Catch: java.lang.Throwable -> L1d6
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1d6
            androidx.compose.runtime.Trace r4 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1e1
            r4.endSection(r3)     // Catch: java.lang.Throwable -> L1e1
            r2.dispatchRememberObservers()     // Catch: java.lang.Throwable -> L1e1
            r2.dispatchSideEffects()     // Catch: java.lang.Throwable -> L1e1
            boolean r3 = r1.pendingInvalidScopes     // Catch: java.lang.Throwable -> L1e1
            if (r3 == 0) goto L1bc
            java.lang.String r3 = "Compose:unobserve"
            androidx.compose.runtime.Trace r4 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1b6
            java.lang.Object r3 = r4.beginSection(r3)     // Catch: java.lang.Throwable -> L1b6
            r1.pendingInvalidScopes = r5     // Catch: java.lang.Throwable -> L1ab
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r4 = r1.observations     // Catch: java.lang.Throwable -> L1ab
            androidx.collection.MutableScatterMap r4 = r4.getMap()     // Catch: java.lang.Throwable -> L1ab
            r6 = r4
            androidx.collection.ScatterMap r6 = (androidx.collection.ScatterMap) r6     // Catch: java.lang.Throwable -> L1ab
            long[] r6 = r6.metadata     // Catch: java.lang.Throwable -> L1ab
            int r7 = r6.length     // Catch: java.lang.Throwable -> L1ab
            int r7 = r7 + (-2)
            if (r7 < 0) goto L19c
            r8 = r5
        L70:
            r9 = r6[r8]     // Catch: java.lang.Throwable -> L1ab
            long r11 = ~r9     // Catch: java.lang.Throwable -> L1ab
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r14
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 == 0) goto L189
            int r11 = r8 - r7
            int r11 = ~r11     // Catch: java.lang.Throwable -> L1ab
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r0 = r5
        L8a:
            if (r0 >= r11) goto L179
            r16 = 255(0xff, double:1.26E-321)
            long r18 = r9 & r16
            r20 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L157
            int r18 = r8 << 3
            int r5 = r18 + r0
            java.lang.Object[] r12 = r4.keys     // Catch: java.lang.Throwable -> L1ab
            r12 = r12[r5]     // Catch: java.lang.Throwable -> L1ab
            java.lang.Object[] r12 = r4.values     // Catch: java.lang.Throwable -> L1ab
            r12 = r12[r5]     // Catch: java.lang.Throwable -> L1ab
            boolean r14 = r12 instanceof androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L1ab
            if (r14 == 0) goto L130
            java.lang.String r14 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r14)     // Catch: java.lang.Throwable -> L1ab
            androidx.collection.MutableScatterSet r12 = (androidx.collection.MutableScatterSet) r12     // Catch: java.lang.Throwable -> L1ab
            java.lang.Object[] r14 = r12.elements     // Catch: java.lang.Throwable -> L1ab
            r15 = r12
            androidx.collection.ScatterSet r15 = (androidx.collection.ScatterSet) r15     // Catch: java.lang.Throwable -> L1ab
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L1ab
            int r13 = r15.length     // Catch: java.lang.Throwable -> L1ab
            int r13 = r13 + (-2)
            r26 = r2
            r25 = r6
            if (r13 < 0) goto L120
            r6 = 0
        Lbe:
            r1 = r15[r6]     // Catch: java.lang.Throwable -> L1a9
            r27 = r7
            r28 = r8
            long r7 = ~r1     // Catch: java.lang.Throwable -> L1a9
            r24 = 7
            long r7 = r7 << r24
            long r7 = r7 & r1
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r22
            int r7 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r7 == 0) goto L113
            int r7 = r6 - r13
            int r7 = ~r7     // Catch: java.lang.Throwable -> L1a9
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r8 = 0
        Ldf:
            if (r8 >= r7) goto L10c
            long r29 = r1 & r16
            int r29 = (r29 > r20 ? 1 : (r29 == r20 ? 0 : -1))
            if (r29 >= 0) goto Lea
            r29 = 1
            goto Lec
        Lea:
            r29 = 0
        Lec:
            if (r29 == 0) goto L102
            int r29 = r6 << 3
            r30 = r15
            int r15 = r29 + r8
            r29 = r14[r15]     // Catch: java.lang.Throwable -> L1a9
            androidx.compose.runtime.RecomposeScopeImpl r29 = (androidx.compose.runtime.RecomposeScopeImpl) r29     // Catch: java.lang.Throwable -> L1a9
            boolean r29 = r29.getValid()     // Catch: java.lang.Throwable -> L1a9
            if (r29 != 0) goto L104
            r12.removeElementAt(r15)     // Catch: java.lang.Throwable -> L1a9
            goto L104
        L102:
            r30 = r15
        L104:
            r15 = 8
            long r1 = r1 >> r15
            int r8 = r8 + 1
            r15 = r30
            goto Ldf
        L10c:
            r30 = r15
            r15 = 8
            if (r7 != r15) goto L12b
            goto L115
        L113:
            r30 = r15
        L115:
            if (r6 == r13) goto L12b
            int r6 = r6 + 1
            r7 = r27
            r8 = r28
            r15 = r30
            goto Lbe
        L120:
            r27 = r7
            r28 = r8
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r24 = 7
        L12b:
            boolean r1 = r12.isEmpty()     // Catch: java.lang.Throwable -> L1a9
            goto L14f
        L130:
            r26 = r2
            r25 = r6
            r27 = r7
            r28 = r8
            r24 = r13
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.String r1 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r1)     // Catch: java.lang.Throwable -> L1a9
            androidx.compose.runtime.RecomposeScopeImpl r12 = (androidx.compose.runtime.RecomposeScopeImpl) r12     // Catch: java.lang.Throwable -> L1a9
            boolean r1 = r12.getValid()     // Catch: java.lang.Throwable -> L1a9
            if (r1 != 0) goto L14e
            r1 = 1
            goto L14f
        L14e:
            r1 = 0
        L14f:
            if (r1 == 0) goto L154
            r4.removeValueAt(r5)     // Catch: java.lang.Throwable -> L1a9
        L154:
            r1 = 8
            goto L164
        L157:
            r26 = r2
            r25 = r6
            r27 = r7
            r28 = r8
            r24 = r13
            r22 = r14
            r1 = r12
        L164:
            long r9 = r9 >> r1
            int r0 = r0 + 1
            r12 = r1
            r14 = r22
            r13 = r24
            r6 = r25
            r2 = r26
            r7 = r27
            r8 = r28
            r5 = 0
            r1 = r31
            goto L8a
        L179:
            r26 = r2
            r25 = r6
            r27 = r7
            r28 = r8
            r1 = r12
            if (r11 != r1) goto L19e
            r7 = r27
            r5 = r28
            goto L18e
        L189:
            r26 = r2
            r25 = r6
            r5 = r8
        L18e:
            if (r5 == r7) goto L19e
            int r8 = r5 + 1
            r1 = r31
            r6 = r25
            r2 = r26
            r0 = 1
            r5 = 0
            goto L70
        L19c:
            r26 = r2
        L19e:
            r31.cleanUpDerivedStateObservations()     // Catch: java.lang.Throwable -> L1a9
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1a9
            androidx.compose.runtime.Trace r0 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1b4
            r0.endSection(r3)     // Catch: java.lang.Throwable -> L1b4
            goto L1be
        L1a9:
            r0 = move-exception
            goto L1ae
        L1ab:
            r0 = move-exception
            r26 = r2
        L1ae:
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1b4
            r1.endSection(r3)     // Catch: java.lang.Throwable -> L1b4
            throw r0     // Catch: java.lang.Throwable -> L1b4
        L1b4:
            r0 = move-exception
            goto L1b9
        L1b6:
            r0 = move-exception
            r26 = r2
        L1b9:
            r1 = r31
            goto L1e4
        L1bc:
            r26 = r2
        L1be:
            r1 = r31
            androidx.compose.runtime.changelist.ChangeList r0 = r1.lateChanges
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1cb
            r26.dispatchAbandons()
        L1cb:
            return
        L1cc:
            r0 = move-exception
            r26 = r2
            r2 = 0
            r4.close(r2)     // Catch: java.lang.Throwable -> L1d4
            throw r0     // Catch: java.lang.Throwable -> L1d4
        L1d4:
            r0 = move-exception
            goto L1d9
        L1d6:
            r0 = move-exception
            r26 = r2
        L1d9:
            androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L1df
            r2.endSection(r3)     // Catch: java.lang.Throwable -> L1df
            throw r0     // Catch: java.lang.Throwable -> L1df
        L1df:
            r0 = move-exception
            goto L1e4
        L1e1:
            r0 = move-exception
            r26 = r2
        L1e4:
            androidx.compose.runtime.changelist.ChangeList r2 = r1.lateChanges
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1ef
            r26.dispatchAbandons()
        L1ef:
            throw r0
    }

    private final void cleanUpDerivedStateObservations() {
            r31 = this;
            r0 = r31
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r1 = r0.derivedStates
            androidx.collection.MutableScatterMap r1 = r1.getMap()
            r2 = r1
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            long[] r2 = r2.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            r6 = 255(0xff, double:1.26E-321)
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            if (r3 < 0) goto L143
            r13 = 0
        L1d:
            r14 = r2[r13]
            long r4 = ~r14
            long r4 = r4 << r8
            long r4 = r4 & r14
            long r4 = r4 & r9
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L12f
            int r4 = r13 - r3
            int r4 = ~r4
            int r4 = r4 >>> 31
            int r4 = 8 - r4
            r5 = 0
        L2f:
            if (r5 >= r4) goto L124
            long r18 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 >= 0) goto L107
            int r18 = r13 << 3
            int r12 = r18 + r5
            java.lang.Object[] r6 = r1.keys
            r6 = r6[r12]
            java.lang.Object[] r6 = r1.values
            r6 = r6[r12]
            boolean r7 = r6 instanceof androidx.collection.MutableScatterSet
            r18 = 1
            if (r7 == 0) goto Le3
            java.lang.String r7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r7)
            androidx.collection.MutableScatterSet r6 = (androidx.collection.MutableScatterSet) r6
            java.lang.Object[] r7 = r6.elements
            r11 = r6
            androidx.collection.ScatterSet r11 = (androidx.collection.ScatterSet) r11
            long[] r11 = r11.metadata
            int r9 = r11.length
            int r9 = r9 + (-2)
            r24 = r2
            r25 = r3
            if (r9 < 0) goto Lda
            r10 = 0
        L63:
            r2 = r11[r10]
            r26 = r4
            r27 = r5
            long r4 = ~r2
            long r4 = r4 << r8
            long r4 = r4 & r2
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r22
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto Lc8
            int r4 = r10 - r9
            int r4 = ~r4
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r5 = 0
        L81:
            if (r5 >= r4) goto Lbf
            r20 = 255(0xff, double:1.26E-321)
            long r28 = r2 & r20
            r16 = 128(0x80, double:6.3E-322)
            int r28 = (r28 > r16 ? 1 : (r28 == r16 ? 0 : -1))
            if (r28 >= 0) goto L90
            r28 = r18
            goto L92
        L90:
            r28 = 0
        L92:
            if (r28 == 0) goto Lb0
            int r28 = r10 << 3
            int r8 = r28 + r5
            r28 = r7[r8]
            r30 = r7
            r7 = r28
            androidx.compose.runtime.DerivedState r7 = (androidx.compose.runtime.DerivedState) r7
            r28 = r11
            androidx.compose.runtime.collection.ScopeMap r11 = access$getObservations$p(r31)
            boolean r7 = r11.contains(r7)
            if (r7 != 0) goto Lb4
            r6.removeElementAt(r8)
            goto Lb4
        Lb0:
            r30 = r7
            r28 = r11
        Lb4:
            r7 = 8
            long r2 = r2 >> r7
            int r5 = r5 + 1
            r11 = r28
            r7 = r30
            r8 = 7
            goto L81
        Lbf:
            r30 = r7
            r28 = r11
            r7 = 8
            if (r4 != r7) goto Lde
            goto Lcc
        Lc8:
            r30 = r7
            r28 = r11
        Lcc:
            if (r10 == r9) goto Lde
            int r10 = r10 + 1
            r4 = r26
            r5 = r27
            r11 = r28
            r7 = r30
            r8 = 7
            goto L63
        Lda:
            r26 = r4
            r27 = r5
        Lde:
            boolean r18 = r6.isEmpty()
            goto Lff
        Le3:
            r24 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            java.lang.String r2 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            androidx.compose.runtime.DerivedState r6 = (androidx.compose.runtime.DerivedState) r6
            androidx.compose.runtime.collection.ScopeMap r2 = access$getObservations$p(r31)
            boolean r2 = r2.contains(r6)
            if (r2 != 0) goto Lfd
            goto Lff
        Lfd:
            r18 = 0
        Lff:
            if (r18 == 0) goto L104
            r1.removeValueAt(r12)
        L104:
            r2 = 8
            goto L110
        L107:
            r24 = r2
            r25 = r3
            r26 = r4
            r27 = r5
            r2 = r11
        L110:
            long r14 = r14 >> r2
            int r5 = r27 + 1
            r11 = r2
            r2 = r24
            r3 = r25
            r4 = r26
            r6 = 255(0xff, double:1.26E-321)
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L2f
        L124:
            r24 = r2
            r25 = r3
            r2 = r11
            r11 = r4
            if (r11 != r2) goto L143
            r3 = r25
            goto L131
        L12f:
            r24 = r2
        L131:
            if (r13 == r3) goto L143
            int r13 = r13 + 1
            r2 = r24
            r6 = 255(0xff, double:1.26E-321)
            r8 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            goto L1d
        L143:
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.conditionallyInvalidatedScopes
            boolean r1 = r1.isNotEmpty()
            if (r1 == 0) goto L1ac
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.conditionallyInvalidatedScopes
            java.lang.Object[] r2 = r1.elements
            r3 = r1
            androidx.collection.ScatterSet r3 = (androidx.collection.ScatterSet) r3
            long[] r3 = r3.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L1ac
            r5 = 0
        L15a:
            r6 = r3[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L1a1
            int r8 = r5 - r4
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r9 = 0
        L174:
            if (r9 >= r8) goto L198
            r13 = 255(0xff, double:1.26E-321)
            long r20 = r6 & r13
            r15 = 128(0x80, double:6.3E-322)
            int r17 = (r20 > r15 ? 1 : (r20 == r15 ? 0 : -1))
            if (r17 >= 0) goto L191
            int r17 = r5 << 3
            int r10 = r17 + r9
            r17 = r2[r10]
            androidx.compose.runtime.RecomposeScopeImpl r17 = (androidx.compose.runtime.RecomposeScopeImpl) r17
            boolean r17 = r17.isConditional()
            if (r17 != 0) goto L191
            r1.removeElementAt(r10)
        L191:
            r10 = 8
            long r6 = r6 >> r10
            int r9 = r9 + 1
            r10 = 7
            goto L174
        L198:
            r10 = 8
            r13 = 255(0xff, double:1.26E-321)
            r15 = 128(0x80, double:6.3E-322)
            if (r8 != r10) goto L1ac
            goto L1a7
        L1a1:
            r10 = 8
            r13 = 255(0xff, double:1.26E-321)
            r15 = 128(0x80, double:6.3E-322)
        L1a7:
            if (r5 == r4) goto L1ac
            int r5 = r5 + 1
            goto L15a
        L1ac:
            return
    }

    private final void composeInitial(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r2 = this;
            boolean r0 = r2.disposed
            if (r0 == 0) goto L9
            java.lang.String r0 = "The composition is disposed"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L9:
            r2.composable = r3
            androidx.compose.runtime.CompositionContext r0 = r2.parent
            r1 = r2
            androidx.compose.runtime.ControlledComposition r1 = (androidx.compose.runtime.ControlledComposition) r1
            r0.composeInitial$runtime_release(r1, r3)
            return
    }

    private final void drainPendingModificationsForCompositionLocked() {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r5.pendingModifications
            java.lang.Object r1 = androidx.compose.runtime.CompositionKt.access$getPendingApplyNoModifications$p()
            java.lang.Object r0 = r0.getAndSet(r1)
            if (r0 == 0) goto L58
            java.lang.Object r1 = androidx.compose.runtime.CompositionKt.access$getPendingApplyNoModifications$p()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L4d
            boolean r1 = r0 instanceof java.util.Set
            r2 = 1
            if (r1 == 0) goto L21
            java.util.Set r0 = (java.util.Set) r0
            r5.addPendingInvalidationsLocked(r0, r2)
            goto L58
        L21:
            boolean r1 = r0 instanceof java.lang.Object[]
            if (r1 == 0) goto L33
            java.util.Set[] r0 = (java.util.Set[]) r0
            int r1 = r0.length
            r3 = 0
        L29:
            if (r3 >= r1) goto L58
            r4 = r0[r3]
            r5.addPendingInvalidationsLocked(r4, r2)
            int r3 = r3 + 1
            goto L29
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "corrupt pendingModifications drain: "
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r5.pendingModifications
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L4d:
            java.lang.String r0 = "pending composition has not been applied"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L58:
            return
    }

    private final void drainPendingModificationsLocked() {
            r5 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r5.pendingModifications
            r1 = 0
            java.lang.Object r0 = r0.getAndSet(r1)
            java.lang.Object r1 = androidx.compose.runtime.CompositionKt.access$getPendingApplyNoModifications$p()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L55
            boolean r1 = r0 instanceof java.util.Set
            r2 = 0
            if (r1 == 0) goto L1c
            java.util.Set r0 = (java.util.Set) r0
            r5.addPendingInvalidationsLocked(r0, r2)
            goto L55
        L1c:
            boolean r1 = r0 instanceof java.lang.Object[]
            if (r1 == 0) goto L2e
            java.util.Set[] r0 = (java.util.Set[]) r0
            int r1 = r0.length
            r3 = r2
        L24:
            if (r3 >= r1) goto L55
            r4 = r0[r3]
            r5.addPendingInvalidationsLocked(r4, r2)
            int r3 = r3 + 1
            goto L24
        L2e:
            if (r0 != 0) goto L3b
            java.lang.String r0 = "calling recordModificationsOf and applyChanges concurrently is not supported"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "corrupt pendingModifications drain: "
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r5.pendingModifications
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        L55:
            return
    }

    private static /* synthetic */ void getAbandonSet$annotations() {
            return
    }

    private final boolean getAreChildrenComposing() {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            boolean r0 = r0.getAreChildrenComposing$runtime_release()
            return r0
    }

    public static /* synthetic */ void getPendingInvalidScopes$runtime_release$annotations() {
            return
    }

    public static /* synthetic */ void getSlotTable$runtime_release$annotations() {
            return
    }

    private final <T> T guardChanges(kotlin.jvm.functions.Function0<? extends T> r4) {
            r3 = this;
            r0 = 1
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> Le
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)     // Catch: java.lang.Exception -> Lc
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)     // Catch: java.lang.Exception -> Lc
            return r4
        Lc:
            r4 = move-exception
            goto L2a
        Le:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)     // Catch: java.lang.Exception -> Lc
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r3.abandonSet     // Catch: java.lang.Exception -> Lc
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> Lc
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Exception -> Lc
            if (r1 != 0) goto L26
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r1 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Exception -> Lc
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r3.abandonSet     // Catch: java.lang.Exception -> Lc
            r1.<init>(r2)     // Catch: java.lang.Exception -> Lc
            r1.dispatchAbandons()     // Catch: java.lang.Exception -> Lc
        L26:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)     // Catch: java.lang.Exception -> Lc
            throw r4     // Catch: java.lang.Exception -> Lc
        L2a:
            r3.abandonChanges()
            throw r4
    }

    private final <T> T guardInvalidationsLocked(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object>, ? extends T> r2) {
            r1 = this;
            androidx.compose.runtime.collection.ScopeMap r0 = r1.takeInvalidations()
            java.lang.Object r2 = r2.invoke(r0)     // Catch: java.lang.Exception -> L9
            return r2
        L9:
            r2 = move-exception
            r1.invalidations = r0
            throw r2
    }

    private final androidx.compose.runtime.InvalidationResult invalidateChecked(androidx.compose.runtime.RecomposeScopeImpl r21, androidx.compose.runtime.Anchor r22, java.lang.Object r23) {
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            r3 = r23
            java.lang.Object r4 = r1.lock
            monitor-enter(r4)
            androidx.compose.runtime.CompositionImpl r5 = r1.invalidationDelegate     // Catch: java.lang.Throwable -> Lcd
            r6 = 0
            if (r5 == 0) goto L1d
            androidx.compose.runtime.SlotTable r7 = r1.slotTable     // Catch: java.lang.Throwable -> Lcd
            int r8 = r1.invalidationDelegateGroup     // Catch: java.lang.Throwable -> Lcd
            boolean r7 = r7.groupContainsAnchor(r8, r2)     // Catch: java.lang.Throwable -> Lcd
            if (r7 == 0) goto L1b
            goto L1c
        L1b:
            r5 = r6
        L1c:
            r6 = r5
        L1d:
            if (r6 != 0) goto Lb1
            boolean r5 = r1.tryImminentInvalidation(r0, r3)     // Catch: java.lang.Throwable -> Lcd
            if (r5 == 0) goto L29
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IMMINENT     // Catch: java.lang.Throwable -> Lcd
            monitor-exit(r4)
            return r0
        L29:
            androidx.compose.runtime.tooling.CompositionObserver r5 = r20.observer()     // Catch: java.lang.Throwable -> Lcd
            if (r3 != 0) goto L38
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> Lcd
            androidx.compose.runtime.ScopeInvalidated r7 = androidx.compose.runtime.ScopeInvalidated.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            r5.set(r0, r7)     // Catch: java.lang.Throwable -> Lcd
            goto Lb1
        L38:
            if (r5 != 0) goto L47
            boolean r5 = r3 instanceof androidx.compose.runtime.DerivedState     // Catch: java.lang.Throwable -> Lcd
            if (r5 != 0) goto L47
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> Lcd
            androidx.compose.runtime.ScopeInvalidated r7 = androidx.compose.runtime.ScopeInvalidated.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            r5.set(r0, r7)     // Catch: java.lang.Throwable -> Lcd
            goto Lb1
        L47:
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> Lcd
            androidx.collection.MutableScatterMap r5 = r5.getMap()     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r5 = r5.get(r0)     // Catch: java.lang.Throwable -> Lcd
            if (r5 == 0) goto Lac
            boolean r7 = r5 instanceof androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> Lcd
            if (r7 == 0) goto La7
            androidx.collection.MutableScatterSet r5 = (androidx.collection.MutableScatterSet) r5     // Catch: java.lang.Throwable -> Lcd
            androidx.collection.ScatterSet r5 = (androidx.collection.ScatterSet) r5     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object[] r7 = r5.elements     // Catch: java.lang.Throwable -> Lcd
            long[] r5 = r5.metadata     // Catch: java.lang.Throwable -> Lcd
            int r8 = r5.length     // Catch: java.lang.Throwable -> Lcd
            int r8 = r8 + (-2)
            if (r8 < 0) goto Lac
            r10 = 0
        L65:
            r11 = r5[r10]     // Catch: java.lang.Throwable -> Lcd
            long r13 = ~r11     // Catch: java.lang.Throwable -> Lcd
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r10 - r8
            int r13 = ~r13     // Catch: java.lang.Throwable -> Lcd
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L7f:
            if (r15 >= r13) goto L9f
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L99
            int r16 = r10 << 3
            int r16 = r16 + r15
            r9 = r7[r16]     // Catch: java.lang.Throwable -> Lcd
            androidx.compose.runtime.ScopeInvalidated r14 = androidx.compose.runtime.ScopeInvalidated.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            if (r9 != r14) goto L96
            goto Lb1
        L96:
            r9 = 8
            goto L9a
        L99:
            r9 = r14
        L9a:
            long r11 = r11 >> r9
            int r15 = r15 + 1
            r14 = r9
            goto L7f
        L9f:
            r9 = r14
            if (r13 != r9) goto Lac
        La2:
            if (r10 == r8) goto Lac
            int r10 = r10 + 1
            goto L65
        La7:
            androidx.compose.runtime.ScopeInvalidated r7 = androidx.compose.runtime.ScopeInvalidated.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            if (r5 != r7) goto Lac
            goto Lb1
        Lac:
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r5 = r1.invalidations     // Catch: java.lang.Throwable -> Lcd
            r5.add(r0, r3)     // Catch: java.lang.Throwable -> Lcd
        Lb1:
            monitor-exit(r4)
            if (r6 == 0) goto Lb9
            androidx.compose.runtime.InvalidationResult r0 = r6.invalidateChecked(r0, r2, r3)
            return r0
        Lb9:
            androidx.compose.runtime.CompositionContext r0 = r1.parent
            r2 = r1
            androidx.compose.runtime.ControlledComposition r2 = (androidx.compose.runtime.ControlledComposition) r2
            r0.invalidate$runtime_release(r2)
            boolean r0 = r20.isComposing()
            if (r0 == 0) goto Lca
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.DEFERRED
            goto Lcc
        Lca:
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.SCHEDULED
        Lcc:
            return r0
        Lcd:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
    }

    private final void invalidateScopeOfLocked(java.lang.Object r15) {
            r14 = this;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r0 = r14.observations
            androidx.collection.MutableScatterMap r0 = r0.getMap()
            java.lang.Object r0 = r0.get(r15)
            if (r0 == 0) goto L72
            boolean r1 = r0 instanceof androidx.collection.MutableScatterSet
            if (r1 == 0) goto L63
            androidx.collection.MutableScatterSet r0 = (androidx.collection.MutableScatterSet) r0
            androidx.collection.ScatterSet r0 = (androidx.collection.ScatterSet) r0
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L72
            r3 = 0
            r4 = r3
        L1f:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5e
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L39:
            if (r9 >= r7) goto L5c
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L58
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.runtime.RecomposeScopeImpl r10 = (androidx.compose.runtime.RecomposeScopeImpl) r10
            androidx.compose.runtime.InvalidationResult r11 = r10.invalidateForResult(r15)
            androidx.compose.runtime.InvalidationResult r12 = androidx.compose.runtime.InvalidationResult.IMMINENT
            if (r11 != r12) goto L58
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r11 = r14.observationsProcessed
            r11.add(r15, r10)
        L58:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L39
        L5c:
            if (r7 != r8) goto L72
        L5e:
            if (r4 == r2) goto L72
            int r4 = r4 + 1
            goto L1f
        L63:
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
            androidx.compose.runtime.InvalidationResult r1 = r0.invalidateForResult(r15)
            androidx.compose.runtime.InvalidationResult r2 = androidx.compose.runtime.InvalidationResult.IMMINENT
            if (r1 != r2) goto L72
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r1 = r14.observationsProcessed
            r1.add(r15, r0)
        L72:
            return
    }

    private final androidx.compose.runtime.tooling.CompositionObserver observer() {
            r3 = this;
            androidx.compose.runtime.CompositionObserverHolder r0 = r3.observerHolder
            boolean r1 = r0.getRoot()
            if (r1 == 0) goto Ld
            androidx.compose.runtime.tooling.CompositionObserver r0 = r0.getObserver()
            goto L29
        Ld:
            androidx.compose.runtime.CompositionContext r1 = r3.parent
            androidx.compose.runtime.CompositionObserverHolder r1 = r1.getObserverHolder$runtime_release()
            if (r1 == 0) goto L1a
            androidx.compose.runtime.tooling.CompositionObserver r1 = r1.getObserver()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            androidx.compose.runtime.tooling.CompositionObserver r2 = r0.getObserver()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 != 0) goto L28
            r0.setObserver(r1)
        L28:
            r0 = r1
        L29:
            return r0
    }

    private final androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> takeInvalidations() {
            r2 = this;
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r0 = r2.invalidations
            androidx.compose.runtime.collection.ScopeMap r1 = new androidx.compose.runtime.collection.ScopeMap
            r1.<init>()
            r2.invalidations = r1
            return r0
    }

    private final <T> T trackAbandonedValues(kotlin.jvm.functions.Function0<? extends T> r4) {
            r3 = this;
            r0 = 1
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> Lc
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return r4
        Lc:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r3.abandonSet
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L24
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r1 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r3.abandonSet
            r1.<init>(r2)
            r1.dispatchAbandons()
        L24:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r4
    }

    private final boolean tryImminentInvalidation(androidx.compose.runtime.RecomposeScopeImpl r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r1.isComposing()
            if (r0 == 0) goto L10
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            boolean r2 = r0.tryImminentInvalidation$runtime_release(r2, r3)
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    private final void validateRecomposeScopeAnchors(androidx.compose.runtime.SlotTable r9) {
            r8 = this;
            java.lang.Object[] r0 = r9.getSlots()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r0.length
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r2) goto L22
            r5 = r0[r4]
            boolean r6 = r5 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r6 == 0) goto L19
            androidx.compose.runtime.RecomposeScopeImpl r5 = (androidx.compose.runtime.RecomposeScopeImpl) r5
            goto L1a
        L19:
            r5 = 0
        L1a:
            if (r5 == 0) goto L1f
            r1.add(r5)
        L1f:
            int r4 = r4 + 1
            goto Le
        L22:
            java.util.List r1 = (java.util.List) r1
            int r0 = r1.size()
        L28:
            if (r3 >= r0) goto L75
            java.lang.Object r2 = r1.get(r3)
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            androidx.compose.runtime.Anchor r4 = r2.getAnchor()
            if (r4 == 0) goto L72
            int r5 = r4.toIndexFor(r9)
            java.util.List r5 = r9.slotsOf$runtime_release(r5)
            boolean r5 = r5.contains(r2)
            if (r5 != 0) goto L72
            java.lang.Object[] r5 = r9.getSlots()
            int r5 = kotlin.collections.ArraysKt.indexOf(r5, r2)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Misaligned anchor "
            r6.<init>(r7)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r6 = " in scope "
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = " encountered, scope found at "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r2 = r2.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r2)
        L72:
            int r3 = r3 + 1
            goto L28
        L75:
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void abandonChanges() {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r2.pendingModifications
            r1 = 0
            r0.set(r1)
            androidx.compose.runtime.changelist.ChangeList r0 = r2.changes
            r0.clear()
            androidx.compose.runtime.changelist.ChangeList r0 = r2.lateChanges
            r0.clear()
            java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r2.abandonSet
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L24
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r0 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r2.abandonSet
            r0.<init>(r1)
            r0.dispatchAbandons()
        L24:
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void applyChanges() {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            androidx.compose.runtime.changelist.ChangeList r1 = r4.changes     // Catch: java.lang.Throwable -> L11
            r4.applyChangesInLocked(r1)     // Catch: java.lang.Throwable -> L11
            r4.drainPendingModificationsLocked()     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L11
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            return
        L11:
            r1 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r4.abandonSet     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r2 != 0) goto L26
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r2 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.util.Set<androidx.compose.runtime.RememberObserver> r3 = r4.abandonSet     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r2.dispatchAbandons()     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
        L26:
            throw r1     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
        L27:
            r1 = move-exception
            goto L2e
        L29:
            r1 = move-exception
            r4.abandonChanges()     // Catch: java.lang.Throwable -> L27
            throw r1     // Catch: java.lang.Throwable -> L27
        L2e:
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void applyLateChanges() {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            androidx.compose.runtime.changelist.ChangeList r1 = r4.lateChanges     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.isNotEmpty()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L10
            androidx.compose.runtime.changelist.ChangeList r1 = r4.lateChanges     // Catch: java.lang.Throwable -> L16
            r4.applyChangesInLocked(r1)     // Catch: java.lang.Throwable -> L16
        L10:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)
            return
        L16:
            r1 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r4.abandonSet     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            if (r2 != 0) goto L2b
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r2 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            java.util.Set<androidx.compose.runtime.RememberObserver> r3 = r4.abandonSet     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
            r2.dispatchAbandons()     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L2b:
            throw r1     // Catch: java.lang.Throwable -> L2c java.lang.Exception -> L2e
        L2c:
            r1 = move-exception
            goto L33
        L2e:
            r1 = move-exception
            r4.abandonChanges()     // Catch: java.lang.Throwable -> L2c
            throw r1     // Catch: java.lang.Throwable -> L2c
        L33:
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void changesApplied() {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            androidx.compose.runtime.ComposerImpl r1 = r4.composer     // Catch: java.lang.Throwable -> L22
            r1.changesApplied$runtime_release()     // Catch: java.lang.Throwable -> L22
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r4.abandonSet     // Catch: java.lang.Throwable -> L22
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L22
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L1c
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r1 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L22
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r4.abandonSet     // Catch: java.lang.Throwable -> L22
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L22
            r1.dispatchAbandons()     // Catch: java.lang.Throwable -> L22
        L1c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L22
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            return
        L22:
            r1 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r4.abandonSet     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            if (r2 != 0) goto L37
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r2 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            java.util.Set<androidx.compose.runtime.RememberObserver> r3 = r4.abandonSet     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
            r2.dispatchAbandons()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
        L37:
            throw r1     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3a
        L38:
            r1 = move-exception
            goto L3f
        L3a:
            r1 = move-exception
            r4.abandonChanges()     // Catch: java.lang.Throwable -> L38
            throw r1     // Catch: java.lang.Throwable -> L38
        L3f:
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void composeContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7) {
            r6 = this;
            java.lang.Object r0 = r6.lock     // Catch: java.lang.Throwable -> L37
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L37
            r6.drainPendingModificationsForCompositionLocked()     // Catch: java.lang.Throwable -> L34
            androidx.compose.runtime.collection.ScopeMap r1 = r6.takeInvalidations()     // Catch: java.lang.Throwable -> L34
            androidx.compose.runtime.tooling.CompositionObserver r2 = r6.observer()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            if (r2 == 0) goto L1f
            r3 = r6
            androidx.compose.runtime.Composition r3 = (androidx.compose.runtime.Composition) r3     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            java.util.Map r4 = r1.asMap()     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            r2.onBeginComposition(r3, r4)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
        L1f:
            androidx.compose.runtime.ComposerImpl r3 = r6.composer     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            r3.composeContent$runtime_release(r1, r7)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            if (r2 == 0) goto L2e
            r7 = r6
            androidx.compose.runtime.Composition r7 = (androidx.compose.runtime.Composition) r7     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            r2.onEndComposition(r7)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L34
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            return
        L30:
            r7 = move-exception
            r6.invalidations = r1     // Catch: java.lang.Throwable -> L34
            throw r7     // Catch: java.lang.Throwable -> L34
        L34:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L37
            throw r7     // Catch: java.lang.Throwable -> L37
        L37:
            r7 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r6.abandonSet     // Catch: java.lang.Exception -> L4d
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L4d
            if (r0 != 0) goto L4c
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r0 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Exception -> L4d
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r6.abandonSet     // Catch: java.lang.Exception -> L4d
            r0.<init>(r1)     // Catch: java.lang.Exception -> L4d
            r0.dispatchAbandons()     // Catch: java.lang.Exception -> L4d
        L4c:
            throw r7     // Catch: java.lang.Exception -> L4d
        L4d:
            r7 = move-exception
            r6.abandonChanges()
            throw r7
    }

    public final int composerStacksSizes$runtime_release() {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            int r0 = r0.stacksSize$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public void deactivate() {
            r7 = this;
            java.lang.Object r0 = r7.lock
            monitor-enter(r0)
            androidx.compose.runtime.SlotTable r1 = r7.slotTable     // Catch: java.lang.Throwable -> L84
            int r1 = r1.getGroupsSize()     // Catch: java.lang.Throwable -> L84
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r3
        L10:
            if (r1 != 0) goto L1c
            java.util.Set<androidx.compose.runtime.RememberObserver> r4 = r7.abandonSet     // Catch: java.lang.Throwable -> L84
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L84
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L84
            if (r4 != 0) goto L5b
        L1c:
            java.lang.String r4 = "Compose:deactivate"
            androidx.compose.runtime.Trace r5 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L84
            java.lang.Object r4 = r5.beginSection(r4)     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r5 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L7d
            java.util.Set<androidx.compose.runtime.RememberObserver> r6 = r7.abandonSet     // Catch: java.lang.Throwable -> L7d
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L51
            androidx.compose.runtime.Applier<?> r1 = r7.applier     // Catch: java.lang.Throwable -> L7d
            r1.onBeginChanges()     // Catch: java.lang.Throwable -> L7d
            androidx.compose.runtime.SlotTable r1 = r7.slotTable     // Catch: java.lang.Throwable -> L7d
            androidx.compose.runtime.SlotWriter r1 = r1.openWriter()     // Catch: java.lang.Throwable -> L7d
            r6 = r5
            androidx.compose.runtime.RememberManager r6 = (androidx.compose.runtime.RememberManager) r6     // Catch: java.lang.Throwable -> L4c
            androidx.compose.runtime.ComposerKt.deactivateCurrentGroup(r1, r6)     // Catch: java.lang.Throwable -> L4c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4c
            r1.close(r2)     // Catch: java.lang.Throwable -> L7d
            androidx.compose.runtime.Applier<?> r1 = r7.applier     // Catch: java.lang.Throwable -> L7d
            r1.onEndChanges()     // Catch: java.lang.Throwable -> L7d
            r5.dispatchRememberObservers()     // Catch: java.lang.Throwable -> L7d
            goto L51
        L4c:
            r2 = move-exception
            r1.close(r3)     // Catch: java.lang.Throwable -> L7d
            throw r2     // Catch: java.lang.Throwable -> L7d
        L51:
            r5.dispatchAbandons()     // Catch: java.lang.Throwable -> L7d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7d
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L84
            r1.endSection(r4)     // Catch: java.lang.Throwable -> L84
        L5b:
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r1 = r7.observations     // Catch: java.lang.Throwable -> L84
            r1.clear()     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r1 = r7.derivedStates     // Catch: java.lang.Throwable -> L84
            r1.clear()     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r1 = r7.invalidations     // Catch: java.lang.Throwable -> L84
            r1.clear()     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.changelist.ChangeList r1 = r7.changes     // Catch: java.lang.Throwable -> L84
            r1.clear()     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.changelist.ChangeList r1 = r7.lateChanges     // Catch: java.lang.Throwable -> L84
            r1.clear()     // Catch: java.lang.Throwable -> L84
            androidx.compose.runtime.ComposerImpl r1 = r7.composer     // Catch: java.lang.Throwable -> L84
            r1.deactivate$runtime_release()     // Catch: java.lang.Throwable -> L84
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L84
            monitor-exit(r0)
            return
        L7d:
            r1 = move-exception
            androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE     // Catch: java.lang.Throwable -> L84
            r2.endSection(r4)     // Catch: java.lang.Throwable -> L84
            throw r1     // Catch: java.lang.Throwable -> L84
        L84:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public <R> R delegateInvalidations(androidx.compose.runtime.ControlledComposition r2, int r3, kotlin.jvm.functions.Function0<? extends R> r4) {
            r1 = this;
            if (r2 == 0) goto L21
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L21
            if (r3 < 0) goto L21
            androidx.compose.runtime.CompositionImpl r2 = (androidx.compose.runtime.CompositionImpl) r2
            r1.invalidationDelegate = r2
            r1.invalidationDelegateGroup = r3
            r2 = 0
            r3 = 0
            java.lang.Object r4 = r4.invoke()     // Catch: java.lang.Throwable -> L1b
            r1.invalidationDelegate = r3
            r1.invalidationDelegateGroup = r2
            goto L25
        L1b:
            r4 = move-exception
            r1.invalidationDelegate = r3
            r1.invalidationDelegateGroup = r2
            throw r4
        L21:
            java.lang.Object r4 = r4.invoke()
        L25:
            return r4
    }

    @Override // androidx.compose.runtime.Composition
    public void dispose() {
            r6 = this;
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            androidx.compose.runtime.ComposerImpl r1 = r6.composer     // Catch: java.lang.Throwable -> L88
            boolean r1 = r1.isComposing$runtime_release()     // Catch: java.lang.Throwable -> L88
            if (r1 == 0) goto L10
            java.lang.String r1 = "Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block."
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r1)     // Catch: java.lang.Throwable -> L88
        L10:
            boolean r1 = r6.disposed     // Catch: java.lang.Throwable -> L88
            if (r1 != 0) goto L7c
            r1 = 1
            r6.disposed = r1     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.ComposableSingletons$CompositionKt r2 = androidx.compose.runtime.ComposableSingletons$CompositionKt.INSTANCE     // Catch: java.lang.Throwable -> L88
            kotlin.jvm.functions.Function2 r2 = r2.m3298getLambda2$runtime_release()     // Catch: java.lang.Throwable -> L88
            r6.composable = r2     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.ComposerImpl r2 = r6.composer     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.changelist.ChangeList r2 = r2.getDeferredChanges$runtime_release()     // Catch: java.lang.Throwable -> L88
            if (r2 == 0) goto L2a
            r6.applyChangesInLocked(r2)     // Catch: java.lang.Throwable -> L88
        L2a:
            androidx.compose.runtime.SlotTable r2 = r6.slotTable     // Catch: java.lang.Throwable -> L88
            int r2 = r2.getGroupsSize()     // Catch: java.lang.Throwable -> L88
            r3 = 0
            if (r2 <= 0) goto L35
            r2 = r1
            goto L36
        L35:
            r2 = r3
        L36:
            if (r2 != 0) goto L42
            java.util.Set<androidx.compose.runtime.RememberObserver> r4 = r6.abandonSet     // Catch: java.lang.Throwable -> L88
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L88
            boolean r4 = r4.isEmpty()     // Catch: java.lang.Throwable -> L88
            if (r4 != 0) goto L77
        L42:
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r4 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Throwable -> L88
            java.util.Set<androidx.compose.runtime.RememberObserver> r5 = r6.abandonSet     // Catch: java.lang.Throwable -> L88
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L88
            if (r2 == 0) goto L74
            androidx.compose.runtime.Applier<?> r2 = r6.applier     // Catch: java.lang.Throwable -> L88
            r2.onBeginChanges()     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.SlotTable r2 = r6.slotTable     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.SlotWriter r2 = r2.openWriter()     // Catch: java.lang.Throwable -> L88
            r5 = r4
            androidx.compose.runtime.RememberManager r5 = (androidx.compose.runtime.RememberManager) r5     // Catch: java.lang.Throwable -> L6f
            androidx.compose.runtime.ComposerKt.removeCurrentGroup(r2, r5)     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            r2.close(r1)     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.Applier<?> r1 = r6.applier     // Catch: java.lang.Throwable -> L88
            r1.clear()     // Catch: java.lang.Throwable -> L88
            androidx.compose.runtime.Applier<?> r1 = r6.applier     // Catch: java.lang.Throwable -> L88
            r1.onEndChanges()     // Catch: java.lang.Throwable -> L88
            r4.dispatchRememberObservers()     // Catch: java.lang.Throwable -> L88
            goto L74
        L6f:
            r1 = move-exception
            r2.close(r3)     // Catch: java.lang.Throwable -> L88
            throw r1     // Catch: java.lang.Throwable -> L88
        L74:
            r4.dispatchAbandons()     // Catch: java.lang.Throwable -> L88
        L77:
            androidx.compose.runtime.ComposerImpl r1 = r6.composer     // Catch: java.lang.Throwable -> L88
            r1.dispose$runtime_release()     // Catch: java.lang.Throwable -> L88
        L7c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L88
            monitor-exit(r0)
            androidx.compose.runtime.CompositionContext r0 = r6.parent
            r1 = r6
            androidx.compose.runtime.ControlledComposition r1 = (androidx.compose.runtime.ControlledComposition) r1
            r0.unregisterComposition$runtime_release(r1)
            return
        L88:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void disposeUnusedMovableContent(androidx.compose.runtime.MovableContentState r3) {
            r2 = this;
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r0 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r2.abandonSet
            r0.<init>(r1)
            androidx.compose.runtime.SlotTable r3 = r3.getSlotTable$runtime_release()
            androidx.compose.runtime.SlotWriter r3 = r3.openWriter()
            r1 = r0
            androidx.compose.runtime.RememberManager r1 = (androidx.compose.runtime.RememberManager) r1     // Catch: java.lang.Throwable -> L1f
            androidx.compose.runtime.ComposerKt.removeCurrentGroup(r3, r1)     // Catch: java.lang.Throwable -> L1f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            r1 = 1
            r3.close(r1)
            r0.dispatchRememberObservers()
            return
        L1f:
            r0 = move-exception
            r1 = 0
            r3.close(r1)
            throw r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getComposable() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r0 = r1.composable
            return r0
    }

    @Override // androidx.compose.runtime.CompositionServices
    public <T> T getCompositionService(androidx.compose.runtime.CompositionServiceKey<T> r2) {
            r1 = this;
            androidx.compose.runtime.CompositionServiceKey r0 = androidx.compose.runtime.CompositionKt.getCompositionImplServiceKey()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r2 == 0) goto Le
            r2 = r1
            java.lang.Object r2 = (java.lang.Object) r2
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    public final java.util.List<androidx.compose.runtime.RecomposeScopeImpl> getConditionalScopes$runtime_release() {
            r1 = this;
            androidx.collection.MutableScatterSet<androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.conditionallyInvalidatedScopes
            java.util.Set r0 = r0.asSet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            return r0
    }

    public final java.util.Set<java.lang.Object> getDerivedStateDependencies$runtime_release() {
            r1 = this;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r0 = r1.derivedStates
            androidx.collection.MutableScatterMap r0 = r0.getMap()
            java.util.Map r0 = r0.asMap()
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // androidx.compose.runtime.Composition
    public boolean getHasInvalidations() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r1 = r2.invalidations     // Catch: java.lang.Throwable -> L10
            int r1 = r1.getSize()     // Catch: java.lang.Throwable -> L10
            if (r1 <= 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            monitor-exit(r0)
            return r1
        L10:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public boolean getHasPendingChanges() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            androidx.compose.runtime.ComposerImpl r1 = r2.composer     // Catch: java.lang.Throwable -> Lb
            boolean r1 = r1.getHasPendingChanges$runtime_release()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final java.util.Set<java.lang.Object> getObservedObjects$runtime_release() {
            r1 = this;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.observations
            androidx.collection.MutableScatterMap r0 = r0.getMap()
            java.util.Map r0 = r0.asMap()
            java.util.Set r0 = r0.keySet()
            return r0
    }

    public final androidx.compose.runtime.CompositionObserverHolder getObserverHolder$runtime_release() {
            r1 = this;
            androidx.compose.runtime.CompositionObserverHolder r0 = r1.observerHolder
            return r0
    }

    public final boolean getPendingInvalidScopes$runtime_release() {
            r1 = this;
            boolean r0 = r1.pendingInvalidScopes
            return r0
    }

    public final kotlin.coroutines.CoroutineContext getRecomposeContext() {
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1._recomposeContext
            if (r0 != 0) goto La
            androidx.compose.runtime.CompositionContext r0 = r1.parent
            kotlin.coroutines.CoroutineContext r0 = r0.getRecomposeCoroutineContext$runtime_release()
        La:
            return r0
    }

    public final androidx.compose.runtime.SlotTable getSlotTable$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.slotTable
            return r0
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void insertMovableContent(java.util.List<kotlin.Pair<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentStateReference>> r5) {
            r4 = this;
            int r0 = r5.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L22
            java.lang.Object r3 = r5.get(r2)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.getFirst()
            androidx.compose.runtime.MovableContentStateReference r3 = (androidx.compose.runtime.MovableContentStateReference) r3
            androidx.compose.runtime.ControlledComposition r3 = r3.getComposition$runtime_release()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r2 = r2 + 1
            goto L6
        L22:
            r1 = 1
        L23:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r1)
            androidx.compose.runtime.ComposerImpl r0 = r4.composer     // Catch: java.lang.Throwable -> L2e
            r0.insertMovableContentReferences(r5)     // Catch: java.lang.Throwable -> L2e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2e
            return
        L2e:
            r5 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r4.abandonSet     // Catch: java.lang.Exception -> L44
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Exception -> L44
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> L44
            if (r0 != 0) goto L43
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r0 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Exception -> L44
            java.util.Set<androidx.compose.runtime.RememberObserver> r1 = r4.abandonSet     // Catch: java.lang.Exception -> L44
            r0.<init>(r1)     // Catch: java.lang.Exception -> L44
            r0.dispatchAbandons()     // Catch: java.lang.Exception -> L44
        L43:
            throw r5     // Catch: java.lang.Exception -> L44
        L44:
            r5 = move-exception
            r4.abandonChanges()
            throw r5
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public androidx.compose.runtime.InvalidationResult invalidate(androidx.compose.runtime.RecomposeScopeImpl r4, java.lang.Object r5) {
            r3 = this;
            boolean r0 = r4.getDefaultsInScope()
            r1 = 1
            if (r0 == 0) goto La
            r4.setDefaultsInvalid(r1)
        La:
            androidx.compose.runtime.Anchor r0 = r4.getAnchor()
            if (r0 == 0) goto L44
            boolean r2 = r0.getValid()
            if (r2 != 0) goto L17
            goto L44
        L17:
            androidx.compose.runtime.SlotTable r2 = r3.slotTable
            boolean r2 = r2.ownsAnchor(r0)
            if (r2 != 0) goto L36
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            androidx.compose.runtime.CompositionImpl r2 = r3.invalidationDelegate     // Catch: java.lang.Throwable -> L33
            monitor-exit(r0)
            if (r2 == 0) goto L30
            boolean r4 = r2.tryImminentInvalidation(r4, r5)
            if (r4 != r1) goto L30
            androidx.compose.runtime.InvalidationResult r4 = androidx.compose.runtime.InvalidationResult.IMMINENT
            return r4
        L30:
            androidx.compose.runtime.InvalidationResult r4 = androidx.compose.runtime.InvalidationResult.IGNORED
            return r4
        L33:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L36:
            boolean r1 = r4.getCanRecompose()
            if (r1 != 0) goto L3f
            androidx.compose.runtime.InvalidationResult r4 = androidx.compose.runtime.InvalidationResult.IGNORED
            return r4
        L3f:
            androidx.compose.runtime.InvalidationResult r4 = r3.invalidateChecked(r4, r0, r5)
            return r4
        L44:
            androidx.compose.runtime.InvalidationResult r4 = androidx.compose.runtime.InvalidationResult.IGNORED
            return r4
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void invalidateAll() {
            r6 = this;
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            androidx.compose.runtime.SlotTable r1 = r6.slotTable     // Catch: java.lang.Throwable -> L23
            java.lang.Object[] r1 = r1.getSlots()     // Catch: java.lang.Throwable -> L23
            int r2 = r1.length     // Catch: java.lang.Throwable -> L23
            r3 = 0
        Lb:
            if (r3 >= r2) goto L1f
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L23
            boolean r5 = r4 instanceof androidx.compose.runtime.RecomposeScopeImpl     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto L16
            androidx.compose.runtime.RecomposeScopeImpl r4 = (androidx.compose.runtime.RecomposeScopeImpl) r4     // Catch: java.lang.Throwable -> L23
            goto L17
        L16:
            r4 = 0
        L17:
            if (r4 == 0) goto L1c
            r4.invalidate()     // Catch: java.lang.Throwable -> L23
        L1c:
            int r3 = r3 + 1
            goto Lb
        L1f:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            return
        L23:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void invalidateGroupsWithKey(int r5) {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            androidx.compose.runtime.SlotTable r1 = r4.slotTable     // Catch: java.lang.Throwable -> L37
            java.util.List r5 = r1.invalidateGroupsWithKey$runtime_release(r5)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r0)
            if (r5 == 0) goto L26
            int r0 = r5.size()
            r1 = 0
        L11:
            if (r1 >= r0) goto L36
            java.lang.Object r2 = r5.get(r1)
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            r3 = 0
            androidx.compose.runtime.InvalidationResult r2 = r2.invalidateForResult(r3)
            androidx.compose.runtime.InvalidationResult r3 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r2 != r3) goto L23
            goto L26
        L23:
            int r1 = r1 + 1
            goto L11
        L26:
            androidx.compose.runtime.ComposerImpl r5 = r4.composer
            boolean r5 = r5.forceRecomposeScopes$runtime_release()
            if (r5 == 0) goto L36
            androidx.compose.runtime.CompositionContext r5 = r4.parent
            r0 = r4
            androidx.compose.runtime.ControlledComposition r0 = (androidx.compose.runtime.ControlledComposition) r0
            r5.invalidate$runtime_release(r0)
        L36:
            return
        L37:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public boolean isComposing() {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            boolean r0 = r0.isComposing$runtime_release()
            return r0
    }

    @Override // androidx.compose.runtime.Composition
    public boolean isDisposed() {
            r1 = this;
            boolean r0 = r1.disposed
            return r0
    }

    public final boolean isRoot() {
            r1 = this;
            boolean r0 = r1.isRoot
            return r0
    }

    public final androidx.compose.runtime.tooling.CompositionObserverHandle observe$runtime_release(androidx.compose.runtime.tooling.CompositionObserver r4) {
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            androidx.compose.runtime.CompositionObserverHolder r1 = r3.observerHolder     // Catch: java.lang.Throwable -> L19
            r1.setObserver(r4)     // Catch: java.lang.Throwable -> L19
            androidx.compose.runtime.CompositionObserverHolder r1 = r3.observerHolder     // Catch: java.lang.Throwable -> L19
            r2 = 1
            r1.setRoot(r2)     // Catch: java.lang.Throwable -> L19
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)
            androidx.compose.runtime.CompositionImpl$observe$2 r0 = new androidx.compose.runtime.CompositionImpl$observe$2
            r0.<init>(r3, r4)
            androidx.compose.runtime.tooling.CompositionObserverHandle r0 = (androidx.compose.runtime.tooling.CompositionObserverHandle) r0
            return r0
        L19:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public boolean observesAnyOf(java.util.Set<? extends java.lang.Object> r15) {
            r14 = this;
            boolean r0 = r15 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            androidx.compose.runtime.collection.ScatterSetWrapper r15 = (androidx.compose.runtime.collection.ScatterSetWrapper) r15
            androidx.collection.ScatterSet r15 = r15.getSet$runtime_release()
            java.lang.Object[] r0 = r15.elements
            long[] r15 = r15.metadata
            int r3 = r15.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L7d
            r4 = r1
        L16:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L30:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r11 = r14.observations
            boolean r11 = r11.contains(r10)
            if (r11 != 0) goto L50
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r11 = r14.derivedStates
            boolean r10 = r11.contains(r10)
            if (r10 == 0) goto L51
        L50:
            return r2
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L55:
            if (r7 != r8) goto L7d
        L57:
            if (r4 == r3) goto L7d
            int r4 = r4 + 1
            goto L16
        L5c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L62:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r15.next()
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r3 = r14.observations
            boolean r3 = r3.contains(r0)
            if (r3 != 0) goto L7c
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r3 = r14.derivedStates
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L62
        L7c:
            return r2
        L7d:
            return r1
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void prepareCompose(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            r0.prepareCompose$runtime_release(r2)
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public boolean recompose() {
            r6 = this;
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            r6.drainPendingModificationsForCompositionLocked()     // Catch: java.lang.Throwable -> L53
            androidx.compose.runtime.collection.ScopeMap r1 = r6.takeInvalidations()     // Catch: java.lang.Throwable -> L38
            androidx.compose.runtime.tooling.CompositionObserver r2 = r6.observer()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            if (r2 == 0) goto L1f
            r3 = r6
            androidx.compose.runtime.Composition r3 = (androidx.compose.runtime.Composition) r3     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            java.util.Map r4 = r1.asMap()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.Map<androidx.compose.runtime.RecomposeScope, kotlin.collections.Set<kotlin.Any>?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            r2.onBeginComposition(r3, r4)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
        L1f:
            androidx.compose.runtime.ComposerImpl r3 = r6.composer     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            boolean r3 = r3.recompose$runtime_release(r1)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            if (r3 != 0) goto L2a
            r6.drainPendingModificationsLocked()     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
        L2a:
            if (r2 == 0) goto L32
            r4 = r6
            androidx.compose.runtime.Composition r4 = (androidx.compose.runtime.Composition) r4     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
            r2.onEndComposition(r4)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L38
        L32:
            monitor-exit(r0)
            return r3
        L34:
            r2 = move-exception
            r6.invalidations = r1     // Catch: java.lang.Throwable -> L38
            throw r2     // Catch: java.lang.Throwable -> L38
        L38:
            r1 = move-exception
            java.util.Set<androidx.compose.runtime.RememberObserver> r2 = r6.abandonSet     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            if (r2 != 0) goto L4d
            androidx.compose.runtime.CompositionImpl$RememberEventDispatcher r2 = new androidx.compose.runtime.CompositionImpl$RememberEventDispatcher     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            java.util.Set<androidx.compose.runtime.RememberObserver> r3 = r6.abandonSet     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            r2.<init>(r3)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            r2.dispatchAbandons()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
        L4d:
            throw r1     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
        L4e:
            r1 = move-exception
            r6.abandonChanges()     // Catch: java.lang.Throwable -> L53
            throw r1     // Catch: java.lang.Throwable -> L53
        L53:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public void recomposeScopeReleased(androidx.compose.runtime.RecomposeScopeImpl r1) {
            r0 = this;
            r1 = 1
            r0.pendingInvalidScopes = r1
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void recordModificationsOf(java.util.Set<? extends java.lang.Object> r5) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r4.pendingModifications
            java.lang.Object r0 = r0.get()
            r1 = 1
            if (r0 != 0) goto Lb
            r2 = r1
            goto L13
        Lb:
            java.lang.Object r2 = androidx.compose.runtime.CompositionKt.access$getPendingApplyNoModifications$p()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
        L13:
            if (r2 == 0) goto L17
            r2 = r5
            goto L34
        L17:
            boolean r2 = r0 instanceof java.util.Set
            if (r2 == 0) goto L24
            r2 = 2
            java.util.Set[] r2 = new java.util.Set[r2]
            r3 = 0
            r2[r3] = r0
            r2[r1] = r5
            goto L34
        L24:
            boolean r1 = r0 instanceof java.lang.Object[]
            if (r1 == 0) goto L4c
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r1 = r0
            java.util.Set[] r1 = (java.util.Set[]) r1
            java.lang.Object[] r2 = kotlin.collections.ArraysKt.plus(r1, r5)
        L34:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r4.pendingModifications
            boolean r1 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r1, r0, r2)
            if (r1 == 0) goto L0
            if (r0 != 0) goto L4b
            java.lang.Object r5 = r4.lock
            monitor-enter(r5)
            r4.drainPendingModificationsLocked()     // Catch: java.lang.Throwable -> L48
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            monitor-exit(r5)
            goto L4b
        L48:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L4b:
            return
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "corrupt pendingModifications: "
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r1 = r4.pendingModifications
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    @Override // androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.RecomposeScopeOwner
    public void recordReadOf(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            boolean r2 = r20.getAreChildrenComposing()
            if (r2 != 0) goto Lbc
            androidx.compose.runtime.ComposerImpl r2 = r0.composer
            androidx.compose.runtime.RecomposeScopeImpl r2 = r2.getCurrentRecomposeScope$runtime_release()
            if (r2 == 0) goto Lbc
            r3 = 1
            r2.setUsed(r3)
            boolean r4 = r2.recordRead(r1)
            if (r4 != 0) goto Lbc
            boolean r4 = r1 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
            if (r4 == 0) goto L2c
            r4 = r1
            androidx.compose.runtime.snapshots.StateObjectImpl r4 = (androidx.compose.runtime.snapshots.StateObjectImpl) r4
            androidx.compose.runtime.snapshots.ReaderKind$Companion r5 = androidx.compose.runtime.snapshots.ReaderKind.Companion
            int r5 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r3)
            r4.m3444recordReadInh_f27i8$runtime_release(r5)
        L2c:
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r4 = r0.observations
            r4.add(r1, r2)
            boolean r4 = r1 instanceof androidx.compose.runtime.DerivedState
            if (r4 == 0) goto Lbc
            r4 = r1
            androidx.compose.runtime.DerivedState r4 = (androidx.compose.runtime.DerivedState) r4
            androidx.compose.runtime.DerivedState$Record r5 = r4.getCurrentRecord()
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r6 = r0.derivedStates
            r6.removeScope(r1)
            androidx.collection.ObjectIntMap r6 = r5.getDependencies()
            java.lang.Object[] r7 = r6.keys
            long[] r6 = r6.metadata
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto Lb5
            r10 = 0
        L4f:
            r11 = r6[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto Lac
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L69:
            if (r15 >= r13) goto La6
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L9c
            int r16 = r10 << 3
            int r16 = r16 + r15
            r16 = r7[r16]
            r9 = r16
            androidx.compose.runtime.snapshots.StateObject r9 = (androidx.compose.runtime.snapshots.StateObject) r9
            boolean r14 = r9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
            if (r14 == 0) goto L92
            r14 = r9
            androidx.compose.runtime.snapshots.StateObjectImpl r14 = (androidx.compose.runtime.snapshots.StateObjectImpl) r14
            androidx.compose.runtime.snapshots.ReaderKind$Companion r18 = androidx.compose.runtime.snapshots.ReaderKind.Companion
            r18 = r6
            int r6 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r3)
            r14.m3444recordReadInh_f27i8$runtime_release(r6)
            goto L94
        L92:
            r18 = r6
        L94:
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r6 = r0.derivedStates
            r6.add(r9, r1)
            r6 = 8
            goto L9f
        L9c:
            r18 = r6
            r6 = r14
        L9f:
            long r11 = r11 >> r6
            int r15 = r15 + 1
            r14 = r6
            r6 = r18
            goto L69
        La6:
            r18 = r6
            r6 = r14
            if (r13 != r6) goto Lb5
            goto Lae
        Lac:
            r18 = r6
        Lae:
            if (r10 == r8) goto Lb5
            int r10 = r10 + 1
            r6 = r18
            goto L4f
        Lb5:
            java.lang.Object r1 = r5.getCurrentValue()
            r2.recordDerivedStateValue(r4, r1)
        Lbc:
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void recordWriteOf(java.lang.Object r15) {
            r14 = this;
            java.lang.Object r0 = r14.lock
            monitor-enter(r0)
            r14.invalidateScopeOfLocked(r15)     // Catch: java.lang.Throwable -> L68
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r1 = r14.derivedStates     // Catch: java.lang.Throwable -> L68
            androidx.collection.MutableScatterMap r1 = r1.getMap()     // Catch: java.lang.Throwable -> L68
            java.lang.Object r15 = r1.get(r15)     // Catch: java.lang.Throwable -> L68
            if (r15 == 0) goto L64
            boolean r1 = r15 instanceof androidx.collection.MutableScatterSet     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5f
            androidx.collection.MutableScatterSet r15 = (androidx.collection.MutableScatterSet) r15     // Catch: java.lang.Throwable -> L68
            androidx.collection.ScatterSet r15 = (androidx.collection.ScatterSet) r15     // Catch: java.lang.Throwable -> L68
            java.lang.Object[] r1 = r15.elements     // Catch: java.lang.Throwable -> L68
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L68
            int r2 = r15.length     // Catch: java.lang.Throwable -> L68
            int r2 = r2 + (-2)
            if (r2 < 0) goto L64
            r3 = 0
            r4 = r3
        L25:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L68
            long r7 = ~r5     // Catch: java.lang.Throwable -> L68
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5a
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L68
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L3f:
            if (r9 >= r7) goto L58
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L54
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L68
            androidx.compose.runtime.DerivedState r10 = (androidx.compose.runtime.DerivedState) r10     // Catch: java.lang.Throwable -> L68
            r14.invalidateScopeOfLocked(r10)     // Catch: java.lang.Throwable -> L68
        L54:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L3f
        L58:
            if (r7 != r8) goto L64
        L5a:
            if (r4 == r2) goto L64
            int r4 = r4 + 1
            goto L25
        L5f:
            androidx.compose.runtime.DerivedState r15 = (androidx.compose.runtime.DerivedState) r15     // Catch: java.lang.Throwable -> L68
            r14.invalidateScopeOfLocked(r15)     // Catch: java.lang.Throwable -> L68
        L64:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L68
            monitor-exit(r0)
            return
        L68:
            r15 = move-exception
            monitor-exit(r0)
            throw r15
    }

    public final void removeDerivedStateObservation$runtime_release(androidx.compose.runtime.DerivedState<?> r2) {
            r1 = this;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.observations
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto Ld
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r0 = r1.derivedStates
            r0.removeScope(r2)
        Ld:
            return
    }

    public final void removeObservation$runtime_release(java.lang.Object r2, androidx.compose.runtime.RecomposeScopeImpl r3) {
            r1 = this;
            androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.observations
            r0.remove(r2, r3)
            return
    }

    public final void setComposable(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1) {
            r0 = this;
            r0.composable = r1
            return
    }

    @Override // androidx.compose.runtime.Composition
    public void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1) {
            r0 = this;
            r0.composeInitial(r1)
            return
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public void setContentWithReuse(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.ComposerImpl r0 = r1.composer
            r0.startReuseFromRoot()
            r1.composeInitial(r2)
            androidx.compose.runtime.ComposerImpl r2 = r1.composer
            r2.endReuseFromRoot()
            return
    }

    public final void setPendingInvalidScopes$runtime_release(boolean r1) {
            r0 = this;
            r0.pendingInvalidScopes = r1
            return
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public void verifyConsistent() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            boolean r1 = r2.isComposing()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L18
            androidx.compose.runtime.ComposerImpl r1 = r2.composer     // Catch: java.lang.Throwable -> L1c
            r1.verifyConsistent$runtime_release()     // Catch: java.lang.Throwable -> L1c
            androidx.compose.runtime.SlotTable r1 = r2.slotTable     // Catch: java.lang.Throwable -> L1c
            r1.verifyWellFormed()     // Catch: java.lang.Throwable -> L1c
            androidx.compose.runtime.SlotTable r1 = r2.slotTable     // Catch: java.lang.Throwable -> L1c
            r2.validateRecomposeScopeAnchors(r1)     // Catch: java.lang.Throwable -> L1c
        L18:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L1c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
