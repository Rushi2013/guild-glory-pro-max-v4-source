package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", i = {}, l = {275, 277}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableNode$onDragStopped$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ long $velocity;
    java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableNode<T> this$0;

    /* compiled from: AnchoredDraggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "T", "availableVelocity"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", i = {0}, l = {280}, m = "invokeSuspend", n = {"availableVelocity"}, s = {"J$0"})
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, java.lang.Object> {
        /* synthetic */ long J$0;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableNode<T> this$0;

        AnonymousClass1(androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1 = r2.this$0
                r0.<init>(r1, r4)
                androidx.compose.ui.unit.Velocity r3 = (androidx.compose.ui.unit.Velocity) r3
                long r3 = r3.m6545unboximpl()
                r0.J$0 = r3
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.unit.Velocity r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r4) {
                r2 = this;
                androidx.compose.ui.unit.Velocity r3 = (androidx.compose.ui.unit.Velocity) r3
                long r0 = r3.m6545unboximpl()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                java.lang.Object r3 = r2.m393invokesFctU(r0, r4)
                return r3
        }

        /* renamed from: invoke-sF-c-tU  reason: not valid java name */
        public final java.lang.Object m393invokesFctU(long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r3) {
                r0 = this;
                androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
                kotlin.coroutines.Continuation r1 = r0.create(r1, r3)
                androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 r1 = (androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1.AnonymousClass1) r1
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
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                long r0 = r7.J$0
                java.lang.Object r2 = r7.L$0
                androidx.compose.foundation.gestures.AnchoredDraggableNode r2 = (androidx.compose.foundation.gestures.AnchoredDraggableNode) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L41
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                long r3 = r7.J$0
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
                androidx.compose.foundation.gestures.AnchoredDraggableState r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r8)
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r5 = r7.this$0
                float r5 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m380access$toFloatTH1AsA0(r5, r3)
                r6 = r7
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r7.L$0 = r8
                r7.J$0 = r3
                r7.label = r2
                java.lang.Object r1 = r1.settle(r5, r6)
                if (r1 != r0) goto L3e
                return r0
            L3e:
                r2 = r8
                r8 = r1
                r0 = r3
            L41:
                java.lang.Number r8 = (java.lang.Number) r8
                float r8 = r8.floatValue()
                long r2 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m383access$toVelocityadjELrA(r2, r8)
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
                androidx.compose.foundation.gestures.AnchoredDraggableState r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r8)
                float r8 = r8.requireOffset()
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r4 = r7.this$0
                androidx.compose.foundation.gestures.AnchoredDraggableState r4 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r4)
                androidx.compose.foundation.gestures.DraggableAnchors r4 = r4.getAnchors()
                float r4 = r4.minAnchor()
                androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r5 = r7.this$0
                androidx.compose.foundation.gestures.AnchoredDraggableState r5 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r5)
                androidx.compose.foundation.gestures.DraggableAnchors r5 = r5.getAnchors()
                float r5 = r5.maxAnchor()
                int r5 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r5 >= 0) goto L79
                int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r8 > 0) goto L7a
            L79:
                r0 = r2
            L7a:
                androidx.compose.ui.unit.Velocity r8 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
                return r8
        }
    }

    AnchoredDraggableNode$onDragStopped$1(androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1, long r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1> r4) {
            r0 = this;
            r0.this$0 = r1
            r0.$velocity = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1 r4 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r0 = r3.this$0
            long r1 = r3.$velocity
            r4.<init>(r0, r1, r5)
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
            androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1 r1 = (androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L80
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            java.lang.Object r0 = r7.L$0
            androidx.compose.foundation.gestures.AnchoredDraggableNode r0 = (androidx.compose.foundation.gestures.AnchoredDraggableNode) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.OverscrollEffect r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r8)
            if (r8 != 0) goto L59
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r2 = r7.this$0
            long r4 = r7.$velocity
            long r4 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m378access$reverseIfNeededAH228Gc(r2, r4)
            float r2 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m380access$toFloatTH1AsA0(r2, r4)
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = r1.settle(r2, r4)
            if (r1 != r0) goto L4d
            return r0
        L4d:
            r0 = r8
            r8 = r1
        L4f:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            androidx.compose.foundation.gestures.AnchoredDraggableNode.m383access$toVelocityadjELrA(r0, r8)
            goto L80
        L59:
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.OverscrollEffect r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1 = r7.this$0
            long r3 = r7.$velocity
            long r3 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m378access$reverseIfNeededAH228Gc(r1, r3)
            androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r5 = r7.this$0
            r6 = 0
            r1.<init>(r5, r6)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.label = r2
            java.lang.Object r8 = r8.mo217applyToFlingBMRW4eQ(r3, r1, r5)
            if (r8 != r0) goto L80
            return r0
        L80:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
