package androidx.compose.foundation.gestures;
/* compiled from: TransformGestureDetector.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {59, 61}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$awaitEachGesture", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom"}, s = {"L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransformGestureDetectorKt$detectTransformGestures$2 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function4<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset, java.lang.Float, java.lang.Float, kotlin.Unit> $onGesture;
    final /* synthetic */ boolean $panZoomLock;
    float F$0;
    float F$1;
    float F$2;
    int I$0;
    int I$1;
    long J$0;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    TransformGestureDetectorKt$detectTransformGestures$2(boolean r1, kotlin.jvm.functions.Function4<? super androidx.compose.ui.geometry.Offset, ? super androidx.compose.ui.geometry.Offset, ? super java.lang.Float, ? super java.lang.Float, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2> r3) {
            r0 = this;
            r0.$panZoomLock = r1
            r0.$onGesture = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2 r0 = new androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2
            boolean r1 = r3.$panZoomLock
            kotlin.jvm.functions.Function4<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset, java.lang.Float, java.lang.Float, kotlin.Unit> r2 = r3.$onGesture
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2 r1 = (androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            r24 = this;
            r0 = r24
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 2
            r5 = 0
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L47
            if (r2 == r7) goto L33
            if (r2 != r4) goto L2b
            int r2 = r0.I$1
            float r8 = r0.F$2
            int r9 = r0.I$0
            long r10 = r0.J$0
            float r12 = r0.F$1
            float r13 = r0.F$0
            java.lang.Object r14 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r14 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r14
            kotlin.ResultKt.throwOnFailure(r25)
            r4 = r25
            goto La4
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L33:
            int r2 = r0.I$1
            float r8 = r0.F$2
            int r9 = r0.I$0
            long r10 = r0.J$0
            float r12 = r0.F$1
            float r13 = r0.F$0
            java.lang.Object r14 = r0.L$0
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r14 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r14
            kotlin.ResultKt.throwOnFailure(r25)
            goto L89
        L47:
            kotlin.ResultKt.throwOnFailure(r25)
            java.lang.Object r2 = r0.L$0
            r14 = r2
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r14 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r14
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r12 = r2.m3615getZeroF1C5BW0()
            androidx.compose.ui.platform.ViewConfiguration r2 = r14.getViewConfiguration()
            float r2 = r2.getTouchSlop()
            r11 = r0
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r0.L$0 = r14
            r0.F$0 = r5
            r0.F$1 = r3
            r0.J$0 = r12
            r0.I$0 = r6
            r0.F$2 = r2
            r0.I$1 = r6
            r0.label = r7
            r9 = 0
            r10 = 0
            r15 = 2
            r16 = 0
            r8 = r14
            r17 = r12
            r12 = r15
            r13 = r16
            java.lang.Object r8 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r8, r9, r10, r11, r12, r13)
            if (r8 != r1) goto L82
            return r1
        L82:
            r8 = r2
            r12 = r3
            r13 = r5
            r2 = r6
            r9 = r2
            r10 = r17
        L89:
            r15 = r0
            kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15
            r0.L$0 = r14
            r0.F$0 = r13
            r0.F$1 = r12
            r0.J$0 = r10
            r0.I$0 = r9
            r0.F$2 = r8
            r0.I$1 = r2
            r0.label = r4
            r4 = 0
            java.lang.Object r4 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r14, r4, r15, r7, r4)
            if (r4 != r1) goto La4
            return r1
        La4:
            androidx.compose.ui.input.pointer.PointerEvent r4 = (androidx.compose.ui.input.pointer.PointerEvent) r4
            java.util.List r15 = r4.getChanges()
            int r3 = r15.size()
            r5 = r6
        Laf:
            if (r5 >= r3) goto Lc2
            java.lang.Object r19 = r15.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r19 = (androidx.compose.ui.input.pointer.PointerInputChange) r19
            boolean r19 = r19.isConsumed()
            if (r19 == 0) goto Lbf
            r3 = r7
            goto Lc3
        Lbf:
            int r5 = r5 + 1
            goto Laf
        Lc2:
            r3 = r6
        Lc3:
            if (r3 != 0) goto L180
            float r5 = androidx.compose.foundation.gestures.TransformGestureDetectorKt.calculateZoom(r4)
            float r15 = androidx.compose.foundation.gestures.TransformGestureDetectorKt.calculateRotation(r4)
            r25 = r8
            long r7 = androidx.compose.foundation.gestures.TransformGestureDetectorKt.calculatePan(r4)
            if (r9 != 0) goto L116
            float r12 = r12 * r5
            float r13 = r13 + r15
            long r10 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r10, r7)
            float r20 = androidx.compose.foundation.gestures.TransformGestureDetectorKt.calculateCentroidSize(r4, r6)
            r19 = r1
            r6 = 1
            float r1 = (float) r6
            float r1 = r1 - r12
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 * r20
            r22 = 1078530011(0x40490fdb, float:3.1415927)
            float r22 = r22 * r13
            float r22 = r22 * r20
            r20 = 1127481344(0x43340000, float:180.0)
            float r22 = r22 / r20
            float r20 = java.lang.Math.abs(r22)
            float r22 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r10)
            int r1 = (r1 > r25 ? 1 : (r1 == r25 ? 0 : -1))
            if (r1 > 0) goto L109
            int r1 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r1 > 0) goto L109
            int r1 = (r22 > r25 ? 1 : (r22 == r25 ? 0 : -1))
            if (r1 <= 0) goto L119
        L109:
            boolean r1 = r0.$panZoomLock
            if (r1 == 0) goto L113
            int r1 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r1 >= 0) goto L113
            r2 = r6
            goto L114
        L113:
            r2 = 0
        L114:
            r9 = r6
            goto L119
        L116:
            r19 = r1
            r6 = 1
        L119:
            if (r9 == 0) goto L177
            r1 = 0
            long r20 = androidx.compose.foundation.gestures.TransformGestureDetectorKt.calculateCentroid(r4, r1)
            if (r2 == 0) goto L123
            r15 = 0
        L123:
            r18 = 0
            int r22 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r22 != 0) goto L141
            r17 = 1065353216(0x3f800000, float:1.0)
            int r22 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r22 != 0) goto L13e
            androidx.compose.ui.geometry.Offset$Companion r22 = androidx.compose.ui.geometry.Offset.Companion
            r23 = r2
            long r1 = r22.m3615getZeroF1C5BW0()
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r7, r1)
            if (r1 != 0) goto L15a
            goto L145
        L13e:
            r23 = r2
            goto L145
        L141:
            r23 = r2
            r17 = 1065353216(0x3f800000, float:1.0)
        L145:
            kotlin.jvm.functions.Function4<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset, java.lang.Float, java.lang.Float, kotlin.Unit> r1 = r0.$onGesture
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r20)
            androidx.compose.ui.geometry.Offset r7 = androidx.compose.ui.geometry.Offset.m3588boximpl(r7)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
            r1.invoke(r2, r7, r5, r8)
        L15a:
            java.util.List r1 = r4.getChanges()
            int r2 = r1.size()
            r5 = 0
        L163:
            if (r5 >= r2) goto L17d
            java.lang.Object r7 = r1.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            boolean r8 = androidx.compose.ui.input.pointer.PointerEventKt.positionChanged(r7)
            if (r8 == 0) goto L174
            r7.consume()
        L174:
            int r5 = r5 + 1
            goto L163
        L177:
            r23 = r2
            r17 = 1065353216(0x3f800000, float:1.0)
            r18 = 0
        L17d:
            r2 = r23
            goto L189
        L180:
            r19 = r1
            r6 = r7
            r25 = r8
            r17 = 1065353216(0x3f800000, float:1.0)
            r18 = 0
        L189:
            if (r3 != 0) goto L1b2
            java.util.List r1 = r4.getChanges()
            int r3 = r1.size()
            r4 = 0
        L194:
            if (r4 >= r3) goto L1b2
            java.lang.Object r5 = r1.get(r4)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            boolean r5 = r5.getPressed()
            if (r5 == 0) goto L1af
            r8 = r25
            r7 = r6
            r3 = r17
            r5 = r18
            r1 = r19
            r4 = 2
            r6 = 0
            goto L89
        L1af:
            int r4 = r4 + 1
            goto L194
        L1b2:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
