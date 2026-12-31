package androidx.compose.ui.platform;
/* compiled from: AndroidFontResourceLoader.android.kt */
@kotlin.Deprecated(message = "Replaced with PlatformFontLoader during the introduction of async fonts, all usages should be replaced", replaceWith = @kotlin.ReplaceWith(expression = "PlatformFontLoader", imports = {}))
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidFontResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "load", "Landroid/graphics/Typeface;", "font", "Landroidx/compose/ui/text/font/Font;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontResourceLoader implements androidx.compose.ui.text.font.Font.ResourceLoader {
    public static final int $stable = 8;
    private final android.content.Context context;

    static {
            return
    }

    public AndroidFontResourceLoader(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.context = r1
            return
    }

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    @kotlin.Deprecated(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @kotlin.ReplaceWith(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    public android.graphics.Typeface load(androidx.compose.ui.text.font.Font r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.text.font.ResourceFont
            if (r0 == 0) goto L29
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L19
            androidx.compose.ui.platform.AndroidFontResourceLoaderHelper r0 = androidx.compose.ui.platform.AndroidFontResourceLoaderHelper.INSTANCE
            android.content.Context r1 = r3.context
            androidx.compose.ui.text.font.ResourceFont r4 = (androidx.compose.ui.text.font.ResourceFont) r4
            int r4 = r4.getResId()
            android.graphics.Typeface r4 = r0.create(r1, r4)
            goto L28
        L19:
            android.content.Context r0 = r3.context
            androidx.compose.ui.text.font.ResourceFont r4 = (androidx.compose.ui.text.font.ResourceFont) r4
            int r4 = r4.getResId()
            android.graphics.Typeface r4 = androidx.core.content.res.ResourcesCompat.getFont(r0, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L28:
            return r4
        L29:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown font type: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    public /* bridge */ /* synthetic */ java.lang.Object load(androidx.compose.ui.text.font.Font r1) {
            r0 = this;
            android.graphics.Typeface r1 = r0.load(r1)
            return r1
    }
}
