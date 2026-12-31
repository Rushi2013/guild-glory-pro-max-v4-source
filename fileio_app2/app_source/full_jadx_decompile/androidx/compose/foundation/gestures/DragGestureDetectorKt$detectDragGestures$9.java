package androidx.compose.foundation.gestures;
/* compiled from: DragGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9", f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {247, 253, 972, 1014, 1025}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "initialDown", "awaitTouchSlop", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$2", "L$3", "L$4"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DragGestureDetectorKt$detectDragGestures$9 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDrag;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDragCancel;
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> $onDragEnd;
    final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> $onDragStart;
    final /* synthetic */ androidx.compose.foundation.gestures.Orientation $orientationLock;
    final /* synthetic */ kotlin.jvm.internal.Ref.LongRef $overSlop;
    final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $shouldAwaitTouchSlop;
    float F$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    java.lang.Object L$6;
    boolean Z$0;
    int label;

    DragGestureDetectorKt$detectDragGestures$9(kotlin.jvm.functions.Function0<java.lang.Boolean> r1, kotlin.jvm.internal.Ref.LongRef r2, androidx.compose.foundation.gestures.Orientation r3, kotlin.jvm.functions.Function3<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9> r8) {
            r0 = this;
            r0.$shouldAwaitTouchSlop = r1
            r0.$overSlop = r2
            r0.$orientationLock = r3
            r0.$onDragStart = r4
            r0.$onDrag = r5
            r0.$onDragCancel = r6
            r0.$onDragEnd = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
            r10 = this;
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9 r9 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r10.$shouldAwaitTouchSlop
            kotlin.jvm.internal.Ref$LongRef r2 = r10.$overSlop
            androidx.compose.foundation.gestures.Orientation r3 = r10.$orientationLock
            kotlin.jvm.functions.Function3<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r10.$onDragStart
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r5 = r10.$onDrag
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r10.$onDragCancel
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r7 = r10.$onDragEnd
            r0 = r9
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.L$0 = r11
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            return r9
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$9) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            r9 = 0
            if (r2 == 0) goto Lad
            if (r2 == r8) goto La3
            if (r2 == r6) goto L91
            if (r2 == r5) goto L6a
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r2 = r0.L$4
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            java.lang.Object r4 = r0.L$3
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r4
            java.lang.Object r5 = r0.L$2
            androidx.compose.foundation.gestures.Orientation r5 = (androidx.compose.foundation.gestures.Orientation) r5
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r22)
            r7 = r9
            r9 = r8
            r8 = r3
            r3 = r22
            goto L28a
        L39:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L41:
            float r2 = r0.F$0
            java.lang.Object r6 = r0.L$6
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            java.lang.Object r10 = r0.L$5
            androidx.compose.foundation.gestures.TouchSlopDetector r10 = (androidx.compose.foundation.gestures.TouchSlopDetector) r10
            java.lang.Object r11 = r0.L$4
            kotlin.jvm.internal.Ref$LongRef r11 = (kotlin.jvm.internal.Ref.LongRef) r11
            java.lang.Object r12 = r0.L$3
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref.LongRef) r12
            java.lang.Object r13 = r0.L$2
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r13 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r13
            java.lang.Object r14 = r0.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            java.lang.Object r15 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r15 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r15
            kotlin.ResultKt.throwOnFailure(r22)
            r7 = r4
            r3 = r12
            r12 = r10
            r10 = r15
            r15 = r11
            r11 = r13
            goto L20d
        L6a:
            float r2 = r0.F$0
            java.lang.Object r6 = r0.L$5
            androidx.compose.foundation.gestures.TouchSlopDetector r6 = (androidx.compose.foundation.gestures.TouchSlopDetector) r6
            java.lang.Object r10 = r0.L$4
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            java.lang.Object r11 = r0.L$3
            kotlin.jvm.internal.Ref$LongRef r11 = (kotlin.jvm.internal.Ref.LongRef) r11
            java.lang.Object r12 = r0.L$2
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r12 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r12
            java.lang.Object r13 = r0.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
            java.lang.Object r14 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r14 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r14
            kotlin.ResultKt.throwOnFailure(r22)
            r15 = r10
            r10 = r14
            r14 = r11
            r11 = r12
            r12 = r6
            r6 = r13
            r13 = r22
            goto L14e
        L91:
            boolean r2 = r0.Z$0
            java.lang.Object r6 = r0.L$1
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            java.lang.Object r10 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            kotlin.ResultKt.throwOnFailure(r22)
            r11 = r10
            r10 = r6
            r6 = r22
            goto Lf5
        La3:
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
            kotlin.ResultKt.throwOnFailure(r22)
            r10 = r22
            goto Lc4
        Lad:
            kotlin.ResultKt.throwOnFailure(r22)
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
            androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r11 = r0
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r0.L$0 = r2
            r0.label = r8
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(r2, r7, r10, r11)
            if (r10 != r1) goto Lc4
            return r1
        Lc4:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            kotlin.jvm.functions.Function0<java.lang.Boolean> r11 = r0.$shouldAwaitTouchSlop
            java.lang.Object r11 = r11.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r15 = r11.booleanValue()
            if (r15 != 0) goto Ld7
            r10.consume()
        Ld7:
            r14 = r0
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r0.L$0 = r2
            r0.L$1 = r10
            r0.Z$0 = r15
            r0.label = r6
            r12 = 0
            r13 = 0
            r6 = 2
            r16 = 0
            r11 = r2
            r17 = r15
            r15 = r6
            java.lang.Object r6 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r11, r12, r13, r14, r15, r16)
            if (r6 != r1) goto Lf2
            return r1
        Lf2:
            r11 = r2
            r2 = r17
        Lf5:
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            kotlin.jvm.internal.Ref$LongRef r12 = r0.$overSlop
            androidx.compose.ui.geometry.Offset$Companion r13 = androidx.compose.ui.geometry.Offset.Companion
            long r13 = r13.m3615getZeroF1C5BW0()
            r12.element = r13
            if (r2 == 0) goto L231
        L103:
            long r12 = r6.m5044getIdJ3iCeTQ()
            int r2 = r6.m5049getTypeT8wyACA()
            androidx.compose.foundation.gestures.Orientation r10 = r0.$orientationLock
            kotlin.jvm.internal.Ref$LongRef r14 = r0.$overSlop
            androidx.compose.ui.input.pointer.PointerEvent r15 = r11.getCurrentEvent()
            boolean r15 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m408access$isPointerUpDmW0f2w(r15, r12)
            if (r15 == 0) goto L11d
            r7 = r4
            r10 = r9
            goto L216
        L11d:
            androidx.compose.ui.platform.ViewConfiguration r15 = r11.getViewConfiguration()
            float r2 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m425pointerSlopE8SPZFQ(r15, r2)
            kotlin.jvm.internal.Ref$LongRef r15 = new kotlin.jvm.internal.Ref$LongRef
            r15.<init>()
            r15.element = r12
            androidx.compose.foundation.gestures.TouchSlopDetector r12 = new androidx.compose.foundation.gestures.TouchSlopDetector
            r12.<init>(r10)
            r10 = r11
        L132:
            r13 = r0
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r0.L$0 = r10
            r0.L$1 = r6
            r0.L$2 = r11
            r0.L$3 = r14
            r0.L$4 = r15
            r0.L$5 = r12
            r0.L$6 = r9
            r0.F$0 = r2
            r0.label = r5
            java.lang.Object r13 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r11, r9, r13, r8, r9)
            if (r13 != r1) goto L14e
            return r1
        L14e:
            androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
            java.util.List r5 = r13.getChanges()
            int r7 = r5.size()
            r8 = 0
        L159:
            if (r8 >= r7) goto L17a
            java.lang.Object r18 = r5.get(r8)
            r19 = r18
            androidx.compose.ui.input.pointer.PointerInputChange r19 = (androidx.compose.ui.input.pointer.PointerInputChange) r19
            long r3 = r19.m5044getIdJ3iCeTQ()
            r22 = r10
            long r9 = r15.element
            boolean r3 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r3, r9)
            if (r3 == 0) goto L172
            goto L17e
        L172:
            int r8 = r8 + 1
            r10 = r22
            r3 = 5
            r4 = 4
            r9 = 0
            goto L159
        L17a:
            r22 = r10
            r18 = 0
        L17e:
            r3 = r18
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            if (r3 != 0) goto L189
        L184:
            r11 = r22
            r7 = 4
            goto L215
        L189:
            boolean r4 = r3.isConsumed()
            if (r4 == 0) goto L190
            goto L184
        L190:
            boolean r4 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r3)
            if (r4 == 0) goto L1bf
            java.util.List r3 = r13.getChanges()
            int r4 = r3.size()
            r5 = 0
        L19f:
            if (r5 >= r4) goto L1b2
            java.lang.Object r7 = r3.get(r5)
            r8 = r7
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            boolean r8 = r8.getPressed()
            if (r8 == 0) goto L1af
            goto L1b3
        L1af:
            int r5 = r5 + 1
            goto L19f
        L1b2:
            r7 = 0
        L1b3:
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto L1b8
            goto L184
        L1b8:
            long r3 = r7.m5044getIdJ3iCeTQ()
            r15.element = r3
            goto L1dc
        L1bf:
            androidx.compose.ui.geometry.Offset r4 = r12.m504addPointerInputChangeGcwITfU(r3, r2)
            if (r4 == 0) goto L1e6
            long r4 = r4.m3609unboximpl()
            r3.consume()
            r14.element = r4
            boolean r4 = r3.isConsumed()
            if (r4 == 0) goto L1d9
            r11 = r22
            r10 = r3
            r7 = 4
            goto L216
        L1d9:
            r12.reset()
        L1dc:
            r10 = r22
            r3 = 5
            r4 = 4
            r5 = 3
            r7 = 0
            r8 = 1
            r9 = 0
            goto L132
        L1e6:
            androidx.compose.ui.input.pointer.PointerEventPass r4 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5 = r0
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r10 = r22
            r0.L$0 = r10
            r0.L$1 = r6
            r0.L$2 = r11
            r0.L$3 = r14
            r0.L$4 = r15
            r0.L$5 = r12
            r0.L$6 = r3
            r0.F$0 = r2
            r7 = 4
            r0.label = r7
            java.lang.Object r4 = r11.awaitPointerEvent(r4, r5)
            if (r4 != r1) goto L207
            return r1
        L207:
            r20 = r6
            r6 = r3
            r3 = r14
            r14 = r20
        L20d:
            boolean r4 = r6.isConsumed()
            if (r4 == 0) goto L227
            r11 = r10
            r6 = r14
        L215:
            r10 = 0
        L216:
            if (r10 == 0) goto L231
            boolean r2 = r10.isConsumed()
            if (r2 == 0) goto L21f
            goto L231
        L21f:
            r4 = r7
            r3 = 5
            r5 = 3
            r7 = 0
            r8 = 1
            r9 = 0
            goto L103
        L227:
            r4 = r7
            r6 = r14
            r5 = 3
            r7 = 0
            r8 = 1
            r9 = 0
            r14 = r3
            r3 = 5
            goto L132
        L231:
            if (r10 == 0) goto L34b
            kotlin.jvm.functions.Function3<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r2 = r0.$onDragStart
            kotlin.jvm.internal.Ref$LongRef r3 = r0.$overSlop
            long r3 = r3.element
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
            r2.invoke(r6, r10, r3)
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r2 = r0.$onDrag
            kotlin.jvm.internal.Ref$LongRef r3 = r0.$overSlop
            long r3 = r3.element
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r3)
            r2.invoke(r10, r3)
            long r2 = r10.m5044getIdJ3iCeTQ()
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputChange, androidx.compose.ui.geometry.Offset, kotlin.Unit> r4 = r0.$onDrag
            androidx.compose.foundation.gestures.Orientation r5 = r0.$orientationLock
            androidx.compose.ui.input.pointer.PointerEvent r6 = r11.getCurrentEvent()
            boolean r6 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m408access$isPointerUpDmW0f2w(r6, r2)
            if (r6 == 0) goto L262
        L25f:
            r9 = 0
            goto L322
        L262:
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef
            r6.<init>()
            r6.element = r2
            r2 = r6
            r10 = r11
            r6 = r4
            r4 = r10
        L26d:
            r3 = r0
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r0.L$0 = r10
            r0.L$1 = r6
            r0.L$2 = r5
            r0.L$3 = r4
            r0.L$4 = r2
            r7 = 0
            r0.L$5 = r7
            r0.L$6 = r7
            r8 = 5
            r0.label = r8
            r9 = 1
            java.lang.Object r3 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r4, r7, r3, r9, r7)
            if (r3 != r1) goto L28a
            return r1
        L28a:
            androidx.compose.ui.input.pointer.PointerEvent r3 = (androidx.compose.ui.input.pointer.PointerEvent) r3
            java.util.List r11 = r3.getChanges()
            int r12 = r11.size()
            r13 = 0
        L295:
            if (r13 >= r12) goto L2b5
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
            long r7 = r15.m5044getIdJ3iCeTQ()
            r22 = r10
            long r9 = r2.element
            boolean r7 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r7, r9)
            if (r7 == 0) goto L2ad
            goto L2b8
        L2ad:
            int r13 = r13 + 1
            r10 = r22
            r7 = 0
            r8 = 5
            r9 = 1
            goto L295
        L2b5:
            r22 = r10
            r14 = 0
        L2b8:
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            if (r14 != 0) goto L2be
            r14 = 0
            goto L30f
        L2be:
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r7 == 0) goto L2ed
            java.util.List r3 = r3.getChanges()
            int r7 = r3.size()
            r8 = 0
        L2cd:
            if (r8 >= r7) goto L2e0
            java.lang.Object r9 = r3.get(r8)
            r10 = r9
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r10 = r10.getPressed()
            if (r10 == 0) goto L2dd
            goto L2e1
        L2dd:
            int r8 = r8 + 1
            goto L2cd
        L2e0:
            r9 = 0
        L2e1:
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            if (r9 != 0) goto L2e6
            goto L30f
        L2e6:
            long r7 = r9.m5044getIdJ3iCeTQ()
            r2.element = r7
            goto L347
        L2ed:
            long r7 = androidx.compose.ui.input.pointer.PointerEventKt.positionChangeIgnoreConsumed(r14)
            if (r5 != 0) goto L2f8
            float r3 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r7)
            goto L305
        L2f8:
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r5 != r3) goto L301
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            goto L305
        L301:
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
        L305:
            r7 = 0
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L30c
            r3 = 1
            goto L30d
        L30c:
            r3 = 0
        L30d:
            if (r3 != 0) goto L347
        L30f:
            if (r14 != 0) goto L313
            goto L25f
        L313:
            boolean r2 = r14.isConsumed()
            if (r2 == 0) goto L31b
            goto L25f
        L31b:
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r2 == 0) goto L330
            r9 = r14
        L322:
            if (r9 != 0) goto L32a
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.$onDragCancel
            r1.invoke()
            goto L34b
        L32a:
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, kotlin.Unit> r1 = r0.$onDragEnd
            r1.invoke(r9)
            goto L34b
        L330:
            long r2 = androidx.compose.ui.input.pointer.PointerEventKt.positionChange(r14)
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r6.invoke(r14, r2)
            r14.consume()
            long r2 = r14.m5044getIdJ3iCeTQ()
            r11 = r22
            r4 = r6
            goto L262
        L347:
            r10 = r22
            goto L26d
        L34b:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
