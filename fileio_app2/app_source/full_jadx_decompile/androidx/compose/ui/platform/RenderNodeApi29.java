package androidx.compose.ui.platform;
/* compiled from: RenderNodeApi29.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010b\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020c2\u0006\u0010e\u001a\u00020fH\u0016J\b\u0010g\u001a\u00020hH\u0016J\u0010\u0010i\u001a\u00020c2\u0006\u0010j\u001a\u00020kH\u0016J\u0010\u0010l\u001a\u00020c2\u0006\u0010j\u001a\u00020kH\u0016J\r\u0010m\u001a\u00020\u0017H\u0000¢\u0006\u0002\bnJ\r\u0010o\u001a\u00020\u0017H\u0000¢\u0006\u0002\bpJ\u0010\u0010q\u001a\u00020c2\u0006\u0010r\u001a\u00020\fH\u0016J\u0010\u0010s\u001a\u00020c2\u0006\u0010r\u001a\u00020\fH\u0016J.\u0010t\u001a\u00020c2\u0006\u0010u\u001a\u00020v2\b\u0010w\u001a\u0004\u0018\u00010x2\u0012\u0010y\u001a\u000e\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020c0zH\u0016J\u0010\u0010|\u001a\u00020\u00172\u0006\u0010m\u001a\u00020\u0017H\u0016J\u0012\u0010}\u001a\u00020c2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0016J)\u0010\u0080\u0001\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\f2\u0006\u0010T\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR$\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR*\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020 8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R$\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u0014\u0010'\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u0014\u0010)\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u000fR\u0016\u0010+\u001a\u00020 X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000bR$\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010\t\"\u0004\b8\u0010\u000bR(\u00109\u001a\u0004\u0018\u00010.2\b\u0010\u0005\u001a\u0004\u0018\u00010.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010@\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u000fR$\u0010B\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010\t\"\u0004\bD\u0010\u000bR$\u0010E\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010\t\"\u0004\bG\u0010\u000bR$\u0010H\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bI\u0010\t\"\u0004\bJ\u0010\u000bR$\u0010K\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010\t\"\u0004\bM\u0010\u000bR$\u0010N\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u0010\t\"\u0004\bP\u0010\u000bR$\u0010Q\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010\u0011R\u0014\u0010T\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u000fR$\u0010V\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010\t\"\u0004\bX\u0010\u000bR$\u0010Y\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010\t\"\u0004\b[\u0010\u000bR\u0014\u0010\\\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0081\u0001"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi29;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "", "ambientShadowColor", "getAmbientShadowColor", "()I", "setAmbientShadowColor", "(I)V", "bottom", "getBottom", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clipToBounds", "getClipToBounds", "()Z", "setClipToBounds", "(Z)V", "clipToOutline", "getClipToOutline", "setClipToOutline", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "setCompositingStrategy-aDBOjCE", "elevation", "getElevation", "setElevation", "hasDisplayList", "getHasDisplayList", "height", "getHeight", "internalCompositingStrategy", "I", "internalRenderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "left", "getLeft", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "pivotX", "getPivotX", "setPivotX", "pivotY", "getPivotY", "setPivotY", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderNode", "Landroid/graphics/RenderNode;", "right", "getRight", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "spotShadowColor", "getSpotShadowColor", "setSpotShadowColor", "top", "getTop", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "uniqueId", "", "getUniqueId", "()J", "width", "getWidth", "discardDisplayList", "", "drawInto", "canvas", "Landroid/graphics/Canvas;", "dumpRenderNodeData", "Landroidx/compose/ui/platform/DeviceRenderNodeData;", "getInverseMatrix", "matrix", "Landroid/graphics/Matrix;", "getMatrix", "hasOverlappingRendering", "hasOverlappingRendering$ui_release", "isUsingCompositingLayer", "isUsingCompositingLayer$ui_release", "offsetLeftAndRight", "offset", "offsetTopAndBottom", "record", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "clipPath", "Landroidx/compose/ui/graphics/Path;", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "setHasOverlappingRendering", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderNodeApi29 implements androidx.compose.ui.platform.DeviceRenderNode {
    public static final int $stable = 8;
    private int internalCompositingStrategy;
    private androidx.compose.ui.graphics.RenderEffect internalRenderEffect;
    private final androidx.compose.ui.platform.AndroidComposeView ownerView;
    private final android.graphics.RenderNode renderNode;

    static {
            return
    }

    public RenderNodeApi29(androidx.compose.ui.platform.AndroidComposeView r2) {
            r1 = this;
            r1.<init>()
            r1.ownerView = r2
            android.graphics.RenderNode r2 = new android.graphics.RenderNode
            java.lang.String r0 = "Compose"
            r2.<init>(r0)
            r1.renderNode = r2
            androidx.compose.ui.graphics.CompositingStrategy$Companion r2 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r2 = r2.m3929getAutoNrFUSI()
            r1.internalCompositingStrategy = r2
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void discardDisplayList() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.discardDisplayList()
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void drawInto(android.graphics.Canvas r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r2.drawRenderNode(r0)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public androidx.compose.ui.platform.DeviceRenderNodeData dumpRenderNodeData() {
            r31 = this;
            r0 = r31
            androidx.compose.ui.platform.DeviceRenderNodeData r29 = new androidx.compose.ui.platform.DeviceRenderNodeData
            r1 = r29
            android.graphics.RenderNode r2 = r0.renderNode
            long r2 = r2.getUniqueId()
            android.graphics.RenderNode r4 = r0.renderNode
            int r4 = r4.getLeft()
            android.graphics.RenderNode r5 = r0.renderNode
            int r5 = r5.getTop()
            android.graphics.RenderNode r6 = r0.renderNode
            int r6 = r6.getRight()
            android.graphics.RenderNode r7 = r0.renderNode
            int r7 = r7.getBottom()
            android.graphics.RenderNode r8 = r0.renderNode
            int r8 = r8.getWidth()
            android.graphics.RenderNode r9 = r0.renderNode
            int r9 = r9.getHeight()
            android.graphics.RenderNode r10 = r0.renderNode
            float r10 = r10.getScaleX()
            android.graphics.RenderNode r11 = r0.renderNode
            float r11 = r11.getScaleY()
            android.graphics.RenderNode r12 = r0.renderNode
            float r12 = r12.getTranslationX()
            android.graphics.RenderNode r13 = r0.renderNode
            float r13 = r13.getTranslationY()
            android.graphics.RenderNode r14 = r0.renderNode
            float r14 = r14.getElevation()
            android.graphics.RenderNode r15 = r0.renderNode
            int r15 = r15.getAmbientShadowColor()
            r30 = r1
            android.graphics.RenderNode r1 = r0.renderNode
            int r16 = r1.getSpotShadowColor()
            android.graphics.RenderNode r1 = r0.renderNode
            float r17 = r1.getRotationZ()
            android.graphics.RenderNode r1 = r0.renderNode
            float r18 = r1.getRotationX()
            android.graphics.RenderNode r1 = r0.renderNode
            float r19 = r1.getRotationY()
            android.graphics.RenderNode r1 = r0.renderNode
            float r20 = r1.getCameraDistance()
            android.graphics.RenderNode r1 = r0.renderNode
            float r21 = r1.getPivotX()
            android.graphics.RenderNode r1 = r0.renderNode
            float r22 = r1.getPivotY()
            android.graphics.RenderNode r1 = r0.renderNode
            boolean r23 = r1.getClipToOutline()
            android.graphics.RenderNode r1 = r0.renderNode
            boolean r24 = r1.getClipToBounds()
            android.graphics.RenderNode r1 = r0.renderNode
            float r25 = r1.getAlpha()
            androidx.compose.ui.graphics.RenderEffect r1 = r0.internalRenderEffect
            r26 = r1
            int r1 = r0.internalCompositingStrategy
            r27 = r1
            r28 = 0
            r1 = r30
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return r29
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getAlpha() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getAlpha()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getAmbientShadowColor() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getAmbientShadowColor()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getBottom() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getBottom()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getCameraDistance() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getCameraDistance()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getClipToBounds() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.getClipToBounds()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getClipToOutline() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.getClipToOutline()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* renamed from: getCompositingStrategy--NrFUSI */
    public int mo5525getCompositingStrategyNrFUSI() {
            r1 = this;
            int r0 = r1.internalCompositingStrategy
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getElevation() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getElevation()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getHasDisplayList() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.hasDisplayList()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getHeight() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getHeight()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void getInverseMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.getInverseMatrix(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getLeft() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getLeft()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void getMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.getMatrix(r2)
            return
    }

    public final androidx.compose.ui.platform.AndroidComposeView getOwnerView() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.ownerView
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getPivotX() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getPivotX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getPivotY() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getPivotY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.internalRenderEffect
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getRight() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getRight()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationX() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotationX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationY() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotationY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationZ() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotationZ()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getScaleX() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getScaleX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getScaleY() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getScaleY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getSpotShadowColor() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getSpotShadowColor()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getTop() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getTop()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getTranslationX() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getTranslationX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getTranslationY() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            float r0 = r0.getTranslationY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public long getUniqueId() {
            r2 = this;
            android.graphics.RenderNode r0 = r2.renderNode
            long r0 = r0.getUniqueId()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getWidth() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            int r0 = r0.getWidth()
            return r0
    }

    public final boolean hasOverlappingRendering$ui_release() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.hasOverlappingRendering()
            return r0
    }

    public final boolean isUsingCompositingLayer$ui_release() {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r0 = r0.getUseCompositingLayer()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void offsetLeftAndRight(int r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.offsetLeftAndRight(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void offsetTopAndBottom(int r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.offsetTopAndBottom(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void record(androidx.compose.ui.graphics.CanvasHolder r6, androidx.compose.ui.graphics.Path r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Canvas, kotlin.Unit> r8) {
            r5 = this;
            android.graphics.RenderNode r0 = r5.renderNode
            android.graphics.RecordingCanvas r0 = r0.beginRecording()
            android.graphics.Canvas r0 = (android.graphics.Canvas) r0
            androidx.compose.ui.graphics.AndroidCanvas r1 = r6.getAndroidCanvas()
            android.graphics.Canvas r1 = r1.getInternalCanvas()
            androidx.compose.ui.graphics.AndroidCanvas r2 = r6.getAndroidCanvas()
            r2.setInternalCanvas(r0)
            androidx.compose.ui.graphics.AndroidCanvas r0 = r6.getAndroidCanvas()
            androidx.compose.ui.graphics.Canvas r0 = (androidx.compose.ui.graphics.Canvas) r0
            if (r7 == 0) goto L28
            r0.save()
            r2 = 2
            r3 = 0
            r4 = 0
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r0, r7, r4, r2, r3)
        L28:
            r8.invoke(r0)
            if (r7 == 0) goto L30
            r0.restore()
        L30:
            androidx.compose.ui.graphics.AndroidCanvas r6 = r6.getAndroidCanvas()
            r6.setInternalCanvas(r1)
            android.graphics.RenderNode r6 = r5.renderNode
            r6.endRecording()
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setAlpha(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setAlpha(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setAmbientShadowColor(int r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setAmbientShadowColor(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setCameraDistance(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setCameraDistance(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setClipToBounds(boolean r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setClipToBounds(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setClipToOutline(boolean r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setClipToOutline(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* renamed from: setCompositingStrategy-aDBOjCE */
    public void mo5526setCompositingStrategyaDBOjCE(int r6) {
            r5 = this;
            android.graphics.RenderNode r0 = r5.renderNode
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3931getOffscreenNrFUSI()
            boolean r1 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r6, r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L17
            r0.setUseCompositingLayer(r3, r2)
            r0.setHasOverlappingRendering(r3)
            goto L31
        L17:
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3930getModulateAlphaNrFUSI()
            boolean r1 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r6, r1)
            r4 = 0
            if (r1 == 0) goto L2b
            r0.setUseCompositingLayer(r4, r2)
            r0.setHasOverlappingRendering(r4)
            goto L31
        L2b:
            r0.setUseCompositingLayer(r4, r2)
            r0.setHasOverlappingRendering(r3)
        L31:
            r5.internalCompositingStrategy = r6
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setElevation(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setElevation(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean setHasOverlappingRendering(boolean r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r2 = r0.setHasOverlappingRendering(r2)
            return r2
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setOutline(android.graphics.Outline r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setOutline(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setPivotX(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setPivotX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setPivotY(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setPivotY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean setPosition(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            boolean r2 = r0.setPosition(r2, r3, r4, r5)
            return r2
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r3) {
            r2 = this;
            r2.internalRenderEffect = r3
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.RenderNodeApi29VerificationHelper r0 = androidx.compose.ui.platform.RenderNodeApi29VerificationHelper.INSTANCE
            android.graphics.RenderNode r1 = r2.renderNode
            r0.setRenderEffect(r1, r3)
        Lf:
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationX(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationY(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationZ(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setRotationZ(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setScaleX(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setScaleX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setScaleY(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setScaleY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setSpotShadowColor(int r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setSpotShadowColor(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setTranslationX(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setTranslationX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setTranslationY(float r2) {
            r1 = this;
            android.graphics.RenderNode r0 = r1.renderNode
            r0.setTranslationY(r2)
            return
    }
}
