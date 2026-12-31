package androidx.compose.ui.text.font;
/* compiled from: DelegatingFontLoaderForDeprecatedUsage.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/DelegatingFontLoaderForDeprecatedUsage;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "loader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "(Landroidx/compose/ui/text/font/Font$ResourceLoader;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/Object;", "getLoader$ui_text_release", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "awaitLoad", "font", "Landroidx/compose/ui/text/font/Font;", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DelegatingFontLoaderForDeprecatedUsage implements androidx.compose.ui.text.font.PlatformFontLoader {
    public static final int $stable = 8;
    private final java.lang.Object cacheKey;
    private final androidx.compose.ui.text.font.Font.ResourceLoader loader;

    static {
            return
    }

    public DelegatingFontLoaderForDeprecatedUsage(androidx.compose.ui.text.font.Font.ResourceLoader r1) {
            r0 = this;
            r0.<init>()
            r0.loader = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.cacheKey = r1
            return
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public java.lang.Object awaitLoad(androidx.compose.ui.text.font.Font r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            androidx.compose.ui.text.font.Font$ResourceLoader r2 = r0.loader
            java.lang.Object r1 = r2.load(r1)
            return r1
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
    public java.lang.Object loadBlocking(androidx.compose.ui.text.font.Font r2) {
            r1 = this;
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r1.loader
            java.lang.Object r2 = r0.load(r2)
            return r2
    }
}
