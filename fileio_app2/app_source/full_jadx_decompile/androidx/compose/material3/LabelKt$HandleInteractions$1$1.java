package androidx.compose.material3;
/* compiled from: Label.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.LabelKt$HandleInteractions$1$1", f = "Label.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LabelKt$HandleInteractions$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $interactionSource;
    final /* synthetic */ androidx.compose.material3.TooltipState $state;
    int label;

    /* compiled from: Label.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "interaction", "Landroidx/compose/foundation/interaction/Interaction;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.LabelKt$HandleInteractions$1$1$1", f = "Label.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.LabelKt$HandleInteractions$1$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.interaction.Interaction, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.material3.TooltipState $state;
        /* synthetic */ java.lang.Object L$0;
        int label;

        AnonymousClass1(androidx.compose.material3.TooltipState r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.LabelKt$HandleInteractions$1$1.AnonymousClass1> r2) {
                r0 = this;
                r0.$state = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.material3.LabelKt$HandleInteractions$1$1$1 r0 = new androidx.compose.material3.LabelKt$HandleInteractions$1$1$1
                androidx.compose.material3.TooltipState r1 = r2.$state
                r0.<init>(r1, r4)
                r0.L$0 = r3
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.foundation.interaction.Interaction r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.material3.LabelKt$HandleInteractions$1$1$1 r1 = (androidx.compose.material3.LabelKt$HandleInteractions$1$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.interaction.Interaction r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r5)
                goto L52
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
                boolean r1 = r5 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
                if (r1 == 0) goto L24
                r1 = r2
                goto L26
            L24:
                boolean r1 = r5 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            L26:
                if (r1 == 0) goto L2a
                r1 = r2
                goto L2c
            L2a:
                boolean r1 = r5 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            L2c:
                if (r1 == 0) goto L3e
                androidx.compose.material3.TooltipState r5 = r4.$state
                androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.UserInput
                r3 = r4
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r4.label = r2
                java.lang.Object r5 = r5.show(r1, r3)
                if (r5 != r0) goto L52
                return r0
            L3e:
                boolean r0 = r5 instanceof androidx.compose.foundation.interaction.PressInteraction.Release
                if (r0 == 0) goto L44
                r0 = r2
                goto L46
            L44:
                boolean r0 = r5 instanceof androidx.compose.foundation.interaction.DragInteraction.Stop
            L46:
                if (r0 == 0) goto L49
                goto L4b
            L49:
                boolean r2 = r5 instanceof androidx.compose.foundation.interaction.HoverInteraction.Exit
            L4b:
                if (r2 == 0) goto L52
                androidx.compose.material3.TooltipState r5 = r4.$state
                r5.dismiss()
            L52:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
        }
    }

    LabelKt$HandleInteractions$1$1(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.material3.TooltipState r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.LabelKt$HandleInteractions$1$1> r3) {
            r0 = this;
            r0.$interactionSource = r1
            r0.$state = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.LabelKt$HandleInteractions$1$1 r3 = new androidx.compose.material3.LabelKt$HandleInteractions$1$1
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r2.$interactionSource
            androidx.compose.material3.TooltipState r1 = r2.$state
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
            androidx.compose.material3.LabelKt$HandleInteractions$1$1 r1 = (androidx.compose.material3.LabelKt$HandleInteractions$1$1) r1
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
            goto L36
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = r5.$interactionSource
            kotlinx.coroutines.flow.Flow r6 = r6.getInteractions()
            androidx.compose.material3.LabelKt$HandleInteractions$1$1$1 r1 = new androidx.compose.material3.LabelKt$HandleInteractions$1$1$1
            androidx.compose.material3.TooltipState r3 = r5.$state
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r1, r3)
            if (r6 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
