package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$1$1", f = "Chip.kt", i = {}, l = {2323}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectableChipElevation$animateElevation$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.InteractionSource $interactionSource;
    final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.foundation.interaction.Interaction> $interactions;
    int label;


    SelectableChipElevation$animateElevation$1$1(androidx.compose.foundation.interaction.InteractionSource r1, androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.foundation.interaction.Interaction> r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.SelectableChipElevation$animateElevation$1$1> r3) {
            r0 = this;
            r0.$interactionSource = r1
            r0.$interactions = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.SelectableChipElevation$animateElevation$1$1 r3 = new androidx.compose.material3.SelectableChipElevation$animateElevation$1$1
            androidx.compose.foundation.interaction.InteractionSource r0 = r2.$interactionSource
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.foundation.interaction.Interaction> r1 = r2.$interactions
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
            androidx.compose.material3.SelectableChipElevation$animateElevation$1$1 r1 = (androidx.compose.material3.SelectableChipElevation$animateElevation$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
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
            goto L35
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.foundation.interaction.InteractionSource r5 = r4.$interactionSource
            kotlinx.coroutines.flow.Flow r5 = r5.getInteractions()
            androidx.compose.material3.SelectableChipElevation$animateElevation$1$1$1 r1 = new androidx.compose.material3.SelectableChipElevation$animateElevation$1$1$1
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.foundation.interaction.Interaction> r3 = r4.$interactions
            r1.<init>(r3)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.label = r2
            java.lang.Object r5 = r5.collect(r1, r3)
            if (r5 != r0) goto L35
            return r0
        L35:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }
}
