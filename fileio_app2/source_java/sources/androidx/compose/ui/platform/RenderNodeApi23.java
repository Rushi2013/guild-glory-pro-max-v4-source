package androidx.compose.ui.platform;
/* compiled from: RenderNodeApi23.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u0086\u00012\u00020\u0001:\u0002\u0086\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010e\u001a\u00020fH\u0016J\b\u0010g\u001a\u00020fH\u0002J\u0010\u0010h\u001a\u00020f2\u0006\u0010i\u001a\u00020jH\u0016J\b\u0010k\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020f2\u0006\u0010n\u001a\u00020oH\u0016J\r\u0010p\u001a\u00020\fH\u0000¢\u0006\u0002\bqJ\u0010\u0010r\u001a\u00020f2\u0006\u0010n\u001a\u00020oH\u0016J\r\u0010s\u001a\u00020\u0018H\u0000¢\u0006\u0002\btJ\u0010\u0010u\u001a\u00020f2\u0006\u0010v\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020f2\u0006\u0010v\u001a\u00020\fH\u0016J.\u0010x\u001a\u00020f2\u0006\u0010y\u001a\u00020z2\b\u0010{\u001a\u0004\u0018\u00010|2\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00020f0~H\u0016J\u0011\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010s\u001a\u00020\u0018H\u0016J\u0015\u0010\u0081\u0001\u001a\u00020f2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016J)\u0010\u0084\u0001\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0011\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010?\u001a\u00020@H\u0002R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020!8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R$\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR\u0014\u0010(\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001bR\u0014\u0010*\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000fR\u0016\u0010,\u001a\u00020!X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010-R\u001a\u0010.\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000bR$\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010\t\"\u0004\b8\u0010\u000bR\u001c\u00109\u001a\u0004\u0018\u00010:X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u000f\"\u0004\bC\u0010\u0011R$\u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010\t\"\u0004\bF\u0010\u000bR$\u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010\t\"\u0004\bI\u0010\u000bR$\u0010J\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010\t\"\u0004\bL\u0010\u000bR$\u0010M\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010\t\"\u0004\bO\u0010\u000bR$\u0010P\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010\t\"\u0004\bR\u0010\u000bR$\u0010S\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010\u000f\"\u0004\bU\u0010\u0011R\u001a\u0010V\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u000f\"\u0004\bX\u0010\u0011R$\u0010Y\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010\t\"\u0004\b[\u0010\u000bR$\u0010\\\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010\t\"\u0004\b^\u0010\u000bR\u0014\u0010_\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010c\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0087\u0001"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi23;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "", "ambientShadowColor", "getAmbientShadowColor", "()I", "setAmbientShadowColor", "(I)V", "bottom", "getBottom", "setBottom", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clipToBounds", "getClipToBounds", "()Z", "setClipToBounds", "(Z)V", "clipToOutline", "getClipToOutline", "setClipToOutline", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "setCompositingStrategy-aDBOjCE", "elevation", "getElevation", "setElevation", "hasDisplayList", "getHasDisplayList", "height", "getHeight", "internalCompositingStrategy", "I", "left", "getLeft", "setLeft", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "pivotX", "getPivotX", "setPivotX", "pivotY", "getPivotY", "setPivotY", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderNode", "Landroid/view/RenderNode;", "right", "getRight", "setRight", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "spotShadowColor", "getSpotShadowColor", "setSpotShadowColor", "top", "getTop", "setTop", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "uniqueId", "", "getUniqueId", "()J", "width", "getWidth", "discardDisplayList", "", "discardDisplayListInternal", "drawInto", "canvas", "Landroid/graphics/Canvas;", "dumpRenderNodeData", "Landroidx/compose/ui/platform/DeviceRenderNodeData;", "getInverseMatrix", "matrix", "Landroid/graphics/Matrix;", "getLayerType", "getLayerType$ui_release", "getMatrix", "hasOverlappingRendering", "hasOverlappingRendering$ui_release", "offsetLeftAndRight", "offset", "offsetTopAndBottom", "record", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "clipPath", "Landroidx/compose/ui/graphics/Path;", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "setHasOverlappingRendering", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "verifyShadowColorProperties", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderNodeApi23 implements androidx.compose.ui.platform.DeviceRenderNode {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.RenderNodeApi23.Companion Companion = null;
    private static boolean needToValidateAccess;
    private static boolean testFailCreateRenderNode;
    private int bottom;
    private boolean clipToBounds;
    private int internalCompositingStrategy;
    private int left;
    private final androidx.compose.ui.platform.AndroidComposeView ownerView;
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final android.view.RenderNode renderNode;
    private int right;
    private int top;

    /* compiled from: RenderNodeApi23.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi23$Companion;", "", "()V", "needToValidateAccess", "", "testFailCreateRenderNode", "getTestFailCreateRenderNode$ui_release", "()Z", "setTestFailCreateRenderNode$ui_release", "(Z)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean getTestFailCreateRenderNode$ui_release() {
                r1 = this;
                boolean r0 = androidx.compose.ui.platform.RenderNodeApi23.access$getTestFailCreateRenderNode$cp()
                return r0
        }

        public final void setTestFailCreateRenderNode$ui_release(boolean r1) {
                r0 = this;
                androidx.compose.ui.platform.RenderNodeApi23.access$setTestFailCreateRenderNode$cp(r1)
                return
        }
    }

    static {
            androidx.compose.ui.platform.RenderNodeApi23$Companion r0 = new androidx.compose.ui.platform.RenderNodeApi23$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.RenderNodeApi23.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.RenderNodeApi23.$stable = r0
            r0 = 1
            androidx.compose.ui.platform.RenderNodeApi23.needToValidateAccess = r0
            return
    }

    public RenderNodeApi23(androidx.compose.ui.platform.AndroidComposeView r3) {
            r2 = this;
            r2.<init>()
            r2.ownerView = r3
            java.lang.String r0 = "Compose"
            android.view.View r3 = (android.view.View) r3
            android.view.RenderNode r3 = android.view.RenderNode.create(r0, r3)
            r2.renderNode = r3
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3929getAutoNrFUSI()
            r2.internalCompositingStrategy = r0
            boolean r0 = androidx.compose.ui.platform.RenderNodeApi23.needToValidateAccess
            if (r0 == 0) goto L98
            float r0 = r3.getScaleX()
            r3.setScaleX(r0)
            float r0 = r3.getScaleY()
            r3.setScaleY(r0)
            float r0 = r3.getTranslationX()
            r3.setTranslationX(r0)
            float r0 = r3.getTranslationY()
            r3.setTranslationY(r0)
            float r0 = r3.getElevation()
            r3.setElevation(r0)
            float r0 = r3.getRotation()
            r3.setRotation(r0)
            float r0 = r3.getRotationX()
            r3.setRotationX(r0)
            float r0 = r3.getRotationY()
            r3.setRotationY(r0)
            float r0 = r3.getCameraDistance()
            r3.setCameraDistance(r0)
            float r0 = r3.getPivotX()
            r3.setPivotX(r0)
            float r0 = r3.getPivotY()
            r3.setPivotY(r0)
            boolean r0 = r3.getClipToOutline()
            r3.setClipToOutline(r0)
            r0 = 0
            r3.setClipToBounds(r0)
            float r1 = r3.getAlpha()
            r3.setAlpha(r1)
            r3.isValid()
            r3.setLeftTopRightBottom(r0, r0, r0, r0)
            r3.offsetLeftAndRight(r0)
            r3.offsetTopAndBottom(r0)
            r2.verifyShadowColorProperties(r3)
            r2.discardDisplayListInternal()
            r3.setLayerType(r0)
            boolean r1 = r3.hasOverlappingRendering()
            r3.setHasOverlappingRendering(r1)
            androidx.compose.ui.platform.RenderNodeApi23.needToValidateAccess = r0
        L98:
            boolean r3 = androidx.compose.ui.platform.RenderNodeApi23.testFailCreateRenderNode
            if (r3 != 0) goto L9d
            return
        L9d:
            java.lang.NoClassDefFoundError r3 = new java.lang.NoClassDefFoundError
            r3.<init>()
            throw r3
    }

    public static final /* synthetic */ boolean access$getTestFailCreateRenderNode$cp() {
            boolean r0 = androidx.compose.ui.platform.RenderNodeApi23.testFailCreateRenderNode
            return r0
    }

    public static final /* synthetic */ void access$setTestFailCreateRenderNode$cp(boolean r0) {
            androidx.compose.ui.platform.RenderNodeApi23.testFailCreateRenderNode = r0
            return
    }

    private final void discardDisplayListInternal() {
            r2 = this;
            androidx.compose.ui.platform.RenderNodeVerificationHelper24 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper24.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            r0.discardDisplayList(r1)
            return
    }

    private final void verifyShadowColorProperties(android.view.RenderNode r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L1c
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r1 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            int r1 = r1.getAmbientShadowColor(r3)
            r0.setAmbientShadowColor(r3, r1)
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r1 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            int r1 = r1.getSpotShadowColor(r3)
            r0.setSpotShadowColor(r3, r1)
        L1c:
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void discardDisplayList() {
            r0 = this;
            r0.discardDisplayListInternal()
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void drawInto(android.graphics.Canvas r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type android.view.DisplayListCanvas"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.DisplayListCanvas r2 = (android.view.DisplayListCanvas) r2
            android.view.RenderNode r0 = r1.renderNode
            r2.drawRenderNode(r0)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public androidx.compose.ui.platform.DeviceRenderNodeData dumpRenderNodeData() {
            r30 = this;
            r0 = r30
            androidx.compose.ui.platform.DeviceRenderNodeData r29 = new androidx.compose.ui.platform.DeviceRenderNodeData
            r1 = r29
            android.view.RenderNode r2 = r0.renderNode
            float r10 = r2.getScaleX()
            android.view.RenderNode r2 = r0.renderNode
            float r11 = r2.getScaleY()
            android.view.RenderNode r2 = r0.renderNode
            float r12 = r2.getTranslationX()
            android.view.RenderNode r2 = r0.renderNode
            float r13 = r2.getTranslationY()
            android.view.RenderNode r2 = r0.renderNode
            float r14 = r2.getElevation()
            int r15 = r30.getAmbientShadowColor()
            int r16 = r30.getSpotShadowColor()
            android.view.RenderNode r2 = r0.renderNode
            float r17 = r2.getRotation()
            android.view.RenderNode r2 = r0.renderNode
            float r18 = r2.getRotationX()
            android.view.RenderNode r2 = r0.renderNode
            float r19 = r2.getRotationY()
            android.view.RenderNode r2 = r0.renderNode
            float r20 = r2.getCameraDistance()
            android.view.RenderNode r2 = r0.renderNode
            float r21 = r2.getPivotX()
            android.view.RenderNode r2 = r0.renderNode
            float r22 = r2.getPivotY()
            android.view.RenderNode r2 = r0.renderNode
            boolean r23 = r2.getClipToOutline()
            boolean r24 = r30.getClipToBounds()
            android.view.RenderNode r2 = r0.renderNode
            float r25 = r2.getAlpha()
            androidx.compose.ui.graphics.RenderEffect r26 = r30.getRenderEffect()
            int r2 = r0.internalCompositingStrategy
            r27 = r2
            r28 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r1.<init>(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return r29
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getAlpha() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getAlpha()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getAmbientShadowColor() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            int r0 = r0.getAmbientShadowColor(r1)
            goto L11
        Lf:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L11:
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getBottom() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getCameraDistance() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getCameraDistance()
            float r0 = -r0
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getClipToBounds() {
            r1 = this;
            boolean r0 = r1.clipToBounds
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getClipToOutline() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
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
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getElevation()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean getHasDisplayList() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            boolean r0 = r0.isValid()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getHeight() {
            r2 = this;
            int r0 = r2.getBottom()
            int r1 = r2.getTop()
            int r0 = r0 - r1
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void getInverseMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.getInverseMatrix(r2)
            return
    }

    public final int getLayerType$ui_release() {
            r2 = this;
            int r0 = r2.internalCompositingStrategy
            androidx.compose.ui.graphics.CompositingStrategy$Companion r1 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r1 = r1.m3931getOffscreenNrFUSI()
            boolean r0 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r0, r1)
            if (r0 == 0) goto L10
            r0 = 2
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getLeft() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void getMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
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
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getPivotX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getPivotY() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getPivotY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getRight() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationX() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotationX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationY() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotationY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getRotationZ() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getRotation()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getScaleX() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getScaleX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getScaleY() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getScaleY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getSpotShadowColor() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Lf
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            int r0 = r0.getSpotShadowColor(r1)
            goto L11
        Lf:
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L11:
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getTop() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getTranslationX() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getTranslationX()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public float getTranslationY() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r0 = r0.getTranslationY()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public long getUniqueId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public int getWidth() {
            r2 = this;
            int r0 = r2.getRight()
            int r1 = r2.getLeft()
            int r0 = r0 - r1
            return r0
    }

    public final boolean hasOverlappingRendering$ui_release() {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            boolean r0 = r0.hasOverlappingRendering()
            return r0
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void offsetLeftAndRight(int r2) {
            r1 = this;
            int r0 = r1.getLeft()
            int r0 = r0 + r2
            r1.setLeft(r0)
            int r0 = r1.getRight()
            int r0 = r0 + r2
            r1.setRight(r0)
            android.view.RenderNode r0 = r1.renderNode
            r0.offsetLeftAndRight(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void offsetTopAndBottom(int r2) {
            r1 = this;
            int r0 = r1.getTop()
            int r0 = r0 + r2
            r1.setTop(r0)
            int r0 = r1.getBottom()
            int r0 = r0 + r2
            r1.setBottom(r0)
            android.view.RenderNode r0 = r1.renderNode
            r0.offsetTopAndBottom(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void record(androidx.compose.ui.graphics.CanvasHolder r7, androidx.compose.ui.graphics.Path r8, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Canvas, kotlin.Unit> r9) {
            r6 = this;
            android.view.RenderNode r0 = r6.renderNode
            int r1 = r6.getWidth()
            int r2 = r6.getHeight()
            android.view.DisplayListCanvas r0 = r0.start(r1, r2)
            androidx.compose.ui.graphics.AndroidCanvas r1 = r7.getAndroidCanvas()
            android.graphics.Canvas r1 = r1.getInternalCanvas()
            androidx.compose.ui.graphics.AndroidCanvas r2 = r7.getAndroidCanvas()
            r3 = r0
            android.graphics.Canvas r3 = (android.graphics.Canvas) r3
            r2.setInternalCanvas(r3)
            androidx.compose.ui.graphics.AndroidCanvas r2 = r7.getAndroidCanvas()
            androidx.compose.ui.graphics.Canvas r2 = (androidx.compose.ui.graphics.Canvas) r2
            if (r8 == 0) goto L31
            r2.save()
            r3 = 2
            r4 = 0
            r5 = 0
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r2, r8, r5, r3, r4)
        L31:
            r9.invoke(r2)
            if (r8 == 0) goto L39
            r2.restore()
        L39:
            androidx.compose.ui.graphics.AndroidCanvas r7 = r7.getAndroidCanvas()
            r7.setInternalCanvas(r1)
            android.view.RenderNode r7 = r6.renderNode
            r7.end(r0)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setAlpha(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setAlpha(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setAmbientShadowColor(int r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Ld
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            r0.setAmbientShadowColor(r1, r3)
        Ld:
            return
    }

    public void setBottom(int r1) {
            r0 = this;
            r0.bottom = r1
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setCameraDistance(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            float r2 = -r2
            r0.setCameraDistance(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setClipToBounds(boolean r2) {
            r1 = this;
            r1.clipToBounds = r2
            android.view.RenderNode r0 = r1.renderNode
            r0.setClipToBounds(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setClipToOutline(boolean r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setClipToOutline(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* renamed from: setCompositingStrategy-aDBOjCE */
    public void mo5526setCompositingStrategyaDBOjCE(int r4) {
            r3 = this;
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3931getOffscreenNrFUSI()
            boolean r0 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r4, r0)
            r1 = 1
            if (r0 == 0) goto L19
            android.view.RenderNode r0 = r3.renderNode
            r2 = 2
            r0.setLayerType(r2)
            android.view.RenderNode r0 = r3.renderNode
            r0.setHasOverlappingRendering(r1)
            goto L3b
        L19:
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3930getModulateAlphaNrFUSI()
            boolean r0 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r4, r0)
            r2 = 0
            if (r0 == 0) goto L31
            android.view.RenderNode r0 = r3.renderNode
            r0.setLayerType(r2)
            android.view.RenderNode r0 = r3.renderNode
            r0.setHasOverlappingRendering(r2)
            goto L3b
        L31:
            android.view.RenderNode r0 = r3.renderNode
            r0.setLayerType(r2)
            android.view.RenderNode r0 = r3.renderNode
            r0.setHasOverlappingRendering(r1)
        L3b:
            r3.internalCompositingStrategy = r4
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setElevation(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setElevation(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean setHasOverlappingRendering(boolean r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            boolean r2 = r0.setHasOverlappingRendering(r2)
            return r2
    }

    public void setLeft(int r1) {
            r0 = this;
            r0.left = r1
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setOutline(android.graphics.Outline r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setOutline(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setPivotX(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setPivotX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setPivotY(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setPivotY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public boolean setPosition(int r2, int r3, int r4, int r5) {
            r1 = this;
            r1.setLeft(r2)
            r1.setTop(r3)
            r1.setRight(r4)
            r1.setBottom(r5)
            android.view.RenderNode r0 = r1.renderNode
            boolean r2 = r0.setLeftTopRightBottom(r2, r3, r4, r5)
            return r2
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRenderEffect(androidx.compose.ui.graphics.RenderEffect r1) {
            r0 = this;
            r0.renderEffect = r1
            return
    }

    public void setRight(int r1) {
            r0 = this;
            r0.right = r1
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationX(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotationX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationY(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotationY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setRotationZ(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setRotation(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setScaleX(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setScaleX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setScaleY(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setScaleY(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setSpotShadowColor(int r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Ld
            androidx.compose.ui.platform.RenderNodeVerificationHelper28 r0 = androidx.compose.ui.platform.RenderNodeVerificationHelper28.INSTANCE
            android.view.RenderNode r1 = r2.renderNode
            r0.setSpotShadowColor(r1, r3)
        Ld:
            return
    }

    public void setTop(int r1) {
            r0 = this;
            r0.top = r1
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setTranslationX(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setTranslationX(r2)
            return
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public void setTranslationY(float r2) {
            r1 = this;
            android.view.RenderNode r0 = r1.renderNode
            r0.setTranslationY(r2)
            return
    }
}
