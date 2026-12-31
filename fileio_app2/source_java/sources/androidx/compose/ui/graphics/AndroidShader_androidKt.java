package androidx.compose.ui.graphics;
/* compiled from: AndroidShader.android.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a.\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aL\u0010\n\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aL\u0010\u0016\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a<\u0010\u001b\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0017\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0016\u0010\u001e\u001a\u00020\u001f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001\u001a\u001e\u0010 \u001a\u00020!2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\"\u001a\u00020\u001fH\u0001\u001a0\u0010#\u001a\u0004\u0018\u00010$2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\"\u001a\u00020\u001fH\u0001\u001a&\u0010&\u001a\u00020'2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fH\u0002*\n\u0010(\"\u00020\u00012\u00020\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"ActualImageShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "tileModeX", "Landroidx/compose/ui/graphics/TileMode;", "tileModeY", "ActualImageShader-F49vj9s", "(Landroidx/compose/ui/graphics/ImageBitmap;II)Landroid/graphics/Shader;", "ActualLinearGradientShader", "from", "Landroidx/compose/ui/geometry/Offset;", "to", "colors", "", "Landroidx/compose/ui/graphics/Color;", "colorStops", "", "tileMode", "ActualLinearGradientShader-VjE6UOU", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "ActualRadialGradientShader", "center", "radius", "ActualRadialGradientShader-8uybcMk", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "ActualSweepGradientShader", "ActualSweepGradientShader-9KIMszo", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "countTransparentColors", "", "makeTransparentColors", "", "numTransparentColors", "makeTransparentStops", "", "stops", "validateColorStops", "", "Shader", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidShader_androidKt {
    /* renamed from: ActualImageShader-F49vj9s  reason: not valid java name */
    public static final android.graphics.Shader m3740ActualImageShaderF49vj9s(androidx.compose.ui.graphics.ImageBitmap r1, int r2, int r3) {
            android.graphics.BitmapShader r0 = new android.graphics.BitmapShader
            android.graphics.Bitmap r1 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asAndroidBitmap(r1)
            android.graphics.Shader$TileMode r2 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r2)
            android.graphics.Shader$TileMode r3 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r3)
            r0.<init>(r1, r2, r3)
            android.graphics.Shader r0 = (android.graphics.Shader) r0
            return r0
    }

    /* renamed from: ActualLinearGradientShader-VjE6UOU  reason: not valid java name */
    public static final android.graphics.Shader m3741ActualLinearGradientShaderVjE6UOU(long r11, long r13, java.util.List<androidx.compose.ui.graphics.Color> r15, java.util.List<java.lang.Float> r16, int r17) {
            r0 = r15
            validateColorStops(r15, r16)
            int r1 = countTransparentColors(r15)
            android.graphics.LinearGradient r10 = new android.graphics.LinearGradient
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r13)
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r13)
            int[] r7 = makeTransparentColors(r15, r1)
            r2 = r16
            float[] r8 = makeTransparentStops(r2, r15, r1)
            android.graphics.Shader$TileMode r9 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r17)
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            android.graphics.Shader r10 = (android.graphics.Shader) r10
            return r10
    }

    /* renamed from: ActualRadialGradientShader-8uybcMk  reason: not valid java name */
    public static final android.graphics.Shader m3742ActualRadialGradientShader8uybcMk(long r9, float r11, java.util.List<androidx.compose.ui.graphics.Color> r12, java.util.List<java.lang.Float> r13, int r14) {
            validateColorStops(r12, r13)
            int r0 = countTransparentColors(r12)
            android.graphics.RadialGradient r8 = new android.graphics.RadialGradient
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r9)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
            int[] r5 = makeTransparentColors(r12, r0)
            float[] r6 = makeTransparentStops(r13, r12, r0)
            android.graphics.Shader$TileMode r7 = androidx.compose.ui.graphics.AndroidTileMode_androidKt.m3745toAndroidTileMode0vamqd0(r14)
            r1 = r8
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            android.graphics.Shader r8 = (android.graphics.Shader) r8
            return r8
    }

    /* renamed from: ActualSweepGradientShader-9KIMszo  reason: not valid java name */
    public static final android.graphics.Shader m3743ActualSweepGradientShader9KIMszo(long r3, java.util.List<androidx.compose.ui.graphics.Color> r5, java.util.List<java.lang.Float> r6) {
            validateColorStops(r5, r6)
            int r0 = countTransparentColors(r5)
            android.graphics.SweepGradient r1 = new android.graphics.SweepGradient
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int[] r4 = makeTransparentColors(r5, r0)
            float[] r5 = makeTransparentStops(r6, r5, r0)
            r1.<init>(r2, r3, r4, r5)
            android.graphics.Shader r1 = (android.graphics.Shader) r1
            return r1
    }

    public static final int countTransparentColors(java.util.List<androidx.compose.ui.graphics.Color> r5) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 0
            if (r0 < r1) goto L8
            return r2
        L8:
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r5)
            r1 = 1
        Ld:
            if (r1 >= r0) goto L27
            java.lang.Object r3 = r5.get(r1)
            androidx.compose.ui.graphics.Color r3 = (androidx.compose.ui.graphics.Color) r3
            long r3 = r3.m3850unboximpl()
            float r3 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r3)
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L24
            int r2 = r2 + 1
        L24:
            int r1 = r1 + 1
            goto Ld
        L27:
            return r2
    }

    public static final int[] makeTransparentColors(java.util.List<androidx.compose.ui.graphics.Color> r14, int r15) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 0
            if (r0 < r1) goto L23
            int r15 = r14.size()
            int[] r0 = new int[r15]
        Ld:
            if (r2 >= r15) goto L22
            java.lang.Object r1 = r14.get(r2)
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r3 = r1.m3850unboximpl()
            int r1 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r0[r2] = r1
            int r2 = r2 + 1
            goto Ld
        L22:
            return r0
        L23:
            int r0 = r14.size()
            int r0 = r0 + r15
            int[] r15 = new int[r0]
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r14)
            int r1 = r14.size()
            r3 = r2
        L33:
            if (r2 >= r1) goto Ld5
            java.lang.Object r4 = r14.get(r2)
            androidx.compose.ui.graphics.Color r4 = (androidx.compose.ui.graphics.Color) r4
            long r4 = r4.m3850unboximpl()
            float r6 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r4)
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto Lc8
            if (r2 != 0) goto L6a
            int r4 = r3 + 1
            r5 = 1
            java.lang.Object r5 = r14.get(r5)
            androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
            long r6 = r5.m3850unboximpl()
            r12 = 14
            r13 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r6, r8, r9, r10, r11, r12, r13)
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r15[r3] = r5
        L68:
            r3 = r4
            goto Ld1
        L6a:
            if (r2 != r0) goto L8c
            int r4 = r3 + 1
            int r5 = r2 + (-1)
            java.lang.Object r5 = r14.get(r5)
            androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
            long r6 = r5.m3850unboximpl()
            r12 = 14
            r13 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r6, r8, r9, r10, r11, r12, r13)
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r15[r3] = r5
            goto L68
        L8c:
            int r4 = r2 + (-1)
            java.lang.Object r4 = r14.get(r4)
            androidx.compose.ui.graphics.Color r4 = (androidx.compose.ui.graphics.Color) r4
            long r5 = r4.m3850unboximpl()
            int r4 = r3 + 1
            r11 = 14
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r5, r7, r8, r9, r10, r11, r12)
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r15[r3] = r5
            int r5 = r2 + 1
            java.lang.Object r5 = r14.get(r5)
            androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
            long r6 = r5.m3850unboximpl()
            int r3 = r3 + 2
            r12 = 14
            r13 = 0
            r11 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r6, r8, r9, r10, r11, r12, r13)
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)
            r15[r4] = r5
            goto Ld1
        Lc8:
            int r6 = r3 + 1
            int r4 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r4)
            r15[r3] = r4
            r3 = r6
        Ld1:
            int r2 = r2 + 1
            goto L33
        Ld5:
            return r15
    }

    public static final float[] makeTransparentStops(java.util.List<java.lang.Float> r8, java.util.List<androidx.compose.ui.graphics.Color> r9, int r10) {
            if (r10 != 0) goto Ld
            if (r8 == 0) goto Lb
            java.util.Collection r8 = (java.util.Collection) r8
            float[] r8 = kotlin.collections.CollectionsKt.toFloatArray(r8)
            goto Lc
        Lb:
            r8 = 0
        Lc:
            return r8
        Ld:
            int r0 = r9.size()
            int r0 = r0 + r10
            float[] r10 = new float[r0]
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L23
            java.lang.Object r2 = r8.get(r1)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            goto L24
        L23:
            r2 = r0
        L24:
            r10[r1] = r2
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            r2 = 1
            r3 = r2
        L2c:
            if (r2 >= r1) goto L61
            java.lang.Object r4 = r9.get(r2)
            androidx.compose.ui.graphics.Color r4 = (androidx.compose.ui.graphics.Color) r4
            long r4 = r4.m3850unboximpl()
            if (r8 == 0) goto L45
            java.lang.Object r6 = r8.get(r2)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            goto L4c
        L45:
            float r6 = (float) r2
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            float r7 = (float) r7
            float r6 = r6 / r7
        L4c:
            int r7 = r3 + 1
            r10[r3] = r6
            float r4 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r4)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L5d
            int r3 = r3 + 2
            r10[r7] = r6
            goto L5e
        L5d:
            r3 = r7
        L5e:
            int r2 = r2 + 1
            goto L2c
        L61:
            if (r8 == 0) goto L72
            int r9 = kotlin.collections.CollectionsKt.getLastIndex(r9)
            java.lang.Object r8 = r8.get(r9)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            goto L74
        L72:
            r8 = 1065353216(0x3f800000, float:1.0)
        L74:
            r10[r3] = r8
            return r10
    }

    private static final void validateColorStops(java.util.List<androidx.compose.ui.graphics.Color> r0, java.util.List<java.lang.Float> r1) {
            if (r1 != 0) goto L12
            int r0 = r0.size()
            r1 = 2
            if (r0 < r1) goto La
            goto L1c
        La:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "colors must have length of at least 2 if colorStops is omitted."
            r0.<init>(r1)
            throw r0
        L12:
            int r0 = r0.size()
            int r1 = r1.size()
            if (r0 != r1) goto L1d
        L1c:
            return
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "colors and colorStops arguments must have equal length."
            r0.<init>(r1)
            throw r0
    }
}
