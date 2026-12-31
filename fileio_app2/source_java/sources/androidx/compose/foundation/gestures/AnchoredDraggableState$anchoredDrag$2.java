package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {835}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnchoredDraggableState$anchoredDrag$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState<T> this$0;


    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AnchoredDraggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "latestAnchors", "Landroidx/compose/foundation/gestures/DraggableAnchors;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {836}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass2<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> $block;
        /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ androidx.compose.foundation.gestures.AnchoredDraggableState<T> this$0;

        AnonymousClass2(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.AnchoredDragScope, ? super androidx.compose.foundation.gestures.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, androidx.compose.foundation.gestures.AnchoredDraggableState<T> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2.AnonymousClass2> r3) {
                r0 = this;
                r0.$block = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.$block
                androidx.compose.foundation.gestures.AnchoredDraggableState<T> r2 = r3.this$0
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        public final java.lang.Object invoke(androidx.compose.foundation.gestures.DraggableAnchors<T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2 r1 = (androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2.AnonymousClass2) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.compose.foundation.gestures.DraggableAnchors r1 = (androidx.compose.foundation.gestures.DraggableAnchors) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke(r1, r2)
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
                goto L2f
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                androidx.compose.foundation.gestures.DraggableAnchors r5 = (androidx.compose.foundation.gestures.DraggableAnchors) r5
                kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$block
                androidx.compose.foundation.gestures.AnchoredDraggableState<T> r3 = r4.this$0
                androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1 r3 = androidx.compose.foundation.gestures.AnchoredDraggableState.access$getAnchoredDragScope$p(r3)
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r3, r5, r4)
                if (r5 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
        }
    }

    AnchoredDraggableState$anchoredDrag$2(androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.gestures.AnchoredDragScope, ? super androidx.compose.foundation.gestures.DraggableAnchors<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2> r3) {
            r0 = this;
            r0.this$0 = r1
            r0.$block = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r3.this$0
            kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.$block
            r0.<init>(r1, r2, r4)
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r0.invoke2(r1)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = r1.create(r2)
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2 r2 = (androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2) r2
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r0)
            return r2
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
            goto L3b
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$1 r7 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$1
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r6.this$0
            r7.<init>(r1)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2
            kotlin.jvm.functions.Function3<androidx.compose.foundation.gestures.AnchoredDragScope, androidx.compose.foundation.gestures.DraggableAnchors<T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r6.$block
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r4 = r6.this$0
            r5 = 0
            r1.<init>(r3, r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.label = r2
            java.lang.Object r7 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$restartable(r7, r1, r3)
            if (r7 != r0) goto L3b
            return r0
        L3b:
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r7 = r6.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r7 = r7.getAnchors()
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.this$0
            float r0 = r0.getOffset()
            java.lang.Object r7 = r7.closestAnchor(r0)
            if (r7 == 0) goto L84
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.this$0
            androidx.compose.foundation.gestures.DraggableAnchors r0 = r0.getAnchors()
            float r0 = r0.positionOf(r7)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r1 = r6.this$0
            float r1 = r1.getOffset()
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L84
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.this$0
            kotlin.jvm.functions.Function1 r0 = r0.getConfirmValueChange$foundation_release()
            java.lang.Object r0 = r0.invoke(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L84
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState.access$setSettledValue(r0, r7)
            androidx.compose.foundation.gestures.AnchoredDraggableState<T> r0 = r6.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState.access$setCurrentValue(r0, r7)
        L84:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }
}
