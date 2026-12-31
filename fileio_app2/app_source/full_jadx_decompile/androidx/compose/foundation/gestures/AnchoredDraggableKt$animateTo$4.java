package androidx.compose.foundation.gestures;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "latestTarget"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", i = {}, l = {1022}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableKt$animateTo$4<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState<T> $this_animateTo;
    private /* synthetic */ java.lang.Object L$0;
    /* synthetic */ java.lang.Object L$1;
    /* synthetic */ java.lang.Object L$2;
    int label;

    AnchoredDraggableKt$animateTo$4(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4> r2) {
            r0 = this;
            r0.$this_animateTo = r1
            r1 = 4
            r0.<init>(r1, r2)
            return
    }

    public final java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r3, androidx.compose.foundation.gestures.DraggableAnchors<T> r4, T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r2.$this_animateTo
            r0.<init>(r1, r6)
            r0.L$0 = r3
            r0.L$1 = r4
            r0.L$2 = r5
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = r0.invokeSuspend(r3)
            return r3
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r1, java.lang.Object r2, java.lang.Object r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            androidx.compose.foundation.gestures.AnchoredDragScope r1 = (androidx.compose.foundation.gestures.AnchoredDragScope) r1
            androidx.compose.foundation.gestures.DraggableAnchors r2 = (androidx.compose.foundation.gestures.DraggableAnchors) r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r1 = r0.invoke(r1, r2, r3, r4)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r10)
            goto L3d
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            r5 = r10
            androidx.compose.foundation.gestures.AnchoredDragScope r5 = (androidx.compose.foundation.gestures.AnchoredDragScope) r5
            java.lang.Object r10 = r9.L$1
            r6 = r10
            androidx.compose.foundation.gestures.DraggableAnchors r6 = (androidx.compose.foundation.gestures.DraggableAnchors) r6
            java.lang.Object r7 = r9.L$2
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r3 = r9.$this_animateTo
            float r4 = r3.getLastVelocity()
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r10 = 0
            r9.L$0 = r10
            r9.L$1 = r10
            r9.label = r2
            java.lang.Object r10 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$animateTo(r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
    }
}
