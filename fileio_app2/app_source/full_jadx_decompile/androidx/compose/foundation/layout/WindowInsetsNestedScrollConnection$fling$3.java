package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", f = "WindowInsetsConnection.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WindowInsetsNestedScrollConnection$fling$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.view.WindowInsetsAnimationController $animationController;
    final /* synthetic */ int $current;
    final /* synthetic */ float $flingAmount;
    final /* synthetic */ int $target;
    final /* synthetic */ boolean $targetShown;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection this$0;

    /* compiled from: WindowInsetsConnection.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ android.view.WindowInsetsAnimationController $animationController;
        final /* synthetic */ int $current;
        final /* synthetic */ float $flingAmount;
        final /* synthetic */ int $target;
        final /* synthetic */ boolean $targetShown;
        int label;
        final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection this$0;


        AnonymousClass1(int r1, int r2, float r3, android.view.WindowInsetsAnimationController r4, boolean r5, androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r6, kotlin.coroutines.Continuation<? super androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3.AnonymousClass1> r7) {
                r0 = this;
                r0.$current = r1
                r0.$target = r2
                r0.$flingAmount = r3
                r0.$animationController = r4
                r0.$targetShown = r5
                r0.this$0 = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1 r9 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1
                int r1 = r8.$current
                int r2 = r8.$target
                float r3 = r8.$flingAmount
                android.view.WindowInsetsAnimationController r4 = r8.$animationController
                boolean r5 = r8.$targetShown
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r6 = r8.this$0
                r0 = r9
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                return r9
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
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1 r1 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                kotlin.ResultKt.throwOnFailure(r14)
                goto L4a
            L10:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L18:
                kotlin.ResultKt.throwOnFailure(r14)
                int r14 = r13.$current
                float r14 = (float) r14
                r1 = 0
                r4 = 2
                androidx.compose.animation.core.Animatable r5 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r14, r1, r4, r2)
                int r14 = r13.$target
                float r14 = (float) r14
                java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r14)
                float r14 = r13.$flingAmount
                java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r14)
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1$1 r14 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1$1
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1 = r13.this$0
                r14.<init>(r1)
                r9 = r14
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                r10 = r13
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r13.label = r3
                r7 = 0
                r11 = 2
                r12 = 0
                java.lang.Object r14 = androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L4a
                return r0
            L4a:
                android.view.WindowInsetsAnimationController r14 = r13.$animationController
                boolean r0 = r13.$targetShown
                r14.finish(r0)
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r14 = r13.this$0
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.access$setAnimationController$p(r14, r2)
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
        }
    }

    WindowInsetsNestedScrollConnection$fling$3(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1, int r2, int r3, float r4, android.view.WindowInsetsAnimationController r5, boolean r6, kotlin.coroutines.Continuation<? super androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3> r7) {
            r0 = this;
            r0.this$0 = r1
            r0.$current = r2
            r0.$target = r3
            r0.$flingAmount = r4
            r0.$animationController = r5
            r0.$targetShown = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3 r8 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1 = r9.this$0
            int r2 = r9.$current
            int r3 = r9.$target
            float r4 = r9.$flingAmount
            android.view.WindowInsetsAnimationController r5 = r9.$animationController
            boolean r6 = r9.$targetShown
            r0 = r8
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.L$0 = r10
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            return r8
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
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3 r1 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            if (r0 != 0) goto L35
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            r0 = r11
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r11 = r10.this$0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1 r9 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1
            int r2 = r10.$current
            int r3 = r10.$target
            float r4 = r10.$flingAmount
            android.view.WindowInsetsAnimationController r5 = r10.$animationController
            boolean r6 = r10.$targetShown
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r7 = r10.this$0
            r8 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r3 = r9
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.access$setAnimationJob$p(r11, r0)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
    }
}
