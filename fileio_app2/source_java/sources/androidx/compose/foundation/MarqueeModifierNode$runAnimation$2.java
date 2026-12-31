package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MarqueeModifierNode$runAnimation$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int label;
    final /* synthetic */ androidx.compose.foundation.MarqueeModifierNode this$0;


    /* compiled from: BasicMarquee.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", f = "BasicMarquee.kt", i = {0, 0}, l = {384, 386, 390, 390}, m = "invokeSuspend", n = {"contentWithSpacingWidth", "spec"}, s = {"L$0", "L$1"})
    /* renamed from: androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        final /* synthetic */ androidx.compose.foundation.MarqueeModifierNode this$0;

        AnonymousClass2(androidx.compose.foundation.MarqueeModifierNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.MarqueeModifierNode$runAnimation$2.AnonymousClass2> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2 r0 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2
                androidx.compose.foundation.MarqueeModifierNode r1 = r2.this$0
                r0.<init>(r1, r4)
                r0.L$0 = r3
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                return r0
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(java.lang.Float r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2 r1 = (androidx.compose.foundation.MarqueeModifierNode$runAnimation$2.AnonymousClass2) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Float r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.Float r1 = (java.lang.Float) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r1 = r0.invoke2(r1, r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r1 = r18
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r1.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                r8 = 0
                if (r0 == 0) goto L44
                if (r0 == r6) goto L36
                if (r0 == r5) goto L2e
                if (r0 == r4) goto L29
                if (r0 == r3) goto L20
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L20:
                java.lang.Object r0 = r1.L$0
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                kotlin.ResultKt.throwOnFailure(r19)
                goto Le3
            L29:
                kotlin.ResultKt.throwOnFailure(r19)
                goto Lc6
            L2e:
                kotlin.ResultKt.throwOnFailure(r19)     // Catch: java.lang.Throwable -> L33
                goto Lb0
            L33:
                r0 = move-exception
                goto Lc9
            L36:
                java.lang.Object r0 = r1.L$1
                androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
                java.lang.Object r6 = r1.L$0
                java.lang.Float r6 = (java.lang.Float) r6
                kotlin.ResultKt.throwOnFailure(r19)
                r12 = r0
                r11 = r6
                goto L94
            L44:
                kotlin.ResultKt.throwOnFailure(r19)
                java.lang.Object r0 = r1.L$0
                java.lang.Float r0 = (java.lang.Float) r0
                if (r0 != 0) goto L50
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L50:
                androidx.compose.foundation.MarqueeModifierNode r9 = r1.this$0
                int r10 = androidx.compose.foundation.MarqueeModifierNode.access$getIterations$p(r9)
                float r11 = r0.floatValue()
                androidx.compose.foundation.MarqueeModifierNode r9 = r1.this$0
                int r12 = androidx.compose.foundation.MarqueeModifierNode.access$getInitialDelayMillis$p(r9)
                androidx.compose.foundation.MarqueeModifierNode r9 = r1.this$0
                int r13 = androidx.compose.foundation.MarqueeModifierNode.access$getDelayMillis$p(r9)
                androidx.compose.foundation.MarqueeModifierNode r9 = r1.this$0
                float r14 = androidx.compose.foundation.MarqueeModifierNode.access$getVelocity$p(r9)
                androidx.compose.foundation.MarqueeModifierNode r9 = r1.this$0
                androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
                androidx.compose.ui.unit.Density r15 = androidx.compose.ui.node.DelegatableNodeKt.requireDensity(r9)
                androidx.compose.animation.core.AnimationSpec r9 = androidx.compose.foundation.BasicMarqueeKt.m240access$createMarqueeAnimationSpecZ4HSEVQ(r10, r11, r12, r13, r14, r15)
                androidx.compose.foundation.MarqueeModifierNode r10 = r1.this$0
                androidx.compose.animation.core.Animatable r10 = androidx.compose.foundation.MarqueeModifierNode.access$getOffset$p(r10)
                java.lang.Float r11 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
                r12 = r1
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r1.L$0 = r0
                r1.L$1 = r9
                r1.label = r6
                java.lang.Object r6 = r10.snapTo(r11, r12)
                if (r6 != r2) goto L92
                return r2
            L92:
                r11 = r0
                r12 = r9
            L94:
                androidx.compose.foundation.MarqueeModifierNode r0 = r1.this$0     // Catch: java.lang.Throwable -> L33
                androidx.compose.animation.core.Animatable r10 = androidx.compose.foundation.MarqueeModifierNode.access$getOffset$p(r0)     // Catch: java.lang.Throwable -> L33
                r15 = r1
                kotlin.coroutines.Continuation r15 = (kotlin.coroutines.Continuation) r15     // Catch: java.lang.Throwable -> L33
                r1.L$0 = r7     // Catch: java.lang.Throwable -> L33
                r1.L$1 = r7     // Catch: java.lang.Throwable -> L33
                r1.label = r5     // Catch: java.lang.Throwable -> L33
                r13 = 0
                r14 = 0
                r16 = 12
                r17 = 0
                java.lang.Object r0 = androidx.compose.animation.core.Animatable.animateTo$default(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L33
                if (r0 != r2) goto Lb0
                return r2
            Lb0:
                androidx.compose.foundation.MarqueeModifierNode r0 = r1.this$0
                androidx.compose.animation.core.Animatable r0 = androidx.compose.foundation.MarqueeModifierNode.access$getOffset$p(r0)
                java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
                r5 = r1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r1.label = r4
                java.lang.Object r0 = r0.snapTo(r3, r5)
                if (r0 != r2) goto Lc6
                return r2
            Lc6:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lc9:
                androidx.compose.foundation.MarqueeModifierNode r4 = r1.this$0
                androidx.compose.animation.core.Animatable r4 = androidx.compose.foundation.MarqueeModifierNode.access$getOffset$p(r4)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)
                r6 = r1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r1.L$0 = r0
                r1.L$1 = r7
                r1.label = r3
                java.lang.Object r3 = r4.snapTo(r5, r6)
                if (r3 != r2) goto Le3
                return r2
            Le3:
                throw r0
        }
    }

    MarqueeModifierNode$runAnimation$2(androidx.compose.foundation.MarqueeModifierNode r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.MarqueeModifierNode$runAnimation$2> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.compose.foundation.MarqueeModifierNode$runAnimation$2 r2 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2
            androidx.compose.foundation.MarqueeModifierNode r0 = r1.this$0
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
            androidx.compose.foundation.MarqueeModifierNode$runAnimation$2 r1 = (androidx.compose.foundation.MarqueeModifierNode$runAnimation$2) r1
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
            goto L3d
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$1 r6 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$1
            androidx.compose.foundation.MarqueeModifierNode r1 = r5.this$0
            r6.<init>(r1)
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            kotlinx.coroutines.flow.Flow r6 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r6)
            androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2 r1 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2
            androidx.compose.foundation.MarqueeModifierNode r3 = r5.this$0
            r4 = 0
            r1.<init>(r3, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r3 = r5
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r1, r3)
            if (r6 != r0) goto L3d
            return r0
        L3d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
