package androidx.compose.foundation.interaction;
/* compiled from: PressInteraction.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PressInteractionKt$collectIsPressedAsState$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $isPressed;
    final /* synthetic */ androidx.compose.foundation.interaction.InteractionSource $this_collectIsPressedAsState;
    int label;


    PressInteractionKt$collectIsPressedAsState$1$1(androidx.compose.foundation.interaction.InteractionSource r1, androidx.compose.runtime.MutableState<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1> r3) {
            r0 = this;
            r0.$this_collectIsPressedAsState = r1
            r0.$isPressed = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1 r3 = new androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1
            androidx.compose.foundation.interaction.InteractionSource r0 = r2.$this_collectIsPressedAsState
            androidx.compose.runtime.MutableState<java.lang.Boolean> r1 = r2.$isPressed
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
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
            androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1 r1 = (androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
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
            goto L3c
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r6 = (java.util.List) r6
            androidx.compose.foundation.interaction.InteractionSource r1 = r5.$this_collectIsPressedAsState
            kotlinx.coroutines.flow.Flow r1 = r1.getInteractions()
            androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1$1 r3 = new androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1$1
            androidx.compose.runtime.MutableState<java.lang.Boolean> r4 = r5.$isPressed
            r3.<init>(r6, r4)
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            r6 = r5
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r5.label = r2
            java.lang.Object r6 = r1.collect(r3, r6)
            if (r6 != r0) goto L3c
            return r0
        L3c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
