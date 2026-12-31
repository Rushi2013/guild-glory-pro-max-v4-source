package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", f = "TimePicker.kt", i = {}, l = {803, 806}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnalogTimePickerState$rotateTo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super java.lang.Object>, java.lang.Object> {
    final /* synthetic */ float $angle;
    final /* synthetic */ boolean $animate;
    int label;
    final /* synthetic */ androidx.compose.material3.AnalogTimePickerState this$0;

    AnalogTimePickerState$rotateTo$2(androidx.compose.material3.AnalogTimePickerState r1, float r2, boolean r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.AnalogTimePickerState$rotateTo$2> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$angle = r2
            r0.$animate = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r5) {
            r4 = this;
            androidx.compose.material3.AnalogTimePickerState$rotateTo$2 r0 = new androidx.compose.material3.AnalogTimePickerState$rotateTo$2
            androidx.compose.material3.AnalogTimePickerState r1 = r4.this$0
            float r2 = r4.$angle
            boolean r3 = r4.$animate
            r0.<init>(r1, r2, r3, r5)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super java.lang.Object> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.material3.AnalogTimePickerState$rotateTo$2 r2 = (androidx.compose.material3.AnalogTimePickerState$rotateTo$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            goto Le3
        L13:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1b:
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lad
        L20:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            int r12 = r12.mo1438getSelectionyecRtBI()
            androidx.compose.material3.TimePickerSelectionMode$Companion r1 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r1 = r1.m2431getHouryecRtBI()
            boolean r12 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r12, r1)
            if (r12 == 0) goto L68
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            float r1 = r11.$angle
            int r1 = androidx.compose.material3.AnalogTimePickerState.access$toHour(r12, r1)
            r4 = 12
            int r1 = r1 % r4
            float r1 = (float) r1
            r5 = 1057360530(0x3f060a92, float:0.5235988)
            float r1 = r1 * r5
            androidx.compose.material3.AnalogTimePickerState.access$setHourAngle$p(r12, r1)
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            androidx.compose.material3.TimePickerState r12 = r12.getState()
            androidx.compose.material3.AnalogTimePickerState r1 = r11.this$0
            float r5 = androidx.compose.material3.AnalogTimePickerState.access$getHourAngle$p(r1)
            int r1 = androidx.compose.material3.AnalogTimePickerState.access$toHour(r1, r5)
            int r1 = r1 % r4
            androidx.compose.material3.AnalogTimePickerState r5 = r11.this$0
            boolean r5 = r5.isAfternoon()
            if (r5 == 0) goto L62
            goto L63
        L62:
            r4 = 0
        L63:
            int r1 = r1 + r4
            r12.setHour(r1)
            goto L8b
        L68:
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            float r1 = r11.$angle
            int r1 = androidx.compose.material3.AnalogTimePickerState.access$toMinute(r12, r1)
            float r1 = (float) r1
            r4 = 1037465424(0x3dd67750, float:0.10471976)
            float r1 = r1 * r4
            androidx.compose.material3.AnalogTimePickerState.access$setMinuteAngle$p(r12, r1)
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            androidx.compose.material3.TimePickerState r12 = r12.getState()
            androidx.compose.material3.AnalogTimePickerState r1 = r11.this$0
            float r4 = androidx.compose.material3.AnalogTimePickerState.access$getMinuteAngle$p(r1)
            int r1 = androidx.compose.material3.AnalogTimePickerState.access$toMinute(r1, r4)
            r12.setMinute(r1)
        L8b:
            boolean r12 = r11.$animate
            if (r12 != 0) goto Lb0
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            androidx.compose.animation.core.Animatable r12 = androidx.compose.material3.AnalogTimePickerState.access$getAnim$p(r12)
            androidx.compose.material3.AnalogTimePickerState r1 = r11.this$0
            float r2 = r11.$angle
            float r1 = androidx.compose.material3.AnalogTimePickerState.access$offsetAngle(r1, r2)
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r2 = r11
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r11.label = r3
            java.lang.Object r12 = r12.snapTo(r1, r2)
            if (r12 != r0) goto Lad
            return r0
        Lad:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            goto Le3
        Lb0:
            androidx.compose.material3.AnalogTimePickerState r12 = r11.this$0
            float r1 = r11.$angle
            float r1 = androidx.compose.material3.AnalogTimePickerState.access$offsetAngle(r12, r1)
            float r12 = androidx.compose.material3.AnalogTimePickerState.access$endValueForAnimation(r12, r1)
            androidx.compose.material3.AnalogTimePickerState r1 = r11.this$0
            androidx.compose.animation.core.Animatable r3 = androidx.compose.material3.AnalogTimePickerState.access$getAnim$p(r1)
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r12)
            r12 = 1143930880(0x442f0000, float:700.0)
            r1 = 4
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            androidx.compose.animation.core.SpringSpec r12 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r5, r12, r6, r1, r6)
            r5 = r12
            androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r7 = 0
            r9 = 12
            r10 = 0
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto Le3
            return r0
        Le3:
            return r12
    }
}
