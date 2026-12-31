package androidx.compose.ui.graphics;
/* compiled from: AndroidPaint.android.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\u0010\u0010\u0005\u001a\u00020\u0006*\u00060\u0003j\u0002`\u0007H\u0000\u001a\u0010\u0010\b\u001a\u00020\t*\u00060\u0003j\u0002`\u0007H\u0000\u001a\u0015\u0010\n\u001a\u00020\u000b*\u00060\u0003j\u0002`\u0007H\u0000¢\u0006\u0002\u0010\f\u001a\u0015\u0010\r\u001a\u00020\u000e*\u00060\u0003j\u0002`\u0007H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u0011*\u00060\u0003j\u0002`\u0007H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u00020\u0013*\u00060\u0003j\u0002`\u0007H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0010\u0010\u0014\u001a\u00020\u0006*\u00060\u0003j\u0002`\u0007H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u0006*\u00060\u0003j\u0002`\u0007H\u0000\u001a\u0015\u0010\u0016\u001a\u00020\u0017*\u00060\u0003j\u0002`\u0007H\u0000¢\u0006\u0002\u0010\u000f\u001a\u0018\u0010\u0018\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\u001b\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\tH\u0000\u001a\"\u0010\u001c\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\"\u0010!\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u000bH\u0000ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001a\u0010$\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010%H\u0000\u001a\"\u0010&\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010 \u001a\u001a\u0010(\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010)H\u0000\u001a \u0010*\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u000e\u0010\u001a\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,H\u0000\u001a\"\u0010-\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0011H\u0000ø\u0001\u0000¢\u0006\u0004\b.\u0010 \u001a\"\u0010/\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b0\u0010 \u001a\u0018\u00101\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0006H\u0000\u001a\u0018\u00102\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0006H\u0000\u001a\"\u00103\u001a\u00020\u0019*\u00060\u0003j\u0002`\u00072\u0006\u0010\u001a\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b4\u0010 *\n\u00105\"\u00020\u00032\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Paint", "Landroidx/compose/ui/graphics/Paint;", "makeNativePaint", "Landroid/graphics/Paint;", "asComposePaint", "getNativeAlpha", "", "Landroidx/compose/ui/graphics/NativePaint;", "getNativeAntiAlias", "", "getNativeColor", "Landroidx/compose/ui/graphics/Color;", "(Landroid/graphics/Paint;)J", "getNativeFilterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "(Landroid/graphics/Paint;)I", "getNativeStrokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "getNativeStrokeJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "getNativeStrokeMiterLimit", "getNativeStrokeWidth", "getNativeStyle", "Landroidx/compose/ui/graphics/PaintingStyle;", "setNativeAlpha", "", "value", "setNativeAntiAlias", "setNativeBlendMode", "mode", "Landroidx/compose/ui/graphics/BlendMode;", "setNativeBlendMode-GB0RdKg", "(Landroid/graphics/Paint;I)V", "setNativeColor", "setNativeColor-4WTKRHQ", "(Landroid/graphics/Paint;J)V", "setNativeColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "setNativeFilterQuality", "setNativeFilterQuality-50PEsBU", "setNativePathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "setNativeShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "setNativeStrokeCap", "setNativeStrokeCap-CSYIeUk", "setNativeStrokeJoin", "setNativeStrokeJoin-kLtJ_vA", "setNativeStrokeMiterLimit", "setNativeStrokeWidth", "setNativeStyle", "setNativeStyle--5YerkU", "NativePaint", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPaint_androidKt {

    /* compiled from: AndroidPaint.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = null;

        static {
                android.graphics.Paint$Style[] r0 = android.graphics.Paint.Style.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                android.graphics.Paint$Cap[] r0 = android.graphics.Paint.Cap.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT     // Catch: java.lang.NoSuchFieldError -> L21
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L21
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L21
            L21:
                r2 = 2
                android.graphics.Paint$Cap r3 = android.graphics.Paint.Cap.ROUND     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                r3 = 3
                android.graphics.Paint$Cap r4 = android.graphics.Paint.Cap.SQUARE     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$1 = r0
                android.graphics.Paint$Join[] r0 = android.graphics.Paint.Join.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.graphics.Paint$Join r4 = android.graphics.Paint.Join.MITER     // Catch: java.lang.NoSuchFieldError -> L44
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                android.graphics.Paint$Join r1 = android.graphics.Paint.Join.BEVEL     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                android.graphics.Paint$Join r1 = android.graphics.Paint.Join.ROUND     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$2 = r0
                return
        }
    }

    public static final androidx.compose.ui.graphics.Paint Paint() {
            androidx.compose.ui.graphics.AndroidPaint r0 = new androidx.compose.ui.graphics.AndroidPaint
            r0.<init>()
            androidx.compose.ui.graphics.Paint r0 = (androidx.compose.ui.graphics.Paint) r0
            return r0
    }

    public static final androidx.compose.ui.graphics.Paint asComposePaint(android.graphics.Paint r1) {
            androidx.compose.ui.graphics.AndroidPaint r0 = new androidx.compose.ui.graphics.AndroidPaint
            r0.<init>(r1)
            androidx.compose.ui.graphics.Paint r0 = (androidx.compose.ui.graphics.Paint) r0
            return r0
    }

    public static final float getNativeAlpha(android.graphics.Paint r1) {
            int r1 = r1.getAlpha()
            float r1 = (float) r1
            r0 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 / r0
            return r1
    }

    public static final boolean getNativeAntiAlias(android.graphics.Paint r0) {
            boolean r0 = r0.isAntiAlias()
            return r0
    }

    public static final long getNativeColor(android.graphics.Paint r2) {
            int r2 = r2.getColor()
            long r0 = androidx.compose.ui.graphics.ColorKt.Color(r2)
            return r0
    }

    public static final int getNativeFilterQuality(android.graphics.Paint r0) {
            boolean r0 = r0.isFilterBitmap()
            if (r0 != 0) goto Ld
            androidx.compose.ui.graphics.FilterQuality$Companion r0 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r0 = r0.m3942getNonefv9h1I()
            goto L13
        Ld:
            androidx.compose.ui.graphics.FilterQuality$Companion r0 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r0 = r0.m3940getLowfv9h1I()
        L13:
            return r0
    }

    public static final int getNativeStrokeCap(android.graphics.Paint r1) {
            android.graphics.Paint$Cap r1 = r1.getStrokeCap()
            if (r1 != 0) goto L8
            r1 = -1
            goto L10
        L8:
            int[] r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r0[r1]
        L10:
            r0 = 1
            if (r1 == r0) goto L2e
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 3
            if (r1 == r0) goto L20
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4193getButtKaPHkGw()
            goto L34
        L20:
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4195getSquareKaPHkGw()
            goto L34
        L27:
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4194getRoundKaPHkGw()
            goto L34
        L2e:
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4193getButtKaPHkGw()
        L34:
            return r1
    }

    public static final int getNativeStrokeJoin(android.graphics.Paint r1) {
            android.graphics.Paint$Join r1 = r1.getStrokeJoin()
            if (r1 != 0) goto L8
            r1 = -1
            goto L10
        L8:
            int[] r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$2
            int r1 = r1.ordinal()
            r1 = r0[r1]
        L10:
            r0 = 1
            if (r1 == r0) goto L2e
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 3
            if (r1 == r0) goto L20
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r1 = r1.m4204getMiterLxFBmk8()
            goto L34
        L20:
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r1 = r1.m4205getRoundLxFBmk8()
            goto L34
        L27:
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r1 = r1.m4203getBevelLxFBmk8()
            goto L34
        L2e:
            androidx.compose.ui.graphics.StrokeJoin$Companion r1 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r1 = r1.m4204getMiterLxFBmk8()
        L34:
            return r1
    }

    public static final float getNativeStrokeMiterLimit(android.graphics.Paint r0) {
            float r0 = r0.getStrokeMiter()
            return r0
    }

    public static final float getNativeStrokeWidth(android.graphics.Paint r0) {
            float r0 = r0.getStrokeWidth()
            return r0
    }

    public static final int getNativeStyle(android.graphics.Paint r1) {
            android.graphics.Paint$Style r1 = r1.getStyle()
            if (r1 != 0) goto L8
            r1 = -1
            goto L10
        L8:
            int[] r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
        L10:
            r0 = 1
            if (r1 != r0) goto L1a
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4108getStrokeTiuSbCo()
            goto L20
        L1a:
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4107getFillTiuSbCo()
        L20:
            return r1
    }

    public static final android.graphics.Paint makeNativePaint() {
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 7
            r0.<init>(r1)
            return r0
    }

    public static final void setNativeAlpha(android.graphics.Paint r2, float r3) {
            r0 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r0
            double r0 = (double) r3
            double r0 = java.lang.Math.rint(r0)
            float r3 = (float) r0
            int r3 = (int) r3
            r2.setAlpha(r3)
            return
    }

    public static final void setNativeAntiAlias(android.graphics.Paint r0, boolean r1) {
            r0.setAntiAlias(r1)
            return
    }

    /* renamed from: setNativeBlendMode-GB0RdKg  reason: not valid java name */
    public static final void m3724setNativeBlendModeGB0RdKg(android.graphics.Paint r2, int r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lc
            androidx.compose.ui.graphics.WrapperVerificationHelperMethods r0 = androidx.compose.ui.graphics.WrapperVerificationHelperMethods.INSTANCE
            r0.m4243setBlendModeGB0RdKg(r2, r3)
            goto L1a
        Lc:
            android.graphics.PorterDuffXfermode r0 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r3 = androidx.compose.ui.graphics.AndroidBlendMode_androidKt.m3692toPorterDuffModes9anfk8(r3)
            r0.<init>(r3)
            android.graphics.Xfermode r0 = (android.graphics.Xfermode) r0
            r2.setXfermode(r0)
        L1a:
            return
    }

    /* renamed from: setNativeColor-4WTKRHQ  reason: not valid java name */
    public static final void m3725setNativeColor4WTKRHQ(android.graphics.Paint r0, long r1) {
            int r1 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r1)
            r0.setColor(r1)
            return
    }

    public static final void setNativeColorFilter(android.graphics.Paint r0, androidx.compose.ui.graphics.ColorFilter r1) {
            if (r1 == 0) goto L7
            android.graphics.ColorFilter r1 = androidx.compose.ui.graphics.AndroidColorFilter_androidKt.asAndroidColorFilter(r1)
            goto L8
        L7:
            r1 = 0
        L8:
            r0.setColorFilter(r1)
            return
    }

    /* renamed from: setNativeFilterQuality-50PEsBU  reason: not valid java name */
    public static final void m3726setNativeFilterQuality50PEsBU(android.graphics.Paint r1, int r2) {
            androidx.compose.ui.graphics.FilterQuality$Companion r0 = androidx.compose.ui.graphics.FilterQuality.Companion
            int r0 = r0.m3942getNonefv9h1I()
            boolean r2 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r2, r0)
            r2 = r2 ^ 1
            r1.setFilterBitmap(r2)
            return
    }

    public static final void setNativePathEffect(android.graphics.Paint r0, androidx.compose.ui.graphics.PathEffect r1) {
            androidx.compose.ui.graphics.AndroidPathEffect r1 = (androidx.compose.ui.graphics.AndroidPathEffect) r1
            if (r1 == 0) goto L9
            android.graphics.PathEffect r1 = r1.getNativePathEffect()
            goto La
        L9:
            r1 = 0
        La:
            r0.setPathEffect(r1)
            return
    }

    public static final void setNativeShader(android.graphics.Paint r0, android.graphics.Shader r1) {
            r0.setShader(r1)
            return
    }

    /* renamed from: setNativeStrokeCap-CSYIeUk  reason: not valid java name */
    public static final void m3727setNativeStrokeCapCSYIeUk(android.graphics.Paint r1, int r2) {
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4195getSquareKaPHkGw()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r0 == 0) goto Lf
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.SQUARE
            goto L2f
        Lf:
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4194getRoundKaPHkGw()
            boolean r0 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r0 == 0) goto L1e
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.ROUND
            goto L2f
        L1e:
            androidx.compose.ui.graphics.StrokeCap$Companion r0 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r0 = r0.m4193getButtKaPHkGw()
            boolean r2 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r2, r0)
            if (r2 == 0) goto L2d
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            goto L2f
        L2d:
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
        L2f:
            r1.setStrokeCap(r2)
            return
    }

    /* renamed from: setNativeStrokeJoin-kLtJ_vA  reason: not valid java name */
    public static final void m3728setNativeStrokeJoinkLtJ_vA(android.graphics.Paint r1, int r2) {
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4204getMiterLxFBmk8()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r0 == 0) goto Lf
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
            goto L2f
        Lf:
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4203getBevelLxFBmk8()
            boolean r0 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r0 == 0) goto L1e
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.BEVEL
            goto L2f
        L1e:
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r0 = r0.m4205getRoundLxFBmk8()
            boolean r2 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r2, r0)
            if (r2 == 0) goto L2d
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            goto L2f
        L2d:
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
        L2f:
            r1.setStrokeJoin(r2)
            return
    }

    public static final void setNativeStrokeMiterLimit(android.graphics.Paint r0, float r1) {
            r0.setStrokeMiter(r1)
            return
    }

    public static final void setNativeStrokeWidth(android.graphics.Paint r0, float r1) {
            r0.setStrokeWidth(r1)
            return
    }

    /* renamed from: setNativeStyle--5YerkU  reason: not valid java name */
    public static final void m3729setNativeStyle5YerkU(android.graphics.Paint r1, int r2) {
            androidx.compose.ui.graphics.PaintingStyle$Companion r0 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r0 = r0.m4108getStrokeTiuSbCo()
            boolean r2 = androidx.compose.ui.graphics.PaintingStyle.m4103equalsimpl0(r2, r0)
            if (r2 == 0) goto Lf
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            goto L11
        Lf:
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
        L11:
            r1.setStyle(r2)
            return
    }
}
