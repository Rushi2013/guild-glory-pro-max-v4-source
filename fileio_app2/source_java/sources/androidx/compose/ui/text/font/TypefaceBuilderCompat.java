package androidx.compose.ui.text.font;
/* compiled from: AndroidPreloadedFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J$\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J$\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceBuilderCompat;", "", "()V", "createFromAssets", "Landroid/graphics/Typeface;", "assetManager", "Landroid/content/res/AssetManager;", "path", "", "context", "Landroid/content/Context;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "createFromFile", "file", "Ljava/io/File;", "createFromFileDescriptor", "fileDescriptor", "Landroid/os/ParcelFileDescriptor;", "toVariationSettings", "", "Landroid/graphics/fonts/FontVariationAxis;", "(Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)[Landroid/graphics/fonts/FontVariationAxis;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TypefaceBuilderCompat {
    public static final androidx.compose.ui.text.font.TypefaceBuilderCompat INSTANCE = null;

    static {
            androidx.compose.ui.text.font.TypefaceBuilderCompat r0 = new androidx.compose.ui.text.font.TypefaceBuilderCompat
            r0.<init>()
            androidx.compose.ui.text.font.TypefaceBuilderCompat.INSTANCE = r0
            return
    }

    private TypefaceBuilderCompat() {
            r0 = this;
            r0.<init>()
            return
    }

    private final android.graphics.fonts.FontVariationAxis[] toVariationSettings(androidx.compose.ui.text.font.FontVariation.Settings r9, android.content.Context r10) {
            r8 = this;
            if (r10 == 0) goto L7
            androidx.compose.ui.unit.Density r10 = androidx.compose.ui.unit.AndroidDensity_androidKt.Density(r10)
            goto L13
        L7:
            boolean r10 = r9.getNeedsDensity$ui_text_release()
            if (r10 != 0) goto L51
            r10 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.unit.Density r10 = androidx.compose.ui.unit.DensityKt.Density(r10, r10)
        L13:
            java.util.List r9 = r9.getSettings()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            int r1 = r9.size()
            r2 = 0
            r3 = r2
        L26:
            if (r3 >= r1) goto L44
            java.lang.Object r4 = r9.get(r3)
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            androidx.compose.ui.text.font.FontVariation$Setting r4 = (androidx.compose.ui.text.font.FontVariation.Setting) r4
            android.graphics.fonts.FontVariationAxis r6 = new android.graphics.fonts.FontVariationAxis
            java.lang.String r7 = r4.getAxisName()
            float r4 = r4.toVariationValue(r10)
            r6.<init>(r7, r4)
            r5.add(r6)
            int r3 = r3 + 1
            goto L26
        L44:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            android.graphics.fonts.FontVariationAxis[] r9 = new android.graphics.fonts.FontVariationAxis[r2]
            java.lang.Object[] r9 = r0.toArray(r9)
            android.graphics.fonts.FontVariationAxis[] r9 = (android.graphics.fonts.FontVariationAxis[]) r9
            return r9
        L51:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Required density, but not provided"
            r9.<init>(r10)
            throw r9
    }

    public final android.graphics.Typeface createFromAssets(android.content.res.AssetManager r2, java.lang.String r3, android.content.Context r4, androidx.compose.ui.text.font.FontVariation.Settings r5) {
            r1 = this;
            if (r4 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.graphics.Typeface$Builder r0 = new android.graphics.Typeface$Builder
            r0.<init>(r2, r3)
            android.graphics.fonts.FontVariationAxis[] r2 = r1.toVariationSettings(r5, r4)
            android.graphics.Typeface$Builder r2 = r0.setFontVariationSettings(r2)
            android.graphics.Typeface r2 = r2.build()
            return r2
    }

    public final android.graphics.Typeface createFromFile(java.io.File r2, android.content.Context r3, androidx.compose.ui.text.font.FontVariation.Settings r4) {
            r1 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.graphics.Typeface$Builder r0 = new android.graphics.Typeface$Builder
            r0.<init>(r2)
            android.graphics.fonts.FontVariationAxis[] r2 = r1.toVariationSettings(r4, r3)
            android.graphics.Typeface$Builder r2 = r0.setFontVariationSettings(r2)
            android.graphics.Typeface r2 = r2.build()
            return r2
    }

    public final android.graphics.Typeface createFromFileDescriptor(android.os.ParcelFileDescriptor r2, android.content.Context r3, androidx.compose.ui.text.font.FontVariation.Settings r4) {
            r1 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.graphics.Typeface$Builder r0 = new android.graphics.Typeface$Builder
            java.io.FileDescriptor r2 = r2.getFileDescriptor()
            r0.<init>(r2)
            android.graphics.fonts.FontVariationAxis[] r2 = r1.toVariationSettings(r4, r3)
            android.graphics.Typeface$Builder r2 = r0.setFontVariationSettings(r2)
            android.graphics.Typeface r2 = r2.build()
            return r2
    }
}
