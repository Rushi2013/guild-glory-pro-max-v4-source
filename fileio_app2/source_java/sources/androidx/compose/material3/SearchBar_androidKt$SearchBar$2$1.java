package androidx.compose.material3;
/* compiled from: SearchBar.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u008a@"}, d2 = {"<anonymous>", "", "progress", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1", f = "SearchBar.android.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SearchBar_androidKt$SearchBar$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> $animationProgress;
    final /* synthetic */ androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> $currentBackEvent;
    final /* synthetic */ androidx.compose.runtime.MutableFloatState $finalBackProgress;
    final /* synthetic */ androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> $firstBackEvent;
    final /* synthetic */ androidx.compose.foundation.MutatorMutex $mutatorMutex;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> $onExpandedChange;
    /* synthetic */ java.lang.Object L$0;
    int label;

    /* compiled from: SearchBar.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1", f = "SearchBar.android.kt", i = {}, l = {205, 216}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> $animationProgress;
        final /* synthetic */ androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> $currentBackEvent;
        final /* synthetic */ androidx.compose.runtime.MutableFloatState $finalBackProgress;
        final /* synthetic */ androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> $firstBackEvent;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> $onExpandedChange;
        final /* synthetic */ kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> $progress;
        int label;


        AnonymousClass1(androidx.compose.runtime.MutableFloatState r1, kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> r2, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r4, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r5, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r6, kotlin.coroutines.Continuation<? super androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1.AnonymousClass1> r7) {
                r0 = this;
                r0.$finalBackProgress = r1
                r0.$progress = r2
                r0.$animationProgress = r3
                r0.$onExpandedChange = r4
                r0.$firstBackEvent = r5
                r0.$currentBackEvent = r6
                r1 = 1
                r0.<init>(r1, r7)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r10) {
                r9 = this;
                androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1 r8 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1
                androidx.compose.runtime.MutableFloatState r1 = r9.$finalBackProgress
                kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> r2 = r9.$progress
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3 = r9.$animationProgress
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r4 = r9.$onExpandedChange
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r5 = r9.$firstBackEvent
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r6 = r9.$currentBackEvent
                r0 = r8
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                return r8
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
                androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1 r2 = (androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1.AnonymousClass1) r2
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                java.lang.Object r2 = r2.invokeSuspend(r0)
                return r2
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2143289344(0x7fc00000, float:NaN)
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r13)
                goto L7f
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1c:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.util.concurrent.CancellationException -> L5f
                goto L43
            L20:
                kotlin.ResultKt.throwOnFailure(r13)
                androidx.compose.runtime.MutableFloatState r13 = r12.$finalBackProgress     // Catch: java.util.concurrent.CancellationException -> L5f
                r13.setFloatValue(r2)     // Catch: java.util.concurrent.CancellationException -> L5f
                kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> r13 = r12.$progress     // Catch: java.util.concurrent.CancellationException -> L5f
                androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1$1 r1 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1$1     // Catch: java.util.concurrent.CancellationException -> L5f
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r5 = r12.$firstBackEvent     // Catch: java.util.concurrent.CancellationException -> L5f
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r6 = r12.$currentBackEvent     // Catch: java.util.concurrent.CancellationException -> L5f
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r7 = r12.$animationProgress     // Catch: java.util.concurrent.CancellationException -> L5f
                r1.<init>(r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> L5f
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1     // Catch: java.util.concurrent.CancellationException -> L5f
                r5 = r12
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.util.concurrent.CancellationException -> L5f
                r12.label = r4     // Catch: java.util.concurrent.CancellationException -> L5f
                java.lang.Object r13 = r13.collect(r1, r5)     // Catch: java.util.concurrent.CancellationException -> L5f
                if (r13 != r0) goto L43
                return r0
            L43:
                androidx.compose.runtime.MutableFloatState r13 = r12.$finalBackProgress     // Catch: java.util.concurrent.CancellationException -> L5f
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r1 = r12.$animationProgress     // Catch: java.util.concurrent.CancellationException -> L5f
                java.lang.Object r1 = r1.getValue()     // Catch: java.util.concurrent.CancellationException -> L5f
                java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.util.concurrent.CancellationException -> L5f
                float r1 = r1.floatValue()     // Catch: java.util.concurrent.CancellationException -> L5f
                r13.setFloatValue(r1)     // Catch: java.util.concurrent.CancellationException -> L5f
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r13 = r12.$onExpandedChange     // Catch: java.util.concurrent.CancellationException -> L5f
                r1 = 0
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)     // Catch: java.util.concurrent.CancellationException -> L5f
                r13.invoke(r1)     // Catch: java.util.concurrent.CancellationException -> L5f
                goto L8f
            L5f:
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r4 = r12.$animationProgress
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)
                androidx.compose.animation.core.FiniteAnimationSpec r13 = androidx.compose.material3.SearchBar_androidKt.access$getAnimationPredictiveBackExitFloatSpec$p()
                r6 = r13
                androidx.compose.animation.core.AnimationSpec r6 = (androidx.compose.animation.core.AnimationSpec) r6
                r9 = r12
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                r12.label = r3
                r7 = 0
                r8 = 0
                r10 = 12
                r11 = 0
                java.lang.Object r13 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L7f
                return r0
            L7f:
                androidx.compose.runtime.MutableFloatState r13 = r12.$finalBackProgress
                r13.setFloatValue(r2)
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r13 = r12.$firstBackEvent
                r0 = 0
                r13.setValue(r0)
                androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r13 = r12.$currentBackEvent
                r13.setValue(r0)
            L8f:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
        }
    }

    SearchBar_androidKt$SearchBar$2$1(androidx.compose.foundation.MutatorMutex r1, androidx.compose.runtime.MutableFloatState r2, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r4, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r5, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r6, kotlin.coroutines.Continuation<? super androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1> r7) {
            r0 = this;
            r0.$mutatorMutex = r1
            r0.$finalBackProgress = r2
            r0.$animationProgress = r3
            r0.$onExpandedChange = r4
            r0.$firstBackEvent = r5
            r0.$currentBackEvent = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1 r8 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1
            androidx.compose.foundation.MutatorMutex r1 = r9.$mutatorMutex
            androidx.compose.runtime.MutableFloatState r2 = r9.$finalBackProgress
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r3 = r9.$animationProgress
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r4 = r9.$onExpandedChange
            androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r5 = r9.$firstBackEvent
            androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r6 = r9.$currentBackEvent
            r0 = r8
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.L$0 = r10
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1 r1 = (androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1) r1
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
            goto L45
        Lf:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L17:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r5 = r13
            kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
            androidx.compose.foundation.MutatorMutex r13 = r12.$mutatorMutex
            androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1 r1 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1$1
            androidx.compose.runtime.MutableFloatState r4 = r12.$finalBackProgress
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r6 = r12.$animationProgress
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r7 = r12.$onExpandedChange
            androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r8 = r12.$firstBackEvent
            androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r9 = r12.$currentBackEvent
            r10 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r8 = r1
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.label = r2
            r7 = 0
            r10 = 1
            r11 = 0
            r6 = r13
            java.lang.Object r13 = androidx.compose.foundation.MutatorMutex.mutate$default(r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L45
            return r0
        L45:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }
}
