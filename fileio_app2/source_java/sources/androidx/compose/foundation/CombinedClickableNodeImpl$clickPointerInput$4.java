package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4", f = "Clickable.kt", i = {}, l = {787}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CombinedClickableNodeImpl$clickPointerInput$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    /* synthetic */ long J$0;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.CombinedClickableNodeImpl this$0;

    CombinedClickableNodeImpl$clickPointerInput$4(androidx.compose.foundation.CombinedClickableNodeImpl r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.PressGestureScope r3, androidx.compose.ui.geometry.Offset r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.PressGestureScope r3 = (androidx.compose.foundation.gestures.PressGestureScope) r3
            androidx.compose.ui.geometry.Offset r4 = (androidx.compose.ui.geometry.Offset) r4
            long r0 = r4.m3609unboximpl()
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r3 = r2.m288invoked4ec7I(r3, r0, r5)
            return r3
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final java.lang.Object m288invoked4ec7I(androidx.compose.foundation.gestures.PressGestureScope r3, long r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r2 = this;
            androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4 r0 = new androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4
            androidx.compose.foundation.CombinedClickableNodeImpl r1 = r2.this$0
            r0.<init>(r1, r6)
            r0.L$0 = r3
            r0.J$0 = r4
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = r0.invokeSuspend(r3)
            return r3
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
            java.lang.Object r7 = r6.L$0
            androidx.compose.foundation.gestures.PressGestureScope r7 = (androidx.compose.foundation.gestures.PressGestureScope) r7
            long r3 = r6.J$0
            androidx.compose.foundation.CombinedClickableNodeImpl r1 = r6.this$0
            boolean r1 = r1.getEnabled()
            if (r1 == 0) goto L36
            androidx.compose.foundation.CombinedClickableNodeImpl r1 = r6.this$0
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.label = r2
            java.lang.Object r7 = r1.m207handlePressInteractiond4ec7I(r7, r3, r5)
            if (r7 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
