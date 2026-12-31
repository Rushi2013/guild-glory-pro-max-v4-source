package androidx.compose.ui.text.font;
/* compiled from: DelegatingFontLoaderForDeprecatedUsage.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"createFontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontResourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "context", "Landroid/content/Context;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DelegatingFontLoaderForDeprecatedUsage_androidKt {
    @kotlin.Deprecated(message = "This exists to bridge existing Font.ResourceLoader APIs, and should be removed with them", replaceWith = @kotlin.ReplaceWith(expression = "createFontFamilyResolver()", imports = {}))
    public static final androidx.compose.ui.text.font.FontFamily.Resolver createFontFamilyResolver(androidx.compose.ui.text.font.Font.ResourceLoader r9) {
            androidx.compose.ui.text.font.FontFamilyResolverImpl r8 = new androidx.compose.ui.text.font.FontFamilyResolverImpl
            androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage r0 = new androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage
            r0.<init>(r9)
            r1 = r0
            androidx.compose.ui.text.font.PlatformFontLoader r1 = (androidx.compose.ui.text.font.PlatformFontLoader) r1
            r6 = 30
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            return r8
    }

    @kotlin.Deprecated(message = "This exists to bridge existing Font.ResourceLoader subclasses to be used as aFontFamily.ResourceLoader during upgrade.", replaceWith = @kotlin.ReplaceWith(expression = "createFontFamilyResolver()", imports = {}))
    public static final androidx.compose.ui.text.font.FontFamily.Resolver createFontFamilyResolver(androidx.compose.ui.text.font.Font.ResourceLoader r9, android.content.Context r10) {
            androidx.compose.ui.text.font.FontFamilyResolverImpl r8 = new androidx.compose.ui.text.font.FontFamilyResolverImpl
            androidx.compose.ui.text.font.DelegatingFontLoaderForBridgeUsage r0 = new androidx.compose.ui.text.font.DelegatingFontLoaderForBridgeUsage
            android.content.Context r10 = r10.getApplicationContext()
            r0.<init>(r9, r10)
            r1 = r0
            androidx.compose.ui.text.font.PlatformFontLoader r1 = (androidx.compose.ui.text.font.PlatformFontLoader) r1
            r6 = 30
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.text.font.FontFamily$Resolver r8 = (androidx.compose.ui.text.font.FontFamily.Resolver) r8
            return r8
    }
}
