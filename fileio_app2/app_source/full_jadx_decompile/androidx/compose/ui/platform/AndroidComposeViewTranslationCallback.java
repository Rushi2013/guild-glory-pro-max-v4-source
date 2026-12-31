package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewTranslationCallback;", "Landroid/view/translation/ViewTranslationCallback;", "()V", "onClearTranslation", "", "view", "Landroid/view/View;", "onHideTranslation", "onShowTranslation", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidComposeViewTranslationCallback implements android.view.translation.ViewTranslationCallback {
    public static final androidx.compose.ui.platform.AndroidComposeViewTranslationCallback INSTANCE = null;

    static {
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallback r0 = new androidx.compose.ui.platform.AndroidComposeViewTranslationCallback
            r0.<init>()
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallback.INSTANCE = r0
            return
    }

    private AndroidComposeViewTranslationCallback() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onClearTranslation(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.ui.platform.AndroidComposeView r2 = (androidx.compose.ui.platform.AndroidComposeView) r2
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r2 = r2.getContentCaptureManager$ui_release()
            r2.onClearTranslation$ui_release()
            r2 = 1
            return r2
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onHideTranslation(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.ui.platform.AndroidComposeView r2 = (androidx.compose.ui.platform.AndroidComposeView) r2
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r2 = r2.getContentCaptureManager$ui_release()
            r2.onHideTranslation$ui_release()
            r2 = 1
            return r2
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onShowTranslation(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.ui.platform.AndroidComposeView r2 = (androidx.compose.ui.platform.AndroidComposeView) r2
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r2 = r2.getContentCaptureManager$ui_release()
            r2.onShowTranslation$ui_release()
            r2 = 1
            return r2
    }
}
