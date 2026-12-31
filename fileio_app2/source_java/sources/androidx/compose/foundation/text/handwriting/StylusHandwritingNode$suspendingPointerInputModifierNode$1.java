package androidx.compose.foundation.text.handwriting;
/* compiled from: StylusHandwriting.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1", f = "StylusHandwriting.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StylusHandwritingNode$suspendingPointerInputModifierNode$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.text.handwriting.StylusHandwritingNode this$0;

    /* compiled from: StylusHandwriting.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", i = {0, 1, 1, 1, 2, 2}, l = {134, 158, 186}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "pass", "$this$awaitEachGesture", "firstDown"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
    /* renamed from: androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ androidx.compose.foundation.text.handwriting.StylusHandwritingNode this$0;

        AnonymousClass1(androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1 r0 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1
                androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1 = r2.this$0
                r0.<init>(r1, r4)
                r0.L$0 = r3
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.AwaitPointerEventScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1 r1 = (androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1.AnonymousClass1) r1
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
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r0 = r18
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L49
                if (r2 == r7) goto L3f
                if (r2 == r4) goto L2b
                if (r2 != r3) goto L23
                java.lang.Object r2 = r0.L$1
                androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
                java.lang.Object r4 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r4 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r4
                kotlin.ResultKt.throwOnFailure(r19)
                r5 = r19
                goto L19e
            L23:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L2b:
                java.lang.Object r2 = r0.L$2
                androidx.compose.ui.input.pointer.PointerEventPass r2 = (androidx.compose.ui.input.pointer.PointerEventPass) r2
                java.lang.Object r7 = r0.L$1
                androidx.compose.ui.input.pointer.PointerInputChange r7 = (androidx.compose.ui.input.pointer.PointerInputChange) r7
                java.lang.Object r8 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
                kotlin.ResultKt.throwOnFailure(r19)
                r10 = r19
                r9 = r6
                goto Lf4
            L3f:
                java.lang.Object r2 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                kotlin.ResultKt.throwOnFailure(r19)
                r8 = r19
                goto L60
            L49:
                kotlin.ResultKt.throwOnFailure(r19)
                java.lang.Object r2 = r0.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r2 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r2
                androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r9 = r0
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r0.L$0 = r2
                r0.label = r7
                java.lang.Object r8 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown(r2, r7, r8, r9)
                if (r8 != r1) goto L60
                return r1
            L60:
                androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                int r9 = r8.m5049getTypeT8wyACA()
                androidx.compose.ui.input.pointer.PointerType$Companion r10 = androidx.compose.ui.input.pointer.PointerType.Companion
                int r10 = r10.m5124getStylusT8wyACA()
                boolean r9 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r9, r10)
                if (r9 != 0) goto L86
                int r9 = r8.m5049getTypeT8wyACA()
                androidx.compose.ui.input.pointer.PointerType$Companion r10 = androidx.compose.ui.input.pointer.PointerType.Companion
                int r10 = r10.m5122getEraserT8wyACA()
                boolean r9 = androidx.compose.ui.input.pointer.PointerType.m5118equalsimpl0(r9, r10)
                if (r9 == 0) goto L83
                goto L86
            L83:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            L86:
                long r9 = r8.m5046getPositionF1C5BW0()
                float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r9)
                r10 = 0
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r9 < 0) goto Lca
                long r11 = r8.m5046getPositionF1C5BW0()
                float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
                long r11 = r2.mo4957getSizeYbymL2g()
                int r11 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r11)
                float r11 = (float) r11
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 >= 0) goto Lca
                long r11 = r8.m5046getPositionF1C5BW0()
                float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r9 < 0) goto Lca
                long r9 = r8.m5046getPositionF1C5BW0()
                float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
                long r10 = r2.mo4957getSizeYbymL2g()
                int r10 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r10)
                float r10 = (float) r10
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r9 >= 0) goto Lca
                goto Lcb
            Lca:
                r7 = 0
            Lcb:
                androidx.compose.foundation.text.handwriting.StylusHandwritingNode r9 = r0.this$0
                boolean r9 = androidx.compose.foundation.text.handwriting.StylusHandwritingNode.access$getFocused$p(r9)
                if (r9 != 0) goto Ld9
                if (r7 == 0) goto Ld6
                goto Ld9
            Ld6:
                androidx.compose.ui.input.pointer.PointerEventPass r7 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                goto Ldb
            Ld9:
                androidx.compose.ui.input.pointer.PointerEventPass r7 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            Ldb:
                r9 = r6
                r17 = r8
                r8 = r2
                r2 = r7
                r7 = r17
            Le2:
                r10 = r0
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r0.L$0 = r8
                r0.L$1 = r7
                r0.L$2 = r2
                r0.label = r4
                java.lang.Object r10 = r8.awaitPointerEvent(r2, r10)
                if (r10 != r1) goto Lf4
                return r1
            Lf4:
                androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
                java.util.List r10 = r10.getChanges()
                int r11 = r10.size()
                r12 = 0
            Lff:
                if (r12 >= r11) goto L133
                java.lang.Object r13 = r10.get(r12)
                r14 = r13
                androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
                boolean r15 = r14.isConsumed()
                if (r15 != 0) goto L127
                long r4 = r14.m5044getIdJ3iCeTQ()
                r19 = r9
                r16 = r10
                long r9 = r7.m5044getIdJ3iCeTQ()
                boolean r4 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r4, r9)
                if (r4 == 0) goto L12b
                boolean r4 = r14.getPressed()
                if (r4 == 0) goto L12b
                goto L136
            L127:
                r19 = r9
                r16 = r10
            L12b:
                int r12 = r12 + 1
                r9 = r19
                r10 = r16
                r4 = 2
                goto Lff
            L133:
                r19 = r9
                r13 = r6
            L136:
                androidx.compose.ui.input.pointer.PointerInputChange r13 = (androidx.compose.ui.input.pointer.PointerInputChange) r13
                if (r13 != 0) goto L13b
                goto L150
            L13b:
                long r4 = r13.getUptimeMillis()
                long r9 = r7.getUptimeMillis()
                long r4 = r4 - r9
                androidx.compose.ui.platform.ViewConfiguration r9 = r8.getViewConfiguration()
                long r9 = r9.getLongPressTimeoutMillis()
                int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r4 < 0) goto L153
            L150:
                r9 = r19
                goto L170
            L153:
                long r4 = r13.m5046getPositionF1C5BW0()
                long r9 = r7.m5046getPositionF1C5BW0()
                long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r4, r9)
                float r4 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r4)
                androidx.compose.ui.platform.ViewConfiguration r5 = r8.getViewConfiguration()
                float r5 = r5.getHandwritingSlop()
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 <= 0) goto L1df
                r9 = r13
            L170:
                if (r9 == 0) goto L1dc
                androidx.compose.foundation.text.handwriting.StylusHandwritingNode r2 = r0.this$0
                kotlin.jvm.functions.Function0 r2 = r2.getOnHandwritingSlopExceeded()
                java.lang.Object r2 = r2.invoke()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L185
                goto L1dc
            L185:
                r9.consume()
                r2 = r7
                r4 = r8
            L18a:
                androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r7 = r0
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r0.L$0 = r4
                r0.L$1 = r2
                r0.L$2 = r6
                r0.label = r3
                java.lang.Object r5 = r4.awaitPointerEvent(r5, r7)
                if (r5 != r1) goto L19e
                return r1
            L19e:
                androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                java.util.List r5 = r5.getChanges()
                int r7 = r5.size()
                r8 = 0
            L1a9:
                if (r8 >= r7) goto L1d0
                java.lang.Object r9 = r5.get(r8)
                r10 = r9
                androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                boolean r11 = r10.isConsumed()
                if (r11 != 0) goto L1cd
                long r11 = r10.m5044getIdJ3iCeTQ()
                long r13 = r2.m5044getIdJ3iCeTQ()
                boolean r11 = androidx.compose.ui.input.pointer.PointerId.m5028equalsimpl0(r11, r13)
                if (r11 == 0) goto L1cd
                boolean r10 = r10.getPressed()
                if (r10 == 0) goto L1cd
                goto L1d1
            L1cd:
                int r8 = r8 + 1
                goto L1a9
            L1d0:
                r9 = r6
            L1d1:
                androidx.compose.ui.input.pointer.PointerInputChange r9 = (androidx.compose.ui.input.pointer.PointerInputChange) r9
                if (r9 != 0) goto L1d8
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            L1d8:
                r9.consume()
                goto L18a
            L1dc:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            L1df:
                r9 = r19
                r4 = 2
                goto Le2
        }
    }

    StylusHandwritingNode$suspendingPointerInputModifierNode$1(androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1 r0 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1 r1 = (androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1) r1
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
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            androidx.compose.ui.input.pointer.PointerInputScope r6 = (androidx.compose.ui.input.pointer.PointerInputScope) r6
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1 r1 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r3 = r5.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r6 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r6, r1, r3)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
