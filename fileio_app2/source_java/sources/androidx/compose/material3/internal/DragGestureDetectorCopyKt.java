package androidx.compose.material3.internal;
/* compiled from: DragGestureDetectorCopy.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aa\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f26\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aW\u0010\u0016\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u000e2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u0018H\u0082Hø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001e\u0010\u001c\u001a\u00020\u001d*\u00020\u001e2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u001e\u0010!\u001a\u00020\u0005*\u00020\"2\u0006\u0010\u000b\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010$\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"defaultTouchSlop", "Landroidx/compose/ui/unit/Dp;", "F", "mouseSlop", "mouseToTouchSlopRatio", "", "awaitHorizontalPointerSlopOrCancellation", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerType", "Landroidx/compose/ui/input/pointer/PointerType;", "onPointerSlopReached", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "change", "overSlop", "", "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitPointerSlopOrCancellation", "getDragDirectionValue", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "awaitPointerSlopOrCancellation-pn7EDYM", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPointerUp", "", "Landroidx/compose/ui/input/pointer/PointerEvent;", "isPointerUp-DmW0f2w", "(Landroidx/compose/ui/input/pointer/PointerEvent;J)Z", "pointerSlop", "Landroidx/compose/ui/platform/ViewConfiguration;", "pointerSlop-E8SPZFQ", "(Landroidx/compose/ui/platform/ViewConfiguration;I)F", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DragGestureDetectorCopyKt {
    private static final float defaultTouchSlop = 0.0f;
    private static final float mouseSlop = 0.0f;
    private static final float mouseToTouchSlopRatio = 0.0f;

    static {
            r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.internal.DragGestureDetectorCopyKt.mouseSlop = r0
            r1 = 18
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.internal.DragGestureDetectorCopyKt.defaultTouchSlop = r1
            float r0 = r0 / r1
            androidx.compose.material3.internal.DragGestureDetectorCopyKt.mouseToTouchSlopRatio = r0
            return
    }

    /* renamed from: awaitHorizontalPointerSlopOrCancellation-gDDlDlE  reason: not valid java name */
    public static final java.lang.Object m2573awaitHorizontalPointerSlopOrCancellationgDDlDlE(androidx.compose.ui.input.pointer.AwaitPointerEventScope r20, long r21, int r23, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r24, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r25) {
            r0 = r21
            r2 = r25
            boolean r3 = r2 instanceof androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1
            if (r3 == 0) goto L18
            r3 = r2
            androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r5
            if (r4 == 0) goto L18
            int r2 = r3.label
            int r2 = r2 - r5
            r3.label = r2
            goto L1d
        L18:
            androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = new androidx.compose.material3.internal.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L1d:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L75
            if (r5 == r8) goto L55
            if (r5 != r7) goto L4d
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$3
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            java.lang.Object r10 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            java.lang.Object r11 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r11 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r11
            java.lang.Object r12 = r3.L$0
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r0
            r0 = r11
            r11 = r10
            r10 = r3
            r3 = r1
            r1 = r12
            goto L15b
        L4d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L55:
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref.LongRef) r5
            java.lang.Object r10 = r3.L$1
            androidx.compose.ui.input.pointer.AwaitPointerEventScope r10 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.ResultKt.throwOnFailure(r2)
            r18 = r3
            r3 = r0
            r0 = r10
            r10 = r18
            r19 = r5
            r5 = r1
            r1 = r11
            r11 = r19
            goto Lba
        L75:
            kotlin.ResultKt.throwOnFailure(r2)
            androidx.compose.ui.input.pointer.PointerEvent r2 = r20.getCurrentEvent()
            boolean r2 = m2575isPointerUpDmW0f2w(r2, r0)
            if (r2 == 0) goto L84
            goto L17e
        L84:
            androidx.compose.ui.platform.ViewConfiguration r2 = r20.getViewConfiguration()
            r5 = r23
            float r2 = m2576pointerSlopE8SPZFQ(r2, r5)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            r0 = r20
            r1 = r24
            r10 = r5
            r5 = r3
            r3 = r2
            r2 = 0
        L9d:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r10
            r5.L$3 = r9
            r5.F$0 = r3
            r5.F$1 = r2
            r5.label = r8
            java.lang.Object r11 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r9, r5, r8, r9)
            if (r11 != r4) goto Lb2
            return r4
        Lb2:
            r18 = r3
            r3 = r2
            r2 = r11
            r11 = r10
            r10 = r5
            r5 = r18
        Lba:
            androidx.compose.ui.input.pointer.PointerEvent r2 = (androidx.compose.ui.input.pointer.PointerEvent) r2
            java.util.List r12 = r2.getChanges()
            int r13 = r12.size()
            r14 = 0
            r15 = r14
        Lc6:
            if (r15 >= r13) goto Le3
            java.lang.Object r16 = r12.get(r15)
            r17 = r16
            androidx.compose.ui.input.pointer.PointerInputChange r17 = (androidx.compose.ui.input.pointer.PointerInputChange) r17
            long r8 = r17.m5044getIdJ3iCeTQ()
            long r6 = r11.element
            boolean r6 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r8, r6)
            if (r6 == 0) goto Ldd
            goto Le5
        Ldd:
            int r15 = r15 + 1
            r7 = 2
            r8 = 1
            r9 = 0
            goto Lc6
        Le3:
            r16 = 0
        Le5:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r16)
            r6 = r16
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r7 = r6.isConsumed()
            if (r7 == 0) goto Lf4
            goto L161
        Lf4:
            boolean r7 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r6)
            if (r7 == 0) goto L127
            java.util.List r2 = r2.getChanges()
            int r6 = r2.size()
        L102:
            if (r14 >= r6) goto L115
            java.lang.Object r7 = r2.get(r14)
            r8 = r7
            androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
            boolean r8 = r8.getPressed()
            if (r8 == 0) goto L112
            goto L116
        L112:
            int r14 = r14 + 1
            goto L102
        L115:
            r7 = 0
        L116:
            androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
            if (r7 != 0) goto L11b
            goto L161
        L11b:
            long r6 = r7.m5044getIdJ3iCeTQ()
            r11.element = r6
            r2 = r3
            r3 = r5
            r5 = r10
            r10 = r11
            r7 = 2
            goto L165
        L127:
            long r7 = r6.m5046getPositionF1C5BW0()
            long r12 = r6.m5047getPreviousPositionF1C5BW0()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r12)
            float r2 = r2 - r7
            float r2 = r2 + r3
            float r3 = java.lang.Math.abs(r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L169
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r10.L$0 = r1
            r10.L$1 = r0
            r10.L$2 = r11
            r10.L$3 = r6
            r10.F$0 = r5
            r10.F$1 = r2
            r7 = 2
            r10.label = r7
            java.lang.Object r3 = r0.awaitPointerEvent(r3, r10)
            if (r3 != r4) goto L159
            return r4
        L159:
            r3 = r5
            r5 = r6
        L15b:
            boolean r5 = r5.isConsumed()
            if (r5 == 0) goto L163
        L161:
            r9 = 0
            goto L17e
        L163:
            r5 = r10
            r10 = r11
        L165:
            r8 = 1
            r9 = 0
            goto L9d
        L169:
            r7 = 2
            float r3 = java.lang.Math.signum(r2)
            float r3 = r3 * r5
            float r2 = r2 - r3
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r1.invoke(r6, r2)
            boolean r2 = r6.isConsumed()
            if (r2 == 0) goto L17f
            r9 = r6
        L17e:
            return r9
        L17f:
            r3 = r5
            r5 = r10
            r10 = r11
            r2 = 0
            goto L165
    }

    /* renamed from: awaitPointerSlopOrCancellation-pn7EDYM  reason: not valid java name */
    private static final java.lang.Object m2574awaitPointerSlopOrCancellationpn7EDYM(androidx.compose.ui.input.pointer.AwaitPointerEventScope r16, long r17, int r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputChange, ? super java.lang.Float, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Float> r21, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerInputChange> r22) {
            r0 = r16
            r1 = r17
            r3 = r21
            r4 = r22
            androidx.compose.ui.input.pointer.PointerEvent r5 = r16.getCurrentEvent()
            boolean r5 = m2575isPointerUpDmW0f2w(r5, r1)
            r6 = 0
            if (r5 == 0) goto L14
            return r6
        L14:
            androidx.compose.ui.platform.ViewConfiguration r5 = r16.getViewConfiguration()
            r7 = r19
            float r5 = m2576pointerSlopE8SPZFQ(r5, r7)
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r7.element = r1
            r2 = 0
        L26:
            r8 = 0
            kotlin.jvm.internal.InlineMarker.mark(r8)
            r9 = 1
            java.lang.Object r10 = androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, r6, r4, r9, r6)
            kotlin.jvm.internal.InlineMarker.mark(r9)
            androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
            java.util.List r11 = r10.getChanges()
            int r12 = r11.size()
            r13 = r8
        L3d:
            if (r13 >= r12) goto L65
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            androidx.compose.ui.input.pointer.PointerInputChange r15 = (androidx.compose.ui.input.pointer.PointerInputChange) r15
            long r8 = r15.m5044getIdJ3iCeTQ()
            r15 = r2
            long r1 = r7.element
            boolean r1 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r8, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = r1
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5f
            goto L67
        L5f:
            int r13 = r13 + 1
            r2 = r15
            r8 = 0
            r9 = 1
            goto L3d
        L65:
            r15 = r2
            r14 = r6
        L67:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            boolean r1 = r14.isConsumed()
            if (r1 == 0) goto L73
            return r6
        L73:
            boolean r1 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r14)
            if (r1 == 0) goto Lad
            java.util.List r1 = r10.getChanges()
            int r2 = r1.size()
            r8 = 0
        L82:
            if (r8 >= r2) goto La0
            java.lang.Object r9 = r1.get(r8)
            r10 = r9
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
            boolean r10 = r10.getPressed()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r11 = r10
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L9d
            goto La1
        L9d:
            int r8 = r8 + 1
            goto L82
        La0:
            r9 = r6
        La1:
            androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
            if (r9 != 0) goto La6
            return r6
        La6:
            long r1 = r9.m5044getIdJ3iCeTQ()
            r7.element = r1
            goto Lf1
        Lad:
            long r1 = r14.m5046getPositionF1C5BW0()
            long r8 = r14.m5047getPreviousPositionF1C5BW0()
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            java.lang.Object r1 = r3.invoke(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r8)
            java.lang.Object r2 = r3.invoke(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r1 = r1 - r2
            float r2 = r15 + r1
            float r1 = java.lang.Math.abs(r2)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto Lf4
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r8 = 0
            kotlin.jvm.internal.InlineMarker.mark(r8)
            r0.awaitPointerEvent(r1, r4)
            r1 = 1
            kotlin.jvm.internal.InlineMarker.mark(r1)
            boolean r1 = r14.isConsumed()
            if (r1 == 0) goto Lf0
            return r6
        Lf0:
            r15 = r2
        Lf1:
            r2 = r20
            goto L10b
        Lf4:
            float r1 = java.lang.Math.signum(r2)
            float r1 = r1 * r5
            float r2 = r2 - r1
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
            r2 = r20
            r2.invoke(r14, r1)
            boolean r1 = r14.isConsumed()
            if (r1 == 0) goto L10a
            return r14
        L10a:
            r15 = 0
        L10b:
            r2 = r15
            goto L26
    }

    /* renamed from: isPointerUp-DmW0f2w  reason: not valid java name */
    private static final boolean m2575isPointerUpDmW0f2w(androidx.compose.ui.input.pointer.PointerEvent r6, long r7) {
            java.util.List r6 = r6.getChanges()
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L21
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            long r4 = r4.m5044getIdJ3iCeTQ()
            boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r7)
            if (r4 == 0) goto L1e
            goto L22
        L1e:
            int r2 = r2 + 1
            goto La
        L21:
            r3 = 0
        L22:
            androidx.compose.ui.input.pointer.PointerInputChange r3 = (androidx.compose.ui.input.pointer.PointerInputChange) r3
            r6 = 1
            if (r3 == 0) goto L2e
            boolean r7 = r3.getPressed()
            if (r7 != r6) goto L2e
            r1 = r6
        L2e:
            r6 = r6 ^ r1
            return r6
    }

    /* renamed from: pointerSlop-E8SPZFQ  reason: not valid java name */
    public static final float m2576pointerSlopE8SPZFQ(androidx.compose.ui.platform.ViewConfiguration r1, int r2) {
            androidx.compose.ui.input.pointer.PointerType$Companion r0 = androidx.compose.ui.input.pointer.PointerType.Companion
            int r0 = r0.m5123getMouseT8wyACA()
            boolean r2 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r2, r0)
            if (r2 == 0) goto L14
            float r1 = r1.getTouchSlop()
            float r2 = androidx.compose.material3.internal.DragGestureDetectorCopyKt.mouseToTouchSlopRatio
            float r1 = r1 * r2
            goto L18
        L14:
            float r1 = r1.getTouchSlop()
        L18:
            return r1
    }
}
