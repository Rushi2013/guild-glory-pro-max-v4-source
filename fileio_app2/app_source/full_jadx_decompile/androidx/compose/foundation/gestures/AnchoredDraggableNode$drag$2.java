package androidx.compose.foundation.gestures;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "it", "Landroidx/compose/foundation/gestures/DraggableAnchors;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableNode$drag$2<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $forEachDelta;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableNode<T> this$0;


    AnchoredDraggableNode$drag$2(kotlin.jvm.functions.Function2<? super kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2> r3) {
            r0 = this;
            r0.$forEachDelta = r1
            r0.this$0 = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    public final java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r3, androidx.compose.foundation.gestures.DraggableAnchors<T> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2 r4 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2
            kotlin.jvm.functions.Function2<kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent$DragDelta, kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r2.$forEachDelta
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1 = r2.this$0
            r4.<init>(r0, r1, r5)
            r4.L$0 = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = r4.invokeSuspend(r3)
            return r3
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            androidx.compose.foundation.gestures.AnchoredDragScope r1 = (androidx.compose.foundation.gestures.AnchoredDragScope) r1
            androidx.compose.foundation.gestures.DraggableAnchors r2 = (androidx.compose.foundation.gestures.DraggableAnchors) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke(r1, r2, r3)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.foundation.gestures.AnchoredDragScope r6 = (androidx.compose.foundation.gestures.AnchoredDragScope) r6
            kotlin.jvm.functions.Function2<kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent$DragDelta, kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r5.$forEachDelta
            androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2$1 r3 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2$1
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r4 = r5.this$0
            r3.<init>(r4, r6)
            r5.label = r2
            java.lang.Object r6 = r1.invoke(r3, r5)
            if (r6 != r0) goto L30
            return r0
        L30:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
