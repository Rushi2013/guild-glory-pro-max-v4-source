package androidx.compose.foundation.gestures;
/* compiled from: TapGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TapGestureDetectorKt$NoPressGesture$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int label;

    TapGestureDetectorKt$NoPressGesture$1(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1> r2) {
            r1 = this;
            r0 = 3
            r1.<init>(r0, r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.PressGestureScope r3, androidx.compose.ui.geometry.Offset r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.PressGestureScope r3 = (androidx.compose.foundation.gestures.PressGestureScope) r3
            androidx.compose.ui.geometry.Offset r4 = (androidx.compose.ui.geometry.Offset) r4
            long r0 = r4.m3609unboximpl()
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r3 = r2.m502invoked4ec7I(r3, r0, r5)
            return r3
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final java.lang.Object m502invoked4ec7I(androidx.compose.foundation.gestures.PressGestureScope r1, long r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1 r1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1
            r1.<init>(r4)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto Ld
            kotlin.ResultKt.throwOnFailure(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        Ld:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
