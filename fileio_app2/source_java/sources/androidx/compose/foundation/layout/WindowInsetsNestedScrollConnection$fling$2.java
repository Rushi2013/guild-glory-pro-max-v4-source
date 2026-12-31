package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", f = "WindowInsetsConnection.android.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WindowInsetsNestedScrollConnection$fling$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.view.WindowInsetsAnimationController $animationController;
    final /* synthetic */ int $current;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $endVelocity;
    final /* synthetic */ float $flingAmount;
    final /* synthetic */ int $hidden;
    final /* synthetic */ int $shown;
    final /* synthetic */ androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec $spec;
    final /* synthetic */ boolean $targetShown;
    private /* synthetic */ java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection this$0;

    /* compiled from: WindowInsetsConnection.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ android.view.WindowInsetsAnimationController $animationController;
        final /* synthetic */ int $current;
        final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $endVelocity;
        final /* synthetic */ float $flingAmount;
        final /* synthetic */ int $hidden;
        final /* synthetic */ int $shown;
        final /* synthetic */ androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec $spec;
        final /* synthetic */ boolean $targetShown;
        int label;
        final /* synthetic */ androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection this$0;


        AnonymousClass1(int r1, float r2, androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r3, int r4, int r5, androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r6, kotlin.jvm.internal.Ref.FloatRef r7, android.view.WindowInsetsAnimationController r8, boolean r9, kotlin.coroutines.Continuation<? super androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2.AnonymousClass1> r10) {
                r0 = this;
                r0.$current = r1
                r0.$flingAmount = r2
                r0.$spec = r3
                r0.$hidden = r4
                r0.$shown = r5
                r0.this$0 = r6
                r0.$endVelocity = r7
                r0.$animationController = r8
                r0.$targetShown = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1 r12 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1
                int r1 = r11.$current
                float r2 = r11.$flingAmount
                androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r3 = r11.$spec
                int r4 = r11.$hidden
                int r5 = r11.$shown
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r6 = r11.this$0
                kotlin.jvm.internal.Ref$FloatRef r7 = r11.$endVelocity
                android.view.WindowInsetsAnimationController r8 = r11.$animationController
                boolean r9 = r11.$targetShown
                r0 = r12
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                return r12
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
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1 r1 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r13)
                goto L43
            Lf:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L17:
                kotlin.ResultKt.throwOnFailure(r13)
                int r13 = r12.$current
                float r13 = (float) r13
                float r1 = r12.$flingAmount
                androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r3 = r12.$spec
                androidx.compose.animation.core.FloatDecayAnimationSpec r3 = (androidx.compose.animation.core.FloatDecayAnimationSpec) r3
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1$1 r11 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1$1
                int r5 = r12.$hidden
                int r6 = r12.$shown
                androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r7 = r12.this$0
                kotlin.jvm.internal.Ref$FloatRef r8 = r12.$endVelocity
                android.view.WindowInsetsAnimationController r9 = r12.$animationController
                boolean r10 = r12.$targetShown
                r4 = r11
                r4.<init>(r5, r6, r7, r8, r9, r10)
                kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
                r4 = r12
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r12.label = r2
                java.lang.Object r13 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay(r13, r1, r3, r11, r4)
                if (r13 != r0) goto L43
                return r0
            L43:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
        }
    }

    WindowInsetsNestedScrollConnection$fling$2(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1, int r2, float r3, androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r4, int r5, int r6, kotlin.jvm.internal.Ref.FloatRef r7, android.view.WindowInsetsAnimationController r8, boolean r9, kotlin.coroutines.Continuation<? super androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2> r10) {
            r0 = this;
            r0.this$0 = r1
            r0.$current = r2
            r0.$flingAmount = r3
            r0.$spec = r4
            r0.$hidden = r5
            r0.$shown = r6
            r0.$endVelocity = r7
            r0.$animationController = r8
            r0.$targetShown = r9
            r1 = 2
            r0.<init>(r1, r10)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r13, kotlin.coroutines.Continuation<?> r14) {
            r12 = this;
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2 r11 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1 = r12.this$0
            int r2 = r12.$current
            float r3 = r12.$flingAmount
            androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r4 = r12.$spec
            int r5 = r12.$hidden
            int r6 = r12.$shown
            kotlin.jvm.internal.Ref$FloatRef r7 = r12.$endVelocity
            android.view.WindowInsetsAnimationController r8 = r12.$animationController
            boolean r9 = r12.$targetShown
            r0 = r11
            r10 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.L$0 = r13
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            return r11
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
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2 r1 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L19
            if (r2 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r18)
            goto L60
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.L$0
            r4 = r2
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r2 = r0.this$0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1 r16 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1
            int r6 = r0.$current
            float r7 = r0.$flingAmount
            androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r8 = r0.$spec
            int r9 = r0.$hidden
            int r10 = r0.$shown
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r11 = r0.this$0
            kotlin.jvm.internal.Ref$FloatRef r12 = r0.$endVelocity
            android.view.WindowInsetsAnimationController r13 = r0.$animationController
            boolean r14 = r0.$targetShown
            r15 = 0
            r5 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r7 = r16
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.Job r4 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.access$setAnimationJob$p(r2, r4)
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r2 = r0.this$0
            kotlinx.coroutines.Job r2 = androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.access$getAnimationJob$p(r2)
            if (r2 == 0) goto L60
            r4 = r0
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r0.label = r3
            java.lang.Object r2 = r2.join(r4)
            if (r2 != r1) goto L60
            return r1
        L60:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r1 = r0.this$0
            r2 = 0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.access$setAnimationJob$p(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
