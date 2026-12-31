package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", f = "Indication.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int label;
    final /* synthetic */ androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance this$0;


    DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 r2 = new androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance r0 = r1.this$0
            r2.<init>(r0, r3)
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            return r2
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
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1 r1 = (androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L48
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.internal.Ref$IntRef r8 = new kotlin.jvm.internal.Ref$IntRef
            r8.<init>()
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance r4 = r7.this$0
            androidx.compose.foundation.interaction.InteractionSource r4 = androidx.compose.foundation.DefaultDebugIndication.DefaultDebugIndicationInstance.access$getInteractionSource$p(r4)
            kotlinx.coroutines.flow.Flow r4 = r4.getInteractions()
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1$1 r5 = new androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1$1
            androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance r6 = r7.this$0
            r5.<init>(r8, r1, r3, r6)
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r7.label = r2
            java.lang.Object r8 = r4.collect(r5, r8)
            if (r8 != r0) goto L48
            return r0
        L48:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
