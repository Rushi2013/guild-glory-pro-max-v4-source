package androidx.compose.ui.graphics;
/* compiled from: Shader.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\u001a0\u0010\u0000\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aN\u0010\n\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aN\u0010\u0016\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a<\u0010\u001b\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0017\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"ImageShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "tileModeX", "Landroidx/compose/ui/graphics/TileMode;", "tileModeY", "ImageShader-F49vj9s", "(Landroidx/compose/ui/graphics/ImageBitmap;II)Landroid/graphics/Shader;", "LinearGradientShader", "from", "Landroidx/compose/ui/geometry/Offset;", "to", "colors", "", "Landroidx/compose/ui/graphics/Color;", "colorStops", "", "tileMode", "LinearGradientShader-VjE6UOU", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "RadialGradientShader", "center", "radius", "RadialGradientShader-8uybcMk", "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "SweepGradientShader", "SweepGradientShader-9KIMszo", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShaderKt {
    /* renamed from: ImageShader-F49vj9s  reason: not valid java name */
    public static final android.graphics.Shader m4153ImageShaderF49vj9s(androidx.compose.ui.graphics.ImageBitmap r0, int r1, int r2) {
            android.graphics.Shader r0 = androidx.compose.ui.graphics.AndroidShader_androidKt.m3740ActualImageShaderF49vj9s(r0, r1, r2)
            return r0
    }

    /* renamed from: ImageShader-F49vj9s$default  reason: not valid java name */
    public static /* synthetic */ android.graphics.Shader m4154ImageShaderF49vj9s$default(androidx.compose.ui.graphics.ImageBitmap r0, int r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 2
            if (r4 == 0) goto La
            androidx.compose.ui.graphics.TileMode$Companion r1 = androidx.compose.ui.graphics.TileMode.Companion
            int r1 = r1.m4213getClamp3opZhB0()
        La:
            r3 = r3 & 4
            if (r3 == 0) goto L14
            androidx.compose.ui.graphics.TileMode$Companion r2 = androidx.compose.ui.graphics.TileMode.Companion
            int r2 = r2.m4213getClamp3opZhB0()
        L14:
            android.graphics.Shader r0 = m4153ImageShaderF49vj9s(r0, r1, r2)
            return r0
    }

    /* renamed from: LinearGradientShader-VjE6UOU  reason: not valid java name */
    public static final android.graphics.Shader m4155LinearGradientShaderVjE6UOU(long r0, long r2, java.util.List<androidx.compose.ui.graphics.Color> r4, java.util.List<java.lang.Float> r5, int r6) {
            android.graphics.Shader r0 = androidx.compose.ui.graphics.AndroidShader_androidKt.m3741ActualLinearGradientShaderVjE6UOU(r0, r2, r4, r5, r6)
            return r0
    }

    /* renamed from: LinearGradientShader-VjE6UOU$default  reason: not valid java name */
    public static /* synthetic */ android.graphics.Shader m4156LinearGradientShaderVjE6UOU$default(long r7, long r9, java.util.List r11, java.util.List r12, int r13, int r14, java.lang.Object r15) {
            r15 = r14 & 8
            if (r15 == 0) goto L5
            r12 = 0
        L5:
            r5 = r12
            r12 = r14 & 16
            if (r12 == 0) goto L10
            androidx.compose.ui.graphics.TileMode$Companion r12 = androidx.compose.ui.graphics.TileMode.Companion
            int r13 = r12.m4213getClamp3opZhB0()
        L10:
            r6 = r13
            r0 = r7
            r2 = r9
            r4 = r11
            android.graphics.Shader r7 = m4155LinearGradientShaderVjE6UOU(r0, r2, r4, r5, r6)
            return r7
    }

    /* renamed from: RadialGradientShader-8uybcMk  reason: not valid java name */
    public static final android.graphics.Shader m4157RadialGradientShader8uybcMk(long r0, float r2, java.util.List<androidx.compose.ui.graphics.Color> r3, java.util.List<java.lang.Float> r4, int r5) {
            android.graphics.Shader r0 = androidx.compose.ui.graphics.AndroidShader_androidKt.m3742ActualRadialGradientShader8uybcMk(r0, r2, r3, r4, r5)
            return r0
    }

    /* renamed from: RadialGradientShader-8uybcMk$default  reason: not valid java name */
    public static /* synthetic */ android.graphics.Shader m4158RadialGradientShader8uybcMk$default(long r6, float r8, java.util.List r9, java.util.List r10, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 8
            if (r13 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto L10
            androidx.compose.ui.graphics.TileMode$Companion r10 = androidx.compose.ui.graphics.TileMode.Companion
            int r11 = r10.m4213getClamp3opZhB0()
        L10:
            r5 = r11
            r0 = r6
            r2 = r8
            r3 = r9
            android.graphics.Shader r6 = m4157RadialGradientShader8uybcMk(r0, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: SweepGradientShader-9KIMszo  reason: not valid java name */
    public static final android.graphics.Shader m4159SweepGradientShader9KIMszo(long r0, java.util.List<androidx.compose.ui.graphics.Color> r2, java.util.List<java.lang.Float> r3) {
            android.graphics.Shader r0 = androidx.compose.ui.graphics.AndroidShader_androidKt.m3743ActualSweepGradientShader9KIMszo(r0, r2, r3)
            return r0
    }

    /* renamed from: SweepGradientShader-9KIMszo$default  reason: not valid java name */
    public static /* synthetic */ android.graphics.Shader m4160SweepGradientShader9KIMszo$default(long r0, java.util.List r2, java.util.List r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            android.graphics.Shader r0 = m4159SweepGradientShader9KIMszo(r0, r2, r3)
            return r0
    }
}
