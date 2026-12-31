package androidx.compose.ui.text.font;
/* compiled from: AndroidPreloadedFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH ¢\u0006\u0002\b\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001fR\u0014\u0010\t\u001a\u0004\u0018\u00010\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0003 !\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "Landroidx/compose/ui/text/font/AndroidFont;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "(Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/String;", "didInitWithContext", "", "getStyle-_-LCdwA", "()I", "I", "typeface", "Landroid/graphics/Typeface;", "getTypeface$ui_text_release", "()Landroid/graphics/Typeface;", "setTypeface$ui_text_release", "(Landroid/graphics/Typeface;)V", "getWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "doLoad", "context", "Landroid/content/Context;", "doLoad$ui_text_release", "loadCached", "loadCached$ui_text_release", "Landroidx/compose/ui/text/font/AndroidAssetFont;", "Landroidx/compose/ui/text/font/AndroidFileDescriptorFont;", "Landroidx/compose/ui/text/font/AndroidFileFont;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AndroidPreloadedFont extends androidx.compose.ui.text.font.AndroidFont {
    public static final int $stable = 0;
    private boolean didInitWithContext;
    private final int style;
    private android.graphics.Typeface typeface;
    private final androidx.compose.ui.text.font.FontWeight weight;

    static {
            return
    }

    private AndroidPreloadedFont(androidx.compose.ui.text.font.FontWeight r4, int r5, androidx.compose.ui.text.font.FontVariation.Settings r6) {
            r3 = this;
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Companion
            int r0 = r0.m5886getBlockingPKNRLFQ()
            androidx.compose.ui.text.font.AndroidPreloadedFontTypefaceLoader r1 = androidx.compose.ui.text.font.AndroidPreloadedFontTypefaceLoader.INSTANCE
            androidx.compose.ui.text.font.AndroidFont$TypefaceLoader r1 = (androidx.compose.ui.text.font.AndroidFont.TypefaceLoader) r1
            r2 = 0
            r3.<init>(r0, r1, r6, r2)
            r3.weight = r4
            r3.style = r5
            return
    }

    public /* synthetic */ AndroidPreloadedFont(androidx.compose.ui.text.font.FontWeight r1, int r2, androidx.compose.ui.text.font.FontVariation.Settings r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public abstract android.graphics.Typeface doLoad$ui_text_release(android.content.Context r1);

    public abstract java.lang.String getCacheKey();

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA  reason: not valid java name */
    public final int mo5849getStyle_LCdwA() {
            r1 = this;
            int r0 = r1.style
            return r0
    }

    public final android.graphics.Typeface getTypeface$ui_text_release() {
            r1 = this;
            android.graphics.Typeface r0 = r1.typeface
            return r0
    }

    @Override // androidx.compose.ui.text.font.Font
    public final androidx.compose.ui.text.font.FontWeight getWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.weight
            return r0
    }

    public final android.graphics.Typeface loadCached$ui_text_release(android.content.Context r2) {
            r1 = this;
            boolean r0 = r1.didInitWithContext
            if (r0 != 0) goto Le
            android.graphics.Typeface r0 = r1.typeface
            if (r0 != 0) goto Le
            android.graphics.Typeface r2 = r1.doLoad$ui_text_release(r2)
            r1.typeface = r2
        Le:
            r2 = 1
            r1.didInitWithContext = r2
            android.graphics.Typeface r2 = r1.typeface
            return r2
    }

    public final void setTypeface$ui_text_release(android.graphics.Typeface r1) {
            r0 = this;
            r0.typeface = r1
            return
    }
}
