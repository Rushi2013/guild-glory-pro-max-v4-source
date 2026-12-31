package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DraggableNode$onDragStopped$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $velocity;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.DraggableNode this$0;

    DraggableNode$onDragStopped$1(androidx.compose.foundation.gestures.DraggableNode r1, long r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$velocity = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1
            androidx.compose.foundation.gestures.DraggableNode r1 = r4.this$0
            long r2 = r4.$velocity
            r0.<init>(r1, r2, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1 r1 = (androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            androidx.compose.foundation.gestures.DraggableNode r1 = r6.this$0
            kotlin.jvm.functions.Function3 r1 = androidx.compose.foundation.gestures.DraggableNode.access$getOnDragStopped$p(r1)
            androidx.compose.foundation.gestures.DraggableNode r3 = r6.this$0
            long r4 = r6.$velocity
            long r3 = androidx.compose.foundation.gestures.DraggableNode.m450access$reverseIfNeededAH228Gc(r3, r4)
            androidx.compose.foundation.gestures.DraggableNode r5 = r6.this$0
            androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.DraggableNode.access$getOrientation$p(r5)
            float r3 = androidx.compose.foundation.gestures.DraggableKt.m444access$toFloatsFctU(r3, r5)
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
            r6.label = r2
            java.lang.Object r7 = r1.invoke(r7, r3, r6)
            if (r7 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
