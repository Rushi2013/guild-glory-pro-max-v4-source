package androidx.compose.animation;
/* compiled from: SharedElement.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020#J\b\u0010/\u001a\u00020\u0013H\u0002J\u0006\u00100\u001a\u00020\u0013J(\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206ø\u0001\u0000¢\u0006\u0004\b7\u00108J\u0006\u00109\u001a\u00020\u001eJ\u000e\u0010:\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020#J\u0006\u0010+\u001a\u00020\u001eJ\u0006\u0010;\u001a\u00020\u001eR/\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR/\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\n\"\u0004\b\u0011\u0010\fR+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010&\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b'\u0010\nR\"\u0010(\u001a\u0004\u0018\u00010#2\b\u0010\u0006\u001a\u0004\u0018\u00010#@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u001e0,X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<"}, d2 = {"Landroidx/compose/animation/SharedElement;", "", "key", "scope", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "(Ljava/lang/Object;Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "<set-?>", "Landroidx/compose/ui/geometry/Rect;", "_targetBounds", "get_targetBounds", "()Landroidx/compose/ui/geometry/Rect;", "set_targetBounds", "(Landroidx/compose/ui/geometry/Rect;)V", "_targetBounds$delegate", "Landroidx/compose/runtime/MutableState;", "currentBounds", "getCurrentBounds", "setCurrentBounds", "currentBounds$delegate", "", "foundMatch", "getFoundMatch", "()Z", "setFoundMatch", "(Z)V", "foundMatch$delegate", "getKey", "()Ljava/lang/Object;", "observingVisibilityChange", "Lkotlin/Function0;", "", "getScope", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "states", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/animation/SharedElementInternalState;", "getStates", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "targetBounds", "getTargetBounds", "targetBoundsProvider", "getTargetBoundsProvider$animation_release", "()Landroidx/compose/animation/SharedElementInternalState;", "updateMatch", "Lkotlin/Function1;", "addState", "sharedElementState", "hasVisibleContent", "isAnimating", "onLookaheadResult", "state", "lookaheadSize", "Landroidx/compose/ui/geometry/Size;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "onLookaheadResult-v_w8tDc", "(Landroidx/compose/animation/SharedElementInternalState;JJ)V", "onSharedTransitionFinished", "removeState", "updateTargetBoundsProvider", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SharedElement {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState _targetBounds$delegate;
    private final androidx.compose.runtime.MutableState currentBounds$delegate;
    private final androidx.compose.runtime.MutableState foundMatch$delegate;
    private final java.lang.Object key;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> observingVisibilityChange;
    private final androidx.compose.animation.SharedTransitionScopeImpl scope;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> states;
    private androidx.compose.animation.SharedElementInternalState targetBoundsProvider;
    private final kotlin.jvm.functions.Function1<androidx.compose.animation.SharedElement, kotlin.Unit> updateMatch;

    static {
            return
    }

    public SharedElement(java.lang.Object r2, androidx.compose.animation.SharedTransitionScopeImpl r3) {
            r1 = this;
            r1.<init>()
            r1.key = r2
            r1.scope = r3
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r1._targetBounds$delegate = r0
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r2, r3, r2)
            r1.foundMatch$delegate = r0
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r1.currentBounds$delegate = r2
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r1.states = r2
            androidx.compose.animation.SharedElement$updateMatch$1 r2 = new androidx.compose.animation.SharedElement$updateMatch$1
            r2.<init>(r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.updateMatch = r2
            androidx.compose.animation.SharedElement$observingVisibilityChange$1 r2 = new androidx.compose.animation.SharedElement$observingVisibilityChange$1
            r2.<init>(r1)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r1.observingVisibilityChange = r2
            return
    }

    public static final /* synthetic */ boolean access$hasVisibleContent(androidx.compose.animation.SharedElement r0) {
            boolean r0 = r0.hasVisibleContent()
            return r0
    }

    private final androidx.compose.ui.geometry.Rect get_targetBounds() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._targetBounds$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
            return r0
    }

    private final boolean hasVisibleContent() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r5.states
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L21
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.SharedElementInternalState r4 = (androidx.compose.animation.SharedElementInternalState) r4
            androidx.compose.animation.BoundsAnimation r4 = r4.getBoundsAnimation()
            boolean r4 = r4.getTarget()
            if (r4 == 0) goto L1e
            r2 = 1
            goto L21
        L1e:
            int r3 = r3 + 1
            goto La
        L21:
            return r2
    }

    private final void setFoundMatch(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.foundMatch$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void set_targetBounds(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._targetBounds$delegate
            r0.setValue(r2)
            return
    }

    public final void addState(androidx.compose.animation.SharedElementInternalState r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r2.states
            r0.add(r3)
            androidx.compose.runtime.snapshots.SnapshotStateObserver r3 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedElement, kotlin.Unit> r0 = r2.updateMatch
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.observingVisibilityChange
            r3.observeReads(r2, r0, r1)
            return
    }

    public final androidx.compose.ui.geometry.Rect getCurrentBounds() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentBounds$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
            return r0
    }

    public final boolean getFoundMatch() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.foundMatch$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    public final androidx.compose.animation.SharedTransitionScopeImpl getScope() {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r1.scope
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> getStates() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r1.states
            return r0
    }

    public final androidx.compose.ui.geometry.Rect getTargetBounds() {
            r5 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r5.targetBoundsProvider
            if (r0 == 0) goto L11
            long r1 = r0.m106calculateLookaheadOffsetF1C5BW0()
            long r3 = r0.m107getNonNullLookaheadSizeNHjbRc()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r1, r3)
            goto L12
        L11:
            r0 = 0
        L12:
            r5.set_targetBounds(r0)
            androidx.compose.ui.geometry.Rect r0 = r5.get_targetBounds()
            return r0
    }

    public final androidx.compose.animation.SharedElementInternalState getTargetBoundsProvider$animation_release() {
            r1 = this;
            androidx.compose.animation.SharedElementInternalState r0 = r1.targetBoundsProvider
            return r0
    }

    public final boolean isAnimating() {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r5.states
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L27
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.animation.SharedElementInternalState r4 = (androidx.compose.animation.SharedElementInternalState) r4
            androidx.compose.animation.BoundsAnimation r4 = r4.getBoundsAnimation()
            boolean r4 = r4.isRunning()
            if (r4 == 0) goto L24
            boolean r0 = r5.getFoundMatch()
            if (r0 == 0) goto L27
            r2 = 1
            goto L27
        L24:
            int r3 = r3 + 1
            goto La
        L27:
            return r2
    }

    /* renamed from: onLookaheadResult-v_w8tDc  reason: not valid java name */
    public final void m105onLookaheadResultv_w8tDc(androidx.compose.animation.SharedElementInternalState r5, long r6, long r8) {
            r4 = this;
            androidx.compose.animation.BoundsAnimation r0 = r5.getBoundsAnimation()
            boolean r0 = r0.getTarget()
            if (r0 == 0) goto L70
            r4.targetBoundsProvider = r5
            androidx.compose.ui.geometry.Rect r5 = r4.get_targetBounds()
            r0 = 0
            if (r5 == 0) goto L1c
            long r1 = r5.m3634getTopLeftF1C5BW0()
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            goto L1d
        L1c:
            r5 = r0
        L1d:
            r1 = 0
            if (r5 != 0) goto L22
            r5 = r1
            goto L2a
        L22:
            long r2 = r5.m3609unboximpl()
            boolean r5 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r2, r8)
        L2a:
            if (r5 == 0) goto L48
            androidx.compose.ui.geometry.Rect r5 = r4.get_targetBounds()
            if (r5 == 0) goto L3a
            long r2 = r5.m3632getSizeNHjbRc()
            androidx.compose.ui.geometry.Size r0 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
        L3a:
            if (r0 != 0) goto L3e
            r5 = r1
            goto L46
        L3e:
            long r2 = r0.m3673unboximpl()
            boolean r5 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r2, r6)
        L46:
            if (r5 != 0) goto L70
        L48:
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r8, r6)
            r4.set_targetBounds(r5)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r6 = r4.states
            java.util.List r6 = (java.util.List) r6
            int r7 = r6.size()
        L57:
            if (r1 >= r7) goto L70
            java.lang.Object r8 = r6.get(r1)
            androidx.compose.animation.SharedElementInternalState r8 = (androidx.compose.animation.SharedElementInternalState) r8
            androidx.compose.animation.BoundsAnimation r8 = r8.getBoundsAnimation()
            androidx.compose.ui.geometry.Rect r9 = r4.getCurrentBounds()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            r8.animate(r9, r5)
            int r1 = r1 + 1
            goto L57
        L70:
            return
    }

    public final void onSharedTransitionFinished() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r2.states
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L10
            boolean r0 = r2.hasVisibleContent()
            if (r0 == 0) goto L10
            goto L11
        L10:
            r1 = 0
        L11:
            r2.setFoundMatch(r1)
            r0 = 0
            r2.set_targetBounds(r0)
            return
    }

    public final void removeState(androidx.compose.animation.SharedElementInternalState r3) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r2.states
            r0.remove(r3)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r3 = r2.states
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L18
            r2.updateMatch()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r3 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            r3.clear(r2)
            goto L23
        L18:
            androidx.compose.runtime.snapshots.SnapshotStateObserver r3 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedElement, kotlin.Unit> r0 = r2.updateMatch
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.observingVisibilityChange
            r3.observeReads(r2, r0, r1)
        L23:
            return
    }

    public final void setCurrentBounds(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentBounds$delegate
            r0.setValue(r2)
            return
    }

    public final void updateMatch() {
            r3 = this;
            boolean r0 = r3.hasVisibleContent()
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r1 = r3.states
            int r1 = r1.size()
            r2 = 1
            if (r1 <= r2) goto L13
            if (r0 == 0) goto L13
            r3.setFoundMatch(r2)
            goto L25
        L13:
            androidx.compose.animation.SharedTransitionScopeImpl r1 = r3.scope
            boolean r1 = r1.isTransitionActive()
            r2 = 0
            if (r1 == 0) goto L22
            if (r0 != 0) goto L25
            r3.setFoundMatch(r2)
            goto L25
        L22:
            r3.setFoundMatch(r2)
        L25:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r3.states
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L3a
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedElement, kotlin.Unit> r1 = r3.updateMatch
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.observingVisibilityChange
            r0.observeReads(r3, r1, r2)
        L3a:
            return
    }

    public final void updateTargetBoundsProvider() {
            r6 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.SharedElementInternalState> r0 = r6.states
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            int r1 = r1 + (-1)
            r2 = 0
            r3 = r2
            if (r1 < 0) goto L26
        Le:
            int r4 = r1 + (-1)
            java.lang.Object r1 = r0.get(r1)
            androidx.compose.animation.SharedElementInternalState r1 = (androidx.compose.animation.SharedElementInternalState) r1
            androidx.compose.animation.BoundsAnimation r5 = r1.getBoundsAnimation()
            boolean r5 = r5.getTarget()
            if (r5 == 0) goto L21
            r3 = r1
        L21:
            if (r4 >= 0) goto L24
            goto L26
        L24:
            r1 = r4
            goto Le
        L26:
            androidx.compose.animation.SharedElementInternalState r0 = r6.targetBoundsProvider
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L2f
            return
        L2f:
            r6.targetBoundsProvider = r3
            r6.set_targetBounds(r2)
            return
    }
}
