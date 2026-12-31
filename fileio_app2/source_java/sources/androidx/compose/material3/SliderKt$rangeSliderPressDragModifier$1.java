package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1", f = "Slider.kt", i = {}, l = {1651}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SliderKt$rangeSliderPressDragModifier$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $endInteractionSource;
    final /* synthetic */ androidx.compose.foundation.interaction.MutableInteractionSource $startInteractionSource;
    final /* synthetic */ androidx.compose.material3.RangeSliderState $state;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: Slider.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", f = "Slider.kt", i = {}, l = {1652}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.ui.input.pointer.PointerInputScope $$this$pointerInput;
        final /* synthetic */ androidx.compose.material3.RangeSliderLogic $rangeSliderLogic;
        final /* synthetic */ androidx.compose.material3.RangeSliderState $state;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* compiled from: Slider.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", f = "Slider.kt", i = {0, 1, 1, 1, 1, 1, 2, 2}, l = {1653, 1665, 1687}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "event", "interaction", "posX", "draggingStart", "interaction", "draggingStart"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
        /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        static final class C00421 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlinx.coroutines.CoroutineScope $$this$coroutineScope;
            final /* synthetic */ androidx.compose.material3.RangeSliderLogic $rangeSliderLogic;
            final /* synthetic */ androidx.compose.material3.RangeSliderState $state;
            private /* synthetic */ java.lang.Object L$0;
            java.lang.Object L$1;
            java.lang.Object L$2;
            java.lang.Object L$3;
            java.lang.Object L$4;
            int label;

            /* compiled from: Slider.kt */
            @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", f = "Slider.kt", i = {}, l = {1705}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2  reason: invalid class name */
            /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
            static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                final /* synthetic */ kotlin.jvm.internal.Ref.BooleanRef $draggingStart;
                final /* synthetic */ androidx.compose.foundation.interaction.DragInteraction $finishInteraction;
                final /* synthetic */ androidx.compose.material3.RangeSliderLogic $rangeSliderLogic;
                int label;

                AnonymousClass2(androidx.compose.material3.RangeSliderLogic r1, kotlin.jvm.internal.Ref.BooleanRef r2, androidx.compose.foundation.interaction.DragInteraction r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00421.AnonymousClass2> r4) {
                        r0 = this;
                        r0.$rangeSliderLogic = r1
                        r0.$draggingStart = r2
                        r0.$finishInteraction = r3
                        r1 = 2
                        r0.<init>(r1, r4)
                        return
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                        r3 = this;
                        androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2 r4 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2
                        androidx.compose.material3.RangeSliderLogic r0 = r3.$rangeSliderLogic
                        kotlin.jvm.internal.Ref$BooleanRef r1 = r3.$draggingStart
                        androidx.compose.foundation.interaction.DragInteraction r2 = r3.$finishInteraction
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
                        androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2 r1 = (androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00421.AnonymousClass2) r1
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
                        goto L34
                    Lf:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L17:
                        kotlin.ResultKt.throwOnFailure(r5)
                        androidx.compose.material3.RangeSliderLogic r5 = r4.$rangeSliderLogic
                        kotlin.jvm.internal.Ref$BooleanRef r1 = r4.$draggingStart
                        boolean r1 = r1.element
                        androidx.compose.foundation.interaction.MutableInteractionSource r5 = r5.activeInteraction(r1)
                        androidx.compose.foundation.interaction.DragInteraction r1 = r4.$finishInteraction
                        androidx.compose.foundation.interaction.Interaction r1 = (androidx.compose.foundation.interaction.Interaction) r1
                        r3 = r4
                        kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                        r4.label = r2
                        java.lang.Object r5 = r5.emit(r1, r3)
                        if (r5 != r0) goto L34
                        return r0
                    L34:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                }
            }

            C00421(androidx.compose.material3.RangeSliderState r1, androidx.compose.material3.RangeSliderLogic r2, kotlinx.coroutines.CoroutineScope r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00421> r4) {
                    r0 = this;
                    r0.$state = r1
                    r0.$rangeSliderLogic = r2
                    r0.$$this$coroutineScope = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
                    r4 = this;
                    androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1 r0 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1
                    androidx.compose.material3.RangeSliderState r1 = r4.$state
                    androidx.compose.material3.RangeSliderLogic r2 = r4.$rangeSliderLogic
                    kotlinx.coroutines.CoroutineScope r3 = r4.$$this$coroutineScope
                    r0.<init>(r1, r2, r3, r6)
                    r0.L$0 = r5
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    return r0
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                    androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1 r1 = (androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1.C00421) r1
                    kotlin.Unit r2 = kotlin.Unit.INSTANCE
                    java.lang.Object r1 = r1.invokeSuspend(r2)
                    return r1
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r1 = r0.invoke2(r1, r2)
                    return r1
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                    r14 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r14.label
                    r2 = 3
                    r3 = 2
                    r4 = 0
                    r5 = 0
                    r6 = 1
                    if (r1 == 0) goto L4a
                    if (r1 == r6) goto L41
                    if (r1 == r3) goto L28
                    if (r1 != r2) goto L20
                    java.lang.Object r0 = r14.L$1
                    kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
                    java.lang.Object r1 = r14.L$0
                    androidx.compose.foundation.interaction.DragInteraction$Start r1 = (androidx.compose.foundation.interaction.DragInteraction.Start) r1
                    kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.util.concurrent.CancellationException -> L188
                    goto L16e
                L20:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L28:
                    java.lang.Object r1 = r14.L$4
                    kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
                    java.lang.Object r3 = r14.L$3
                    kotlin.jvm.internal.Ref$FloatRef r3 = (kotlin.jvm.internal.Ref.FloatRef) r3
                    java.lang.Object r7 = r14.L$2
                    androidx.compose.foundation.interaction.DragInteraction$Start r7 = (androidx.compose.foundation.interaction.DragInteraction.Start) r7
                    java.lang.Object r8 = r14.L$1
                    androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                    java.lang.Object r9 = r14.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r9 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r9
                    kotlin.ResultKt.throwOnFailure(r15)
                    goto Ldb
                L41:
                    java.lang.Object r1 = r14.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                    kotlin.ResultKt.throwOnFailure(r15)
                    r9 = r1
                    goto L66
                L4a:
                    kotlin.ResultKt.throwOnFailure(r15)
                    java.lang.Object r15 = r14.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r15 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r15
                    r10 = r14
                    kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                    r14.L$0 = r15
                    r14.label = r6
                    r8 = 0
                    r9 = 0
                    r11 = 2
                    r12 = 0
                    r7 = r15
                    java.lang.Object r1 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r7, r8, r9, r10, r11, r12)
                    if (r1 != r0) goto L64
                    return r0
                L64:
                    r9 = r15
                    r15 = r1
                L66:
                    r8 = r15
                    androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                    androidx.compose.foundation.interaction.DragInteraction$Start r15 = new androidx.compose.foundation.interaction.DragInteraction$Start
                    r15.<init>()
                    kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                    r1.<init>()
                    androidx.compose.material3.RangeSliderState r7 = r14.$state
                    boolean r7 = r7.isRtl$material3_release()
                    if (r7 == 0) goto L8c
                    androidx.compose.material3.RangeSliderState r7 = r14.$state
                    int r7 = r7.getTotalWidth$material3_release()
                    float r7 = (float) r7
                    long r10 = r8.m5046getPositionF1C5BW0()
                    float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r10)
                    float r7 = r7 - r10
                    goto L94
                L8c:
                    long r10 = r8.m5046getPositionF1C5BW0()
                    float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r10)
                L94:
                    r1.element = r7
                    androidx.compose.material3.RangeSliderLogic r7 = r14.$rangeSliderLogic
                    float r10 = r1.element
                    int r7 = r7.compareOffsets(r10)
                    kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef
                    r10.<init>()
                    if (r7 == 0) goto La8
                    if (r7 >= 0) goto Lb6
                    goto Lb4
                La8:
                    androidx.compose.material3.RangeSliderState r7 = r14.$state
                    float r7 = r7.getRawOffsetStart$material3_release()
                    float r11 = r1.element
                    int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                    if (r7 <= 0) goto Lb6
                Lb4:
                    r7 = r6
                    goto Lb7
                Lb6:
                    r7 = r4
                Lb7:
                    r10.element = r7
                    long r11 = r8.m5044getIdJ3iCeTQ()
                    int r7 = r8.m5049getTypeT8wyACA()
                    r13 = r14
                    kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                    r14.L$0 = r9
                    r14.L$1 = r8
                    r14.L$2 = r15
                    r14.L$3 = r1
                    r14.L$4 = r10
                    r14.label = r3
                    java.lang.Object r3 = androidx.compose.material3.SliderKt.m2182access$awaitSlop8vUncbI(r9, r11, r7, r13)
                    if (r3 != r0) goto Ld7
                    return r0
                Ld7:
                    r7 = r15
                    r15 = r3
                    r3 = r1
                    r1 = r10
                Ldb:
                    kotlin.Pair r15 = (kotlin.Pair) r15
                    if (r15 == 0) goto L13b
                    androidx.compose.material3.RangeSliderState r10 = r14.$state
                    androidx.compose.ui.platform.ViewConfiguration r11 = r9.getViewConfiguration()
                    int r12 = r8.m5049getTypeT8wyACA()
                    float r11 = androidx.compose.material3.internal.DragGestureDetectorCopyKt.m2576pointerSlopE8SPZFQ(r11, r12)
                    float r12 = r10.getRawOffsetEnd$material3_release()
                    float r13 = r3.element
                    float r12 = r12 - r13
                    float r12 = java.lang.Math.abs(r12)
                    int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                    if (r12 >= 0) goto L13b
                    float r12 = r10.getRawOffsetStart$material3_release()
                    float r13 = r3.element
                    float r12 = r12 - r13
                    float r12 = java.lang.Math.abs(r12)
                    int r11 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
                    if (r11 >= 0) goto L13b
                    java.lang.Object r11 = r15.getSecond()
                    java.lang.Number r11 = (java.lang.Number) r11
                    float r11 = r11.floatValue()
                    boolean r10 = r10.isRtl$material3_release()
                    r12 = 0
                    if (r10 == 0) goto L121
                    int r10 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                    if (r10 < 0) goto L126
                    goto L125
                L121:
                    int r10 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                    if (r10 >= 0) goto L126
                L125:
                    r4 = r6
                L126:
                    r1.element = r4
                    float r4 = r3.element
                    java.lang.Object r15 = r15.getFirst()
                    androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
                    long r10 = androidx.compose.ui.input.pointer.PointerEventKt.positionChange(r15)
                    float r15 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r10)
                    float r4 = r4 + r15
                    r3.element = r4
                L13b:
                    androidx.compose.material3.RangeSliderLogic r15 = r14.$rangeSliderLogic
                    boolean r4 = r1.element
                    float r3 = r3.element
                    r6 = r7
                    androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
                    kotlinx.coroutines.CoroutineScope r10 = r14.$$this$coroutineScope
                    r15.captureThumb(r4, r3, r6, r10)
                    long r3 = r8.m5044getIdJ3iCeTQ()     // Catch: java.util.concurrent.CancellationException -> L186
                    androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1 r15 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1     // Catch: java.util.concurrent.CancellationException -> L186
                    androidx.compose.material3.RangeSliderState r6 = r14.$state     // Catch: java.util.concurrent.CancellationException -> L186
                    r15.<init>(r6, r1)     // Catch: java.util.concurrent.CancellationException -> L186
                    kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15     // Catch: java.util.concurrent.CancellationException -> L186
                    r6 = r14
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.L$0 = r7     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.L$1 = r1     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.L$2 = r5     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.L$3 = r5     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.L$4 = r5     // Catch: java.util.concurrent.CancellationException -> L186
                    r14.label = r2     // Catch: java.util.concurrent.CancellationException -> L186
                    java.lang.Object r15 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m423horizontalDragjO51t88(r9, r3, r15, r6)     // Catch: java.util.concurrent.CancellationException -> L186
                    if (r15 != r0) goto L16c
                    return r0
                L16c:
                    r0 = r1
                    r1 = r7
                L16e:
                    java.lang.Boolean r15 = (java.lang.Boolean) r15     // Catch: java.util.concurrent.CancellationException -> L188
                    boolean r15 = r15.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L188
                    if (r15 == 0) goto L17e
                    androidx.compose.foundation.interaction.DragInteraction$Stop r15 = new androidx.compose.foundation.interaction.DragInteraction$Stop     // Catch: java.util.concurrent.CancellationException -> L188
                    r15.<init>(r1)     // Catch: java.util.concurrent.CancellationException -> L188
                    androidx.compose.foundation.interaction.DragInteraction r15 = (androidx.compose.foundation.interaction.DragInteraction) r15     // Catch: java.util.concurrent.CancellationException -> L188
                    goto L18f
                L17e:
                    androidx.compose.foundation.interaction.DragInteraction$Cancel r15 = new androidx.compose.foundation.interaction.DragInteraction$Cancel     // Catch: java.util.concurrent.CancellationException -> L188
                    r15.<init>(r1)     // Catch: java.util.concurrent.CancellationException -> L188
                    androidx.compose.foundation.interaction.DragInteraction r15 = (androidx.compose.foundation.interaction.DragInteraction) r15     // Catch: java.util.concurrent.CancellationException -> L188
                    goto L18f
                L186:
                    r0 = r1
                    r1 = r7
                L188:
                    androidx.compose.foundation.interaction.DragInteraction$Cancel r15 = new androidx.compose.foundation.interaction.DragInteraction$Cancel
                    r15.<init>(r1)
                    androidx.compose.foundation.interaction.DragInteraction r15 = (androidx.compose.foundation.interaction.DragInteraction) r15
                L18f:
                    androidx.compose.material3.RangeSliderState r1 = r14.$state
                    kotlin.jvm.functions.Function1 r1 = r1.getGestureEndAction$material3_release()
                    boolean r2 = r0.element
                    java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                    r1.invoke(r2)
                    kotlinx.coroutines.CoroutineScope r6 = r14.$$this$coroutineScope
                    androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2 r1 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2
                    androidx.compose.material3.RangeSliderLogic r2 = r14.$rangeSliderLogic
                    r1.<init>(r2, r0, r15, r5)
                    r9 = r1
                    kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
                    r10 = 3
                    r11 = 0
                    r7 = 0
                    r8 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
                    kotlin.Unit r15 = kotlin.Unit.INSTANCE
                    return r15
            }
        }

        AnonymousClass1(androidx.compose.ui.input.pointer.PointerInputScope r1, androidx.compose.material3.RangeSliderState r2, androidx.compose.material3.RangeSliderLogic r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1> r4) {
                r0 = this;
                r0.$$this$pointerInput = r1
                r0.$state = r2
                r0.$rangeSliderLogic = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
                r4 = this;
                androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1 r0 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r4.$$this$pointerInput
                androidx.compose.material3.RangeSliderState r2 = r4.$state
                androidx.compose.material3.RangeSliderLogic r3 = r4.$rangeSliderLogic
                r0.<init>(r1, r2, r3, r6)
                r0.L$0 = r5
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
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
                androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1 r1 = (androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1.AnonymousClass1) r1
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
                goto L38
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
                androidx.compose.ui.input.pointer.PointerInputScope r1 = r7.$$this$pointerInput
                androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1 r3 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1
                androidx.compose.material3.RangeSliderState r4 = r7.$state
                androidx.compose.material3.RangeSliderLogic r5 = r7.$rangeSliderLogic
                r6 = 0
                r3.<init>(r4, r5, r8, r6)
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r8 = r7
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r7.label = r2
                java.lang.Object r8 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r1, r3, r8)
                if (r8 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
        }
    }

    SliderKt$rangeSliderPressDragModifier$1(androidx.compose.material3.RangeSliderState r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, kotlin.coroutines.Continuation<? super androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1> r4) {
            r0 = this;
            r0.$state = r1
            r0.$startInteractionSource = r2
            r0.$endInteractionSource = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1 r0 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1
            androidx.compose.material3.RangeSliderState r1 = r4.$state
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r4.$startInteractionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r4.$endInteractionSource
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1 r1 = (androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3f
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r7 = (androidx.compose.ui.input.pointer.PointerInputScope) r7
            androidx.compose.material3.RangeSliderLogic r1 = new androidx.compose.material3.RangeSliderLogic
            androidx.compose.material3.RangeSliderState r3 = r6.$state
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r6.$startInteractionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r6.$endInteractionSource
            r1.<init>(r3, r4, r5)
            androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1 r3 = new androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1
            androidx.compose.material3.RangeSliderState r4 = r6.$state
            r5 = 0
            r3.<init>(r7, r4, r1, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r3, r7)
            if (r7 != r0) goto L3f
            return r0
        L3f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
