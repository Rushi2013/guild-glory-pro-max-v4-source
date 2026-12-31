package androidx.compose.animation.core;
/* compiled from: AnimateAsState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", i = {0}, l = {419}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnimateAsStateKt$animateValueAsState$3$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> $animSpec$delegate;
    final /* synthetic */ androidx.compose.animation.core.Animatable<T, V> $animatable;
    final /* synthetic */ kotlinx.coroutines.channels.Channel<T> $channel;
    final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> $listener$delegate;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;

    /* compiled from: AnimateAsState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> $animSpec$delegate;
        final /* synthetic */ androidx.compose.animation.core.Animatable<T, V> $animatable;
        final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> $listener$delegate;
        final /* synthetic */ T $newTarget;
        int label;

        AnonymousClass1(T r1, androidx.compose.animation.core.Animatable<T, V> r2, androidx.compose.runtime.State<? extends androidx.compose.animation.core.AnimationSpec<T>> r3, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super T, kotlin.Unit>> r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1.AnonymousClass1> r5) {
                r0 = this;
                r0.$newTarget = r1
                r0.$animatable = r2
                r0.$animSpec$delegate = r3
                r0.$listener$delegate = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r7 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1
                T r1 = r6.$newTarget
                androidx.compose.animation.core.Animatable<T, V> r2 = r6.$animatable
                androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r3 = r6.$animSpec$delegate
                androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r4 = r6.$listener$delegate
                r0 = r7
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                return r7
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
                androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r1 = (androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r12)
                goto L43
            Lf:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L17:
                kotlin.ResultKt.throwOnFailure(r12)
                T r12 = r11.$newTarget
                androidx.compose.animation.core.Animatable<T, V> r1 = r11.$animatable
                java.lang.Object r1 = r1.getTargetValue()
                boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
                if (r12 != 0) goto L54
                androidx.compose.animation.core.Animatable<T, V> r3 = r11.$animatable
                T r4 = r11.$newTarget
                androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r12 = r11.$animSpec$delegate
                androidx.compose.animation.core.AnimationSpec r5 = androidx.compose.animation.core.AnimateAsStateKt.access$animateValueAsState$lambda$6(r12)
                r8 = r11
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r11.label = r2
                r6 = 0
                r7 = 0
                r9 = 12
                r10 = 0
                java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L43
                return r0
            L43:
                androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r12 = r11.$listener$delegate
                kotlin.jvm.functions.Function1 r12 = androidx.compose.animation.core.AnimateAsStateKt.access$animateValueAsState$lambda$4(r12)
                if (r12 == 0) goto L54
                androidx.compose.animation.core.Animatable<T, V> r0 = r11.$animatable
                java.lang.Object r0 = r0.getValue()
                r12.invoke(r0)
            L54:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
        }
    }

    AnimateAsStateKt$animateValueAsState$3$1(kotlinx.coroutines.channels.Channel<T> r1, androidx.compose.animation.core.Animatable<T, V> r2, androidx.compose.runtime.State<? extends androidx.compose.animation.core.AnimationSpec<T>> r3, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super T, kotlin.Unit>> r4, kotlin.coroutines.Continuation<? super androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1> r5) {
            r0 = this;
            r0.$channel = r1
            r0.$animatable = r2
            r0.$animSpec$delegate = r3
            r0.$listener$delegate = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r6 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
            kotlinx.coroutines.channels.Channel<T> r1 = r7.$channel
            androidx.compose.animation.core.Animatable<T, V> r2 = r7.$animatable
            androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r3 = r7.$animSpec$delegate
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r4 = r7.$listener$delegate
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.L$0 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            return r6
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
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r1 = (androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 1
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r13.L$1
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r3 = r13.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r14)
            r4 = r14
            goto L40
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlinx.coroutines.channels.Channel<T> r3 = r13.$channel
            kotlinx.coroutines.channels.ChannelIterator r3 = r3.iterator()
            r12 = r3
            r3 = r1
            r1 = r12
        L30:
            r4 = r13
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r13.L$0 = r3
            r13.L$1 = r1
            r13.label = r2
            java.lang.Object r4 = r1.hasNext(r4)
            if (r4 != r0) goto L40
            return r0
        L40:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L74
            java.lang.Object r4 = r1.next()
            kotlinx.coroutines.channels.Channel<T> r5 = r13.$channel
            java.lang.Object r5 = r5.mo8131tryReceivePtdJZtk()
            java.lang.Object r5 = kotlinx.coroutines.channels.ChannelResult.m8141getOrNullimpl(r5)
            if (r5 != 0) goto L5a
            r7 = r4
            goto L5b
        L5a:
            r7 = r5
        L5b:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r4 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1
            androidx.compose.animation.core.Animatable<T, V> r8 = r13.$animatable
            androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r9 = r13.$animSpec$delegate
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r10 = r13.$listener$delegate
            r11 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11)
            r8 = r4
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            r5 = r3
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            goto L30
        L74:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
