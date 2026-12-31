package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", f = "Clickable.kt", i = {1}, l = {1133, 1136}, m = "invokeSuspend", n = {"press"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AbstractClickableNode$handlePressInteraction$2$1$delayJob$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
    final /* synthetic */ long $offset;
    java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.AbstractClickableNode this$0;

    AbstractClickableNode$handlePressInteraction$2$1$delayJob$1(androidx.compose.foundation.AbstractClickableNode r1, long r2, androidx.compose.foundation.interaction.MutableInteractionSource r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$offset = r2
            r0.$interactionSource = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1 r7 = new androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1
            androidx.compose.foundation.AbstractClickableNode r1 = r6.this$0
            long r2 = r6.$offset
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r6.$interactionSource
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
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
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1 r1 = (androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r0 = r6.L$0
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = (androidx.compose.foundation.interaction.PressInteraction.Press) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.AbstractClickableNode r7 = r6.this$0
            boolean r7 = androidx.compose.foundation.AbstractClickableNode.access$delayPressInteraction(r7)
            if (r7 == 0) goto L3d
            long r4 = androidx.compose.foundation.Clickable_androidKt.getTapIndicationDelay()
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r0) goto L3d
            return r0
        L3d:
            androidx.compose.foundation.interaction.PressInteraction$Press r7 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r3 = r6.$offset
            r1 = 0
            r7.<init>(r3, r1)
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r6.$interactionSource
            r3 = r7
            androidx.compose.foundation.interaction.Interaction r3 = (androidx.compose.foundation.interaction.Interaction) r3
            r4 = r6
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r1 = r1.emit(r3, r4)
            if (r1 != r0) goto L58
            return r0
        L58:
            r0 = r7
        L59:
            androidx.compose.foundation.AbstractClickableNode r7 = r6.this$0
            androidx.compose.foundation.AbstractClickableNode.access$setPressInteraction$p(r7, r0)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
