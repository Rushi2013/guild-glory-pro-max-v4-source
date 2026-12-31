package androidx.compose.ui.scrollcapture;
/* compiled from: ComposeScrollCaptureCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ android.graphics.Rect $captureArea;
    final /* synthetic */ java.util.function.Consumer<android.graphics.Rect> $onComplete;
    final /* synthetic */ android.view.ScrollCaptureSession $session;
    int label;
    final /* synthetic */ androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback this$0;

    ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r1, android.view.ScrollCaptureSession r2, android.graphics.Rect r3, java.util.function.Consumer<android.graphics.Rect> r4, kotlin.coroutines.Continuation<? super androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1> r5) {
            r0 = this;
            r0.this$0 = r1
            r0.$session = r2
            r0.$captureArea = r3
            r0.$onComplete = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 r7 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r1 = r6.this$0
            android.view.ScrollCaptureSession r2 = r6.$session
            android.graphics.Rect r3 = r6.$captureArea
            java.util.function.Consumer<android.graphics.Rect> r4 = r6.$onComplete
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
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
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 r1 = (androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1) r1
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
            goto L30
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r6 = r5.this$0
            android.view.ScrollCaptureSession r1 = r5.$session
            android.graphics.Rect r3 = r5.$captureArea
            androidx.compose.ui.unit.IntRect r3 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeIntRect(r3)
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.label = r2
            java.lang.Object r6 = androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.access$onScrollCaptureImageRequest(r6, r1, r3, r4)
            if (r6 != r0) goto L30
            return r0
        L30:
            androidx.compose.ui.unit.IntRect r6 = (androidx.compose.ui.unit.IntRect) r6
            java.util.function.Consumer<android.graphics.Rect> r0 = r5.$onComplete
            android.graphics.Rect r6 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRect(r6)
            r0.accept(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }
}
