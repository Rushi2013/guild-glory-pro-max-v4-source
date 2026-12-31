package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyAnimateScroll.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/ScrollScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {174, 272}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyAnimateScrollKt$animateScrollToItem$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.foundation.gestures.ScrollScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.ui.unit.Density $density;
    final /* synthetic */ int $index;
    final /* synthetic */ int $numOfItemsForTeleport;
    final /* synthetic */ int $scrollOffset;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope $this_animateScrollToItem;
    float F$0;
    float F$1;
    float F$2;
    int I$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    int label;



    LazyAnimateScrollKt$animateScrollToItem$2(int r1, androidx.compose.ui.unit.Density r2, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3, int r4, int r5, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2> r6) {
            r0 = this;
            r0.$index = r1
            r0.$density = r2
            r0.$this_animateScrollToItem = r3
            r0.$scrollOffset = r4
            r0.$numOfItemsForTeleport = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    public static final /* synthetic */ boolean access$invokeSuspend$isOvershot(boolean r0, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r1, int r2, int r3) {
            boolean r0 = invokeSuspend$isOvershot(r0, r1, r2, r3)
            return r0
    }

    private static final boolean invokeSuspend$isOvershot(boolean r2, androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3, int r4, int r5) {
            r0 = 0
            r1 = 1
            if (r2 == 0) goto L18
            int r2 = r3.getFirstVisibleItemIndex()
            if (r2 <= r4) goto Lb
            goto L1e
        Lb:
            int r2 = r3.getFirstVisibleItemIndex()
            if (r2 != r4) goto L2d
            int r2 = r3.getFirstVisibleItemScrollOffset()
            if (r2 <= r5) goto L2d
            goto L1e
        L18:
            int r2 = r3.getFirstVisibleItemIndex()
            if (r2 >= r4) goto L20
        L1e:
            r0 = r1
            goto L2d
        L20:
            int r2 = r3.getFirstVisibleItemIndex()
            if (r2 != r4) goto L2d
            int r2 = r3.getFirstVisibleItemScrollOffset()
            if (r2 >= r5) goto L2d
            goto L1e
        L2d:
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2 r7 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2
            int r1 = r8.$index
            androidx.compose.ui.unit.Density r2 = r8.$density
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r3 = r8.$this_animateScrollToItem
            int r4 = r8.$scrollOffset
            int r5 = r8.$numOfItemsForTeleport
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.L$0 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2 r1 = (androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.foundation.gestures.ScrollScope r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.compose.foundation.gestures.ScrollScope r1 = (androidx.compose.foundation.gestures.ScrollScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            r33 = this;
            r1 = r33
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r1.label
            r3 = 2
            r4 = 0
            r6 = 1
            if (r0 == 0) goto L50
            if (r0 == r6) goto L22
            if (r0 != r3) goto L1a
            java.lang.Object r0 = r1.L$0
            androidx.compose.foundation.gestures.ScrollScope r0 = (androidx.compose.foundation.gestures.ScrollScope) r0
            kotlin.ResultKt.throwOnFailure(r34)
            goto L241
        L1a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L22:
            int r0 = r1.I$0
            float r7 = r1.F$2
            float r8 = r1.F$1
            float r9 = r1.F$0
            java.lang.Object r10 = r1.L$3
            kotlin.jvm.internal.Ref$IntRef r10 = (kotlin.jvm.internal.Ref.IntRef) r10
            java.lang.Object r11 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref.ObjectRef) r11
            java.lang.Object r12 = r1.L$1
            kotlin.jvm.internal.Ref$BooleanRef r12 = (kotlin.jvm.internal.Ref.BooleanRef) r12
            java.lang.Object r13 = r1.L$0
            androidx.compose.foundation.gestures.ScrollScope r13 = (androidx.compose.foundation.gestures.ScrollScope) r13
            kotlin.ResultKt.throwOnFailure(r34)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L4b
            r15 = r8
            r14 = r9
            r31 = r13
            r13 = r10
            r10 = r31
            r32 = r12
            r12 = r11
            r11 = r32
            goto L1b2
        L4b:
            r0 = move-exception
            r3 = r0
            r0 = r13
            goto L1e3
        L50:
            kotlin.ResultKt.throwOnFailure(r34)
            java.lang.Object r0 = r1.L$0
            r7 = r0
            androidx.compose.foundation.gestures.ScrollScope r7 = (androidx.compose.foundation.gestures.ScrollScope) r7
            int r0 = r1.$index
            float r8 = (float) r0
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 < 0) goto L61
            r8 = r6
            goto L62
        L61:
            r8 = 0
        L62:
            if (r8 == 0) goto L24d
            androidx.compose.ui.unit.Density r0 = r1.$density     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r8 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.access$getTargetDistance$p()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r0 = r0.mo373toPx0680j_4(r8)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.ui.unit.Density r8 = r1.$density     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r9 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.access$getBoundDistance$p()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r8 = r8.mo373toPx0680j_4(r9)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.ui.unit.Density r9 = r1.$density     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r10 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.access$getMinimumDistance$p()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r9 = r9.mo373toPx0680j_4(r10)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            kotlin.jvm.internal.Ref$BooleanRef r10 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r10.<init>()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r10.element = r6     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r11.<init>()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r19 = 30
            r20 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            androidx.compose.animation.core.AnimationState r12 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r12, r13, r14, r16, r18, r19, r20)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r11.element = r12     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r12 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            int r13 = r1.$index     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            boolean r12 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.isItemVisible(r12, r13)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            if (r12 != 0) goto L1ca
            int r12 = r1.$index     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r13 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            int r13 = r13.getFirstVisibleItemIndex()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            if (r12 <= r13) goto Lb6
            r12 = r6
            goto Lb7
        Lb6:
            r12 = 0
        Lb7:
            kotlin.jvm.internal.Ref$IntRef r13 = new kotlin.jvm.internal.Ref$IntRef     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r13.<init>()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r13.element = r6     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r14 = r0
            r15 = r8
            r0 = r12
            r12 = r11
            r11 = r10
            r10 = r7
            r7 = r9
        Lc5:
            boolean r8 = r11.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            if (r8 == 0) goto L24a
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r8 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r8 = r8.getItemCount()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            if (r8 <= 0) goto L24a
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r8 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r9 = r1.$index     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            float r8 = r8.calculateDistanceTo(r9)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r9 = r1.$scrollOffset     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            float r9 = (float) r9     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            float r8 = r8 + r9
            float r9 = java.lang.Math.abs(r8)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r9 >= 0) goto Lf2
            float r8 = java.lang.Math.abs(r8)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bb
            float r8 = java.lang.Math.max(r8, r7)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bb
            if (r0 == 0) goto Lf0
            goto Lf8
        Lf0:
            float r8 = -r8
            goto Lf8
        Lf2:
            if (r0 == 0) goto Lf7
            r16 = r14
            goto Lfa
        Lf7:
            float r8 = -r14
        Lf8:
            r16 = r8
        Lfa:
            T r8 = r12.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r17 = r8
            androidx.compose.animation.core.AnimationState r17 = (androidx.compose.animation.core.AnimationState) r17     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r25 = 30
            r26 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            androidx.compose.animation.core.AnimationState r8 = androidx.compose.animation.core.AnimationStateKt.copy$default(r17, r18, r19, r20, r22, r24, r25, r26)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r12.element = r8     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            kotlin.jvm.internal.Ref$FloatRef r17 = new kotlin.jvm.internal.Ref$FloatRef     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r17.<init>()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            T r8 = r12.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r21 = r8
            androidx.compose.animation.core.AnimationState r21 = (androidx.compose.animation.core.AnimationState) r21     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            java.lang.Float r22 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r16)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            T r8 = r12.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            androidx.compose.animation.core.AnimationState r8 = (androidx.compose.animation.core.AnimationState) r8     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            java.lang.Object r8 = r8.getVelocity()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            float r8 = r8.floatValue()     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L138
            r23 = 0
            goto L13a
        L138:
            r23 = r6
        L13a:
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$3 r24 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$3     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r9 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r8 = r1.$index     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            if (r0 == 0) goto L145
            r18 = r6
            goto L147
        L145:
            r18 = 0
        L147:
            int r5 = r1.$numOfItemsForTeleport     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            int r3 = r1.$scrollOffset     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c5
            r19 = r8
            r8 = r24
            r34 = r10
            r10 = r19
            r27 = r11
            r11 = r16
            r28 = r12
            r12 = r17
            r29 = r13
            r13 = r34
            r4 = r14
            r14 = r27
            r30 = r15
            r15 = r18
            r16 = r30
            r17 = r29
            r18 = r5
            r19 = r3
            r20 = r28
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c1
            r3 = r24
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c1
            r5 = r1
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1c1
            r8 = r34
            r1.L$0 = r8     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r10 = r27
            r1.L$1 = r10     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r11 = r28
            r1.L$2 = r11     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r13 = r29
            r1.L$3 = r13     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r1.F$0 = r4     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r9 = r30
            r1.F$1 = r9     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r1.F$2 = r7     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r1.I$0 = r0     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r1.label = r6     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            r20 = 0
            r24 = 2
            r25 = 0
            r18 = r21
            r19 = r22
            r21 = r23
            r22 = r3
            r23 = r5
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r18, r19, r20, r21, r22, r23, r24, r25)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bf
            if (r3 != r2) goto L1ad
            return r2
        L1ad:
            r14 = r4
            r15 = r9
            r12 = r11
            r11 = r10
            r10 = r8
        L1b2:
            int r3 = r13.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bb
            int r3 = r3 + r6
            r13.element = r3     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1bb
            r3 = 2
            r4 = 0
            goto Lc5
        L1bb:
            r0 = move-exception
            r3 = r0
            r0 = r10
            goto L1e3
        L1bf:
            r0 = move-exception
            goto L1c7
        L1c1:
            r0 = move-exception
            r8 = r34
            goto L1c7
        L1c5:
            r0 = move-exception
            r8 = r10
        L1c7:
            r3 = r0
            r0 = r8
            goto L1e3
        L1ca:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r0 = r1.$this_animateScrollToItem     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            int r3 = r1.$index     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            float r0 = r0.calculateDistanceTo(r3)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            int r0 = kotlin.math.MathKt.roundToInt(r0)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.foundation.lazy.layout.ItemFoundInScroll r3 = new androidx.compose.foundation.lazy.layout.ItemFoundInScroll     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            T r4 = r11.element     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            androidx.compose.animation.core.AnimationState r4 = (androidx.compose.animation.core.AnimationState) r4     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            r3.<init>(r0, r4)     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
            throw r3     // Catch: androidx.compose.foundation.lazy.layout.ItemFoundInScroll -> L1e0
        L1e0:
            r0 = move-exception
            r3 = r0
            r0 = r7
        L1e3:
            androidx.compose.animation.core.AnimationState r7 = r3.getPreviousAnimation()
            r15 = 30
            r16 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            androidx.compose.animation.core.AnimationState r17 = androidx.compose.animation.core.AnimationStateKt.copy$default(r7, r8, r9, r10, r12, r14, r15, r16)
            int r3 = r3.getItemOffset()
            int r4 = r1.$scrollOffset
            int r3 = r3 + r4
            float r3 = (float) r3
            kotlin.jvm.internal.Ref$FloatRef r4 = new kotlin.jvm.internal.Ref$FloatRef
            r4.<init>()
            java.lang.Float r18 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
            java.lang.Object r5 = r17.getVelocity()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L218
            r5 = r6
            goto L219
        L218:
            r5 = 0
        L219:
            r20 = r5 ^ 1
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$5 r5 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2$5
            r5.<init>(r3, r4, r0)
            r21 = r5
            kotlin.jvm.functions.Function1 r21 = (kotlin.jvm.functions.Function1) r21
            r22 = r1
            kotlin.coroutines.Continuation r22 = (kotlin.coroutines.Continuation) r22
            r1.L$0 = r0
            r3 = 0
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r3 = 2
            r1.label = r3
            r19 = 0
            r23 = 2
            r24 = 0
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r17, r18, r19, r20, r21, r22, r23, r24)
            if (r3 != r2) goto L241
            return r2
        L241:
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r2 = r1.$this_animateScrollToItem
            int r3 = r1.$index
            int r4 = r1.$scrollOffset
            r2.snapToItem(r0, r3, r4)
        L24a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Index should be non-negative ("
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            r2 = 41
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }
}
