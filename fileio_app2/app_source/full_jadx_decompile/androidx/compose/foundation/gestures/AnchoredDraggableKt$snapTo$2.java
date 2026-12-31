package androidx.compose.foundation.gestures;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/gestures/AnchoredDragScope;", "anchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "latestTarget"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableKt$snapTo$2<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    /* synthetic */ java.lang.Object L$1;
    /* synthetic */ java.lang.Object L$2;
    int label;

    AnchoredDraggableKt$snapTo$2(kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2> r2) {
            r1 = this;
            r0 = 4
            r1.<init>(r0, r2)
            return
    }

    public final java.lang.Object invoke(androidx.compose.foundation.gestures.AnchoredDragScope r2, androidx.compose.foundation.gestures.DraggableAnchors<T> r3, T r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2
            r0.<init>(r5)
            r0.L$0 = r2
            r0.L$1 = r3
            r0.L$2 = r4
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r0.invokeSuspend(r2)
            return r2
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
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            if (r0 != 0) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = r4.L$0
            androidx.compose.foundation.gestures.AnchoredDragScope r5 = (androidx.compose.foundation.gestures.AnchoredDragScope) r5
            java.lang.Object r0 = r4.L$1
            androidx.compose.foundation.gestures.DraggableAnchors r0 = (androidx.compose.foundation.gestures.DraggableAnchors) r0
            java.lang.Object r1 = r4.L$2
            float r0 = r0.positionOf(r1)
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 != 0) goto L24
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.foundation.gestures.AnchoredDragScope.dragTo$default(r5, r0, r3, r1, r2)
        L24:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
    }
}
