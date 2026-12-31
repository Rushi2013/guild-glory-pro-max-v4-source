package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerModifier.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\u0006\u0010S\u001a\u000203J\b\u0010T\u001a\u00020UH\u0016J&\u0010V\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\H\u0016ø\u0001\u0000¢\u0006\u0004\b]\u0010^R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0016\u001a\u00020\u0017X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0019\u001a\u00020\u001aX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010/\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001f\u00100\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020301¢\u0006\u0002\b4X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001d\"\u0004\b<\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u001d\"\u0004\bB\u0010\u001fR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001d\"\u0004\bD\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010(R\"\u0010\u0018\u001a\u00020\u0017X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\bK\u0010!\"\u0004\bL\u0010#R\"\u0010\u000e\u001a\u00020\u000fX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\bM\u0010!\"\u0004\bN\u0010#R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001d\"\u0004\bP\u0010\u001fR\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u001d\"\u0004\bR\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, d2 = {"Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "scaleX", "", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "ambientShadowColor", "Landroidx/compose/ui/graphics/Color;", "spotShadowColor", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "J", "getCameraDistance", "setCameraDistance", "getClip", "()Z", "setClip", "(Z)V", "getCompositingStrategy--NrFUSI", "()I", "setCompositingStrategy-aDBOjCE", "(I)V", "I", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "getRotationX", "setRotationX", "getRotationY", "setRotationY", "getRotationZ", "setRotationZ", "getScaleX", "setScaleX", "getScaleY", "setScaleY", "getShadowElevation", "setShadowElevation", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "getTransformOrigin-SzJe1aQ", "setTransformOrigin-__ExYCQ", "getTranslationX", "setTranslationX", "getTranslationY", "setTranslationY", "invalidateLayerBlock", "toString", "", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SimpleGraphicsLayerModifier extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float alpha;
    private long ambientShadowColor;
    private float cameraDistance;
    private boolean clip;
    private int compositingStrategy;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> layerBlock;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private float rotationX;
    private float rotationY;
    private float rotationZ;
    private float scaleX;
    private float scaleY;
    private float shadowElevation;
    private androidx.compose.ui.graphics.Shape shape;
    private long spotShadowColor;
    private long transformOrigin;
    private float translationX;
    private float translationY;

    private SimpleGraphicsLayerModifier(float r4, float r5, float r6, float r7, float r8, float r9, float r10, float r11, float r12, float r13, long r14, androidx.compose.ui.graphics.Shape r16, boolean r17, androidx.compose.ui.graphics.RenderEffect r18, long r19, long r21, int r23) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.scaleX = r1
            r1 = r5
            r0.scaleY = r1
            r1 = r6
            r0.alpha = r1
            r1 = r7
            r0.translationX = r1
            r1 = r8
            r0.translationY = r1
            r1 = r9
            r0.shadowElevation = r1
            r1 = r10
            r0.rotationX = r1
            r1 = r11
            r0.rotationY = r1
            r1 = r12
            r0.rotationZ = r1
            r1 = r13
            r0.cameraDistance = r1
            r1 = r14
            r0.transformOrigin = r1
            r1 = r16
            r0.shape = r1
            r1 = r17
            r0.clip = r1
            r1 = r18
            r0.renderEffect = r1
            r1 = r19
            r0.ambientShadowColor = r1
            r1 = r21
            r0.spotShadowColor = r1
            r1 = r23
            r0.compositingStrategy = r1
            androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1 r1 = new androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.layerBlock = r1
            return
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, float r32, float r33, long r34, androidx.compose.ui.graphics.Shape r36, boolean r37, androidx.compose.ui.graphics.RenderEffect r38, long r39, long r41, int r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
            r23 = this;
            r0 = 65536(0x10000, float:9.1835E-41)
            r0 = r44 & r0
            if (r0 == 0) goto Lf
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3929getAutoNrFUSI()
            r21 = r0
            goto L11
        Lf:
            r21 = r43
        L11:
            r22 = 0
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r14 = r36
            r15 = r37
            r16 = r38
            r17 = r39
            r19 = r41
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r21, r22)
            return
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10, long r11, androidx.compose.ui.graphics.Shape r13, boolean r14, androidx.compose.ui.graphics.RenderEffect r15, long r16, long r18, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getLayerBlock$p(androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = r0.layerBlock
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    /* renamed from: getAmbientShadowColor-0d7_KjU  reason: not valid java name */
    public final long m4167getAmbientShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.ambientShadowColor
            return r0
    }

    public final float getCameraDistance() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    public final boolean getClip() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    /* renamed from: getCompositingStrategy--NrFUSI  reason: not valid java name */
    public final int m4168getCompositingStrategyNrFUSI() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    public final androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    public final float getRotationX() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    public final float getRotationY() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    public final float getRotationZ() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    public final float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float getScaleY() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    public final float getShadowElevation() {
            r1 = this;
            float r0 = r1.shadowElevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            r0 = 0
            return r0
    }

    /* renamed from: getSpotShadowColor-0d7_KjU  reason: not valid java name */
    public final long m4169getSpotShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.spotShadowColor
            return r0
    }

    /* renamed from: getTransformOrigin-SzJe1aQ  reason: not valid java name */
    public final long m4170getTransformOriginSzJe1aQ() {
            r2 = this;
            long r0 = r2.transformOrigin
            return r0
    }

    public final float getTranslationX() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    public final float getTranslationY() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final void invalidateLayerBlock() {
            r3 = this;
            r0 = r3
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 2
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r0 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r1)
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
            if (r0 == 0) goto L18
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r1 = r3.layerBlock
            r2 = 1
            r0.updateLayerBlock(r1, r2)
        L18:
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1 r10 = new androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
            r10.<init>(r9, r7)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    public final void setAlpha(float r1) {
            r0 = this;
            r0.alpha = r1
            return
    }

    /* renamed from: setAmbientShadowColor-8_81llA  reason: not valid java name */
    public final void m4171setAmbientShadowColor8_81llA(long r1) {
            r0 = this;
            r0.ambientShadowColor = r1
            return
    }

    public final void setCameraDistance(float r1) {
            r0 = this;
            r0.cameraDistance = r1
            return
    }

    public final void setClip(boolean r1) {
            r0 = this;
            r0.clip = r1
            return
    }

    /* renamed from: setCompositingStrategy-aDBOjCE  reason: not valid java name */
    public final void m4172setCompositingStrategyaDBOjCE(int r1) {
            r0 = this;
            r0.compositingStrategy = r1
            return
    }

    public final void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r1) {
            r0 = this;
            r0.renderEffect = r1
            return
    }

    public final void setRotationX(float r1) {
            r0 = this;
            r0.rotationX = r1
            return
    }

    public final void setRotationY(float r1) {
            r0 = this;
            r0.rotationY = r1
            return
    }

    public final void setRotationZ(float r1) {
            r0 = this;
            r0.rotationZ = r1
            return
    }

    public final void setScaleX(float r1) {
            r0 = this;
            r0.scaleX = r1
            return
    }

    public final void setScaleY(float r1) {
            r0 = this;
            r0.scaleY = r1
            return
    }

    public final void setShadowElevation(float r1) {
            r0 = this;
            r0.shadowElevation = r1
            return
    }

    public final void setShape(androidx.compose.ui.graphics.Shape r1) {
            r0 = this;
            r0.shape = r1
            return
    }

    /* renamed from: setSpotShadowColor-8_81llA  reason: not valid java name */
    public final void m4173setSpotShadowColor8_81llA(long r1) {
            r0 = this;
            r0.spotShadowColor = r1
            return
    }

    /* renamed from: setTransformOrigin-__ExYCQ  reason: not valid java name */
    public final void m4174setTransformOrigin__ExYCQ(long r1) {
            r0 = this;
            r0.transformOrigin = r1
            return
    }

    public final void setTranslationX(float r1) {
            r0 = this;
            r0.translationX = r1
            return
    }

    public final void setTranslationY(float r1) {
            r0 = this;
            r0.translationY = r1
            return
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SimpleGraphicsLayerModifier(scaleX="
            r0.<init>(r1)
            float r1 = r4.scaleX
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", scaleY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.scaleY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", alpha = "
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.alpha
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", translationX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.translationX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", translationY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.translationY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", shadowElevation="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.shadowElevation
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationX="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.rotationX
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.rotationY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", rotationZ="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.rotationZ
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", cameraDistance="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.cameraDistance
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", transformOrigin="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.transformOrigin
            java.lang.String r2 = androidx.compose.ui.graphics.TransformOrigin.m4229toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", shape="
            r1.append(r2)
            androidx.compose.ui.graphics.Shape r1 = r4.shape
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", clip="
            java.lang.StringBuilder r1 = r1.append(r2)
            boolean r2 = r4.clip
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", renderEffect="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.RenderEffect r2 = r4.renderEffect
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", ambientShadowColor="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.ambientShadowColor
            java.lang.String r2 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", spotShadowColor="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.spotShadowColor
            java.lang.String r2 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", compositingStrategy="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.compositingStrategy
            java.lang.String r2 = androidx.compose.ui.graphics.CompositingStrategy.m3927toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
