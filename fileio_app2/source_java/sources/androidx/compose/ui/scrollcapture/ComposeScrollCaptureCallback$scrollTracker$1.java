package androidx.compose.ui.scrollcapture;
/* compiled from: ComposeScrollCaptureCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "delta"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {85}, m = "invokeSuspend", n = {"reverseScrolling"}, s = {"Z$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ComposeScrollCaptureCallback$scrollTracker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> {
    /* synthetic */ float F$0;
    boolean Z$0;
    int label;
    final /* synthetic */ androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback this$0;

    ComposeScrollCaptureCallback$scrollTracker$1(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1 r0 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r1 = r2.this$0
            r0.<init>(r1, r4)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r0.F$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    public final java.lang.Object invoke(float r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1 r1 = (androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Float r1, kotlin.coroutines.Continuation<? super java.lang.Float> r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            boolean r0 = r6.Z$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5c
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            float r7 = r6.F$0
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r1 = r6.this$0
            androidx.compose.ui.semantics.SemanticsNode r1 = androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.access$getNode$p(r1)
            kotlin.jvm.functions.Function2 r1 = androidx.compose.ui.scrollcapture.ScrollCapture_androidKt.getScrollCaptureScrollByAction(r1)
            if (r1 == 0) goto L6e
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r3 = r6.this$0
            androidx.compose.ui.semantics.SemanticsNode r3 = androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.access$getNode$p(r3)
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r4 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = r4.getVerticalScrollAxisRange()
            java.lang.Object r3 = r3.get(r4)
            androidx.compose.ui.semantics.ScrollAxisRange r3 = (androidx.compose.ui.semantics.ScrollAxisRange) r3
            boolean r3 = r3.getReverseScrolling()
            if (r3 == 0) goto L47
            float r7 = -r7
        L47:
            r4 = 0
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r7)
            androidx.compose.ui.geometry.Offset r7 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            r6.Z$0 = r3
            r6.label = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L5b
            return r0
        L5b:
            r0 = r3
        L5c:
            androidx.compose.ui.geometry.Offset r7 = (androidx.compose.ui.geometry.Offset) r7
            long r1 = r7.m3609unboximpl()
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            if (r0 == 0) goto L69
            float r7 = -r7
        L69:
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            return r7
        L6e:
            java.lang.String r7 = "Required value was null."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r7)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
    }
}
