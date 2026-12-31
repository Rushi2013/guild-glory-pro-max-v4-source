package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.RangeSliderLogic$captureThumb$1", f = "Slider.kt", i = {}, l = {1739}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RangeSliderLogic$captureThumb$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ boolean $draggingStart;
    final /* synthetic */ androidx.compose.foundation.interaction.Interaction $interaction;
    int label;
    final /* synthetic */ androidx.compose.material3.RangeSliderLogic this$0;

    RangeSliderLogic$captureThumb$1(androidx.compose.material3.RangeSliderLogic r1, boolean r2, androidx.compose.foundation.interaction.Interaction r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.RangeSliderLogic$captureThumb$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$draggingStart = r2
            r0.$interaction = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.material3.RangeSliderLogic$captureThumb$1 r4 = new androidx.compose.material3.RangeSliderLogic$captureThumb$1
            androidx.compose.material3.RangeSliderLogic r0 = r3.this$0
            boolean r1 = r3.$draggingStart
            androidx.compose.foundation.interaction.Interaction r2 = r3.$interaction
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
            androidx.compose.material3.RangeSliderLogic$captureThumb$1 r1 = (androidx.compose.material3.RangeSliderLogic$captureThumb$1) r1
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
            goto L30
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.material3.RangeSliderLogic r5 = r4.this$0
            boolean r1 = r4.$draggingStart
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r5.activeInteraction(r1)
            androidx.compose.foundation.interaction.Interaction r1 = r4.$interaction
            r3 = r4
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r4.label = r2
            java.lang.Object r5 = r5.emit(r1, r3)
            if (r5 != r0) goto L30
            return r0
        L30:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }
}
