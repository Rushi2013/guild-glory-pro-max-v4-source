package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TimePickerKt$TimePickerTextField$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.focus.FocusRequester $focusRequester;
    final /* synthetic */ int $selection;
    final /* synthetic */ androidx.compose.material3.TimePickerState $state;
    int label;

    TimePickerKt$TimePickerTextField$2$1(androidx.compose.material3.TimePickerState r1, int r2, androidx.compose.ui.focus.FocusRequester r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1> r4) {
            r0 = this;
            r0.$state = r1
            r0.$selection = r2
            r0.$focusRequester = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1 r4 = new androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1
            androidx.compose.material3.TimePickerState r0 = r3.$state
            int r1 = r3.$selection
            androidx.compose.ui.focus.FocusRequester r2 = r3.$focusRequester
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
            androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1 r1 = (androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            if (r0 != 0) goto L20
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.material3.TimePickerState r2 = r1.$state
            int r2 = r2.mo1438getSelectionyecRtBI()
            int r0 = r1.$selection
            boolean r2 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r2, r0)
            if (r2 == 0) goto L1d
            androidx.compose.ui.focus.FocusRequester r2 = r1.$focusRequester
            r2.requestFocus()
        L1d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L20:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
    }
}
