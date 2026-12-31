package androidx.compose.ui.graphics;
/* compiled from: AndroidImageBitmap.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\r*\u00020\u0004H\u0001¢\u0006\u0002\b\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/Api26Bitmap;", "", "()V", "createBitmap", "Landroid/graphics/Bitmap;", "width", "", "height", "bitmapConfig", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "hasAlpha", "", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "createBitmap-x__-hDU$ui_graphics_release", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroid/graphics/Bitmap;", "composeColorSpace", "composeColorSpace$ui_graphics_release", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Api26Bitmap {
    public static final androidx.compose.ui.graphics.Api26Bitmap INSTANCE = null;

    static {
            androidx.compose.ui.graphics.Api26Bitmap r0 = new androidx.compose.ui.graphics.Api26Bitmap
            r0.<init>()
            androidx.compose.ui.graphics.Api26Bitmap.INSTANCE = r0
            return
    }

    private Api26Bitmap() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final androidx.compose.ui.graphics.colorspace.ColorSpace composeColorSpace$ui_graphics_release(android.graphics.Bitmap r0) {
            android.graphics.ColorSpace r0 = r0.getColorSpace()
            if (r0 == 0) goto Lc
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = androidx.compose.ui.graphics.AndroidColorSpace_androidKt.toComposeColorSpace(r0)
            if (r0 != 0) goto L14
        Lc:
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
        L14:
            return r0
    }

    @kotlin.jvm.JvmStatic
    /* renamed from: createBitmap-x__-hDU$ui_graphics_release  reason: not valid java name */
    public static final android.graphics.Bitmap m3747createBitmapx__hDU$ui_graphics_release(int r6, int r7, int r8, boolean r9, androidx.compose.ui.graphics.colorspace.ColorSpace r10) {
            android.graphics.Bitmap$Config r3 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.m3709toBitmapConfig1JJdX4A(r8)
            android.graphics.ColorSpace r5 = androidx.compose.ui.graphics.AndroidColorSpace_androidKt.toAndroidColorSpace(r10)
            r0 = 0
            r1 = r6
            r2 = r7
            r4 = r9
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
