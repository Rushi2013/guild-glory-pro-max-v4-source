package androidx.compose.runtime;
/* compiled from: Recomposer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "parentFrameClock", "Landroidx/compose/runtime/MonotonicFrameClock;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {574, 585}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Recomposer$runRecomposeAndApplyChanges$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.runtime.MonotonicFrameClock, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    java.lang.Object L$6;
    java.lang.Object L$7;
    java.lang.Object L$8;
    int label;
    final /* synthetic */ androidx.compose.runtime.Recomposer this$0;


    Recomposer$runRecomposeAndApplyChanges$2(androidx.compose.runtime.Recomposer r1, kotlin.coroutines.Continuation<? super androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ void access$invokeSuspend$clearRecompositionState(androidx.compose.runtime.Recomposer r0, java.util.List r1, java.util.List r2, java.util.List r3, androidx.collection.MutableScatterSet r4, androidx.collection.MutableScatterSet r5, androidx.collection.MutableScatterSet r6, androidx.collection.MutableScatterSet r7) {
            invokeSuspend$clearRecompositionState(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ void access$invokeSuspend$fillToInsert(java.util.List r0, androidx.compose.runtime.Recomposer r1) {
            invokeSuspend$fillToInsert(r0, r1)
            return
    }

    private static final void invokeSuspend$clearRecompositionState(androidx.compose.runtime.Recomposer r21, java.util.List<androidx.compose.runtime.ControlledComposition> r22, java.util.List<androidx.compose.runtime.MovableContentStateReference> r23, java.util.List<androidx.compose.runtime.ControlledComposition> r24, androidx.collection.MutableScatterSet<androidx.compose.runtime.ControlledComposition> r25, androidx.collection.MutableScatterSet<androidx.compose.runtime.ControlledComposition> r26, androidx.collection.MutableScatterSet<java.lang.Object> r27, androidx.collection.MutableScatterSet<androidx.compose.runtime.ControlledComposition> r28) {
            r0 = r21
            java.lang.Object r1 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r21)
            monitor-enter(r1)
            r22.clear()     // Catch: java.lang.Throwable -> L123
            r23.clear()     // Catch: java.lang.Throwable -> L123
            int r2 = r24.size()     // Catch: java.lang.Throwable -> L123
            r4 = 0
        L12:
            if (r4 >= r2) goto L25
            r5 = r24
            java.lang.Object r6 = r5.get(r4)     // Catch: java.lang.Throwable -> L123
            androidx.compose.runtime.ControlledComposition r6 = (androidx.compose.runtime.ControlledComposition) r6     // Catch: java.lang.Throwable -> L123
            r6.abandonChanges()     // Catch: java.lang.Throwable -> L123
            androidx.compose.runtime.Recomposer.access$recordFailedCompositionLocked(r0, r6)     // Catch: java.lang.Throwable -> L123
            int r4 = r4 + 1
            goto L12
        L25:
            r5 = r24
            r24.clear()     // Catch: java.lang.Throwable -> L123
            r2 = r25
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2     // Catch: java.lang.Throwable -> L123
            java.lang.Object[] r4 = r2.elements     // Catch: java.lang.Throwable -> L123
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L123
            int r5 = r2.length     // Catch: java.lang.Throwable -> L123
            int r5 = r5 + (-2)
            r8 = 255(0xff, double:1.26E-321)
            r10 = 7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r13 = 8
            if (r5 < 0) goto L7b
            r23 = r4
            r14 = 0
        L44:
            r3 = r2[r14]     // Catch: java.lang.Throwable -> L123
            long r6 = ~r3     // Catch: java.lang.Throwable -> L123
            long r6 = r6 << r10
            long r6 = r6 & r3
            long r6 = r6 & r11
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 == 0) goto L76
            int r6 = r14 - r5
            int r6 = ~r6     // Catch: java.lang.Throwable -> L123
            int r6 = r6 >>> 31
            int r6 = 8 - r6
            r7 = 0
        L56:
            if (r7 >= r6) goto L74
            long r17 = r3 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r17 >= 0) goto L70
            int r17 = r14 << 3
            int r17 = r17 + r7
            r17 = r23[r17]     // Catch: java.lang.Throwable -> L123
            r15 = r17
            androidx.compose.runtime.ControlledComposition r15 = (androidx.compose.runtime.ControlledComposition) r15     // Catch: java.lang.Throwable -> L123
            r15.abandonChanges()     // Catch: java.lang.Throwable -> L123
            androidx.compose.runtime.Recomposer.access$recordFailedCompositionLocked(r0, r15)     // Catch: java.lang.Throwable -> L123
        L70:
            long r3 = r3 >> r13
            int r7 = r7 + 1
            goto L56
        L74:
            if (r6 != r13) goto L7b
        L76:
            if (r14 == r5) goto L7b
            int r14 = r14 + 1
            goto L44
        L7b:
            r25.clear()     // Catch: java.lang.Throwable -> L123
            r2 = r26
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2     // Catch: java.lang.Throwable -> L123
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L123
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L123
            int r4 = r2.length     // Catch: java.lang.Throwable -> L123
            int r4 = r4 + (-2)
            if (r4 < 0) goto Lc2
            r5 = 0
        L8c:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L123
            long r14 = ~r6     // Catch: java.lang.Throwable -> L123
            long r14 = r14 << r10
            long r14 = r14 & r6
            long r14 = r14 & r11
            int r14 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r14 == 0) goto Lbd
            int r14 = r5 - r4
            int r14 = ~r14     // Catch: java.lang.Throwable -> L123
            int r14 = r14 >>> 31
            int r14 = 8 - r14
            r15 = 0
        L9e:
            if (r15 >= r14) goto Lbb
            long r16 = r6 & r8
            r18 = 128(0x80, double:6.3E-322)
            int r17 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            r18 = r15
            if (r17 >= 0) goto Lb5
            int r17 = r5 << 3
            int r17 = r17 + r18
            r17 = r3[r17]     // Catch: java.lang.Throwable -> L123
            androidx.compose.runtime.ControlledComposition r17 = (androidx.compose.runtime.ControlledComposition) r17     // Catch: java.lang.Throwable -> L123
            r17.changesApplied()     // Catch: java.lang.Throwable -> L123
        Lb5:
            long r6 = r6 >> r13
            int r17 = r18 + 1
            r15 = r17
            goto L9e
        Lbb:
            if (r14 != r13) goto Lc2
        Lbd:
            if (r5 == r4) goto Lc2
            int r5 = r5 + 1
            goto L8c
        Lc2:
            r26.clear()     // Catch: java.lang.Throwable -> L123
            r27.clear()     // Catch: java.lang.Throwable -> L123
            r2 = r28
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2     // Catch: java.lang.Throwable -> L123
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L123
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L123
            int r4 = r2.length     // Catch: java.lang.Throwable -> L123
            int r4 = r4 + (-2)
            if (r4 < 0) goto L11c
            r5 = 0
        Ld6:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L123
            long r8 = ~r6     // Catch: java.lang.Throwable -> L123
            long r8 = r8 << r10
            long r8 = r8 & r6
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L110
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L123
            int r8 = r8 >>> 31
            int r8 = 8 - r8
            r9 = 0
        Le8:
            if (r9 >= r8) goto L109
            r17 = 255(0xff, double:1.26E-321)
            long r19 = r6 & r17
            r14 = 128(0x80, double:6.3E-322)
            int r16 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r16 >= 0) goto L104
            int r16 = r5 << 3
            int r16 = r16 + r9
            r16 = r3[r16]     // Catch: java.lang.Throwable -> L123
            r10 = r16
            androidx.compose.runtime.ControlledComposition r10 = (androidx.compose.runtime.ControlledComposition) r10     // Catch: java.lang.Throwable -> L123
            r10.abandonChanges()     // Catch: java.lang.Throwable -> L123
            androidx.compose.runtime.Recomposer.access$recordFailedCompositionLocked(r0, r10)     // Catch: java.lang.Throwable -> L123
        L104:
            long r6 = r6 >> r13
            int r9 = r9 + 1
            r10 = 7
            goto Le8
        L109:
            r14 = 128(0x80, double:6.3E-322)
            r17 = 255(0xff, double:1.26E-321)
            if (r8 != r13) goto L11c
            goto L114
        L110:
            r14 = 128(0x80, double:6.3E-322)
            r17 = 255(0xff, double:1.26E-321)
        L114:
            if (r5 == r4) goto L11c
            int r5 = r5 + 1
            r8 = r17
            r10 = 7
            goto Ld6
        L11c:
            r28.clear()     // Catch: java.lang.Throwable -> L123
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L123
            monitor-exit(r1)
            return
        L123:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    private static final void invokeSuspend$fillToInsert(java.util.List<androidx.compose.runtime.MovableContentStateReference> r6, androidx.compose.runtime.Recomposer r7) {
            r6.clear()
            java.lang.Object r0 = androidx.compose.runtime.Recomposer.access$getStateLock$p(r7)
            monitor-enter(r0)
            java.util.List r1 = androidx.compose.runtime.Recomposer.access$getCompositionValuesAwaitingInsert$p(r7)     // Catch: java.lang.Throwable -> L2d
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L2d
            r3 = 0
        L11:
            if (r3 >= r2) goto L22
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L2d
            androidx.compose.runtime.MovableContentStateReference r4 = (androidx.compose.runtime.MovableContentStateReference) r4     // Catch: java.lang.Throwable -> L2d
            r5 = r6
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L2d
            r5.add(r4)     // Catch: java.lang.Throwable -> L2d
            int r3 = r3 + 1
            goto L11
        L22:
            java.util.List r6 = androidx.compose.runtime.Recomposer.access$getCompositionValuesAwaitingInsert$p(r7)     // Catch: java.lang.Throwable -> L2d
            r6.clear()     // Catch: java.lang.Throwable -> L2d
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            return
        L2d:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.CoroutineScope r1, androidx.compose.runtime.MonotonicFrameClock r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r1 = r0.invoke2(r1, r2, r3)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.CoroutineScope r2, androidx.compose.runtime.MonotonicFrameClock r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2 r2 = new androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2
            androidx.compose.runtime.Recomposer r0 = r1.this$0
            r2.<init>(r0, r4)
            r2.L$0 = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r2 = r2.invokeSuspend(r3)
            return r2
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            r25 = this;
            r0 = r25
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L89
            if (r2 == r4) goto L58
            if (r2 != r3) goto L50
            java.lang.Object r2 = r0.L$8
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            java.lang.Object r5 = r0.L$7
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$6
            androidx.collection.MutableScatterSet r6 = (androidx.collection.MutableScatterSet) r6
            java.lang.Object r7 = r0.L$5
            androidx.collection.MutableScatterSet r7 = (androidx.collection.MutableScatterSet) r7
            java.lang.Object r8 = r0.L$4
            androidx.collection.MutableScatterSet r8 = (androidx.collection.MutableScatterSet) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r0.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.L$0
            androidx.compose.runtime.MonotonicFrameClock r12 = (androidx.compose.runtime.MonotonicFrameClock) r12
            kotlin.ResultKt.throwOnFailure(r26)
            r4 = r10
            r10 = r6
            r6 = r1
            r21 = r12
            r12 = r2
            r2 = r21
            r22 = r8
            r8 = r3
            r3 = r22
            r23 = r11
            r11 = r5
            r5 = r23
            r24 = r9
            r9 = r7
            r7 = r24
            goto L14b
        L50:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L58:
            java.lang.Object r2 = r0.L$8
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            java.lang.Object r5 = r0.L$7
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$6
            androidx.collection.MutableScatterSet r6 = (androidx.collection.MutableScatterSet) r6
            java.lang.Object r7 = r0.L$5
            androidx.collection.MutableScatterSet r7 = (androidx.collection.MutableScatterSet) r7
            java.lang.Object r8 = r0.L$4
            androidx.collection.MutableScatterSet r8 = (androidx.collection.MutableScatterSet) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r0.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.L$0
            androidx.compose.runtime.MonotonicFrameClock r12 = (androidx.compose.runtime.MonotonicFrameClock) r12
            kotlin.ResultKt.throwOnFailure(r26)
            r13 = r9
            r14 = r10
            r15 = r11
            r9 = r5
            r10 = r6
            r11 = r7
            r7 = r2
            r2 = r12
            r12 = r8
            goto Lf1
        L89:
            kotlin.ResultKt.throwOnFailure(r26)
            java.lang.Object r2 = r0.L$0
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r7 = (java.util.List) r7
            androidx.collection.MutableScatterSet r8 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            androidx.collection.MutableScatterSet r9 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            androidx.collection.MutableScatterSet r10 = new androidx.collection.MutableScatterSet
            r11 = 0
            r12 = 0
            r10.<init>(r11, r4, r12)
            r11 = r10
            androidx.collection.ScatterSet r11 = (androidx.collection.ScatterSet) r11
            java.util.Set r11 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r11)
            androidx.collection.MutableScatterSet r12 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
        Lbf:
            androidx.compose.runtime.Recomposer r13 = r0.this$0
            boolean r13 = androidx.compose.runtime.Recomposer.access$getShouldKeepRecomposing(r13)
            if (r13 == 0) goto L166
            androidx.compose.runtime.Recomposer r13 = r0.this$0
            r14 = r0
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r6
            r0.L$3 = r7
            r0.L$4 = r8
            r0.L$5 = r9
            r0.L$6 = r10
            r0.L$7 = r11
            r0.L$8 = r12
            r0.label = r4
            java.lang.Object r13 = androidx.compose.runtime.Recomposer.access$awaitWorkAvailable(r13, r14)
            if (r13 != r1) goto Le7
            return r1
        Le7:
            r15 = r5
            r14 = r6
            r13 = r7
            r7 = r12
            r12 = r8
            r21 = r11
            r11 = r9
            r9 = r21
        Lf1:
            androidx.compose.runtime.Recomposer r5 = r0.this$0
            boolean r5 = androidx.compose.runtime.Recomposer.access$recordComposerModifications(r5)
            if (r5 == 0) goto L151
            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2$1 r16 = new androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2$1
            androidx.compose.runtime.Recomposer r6 = r0.this$0
            r5 = r16
            r26 = r7
            r7 = r10
            r8 = r26
            r17 = r9
            r9 = r15
            r4 = r10
            r10 = r14
            r18 = r11
            r11 = r12
            r3 = r12
            r12 = r13
            r19 = r1
            r1 = r13
            r13 = r18
            r20 = r4
            r4 = r14
            r14 = r17
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r5 = r16
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r0.L$0 = r2
            r0.L$1 = r15
            r0.L$2 = r4
            r0.L$3 = r1
            r0.L$4 = r3
            r7 = r18
            r0.L$5 = r7
            r10 = r20
            r0.L$6 = r10
            r11 = r17
            r0.L$7 = r11
            r12 = r26
            r0.L$8 = r12
            r8 = 2
            r0.label = r8
            java.lang.Object r5 = r2.withFrameNanos(r5, r6)
            r6 = r19
            if (r5 != r6) goto L148
            return r6
        L148:
            r9 = r7
            r5 = r15
            r7 = r1
        L14b:
            androidx.compose.runtime.Recomposer r1 = r0.this$0
            androidx.compose.runtime.Recomposer.access$discardUnusedValues(r1)
            goto L15c
        L151:
            r6 = r1
            r8 = r3
            r3 = r12
            r1 = r13
            r4 = r14
            r12 = r7
            r7 = r11
            r11 = r9
            r9 = r7
            r5 = r15
            r7 = r1
        L15c:
            r1 = r6
            r6 = r4
            r4 = 1
            r21 = r8
            r8 = r3
            r3 = r21
            goto Lbf
        L166:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
