package androidx.compose.foundation.gestures;
/* compiled from: TransformableState.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001BR\u0012K\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\u0010\fJ?\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001c¢\u0006\u0002\b\u001fH\u0096@¢\u0006\u0002\u0010 R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000RV\u0010\u0002\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/foundation/gestures/DefaultTransformableState;", "Landroidx/compose/foundation/gestures/TransformableState;", "onTransformation", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "zoomChange", "Landroidx/compose/ui/geometry/Offset;", "panChange", "rotationChange", "", "(Lkotlin/jvm/functions/Function3;)V", "isTransformInProgress", "", "()Z", "isTransformingState", "Landroidx/compose/runtime/MutableState;", "getOnTransformation", "()Lkotlin/jvm/functions/Function3;", "transformMutex", "Landroidx/compose/foundation/MutatorMutex;", "transformScope", "Landroidx/compose/foundation/gestures/TransformScope;", "transform", "transformPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultTransformableState implements androidx.compose.foundation.gestures.TransformableState {
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isTransformingState;
    private final kotlin.jvm.functions.Function3<java.lang.Float, androidx.compose.ui.geometry.Offset, java.lang.Float, kotlin.Unit> onTransformation;
    private final androidx.compose.foundation.MutatorMutex transformMutex;
    private final androidx.compose.foundation.gestures.TransformScope transformScope;

    public DefaultTransformableState(kotlin.jvm.functions.Function3<? super java.lang.Float, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Float, kotlin.Unit> r3) {
            r2 = this;
            r2.<init>()
            r2.onTransformation = r3
            androidx.compose.foundation.gestures.DefaultTransformableState$transformScope$1 r3 = new androidx.compose.foundation.gestures.DefaultTransformableState$transformScope$1
            r3.<init>(r2)
            androidx.compose.foundation.gestures.TransformScope r3 = (androidx.compose.foundation.gestures.TransformScope) r3
            r2.transformScope = r3
            androidx.compose.foundation.MutatorMutex r3 = new androidx.compose.foundation.MutatorMutex
            r3.<init>()
            r2.transformMutex = r3
            r3 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.isTransformingState = r3
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.MutatorMutex access$getTransformMutex$p(androidx.compose.foundation.gestures.DefaultTransformableState r0) {
            androidx.compose.foundation.MutatorMutex r0 = r0.transformMutex
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.TransformScope access$getTransformScope$p(androidx.compose.foundation.gestures.DefaultTransformableState r0) {
            androidx.compose.foundation.gestures.TransformScope r0 = r0.transformScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.MutableState access$isTransformingState$p(androidx.compose.foundation.gestures.DefaultTransformableState r0) {
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r0.isTransformingState
            return r0
    }

    public final kotlin.jvm.functions.Function3<java.lang.Float, androidx.compose.ui.geometry.Offset, java.lang.Float, kotlin.Unit> getOnTransformation() {
            r1 = this;
            kotlin.jvm.functions.Function3<java.lang.Float, androidx.compose.ui.geometry.Offset, java.lang.Float, kotlin.Unit> r0 = r1.onTransformation
            return r0
    }

    @Override // androidx.compose.foundation.gestures.TransformableState
    public boolean isTransformInProgress() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1.isTransformingState
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.TransformableState
    public java.lang.Object transform(androidx.compose.foundation.MutatePriority r3, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.TransformScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.DefaultTransformableState$transform$2 r0 = new androidx.compose.foundation.gestures.DefaultTransformableState$transform$2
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
