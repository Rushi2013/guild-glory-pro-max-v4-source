package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {431, 433, 435, 442, 444, 447}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DragGestureNode$startListeningForEvents$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.DragGestureNode this$0;

    /* compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "processDelta", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Lkotlin/ParameterName;", "name", "dragDelta"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0}, l = {438}, m = "invokeSuspend", n = {"processDelta"}, s = {"L$0"})
    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, ? extends kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> $event;
        /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ androidx.compose.foundation.gestures.DragGestureNode this$0;

        AnonymousClass1(kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1, androidx.compose.foundation.gestures.DragGestureNode r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1.AnonymousClass1> r3) {
                r0 = this;
                r0.$event = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r3.$event
                androidx.compose.foundation.gestures.DragGestureNode r2 = r3.this$0
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, ? extends kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.gestures.DragEvent.DragDelta, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1 r1 = (androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r5.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r5.L$0
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                kotlin.ResultKt.throwOnFailure(r6)
                goto L63
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1f:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                r3 = r6
            L27:
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r6 = r5.$event
                T r6 = r6.element
                boolean r6 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped
                if (r6 != 0) goto L69
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r6 = r5.$event
                T r6 = r6.element
                boolean r6 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled
                if (r6 != 0) goto L69
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r6 = r5.$event
                T r6 = r6.element
                boolean r1 = r6 instanceof androidx.compose.foundation.gestures.DragEvent.DragDelta
                r4 = 0
                if (r1 == 0) goto L43
                androidx.compose.foundation.gestures.DragEvent$DragDelta r6 = (androidx.compose.foundation.gestures.DragEvent.DragDelta) r6
                goto L44
            L43:
                r6 = r4
            L44:
                if (r6 == 0) goto L49
                r3.invoke(r6)
            L49:
                kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.foundation.gestures.DragEvent> r1 = r5.$event
                androidx.compose.foundation.gestures.DragGestureNode r6 = r5.this$0
                kotlinx.coroutines.channels.Channel r6 = androidx.compose.foundation.gestures.DragGestureNode.access$getChannel$p(r6)
                if (r6 == 0) goto L66
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.L$0 = r3
                r5.L$1 = r1
                r5.label = r2
                java.lang.Object r6 = r6.receive(r4)
                if (r6 != r0) goto L63
                return r0
            L63:
                r4 = r6
                androidx.compose.foundation.gestures.DragEvent r4 = (androidx.compose.foundation.gestures.DragEvent) r4
            L66:
                r1.element = r4
                goto L27
            L69:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
        }
    }

    DragGestureNode$startListeningForEvents$1(androidx.compose.foundation.gestures.DragGestureNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1 r0 = new androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1
            androidx.compose.foundation.gestures.DragGestureNode r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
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
            androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1 r1 = (androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            switch(r1) {
                case 0: goto L56;
                case 1: goto L46;
                case 2: goto L3a;
                case 3: goto L29;
                case 4: goto L22;
                case 5: goto L1a;
                case 6: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L12:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L27
        L1a:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L105
            goto L27
        L22:
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            goto L1e
        L27:
            r4 = r1
            goto L5e
        L29:
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r7.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L37
        L34:
            r4 = r3
            goto Lc9
        L37:
            r1 = r3
            goto L105
        L3a:
            java.lang.Object r1 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r7.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lad
        L46:
            java.lang.Object r1 = r7.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r3 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            java.lang.Object r4 = r7.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L85
        L56:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            r4 = r8
        L5e:
            boolean r8 = kotlinx.coroutines.CoroutineScopeKt.isActive(r4)
            if (r8 == 0) goto L118
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0
            kotlinx.coroutines.channels.Channel r8 = androidx.compose.foundation.gestures.DragGestureNode.access$getChannel$p(r8)
            if (r8 == 0) goto L88
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r4
            r7.L$1 = r1
            r7.L$2 = r1
            r5 = 1
            r7.label = r5
            java.lang.Object r8 = r8.receive(r3)
            if (r8 != r0) goto L84
            return r0
        L84:
            r3 = r1
        L85:
            androidx.compose.foundation.gestures.DragEvent r8 = (androidx.compose.foundation.gestures.DragEvent) r8
            goto L8a
        L88:
            r3 = r1
            r8 = r2
        L8a:
            r1.element = r8
            T r8 = r3.element
            boolean r8 = r8 instanceof androidx.compose.foundation.gestures.DragEvent.DragStarted
            if (r8 == 0) goto L5e
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0
            T r1 = r3.element
            androidx.compose.foundation.gestures.DragEvent$DragStarted r1 = (androidx.compose.foundation.gestures.DragEvent.DragStarted) r1
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r7.L$0 = r4
            r7.L$1 = r3
            r7.L$2 = r2
            r6 = 2
            r7.label = r6
            java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureNode.access$processDragStart(r8, r1, r5)
            if (r8 != r0) goto Lab
            return r0
        Lab:
            r1 = r3
            r3 = r4
        Lad:
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L37
            androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1 r4 = new androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1     // Catch: java.util.concurrent.CancellationException -> L37
            androidx.compose.foundation.gestures.DragGestureNode r5 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L37
            r4.<init>(r1, r5, r2)     // Catch: java.util.concurrent.CancellationException -> L37
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.util.concurrent.CancellationException -> L37
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.util.concurrent.CancellationException -> L37
            r7.L$0 = r3     // Catch: java.util.concurrent.CancellationException -> L37
            r7.L$1 = r1     // Catch: java.util.concurrent.CancellationException -> L37
            r6 = 3
            r7.label = r6     // Catch: java.util.concurrent.CancellationException -> L37
            java.lang.Object r8 = r8.drag(r4, r5)     // Catch: java.util.concurrent.CancellationException -> L37
            if (r8 != r0) goto L34
            return r0
        Lc9:
            T r8 = r1.element     // Catch: java.util.concurrent.CancellationException -> L104
            boolean r8 = r8 instanceof androidx.compose.foundation.gestures.DragEvent.DragStopped     // Catch: java.util.concurrent.CancellationException -> L104
            if (r8 == 0) goto Leb
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L104
            T r1 = r1.element     // Catch: java.util.concurrent.CancellationException -> L104
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)     // Catch: java.util.concurrent.CancellationException -> L104
            androidx.compose.foundation.gestures.DragEvent$DragStopped r1 = (androidx.compose.foundation.gestures.DragEvent.DragStopped) r1     // Catch: java.util.concurrent.CancellationException -> L104
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.util.concurrent.CancellationException -> L104
            r7.L$0 = r4     // Catch: java.util.concurrent.CancellationException -> L104
            r7.L$1 = r2     // Catch: java.util.concurrent.CancellationException -> L104
            r5 = 4
            r7.label = r5     // Catch: java.util.concurrent.CancellationException -> L104
            java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureNode.access$processDragStop(r8, r1, r3)     // Catch: java.util.concurrent.CancellationException -> L104
            if (r8 != r0) goto L5e
            return r0
        Leb:
            T r8 = r1.element     // Catch: java.util.concurrent.CancellationException -> L104
            boolean r8 = r8 instanceof androidx.compose.foundation.gestures.DragEvent.DragCancelled     // Catch: java.util.concurrent.CancellationException -> L104
            if (r8 == 0) goto L5e
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0     // Catch: java.util.concurrent.CancellationException -> L104
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.util.concurrent.CancellationException -> L104
            r7.L$0 = r4     // Catch: java.util.concurrent.CancellationException -> L104
            r7.L$1 = r2     // Catch: java.util.concurrent.CancellationException -> L104
            r3 = 5
            r7.label = r3     // Catch: java.util.concurrent.CancellationException -> L104
            java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(r8, r1)     // Catch: java.util.concurrent.CancellationException -> L104
            if (r8 != r0) goto L5e
            return r0
        L104:
            r1 = r4
        L105:
            androidx.compose.foundation.gestures.DragGestureNode r8 = r7.this$0
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.L$0 = r1
            r7.L$1 = r2
            r4 = 6
            r7.label = r4
            java.lang.Object r8 = androidx.compose.foundation.gestures.DragGestureNode.access$processDragCancel(r8, r3)
            if (r8 != r0) goto L27
            return r0
        L118:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
