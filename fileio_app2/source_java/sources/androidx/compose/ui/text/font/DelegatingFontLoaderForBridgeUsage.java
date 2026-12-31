package androidx.compose.ui.text.font;
/* compiled from: DelegatingFontLoaderForDeprecatedUsage.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/font/DelegatingFontLoaderForBridgeUsage;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "loader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "context", "Landroid/content/Context;", "(Landroidx/compose/ui/text/font/Font$ResourceLoader;Landroid/content/Context;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/Object;", "getLoader$ui_text_release", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "awaitLoad", "font", "Landroidx/compose/ui/text/font/Font;", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DelegatingFontLoaderForBridgeUsage implements androidx.compose.ui.text.font.PlatformFontLoader {
    public static final int $stable = 8;
    private final java.lang.Object cacheKey;
    private final android.content.Context context;
    private final androidx.compose.ui.text.font.Font.ResourceLoader loader;

    static {
            return
    }

    public DelegatingFontLoaderForBridgeUsage(androidx.compose.ui.text.font.Font.ResourceLoader r1, android.content.Context r2) {
            r0 = this;
            r0.<init>()
            r0.loader = r1
            r0.context = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.cacheKey = r1
            return
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object awaitLoad(androidx.compose.ui.text.font.Font r3, kotlin.coroutines.Continuation<java.lang.Object> r4) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r0 == 0) goto L11
            androidx.compose.ui.text.font.AndroidFont r3 = (androidx.compose.ui.text.font.AndroidFont) r3
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r0 = r3.getTypefaceLoader()
            android.content.Context r1 = r2.context
            java.lang.Object r3 = r0.awaitLoad(r1, r3, r4)
            goto L17
        L11:
            androidx.compose.ui.text.font.Font$ResourceLoader r4 = r2.loader
            java.lang.Object r3 = r4.load(r3)
        L17:
            return r3
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object getCacheKey() {
            r1 = this;
            java.lang.Object r0 = r1.cacheKey
            return r0
    }

    public final androidx.compose.ui.text.font.Font.ResourceLoader getLoader$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r1.loader
            return r0
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object loadBlocking(androidx.compose.ui.text.font.Font r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.text.font.AndroidFont
            if (r0 == 0) goto L11
            androidx.compose.ui.text.font.AndroidFont r3 = (androidx.compose.ui.text.font.AndroidFont) r3
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r0 = r3.getTypefaceLoader()
            android.content.Context r1 = r2.context
            android.graphics.Typeface r3 = r0.loadBlocking(r1, r3)
            goto L17
        L11:
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r2.loader
            java.lang.Object r3 = r0.load(r3)
        L17:
            return r3
    }
}
