package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1", f = "TimePicker.kt", i = {}, l = {1439}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClockDialNode$pointerInputTapNode$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.material3.ClockDialNode this$0;

    /* compiled from: TimePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", "it", "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.PressGestureScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        /* synthetic */ long J$0;
        int label;
        final /* synthetic */ androidx.compose.material3.ClockDialNode this$0;

        AnonymousClass1(androidx.compose.material3.ClockDialNode r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.ClockDialNode$pointerInputTapNode$1.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.PressGestureScope r3, androidx.compose.ui.geometry.Offset r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                androidx.compose.foundation.gestures.PressGestureScope r3 = (androidx.compose.foundation.gestures.PressGestureScope) r3
                androidx.compose.ui.geometry.Offset r4 = (androidx.compose.ui.geometry.Offset) r4
                long r0 = r4.m3609unboximpl()
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                java.lang.Object r3 = r2.m1564invoked4ec7I(r3, r0, r5)
                return r3
        }

        /* renamed from: invoke-d-4ec7I  reason: not valid java name */
        public final java.lang.Object m1564invoked4ec7I(androidx.compose.foundation.gestures.PressGestureScope r2, long r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r1 = this;
                androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1 r2 = new androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1
                androidx.compose.material3.ClockDialNode r0 = r1.this$0
                r2.<init>(r0, r5)
                r2.J$0 = r3
                kotlin.Unit r3 = kotlin.Unit.INSTANCE
                java.lang.Object r2 = r2.invokeSuspend(r3)
                return r2
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                if (r0 != 0) goto L21
                kotlin.ResultKt.throwOnFailure(r4)
                long r0 = r3.J$0
                androidx.compose.material3.ClockDialNode r4 = r3.this$0
                float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
                androidx.compose.material3.ClockDialNode.access$setOffsetX$p(r4, r2)
                androidx.compose.material3.ClockDialNode r4 = r3.this$0
                float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
                androidx.compose.material3.ClockDialNode.access$setOffsetY$p(r4, r0)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L21:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
        }
    }


    ClockDialNode$pointerInputTapNode$1(androidx.compose.material3.ClockDialNode r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.ClockDialNode$pointerInputTapNode$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.ClockDialNode$pointerInputTapNode$1 r0 = new androidx.compose.material3.ClockDialNode$pointerInputTapNode$1
            androidx.compose.material3.ClockDialNode r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material3.ClockDialNode$pointerInputTapNode$1 r1 = (androidx.compose.material3.ClockDialNode$pointerInputTapNode$1) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r12)
            goto L43
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r3 = r12
            androidx.compose.ui.input.pointer.PointerInputScope r3 = (androidx.compose.ui.input.pointer.PointerInputScope) r3
            androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1 r12 = new androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$1
            androidx.compose.material3.ClockDialNode r1 = r11.this$0
            r4 = 0
            r12.<init>(r1, r4)
            r6 = r12
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2 r12 = new androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2
            androidx.compose.material3.ClockDialNode r1 = r11.this$0
            r12.<init>(r1)
            r7 = r12
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r11.label = r2
            r5 = 0
            r9 = 3
            r10 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
    }
}
