package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0004H\u0016J?\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0013¢\u0006\u0002\b\u0016H\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/gestures/DefaultDraggableState;", "Landroidx/compose/foundation/gestures/DraggableState;", "onDelta", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function1;)V", "dragScope", "Landroidx/compose/foundation/gestures/DragScope;", "getOnDelta", "()Lkotlin/jvm/functions/Function1;", "scrollMutex", "Landroidx/compose/foundation/MutatorMutex;", "dispatchRawDelta", "delta", "drag", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDraggableState implements androidx.compose.foundation.gestures.DraggableState {
    private final androidx.compose.foundation.gestures.DragScope dragScope;
    private final kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> onDelta;
    private final androidx.compose.foundation.MutatorMutex scrollMutex;

    public DefaultDraggableState(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.onDelta = r1
            androidx.compose.foundation.gestures.DefaultDraggableState$dragScope$1 r1 = new androidx.compose.foundation.gestures.DefaultDraggableState$dragScope$1
            r1.<init>(r0)
            androidx.compose.foundation.gestures.DragScope r1 = (androidx.compose.foundation.gestures.DragScope) r1
            r0.dragScope = r1
            androidx.compose.foundation.MutatorMutex r1 = new androidx.compose.foundation.MutatorMutex
            r1.<init>()
            r0.scrollMutex = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.DragScope access$getDragScope$p(androidx.compose.foundation.gestures.DefaultDraggableState r0) {
            androidx.compose.foundation.gestures.DragScope r0 = r0.dragScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.MutatorMutex access$getScrollMutex$p(androidx.compose.foundation.gestures.DefaultDraggableState r0) {
            androidx.compose.foundation.MutatorMutex r0 = r0.scrollMutex
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public void dispatchRawDelta(float r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r0 = r1.onDelta
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.invoke(r2)
            return
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public java.lang.Object drag(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.DragScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.DefaultDraggableState$drag$2 r0 = new androidx.compose.foundation.gestures.DefaultDraggableState$drag$2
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

    public final kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> getOnDelta() {
            r1 = this;
            kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> r0 = r1.onDelta
            return r0
    }
}
