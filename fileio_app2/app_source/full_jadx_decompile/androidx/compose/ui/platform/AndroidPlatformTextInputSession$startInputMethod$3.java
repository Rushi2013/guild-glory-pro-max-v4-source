package androidx.compose.ui.platform;
/* compiled from: AndroidPlatformTextInputSession.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "methodSession", "Landroidx/compose/ui/platform/InputMethodSession;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"methodSession"}, s = {"L$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidPlatformTextInputSession$startInputMethod$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.platform.InputMethodSession, kotlin.coroutines.Continuation<?>, java.lang.Object> {
    /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    final /* synthetic */ androidx.compose.ui.platform.AndroidPlatformTextInputSession this$0;

    AndroidPlatformTextInputSession$startInputMethod$3(androidx.compose.ui.platform.AndroidPlatformTextInputSession r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3 r0 = new androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3
            androidx.compose.ui.platform.AndroidPlatformTextInputSession r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(androidx.compose.ui.platform.InputMethodSession r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3 r1 = (androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.platform.InputMethodSession r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            androidx.compose.ui.platform.InputMethodSession r1 = (androidx.compose.ui.platform.InputMethodSession) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 == r2) goto L13
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L13:
            java.lang.Object r0 = r6.L$1
            androidx.compose.ui.platform.AndroidPlatformTextInputSession r0 = (androidx.compose.ui.platform.AndroidPlatformTextInputSession) r0
            java.lang.Object r0 = r6.L$0
            androidx.compose.ui.platform.InputMethodSession r0 = (androidx.compose.ui.platform.InputMethodSession) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.L$0
            androidx.compose.ui.platform.InputMethodSession r7 = (androidx.compose.ui.platform.InputMethodSession) r7
            androidx.compose.ui.platform.AndroidPlatformTextInputSession r1 = r6.this$0
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r2
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlinx.coroutines.CancellableContinuationImpl r4 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r3)
            r4.<init>(r5, r2)
            r4.initCancellability()
            r2 = r4
            kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
            androidx.compose.ui.text.input.TextInputService r5 = androidx.compose.ui.platform.AndroidPlatformTextInputSession.access$getTextInputService$p(r1)
            r5.startInput()
            androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3$1$1 r5 = new androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3$1$1
            r5.<init>(r7, r1)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r2.invokeOnCancellation(r5)
            java.lang.Object r7 = r4.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r1) goto L5e
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r3)
        L5e:
            if (r7 != r0) goto L61
            return r0
        L61:
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
    }
}
