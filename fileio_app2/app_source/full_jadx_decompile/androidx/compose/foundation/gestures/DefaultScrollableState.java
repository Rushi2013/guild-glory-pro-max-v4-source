package androidx.compose.foundation.gestures;
/* compiled from: ScrollableState.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J?\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2'\u0010\u001d\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001e¢\u0006\u0002\b!H\u0096@¢\u0006\u0002\u0010\"R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/compose/foundation/gestures/DefaultScrollableState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "onDelta", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "isLastScrollBackwardState", "Landroidx/compose/runtime/MutableState;", "", "isLastScrollForwardState", "isScrollInProgress", "()Z", "isScrollingState", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "getOnDelta", "()Lkotlin/jvm/functions/Function1;", "scrollMutex", "Landroidx/compose/foundation/MutatorMutex;", "scrollScope", "Landroidx/compose/foundation/gestures/ScrollScope;", "dispatchRawDelta", "delta", "scroll", "", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultScrollableState implements androidx.compose.foundation.gestures.ScrollableState {
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isLastScrollBackwardState;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isLastScrollForwardState;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isScrollingState;
    private final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> onDelta;
    private final androidx.compose.foundation.MutatorMutex scrollMutex;
    private final androidx.compose.foundation.gestures.ScrollScope scrollScope;

    public DefaultScrollableState(kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r4) {
            r3 = this;
            r3.<init>()
            r3.onDelta = r4
            androidx.compose.foundation.gestures.DefaultScrollableState$scrollScope$1 r4 = new androidx.compose.foundation.gestures.DefaultScrollableState$scrollScope$1
            r4.<init>(r3)
            androidx.compose.foundation.gestures.ScrollScope r4 = (androidx.compose.foundation.gestures.ScrollScope) r4
            r3.scrollScope = r4
            androidx.compose.foundation.MutatorMutex r4 = new androidx.compose.foundation.MutatorMutex
            r4.<init>()
            r3.scrollMutex = r4
            r4 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.isScrollingState = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.isLastScrollForwardState = r2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.isLastScrollBackwardState = r4
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.MutatorMutex access$getScrollMutex$p(androidx.compose.foundation.gestures.DefaultScrollableState r0) {
            androidx.compose.foundation.MutatorMutex r0 = r0.scrollMutex
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollScope access$getScrollScope$p(androidx.compose.foundation.gestures.DefaultScrollableState r0) {
            androidx.compose.foundation.gestures.ScrollScope r0 = r0.scrollScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$isLastScrollBackwardState$p(androidx.compose.foundation.gestures.DefaultScrollableState r0) {
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r0.isLastScrollBackwardState
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$isLastScrollForwardState$p(androidx.compose.foundation.gestures.DefaultScrollableState r0) {
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r0.isLastScrollForwardState
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$isScrollingState$p(androidx.compose.foundation.gestures.DefaultScrollableState r0) {
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r0.isScrollingState
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public float dispatchRawDelta(float r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r0 = r1.onDelta
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            return r2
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

    public final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> getOnDelta() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> r0 = r1.onDelta
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.isScrollingState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2 r0 = new androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }
}
