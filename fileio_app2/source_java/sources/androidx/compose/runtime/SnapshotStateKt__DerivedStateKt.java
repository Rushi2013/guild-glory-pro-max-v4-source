package androidx.compose.runtime;
/* compiled from: DerivedState.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000\u001a\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0007\u001a0\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0007\u001a0\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0014\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000e0\nH\u0080\b\u001a*\u0010\u0017\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\b0\u0018H\u0082\b¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"calculationBlockNestedLevel", "Landroidx/compose/runtime/SnapshotThreadLocal;", "Landroidx/compose/runtime/internal/IntRef;", "derivedStateObservers", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/DerivedStateObserver;", "derivedStateOf", "Landroidx/compose/runtime/State;", "T", "calculation", "Lkotlin/Function0;", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "notifyObservers", "R", "derivedState", "Landroidx/compose/runtime/DerivedState;", "block", "notifyObservers$SnapshotStateKt__DerivedStateKt", "(Landroidx/compose/runtime/DerivedState;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "observeDerivedStateRecalculations", "", "observer", "withCalculationNestedLevel", "Lkotlin/Function1;", "withCalculationNestedLevel$SnapshotStateKt__DerivedStateKt", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotStateKt__DerivedStateKt {
    private static final androidx.compose.runtime.SnapshotThreadLocal<androidx.compose.runtime.internal.IntRef> calculationBlockNestedLevel = null;
    private static final androidx.compose.runtime.SnapshotThreadLocal<androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver>> derivedStateObservers = null;

    static {
            androidx.compose.runtime.SnapshotThreadLocal r0 = new androidx.compose.runtime.SnapshotThreadLocal
            r0.<init>()
            androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel = r0
            androidx.compose.runtime.SnapshotThreadLocal r0 = new androidx.compose.runtime.SnapshotThreadLocal
            r0.<init>()
            androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.derivedStateObservers = r0
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.SnapshotThreadLocal access$getCalculationBlockNestedLevel$p() {
            androidx.compose.runtime.SnapshotThreadLocal<androidx.compose.runtime.internal.IntRef> r0 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel
            return r0
    }

    public static final androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver> derivedStateObservers() {
            androidx.compose.runtime.SnapshotThreadLocal<androidx.compose.runtime.collection.MutableVector<androidx.compose.runtime.DerivedStateObserver>> r0 = androidx.compose.runtime.SnapshotStateKt__DerivedStateKt.derivedStateObservers
            java.lang.Object r1 = r0.get()
            androidx.compose.runtime.collection.MutableVector r1 = (androidx.compose.runtime.collection.MutableVector) r1
            if (r1 != 0) goto L15
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 0
            androidx.compose.runtime.DerivedStateObserver[] r3 = new androidx.compose.runtime.DerivedStateObserver[r2]
            r1.<init>(r3, r2)
            r0.set(r1)
        L15:
            return r1
    }

    public static final <T> androidx.compose.runtime.State<T> derivedStateOf(androidx.compose.runtime.SnapshotMutationPolicy<T> r1, kotlin.jvm.functions.Function0<? extends T> r2) {
            androidx.compose.runtime.DerivedSnapshotState r0 = new androidx.compose.runtime.DerivedSnapshotState
            r0.<init>(r2, r1)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> derivedStateOf(kotlin.jvm.functions.Function0<? extends T> r2) {
            androidx.compose.runtime.DerivedSnapshotState r0 = new androidx.compose.runtime.DerivedSnapshotState
            r1 = 0
            r0.<init>(r2, r1)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    private static final <R> R notifyObservers$SnapshotStateKt__DerivedStateKt(androidx.compose.runtime.DerivedState<?> r7, kotlin.jvm.functions.Function0<? extends R> r8) {
            androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
            int r1 = r0.getSize()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L1b
            java.lang.Object[] r4 = r0.getContent()
            r5 = r2
        L11:
            r6 = r4[r5]
            androidx.compose.runtime.DerivedStateObserver r6 = (androidx.compose.runtime.DerivedStateObserver) r6
            r6.start(r7)
            int r5 = r5 + r3
            if (r5 < r1) goto L11
        L1b:
            java.lang.Object r8 = r8.invoke()     // Catch: java.lang.Throwable -> L3a
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            int r1 = r0.getSize()
            if (r1 <= 0) goto L36
            java.lang.Object[] r0 = r0.getContent()
        L2c:
            r4 = r0[r2]
            androidx.compose.runtime.DerivedStateObserver r4 = (androidx.compose.runtime.DerivedStateObserver) r4
            r4.done(r7)
            int r2 = r2 + r3
            if (r2 < r1) goto L2c
        L36:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return r8
        L3a:
            r8 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            int r1 = r0.getSize()
            if (r1 <= 0) goto L53
            java.lang.Object[] r0 = r0.getContent()
        L48:
            r4 = r0[r2]
            androidx.compose.runtime.DerivedStateObserver r4 = (androidx.compose.runtime.DerivedStateObserver) r4
            r4.done(r7)
            int r2 = r2 + r3
            if (r2 >= r1) goto L53
            goto L48
        L53:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r8
    }

    public static final <R> void observeDerivedStateRecalculations(androidx.compose.runtime.DerivedStateObserver r2, kotlin.jvm.functions.Function0<? extends R> r3) {
            androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()
            r1 = 1
            r0.add(r2)     // Catch: java.lang.Throwable -> L1a
            r3.invoke()     // Catch: java.lang.Throwable -> L1a
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            int r2 = r0.getSize()
            int r2 = r2 - r1
            r0.removeAt(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L1a:
            r2 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            int r3 = r0.getSize()
            int r3 = r3 - r1
            r0.removeAt(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r2
    }

    private static final <T> T withCalculationNestedLevel$SnapshotStateKt__DerivedStateKt(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.internal.IntRef, ? extends T> r2) {
            androidx.compose.runtime.SnapshotThreadLocal r0 = access$getCalculationBlockNestedLevel$p()
            java.lang.Object r0 = r0.get()
            androidx.compose.runtime.internal.IntRef r0 = (androidx.compose.runtime.internal.IntRef) r0
            if (r0 != 0) goto L19
            androidx.compose.runtime.internal.IntRef r0 = new androidx.compose.runtime.internal.IntRef
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.SnapshotThreadLocal r1 = access$getCalculationBlockNestedLevel$p()
            r1.set(r0)
        L19:
            java.lang.Object r2 = r2.invoke(r0)
            return r2
    }
}
