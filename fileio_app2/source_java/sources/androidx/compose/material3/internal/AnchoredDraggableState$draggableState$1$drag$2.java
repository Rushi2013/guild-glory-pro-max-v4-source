package androidx.compose.material3.internal;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/material3/internal/AnchoredDragScope;", "it", "Landroidx/compose/material3/internal/DraggableAnchors;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableState$draggableState$1$drag$2<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.material3.internal.AnchoredDragScope, androidx.compose.material3.internal.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.DragScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
    int label;
    final /* synthetic */ androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1<T> this$0;

    AnchoredDraggableState$draggableState$1$drag$2(androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1<T> r1, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.DragScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$block = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    public final java.lang.Object invoke(androidx.compose.material3.internal.AnchoredDragScope r2, androidx.compose.material3.internal.DraggableAnchors<T> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2 r2 = new androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2
            androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1<T> r3 = r1.this$0
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.DragScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r1.$block
            r2.<init>(r3, r0, r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.material3.internal.AnchoredDragScope r1, java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            androidx.compose.material3.internal.AnchoredDragScope r1 = (androidx.compose.material3.internal.AnchoredDragScope) r1
            androidx.compose.material3.internal.DraggableAnchors r2 = (androidx.compose.material3.internal.DraggableAnchors) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke(r1, r2, r3)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r4)
            goto L2b
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L17:
            kotlin.ResultKt.throwOnFailure(r4)
            androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1<T> r4 = r3.this$0
            androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$dragScope$1 r4 = androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1.access$getDragScope$p(r4)
            kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.DragScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.$block
            r3.label = r2
            java.lang.Object r4 = r1.invoke(r4, r3)
            if (r4 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }
}
