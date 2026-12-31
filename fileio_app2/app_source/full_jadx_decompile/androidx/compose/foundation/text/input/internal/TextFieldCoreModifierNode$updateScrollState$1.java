package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldCoreModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", i = {}, l = {448, 451}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldCoreModifierNode$updateScrollState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ float $offsetDifference;
    final /* synthetic */ androidx.compose.ui.geometry.Rect $rawCursorRect;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode this$0;

    TextFieldCoreModifierNode$updateScrollState$1(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r1, float r2, androidx.compose.ui.geometry.Rect r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$offsetDifference = r2
            r0.$rawCursorRect = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1 r4 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0 = r3.this$0
            float r1 = r3.$offsetDifference
            androidx.compose.ui.geometry.Rect r2 = r3.$rawCursorRect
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
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1 r1 = (androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3b
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r6 = r5.this$0
            androidx.compose.foundation.ScrollState r6 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getScrollState$p(r6)
            androidx.compose.foundation.gestures.ScrollableState r6 = (androidx.compose.foundation.gestures.ScrollableState) r6
            float r1 = r5.$offsetDifference
            float r1 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.access$roundToNext(r1)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r3
            java.lang.Object r6 = androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy(r6, r1, r4)
            if (r6 != r0) goto L3b
            return r0
        L3b:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r6 = r5.this$0
            androidx.compose.foundation.text.input.internal.TextLayoutState r6 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextLayoutState$p(r6)
            androidx.compose.foundation.relocation.BringIntoViewRequester r6 = r6.getBringIntoViewRequester()
            androidx.compose.ui.geometry.Rect r1 = r5.$rawCursorRect
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r6 = r6.bringIntoView(r1, r3)
            if (r6 != r0) goto L53
            return r0
        L53:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
