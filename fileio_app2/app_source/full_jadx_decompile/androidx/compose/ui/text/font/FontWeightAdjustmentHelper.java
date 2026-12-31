package androidx.compose.ui.text.font;
/* compiled from: AndroidFontResolveInterceptor.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/font/FontWeightAdjustmentHelper;", "", "()V", "getFontWeightAdjustment", "", "context", "Landroid/content/Context;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontWeightAdjustmentHelper {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.font.FontWeightAdjustmentHelper INSTANCE = null;

    static {
            androidx.compose.ui.text.font.FontWeightAdjustmentHelper r0 = new androidx.compose.ui.text.font.FontWeightAdjustmentHelper
            r0.<init>()
            androidx.compose.ui.text.font.FontWeightAdjustmentHelper.INSTANCE = r0
            return
    }

    private FontWeightAdjustmentHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int getFontWeightAdjustment(android.content.Context r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Ld
            androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31 r0 = androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31.INSTANCE
            int r3 = r0.fontWeightAdjustment(r3)
            goto Le
        Ld:
            r3 = 0
        Le:
            return r3
    }
}
