package androidx.compose.material3;
/* compiled from: NavigationDrawer.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u008a@"}, d2 = {"<anonymous>", "", "progress", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1", f = "NavigationDrawer.android.kt", i = {}, l = {60, 86, 86, 86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.material3.DrawerPredictiveBackState $drawerPredictiveBackState;
    final /* synthetic */ androidx.compose.material3.DrawerState $drawerState;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $maxScaleXDistanceGrow;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $maxScaleXDistanceShrink;
    final /* synthetic */ kotlin.jvm.internal.Ref.FloatRef $maxScaleYDistance;
    final /* synthetic */ kotlinx.coroutines.CoroutineScope $scope;
    /* synthetic */ java.lang.Object L$0;
    int label;


    /* compiled from: NavigationDrawer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2", f = "NavigationDrawer.android.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.material3.DrawerPredictiveBackState $drawerPredictiveBackState;
        int label;


        AnonymousClass2(androidx.compose.material3.DrawerPredictiveBackState r1, kotlin.coroutines.Continuation<? super androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.AnonymousClass2> r2) {
                r0 = this;
                r0.$drawerPredictiveBackState = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r2 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
                androidx.compose.material3.DrawerPredictiveBackState r0 = r1.$drawerPredictiveBackState
                r2.<init>(r0, r3)
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                return r2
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
                androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r1 = (androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1.AnonymousClass2) r1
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
                goto L3c
            Lf:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L17:
                kotlin.ResultKt.throwOnFailure(r12)
                androidx.compose.material3.DrawerPredictiveBackState r12 = r11.$drawerPredictiveBackState
                float r3 = r12.getScaleXDistance()
                androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$1 r12 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2$1
                androidx.compose.material3.DrawerPredictiveBackState r1 = r11.$drawerPredictiveBackState
                r12.<init>(r1)
                r7 = r12
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = r11
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                r11.label = r2
                r4 = 0
                r5 = 0
                r6 = 0
                r9 = 12
                r10 = 0
                java.lang.Object r12 = androidx.compose.animation.core.SuspendAnimationKt.animate$default(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L3c
                return r0
            L3c:
                androidx.compose.material3.DrawerPredictiveBackState r12 = r11.$drawerPredictiveBackState
                r12.clear()
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
        }
    }

    NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(androidx.compose.material3.DrawerPredictiveBackState r1, kotlinx.coroutines.CoroutineScope r2, androidx.compose.material3.DrawerState r3, boolean r4, kotlin.jvm.internal.Ref.FloatRef r5, kotlin.jvm.internal.Ref.FloatRef r6, kotlin.jvm.internal.Ref.FloatRef r7, kotlin.coroutines.Continuation<? super androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1> r8) {
            r0 = this;
            r0.$drawerPredictiveBackState = r1
            r0.$scope = r2
            r0.$drawerState = r3
            r0.$isRtl = r4
            r0.$maxScaleXDistanceGrow = r5
            r0.$maxScaleXDistanceShrink = r6
            r0.$maxScaleYDistance = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
            r10 = this;
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 r9 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1
            androidx.compose.material3.DrawerPredictiveBackState r1 = r10.$drawerPredictiveBackState
            kotlinx.coroutines.CoroutineScope r2 = r10.$scope
            androidx.compose.material3.DrawerState r3 = r10.$drawerState
            boolean r4 = r10.$isRtl
            kotlin.jvm.internal.Ref$FloatRef r5 = r10.$maxScaleXDistanceGrow
            kotlin.jvm.internal.Ref$FloatRef r6 = r10.$maxScaleXDistanceShrink
            kotlin.jvm.internal.Ref$FloatRef r7 = r10.$maxScaleYDistance
            r0 = r9
            r8 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.L$0 = r11
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            return r9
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
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 r1 = (androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L32
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L26
            if (r1 == r3) goto L26
            if (r1 == r2) goto L1d
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            java.lang.Object r0 = r13.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto Ldd
        L26:
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lae
        L2b:
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            goto L57
        L2f:
            r14 = move-exception
            goto Lb1
        L32:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            kotlinx.coroutines.flow.Flow r14 = (kotlinx.coroutines.flow.Flow) r14
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$1 r1 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$1     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            androidx.compose.material3.DrawerPredictiveBackState r8 = r13.$drawerPredictiveBackState     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            boolean r9 = r13.$isRtl     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            kotlin.jvm.internal.Ref$FloatRef r10 = r13.$maxScaleXDistanceGrow     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            kotlin.jvm.internal.Ref$FloatRef r11 = r13.$maxScaleXDistanceShrink     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            kotlin.jvm.internal.Ref$FloatRef r12 = r13.$maxScaleYDistance     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            r7 = r13
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            r13.label = r5     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            java.lang.Object r14 = r14.collect(r1, r7)     // Catch: java.lang.Throwable -> L2f java.util.concurrent.CancellationException -> L80
            if (r14 != r0) goto L57
            return r0
        L57:
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState
            boolean r14 = r14.getSwipeEdgeMatchesDrawer()
            if (r14 == 0) goto L72
            kotlinx.coroutines.CoroutineScope r7 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r14 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r1 = r13.$drawerPredictiveBackState
            r14.<init>(r1, r6)
            r10 = r14
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
        L72:
            androidx.compose.material3.DrawerState r14 = r13.$drawerState
            r1 = r13
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r13.label = r4
            java.lang.Object r14 = r14.close(r1)
            if (r14 != r0) goto Lae
            return r0
        L80:
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState     // Catch: java.lang.Throwable -> L2f
            r14.clear()     // Catch: java.lang.Throwable -> L2f
            androidx.compose.material3.DrawerPredictiveBackState r14 = r13.$drawerPredictiveBackState
            boolean r14 = r14.getSwipeEdgeMatchesDrawer()
            if (r14 == 0) goto La0
            kotlinx.coroutines.CoroutineScope r7 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r14 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r1 = r13.$drawerPredictiveBackState
            r14.<init>(r1, r6)
            r10 = r14
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
        La0:
            androidx.compose.material3.DrawerState r14 = r13.$drawerState
            r1 = r13
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r13.label = r3
            java.lang.Object r14 = r14.close(r1)
            if (r14 != r0) goto Lae
            return r0
        Lae:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        Lb1:
            androidx.compose.material3.DrawerPredictiveBackState r1 = r13.$drawerPredictiveBackState
            boolean r1 = r1.getSwipeEdgeMatchesDrawer()
            if (r1 == 0) goto Lcc
            kotlinx.coroutines.CoroutineScope r7 = r13.$scope
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2 r1 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1$2
            androidx.compose.material3.DrawerPredictiveBackState r3 = r13.$drawerPredictiveBackState
            r1.<init>(r3, r6)
            r10 = r1
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
        Lcc:
            androidx.compose.material3.DrawerState r1 = r13.$drawerState
            r3 = r13
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r13.L$0 = r14
            r13.label = r2
            java.lang.Object r1 = r1.close(r3)
            if (r1 != r0) goto Ldc
            return r0
        Ldc:
            r0 = r14
        Ldd:
            throw r0
    }
}
