package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerModifier.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\t\u00105\u001a\u00020\u0004HÆ\u0003J\t\u00106\u001a\u00020\u0004HÆ\u0003J\u0016\u00107\u001a\u00020\u000fHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u0010\u001fJ\t\u00109\u001a\u00020\u0011HÆ\u0003J\t\u0010:\u001a\u00020\u0013HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0016\u0010<\u001a\u00020\u0017HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010\u001fJ\u0016\u0010>\u001a\u00020\u0017HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b?\u0010\u001fJ\u0016\u0010@\u001a\u00020\u001aHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bA\u0010%J\t\u0010B\u001a\u00020\u0004HÆ\u0003J\t\u0010C\u001a\u00020\u0004HÆ\u0003J\t\u0010D\u001a\u00020\u0004HÆ\u0003J\t\u0010E\u001a\u00020\u0004HÆ\u0003J\t\u0010F\u001a\u00020\u0004HÆ\u0003J\t\u0010G\u001a\u00020\u0004HÆ\u0003J\t\u0010H\u001a\u00020\u0004HÆ\u0003J\t\u0010I\u001a\u00020\u0004HÆ\u0003J¿\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\b\u0010M\u001a\u00020\u0002H\u0016J\u0013\u0010N\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u00010PHÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020THÖ\u0001J\u0010\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u0002H\u0016J\f\u0010X\u001a\u00020V*\u00020YH\u0016R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0016\u001a\u00020\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u0019\u001a\u00020\u001aø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\u0018\u001a\u00020\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b1\u0010\u001fR\u0019\u0010\u000e\u001a\u00020\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "scaleX", "", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "ambientShadowColor", "Landroidx/compose/ui/graphics/Color;", "spotShadowColor", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlpha", "()F", "getAmbientShadowColor-0d7_KjU", "()J", "J", "getCameraDistance", "getClip", "()Z", "getCompositingStrategy--NrFUSI", "()I", "I", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "getRotationX", "getRotationY", "getRotationZ", "getScaleX", "getScaleY", "getShadowElevation", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "getSpotShadowColor-0d7_KjU", "getTransformOrigin-SzJe1aQ", "getTranslationX", "getTranslationY", "component1", "component10", "component11", "component11-SzJe1aQ", "component12", "component13", "component14", "component15", "component15-0d7_KjU", "component16", "component16-0d7_KjU", "component17", "component17--NrFUSI", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "copy-JVvOYNQ", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJI)Landroidx/compose/ui/graphics/GraphicsLayerElement;", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GraphicsLayerElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.graphics.SimpleGraphicsLayerModifier> {
    private final float alpha;
    private final long ambientShadowColor;
    private final float cameraDistance;
    private final boolean clip;
    private final int compositingStrategy;
    private final androidx.compose.ui.graphics.RenderEffect renderEffect;
    private final float rotationX;
    private final float rotationY;
    private final float rotationZ;
    private final float scaleX;
    private final float scaleY;
    private final float shadowElevation;
    private final androidx.compose.ui.graphics.Shape shape;
    private final long spotShadowColor;
    private final long transformOrigin;
    private final float translationX;
    private final float translationY;

    private GraphicsLayerElement(float r4, float r5, float r6, float r7, float r8, float r9, float r10, float r11, float r12, float r13, long r14, androidx.compose.ui.graphics.Shape r16, boolean r17, androidx.compose.ui.graphics.RenderEffect r18, long r19, long r21, int r23) {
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
            return
    }

    public /* synthetic */ GraphicsLayerElement(float r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10, long r11, androidx.compose.ui.graphics.Shape r13, boolean r14, androidx.compose.ui.graphics.RenderEffect r15, long r16, long r18, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20)
            return
    }

    /* renamed from: copy-JVvOYNQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.GraphicsLayerElement m3988copyJVvOYNQ$default(androidx.compose.ui.graphics.GraphicsLayerElement r17, float r18, float r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, float r27, long r28, androidx.compose.ui.graphics.Shape r30, boolean r31, androidx.compose.ui.graphics.RenderEffect r32, long r33, long r35, int r37, int r38, java.lang.Object r39) {
            r0 = r17
            r1 = r38
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            float r2 = r0.scaleX
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            float r3 = r0.scaleY
            goto L16
        L14:
            r3 = r19
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            float r4 = r0.alpha
            goto L1f
        L1d:
            r4 = r20
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            float r5 = r0.translationX
            goto L28
        L26:
            r5 = r21
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            float r6 = r0.translationY
            goto L31
        L2f:
            r6 = r22
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            float r7 = r0.shadowElevation
            goto L3a
        L38:
            r7 = r23
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            float r8 = r0.rotationX
            goto L43
        L41:
            r8 = r24
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            float r9 = r0.rotationY
            goto L4c
        L4a:
            r9 = r25
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            float r10 = r0.rotationZ
            goto L55
        L53:
            r10 = r26
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            float r11 = r0.cameraDistance
            goto L5e
        L5c:
            r11 = r27
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            long r12 = r0.transformOrigin
            goto L67
        L65:
            r12 = r28
        L67:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L6e
            androidx.compose.ui.graphics.Shape r14 = r0.shape
            goto L70
        L6e:
            r14 = r30
        L70:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L77
            boolean r15 = r0.clip
            goto L79
        L77:
            r15 = r31
        L79:
            r31 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L82
            androidx.compose.ui.graphics.RenderEffect r15 = r0.renderEffect
            goto L84
        L82:
            r15 = r32
        L84:
            r32 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            r30 = r14
            if (r15 == 0) goto L8f
            long r14 = r0.ambientShadowColor
            goto L91
        L8f:
            r14 = r33
        L91:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r33 = r14
            if (r16 == 0) goto L9d
            long r14 = r0.spotShadowColor
            goto L9f
        L9d:
            r14 = r35
        L9f:
            r16 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r16
            if (r1 == 0) goto La8
            int r1 = r0.compositingStrategy
            goto Laa
        La8:
            r1 = r37
        Laa:
            r18 = r2
            r19 = r3
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r35 = r14
            r37 = r1
            androidx.compose.ui.graphics.GraphicsLayerElement r0 = r17.m3993copyJVvOYNQ(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r37)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float component10() {
            r1 = this;
            float r0 = r1.cameraDistance
            return r0
    }

    /* renamed from: component11-SzJe1aQ  reason: not valid java name */
    public final long m3989component11SzJe1aQ() {
            r2 = this;
            long r0 = r2.transformOrigin
            return r0
    }

    public final androidx.compose.ui.graphics.Shape component12() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    public final boolean component13() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    public final androidx.compose.ui.graphics.RenderEffect component14() {
            r1 = this;
            androidx.compose.ui.graphics.RenderEffect r0 = r1.renderEffect
            return r0
    }

    /* renamed from: component15-0d7_KjU  reason: not valid java name */
    public final long m3990component150d7_KjU() {
            r2 = this;
            long r0 = r2.ambientShadowColor
            return r0
    }

    /* renamed from: component16-0d7_KjU  reason: not valid java name */
    public final long m3991component160d7_KjU() {
            r2 = this;
            long r0 = r2.spotShadowColor
            return r0
    }

    /* renamed from: component17--NrFUSI  reason: not valid java name */
    public final int m3992component17NrFUSI() {
            r1 = this;
            int r0 = r1.compositingStrategy
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final float component4() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    public final float component5() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final float component6() {
            r1 = this;
            float r0 = r1.shadowElevation
            return r0
    }

    public final float component7() {
            r1 = this;
            float r0 = r1.rotationX
            return r0
    }

    public final float component8() {
            r1 = this;
            float r0 = r1.rotationY
            return r0
    }

    public final float component9() {
            r1 = this;
            float r0 = r1.rotationZ
            return r0
    }

    /* renamed from: copy-JVvOYNQ  reason: not valid java name */
    public final androidx.compose.ui.graphics.GraphicsLayerElement m3993copyJVvOYNQ(float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, float r32, float r33, long r34, androidx.compose.ui.graphics.Shape r36, boolean r37, androidx.compose.ui.graphics.RenderEffect r38, long r39, long r41, int r43) {
            r23 = this;
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r13 = r36
            r14 = r37
            r15 = r38
            r16 = r39
            r18 = r41
            r20 = r43
            androidx.compose.ui.graphics.GraphicsLayerElement r22 = new androidx.compose.ui.graphics.GraphicsLayerElement
            r0 = r22
            r21 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20, r21)
            return r22
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.SimpleGraphicsLayerModifier create() {
            r1 = this;
            androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.graphics.SimpleGraphicsLayerModifier create2() {
            r26 = this;
            r0 = r26
            androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r23 = new androidx.compose.ui.graphics.SimpleGraphicsLayerModifier
            r1 = r23
            float r2 = r0.scaleX
            float r3 = r0.scaleY
            float r4 = r0.alpha
            float r5 = r0.translationX
            float r6 = r0.translationY
            float r7 = r0.shadowElevation
            float r8 = r0.rotationX
            float r9 = r0.rotationY
            float r10 = r0.rotationZ
            float r11 = r0.cameraDistance
            long r12 = r0.transformOrigin
            androidx.compose.ui.graphics.Shape r14 = r0.shape
            boolean r15 = r0.clip
            r24 = r1
            androidx.compose.ui.graphics.RenderEffect r1 = r0.renderEffect
            r16 = r1
            r25 = r2
            long r1 = r0.ambientShadowColor
            r17 = r1
            long r1 = r0.spotShadowColor
            r19 = r1
            int r1 = r0.compositingStrategy
            r21 = r1
            r22 = 0
            r1 = r24
            r2 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r21, r22)
            return r23
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.GraphicsLayerElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.GraphicsLayerElement r8 = (androidx.compose.ui.graphics.GraphicsLayerElement) r8
            float r1 = r7.scaleX
            float r3 = r8.scaleX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r7.scaleY
            float r3 = r8.scaleY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r7.alpha
            float r3 = r8.alpha
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r7.translationX
            float r3 = r8.translationX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L38
            return r2
        L38:
            float r1 = r7.translationY
            float r3 = r8.translationY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L43
            return r2
        L43:
            float r1 = r7.shadowElevation
            float r3 = r8.shadowElevation
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L4e
            return r2
        L4e:
            float r1 = r7.rotationX
            float r3 = r8.rotationX
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L59
            return r2
        L59:
            float r1 = r7.rotationY
            float r3 = r8.rotationY
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L64
            return r2
        L64:
            float r1 = r7.rotationZ
            float r3 = r8.rotationZ
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L6f
            return r2
        L6f:
            float r1 = r7.cameraDistance
            float r3 = r8.cameraDistance
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L7a
            return r2
        L7a:
            long r3 = r7.transformOrigin
            long r5 = r8.transformOrigin
            boolean r1 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r3, r5)
            if (r1 != 0) goto L85
            return r2
        L85:
            androidx.compose.ui.graphics.Shape r1 = r7.shape
            androidx.compose.ui.graphics.Shape r3 = r8.shape
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            boolean r1 = r7.clip
            boolean r3 = r8.clip
            if (r1 == r3) goto L97
            return r2
        L97:
            androidx.compose.ui.graphics.RenderEffect r1 = r7.renderEffect
            androidx.compose.ui.graphics.RenderEffect r3 = r8.renderEffect
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto La2
            return r2
        La2:
            long r3 = r7.ambientShadowColor
            long r5 = r8.ambientShadowColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto Lad
            return r2
        Lad:
            long r3 = r7.spotShadowColor
            long r5 = r8.spotShadowColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto Lb8
            return r2
        Lb8:
            int r1 = r7.compositingStrategy
            int r8 = r8.compositingStrategy
            boolean r8 = androidx.compose.ui.graphics.CompositingStrategy.m3925equalsimpl0(r1, r8)
            if (r8 != 0) goto Lc3
            return r2
        Lc3:
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    /* renamed from: getAmbientShadowColor-0d7_KjU  reason: not valid java name */
    public final long m3994getAmbientShadowColor0d7_KjU() {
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
    public final int m3995getCompositingStrategyNrFUSI() {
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

    /* renamed from: getSpotShadowColor-0d7_KjU  reason: not valid java name */
    public final long m3996getSpotShadowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.spotShadowColor
            return r0
    }

    /* renamed from: getTransformOrigin-SzJe1aQ  reason: not valid java name */
    public final long m3997getTransformOriginSzJe1aQ() {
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

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            float r0 = r3.scaleX
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.scaleY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.alpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.translationX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.translationY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.shadowElevation
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.rotationX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.rotationY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.rotationZ
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.cameraDistance
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.transformOrigin
            int r1 = androidx.compose.ui.graphics.TransformOrigin.m4228hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Shape r1 = r3.shape
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.clip
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.RenderEffect r1 = r3.renderEffect
            if (r1 != 0) goto L7a
            r1 = 0
            goto L7e
        L7a:
            int r1 = r1.hashCode()
        L7e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.ambientShadowColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.spotShadowColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.compositingStrategy
            int r1 = androidx.compose.ui.graphics.CompositingStrategy.m3926hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "graphicsLayer"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.scaleX
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "scaleX"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.scaleY
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "scaleY"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.alpha
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "alpha"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.translationX
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "translationX"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.translationY
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "translationY"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.shadowElevation
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "shadowElevation"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.rotationX
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "rotationX"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.rotationY
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "rotationY"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.rotationZ
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "rotationZ"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.cameraDistance
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "cameraDistance"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            long r1 = r3.transformOrigin
            androidx.compose.ui.graphics.TransformOrigin r1 = androidx.compose.ui.graphics.TransformOrigin.m4218boximpl(r1)
            java.lang.String r2 = "transformOrigin"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "shape"
            androidx.compose.ui.graphics.Shape r2 = r3.shape
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.clip
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "clip"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "renderEffect"
            androidx.compose.ui.graphics.RenderEffect r2 = r3.renderEffect
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            long r1 = r3.ambientShadowColor
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            java.lang.String r2 = "ambientShadowColor"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            long r1 = r3.spotShadowColor
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            java.lang.String r2 = "spotShadowColor"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            int r0 = r3.compositingStrategy
            androidx.compose.ui.graphics.CompositingStrategy r0 = androidx.compose.ui.graphics.CompositingStrategy.m3922boximpl(r0)
            java.lang.String r1 = "compositingStrategy"
            r4.set(r1, r0)
            return
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GraphicsLayerElement(scaleX="
            r0.<init>(r1)
            float r1 = r4.scaleX
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", scaleY="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.scaleY
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", alpha="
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

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r1) {
            r0 = this;
            androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r1 = (androidx.compose.ui.graphics.SimpleGraphicsLayerModifier) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.graphics.SimpleGraphicsLayerModifier r3) {
            r2 = this;
            float r0 = r2.scaleX
            r3.setScaleX(r0)
            float r0 = r2.scaleY
            r3.setScaleY(r0)
            float r0 = r2.alpha
            r3.setAlpha(r0)
            float r0 = r2.translationX
            r3.setTranslationX(r0)
            float r0 = r2.translationY
            r3.setTranslationY(r0)
            float r0 = r2.shadowElevation
            r3.setShadowElevation(r0)
            float r0 = r2.rotationX
            r3.setRotationX(r0)
            float r0 = r2.rotationY
            r3.setRotationY(r0)
            float r0 = r2.rotationZ
            r3.setRotationZ(r0)
            float r0 = r2.cameraDistance
            r3.setCameraDistance(r0)
            long r0 = r2.transformOrigin
            r3.m4174setTransformOrigin__ExYCQ(r0)
            androidx.compose.ui.graphics.Shape r0 = r2.shape
            r3.setShape(r0)
            boolean r0 = r2.clip
            r3.setClip(r0)
            androidx.compose.ui.graphics.RenderEffect r0 = r2.renderEffect
            r3.setRenderEffect(r0)
            long r0 = r2.ambientShadowColor
            r3.m4171setAmbientShadowColor8_81llA(r0)
            long r0 = r2.spotShadowColor
            r3.m4173setSpotShadowColor8_81llA(r0)
            int r0 = r2.compositingStrategy
            r3.m4172setCompositingStrategyaDBOjCE(r0)
            r3.invalidateLayerBlock()
            return
    }
}
