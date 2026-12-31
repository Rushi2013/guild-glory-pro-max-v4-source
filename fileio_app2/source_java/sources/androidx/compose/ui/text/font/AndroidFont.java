package androidx.compose.ui.text.font;
/* compiled from: AndroidFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFont;", "Landroidx/compose/ui/text/font/Font;", "loadingStrategy", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "typefaceLoader", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "(ILandroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "(ILandroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;Landroidx/compose/ui/text/font/FontVariation$Settings;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLoadingStrategy-PKNRLFQ", "()I", "I", "getTypefaceLoader", "()Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "getVariationSettings", "()Landroidx/compose/ui/text/font/FontVariation$Settings;", "TypefaceLoader", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AndroidFont implements androidx.compose.ui.text.font.Font {
    public static final int $stable = 0;
    private final int loadingStrategy;
    private final androidx.compose.ui.text.font.AndroidFont.TypefaceLoader typefaceLoader;
    private final androidx.compose.ui.text.font.FontVariation.Settings variationSettings;

    /* compiled from: AndroidFont.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "", "awaitLoad", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "font", "Landroidx/compose/ui/text/font/AndroidFont;", "(Landroid/content/Context;Landroidx/compose/ui/text/font/AndroidFont;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBlocking", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface TypefaceLoader {
        java.lang.Object awaitLoad(android.content.Context r1, androidx.compose.ui.text.font.AndroidFont r2, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r3);

        android.graphics.Typeface loadBlocking(android.content.Context r1, androidx.compose.ui.text.font.AndroidFont r2);
    }

    static {
            return
    }

    private AndroidFont(int r3, androidx.compose.ui.text.font.AndroidFont.TypefaceLoader r4) {
            r2 = this;
            androidx.compose.ui.text.font.FontVariation$Settings r0 = new androidx.compose.ui.text.font.FontVariation$Settings
            r1 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r1 = new androidx.compose.ui.text.font.FontVariation.Setting[r1]
            r0.<init>(r1)
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    private AndroidFont(int r1, androidx.compose.ui.text.font.AndroidFont.TypefaceLoader r2, androidx.compose.ui.text.font.FontVariation.Settings r3) {
            r0 = this;
            r0.<init>()
            r0.loadingStrategy = r1
            r0.typefaceLoader = r2
            r0.variationSettings = r3
            return
    }

    public /* synthetic */ AndroidFont(int r1, androidx.compose.ui.text.font.AndroidFont.TypefaceLoader r2, androidx.compose.ui.text.font.FontVariation.Settings r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @kotlin.Deprecated(message = "Replaced with fontVariation constructor", replaceWith = @kotlin.ReplaceWith(expression = "AndroidFont(loadingStrategy, typefaceLoader, FontVariation.Settings())", imports = {}))
    public /* synthetic */ AndroidFont(int r1, androidx.compose.ui.text.font.AndroidFont.TypefaceLoader r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getLoadingStrategy-PKNRLFQ  reason: not valid java name */
    public final int mo5841getLoadingStrategyPKNRLFQ() {
            r1 = this;
            int r0 = r1.loadingStrategy
            return r0
    }

    public final androidx.compose.ui.text.font.AndroidFont.TypefaceLoader getTypefaceLoader() {
            r1 = this;
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r0 = r1.typefaceLoader
            return r0
    }

    public final androidx.compose.ui.text.font.FontVariation.Settings getVariationSettings() {
            r1 = this;
            androidx.compose.ui.text.font.FontVariation$Settings r0 = r1.variationSettings
            return r0
    }
}
