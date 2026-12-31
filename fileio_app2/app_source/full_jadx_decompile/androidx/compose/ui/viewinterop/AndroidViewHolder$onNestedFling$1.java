package androidx.compose.ui.viewinterop;
/* compiled from: AndroidViewHolder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {565, 570}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidViewHolder$onNestedFling$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ boolean $consumed;
    final /* synthetic */ long $viewVelocity;
    int label;
    final /* synthetic */ androidx.compose.ui.viewinterop.AndroidViewHolder this$0;

    AndroidViewHolder$onNestedFling$1(boolean r1, androidx.compose.ui.viewinterop.AndroidViewHolder r2, long r3, kotlin.coroutines.Continuation<? super androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1> r5) {
            r0 = this;
            r0.$consumed = r1
            r0.this$0 = r2
            r0.$viewVelocity = r3
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1 r7 = new androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1
            boolean r1 = r6.$consumed
            androidx.compose.ui.viewinterop.AndroidViewHolder r2 = r6.this$0
            long r3 = r6.$viewVelocity
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r5)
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
            androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1 r1 = (androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L56
        L1b:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = r10.$consumed
            if (r11 != 0) goto L3c
            androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r10.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = androidx.compose.ui.viewinterop.AndroidViewHolder.access$getDispatcher$p(r11)
            androidx.compose.ui.unit.Velocity$Companion r11 = androidx.compose.ui.unit.Velocity.Companion
            long r5 = r11.m6547getZero9UxMQ8M()
            long r7 = r10.$viewVelocity
            r9 = r10
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r10.label = r3
            java.lang.Object r11 = r4.m4922dispatchPostFlingRZ2iAVY(r5, r7, r9)
            if (r11 != r0) goto L56
            return r0
        L3c:
            androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r10.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r3 = androidx.compose.ui.viewinterop.AndroidViewHolder.access$getDispatcher$p(r11)
            long r4 = r10.$viewVelocity
            androidx.compose.ui.unit.Velocity$Companion r11 = androidx.compose.ui.unit.Velocity.Companion
            long r6 = r11.m6547getZero9UxMQ8M()
            r8 = r10
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r10.label = r2
            java.lang.Object r11 = r3.m4922dispatchPostFlingRZ2iAVY(r4, r6, r8)
            if (r11 != r0) goto L56
            return r0
        L56:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
    }
}
