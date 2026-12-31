package androidx.compose.ui.text.font;
/* compiled from: AndroidFontResolveInterceptor.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/font/FontWeightAdjustmentHelperApi31;", "", "()V", "fontWeightAdjustment", "", "context", "Landroid/content/Context;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontWeightAdjustmentHelperApi31 {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31 INSTANCE = null;

    static {
            androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31 r0 = new androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31
            r0.<init>()
            androidx.compose.ui.text.font.FontWeightAdjustmentHelperApi31.INSTANCE = r0
            return
    }

    private FontWeightAdjustmentHelperApi31() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int fontWeightAdjustment(android.content.Context r1) {
            r0 = this;
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.fontWeightAdjustment
            return r1
    }
}
