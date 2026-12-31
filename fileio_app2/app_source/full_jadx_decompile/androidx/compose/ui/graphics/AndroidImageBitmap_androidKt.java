package androidx.compose.ui.graphics;
/* compiled from: AndroidImageBitmap.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\n\u0010\r\u001a\u00020\u000e*\u00020\u0001\u001a\n\u0010\u000f\u001a\u00020\u0001*\u00020\u000e\u001a\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0006*\u00020\u0011H\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"ActualImageBitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "width", "", "height", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "hasAlpha", "", "colorSpace", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "ActualImageBitmap-x__-hDU", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "asAndroidBitmap", "Landroid/graphics/Bitmap;", "asImageBitmap", "toBitmapConfig", "Landroid/graphics/Bitmap$Config;", "toBitmapConfig-1JJdX4A", "(I)Landroid/graphics/Bitmap$Config;", "toImageConfig", "(Landroid/graphics/Bitmap$Config;)I", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidImageBitmap_androidKt {
    /* renamed from: ActualImageBitmap-x__-hDU  reason: not valid java name */
    public static final androidx.compose.ui.graphics.ImageBitmap m3708ActualImageBitmapx__hDU(int r3, int r4, int r5, boolean r6, androidx.compose.ui.graphics.colorspace.ColorSpace r7) {
            android.graphics.Bitmap$Config r0 = m3709toBitmapConfig1JJdX4A(r5)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto Lf
            android.graphics.Bitmap r3 = androidx.compose.ui.graphics.Api26Bitmap.m3747createBitmapx__hDU$ui_graphics_release(r3, r4, r5, r6, r7)
            goto L17
        Lf:
            r5 = 0
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r5, r3, r4, r0)
            r3.setHasAlpha(r6)
        L17:
            androidx.compose.ui.graphics.AndroidImageBitmap r4 = new androidx.compose.ui.graphics.AndroidImageBitmap
            r4.<init>(r3)
            androidx.compose.ui.graphics.ImageBitmap r4 = (androidx.compose.ui.graphics.ImageBitmap) r4
            return r4
    }

    public static final android.graphics.Bitmap asAndroidBitmap(androidx.compose.ui.graphics.ImageBitmap r1) {
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.AndroidImageBitmap
            if (r0 == 0) goto Lb
            androidx.compose.ui.graphics.AndroidImageBitmap r1 = (androidx.compose.ui.graphics.AndroidImageBitmap) r1
            android.graphics.Bitmap r1 = r1.getBitmap$ui_graphics_release()
            return r1
        Lb:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Bitmap"
            r1.<init>(r0)
            throw r1
    }

    public static final androidx.compose.ui.graphics.ImageBitmap asImageBitmap(android.graphics.Bitmap r1) {
            androidx.compose.ui.graphics.AndroidImageBitmap r0 = new androidx.compose.ui.graphics.AndroidImageBitmap
            r0.<init>(r1)
            androidx.compose.ui.graphics.ImageBitmap r0 = (androidx.compose.ui.graphics.ImageBitmap) r0
            return r0
    }

    /* renamed from: toBitmapConfig-1JJdX4A  reason: not valid java name */
    public static final android.graphics.Bitmap.Config m3709toBitmapConfig1JJdX4A(int r2) {
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4061getArgb8888_sVssgQ()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 == 0) goto Lf
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            goto L57
        Lf:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4060getAlpha8_sVssgQ()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 == 0) goto L1e
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ALPHA_8
            goto L57
        L1e:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4064getRgb565_sVssgQ()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 == 0) goto L2d
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGB_565
            goto L57
        L2d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L42
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4062getF16_sVssgQ()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 == 0) goto L42
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGBA_F16
            goto L57
        L42:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L55
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4063getGpu_sVssgQ()
            boolean r2 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r2 == 0) goto L55
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.HARDWARE
            goto L57
        L55:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L57:
            return r2
    }

    public static final int toImageConfig(android.graphics.Bitmap.Config r2) {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ALPHA_8
            if (r2 != r0) goto Lb
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4060getAlpha8_sVssgQ()
            goto L47
        Lb:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            if (r2 != r0) goto L16
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4064getRgb565_sVssgQ()
            goto L47
        L16:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_4444
            if (r2 != r0) goto L21
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4061getArgb8888_sVssgQ()
            goto L47
        L21:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L32
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            if (r2 != r0) goto L32
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4062getF16_sVssgQ()
            goto L47
        L32:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L41
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            if (r2 != r0) goto L41
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4063getGpu_sVssgQ()
            goto L47
        L41:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r2 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r2 = r2.m4061getArgb8888_sVssgQ()
        L47:
            return r2
    }
}
