package androidx.compose.ui.text.font;
/* compiled from: AndroidFontResolveInterceptor.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"AndroidFontResolveInterceptor", "Landroidx/compose/ui/text/font/AndroidFontResolveInterceptor;", "context", "Landroid/content/Context;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontResolveInterceptor_androidKt {
    public static final androidx.compose.ui.text.font.AndroidFontResolveInterceptor AndroidFontResolveInterceptor(android.content.Context r1) {
            androidx.compose.ui.text.font.FontWeightAdjustmentHelper r0 = androidx.compose.ui.text.font.FontWeightAdjustmentHelper.INSTANCE
            int r1 = r0.getFontWeightAdjustment(r1)
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r0 = new androidx.compose.ui.text.font.AndroidFontResolveInterceptor
            r0.<init>(r1)
            return r0
    }
}
