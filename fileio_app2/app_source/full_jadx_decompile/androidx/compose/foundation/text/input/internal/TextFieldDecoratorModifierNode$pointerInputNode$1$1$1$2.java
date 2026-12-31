package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldDecoratorModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", f = "TextFieldDecoratorModifier.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$SuspendingPointerInputModifierNode;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $requestFocus;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState $this_with;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode this$0;


    TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2, androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$this_with = r2
            r0.$$this$SuspendingPointerInputModifierNode = r3
            r0.$requestFocus = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2 r7 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = r6.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r6.$this_with
            androidx.compose.ui.input.pointer.PointerInputScope r3 = r6.$$this$SuspendingPointerInputModifierNode
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r6.$requestFocus
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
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
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2 r1 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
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
            goto L3c
        Lf:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L17:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r10 = r9.this$0
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r10.getInteractionSource()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r9.$this_with
            androidx.compose.ui.input.pointer.PointerInputScope r4 = r9.$$this$SuspendingPointerInputModifierNode
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r9.$requestFocus
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2$1 r10 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2$1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = r9.this$0
            r10.<init>(r1)
            r7 = r10
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r8 = r9
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r9.label = r2
            java.lang.Object r10 = r3.detectTextFieldTapGestures(r4, r5, r6, r7, r8)
            if (r10 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
    }
}
