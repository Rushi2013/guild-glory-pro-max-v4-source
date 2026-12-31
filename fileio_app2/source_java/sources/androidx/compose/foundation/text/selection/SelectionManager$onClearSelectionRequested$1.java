package androidx.compose.foundation.text.selection;
/* compiled from: SelectionManager.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1", f = "SelectionManager.kt", i = {}, l = {746}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionManager$onClearSelectionRequested$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $block;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.selection.SelectionManager this$0;


    SelectionManager$onClearSelectionRequested$1(androidx.compose.foundation.text.selection.SelectionManager r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$block = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1
            androidx.compose.foundation.text.selection.SelectionManager r1 = r3.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.$block
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1 r1 = (androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.ui.input.pointer.PointerInputScope r1 = (androidx.compose.ui.input.pointer.PointerInputScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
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
            goto L35
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r6 = (androidx.compose.ui.input.pointer.PointerInputScope) r6
            androidx.compose.foundation.text.selection.SelectionManager r1 = r5.this$0
            androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1$1 r3 = new androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1$1
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r5.$block
            r3.<init>(r4)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r2
            java.lang.Object r6 = androidx.compose.foundation.text.selection.SelectionManager.access$detectNonConsumingTap(r1, r6, r3, r4)
            if (r6 != r0) goto L35
            return r0
        L35:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
