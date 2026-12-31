package androidx.compose.ui.node;
/* compiled from: OwnerSnapshotObserver.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B.\u0012'\u0010\u0002\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\u0016J\r\u0010\u0017\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J-\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b\u001eJ-\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b J-\u0010!\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b\"JC\u0010#\u001a\u00020\u0005\"\b\b\u0000\u0010$*\u00020%2\u0006\u0010\u0015\u001a\u0002H$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H$\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u0005H\u0000¢\u0006\u0002\b,J\r\u0010-\u001a\u00020\u0005H\u0000¢\u0006\u0002\b.R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Landroidx/compose/ui/node/OwnerSnapshotObserver;", "", "onChangedExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "(Lkotlin/jvm/functions/Function1;)V", "observer", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "onCommitAffectingLayout", "Landroidx/compose/ui/node/LayoutNode;", "onCommitAffectingLayoutModifier", "onCommitAffectingLayoutModifierInLookahead", "onCommitAffectingLookahead", "onCommitAffectingLookaheadMeasure", "onCommitAffectingMeasure", "onCommitAffectingSemantics", "clear", "target", "clear$ui_release", "clearInvalidObservations", "clearInvalidObservations$ui_release", "observeLayoutModifierSnapshotReads", "node", "affectsLookahead", "", "block", "observeLayoutModifierSnapshotReads$ui_release", "observeLayoutSnapshotReads", "observeLayoutSnapshotReads$ui_release", "observeMeasureSnapshotReads", "observeMeasureSnapshotReads$ui_release", "observeReads", "T", "Landroidx/compose/ui/node/OwnerScope;", "onChanged", "observeReads$ui_release", "(Landroidx/compose/ui/node/OwnerScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "observeSemanticsReads", "observeSemanticsReads$ui_release", "startObserving", "startObserving$ui_release", "stopObserving", "stopObserving$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OwnerSnapshotObserver {
    public static final int $stable = 0;
    private final androidx.compose.runtime.snapshots.SnapshotStateObserver observer;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingLayout;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingLayoutModifier;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingLayoutModifierInLookahead;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingLookahead;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingLookaheadMeasure;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingMeasure;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> onCommitAffectingSemantics;

    static {
            int r0 = androidx.compose.runtime.snapshots.SnapshotStateObserver.$stable
            androidx.compose.ui.node.OwnerSnapshotObserver.$stable = r0
            return
    }

    public OwnerSnapshotObserver(kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = new androidx.compose.runtime.snapshots.SnapshotStateObserver
            r0.<init>(r2)
            r1.observer = r0
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingLookaheadMeasure = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingMeasure = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingSemantics = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingLayout = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingLayoutModifier = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingLayoutModifierInLookahead = r2
            androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1 r2 = androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.onCommitAffectingLookahead = r2
            return
    }

    public static /* synthetic */ void observeLayoutModifierSnapshotReads$ui_release$default(androidx.compose.ui.node.OwnerSnapshotObserver r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 1
        L5:
            r0.observeLayoutModifierSnapshotReads$ui_release(r1, r2, r3)
            return
    }

    public static /* synthetic */ void observeLayoutSnapshotReads$ui_release$default(androidx.compose.ui.node.OwnerSnapshotObserver r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 1
        L5:
            r0.observeLayoutSnapshotReads$ui_release(r1, r2, r3)
            return
    }

    public static /* synthetic */ void observeMeasureSnapshotReads$ui_release$default(androidx.compose.ui.node.OwnerSnapshotObserver r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 1
        L5:
            r0.observeMeasureSnapshotReads$ui_release(r1, r2, r3)
            return
    }

    public final void clear$ui_release(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.observer
            r0.clear(r2)
            return
    }

    public final void clearInvalidObservations$ui_release() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r2.observer
            androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1 r1 = androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.clearIf(r1)
            return
    }

    public final void observeLayoutModifierSnapshotReads$ui_release(androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            if (r2 == 0) goto L10
            androidx.compose.ui.node.LayoutNode r2 = r1.getLookaheadRoot$ui_release()
            if (r2 == 0) goto L10
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingLayoutModifierInLookahead
            r0.observeReads$ui_release(r1, r2, r3)
            goto L17
        L10:
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingLayoutModifier
            r0.observeReads$ui_release(r1, r2, r3)
        L17:
            return
    }

    public final void observeLayoutSnapshotReads$ui_release(androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            if (r2 == 0) goto L10
            androidx.compose.ui.node.LayoutNode r2 = r1.getLookaheadRoot$ui_release()
            if (r2 == 0) goto L10
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingLookahead
            r0.observeReads$ui_release(r1, r2, r3)
            goto L17
        L10:
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingLayout
            r0.observeReads$ui_release(r1, r2, r3)
        L17:
            return
    }

    public final void observeMeasureSnapshotReads$ui_release(androidx.compose.ui.node.LayoutNode r1, boolean r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            if (r2 == 0) goto L10
            androidx.compose.ui.node.LayoutNode r2 = r1.getLookaheadRoot$ui_release()
            if (r2 == 0) goto L10
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingLookaheadMeasure
            r0.observeReads$ui_release(r1, r2, r3)
            goto L17
        L10:
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r2 = r0.onCommitAffectingMeasure
            r0.observeReads$ui_release(r1, r2, r3)
        L17:
            return
    }

    public final <T extends androidx.compose.ui.node.OwnerScope> void observeReads$ui_release(T r2, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.observer
            r0.observeReads(r2, r3, r4)
            return
    }

    public final void observeSemanticsReads$ui_release(androidx.compose.ui.node.LayoutNode r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.ui.node.OwnerScope r2 = (androidx.compose.ui.node.OwnerScope) r2
            kotlin.jvm.functions.Function1<androidx.compose.ui.node.LayoutNode, kotlin.Unit> r0 = r1.onCommitAffectingSemantics
            r1.observeReads$ui_release(r2, r0, r3)
            return
    }

    public final void startObserving$ui_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.observer
            r0.start()
            return
    }

    public final void stopObserving$ui_release() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.observer
            r0.stop()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.observer
            r0.clear()
            return
    }
}
