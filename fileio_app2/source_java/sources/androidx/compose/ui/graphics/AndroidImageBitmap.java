package androidx.compose.ui.graphics;
/* compiled from: AndroidImageBitmap.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0016J@\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/AndroidImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getBitmap$ui_graphics_release", "()Landroid/graphics/Bitmap;", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "getColorSpace", "()Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "getConfig-_sVssgQ", "()I", "hasAlpha", "", "getHasAlpha", "()Z", "height", "", "getHeight", "width", "getWidth", "prepareToDraw", "", "readPixels", "buffer", "", "startX", "startY", "bufferOffset", "stride", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidImageBitmap implements androidx.compose.ui.graphics.ImageBitmap {
    private final android.graphics.Bitmap bitmap;

    public AndroidImageBitmap(android.graphics.Bitmap r1) {
            r0 = this;
            r0.<init>()
            r0.bitmap = r1
            return
    }

    public final android.graphics.Bitmap getBitmap$ui_graphics_release() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public androidx.compose.ui.graphics.colorspace.ColorSpace getColorSpace() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto Lf
            androidx.compose.ui.graphics.Api26Bitmap r0 = androidx.compose.ui.graphics.Api26Bitmap.INSTANCE
            android.graphics.Bitmap r0 = r2.bitmap
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.Api26Bitmap.composeColorSpace$ui_graphics_release(r0)
            goto L17
        Lf:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
        L17:
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    /* renamed from: getConfig-_sVssgQ  reason: not valid java name */
    public int mo3707getConfig_sVssgQ() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            android.graphics.Bitmap$Config r0 = r0.getConfig()
            int r0 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.toImageConfig(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public boolean getHasAlpha() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            boolean r0 = r0.hasAlpha()
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public int getHeight() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public int getWidth() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            int r0 = r0.getWidth()
            return r0
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public void prepareToDraw() {
            r1 = this;
            android.graphics.Bitmap r0 = r1.bitmap
            r0.prepareToDraw()
            return
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public void readPixels(int[] r13, int r14, int r15, int r16, int r17, int r18, int r19) {
            r12 = this;
            r0 = r12
            androidx.compose.ui.graphics.ImageBitmap r0 = (androidx.compose.ui.graphics.ImageBitmap) r0
            android.graphics.Bitmap r0 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asAndroidBitmap(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            r3 = 0
            if (r1 < r2) goto L1e
            android.graphics.Bitmap$Config r1 = r0.getConfig()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 == r2) goto L17
            goto L1e
        L17:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = r0.copy(r1, r3)
            r3 = 1
        L1e:
            r4 = r0
            r5 = r13
            r6 = r18
            r7 = r19
            r8 = r14
            r9 = r15
            r10 = r16
            r11 = r17
            r4.getPixels(r5, r6, r7, r8, r9, r10, r11)
            if (r3 == 0) goto L32
            r0.recycle()
        L32:
            return
    }
}
