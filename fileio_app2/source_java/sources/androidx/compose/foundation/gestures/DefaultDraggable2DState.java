package androidx.compose.foundation.gestures;
/* compiled from: Draggable2D.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132'\u0010\u0014\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015¢\u0006\u0002\b\u0018H\u0096@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/gestures/DefaultDraggable2DState;", "Landroidx/compose/foundation/gestures/Draggable2DState;", "onDelta", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "(Lkotlin/jvm/functions/Function1;)V", "drag2DMutex", "Landroidx/compose/foundation/MutatorMutex;", "drag2DScope", "Landroidx/compose/foundation/gestures/Drag2DScope;", "getOnDelta", "()Lkotlin/jvm/functions/Function1;", "dispatchRawDelta", "delta", "dispatchRawDelta-k-4lQ0M", "(J)V", "drag", "dragPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDraggable2DState implements androidx.compose.foundation.gestures.Draggable2DState {
    private final androidx.compose.foundation.MutatorMutex drag2DMutex;
    private final androidx.compose.foundation.gestures.Drag2DScope drag2DScope;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> onDelta;

    public DefaultDraggable2DState(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.onDelta = r1
            androidx.compose.foundation.gestures.DefaultDraggable2DState$drag2DScope$1 r1 = new androidx.compose.foundation.gestures.DefaultDraggable2DState$drag2DScope$1
            r1.<init>(r0)
            androidx.compose.foundation.gestures.Drag2DScope r1 = (androidx.compose.foundation.gestures.Drag2DScope) r1
            r0.drag2DScope = r1
            androidx.compose.foundation.MutatorMutex r1 = new androidx.compose.foundation.MutatorMutex
            r1.<init>()
            r0.drag2DMutex = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.MutatorMutex access$getDrag2DMutex$p(androidx.compose.foundation.gestures.DefaultDraggable2DState r0) {
            androidx.compose.foundation.MutatorMutex r0 = r0.drag2DMutex
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.Drag2DScope access$getDrag2DScope$p(androidx.compose.foundation.gestures.DefaultDraggable2DState r0) {
            androidx.compose.foundation.gestures.Drag2DScope r0 = r0.drag2DScope
            return r0
    }

    @Override // androidx.compose.foundation.gestures.Draggable2DState
    /* renamed from: dispatchRawDelta-k-4lQ0M  reason: not valid java name */
    public void mo402dispatchRawDeltak4lQ0M(long r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r0 = r1.onDelta
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.invoke(r2)
            return
    }

    @Override // androidx.compose.foundation.gestures.Draggable2DState
    public java.lang.Object drag(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.Drag2DScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2 r0 = new androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2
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

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> getOnDelta() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, kotlin.Unit> r0 = r1.onDelta
            return r0
    }
}
