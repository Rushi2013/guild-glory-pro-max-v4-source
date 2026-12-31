package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerScope.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010k\u001a\u00020lJ\r\u0010m\u001a\u00020lH\u0000¢\u0006\u0002\bnR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0014@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R,\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u001a@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0014\u0010#\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0007R\u001a\u0010%\u001a\u00020&X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u000202X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR(\u00107\u001a\u0004\u0018\u0001062\b\u00105\u001a\u0004\u0018\u000106@AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010=\u001a\u0004\u0018\u00010<2\b\u0010\u0003\u001a\u0004\u0018\u00010<@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010B\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR$\u0010E\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\tR$\u0010H\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\tR$\u0010K\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0007\"\u0004\bM\u0010\tR$\u0010N\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010\tR$\u0010Q\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\tR$\u0010U\u001a\u00020T2\u0006\u0010\u0003\u001a\u00020T@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010Z\u001a\u00020[X\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\\\u0010\r\"\u0004\b]\u0010\u000fR,\u0010^\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b_\u0010\r\"\u0004\b`\u0010\u000fR,\u0010b\u001a\u00020a2\u0006\u0010\u0003\u001a\u00020a@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\bc\u0010\r\"\u0004\bd\u0010\u000fR$\u0010e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR$\u0010h\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006o"}, d2 = {"Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "()V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "J", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clip", "getClip", "()Z", "setClip", "(Z)V", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "()I", "setCompositingStrategy-aDBOjCE", "(I)V", "I", "density", "getDensity", "fontScale", "getFontScale", "graphicsDensity", "Landroidx/compose/ui/unit/Density;", "getGraphicsDensity$ui_release", "()Landroidx/compose/ui/unit/Density;", "setGraphicsDensity$ui_release", "(Landroidx/compose/ui/unit/Density;)V", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection$ui_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection$ui_release", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "mutatedFields", "", "getMutatedFields$ui_release", "setMutatedFields$ui_release", "<set-?>", "Landroidx/compose/ui/graphics/Outline;", "outline", "getOutline$ui_release", "()Landroidx/compose/ui/graphics/Outline;", "setOutline$ui_release", "(Landroidx/compose/ui/graphics/Outline;)V", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "Landroidx/compose/ui/graphics/Shape;", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "setSize-uvyYCjk", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "Landroidx/compose/ui/graphics/TransformOrigin;", "transformOrigin", "getTransformOrigin-SzJe1aQ", "setTransformOrigin-__ExYCQ", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "reset", "", "updateOutline", "updateOutline$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReusableGraphicsLayerScope implements androidx.compose.ui.graphics.GraphicsLayerScope {
    public static final int $stable = 0;
    private float alpha;
    private long ambientShadowColor;
    private float cameraDistance;
    private boolean clip;
    private int compositingStrategy;
    private androidx.compose.ui.unit.Density graphicsDensity;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private int mutatedFields;
    private androidx.compose.ui.graphics.Outline outline;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private float shadowElevation;
    private androidx.compose.ui.graphics.Shape shape;
    private long size;
    private long spotShadowColor;
    private long transformOrigin;
    private float translationX;
    private float translationY;

    static {
            return
    }

    public ReusableGraphicsLayerScope() {
            r4 = this;
            r4.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.scaleX = r0
            r4.scaleY = r0
            r4.alpha = r0
            long r1 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            r4.ambientShadowColor = r1
            long r1 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            r4.spotShadowColor = r1
            r1 = 1090519040(0x41000000, float:8.0)
            r4.cameraDistance = r1
            androidx.compose.ui.graphics.TransformOrigin$Companion r1 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r1 = r1.m4231getCenterSzJe1aQ()
            r4.transformOrigin = r1
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r4.shape = r1
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3929getAutoNrFUSI()
            r4.compositingStrategy = r1
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3676getUnspecifiedNHjbRc()
            r4.size = r1
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.unit.DensityKt.Density$default(r0, r3, r1, r2)
            r4.graphicsDensity = r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r4.layoutDirection = r0
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: getAmbientShadowColor-0d7_KjU */
    public long mo4025getAmbientShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.ambientShadowColor
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getCameraDistance() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public boolean getClip() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: getCompositingStrategy--NrFUSI */
    public int mo4026getCompositingStrategyNrFUSI() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.graphicsDensity
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.graphicsDensity
            float r0 = r0.getFontScale()
            return r0
    }

    public final androidx.compose.ui.unit.Density getGraphicsDensity$ui_release() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.graphicsDensity
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection$ui_release() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }

    public final int getMutatedFields$ui_release() {
            r1 = this;
            int r0 = r1.mutatedFields
            return r0
    }

    public final androidx.compose.ui.graphics.Outline getOutline$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.Outline r0 = r1.outline
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getRotationX() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getRotationY() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getRotationZ() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getScaleY() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getShadowElevation() {
            r1 = this;
            float r0 = r1.shadowElevation
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: getSize-NH-jbRc */
    public long mo4027getSizeNHjbRc() {
            r2 = this;
            long r0 = r2.size
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: getSpotShadowColor-0d7_KjU */
    public long mo4028getSpotShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.spotShadowColor
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: getTransformOrigin-SzJe1aQ */
    public long mo4029getTransformOriginSzJe1aQ() {
            r2 = this;
            long r0 = r2.transformOrigin
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getTranslationX() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public float getTranslationY() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final void reset() {
            r4 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.setScaleX(r0)
            r4.setScaleY(r0)
            r4.setAlpha(r0)
            r0 = 0
            r4.setTranslationX(r0)
            r4.setTranslationY(r0)
            r4.setShadowElevation(r0)
            long r1 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            r4.mo4030setAmbientShadowColor8_81llA(r1)
            long r1 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            r4.mo4032setSpotShadowColor8_81llA(r1)
            r4.setRotationX(r0)
            r4.setRotationY(r0)
            r4.setRotationZ(r0)
            r0 = 1090519040(0x41000000, float:8.0)
            r4.setCameraDistance(r0)
            androidx.compose.ui.graphics.TransformOrigin$Companion r0 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r0 = r0.m4231getCenterSzJe1aQ()
            r4.mo4033setTransformOrigin__ExYCQ(r0)
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            r4.setShape(r0)
            r0 = 0
            r4.setClip(r0)
            r1 = 0
            r4.setRenderEffect(r1)
            androidx.compose.ui.graphics.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r2 = r2.m3929getAutoNrFUSI()
            r4.mo4031setCompositingStrategyaDBOjCE(r2)
            androidx.compose.ui.geometry.Size$Companion r2 = androidx.compose.ui.geometry.Size.Companion
            long r2 = r2.m3676getUnspecifiedNHjbRc()
            r4.m4152setSizeuvyYCjk(r2)
            r4.outline = r1
            r4.mutatedFields = r0
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setAlpha(float r2) {
            r1 = this;
            float r0 = r1.alpha
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 4
            r1.mutatedFields = r0
            r1.alpha = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: setAmbientShadowColor-8_81llA */
    public void mo4030setAmbientShadowColor8_81llA(long r3) {
            r2 = this;
            long r0 = r2.ambientShadowColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.mutatedFields
            r0 = r0 | 64
            r2.mutatedFields = r0
            r2.ambientShadowColor = r3
        L10:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setCameraDistance(float r2) {
            r1 = this;
            float r0 = r1.cameraDistance
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 2048(0x800, float:2.87E-42)
            r1.mutatedFields = r0
            r1.cameraDistance = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setClip(boolean r2) {
            r1 = this;
            boolean r0 = r1.clip
            if (r0 == r2) goto Lc
            int r0 = r1.mutatedFields
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r1.mutatedFields = r0
            r1.clip = r2
        Lc:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: setCompositingStrategy-aDBOjCE */
    public void mo4031setCompositingStrategyaDBOjCE(int r3) {
            r2 = this;
            int r0 = r2.compositingStrategy
            boolean r0 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r0, r3)
            if (r0 != 0) goto L12
            int r0 = r2.mutatedFields
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r1
            r2.mutatedFields = r0
            r2.compositingStrategy = r3
        L12:
            return
    }

    public final void setGraphicsDensity$ui_release(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            r0.graphicsDensity = r1
            return
    }

    public final void setLayoutDirection$ui_release(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r0.layoutDirection = r1
            return
    }

    public final void setMutatedFields$ui_release(int r1) {
            r0 = this;
            r0.mutatedFields = r1
            return
    }

    public final void setOutline$ui_release(androidx.compose.ui.graphics.Outline r1) {
            r0 = this;
            r0.outline = r1
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r3) {
            r2 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r2.renderEffect
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L11
            int r0 = r2.mutatedFields
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 | r1
            r2.mutatedFields = r0
            r2.renderEffect = r3
        L11:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setRotationX(float r2) {
            r1 = this;
            float r0 = r1.rotationX
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 256(0x100, float:3.59E-43)
            r1.mutatedFields = r0
            r1.rotationX = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setRotationY(float r2) {
            r1 = this;
            float r0 = r1.rotationY
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 512(0x200, float:7.17E-43)
            r1.mutatedFields = r0
            r1.rotationY = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setRotationZ(float r2) {
            r1 = this;
            float r0 = r1.rotationZ
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 1024(0x400, float:1.435E-42)
            r1.mutatedFields = r0
            r1.rotationZ = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setScaleX(float r2) {
            r1 = this;
            float r0 = r1.scaleX
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 1
            r1.mutatedFields = r0
            r1.scaleX = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setScaleY(float r2) {
            r1 = this;
            float r0 = r1.scaleY
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 2
            r1.mutatedFields = r0
            r1.scaleY = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setShadowElevation(float r2) {
            r1 = this;
            float r0 = r1.shadowElevation
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 32
            r1.mutatedFields = r0
            r1.shadowElevation = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setShape(androidx.compose.ui.graphics.Shape r2) {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L10
            int r0 = r1.mutatedFields
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r1.mutatedFields = r0
            r1.shape = r2
        L10:
            return
    }

    /* renamed from: setSize-uvyYCjk  reason: not valid java name */
    public void m4152setSizeuvyYCjk(long r1) {
            r0 = this;
            r0.size = r1
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: setSpotShadowColor-8_81llA */
    public void mo4032setSpotShadowColor8_81llA(long r3) {
            r2 = this;
            long r0 = r2.spotShadowColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.mutatedFields
            r0 = r0 | 128(0x80, float:1.8E-43)
            r2.mutatedFields = r0
            r2.spotShadowColor = r3
        L10:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* renamed from: setTransformOrigin-__ExYCQ */
    public void mo4033setTransformOrigin__ExYCQ(long r3) {
            r2 = this;
            long r0 = r2.transformOrigin
            boolean r0 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r0, r3)
            if (r0 != 0) goto L10
            int r0 = r2.mutatedFields
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r2.mutatedFields = r0
            r2.transformOrigin = r3
        L10:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setTranslationX(float r2) {
            r1 = this;
            float r0 = r1.translationX
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 8
            r1.mutatedFields = r0
            r1.translationX = r2
        Lf:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public void setTranslationY(float r2) {
            r1 = this;
            float r0 = r1.translationY
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            int r0 = r1.mutatedFields
            r0 = r0 | 16
            r1.mutatedFields = r0
            r1.translationY = r2
        Lf:
            return
    }

    public final void updateOutline$ui_release() {
            r5 = this;
            androidx.compose.ui.graphics.Shape r0 = r5.getShape()
            long r1 = r5.mo4027getSizeNHjbRc()
            androidx.compose.ui.unit.LayoutDirection r3 = r5.layoutDirection
            androidx.compose.ui.unit.Density r4 = r5.graphicsDensity
            androidx.compose.ui.graphics.Outline r0 = r0.mo284createOutlinePq9zytI(r1, r3, r4)
            r5.outline = r0
            return
    }
}
