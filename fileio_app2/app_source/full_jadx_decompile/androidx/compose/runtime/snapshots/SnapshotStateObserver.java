package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotStateObserver.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0001\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u00017B.\u0012'\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0001J)\u0010!\u001a\u00020\u00052!\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00150\u0003J\b\u0010#\u001a\u00020\u0015H\u0002J&\u0010$\u001a\u00020\u0011\"\b\b\u0000\u0010%*\u00020\u00012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u0003H\u0002J\u001d\u0010'\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00050\u0003H\u0082\bJ\u001e\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010+\u001a\u00020\rH\u0007J?\u0010,\u001a\u00020\u0005\"\b\b\u0000\u0010%*\u00020\u00012\u0006\u0010 \u001a\u0002H%2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u0002H%\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0002J\u001d\u00100\u001a\u00020\u00052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u0003H\u0082\bJ\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0005H\u0002J\u0006\u00104\u001a\u00020\u0005J\u0006\u00105\u001a\u00020\u0005J\u0016\u00106\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007R&\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "", "onChangedExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "(Lkotlin/jvm/functions/Function1;)V", "applyObserver", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/Snapshot;", "applyUnsubscribe", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "currentMap", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "currentMapThreadId", "", "isPaused", "", "observedScopeMaps", "Landroidx/compose/runtime/collection/MutableVector;", "pendingChanges", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "readObserver", "sendingNotifications", "addChanges", "set", "clear", "scope", "clearIf", "predicate", "drainChanges", "ensureMap", "T", "onChanged", "forEachScopeMap", "block", "notifyChanges", "changes", "snapshot", "observeReads", "onValueChangedForScope", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "removeChanges", "removeScopeMapIf", "report", "", "sendNotifications", "start", "stop", "withNoObservations", "ObservedScopeMap", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotStateObserver {
    public static final int $stable = 8;
    private final kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit> applyObserver;
    private androidx.compose.runtime.snapshots.ObserverHandle applyUnsubscribe;
    private androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap currentMap;
    private long currentMapThreadId;
    private boolean isPaused;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap> observedScopeMaps;
    private final kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> onChangedExecutor;
    private final java.util.concurrent.atomic.AtomicReference<java.lang.Object> pendingChanges;
    private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> readObserver;
    private boolean sendingNotifications;

    /* compiled from: SnapshotStateObserver.kt */
    @kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u001f\u001a\u00020\u0004J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001H\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0004J0\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040)J\u0014\u0010*\u001a\u00020$2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0001J.\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0002J\u0018\u00100\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u0001H\u0002J)\u00101\u001a\u00020\u00042!\u00102\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020$0\u0003J\u0012\u00105\u001a\u00020\u00042\n\u00106\u001a\u0006\u0012\u0002\b\u00030\rR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u0017\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0018j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "onChanged", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "currentScope", "currentScopeReads", "Landroidx/collection/MutableObjectIntMap;", "currentToken", "", "dependencyToDerivedStates", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "deriveStateScopeCount", "derivedStateObserver", "Landroidx/compose/runtime/DerivedStateObserver;", "getDerivedStateObserver", "()Landroidx/compose/runtime/DerivedStateObserver;", "invalidated", "Landroidx/collection/MutableScatterSet;", "getOnChanged", "()Lkotlin/jvm/functions/Function1;", "recordedDerivedStateValues", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "scopeToValues", "Landroidx/collection/MutableScatterMap;", "statesToReread", "Landroidx/compose/runtime/collection/MutableVector;", "valueToScopes", "clear", "clearObsoleteStateReads", "scope", "clearScopeObservations", "hasScopeObservations", "", "notifyInvalidatedScopes", "observe", "readObserver", "block", "Lkotlin/Function0;", "recordInvalidation", "changes", "", "recordRead", "value", "recordedValues", "removeObservation", "removeScopeIf", "predicate", "Lkotlin/ParameterName;", "name", "rereadDerivedState", "derivedState", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class ObservedScopeMap {
        private java.lang.Object currentScope;
        private androidx.collection.MutableObjectIntMap<java.lang.Object> currentScopeReads;
        private int currentToken;
        private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> dependencyToDerivedStates;
        private int deriveStateScopeCount;
        private final androidx.compose.runtime.DerivedStateObserver derivedStateObserver;
        private final androidx.collection.MutableScatterSet<java.lang.Object> invalidated;
        private final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> onChanged;
        private final java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> recordedDerivedStateValues;
        private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> scopeToValues;
        private final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> statesToReread;
        private final androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> valueToScopes;

        public ObservedScopeMap(kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4) {
                r3 = this;
                r3.<init>()
                r3.onChanged = r4
                r4 = -1
                r3.currentToken = r4
                androidx.compose.runtime.collection.ScopeMap r4 = new androidx.compose.runtime.collection.ScopeMap
                r4.<init>()
                r3.valueToScopes = r4
                androidx.collection.MutableScatterMap r4 = new androidx.collection.MutableScatterMap
                r0 = 0
                r1 = 1
                r2 = 0
                r4.<init>(r0, r1, r2)
                r3.scopeToValues = r4
                androidx.collection.MutableScatterSet r4 = new androidx.collection.MutableScatterSet
                r4.<init>(r0, r1, r2)
                r3.invalidated = r4
                androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
                r1 = 16
                androidx.compose.runtime.DerivedState[] r1 = new androidx.compose.runtime.DerivedState[r1]
                r4.<init>(r1, r0)
                r3.statesToReread = r4
                androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1 r4 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1
                r4.<init>(r3)
                androidx.compose.runtime.DerivedStateObserver r4 = (androidx.compose.runtime.DerivedStateObserver) r4
                r3.derivedStateObserver = r4
                androidx.compose.runtime.collection.ScopeMap r4 = new androidx.compose.runtime.collection.ScopeMap
                r4.<init>()
                r3.dependencyToDerivedStates = r4
                java.util.HashMap r4 = new java.util.HashMap
                r4.<init>()
                r3.recordedDerivedStateValues = r4
                return
        }

        public static final /* synthetic */ int access$getDeriveStateScopeCount$p(androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap r0) {
                int r0 = r0.deriveStateScopeCount
                return r0
        }

        public static final /* synthetic */ void access$setDeriveStateScopeCount$p(androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap r0, int r1) {
                r0.deriveStateScopeCount = r1
                return
        }

        private final void clearObsoleteStateReads(java.lang.Object r17) {
                r16 = this;
                r0 = r16
                int r1 = r0.currentToken
                androidx.collection.MutableObjectIntMap<java.lang.Object> r2 = r0.currentScopeReads
                if (r2 == 0) goto L68
                r3 = r2
                androidx.collection.ObjectIntMap r3 = (androidx.collection.ObjectIntMap) r3
                long[] r3 = r3.metadata
                int r4 = r3.length
                int r4 = r4 + (-2)
                if (r4 < 0) goto L68
                r5 = 0
                r6 = r5
            L14:
                r7 = r3[r6]
                long r9 = ~r7
                r11 = 7
                long r9 = r9 << r11
                long r9 = r9 & r7
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r9 = r9 & r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto L61
                int r9 = r6 - r4
                int r9 = ~r9
                int r9 = r9 >>> 31
                r10 = 8
                int r9 = 8 - r9
                r11 = r5
            L2e:
                if (r11 >= r9) goto L5c
                r12 = 255(0xff, double:1.26E-321)
                long r12 = r12 & r7
                r14 = 128(0x80, double:6.3E-322)
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 >= 0) goto L56
                int r12 = r6 << 3
                int r12 = r12 + r11
                java.lang.Object[] r13 = r2.keys
                r13 = r13[r12]
                int[] r14 = r2.values
                r14 = r14[r12]
                if (r14 == r1) goto L48
                r14 = 1
                goto L49
            L48:
                r14 = r5
            L49:
                r15 = r17
                if (r14 == 0) goto L50
                r0.removeObservation(r15, r13)
            L50:
                if (r14 == 0) goto L58
                r2.removeValueAt(r12)
                goto L58
            L56:
                r15 = r17
            L58:
                long r7 = r7 >> r10
                int r11 = r11 + 1
                goto L2e
            L5c:
                r15 = r17
                if (r9 != r10) goto L68
                goto L63
            L61:
                r15 = r17
            L63:
                if (r6 == r4) goto L68
                int r6 = r6 + 1
                goto L14
            L68:
                return
        }

        private final void recordRead(java.lang.Object r21, int r22, java.lang.Object r23, androidx.collection.MutableObjectIntMap<java.lang.Object> r24) {
                r20 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                int r3 = r0.deriveStateScopeCount
                if (r3 <= 0) goto Lb
                return
            Lb:
                r3 = -1
                r4 = r24
                int r4 = r4.put(r1, r2, r3)
                boolean r5 = r1 instanceof androidx.compose.runtime.DerivedState
                r6 = 2
                if (r5 == 0) goto L95
                if (r4 == r2) goto L95
                r2 = r1
                androidx.compose.runtime.DerivedState r2 = (androidx.compose.runtime.DerivedState) r2
                androidx.compose.runtime.DerivedState$Record r2 = r2.getCurrentRecord()
                java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r5 = r0.recordedDerivedStateValues
                java.util.Map r5 = (java.util.Map) r5
                java.lang.Object r7 = r2.getCurrentValue()
                r5.put(r1, r7)
                androidx.collection.ObjectIntMap r2 = r2.getDependencies()
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r5 = r0.dependencyToDerivedStates
                r5.removeScope(r1)
                java.lang.Object[] r7 = r2.keys
                long[] r2 = r2.metadata
                int r8 = r2.length
                int r8 = r8 - r6
                if (r8 < 0) goto L93
                r10 = 0
            L3d:
                r11 = r2[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto L8d
                int r13 = r10 - r8
                int r13 = ~r13
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = 0
            L57:
                if (r15 >= r13) goto L8a
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto L83
                int r16 = r10 << 3
                int r16 = r16 + r15
                r16 = r7[r16]
                r9 = r16
                androidx.compose.runtime.snapshots.StateObject r9 = (androidx.compose.runtime.snapshots.StateObject) r9
                boolean r3 = r9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r3 == 0) goto L7d
                r3 = r9
                androidx.compose.runtime.snapshots.StateObjectImpl r3 = (androidx.compose.runtime.snapshots.StateObjectImpl) r3
                androidx.compose.runtime.snapshots.ReaderKind$Companion r17 = androidx.compose.runtime.snapshots.ReaderKind.Companion
                int r14 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r6)
                r3.m3444recordReadInh_f27i8$runtime_release(r14)
            L7d:
                r5.add(r9, r1)
                r3 = 8
                goto L84
            L83:
                r3 = r14
            L84:
                long r11 = r11 >> r3
                int r15 = r15 + 1
                r14 = r3
                r3 = -1
                goto L57
            L8a:
                r3 = r14
                if (r13 != r3) goto L93
            L8d:
                if (r10 == r8) goto L93
                int r10 = r10 + 1
                r3 = -1
                goto L3d
            L93:
                r2 = -1
                goto L96
            L95:
                r2 = r3
            L96:
                if (r4 != r2) goto Laf
                boolean r2 = r1 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r2 == 0) goto La8
                r2 = r1
                androidx.compose.runtime.snapshots.StateObjectImpl r2 = (androidx.compose.runtime.snapshots.StateObjectImpl) r2
                androidx.compose.runtime.snapshots.ReaderKind$Companion r3 = androidx.compose.runtime.snapshots.ReaderKind.Companion
                int r3 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r6)
                r2.m3444recordReadInh_f27i8$runtime_release(r3)
            La8:
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r2 = r0.valueToScopes
                r3 = r23
                r2.add(r1, r3)
            Laf:
                return
        }

        private final void removeObservation(java.lang.Object r2, java.lang.Object r3) {
                r1 = this;
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r0 = r1.valueToScopes
                r0.remove(r3, r2)
                boolean r2 = r3 instanceof androidx.compose.runtime.DerivedState
                if (r2 == 0) goto L1b
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r2 = r1.valueToScopes
                boolean r2 = r2.contains(r3)
                if (r2 != 0) goto L1b
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r2 = r1.dependencyToDerivedStates
                r2.removeScope(r3)
                java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r2 = r1.recordedDerivedStateValues
                r2.remove(r3)
            L1b:
                return
        }

        public final void clear() {
                r1 = this;
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r0 = r1.valueToScopes
                r0.clear()
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r0 = r1.scopeToValues
                r0.clear()
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r0 = r1.dependencyToDerivedStates
                r0.clear()
                java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r0 = r1.recordedDerivedStateValues
                r0.clear()
                return
        }

        public final void clearScopeObservations(java.lang.Object r18) {
                r17 = this;
                r0 = r17
                r1 = r18
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r2 = r0.scopeToValues
                java.lang.Object r2 = r2.remove(r1)
                androidx.collection.MutableObjectIntMap r2 = (androidx.collection.MutableObjectIntMap) r2
                if (r2 != 0) goto Lf
                return
            Lf:
                androidx.collection.ObjectIntMap r2 = (androidx.collection.ObjectIntMap) r2
                java.lang.Object[] r3 = r2.keys
                int[] r4 = r2.values
                long[] r2 = r2.metadata
                int r5 = r2.length
                int r5 = r5 + (-2)
                if (r5 < 0) goto L58
                r6 = 0
                r7 = r6
            L1e:
                r8 = r2[r7]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L53
                int r10 = r7 - r5
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L38:
                if (r12 >= r10) goto L51
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L4d
                int r13 = r7 << 3
                int r13 = r13 + r12
                r14 = r3[r13]
                r13 = r4[r13]
                r0.removeObservation(r1, r14)
            L4d:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L38
            L51:
                if (r10 != r11) goto L58
            L53:
                if (r7 == r5) goto L58
                int r7 = r7 + 1
                goto L1e
            L58:
                return
        }

        public final androidx.compose.runtime.DerivedStateObserver getDerivedStateObserver() {
                r1 = this;
                androidx.compose.runtime.DerivedStateObserver r0 = r1.derivedStateObserver
                return r0
        }

        public final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> getOnChanged() {
                r1 = this;
                kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r0 = r1.onChanged
                return r0
        }

        public final boolean hasScopeObservations() {
                r1 = this;
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r0 = r1.scopeToValues
                boolean r0 = r0.isNotEmpty()
                return r0
        }

        public final void notifyInvalidatedScopes() {
                r17 = this;
                r0 = r17
                androidx.collection.MutableScatterSet<java.lang.Object> r1 = r0.invalidated
                r2 = r1
                androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
                kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3 = r0.onChanged
                java.lang.Object[] r4 = r2.elements
                long[] r2 = r2.metadata
                int r5 = r2.length
                int r5 = r5 + (-2)
                if (r5 < 0) goto L4c
                r6 = 0
                r7 = r6
            L14:
                r8 = r2[r7]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L47
                int r10 = r7 - r5
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L2e:
                if (r12 >= r10) goto L45
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L41
                int r13 = r7 << 3
                int r13 = r13 + r12
                r13 = r4[r13]
                r3.invoke(r13)
            L41:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L2e
            L45:
                if (r10 != r11) goto L4c
            L47:
                if (r7 == r5) goto L4c
                int r7 = r7 + 1
                goto L14
            L4c:
                r1.clear()
                return
        }

        public final void observe(java.lang.Object r6, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
                r5 = this;
                java.lang.Object r0 = r5.currentScope
                androidx.collection.MutableObjectIntMap<java.lang.Object> r1 = r5.currentScopeReads
                int r2 = r5.currentToken
                r5.currentScope = r6
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r3 = r5.scopeToValues
                java.lang.Object r6 = r3.get(r6)
                androidx.collection.MutableObjectIntMap r6 = (androidx.collection.MutableObjectIntMap) r6
                r5.currentScopeReads = r6
                int r6 = r5.currentToken
                r3 = -1
                if (r6 != r3) goto L21
                androidx.compose.runtime.snapshots.Snapshot r6 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                int r6 = r6.getId()
                r5.currentToken = r6
            L21:
                androidx.compose.runtime.DerivedStateObserver r6 = r5.derivedStateObserver
                androidx.compose.runtime.collection.MutableVector r3 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
                r3.add(r6)     // Catch: java.lang.Throwable -> L48
                androidx.compose.runtime.snapshots.Snapshot$Companion r6 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L48
                r4 = 0
                r6.observe(r7, r4, r8)     // Catch: java.lang.Throwable -> L48
                int r6 = r3.getSize()
                int r6 = r6 + (-1)
                r3.removeAt(r6)
                java.lang.Object r6 = r5.currentScope
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                r5.clearObsoleteStateReads(r6)
                r5.currentScope = r0
                r5.currentScopeReads = r1
                r5.currentToken = r2
                return
            L48:
                r6 = move-exception
                int r7 = r3.getSize()
                int r7 = r7 + (-1)
                r3.removeAt(r7)
                throw r6
        }

        public final boolean recordInvalidation(java.util.Set<? extends java.lang.Object> r43) {
                r42 = this;
                r0 = r42
                r1 = r43
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, androidx.compose.runtime.DerivedState<?>> r2 = r0.dependencyToDerivedStates
                java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r3 = r0.recordedDerivedStateValues
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r4 = r0.valueToScopes
                androidx.collection.MutableScatterSet<java.lang.Object> r5 = r0.invalidated
                boolean r6 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
                java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
                r12 = 7
                r13 = 2
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                r18 = 0
                if (r6 == 0) goto L397
                androidx.compose.runtime.collection.ScatterSetWrapper r1 = (androidx.compose.runtime.collection.ScatterSetWrapper) r1
                androidx.collection.ScatterSet r1 = r1.getSet$runtime_release()
                java.lang.Object[] r6 = r1.elements
                long[] r1 = r1.metadata
                int r9 = r1.length
                int r9 = r9 - r13
                if (r9 < 0) goto L393
                r13 = r18
                r20 = r13
            L2d:
                r10 = r1[r13]
                r43 = r9
                long r8 = ~r10
                long r8 = r8 << r12
                long r8 = r8 & r10
                long r8 = r8 & r14
                int r8 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
                if (r8 == 0) goto L36e
                int r8 = r13 - r43
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r9 = r18
            L44:
                if (r9 >= r8) goto L358
                r21 = 255(0xff, double:1.26E-321)
                long r23 = r10 & r21
                r16 = 128(0x80, double:6.3E-322)
                int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
                if (r23 >= 0) goto L328
                int r23 = r13 << 3
                int r23 = r23 + r9
                r14 = r6[r23]
                boolean r15 = r14 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r15 == 0) goto L6d
                r15 = r14
                androidx.compose.runtime.snapshots.StateObjectImpl r15 = (androidx.compose.runtime.snapshots.StateObjectImpl) r15
                androidx.compose.runtime.snapshots.ReaderKind$Companion r23 = androidx.compose.runtime.snapshots.ReaderKind.Companion
                r19 = 2
                int r12 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r19)
                boolean r12 = r15.m3443isReadInh_f27i8$runtime_release(r12)
                if (r12 != 0) goto L6d
                goto L328
            L6d:
                boolean r12 = r2.contains(r14)
                if (r12 == 0) goto L2ab
                androidx.collection.MutableScatterMap r12 = r2.getMap()
                java.lang.Object r12 = r12.get(r14)
                if (r12 == 0) goto L2ab
                boolean r15 = r12 instanceof androidx.collection.MutableScatterSet
                if (r15 == 0) goto L209
                androidx.collection.MutableScatterSet r12 = (androidx.collection.MutableScatterSet) r12
                androidx.collection.ScatterSet r12 = (androidx.collection.ScatterSet) r12
                java.lang.Object[] r15 = r12.elements
                long[] r12 = r12.metadata
                r26 = r1
                int r1 = r12.length
                r19 = 2
                int r1 = r1 + (-2)
                if (r1 < 0) goto L1f1
                r27 = r6
                r28 = r8
                r29 = r9
                r6 = r18
            L9a:
                r8 = r12[r6]
                r31 = r12
                r30 = r13
                long r12 = ~r8
                r23 = 7
                long r12 = r12 << r23
                long r12 = r12 & r8
                r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r24
                int r12 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
                if (r12 == 0) goto L1cb
                int r12 = r6 - r1
                int r12 = ~r12
                int r12 = r12 >>> 31
                r13 = 8
                int r12 = 8 - r12
                r13 = r18
            Lbc:
                if (r13 >= r12) goto L1b8
                r21 = 255(0xff, double:1.26E-321)
                long r32 = r8 & r21
                r16 = 128(0x80, double:6.3E-322)
                int r32 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
                if (r32 >= 0) goto L195
                int r32 = r6 << 3
                int r32 = r32 + r13
                r32 = r15[r32]
                r33 = r15
                r15 = r32
                androidx.compose.runtime.DerivedState r15 = (androidx.compose.runtime.DerivedState) r15
                kotlin.jvm.internal.Intrinsics.checkNotNull(r15, r7)
                r32 = r7
                java.lang.Object r7 = r3.get(r15)
                androidx.compose.runtime.SnapshotMutationPolicy r34 = r15.getPolicy()
                if (r34 != 0) goto Le7
                androidx.compose.runtime.SnapshotMutationPolicy r34 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            Le7:
                r35 = r2
                r2 = r34
                androidx.compose.runtime.DerivedState$Record r34 = r15.getCurrentRecord()
                r36 = r10
                java.lang.Object r10 = r34.getCurrentValue()
                boolean r2 = r2.equivalent(r10, r7)
                if (r2 != 0) goto L189
                androidx.collection.MutableScatterMap r2 = r4.getMap()
                java.lang.Object r2 = r2.get(r15)
                if (r2 == 0) goto L176
                boolean r7 = r2 instanceof androidx.collection.MutableScatterSet
                if (r7 == 0) goto L17d
                androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
                androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
                java.lang.Object[] r7 = r2.elements
                long[] r2 = r2.metadata
                int r10 = r2.length
                r11 = 2
                int r10 = r10 - r11
                if (r10 < 0) goto L176
                r34 = r14
                r11 = r18
            L11a:
                r14 = r2[r11]
                r39 = r2
                r38 = r3
                long r2 = ~r14
                r23 = 7
                long r2 = r2 << r23
                long r2 = r2 & r14
                r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r2 = r2 & r24
                int r2 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
                if (r2 == 0) goto L169
                int r2 = r11 - r10
                int r2 = ~r2
                int r2 = r2 >>> 31
                r3 = 8
                int r2 = 8 - r2
                r3 = r18
            L13c:
                if (r3 >= r2) goto L162
                r21 = 255(0xff, double:1.26E-321)
                long r40 = r14 & r21
                r16 = 128(0x80, double:6.3E-322)
                int r40 = (r40 > r16 ? 1 : (r40 == r16 ? 0 : -1))
                if (r40 >= 0) goto L158
                int r20 = r11 << 3
                int r20 = r20 + r3
                r40 = r4
                r4 = r7[r20]
                r5.add(r4)
                r4 = 8
                r20 = 1
                goto L15c
            L158:
                r40 = r4
                r4 = 8
            L15c:
                long r14 = r14 >> r4
                int r3 = r3 + 1
                r4 = r40
                goto L13c
            L162:
                r40 = r4
                r4 = 8
                if (r2 != r4) goto L1a3
                goto L16b
            L169:
                r40 = r4
            L16b:
                if (r11 == r10) goto L1a3
                int r11 = r11 + 1
                r3 = r38
                r2 = r39
                r4 = r40
                goto L11a
            L176:
                r38 = r3
                r40 = r4
                r34 = r14
                goto L1a3
            L17d:
                r38 = r3
                r40 = r4
                r34 = r14
                r5.add(r2)
                r20 = 1
                goto L1a3
            L189:
                r38 = r3
                r40 = r4
                r34 = r14
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r2 = r0.statesToReread
                r2.add(r15)
                goto L1a3
            L195:
                r35 = r2
                r38 = r3
                r40 = r4
                r32 = r7
                r36 = r10
                r34 = r14
                r33 = r15
            L1a3:
                r2 = 8
                long r8 = r8 >> r2
                int r13 = r13 + 1
                r7 = r32
                r15 = r33
                r14 = r34
                r2 = r35
                r10 = r36
                r3 = r38
                r4 = r40
                goto Lbc
            L1b8:
                r35 = r2
                r38 = r3
                r40 = r4
                r32 = r7
                r36 = r10
                r34 = r14
                r33 = r15
                r2 = 8
                if (r12 != r2) goto L205
                goto L1d9
            L1cb:
                r35 = r2
                r38 = r3
                r40 = r4
                r32 = r7
                r36 = r10
                r34 = r14
                r33 = r15
            L1d9:
                if (r6 == r1) goto L205
                int r6 = r6 + 1
                r13 = r30
                r12 = r31
                r7 = r32
                r15 = r33
                r14 = r34
                r2 = r35
                r10 = r36
                r3 = r38
                r4 = r40
                goto L9a
            L1f1:
                r35 = r2
                r38 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r28 = r8
                r29 = r9
                r36 = r10
                r30 = r13
                r34 = r14
            L205:
                r2 = r38
                goto L2c0
            L209:
                r26 = r1
                r35 = r2
                r38 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r28 = r8
                r29 = r9
                r36 = r10
                r30 = r13
                r34 = r14
                androidx.compose.runtime.DerivedState r12 = (androidx.compose.runtime.DerivedState) r12
                r2 = r38
                java.lang.Object r1 = r2.get(r12)
                androidx.compose.runtime.SnapshotMutationPolicy r3 = r12.getPolicy()
                if (r3 != 0) goto L231
                androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            L231:
                androidx.compose.runtime.DerivedState$Record r4 = r12.getCurrentRecord()
                java.lang.Object r4 = r4.getCurrentValue()
                boolean r1 = r3.equivalent(r4, r1)
                if (r1 != 0) goto L2a5
                androidx.collection.MutableScatterMap r1 = r40.getMap()
                java.lang.Object r1 = r1.get(r12)
                if (r1 == 0) goto L2c0
                boolean r3 = r1 instanceof androidx.collection.MutableScatterSet
                if (r3 == 0) goto L29f
                androidx.collection.MutableScatterSet r1 = (androidx.collection.MutableScatterSet) r1
                androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
                java.lang.Object[] r3 = r1.elements
                long[] r1 = r1.metadata
                int r4 = r1.length
                r6 = 2
                int r4 = r4 - r6
                if (r4 < 0) goto L2c0
                r6 = r18
            L25c:
                r7 = r1[r6]
                long r9 = ~r7
                r11 = 7
                long r9 = r9 << r11
                long r9 = r9 & r7
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r9 = r9 & r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto L29a
                int r9 = r6 - r4
                int r9 = ~r9
                int r9 = r9 >>> 31
                r10 = 8
                int r9 = 8 - r9
                r10 = r18
            L277:
                if (r10 >= r9) goto L296
                r11 = 255(0xff, double:1.26E-321)
                long r13 = r7 & r11
                r11 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r13 >= 0) goto L290
                int r11 = r6 << 3
                int r11 = r11 + r10
                r11 = r3[r11]
                r5.add(r11)
                r11 = 8
                r20 = 1
                goto L292
            L290:
                r11 = 8
            L292:
                long r7 = r7 >> r11
                int r10 = r10 + 1
                goto L277
            L296:
                r11 = 8
                if (r9 != r11) goto L2c0
            L29a:
                if (r6 == r4) goto L2c0
                int r6 = r6 + 1
                goto L25c
            L29f:
                r5.add(r1)
                r20 = 1
                goto L2c0
            L2a5:
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r1 = r0.statesToReread
                r1.add(r12)
                goto L2c0
            L2ab:
                r26 = r1
                r35 = r2
                r2 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r28 = r8
                r29 = r9
                r36 = r10
                r30 = r13
                r34 = r14
            L2c0:
                androidx.collection.MutableScatterMap r1 = r40.getMap()
                r3 = r34
                java.lang.Object r1 = r1.get(r3)
                if (r1 == 0) goto L33b
                boolean r3 = r1 instanceof androidx.collection.MutableScatterSet
                if (r3 == 0) goto L322
                androidx.collection.MutableScatterSet r1 = (androidx.collection.MutableScatterSet) r1
                androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
                java.lang.Object[] r3 = r1.elements
                long[] r1 = r1.metadata
                int r4 = r1.length
                r6 = 2
                int r4 = r4 - r6
                if (r4 < 0) goto L33b
                r6 = r18
            L2df:
                r7 = r1[r6]
                long r9 = ~r7
                r11 = 7
                long r9 = r9 << r11
                long r9 = r9 & r7
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r9 = r9 & r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto L31d
                int r9 = r6 - r4
                int r9 = ~r9
                int r9 = r9 >>> 31
                r10 = 8
                int r9 = 8 - r9
                r10 = r18
            L2fa:
                if (r10 >= r9) goto L319
                r11 = 255(0xff, double:1.26E-321)
                long r13 = r7 & r11
                r11 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r13 >= 0) goto L313
                int r11 = r6 << 3
                int r11 = r11 + r10
                r11 = r3[r11]
                r5.add(r11)
                r11 = 8
                r20 = 1
                goto L315
            L313:
                r11 = 8
            L315:
                long r7 = r7 >> r11
                int r10 = r10 + 1
                goto L2fa
            L319:
                r11 = 8
                if (r9 != r11) goto L33b
            L31d:
                if (r6 == r4) goto L33b
                int r6 = r6 + 1
                goto L2df
            L322:
                r5.add(r1)
                r20 = 1
                goto L33b
            L328:
                r26 = r1
                r35 = r2
                r2 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r28 = r8
                r29 = r9
                r36 = r10
                r30 = r13
            L33b:
                r1 = 8
                long r10 = r36 >> r1
                int r9 = r29 + 1
                r3 = r2
                r1 = r26
                r6 = r27
                r8 = r28
                r13 = r30
                r7 = r32
                r2 = r35
                r4 = r40
                r12 = 7
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                goto L44
            L358:
                r26 = r1
                r35 = r2
                r2 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r30 = r13
                r1 = 8
                if (r8 != r1) goto L68a
                r9 = r43
                r1 = r30
                goto L37c
            L36e:
                r26 = r1
                r35 = r2
                r2 = r3
                r40 = r4
                r27 = r6
                r32 = r7
                r9 = r43
                r1 = r13
            L37c:
                if (r1 == r9) goto L68a
                int r13 = r1 + 1
                r3 = r2
                r1 = r26
                r6 = r27
                r7 = r32
                r2 = r35
                r4 = r40
                r12 = 7
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                goto L2d
            L393:
                r20 = r18
                goto L68a
            L397:
                r35 = r2
                r2 = r3
                r40 = r4
                r32 = r7
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
                r20 = r18
            L3a6:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L68a
                java.lang.Object r3 = r1.next()
                boolean r4 = r3 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r4 == 0) goto L3d7
                r4 = r3
                androidx.compose.runtime.snapshots.StateObjectImpl r4 = (androidx.compose.runtime.snapshots.StateObjectImpl) r4
                androidx.compose.runtime.snapshots.ReaderKind$Companion r6 = androidx.compose.runtime.snapshots.ReaderKind.Companion
                r6 = 2
                int r7 = androidx.compose.runtime.snapshots.ReaderKind.m3431constructorimpl(r6)
                boolean r4 = r4.m3443isReadInh_f27i8$runtime_release(r7)
                if (r4 != 0) goto L3d7
                r43 = r1
                r1 = r2
                r15 = r32
            L3c9:
                r6 = 8
                r12 = 7
                r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                r16 = 128(0x80, double:6.3E-322)
                r21 = 255(0xff, double:1.26E-321)
                goto L683
            L3d7:
                r4 = r35
                boolean r6 = r4.contains(r3)
                if (r6 == 0) goto L5f9
                androidx.collection.MutableScatterMap r6 = r4.getMap()
                java.lang.Object r6 = r6.get(r3)
                if (r6 == 0) goto L5f9
                boolean r7 = r6 instanceof androidx.collection.MutableScatterSet
                if (r7 == 0) goto L563
                androidx.collection.MutableScatterSet r6 = (androidx.collection.MutableScatterSet) r6
                androidx.collection.ScatterSet r6 = (androidx.collection.ScatterSet) r6
                java.lang.Object[] r7 = r6.elements
                long[] r6 = r6.metadata
                int r8 = r6.length
                r9 = 2
                int r8 = r8 - r9
                if (r8 < 0) goto L555
                r9 = r18
            L3fc:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L533
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                r13 = 8
                int r12 = 8 - r12
                r13 = r18
            L417:
                if (r13 >= r12) goto L51c
                r14 = 255(0xff, double:1.26E-321)
                long r26 = r10 & r14
                r14 = 128(0x80, double:6.3E-322)
                int r26 = (r26 > r14 ? 1 : (r26 == r14 ? 0 : -1))
                if (r26 >= 0) goto L4f5
                int r14 = r9 << 3
                int r14 = r14 + r13
                r14 = r7[r14]
                androidx.compose.runtime.DerivedState r14 = (androidx.compose.runtime.DerivedState) r14
                r15 = r32
                kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r15)
                r43 = r1
                java.lang.Object r1 = r2.get(r14)
                androidx.compose.runtime.SnapshotMutationPolicy r26 = r14.getPolicy()
                if (r26 != 0) goto L43f
                androidx.compose.runtime.SnapshotMutationPolicy r26 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            L43f:
                r35 = r4
                r4 = r26
                androidx.compose.runtime.DerivedState$Record r26 = r14.getCurrentRecord()
                r27 = r6
                java.lang.Object r6 = r26.getCurrentValue()
                boolean r1 = r4.equivalent(r6, r1)
                if (r1 != 0) goto L4e7
                androidx.collection.MutableScatterMap r1 = r40.getMap()
                java.lang.Object r1 = r1.get(r14)
                if (r1 == 0) goto L4d0
                boolean r4 = r1 instanceof androidx.collection.MutableScatterSet
                if (r4 == 0) goto L4d9
                androidx.collection.MutableScatterSet r1 = (androidx.collection.MutableScatterSet) r1
                androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
                java.lang.Object[] r4 = r1.elements
                long[] r1 = r1.metadata
                int r6 = r1.length
                r14 = 2
                int r6 = r6 - r14
                if (r6 < 0) goto L4d0
                r38 = r2
                r26 = r3
                r14 = r18
            L474:
                r2 = r1[r14]
                r28 = r7
                r29 = r8
                long r7 = ~r2
                r23 = 7
                long r7 = r7 << r23
                long r7 = r7 & r2
                r24 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r7 = r7 & r24
                int r7 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
                if (r7 == 0) goto L4c3
                int r7 = r14 - r6
                int r7 = ~r7
                int r7 = r7 >>> 31
                r8 = 8
                int r7 = 8 - r7
                r8 = r18
            L496:
                if (r8 >= r7) goto L4bc
                r21 = 255(0xff, double:1.26E-321)
                long r30 = r2 & r21
                r16 = 128(0x80, double:6.3E-322)
                int r30 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
                if (r30 >= 0) goto L4b2
                int r20 = r14 << 3
                int r20 = r20 + r8
                r30 = r1
                r1 = r4[r20]
                r5.add(r1)
                r1 = 8
                r20 = 1
                goto L4b6
            L4b2:
                r30 = r1
                r1 = 8
            L4b6:
                long r2 = r2 >> r1
                int r8 = r8 + 1
                r1 = r30
                goto L496
            L4bc:
                r30 = r1
                r1 = 8
                if (r7 != r1) goto L505
                goto L4c5
            L4c3:
                r30 = r1
            L4c5:
                if (r14 == r6) goto L505
                int r14 = r14 + 1
                r7 = r28
                r8 = r29
                r1 = r30
                goto L474
            L4d0:
                r38 = r2
                r26 = r3
                r28 = r7
                r29 = r8
                goto L505
            L4d9:
                r38 = r2
                r26 = r3
                r28 = r7
                r29 = r8
                r5.add(r1)
                r20 = 1
                goto L505
            L4e7:
                r38 = r2
                r26 = r3
                r28 = r7
                r29 = r8
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r1 = r0.statesToReread
                r1.add(r14)
                goto L505
            L4f5:
                r43 = r1
                r38 = r2
                r26 = r3
                r35 = r4
                r27 = r6
                r28 = r7
                r29 = r8
                r15 = r32
            L505:
                r1 = 8
                long r10 = r10 >> r1
                int r13 = r13 + 1
                r1 = r43
                r32 = r15
                r3 = r26
                r6 = r27
                r7 = r28
                r8 = r29
                r4 = r35
                r2 = r38
                goto L417
            L51c:
                r43 = r1
                r38 = r2
                r26 = r3
                r35 = r4
                r27 = r6
                r28 = r7
                r29 = r8
                r15 = r32
                r1 = 8
                if (r12 != r1) goto L55f
                r8 = r29
                goto L541
            L533:
                r43 = r1
                r38 = r2
                r26 = r3
                r35 = r4
                r27 = r6
                r28 = r7
                r15 = r32
            L541:
                if (r9 == r8) goto L55f
                int r9 = r9 + 1
                r1 = r43
                r32 = r15
                r3 = r26
                r6 = r27
                r7 = r28
                r4 = r35
                r2 = r38
                goto L3fc
            L555:
                r43 = r1
                r38 = r2
                r26 = r3
                r35 = r4
                r15 = r32
            L55f:
                r1 = r38
                goto L602
            L563:
                r43 = r1
                r38 = r2
                r26 = r3
                r35 = r4
                r15 = r32
                androidx.compose.runtime.DerivedState r6 = (androidx.compose.runtime.DerivedState) r6
                r1 = r38
                java.lang.Object r2 = r1.get(r6)
                androidx.compose.runtime.SnapshotMutationPolicy r3 = r6.getPolicy()
                if (r3 != 0) goto L57f
                androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            L57f:
                androidx.compose.runtime.DerivedState$Record r4 = r6.getCurrentRecord()
                java.lang.Object r4 = r4.getCurrentValue()
                boolean r2 = r3.equivalent(r4, r2)
                if (r2 != 0) goto L5f3
                androidx.collection.MutableScatterMap r2 = r40.getMap()
                java.lang.Object r2 = r2.get(r6)
                if (r2 == 0) goto L602
                boolean r3 = r2 instanceof androidx.collection.MutableScatterSet
                if (r3 == 0) goto L5ed
                androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
                androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
                java.lang.Object[] r3 = r2.elements
                long[] r2 = r2.metadata
                int r4 = r2.length
                r6 = 2
                int r4 = r4 - r6
                if (r4 < 0) goto L602
                r6 = r18
            L5aa:
                r7 = r2[r6]
                long r9 = ~r7
                r11 = 7
                long r9 = r9 << r11
                long r9 = r9 & r7
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r9 = r9 & r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto L5e8
                int r9 = r6 - r4
                int r9 = ~r9
                int r9 = r9 >>> 31
                r10 = 8
                int r9 = 8 - r9
                r10 = r18
            L5c5:
                if (r10 >= r9) goto L5e4
                r11 = 255(0xff, double:1.26E-321)
                long r13 = r7 & r11
                r11 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r13 >= 0) goto L5de
                int r11 = r6 << 3
                int r11 = r11 + r10
                r11 = r3[r11]
                r5.add(r11)
                r11 = 8
                r20 = 1
                goto L5e0
            L5de:
                r11 = 8
            L5e0:
                long r7 = r7 >> r11
                int r10 = r10 + 1
                goto L5c5
            L5e4:
                r11 = 8
                if (r9 != r11) goto L602
            L5e8:
                if (r6 == r4) goto L602
                int r6 = r6 + 1
                goto L5aa
            L5ed:
                r5.add(r2)
                r20 = 1
                goto L602
            L5f3:
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r2 = r0.statesToReread
                r2.add(r6)
                goto L602
            L5f9:
                r43 = r1
                r1 = r2
                r26 = r3
                r35 = r4
                r15 = r32
            L602:
                androidx.collection.MutableScatterMap r2 = r40.getMap()
                r3 = r26
                java.lang.Object r2 = r2.get(r3)
                if (r2 == 0) goto L3c9
                boolean r3 = r2 instanceof androidx.collection.MutableScatterSet
                if (r3 == 0) goto L672
                androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
                androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
                java.lang.Object[] r3 = r2.elements
                long[] r2 = r2.metadata
                int r4 = r2.length
                r6 = 2
                int r4 = r4 - r6
                if (r4 < 0) goto L3c9
                r7 = r18
            L621:
                r8 = r2[r7]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r13
                int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
                if (r10 == 0) goto L666
                int r10 = r7 - r4
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r11 = r18
            L63c:
                if (r11 >= r10) goto L65d
                r21 = 255(0xff, double:1.26E-321)
                long r23 = r8 & r21
                r16 = 128(0x80, double:6.3E-322)
                int r19 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
                if (r19 >= 0) goto L656
                int r19 = r7 << 3
                int r19 = r19 + r11
                r6 = r3[r19]
                r5.add(r6)
                r6 = 8
                r20 = 1
                goto L658
            L656:
                r6 = 8
            L658:
                long r8 = r8 >> r6
                int r11 = r11 + 1
                r6 = 2
                goto L63c
            L65d:
                r6 = 8
                r16 = 128(0x80, double:6.3E-322)
                r21 = 255(0xff, double:1.26E-321)
                if (r10 != r6) goto L683
                goto L66c
            L666:
                r6 = 8
                r16 = 128(0x80, double:6.3E-322)
                r21 = 255(0xff, double:1.26E-321)
            L66c:
                if (r7 == r4) goto L683
                int r7 = r7 + 1
                r6 = 2
                goto L621
            L672:
                r6 = 8
                r12 = 7
                r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                r16 = 128(0x80, double:6.3E-322)
                r21 = 255(0xff, double:1.26E-321)
                r5.add(r2)
                r20 = 1
            L683:
                r2 = r1
                r32 = r15
                r1 = r43
                goto L3a6
            L68a:
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r1 = r0.statesToReread
                boolean r1 = r1.isNotEmpty()
                if (r1 == 0) goto L6b3
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r1 = r0.statesToReread
                int r2 = r1.getSize()
                if (r2 <= 0) goto L6ae
                java.lang.Object[] r1 = r1.getContent()
            L69e:
                r3 = r1[r18]
                androidx.compose.runtime.DerivedState r3 = (androidx.compose.runtime.DerivedState) r3
                r0.rereadDerivedState(r3)
                r3 = 1
                int r4 = r18 + 1
                if (r4 < r2) goto L6ab
                goto L6ae
            L6ab:
                r18 = r4
                goto L69e
            L6ae:
                androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedState<?>> r1 = r0.statesToReread
                r1.clear()
            L6b3:
                return r20
        }

        public final void recordRead(java.lang.Object r7) {
                r6 = this;
                java.lang.Object r0 = r6.currentScope
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r1 = r6.currentToken
                androidx.collection.MutableObjectIntMap<java.lang.Object> r2 = r6.currentScopeReads
                if (r2 != 0) goto L1c
                androidx.collection.MutableObjectIntMap r2 = new androidx.collection.MutableObjectIntMap
                r3 = 1
                r4 = 0
                r5 = 0
                r2.<init>(r5, r3, r4)
                r6.currentScopeReads = r2
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r3 = r6.scopeToValues
                r3.set(r0, r2)
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
            L1c:
                r6.recordRead(r7, r1, r0, r2)
                return
        }

        public final void removeScopeIf(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r34) {
                r33 = this;
                r0 = r33
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r1 = r0.scopeToValues
                r2 = r1
                androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
                long[] r2 = r2.metadata
                int r3 = r2.length
                int r3 = r3 + (-2)
                if (r3 < 0) goto L103
                r5 = 0
            Lf:
                r6 = r2[r5]
                long r8 = ~r6
                r10 = 7
                long r8 = r8 << r10
                long r8 = r8 & r6
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r11
                int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r8 == 0) goto Lf8
                int r8 = r5 - r3
                int r8 = ~r8
                int r8 = r8 >>> 31
                r9 = 8
                int r8 = 8 - r8
                r13 = 0
            L29:
                if (r13 >= r8) goto Led
                r14 = 255(0xff, double:1.26E-321)
                long r16 = r6 & r14
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto Ld2
                int r16 = r5 << 3
                int r4 = r16 + r13
                java.lang.Object[] r14 = r1.keys
                r14 = r14[r4]
                java.lang.Object[] r15 = r1.values
                r15 = r15[r4]
                androidx.collection.MutableObjectIntMap r15 = (androidx.collection.MutableObjectIntMap) r15
                r9 = r34
                java.lang.Object r22 = r9.invoke(r14)
                java.lang.Boolean r22 = (java.lang.Boolean) r22
                boolean r23 = r22.booleanValue()
                if (r23 == 0) goto Lbc
                androidx.collection.ObjectIntMap r15 = (androidx.collection.ObjectIntMap) r15
                java.lang.Object[] r11 = r15.keys
                int[] r12 = r15.values
                long[] r15 = r15.metadata
                int r10 = r15.length
                int r10 = r10 + (-2)
                r26 = r2
                if (r10 < 0) goto Lb0
                r27 = r8
                r2 = 0
            L63:
                r8 = r15[r2]
                r28 = r5
                r29 = r6
                long r5 = ~r8
                r7 = 7
                long r5 = r5 << r7
                long r5 = r5 & r8
                r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r5 = r5 & r23
                int r5 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
                if (r5 == 0) goto La5
                int r5 = r2 - r10
                int r5 = ~r5
                int r5 = r5 >>> 31
                r6 = 8
                int r5 = 8 - r5
                r6 = 0
            L82:
                if (r6 >= r5) goto L9e
                r20 = 255(0xff, double:1.26E-321)
                long r31 = r8 & r20
                int r25 = (r31 > r18 ? 1 : (r31 == r18 ? 0 : -1))
                if (r25 >= 0) goto L97
                int r25 = r2 << 3
                int r25 = r25 + r6
                r7 = r11[r25]
                r25 = r12[r25]
                r0.removeObservation(r14, r7)
            L97:
                r7 = 8
                long r8 = r8 >> r7
                int r6 = r6 + 1
                r7 = 7
                goto L82
            L9e:
                r7 = 8
                r20 = 255(0xff, double:1.26E-321)
                if (r5 != r7) goto Lc6
                goto La7
            La5:
                r20 = 255(0xff, double:1.26E-321)
            La7:
                if (r2 == r10) goto Lc6
                int r2 = r2 + 1
                r5 = r28
                r6 = r29
                goto L63
            Lb0:
                r28 = r5
                r29 = r6
                r27 = r8
                r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                goto Lc6
            Lbc:
                r26 = r2
                r28 = r5
                r29 = r6
                r27 = r8
                r23 = r11
            Lc6:
                boolean r2 = r22.booleanValue()
                if (r2 == 0) goto Lcf
                r1.removeValueAt(r4)
            Lcf:
                r2 = 8
                goto Ldd
            Ld2:
                r26 = r2
                r28 = r5
                r29 = r6
                r27 = r8
                r23 = r11
                r2 = r9
            Ldd:
                long r6 = r29 >> r2
                int r13 = r13 + 1
                r9 = r2
                r11 = r23
                r2 = r26
                r8 = r27
                r5 = r28
                r10 = 7
                goto L29
            Led:
                r26 = r2
                r28 = r5
                r2 = r9
                r9 = r8
                if (r9 != r2) goto L103
                r4 = r28
                goto Lfb
            Lf8:
                r26 = r2
                r4 = r5
            Lfb:
                if (r4 == r3) goto L103
                int r5 = r4 + 1
                r2 = r26
                goto Lf
            L103:
                return
        }

        public final void rereadDerivedState(androidx.compose.runtime.DerivedState<?> r21) {
                r20 = this;
                r0 = r20
                r1 = r21
                androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r2 = r0.scopeToValues
                androidx.compose.runtime.snapshots.Snapshot r3 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()
                int r3 = r3.getId()
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object, java.lang.Object> r4 = r0.valueToScopes
                androidx.collection.MutableScatterMap r4 = r4.getMap()
                java.lang.Object r4 = r4.get(r1)
                if (r4 == 0) goto La6
                boolean r5 = r4 instanceof androidx.collection.MutableScatterSet
                r6 = 0
                r7 = 1
                r8 = 0
                if (r5 == 0) goto L91
                androidx.collection.MutableScatterSet r4 = (androidx.collection.MutableScatterSet) r4
                androidx.collection.ScatterSet r4 = (androidx.collection.ScatterSet) r4
                java.lang.Object[] r5 = r4.elements
                long[] r4 = r4.metadata
                int r9 = r4.length
                int r9 = r9 + (-2)
                if (r9 < 0) goto La6
                r10 = r8
            L2f:
                r11 = r4[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto L88
                int r13 = r10 - r9
                int r13 = ~r13
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = r8
            L49:
                if (r15 >= r13) goto L82
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto L78
                int r16 = r10 << 3
                int r16 = r16 + r15
                r14 = r5[r16]
                java.lang.Object r16 = r2.get(r14)
                androidx.collection.MutableObjectIntMap r16 = (androidx.collection.MutableObjectIntMap) r16
                r18 = r4
                if (r16 != 0) goto L70
                androidx.collection.MutableObjectIntMap r4 = new androidx.collection.MutableObjectIntMap
                r4.<init>(r8, r7, r6)
                r2.set(r14, r4)
                kotlin.Unit r16 = kotlin.Unit.INSTANCE
                goto L72
            L70:
                r4 = r16
            L72:
                r0.recordRead(r1, r3, r14, r4)
                r4 = 8
                goto L7b
            L78:
                r18 = r4
                r4 = r14
            L7b:
                long r11 = r11 >> r4
                int r15 = r15 + 1
                r14 = r4
                r4 = r18
                goto L49
            L82:
                r18 = r4
                r4 = r14
                if (r13 != r4) goto La6
                goto L8a
            L88:
                r18 = r4
            L8a:
                if (r10 == r9) goto La6
                int r10 = r10 + 1
                r4 = r18
                goto L2f
            L91:
                java.lang.Object r5 = r2.get(r4)
                androidx.collection.MutableObjectIntMap r5 = (androidx.collection.MutableObjectIntMap) r5
                if (r5 != 0) goto La3
                androidx.collection.MutableObjectIntMap r5 = new androidx.collection.MutableObjectIntMap
                r5.<init>(r8, r7, r6)
                r2.set(r4, r5)
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
            La3:
                r0.recordRead(r1, r3, r4, r5)
            La6:
                return
        }
    }

    static {
            return
    }

    public SnapshotStateObserver(kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r3) {
            r2 = this;
            r2.<init>()
            r2.onChangedExecutor = r3
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r0 = 0
            r3.<init>(r0)
            r2.pendingChanges = r3
            androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1 r3 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.applyObserver = r3
            androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1 r3 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2.readObserver = r3
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r0 = 16
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap[] r0 = new androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap[r0]
            r1 = 0
            r3.<init>(r0, r1)
            r2.observedScopeMaps = r3
            r0 = -1
            r2.currentMapThreadId = r0
            return
    }

    public static final /* synthetic */ void access$addChanges(androidx.compose.runtime.snapshots.SnapshotStateObserver r0, java.util.Set r1) {
            r0.addChanges(r1)
            return
    }

    public static final /* synthetic */ boolean access$drainChanges(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            boolean r0 = r0.drainChanges()
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap access$getCurrentMap$p(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r0 = r0.currentMap
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getObservedScopeMaps$p(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r0.observedScopeMaps
            return r0
    }

    public static final /* synthetic */ boolean access$getSendingNotifications$p(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            boolean r0 = r0.sendingNotifications
            return r0
    }

    public static final /* synthetic */ boolean access$isPaused$p(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            boolean r0 = r0.isPaused
            return r0
    }

    public static final /* synthetic */ void access$sendNotifications(androidx.compose.runtime.snapshots.SnapshotStateObserver r0) {
            r0.sendNotifications()
            return
    }

    public static final /* synthetic */ void access$setSendingNotifications$p(androidx.compose.runtime.snapshots.SnapshotStateObserver r0, boolean r1) {
            r0.sendingNotifications = r1
            return
    }

    private final void addChanges(java.util.Set<? extends java.lang.Object> r4) {
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r3.pendingChanges
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto Lc
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            goto L33
        Lc:
            boolean r1 = r0 instanceof java.util.Set
            if (r1 == 0) goto L20
            r1 = 2
            java.util.Set[] r1 = new java.util.Set[r1]
            r2 = 0
            r1[r2] = r0
            r2 = 1
            r1[r2] = r4
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            goto L33
        L20:
            boolean r1 = r0 instanceof java.util.List
            if (r1 == 0) goto L3c
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = kotlin.collections.CollectionsKt.plus(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
        L33:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r2 = r3.pendingChanges
            boolean r0 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r2, r0, r1)
            if (r0 == 0) goto L0
            return
        L3c:
            r3.report()
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
    }

    private final boolean drainChanges() {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r8.observedScopeMaps
            monitor-enter(r0)
            boolean r1 = r8.sendingNotifications     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)
            r0 = 0
            if (r1 == 0) goto La
            return r0
        La:
            r1 = r0
        Lb:
            java.util.Set r2 = r8.removeChanges()
            if (r2 != 0) goto L12
            return r1
        L12:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r3 = r8.observedScopeMaps
            monitor-enter(r3)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r4 = r8.observedScopeMaps     // Catch: java.lang.Throwable -> L3a
            int r5 = r4.getSize()     // Catch: java.lang.Throwable -> L3a
            if (r5 <= 0) goto L36
            java.lang.Object[] r4 = r4.getContent()     // Catch: java.lang.Throwable -> L3a
            r6 = r0
        L22:
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r7 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r7     // Catch: java.lang.Throwable -> L3a
            boolean r7 = r7.recordInvalidation(r2)     // Catch: java.lang.Throwable -> L3a
            if (r7 != 0) goto L31
            if (r1 == 0) goto L2f
            goto L31
        L2f:
            r1 = r0
            goto L32
        L31:
            r1 = 1
        L32:
            int r6 = r6 + 1
            if (r6 < r5) goto L22
        L36:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r3)
            goto Lb
        L3a:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L3d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final <T> androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap ensureMap(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r6) {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r5.observedScopeMaps
            int r1 = r0.getSize()
            if (r1 <= 0) goto L1d
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Ld:
            r3 = r0[r2]
            r4 = r3
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r4 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r4
            kotlin.jvm.functions.Function1 r4 = r4.getOnChanged()
            if (r4 != r6) goto L19
            goto L1e
        L19:
            int r2 = r2 + 1
            if (r2 < r1) goto Ld
        L1d:
            r3 = 0
        L1e:
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r3 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r3
            if (r3 != 0) goto L39
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r0 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r1)
            r1 = 1
            java.lang.Object r6 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r6, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r0.<init>(r6)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r6 = r5.observedScopeMaps
            r6.add(r0)
            return r0
        L39:
            return r3
    }

    private final void forEachScopeMap(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap, kotlin.Unit> r7) {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r6.observedScopeMaps
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r2 = r6.observedScopeMaps     // Catch: java.lang.Throwable -> L24
            int r3 = r2.getSize()     // Catch: java.lang.Throwable -> L24
            if (r3 <= 0) goto L1a
            java.lang.Object[] r2 = r2.getContent()     // Catch: java.lang.Throwable -> L24
            r4 = 0
        L11:
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L24
            r7.invoke(r5)     // Catch: java.lang.Throwable -> L24
            int r4 = r4 + 1
            if (r4 < r3) goto L11
        L1a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L24:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r7
    }

    private final java.util.Set<java.lang.Object> removeChanges() {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r7.pendingChanges
            java.lang.Object r0 = r0.get()
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            boolean r2 = r0 instanceof java.util.Set
            if (r2 == 0) goto L12
            r2 = r0
            java.util.Set r2 = (java.util.Set) r2
            goto L3c
        L12:
            boolean r2 = r0 instanceof java.util.List
            if (r2 == 0) goto L45
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            r3 = 0
            java.lang.Object r3 = r2.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            int r4 = r2.size()
            r5 = 1
            r6 = 2
            if (r4 != r6) goto L2d
            java.lang.Object r1 = r2.get(r5)
            goto L3b
        L2d:
            int r4 = r2.size()
            if (r4 <= r6) goto L3b
            int r1 = r2.size()
            java.util.List r1 = r2.subList(r5, r1)
        L3b:
            r2 = r3
        L3c:
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r3 = r7.pendingChanges
            boolean r0 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r3, r0, r1)
            if (r0 == 0) goto L0
            return r2
        L45:
            r7.report()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    private final void removeScopeMapIf(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap, java.lang.Boolean> r10) {
            r9 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r9.observedScopeMaps
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r2 = r9.observedScopeMaps     // Catch: java.lang.Throwable -> L4d
            int r3 = r2.getSize()     // Catch: java.lang.Throwable -> L4d
            r4 = 0
            r5 = r4
        Lc:
            if (r4 >= r3) goto L36
            java.lang.Object[] r6 = r2.getContent()     // Catch: java.lang.Throwable -> L4d
            r6 = r6[r4]     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r6 = r10.invoke(r6)     // Catch: java.lang.Throwable -> L4d
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L4d
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L23
            int r5 = r5 + 1
            goto L33
        L23:
            if (r5 <= 0) goto L33
            java.lang.Object[] r6 = r2.getContent()     // Catch: java.lang.Throwable -> L4d
            int r7 = r4 - r5
            java.lang.Object[] r8 = r2.getContent()     // Catch: java.lang.Throwable -> L4d
            r8 = r8[r4]     // Catch: java.lang.Throwable -> L4d
            r6[r7] = r8     // Catch: java.lang.Throwable -> L4d
        L33:
            int r4 = r4 + 1
            goto Lc
        L36:
            java.lang.Object[] r10 = r2.getContent()     // Catch: java.lang.Throwable -> L4d
            int r4 = r3 - r5
            r5 = 0
            kotlin.collections.ArraysKt.fill(r10, r5, r4, r3)     // Catch: java.lang.Throwable -> L4d
            r2.setSize(r4)     // Catch: java.lang.Throwable -> L4d
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4d
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L4d:
            r10 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r10
    }

    private final java.lang.Void report() {
            r1 = this;
            java.lang.String r0 = "Unexpected notification"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    private final void sendNotifications() {
            r2 = this;
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r0 = r2.onChangedExecutor
            androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1 r1 = new androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1
            r1.<init>(r2)
            r0.invoke(r1)
            return
    }

    public final void clear() {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r5.observedScopeMaps
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r1 = r5.observedScopeMaps     // Catch: java.lang.Throwable -> L1f
            int r2 = r1.getSize()     // Catch: java.lang.Throwable -> L1f
            if (r2 <= 0) goto L1b
            java.lang.Object[] r1 = r1.getContent()     // Catch: java.lang.Throwable -> L1f
            r3 = 0
        L10:
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L1f
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r4 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r4     // Catch: java.lang.Throwable -> L1f
            r4.clear()     // Catch: java.lang.Throwable -> L1f
            int r3 = r3 + 1
            if (r3 < r2) goto L10
        L1b:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)
            return
        L1f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void clear(java.lang.Object r9) {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r8.observedScopeMaps
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r1 = r8.observedScopeMaps     // Catch: java.lang.Throwable -> L45
            int r2 = r1.getSize()     // Catch: java.lang.Throwable -> L45
            r3 = 0
            r4 = r3
        Lb:
            if (r3 >= r2) goto L34
            java.lang.Object[] r5 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            r5 = r5[r3]     // Catch: java.lang.Throwable -> L45
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r5 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r5     // Catch: java.lang.Throwable -> L45
            r5.clearScopeObservations(r9)     // Catch: java.lang.Throwable -> L45
            boolean r5 = r5.hasScopeObservations()     // Catch: java.lang.Throwable -> L45
            if (r5 != 0) goto L21
            int r4 = r4 + 1
            goto L31
        L21:
            if (r4 <= 0) goto L31
            java.lang.Object[] r5 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            int r6 = r3 - r4
            java.lang.Object[] r7 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            r7 = r7[r3]     // Catch: java.lang.Throwable -> L45
            r5[r6] = r7     // Catch: java.lang.Throwable -> L45
        L31:
            int r3 = r3 + 1
            goto Lb
        L34:
            java.lang.Object[] r9 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            int r3 = r2 - r4
            r4 = 0
            kotlin.collections.ArraysKt.fill(r9, r4, r3, r2)     // Catch: java.lang.Throwable -> L45
            r1.setSize(r3)     // Catch: java.lang.Throwable -> L45
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            monitor-exit(r0)
            return
        L45:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    public final void clearIf(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r9) {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r8.observedScopeMaps
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r1 = r8.observedScopeMaps     // Catch: java.lang.Throwable -> L45
            int r2 = r1.getSize()     // Catch: java.lang.Throwable -> L45
            r3 = 0
            r4 = r3
        Lb:
            if (r3 >= r2) goto L34
            java.lang.Object[] r5 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            r5 = r5[r3]     // Catch: java.lang.Throwable -> L45
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r5 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r5     // Catch: java.lang.Throwable -> L45
            r5.removeScopeIf(r9)     // Catch: java.lang.Throwable -> L45
            boolean r5 = r5.hasScopeObservations()     // Catch: java.lang.Throwable -> L45
            if (r5 != 0) goto L21
            int r4 = r4 + 1
            goto L31
        L21:
            if (r4 <= 0) goto L31
            java.lang.Object[] r5 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            int r6 = r3 - r4
            java.lang.Object[] r7 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            r7 = r7[r3]     // Catch: java.lang.Throwable -> L45
            r5[r6] = r7     // Catch: java.lang.Throwable -> L45
        L31:
            int r3 = r3 + 1
            goto Lb
        L34:
            java.lang.Object[] r9 = r1.getContent()     // Catch: java.lang.Throwable -> L45
            int r3 = r2 - r4
            r4 = 0
            kotlin.collections.ArraysKt.fill(r9, r4, r3, r2)     // Catch: java.lang.Throwable -> L45
            r1.setSize(r3)     // Catch: java.lang.Throwable -> L45
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L45
            monitor-exit(r0)
            return
        L45:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    public final void notifyChanges(java.util.Set<? extends java.lang.Object> r2, androidx.compose.runtime.snapshots.Snapshot r3) {
            r1 = this;
            kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit> r0 = r1.applyObserver
            r0.invoke(r2, r3)
            return
    }

    public final <T> void observeReads(T r9, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r10, kotlin.jvm.functions.Function0<kotlin.Unit> r11) {
            r8 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap> r0 = r8.observedScopeMaps
            monitor-enter(r0)
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r10 = r8.ensureMap(r10)     // Catch: java.lang.Throwable -> L75
            monitor-exit(r0)
            boolean r0 = r8.isPaused
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r1 = r8.currentMap
            long r2 = r8.currentMapThreadId
            r4 = -1
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 0
            if (r4 == 0) goto L57
            long r6 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 != 0) goto L1f
            r4 = 1
            goto L20
        L1f:
            r4 = r5
        L20:
            if (r4 != 0) goto L57
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Detected multithreaded access to SnapshotStateObserver: previousThreadId="
            r4.<init>(r6)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r6 = "), currentThread={id="
            java.lang.StringBuilder r4 = r4.append(r6)
            long r6 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r6 = ", name="
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r6 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadName()
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r6 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread."
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r4)
        L57:
            r8.isPaused = r5     // Catch: java.lang.Throwable -> L6d
            r8.currentMap = r10     // Catch: java.lang.Throwable -> L6d
            long r4 = androidx.compose.runtime.ActualJvm_jvmKt.currentThreadId()     // Catch: java.lang.Throwable -> L6d
            r8.currentMapThreadId = r4     // Catch: java.lang.Throwable -> L6d
            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r4 = r8.readObserver     // Catch: java.lang.Throwable -> L6d
            r10.observe(r9, r4, r11)     // Catch: java.lang.Throwable -> L6d
            r8.currentMap = r1
            r8.isPaused = r0
            r8.currentMapThreadId = r2
            return
        L6d:
            r9 = move-exception
            r8.currentMap = r1
            r8.isPaused = r0
            r8.currentMapThreadId = r2
            throw r9
        L75:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    public final void start() {
            r2 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            kotlin.jvm.functions.Function2<java.util.Set<? extends java.lang.Object>, androidx.compose.runtime.snapshots.Snapshot, kotlin.Unit> r1 = r2.applyObserver
            androidx.compose.runtime.snapshots.ObserverHandle r0 = r0.registerApplyObserver(r1)
            r2.applyUnsubscribe = r0
            return
    }

    public final void stop() {
            r1 = this;
            androidx.compose.runtime.snapshots.ObserverHandle r0 = r1.applyUnsubscribe
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            return
    }

    @kotlin.Deprecated(message = "Replace with Snapshot.withoutReadObservation()", replaceWith = @kotlin.ReplaceWith(expression = "Snapshot.withoutReadObservation(block)", imports = {"androidx.compose.runtime.snapshots.Snapshot"}))
    public final void withNoObservations(kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r2 = this;
            boolean r0 = r2.isPaused
            r1 = 1
            r2.isPaused = r1
            r3.invoke()     // Catch: java.lang.Throwable -> Lb
            r2.isPaused = r0
            return
        Lb:
            r3 = move-exception
            r2.isPaused = r0
            throw r3
    }
}
