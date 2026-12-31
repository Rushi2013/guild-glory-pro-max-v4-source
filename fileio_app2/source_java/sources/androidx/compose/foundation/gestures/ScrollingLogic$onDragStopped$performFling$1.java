package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {745, 748, 751}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollingLogic$onDragStopped$performFling$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, java.lang.Object> {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic this$0;

    ScrollingLogic$onDragStopped$performFling$1(androidx.compose.foundation.gestures.ScrollingLogic r1, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            androidx.compose.foundation.gestures.ScrollingLogic r1 = r2.this$0
            r0.<init>(r1, r4)
            androidx.compose.ui.unit.Velocity r3 = (androidx.compose.ui.unit.Velocity) r3
            long r3 = r3.m6545unboximpl()
            r0.J$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.unit.Velocity r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r4) {
            r2 = this;
            androidx.compose.ui.unit.Velocity r3 = (androidx.compose.ui.unit.Velocity) r3
            long r0 = r3.m6545unboximpl()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r3 = r2.m500invokesFctU(r0, r4)
            return r3
    }

    /* renamed from: invoke-sF-c-tU  reason: not valid java name */
    public final java.lang.Object m500invokesFctU(long r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r3) {
            r0 = this;
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            kotlin.coroutines.Continuation r1 = r0.create(r1, r3)
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r1 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 == r4) goto L28
            if (r2 != r3) goto L20
            long r1 = r0.J$1
            long r3 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r19)
            r5 = r3
            r3 = r1
            r2 = r19
            goto L98
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L28:
            long r4 = r0.J$1
            long r6 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            r16 = r4
            r5 = r6
            r7 = r16
            goto L75
        L37:
            long r5 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L59
        L3f:
            kotlin.ResultKt.throwOnFailure(r19)
            long r6 = r0.J$0
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = androidx.compose.foundation.gestures.ScrollingLogic.access$getNestedScrollDispatcher$p(r2)
            r8 = r0
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r0.J$0 = r6
            r0.label = r5
            java.lang.Object r2 = r2.m4924dispatchPreFlingQWom1Mo(r6, r8)
            if (r2 != r1) goto L58
            return r1
        L58:
            r5 = r6
        L59:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r7 = r2.m6545unboximpl()
            long r7 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r5, r7)
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.this$0
            r9 = r0
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r0.J$0 = r5
            r0.J$1 = r7
            r0.label = r4
            java.lang.Object r2 = r2.m493doFlingAnimationQWom1Mo(r7, r9)
            if (r2 != r1) goto L75
            return r1
        L75:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r14 = r2.m6545unboximpl()
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r9 = androidx.compose.foundation.gestures.ScrollingLogic.access$getNestedScrollDispatcher$p(r2)
            long r10 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r7, r14)
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.J$0 = r5
            r0.J$1 = r14
            r0.label = r3
            r12 = r14
            r3 = r14
            r14 = r2
            java.lang.Object r2 = r9.m4922dispatchPostFlingRZ2iAVY(r10, r12, r14)
            if (r2 != r1) goto L98
            return r1
        L98:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r1 = r2.m6545unboximpl()
            long r1 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r3, r1)
            long r1 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r5, r1)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
    }
}
