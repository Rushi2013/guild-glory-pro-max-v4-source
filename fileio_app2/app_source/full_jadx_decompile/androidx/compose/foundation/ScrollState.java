package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010/\u001a\u0002002\u0006\u0010&\u001a\u00020\u00032\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\b02H\u0086@¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0016J?\u00106\u001a\u0002002\u0006\u00107\u001a\u0002082'\u00109\u001a#\b\u0001\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u0002000<\u0012\u0006\u0012\u0004\u0018\u00010=0:¢\u0006\u0002\b>H\u0096@¢\u0006\u0002\u0010?J\u0016\u0010@\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010AR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u0014\u0010\u001b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fR\u0014\u0010\u001d\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\fR$\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00038F@@X\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0004R\u000e\u0010$\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010&\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010\u0004R+\u0010+\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00038F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010\u0004¨\u0006C"}, d2 = {"Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "initial", "", "(I)V", "_maxValueState", "Landroidx/compose/runtime/MutableIntState;", "accumulator", "", "canScrollBackward", "", "getCanScrollBackward", "()Z", "canScrollBackward$delegate", "Landroidx/compose/runtime/State;", "canScrollForward", "getCanScrollForward", "canScrollForward$delegate", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/InteractionSource;", "internalInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInternalInteractionSource$foundation_release", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "isScrollInProgress", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "newMax", "maxValue", "getMaxValue", "()I", "setMaxValue$foundation_release", "scrollableState", "<set-?>", "value", "getValue", "setValue", "value$delegate", "Landroidx/compose/runtime/MutableIntState;", "viewportSize", "getViewportSize", "setViewportSize$foundation_release", "viewportSize$delegate", "animateScrollTo", "", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(ILandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "delta", "scroll", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollTo", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.ScrollState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.ScrollState, ?> Saver = null;
    private androidx.compose.runtime.MutableIntState _maxValueState;
    private float accumulator;
    private final androidx.compose.runtime.State canScrollBackward$delegate;
    private final androidx.compose.runtime.State canScrollForward$delegate;
    private final androidx.compose.foundation.interaction.MutableInteractionSource internalInteractionSource;
    private final androidx.compose.foundation.gestures.ScrollableState scrollableState;
    private final androidx.compose.runtime.MutableIntState value$delegate;
    private final androidx.compose.runtime.MutableIntState viewportSize$delegate;

    /* compiled from: Scroll.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/ScrollState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/ScrollState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.ScrollState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.ScrollState.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.ScrollState$Companion r0 = new androidx.compose.foundation.ScrollState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.ScrollState.Companion = r0
            androidx.compose.foundation.ScrollState$Companion$Saver$1 r0 = androidx.compose.foundation.ScrollState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.ScrollState$Companion$Saver$2 r1 = androidx.compose.foundation.ScrollState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.foundation.ScrollState.Saver = r0
            return
    }

    public ScrollState(int r1) {
            r0 = this;
            r0.<init>()
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0.value$delegate = r1
            r1 = 0
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0.viewportSize$delegate = r1
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r0.internalInteractionSource = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            androidx.compose.runtime.MutableIntState r1 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0._maxValueState = r1
            androidx.compose.foundation.ScrollState$scrollableState$1 r1 = new androidx.compose.foundation.ScrollState$scrollableState$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.foundation.gestures.ScrollableState r1 = androidx.compose.foundation.gestures.ScrollableStateKt.ScrollableState(r1)
            r0.scrollableState = r1
            androidx.compose.foundation.ScrollState$canScrollForward$2 r1 = new androidx.compose.foundation.ScrollState$canScrollForward$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.canScrollForward$delegate = r1
            androidx.compose.foundation.ScrollState$canScrollBackward$2 r1 = new androidx.compose.foundation.ScrollState$canScrollBackward$2
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.canScrollBackward$delegate = r1
            return
    }

    public static final /* synthetic */ float access$getAccumulator$p(androidx.compose.foundation.ScrollState r0) {
            float r0 = r0.accumulator
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.ScrollState, ?> r0 = androidx.compose.foundation.ScrollState.Saver
            return r0
    }

    public static final /* synthetic */ void access$setAccumulator$p(androidx.compose.foundation.ScrollState r0, float r1) {
            r0.accumulator = r1
            return
    }

    public static final /* synthetic */ void access$setValue(androidx.compose.foundation.ScrollState r0, int r1) {
            r0.setValue(r1)
            return
    }

    public static /* synthetic */ java.lang.Object animateScrollTo$default(androidx.compose.foundation.ScrollState r6, int r7, androidx.compose.animation.core.AnimationSpec r8, kotlin.coroutines.Continuation r9, int r10, java.lang.Object r11) {
            r10 = r10 & 2
            if (r10 == 0) goto L11
            androidx.compose.animation.core.SpringSpec r8 = new androidx.compose.animation.core.SpringSpec
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.animation.core.AnimationSpec r8 = (androidx.compose.animation.core.AnimationSpec) r8
        L11:
            java.lang.Object r6 = r6.animateScrollTo(r7, r8, r9)
            return r6
    }

    private final void setValue(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.value$delegate
            r0.setIntValue(r2)
            return
    }

    public final java.lang.Object animateScrollTo(int r3, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            r0 = r2
            androidx.compose.foundation.gestures.ScrollableState r0 = (androidx.compose.foundation.gestures.ScrollableState) r0
            int r1 = r2.getValue()
            int r3 = r3 - r1
            float r3 = (float) r3
            java.lang.Object r3 = androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy(r0, r3, r4, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L14
            return r3
        L14:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public float dispatchRawDelta(float r2) {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            float r2 = r0.dispatchRawDelta(r2)
            return r2
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollBackward() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.canScrollBackward$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean getCanScrollForward() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.canScrollForward$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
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

    public final int getMaxValue() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1._maxValueState
            int r0 = r0.getIntValue()
            return r0
    }

    public final int getValue() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.value$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    public final int getViewportSize() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.viewportSize$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.isScrollInProgress()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            java.lang.Object r2 = r0.scroll(r2, r3, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public final java.lang.Object scrollTo(int r3, kotlin.coroutines.Continuation<? super java.lang.Float> r4) {
            r2 = this;
            r0 = r2
            androidx.compose.foundation.gestures.ScrollableState r0 = (androidx.compose.foundation.gestures.ScrollableState) r0
            int r1 = r2.getValue()
            int r3 = r3 - r1
            float r3 = (float) r3
            java.lang.Object r3 = androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy(r0, r3, r4)
            return r3
    }

    public final void setMaxValue$foundation_release(int r6) {
            r5 = this;
            androidx.compose.runtime.MutableIntState r0 = r5._maxValueState
            r0.setIntValue(r6)
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto L12
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto L13
        L12:
            r2 = 0
        L13:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            int r4 = r5.getValue()     // Catch: java.lang.Throwable -> L26
            if (r4 <= r6) goto L20
            r5.setValue(r6)     // Catch: java.lang.Throwable -> L26
        L20:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L26
            r0.restoreNonObservable(r1, r3, r2)
            return
        L26:
            r6 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r6
    }

    public final void setViewportSize$foundation_release(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.viewportSize$delegate
            r0.setIntValue(r2)
            return
    }
}
