package androidx.lifecycle;
/* compiled from: Lifecycle.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Landroidx/lifecycle/Lifecycle$Event;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.lifecycle.LifecycleKt$eventFlow$1", f = "Lifecycle.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class LifecycleKt$eventFlow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.channels.ProducerScope<? super androidx.lifecycle.Lifecycle.Event>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.lifecycle.Lifecycle $this_eventFlow;
    private /* synthetic */ java.lang.Object L$0;
    int label;


    /* renamed from: $r8$lambda$l8_JDVzuze_9v55xRBMs-0WIdmE  reason: not valid java name */
    public static /* synthetic */ void m6594$r8$lambda$l8_JDVzuze_9v55xRBMs0WIdmE(kotlinx.coroutines.channels.ProducerScope r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            invokeSuspend$lambda$0(r0, r1, r2)
            return
    }

    LifecycleKt$eventFlow$1(androidx.lifecycle.Lifecycle r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.LifecycleKt$eventFlow$1> r2) {
            r0 = this;
            r0.$this_eventFlow = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    private static final void invokeSuspend$lambda$0(kotlinx.coroutines.channels.ProducerScope r0, androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            r0.mo8126trySendJP2dKIU(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.lifecycle.LifecycleKt$eventFlow$1 r0 = new androidx.lifecycle.LifecycleKt$eventFlow$1
            androidx.lifecycle.Lifecycle r1 = r2.$this_eventFlow
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlinx.coroutines.channels.ProducerScope<? super androidx.lifecycle.Lifecycle.Event> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlinx.coroutines.channels.ProducerScope<? super androidx.lifecycle.Lifecycle.Event> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.lifecycle.LifecycleKt$eventFlow$1 r1 = (androidx.lifecycle.LifecycleKt$eventFlow$1) r1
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
            goto L40
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.L$0
            kotlinx.coroutines.channels.ProducerScope r6 = (kotlinx.coroutines.channels.ProducerScope) r6
            androidx.lifecycle.LifecycleKt$eventFlow$1$$ExternalSyntheticLambda0 r1 = new androidx.lifecycle.LifecycleKt$eventFlow$1$$ExternalSyntheticLambda0
            r1.<init>(r6)
            androidx.lifecycle.Lifecycle r3 = r5.$this_eventFlow
            r4 = r1
            androidx.lifecycle.LifecycleObserver r4 = (androidx.lifecycle.LifecycleObserver) r4
            r3.addObserver(r4)
            androidx.lifecycle.LifecycleKt$eventFlow$1$1 r3 = new androidx.lifecycle.LifecycleKt$eventFlow$1$1
            androidx.lifecycle.Lifecycle r4 = r5.$this_eventFlow
            r3.<init>(r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r6, r3, r1)
            if (r6 != r0) goto L40
            return r0
        L40:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
