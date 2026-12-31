package androidx.compose.ui.graphics;
/* compiled from: AndroidPaint.android.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\f\u0010K\u001a\u00060\u0004j\u0002`LH\u0016R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00078V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\t\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020!2\u0006\u0010\t\u001a\u00020!8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u0010\u0010%\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010/\u001a\u0004\u0018\u00010.2\b\u0010\t\u001a\u0004\u0018\u00010.@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R4\u00104\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(2\u000e\u0010\t\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010:\u001a\u0002092\u0006\u0010\t\u001a\u0002098V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b;\u0010\u0012\"\u0004\b<\u0010\u0014R*\u0010>\u001a\u00020=2\u0006\u0010\t\u001a\u00020=8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b?\u0010\u0012\"\u0004\b@\u0010\u0014R$\u0010A\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010\r\"\u0004\bC\u0010\u000fR$\u0010D\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010\r\"\u0004\bF\u0010\u000fR*\u0010H\u001a\u00020G2\u0006\u0010\t\u001a\u00020G8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bI\u0010\u0012\"\u0004\bJ\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPaint;", "Landroidx/compose/ui/graphics/Paint;", "()V", "internalPaint", "Landroid/graphics/Paint;", "(Landroid/graphics/Paint;)V", "_blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "I", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "blendMode", "getBlendMode-0nO6VwU", "()I", "setBlendMode-s9anfk8", "(I)V", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "Landroidx/compose/ui/graphics/ColorFilter;", "colorFilter", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/graphics/FilterQuality;", "filterQuality", "getFilterQuality-f-v9h1I", "setFilterQuality-vDHp3xo", "internalColorFilter", "internalShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "", "isAntiAlias", "()Z", "setAntiAlias", "(Z)V", "Landroidx/compose/ui/graphics/PathEffect;", "pathEffect", "getPathEffect", "()Landroidx/compose/ui/graphics/PathEffect;", "setPathEffect", "(Landroidx/compose/ui/graphics/PathEffect;)V", "shader", "getShader", "()Landroid/graphics/Shader;", "setShader", "(Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeCap", "getStrokeCap-KaPHkGw", "setStrokeCap-BeK7IIE", "Landroidx/compose/ui/graphics/StrokeJoin;", "strokeJoin", "getStrokeJoin-LxFBmk8", "setStrokeJoin-Ww9F2mQ", "strokeMiterLimit", "getStrokeMiterLimit", "setStrokeMiterLimit", "strokeWidth", "getStrokeWidth", "setStrokeWidth", "Landroidx/compose/ui/graphics/PaintingStyle;", "style", "getStyle-TiuSbCo", "setStyle-k9PVt8s", "asFrameworkPaint", "Landroidx/compose/ui/graphics/NativePaint;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPaint implements androidx.compose.ui.graphics.Paint {
    private int _blendMode;
    private androidx.compose.ui.graphics.ColorFilter internalColorFilter;
    private android.graphics.Paint internalPaint;
    private android.graphics.Shader internalShader;
    private androidx.compose.ui.graphics.PathEffect pathEffect;

    public AndroidPaint() {
            r1 = this;
            android.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.makeNativePaint()
            r1.<init>(r0)
            return
    }

    public AndroidPaint(android.graphics.Paint r1) {
            r0 = this;
            r0.<init>()
            r0.internalPaint = r1
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3782getSrcOver0nO6VwU()
            r0._blendMode = r1
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public android.graphics.Paint asFrameworkPaint() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public float getAlpha() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            float r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeAlpha(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getBlendMode-0nO6VwU  reason: not valid java name */
    public int mo3712getBlendMode0nO6VwU() {
            r1 = this;
            int r0 = r1._blendMode
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public long mo3713getColor0d7_KjU() {
            r2 = this;
            android.graphics.Paint r0 = r2.internalPaint
            long r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeColor(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public androidx.compose.ui.graphics.ColorFilter getColorFilter() {
            r1 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r1.internalColorFilter
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getFilterQuality-f-v9h1I  reason: not valid java name */
    public int mo3714getFilterQualityfv9h1I() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            int r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeFilterQuality(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public androidx.compose.ui.graphics.PathEffect getPathEffect() {
            r1 = this;
            androidx.compose.ui.graphics.PathEffect r0 = r1.pathEffect
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public android.graphics.Shader getShader() {
            r1 = this;
            android.graphics.Shader r0 = r1.internalShader
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getStrokeCap-KaPHkGw  reason: not valid java name */
    public int mo3715getStrokeCapKaPHkGw() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            int r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeStrokeCap(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getStrokeJoin-LxFBmk8  reason: not valid java name */
    public int mo3716getStrokeJoinLxFBmk8() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            int r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeStrokeJoin(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public float getStrokeMiterLimit() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            float r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeStrokeMiterLimit(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public float getStrokeWidth() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            float r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeStrokeWidth(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: getStyle-TiuSbCo  reason: not valid java name */
    public int mo3717getStyleTiuSbCo() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            int r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeStyle(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public boolean isAntiAlias() {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            boolean r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.getNativeAntiAlias(r0)
            return r0
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setAlpha(float r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeAlpha(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setAntiAlias(boolean r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeAntiAlias(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setBlendMode-s9anfk8  reason: not valid java name */
    public void mo3718setBlendModes9anfk8(int r2) {
            r1 = this;
            int r0 = r1._blendMode
            boolean r0 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r0, r2)
            if (r0 != 0) goto Lf
            r1._blendMode = r2
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3724setNativeBlendModeGB0RdKg(r0, r2)
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setColor-8_81llA  reason: not valid java name */
    public void mo3719setColor8_81llA(long r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3725setNativeColor4WTKRHQ(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setColorFilter(androidx.compose.ui.graphics.ColorFilter r2) {
            r1 = this;
            r1.internalColorFilter = r2
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeColorFilter(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setFilterQuality-vDHp3xo  reason: not valid java name */
    public void mo3720setFilterQualityvDHp3xo(int r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3726setNativeFilterQuality50PEsBU(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setPathEffect(androidx.compose.ui.graphics.PathEffect r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativePathEffect(r0, r2)
            r1.pathEffect = r2
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setShader(android.graphics.Shader r2) {
            r1 = this;
            r1.internalShader = r2
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeShader(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setStrokeCap-BeK7IIE  reason: not valid java name */
    public void mo3721setStrokeCapBeK7IIE(int r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3727setNativeStrokeCapCSYIeUk(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setStrokeJoin-Ww9F2mQ  reason: not valid java name */
    public void mo3722setStrokeJoinWw9F2mQ(int r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3728setNativeStrokeJoinkLtJ_vA(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setStrokeMiterLimit(float r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeStrokeMiterLimit(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    public void setStrokeWidth(float r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.setNativeStrokeWidth(r0, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Paint
    /* renamed from: setStyle-k9PVt8s  reason: not valid java name */
    public void mo3723setStylek9PVt8s(int r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.internalPaint
            androidx.compose.ui.graphics.AndroidPaint_androidKt.m3729setNativeStyle5YerkU(r0, r2)
            return
    }
}
