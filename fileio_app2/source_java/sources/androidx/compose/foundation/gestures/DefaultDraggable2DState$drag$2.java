package androidx.compose.foundation.gestures;
/* compiled from: Draggable2D.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2", f = "Draggable2D.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDraggable2DState$drag$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.Drag2DScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
    final /* synthetic */ androidx.compose.foundation.MutatePriority $dragPriority;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.DefaultDraggable2DState this$0;

    DefaultDraggable2DState$drag$2(androidx.compose.foundation.gestures.DefaultDraggable2DState r1, androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.Drag2DScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$dragPriority = r2
            r0.$block = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2 r4 = new androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2
            androidx.compose.foundation.gestures.DefaultDraggable2DState r0 = r3.this$0
            androidx.compose.foundation.MutatePriority r1 = r3.$dragPriority
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.Drag2DScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.$block
            r4.<init>(r0, r1, r2, r5)
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            return r4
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
            androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2 r1 = (androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2) r1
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
            goto L36
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.gestures.DefaultDraggable2DState r7 = r6.this$0
            androidx.compose.foundation.MutatorMutex r7 = androidx.compose.foundation.gestures.DefaultDraggable2DState.access$getDrag2DMutex$p(r7)
            androidx.compose.foundation.gestures.DefaultDraggable2DState r1 = r6.this$0
            androidx.compose.foundation.gestures.Drag2DScope r1 = androidx.compose.foundation.gestures.DefaultDraggable2DState.access$getDrag2DScope$p(r1)
            androidx.compose.foundation.MutatePriority r3 = r6.$dragPriority
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.Drag2DScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r6.$block
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r2
            java.lang.Object r7 = r7.mutateWith(r1, r3, r4, r5)
            if (r7 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
