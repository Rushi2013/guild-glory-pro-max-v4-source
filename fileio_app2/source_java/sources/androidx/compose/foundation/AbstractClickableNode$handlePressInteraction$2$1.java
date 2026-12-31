package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", f = "Clickable.kt", i = {0, 1, 2}, l = {1139, 1141, 1148, 1149, 1158}, m = "invokeSuspend", n = {"delayJob", "success", "release"}, s = {"L$0", "Z$0", "L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AbstractClickableNode$handlePressInteraction$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
    final /* synthetic */ long $offset;
    final /* synthetic */ androidx.compose.foundation.gestures.PressGestureScope $this_handlePressInteraction;
    private /* synthetic */ java.lang.Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.AbstractClickableNode this$0;

    AbstractClickableNode$handlePressInteraction$2$1(androidx.compose.foundation.gestures.PressGestureScope r1, long r2, androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.AbstractClickableNode r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1> r6) {
            r0 = this;
            r0.$this_handlePressInteraction = r1
            r0.$offset = r2
            r0.$interactionSource = r4
            r0.this$0 = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1 r7 = new androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1
            androidx.compose.foundation.gestures.PressGestureScope r1 = r8.$this_handlePressInteraction
            long r2 = r8.$offset
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r8.$interactionSource
            androidx.compose.foundation.AbstractClickableNode r5 = r8.this$0
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r4, r5, r6)
            r7.L$0 = r9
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
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1 r1 = (androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L41
            if (r2 == r7) goto L37
            if (r2 == r6) goto L31
            if (r2 == r5) goto L28
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1b
            goto L23
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L23:
            kotlin.ResultKt.throwOnFailure(r17)
            goto Le9
        L28:
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.interaction.PressInteraction$Release r2 = (androidx.compose.foundation.interaction.PressInteraction.Release) r2
            kotlin.ResultKt.throwOnFailure(r17)
            goto Laf
        L31:
            boolean r2 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r17)
            goto L8e
        L37:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            kotlin.ResultKt.throwOnFailure(r17)
            r7 = r17
            goto L71
        L41:
            kotlin.ResultKt.throwOnFailure(r17)
            java.lang.Object r2 = r0.L$0
            r9 = r2
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1 r2 = new androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1
            androidx.compose.foundation.AbstractClickableNode r11 = r0.this$0
            long r12 = r0.$offset
            androidx.compose.foundation.interaction.MutableInteractionSource r14 = r0.$interactionSource
            r15 = 0
            r10 = r2
            r10.<init>(r11, r12, r14, r15)
            r12 = r2
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r13 = 3
            r14 = 0
            r10 = 0
            r11 = 0
            kotlinx.coroutines.Job r2 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            androidx.compose.foundation.gestures.PressGestureScope r9 = r0.$this_handlePressInteraction
            r10 = r0
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r0.L$0 = r2
            r0.label = r7
            java.lang.Object r7 = r9.tryAwaitRelease(r10)
            if (r7 != r1) goto L71
            return r1
        L71:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            boolean r9 = r2.isActive()
            if (r9 == 0) goto Lc1
            r3 = r0
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r0.L$0 = r8
            r0.Z$0 = r7
            r0.label = r6
            java.lang.Object r2 = kotlinx.coroutines.JobKt.cancelAndJoin(r2, r3)
            if (r2 != r1) goto L8d
            return r1
        L8d:
            r2 = r7
        L8e:
            if (r2 == 0) goto Le9
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r6 = r0.$offset
            r2.<init>(r6, r8)
            androidx.compose.foundation.interaction.PressInteraction$Release r3 = new androidx.compose.foundation.interaction.PressInteraction$Release
            r3.<init>(r2)
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = r0.$interactionSource
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r7 = r0
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r2 = r6.emit(r2, r7)
            if (r2 != r1) goto Lae
            return r1
        Lae:
            r2 = r3
        Laf:
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r0.$interactionSource
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r5 = r0
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r2 = r3.emit(r2, r5)
            if (r2 != r1) goto Le9
            return r1
        Lc1:
            androidx.compose.foundation.AbstractClickableNode r2 = r0.this$0
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = androidx.compose.foundation.AbstractClickableNode.access$getPressInteraction$p(r2)
            if (r2 == 0) goto Le9
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r0.$interactionSource
            if (r7 == 0) goto Ld5
            androidx.compose.foundation.interaction.PressInteraction$Release r5 = new androidx.compose.foundation.interaction.PressInteraction$Release
            r5.<init>(r2)
            androidx.compose.foundation.interaction.PressInteraction r5 = (androidx.compose.foundation.interaction.PressInteraction) r5
            goto Ldc
        Ld5:
            androidx.compose.foundation.interaction.PressInteraction$Cancel r5 = new androidx.compose.foundation.interaction.PressInteraction$Cancel
            r5.<init>(r2)
            androidx.compose.foundation.interaction.PressInteraction r5 = (androidx.compose.foundation.interaction.PressInteraction) r5
        Ldc:
            androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r2 = r4.emit(r5, r0)
            if (r2 != r1) goto Le9
            return r1
        Le9:
            androidx.compose.foundation.AbstractClickableNode r1 = r0.this$0
            androidx.compose.foundation.AbstractClickableNode.access$setPressInteraction$p(r1, r8)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
