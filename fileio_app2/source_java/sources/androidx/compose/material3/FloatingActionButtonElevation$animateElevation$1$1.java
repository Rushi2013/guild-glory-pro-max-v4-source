package androidx.compose.material3;
/* compiled from: FloatingActionButton.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", f = "FloatingActionButton.kt", i = {}, l = {538}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FloatingActionButtonElevation$animateElevation$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.material3.FloatingActionButtonElevationAnimatable $animatable;
    int label;
    final /* synthetic */ androidx.compose.material3.FloatingActionButtonElevation this$0;

    FloatingActionButtonElevation$animateElevation$1$1(androidx.compose.material3.FloatingActionButtonElevationAnimatable r1, androidx.compose.material3.FloatingActionButtonElevation r2, kotlin.coroutines.Continuation<? super androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1> r3) {
            r0 = this;
            r0.$animatable = r1
            r0.this$0 = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1 r3 = new androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r0 = r2.$animatable
            androidx.compose.material3.FloatingActionButtonElevation r1 = r2.this$0
            r3.<init>(r0, r1, r4)
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            return r3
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
            androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1 r1 = (androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r1 = r7.$animatable
            androidx.compose.material3.FloatingActionButtonElevation r8 = r7.this$0
            float r8 = androidx.compose.material3.FloatingActionButtonElevation.access$getDefaultElevation$p(r8)
            androidx.compose.material3.FloatingActionButtonElevation r3 = r7.this$0
            float r3 = androidx.compose.material3.FloatingActionButtonElevation.access$getPressedElevation$p(r3)
            androidx.compose.material3.FloatingActionButtonElevation r4 = r7.this$0
            float r4 = androidx.compose.material3.FloatingActionButtonElevation.access$getHoveredElevation$p(r4)
            androidx.compose.material3.FloatingActionButtonElevation r5 = r7.this$0
            float r5 = androidx.compose.material3.FloatingActionButtonElevation.access$getFocusedElevation$p(r5)
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r7.label = r2
            r2 = r8
            java.lang.Object r8 = r1.m1802updateElevationlDy3nrA(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L41
            return r0
        L41:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
