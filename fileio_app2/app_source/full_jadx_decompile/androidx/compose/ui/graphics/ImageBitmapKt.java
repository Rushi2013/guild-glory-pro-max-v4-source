package androidx.compose.ui.graphics;
/* compiled from: ImageBitmap.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\r\u001a\u00020\u000e*\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"ImageBitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "width", "", "height", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "hasAlpha", "", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ImageBitmap-x__-hDU", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "toPixelMap", "Landroidx/compose/ui/graphics/PixelMap;", "startX", "startY", "buffer", "", "bufferOffset", "stride", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImageBitmapKt {
    /* renamed from: ImageBitmap-x__-hDU  reason: not valid java name */
    public static final androidx.compose.ui.graphics.ImageBitmap m4065ImageBitmapx__hDU(int r0, int r1, int r2, boolean r3, androidx.compose.ui.graphics.colorspace.ColorSpace r4) {
            androidx.compose.ui.graphics.ImageBitmap r0 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.m3708ActualImageBitmapx__hDU(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: ImageBitmap-x__-hDU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.ImageBitmap m4066ImageBitmapx__hDU$default(int r0, int r1, int r2, boolean r3, androidx.compose.ui.graphics.colorspace.ColorSpace r4, int r5, java.lang.Object r6) {
            r6 = r5 & 4
            if (r6 == 0) goto La
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4061getArgb8888_sVssgQ()
        La:
            r6 = r5 & 8
            if (r6 == 0) goto Lf
            r3 = 1
        Lf:
            r5 = r5 & 16
            if (r5 == 0) goto L1b
            androidx.compose.ui.graphics.colorspace.ColorSpaces r4 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r4 = r4.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r4 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r4
        L1b:
            androidx.compose.ui.graphics.ImageBitmap r0 = m4065ImageBitmapx__hDU(r0, r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.graphics.PixelMap toPixelMap(androidx.compose.ui.graphics.ImageBitmap r8, int r9, int r10, int r11, int r12, int[] r13, int r14, int r15) {
            r0 = r8
            r1 = r13
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            r7 = r15
            r0.readPixels(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.graphics.PixelMap r8 = new androidx.compose.ui.graphics.PixelMap
            r1 = r8
            r2 = r13
            r3 = r11
            r4 = r12
            r5 = r14
            r6 = r15
            r1.<init>(r2, r3, r4, r5, r6)
            return r8
    }

    public static /* synthetic */ androidx.compose.ui.graphics.PixelMap toPixelMap$default(androidx.compose.ui.graphics.ImageBitmap r1, int r2, int r3, int r4, int r5, int[] r6, int r7, int r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L6
            r2 = r0
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lb
            r3 = r0
        Lb:
            r10 = r9 & 4
            if (r10 == 0) goto L13
            int r4 = r1.getWidth()
        L13:
            r10 = r9 & 8
            if (r10 == 0) goto L1b
            int r5 = r1.getHeight()
        L1b:
            r10 = r9 & 16
            if (r10 == 0) goto L23
            int r6 = r4 * r5
            int[] r6 = new int[r6]
        L23:
            r10 = r9 & 32
            if (r10 == 0) goto L28
            r7 = r0
        L28:
            r9 = r9 & 64
            if (r9 == 0) goto L2d
            r8 = r4
        L2d:
            androidx.compose.ui.graphics.PixelMap r1 = toPixelMap(r1, r2, r3, r4, r5, r6, r7, r8)
            return r1
    }
}
