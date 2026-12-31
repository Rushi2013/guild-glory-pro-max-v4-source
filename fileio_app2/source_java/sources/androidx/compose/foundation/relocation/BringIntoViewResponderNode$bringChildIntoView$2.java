package androidx.compose.foundation.relocation;
/* compiled from: BringIntoViewResponder.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2", f = "BringIntoViewResponder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BringIntoViewResponderNode$bringChildIntoView$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> $boundsProvider;
    final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates $childCoordinates;
    final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> $parentRect;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewResponderNode this$0;

    /* compiled from: BringIntoViewResponder.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1", f = "BringIntoViewResponder.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> $boundsProvider;
        final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates $childCoordinates;
        int label;
        final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewResponderNode this$0;

        /* compiled from: BringIntoViewResponder.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        /* synthetic */ class C00181 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> {
            final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> $boundsProvider;
            final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates $childCoordinates;
            final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewResponderNode this$0;

            C00181(androidx.compose.foundation.relocation.BringIntoViewResponderNode r7, androidx.compose.ui.layout.LayoutCoordinates r8, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r9) {
                    r6 = this;
                    r6.this$0 = r7
                    r6.$childCoordinates = r8
                    r6.$boundsProvider = r9
                    java.lang.Class<kotlin.jvm.internal.Intrinsics$Kotlin> r2 = kotlin.jvm.internal.Intrinsics.Kotlin.class
                    java.lang.String r4 = "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"
                    r5 = 0
                    r1 = 0
                    java.lang.String r3 = "localRect"
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    return
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.ui.geometry.Rect invoke() {
                    r3 = this;
                    androidx.compose.foundation.relocation.BringIntoViewResponderNode r0 = r3.this$0
                    androidx.compose.ui.layout.LayoutCoordinates r1 = r3.$childCoordinates
                    kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r2 = r3.$boundsProvider
                    androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.relocation.BringIntoViewResponderNode.access$bringChildIntoView$localRect(r0, r1, r2)
                    return r0
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Rect invoke() {
                    r1 = this;
                    androidx.compose.ui.geometry.Rect r0 = r1.invoke()
                    return r0
            }
        }

        AnonymousClass1(androidx.compose.foundation.relocation.BringIntoViewResponderNode r1, androidx.compose.ui.layout.LayoutCoordinates r2, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r3, kotlin.coroutines.Continuation<? super androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2.AnonymousClass1> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$childCoordinates = r2
                r0.$boundsProvider = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1 r4 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r0 = r3.this$0
                androidx.compose.ui.layout.LayoutCoordinates r1 = r3.$childCoordinates
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r2 = r3.$boundsProvider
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
                androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1 r1 = (androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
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
                goto L39
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r7 = r6.this$0
                androidx.compose.foundation.relocation.BringIntoViewResponder r7 = r7.getResponder()
                androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1$1 r1 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1$1
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r3 = r6.this$0
                androidx.compose.ui.layout.LayoutCoordinates r4 = r6.$childCoordinates
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r5 = r6.$boundsProvider
                r1.<init>(r3, r4, r5)
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r6.label = r2
                java.lang.Object r7 = r7.bringChildIntoView(r1, r3)
                if (r7 != r0) goto L39
                return r0
            L39:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
        }
    }

    /* compiled from: BringIntoViewResponder.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2", f = "BringIntoViewResponder.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> $parentRect;
        int label;
        final /* synthetic */ androidx.compose.foundation.relocation.BringIntoViewResponderNode this$0;

        AnonymousClass2(androidx.compose.foundation.relocation.BringIntoViewResponderNode r1, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r2, kotlin.coroutines.Continuation<? super androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2.AnonymousClass2> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$parentRect = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2 r3 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r0 = r2.this$0
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r1 = r2.$parentRect
                r3.<init>(r0, r1, r4)
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                return r3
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
                androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2 r1 = (androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2.AnonymousClass2) r1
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
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r6 = r5.this$0
                boolean r6 = r6.isAttached()
                if (r6 == 0) goto L42
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r6 = r5.this$0
                androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
                androidx.compose.foundation.relocation.BringIntoViewParent r6 = androidx.compose.foundation.relocation.BringIntoViewRequesterKt.findBringIntoViewParent(r6)
                if (r6 == 0) goto L42
                androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = r5.this$0
                androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
                androidx.compose.ui.layout.LayoutCoordinates r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutCoordinates(r1)
                kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r3 = r5.$parentRect
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r2
                java.lang.Object r6 = r6.bringChildIntoView(r1, r3, r4)
                if (r6 != r0) goto L42
                return r0
            L42:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
        }
    }

    BringIntoViewResponderNode$bringChildIntoView$2(androidx.compose.foundation.relocation.BringIntoViewResponderNode r1, androidx.compose.ui.layout.LayoutCoordinates r2, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r3, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r4, kotlin.coroutines.Continuation<? super androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$childCoordinates = r2
            r0.$boundsProvider = r3
            r0.$parentRect = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2 r6 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = r7.this$0
            androidx.compose.ui.layout.LayoutCoordinates r2 = r7.$childCoordinates
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r3 = r7.$boundsProvider
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r4 = r7.$parentRect
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> r2) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r1, kotlin.coroutines.Continuation<? super kotlinx.coroutines.Job> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2 r1 = (androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 != 0) goto L39
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = r7.this$0
            androidx.compose.ui.layout.LayoutCoordinates r2 = r7.$childCoordinates
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r3 = r7.$boundsProvider
            r6 = 0
            r0.<init>(r1, r2, r3, r6)
            r3 = r0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            r0 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2 r0 = new androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2
            androidx.compose.foundation.relocation.BringIntoViewResponderNode r1 = r7.this$0
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r2 = r7.$parentRect
            r0.<init>(r1, r2, r6)
            r3 = r0
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1 = 0
            r2 = 0
            r0 = r8
            kotlinx.coroutines.Job r8 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return r8
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
    }
}
