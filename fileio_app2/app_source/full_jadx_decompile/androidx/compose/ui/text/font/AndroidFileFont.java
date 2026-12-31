package androidx.compose.ui.text.font;
/* compiled from: AndroidPreloadedFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0010¢\u0006\u0002\b\u0015J\b\u0010\u0016\u001a\u00020\fH\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFileFont;", "Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "file", "Ljava/io/File;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "(Ljava/io/File;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "cacheKey", "", "getCacheKey", "()Ljava/lang/String;", "getFile", "()Ljava/io/File;", "doLoad", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "doLoad$ui_text_release", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFileFont extends androidx.compose.ui.text.font.AndroidPreloadedFont {
    public static final int $stable = 0;
    private final java.lang.String cacheKey;
    private final java.io.File file;

    static {
            return
    }

    private AndroidFileFont(java.io.File r2, androidx.compose.ui.text.font.FontWeight r3, int r4, androidx.compose.ui.text.font.FontVariation.Settings r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r3, r4, r5, r0)
            r1.file = r2
            android.graphics.Typeface r2 = r1.doLoad$ui_text_release(r0)
            r1.setTypeface$ui_text_release(r2)
            return
    }

    public /* synthetic */ AndroidFileFont(java.io.File r7, androidx.compose.ui.text.font.FontWeight r8, int r9, androidx.compose.ui.text.font.FontVariation.Settings r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 2
            if (r12 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r8 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r8.getNormal()
        La:
            r2 = r8
            r8 = r11 & 4
            if (r8 == 0) goto L15
            androidx.compose.ui.text.font.FontStyle$Companion r8 = androidx.compose.ui.text.font.FontStyle.Companion
            int r9 = r8.m5901getNormal_LCdwA()
        L15:
            r3 = r9
            r5 = 0
            r0 = r6
            r1 = r7
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ AndroidFileFont(java.io.File r1, androidx.compose.ui.text.font.FontWeight r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public android.graphics.Typeface doLoad$ui_text_release(android.content.Context r4) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L13
            androidx.compose.ui.text.font.TypefaceBuilderCompat r0 = androidx.compose.ui.text.font.TypefaceBuilderCompat.INSTANCE
            java.io.File r1 = r3.file
            androidx.compose.ui.text.font.FontVariation$Settings r2 = r3.getVariationSettings()
            android.graphics.Typeface r4 = r0.createFromFile(r1, r4, r2)
            goto L19
        L13:
            java.io.File r4 = r3.file
            android.graphics.Typeface r4 = android.graphics.Typeface.createFromFile(r4)
        L19:
            return r4
    }

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public java.lang.String getCacheKey() {
            r1 = this;
            java.lang.String r0 = r1.cacheKey
            return r0
    }

    public final java.io.File getFile() {
            r1 = this;
            java.io.File r0 = r1.file
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Font(file="
            r0.<init>(r1)
            java.io.File r1 = r2.file
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", weight="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.font.FontWeight r1 = r2.getWeight()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", style="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.mo5849getStyle_LCdwA()
            java.lang.String r1 = androidx.compose.ui.text.font.FontStyle.m5896toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
