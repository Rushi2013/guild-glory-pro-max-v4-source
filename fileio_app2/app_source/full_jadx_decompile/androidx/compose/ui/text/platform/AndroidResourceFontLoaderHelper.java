package androidx.compose.ui.text.platform;
/* compiled from: AndroidFontListTypeface.android.kt */
@kotlin.Deprecated(message = "Only used by deprecated APIs in this file, remove with them.")
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidResourceFontLoaderHelper;", "", "()V", "create", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "resourceId", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidResourceFontLoaderHelper {
    public static final androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper INSTANCE = null;

    static {
            androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper r0 = new androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper
            r0.<init>()
            androidx.compose.ui.text.platform.AndroidResourceFontLoaderHelper.INSTANCE = r0
            return
    }

    private AndroidResourceFontLoaderHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.graphics.Typeface create(android.content.Context r1, int r2) {
            r0 = this;
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.Typeface r1 = r1.getFont(r2)
            return r1
    }
}
