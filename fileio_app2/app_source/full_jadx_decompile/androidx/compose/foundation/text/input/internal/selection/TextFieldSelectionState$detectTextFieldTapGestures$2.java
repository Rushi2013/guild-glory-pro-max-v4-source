package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldSelectionState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldSelectionState$detectTextFieldTapGestures$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
    /* synthetic */ long J$0;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState this$0;

    TextFieldSelectionState$detectTextFieldTapGestures$2(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2> r3) {
            r0 = this;
            r0.$interactionSource = r1
            r0.this$0 = r2
            r1 = 3
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.PressGestureScope r3, androidx.compose.ui.geometry.Offset r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.gestures.PressGestureScope r3 = (androidx.compose.foundation.gestures.PressGestureScope) r3
            androidx.compose.ui.geometry.Offset r4 = (androidx.compose.ui.geometry.Offset) r4
            long r0 = r4.m3609unboximpl()
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r3 = r2.m1281invoked4ec7I(r3, r0, r5)
            return r3
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final java.lang.Object m1281invoked4ec7I(androidx.compose.foundation.gestures.PressGestureScope r4, long r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r3 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.$interactionSource
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r3.this$0
            r0.<init>(r1, r2, r7)
            r0.L$0 = r4
            r0.J$0 = r5
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r4 = r0.invokeSuspend(r4)
            return r4
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r11)
            goto L39
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            r4 = r11
            androidx.compose.foundation.gestures.PressGestureScope r4 = (androidx.compose.foundation.gestures.PressGestureScope) r4
            long r6 = r10.J$0
            androidx.compose.foundation.interaction.MutableInteractionSource r8 = r10.$interactionSource
            if (r8 == 0) goto L39
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = r10.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1 r11 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1$1
            r9 = 0
            r3 = r11
            r3.<init>(r4, r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.label = r2
            java.lang.Object r11 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r11, r10)
            if (r11 != r0) goto L39
            return r0
        L39:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
    }
}
