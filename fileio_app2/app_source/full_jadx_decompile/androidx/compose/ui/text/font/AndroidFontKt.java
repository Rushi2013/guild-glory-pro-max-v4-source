package androidx.compose.ui.text.font;
/* compiled from: AndroidFont.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000e\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\b\u0010\u0015\u001a\u00020\u0016H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Font", "Landroidx/compose/ui/text/font/Font;", "fileDescriptor", "Landroid/os/ParcelFileDescriptor;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Font-Ej4NQ78", "(Landroid/os/ParcelFileDescriptor;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/Font;", "file", "Ljava/io/File;", "(Ljava/io/File;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/Font;", "path", "", "assetManager", "Landroid/content/res/AssetManager;", "Font-MuC2MFs", "(Ljava/lang/String;Landroid/content/res/AssetManager;Landroidx/compose/ui/text/font/FontWeight;ILandroidx/compose/ui/text/font/FontVariation$Settings;)Landroidx/compose/ui/text/font/Font;", "generateAndroidFontKtForApiCompatibility", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontKt {
    /* renamed from: Font-Ej4NQ78  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5842FontEj4NQ78(android.os.ParcelFileDescriptor r7, androidx.compose.ui.text.font.FontWeight r8, int r9, androidx.compose.ui.text.font.FontVariation.Settings r10) {
            androidx.compose.ui.text.font.AndroidFileDescriptorFont r6 = new androidx.compose.ui.text.font.AndroidFileDescriptorFont
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            return r6
    }

    /* renamed from: Font-Ej4NQ78  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5843FontEj4NQ78(java.io.File r7, androidx.compose.ui.text.font.FontWeight r8, int r9, androidx.compose.ui.text.font.FontVariation.Settings r10) {
            androidx.compose.ui.text.font.AndroidFileFont r6 = new androidx.compose.ui.text.font.AndroidFileFont
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.text.font.Font r6 = (androidx.compose.ui.text.font.Font) r6
            return r6
    }

    /* renamed from: Font-Ej4NQ78$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5844FontEj4NQ78$default(android.os.ParcelFileDescriptor r0, androidx.compose.ui.text.font.FontWeight r1, int r2, androidx.compose.ui.text.font.FontVariation.Settings r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        La:
            r5 = r4 & 4
            if (r5 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L14:
            r4 = r4 & 8
            if (r4 == 0) goto L21
            androidx.compose.ui.text.font.FontVariation r3 = androidx.compose.ui.text.font.FontVariation.INSTANCE
            r4 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r4 = new androidx.compose.ui.text.font.FontVariation.Setting[r4]
            androidx.compose.ui.text.font.FontVariation$Settings r3 = r3.m5916Settings6EWAqTQ(r1, r2, r4)
        L21:
            androidx.compose.ui.text.font.Font r0 = m5842FontEj4NQ78(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: Font-Ej4NQ78$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5845FontEj4NQ78$default(java.io.File r0, androidx.compose.ui.text.font.FontWeight r1, int r2, androidx.compose.ui.text.font.FontVariation.Settings r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        La:
            r5 = r4 & 4
            if (r5 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L14:
            r4 = r4 & 8
            if (r4 == 0) goto L21
            androidx.compose.ui.text.font.FontVariation r3 = androidx.compose.ui.text.font.FontVariation.INSTANCE
            r4 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r4 = new androidx.compose.ui.text.font.FontVariation.Setting[r4]
            androidx.compose.ui.text.font.FontVariation$Settings r3 = r3.m5916Settings6EWAqTQ(r1, r2, r4)
        L21:
            androidx.compose.ui.text.font.Font r0 = m5843FontEj4NQ78(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: Font-MuC2MFs  reason: not valid java name */
    public static final androidx.compose.ui.text.font.Font m5846FontMuC2MFs(java.lang.String r8, android.content.res.AssetManager r9, androidx.compose.ui.text.font.FontWeight r10, int r11, androidx.compose.ui.text.font.FontVariation.Settings r12) {
            androidx.compose.ui.text.font.AndroidAssetFont r7 = new androidx.compose.ui.text.font.AndroidAssetFont
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.text.font.Font r7 = (androidx.compose.ui.text.font.Font) r7
            return r7
    }

    /* renamed from: Font-MuC2MFs$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.font.Font m5847FontMuC2MFs$default(java.lang.String r0, android.content.res.AssetManager r1, androidx.compose.ui.text.font.FontWeight r2, int r3, androidx.compose.ui.text.font.FontVariation.Settings r4, int r5, java.lang.Object r6) {
            r6 = r5 & 4
            if (r6 == 0) goto La
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r2 = r2.getNormal()
        La:
            r6 = r5 & 8
            if (r6 == 0) goto L14
            androidx.compose.ui.text.font.FontStyle$Companion r3 = androidx.compose.ui.text.font.FontStyle.Companion
            int r3 = r3.m5901getNormal_LCdwA()
        L14:
            r5 = r5 & 16
            if (r5 == 0) goto L21
            androidx.compose.ui.text.font.FontVariation r4 = androidx.compose.ui.text.font.FontVariation.INSTANCE
            r5 = 0
            androidx.compose.ui.text.font.FontVariation$Setting[] r5 = new androidx.compose.ui.text.font.FontVariation.Setting[r5]
            androidx.compose.ui.text.font.FontVariation$Settings r4 = r4.m5916Settings6EWAqTQ(r2, r3, r5)
        L21:
            androidx.compose.ui.text.font.Font r0 = m5846FontMuC2MFs(r0, r1, r2, r3, r4)
            return r0
    }

    private static final void generateAndroidFontKtForApiCompatibility() {
            return
    }
}
