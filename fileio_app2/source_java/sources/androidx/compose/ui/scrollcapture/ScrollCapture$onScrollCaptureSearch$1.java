package androidx.compose.ui.scrollcapture;
/* compiled from: ScrollCapture.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class ScrollCapture$onScrollCaptureSearch$1 extends kotlin.jvm.internal.AdaptedFunctionReference implements kotlin.jvm.functions.Function1<androidx.compose.ui.scrollcapture.ScrollCaptureCandidate, kotlin.Unit> {
    ScrollCapture$onScrollCaptureSearch$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.runtime.collection.MutableVector> r3 = androidx.compose.runtime.collection.MutableVector.class
            java.lang.String r5 = "add(Ljava/lang/Object;)Z"
            r6 = 8
            r1 = 1
            java.lang.String r4 = "add"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.scrollcapture.ScrollCaptureCandidate r1) {
            r0 = this;
            androidx.compose.ui.scrollcapture.ScrollCaptureCandidate r1 = (androidx.compose.ui.scrollcapture.ScrollCaptureCandidate) r1
            r0.invoke2(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(androidx.compose.ui.scrollcapture.ScrollCaptureCandidate r2) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.runtime.collection.MutableVector r0 = (androidx.compose.runtime.collection.MutableVector) r0
            r0.add(r2)
            return
    }
}
