package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$contentCaptureManager$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> {
    AndroidComposeView$contentCaptureManager$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView_androidKt> r3 = androidx.compose.ui.platform.AndroidComposeView_androidKt.class
            java.lang.String r5 = "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;"
            r6 = 1
            r1 = 0
            java.lang.String r4 = "getContentCaptureSessionCompat"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat invoke() {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            android.view.View r0 = (android.view.View) r0
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = androidx.compose.ui.platform.AndroidComposeView_androidKt.access$getContentCaptureSessionCompat(r0)
            return r0
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat invoke() {
            r1 = this;
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = r1.invoke()
            return r0
    }
}
