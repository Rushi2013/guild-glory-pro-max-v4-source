package androidx.compose.ui.graphics;
/* compiled from: AndroidColorFilter.android.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0001j\u0002`\u0002H\u0000¢\u0006\u0002\u0010\t\u001a&\u0010\n\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a&\u0010\u0010\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\b\u0010\u0016\u001a\u00020\u0017H\u0000\u001a\b\u0010\u0018\u001a\u00020\u0017H\u0000\u001a\n\u0010\u0019\u001a\u00020\u0001*\u00020\u001a\u001a\n\u0010\u001b\u001a\u00020\u001a*\u00020\u0001*\f\b\u0000\u0010\u001c\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"actualColorMatrixColorFilter", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "colorMatrix", "Landroidx/compose/ui/graphics/ColorMatrix;", "actualColorMatrixColorFilter-jHG-Opc", "([F)Landroid/graphics/ColorFilter;", "actualColorMatrixFromFilter", "filter", "(Landroid/graphics/ColorFilter;)[F", "actualLightingColorFilter", "multiply", "Landroidx/compose/ui/graphics/Color;", "add", "actualLightingColorFilter--OWjLjI", "(JJ)Landroid/graphics/ColorFilter;", "actualTintColorFilter", "color", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "actualTintColorFilter-xETnrds", "(JI)Landroid/graphics/ColorFilter;", "supportsColorMatrixQuery", "", "supportsLightingColorFilterQuery", "asAndroidColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "asComposeColorFilter", "NativeColorFilter", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidColorFilter_androidKt {
    /* renamed from: actualColorMatrixColorFilter-jHG-Opc  reason: not valid java name */
    public static final android.graphics.ColorFilter m3704actualColorMatrixColorFilterjHGOpc(float[] r1) {
            android.graphics.ColorMatrixColorFilter r0 = new android.graphics.ColorMatrixColorFilter
            r0.<init>(r1)
            android.graphics.ColorFilter r0 = (android.graphics.ColorFilter) r0
            return r0
    }

    public static final float[] actualColorMatrixFromFilter(android.graphics.ColorFilter r1) {
            boolean r0 = r1 instanceof android.graphics.ColorMatrixColorFilter
            if (r0 == 0) goto L13
            boolean r0 = supportsColorMatrixQuery()
            if (r0 == 0) goto L13
            androidx.compose.ui.graphics.ColorMatrixFilterHelper r0 = androidx.compose.ui.graphics.ColorMatrixFilterHelper.INSTANCE
            android.graphics.ColorMatrixColorFilter r1 = (android.graphics.ColorMatrixColorFilter) r1
            float[] r1 = r0.m3920getColorMatrix8unuwjk(r1)
            return r1
        L13:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version"
            r1.<init>(r0)
            throw r1
    }

    /* renamed from: actualLightingColorFilter--OWjLjI  reason: not valid java name */
    public static final android.graphics.ColorFilter m3705actualLightingColorFilterOWjLjI(long r1, long r3) {
            android.graphics.LightingColorFilter r0 = new android.graphics.LightingColorFilter
            int r1 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r1)
            int r2 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0.<init>(r1, r2)
            android.graphics.ColorFilter r0 = (android.graphics.ColorFilter) r0
            return r0
    }

    /* renamed from: actualTintColorFilter-xETnrds  reason: not valid java name */
    public static final android.graphics.ColorFilter m3706actualTintColorFilterxETnrds(long r2, int r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lf
            androidx.compose.ui.graphics.BlendModeColorFilterHelper r0 = androidx.compose.ui.graphics.BlendModeColorFilterHelper.INSTANCE
            android.graphics.BlendModeColorFilter r2 = r0.m3786BlendModeColorFilterxETnrds(r2, r4)
            android.graphics.ColorFilter r2 = (android.graphics.ColorFilter) r2
            goto L1f
        Lf:
            android.graphics.PorterDuffColorFilter r0 = new android.graphics.PorterDuffColorFilter
            int r2 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r2)
            android.graphics.PorterDuff$Mode r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3692toPorterDuffModes9anfk8(r4)
            r0.<init>(r2, r3)
            r2 = r0
            android.graphics.ColorFilter r2 = (android.graphics.ColorFilter) r2
        L1f:
            return r2
    }

    public static final android.graphics.ColorFilter asAndroidColorFilter(androidx.compose.ui.graphics.ColorFilter r0) {
            android.graphics.ColorFilter r0 = r0.getNativeColorFilter$ui_graphics_release()
            return r0
    }

    public static final androidx.compose.ui.graphics.ColorFilter asComposeColorFilter(android.graphics.ColorFilter r8) {
            r0 = 29
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r0 > r1) goto L15
            boolean r0 = r8 instanceof android.graphics.BlendModeColorFilter
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.BlendModeColorFilterHelper r0 = androidx.compose.ui.graphics.BlendModeColorFilterHelper.INSTANCE
            android.graphics.BlendModeColorFilter r8 = (android.graphics.BlendModeColorFilter) r8
            androidx.compose.ui.graphics.BlendModeColorFilter r8 = r0.createBlendModeColorFilter(r8)
            androidx.compose.ui.graphics.ColorFilter r8 = (androidx.compose.ui.graphics.ColorFilter) r8
            goto L58
        L15:
            boolean r0 = r8 instanceof android.graphics.LightingColorFilter
            if (r0 == 0) goto L3e
            boolean r0 = supportsLightingColorFilterQuery()
            if (r0 == 0) goto L3e
            androidx.compose.ui.graphics.LightingColorFilter r0 = new androidx.compose.ui.graphics.LightingColorFilter
            r1 = r8
            android.graphics.LightingColorFilter r1 = (android.graphics.LightingColorFilter) r1
            int r2 = r1.getColorMultiply()
            long r2 = androidx.compose.ui.graphics.ColorKt.Color(r2)
            int r1 = r1.getColorAdd()
            long r4 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            r7 = 0
            r1 = r0
            r6 = r8
            r1.<init>(r2, r4, r6, r7)
            r8 = r0
            androidx.compose.ui.graphics.ColorFilter r8 = (androidx.compose.ui.graphics.ColorFilter) r8
            goto L58
        L3e:
            boolean r0 = r8 instanceof android.graphics.ColorMatrixColorFilter
            if (r0 == 0) goto L52
            boolean r0 = supportsColorMatrixQuery()
            if (r0 == 0) goto L52
            androidx.compose.ui.graphics.ColorMatrixColorFilter r0 = new androidx.compose.ui.graphics.ColorMatrixColorFilter
            r1 = 0
            r0.<init>(r1, r8, r1)
            r8 = r0
            androidx.compose.ui.graphics.ColorFilter r8 = (androidx.compose.ui.graphics.ColorFilter) r8
            goto L58
        L52:
            androidx.compose.ui.graphics.ColorFilter r0 = new androidx.compose.ui.graphics.ColorFilter
            r0.<init>(r8)
            r8 = r0
        L58:
            return r8
    }

    public static final boolean supportsColorMatrixQuery() {
            r0 = 26
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r0 > r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public static final boolean supportsLightingColorFilterQuery() {
            r0 = 26
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r0 > r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }
}
