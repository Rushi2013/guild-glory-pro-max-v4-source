package androidx.compose.ui.text.font;
/* compiled from: AndroidPreloadedFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0010¢\u0006\u0002\b\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/font/AndroidAssetFont;", "Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "assetManager", "Landroid/content/res/AssetManager;", "path", "", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "(Landroid/content/res/AssetManager;Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAssetManager", "()Landroid/content/res/AssetManager;", "cacheKey", "getCacheKey", "()Ljava/lang/String;", "getPath", "doLoad", "Landroid/graphics/Typeface;", "context", "Landroid/content/Context;", "doLoad$ui_text_release", "equals", "", "other", "", "hashCode", "", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAssetFont extends androidx.compose.ui.text.font.AndroidPreloadedFont {
    public static final int $stable = 0;
    private final android.content.res.AssetManager assetManager;
    private final java.lang.String cacheKey;
    private final java.lang.String path;

    static {
            return
    }

    private AndroidAssetFont(android.content.res.AssetManager r2, java.lang.String r3, androidx.compose.ui.text.font.FontWeight r4, int r5, androidx.compose.ui.text.font.FontVariation.Settings r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r4, r5, r6, r0)
            r1.assetManager = r2
            r1.path = r3
            android.graphics.Typeface r2 = r1.doLoad$ui_text_release(r0)
            r1.setTypeface$ui_text_release(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "asset:"
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.cacheKey = r2
            return
    }

    public /* synthetic */ AndroidAssetFont(android.content.res.AssetManager r8, java.lang.String r9, androidx.compose.ui.text.font.FontWeight r10, int r11, androidx.compose.ui.text.font.FontVariation.Settings r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 4
            if (r14 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r10 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r10 = r10.getNormal()
        La:
            r3 = r10
            r10 = r13 & 8
            if (r10 == 0) goto L15
            androidx.compose.ui.text.font.FontStyle$Companion r10 = androidx.compose.ui.text.font.FontStyle.Companion
            int r11 = r10.m5901getNormal_LCdwA()
        L15:
            r4 = r11
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ AndroidAssetFont(android.content.res.AssetManager r1, java.lang.String r2, androidx.compose.ui.text.font.FontWeight r3, int r4, androidx.compose.ui.text.font.FontVariation.Settings r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public android.graphics.Typeface doLoad$ui_text_release(android.content.Context r5) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L15
            androidx.compose.ui.text.font.TypefaceBuilderCompat r0 = androidx.compose.ui.text.font.TypefaceBuilderCompat.INSTANCE
            android.content.res.AssetManager r1 = r4.assetManager
            java.lang.String r2 = r4.path
            androidx.compose.ui.text.font.FontVariation$Settings r3 = r4.getVariationSettings()
            android.graphics.Typeface r5 = r0.createFromAssets(r1, r2, r5, r3)
            goto L1d
        L15:
            android.content.res.AssetManager r5 = r4.assetManager
            java.lang.String r0 = r4.path
            android.graphics.Typeface r5 = android.graphics.Typeface.createFromAsset(r5, r0)
        L1d:
            return r5
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.font.AndroidAssetFont
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.String r1 = r4.path
            androidx.compose.ui.text.font.AndroidAssetFont r5 = (androidx.compose.ui.text.font.AndroidAssetFont) r5
            java.lang.String r3 = r5.path
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r4.getVariationSettings()
            androidx.compose.ui.text.font.FontVariation$Settings r5 = r5.getVariationSettings()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L26
            return r2
        L26:
            return r0
    }

    public final android.content.res.AssetManager getAssetManager() {
            r1 = this;
            android.content.res.AssetManager r0 = r1.assetManager
            return r0
    }

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public java.lang.String getCacheKey() {
            r1 = this;
            java.lang.String r0 = r1.cacheKey
            return r0
    }

    public final java.lang.String getPath() {
            r1 = this;
            java.lang.String r0 = r1.path
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.path
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontVariation$Settings r1 = r2.getVariationSettings()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Font(assetManager, path="
            r0.<init>(r1)
            java.lang.String r1 = r2.path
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
